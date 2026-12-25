package com.limelight.nvstream.http;

import com.limelight.LimeLog;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.AESLightEngine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class PairingManager {
    private static final char[] hexArray = "0123456789ABCDEF".toCharArray();
    private X509Certificate cert;
    private NvHTTP http;
    private byte[] pemCertBytes;
    private PrivateKey pk;
    private X509Certificate serverCert;

    public enum PairState {
        NOT_PAIRED,
        PAIRED,
        PIN_WRONG,
        FAILED,
        ALREADY_IN_PROGRESS
    }

    private interface PairingHashAlgorithm {
        int getHashLength();

        byte[] hashData(byte[] bArr);
    }

    public PairingManager(NvHTTP http, LimelightCryptoProvider cryptoProvider) {
        this.http = http;
        this.cert = cryptoProvider.getClientCertificate();
        this.pemCertBytes = cryptoProvider.getPemEncodedClientCertificate();
        this.pk = cryptoProvider.getClientPrivateKey();
    }

    private static String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 255;
            hexChars[j * 2] = hexArray[v >>> 4];
            hexChars[(j * 2) + 1] = hexArray[v & 15];
        }
        return new String(hexChars);
    }

    private static byte[] hexToBytes(String s) {
        int len = s.length();
        if (len % 2 != 0) {
            throw new IllegalArgumentException("Illegal string length: " + len);
        }
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4) + Character.digit(s.charAt(i + 1), 16));
        }
        return data;
    }

    private X509Certificate extractPlainCert(String text) throws XmlPullParserException, IOException {
        String certText = NvHTTP.getXmlString(text, "plaincert", false);
        if (certText != null) {
            byte[] certBytes = hexToBytes(certText);
            try {
                CertificateFactory cf = CertificateFactory.getInstance("X.509");
                return (X509Certificate) cf.generateCertificate(new ByteArrayInputStream(certBytes));
            } catch (CertificateException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    private byte[] generateRandomBytes(int length) {
        byte[] rand = new byte[length];
        new SecureRandom().nextBytes(rand);
        return rand;
    }

    private static byte[] saltPin(byte[] salt, String pin) throws UnsupportedEncodingException {
        byte[] saltedPin = new byte[salt.length + pin.length()];
        System.arraycopy(salt, 0, saltedPin, 0, salt.length);
        System.arraycopy(pin.getBytes("UTF-8"), 0, saltedPin, salt.length, pin.length());
        return saltedPin;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    private static Signature getSha256SignatureInstanceForKey(Key key) throws NoSuchAlgorithmException {
        switch (key.getAlgorithm()) {
            case "RSA":
                return Signature.getInstance("SHA256withRSA");
            case "EC":
                return Signature.getInstance("SHA256withECDSA");
            default:
                throw new NoSuchAlgorithmException("Unhandled key algorithm: " + key.getAlgorithm());
        }
    }

    private static boolean verifySignature(byte[] data, byte[] signature, Certificate cert) {
        try {
            Signature sig = getSha256SignatureInstanceForKey(cert.getPublicKey());
            sig.initVerify(cert.getPublicKey());
            sig.update(data);
            return sig.verify(signature);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private static byte[] signData(byte[] data, PrivateKey key) {
        try {
            Signature sig = getSha256SignatureInstanceForKey(key);
            sig.initSign(key);
            sig.update(data);
            return sig.sign();
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private static byte[] performBlockCipher(BlockCipher blockCipher, byte[] input) {
        int blockSize = blockCipher.getBlockSize();
        int blockRoundedSize = (input.length + (blockSize - 1)) & (~(blockSize - 1));
        byte[] blockRoundedInputData = Arrays.copyOf(input, blockRoundedSize);
        byte[] blockRoundedOutputData = new byte[blockRoundedSize];
        for (int offset = 0; offset < blockRoundedSize; offset += blockSize) {
            blockCipher.processBlock(blockRoundedInputData, offset, blockRoundedOutputData, offset);
        }
        return blockRoundedOutputData;
    }

    private static byte[] decryptAes(byte[] encryptedData, byte[] aesKey) {
        BlockCipher aesEngine = new AESLightEngine();
        aesEngine.init(false, new KeyParameter(aesKey));
        return performBlockCipher(aesEngine, encryptedData);
    }

    private static byte[] encryptAes(byte[] plaintextData, byte[] aesKey) {
        BlockCipher aesEngine = new AESLightEngine();
        aesEngine.init(true, new KeyParameter(aesKey));
        return performBlockCipher(aesEngine, plaintextData);
    }

    private static byte[] generateAesKey(PairingHashAlgorithm hashAlgo, byte[] keyData) {
        return Arrays.copyOf(hashAlgo.hashData(keyData), 16);
    }

    private static byte[] concatBytes(byte[] a, byte[] b) {
        byte[] c = new byte[a.length + b.length];
        System.arraycopy(a, 0, c, 0, a.length);
        System.arraycopy(b, 0, c, a.length, b.length);
        return c;
    }

    public static String generatePinString() {
        SecureRandom r = new SecureRandom();
        return String.format((java.util.Locale) null, "%d%d%d%d", Integer.valueOf(r.nextInt(10)), Integer.valueOf(r.nextInt(10)), Integer.valueOf(r.nextInt(10)), Integer.valueOf(r.nextInt(10)));
    }

    public X509Certificate getPairedCert() {
        return this.serverCert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PairState pair(String str, String str2, String str3) throws XmlPullParserException, IOException {
        PairingHashAlgorithm sha1PairingHash;
        int serverMajorVersion = this.http.getServerMajorVersion(str);
        LimeLog.info("Pairing with server generation: " + serverMajorVersion);
        Object[] objArr = null;
        if (serverMajorVersion >= 7) {
            sha1PairingHash = new Sha256PairingHash();
        } else {
            sha1PairingHash = new Sha1PairingHash();
        }
        byte[] bArrGenerateRandomBytes = generateRandomBytes(16);
        byte[] bArrGenerateAesKey = generateAesKey(sha1PairingHash, saltPin(bArrGenerateRandomBytes, str2));
        String strBytesToHex = bytesToHex(bArrGenerateRandomBytes);
        String str4 = "phrase=getservercert&salt=" + strBytesToHex + "&clientcert=" + bytesToHex(this.pemCertBytes);
        if (str3 != null) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest((str2 + strBytesToHex + str3).getBytes());
                StringBuilder sb = new StringBuilder();
                int i = 0;
                for (int length = bArrDigest.length; i < length; length = length) {
                    sb.append(String.format("%02X", Byte.valueOf(bArrDigest[i])));
                    i++;
                }
                str4 = str4 + "&otpauth=" + ((Object) sb);
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
        String strExecutePairingCommand = this.http.executePairingCommand(str4, false);
        if (NvHTTP.getXmlString(strExecutePairingCommand, "paired", true).equals("1")) {
            this.serverCert = extractPlainCert(strExecutePairingCommand);
            if (this.serverCert != null) {
                this.http.setServerCert(this.serverCert);
                byte[] bArrGenerateRandomBytes2 = generateRandomBytes(16);
                String strExecutePairingCommand2 = this.http.executePairingCommand("clientchallenge=" + bytesToHex(encryptAes(bArrGenerateRandomBytes2, bArrGenerateAesKey)), true);
                if (!NvHTTP.getXmlString(strExecutePairingCommand2, "paired", true).equals("1")) {
                    this.http.unpair();
                    return PairState.FAILED;
                }
                byte[] bArrDecryptAes = decryptAes(hexToBytes(NvHTTP.getXmlString(strExecutePairingCommand2, "challengeresponse", true)), bArrGenerateAesKey);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecryptAes, 0, sha1PairingHash.getHashLength());
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrDecryptAes, sha1PairingHash.getHashLength(), sha1PairingHash.getHashLength() + 16);
                byte[] bArrGenerateRandomBytes3 = generateRandomBytes(16);
                String strExecutePairingCommand3 = this.http.executePairingCommand("serverchallengeresp=" + bytesToHex(encryptAes(sha1PairingHash.hashData(concatBytes(concatBytes(bArrCopyOfRange2, this.cert.getSignature()), bArrGenerateRandomBytes3)), bArrGenerateAesKey)), true);
                if (!NvHTTP.getXmlString(strExecutePairingCommand3, "paired", true).equals("1")) {
                    this.http.unpair();
                    return PairState.FAILED;
                }
                byte[] bArrHexToBytes = hexToBytes(NvHTTP.getXmlString(strExecutePairingCommand3, "pairingsecret", true));
                byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArrHexToBytes, 0, 16);
                if (!verifySignature(bArrCopyOfRange3, Arrays.copyOfRange(bArrHexToBytes, 16, bArrHexToBytes.length), this.serverCert)) {
                    this.http.unpair();
                    return PairState.FAILED;
                }
                if (Arrays.equals(sha1PairingHash.hashData(concatBytes(concatBytes(bArrGenerateRandomBytes2, this.serverCert.getSignature()), bArrCopyOfRange3)), bArrCopyOfRange)) {
                    if (NvHTTP.getXmlString(this.http.executePairingCommand("clientpairingsecret=" + bytesToHex(concatBytes(bArrGenerateRandomBytes3, signData(bArrGenerateRandomBytes3, this.pk))), true), "paired", true).equals("1")) {
                        if (!NvHTTP.getXmlString(this.http.executePairingChallenge(), "paired", true).equals("1")) {
                            this.http.unpair();
                            return PairState.FAILED;
                        }
                        return PairState.PAIRED;
                    }
                    this.http.unpair();
                    return PairState.FAILED;
                }
                this.http.unpair();
                return PairState.PIN_WRONG;
            }
            this.http.unpair();
            return PairState.ALREADY_IN_PROGRESS;
        }
        return PairState.FAILED;
    }

    private static class Sha1PairingHash implements PairingHashAlgorithm {
        private Sha1PairingHash() {
        }

        @Override // com.limelight.nvstream.http.PairingManager.PairingHashAlgorithm
        public int getHashLength() {
            return 20;
        }

        @Override // com.limelight.nvstream.http.PairingManager.PairingHashAlgorithm
        public byte[] hashData(byte[] data) {
            try {
                MessageDigest md = MessageDigest.getInstance("SHA-1");
                return md.digest(data);
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }

    private static class Sha256PairingHash implements PairingHashAlgorithm {
        private Sha256PairingHash() {
        }

        @Override // com.limelight.nvstream.http.PairingManager.PairingHashAlgorithm
        public int getHashLength() {
            return 32;
        }

        @Override // com.limelight.nvstream.http.PairingManager.PairingHashAlgorithm
        public byte[] hashData(byte[] data) {
            try {
                MessageDigest md = MessageDigest.getInstance("SHA-256");
                return md.digest(data);
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }
}
