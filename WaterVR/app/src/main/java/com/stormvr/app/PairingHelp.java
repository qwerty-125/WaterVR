package com.stormvr.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.Html;
import com.stormvr.app.moonlight.MoonlightActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Onboarding.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/stormvr/app/PairingHelp;", "", "()V", "HTML", "", "show", "", "a", "Landroid/app/Activity;", "ip", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PairingHelp {
    private static final String HTML = "O modo <b>SteamVR</b> mostra a tela do <b>seu computador</b> e <b>depende dele</b>: não funciona de forma independente. Antes de começar, o celular precisa estar <b>conectado e pareado</b> com o PC pelo Moonlight.<br><br><b>No celular</b><br>1. Toque em <b>Parear agora</b> (abre o Moonlight já com o PC).<br>2. Procure o computador na rede (ou digite o IP dele).<br>3. Toque nele.<br>4. Faça o <b>pareamento</b> com o PIN mostrado na tela.<br><br><b>No PC</b><br>1. Instale e configure o <b>Apollo</b> ou o <b>Sunshine</b>.<br>2. Deixe o PC na <b>mesma rede</b> do celular.<br>3. Abra a página do Sunshine (https://IP-DO-PC:47990), vá em <b>PIN</b> e <b>confirme</b> o pareamento pedido pelo celular.<br><br>Depois de parear, volte e toque em SteamVR de novo.";
    public static final PairingHelp INSTANCE = new PairingHelp();

    private PairingHelp() {
    }

    public final void show(final Activity a, final String ip) {
        Intrinsics.checkNotNullParameter(a, "a");
        String str = ip;
        String head = str == null || StringsKt.isBlank(str) ? "" : "O PC <b>" + ip + "</b> ainda não está pareado com o Moonlight.<br><br>";
        new AlertDialog.Builder(a).setTitle("Conecte e pareie o PC primeiro").setMessage(Html.fromHtml(head + HTML, 0)).setPositiveButton("Parear agora", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.PairingHelp$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PairingHelp.show$lambda$1(a, ip, dialogInterface, i);
            }
        }).setNegativeButton("Fechar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$1(Activity a, String $ip, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(a, "$a");
        Intent $this$show_u24lambda_u241_u24lambda_u240 = new Intent(a, (Class<?>) MoonlightActivity.class);
        String str = $ip;
        if (!(str == null || StringsKt.isBlank(str))) {
            $this$show_u24lambda_u241_u24lambda_u240.putExtra("pairIp", $ip);
        }
        a.startActivity($this$show_u24lambda_u241_u24lambda_u240);
    }
}
