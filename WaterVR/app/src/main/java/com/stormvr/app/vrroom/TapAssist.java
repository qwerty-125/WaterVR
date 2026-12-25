package com.stormvr.app.vrroom;

/** Fora do VR Home: separa a pinça lenta ou que escorregou de uma rolagem ou de um toque longo de verdade. */
final class TapAssist {
    /** Afastar a mira mais que isto (em px da tela de 1600 x 900) vira rolagem. */
    static final float SLACK_PX = 90.0f;
    /** Antes de o Android contar o toque longo. */
    static final long CANCEL_MS = 350;
    static final long CLICK_MS = 900;

    static final int PASS = 0;
    static final int HOLD = 1;
    /** Suspende o toque para não virar toque longo; o clique ainda pode vir. */
    static final int CANCEL = 2;
    /** Refaz o aperto no ponto inicial e depois entrega o evento. */
    static final int RESTART = 3;
    /** Solta no ponto inicial. */
    static final int CLICK = 4;
    /** Refaz o aperto e solta no ponto inicial. */
    static final int RESTART_CLICK = 5;

    private boolean on;
    private boolean cancelled;
    private long t0;
    private float x;
    private float y;

    void down(float x, float y, long now) {
        this.on = true;
        this.cancelled = false;
        this.x = x;
        this.y = y;
        this.t0 = now;
    }

    int move(float x, float y, long now) {
        if (!this.on) {
            return PASS;
        }
        double d = Math.hypot(x - this.x, y - this.y);
        if (d > SLACK_PX) {
            return release();
        }
        int what = tick(now);
        return what == PASS ? HOLD : what;
    }

    /** Com a mira congelada não chega movimento nenhum, então o tempo precisa ser conferido à parte. */
    int tick(long now) {
        if (!this.on) {
            return PASS;
        }
        long t = now - this.t0;
        if (t >= CLICK_MS) {
            return release();
        }
        if (t >= CANCEL_MS && !this.cancelled) {
            this.cancelled = true;
            return CANCEL;
        }
        return PASS;
    }

    int up(float x, float y, long now) {
        if (!this.on) {
            return PASS;
        }
        if (Math.hypot(x - this.x, y - this.y) > SLACK_PX) {
            return release();
        }
        boolean again = this.cancelled;
        this.on = false;
        this.cancelled = false;
        return again ? RESTART_CLICK : CLICK;
    }

    /** Desiste do clique, por exemplo quando a segunda mão entra. */
    int release() {
        boolean again = this.on && this.cancelled;
        this.on = false;
        this.cancelled = false;
        return again ? RESTART : PASS;
    }

    float x() {
        return this.x;
    }

    float y() {
        return this.y;
    }
}
