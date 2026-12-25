package com.limelight.nvstream.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class HostHttpResponseException extends IOException {
    private static final long serialVersionUID = 1543508830807804222L;
    private int errorCode;
    private String errorMsg;

    public HostHttpResponseException(int errorCode, String errorMsg) {
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMsg;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Host PC returned error: " + this.errorMsg + " (Error code: " + this.errorCode + ")";
    }
}
