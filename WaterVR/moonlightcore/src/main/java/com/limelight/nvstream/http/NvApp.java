package com.limelight.nvstream.http;

import com.limelight.LimeLog;

/* JADX INFO: loaded from: classes2.dex */
public class NvApp {
    public static final String REMOTE_INPUT_UUID = "8CB5C136-DA67-4F99-B4A1-F9CD35005CF4";
    private int appId;
    private int appIndex;
    private String appName;
    private String appUUID;
    private boolean hdrSupported;
    private boolean initialized;

    public NvApp() {
        this.appName = "";
        this.appUUID = "";
    }

    public NvApp(String appName) {
        this.appName = "";
        this.appUUID = "";
        this.appName = appName;
    }

    public NvApp(String appName, String appUUID, int appId, boolean hdrSupported) {
        this.appName = "";
        this.appUUID = "";
        this.appName = appName;
        this.appUUID = appUUID;
        this.appId = appId;
        this.hdrSupported = hdrSupported;
        this.initialized = true;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public void setAppUUID(String appUUID) {
        this.appUUID = appUUID;
    }

    public void setAppId(String appId) {
        try {
            this.appId = Integer.parseInt(appId);
            this.initialized = true;
        } catch (NumberFormatException e) {
            LimeLog.warning("Malformed app ID: " + appId);
        }
    }

    public void setAppIndex(String appIndex) {
        try {
            this.appIndex = Integer.parseInt(appIndex);
            this.initialized = true;
        } catch (NumberFormatException e) {
            LimeLog.warning("Malformed app index: " + appIndex);
        }
    }

    public void setAppId(int appId) {
        this.appId = appId;
        this.initialized = true;
    }

    public void setAppIndex(int appIndex) {
        this.appIndex = appIndex;
    }

    public void setHdrSupported(boolean hdrSupported) {
        this.hdrSupported = hdrSupported;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppUUID() {
        return this.appUUID;
    }

    public int getAppId() {
        return this.appId;
    }

    public int getAppIndex() {
        return this.appIndex;
    }

    public boolean isHdrSupported() {
        return this.hdrSupported;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("Name: ").append(this.appName).append("\n");
        str.append("UUID: ").append(this.appUUID).append("\n");
        str.append("ID: ").append(this.appId).append("\n");
        str.append("HDR Supported: ").append(this.hdrSupported ? "Yes" : "Unknown").append("\n");
        return str.toString();
    }
}
