package com.stormvr.app.vrroom;

/** Classifica cada sumiço de mão pelo último lugar em que a câmera a viu. Coordenadas de 0 a 1, com 0 no alto e à esquerda. */
final class HandLoss {
    static final int BOTTOM = 0;
    static final int SIDE = 1;
    static final int TOP = 2;
    static final int DARK = 3;
    static final int FAST = 4;
    static final int IN_VIEW = 5;
    static final int KINDS = 6;
    /** Posição extra da cópia: quantas voltaram logo. */
    static final int SHORT = 6;

    static final long SHORT_NS = 1000000000L;
    private static final float EDGE = 0.03f;
    /** A mão pode ter cruzado a borda entre duas leituras. */
    private static final float AHEAD_S = 0.12f;
    private static final float FAST_PER_S = 1.5f;
    static final float DARK_LUMA = 45.0f;

    private final float[][] box = new float[2][4];
    private final float[][] vel = new float[2][2];
    private final long[] seenNs = new long[2];
    private final boolean[] lost = new boolean[2];
    private final int[] counts = new int[KINDS + 1];

    synchronized void seen(int hand, float x0, float y0, float x1, float y1, long nowNs) {
        long gap = nowNs - this.seenNs[hand];
        if (this.lost[hand] && gap < SHORT_NS) {
            this.counts[SHORT]++;
        }
        float[] b = this.box[hand];
        float[] v = this.vel[hand];
        if (!this.lost[hand] && this.seenNs[hand] != 0 && gap > 0 && gap < 500000000L) {
            float dt = gap / 1.0E9f;
            v[0] = ((x0 + x1) - (b[0] + b[2])) * 0.5f / dt;
            v[1] = ((y0 + y1) - (b[1] + b[3])) * 0.5f / dt;
        } else {
            v[0] = 0.0f;
            v[1] = 0.0f;
        }
        b[0] = x0;
        b[1] = y0;
        b[2] = x1;
        b[3] = y1;
        this.seenNs[hand] = nowNs;
        this.lost[hand] = false;
    }

    synchronized void lost(int hand, float luma) {
        if (this.lost[hand] || this.seenNs[hand] == 0) {
            return;
        }
        this.lost[hand] = true;
        this.counts[kind(this.box[hand], this.vel[hand], luma)]++;
    }

    /** Pelo último lugar visto, a mão estava saindo da imagem? */
    synchronized boolean atEdge(int hand) {
        return this.seenNs[hand] != 0 && kind(this.box[hand], this.vel[hand], -1.0f) <= TOP;
    }

    static int kind(float[] b, float[] v, float luma) {
        float dx = v[0] * AHEAD_S;
        float dy = v[1] * AHEAD_S;
        float bottom = Math.max(b[3], b[3] + dy) - (1.0f - EDGE);
        float top = EDGE - Math.min(b[1], b[1] + dy);
        float side = Math.max(EDGE - Math.min(b[0], b[0] + dx), Math.max(b[2], b[2] + dx) - (1.0f - EDGE));
        float most = Math.max(bottom, Math.max(top, side));
        if (most >= 0.0f) {
            return most == bottom ? BOTTOM : most == side ? SIDE : TOP;
        }
        if (luma >= 0.0f && luma < DARK_LUMA) {
            return DARK;
        }
        return Math.hypot(v[0], v[1]) > FAST_PER_S ? FAST : IN_VIEW;
    }

    synchronized int[] snapshot() {
        return this.counts.clone();
    }

    /** Brilho médio de 0 a 255 por amostragem; -1 = sem imagem. */
    static float luma(byte[] y, int w, int h, int row) {
        if (w <= 0 || h <= 0) {
            return -1.0f;
        }
        long sum = 0;
        int n = 0;
        for (int r = h / 32; r < h; r += Math.max(1, h / 16)) {
            for (int c = w / 32; c < w; c += Math.max(1, w / 16)) {
                int i = (r * row) + c;
                if (i < y.length) {
                    sum += y[i] & 255;
                    n++;
                }
            }
        }
        return n == 0 ? -1.0f : (float) sum / n;
    }
}
