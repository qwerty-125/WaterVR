package com.stormvr.app.vrroom;

import java.util.Arrays;

/**
 * Estima a distância do obstáculo mais próximo à frente, a partir de pontos soltos que a câmera reconhece.
 * É uma estimativa: superfície lisa, vidro, pouca luz e tudo o que está fora da imagem não aparecem aqui.
 * Coordenadas em metros, com Y para cima.
 */
public final class ObstacleSense {
    /** Distâncias em centímetros oferecidas no painel; 0 = desligado. */
    static final int[] CHOICES_CM = {0, 60, 100, 150};

    static final int NONE = 0;
    static final int NEAR = 1;
    static final int BLIND = 2;

    /** Faixa de altura em relação aos olhos: deixa o chão e o teto de fora. */
    private static final float BELOW = 1.0f;
    private static final float ABOVE = 0.35f;
    private static final float MIN_DIST = 0.3f;
    private static final float MAX_DIST = 8.0f;
    private static final float HAND_GAP = 0.18f;
    private static final float ARM_GAP = 0.15f;
    /** Com menos pontos que isto, não ver nada perto não quer dizer que o caminho está livre. */
    static final int MIN_SEEN = 12;
    private static final int MIN_NEAR = 4;
    private static final float CLEAR_GAP = 0.2f;
    private static final long CLEAR_NS = 700000000L;
    /** Uma leitura só confirma a outra se forem quase seguidas. */
    private static final long CONFIRM_NS = 600000000L;
    private static final long BLIND_NS = 4000000000L;
    /** A primeira medida demora mais: a câmera ainda está abrindo. */
    private static final long START_NS = 10000000000L;
    private static final long GAP_NS = 1000000000L;
    private static final long NEAR_EVERY_NS = 4000000000L;
    private static final long BLIND_EVERY_NS = 30000000000L;

    // Usados só pela thread de desenho, entre start() e finish().
    private final float[] dist = new float[2048];
    private final float[][] hands = new float[2][];
    private int count;
    private int seen;
    private float ex;
    private float ey;
    private float ez;

    private float prev = Float.MAX_VALUE;
    private boolean near;
    private boolean measured;
    private boolean blindTold;
    private long okNs;
    private long nearNs;
    private long lastTickNs;
    private long nearToldNs = Long.MIN_VALUE / 2;
    private long blindToldNs = Long.MIN_VALUE / 2;
    private volatile float level;
    private volatile float distance = Float.MAX_VALUE;
    private volatile boolean measuring;
    private volatile int warnings;
    private int event;

    public synchronized void reset() {
        this.prev = Float.MAX_VALUE;
        this.near = false;
        this.measured = false;
        this.blindTold = false;
        this.lastTickNs = 0L;
        this.nearToldNs = Long.MIN_VALUE / 2;
        this.blindToldNs = Long.MIN_VALUE / 2;
        this.level = 0.0f;
        this.distance = Float.MAX_VALUE;
        this.measuring = false;
        this.warnings = 0;
        this.event = NONE;
    }

    /** Começa uma leitura nova na posição dos olhos. */
    void start(float x, float y, float z) {
        this.ex = x;
        this.ey = y;
        this.ez = z;
        this.count = 0;
        this.seen = 0;
        this.hands[0] = null;
        this.hands[1] = null;
    }

    /** Pontos da mão (x, y, z em sequência, pulso primeiro): ela e o antebraço não são obstáculo. */
    void hand(int i, float[] pts) {
        this.hands[i] = pts;
    }

    void add(float x, float y, float z) {
        float dy = y - this.ey;
        float d = (float) Math.hypot(x - this.ex, z - this.ez);
        if (!(d >= MIN_DIST && d <= MAX_DIST) || nearHand(x, y, z)) {
            return;
        }
        this.seen++;
        if (dy >= -BELOW && dy <= ABOVE && this.count < this.dist.length) {
            this.dist[this.count++] = d;
        }
    }

    int seen() {
        return this.seen;
    }

