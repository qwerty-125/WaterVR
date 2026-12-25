package com.stormvr.app.vrroom;

/** Conjuntos prontos de ajustes de desempenho da Sala VR. */
public final class PerfProfile {
    public static final int CUSTOM = -1;
    static final PerfProfile[] ALL = {
        new PerfProfile("Economia", "imagem mais suave, mãos mais lentas e menos trabalho para o celular", 60, 70, 15, true, true),
        new PerfProfile("Equilibrado", "recomendado para o dia a dia", 60, 90, 30, false, true),
        new PerfProfile("Desempenho", "o máximo da tela e nitidez total; esquenta mais", 120, 100, 45, false, false),
    };

    final String name;
    final String hint;
    final int fps;
    final int res;
    final int handFps;
    final boolean light;
    final boolean sustain;

    private PerfProfile(String name, String hint, int fps, int res, int handFps, boolean light, boolean sustain) {
        this.name = name;
        this.hint = hint;
        this.fps = fps;
        this.res = res;
        this.handFps = handFps;
        this.light = light;
        this.sustain = sustain;
    }

    /** Maior passo de FPS que a tela aguenta sem passar do que o perfil pede. */
    int fpsFor(float maxHz, int[] steps) {
        int best = steps[0];
        for (int s : steps) {
            if (s <= this.fps && s <= maxHz + 0.5f) {
                best = s;
            }
        }
        return best;
    }

    /** Não mexe na proteção de calor: só o usuário a desliga. */
    void applyTo(VrState st, float maxHz, int[] steps) {
        st.setFpsLimit(fpsFor(maxHz, steps));
        st.setResScale(this.res);
        st.setHandMaxFps(this.handFps);
        st.setSustain(this.sustain);
        st.lightTrack = this.light;
    }

    static int match(int fps, int res, int handFps, boolean light, boolean sustain, float maxHz, int[] steps) {
        for (int i = 0; i < ALL.length; i++) {
            PerfProfile p = ALL[i];
            if (p.fpsFor(maxHz, steps) == fps && p.res == res && p.handFps == handFps && p.light == light && p.sustain == sustain) {
                return i;
            }
        }
        return CUSTOM;
    }
}
