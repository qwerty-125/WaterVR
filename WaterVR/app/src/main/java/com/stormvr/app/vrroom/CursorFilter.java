package com.stormvr.app.vrroom;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CursorFilter.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0002J\u001e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003J\u0006\u0010+\u001a\u00020&R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0004R\u000e\u0010\u001d\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/stormvr/app/vrroom/CursorFilter;", "", "strength", "", "(F)V", "aT", "ax", "ay", "blend", "fx", "fy", "init", "", "isLocked", "()Z", "locked", "lx", "ly", "ox", "oy", "px", "py", "rx", "ry", "sn", "", "getStrength", "()F", "setStrength", "sx", "sy", "tPrev", "vx", "vy", "alpha", "cutoffHz", "dt", "apply", "", "xy", "", "tSec", "unit", "reset", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CursorFilter {

    @Deprecated
    public static final float CATCH_UP = 900.0f;
    private static final Companion Companion = new Companion(null);
    private float aT;
    private float ax;
    private float ay;
    private float blend;
    private float fx;
    private float fy;
    private boolean init;
    private boolean locked;
    private float lx;
    private float ly;
    private float ox;
    private float oy;
    private float px;
    private float py;
    private float rx;
    private float ry;
    private int sn;
    private float strength;
    private float sx;
    private float sy;
    private float tPrev;
    private float vx;
    private float vy;

    public CursorFilter() {
        this(0.0f, 1, null);
    }

    public CursorFilter(float strength) {
        this.strength = strength;
        this.blend = 1.0f;
    }

    public /* synthetic */ CursorFilter(float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.65f : f);
    }

    public final float getStrength() {
        return this.strength;
    }

    public final void setStrength(float f) {
        this.strength = f;
    }

    /* JADX INFO: renamed from: isLocked, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    public final void reset() {
        this.init = false;
        this.locked = false;
    }

    /* JADX INFO: compiled from: CursorFilter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/stormvr/app/vrroom/CursorFilter$Companion;", "", "()V", "CATCH_UP", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final float alpha(float cutoffHz, float dt) {
        float tau = 1.0f / (6.2831855f * cutoffHz);
        return 1.0f / ((tau / dt) + 1.0f);
    }

    public final void apply(float[] xy, float tSec, float unit) {
        float y;
        Intrinsics.checkNotNullParameter(xy, "xy");
        float u = Math.max(unit, 0.001f);
        float x = xy[0] / u;
        float y2 = xy[1] / u;
        float s = RangesKt.coerceIn(this.strength, 0.0f, 1.0f);
        if (this.init) {
            float dt = Math.min(Math.max(tSec - this.tPrev, 0.001f), 0.1f);
            this.tPrev = tSec;
            float minC = 3.2f - (2.8f * s);
            float jitterR = (0.01f * s) + 0.0025f;
            float stopS = (s * 0.06f) + 0.085f;
            float unlockR = 1.8f * jitterR;
            float aD = alpha(3.0f, dt);
            this.vx += (((x - this.rx) / dt) - this.vx) * aD;
            this.vy += (((y2 - this.ry) / dt) - this.vy) * aD;
            this.rx = x;
            this.ry = y2;
            float speed = (float) Math.hypot(this.vx, this.vy);
            float errC = (float) Math.hypot(x - this.px, y2 - this.py);
            float fc = minC + (36.0f * speed) + (Math.max(0.0f, errC - (0.8f * jitterR)) * 900.0f);
            if (((float) Math.hypot(x - this.ax, y2 - this.ay)) > jitterR) {
                this.ax = x;
                y = y2;
                this.ay = y;
                this.aT = tSec;
                this.sx = x;
                this.sy = y;
                this.sn = 1;
            } else {
                y = y2;
                this.sx += x;
                this.sy += y;
                this.sn++;
            }
            boolean stillRaw = tSec - this.aT > stopS;
            float tx = x;
            float ty = y;
            if (stillRaw && this.sn > 2) {
                tx = this.sx / this.sn;
                ty = this.sy / this.sn;
                fc = Math.max(fc, 7.0f);
            }
            float a = alpha(fc, dt);
            float f = this.px;
            float speed2 = this.px;
            this.px = f + ((tx - speed2) * a);
            this.py += (ty - this.py) * a;
            boolean wasLocked = this.locked;
            if (this.locked) {
                if (((float) Math.hypot(this.px - this.lx, this.py - this.ly)) > unlockR || ((float) Math.hypot(x - this.lx, y - this.ly)) > 1.4f * unlockR) {
                    this.locked = false;
                }
            } else if (stillRaw && this.sn > 2 && ((float) Math.hypot(this.px - tx, this.py - ty)) < 0.5f * jitterR) {
                this.locked = true;
                this.lx = tx;
                this.ly = ty;
            }
            if (this.locked != wasLocked) {
                this.fx = this.ox;
                this.fy = this.oy;
                this.blend = 0.0f;
            }
            float dx = this.locked ? this.lx : this.px;
            float dy = this.locked ? this.ly : this.py;
            if (this.blend < 1.0f) {
                this.blend = Math.min(1.0f, this.blend + (dt / 0.06f));
                this.ox = this.fx + ((dx - this.fx) * this.blend);
                this.oy = this.fy + ((dy - this.fy) * this.blend);
            } else {
                this.ox = dx;
                this.oy = dy;
            }
            xy[0] = this.ox * u;
            xy[1] = this.oy * u;
            return;
        }
        this.init = true;
        this.tPrev = tSec;
        this.rx = x;
        this.ry = y2;
        this.vx = 0.0f;
        this.vy = 0.0f;
        this.px = x;
        this.py = y2;
        this.ax = x;
        this.ay = y2;
        this.aT = tSec;
        this.sx = x;
        this.sy = y2;
        this.sn = 1;
        this.locked = false;
        this.ox = x;
        this.oy = y2;
        this.blend = 1.0f;
    }
}
