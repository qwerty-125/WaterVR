package com.limelight.nvstream.http;

import java.security.PrivateKey;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes2.dex */
public interface LimelightCryptoProvider {
    String encodeBase64String(byte[] bArr);

    X509Certificate getClientCertificate();

    PrivateKey getClientPrivateKey();

    byte[] getPemEncodedClientCertificate();
}
