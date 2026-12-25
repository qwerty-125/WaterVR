package com.stormvr.app.vrroom;

/** No VR Home vale o botão em que a pinça começou: a mira quase sempre escorrega enquanto os dedos se fecham. */
final class HomePress {
    /** Afastar a mira mais que isto (em px da tela de 1600 x 900) desiste do clique. */
    static final float SLACK_PX = 200.0f;

    private boolean on;
    private float x;
    private float y;

    void down(float x, float y) {
        this.on = true;
        this.x = x;
        this.y = y;
    }

    /** Verdadeiro enquanto o ponto ainda conta como o lugar do aperto. */
    boolean holds(float x, float y) {
        if (this.on && Math.hypot(x - this.x, y - this.y) > SLACK_PX) {
            this.on = false;
        }
        return this.on;
    }

    void end() {
        this.on = false;
    }

    float x() {
        return this.x;
    }

    float y() {
        return this.y;
    }
}
