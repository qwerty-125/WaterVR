package com.stormvr.app.net;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.Toast;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetUi.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\bJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/stormvr/app/net/AuthPrompt;", "", "()V", "shown", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "attach", "", "a", "Landroid/app/Activity;", "detach", "show", "r", "Lcom/stormvr/app/net/Discovery$AuthRequest;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AuthPrompt {
    public static final AuthPrompt INSTANCE = new AuthPrompt();
    private static final HashSet<String> shown = new HashSet<>();

    private AuthPrompt() {
    }

    public final void attach(final Activity a) {
        Intrinsics.checkNotNullParameter(a, "a");
        Discovery.INSTANCE.setOnAuthRequest(new Function1<Discovery.AuthRequest, Unit>() { // from class: com.stormvr.app.net.AuthPrompt.attach.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Discovery.AuthRequest authRequest) {
                invoke2(authRequest);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Discovery.AuthRequest r) {
                Intrinsics.checkNotNullParameter(r, "r");
                AuthPrompt.INSTANCE.show(a, r);
            }
        });
        for (Discovery.AuthRequest r : Discovery.INSTANCE.pendingRequests()) {
            show(a, r);
        }
    }

    public final void detach() {
        Discovery.INSTANCE.setOnAuthRequest(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void show(final Activity a, final Discovery.AuthRequest r) {
        if (a.isFinishing()) {
            return;
        }
        if (!shown.add(r.getId() + r.getCode() + r.getAt())) {
            return;
        }
        String what = Intrinsics.areEqual(r.getKind(), "pc") ? "o computador" : "o celular";
        new AlertDialog.Builder(a).setTitle("Permitir controle?").setMessage("\"" + r.getName() + "\" (" + r.getIp() + ") — " + what + " — quer funcionar como controle deste dispositivo.\n\nSe foi você que pediu, toque em Permitir (só pergunto esta vez). Se não, toque em Recusar.").setPositiveButton("Permitir", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.net.AuthPrompt$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AuthPrompt.show$lambda$0(a, r, dialogInterface, i);
            }
        }).setNegativeButton("Recusar", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.net.AuthPrompt$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AuthPrompt.show$lambda$1(r, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$0(Activity a, Discovery.AuthRequest r, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(a, "$a");
        Intrinsics.checkNotNullParameter(r, "$r");
        Discovery.INSTANCE.approve(a, r);
        Toast.makeText(a, "\"" + r.getName() + "\" autorizado.", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$1(Discovery.AuthRequest r, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(r, "$r");
        Discovery.INSTANCE.deny(r);
    }
}
