package com.stormvr.app.net;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.stormvr.app.Ui;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetUi.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\u0010\fJ\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\nH\u0002J\b\u0010\u001b\u001a\u00020\u000bH\u0002J\u0006\u0010\u001c\u001a\u00020\u000bJ\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\nH\u0002J\u0006\u0010\u001e\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/stormvr/app/net/DevicesSection;", "", "a", "Landroid/app/Activity;", "connectedIps", "Lkotlin/Function0;", "", "", "onAuthorized", "Lkotlin/Function1;", "Lcom/stormvr/app/net/Discovery$Peer;", "", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "box", "Landroid/widget/LinearLayout;", "busyId", "cancel", "cb", "started", "", "status", "Landroid/widget/TextView;", "view", "getView", "()Landroid/widget/LinearLayout;", "connect", "p", "render", "start", "stateText", "stop", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DevicesSection {
    private final Activity a;
    private final LinearLayout box;
    private String busyId;
    private Function0<Unit> cancel;
    private final Function0<Unit> cb;
    private final Function0<Set<String>> connectedIps;
    private final Function1<Discovery.Peer, Unit> onAuthorized;
    private boolean started;
    private final TextView status;
    private final LinearLayout view;

    /* JADX WARN: Multi-variable type inference failed */
    public DevicesSection(Activity a, Function0<? extends Set<String>> connectedIps, Function1<? super Discovery.Peer, Unit> onAuthorized) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(connectedIps, "connectedIps");
        Intrinsics.checkNotNullParameter(onAuthorized, "onAuthorized");
        this.a = a;
        this.connectedIps = (Function0) connectedIps;
        this.onAuthorized = (Function1) onAuthorized;
        this.view = Ui.INSTANCE.section(this.a, "🔎", "Dispositivos na rede", "Outros WaterVR na mesma rede Wi-Fi: celulares (headset) e computadores com o driver. Toque em “Conectar como controle”.");
        this.status = Ui.INSTANCE.label(this.a, "Procurando…", 12.5f, Ui.INSTANCE.getMUTED());
        LinearLayout $this$box_u24lambda_u240 = new LinearLayout(this.a);
        $this$box_u24lambda_u240.setOrientation(1);
        this.box = $this$box_u24lambda_u240;
        this.cb = new Function0<Unit>() { // from class: com.stormvr.app.net.DevicesSection$cb$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DevicesSection.this.render();
            }
        };
        this.view.addView(this.status);
        this.view.addView(this.box);
    }

    public final LinearLayout getView() {
        return this.view;
    }

    public final void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        Discovery.INSTANCE.acquire(this.a);
        Discovery.INSTANCE.startScan(this.cb);
        render();
    }

    public final void stop() {
        if (this.started) {
            this.started = false;
            Discovery.INSTANCE.stopScan(this.cb);
            Discovery.INSTANCE.release();
            Function0<Unit> function0 = this.cancel;
            if (function0 != null) {
                function0.invoke();
            }
            this.cancel = null;
        }
    }

    private final String stateText(Discovery.Peer p) {
        if (p.isPc() && p.getDriver()) {
            return "SteamVR aberto com o driver WaterVR";
        }
        if (p.isPc()) {
            return "PC com o agente WaterVR (SteamVR fechado)";
        }
        if (Intrinsics.areEqual(p.getState(), "headset")) {
            return "headset ativo (Sala VR)";
        }
        return Intrinsics.areEqual(p.getState(), "controller") ? "em modo controle" : "disponível";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void render() {
        this.box.removeAllViews();
        List<Discovery.Peer> list = Discovery.INSTANCE.list();
        this.status.setText(!list.isEmpty() ? list.size() + " dispositivo(s) encontrado(s)" : "Nenhum dispositivo encontrado ainda. Confira se os dois estão na mesma rede Wi-Fi, com o WaterVR aberto (no PC: o agente WaterVR instalado).");
        Set<String> setInvoke = this.connectedIps.invoke();
        float d = this.a.getResources().getDisplayMetrics().density;
        for (final Discovery.Peer p : list) {
            LinearLayout row = new LinearLayout(this.a);
            row.setOrientation(1);
            row.setBackground(Ui.INSTANCE.round(Ui.INSTANCE.getCARD2(), 16, this.a, Ui.INSTANCE.getSTROKE()));
            float f = 14;
            float f2 = 12;
            row.setPadding((int) (f * d), (int) (f2 * d), (int) (f * d), (int) (f2 * d));
            LinearLayout.LayoutParams $this$render_u24lambda_u242_u24lambda_u241 = new LinearLayout.LayoutParams(-1, -2);
            $this$render_u24lambda_u242_u24lambda_u241.topMargin = (int) (8 * d);
            row.setLayoutParams($this$render_u24lambda_u242_u24lambda_u241);
            TextView $this$render_u24lambda_u243 = new TextView(this.a);
            $this$render_u24lambda_u243.setText((p.isPc() ? "🖥  " : "📱  ") + p.getName());
            $this$render_u24lambda_u243.setTextSize(16.0f);
            $this$render_u24lambda_u243.setTextColor(-1);
            row.addView($this$render_u24lambda_u243);
            TextView $this$render_u24lambda_u244 = new TextView(this.a);
            String str = "";
            $this$render_u24lambda_u244.setText(p.getIp() + "  ·  " + (p.isPc() ? "PC" : "Celular") + ((!(true ^ StringsKt.isBlank(p.getModel())) || Intrinsics.areEqual(p.getModel(), p.getName())) ? "" : "  ·  " + p.getModel()));
            $this$render_u24lambda_u244.setTextSize(12.5f);
            $this$render_u24lambda_u244.setTextColor(Ui.INSTANCE.getMUTED());
            row.addView($this$render_u24lambda_u244);
            final boolean connected = setInvoke.contains(p.getIp());
            boolean known = Discovery.INSTANCE.knownPeer(this.a, p.getId());
            TextView $this$render_u24lambda_u245 = new TextView(this.a);
            String strStateText = connected ? "conectado como controle" : stateText(p);
            if (!connected && known) {
                str = "  ·  autorizado";
            }
            $this$render_u24lambda_u245.setText("● " + strStateText + str);
            $this$render_u24lambda_u245.setTextSize(12.5f);
            Ui ui = Ui.INSTANCE;
            $this$render_u24lambda_u245.setTextColor(connected ? ui.getOK() : ui.getMUTED());
            $this$render_u24lambda_u245.setPadding(0, (int) (4 * d), 0, 0);
            row.addView($this$render_u24lambda_u245);
            final boolean busy = Intrinsics.areEqual(this.busyId, p.getId());
            row.addView(Ui.INSTANCE.button(this.a, connected ? "Conectado ✓" : busy ? "Aguardando…" : "Conectar como controle", !connected, new Function0<Unit>() { // from class: com.stormvr.app.net.DevicesSection.render.4
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (!connected && !busy) {
                        DevicesSection.this.connect(p);
                    }
                }
            }));
            this.box.addView(row);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, android.app.AlertDialog, java.lang.Object] */
    public final void connect(final Discovery.Peer p) {
        StringBuilder sb;
        String str;
        AlertDialog alertDialog;
        boolean known = Discovery.INSTANCE.knownPeer(this.a, p.getId());
        this.busyId = p.getId();
        render();
        final Ref.ObjectRef dlg = new Ref.ObjectRef();
        final Function0<Unit> function0RequestAuth = Discovery.INSTANCE.requestAuth(this.a, p, "", new Function1<Integer, Unit>() { // from class: com.stormvr.app.net.DevicesSection$connect$cancelFn$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int r) {
                AlertDialog alertDialog2;
                AlertDialog alertDialog3;
                AlertDialog alertDialog4;
                AlertDialog alertDialog5 = null;
                switch (r) {
                    case 0:
                        if (dlg.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dlg");
                            alertDialog2 = null;
                        } else {
                            alertDialog2 = (AlertDialog) dlg.element;
                        }
                        alertDialog2.dismiss();
                        DevicesSection.this.busyId = null;
                        Toast.makeText(DevicesSection.this.a, "\"" + p.getName() + "\" recusou a conexão.", 1).show();
                        DevicesSection.this.render();
                        break;
                    case 1:
                        if (dlg.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dlg");
                            alertDialog3 = null;
                        } else {
                            alertDialog3 = (AlertDialog) dlg.element;
                        }
                        alertDialog3.dismiss();
                        DevicesSection.this.busyId = null;
                        Toast.makeText(DevicesSection.this.a, "Autorizado por \"" + p.getName() + "\".", 0).show();
                        DevicesSection.this.onAuthorized.invoke(p);
                        DevicesSection.this.render();
                        break;
                    case 2:
                        if (dlg.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dlg");
                        } else {
                            alertDialog5 = (AlertDialog) dlg.element;
                        }
                        alertDialog5.setMessage("Toque em Permitir em \"" + p.getName() + "\".\n\nSe ele estiver no headset, tire o celular e abra o WaterVR para permitir.");
                        break;
                    default:
                        if (dlg.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dlg");
                            alertDialog4 = null;
                        } else {
                            alertDialog4 = (AlertDialog) dlg.element;
                        }
                        alertDialog4.dismiss();
                        DevicesSection.this.busyId = null;
                        Toast.makeText(DevicesSection.this.a, "Sem resposta de \"" + p.getName() + "\". Abra o WaterVR nele e tente de novo.", 1).show();
                        DevicesSection.this.render();
                        break;
                }
            }
        });
        this.cancel = function0RequestAuth;
        AlertDialog.Builder title = new AlertDialog.Builder(this.a).setTitle(known ? "Conectando…" : "Pedindo permissão");
        String name = p.getName();
        if (known) {
            sb = new StringBuilder();
            str = "Conectando a \"";
        } else {
            sb = new StringBuilder();
            str = "Enviando o pedido para \"";
        }
        Object Create = title.setMessage(sb.append(str).append(name).append("\"…").toString()).setNegativeButton("Cancelar", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.net.DevicesSection$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DevicesSection.connect$lambda$6(function0RequestAuth, DevicesSection.this, dialogInterface, i);
            }
        }).setCancelable(false).create();
        Intrinsics.checkNotNullExpressionValue(Create, "create(...)");
        dlg.element = Create;
        if (dlg.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dlg");
            alertDialog = null;
        } else {
            alertDialog = (AlertDialog) dlg.element;
        }
        alertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connect$lambda$6(Function0 cancelFn, DevicesSection this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(cancelFn, "$cancelFn");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        cancelFn.invoke();
        this$0.busyId = null;
        this$0.render();
    }
}
