package com.stormvr.app.vrroom;

/** Gestos configuráveis: uma pose parada por um instante dispara a ação escolhida, uma vez por pose. */
final class HandGesture {
    static final int NONE = -1;
    static final int VICTORY = 0;
    static final int THUMB_UP = 1;
    static final int HORNS = 2;
    static final int COUNT = 3;
    static final String[] NAMES = {"✌  Dois dedos (V)", "👍  Polegar para cima", "🤘  Indicador e mindinho"};

    static final int DO_NOTHING = 0;
    static final int RECENTER = 1;
    static final int SEE_THROUGH = 2;
    static final int HOME = 3;
    static final int BACK = 4;
    static final int KEYBOARD = 5;
    static final String[] ACTIONS = {"Nada", "Recentrar a tela", "Visão real", "Abrir o VR Home", "Voltar", "Teclado"};

    static final long HOLD_MS = 700L;
    /** A câmera pode errar um quadro sem que a pessoa tenha mexido a mão. */
    static final long GAP_MS = 150L;
    static final long REARM_MS = 500L;

    private int pose = NONE;
    private long since;
    private long lastSeen;
    private boolean fired;

    void reset() {
        this.pose = NONE;
        this.fired = false;
    }

    /** Devolve o gesto no instante em que ele completa o tempo parado; nos outros quadros, NONE. */
    int tick(int seen, long nowMs) {
        if (seen != NONE && seen == this.pose) {
            this.lastSeen = nowMs;
        } else if (nowMs - this.lastSeen >= (this.fired ? REARM_MS : GAP_MS) || this.pose == NONE) {
            this.pose = seen;
            this.since = nowMs;
            this.lastSeen = nowMs;
            this.fired = false;
        }
        if (this.pose != NONE && seen == this.pose && !this.fired && nowMs - this.since >= HOLD_MS) {
            this.fired = true;
            return this.pose;
        }
        return NONE;
    }

    /** p = 21 pontos da mão em metros, com z para cima. */
    static int classify(float[] p) {
        float size = dist(p, 9, 0);
        if (!(size > 0.03f)) {
            return NONE;
        }
        // 1 = esticado, -1 = dobrado, 0 = em dúvida.
        int index = finger(p, 5);
        int middle = finger(p, 9);
        int ring = finger(p, 13);
        int pinky = finger(p, 17);
        if (index == 1 && middle == 1 && ring == -1 && pinky == -1) {
            return up(p, 0, 9) > 0.5f && dist(p, 8, 12) > 0.35f * size ? VICTORY : NONE;
        }
        if (index == 1 && middle == -1 && ring == -1 && pinky == 1) {
            return up(p, 0, 9) > 0.5f ? HORNS : NONE;
        }
        if (index == -1 && middle == -1 && ring == -1 && pinky == -1) {
            return up(p, 2, 4) > 0.7f && dist(p, 4, 5) > 0.5f * size ? THUMB_UP : NONE;
        }
        return NONE;
    }

    private static int finger(float[] p, int base) {
        float reach = dist(p, base + 3, 0) / Math.max(dist(p, base + 1, 0), 1.0E-4f);
        return reach > 1.15f ? 1 : reach < 0.95f ? -1 : 0;
    }

    /** 1 = de a até b aponta reto para cima. */
    private static float up(float[] p, int a, int b) {
        return (p[b * 3 + 2] - p[a * 3 + 2]) / Math.max(dist(p, a, b), 1.0E-4f);
    }

    private static float dist(float[] p, int a, int b) {
        float x = p[a * 3] - p[b * 3];
        float y = p[a * 3 + 1] - p[b * 3 + 1];
        float z = p[a * 3 + 2] - p[b * 3 + 2];
        return (float) Math.sqrt(x * x + y * y + z * z);
    }
}
