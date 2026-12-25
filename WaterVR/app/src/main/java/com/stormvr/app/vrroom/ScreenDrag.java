package com.stormvr.app.vrroom;

/**
 * Arraste da tela com uma mira medida na própria tela (analógicos). Ler essa mira como ângulo na sala realimenta:
 * a tela anda, a mira anda junto e empurra a tela de novo.
 */
final class ScreenDrag {
    private ScreenDrag() {
    }

    /** Graus que a tela gira para acompanhar a mira, que andou delta metros nela. */
    static float degrees(float delta, float distance) {
        return (float) Math.toDegrees(Math.atan2(delta, Math.max(distance, 0.5f)));
    }
}
