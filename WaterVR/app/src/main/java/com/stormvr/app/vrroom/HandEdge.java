package com.stormvr.app.vrroom;

/** Regras para a mão que está só em parte dentro da imagem. Pontos de 0 a 1; fora disso o modelo está adivinhando. */
final class HandEdge {
    /** Tempo máximo que a pinça fica como estava com os dedos fora da imagem. */
    static final long PINCH_NS = 1000000000L;
    /** Quanto esperar pela volta da mão que sumiu pela borda. */
    static final long HOLD_NS = 500000000L;
    private static final float OPEN = 1.0f;
    private static final int MIN_PAIRS = 3;

    private final long[] outSince = new long[2];
    private final boolean[] out = new boolean[2];

    static boolean outside(float[] n2d, int p) {
        float x = n2d[p * 2];
        float y = n2d[(p * 2) + 1];
        return !(x >= 0.0f && x <= 1.0f && y >= 0.0f && y <= 1.0f);
    }

    /** Polegar ou indicador fora: a distância entre eles não é medida, é palpite. */
    static boolean pinchOut(float[] n2d) {
        return outside(n2d, 4) || outside(n2d, 8);
    }

    static boolean partial(float[] n2d) {
        for (int p = 0; p < 21; p++) {
            if (outside(n2d, p)) {
                return true;
            }
        }
        return false;
    }

    /** Quais pares da palma servem para medir a distância da mão; se sobrarem poucos, usa todos. */
    static boolean[] palmPairs(float[] n2d, int[] pairs) {
        boolean[] use = new boolean[pairs.length / 2];
        int n = 0;
        for (int i = 0; i < use.length; i++) {
            use[i] = !outside(n2d, pairs[i * 2]) && !outside(n2d, pairs[(i * 2) + 1]);
            n += use[i] ? 1 : 0;
        }
        if (n < MIN_PAIRS) {
            java.util.Arrays.fill(use, true);
        }
        return use;
    }

    /** Abertura da pinça a usar: a medida, ou a última boa enquanto os dedos estão fora. */
    float ratio(int hand, boolean pinchOut, float measured, float last, long nowNs) {
        if (!pinchOut) {
            this.out[hand] = false;
            return measured;
        }
        if (!this.out[hand]) {
            this.out[hand] = true;
            this.outSince[hand] = nowNs;
        }
        return nowNs - this.outSince[hand] < PINCH_NS ? last : OPEN;
    }

    void reset(int hand) {
        this.out[hand] = false;
    }

    static long hold(long baseNs, boolean atEdge) {
        return atEdge ? Math.max(baseNs, HOLD_NS) : baseNs;
    }
}
