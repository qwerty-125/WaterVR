package com.stormvr.app.vrroom;

/**
 * Limite de área: compara a posição medida pela câmera com o ponto em que a pessoa entrou na sala.
 * Não enxerga paredes nem objetos, só o quanto ela se afastou.
 */
public final class SafeArea {
    /** Raios em centímetros oferecidos no painel; 0 = desligado. */
    static final int[] CHOICES_CM = {0, 50, 100, 150, 200, 300};
    static final int DEFAULT_CM = 150;

    static final int NONE = 0;
    static final int NEAR = 1;
    static final int OUT = 2;
    static final int BACK = 3;
    static final int LOST = 4;

    /** Sensibilidade: porcentagem do raio em que o aviso começa. Quanto menor, mais cedo avisa. */
    static final int[] WARN_PCT = {40, 55, 70, 80, 90};
    static final String[] WARN_NAMES = {"Muito alta", "Alta", "Média", "Baixa", "Muito baixa"};
    static final int DEFAULT_WARN = 70;
    /** Precisa voltar este tanto para dentro do ponto de aviso para ele poder tocar de novo. */
    private static final float REARM_GAP = 0.1f;
    private static final long LOST_NS = 3000000000L;
    /** A primeira medida demora mais: a câmera ainda está abrindo. */
    private static final long START_NS = 8000000000L;
    private static final long GAP_NS = 1000000000L;

    private boolean hasCenter;
    private float cx;
    private float cy;
    private int stage;
    private long lastNs;
    private long lastTickNs;
    private boolean lostTold;
    private volatile float level;
    private volatile int event;

    /** Entrou na sala: o centro será a próxima posição medida. */
    public synchronized void reset() {
        this.hasCenter = false;
        this.stage = NONE;
        this.lostTold = false;
        this.lastTickNs = 0L;
        this.level = 0.0f;
        this.event = NONE;
    }

    /** Nova posição medida, em metros no plano do chão. */
    public synchronized void moved(float x, float y, int radiusCm, int warnPct, long nowNs) {
        this.lastNs = nowNs;
        this.lostTold = false;
        if (!this.hasCenter) {
            this.cx = x;
            this.cy = y;
            this.hasCenter = true;
        }
        if (radiusCm <= 0) {
            this.level = 0.0f;
            this.stage = NONE;
            return;
        }
        float d = (float) Math.hypot(x - this.cx, y - this.cy) / (radiusCm / 100.0f);
        float warnAt = warnPct / 100.0f;
        this.level = Math.max(0.0f, Math.min(1.0f, (d - warnAt) / (1.0f - warnAt)));
        if (d >= 1.0f) {
            if (this.stage != OUT) {
                this.stage = OUT;
                this.event = OUT;
            }
        } else if (d >= warnAt) {
            if (this.stage == NONE) {
                this.stage = NEAR;
                this.event = NEAR;
            }
        } else if (d <= warnAt - REARM_GAP && this.stage != NONE) {
            this.event = this.stage == OUT ? BACK : NONE;
            this.stage = NONE;
        }
    }

    /** Chamado a cada quadro: percebe quando a câmera não mede a posição. Raio 0 = limite desligado ou em pausa. */
    public synchronized void tick(int radiusCm, long nowNs) {
        boolean resumed = this.lastTickNs == 0 || nowNs - this.lastTickNs > GAP_NS;
        this.lastTickNs = nowNs;
        if (radiusCm <= 0) {
            this.level = 0.0f;
            this.stage = NONE;
            this.event = NONE;
        }
        if (radiusCm <= 0 || resumed) {
            this.lastNs = nowNs;
            return;
        }
        if (!this.lostTold && nowNs - this.lastNs > (this.hasCenter ? LOST_NS : START_NS)) {
            this.lostTold = true;
            this.level = 0.0f;
            this.stage = NONE;
            this.event = LOST;
        }
    }

    /** 0 = longe do limite; 1 = no limite ou fora dele. */
    public float level() {
        return this.level;
    }

    /** Entrega o último aviso uma única vez. */
    public synchronized int takeEvent() {
        int e = this.event;
        this.event = NONE;
        return e;
    }

    /** Índice da sensibilidade mais próxima do valor salvo. */
    static int warnIndex(int pct) {
        int best = 0;
        for (int i = 1; i < WARN_PCT.length; i++) {
            if (Math.abs(WARN_PCT[i] - pct) < Math.abs(WARN_PCT[best] - pct)) {
                best = i;
            }
        }
        return best;
    }

    /** Explica a sensibilidade em distância real para o raio escolhido. */
    static String warnHint(int radiusCm, int pct) {
        int cm = Math.round(radiusCm * (100 - pct) / 100.0f);
        return radiusCm <= 0 ? "limite desligado" : "avisa a " + cm + " cm do limite";
    }

    static String label(int cm) {
        return cm <= 0 ? "Desligado" : String.format(java.util.Locale.ROOT, "%d,%d m", cm / 100, (cm % 100) / 10);
    }
}
