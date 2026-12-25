package com.stormvr.app.vrroom;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Junta uma amostra por segundo da Sala VR e transforma tudo em um resumo com causa e solução. */
final class DiagLog {
    static final int INFO = 0;
    static final int OK = 1;
    static final int WARN = 2;
    static final int BAD = 3;

    /** Os primeiros segundos não contam: câmera, modelo das mãos e telas ainda estão carregando. */
    static final int WARMUP = 5;
    /** Tempo que o modelo das mãos pode levar para carregar sem virar problema. */
    static final int HANDS_LOAD = 20;
    /** Com menos que isto o resumo não representa a sessão. */
    static final int MIN_SECONDS = 15;

    static final class Item {
        final int status;
        final String title;
        final String value;
        final String tip;

        Item(int status, String title, String value, String tip) {
            this.status = status;
            this.title = title;
            this.value = value;
            this.tip = tip;
        }
    }

    static final class Sample {
        /** -1 = não medido neste modo. */
        int fps = -1;
        int fpsTarget;
        boolean camWanted;
        boolean camTracking;
        /** Nome do motivo no ARCore; "NONE" = iniciando ou reiniciando. */
        String camFail = "";
        boolean handsWanted;
        /** 0 desligado, 1 carregando, 2 procurando, 3 vendo a mão. */
        int handState;
        int handFps;
        int handTarget;
        /** Contagem acumulada de HandLoss; null = não medido. */
        int[] handLoss;
        boolean handsRest;
        boolean handsStill;
        float shakeMm = -1.0f;
        int shakeCut;
        boolean handsPartial;
        /** -1 desligado, 0 sem enxergar o bastante, 1 medindo. */
        int obstacle = -1;
        boolean obstDepth;
        float obstM;
        int obstWarnings;
        float tempC;
        /** 0 = sem Wi-Fi. */
        int rssi;
        boolean heatPaused;
        boolean heatLimited;
        /** Ver ThermalGovernor.getCause(). */
        int heatCause;
        /** -1 = Modo PC desligado. */
        float pcRate = -1.0f;
        int pcTarget;
    }

    private int seconds;
    private long fpsSum;
    private long targetSum;
    private int fpsN;
    private int fpsMin;
    private int drops;
    private int camN;
    private int camOk;
    private final int[] camFails = new int[FAILS.length];

    private static final String[] FAILS = {"NONE", "INSUFFICIENT_LIGHT", "EXCESSIVE_MOTION", "INSUFFICIENT_FEATURES", "CAMERA_UNAVAILABLE", ""};
    private static final String[] FAIL_NAMES = {"iniciando", "pouca luz", "movimento rápido", "poucos detalhes na imagem", "câmera ocupada por outro app", "motivo desconhecido"};
    private static final String[] FAIL_TIPS = {
        "A câmera demorou para começar ou foi reiniciada (Visão real e perfil Economia fazem isso). Ao entrar, olhe devagar para os lados.",
        "Acenda mais luzes no cômodo.",
        "Vire a cabeça mais devagar.",
        "Evite ficar de frente para parede lisa: a câmera precisa de móveis, quadros ou objetos.",
        "Feche chamadas de vídeo e outros apps que usam a câmera.",
        "Aumente a luz, deixe a lente livre e evite apontar para parede lisa."};
    private int obstN;
    private int obstOk;
    private boolean obstDepth;
    private float obstMin = Float.MAX_VALUE;
    private int obstWarnings;
    private int presses;
    private int pressesHit;
    private int homePresses;
    private int homeClicks;
    private int handsN;
    private int handsReady;
    private int handsSeen;
    private long handFpsSum;
    private long handTargetSum;
    private int restN;
    private int stillN;
    private float shakeMm = -1.0f;
    private int shakeCut;
    private int partialN;
    private int[] lossFirst;
    private int[] lossLast;
    private float tempFirst;
    private float tempMax;
    private long rssiSum;
    private int rssiN;
    private int rssiMin;
    private int pausedS;
    private int limitedS;
    private final int[] causeS = new int[4];
    private static final String[] CAUSES = {"", "superfície do aparelho quente", "previsão de calor do Android", "bateria quente"};
    private double pcSum;
    private long pcTargetSum;
    private int pcN;

