package com.stormvr.app.moonlight;

import com.stormvr.app.util.KtDefaults;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.limelight.binding.crypto.AndroidCryptoProvider;
import com.limelight.nvstream.http.ComputerDetails;
import com.limelight.nvstream.http.NvApp;
import com.limelight.nvstream.http.NvHTTP;
import com.limelight.nvstream.http.PairingManager;
import com.stormvr.app.Immersive;
import com.stormvr.app.StormActivity;
import com.stormvr.app.Ui;
import com.stormvr.app.applauncher.ExternalAppSession;
import com.stormvr.app.net.Discovery;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MoonlightActivity.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020%H\u0002J\"\u00100\u001a\u00020%2\u0018\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001c02H\u0002J\u0010\u00103\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u0014H\u0002J\b\u00105\u001a\u00020%H\u0002J\b\u00106\u001a\u00020%H\u0016J\u0012\u00107\u001a\u00020%2\b\u00108\u001a\u0004\u0018\u000109H\u0014J\b\u0010:\u001a\u00020%H\u0014J\b\u0010;\u001a\u00020%H\u0014J\u0010\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020\fH\u0002J\u0010\u0010A\u001a\u00020%2\u0006\u0010@\u001a\u00020\fH\u0002J\b\u0010B\u001a\u00020%H\u0002J\b\u0010C\u001a\u00020%H\u0002J\b\u0010D\u001a\u00020%H\u0002J\b\u0010E\u001a\u00020%H\u0002J\u0010\u0010F\u001a\u00020%2\u0006\u0010G\u001a\u00020\fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/stormvr/app/moonlight/MoonlightActivity;", "Lcom/stormvr/app/StormActivity;", "()V", "brBtn", "Landroid/widget/Button;", "disc", "Lcom/stormvr/app/moonlight/PcDiscovery;", "etIp", "Landroid/widget/EditText;", "fillBtn", "found", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "foundBox", "Landroid/widget/LinearLayout;", "fpsBtn", "list", "mouseBtn", "navId", "", "getNavId", "()I", "overlay", "Landroid/view/View;", "padBtn", "pairToken", "phoneRes", "Lkotlin/Pair;", "ptrBtn0", "ptrBtn1", "ptrSameBtn", "resBtn", "rootFrame", "Landroid/widget/FrameLayout;", "scanCb", "Lkotlin/Function0;", "", "st", "Lcom/stormvr/app/moonlight/MoonlightStore;", "tvAppBtn", "tvAskBtn", "tvAudioBtn", "tvStatus", "Landroid/widget/TextView;", "build", "Landroid/widget/ScrollView;", "chooseTvApp", "cycleRes", "o", "", "dp", "v", "hidePinOverlay", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "onWindowFocusChanged", "hasFocus", "", "openApps", "ip", "pair", "refreshList", "refreshQuality", "refreshTv", "renderFound", "status", "t", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MoonlightActivity extends StormActivity {
    private Button brBtn;
    private PcDiscovery disc;
    private EditText etIp;
    private Button fillBtn;
    private LinearLayout foundBox;
    private Button fpsBtn;
    private LinearLayout list;
    private Button mouseBtn;
    private View overlay;
    private Button padBtn;
    private int pairToken;
    private Button ptrBtn0;
    private Button ptrBtn1;
    private Button ptrSameBtn;
    private Button resBtn;
    private FrameLayout rootFrame;
    private MoonlightStore st;
    private Button tvAppBtn;
    private Button tvAskBtn;
    private Button tvAudioBtn;
    private TextView tvStatus;
    private final LinkedHashMap<String, String> found = new LinkedHashMap<>();
    private final Function0<Unit> scanCb = new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity$scanCb$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MoonlightActivity.this.renderFound();
        }
    };
    private Pair<Integer, Integer> phoneRes = TuplesKt.to(0, 0);

    @Override // com.stormvr.app.StormActivity
    protected int getNavId() {
        return 2;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            Immersive.INSTANCE.apply(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0078  */
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        boolean z;
        super.onCreate(savedInstanceState);
        Immersive.INSTANCE.apply(this);
        this.st = new MoonlightStore(this);
        getWindow().addFlags(128);
        FrameLayout $this$onCreate_u24lambda_u240 = new FrameLayout(this);
        $this$onCreate_u24lambda_u240.addView(build(), new FrameLayout.LayoutParams(-1, -1));
        this.rootFrame = $this$onCreate_u24lambda_u240;
        FrameLayout frameLayout = this.rootFrame;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFrame");
            frameLayout = null;
        }
        setContentView(frameLayout);
        refreshList();
        // Só segue para o pareamento se veio um IP e ele ainda não está pareado.
        final String ip = getIntent().getStringExtra("pairIp");
        if (ip != null) {
            if (!StringsKt.isBlank(ip) && !this.st.paired(ip)) {
                MoonlightStore moonlightStore2 = this.st;
                if (moonlightStore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore2 = null;
                }
                moonlightStore2.addHost(ip);
                refreshList();
                FrameLayout frameLayout3 = this.rootFrame;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootFrame");
                } else {
                    frameLayout2 = frameLayout3;
                }
                frameLayout2.post(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        MoonlightActivity.onCreate$lambda$3$lambda$2(MoonlightActivity.this, ip);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3$lambda$2(MoonlightActivity this$0, String ip) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        this$0.pair(ip);
    }

    /* JADX INFO: renamed from: com.stormvr.app.moonlight.MoonlightActivity$onResume$1, reason: invalid class name */
    /* JADX INFO: compiled from: MoonlightActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "ip", "", "name", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class AnonymousClass1 implements Function2<String, String, Unit> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(MoonlightActivity this$0, String ip, String name) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(ip, "$ip");
            Intrinsics.checkNotNullParameter(name, "$name");
            if (this$0.found.put(ip, name) == null) {
                this$0.renderFound();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke2(str, str2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final String ip, final String name) {
            Intrinsics.checkNotNullParameter(ip, "ip");
            Intrinsics.checkNotNullParameter(name, "name");
            MoonlightActivity moonlightActivity = MoonlightActivity.this;
            final MoonlightActivity moonlightActivity2 = MoonlightActivity.this;
            moonlightActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$onResume$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightActivity.AnonymousClass1.invoke$lambda$0(moonlightActivity2, ip, name);
                }
            });
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        PcDiscovery it = new PcDiscovery(this, new AnonymousClass1());
        it.start();
        this.disc = it;
        Discovery.INSTANCE.acquire(this);
        Discovery.INSTANCE.startScan(this.scanCb);
        renderFound();
    }

    @Override // android.app.Activity
    protected void onPause() {
        PcDiscovery pcDiscovery = this.disc;
        if (pcDiscovery != null) {
            pcDiscovery.stop();
        }
        this.disc = null;
        Discovery.INSTANCE.stopScan(this.scanCb);
        Discovery.INSTANCE.release();
        super.onPause();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.overlay != null) {
            hidePinOverlay();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderFound() {
        int i;
        LinearLayout linearLayout;
        if (this.foundBox == null) {
            return;
        }
        LinearLayout linearLayout2 = this.foundBox;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("foundBox");
            linearLayout2 = null;
        }
        linearLayout2.removeAllViews();
        LinkedHashMap cand = new LinkedHashMap(this.found);
        for (Discovery.Peer p : Discovery.INSTANCE.list()) {
            if (p.isPc()) {
                cand.putIfAbsent(p.getIp(), p.getName());
            }
        }
        MoonlightStore moonlightStore = this.st;
        if (moonlightStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("st");
            moonlightStore = null;
        }
        List<String> listHosts = moonlightStore.hosts();
        Intrinsics.checkNotNullExpressionValue(listHosts, "hosts(...)");
        Set saved = CollectionsKt.toSet(listHosts);
        LinkedHashMap $this$filter$iv = cand;
        Map destination$iv$iv = new LinkedHashMap();
        Iterator it = $this$filter$iv.entrySet().iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry element$iv$iv = (Map.Entry) it.next();
            if (true ^ saved.contains(element$iv$iv.getKey())) {
                destination$iv$iv.put(element$iv$iv.getKey(), element$iv$iv.getValue());
            }
        }
        if (destination$iv$iv.isEmpty()) {
            LinearLayout linearLayout3 = this.foundBox;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foundBox");
                linearLayout = null;
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.addView(Ui.INSTANCE.label(this, cand.isEmpty() ? "Procurando PCs na rede… O PC precisa estar ligado, na mesma rede Wi-Fi, com o Sunshine (ou Apollo) aberto." : "Os PCs encontrados já estão na sua lista abaixo.", 13.0f, Ui.INSTANCE.getMUTED()));
            return;
        }
        for (Map.Entry entry : (java.util.Set<Map.Entry>) destination$iv$iv.entrySet()) {
            final String ip = (String) entry.getKey();
            String name = (String) entry.getValue();
            LinearLayout $this$renderFound_u24lambda_u247 = new LinearLayout(this);
            $this$renderFound_u24lambda_u247.setOrientation(i);
            $this$renderFound_u24lambda_u247.setBackground(Ui.INSTANCE.round(Ui.INSTANCE.getCARD2(), 16, this, Ui.INSTANCE.getSTROKE()));
            $this$renderFound_u24lambda_u247.setPadding(dp(14), dp(12), dp(14), dp(12));
            LinearLayout.LayoutParams $this$renderFound_u24lambda_u247_u24lambda_u246 = new LinearLayout.LayoutParams(-1, -2);
            $this$renderFound_u24lambda_u247_u24lambda_u246.topMargin = dp(8);
            $this$renderFound_u24lambda_u247.setLayoutParams($this$renderFound_u24lambda_u247_u24lambda_u246);
            TextView $this$renderFound_u24lambda_u248 = new TextView(this);
            $this$renderFound_u24lambda_u248.setText("🖥  " + name);
            $this$renderFound_u24lambda_u248.setTextSize(17.0f);
            $this$renderFound_u24lambda_u248.setTextColor(-1);
            $this$renderFound_u24lambda_u247.addView($this$renderFound_u24lambda_u248);
            $this$renderFound_u24lambda_u247.addView(Ui.INSTANCE.label(this, ip + "  ·  ● ainda não pareado", 12.5f, Ui.INSTANCE.getMUTED()));
            $this$renderFound_u24lambda_u247.addView(Ui.INSTANCE.button(this, "Parear com este PC", true, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.renderFound.2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MoonlightStore moonlightStore2 = MoonlightActivity.this.st;
                    if (moonlightStore2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("st");
                        moonlightStore2 = null;
                    }
                    moonlightStore2.addHost(ip);
                    MoonlightActivity.this.refreshList();
                    MoonlightActivity.this.renderFound();
                    MoonlightActivity.this.pair(ip);
                }
            }));
            LinearLayout linearLayout4 = this.foundBox;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foundBox");
                linearLayout4 = null;
            }
            linearLayout4.addView($this$renderFound_u24lambda_u247);
            i = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hidePinOverlay() {
        this.pairToken++;
        View it = this.overlay;
        if (it != null) {
            FrameLayout frameLayout = this.rootFrame;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootFrame");
                frameLayout = null;
            }
            frameLayout.removeView(it);
        }
        this.overlay = null;
    }

    private final int dp(int v) {
        return Ui.INSTANCE.dp(this, v);
    }

    private final ScrollView build() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(dp(18), dp(24), dp(18), dp(24));
        root.setBackgroundColor(Ui.INSTANCE.getBG());
        root.addView(Ui.INSTANCE.title(this, "Moonlight", "Espelha a tela do PC (Sunshine / Apollo / GeForce) neste aparelho"));
        LinearLayout discCard = Ui.INSTANCE.card(this);
        discCard.addView(Ui.INSTANCE.label(this, "🔎  PCs encontrados na rede", 16.0f, -1));
        discCard.addView(Ui.INSTANCE.label(this, "Toque no seu PC para parear: aparece um PIN grande e você só digita no Sunshine.", 12.5f, Ui.INSTANCE.getMUTED()));
        LinearLayout $this$build_u24lambda_u2411 = new LinearLayout(this);
        $this$build_u24lambda_u2411.setOrientation(1);
        this.foundBox = $this$build_u24lambda_u2411;
        LinearLayout linearLayout = this.foundBox;
        TextView textView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("foundBox");
            linearLayout = null;
        }
        discCard.addView(linearLayout);
        root.addView(discCard);
        LinearLayout add = Ui.INSTANCE.card(this);
        add.addView(Ui.label$default(Ui.INSTANCE, this, "Ou digite o IP do PC com Sunshine", 0.0f, 0, 12, null));
        this.etIp = Ui.input$default(Ui.INSTANCE, this, "ex.: 192.168.0.10", "", false, 8, null);
        EditText editText = this.etIp;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etIp");
            editText = null;
        }
        add.addView(editText);
        add.addView(Ui.INSTANCE.button(this, "Adicionar PC", true, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                EditText editText2 = MoonlightActivity.this.etIp;
                EditText editText3 = null;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etIp");
                    editText2 = null;
                }
                String ip = StringsKt.trim((CharSequence) editText2.getText().toString()).toString();
                if (!(ip.length() == 0)) {
                    MoonlightStore moonlightStore = MoonlightActivity.this.st;
                    if (moonlightStore == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("st");
                        moonlightStore = null;
                    }
                    moonlightStore.addHost(ip);
                    EditText editText4 = MoonlightActivity.this.etIp;
                    if (editText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etIp");
                    } else {
                        editText3 = editText4;
                    }
                    editText3.setText("");
                    MoonlightActivity.this.refreshList();
                    return;
                }
                Toast.makeText(MoonlightActivity.this, "Informe o IP do PC.", 0).show();
            }
        }));
        root.addView(add);
        LinearLayout $this$build_u24lambda_u2412 = new LinearLayout(this);
        $this$build_u24lambda_u2412.setOrientation(1);
        this.list = $this$build_u24lambda_u2412;
        LinearLayout linearLayout2 = this.list;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
            linearLayout2 = null;
        }
        root.addView(linearLayout2);
        LinearLayout q = Ui.INSTANCE.card(this);
        q.addView(Ui.label$default(Ui.INSTANCE, this, "Qualidade da transmissão", 0.0f, 0, 12, null));
        DisplayMetrics real = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(real);
        int it = Math.max(real.widthPixels, real.heightPixels);
        Integer numValueOf = Integer.valueOf(it - (it % 2));
        int it2 = Math.min(real.widthPixels, real.heightPixels);
        Pair<Integer, Integer> pair = TuplesKt.to(numValueOf, Integer.valueOf(it2 - (it2 % 2)));
        final List resOpts = CollectionsKt.distinct(CollectionsKt.plus((Collection<? extends Pair<Integer, Integer>>) (Collection) CollectionsKt.listOf(new Pair[]{TuplesKt.to(Integer.valueOf(ExternalAppSession.W), Integer.valueOf(ExternalAppSession.H)), TuplesKt.to(1920, 1080), TuplesKt.to(2560, 1440)}), pair));
        this.phoneRes = pair;
        Button b = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightActivity.this.cycleRes(resOpts);
            }
        }, 4, null);
        this.resBtn = b;
        q.addView(b);
        Button b2 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                moonlightStore.setFill(!moonlightStore2.fill());
                MoonlightActivity.this.refreshQuality();
            }
        }, 4, null);
        this.fillBtn = b2;
        q.addView(b2);
        Button b3 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                moonlightStore.setMouseMode((moonlightStore2.mouseMode() + 1) % 3);
                MoonlightActivity.this.refreshQuality();
            }
        }, 4, null);
        this.mouseBtn = b3;
        q.addView(b3);
        Button b4 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.10
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                moonlightStore.setPadToPc(!moonlightStore2.padToPc());
                MoonlightActivity.this.refreshQuality();
            }
        }, 4, null);
        this.padBtn = b4;
        q.addView(b4);
        Button b5 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                moonlightStore.setPtrSame(!moonlightStore2.ptrSame());
                MoonlightActivity.this.refreshQuality();
            }
        }, 4, null);
        this.ptrSameBtn = b5;
        q.addView(b5);
        Button b6 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.14
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                moonlightStore.setPtrMode(0, 1 - moonlightStore2.ptrMode(0));
                MoonlightActivity.this.refreshQuality();
            }
        }, 4, null);
        this.ptrBtn0 = b6;
        q.addView(b6);
        Button b7 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.16
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                moonlightStore.setPtrMode(1, 1 - moonlightStore2.ptrMode(1));
                MoonlightActivity.this.refreshQuality();
            }
        }, 4, null);
        this.ptrBtn1 = b7;
        q.addView(b7);
        Button it3 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.18
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List o = CollectionsKt.listOf(new Integer[]{30, 60, 90, 120});
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                int iIndexOf = o.indexOf(Integer.valueOf(moonlightStore2.fps())) + 1;
                int size = o.size();
                int i = iIndexOf % size;
                moonlightStore.setFps(((Number) o.get(i + (size & (((i ^ size) & ((-i) | i)) >> 31)))).intValue());
                MoonlightActivity.this.refreshQuality();
            }
        }, 4, null);
        this.fpsBtn = it3;
        q.addView(it3);
        Button it4 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.20
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List o = CollectionsKt.listOf(new Integer[]{0, Integer.valueOf(NvHTTP.LONG_CONNECTION_TIMEOUT), 10000, 20000, 40000, 80000, 150000, 300000});
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                int iIndexOf = o.indexOf(Integer.valueOf(moonlightStore2.bitrateKbps())) + 1;
                int size = o.size();
                int i = iIndexOf % size;
                moonlightStore.setBitrateKbps(((Number) o.get(i + (size & (((i ^ size) & ((-i) | i)) >> 31)))).intValue());
                MoonlightActivity.this.refreshQuality();
            }
        }, 4, null);
        this.brBtn = it4;
        q.addView(it4);
        root.addView(q);
        refreshQuality();
        LinearLayout tv = Ui.INSTANCE.card(this);
        tv.addView(Ui.label$default(Ui.INSTANCE, this, "TV da Sala 3D (modo TV)", 0.0f, 0, 12, null));
        Button it5 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.22
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightActivity.this.chooseTvApp();
            }
        }, 4, null);
        this.tvAppBtn = it5;
        tv.addView(it5);
        Button it6 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.24
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                moonlightStore.setLocalAudio(!moonlightStore2.localAudio());
                MoonlightActivity.this.refreshTv();
            }
        }, 4, null);
        this.tvAudioBtn = it6;
        tv.addView(it6);
        Button it7 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.build.26
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightStore moonlightStore = MoonlightActivity.this.st;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = MoonlightActivity.this.st;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                } else {
                    moonlightStore2 = moonlightStore3;
                }
                moonlightStore.setAskApp(!moonlightStore2.askApp());
                MoonlightActivity.this.refreshTv();
            }
        }, 4, null);
        this.tvAskBtn = it7;
        tv.addView(it7);
        root.addView(tv);
        refreshTv();
        this.tvStatus = Ui.INSTANCE.label(this, "", 14.0f, -1);
        TextView textView2 = this.tvStatus;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
        } else {
            textView = textView2;
        }
        root.addView(textView);
        root.addView(Ui.INSTANCE.label(this, "1) Adicione o IP do PC  2) Toque em “Conectar” — na primeira vez aparece um PIN: digite-o no Sunshine (https://IP-DO-PC:47990 → PIN)  3) Escolha o app e a transmissão abre em tela cheia.", 12.0f, Ui.INSTANCE.getMUTED()));
        ScrollView $this$build_u24lambda_u2427 = new ScrollView(this);
        $this$build_u24lambda_u2427.addView(root);
        $this$build_u24lambda_u2427.setBackgroundColor(Ui.INSTANCE.getBG());
        return $this$build_u24lambda_u2427;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshTv() {
        Button button = this.tvAppBtn;
        MoonlightStore moonlightStore = null;
        if (button != null) {
            MoonlightStore moonlightStore2 = this.st;
            if (moonlightStore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore2 = null;
            }
            button.setText("App aberto na TV: " + moonlightStore2.tvApp() + "  (tocar para trocar)");
        }
        Button button2 = this.tvAskBtn;
        if (button2 != null) {
            MoonlightStore moonlightStore3 = this.st;
            if (moonlightStore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore3 = null;
            }
            button2.setText("Perguntar o app ao abrir na Sala 3D: " + (moonlightStore3.askApp() ? "SIM" : "não (abre o app acima)"));
        }
        Button button3 = this.tvAudioBtn;
        if (button3 == null) {
            return;
        }
        MoonlightStore moonlightStore4 = this.st;
        if (moonlightStore4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("st");
        } else {
            moonlightStore = moonlightStore4;
        }
        button3.setText("Áudio também no PC: " + (moonlightStore.localAudio() ? "LIGADO" : "desligado"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void chooseTvApp() {
        MoonlightStore moonlightStore = this.st;
        Object obj = null;
        if (moonlightStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("st");
            moonlightStore = null;
        }
        Iterable iterableHosts = moonlightStore.hosts();
        Intrinsics.checkNotNullExpressionValue(iterableHosts, "hosts(...)");
        Iterable $this$firstOrNull$iv = iterableHosts;
        for (Object element$iv : $this$firstOrNull$iv) {
            String it = (String) element$iv;
            MoonlightStore moonlightStore2 = this.st;
            if (moonlightStore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore2 = null;
            }
            if (moonlightStore2.paired(it)) {
                obj = element$iv;
                break;
            }
        }
        final String ip = (String) obj;
        if (ip == null) {
            Toast.makeText(this, "Pareie um PC primeiro.", 1).show();
        } else {
            status("Buscando apps de " + ip + "...");
            new Thread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightActivity.chooseTvApp$lambda$32(ip, MoonlightActivity.this);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chooseTvApp$lambda$32(String $ip, final MoonlightActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            ComputerDetails.AddressTuple addressTuple = new ComputerDetails.AddressTuple($ip, NvHTTP.DEFAULT_HTTP_PORT);
            MoonlightStore moonlightStore = this$0.st;
            MoonlightStore moonlightStore2 = null;
            if (moonlightStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore = null;
            }
            String strUniqueId = moonlightStore.uniqueId();
            MoonlightStore moonlightStore3 = this$0.st;
            if (moonlightStore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
            } else {
                moonlightStore2 = moonlightStore3;
            }
            NvHTTP http = new NvHTTP(addressTuple, 0, strUniqueId, moonlightStore2.cert($ip), new AndroidCryptoProvider(this$0));
            final LinkedList<NvApp> appList = http.getAppList();
            this$0.runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightActivity.chooseTvApp$lambda$32$lambda$31(this$0, appList);
                }
            });
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            this$0.status("Erro: " + message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chooseTvApp$lambda$32$lambda$31(final MoonlightActivity this$0, LinkedList $apps) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.status("");
        if ($apps.isEmpty()) {
            Toast.makeText(this$0, "Nenhum app no PC.", 1).show();
            return;
        }
        Intrinsics.checkNotNull($apps);
        LinkedList $this$map$iv = $apps;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            NvApp it = (NvApp) item$iv$iv;
            destination$iv$iv.add(it.getAppName());
        }
        Collection thisCollection$iv = (List) destination$iv$iv;
        final String[] names = (String[]) thisCollection$iv.toArray(new String[0]);
        new AlertDialog.Builder(this$0).setTitle("App para a TV da Sala 3D").setItems(names, new DialogInterface.OnClickListener() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MoonlightActivity.chooseTvApp$lambda$32$lambda$31$lambda$30(this$0, names, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chooseTvApp$lambda$32$lambda$31$lambda$30(MoonlightActivity this$0, String[] names, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(names, "$names");
        MoonlightStore moonlightStore = this$0.st;
        if (moonlightStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("st");
            moonlightStore = null;
        }
        moonlightStore.setTvApp(names[i]);
        this$0.refreshTv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    public final void cycleRes(List<Pair<Integer, Integer>> o) {
        MoonlightStore moonlightStore;
        boolean z;
        int index$iv = 0;
        Iterator<Pair<Integer, Integer>> it = o.iterator();
        while (true) {
            moonlightStore = null;
            if (it.hasNext()) {
                Object item$iv = it.next();
                Pair<Integer, Integer> pair = (Pair) item$iv;
                int iIntValue = pair.getFirst().intValue();
                MoonlightStore moonlightStore2 = this.st;
                if (moonlightStore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore2 = null;
                }
                if (iIntValue == moonlightStore2.width()) {
                    int iIntValue2 = pair.getSecond().intValue();
                    MoonlightStore moonlightStore3 = this.st;
                    if (moonlightStore3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("st");
                        moonlightStore3 = null;
                    }
                    if (iIntValue2 == moonlightStore3.height()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int i = index$iv;
        int size = o.size();
        int i2 = (i + 1) % size;
        Pair<Integer, Integer> pair2 = o.get(i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31)));
        MoonlightStore moonlightStore4 = this.st;
        if (moonlightStore4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("st");
        } else {
            moonlightStore = moonlightStore4;
        }
        moonlightStore.setResolution(pair2.getFirst().intValue(), pair2.getSecond().intValue());
        refreshQuality();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:94:0x01c2  */
    public final void refreshQuality() {
        StringBuilder sbAppend;
        String str;
        String str2;
        Button button = this.mouseBtn;
        MoonlightStore moonlightStore = null;
        if (button != null) {
            String[] strArr = {"ABSOLUTO (o dedo é o cursor)", "TOUCHPAD (arrastar move o cursor)", "TOQUE nativo (multitoque no PC)"};
            MoonlightStore moonlightStore2 = this.st;
            if (moonlightStore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore2 = null;
            }
            button.setText("Mouse na tela cheia: " + strArr[RangesKt.coerceIn(moonlightStore2.mouseMode(), 0, 2)]);
        }
        String[] pm = {"MOUSE (gatilho = clique, GRIP = botão direito)", "TOQUE (multitoque no PC)"};
        Button button2 = this.ptrSameBtn;
        if (button2 != null) {
            MoonlightStore moonlightStore3 = this.st;
            if (moonlightStore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore3 = null;
            }
            button2.setText("Telona (Sala 3D): " + (moonlightStore3.ptrSame() ? "mesmo modo nos DOIS controles" : "modo diferente em CADA controle"));
        }
        Button button3 = this.ptrBtn0;
        if (button3 != null) {
            MoonlightStore moonlightStore4 = this.st;
            if (moonlightStore4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore4 = null;
            }
            String str3 = moonlightStore4.ptrSame() ? "Os dois controles: " : "Controle ESQUERDO: ";
            MoonlightStore moonlightStore5 = this.st;
            if (moonlightStore5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore5 = null;
            }
            button3.setText(str3 + pm[RangesKt.coerceIn(moonlightStore5.ptrMode(0), 0, 1)]);
        }
        Button button4 = this.ptrBtn1;
        if (button4 != null) {
            MoonlightStore moonlightStore6 = this.st;
            if (moonlightStore6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore6 = null;
            }
            button4.setVisibility(moonlightStore6.ptrSame() ? 8 : 0);
        }
        Button button5 = this.ptrBtn1;
        if (button5 != null) {
            MoonlightStore moonlightStore7 = this.st;
            if (moonlightStore7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore7 = null;
            }
            button5.setText("Controle DIREITO: " + pm[RangesKt.coerceIn(moonlightStore7.ptrMode(1), 0, 1)]);
        }
        Button button6 = this.padBtn;
        if (button6 != null) {
            MoonlightStore moonlightStore8 = this.st;
            if (moonlightStore8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore8 = null;
            }
            button6.setText("Gamepad do celular → PC (tela cheia): " + (moonlightStore8.padToPc() ? "LIGADO" : "desligado") + "  (Start + Select alterna)");
        }
        Button button7 = this.fillBtn;
        if (button7 != null) {
            MoonlightStore moonlightStore9 = this.st;
            if (moonlightStore9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore9 = null;
            }
            button7.setText("Tela: " + (moonlightStore9.fill() ? "preencher tudo (pode esticar)" : "manter proporção 16:9 (barras pretas)"));
        }
        Button button8 = this.resBtn;
        if (button8 != null) {
            MoonlightStore moonlightStore10 = this.st;
            if (moonlightStore10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore10 = null;
            }
            int iWidth = moonlightStore10.width();
            MoonlightStore moonlightStore11 = this.st;
            if (moonlightStore11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore11 = null;
            }
            int iHeight = moonlightStore11.height();
            MoonlightStore moonlightStore12 = this.st;
            if (moonlightStore12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore12 = null;
            }
            if (moonlightStore12.width() != this.phoneRes.getFirst().intValue()) {
                str2 = "";
            } else {
                MoonlightStore moonlightStore13 = this.st;
                if (moonlightStore13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("st");
                    moonlightStore13 = null;
                }
                if (moonlightStore13.height() == this.phoneRes.getSecond().intValue()) {
                    str2 = "  (nativa do celular)";
                } else {
                    str2 = "";
                }
            }
            button8.setText("Resolução: " + iWidth + "×" + iHeight + str2);
        }
        Button button9 = this.fpsBtn;
        if (button9 != null) {
            MoonlightStore moonlightStore14 = this.st;
            if (moonlightStore14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore14 = null;
            }
            button9.setText("Quadros por segundo: " + moonlightStore14.fps());
        }
        Button button10 = this.brBtn;
        if (button10 == null) {
            return;
        }
        MoonlightStore moonlightStore15 = this.st;
        if (moonlightStore15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("st");
            moonlightStore15 = null;
        }
        if (moonlightStore15.bitrateKbps() == 0) {
            MoonlightStore moonlightStore16 = this.st;
            if (moonlightStore16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
            } else {
                moonlightStore = moonlightStore16;
            }
            sbAppend = new StringBuilder().append("Taxa de bits: AUTOMÁTICA (").append(moonlightStore.effectiveBitrateKbps() / 1000);
            str = " Mbps)";
        } else {
            MoonlightStore moonlightStore17 = this.st;
            if (moonlightStore17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
            } else {
                moonlightStore = moonlightStore17;
            }
            sbAppend = new StringBuilder().append("Taxa de bits: ").append(moonlightStore.bitrateKbps() / 1000);
            str = " Mbps";
        }
        button10.setText(sbAppend.append(str).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshList() {
        LinearLayout linearLayout = this.list;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        MoonlightStore moonlightStore = this.st;
        if (moonlightStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("st");
            moonlightStore = null;
        }
        for (final String ip : moonlightStore.hosts()) {
            LinearLayout c = Ui.INSTANCE.card(this);
            TextView $this$refreshList_u24lambda_u2434 = new TextView(this);
            $this$refreshList_u24lambda_u2434.setText(ip);
            $this$refreshList_u24lambda_u2434.setTextSize(18.0f);
            $this$refreshList_u24lambda_u2434.setTextColor(-1);
            c.addView($this$refreshList_u24lambda_u2434);
            Ui ui = Ui.INSTANCE;
            MoonlightActivity moonlightActivity = this;
            MoonlightStore moonlightStore2 = this.st;
            if (moonlightStore2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore2 = null;
            }
            String str = moonlightStore2.paired(ip) ? "Pareado" : "Ainda não pareado";
            MoonlightStore moonlightStore3 = this.st;
            if (moonlightStore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore3 = null;
            }
            c.addView(ui.label(moonlightActivity, str, 12.0f, moonlightStore3.paired(ip) ? Ui.INSTANCE.getOK() : Ui.INSTANCE.getMUTED()));
            Ui ui2 = Ui.INSTANCE;
            MoonlightActivity moonlightActivity2 = this;
            MoonlightStore moonlightStore4 = this.st;
            if (moonlightStore4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore4 = null;
            }
            c.addView(ui2.button(moonlightActivity2, moonlightStore4.paired(ip) ? "Conectar e escolher app" : "Parear com este PC", true, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.refreshList.2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MoonlightStore moonlightStore5 = MoonlightActivity.this.st;
                    if (moonlightStore5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("st");
                        moonlightStore5 = null;
                    }
                    if (moonlightStore5.paired(ip)) {
                        MoonlightActivity moonlightActivity3 = MoonlightActivity.this;
                        String ip2 = ip;
                        Intrinsics.checkNotNullExpressionValue(ip2, "$ip");
                        moonlightActivity3.openApps(ip2);
                        return;
                    }
                    MoonlightActivity moonlightActivity4 = MoonlightActivity.this;
                    String ip3 = ip;
                    Intrinsics.checkNotNullExpressionValue(ip3, "$ip");
                    moonlightActivity4.pair(ip3);
                }
            }));
            c.addView(Ui.button$default(Ui.INSTANCE, this, "Remover", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.refreshList.3
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MoonlightStore moonlightStore5 = MoonlightActivity.this.st;
                    if (moonlightStore5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("st");
                        moonlightStore5 = null;
                    }
                    moonlightStore5.removeHost(ip);
                    MoonlightActivity.this.refreshList();
                }
            }, 4, null));
            LinearLayout linearLayout2 = this.list;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("list");
                linearLayout2 = null;
            }
            linearLayout2.addView(c);
        }
    }

    private final void status(final String t) {
        runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightActivity.status$lambda$35(MoonlightActivity.this, t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void status$lambda$35(MoonlightActivity this$0, String t) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(t, "$t");
        TextView textView = this$0.tvStatus;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView = null;
        }
        textView.setText(t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pair(final String ip) {
        hidePinOverlay();
        int i = 1;
        this.pairToken++;
        final int token = this.pairToken;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        final String pin = String.format("%04d", Arrays.copyOf(new Object[]{Integer.valueOf(new SecureRandom().nextInt(10000))}, 1));
        Intrinsics.checkNotNullExpressionValue(pin, "format(...)");
        final LinearLayout $this$pair_u24lambda_u2436 = new LinearLayout(this);
        $this$pair_u24lambda_u2436.setOrientation(1);
        $this$pair_u24lambda_u2436.setGravity(1);
        $this$pair_u24lambda_u2436.setBackgroundColor(Ui.INSTANCE.getBG());
        $this$pair_u24lambda_u2436.setClickable(true);
        $this$pair_u24lambda_u2436.setPadding(dp(22), dp(40), dp(22), dp(24));
        $this$pair_u24lambda_u2436.addView(Ui.INSTANCE.label(this, "Parear com " + ip, 16.0f, Ui.INSTANCE.getMUTED()));
        TextView $this$pair_u24lambda_u2437 = Ui.INSTANCE.label(this, "Digite este PIN no Sunshine do PC", 22.0f, -1);
        int i2 = 17;
        $this$pair_u24lambda_u2437.setGravity(17);
        boolean z = false;
        $this$pair_u24lambda_u2437.setPadding(0, dp(6), 0, dp(14));
        $this$pair_u24lambda_u2436.addView($this$pair_u24lambda_u2437);
        LinearLayout $this$pair_u24lambda_u2438 = new LinearLayout(this);
        $this$pair_u24lambda_u2438.setOrientation(0);
        $this$pair_u24lambda_u2438.setGravity(17);
        int length = pin.length();
        int i3 = 0;
        while (i3 < length) {
            char ch = pin.charAt(i3);
            TextView $this$pair_u24lambda_u2439 = new TextView(this);
            $this$pair_u24lambda_u2439.setText(String.valueOf(ch));
            $this$pair_u24lambda_u2439.setTextSize(64.0f);
            $this$pair_u24lambda_u2439.setGravity(i2);
            $this$pair_u24lambda_u2439.setTextColor(Color.rgb(255, 214, 90));
            $this$pair_u24lambda_u2439.setMaxLines(i);
            $this$pair_u24lambda_u2439.setIncludeFontPadding(z);
            $this$pair_u24lambda_u2439.setTypeface(Typeface.create("sans-serif-medium", i));
            $this$pair_u24lambda_u2439.setShadowLayer(18.0f, 0.0f, 0.0f, Color.argb(200, 255, 170, 40));
            $this$pair_u24lambda_u2439.setBackground(Ui.INSTANCE.round(Color.argb(220, 6, 13, 18), 18, this, Color.rgb(255, 214, 90)));
            $this$pair_u24lambda_u2439.setPadding(0, dp(14), 0, dp(14));
            LinearLayout.LayoutParams $this$pair_u24lambda_u2440 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            $this$pair_u24lambda_u2440.leftMargin = dp(5);
            $this$pair_u24lambda_u2440.rightMargin = dp(5);
            Unit unit = Unit.INSTANCE;
            $this$pair_u24lambda_u2438.addView($this$pair_u24lambda_u2439, $this$pair_u24lambda_u2440);
            i3++;
            i = 1;
            i2 = 17;
            z = false;
        }
        $this$pair_u24lambda_u2436.addView($this$pair_u24lambda_u2438, new LinearLayout.LayoutParams(-1, -2));
        TextView $this$pair_u24lambda_u2441 = Ui.INSTANCE.label(this, "No PC:\n1) abra  https://" + ip + ":47990  (aceite o aviso do certificado)\n2) aba “PIN”  →  digite o PIN acima  →  Enviar", 15.0f, -1);
        $this$pair_u24lambda_u2441.setPadding(0, dp(18), 0, dp(10));
        $this$pair_u24lambda_u2436.addView($this$pair_u24lambda_u2441);
        final TextView st2 = Ui.INSTANCE.label(this, "Conectando ao PC…", 15.0f, Ui.INSTANCE.getMUTED());
        $this$pair_u24lambda_u2436.addView(st2);
        final Button $this$pair_u24lambda_u2442 = Ui.INSTANCE.button(this, "Tentar de novo", true, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity$pair$retry$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightActivity.this.pair(ip);
            }
        });
        $this$pair_u24lambda_u2442.setVisibility(8);
        $this$pair_u24lambda_u2436.addView($this$pair_u24lambda_u2442);
        $this$pair_u24lambda_u2436.addView(Ui.button$default(Ui.INSTANCE, this, "Abrir a página do Sunshine neste celular", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.pair.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    MoonlightActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://" + ip + ":47990/pin")));
                } catch (Exception e) {
                }
            }
        }, 4, null));
        $this$pair_u24lambda_u2436.addView(Ui.button$default(Ui.INSTANCE, this, "Cancelar", false, new Function0<Unit>() { // from class: com.stormvr.app.moonlight.MoonlightActivity.pair.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MoonlightActivity.this.hidePinOverlay();
            }
        }, 4, null));
        this.overlay = $this$pair_u24lambda_u2436;
        FrameLayout frameLayout = this.rootFrame;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFrame");
            frameLayout = null;
        }
        frameLayout.addView($this$pair_u24lambda_u2436, new FrameLayout.LayoutParams(-1, -1));
        new Thread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightActivity.pair$lambda$47(ip, MoonlightActivity.this, pin, token, st2, $this$pair_u24lambda_u2436, $this$pair_u24lambda_u2442);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pair$lambda$47(final String ip, final MoonlightActivity this$0, final String pin, final int $token, final TextView st2, final LinearLayout box, final Button retry) {
        String str;
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(pin, "$pin");
        Intrinsics.checkNotNullParameter(st2, "$st2");
        Intrinsics.checkNotNullParameter(box, "$box");
        Intrinsics.checkNotNullParameter(retry, "$retry");
        try {
            ComputerDetails.AddressTuple addressTuple = new ComputerDetails.AddressTuple(ip, NvHTTP.DEFAULT_HTTP_PORT);
            MoonlightStore moonlightStore = this$0.st;
            if (moonlightStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore = null;
            }
            NvHTTP http = new NvHTTP(addressTuple, 0, moonlightStore.uniqueId(), null, new AndroidCryptoProvider(this$0));
            String info = http.getServerInfo(true);
            Regex regex = new Regex("<hostname>(.*?)</hostname>");
            Intrinsics.checkNotNull(info);
            MatchResult matchResultFind$default = KtDefaults.find(regex, info, 0, 2, null);
            if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
                str = ip;
            }
            final String host = str;
            this$0.runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightActivity.pair$lambda$47$lambda$43($token, this$0, st2, host);
                }
            });
            final PairingManager pm = http.getPairingManager();
            final PairingManager.PairState res = pm.pair(info, pin, null);
            this$0.runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightActivity.pair$lambda$47$lambda$45($token, this$0, res, pm, ip, st2, host, box, pin, retry);
                }
            });
        } catch (Exception e) {
            this$0.runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightActivity.pair$lambda$47$lambda$46($token, this$0, st2, ip, e, retry);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pair$lambda$47$lambda$43(int $token, MoonlightActivity this$0, TextView st2, String host) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(st2, "$st2");
        Intrinsics.checkNotNullParameter(host, "$host");
        if ($token == this$0.pairToken) {
            st2.setText("Conectado a “" + host + "”. Digite o PIN no Sunshine para concluir…");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pair$lambda$47$lambda$45(final int $token, final MoonlightActivity this$0, PairingManager.PairState $res, PairingManager $pm, final String ip, TextView st2, String host, LinearLayout box, String pin, Button retry) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(st2, "$st2");
        Intrinsics.checkNotNullParameter(host, "$host");
        Intrinsics.checkNotNullParameter(box, "$box");
        Intrinsics.checkNotNullParameter(pin, "$pin");
        Intrinsics.checkNotNullParameter(retry, "$retry");
        if ($token != this$0.pairToken) {
            return;
        }
        if ($res == PairingManager.PairState.PAIRED && $pm.getPairedCert() != null) {
            MoonlightStore moonlightStore = this$0.st;
            if (moonlightStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore = null;
            }
            moonlightStore.saveCert(ip, $pm.getPairedCert());
            this$0.refreshList();
            this$0.renderFound();
            st2.setText("✅ Pareado com “" + host + "”!");
            st2.setTextColor(Ui.INSTANCE.getOK());
            box.postDelayed(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightActivity.pair$lambda$47$lambda$45$lambda$44($token, this$0, ip);
                }
            }, 900L);
            return;
        }
        st2.setText("O pareamento não terminou (" + $res + "). Confira se digitou o PIN " + pin + " no Sunshine.");
        retry.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pair$lambda$47$lambda$45$lambda$44(int $token, MoonlightActivity this$0, String ip) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        if ($token == this$0.pairToken) {
            this$0.hidePinOverlay();
            if (this$0.getIntent().getBooleanExtra("returnHome", false)) {
                this$0.finish();
            } else {
                this$0.openApps(ip);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pair$lambda$47$lambda$46(int $token, MoonlightActivity this$0, TextView st2, String ip, Exception e, Button retry) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(st2, "$st2");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(e, "$e");
        Intrinsics.checkNotNullParameter(retry, "$retry");
        if ($token == this$0.pairToken) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            st2.setText("Não consegui falar com " + ip + ": " + message + ". O PC está ligado, na mesma rede, com o Sunshine aberto?");
            retry.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openApps(final String ip) {
        status("Buscando apps de " + ip + "...");
        new Thread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightActivity.openApps$lambda$51(ip, MoonlightActivity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openApps$lambda$51(final String ip, final MoonlightActivity this$0) {
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            ComputerDetails.AddressTuple addressTuple = new ComputerDetails.AddressTuple(ip, NvHTTP.DEFAULT_HTTP_PORT);
            MoonlightStore moonlightStore = this$0.st;
            MoonlightStore moonlightStore2 = null;
            if (moonlightStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
                moonlightStore = null;
            }
            String strUniqueId = moonlightStore.uniqueId();
            MoonlightStore moonlightStore3 = this$0.st;
            if (moonlightStore3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("st");
            } else {
                moonlightStore2 = moonlightStore3;
            }
            NvHTTP http = new NvHTTP(addressTuple, 0, strUniqueId, moonlightStore2.cert(ip), new AndroidCryptoProvider(this$0));
            final LinkedList<NvApp> appList = http.getAppList();
            this$0.runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightActivity.openApps$lambda$51$lambda$50(this$0, appList, ip);
                }
            });
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            this$0.status("Erro: " + message + " (se o PC reiniciou o Sunshine, pareie de novo)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openApps$lambda$51$lambda$50(final MoonlightActivity this$0, final LinkedList $apps, final String ip) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        this$0.status("");
        if ($apps.isEmpty()) {
            Toast.makeText(this$0, "Nenhum app no PC.", 1).show();
            return;
        }
        Intrinsics.checkNotNull($apps);
        LinkedList $this$map$iv = $apps;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            NvApp it = (NvApp) item$iv$iv;
            destination$iv$iv.add(it.getAppName());
        }
        Collection thisCollection$iv = (List) destination$iv$iv;
        String[] names = (String[]) thisCollection$iv.toArray(new String[0]);
        new AlertDialog.Builder(this$0).setTitle("Escolha o que transmitir").setItems(names, new DialogInterface.OnClickListener() { // from class: com.stormvr.app.moonlight.MoonlightActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MoonlightActivity.openApps$lambda$51$lambda$50$lambda$49($apps, this$0, ip, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openApps$lambda$51$lambda$50$lambda$49(LinkedList $apps, MoonlightActivity this$0, String ip, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        NvApp a = (NvApp) $apps.get(i);
        Intent intentPutExtra = new Intent(this$0, (Class<?>) MoonlightStreamActivity.class).putExtra("ip", ip).putExtra("appId", a.getAppId()).putExtra("appName", a.getAppName());
        String appUUID = a.getAppUUID();
        if (appUUID == null) {
            appUUID = "";
        }
        this$0.startActivity(intentPutExtra.putExtra("appUuid", appUUID));
    }
}
