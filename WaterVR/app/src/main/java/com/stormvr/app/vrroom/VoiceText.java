package com.stormvr.app.vrroom;

import java.util.List;
import java.util.Locale;

/** Regras de texto da digitação por voz. */
final class VoiceText {
    private static final int MAX = 1000;

    private VoiceText() {
    }

    /** Primeira frase não vazia, em uma linha só: uma quebra de linha enviaria a mensagem sozinha. */
    static String pick(List<String> results) {
        if (results == null) {
            return "";
        }
        for (String r : results) {
            String t = r == null ? "" : r.replaceAll("[\\p{Cntrl}\\s]+", " ").trim();
            if (!t.isEmpty()) {
                return t.length() > MAX ? t.substring(0, t.offsetByCodePoints(0, t.codePointCount(0, MAX))) : t;
            }
        }
        return "";
    }

    /** No endereço o espaço só entra entre frases; no resto fica no fim, pronto para continuar. */
    static String join(String said, boolean url, CharSequence before) {
        if (!url) {
            return said + " ";
        }
        int n = before.length();
        return n > 0 && before.charAt(n - 1) != ' ' ? " " + said : said;
    }

    static final int TYPE = 0;
    static final int ENTER = 1;
    static final int ERASE = 2;

    /** Sem teclas, confirmar e apagar também são falados. Só vale a palavra sozinha. */
    static int command(String said) {
        switch (said.toLowerCase(Locale.ROOT).replaceAll("[\\p{Punct}\\s]+", "")) {
            case "enter":
                return ENTER;
            case "apagar":
                return ERASE;
            default:
                return TYPE;
        }
    }

    /** Códigos de android.speech.SpeechRecognizer. */
    static String error(int code) {
        switch (code) {
            case 1:
            case 2:
            case 4:
            case 11:
                return "Sem resposta do serviço de voz. Confira a internet.";
            case 3:
                return "O microfone não respondeu.";
            case 6:
            case 7:
                return "Não entendi nada. Toque no microfone e fale de novo.";
            case 8:
            case 10:
                return "Serviço de voz ocupado. Tente de novo em instantes.";
            case 9:
                return "Sem permissão do microfone. Ligue de novo a opção de voz no painel da Sala VR.";
            case 12:
            case 13:
                return "Este celular não tem reconhecimento de voz no idioma escolhido.";
            default:
                return "A voz falhou (código " + code + ").";
        }
    }
}
