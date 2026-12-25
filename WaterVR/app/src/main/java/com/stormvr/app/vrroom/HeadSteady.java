package com.stormvr.app.vrroom;

/**
 * Tira o tremor da posição da cabeça. A posição mostrada segue a medida devagar, mas nunca se afasta mais que o limite
 * do nível: parada, a sala não treme; andando, o atraso é de poucos milímetros. A rotação não passa por aqui.
 */
final class HeadSteady {
    static final String[] LEVELS = {"Desligada", "Leve", "Média", "Forte"};
    static final String[] HINTS = {"posição original", "atraso máximo de 3 mm", "atraso máximo de 6 mm", "atraso máximo de 10 mm"};
    private static final float[] LIMIT_M = {0.0f, 0.003f, 0.006f, 0.010f};
    private static final float TAU_S = 0.25f;
    private static final long GAP_NS = 500000000L;
    /** Só mede o tremor com a cabeça quase no lugar. */
    private static final float STILL_M = 0.015f;
    private static final float STILL_TAU_S = 0.3f;
    private static final int MIN_FRAMES = 60;

    private final float[] out = new float[3];
    private final float[] slow = new float[3];
    private final float[][] in = new float[2][3];
    private final float[][] shown = new float[2][3];
    private long lastNs;
    private int frames;
    private int level;
    private double shakeIn;
    private double shakeOut;
    private int shakeN;
    private volatile float shakeMm = -1.0f;
    private volatile int cutPct;

    static int level(int v) {
        return Math.max(0, Math.min(LEVELS.length - 1, v));
    }

    void reset() {
        this.frames = 0;
    }

    /** Devolve a posição a mostrar; o vetor é reaproveitado a cada chamada. */
    float[] apply(float[] p, int wanted, boolean fresh, long nowNs) {
        int lv = level(wanted);
        if (lv != this.level) {
            this.level = lv;
            this.shakeN = 0;
            this.shakeIn = 0.0;
            this.shakeOut = 0.0;
        }
        long gap = nowNs - this.lastNs;
        this.lastNs = nowNs;
        if (this.frames == 0 || gap < 0 || gap > GAP_NS) {
            this.frames = 0;
            System.arraycopy(p, 0, this.out, 0, 3);
            System.arraycopy(p, 0, this.slow, 0, 3);
        }
        float dt = gap / 1.0E9f;
        float limit = LIMIT_M[lv];
        if (this.frames > 0) {
            float follow = 1.0f - (float) Math.exp(-dt / TAU_S);
            float drift = 1.0f - (float) Math.exp(-dt / STILL_TAU_S);
            float d2 = 0.0f;
            for (int k = 0; k < 3; k++) {
                this.out[k] += (p[k] - this.out[k]) * follow;
                this.slow[k] += (p[k] - this.slow[k]) * drift;
                float e = p[k] - this.out[k];
                d2 += e * e;
            }
            float d = (float) Math.sqrt(d2);
            if (!(d <= limit)) {
                float keep = limit > 0.0f ? limit / d : 0.0f;
                for (int k = 0; k < 3; k++) {
                    this.out[k] = p[k] - ((p[k] - this.out[k]) * keep);
                }
            }
        }
        measure(p, fresh);
        return this.out;
    }

    private void measure(float[] p, boolean fresh) {
        if (!fresh) {
            this.frames = Math.min(this.frames, 1);
        }
        if (this.frames >= 2 && dist(p, this.slow) < STILL_M) {
            this.shakeIn += bend(p, this.in);
            this.shakeOut += bend(this.out, this.shown);
            if (++this.shakeN >= MIN_FRAMES) {
                this.shakeMm = (float) (this.shakeIn / this.shakeN * 1000.0);
                this.cutPct = this.level == 0 || this.shakeIn <= 0.0 ? 0 : (int) Math.round(Math.max(0.0, 100.0 * (1.0 - (this.shakeOut / this.shakeIn))));
            }
        }
        push(p, this.in);
        push(this.out, this.shown);
        this.frames = Math.min(this.frames + 1, 1000);
    }

    /** Tremor médio por quadro com a cabeça parada, em milímetros; -1 = ainda sem medida. */
    float shakeMm() {
        return this.shakeMm;
    }

    /** Quanto do tremor o filtro tira. */
    int cutPct() {
        return this.cutPct;
    }

    /** Mudança de direção entre três quadros: movimento contínuo dá quase zero, tremor não. */
    private static double bend(float[] p, float[][] h) {
        double s = 0.0;
        for (int k = 0; k < 3; k++) {
            double b = (p[k] - (2.0 * h[0][k])) + h[1][k];
            s += b * b;
        }
        return Math.sqrt(s);
    }

    private static void push(float[] p, float[][] h) {
        System.arraycopy(h[0], 0, h[1], 0, 3);
        System.arraycopy(p, 0, h[0], 0, 3);
    }

    private static float dist(float[] a, float[] b) {
        return (float) Math.sqrt(((a[0] - b[0]) * (a[0] - b[0])) + ((a[1] - b[1]) * (a[1] - b[1])) + ((a[2] - b[2]) * (a[2] - b[2])));
    }
}
