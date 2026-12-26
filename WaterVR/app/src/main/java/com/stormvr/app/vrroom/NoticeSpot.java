package com.stormvr.app.vrroom;

/** Altura dos avisos na tela virtual. */
final class NoticeSpot {
    private NoticeSpot() {
    }

    /** Fica parado enquanto estiver a até {@code slack} do olhar; além disso acompanha, sem sair de {@code min}..{@code max}. */
    static float follow(float now, float gaze, float slack, float min, float max) {
        float z = Math.max(gaze - slack, Math.min(gaze + slack, now));
        return Math.min(max, Math.max(min, z));
    }
}
