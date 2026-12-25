package com.stormvr.app;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HeadExtras.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\fH\u0002J\u000e\u0010'\u001a\u00020(2\u0006\u0010&\u001a\u00020)J\u0006\u0010*\u001a\u00020\u0006J\u001a\u0010+\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020(2\u0006\u00100\u001a\u000201H\u0016J\u0006\u00102\u001a\u00020(J\u0006\u00103\u001a\u00020(J\u0006\u00104\u001a\u00020(J\u000e\u00105\u001a\u00020(2\u0006\u00106\u001a\u000207R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u001e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010\u001a\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\u0014R\u000e\u0010 \u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/stormvr/app/HeadExtras;", "Landroid/hardware/SensorEventListener;", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)V", "active", "", "getActive", "()Z", "baro", "Landroid/hardware/Sensor;", "baroGain", "", "getBaroGain", "()F", "setBaroGain", "(F)V", "baroOn", "getBaroOn", "setBaroOn", "(Z)V", "<set-?>", "drop", "getDrop", "lean", "getLean", "leanMaxM", "getLeanMaxM", "setLeanMaxM", "leanOn", "getLeanOn", "setLeanOn", "p0", "pFilt", "running", "sm", "Landroid/hardware/SensorManager;", "alt", "p", "apply", "", "Lcom/stormvr/app/Prefs;", "hasBarometer", "onAccuracyChanged", "sensor", "accuracy", "", "onSensorChanged", "e", "Landroid/hardware/SensorEvent;", "recenter", "start", "stop", "updateLean", "q", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HeadExtras implements SensorEventListener {
    private final Sensor baro;
    private volatile float baroGain;
    private volatile boolean baroOn;
    private volatile float drop;
    private volatile float lean;
    private volatile float leanMaxM;
    private volatile boolean leanOn;
    private float p0;
    private float pFilt;
    private boolean running;
    private final SensorManager sm;

    public HeadExtras(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Object systemService = ctx.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.sm = (SensorManager) systemService;
        this.baro = this.sm.getDefaultSensor(6);
        this.leanMaxM = 0.2f;
        this.baroGain = 1.0f;
        this.pFilt = Float.NaN;
        this.p0 = Float.NaN;
    }

    public final boolean getLeanOn() {
        return this.leanOn;
    }

    public final void setLeanOn(boolean z) {
        this.leanOn = z;
    }

    public final float getLeanMaxM() {
        return this.leanMaxM;
    }

    public final void setLeanMaxM(float f) {
        this.leanMaxM = f;
    }

    public final boolean getBaroOn() {
        return this.baroOn;
    }

    public final void setBaroOn(boolean z) {
        this.baroOn = z;
    }

    public final float getBaroGain() {
        return this.baroGain;
    }

    public final void setBaroGain(float f) {
        this.baroGain = f;
    }

    public final float getLean() {
        return this.lean;
    }

    public final float getDrop() {
        return this.drop;
    }

    public final boolean hasBarometer() {
        return this.baro != null;
    }

    public final boolean getActive() {
        return this.leanOn || this.baroOn;
    }

    public final void apply(Prefs p) {
        Intrinsics.checkNotNullParameter(p, "p");
        this.leanOn = p.getLeanOn();
        this.leanMaxM = p.getLeanCm() / 100.0f;
        this.baroOn = p.getBaroOn();
        this.baroGain = p.getBaroGain();
        if (this.baroOn) {
            start();
        } else if (this.running) {
            stop();
        }
        if (!this.leanOn) {
            this.lean = 0.0f;
        }
        if (!this.baroOn) {
            this.drop = 0.0f;
        }
    }

    public final synchronized void start() {
        Sensor b = this.baro;
        if (b == null) {
            return;
        }
        if (this.running) {
            return;
        }
        this.running = this.sm.registerListener(this, b, 1);
    }

    public final synchronized void stop() {
        if (this.running) {
            this.sm.unregisterListener(this);
        }
        this.running = false;
    }

    public final void recenter() {
        this.p0 = this.pFilt;
        this.drop = 0.0f;
    }

    public final void updateLean(float[] q) {
        Intrinsics.checkNotNullParameter(q, "q");
        if (!this.leanOn) {
            this.lean = 0.0f;
            return;
        }
        float w = q[0];
        float x = q[1];
        float y = q[2];
        float z = q[3];
        float ry = ((x * y) + (w * z)) * 2.0f;
        float rollRight = (float) Math.toDegrees((float) Math.asin(RangesKt.coerceIn(-ry, -1.0f, 1.0f)));
        float m = RangesKt.coerceIn((Math.abs(rollRight) - 4.0f) / (30.0f - 4.0f), 0.0f, 1.0f);
        float target = (rollRight < 0.0f ? -m : m) * this.leanMaxM;
        this.lean += (target - this.lean) * 0.25f;
    }

    private final float alt(float p) {
        return (1.0f - ((float) Math.pow(p / 1013.25f, 0.1903f))) * 44330.0f;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        float p = e.values[0];
        this.pFilt = Float.isNaN(this.pFilt) ? p : this.pFilt + ((p - this.pFilt) * 0.2f);
        if (Float.isNaN(this.p0)) {
            this.p0 = this.pFilt;
        }
        float d = alt(this.pFilt) - alt(this.p0);
        if (Math.abs(d) < 0.07f) {
            this.p0 += (this.pFilt - this.p0) * 0.0015f;
        }
        float d2 = d * this.baroGain;
        float d3 = 0.0f;
        if (Math.abs(d2) >= 0.03f) {
            d3 = d2 - (d2 > 0.0f ? 0.03f : -0.03f);
        }
        float target = RangesKt.coerceIn(d3, -0.9f, 0.3f);
        this.drop += (target - this.drop) * 0.35f;
    }
}
