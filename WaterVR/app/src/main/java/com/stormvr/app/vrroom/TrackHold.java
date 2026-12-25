package com.stormvr.app.vrroom;

/** Regras do que fazer quando o rastreamento some por alguns instantes. */
public final class TrackHold {
    /** Até aqui sem posição nova é só soluço da câmera: a previsão segue normal. */
    static final long FADE_START_NS = 120000000L;
    /** Daqui em diante a previsão é zero: a cabeça fica no último ponto medido. */
    static final long FADE_END_NS = 200000000L;
    private static final float MAX_AHEAD_S = 0.11f;

    // Um relógio por mão: a mão visível não pode manter viva a que sumiu.
    private final long[] lastSeenNs = new long[2];

    public void seen(int hand, long nowNs) {
        this.lastSeenNs[hand] = nowNs;
    }

    public boolean expired(int hand, long nowNs, long holdNs) {
        return nowNs - this.lastSeenNs[hand] > holdNs;
    }

    /** Quantos segundos à frente prever a posição, dado o tempo desde a última medida e o atraso da câmera. */
    public static float aheadSec(long sinceNs, long cameraLatNs) {
        float ahead = (sinceNs / 1.0E9f) + ((cameraLatNs / 1.0E9f) * 0.8f);
        ahead = Math.max(0.0f, Math.min(MAX_AHEAD_S, ahead));
        if (sinceNs <= FADE_START_NS) {
            return ahead;
        }
        if (sinceNs >= FADE_END_NS) {
            return 0.0f;
        }
        return ahead * ((FADE_END_NS - sinceNs) / (float) (FADE_END_NS - FADE_START_NS));
    }

    /** A última posição ainda vale como ponto de partida para recentrar? */
    public static boolean fresh(long sinceNs) {
        return sinceNs < FADE_END_NS;
    }
}
