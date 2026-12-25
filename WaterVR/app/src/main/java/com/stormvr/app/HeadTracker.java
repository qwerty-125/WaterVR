package com.stormvr.app;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeadTracker.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010#\u001a\u00020\fJ\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0014H\u0002J\u001a\u0010'\u001a\u00020%2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010(\u001a\u00020\u0006H\u0016J\u0010\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020+H\u0016J\u000e\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020\u0014J\u0006\u0010.\u001a\u00020\fJ\u0006\u0010/\u001a\u00020%R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/stormvr/app/HeadTracker;", "Landroid/hardware/SensorEventListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "displayRotation", "", "getDisplayRotation", "()I", "setDisplayRotation", "(I)V", "<set-?>", "", "hasData", "getHasData", "()Z", "orientationMode", "getOrientationMode", "setOrientationMode", "quat", "", "r", "sensor", "Landroid/hardware/Sensor;", "", "sensorEvents", "getSensorEvents", "()J", "sm", "Landroid/hardware/SensorManager;", "w", "", "x", "y", "z", "available", "matrixToQuat", "", "m", "onAccuracyChanged", "accuracy", "onSensorChanged", "e", "Landroid/hardware/SensorEvent;", "read", "out", "start", "stop", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HeadTracker implements SensorEventListener {
    private volatile int displayRotation;
    private volatile boolean hasData;
    private volatile int orientationMode;
    private final float[] quat;
    private final float[] r;
    private final Sensor sensor;
    private volatile long sensorEvents;
    private final SensorManager sm;
    private volatile float w;
    private volatile float x;
    private volatile float y;
    private volatile float z;

    public HeadTracker(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.sm = (SensorManager) systemService;
        Sensor defaultSensor = this.sm.getDefaultSensor(15);
        this.sensor = defaultSensor == null ? this.sm.getDefaultSensor(11) : defaultSensor;
        this.displayRotation = 1;
        this.r = new float[9];
        this.quat = new float[4];
        this.w = 1.0f;
    }

    public final int getOrientationMode() {
        return this.orientationMode;
    }

    public final void setOrientationMode(int i) {
        this.orientationMode = i;
    }

    public final int getDisplayRotation() {
        return this.displayRotation;
    }

    public final void setDisplayRotation(int i) {
        this.displayRotation = i;
    }

    public final boolean getHasData() {
        return this.hasData;
    }

    public final long getSensorEvents() {
        return this.sensorEvents;
    }

    public final boolean available() {
        return this.sensor != null;
    }

    public final boolean start() {
        Sensor s = this.sensor;
        if (s == null) {
            return false;
        }
        return this.sm.registerListener(this, s, 0);
    }

    public final void stop() {
        this.sm.unregisterListener(this);
    }

    public final void read(float[] out) {
        Intrinsics.checkNotNullParameter(out, "out");
        out[0] = this.w;
        out[1] = this.x;
        out[2] = this.y;
        out[3] = this.z;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        SensorManager.getRotationMatrixFromVector(this.r, e.values);
        float[] a = {this.r[0], this.r[1], this.r[2], this.r[6], this.r[7], this.r[8], -this.r[3], -this.r[4], -this.r[5]};
        boolean landscapeRight = this.orientationMode != 1;
        float[] b = new float[9];
        for (int i = 0; i < 3; i++) {
            float c0 = a[i * 3];
            float c1 = a[(i * 3) + 1];
            float c2 = a[(i * 3) + 2];
            int i2 = i * 3;
            if (landscapeRight) {
                b[i2] = c1;
                b[(i * 3) + 1] = -c0;
            } else {
                b[i2] = -c1;
                b[(i * 3) + 1] = c0;
            }
            b[(i * 3) + 2] = c2;
        }
        matrixToQuat(b);
        this.w = this.quat[0];
        this.x = this.quat[1];
        this.y = this.quat[2];
        this.z = this.quat[3];
        this.sensorEvents++;
        this.hasData = true;
    }

    private final void matrixToQuat(float[] m) {
        float qw;
        float qw2;
        float qx;
        float qy;
        float t = m[0] + m[4] + m[8];
        if (t > 0.0f) {
            float s = ((float) Math.sqrt(1.0f + t)) * 2.0f;
            qw = 0.25f * s;
            qw2 = (m[7] - m[5]) / s;
            qx = (m[2] - m[6]) / s;
            qy = (m[3] - m[1]) / s;
        } else if (m[0] > m[4] && m[0] > m[8]) {
            float s2 = ((float) Math.sqrt(((m[0] + 1.0f) - m[4]) - m[8])) * 2.0f;
            float qw3 = (m[7] - m[5]) / s2;
            float qw4 = s2 * 0.25f;
            float qx2 = m[1];
            float qy2 = (qx2 + m[3]) / s2;
            float qy3 = m[2];
            qw = qw3;
            qw2 = qw4;
            qx = qy2;
            qy = (qy3 + m[6]) / s2;
        } else if (m[4] > m[8]) {
            float s3 = ((float) Math.sqrt(((m[4] + 1.0f) - m[0]) - m[8])) * 2.0f;
            float qw5 = (m[2] - m[6]) / s3;
            float qw6 = m[1];
            float qx3 = (qw6 + m[3]) / s3;
            float qx4 = s3 * 0.25f;
            float qy4 = m[5];
            qw = qw5;
            qw2 = qx3;
            qx = qx4;
            qy = (qy4 + m[7]) / s3;
        } else {
            float qw7 = m[8];
            float s4 = ((float) Math.sqrt(((qw7 + 1.0f) - m[0]) - m[4])) * 2.0f;
            float qw8 = (m[3] - m[1]) / s4;
            float qw9 = m[2];
            float qx5 = (qw9 + m[6]) / s4;
            float qx6 = m[5];
            float qy5 = (qx6 + m[7]) / s4;
            float qy6 = s4 * 0.25f;
            qw = qw8;
            qw2 = qx5;
            qx = qy5;
            qy = qy6;
        }
        float n = (float) Math.sqrt((qw * qw) + (qw2 * qw2) + (qx * qx) + (qy * qy));
        this.quat[0] = qw / n;
        this.quat[1] = qw2 / n;
        this.quat[2] = qx / n;
        this.quat[3] = qy / n;
    }
}
