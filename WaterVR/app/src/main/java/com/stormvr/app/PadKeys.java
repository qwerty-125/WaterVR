package com.stormvr.app;

/** Função de cada botão do controle na Sala VR, enquanto ele aponta os lasers. */
public final class PadKeys {
    public static final int COUNT = 8;
    static final String[] NAMES = {"A  /  ✕", "B  /  ○", "X  /  □", "Y  /  △", "L1  /  LB", "R1  /  RB", "L3  (apertar o analógico esquerdo)", "R3  (apertar o analógico direito)"};
    static final String[] NORMAL = {"nada com o teclado fechado", "voltar a página do Navegador", "recarregar a página", "recentrar a tela", "rolar para cima", "rolar para baixo", "abrir o teclado", "abrir o teclado"};

    public static final int DEFAULT = 0;
    public static final int NOTHING = 1;
    public static final int RECENTER = 2;
    public static final int SEE_THROUGH = 3;
    public static final int HOME = 4;
    public static final int BACK = 5;
    public static final int KEYBOARD = 6;
    public static final int VOICE = 7;
    public static final int SCROLL_UP = 8;
    public static final int SCROLL_DOWN = 9;
    public static final int RELOAD = 10;
    public static final int CLICK_LEFT = 11;
    public static final int CLICK_RIGHT = 12;
    public static final String[] ACTIONS = {"Padrão", "Nada", "Recentrar a tela", "Visão real", "Abrir o VR Home", "Voltar", "Abrir o teclado", "Falar para digitar",
            "Rolar para cima", "Rolar para baixo", "Recarregar a página", "Clicar com o laser esquerdo", "Clicar com o laser direito"};
    static final String[] HINTS = {"", "", "traz a tela para a frente", "liga e desliga a câmera", "", "volta a página ou sai para o VR Home", "",
            "abre o teclado e já começa a ouvir; precisa de uma das opções de voz do painel da Sala VR", "", "", "", "segure para arrastar", "segure para arrastar"};

    private PadKeys() {
    }

    /** Botão pelo código do Android; -1 para os que têm função fixa. */
    public static int button(int keyCode) {
        switch (keyCode) {
            case 96:
                return 0;
            case 97:
                return 1;
            case 99:
                return 2;
            case 100:
                return 3;
            case 102:
                return 4;
            case 103:
                return 5;
            case 106:
                return 6;
            case 107:
                return 7;
            default:
                return -1;
        }
    }

    static int valid(int action) {
        return action >= 0 && action < ACTIONS.length ? action : DEFAULT;
    }

    /** Com o teclado aberto os botões digitam. Só a voz continua valendo, menos no A e no B, que apertam a tecla e fecham o teclado. */
    public static boolean applies(int button, int action, boolean keyboard) {
        return action != DEFAULT && (!keyboard || action == VOICE && button > 1);
    }

    static String label(int button, int action) {
        return action == DEFAULT ? "Padrão: " + NORMAL[button] : ACTIONS[action];
    }
}
