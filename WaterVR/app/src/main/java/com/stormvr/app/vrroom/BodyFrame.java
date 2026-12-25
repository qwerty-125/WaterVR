package com.stormvr.app.vrroom;

/** Esquerda, direita e frente do corpo e da tela. A frente da sala não serve: a pessoa pode estar virada para outro lado. */
final class BodyFrame {
    /** Tela mais longe que isto do olhar, ao entrar, fica fora de vista. */
    static final float LOST_DEG = 45.0f;
    private float fx;
    private float fy = 1.0f;

    /** Olhar no plano do chão. Olhando quase reto para cima ou para baixo, vale o último lado conhecido. */
    void look(float gx, float gy) {
        float m = (float) Math.hypot(gx, gy);
        if (m >= 0.2f) {
            this.fx = gx / m;
            this.fy = gy / m;
        }
    }

    float x(float side, float ahead) {
        return this.fy * side + this.fx * ahead;
    }

    float y(float side, float ahead) {
        return -this.fx * side + this.fy * ahead;
    }

    /** Componente para a direita da tela, com a tela girada az graus para a direita da frente da sala. */
    static float screenX(float dx, float dy, float az) {
        double r = Math.toRadians(az);
        return (float) (dx * Math.cos(r) - dy * Math.sin(r));
    }

    /** Componente para dentro da tela. */
    static float screenY(float dx, float dy, float az) {
        double r = Math.toRadians(az);
        return (float) (dx * Math.sin(r) + dy * Math.cos(r));
    }

    static boolean lost(float az) {
        return Math.abs(az) > LOST_DEG;
    }
}