    void add(Sample s) {
        this.seconds++;
        if (s.tempC > 0.0f) {
            if (this.tempFirst == 0.0f) {
                this.tempFirst = s.tempC;
            }
            this.tempMax = Math.max(this.tempMax, s.tempC);
        }
        if (s.rssi < 0) {
            this.rssiMin = this.rssiN == 0 ? s.rssi : Math.min(this.rssiMin, s.rssi);
            this.rssiSum += s.rssi;
            this.rssiN++;
        }
        if (s.heatPaused) {
            this.pausedS++;
        }
        if (s.heatLimited) {
            this.limitedS++;
            this.causeS[s.heatCause & 3]++;
        }
        if (this.seconds <= WARMUP) {
            return;
        }
        if (s.fps >= 0 && s.fpsTarget > 0) {
            this.fpsMin = this.fpsN == 0 ? s.fps : Math.min(this.fpsMin, s.fps);
            this.fpsSum += s.fps;
            this.targetSum += s.fpsTarget;
            this.fpsN++;
            if (s.fps < s.fpsTarget * 0.7f) {
                this.drops++;
            }
        }
        if (s.camWanted && !s.heatPaused) {
            this.camN++;
            if (s.camTracking) {
                this.camOk++;
            } else {
                int f = FAILS.length - 1;
                for (int i = 0; i < f; i++) {
                    if (FAILS[i].equals(s.camFail)) {
                        f = i;
                    }
                }
                this.camFails[f]++;
            }
        }
        if (s.obstacle >= 0) {
            this.obstN++;
            this.obstDepth = s.obstDepth;
            this.obstWarnings = s.obstWarnings;
            if (s.obstacle > 0) {
                this.obstOk++;
                this.obstMin = Math.min(this.obstMin, s.obstM);
            }
        }
        if (s.handLoss != null) {
            if (this.lossFirst == null) {
                this.lossFirst = s.handLoss;
            }
            this.lossLast = s.handLoss;
        }
        if (s.shakeMm >= 0.0f) {
            this.shakeMm = s.shakeMm;
            this.shakeCut = s.shakeCut;
        }
        if (s.handsRest) {
            this.restN++;
        } else if (s.handsWanted && !s.heatPaused) {
            this.handsN++;
            if (s.handState >= 2) {
                this.handsReady++;
                this.handFpsSum += s.handFps;
                this.handTargetSum += s.handTarget;
                if (s.handState >= 3) {
                    this.handsSeen++;
                    if (s.handsPartial) {
                        this.partialN++;
                    }
                    if (s.handsStill) {
                        this.stillN++;
                    }
                }
            }
        }
        if (s.pcRate >= 0.0f && s.pcTarget > 0) {
            this.pcSum += s.pcRate;
            this.pcTargetSum += s.pcTarget;
            this.pcN++;
        }
    }

    /** Pinça, gatilho ou clique que começou; hit = a mira estava em algum alvo. */
    void press(boolean hit) {
        this.presses++;
        if (hit) {
            this.pressesHit++;
        }
    }

    void homePress() {
        this.homePresses++;
    }

    void homeClick() {
        this.homeClicks++;
    }

    int seconds() {
        return this.seconds;
    }

    boolean enough() {
        return this.seconds >= MIN_SECONDS;
    }

