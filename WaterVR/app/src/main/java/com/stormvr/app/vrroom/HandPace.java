package com.stormvr.app.vrroom;

/** Ritmo da busca pelas mãos: sem mão à vista, procurar na velocidade cheia só gasta bateria e esquenta. */
final class HandPace {
    static final int IDLE_FPS = 10;
    static final long IDLE_AFTER_MS = 3000L;

    private HandPace() {
    }

    static int fps(int wanted, boolean saver, long msWithoutHand) {
        return saver && msWithoutHand >= IDLE_AFTER_MS ? Math.min(wanted, IDLE_FPS) : wanted;
    }
}
