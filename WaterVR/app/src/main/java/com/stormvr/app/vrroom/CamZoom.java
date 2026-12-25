package com.stormvr.app.vrroom;

import java.util.Locale;

/**
 * Zoom da imagem da câmera: só amplia ou reduz o que a câmera mostra.
 * Não altera IPD, FOV, resolução nem a distância entre as lentes.
 */
public final class CamZoom {
    public static final float MIN = 0.3f;
    public static final float MAX = 2.0f;
    public static final float DEFAULT = 1.0f;
    public static final float PRESET = 0.5f;
    public static final int STEPS = 34;
    /** Tempo, em segundos, para a imagem percorrer cerca de 63% da mudança. */
    private static final float SMOOTH_S = 0.09f;

    private CamZoom() {
    }

    /** Ajusta ao passo de 0,05 dentro dos limites; valor inválido volta ao padrão. */
    public static float clamp(float z) {
        if (Float.isNaN(z)) {
            return DEFAULT;
        }
        return Math.round(Math.max(MIN, Math.min(MAX, z)) * 20.0f) / 20.0f;
    }

    public static float step(float z, int steps) {
        return fromStep(toStep(z) + steps);
    }

    public static int toStep(float z) {
        return Math.round((clamp(z) - MIN) * 20.0f);
    }

    public static float fromStep(int s) {
        return clamp(MIN + (Math.max(0, Math.min(STEPS, s)) / 20.0f));
    }

    public static float toFrac(float z) {
        return toStep(z) / (float) STEPS;
    }

    public static float fromFrac(float f) {
        return Float.isNaN(f) ? DEFAULT : fromStep(Math.round(Math.max(0.0f, Math.min(1.0f, f)) * STEPS));
    }

    public static String label(float z) {
        return String.format(new Locale("pt", "BR"), "%.2f×", clamp(z));
    }

    /** Aproxima o zoom mostrado do escolhido, no mesmo ritmo em qualquer taxa de quadros. */
    public static float approach(float current, float target, float dtS) {
        if (dtS <= 0.0f) {
            return current;
        }
        float next = target + ((current - target) * (float) Math.exp(-dtS / SMOOTH_S));
        return Math.abs(next - target) < 0.001f ? target : next;
    }
}
