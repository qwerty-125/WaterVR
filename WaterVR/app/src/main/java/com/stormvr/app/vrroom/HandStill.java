package com.stormvr.app.vrroom;

/** Mão parada não precisa de tantas leituras. Qualquer movimento, pinça ou mão que aparece ou some volta à velocidade cheia. */
final class HandStill {
    static final int FPS = 15;
    static final long AFTER_NS = 1500000000L;
    /** Acima do tremor natural da mão e do ruído da câmera. */
    static final float MOVE_M = 0.015f;
    /** Pulso e pontas dos dedos: a mão também se mexe sem sair do lugar. */
    private static final int[] WATCH = {0, 4, 8, 12, 16, 20};

    private final float[][] anchor = new float[2][WATCH.length * 3];
    private final boolean[] had = new boolean[2];
    private long since;
    private boolean started;

    void reset() {
        this.started = false;
        this.had[0] = false;
        this.had[1] = false;
    }

    /** pts = pontos de cada mão em metros. Devolve se todas as mãos à vista estão paradas há tempo bastante. */
    boolean tick(boolean[] valid, float[][] pts, boolean busy, long nowNs) {
        boolean moved = busy || !this.started;
        for (int h = 0; h < 2; h++) {
            if (valid[h] != this.had[h] || valid[h] && far(this.anchor[h], pts[h])) {
                moved = true;
            }
        }
        if (moved) {
            this.started = true;
            this.since = nowNs;
            for (int h = 0; h < 2; h++) {
                this.had[h] = valid[h];
                for (int i = 0; valid[h] && i < WATCH.length; i++) {
                    System.arraycopy(pts[h], WATCH[i] * 3, this.anchor[h], i * 3, 3);
                }
            }
        }
        return (valid[0] || valid[1]) && nowNs - this.since >= AFTER_NS;
    }

    static int fps(int wanted, boolean on, boolean still) {
        return on && still ? Math.min(wanted, FPS) : wanted;
    }

    private static boolean far(float[] anchor, float[] p) {
        for (int i = 0; i < WATCH.length; i++) {
            float x = p[WATCH[i] * 3] - anchor[i * 3];
            float y = p[WATCH[i] * 3 + 1] - anchor[i * 3 + 1];
            float z = p[WATCH[i] * 3 + 2] - anchor[i * 3 + 2];
            if (!(x * x + y * y + z * z <= MOVE_M * MOVE_M)) {
                return true;
            }
        }
        return false;
    }
}
