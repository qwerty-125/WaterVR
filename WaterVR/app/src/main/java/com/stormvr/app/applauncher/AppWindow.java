package com.stormvr.app.applauncher;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppWindow.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010M\u001a\u000207J\u0006\u0010N\u001a\u00020OR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u001a\u0010\u001d\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR\u001a\u0010 \u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000eR\u001a\u0010#\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000eR\u001a\u0010&\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001a\u0010)\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\f\"\u0004\b+\u0010\u000eR\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\t\"\u0004\b4\u00105R\"\u00108\u001a\u0004\u0018\u0001072\b\u00106\u001a\u0004\u0018\u000107@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001a\u0010;\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0012\"\u0004\b=\u0010\u0014R\u001a\u0010>\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0018\"\u0004\b@\u0010\u001aR\u001a\u0010A\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0018\"\u0004\bC\u0010\u001aR\u001a\u0010D\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0018\"\u0004\bF\u0010\u001aR\u001a\u0010G\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0018\"\u0004\bI\u0010\u001aR\u001a\u0010J\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0018\"\u0004\bL\u0010\u001a¨\u0006P"}, d2 = {"Lcom/stormvr/app/applauncher/AppWindow;", "", "id", "", "packageName", "", "appName", "(ILjava/lang/String;Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "dpi", "getDpi", "()I", "setDpi", "(I)V", "focused", "", "getFocused", "()Z", "setFocused", "(Z)V", "heightM", "", "getHeightM", "()F", "setHeightM", "(F)V", "getId", "getPackageName", "pitchDeg", "getPitchDeg", "setPitchDeg", "pixelHeight", "getPixelHeight", "setPixelHeight", "pixelWidth", "getPixelWidth", "setPixelWidth", "rollDeg", "getRollDeg", "setRollDeg", "slot", "getSlot$app_arcoreDebug", "setSlot$app_arcoreDebug", "state", "Lcom/stormvr/app/applauncher/AppRunState;", "getState", "()Lcom/stormvr/app/applauncher/AppRunState;", "setState", "(Lcom/stormvr/app/applauncher/AppRunState;)V", "status", "getStatus", "setStatus", "(Ljava/lang/String;)V", "<set-?>", "Lcom/stormvr/app/applauncher/AppWindowSurface;", "surface", "getSurface", "()Lcom/stormvr/app/applauncher/AppWindowSurface;", "visible", "getVisible", "setVisible", "widthM", "getWidthM", "setWidthM", "x", "getX", "setX", "y", "getY", "setY", "yawDeg", "getYawDeg", "setYawDeg", "z", "getZ", "setZ", "ensureSurface", "releaseSurface", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppWindow {
    private final String appName;
    private int dpi;
    private boolean focused;
    private float heightM;
    private final int id;
    private final String packageName;
    private float pitchDeg;
    private int pixelHeight;
    private int pixelWidth;
    private float rollDeg;
    private int slot;
    private AppRunState state;
    private String status;
    private AppWindowSurface surface;
    private boolean visible;
    private float widthM;
    private float x;
    private float y;
    private float yawDeg;
    private float z;

    public AppWindow(int id, String packageName, String appName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.id = id;
        this.packageName = packageName;
        this.appName = appName;
        this.y = 2.2f;
        this.z = 1.6f;
        this.widthM = 1.6f;
        this.heightM = 0.9f;
        this.pixelWidth = ExternalAppSession.W;
        this.pixelHeight = ExternalAppSession.H;
        this.dpi = ExternalAppSession.DPI;
        this.visible = true;
        this.state = AppRunState.CREATED;
        this.status = "";
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final float getX() {
        return this.x;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final float getY() {
        return this.y;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final float getZ() {
        return this.z;
    }

    public final void setZ(float f) {
        this.z = f;
    }

    public final float getYawDeg() {
        return this.yawDeg;
    }

    public final void setYawDeg(float f) {
        this.yawDeg = f;
    }

    public final float getPitchDeg() {
        return this.pitchDeg;
    }

    public final void setPitchDeg(float f) {
        this.pitchDeg = f;
    }

    public final float getRollDeg() {
        return this.rollDeg;
    }

    public final void setRollDeg(float f) {
        this.rollDeg = f;
    }

    public final float getWidthM() {
        return this.widthM;
    }

    public final void setWidthM(float f) {
        this.widthM = f;
    }

    public final float getHeightM() {
        return this.heightM;
    }

    public final void setHeightM(float f) {
        this.heightM = f;
    }

    public final int getPixelWidth() {
        return this.pixelWidth;
    }

    public final void setPixelWidth(int i) {
        this.pixelWidth = i;
    }

    public final int getPixelHeight() {
        return this.pixelHeight;
    }

    public final void setPixelHeight(int i) {
        this.pixelHeight = i;
    }

    public final int getDpi() {
        return this.dpi;
    }

    public final void setDpi(int i) {
        this.dpi = i;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    public final boolean getFocused() {
        return this.focused;
    }

    public final void setFocused(boolean z) {
        this.focused = z;
    }

    public final AppRunState getState() {
        return this.state;
    }

    public final void setState(AppRunState appRunState) {
        Intrinsics.checkNotNullParameter(appRunState, "<set-?>");
        this.state = appRunState;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    /* JADX INFO: renamed from: getSlot$app_arcoreDebug, reason: from getter */
    public final int getSlot() {
        return this.slot;
    }

    public final void setSlot$app_arcoreDebug(int i) {
        this.slot = i;
    }

    public final AppWindowSurface getSurface() {
        return this.surface;
    }

    public final AppWindowSurface ensureSurface() {
        AppWindowSurface s = this.surface;
        if (s != null) {
            return s;
        }
        AppWindowSurface n = new AppWindowSurface(this.pixelWidth, this.pixelHeight);
        this.surface = n;
        return n;
    }

    public final void releaseSurface() {
        try {
            AppWindowSurface appWindowSurface = this.surface;
            if (appWindowSurface != null) {
                appWindowSurface.release();
            }
        } catch (Throwable th) {
        }
        this.surface = null;
    }
}
