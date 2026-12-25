package com.stormvr.app;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.view.InputDevice;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.stormvr.app.shizuku.ShizukuInfo;
import com.stormvr.app.shizuku.ShizukuManager;
import com.stormvr.app.shizuku.ShizukuState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DevUi.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/stormvr/app/DevUi;", "", "()V", "build", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "gamepadReport", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DevUi {
    public static final DevUi INSTANCE = new DevUi();

    /* JADX INFO: compiled from: DevUi.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShizukuState.values().length];
            try {
                iArr[ShizukuState.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DevUi() {
    }

    public final View build(final Context ctx) {
        String message;
        String strTake;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Prefs p = new Prefs(ctx);
        LinearLayout page = Ui.INSTANCE.page(ctx);
        LinearLayout $this$build_u24lambda_u240 = Ui.INSTANCE.card(ctx);
        $this$build_u24lambda_u240.setBackground(Ui.INSTANCE.round(Color.rgb(58, 34, 8), 22, ctx, Color.rgb(255, 170, 60)));
        TextView $this$build_u24lambda_u241 = new TextView(ctx);
        $this$build_u24lambda_u241.setText("⚠️  Área EXPERIMENTAL");
        $this$build_u24lambda_u241.setTextSize(18.0f);
        $this$build_u24lambda_u241.setTextColor(Color.rgb(255, 205, 110));
        $this$build_u24lambda_u240.addView($this$build_u24lambda_u241);
        $this$build_u24lambda_u240.addView(Ui.INSTANCE.label(ctx, "Tudo nesta aba é experimental: pode travar, esquentar o celular, gastar bateria ou não funcionar em todos os aparelhos. Nada aqui é necessário para usar o WaterVR normalmente — por isso tudo vem DESLIGADO. Suas escolhas ficam salvas.", 13.5f, -1));
        page.addView($this$build_u24lambda_u240);
        LinearLayout s6 = Ui.INSTANCE.section(ctx, "📍", "6DoF do headset", "Posição + rotação pela câmera (ARCore). Gasta mais bateria e exige o app aberto na tela.");
        s6.addView(build$sw(ctx, "Liberar o 6DoF do headset", p.getDev6dof(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.DevUi.build.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean v) {
                p.setDev6dof(v);
                if (!v) {
                    p.setSixDof(false);
                }
                Toast.makeText(ctx, v ? "6DoF liberado: aparece na tela inicial (3DoF / 6DoF)." : "6DoF desativado por completo.", 0).show();
            }
        }));
        s6.addView(Ui.INSTANCE.label(ctx, "Desligado (padrão): o botão 6DoF some da tela inicial e o headset usa só o giroscópio (3DoF). Depois de liberar, escolha 3DoF ou 6DoF na tela inicial.", 12.0f, Ui.INSTANCE.getMUTED()));
        page.addView(s6);
        page.addView(ExtrasUi.INSTANCE.build(ctx));
        LinearLayout sh = Ui.INSTANCE.section(ctx, "✋", "Rastreamento de mãos", "Todas as opções de mãos ficam na aba ✋ Mãos das Configurações.");
        sh.addView(Ui.button$default(Ui.INSTANCE, ctx, "Abrir a aba ✋ Mãos", false, new Function0<Unit>() { // from class: com.stormvr.app.DevUi.build.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ctx.startActivity(new Intent(ctx, (Class<?>) SettingsActivity.class).putExtra(SettingsActivity.EXTRA_TAB, 1).addFlags(131072));
            }
        }, 4, null));
        page.addView(sh);
        LinearLayout sr = Ui.INSTANCE.section(ctx, "◎", "Menu radial (mãos)", "Gesto: polegar + mindinho juntos, palma da mão para cima. LIGADO por padrão.");
        sr.addView(build$sw(ctx, "Abrir o menu radial com o gesto", p.getDevRadial(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.DevUi.build.4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean v) {
                p.setDevRadial(v);
                Toast.makeText(ctx, v ? "Menu radial ligado (vale na próxima vez que entrar na Sala VR)." : "Menu radial desligado: o gesto só recentraliza a vista.", 0).show();
            }
        }));
        sr.addView(Ui.INSTANCE.label(ctx, "Desligado: segurar o gesto por 2,5 s (aparece um círculo contando) só recentraliza a tela na direção do olhar. Ligado: segurar 0,6 s abre o menu radial (3 páginas: Principal, Tela e mãos, Navegador); solte os dedos e empurre a mão para o item, como um analógico. Pinça ou segurar 2 s confirma (trocar de página: 1 s); mão muito para fora fecha; ✕ embaixo fecha. Segurar até 2,5 s ainda recentraliza.", 12.0f, Ui.INSTANCE.getMUTED()));
        page.addView(sr);
        LinearLayout sc = Ui.INSTANCE.section(ctx, "🕹", "Controle 6DoF (celular como controle)", "Posição do celular-controle por ARCore ou por bolinhas.");
        sc.addView(build$sw(ctx, "Liberar o 6DoF do controle", p.getDevPhone6dof(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.DevUi.build.5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean v) {
                p.setDevPhone6dof(v);
                Toast.makeText(ctx, v ? "Liberado: escolha o modo em Modo controle › 6DoF." : "6DoF do controle desativado por completo.", 0).show();
            }
        }));
        sc.addView(Ui.INSTANCE.label(ctx, "Desligado (padrão): o celular-controle manda só a rotação (3DoF) e a aba 6DoF do Modo controle fica bloqueada.", 12.0f, Ui.INSTANCE.getMUTED()));
        page.addView(sc);
        LinearLayout sp = Ui.INSTANCE.section(ctx, "🔐", "Permissões avançadas", "Usadas para abrir apps do Android dentro da telona. Só peça se for usar.");
        Ui ui = Ui.INSTANCE;
        RootAccess.Result last = RootAccess.INSTANCE.getLast();
        if (last == null || (message = last.getMessage()) == null) {
            message = "Root: ainda não pedido.";
        }
        final TextView rootStatus = ui.label(ctx, message, 13.0f, -1);
        sp.addView(Ui.button$default(Ui.INSTANCE, ctx, "Pedir permissão ROOT", false, new Function0<Unit>() { // from class: com.stormvr.app.DevUi.build.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                rootStatus.setText("Pedindo root... confirme na caixa do gerenciador de root.");
                RootAccess rootAccess = RootAccess.INSTANCE;
                final Prefs prefs = p;
                final TextView textView = rootStatus;
                rootAccess.request(new Function1<RootAccess.Result, Unit>() { // from class: com.stormvr.app.DevUi.build.6.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RootAccess.Result result) {
                        invoke2(result);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(RootAccess.Result r) {
                        Intrinsics.checkNotNullParameter(r, "r");
                        prefs.setRootState(r.getGranted() ? 1 : 2);
                        textView.setText((r.getGranted() ? "✅ " : "❌ ") + r.getMessage());
                    }
                });
            }
        }, 4, null));
        sp.addView(rootStatus);
        final TextView shStatus = Ui.INSTANCE.label(ctx, "", 13.0f, -1);
        build$refreshShizuku(shStatus);
        sp.addView(Ui.button$default(Ui.INSTANCE, ctx, "Pedir permissão SHIZUKU", false, new Function0<Unit>() { // from class: com.stormvr.app.DevUi.build.7
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ShizukuInfo i = ShizukuManager.INSTANCE.refresh();
                if (i.getState() == ShizukuState.CONNECTED) {
                    Toast.makeText(ctx, "O WaterVR já está autorizado no Shizuku.", 0).show();
                } else if (i.getState() == ShizukuState.NOT_INSTALLED || i.getState() == ShizukuState.NOT_RUNNING || i.getState() == ShizukuState.OUTDATED) {
                    Toast.makeText(ctx, ShizukuManager.INSTANCE.notReadyMessage() + " Abrindo o Shizuku...", 1).show();
                    ShizukuManager.INSTANCE.openShizuku(ctx);
                } else if (!ShizukuManager.INSTANCE.requestPermission()) {
                    Toast.makeText(ctx, "Não deu para abrir a caixa. No app Shizuku › Apps autorizados, permita o WaterVR.", 1).show();
                }
                DevUi.build$refreshShizuku(shStatus);
            }
        }, 4, null));
        sp.addView(shStatus);
        sp.addView(Ui.button$default(Ui.INSTANCE, ctx, "Atualizar estado", false, new Function0<Unit>() { // from class: com.stormvr.app.DevUi.build.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DevUi.build$refreshShizuku(shStatus);
                RootAccess.Result it = RootAccess.INSTANCE.getLast();
                if (it != null) {
                    rootStatus.setText((it.getGranted() ? "✅ " : "❌ ") + it.getMessage());
                }
            }
        }, 4, null));
        sp.addView(Ui.INSTANCE.label(ctx, "Mais detalhes e teste de comando: aba “🔐 Shizuku”.", 12.0f, Ui.INSTANCE.getMUTED()));
        page.addView(sp);
        LinearLayout sc2 = Ui.INSTANCE.section(ctx, "🛟", "Falhas do app", "Quando o app fecha por erro, o relatório fica guardado aqui e aparece ao abrir. Copie e me mande.");
        Ui ui2 = Ui.INSTANCE;
        String strLast = CrashLog.INSTANCE.last(ctx);
        if (strLast == null || (strTake = StringsKt.take(strLast, 300)) == null) {
            strTake = "Nenhuma falha guardada.";
        }
        TextView crashTxt = ui2.label(ctx, strTake, 12.0f, -1);
        sc2.addView(Ui.button$default(Ui.INSTANCE, ctx, "Copiar relatório da última falha", false, new Function0<Unit>() { // from class: com.stormvr.app.DevUi.build.9
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String r = CrashLog.INSTANCE.last(ctx);
                if (r == null) {
                    Toast.makeText(ctx, "Nenhuma falha guardada.", 0).show();
                    return;
                }
                Object systemService = ctx.getSystemService("clipboard");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("WaterVR falha", r));
                Toast.makeText(ctx, "Relatório copiado", 0).show();
            }
        }, 4, null));
        sc2.addView(crashTxt);
        page.addView(sc2);
        LinearLayout sf = Ui.INSTANCE.section(ctx, "📈", "Desempenho", "Ajuda a ver se o celular está dando conta.");
        sf.addView(build$sw(ctx, "Mostrar FPS (Sala VR e StormSaber)", p.getShowFps(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.DevUi.build.10
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                p.setShowFps(it);
            }
        }));
        page.addView(sf);
        LinearLayout sg = Ui.INSTANCE.section(ctx, "🎮", "Giroscópio de gamepads / Joy-Con", "Verifica se o Android expõe o sensor de movimento do controle conectado.");
        final TextView gOut = Ui.INSTANCE.label(ctx, "", 12.5f, -1);
        sg.addView(Ui.button$default(Ui.INSTANCE, ctx, "Procurar giroscópio nos gamepads conectados", false, new Function0<Unit>() { // from class: com.stormvr.app.DevUi.build.11
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                gOut.setText(DevUi.INSTANCE.gamepadReport(ctx));
            }
        }, 4, null));
        sg.addView(gOut);
        page.addView(sg);
        return page;
    }

    private static final Switch build$sw(Context $ctx, String text, boolean on, final Function1<? super Boolean, Unit> function1) {
        Switch $this$build_u24sw_u24lambda_u243 = new Switch($ctx);
        $this$build_u24sw_u24lambda_u243.setText(text);
        $this$build_u24sw_u24lambda_u243.setTextColor(-1);
        $this$build_u24sw_u24lambda_u243.setTextSize(15.0f);
        $this$build_u24sw_u24lambda_u243.setChecked(on);
        $this$build_u24sw_u24lambda_u243.setPadding(0, Ui.INSTANCE.dp($ctx, 10), 0, Ui.INSTANCE.dp($ctx, 4));
        $this$build_u24sw_u24lambda_u243.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.DevUi$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DevUi.build$sw$lambda$3$lambda$2(function1, compoundButton, z);
            }
        });
        return $this$build_u24sw_u24lambda_u243;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$sw$lambda$3$lambda$2(Function1 set, CompoundButton compoundButton, boolean v) {
        Intrinsics.checkNotNullParameter(set, "$set");
        set.invoke(Boolean.valueOf(v));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$refreshShizuku(TextView shStatus) {
        String str;
        ShizukuInfo i = ShizukuManager.INSTANCE.refresh();
        if (WhenMappings.$EnumSwitchMapping$0[i.getState().ordinal()] == 1) {
            str = "✅ Shizuku conectado e autorizado (modo " + i.getModeName() + ").";
        } else {
            str = "❌ " + ShizukuManager.INSTANCE.notReadyMessage();
        }
        shStatus.setText(str);
    }

    public final String gamepadReport(Context ctx) {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        StringBuilder sb = new StringBuilder();
        int n = 0;
        int[] deviceIds = InputDevice.getDeviceIds();
        Intrinsics.checkNotNullExpressionValue(deviceIds, "getDeviceIds(...)");
        int length = deviceIds.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            int id = deviceIds[i2];
            InputDevice d = InputDevice.getDevice(id);
            if (d != null) {
                if ((((d.getSources() & 1025) == 1025 || (d.getSources() & 16777232) == 16777232) ? 1 : i) != 0) {
                    int n2 = n + 1;
                    sb.append("• ").append(d.getName()).append("  (vendor ").append(Integer.toHexString(d.getVendorId())).append(", produto ").append(Integer.toHexString(d.getProductId())).append(")\n");
                    if (Build.VERSION.SDK_INT >= 31) {
                        try {
                            SensorManager sm = d.getSensorManager();
                            Intrinsics.checkNotNullExpressionValue(sm, "getSensorManager(...)");
                            List<Sensor> sensorList = sm.getSensorList(4);
                            List<Sensor> sensorList2 = sm.getSensorList(1);
                            StringBuilder sbAppend = sb.append("   giroscópio: ");
                            Intrinsics.checkNotNull(sensorList);
                            if (!sensorList.isEmpty()) {
                                str = "SIM (" + sensorList.get(i).getName() + ")";
                            } else {
                                str = "não";
                            }
                            StringBuilder sbAppend2 = sbAppend.append(str).append("  ·  acelerômetro: ");
                            Intrinsics.checkNotNull(sensorList2);
                            sbAppend2.append(sensorList2.isEmpty() ^ true ? "SIM" : "não").append("\n");
                        } catch (Throwable t) {
                            sb.append("   não consegui consultar os sensores (" + t.getClass().getSimpleName() + ")\n");
                        }
                    } else {
                        sb.append("   Android " + Build.VERSION.SDK_INT + ": a consulta de sensores de gamepad exige Android 12+.\n");
                    }
                    n = n2;
                }
            }
            i2++;
            i = 0;
        }
        if (n == 0) {
            sb.append("Nenhum gamepad conectado. Pareie o Joy-Con / controle por Bluetooth e aperte um botão nele antes de testar.");
        } else {
            sb.append("\nSe aparecer “giroscópio: SIM”, o WaterVR consegue ler o movimento daquele controle. Se for “não”, o Android deste aparelho não expõe o giroscópio dele (comum em Joy-Con).");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
