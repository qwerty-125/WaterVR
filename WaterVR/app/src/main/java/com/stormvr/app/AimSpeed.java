package com.stormvr.app;

/** Velocidade com que os analógicos movem os lasers da sala, de -1 a 1 em 100%. */
public final class AimSpeed {
    public static final int MIN = 10;
    public static final int MAX = 300;
    public static final int STEP = 5;
    public static final int DEFAULT = 100;
    private static final float START = 0.12f;
    /** Na velocidade fixa não existe "bem devagar": um desvio pequeno do analógico não pode disparar o laser. */
    private static final float FIXED_START = 0.25f;
    /** Metade do máximo da progressiva, para 100% servir nos dois modos. */
    private static final float FIXED = 0.5f;

    private AimSpeed() {
    }

    /** Um toque em − ou +. */
    public static int step(int pct, int dir) {
        return valid(pct + dir * STEP * 2);
    }

    public static int valid(int pct) {
        int p = Math.round(pct / (float) STEP) * STEP;
        return Math.max(MIN, Math.min(MAX, p));
    }

    /** Velocidade de um eixo; other é o outro eixo do mesmo analógico. */
    public static float axis(float v, float other, int pct, boolean fixed) {
        float k = pct / 100.0f;
        if (fixed) {
            float m = (float) Math.hypot(v, other);
            return m < FIXED_START ? 0.0f : v / m * FIXED * k;
        }
        if (Math.abs(v) < START) {
            return 0.0f;
        }
        float d = (Math.signum(v) * (Math.abs(v) - START)) / 0.88f;
        return Math.abs(d) * d * k;
    }
}
