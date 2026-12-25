package com.stormvr.app;

import android.content.Context;
import android.os.Build;
import android.os.CombinedVibration;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.InputDevice;

/** Leva a vibração do jogo do PC para o controle. */
public final class PadRumble {
    public static final int OFF = 0;
    public static final int PAD = 1;
    public static final int PAD_OR_PHONE = 2;
    static final String[] NAMES = {"Desligada", "No controle", "No controle ou no celular"};
    /** O PC manda parar; isto só limita o estrago se essa mensagem se perder. */
    private static final long MAX_MS = 60000L;

    private PadRumble() {
    }

    /** Força do PC (16 bits sem sinal) para a escala do Android. */
    static int amplitude(short motor) {
        int v = motor & 0xffff;
        return v == 0 ? 0 : Math.max(1, v >> 8);
    }

    /** Falso = nenhum aparelho com vibração para usar. */
    public static synchronized boolean play(Context ctx, int mode, short low, short high, long ms) {
        int l = amplitude(low);
        int h = amplitude(high);
        if (l == 0 && h == 0) {
            stop(ctx);
            return true;
        }
        if (mode == OFF) {
            return false;
        }
        long time = ms > 0 ? Math.min(ms, MAX_MS) : MAX_MS;
        boolean done = false;
        try {
            for (int id : InputDevice.getDeviceIds()) {
                InputDevice d = InputDevice.getDevice(id);
                if (GamepadMap.isGamepad(d)) {
                    done |= playOn(d, l, h, time);
                }
            }
            if (!done && mode == PAD_OR_PHONE) {
                Vibrator v = (Vibrator) ctx.getSystemService(Context.VIBRATOR_SERVICE);
                done = one(v, Math.max(l, h), time);
            }
        } catch (Throwable ignored) {
            // Controle desligado no meio da chamada: a vibração não pode derrubar a transmissão.
        }
        return done;
    }

    private static boolean playOn(InputDevice d, int l, int h, long time) {
        if (Build.VERSION.SDK_INT >= 31) {
            VibratorManager m = d.getVibratorManager();
            int[] ids = m.getVibratorIds();
            if (ids.length >= 2) {
                CombinedVibration.ParallelCombination c = CombinedVibration.startParallel();
                if (l > 0) {
                    c.addVibrator(ids[0], VibrationEffect.createOneShot(time, l));
                }
                if (h > 0) {
                    c.addVibrator(ids[1], VibrationEffect.createOneShot(time, h));
                }
                m.vibrate(c.combine());
                return true;
            }
        }
        return one(d.getVibrator(), Math.max(l, h), time);
    }

    private static boolean one(Vibrator v, int amp, long time) {
        if (v == null || !v.hasVibrator()) {
            return false;
        }
        v.vibrate(VibrationEffect.createOneShot(time, v.hasAmplitudeControl() ? amp : VibrationEffect.DEFAULT_AMPLITUDE));
        return true;
    }

    public static synchronized void stop(Context ctx) {
        try {
            for (int id : InputDevice.getDeviceIds()) {
                InputDevice d = InputDevice.getDevice(id);
                if (!GamepadMap.isGamepad(d)) {
                    continue;
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    d.getVibratorManager().cancel();
                } else {
                    d.getVibrator().cancel();
                }
            }
            Vibrator v = (Vibrator) ctx.getSystemService(Context.VIBRATOR_SERVICE);
            if (v != null) {
                v.cancel();
            }
        } catch (Throwable ignored) {
            // Sem aparelho para parar.
        }
    }
}
