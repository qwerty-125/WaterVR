package com.stormvr.app.net;

import android.app.Activity;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.stormvr.app.Prefs;
import com.stormvr.app.Ui;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetUi.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/stormvr/app/net/AuthorizedUi;", "", "()V", "addTo", "", "a", "Landroid/app/Activity;", "page", "Landroid/widget/LinearLayout;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AuthorizedUi {
    public static final AuthorizedUi INSTANCE = new AuthorizedUi();

    private AuthorizedUi() {
    }

    public final void addTo(Activity a, LinearLayout page) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(page, "page");
        LinearLayout sec = Ui.INSTANCE.section(a, "🔐", "Controle por outros dispositivos", "Dispositivos que já se conectaram a este aparelho como controle. Por padrão não há confirmação (quem usa o headset não tem como confirmar); ligue a opção abaixo se quiser aprovar cada novo controle.");
        final Prefs prefs = new Prefs(a);
        Switch $this$addTo_u24lambda_u241 = new Switch(a);
        $this$addTo_u24lambda_u241.setText("Exigir confirmação para novos controles (desligado = aceita na hora)");
        $this$addTo_u24lambda_u241.setTextColor(-1);
        $this$addTo_u24lambda_u241.setTextSize(14.0f);
        $this$addTo_u24lambda_u241.setChecked(prefs.getRequireAuth());
        $this$addTo_u24lambda_u241.setPadding(0, Ui.INSTANCE.dp(a, 10), 0, Ui.INSTANCE.dp(a, 6));
        $this$addTo_u24lambda_u241.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.net.AuthorizedUi$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AuthorizedUi.addTo$lambda$1$lambda$0(prefs, compoundButton, z);
            }
        });
        Switch $this$addTo_u24lambda_u243 = new Switch(a);
        $this$addTo_u24lambda_u243.setText("Aparecer na lista de outros WaterVR");
        $this$addTo_u24lambda_u243.setTextColor(-1);
        $this$addTo_u24lambda_u243.setTextSize(14.0f);
        $this$addTo_u24lambda_u243.setChecked(prefs.getDiscoverable());
        $this$addTo_u24lambda_u243.setPadding(0, Ui.INSTANCE.dp(a, 6), 0, Ui.INSTANCE.dp(a, 6));
        $this$addTo_u24lambda_u243.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.net.AuthorizedUi$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AuthorizedUi.addTo$lambda$3$lambda$2(prefs, compoundButton, z);
            }
        });
        sec.addView($this$addTo_u24lambda_u241);
        sec.addView($this$addTo_u24lambda_u243);
        sec.addView(Ui.INSTANCE.label(a, "Com a opção ligada, controles-celular de IPs não aprovados são bloqueados (apps antigos podem ser liberados pelo IP abaixo). ESP32 por Wi-Fi não é afetado.", 12.0f, Ui.INSTANCE.getMUTED()));
        LinearLayout box = new LinearLayout(a);
        box.setOrientation(1);
        sec.addView(box);
        addTo$render(box, a);
        page.addView(sec);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$lambda$1$lambda$0(Prefs prefs, CompoundButton compoundButton, boolean on) {
        Intrinsics.checkNotNullParameter(prefs, "$prefs");
        prefs.setRequireAuth(on);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$lambda$3$lambda$2(Prefs prefs, CompoundButton compoundButton, boolean on) {
        Intrinsics.checkNotNullParameter(prefs, "$prefs");
        prefs.setDiscoverable(on);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$render(final LinearLayout box, final Activity $a) {
        String[] it;
        box.removeAllViews();
        List<String[]> listAuthorizedList = Discovery.INSTANCE.authorizedList($a);
        if (listAuthorizedList.isEmpty()) {
            box.addView(Ui.INSTANCE.label($a, "Nenhum dispositivo autorizado.", 13.0f, Ui.INSTANCE.getMUTED()));
        }
        for (final String[] e : listAuthorizedList) {
            box.addView(Ui.button$default(Ui.INSTANCE, $a, e[1] + "  ·  " + e[3] + "   —   remover", false, new Function0<Unit>() { // from class: com.stormvr.app.net.AuthorizedUi$addTo$render$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Discovery.INSTANCE.revoke($a, e[0]);
                    AuthorizedUi.addTo$render(box, $a);
                }
            }, 4, null));
        }
        final String b = Discovery.INSTANCE.getLastBlockedIp();
        boolean z = false;
        if (!(b.length() > 0)) {
            return;
        }
        List<String[]> $this$none$iv = listAuthorizedList;
        if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
            z = true;
        } else {
            Iterator it2 = $this$none$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                } else {
                    Object element$iv = it2.next();
                    it = (String[]) element$iv;
                }
            } while (!Intrinsics.areEqual(it[3], b));
        }
        if (z) {
            box.addView(Ui.INSTANCE.button($a, "Autorizar o IP " + b + " (bloqueado recentemente)", true, new Function0<Unit>() { // from class: com.stormvr.app.net.AuthorizedUi$addTo$render$3
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Discovery.INSTANCE.authorizeIp($a, b);
                    Discovery.INSTANCE.setLastBlockedIp("");
                    AuthorizedUi.addTo$render(box, $a);
                }
            }));
        }
    }
}
