package com.stormvr.app;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.LinearLayout;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SupportUi.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/stormvr/app/SupportUi;", "", "()V", "INSTAGRAM", "", "LIVEPIX", "TIKTOK", "YOUTUBE", "addTo", "", "c", "Landroid/content/Context;", "parent", "Landroid/widget/LinearLayout;", "open", "url", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SupportUi {
    public static final String INSTAGRAM = "https://www.instagram.com/oluke.skull/reels/";
    public static final SupportUi INSTANCE = new SupportUi();
    public static final String LIVEPIX = "https://livepix.gg/oluke";
    public static final String TIKTOK = "https://www.tiktok.com/@oluke28";
    public static final String YOUTUBE = "https://www.youtube.com/@OLUKE.F";

    private SupportUi() {
    }

    public final void open(Context c, String url) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            c.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
        } catch (Throwable th) {
            Toast.makeText(c, "Não consegui abrir: " + url, 1).show();
        }
    }

    public final void addTo(final Context c, LinearLayout parent) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinearLayout help = Ui.INSTANCE.section(c, "💜", "Me ajude a continuar melhorando o StormVR", "O StormVR é feito por uma pessoa só, no tempo livre. Se ele está te ajudando, qualquer valor no LivePix paga o tempo de desenvolvimento e garante mais novidades.");
        help.addView(Ui.INSTANCE.button(c, "💜  Apoiar pelo LivePix", true, new Function0<Unit>() { // from class: com.stormvr.app.SupportUi.addTo.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SupportUi.INSTANCE.open(c, SupportUi.LIVEPIX);
            }
        }));
        parent.addView(help);
        LinearLayout soc = Ui.INSTANCE.section(c, "🌐", "Minhas redes", "Vídeos, novidades e bastidores do projeto.");
        soc.addView(Ui.button$default(Ui.INSTANCE, c, "📸  Instagram  @oluke.skull", false, new Function0<Unit>() { // from class: com.stormvr.app.SupportUi.addTo.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SupportUi.INSTANCE.open(c, SupportUi.INSTAGRAM);
            }
        }, 4, null));
        soc.addView(Ui.button$default(Ui.INSTANCE, c, "🎵  TikTok  @oluke28", false, new Function0<Unit>() { // from class: com.stormvr.app.SupportUi.addTo.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SupportUi.INSTANCE.open(c, SupportUi.TIKTOK);
            }
        }, 4, null));
        soc.addView(Ui.button$default(Ui.INSTANCE, c, "▶️  YouTube  @OLUKE.F", false, new Function0<Unit>() { // from class: com.stormvr.app.SupportUi.addTo.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SupportUi.INSTANCE.open(c, SupportUi.YOUTUBE);
            }
        }, 4, null));
        parent.addView(soc);
        parent.addView(Ui.INSTANCE.label(c, "Obrigado por usar o StormVR! 💜", 13.0f, Ui.INSTANCE.getMUTED()));
    }
}
