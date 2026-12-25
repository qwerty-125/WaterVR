package com.stormvr.app.shizuku;

import com.stormvr.app.util.KtDefaults;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.stormvr.app.Ui;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShizukuPanel.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/stormvr/app/shizuku/ShizukuPanel;", "", "()V", "build", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "Panel", "Quad", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShizukuPanel {
    public static final ShizukuPanel INSTANCE = new ShizukuPanel();

    private ShizukuPanel() {
    }

    public final View build(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return new Panel(ctx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ShizukuPanel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0012H\u0014J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0016H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/stormvr/app/shizuku/ShizukuPanel$Panel;", "Landroid/widget/LinearLayout;", "Lcom/stormvr/app/shizuku/ShizukuManager$Listener;", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)V", "testOut", "", "testing", "", "chip", "Landroid/widget/TextView;", "text", "color", "", "dp", "v", "onAttachedToWindow", "", "onDetachedFromWindow", "onShizukuChanged", "info", "Lcom/stormvr/app/shizuku/ShizukuInfo;", "render", "i", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class Panel extends LinearLayout implements ShizukuManager.Listener {
        private String testOut;
        private boolean testing;

        /* JADX INFO: compiled from: ShizukuPanel.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ShizukuState.values().length];
                try {
                    iArr[ShizukuState.NOT_INSTALLED.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ShizukuState.NOT_RUNNING.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ShizukuState.OUTDATED.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ShizukuState.WAITING_PERMISSION.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[ShizukuState.CONNECTED.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Panel(Context ctx) {
            super(ctx);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            this.testOut = "";
            setOrientation(1);
            setPadding(Ui.INSTANCE.dp(ctx, 4), Ui.INSTANCE.dp(ctx, 6), Ui.INSTANCE.dp(ctx, 4), Ui.INSTANCE.dp(ctx, 24));
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            ShizukuManager.INSTANCE.addListener(this);
            ShizukuManager.INSTANCE.refresh();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            ShizukuManager.INSTANCE.removeListener(this);
            super.onDetachedFromWindow();
        }

        @Override // com.stormvr.app.shizuku.ShizukuManager.Listener
        public void onShizukuChanged(ShizukuInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            render(info);
        }

        private final int dp(int v) {
            Ui ui = Ui.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return ui.dp(context, v);
        }

        private final TextView chip(String text, int color) {
            TextView $this$chip_u24lambda_u242 = new TextView(getContext());
            $this$chip_u24lambda_u242.setText(text);
            $this$chip_u24lambda_u242.setTextSize(15.0f);
            $this$chip_u24lambda_u242.setTextColor(-1);
            $this$chip_u24lambda_u242.setGravity(17);
            $this$chip_u24lambda_u242.setPadding(dp(16), dp(9), dp(16), dp(9));
            GradientDrawable $this$chip_u24lambda_u242_u24lambda_u240 = new GradientDrawable();
            $this$chip_u24lambda_u242_u24lambda_u240.setColor(color);
            $this$chip_u24lambda_u242_u24lambda_u240.setCornerRadius(dp(22));
            $this$chip_u24lambda_u242.setBackground($this$chip_u24lambda_u242_u24lambda_u240);
            LinearLayout.LayoutParams $this$chip_u24lambda_u242_u24lambda_u241 = new LinearLayout.LayoutParams(-2, -2);
            $this$chip_u24lambda_u242_u24lambda_u241.topMargin = dp(10);
            $this$chip_u24lambda_u242_u24lambda_u241.bottomMargin = dp(4);
            $this$chip_u24lambda_u242.setLayoutParams($this$chip_u24lambda_u242_u24lambda_u241);
            return $this$chip_u24lambda_u242;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void render(final ShizukuInfo i) {
            Quad quad;
            String str;
            LinearLayout how;
            removeAllViews();
            final Context c = getContext();
            switch (WhenMappings.$EnumSwitchMapping$0[i.getState().ordinal()]) {
                case 1:
                    quad = new Quad("⚪", "Não instalado", Color.rgb(75, 92, 108), "O app Shizuku não está neste aparelho. Instale-o e volte aqui.");
                    break;
                case 2:
                    quad = new Quad("🟠", "Não ativado", Color.rgb(196, 120, 30), "O Shizuku está instalado, mas o serviço dele não está rodando. Inicie-o pela depuração sem fio (veja abaixo).");
                    break;
                case 3:
                    quad = new Quad("🔴", "Shizuku desatualizado", Color.rgb(190, 50, 70), "O serviço é de uma versão antiga. Atualize o app Shizuku.");
                    break;
                case 4:
                    int iRgb = Color.rgb(170, 140, 20);
                    if (i.getDeniedPermanently()) {
                        str = "A autorização foi negada com “não perguntar de novo”. Abra o Shizuku › Apps autorizados e permita o WaterVR.";
                    } else {
                        str = i.getDenied() ? "A autorização foi negada. Toque em “Autorizar o WaterVR” para pedir de novo." : "O Shizuku está ativo. Falta você autorizar o WaterVR (toque no botão abaixo e confirme).";
                    }
                    quad = new Quad("🟡", "Aguardando autorização", iRgb, str);
                    break;
                case 5:
                    quad = new Quad("🟢", "Conectado", Color.rgb(46, 150, 90), "O WaterVR está autorizado e pode usar operações privilegiadas.");
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String emoji = quad.getA();
            String name = quad.getB();
            int color = quad.getC();
            String why = quad.getD();
            Ui ui = Ui.INSTANCE;
            Intrinsics.checkNotNull(c);
            LinearLayout st = ui.section(c, "🔐", "Shizuku", "Operações privilegiadas sem root (Android 11 ou superior).");
            st.addView(chip(emoji + "  " + name, color));
            st.addView(Ui.INSTANCE.label(c, why, 13.5f, -1));
            if (i.getState() == ShizukuState.CONNECTED) {
                st.addView(Ui.INSTANCE.label(c, "✅  O WaterVR recebeu autorização do Shizuku.", 14.0f, Ui.INSTANCE.getOK()));
                st.addView(Ui.INSTANCE.label(c, "Modo do serviço: " + i.getModeName() + "   ·   versão " + (i.getServerVersion() >= 0 ? Integer.valueOf(i.getServerVersion()) : "?") + "   ·   canal de comandos: " + (i.getShellReady() ? "aberto" : "abre no primeiro comando"), 12.5f, Ui.INSTANCE.getMUTED()));
            } else if (i.getServiceRunning()) {
                st.addView(Ui.INSTANCE.label(c, "Serviço ativo (versão " + (i.getServerVersion() >= 0 ? Integer.valueOf(i.getServerVersion()) : "?") + ", modo " + i.getModeName() + ").", 12.5f, Ui.INSTANCE.getMUTED()));
            }
            addView(st);
            LinearLayout act = Ui.INSTANCE.card(c);
            act.addView(Ui.INSTANCE.button(c, (i.getInstalled() || i.getServiceRunning()) ? "Abrir o Shizuku" : "Instalar o Shizuku (site oficial)", i.getState() == ShizukuState.NOT_INSTALLED || i.getState() == ShizukuState.NOT_RUNNING, new Function0<Unit>() { // from class: com.stormvr.app.shizuku.ShizukuPanel$Panel$render$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
                    Context c2 = c;
                    Intrinsics.checkNotNullExpressionValue(c2, "$c");
                    boolean opened = shizukuManager.openShizuku(c2);
                    if (opened) {
                        return;
                    }
                    if (i.getInstalled() || i.getServiceRunning()) {
                        Toast.makeText(c, "Não foi possível abrir o Shizuku.", 0).show();
                    }
                }
            }));
            if (i.getState() == ShizukuState.WAITING_PERMISSION) {
                act.addView(Ui.INSTANCE.button(c, "Autorizar o WaterVR", true, new Function0<Unit>() { // from class: com.stormvr.app.shizuku.ShizukuPanel$Panel$render$2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (!ShizukuManager.INSTANCE.requestPermission()) {
                            Toast.makeText(c, ShizukuManager.INSTANCE.getInfo().getDeniedPermanently() ? "Permita o WaterVR em Shizuku › Apps autorizados." : "Não foi possível pedir a autorização agora.", 1).show();
                        }
                    }
                }));
            }
            act.addView(Ui.button$default(Ui.INSTANCE, c, "Verificar novamente", false, new Function0<Unit>() { // from class: com.stormvr.app.shizuku.ShizukuPanel$Panel$render$3

                /* JADX INFO: compiled from: ShizukuPanel.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[ShizukuState.values().length];
                        try {
                            iArr[ShizukuState.CONNECTED.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[ShizukuState.WAITING_PERMISSION.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[ShizukuState.NOT_RUNNING.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        try {
                            iArr[ShizukuState.OUTDATED.ordinal()] = 4;
                        } catch (NoSuchFieldError e4) {
                        }
                        try {
                            iArr[ShizukuState.NOT_INSTALLED.ordinal()] = 5;
                        } catch (NoSuchFieldError e5) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    String str2;
                    ShizukuInfo n = ShizukuManager.INSTANCE.refresh();
                    Context context = c;
                    switch (WhenMappings.$EnumSwitchMapping$0[n.getState().ordinal()]) {
                        case 1:
                            str2 = "Shizuku conectado e WaterVR autorizado.";
                            break;
                        case 2:
                            str2 = "Shizuku ativo; falta autorizar o WaterVR.";
                            break;
                        case 3:
                            str2 = "Shizuku instalado, mas não ativado.";
                            break;
                        case 4:
                            str2 = "Shizuku desatualizado.";
                            break;
                        case 5:
                            str2 = "Shizuku não instalado.";
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    Toast.makeText(context, str2, 0).show();
                }
            }, 4, null));
            if (i.getState() == ShizukuState.CONNECTED) {
                act.addView(Ui.button$default(Ui.INSTANCE, c, this.testing ? "Executando…" : "Executar teste (comando “id”)", false, new Function0<Unit>() { // from class: com.stormvr.app.shizuku.ShizukuPanel$Panel$render$4
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (Panel.this.testing) {
                            return;
                        }
                        Panel.this.testing = true;
                        Panel.this.testOut = "";
                        Panel.this.render(ShizukuManager.INSTANCE.getInfo());
                        ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
                        final ShizukuPanel.Panel panel = Panel.this;
                        ShizukuManager.exec$default(shizukuManager, "id", 0L, new Function1<ShellResult, Unit>() { // from class: com.stormvr.app.shizuku.ShizukuPanel$Panel$render$4.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ShellResult shellResult) {
                                invoke2(shellResult);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(ShellResult r) {
                                StringBuilder sbAppend;
                                Intrinsics.checkNotNullParameter(r, "r");
                                panel.testing = false;
                                ShizukuPanel.Panel panel2 = panel;
                                if (r.getOk()) {
                                    sbAppend = new StringBuilder().append("✔ ").append(r.text());
                                } else {
                                    String strText = r.text();
                                    if (strText.length() == 0) {
                                        strText = "código " + r.getExitCode();
                                    }
                                    sbAppend = new StringBuilder().append("✖ ").append((Object) strText);
                                }
                                panel2.testOut = sbAppend.toString();
                                panel.render(ShizukuManager.INSTANCE.getInfo());
                            }
                        }, 2, null);
                    }
                }, 4, null));
                if (this.testOut.length() > 0) {
                    act.addView(Ui.INSTANCE.label(c, this.testOut, 12.5f, KtDefaults.startsWith(this.testOut, "✔", false, 2, (Object) null) ? Ui.INSTANCE.getOK() : Color.rgb(255, 150, 160)));
                }
            }
            addView(act);
            int sdk = Build.VERSION.SDK_INT;
            LinearLayout how2 = Ui.INSTANCE.section(c, "📶", "Ativar por depuração sem fio", sdk >= 30 ? "Sem PC e sem root. Precisa de Wi-Fi conectado." : "Seu Android é anterior ao 11: não há depuração sem fio.");
            if (sdk >= 30) {
                how2.addView(Ui.INSTANCE.label(c, "1. Instale o Shizuku (Google Play ou shizuku.rikka.app) e conecte o celular a uma rede Wi-Fi.\n2. Configurações › Sobre o telefone › toque 7 vezes em “Número da versão” (ativa o modo desenvolvedor).\n3. Configurações › Opções do desenvolvedor › ative a “Depuração sem fio”.\n4. Abra o Shizuku › “Iniciar via depuração sem fio” e siga o pareamento (próximo cartão).\n5. Volte ao WaterVR, toque em “Verificar novamente” e depois em “Autorizar o WaterVR”.", 13.5f, -1));
                how = how2;
                how.addView(Ui.button$default(Ui.INSTANCE, c, "Abrir as opções do desenvolvedor", false, new Function0<Unit>() { // from class: com.stormvr.app.shizuku.ShizukuPanel$Panel$render$5
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ShizukuManager shizukuManager = ShizukuManager.INSTANCE;
                        Context c2 = c;
                        Intrinsics.checkNotNullExpressionValue(c2, "$c");
                        if (!shizukuManager.openDeveloperOptions(c2)) {
                            Toast.makeText(c, "Abra Configurações › Opções do desenvolvedor.", 1).show();
                        }
                    }
                }, 4, null));
            } else {
                how = how2;
                how.addView(Ui.INSTANCE.label(c, "No Android 10 ou anterior o Shizuku precisa ser iniciado por um computador (ADB, comando no app Shizuku) ou por root. O WaterVR usa o Shizuku do mesmo jeito depois de ativo.", 13.5f, -1));
            }
            addView(how);
            LinearLayout pair = Ui.INSTANCE.section(c, "🔗", "Pareamento inicial (só na primeira vez)", "Android 11 ou superior.");
            pair.addView(Ui.INSTANCE.label(c, "• Em Opções do desenvolvedor › Depuração sem fio, toque em “Parear dispositivo com código de pareamento”: aparece um código de 6 dígitos.\n• Sem fechar essa janela, puxe a barra de notificações e responda à notificação do Shizuku digitando o código. No Android 11 use o modo de janela dividida ou flutuante se a janela fechar.\n• Depois de “Pareamento concluído”, abra o Shizuku e toque em “Iniciar”.\n• Sem root, o Shizuku para quando o celular reinicia: basta abrir o Shizuku e tocar em “Iniciar” de novo (o pareamento não se repete; precisa de Wi-Fi no Android 11 e 12).\n• Os nomes dos menus mudam um pouco entre fabricantes (Samsung, Xiaomi, Motorola...).", 13.5f, -1));
            addView(pair);
            LinearLayout note = Ui.INSTANCE.section(c, "ℹ️", "O que o Shizuku permite", null);
            note.addView(Ui.INSTANCE.label(c, "O WaterVR só ganha o poder do serviço Shizuku (ADB/shell ou root, conforme você iniciou). Ele não dá acesso a tudo: o Android continua bloqueando o que o usuário shell também não pode fazer. A autorização é sua e pode ser retirada a qualquer momento no app Shizuku.", 13.0f, Ui.INSTANCE.getMUTED()));
            addView(note);
        }
    }

    /* JADX INFO: compiled from: ShizukuPanel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/stormvr/app/shizuku/ShizukuPanel$Quad;", "", "a", "", "b", "c", "", "d", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getA", "()Ljava/lang/String;", "getB", "getC", "()I", "getD", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final /* data */ class Quad {
        private final String a;
        private final String b;
        private final int c;
        private final String d;

        public static /* synthetic */ Quad copy$default(Quad quad, String str, String str2, int i, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = quad.a;
            }
            if ((i2 & 2) != 0) {
                str2 = quad.b;
            }
            if ((i2 & 4) != 0) {
                i = quad.c;
            }
            if ((i2 & 8) != 0) {
                str3 = quad.d;
            }
            return quad.copy(str, str2, i, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getC() {
            return this.c;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getD() {
            return this.d;
        }

        public final Quad copy(String a, String b, int c, String d) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            Intrinsics.checkNotNullParameter(d, "d");
            return new Quad(a, b, c, d);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Quad)) {
                return false;
            }
            Quad quad = (Quad) other;
            return Intrinsics.areEqual(this.a, quad.a) && Intrinsics.areEqual(this.b, quad.b) && this.c == quad.c && Intrinsics.areEqual(this.d, quad.d);
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "Quad(a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + ")";
        }

        public Quad(String a, String b, int c, String d) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            Intrinsics.checkNotNullParameter(d, "d");
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
        }




    }
}
