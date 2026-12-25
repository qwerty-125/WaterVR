package com.stormvr.app.vrroom;

/** Protetores de luz: um segura o branco forte, o outro diminui o azul. */
final class EyeCare {
    static final int GLARE = LensTune.COUNT;
    static final int BLUE = LensTune.COUNT + 1;
    /** Nível de HeadSteady, na mesma lista do Conforto visual. */
    static final int STEADY = LensTune.COUNT + 2;
    static final int ITEMS = LensTune.COUNT + 3;

    static final String[] LEVELS = {"Desligado", "Suave", "Médio", "Forte"};
    static final String[] TITLES = {"Protetor contra luz intensa", "Protetor contra luz azul", "Firmeza da sala"};
    static final String[] GLARE_HINTS = {"imagem original", "branco 25% mais fraco", "branco 45% mais fraco", "branco 65% mais fraco"};
    static final String[] BLUE_HINTS = {"cores originais", "20% menos azul", "40% menos azul", "65% menos azul, tela alaranjada"};
    /** Compressão c / (1 + a * brilho): o branco cai muito e as partes escuras quase não mudam. */
    private static final float[] GLARE_A = {0.0f, 0.333f, 0.818f, 1.857f};
    private static final float[] GREEN = {1.0f, 0.95f, 0.88f, 0.76f};
    private static final float[] BLUE_GAIN = {1.0f, 0.80f, 0.60f, 0.35f};

    private EyeCare() {
    }

    static int level(int v) {
        return Math.max(0, Math.min(LEVELS.length - 1, v));
    }

    static float glare(int level) {
        return GLARE_A[level(level)];
    }

    static float green(int level) {
        return GREEN[level(level)];
    }

    static float blue(int level) {
        return BLUE_GAIN[level(level)];
    }
}
