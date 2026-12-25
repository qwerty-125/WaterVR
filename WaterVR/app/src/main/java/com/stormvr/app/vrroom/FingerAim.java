package com.stormvr.app.vrroom;

import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FingerAim.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 .2\u00020\u0001:\u0001.B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0016\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J&\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#J\u0006\u0010,\u001a\u00020'J\u0006\u0010-\u001a\u00020'R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/stormvr/app/vrroom/FingerAim;", "", "yawRange", "", "pitchRange", "(FF)V", "clickUntil", "", "hT", "hx", "", "hy", "latched", "", "lx", "ly", "moved", "pid", "", "pitch", "getPitch", "()[F", "sx", "sy", "tDown", "used", "getUsed", "()[Z", "yaw", "getYaw", "click", "", "i", "", "now", "", "dragging", "held", "onTouch", "", "ev", "Landroid/view/MotionEvent;", "w", "h", "reset", "showBoth", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FingerAim {
    public static final long CLICK_MS = 120;
    public static final long HOLD_TRIGGER_MS = 280;
    public static final long TAP_MS = 220;
    private final long[] clickUntil;
    private final long[] hT;
    private final float[] hx;
    private final float[] hy;
    private final boolean[] latched;
    private final float[] lx;
    private final float[] ly;
    private final boolean[] moved;
    private final int[] pid;
    private final float pitchRange;
    private final float[] sx;
    private final float[] sy;
    private final long[] tDown;
    private final float yawRange;
    private final float[] yaw = new float[2];
    private final float[] pitch = new float[2];
    private final boolean[] used = new boolean[2];

    public FingerAim(float yawRange, float pitchRange) {
        this.yawRange = yawRange;
        this.pitchRange = pitchRange;
        int[] iArr = new int[2];
        for (int i = 0; i < 2; i++) {
            iArr[i] = -1;
        }
        this.pid = iArr;
        this.tDown = new long[2];
        this.moved = new boolean[2];
        this.latched = new boolean[2];
        this.sx = new float[2];
        this.sy = new float[2];
        this.hx = new float[2];
        this.hy = new float[2];
        this.hT = new long[2];
        this.lx = new float[2];
        this.ly = new float[2];
        this.clickUntil = new long[2];
    }

    public final float[] getYaw() {
        return this.yaw;
    }

    public final float[] getPitch() {
        return this.pitch;
    }

    public final boolean[] getUsed() {
        return this.used;
    }

    public final synchronized void reset() {
        for (int i = 0; i < 2; i++) {
            this.yaw[i] = 0.0f;
            this.pitch[i] = 0.0f;
            this.used[i] = false;
            this.pid[i] = -1;
            this.latched[i] = false;
            this.moved[i] = false;
            this.clickUntil[i] = 0;
        }
    }

    public final synchronized void showBoth() {
        this.used[0] = true;
        this.used[1] = true;
    }

    public final synchronized boolean click(int i, long now) {
        return now < this.clickUntil[i];
    }

    public final synchronized boolean dragging(int i) {
        return this.pid[i] != -1 && this.moved[i];
    }

    public final synchronized boolean held(int i, long now) {
        if (this.pid[i] == -1) {
            return false;
        }
        if (!this.latched[i] && now - this.hT[i] >= 280) {
            this.latched[i] = true;
        }
        return this.latched[i];
    }

    public final synchronized void onTouch(MotionEvent ev, float w, float h, long now) {
        int k;
        Intrinsics.checkNotNullParameter(ev, "ev");
        float slop = RangesKt.coerceAtLeast(0.004f * w, 10.0f);
        switch (ev.getActionMasked()) {
            case 0:
            case 5:
                int k2 = ev.getActionIndex();
                float x = ev.getX(k2);
                float y = ev.getY(k2);
                int i = x < w / 2.0f ? 0 : 1;
                if (this.pid[i] == -1) {
                    this.pid[i] = ev.getPointerId(k2);
                    this.tDown[i] = now;
                    this.moved[i] = false;
                    this.latched[i] = false;
                    this.sx[i] = x;
                    this.sy[i] = y;
                    this.lx[i] = x;
                    this.ly[i] = y;
                    this.hx[i] = x;
                    this.hy[i] = y;
                    this.hT[i] = now;
                    this.used[i] = true;
                }
                break;
            case 1:
            case 3:
            case 6:
                int k3 = (ev.getActionMasked() == 1 || ev.getActionMasked() == 3) ? -1 : ev.getActionIndex();
                for (int i2 = 0; i2 < 2; i2++) {
                    if (this.pid[i2] != -1) {
                        boolean ends = k3 == -1 || ev.getPointerId(k3) == this.pid[i2];
                        if (ends) {
                            if (ev.getActionMasked() != 3 && !this.moved[i2] && !this.latched[i2] && now - this.tDown[i2] <= 220) {
                                this.clickUntil[i2] = now + 120;
                            }
                            this.pid[i2] = -1;
                            this.moved[i2] = false;
                            this.latched[i2] = false;
                        }
                    }
                }
                break;
            case 2:
                for (int i3 = 0; i3 < 2; i3++) {
                    if (this.pid[i3] != -1 && (k = ev.findPointerIndex(this.pid[i3])) >= 0) {
                        float x2 = ev.getX(k);
                        float y2 = ev.getY(k);
                        if (!this.moved[i3] && ((float) Math.hypot(x2 - this.sx[i3], y2 - this.sy[i3])) > slop) {
                            this.moved[i3] = true;
                            this.lx[i3] = this.sx[i3];
                            this.ly[i3] = this.sy[i3];
                        }
                        if (((float) Math.hypot(x2 - this.hx[i3], y2 - this.hy[i3])) > slop) {
                            this.hx[i3] = x2;
                            this.hy[i3] = y2;
                            this.hT[i3] = now;
                        }
                        if (this.moved[i3]) {
                            this.yaw[i3] = RangesKt.coerceIn(this.yaw[i3] + (((x2 - this.lx[i3]) / (0.25f * w)) * this.yawRange), (-this.yawRange) * 1.6f, this.yawRange * 1.6f);
                            this.pitch[i3] = RangesKt.coerceIn(this.pitch[i3] - (((y2 - this.ly[i3]) / (0.5f * h)) * this.pitchRange), (-this.pitchRange) * 1.6f, this.pitchRange * 1.6f);
                            this.lx[i3] = x2;
                            this.ly[i3] = y2;
                        }
                    }
                }
                break;
        }
    }
}
