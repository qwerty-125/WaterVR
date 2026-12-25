package com.stormvr.app;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.view.InputDevice;

/** Liga os sensores de movimento de um gamepad (DualSense e parecidos) à mira. Exige Android 12. */
public final class PadMotion implements SensorEventListener {
    private static final long RETRY_MS = 1500L;
    private static final long STALE_MS = 700L;

    public final MotionAim aim = new MotionAim();
    private SensorManager manager;
    private HandlerThread thread;
    private String name = "";
    private long nextTryMs;
    private long startedMs;
    private volatile long lastMs;
    private volatile int samples;

    /** Falso = nenhum controle com giroscópio e acelerômetro por perto. Pode ser chamado a cada quadro. */
    public boolean ensure() {
        long now = SystemClock.uptimeMillis();
        if (this.manager != null) {
            if (now - Math.max(this.lastMs, this.startedMs) < 3000L) {
                return true;
            }
            // Os sensores pararam de responder: o controle desligou ou dormiu.
            stop();
        }
        if (now < this.nextTryMs) {
            return false;
        }
        this.nextTryMs = now + RETRY_MS;
        InputDevice d = find();
        if (d == null) {
            return false;
        }
        try {
            SensorManager m = d.getSensorManager();
            this.aim.reset();
            this.samples = 0;
            this.thread = new HandlerThread("pad-motion");
            this.thread.start();
            Handler h = new Handler(this.thread.getLooper());
            boolean ok = m.registerListener(this, m.getDefaultSensor(Sensor.TYPE_ACCELEROMETER), SensorManager.SENSOR_DELAY_GAME, h)
                    & m.registerListener(this, m.getDefaultSensor(Sensor.TYPE_GYROSCOPE), SensorManager.SENSOR_DELAY_GAME, h);
            this.manager = m;
            this.name = d.getName();
            this.startedMs = now;
            this.lastMs = 0L;
            Log.i("VRRoom", "mira do controle: " + this.name + (ok ? " ligado" : " recusou os sensores"));
            if (!ok) {
                stop();
            }
            return ok;
        } catch (Throwable t) {
            Log.w("VRRoom", "mira do controle", t);
            stop();
            return false;
        }
    }

    public static InputDevice find() {
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        for (int id : InputDevice.getDeviceIds()) {
            InputDevice d = InputDevice.getDevice(id);
            if (GamepadMap.isGamepad(d)) {
                SensorManager m = d.getSensorManager();
                if (m.getDefaultSensor(Sensor.TYPE_GYROSCOPE) != null && m.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) != null) {
                    return d;
                }
            }
        }
        return null;
    }

    public void stop() {
        if (this.manager != null) {
            try {
                this.manager.unregisterListener(this);
            } catch (Throwable ignored) {
                // Controle já desligado.
            }
            this.manager = null;
        }
        if (this.thread != null) {
            this.thread.quitSafely();
            this.thread = null;
        }
    }

    /** Há leitura recente e a inclinação já foi medida. */
    public boolean active() {
        return this.manager != null && this.aim.ready() && SystemClock.uptimeMillis() - this.lastMs < STALE_MS;
    }

    public int takeSamples() {
        int n = this.samples;
        this.samples = 0;
        return n;
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        this.lastMs = SystemClock.uptimeMillis();
        if (e.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            this.aim.accel(e.values[0], e.values[1], e.values[2]);
        } else if (e.sensor.getType() == Sensor.TYPE_GYROSCOPE) {
            this.samples++;
            this.aim.gyro(e.values[0], e.values[1], e.values[2], e.timestamp);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}
