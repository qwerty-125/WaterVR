package com.limelight.binding.crypto;

import android.content.Context;
import android.util.Base64;
import com.limelight.LimeLog;
import com.limelight.nvstream.http.LimelightCryptoProvider;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.X500NameBuilder;
import org.bouncycastle.asn1.x500.style.BCStyle;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509v3CertificateBuilder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openssl.jcajce.JcaPEMWriter;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class AndroidCryptoProvider implements LimelightCryptoProvider {
    private X509Certificate cert;
    private final File certFile;
    private PrivateKey key;
    private final File keyFile;
    private byte[] pemCertBytes;
    private static final Object globalCryptoLock = new Object();
    private static final Provider bcProvider = new BouncyCastleProvider();

    public AndroidCryptoProvider(Context c) {
        String dataPath = c.getFilesDir().getAbsolutePath();
        this.certFile = new File(dataPath + File.separator + "client.crt");
        this.keyFile = new File(dataPath + File.separator + "client.key");
    }

    private byte[] loadFileToBytes(File f) {
        if (!f.exists()) {
            return null;
        }
        try {
            FileInputStream fin = new FileInputStream(f);
            try {
                byte[] fileData = new byte[(int) f.length()];
                if (fin.read(fileData) != f.length()) {
                    fileData = null;
                }
                fin.close();
                return fileData;
            } catch (Throwable th) {
                try {
                    fin.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            return null;
        }
    }

    private boolean loadCertKeyPair() {
        byte[] certBytes = loadFileToBytes(this.certFile);
        byte[] keyBytes = loadFileToBytes(this.keyFile);
        if (certBytes == null || keyBytes == null) {
            LimeLog.info("Missing cert or key; need to generate a new one");
            return false;
        }
        try {
            CertificateFactory certFactory = CertificateFactory.getInstance("X.509", bcProvider);
            this.cert = (X509Certificate) certFactory.generateCertificate(new ByteArrayInputStream(certBytes));
            this.pemCertBytes = certBytes;
            KeyFactory keyFactory = KeyFactory.getInstance("RSA", bcProvider);
            this.key = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(keyBytes));
            return true;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        } catch (CertificateException e2) {
            LimeLog.warning("Corrupted certificate");
            return false;
        } catch (InvalidKeySpecException e3) {
            LimeLog.warning("Corrupted key");
            return false;
        }
    }

    private boolean generateCertKeyPair() {
        byte[] snBytes = new byte[8];
        new SecureRandom().nextBytes(snBytes);
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", bcProvider);
            keyPairGenerator.initialize(2048);
            KeyPair keyPair = keyPairGenerator.generateKeyPair();
            Date now = new Date();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(now);
            calendar.add(1, 20);
            Date expirationDate = calendar.getTime();
            BigInteger serial = new BigInteger(snBytes).abs();
            X500NameBuilder nameBuilder = new X500NameBuilder(BCStyle.INSTANCE);
            nameBuilder.addRDN(BCStyle.CN, "NVIDIA GameStream Client");
            X500Name name = nameBuilder.build();
            X509v3CertificateBuilder certBuilder = new X509v3CertificateBuilder(name, serial, now, expirationDate, Locale.ENGLISH, name, SubjectPublicKeyInfo.getInstance(keyPair.getPublic().getEncoded()));
            try {
                ContentSigner sigGen = new JcaContentSignerBuilder("SHA256withRSA").setProvider(bcProvider).build(keyPair.getPrivate());
                this.cert = new JcaX509CertificateConverter().setProvider(bcProvider).getCertificate(certBuilder.build(sigGen));
                this.key = keyPair.getPrivate();
                LimeLog.info("Generated a new key pair");
                saveCertKeyPair();
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void saveCertKeyPair() {
        try {
            FileOutputStream certOut = new FileOutputStream(this.certFile);
            try {
                FileOutputStream keyOut = new FileOutputStream(this.keyFile);
                try {
                    StringWriter strWriter = new StringWriter();
                    JcaPEMWriter pemWriter = new JcaPEMWriter(strWriter);
                    try {
                        pemWriter.writeObject(this.cert);
                        pemWriter.close();
                        OutputStreamWriter certWriter = new OutputStreamWriter(certOut);
                        try {
                            String pemStr = strWriter.getBuffer().toString();
                            for (int i = 0; i < pemStr.length(); i++) {
                                char c = pemStr.charAt(i);
                                if (c != '\r') {
                                    certWriter.append(c);
                                }
                            }
                            certWriter.close();
                            keyOut.write(this.key.getEncoded());
                            LimeLog.info("Saved generated key pair to disk");
                            keyOut.close();
                            certOut.close();
                        } catch (Throwable th) {
                            try {
                                certWriter.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            pemWriter.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        keyOut.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                try {
                    certOut.close();
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                }
                throw th7;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.limelight.nvstream.http.LimelightCryptoProvider
    public X509Certificate getClientCertificate() {
        synchronized (globalCryptoLock) {
            if (this.cert != null) {
                return this.cert;
            }
            if (loadCertKeyPair()) {
                return this.cert;
            }
            if (!generateCertKeyPair()) {
                return null;
            }
            loadCertKeyPair();
            return this.cert;
        }
    }

    @Override // com.limelight.nvstream.http.LimelightCryptoProvider
    public PrivateKey getClientPrivateKey() {
        synchronized (globalCryptoLock) {
            if (this.key != null) {
                return this.key;
            }
            if (loadCertKeyPair()) {
                return this.key;
            }
            if (!generateCertKeyPair()) {
                return null;
            }
            loadCertKeyPair();
            return this.key;
        }
    }

    @Override // com.limelight.nvstream.http.LimelightCryptoProvider
    public byte[] getPemEncodedClientCertificate() {
        byte[] bArr;
        synchronized (globalCryptoLock) {
            getClientCertificate();
            bArr = this.pemCertBytes;
        }
        return bArr;
    }

    @Override // com.limelight.nvstream.http.LimelightCryptoProvider
    public String encodeBase64String(byte[] data) {
        return Base64.encodeToString(data, 2);
    }
}
