package com.stormvr.app.vrroom;

/** Ajuste fino do perfil do visor Cardboard para as lentes que a pessoa realmente usa. */
final class LensTune {
    static final int SEPARATION = 0;
    static final int SIZE = 1;
    static final int CURVE = 2;
    static final int HEIGHT = 3;
    static final int COUNT = 4;

    static final String[] NAMES = {"Distância das imagens", "Tamanho da imagem", "Curvatura das linhas", "Altura da imagem"};
    /** Além desta faixa os olhos teriam de divergir ou cruzar demais. */
    static final int SEP_MIN = 54;
    static final int SEP_MAX = 74;
    static final int CURVE_DEFAULT = 70;

    /** Diferença, em mm, para a distância entre lentes do perfil. */
    int sepMm;
    int sizePct = 100;
    int curvePct = CURVE_DEFAULT;
    /** Positivo sobe a imagem. */
    int heightMm;

    void reset() {
        this.sepMm = 0;
        this.sizePct = 100;
        this.curvePct = CURVE_DEFAULT;
        this.heightMm = 0;
    }

    int separation(float viewerMm) {
        return clamp(Math.round(viewerMm) + this.sepMm, SEP_MIN, SEP_MAX);
    }

    void setSeparation(int mm, float viewerMm) {
        this.sepMm = clamp(mm, SEP_MIN, SEP_MAX) - Math.round(viewerMm);
    }

    void step(int item, int dir, float viewerMm) {
        switch (item) {
            case SEPARATION:
                setSeparation(separation(viewerMm) + dir, viewerMm);
                break;
            case SIZE:
                this.sizePct = clamp(this.sizePct + dir * 5, 70, 130);
                break;
            case CURVE:
                this.curvePct = clamp(this.curvePct + dir * 10, 0, 120);
                break;
            case HEIGHT:
                this.heightMm = clamp(this.heightMm + dir, -10, 10);
                break;
            default:
                break;
        }
    }

    String value(int item, float viewerMm) {
        switch (item) {
            case SEPARATION:
                return separation(viewerMm) + " mm";
            case SIZE:
                return this.sizePct + "%";
            case CURVE:
                return this.curvePct + "%";
            default:
                return (this.heightMm > 0 ? "+" : "") + this.heightMm + " mm";
        }
    }

    /** eyeY = altura do centro da lente a partir da borda de baixo da tela, em metros. */
    CardboardViewer.Params apply(CardboardViewer.Params p, float eyeY) {
        float[] k = p.getK().clone();
        for (int i = 0; i < k.length; i++) {
            k[i] *= this.curvePct / 100.0f;
        }
        float sep = this.sepMm == 0 ? p.getInterLens() : separation(p.getInterLens() * 1000.0f) / 1000.0f;
        // Alinhamento 0 mede a partir da borda de baixo, com os 3 mm de moldura que o perfil desconta.
        return new CardboardViewer.Params(p.getRaw(), p.getVendor(), p.getModel(), p.getScreenToLens() * this.sizePct / 100.0f,
                sep, p.getFovDeg(), 0, eyeY + 0.003f + this.heightMm / 1000.0f, k);
    }

    private static int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
}
