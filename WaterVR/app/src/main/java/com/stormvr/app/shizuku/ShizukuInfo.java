package com.stormvr.app.shizuku;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShizukuState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0002\u0010\u000fJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003Jm\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001J\u0013\u0010.\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\tHÖ\u0001J\t\u00101\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0011¨\u00062"}, d2 = {"Lcom/stormvr/app/shizuku/ShizukuInfo;", "", "state", "Lcom/stormvr/app/shizuku/ShizukuState;", "installed", "", "serviceRunning", "authorized", "serverVersion", "", "serverUid", "denied", "deniedPermanently", "shellReady", "sdk", "(Lcom/stormvr/app/shizuku/ShizukuState;ZZZIIZZZI)V", "getAuthorized", "()Z", "getDenied", "getDeniedPermanently", "getInstalled", "modeName", "", "getModeName", "()Ljava/lang/String;", "getSdk", "()I", "getServerUid", "getServerVersion", "getServiceRunning", "getShellReady", "getState", "()Lcom/stormvr/app/shizuku/ShizukuState;", "wirelessDebuggingSupported", "getWirelessDebuggingSupported", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ShizukuInfo {
    private final boolean authorized;
    private final boolean denied;
    private final boolean deniedPermanently;
    private final boolean installed;
    private final int sdk;
    private final int serverUid;
    private final int serverVersion;
    private final boolean serviceRunning;
    private final boolean shellReady;
    private final ShizukuState state;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ShizukuState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSdk() {
        return this.sdk;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getInstalled() {
        return this.installed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getServiceRunning() {
        return this.serviceRunning;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAuthorized() {
        return this.authorized;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getServerVersion() {
        return this.serverVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getServerUid() {
        return this.serverUid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getDenied() {
        return this.denied;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getDeniedPermanently() {
        return this.deniedPermanently;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getShellReady() {
        return this.shellReady;
    }

    public final ShizukuInfo copy(ShizukuState state, boolean installed, boolean serviceRunning, boolean authorized, int serverVersion, int serverUid, boolean denied, boolean deniedPermanently, boolean shellReady, int sdk) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new ShizukuInfo(state, installed, serviceRunning, authorized, serverVersion, serverUid, denied, deniedPermanently, shellReady, sdk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShizukuInfo)) {
            return false;
        }
        ShizukuInfo shizukuInfo = (ShizukuInfo) other;
        return this.state == shizukuInfo.state && this.installed == shizukuInfo.installed && this.serviceRunning == shizukuInfo.serviceRunning && this.authorized == shizukuInfo.authorized && this.serverVersion == shizukuInfo.serverVersion && this.serverUid == shizukuInfo.serverUid && this.denied == shizukuInfo.denied && this.deniedPermanently == shizukuInfo.deniedPermanently && this.shellReady == shizukuInfo.shellReady && this.sdk == shizukuInfo.sdk;
    }

    public int hashCode() {
        return (((((((((((((((((this.state.hashCode() * 31) + Boolean.hashCode(this.installed)) * 31) + Boolean.hashCode(this.serviceRunning)) * 31) + Boolean.hashCode(this.authorized)) * 31) + Integer.hashCode(this.serverVersion)) * 31) + Integer.hashCode(this.serverUid)) * 31) + Boolean.hashCode(this.denied)) * 31) + Boolean.hashCode(this.deniedPermanently)) * 31) + Boolean.hashCode(this.shellReady)) * 31) + Integer.hashCode(this.sdk);
    }

    public String toString() {
        return "ShizukuInfo(state=" + this.state + ", installed=" + this.installed + ", serviceRunning=" + this.serviceRunning + ", authorized=" + this.authorized + ", serverVersion=" + this.serverVersion + ", serverUid=" + this.serverUid + ", denied=" + this.denied + ", deniedPermanently=" + this.deniedPermanently + ", shellReady=" + this.shellReady + ", sdk=" + this.sdk + ")";
    }

    public ShizukuInfo(ShizukuState state, boolean installed, boolean serviceRunning, boolean authorized, int serverVersion, int serverUid, boolean denied, boolean deniedPermanently, boolean shellReady, int sdk) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.installed = installed;
        this.serviceRunning = serviceRunning;
        this.authorized = authorized;
        this.serverVersion = serverVersion;
        this.serverUid = serverUid;
        this.denied = denied;
        this.deniedPermanently = deniedPermanently;
        this.shellReady = shellReady;
        this.sdk = sdk;
    }

    public /* synthetic */ ShizukuInfo(ShizukuState shizukuState, boolean z, boolean z2, boolean z3, int i, int i2, boolean z4, boolean z5, boolean z6, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(shizukuState, z, z2, z3, (i4 & 16) != 0 ? -1 : i, (i4 & 32) != 0 ? -1 : i2, (i4 & 64) != 0 ? false : z4, (i4 & 128) != 0 ? false : z5, (i4 & 256) != 0 ? false : z6, (i4 & 512) != 0 ? 0 : i3);
    }











    public final boolean getWirelessDebuggingSupported() {
        return this.sdk >= 30;
    }

    public final String getModeName() {
        switch (this.serverUid) {
            case -1:
                return "—";
            case 0:
                return "root";
            case 2000 /* 2000 */:
                return "ADB (shell)";
            default:
                return "uid " + this.serverUid;
        }
    }
}