    List<Item> report() {
        List<Item> out = new ArrayList<>();
        if (this.fpsN > 0) {
            float avg = (float) this.fpsSum / this.fpsN;
            float target = (float) this.targetSum / this.fpsN;
            int dropPct = pct(this.drops, this.fpsN);
            int st = avg < target * 0.7f ? BAD : avg < target * 0.9f || dropPct >= 10 ? WARN : OK;
            out.add(new Item(st, "Fluidez (FPS)", String.format(Locale.ROOT, "média %.0f de %.0f, mínimo %d, quedas em %d%% do tempo", avg, target, this.fpsMin, dropPct),
                    st == OK ? "" : "Em Desempenho, escolha um perfil mais leve ou diminua a resolução."));
        }
        if (this.camN > 0) {
            int p = pct(this.camOk, this.camN);
            int st = p < 80 ? BAD : p < 95 ? WARN : OK;
            StringBuilder v = new StringBuilder("medindo em " + p + "% do tempo");
            int top = 0;
            for (int i = 0; i < this.camFails.length; i++) {
                if (this.camFails[i] > 0) {
                    v.append(v.indexOf("sem medir") < 0 ? "; sem medir: " : ", ").append(time(this.camFails[i])).append(' ').append(FAIL_NAMES[i]);
                }
                if (this.camFails[i] > this.camFails[top]) {
                    top = i;
                }
            }
            out.add(new Item(st, "Posição pela câmera", v.toString(),
                    st == OK ? "" : FAIL_TIPS[top] + " Sem medição, o Limite de área não avisa."));
        }
        if (this.shakeMm >= 0.0f) {
            out.add(new Item(INFO, "Tremor da posição", String.format(Locale.ROOT, "%.1f mm por quadro com a cabeça parada", this.shakeMm).replace('.', ',')
                    + (this.shakeCut > 0 ? "; a Firmeza da sala tira " + this.shakeCut + "%" : ""), ""));
        }
        if (this.obstN > 0) {
            int p = pct(this.obstOk, this.obstN);
            String v = "medindo em " + p + "% do tempo por " + (this.obstDepth ? "profundidade" : "pontos da câmera")
                    + (this.obstMin < 100.0f ? String.format(Locale.ROOT, ", mais perto a %.1f m", this.obstMin).replace('.', ',') : "")
                    + ", " + this.obstWarnings + (this.obstWarnings == 1 ? " aviso" : " avisos");
            int st = p < 50 ? BAD : p < 80 ? WARN : OK;
            out.add(new Item(st, "Obstáculos", v, st == OK ? "" : "A câmera reconheceu poucos detalhes: acenda mais luzes e não confie no aviso perto de parede lisa."));
        }
        if (this.restN > 0) {
            out.add(new Item(INFO, "Mãos em descanso", pct(this.restN, this.restN + this.handsN) + "% do tempo, com o controle em uso", ""));
        }
        if (this.handsN > 0) {
            if (this.handsReady == 0) {
                boolean late = this.handsN + WARMUP > HANDS_LOAD;
                out.add(new Item(late ? BAD : INFO, "Mãos", "o rastreamento não chegou a iniciar",
                        late ? "Saia e entre na sala. Se repetir, reabra o app com internet: o modelo das mãos pode não ter sido baixado." : ""));
            } else {
                float avg = (float) this.handFpsSum / this.handsReady;
                float target = (float) this.handTargetSum / this.handsReady;
                int st = avg < target * 0.35f ? BAD : avg < target * 0.6f ? WARN : OK;
                out.add(new Item(st, "Mãos", String.format(Locale.ROOT, "%.0f leituras/s de %.0f, mão visível em %d%% do tempo", avg, target, pct(this.handsSeen, this.handsReady)),
                        st == OK ? "" : "Ligue o modo leve ou use uma mão só: o celular não está dando conta das leituras."));
            }
        }
        if (this.partialN > 0) {
            out.add(new Item(INFO, "Mão na borda", pct(this.partialN, this.handsSeen) + "% do tempo com mão à vista, com parte dela fora da imagem", ""));
        }
        if (this.stillN > 0) {
            out.add(new Item(INFO, "Mãos paradas", pct(this.stillN, this.handsSeen) + "% do tempo com mão à vista, com menos leituras", ""));
        }
        Item loss = handLossItem();
        if (loss != null) {
            out.add(loss);
        }
        if (this.presses + this.homePresses > 0) {
            boolean lost = this.homePresses >= 3 && this.homeClicks * 2 < this.homePresses;
            boolean miss = this.presses >= 5 && this.pressesHit * 2 < this.presses;
            String v = this.presses + (this.presses == 1 ? " aperto, " : " apertos, ") + this.pressesHit + " com a mira em algo; no VR Home, "
                    + this.homeClicks + " de " + this.homePresses + " acionaram um botão";
            out.add(new Item(lost || miss ? WARN : OK, "Cliques", v,
                    miss ? "Muitas pinças começaram fora da tela: espere o laser aparecer sobre o botão antes de fechar os dedos."
                            : lost ? "Aponte para o meio do botão, espere ele ficar azul e só então feche os dedos." : ""));
        } else if (this.handsSeen > 0) {
            out.add(new Item(INFO, "Cliques", "nenhuma pinça reconhecida", "Encoste bem o polegar no indicador, com a mão inteira à vista da câmera e boa luz."));
        }
        if (this.tempMax > 0.0f) {
            // Calor que segurou o app em metade da sessão é problema, mesmo sem temperatura extrema.
            int st = this.tempMax >= 44.0f || this.limitedS * 2 >= this.seconds ? BAD : this.tempMax >= 41.5f ? WARN : OK;
            String v = String.format(Locale.ROOT, "bateria de %.1f a %.1f °C", this.tempFirst, this.tempMax);
            if (this.limitedS > 0) {
                v += ", FPS e mãos limitados por " + time(this.limitedS);
                int top = 1;
                for (int i = 2; i < this.causeS.length; i++) {
                    if (this.causeS[i] > this.causeS[top]) {
                        top = i;
                    }
                }
                if (this.causeS[top] > 0) {
                    v += " (" + CAUSES[top] + ")";
                }
            }
            if (this.pausedS > 0) {
                v += ", câmera pausada por " + time(this.pausedS);
            }
            out.add(new Item(st, "Temperatura", v, st == OK ? "" : (this.tempFirst >= 40.0f ? "O celular já entrou quente na sala: deixe esfriar antes. " : "") + "Use o perfil Economia, tire a capa, não carregue durante o uso e faça pausas."));
        }
        if (this.rssiN > 0) {
            int avg = Math.round((float) this.rssiSum / this.rssiN);
            int st = wifiStatus(avg);
            if (st == OK && this.rssiMin < -75) {
                st = WARN;
            }
            out.add(new Item(st, "Sinal do Wi-Fi", "média " + avg + " dBm, pior " + this.rssiMin + " dBm", st == OK ? "" : "Fique mais perto do roteador e prefira a rede de 5 GHz. Afeta o Moonlight e o SteamVR."));
        }
        if (this.pcN > 0) {
            float avg = (float) (this.pcSum / this.pcN);
            float target = (float) this.pcTargetSum / this.pcN;
            int st = avg < target * 0.4f ? BAD : avg < target * 0.7f ? WARN : OK;
            out.add(new Item(st, "Envio ao PC", String.format(Locale.ROOT, "%.0f de %.0f pacotes/s", avg, target),
                    st == OK ? "" : "Confira o IP do PC e o Wi-Fi. Este número mede só o envio, não se o PC recebeu."));
        }
        return out;
    }