    private boolean nearHand(float x, float y, float z) {
        for (float[] h : this.hands) {
            if (h == null) {
                continue;
            }
            for (int k = 0; k + 2 < h.length; k += 3) {
                if (sq(x - h[k]) + sq(y - h[k + 1]) + sq(z - h[k + 2]) < HAND_GAP * HAND_GAP) {
                    return true;
                }
            }
            // Antebraço: do pulso até perto do ombro.
            float ax = this.ex - h[0];
            float ay = this.ey - 0.25f - h[1];
            float az = this.ez - h[2];
            float len = sq(ax) + sq(ay) + sq(az);
            float t = len < 1.0E-6f ? 0.0f : ((x - h[0]) * ax + (y - h[1]) * ay + (z - h[2]) * az) / len;
            t = Math.max(0.0f, Math.min(1.0f, t));
            if (sq(x - h[0] - ax * t) + sq(y - h[1] - ay * t) + sq(z - h[2] - az * t) < ARM_GAP * ARM_GAP) {
                return true;
            }
        }
        return false;
    }

    private static float sq(float v) {
        return v * v;
    }

    /** Fecha a leitura. Um ponto isolado não conta, e duas leituras seguidas precisam concordar. */
    synchronized void finish(int rangeCm, long nowNs) {
        if (rangeCm <= 0) {
            return;
        }
        if (this.seen < MIN_SEEN) {
            return;
        }
        if (nowNs - this.okNs > CONFIRM_NS) {
            this.prev = Float.MAX_VALUE;
        }
        this.okNs = nowNs;
        this.measured = true;
        this.measuring = true;
        this.blindTold = false;
        int need = Math.max(MIN_NEAR, this.seen / 40);
        float raw = Float.MAX_VALUE;
        if (this.count >= need) {
            Arrays.sort(this.dist, 0, this.count);
            raw = this.dist[need - 1];
        }
        float d = Math.max(raw, this.prev);
        this.prev = raw;
        this.distance = d;
        float range = rangeCm / 100.0f;
        if (d <= range) {
            this.nearNs = nowNs;
            this.level = Math.max(0.3f, Math.min(1.0f, 0.3f + (range - d) / (range * 0.5f) * 0.7f));
            if (!this.near) {
                this.near = true;
                this.warnings++;
                if (nowNs - this.nearToldNs >= NEAR_EVERY_NS) {
                    this.nearToldNs = nowNs;
                    this.event = NEAR;
                }
            }
        } else if (this.near) {
            if (raw <= range + CLEAR_GAP) {
                this.nearNs = nowNs;
            } else if (nowNs - this.nearNs >= CLEAR_NS) {
                this.near = false;
                this.level = 0.0f;
            }
        }
    }

    /** Chamado a cada quadro: percebe quando a câmera deixou de enxergar o suficiente. */
    synchronized void tick(int rangeCm, long nowNs) {
        boolean resumed = this.lastTickNs == 0 || nowNs - this.lastTickNs > GAP_NS;
        this.lastTickNs = nowNs;
        if (rangeCm <= 0 || resumed) {
            this.okNs = nowNs;
            if (rangeCm <= 0) {
                this.near = false;
                this.level = 0.0f;
                this.measuring = false;
                this.event = NONE;
            }
            return;
        }
        long quiet = nowNs - this.okNs;
        if (quiet > GAP_NS) {
            this.measuring = false;
        }
        if (quiet > (this.measured ? BLIND_NS : START_NS)) {
            // Chegar perto de uma parede lisa também apaga os pontos: por isso o alerta segura até aqui.
            this.near = false;
            this.level = 0.0f;
            if (!this.blindTold && nowNs - this.blindToldNs >= BLIND_EVERY_NS) {
                this.blindTold = true;
                this.blindToldNs = nowNs;
                this.event = BLIND;
            }
        }
    }

    float level() {
        return this.level;
    }

    /** Metros até o mais próximo; valor enorme = nada reconhecido. */
    float distance() {
        return this.distance;
    }

    boolean measuring() {
        return this.measuring;
    }

    int warnings() {
        return this.warnings;
    }

    synchronized int takeEvent() {
        int e = this.event;
        this.event = NONE;
        return e;
    }

    static int validCm(int cm) {
        for (int c : CHOICES_CM) {
            if (c == cm) {
                return cm;
            }
        }
        return 0;
    }
}
