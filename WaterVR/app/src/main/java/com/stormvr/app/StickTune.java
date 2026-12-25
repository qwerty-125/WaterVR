package com.stormvr.app;

/** Zona morta dos analógicos: quanto ele pode sair do centro, sozinho, sem virar movimento. */
public final class StickTune {
    /** Porcentagens oferecidas. */
    static final int[] CHOICES = {5, 12, 20, 30, 40};
    static final int DEFAULT_PCT = 12;
    /** Fora da zona morta a saída começa aqui: é o mínimo que a mira da sala reconhece. */
    private static final float START = 0.12f;

    private StickTune() {
    }

    /** Valor tratado de um eixo; other é o outro eixo do mesmo analógico. */
    static float axis(float v, float other, int pct) {
        if (pct == DEFAULT_PCT) {
            // Comportamento original, eixo por eixo.
            return Math.abs(v) >= START ? clamp(v) : 0.0f;
        }
        float m = (float) Math.hypot(v, other);
        float zone = pct / 100.0f;
        if (m <= zone) {
            return 0.0f;
        }
        float t = Math.min(1.0f, (m - zone) / (1.0f - zone));
        return clamp(v / m * (START + (1.0f - START) * t));
    }

    private static float clamp(float v) {
        return Math.max(-1.0f, Math.min(1.0f, v));
    }

    static int valid(int pct) {
        for (int c : CHOICES) {
            if (c == pct) {
                return pct;
            }
        }
        return DEFAULT_PCT;
    }

    /** Menor opção com folga sobre o desvio medido com o analógico solto; -1 = desvio grande demais. */
    static int suggest(float drift) {
        for (int c : CHOICES) {
            if (drift * 100.0f + 3.0f <= c) {
                return c;
            }
        }
        return -1;
    }

    static String label(int pct) {
        return pct + "%" + (pct == DEFAULT_PCT ? " (padrão)" : "");
    }
}
