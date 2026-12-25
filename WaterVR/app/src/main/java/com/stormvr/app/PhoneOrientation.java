package com.stormvr.app;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PhoneOrientation.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010!\u001a\u00020\nJ\u001a\u0010\"\u001a\u00020#2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020(H\u0016J\u0006\u0010)\u001a\u00020#J\u0006\u0010*\u001a\u00020\nJ\u0006\u0010+\u001a\u00020#R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\tR\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u001e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\t¨\u0006,"}, d2 = {"Lcom/stormvr/app/PhoneOrientation;", "Landroid/hardware/SensorEventListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "<set-?>", "", "fHoriz", "getFHoriz", "()F", "", "hasData", "getHasData", "()Z", "haveRef", "pitch", "getPitch", "psi0", "psiRaw", "getPsiRaw", "psiRef", "getPsiRef", "r", "", "recenterReq", "roll", "getRoll", "sensor", "Landroid/hardware/Sensor;", "sm", "Landroid/hardware/SensorManager;", "yaw", "getYaw", "available", "onAccuracyChanged", "", "accuracy", "", "onSensorChanged", "e", "Landroid/hardware/SensorEvent;", "recenter", "start", "stop", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PhoneOrientation implements SensorEventListener {
    private volatile float fHoriz;
    private volatile boolean hasData;
    private boolean haveRef;
    private volatile float pitch;
    private float psi0;
    private volatile float psiRaw;
    private volatile float psiRef;
    private final float[] r;
    private volatile boolean recenterReq;
    private volatile float roll;
    private final Sensor sensor;
    private final SensorManager sm;
    private volatile float yaw;

    public PhoneOrientation(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.sm = (SensorManager) systemService;
        Sensor defaultSensor = this.sm.getDefaultSensor(15);
        this.sensor = defaultSensor == null ? this.sm.getDefaultSensor(11) : defaultSensor;
        this.r = new float[9];
    }

    public final float getYaw() {
        return this.yaw;
    }

    public final float getPitch() {
        return this.pitch;
    }

    public final float getRoll() {
        return this.roll;
    }

    public final boolean getHasData() {
        return this.hasData;
    }

    public final float getPsiRaw() {
        return this.psiRaw;
    }

    public final float getPsiRef() {
        return this.psiRef;
    }

    public final float getFHoriz() {
        return this.fHoriz;
    }

    public final boolean available() {
        return this.sensor != null;
    }

    public final boolean start() {
        return this.sensor != null && this.sm.registerListener(this, this.sensor, 0);
    }

    public final void stop() {
        this.sm.unregisterListener(this);
    }

    public final void recenter() {
        this.recenterReq = true;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent e) {
        float degrees;
        Intrinsics.checkNotNullParameter(e, "e");
        SensorManager.getRotationMatrixFromVector(this.r, e.values);
        float fx = this.r[1];
        float fy = this.r[4];
        float fz = this.r[7];
        float psi = (float) Math.toDegrees((float) Math.atan2(fy, fx));
        if (!this.haveRef || this.recenterReq) {
            this.psi0 = psi;
            this.haveRef = true;
            this.recenterReq = false;
        }
        this.psiRaw = psi;
        this.psiRef = this.psi0;
        float y = psi - this.psi0;
        while (y > 180.0f) {
            y -= 360.0f;
        }
        while (y < -180.0f) {
            y += 360.0f;
        }
        this.yaw = y;
        this.pitch = (float) Math.toDegrees((float) Math.asin(RangesKt.coerceIn(fz, -1.0f, 1.0f)));
        float len = (float) Math.sqrt((fx * fx) + (fy * fy));
        this.fHoriz = len;
        if (len > 0.001f) {
            float r0x = fy / len;
            float r0y = (-fx) / len;
            degrees = (float) Math.toDegrees((float) Math.atan2(this.r[6], (this.r[0] * r0x) + (this.r[3] * r0y)));
        } else {
            degrees = 0.0f;
        }
        this.roll = degrees;
        this.hasData = true;
    }
}