    /** A causa mais provável em uma frase. Calor vem antes porque derruba FPS, mãos e câmera juntos. */
    static String verdict(List<Item> items) {
        Item heat = null;
        Item worst = null;
        for (Item i : items) {
            if (i.title.equals("Temperatura")) {
                heat = i;
            }
            if (i.status >= WARN && (worst == null || i.status > worst.status)) {
                worst = i;
            }
        }
        if (worst == null) {
            return "Nenhum problema encontrado.";
        }
        if (heat != null && heat.status == BAD) {
            for (Item i : items) {
                if (i != heat && i.status == BAD) {
                    return "Causa mais provável: calor. " + heat.tip + " Veja também: " + i.title + ".";
                }
            }
            return "Causa mais provável: calor. " + heat.tip;
        }
        return "Principal ponto: " + worst.title + ". " + worst.tip;
    }

    static int wifiStatus(int rssi) {
        return rssi >= -60 ? OK : rssi >= -70 ? WARN : BAD;
    }

    static Item ping(String name, int sent, List<Float> ms) {
        if (ms.isEmpty()) {
            return new Item(WARN, name, "não respondeu", "Pode estar desligado ou bloquear o teste: o firewall do Windows costuma bloquear.");
        }
        float sum = 0.0f;
        float max = 0.0f;
        for (float m : ms) {
            sum += m;
            max = Math.max(max, m);
        }
        float avg = sum / ms.size();
        int lost = pct(sent - ms.size(), sent);
        int st = avg > 40.0f || lost >= 20 ? BAD : avg > 15.0f || max > 60.0f || lost > 0 ? WARN : OK;
        return new Item(st, name, String.format(Locale.ROOT, "média %.0f ms, pior %.0f ms, perda %d%%", avg, max, lost),
                st == OK ? "" : "Rede instável para vídeo ao vivo. Use 5 GHz, chegue perto do roteador e ligue o PC no cabo.");
    }

