package com.stormvr.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HandsSettingsUi.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/stormvr/app/HandsSettingsUi;", "", "()V", "build", "Landroid/widget/LinearLayout;", "a", "Landroid/app/Activity;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandsSettingsUi {
    public static final HandsSettingsUi INSTANCE = new HandsSettingsUi();

    private HandsSettingsUi() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r0v53, types: [T, com.stormvr.app.Ui$ChoiceBox] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, com.stormvr.app.Ui$ChoiceBox] */
    /* JADX WARN: Type inference failed for: r0v96, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r2v39, types: [T, android.widget.Button] */
    public final LinearLayout build(final Activity a) {
        Button button;
        Ui.ChoiceBox choiceBox;
        Ui.ChoiceBox choiceBox2;
        Button button2;
        Intrinsics.checkNotNullParameter(a, "a");
        HandPrefs.INSTANCE.migrate(a);
        final SharedPreferences sp = HandPrefs.INSTANCE.sp(a);
        final Prefs prefs = new Prefs(a);
        LinearLayout page = Ui.INSTANCE.page(a);
        page.addView(Ui.INSTANCE.label(a, "As mudanças desta aba valem na próxima vez que a Sala VR (ou o StormSaber com as mãos) abrir.", 12.5f, Ui.INSTANCE.getMUTED()));
        LinearLayout on = Ui.INSTANCE.section(a, "✋", "Rastreamento de mãos", "Usa a câmera traseira do celular (Google MediaPipe). O app precisa ficar aberto e com a tela ligada.");
        on.addView(build$sw(a, "Rastreamento de mãos ligado", prefs.getDevHands(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                prefs.setDevHands(it);
            }
        }));
        on.addView(build$sw(a, "Rastrear as DUAS mãos (esquerda e direita)", sp.getBoolean("twohands", true), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                sp.edit().putBoolean("twohands", it).apply();
            }
        }));
        on.addView(Ui.INSTANCE.label(a, "Desligado = só uma mão (mais leve). O StormSaber com mãos sempre usa as duas.", 12.0f, Ui.INSTANCE.getMUTED()));
        on.addView(build$sw(a, "Mandar as mãos ao SteamVR também no 3DoF", prefs.getDevHandsToSteam(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                prefs.setDevHandsToSteam(it);
                Toast.makeText(a, it ? "Na tela inicial, SteamVR abrirá 3DoF + mãos (app aberto)." : "Mãos no SteamVR só no 6DoF / Sala VR.", 1).show();
            }
        }));
        on.addView(build$sw(a, "StormSaber com as mãos (em vez dos controles)", prefs.getSaberHands(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                prefs.setSaberHands(it);
            }
        }));
        page.addView(on);
        LinearLayout kind = Ui.INSTANCE.section(a, "🖐", "Tipo de mão", "Como a mão aparece e é lida.");
        kind.addView(build$sw(a, "Mãos SIMPLES (só aberta · punho · pinça)", sp.getInt("handmode42", 1) == 0, new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                sp.edit().putInt("handmode42", !z ? 1 : 0).apply();
            }
        }));
        kind.addView(Ui.INSTANCE.label(a, "Desligado (padrão) = mão ARTICULADA: os 21 pontos e todos os dedos exatamente como o MediaPipe mede. Ligado = a mão vira 3 poses fixas (sem dedos individuais).", 12.0f, Ui.INSTANCE.getMUTED()));
        final String[] prior = {"nenhuma — MediaPipe puro (padrão)", "suave — só mantém o tamanho dos ossos", "completa — anatomia (palma rígida e limites de dobra)"};
        final Ref.ObjectRef priorBtn = new Ref.ObjectRef();
        priorBtn.element = Ui.button$default(Ui.INSTANCE, a, "", false, new Function0<Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                sp.edit().putInt("handprior43", (sp.getInt("handprior43", 0) + 1) % 3).apply();
                HandsSettingsUi.build$priorTxt(priorBtn, prior, sp);
            }
        }, 4, null);
        build$priorTxt(priorBtn, prior, sp);
        Button button3 = null;
        if (priorBtn.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("priorBtn");
            button = null;
        } else {
            button = (Button) priorBtn.element;
        }
        kind.addView(button);
        kind.addView(Ui.INSTANCE.label(a, "Se os dedos ficarem tortos ao fechar a mão, experimente “suave”. “Completa” força a forma de uma mão real, mas pode errar em poses incomuns.", 12.0f, Ui.INSTANCE.getMUTED()));
        page.addView(kind);
        LinearLayout steam = Ui.INSTANCE.section(a, "🛰", "Mãos no SteamVR", "O que as mãos mandam ao PC (driver do SteamVR).");
        final Ref.ObjectRef steamBox = new Ref.ObjectRef();
        steamBox.element = new Ui.ChoiceBox(a, "Modo de envio", build$steamText(sp), new Function0<Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.7
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                int cur;
                List<Ui.Opt> listListOf = CollectionsKt.listOf(new Ui.Opt[]{new Ui.Opt("Completo", "Posição das mãos + gestos: pinça = trigger, punho = grip, polegar+mindinho = sistema.", false, 4, null), new Ui.Opt("Só movimento", "Só a POSIÇÃO das mãos. Sem pinça, punho nem botão: os botões vêm de outros controles (ESP32 ou outros celulares) e o driver os junta à mão — posição da câmera + rotação e botões do controle.", false, 4, null), new Ui.Opt("Só gestos", "Só a pinça/punho (sem mexer a posição). Útil quando a posição vem de um celular 6DoF.", false, 4, null), new Ui.Opt("Desligado", "As mãos não mandam nada ao SteamVR (continuam funcionando dentro da Sala VR).", false, 4, null)});
                if (sp.getBoolean("pcpos", true) && sp.getBoolean("pcpinch", true)) {
                    cur = 0;
                } else if (sp.getBoolean("pcpos", true)) {
                    cur = 1;
                } else {
                    cur = sp.getBoolean("pcpinch", true) ? 2 : 3;
                }
                Ui ui = Ui.INSTANCE;
                Activity activity = a;
                final SharedPreferences sharedPreferences = sp;
                final Ref.ObjectRef<Ui.ChoiceBox> objectRef = steamBox;
                ui.pickCard(activity, "Mãos no SteamVR", "Escolha o que enviar. Com controles físicos (ESP32 ou outro celular), use “Só movimento”: a câmera cuida da posição e o controle cuida de botões e rotação.", listListOf, cur, new Function1<Integer, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.7.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i) {
                        Ui.ChoiceBox choiceBox3;
                        sharedPreferences.edit().putBoolean("pcpos", i == 0 || i == 1).putBoolean("pcpinch", i == 0 || i == 2).apply();
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("steamBox");
                            choiceBox3 = null;
                        } else {
                            choiceBox3 = objectRef.element;
                        }
                        choiceBox3.setValue(HandsSettingsUi.build$steamText(sharedPreferences));
                    }
                });
            }
        });
        if (steamBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("steamBox");
            choiceBox = null;
        } else {
            choiceBox = (Ui.ChoiceBox) steamBox.element;
        }
        steam.addView(choiceBox);
        final String[] swapNames = {"Automático (recomendado)", "Normal", "Invertido"};
        final Ref.ObjectRef swapBox = new Ref.ObjectRef();
        swapBox.element = new Ui.ChoiceBox(a, "Esquerda / direita no SteamVR", swapNames[RangesKt.coerceIn(sp.getInt("handswap", 0), 0, 2)], new Function0<Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List<Ui.Opt> listListOf = CollectionsKt.listOf(new Ui.Opt[]{new Ui.Opt("Automático (recomendado)", "Confere em que lado do corpo cada mão está: a que fica à direita vira o controle DIREITO. Se o rastreador trocar as mãos, o app inverte sozinho em ~1,5 s.", false, 4, null), new Ui.Opt("Normal", "Usa a identidade do rastreador como vem (sem corrigir).", false, 4, null), new Ui.Opt("Invertido", "Sempre troca: a mão que o rastreador chama de esquerda vira o controle direito. Use se o automático não resolver.", false, 4, null)});
                Ui ui = Ui.INSTANCE;
                Activity activity = a;
                int iCoerceIn = RangesKt.coerceIn(sp.getInt("handswap", 0), 0, 2);
                final SharedPreferences sharedPreferences = sp;
                final Ref.ObjectRef<Ui.ChoiceBox> objectRef = swapBox;
                final String[] strArr = swapNames;
                ui.pickCard(activity, "Esquerda / direita no SteamVR", "Se no SteamVR a mão direita mexer o controle esquerdo, escolha “Automático” ou “Invertido”.", listListOf, iCoerceIn, new Function1<Integer, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.8.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i) {
                        Ui.ChoiceBox choiceBox3;
                        sharedPreferences.edit().putInt("handswap", i).apply();
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("swapBox");
                            choiceBox3 = null;
                        } else {
                            choiceBox3 = objectRef.element;
                        }
                        choiceBox3.setValue(strArr[i]);
                    }
                });
            }
        });
        if (swapBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swapBox");
            choiceBox2 = null;
        } else {
            choiceBox2 = (Ui.ChoiceBox) swapBox.element;
        }
        steam.addView(choiceBox2);
        steam.addView(Ui.INSTANCE.label(a, "Controles físicos (ESP32/outros celulares) mandam rotação e botões; as mãos, só a posição. O driver junta os dois no mesmo controle do SteamVR.", 12.0f, Ui.INSTANCE.getMUTED()));
        page.addView(steam);
        LinearLayout acc = Ui.INSTANCE.section(a, "🎯", "Precisão e fluidez", "Detector do MediaPipe, filtro de tremor e desempenho.");
        build$slider(a, acc, 60, RangesKt.coerceIn(sp.getInt("handconf43", 45), 20, 80) - 20, new Function1<Integer, String>() { // from class: com.stormvr.app.HandsSettingsUi.build.9
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int it) {
                return "Sensibilidade do detector: " + (it + 20) + "%  (menor = acha a mão mais fácil; maior = menos mãos falsas)";
            }
        }, new Function1<Integer, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.10
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int it) {
                sp.edit().putInt("handconf43", it + 20).apply();
            }
        });
        build$slider(a, acc, 100, RangesKt.coerceIn(sp.getInt("handstab", 50), 0, 100), new Function1<Integer, String>() { // from class: com.stormvr.app.HandsSettingsUi.build.11
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int it) {
                return it == 0 ? "Estabilizar mãos: DESLIGADO (sem filtro)" : "Estabilizar mãos: " + it + "%  (menos tremor nas pontas dos dedos)";
            }
        }, new Function1<Integer, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.12
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int it) {
                sp.edit().putInt("handstab", it).apply();
            }
        });
        build$slider(a, acc, 50, RangesKt.coerceIn((int) ((sp.getFloat("hscale", 1.0f) * 100.0f) - 80.0f), 0, 50), new Function1<Integer, String>() { // from class: com.stormvr.app.HandsSettingsUi.build.13
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int it) {
                return "Tamanho da mão (calibra a distância): " + (it + 80) + "%";
            }
        }, new Function1<Integer, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.14
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int it) {
                sp.edit().putFloat("hscale", (it + 80) / 100.0f).apply();
            }
        });
        final int[] fpsOpts = {15, 20, 30, 45, 60, 90, 120};
        final Ref.ObjectRef fpsBtn = new Ref.ObjectRef();
        fpsBtn.element = Ui.button$default(Ui.INSTANCE, a, "", false, new Function0<Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.15
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                int cur = sp.getInt("handfps67", 45);
                int[] $this$indexOfFirst$iv = fpsOpts;
                int index$iv = 0;
                int length = $this$indexOfFirst$iv.length;
                while (true) {
                    if (index$iv >= length) {
                        index$iv = -1;
                        break;
                    } else {
                        if ($this$indexOfFirst$iv[index$iv] >= cur) {
                            break;
                        } else {
                            index$iv++;
                        }
                    }
                }
                int it = index$iv;
                sp.edit().putInt("handfps67", fpsOpts[((it >= 0 ? it : 0) + 1) % fpsOpts.length]).apply();
                HandsSettingsUi.build$fpsTxt(fpsBtn, sp);
            }
        }, 4, null);
        build$fpsTxt(fpsBtn, sp);
        if (fpsBtn.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fpsBtn");
            button2 = null;
        } else {
            button2 = (Button) fpsBtn.element;
        }
        acc.addView(button2);
        acc.addView(build$sw(a, "Imagem das mãos em METADE da resolução", sp.getBoolean("handhalf43", false), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.16
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                sp.edit().putBoolean("handhalf43", it).apply();
            }
        }));
        acc.addView(Ui.INSTANCE.label(a, "Só para celulares lentos: deixa o rastreamento mais leve, mas o MediaPipe erra bem mais dedos. Desligado é o ideal.", 12.0f, Ui.INSTANCE.getMUTED()));
        acc.addView(build$sw(a, "Reduzir a resolução sozinho se o celular pesar", sp.getBoolean("handauto43", false), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.17
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                sp.edit().putBoolean("handauto43", it).apply();
            }
        }));
        page.addView(acc);
        LinearLayout cam = Ui.INSTANCE.section(a, "📷", "Câmera das mãos", "Qual câmera enxerga as mãos. Padrão: a traseira de maior campo de visão.");
        final Button camBtn = Ui.button$default(Ui.INSTANCE, a, "", false, new Function0<Unit>() { // from class: com.stormvr.app.HandsSettingsUi$build$camBtn$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        }, 4, null);
        camBtn.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.HandsSettingsUi$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HandsSettingsUi.build$lambda$6(a, prefs, camBtn, view);
            }
        });
        build$camUpd(camBtn, a);
        cam.addView(camBtn);
        cam.addView(Ui.INSTANCE.label(a, "O ARCore só aceita as câmeras que ele suporta neste celular; se a escolhida não for uma delas, ele usa a melhor que tiver. A ultra grande-angular costuma ter foco fixo.", 12.0f, Ui.INSTANCE.getMUTED()));
        page.addView(cam);
        LinearLayout cur = Ui.INSTANCE.section(a, "👆", "Cursor, pinça e SteamVR", "Como a mão vira ponteiro e clique.");
        build$slider(a, cur, 100, RangesKt.coerceIn(sp.getInt("cursorsmooth", 65), 0, 100), new Function1<Integer, String>() { // from class: com.stormvr.app.HandsSettingsUi.build.19
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int it) {
                return "Suavização do cursor: " + it + "%  (mais = mais firme parado)";
            }
        }, new Function1<Integer, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.20
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int it) {
                sp.edit().putInt("cursorsmooth", it).apply();
            }
        });
        build$slider(a, cur, 100, RangesKt.coerceIn((int) (sp.getFloat("pinchsmooth", 0.5f) * 100.0f), 0, 100), new Function1<Integer, String>() { // from class: com.stormvr.app.HandsSettingsUi.build.21
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int it) {
                return "Suavização da bolinha da pinça: " + it + "%  (0 = cola nos dedos)";
            }
        }, new Function1<Integer, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.22
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int it) {
                sp.edit().putFloat("pinchsmooth", it / 100.0f).apply();
            }
        });
        build$slider(a, cur, 400, RangesKt.coerceIn(sp.getInt("clickfreeze", 120), 0, 400), new Function1<Integer, String>() { // from class: com.stormvr.app.HandsSettingsUi.build.23
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int it) {
                return "Estabilizar o clique: " + it + " ms  (ponteiro parado ao fechar a pinça)";
            }
        }, new Function1<Integer, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.24
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int it) {
                sp.edit().putInt("clickfreeze", it).apply();
            }
        });
        final String[] orient = {"direção real da mão", "sintética (aponta para a frente e gira com a posição)", "só a posição (sem girar)"};
        final Ref.ObjectRef oBtn = new Ref.ObjectRef();
        oBtn.element = Ui.button$default(Ui.INSTANCE, a, "", false, new Function0<Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.25
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                prefs.setHandOrient((prefs.getHandOrient() + 1) % 3);
                HandsSettingsUi.build$oTxt(oBtn, orient, prefs);
            }
        }, 4, null);
        build$oTxt(oBtn, orient, prefs);
        if (oBtn.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oBtn");
        } else {
            button3 = (Button) oBtn.element;
        }
        cur.addView(button3);
        cur.addView(Ui.INSTANCE.label(a, "Gestos: pinça = trigger · punho fechado = grip · polegar + mindinho = botão do sistema.", 12.0f, Ui.INSTANCE.getMUTED()));
        page.addView(cur);
        LinearLayout look = Ui.INSTANCE.section(a, "👁", "Aparência das mãos", "O que aparece na Sala VR.");
        look.addView(build$sw(a, "Ponteiro das mãos (bolinha na pinça)", sp.getBoolean("hlaser", true), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.26
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                sp.edit().putBoolean("hlaser", it).apply();
            }
        }));
        look.addView(build$sw(a, "Mão só em contorno (em vez da mão 3D)", sp.getBoolean("handoutline", true), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.27
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                sp.edit().putBoolean("handoutline", it).apply();
            }
        }));
        look.addView(build$sw(a, "Mira estável (usa os nós dos dedos; a pinça não mexe o ponto)", sp.getBoolean("stableaim", true), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.28
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                sp.edit().putBoolean("stableaim", it).apply();
            }
        }));
        look.addView(build$sw(a, "Inverter o contorno (se a mão aparecer toda preenchida de azul)", prefs.getHandOutlineFlip(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.HandsSettingsUi.build.29
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                prefs.setHandOutlineFlip(it);
            }
        }));
        page.addView(look);
        return page;
    }

    private static final int build$dp(Activity $a, int v) {
        return Ui.INSTANCE.dp($a, v);
    }

    private static final Switch build$sw(Activity $a, String text, boolean on, final Function1<? super Boolean, Unit> function1) {
        Switch $this$build_u24sw_u24lambda_u241 = new Switch($a);
        $this$build_u24sw_u24lambda_u241.setText(text);
        $this$build_u24sw_u24lambda_u241.setTextColor(-1);
        $this$build_u24sw_u24lambda_u241.setTextSize(15.0f);
        $this$build_u24sw_u24lambda_u241.setChecked(on);
        $this$build_u24sw_u24lambda_u241.setPadding(0, build$dp($a, 10), 0, build$dp($a, 6));
        $this$build_u24sw_u24lambda_u241.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.HandsSettingsUi$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HandsSettingsUi.build$sw$lambda$1$lambda$0(function1, compoundButton, z);
            }
        });
        return $this$build_u24sw_u24lambda_u241;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$sw$lambda$1$lambda$0(Function1 onChange, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(onChange, "$onChange");
        onChange.invoke(Boolean.valueOf(c));
    }

    private static final void build$slider(Activity $a, LinearLayout card, int max, int value, final Function1<? super Integer, String> function1, final Function1<? super Integer, Unit> function2) {
        final TextView lab = Ui.INSTANCE.label($a, function1.invoke(Integer.valueOf(value)), 13.0f, -1);
        card.addView(lab);
        final SeekBar $this$build_u24slider_u24lambda_u242 = new SeekBar($a);
        $this$build_u24slider_u24lambda_u242.setMax(max);
        $this$build_u24slider_u24lambda_u242.setProgress(RangesKt.coerceIn(value, 0, max));
        $this$build_u24slider_u24lambda_u242.setProgressTintList(ColorStateList.valueOf(Ui.INSTANCE.getACCENT()));
        $this$build_u24slider_u24lambda_u242.setThumbTintList(ColorStateList.valueOf(Ui.INSTANCE.getACCENT()));
        $this$build_u24slider_u24lambda_u242.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.stormvr.app.HandsSettingsUi$build$slider$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                lab.setText(function1.invoke(Integer.valueOf(p)));
                if (fromUser) {
                    function2.invoke(Integer.valueOf(p));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar s) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar s) {
                function2.invoke(Integer.valueOf($this$build_u24slider_u24lambda_u242.getProgress()));
            }
        });
        card.addView($this$build_u24slider_u24lambda_u242, new LinearLayout.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$priorTxt(Ref.ObjectRef<Button> objectRef, String[] prior, SharedPreferences sp) {
        Button button;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("priorBtn");
            button = null;
        } else {
            button = objectRef.element;
        }
        button.setText("Correção anatômica: " + prior[RangesKt.coerceIn(sp.getInt("handprior43", 0), 0, 2)]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String build$steamText(SharedPreferences sp) {
        boolean pos = sp.getBoolean("pcpos", true);
        boolean pin = sp.getBoolean("pcpinch", true);
        if (pos && pin) {
            return "Completo: posição + gestos";
        }
        if (pos) {
            return "SÓ MOVIMENTO: posição, sem gestos nem botões";
        }
        return pin ? "Só gestos (sem posição)" : "Desligado (não envia nada)";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$fpsTxt(Ref.ObjectRef<Button> objectRef, SharedPreferences sp) {
        Button button;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fpsBtn");
            button = null;
        } else {
            button = objectRef.element;
        }
        button.setText("Quadros por segundo das mãos: no máximo " + sp.getInt("handfps67", 45) + "  (a câmera do ARCore entrega até 60)");
    }

    private static final void build$camUpd(Button camBtn, Activity $a) {
        camBtn.setText(HandCameras.INSTANCE.describe($a) + "   (tocar para trocar)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$6(final Activity a, final Prefs prefs, final Button camBtn, View it) {
        Intrinsics.checkNotNullParameter(a, "$a");
        Intrinsics.checkNotNullParameter(prefs, "$prefs");
        Intrinsics.checkNotNullParameter(camBtn, "$camBtn");
        final List<HandCameras.Cam> list = HandCameras.INSTANCE.list(a);
        int cur = 0;
        if (list.isEmpty()) {
            Toast.makeText(a, "Nenhuma câmera traseira visível ao app.", 0).show();
            return;
        }
        List listListOf = CollectionsKt.listOf("Automática (maior campo de visão)");
        List<HandCameras.Cam> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            HandCameras.Cam it2 = (HandCameras.Cam) item$iv$iv;
            destination$iv$iv.add(it2.getLabel());
        }
        Collection $this$toTypedArray$iv = CollectionsKt.plus((Collection) listListOf, destination$iv$iv);
        String[] names = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
        if (!(prefs.getHandCam().length() == 0)) {
            int index$iv = 0;
            Iterator<HandCameras.Cam> it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    index$iv = -1;
                    break;
                }
                Object item$iv = it3.next();
                HandCameras.Cam it4 = (HandCameras.Cam) item$iv;
                if (Intrinsics.areEqual(it4.getId(), prefs.getHandCam())) {
                    break;
                } else {
                    index$iv++;
                }
            }
            cur = RangesKt.coerceAtLeast(index$iv + 1, 0);
        }
        new AlertDialog.Builder(a).setTitle("Câmera das mãos").setSingleChoiceItems(names, cur, new DialogInterface.OnClickListener() { // from class: com.stormvr.app.HandsSettingsUi$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HandsSettingsUi.build$lambda$6$lambda$5(prefs, list, camBtn, a, dialogInterface, i);
            }
        }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$6$lambda$5(Prefs prefs, List cams, Button camBtn, Activity a, DialogInterface d, int i) {
        Intrinsics.checkNotNullParameter(prefs, "$prefs");
        Intrinsics.checkNotNullParameter(cams, "$cams");
        Intrinsics.checkNotNullParameter(camBtn, "$camBtn");
        Intrinsics.checkNotNullParameter(a, "$a");
        prefs.setHandCam(i == 0 ? "" : ((HandCameras.Cam) cams.get(i - 1)).getId());
        build$camUpd(camBtn, a);
        d.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$oTxt(Ref.ObjectRef<Button> objectRef, String[] orient, Prefs prefs) {
        Button button;
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oBtn");
            button = null;
        } else {
            button = objectRef.element;
        }
        button.setText("Orientação no SteamVR: " + orient[prefs.getHandOrient()]);
    }
}
