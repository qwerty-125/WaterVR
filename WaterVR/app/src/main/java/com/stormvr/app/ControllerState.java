package com.stormvr.app;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ControllerHub.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010'\u001a\u00020(J>\u0010)\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000e¨\u0006-"}, d2 = {"Lcom/stormvr/app/ControllerState;", "", "()V", "buttons", "", "getButtons", "()I", "setButtons", "(I)V", "joyX", "", "getJoyX", "()F", "setJoyX", "(F)V", "joyY", "getJoyY", "setJoyY", "lastRx", "", "getLastRx", "()J", "setLastRx", "(J)V", "pitch", "getPitch", "setPitch", "roll", "getRoll", "setRoll", "source", "", "getSource", "()Ljava/lang/String;", "setSource", "(Ljava/lang/String;)V", "yaw", "getYaw", "setYaw", "active", "", "set", "", "jx", "jy", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ControllerState {
    private volatile int buttons;
    private volatile float joyX;
    private volatile float joyY;
    private volatile long lastRx;
    private volatile float pitch;
    private volatile float roll;
    private volatile String source = "";
    private volatile float yaw;

    public final long getLastRx() {
        return this.lastRx;
    }

    public final void setLastRx(long j) {
        this.lastRx = j;
    }

    public final int getButtons() {
        return this.buttons;
    }

    public final void setButtons(int i) {
        this.buttons = i;
    }

    public final float getJoyX() {
        return this.joyX;
    }

    public final void setJoyX(float f) {
        this.joyX = f;
    }

    public final float getJoyY() {
        return this.joyY;
    }

    public final void setJoyY(float f) {
        this.joyY = f;
    }

    public final float getRoll() {
        return this.roll;
    }

    public final void setRoll(float f) {
        this.roll = f;
    }

    public final float getPitch() {
        return this.pitch;
    }

    public final void setPitch(float f) {
        this.pitch = f;
    }

    public final float getYaw() {
        return this.yaw;
    }

    public final void setYaw(float f) {
        this.yaw = f;
    }

    public final String getSource() {
        return this.source;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }

    public final boolean active() {
        return SystemClock.elapsedRealtime() - this.lastRx < 600;
    }

    public final void set(int buttons, float jx, float jy, float roll, float pitch, float yaw, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.buttons = buttons;
        this.joyX = jx;
        this.joyY = jy;
        this.roll = roll;
        this.pitch = pitch;
        this.yaw = yaw;
        this.source = source;
        this.lastRx = SystemClock.elapsedRealtime();
    }
}