    private static final String[] LOSS_NAMES = {"por baixo", "pelos lados", "por cima", "no escuro", "em movimento rápido", "à vista da câmera"};
    private static final String[] LOSS_TIPS = {
        "A mão saiu do campo da câmera: levante-a um pouco, à frente do peito.",
        "A mão saiu do campo da câmera: aproxime-a do centro.",
        "A mão saiu do campo da câmera: abaixe-a um pouco.",
        "Acenda mais luzes no cômodo.",
        "Mova a mão um pouco mais devagar.",
        "Mostre a mão inteira, sem encostar uma na outra, e evite fundo da cor da pele."};

    private Item handLossItem() {
        if (this.lossFirst == null || this.handsSeen == 0) {
            return null;
        }
        int[] n = new int[this.lossLast.length];
        int total = 0;
        int inside = 0;
        int top = 0;
        for (int i = 0; i < n.length; i++) {
            n[i] = this.lossLast[i] - this.lossFirst[i];
            if (i < HandLoss.KINDS) {
                total += n[i];
                inside += i >= HandLoss.DARK ? n[i] : 0;
                top = n[i] > n[top] ? i : top;
            }
        }
        if (total == 0) {
            return new Item(OK, "Mão perdida", "nenhuma vez", "");
        }
        StringBuilder v = new StringBuilder(total + (total == 1 ? " vez" : " vezes"));
        for (int i = 0; i < HandLoss.KINDS; i++) {
            if (n[i] > 0) {
                v.append(v.indexOf(":") < 0 ? ": " : ", ").append(n[i]).append(' ').append(LOSS_NAMES[i]);
            }
        }
        if (n[HandLoss.SHORT] > 0) {
            v.append("; ").append(n[HandLoss.SHORT]).append(n[HandLoss.SHORT] == 1 ? " voltou" : " voltaram").append(" em menos de 1 s");
        }
        // Sair pela borda costuma ser só abaixar a mão; perder à vista é falha de leitura.
        int st = inside >= 3 && inside * 2 >= total ? WARN : n[HandLoss.SHORT] >= 3 ? WARN : INFO;
        return new Item(st, "Mão perdida", v.toString(), LOSS_TIPS[top]);
    }

    static String mark(int status) {
        return status == OK ? "✅" : status == WARN ? "⚠️" : status == BAD ? "❌" : "ℹ️";
    }

    static String time(int s) {
        return s < 60 ? s + " s" : (s / 60) + " min" + (s % 60 == 0 ? "" : " " + (s % 60) + " s");
    }

    static int pct(int part, int total) {
        return total <= 0 ? 0 : Math.round(part * 100.0f / total);
    }

    static String pack(List<Item> items) {
        StringBuilder b = new StringBuilder();
        for (Item i : items) {
            b.append(i.status).append('\t').append(i.title).append('\t').append(i.value).append('\t').append(i.tip).append('\n');
        }
        return b.toString();
    }

    static List<Item> unpack(String s) {
        List<Item> out = new ArrayList<>();
        for (String l : s.split("\n")) {
            String[] p = l.split("\t", -1);
            if (p.length == 4 && p[0].matches("[0-3]")) {
                out.add(new Item(Integer.parseInt(p[0]), p[1], p[2], p[3]));
            }
        }
        return out;
    }
}
