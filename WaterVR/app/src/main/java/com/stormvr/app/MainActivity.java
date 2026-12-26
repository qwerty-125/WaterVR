package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.stormvr.app.applauncher.AppLauncherActivity;
import com.stormvr.app.applauncher.ExternalAppSession;
import com.stormvr.app.moonlight.MoonlightActivity;
import com.stormvr.app.moonlight.MoonlightStore;
import com.stormvr.app.moonlight.PcDiscovery;
import com.stormvr.app.net.AuthPrompt;
import com.stormvr.app.net.Discovery;
import com.stormvr.app.shizuku.ShizukuInfo;
import com.stormvr.app.shizuku.ShizukuManager;
import com.stormvr.app.shizuku.ShizukuState;
import com.stormvr.app.vrroom.VrRoomActivity;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0097\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0010*\u0001 \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010-\u001a\u00020\u001eH\u0002J\b\u0010.\u001a\u00020\u001eH\u0002J\b\u0010/\u001a\u00020\u001eH\u0002J\b\u00100\u001a\u00020\u000bH\u0002J\b\u00101\u001a\u00020\u001eH\u0002J\u0018\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u000fH\u0002J\n\u00106\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u00107\u001a\u00020\u001e2\b\u00108\u001a\u0004\u0018\u000109H\u0014J\b\u0010:\u001a\u00020\u001eH\u0014J-\u0010;\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020\u000f2\u000e\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0>2\u0006\u0010?\u001a\u00020@H\u0017¢\u0006\u0002\u0010AJ\b\u0010B\u001a\u00020\u001eH\u0014J\u0010\u0010C\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020\u0017H\u0016J\u0010\u0010E\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u001aH\u0002J\b\u0010G\u001a\u00020\u001eH\u0002J\b\u0010H\u001a\u00020\u001eH\u0002J\b\u0010I\u001a\u00020\u001eH\u0002J\b\u0010J\u001a\u00020\u001eH\u0002J\b\u0010K\u001a\u00020\u001eH\u0002J\u0010\u0010L\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u001aH\u0002J\u0010\u0010M\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020\u0017H\u0002J\b\u0010O\u001a\u00020\u001eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/stormvr/app/MainActivity;", "Lcom/stormvr/app/StormActivity;", "()V", "btn3", "Landroid/widget/Button;", "btn6", "chipIp", "Landroid/widget/TextView;", "chipRoot", "chipShz", "gearBtn", "Landroid/view/View;", "joy", "Lcom/stormvr/app/JoyConSection;", "navId", "", "getNavId", "()I", "pcBox", "Landroid/widget/LinearLayout;", "pcDisc", "Lcom/stormvr/app/moonlight/PcDiscovery;", "pcExpanded", "", "pcFound", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "pcScanCb", "Lkotlin/Function0;", "", "poll", "com/stormvr/app/MainActivity$poll$1", "Lcom/stormvr/app/MainActivity$poll$1;", "pollN", "prefs", "Lcom/stormvr/app/Prefs;", "refreshStereoUi", "rootFrame", "Landroid/widget/FrameLayout;", "seg", "tvHint", "tvStatus", "ui", "Landroid/os/Handler;", "askPcIp", "askRoot", "askShizuku", "buildUi", "copyIp", "dot", "Landroid/text/SpannableStringBuilder;", "text", "color", "localIp", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "onWindowFocusChanged", "hasFocus", "openPairing", "ip", "refreshChips", "refreshMode", "refreshStatus", "renderPcs", "saveHostField", "selectPc", "setMode", "six", "showLastCrash", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MainActivity extends StormActivity {
    private Button btn3;
    private Button btn6;
    private TextView chipIp;
    private TextView chipRoot;
    private TextView chipShz;
    private View gearBtn;
    private JoyConSection joy;
    private LinearLayout pcBox;
    private PcDiscovery pcDisc;
    private boolean pcExpanded;
    private int pollN;
    private Prefs prefs;
    private Function0<Unit> refreshStereoUi;
    private FrameLayout rootFrame;
    private LinearLayout seg;
    private TextView tvHint;
    private TextView tvStatus;
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final Runnable poll = new Runnable() { // from class: com.stormvr.app.MainActivity$poll$1
        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.refreshStatus();
            MainActivity mainActivity = MainActivity.this;
            int i = mainActivity.pollN;
            mainActivity.pollN = i + 1;
            if (i % 5 == 0) {
                MainActivity.this.refreshChips();
            }
            MainActivity.this.ui.postDelayed(this, 1000L);
        }
    };
    private final LinkedHashMap<String, String> pcFound = new LinkedHashMap<>();
    private final Function0<Unit> pcScanCb = new Function0<Unit>() { // from class: com.stormvr.app.MainActivity$pcScanCb$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MainActivity.this.renderPcs();
        }
    };

    /* JADX INFO: compiled from: MainActivity.kt */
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.stormvr.app.StormActivity
    protected int getNavId() {
        return 0;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            Immersive.INSTANCE.apply(this);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Immersive.INSTANCE.apply(this);
        this.prefs = new Prefs(this);
        getWindow().addFlags(128);
        FrameLayout $this$onCreate_u24lambda_u240 = new FrameLayout(this);
        $this$onCreate_u24lambda_u240.addView(buildUi(), new FrameLayout.LayoutParams(-1, -1));
        this.rootFrame = $this$onCreate_u24lambda_u240;
        FrameLayout frameLayout = this.rootFrame;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFrame");
            frameLayout = null;
        }
        setContentView(frameLayout);
        showLastCrash();
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        boolean firstRun = !prefs.getFirstRunDone();
        Changelog.showIfNew(this, () -> {
            if (firstRun) {
                this.rootFrame.post(() -> onCreate$lambda$1(this));
            }
        });
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(final MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FirstRunTip firstRunTip = FirstRunTip.INSTANCE;
        MainActivity mainActivity = this$0;
        FrameLayout frameLayout = this$0.rootFrame;
        View view = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFrame");
            frameLayout = null;
        }
        View view2 = this$0.gearBtn;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gearBtn");
        } else {
            view = view2;
        }
        firstRunTip.show(mainActivity, frameLayout, view, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity$onCreate$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Prefs prefs = this$0.prefs;
                if (prefs == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs = null;
                }
                prefs.setFirstRunDone(true);
            }
        });
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.ui.post(this.poll);
        BtForward btForward = BtForward.INSTANCE;
        Prefs prefs = this.prefs;
        Prefs prefs2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        btForward.setHost(prefs.getHost());
        BtForward btForward2 = BtForward.INSTANCE;
        Prefs prefs3 = this.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs3 = null;
        }
        btForward2.setEnabled(prefs3.getBtForward());
        Prefs prefs4 = this.prefs;
        if (prefs4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs4 = null;
        }
        if (prefs4.getBtForward()) {
            ControllerHub.INSTANCE.start(this);
        }
        refreshMode();
        refreshChips();
        Function0<Unit> function0 = this.refreshStereoUi;
        if (function0 != null) {
            function0.invoke();
        }
        if (this.joy != null) {
            JoyConSection joyConSection = this.joy;
            if (joyConSection == null) {
                Intrinsics.throwUninitializedPropertyAccessException("joy");
                joyConSection = null;
            }
            joyConSection.start();
        }
        Prefs prefs5 = this.prefs;
        if (prefs5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs2 = prefs5;
        }
        if (prefs2.getFirstRunDone()) {
            UpdateChecker.INSTANCE.autoCheck(this);
        }
        Discovery.INSTANCE.setLocalState("idle");
        Discovery.INSTANCE.acquire(this);
        PcDiscovery it = new PcDiscovery(this, new C00851());
        it.start();
        this.pcDisc = it;
        Discovery.INSTANCE.startScan(this.pcScanCb);
        renderPcs();
        AuthPrompt.INSTANCE.attach(this);
    }

    /* JADX INFO: renamed from: com.stormvr.app.MainActivity$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "ip", "", "name", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class C00851 implements Function2<String, String, Unit> {
        C00851() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(MainActivity this$0, String ip, String name) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(ip, "$ip");
            Intrinsics.checkNotNullParameter(name, "$name");
            if (Intrinsics.areEqual(this$0.pcFound.put(ip, name), name)) {
                return;
            }
            this$0.renderPcs();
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
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.MainActivity$onResume$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.C00851.invoke$lambda$0(mainActivity2, ip, name);
                }
            });
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.ui.removeCallbacks(this.poll);
        if (this.joy != null) {
            JoyConSection joyConSection = this.joy;
            if (joyConSection == null) {
                Intrinsics.throwUninitializedPropertyAccessException("joy");
                joyConSection = null;
            }
            joyConSection.stop();
        }
        PcDiscovery pcDiscovery = this.pcDisc;
        if (pcDiscovery != null) {
            pcDiscovery.stop();
        }
        this.pcDisc = null;
        Discovery.INSTANCE.stopScan(this.pcScanCb);
        AuthPrompt.INSTANCE.detach();
        Discovery.INSTANCE.release();
    }

    private final void showLastCrash() {
        final String r = CrashLog.INSTANCE.last(this);
        if (r == null) {
            return;
        }
        new AlertDialog.Builder(this).setTitle(KtDefaults.startsWith(r, "ERRO NÃO FATAL", false, 2, (Object) null) ? "O WaterVR teve um erro (continuou rodando)" : "O WaterVR fechou por um erro").setMessage("Copie o relatório e me mande: ele diz exatamente onde falhou.\n\n" + StringsKt.take(r, 380) + (r.length() > 380 ? "…" : "")).setPositiveButton("Copiar", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.showLastCrash$lambda$3(MainActivity.this, r, dialogInterface, i);
            }
        }).setNeutralButton("Compartilhar", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.showLastCrash$lambda$4(MainActivity.this, r, dialogInterface, i);
            }
        }).setNegativeButton("Ignorar", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.showLastCrash$lambda$5(MainActivity.this, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLastCrash$lambda$3(MainActivity this$0, String r, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(r, "$r");
        Object systemService = this$0.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("WaterVR falha", r));
        Toast.makeText(this$0, "Relatório copiado", 0).show();
        CrashLog.INSTANCE.clear(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLastCrash$lambda$4(MainActivity this$0, String r, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(r, "$r");
        this$0.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", r), "Enviar relatório"));
        CrashLog.INSTANCE.clear(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLastCrash$lambda$5(MainActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CrashLog.INSTANCE.clear(this$0);
    }

    private final String localIp() {
        String ip;
        String best = null;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            Iterator it = CollectionsKt.iterator(networkInterfaces);
            while (it.hasNext()) {
                NetworkInterface ni = (NetworkInterface) it.next();
                if (ni.isUp() && !ni.isLoopback()) {
                    Enumeration<InetAddress> inetAddresses = ni.getInetAddresses();
                    Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                    Iterator it2 = CollectionsKt.iterator(inetAddresses);
                    while (it2.hasNext()) {
                        InetAddress a = (InetAddress) it2.next();
                        if ((a instanceof Inet4Address) && !((Inet4Address) a).isLoopbackAddress() && (ip = ((Inet4Address) a).getHostAddress()) != null) {
                            if (KtDefaults.startsWith(ni.getName(), "wlan", false, 2, (Object) null) || KtDefaults.startsWith(ni.getName(), "ap", false, 2, (Object) null)) {
                            return ip;
                        }
                        if (best == null) {
                            best = ip;
                        }
                        }
                    }
                }
            }
            return best;
        } catch (Throwable th) {
            return null;
        }
    }

    private final void saveHostField() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openPairing(String ip) {
        startActivity(new Intent(this, (Class<?>) MoonlightActivity.class).putExtra("pairIp", ip).putExtra("returnHome", true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectPc(String ip) {
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        prefs.setHost(ip);
        MoonlightStore store = new MoonlightStore(this);
        try {
            store.addHost(ip);
            store.setLastHost(ip);
        } catch (Throwable th) {
        }
        boolean zPaired = false;
        this.pcExpanded = false;
        renderPcs();
        refreshStatus();
        try {
            zPaired = store.paired(ip);
        } catch (Throwable th2) {
        }
        if (!zPaired) {
            openPairing(ip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    public final void renderPcs() {
        boolean zPaired;
        boolean paired;
        if (this.pcBox == null) {
            return;
        }
        LinearLayout linearLayout = this.pcBox;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcBox");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        float d = getResources().getDisplayMetrics().density;
        MoonlightStore store = new MoonlightStore(this);
        LinkedHashMap names = new LinkedHashMap();
        for (String ip : store.hosts()) {
            Intrinsics.checkNotNull(ip);
            names.put(ip, ip);
        }
        for (Map.Entry<String, String> entry : this.pcFound.entrySet()) {
            names.put(entry.getKey(), entry.getValue());
        }
        for (Discovery.Peer peer : Discovery.INSTANCE.list()) {
            if (peer.isPc()) {
                names.put(peer.getIp(), peer.getName());
            }
        }
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        final String sel = prefs.getHost();
        if ((!StringsKt.isBlank(sel)) && !names.containsKey(sel)) {
            names.put(sel, sel);
        }
        boolean expanded = this.pcExpanded || StringsKt.isBlank(sel);
        if (!StringsKt.isBlank(sel)) {
            try {
                zPaired = store.paired(sel);
            } catch (Throwable th) {
                zPaired = false;
            }
            if (zPaired) {
                paired = true;
            } else {
                paired = false;
            }
        } else {
            paired = false;
        }
        LinearLayout $this$renderPcs_u24lambda_u246 = new LinearLayout(this);
        $this$renderPcs_u24lambda_u246.setOrientation(0);
        $this$renderPcs_u24lambda_u246.setGravity(16);
        $this$renderPcs_u24lambda_u246.setPadding(renderPcs$dpi(d, 14), renderPcs$dpi(d, 12), renderPcs$dpi(d, 10), renderPcs$dpi(d, 12));
        $this$renderPcs_u24lambda_u246.setBackground(Ui.INSTANCE.round(StringsKt.isBlank(sel) ? Ui.INSTANCE.getCARD2() : Color.rgb(14, 32, 48), 16, this, StringsKt.isBlank(sel) ? Ui.INSTANCE.getSTROKE() : Ui.INSTANCE.getACCENT()));
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(1);
        String str = "🖥  ";
        if (!StringsKt.isBlank(sel)) {
            TextView $this$renderPcs_u24lambda_u249 = new TextView(this);
            String str2 = (String) names.get(sel);
            if (str2 == null) {
                str2 = sel;
            }
            $this$renderPcs_u24lambda_u249.setText("🖥  " + str2);
            $this$renderPcs_u24lambda_u249.setTextSize(17.0f);
            $this$renderPcs_u24lambda_u249.setTextColor(-1);
            col.addView($this$renderPcs_u24lambda_u249);
            col.addView(Ui.INSTANCE.label(this, sel + "   ·   " + (paired ? "✓ pareado" : "● não pareado"), 12.5f, paired ? Ui.INSTANCE.getOK() : Color.rgb(255, 200, 120)));
        } else {
            TextView $this$renderPcs_u24lambda_u248 = new TextView(this);
            $this$renderPcs_u24lambda_u248.setText("Escolha o PC");
            $this$renderPcs_u24lambda_u248.setTextSize(17.0f);
            $this$renderPcs_u24lambda_u248.setTextColor(-1);
            col.addView($this$renderPcs_u24lambda_u248);
            col.addView(Ui.INSTANCE.label(this, names.isEmpty() ? "Procurando PCs na rede…" : "Toque em um PC abaixo", 12.5f, Ui.INSTANCE.getMUTED()));
            str = "🖥  ";
        }
        $this$renderPcs_u24lambda_u246.addView(col, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (!StringsKt.isBlank(sel)) {
            TextView $this$renderPcs_u24lambda_u2411 = new TextView(this);
            $this$renderPcs_u24lambda_u2411.setText(expanded ? "Fechar ▴" : "Trocar ▾");
            $this$renderPcs_u24lambda_u2411.setTextSize(13.0f);
            $this$renderPcs_u24lambda_u2411.setTextColor(Ui.INSTANCE.getACCENT());
            $this$renderPcs_u24lambda_u2411.setPadding(renderPcs$dpi(d, 12), renderPcs$dpi(d, 8), renderPcs$dpi(d, 10), renderPcs$dpi(d, 8));
            $this$renderPcs_u24lambda_u2411.setClickable(true);
            $this$renderPcs_u24lambda_u2411.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.renderPcs$lambda$11$lambda$10(MainActivity.this, view);
                }
            });
            $this$renderPcs_u24lambda_u246.addView($this$renderPcs_u24lambda_u2411);
        }
        LinearLayout linearLayout2 = this.pcBox;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcBox");
            linearLayout2 = null;
        }
        linearLayout2.addView($this$renderPcs_u24lambda_u246, new LinearLayout.LayoutParams(-1, -2));
        if ((!StringsKt.isBlank(sel)) && !paired) {
            LinearLayout linearLayout3 = this.pcBox;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcBox");
                linearLayout3 = null;
            }
            linearLayout3.addView(Ui.INSTANCE.button(this, "Parear com este PC (Moonlight)", true, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.renderPcs.4
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MainActivity.this.openPairing(sel);
                }
            }));
        }
        if (expanded) {
            LinkedHashMap $this$filterKeys$iv = names;
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry entry$iv : (java.util.Set<Map.Entry>) $this$filterKeys$iv.entrySet()) {
                String it = (String) entry$iv.getKey();
                if (!Intrinsics.areEqual(it, sel)) {
                    result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                }
            }
            LinkedHashMap $this$filterKeys$iv2 = result$iv;
            for (Map.Entry entry2 : (java.util.Set<Map.Entry>) $this$filterKeys$iv2.entrySet()) {
                final String ip2 = (String) entry2.getKey();
                String n = (String) entry2.getValue();
                boolean online = !Intrinsics.areEqual(n, ip2);
                LinearLayout linearLayout4 = this.pcBox;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcBox");
                    linearLayout4 = null;
                }
                linearLayout4.addView(Ui.button$default(Ui.INSTANCE, this, str + n + (online ? "   ·   " + ip2 : "   (salvo)"), false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.renderPcs.6
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        MainActivity.this.selectPc(ip2);
                    }
                }, 4, null));
                paired = paired;
            }
            LinearLayout linearLayout5 = this.pcBox;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcBox");
                linearLayout5 = null;
            }
            linearLayout5.addView(Ui.button$default(Ui.INSTANCE, this, "＋  Adicionar PC pelo IP", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.renderPcs.7
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MainActivity.this.askPcIp();
                }
            }, 4, null));
        }
    }

    private static final int renderPcs$dpi(float d, int v) {
        return (int) (v * d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderPcs$lambda$11$lambda$10(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.pcExpanded = !this$0.pcExpanded;
        this$0.renderPcs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void askPcIp() {
        final EditText et = Ui.input$default(Ui.INSTANCE, this, "ex.: 192.168.100.108", "", false, 8, null);
        new AlertDialog.Builder(this).setTitle("IP do PC").setView(et).setPositiveButton("Usar este PC", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.askPcIp$lambda$13(et, MainActivity.this, dialogInterface, i);
            }
        }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askPcIp$lambda$13(EditText et, MainActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(et, "$et");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String ip = StringsKt.trim((CharSequence) et.getText().toString()).toString();
        if (ip.length() > 0) {
            this$0.selectPc(ip);
        }
    }

    private final SpannableStringBuilder dot(String text, int color) {
        SpannableStringBuilder $this$dot_u24lambda_u2414 = new SpannableStringBuilder("● " + text);
        $this$dot_u24lambda_u2414.setSpan(new ForegroundColorSpan(color), 0, 1, 33);
        return $this$dot_u24lambda_u2414;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshChips() {
        SpannableStringBuilder spannableStringBuilderDot;
        ShizukuInfo info;
        SpannableStringBuilder spannableStringBuilderDot2;
        int on = Color.rgb(90, 230, 130);
        int warn = Color.rgb(255, 190, 60);
        int off = Color.rgb(97, 117, 135);
        int bad = Color.rgb(ExternalAppSession.DPI, 90, 110);
        String ip = localIp();
        TextView textView = this.chipIp;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipIp");
            textView = null;
        }
        textView.setText(ip != null ? dot("IP " + ip, Ui.INSTANCE.getACCENT()) : dot("sem Wi-Fi", off));
        TextView textView2 = this.chipRoot;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipRoot");
            textView2 = null;
        }
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        switch (prefs.getRootState()) {
            case 1:
                spannableStringBuilderDot = dot("Root ativo", on);
                break;
            case 2:
                spannableStringBuilderDot = dot("Root negado", bad);
                break;
            default:
                spannableStringBuilderDot = dot("Root", off);
                break;
        }
        textView2.setText(spannableStringBuilderDot);
        try {
            info = ShizukuManager.INSTANCE.refresh();
        } catch (Throwable th) {
            info = null;
        }
        TextView textView3 = this.chipShz;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipShz");
            textView3 = null;
        }
        ShizukuState state = info != null ? info.getState() : null;
        switch (state == null ? -1 : WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
                spannableStringBuilderDot2 = dot("Shizuku ativo", on);
                break;
            case 2:
                spannableStringBuilderDot2 = dot("Shizuku: permitir", warn);
                break;
            case 3:
            case 4:
                spannableStringBuilderDot2 = dot("Shizuku off", off);
                break;
            default:
                spannableStringBuilderDot2 = dot("Shizuku", off);
                break;
        }
        textView3.setText(spannableStringBuilderDot2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void copyIp() {
        String ip = localIp();
        if (ip == null) {
            MainActivity $this$copyIp_u24lambda_u2415 = this;
            Toast.makeText($this$copyIp_u24lambda_u2415, "Sem Wi-Fi: conecte o celular à mesma rede do PC.", 0).show();
        } else {
            Object systemService = getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("IP", ip));
            Toast.makeText(this, "IP " + ip + " copiado", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void askRoot() {
        Toast.makeText(this, "Pedindo root... confirme na caixa do gerenciador de root.", 0).show();
        RootAccess.INSTANCE.request(new Function1<RootAccess.Result, Unit>() { // from class: com.stormvr.app.MainActivity.askRoot.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RootAccess.Result result) {
                invoke2(result);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RootAccess.Result r) {
                Intrinsics.checkNotNullParameter(r, "r");
                Prefs prefs = MainActivity.this.prefs;
                if (prefs == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    prefs = null;
                }
                prefs.setRootState(r.getGranted() ? 1 : 2);
                MainActivity.this.refreshChips();
                Toast.makeText(MainActivity.this, r.getMessage(), 1).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void askShizuku() {
        ShizukuInfo i;
        try {
            i = ShizukuManager.INSTANCE.refresh();
        } catch (Throwable th) {
            i = null;
        }
        ShizukuState state = i != null ? i.getState() : null;
        switch (state == null ? -1 : WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
                Toast.makeText(this, "Shizuku ativo e autorizado.", 0).show();
                break;
            case 2:
                if (!ShizukuManager.INSTANCE.requestPermission()) {
                    Toast.makeText(this, "No app Shizuku › Apps autorizados, permita o WaterVR.", 1).show();
                }
                break;
            default:
                Toast.makeText(this, ShizukuManager.INSTANCE.notReadyMessage(), 1).show();
                ShizukuManager.INSTANCE.openShizuku(this);
                break;
        }
        refreshChips();
    }

    private final View buildUi() {
        float[] fArr;
        char c;
        LinearLayout $this$buildUi_u24lambda_u2416 = new LinearLayout(this);
        $this$buildUi_u24lambda_u2416.setOrientation(1);
        $this$buildUi_u24lambda_u2416.setPadding(buildUi$dp(this, 16), buildUi$dp(this, 14), buildUi$dp(this, 16), buildUi$dp(this, 20));
        $this$buildUi_u24lambda_u2416.setBackground(Ui.INSTANCE.screenBg());
        int i = 0;
        char c2 = 2;
        StarHero hero = new StarHero(this, 0, 2, null);
        LinearLayout $this$buildUi_u24lambda_u2417 = new LinearLayout(this);
        $this$buildUi_u24lambda_u2417.setOrientation(1);
        $this$buildUi_u24lambda_u2417.setGravity(1);
        $this$buildUi_u24lambda_u2417.setPadding(buildUi$dp(this, 14), buildUi$dp(this, 56), buildUi$dp(this, 14), buildUi$dp(this, 10));
        ImageView $this$buildUi_u24lambda_u2419 = new ImageView(this);
        $this$buildUi_u24lambda_u2419.setImageResource(R.mipmap.ic_watervr);
        $this$buildUi_u24lambda_u2419.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GradientDrawable $this$buildUi_u24lambda_u2419_u24lambda_u2418 = new GradientDrawable();
        $this$buildUi_u24lambda_u2419_u24lambda_u2418.setShape(1);
        $this$buildUi_u24lambda_u2419_u24lambda_u2418.setColor(-1);
        $this$buildUi_u24lambda_u2419.setBackground($this$buildUi_u24lambda_u2419_u24lambda_u2418);
        $this$buildUi_u24lambda_u2419.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        $this$buildUi_u24lambda_u2419.setClipToOutline(true);
        $this$buildUi_u24lambda_u2419.setElevation(buildUi$dp(this, 6));
        $this$buildUi_u24lambda_u2417.addView($this$buildUi_u24lambda_u2419, new LinearLayout.LayoutParams(buildUi$dp(this, 84), buildUi$dp(this, 84)));
        TextView $this$buildUi_u24lambda_u2420 = new TextView(this);
        $this$buildUi_u24lambda_u2420.setText("WATERVR");
        $this$buildUi_u24lambda_u2420.setTextSize(30.0f);
        $this$buildUi_u24lambda_u2420.setLetterSpacing(0.12f);
        $this$buildUi_u24lambda_u2420.setGravity(17);
        $this$buildUi_u24lambda_u2420.setTextColor(Color.rgb(207, 207, 207));
        $this$buildUi_u24lambda_u2420.setTypeface(Typeface.create("sans-serif-black", 0));
        $this$buildUi_u24lambda_u2420.setPadding(0, buildUi$dp(this, 12), 0, 0);
        $this$buildUi_u24lambda_u2420.setShadowLayer(buildUi$dp(this, 14), 0.0f, 0.0f, Color.argb(200, 0, 119, 247));
        $this$buildUi_u24lambda_u2417.addView($this$buildUi_u24lambda_u2420);
        TextView $this$buildUi_u24lambda_u2421 = new TextView(this);
        $this$buildUi_u24lambda_u2421.setText("Seu celular vira headset e controles");
        $this$buildUi_u24lambda_u2421.setTextSize(13.0f);
        $this$buildUi_u24lambda_u2421.setGravity(17);
        $this$buildUi_u24lambda_u2421.setTextColor(Color.argb(190, 255, 255, 255));
        $this$buildUi_u24lambda_u2421.setPadding(0, buildUi$dp(this, 2), 0, 0);
        $this$buildUi_u24lambda_u2417.addView($this$buildUi_u24lambda_u2421);
        LinearLayout credit = new LinearLayout(this);
        credit.setGravity(17);
        credit.setPadding(0, buildUi$dp(this, 8), 0, 0);
        ImageView author = new ImageView(this);
        author.setImageResource(R.drawable.img_oluke);
        author.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GradientDrawable round = new GradientDrawable();
        round.setShape(1);
        round.setColor(-1);
        author.setBackground(round);
        author.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        author.setClipToOutline(true);
        credit.addView(author, new LinearLayout.LayoutParams(buildUi$dp(this, 24), buildUi$dp(this, 24)));
        TextView creditText = new TextView(this);
        creditText.setText("Baseado no StormVR, de OLUKE · AGPL-3.0 · Licenças");
        credit.setOnClickListener(view -> Licenses.show(this));
        creditText.setTextSize(12.0f);
        creditText.setTextColor(Color.argb(190, 255, 255, 255));
        creditText.setPadding(buildUi$dp(this, 8), 0, 0, 0);
        credit.addView(creditText);
        $this$buildUi_u24lambda_u2417.addView(credit);
        TextView changelog = new TextView(this);
        changelog.setText("📋  Changelog");
        changelog.setTextSize(13.0f);
        changelog.setTypeface(Typeface.DEFAULT_BOLD);
        changelog.setTextColor(Color.argb(187, 255, 255, 255));
        changelog.setGravity(17);
        changelog.setPadding(buildUi$dp(this, 18), 0, buildUi$dp(this, 18), 0);
        changelog.setBackground(Ui.INSTANCE.soft(this, Ui.INSTANCE.getCARD(), 30));
        changelog.setOnClickListener(v -> Changelog.show(this, null));
        LinearLayout.LayoutParams changelogLp = new LinearLayout.LayoutParams(-2, buildUi$dp(this, 44));
        changelogLp.gravity = 1;
        changelogLp.topMargin = buildUi$dp(this, 8);
        changelogLp.bottomMargin = buildUi$dp(this, 8);
        $this$buildUi_u24lambda_u2417.addView(changelog, changelogLp);
        LinearLayout $this$buildUi_u24lambda_u2422 = new LinearLayout(this);
        $this$buildUi_u24lambda_u2422.setOrientation(0);
        $this$buildUi_u24lambda_u2422.setGravity(17);
        int k = 5;
        List links = CollectionsKt.listOf(new Pair[]{new Pair(Integer.valueOf(R.drawable.ic_youtube), SupportUi.YOUTUBE), new Pair(Integer.valueOf(R.drawable.ic_instagram), "https://www.instagram.com/oluke.skull/"), new Pair(Integer.valueOf(R.drawable.ic_tiktok), SupportUi.TIKTOK), new Pair(Integer.valueOf(R.drawable.ic_github), "https://github.com/oluke0f-art"), new Pair(Integer.valueOf(R.drawable.ic_pix), SupportUi.LIVEPIX)});
        Iterator it = links.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int k2 = i2;
            int i3 = i2 + 1;
            final Pair l = (Pair) it.next();
            float big = buildUi$dp(this, 25);
            float small = buildUi$dp(this, k);
            if (k2 == 0) {
                fArr = new float[8];
                fArr[i] = big;
                fArr[1] = big;
                fArr[c2] = small;
                fArr[3] = small;
                fArr[4] = small;
                fArr[5] = small;
                fArr[6] = big;
                fArr[7] = big;
            } else if (k2 == links.size() - 1) {
                fArr = new float[8];
                fArr[i] = small;
                fArr[1] = small;
                fArr[2] = big;
                fArr[3] = big;
                fArr[4] = big;
                fArr[5] = big;
                fArr[6] = small;
                fArr[7] = small;
            } else {
                float[] fArr2 = new float[8];
                while (i < 8) {
                    fArr2[i] = small;
                    i++;
                }
                fArr = fArr2;
            }
            float[] radii = fArr;
            FrameLayout $this$buildUi_u24lambda_u2425 = new FrameLayout(this);
            Iterator it2 = it;
            $this$buildUi_u24lambda_u2425.setClickable(true);
            GradientDrawable $this$buildUi_u24lambda_u2425_u24lambda_u2423 = new GradientDrawable();
            $this$buildUi_u24lambda_u2425_u24lambda_u2423.setColor(Ui.INSTANCE.getCARD());
            $this$buildUi_u24lambda_u2425_u24lambda_u2423.setCornerRadii(radii);
            $this$buildUi_u24lambda_u2425_u24lambda_u2423.setStroke(buildUi$dp(this, 1), Color.argb(30, 255, 255, 255));
            $this$buildUi_u24lambda_u2425.setBackground($this$buildUi_u24lambda_u2425_u24lambda_u2423);
            $this$buildUi_u24lambda_u2425.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.buildUi$lambda$25$lambda$24(l, MainActivity.this, view);
                }
            });
            $this$buildUi_u24lambda_u2425.addView(Ui.icon$default(Ui.INSTANCE, this, ((Number) l.getFirst()).intValue(), 24, null, 8, null), new FrameLayout.LayoutParams(buildUi$dp(this, 24), buildUi$dp(this, 24), 17));
            FrameLayout frameLayout = $this$buildUi_u24lambda_u2425;
            LinearLayout.LayoutParams $this$buildUi_u24lambda_u2426 = new LinearLayout.LayoutParams(0, buildUi$dp(this, 48), (k2 == 0 || k2 == links.size() - 1) ? 1.2f : 1.0f);
            if (k2 > 0) {
                c = 3;
                $this$buildUi_u24lambda_u2426.leftMargin = buildUi$dp(this, 3);
            } else {
                c = 3;
            }
            Unit unit = Unit.INSTANCE;
            $this$buildUi_u24lambda_u2422.addView(frameLayout, $this$buildUi_u24lambda_u2426);
            it = it2;
            i2 = i3;
            k = 5;
            c2 = 2;
            i = 0;
        }
        hero.addView($this$buildUi_u24lambda_u2417, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout $this$buildUi_u24lambda_u2428 = new LinearLayout(this);
        $this$buildUi_u24lambda_u2428.setOrientation(0);
        $this$buildUi_u24lambda_u2428.setGravity(17);
        $this$buildUi_u24lambda_u2428.setClickable(true);
        $this$buildUi_u24lambda_u2428.setBackground(Ui.INSTANCE.soft(this, Ui.INSTANCE.getCARD(), 30));
        $this$buildUi_u24lambda_u2428.setPadding(buildUi$dp(this, 14), 0, buildUi$dp(this, 14), 0);
        $this$buildUi_u24lambda_u2428.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.buildUi$lambda$28$lambda$27(MainActivity.this, view);
            }
        });
        TextView $this$buildUi_u24lambda_u2429 = new TextView(this);
        $this$buildUi_u24lambda_u2429.setText("Ajudar OLuke");
        $this$buildUi_u24lambda_u2429.setTextSize(13.0f);
        $this$buildUi_u24lambda_u2429.setTextColor(Color.argb(187, 255, 255, 255));
        $this$buildUi_u24lambda_u2429.setTypeface(Typeface.DEFAULT_BOLD);
        $this$buildUi_u24lambda_u2429.setSingleLine(true);
        $this$buildUi_u24lambda_u2428.addView($this$buildUi_u24lambda_u2429);
        ImageView imageViewIcon$default = Ui.icon$default(Ui.INSTANCE, this, R.drawable.ic_coffee, 20, null, 8, null);
        LinearLayout.LayoutParams $this$buildUi_u24lambda_u2430 = new LinearLayout.LayoutParams(buildUi$dp(this, 20), buildUi$dp(this, 20));
        $this$buildUi_u24lambda_u2430.leftMargin = buildUi$dp(this, 5);
        Unit unit2 = Unit.INSTANCE;
        $this$buildUi_u24lambda_u2428.addView(imageViewIcon$default, $this$buildUi_u24lambda_u2430);
        FrameLayout.LayoutParams $this$buildUi_u24lambda_u2431 = new FrameLayout.LayoutParams(-2, buildUi$dp(this, 44), 8388661);
        $this$buildUi_u24lambda_u2431.topMargin = buildUi$dp(this, 14);
        $this$buildUi_u24lambda_u2431.rightMargin = buildUi$dp(this, 14);
        Unit unit3 = Unit.INSTANCE;
        hero.addView($this$buildUi_u24lambda_u2428, $this$buildUi_u24lambda_u2431);
        FrameLayout $this$buildUi_u24lambda_u2433 = new FrameLayout(this);
        $this$buildUi_u24lambda_u2433.setBackground(Ui.INSTANCE.soft(this, Ui.INSTANCE.getCARD(), 30));
        $this$buildUi_u24lambda_u2433.setClickable(true);
        $this$buildUi_u24lambda_u2433.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.buildUi$lambda$33$lambda$32(MainActivity.this, view);
            }
        });
        $this$buildUi_u24lambda_u2433.addView(Ui.icon$default(Ui.INSTANCE, this, R.drawable.ic_settings, 22, null, 8, null), new FrameLayout.LayoutParams(buildUi$dp(this, 22), buildUi$dp(this, 22), 17));
        this.gearBtn = $this$buildUi_u24lambda_u2433;
        View view = this.gearBtn;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gearBtn");
            view = null;
        }
        FrameLayout.LayoutParams $this$buildUi_u24lambda_u2434 = new FrameLayout.LayoutParams(buildUi$dp(this, 44), buildUi$dp(this, 44), 8388659);
        $this$buildUi_u24lambda_u2434.topMargin = buildUi$dp(this, 14);
        $this$buildUi_u24lambda_u2434.leftMargin = buildUi$dp(this, 14);
        Unit unit4 = Unit.INSTANCE;
        hero.addView(view, $this$buildUi_u24lambda_u2434);
        LinearLayout.LayoutParams $this$buildUi_u24lambda_u2435 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildUi_u24lambda_u2435.bottomMargin = buildUi$dp(this, 6);
        Unit unit5 = Unit.INSTANCE;
        $this$buildUi_u24lambda_u2416.addView(hero, $this$buildUi_u24lambda_u2435);
        this.chipIp = buildUi$chip(this, 1.5f, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.11
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.copyIp();
            }
        });
        this.chipRoot = buildUi$chip(this, 1.0f, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.askRoot();
            }
        });
        this.chipShz = buildUi$chip(this, 1.2f, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.13
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.askShizuku();
            }
        });
        LinearLayout $this$buildUi_u24lambda_u2438 = new LinearLayout(this);
        $this$buildUi_u24lambda_u2438.setOrientation(0);
        $this$buildUi_u24lambda_u2438.setPadding(buildUi$dp(this, 2), 0, 0, buildUi$dp(this, 10));
        TextView textView = this.chipIp;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipIp");
            textView = null;
        }
        $this$buildUi_u24lambda_u2438.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.5f));
        TextView textView2 = this.chipRoot;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipRoot");
            textView2 = null;
        }
        $this$buildUi_u24lambda_u2438.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = this.chipShz;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chipShz");
            textView3 = null;
        }
        $this$buildUi_u24lambda_u2438.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.3f));
        $this$buildUi_u24lambda_u2416.addView($this$buildUi_u24lambda_u2438);
        final SharedPreferences vrPrefs = getSharedPreferences("vrroom", 0);
        final Button btn3d = Ui.button$default(Ui.INSTANCE, this, "👁   3D", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity$buildUi$btn3d$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                vrPrefs.edit().putBoolean("stereo", true).apply();
                Function0 function0 = MainActivity.this.refreshStereoUi;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }, 4, null);
        final Button btn2d = Ui.button$default(Ui.INSTANCE, this, "🖥   2D", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity$buildUi$btn2d$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                vrPrefs.edit().putBoolean("stereo", false).apply();
                Function0 function0 = MainActivity.this.refreshStereoUi;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }, 4, null);
        this.refreshStereoUi = new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.14
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                boolean on = vrPrefs.getBoolean("stereo", true);
                btn3d.setBackground(Ui.INSTANCE.round(on ? Color.rgb(36, 110, 56) : Ui.INSTANCE.getCARD2(), 16, MainActivity.this, on ? Color.rgb(102, 187, 106) : Ui.INSTANCE.getSTROKE()));
                btn2d.setBackground(Ui.INSTANCE.round(!on ? Color.rgb(36, 110, 56) : Ui.INSTANCE.getCARD2(), 16, MainActivity.this, !on ? Color.rgb(102, 187, 106) : Ui.INSTANCE.getSTROKE()));
                btn3d.setText((on ? "✓  " : "") + "👁   3D (estéreo)");
                btn2d.setText((on ? "" : "✓  ") + "🖥   2D");
            }
        };
        Prefs prefs = this.prefs;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        if (prefs.getSteamVrTile()) {
            LinearLayout trk = Ui.INSTANCE.section(this, "🛰", "SteamVR", "Jogos de PC VR no celular.");
            LinearLayout $this$buildUi_u24lambda_u2439 = new LinearLayout(this);
            $this$buildUi_u24lambda_u2439.setOrientation(1);
            this.pcBox = $this$buildUi_u24lambda_u2439;
            LinearLayout linearLayout = this.pcBox;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcBox");
                linearLayout = null;
            }
            LinearLayout.LayoutParams $this$buildUi_u24lambda_u2440 = new LinearLayout.LayoutParams(-1, -2);
            $this$buildUi_u24lambda_u2440.bottomMargin = buildUi$dp(this, 4);
            Unit unit6 = Unit.INSTANCE;
            trk.addView(linearLayout, $this$buildUi_u24lambda_u2440);
            LinearLayout $this$buildUi_u24lambda_u2441 = new LinearLayout(this);
            $this$buildUi_u24lambda_u2441.setOrientation(0);
            this.seg = $this$buildUi_u24lambda_u2441;
            this.btn3 = Ui.button$default(Ui.INSTANCE, this, "3DoF", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.18
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MainActivity.this.setMode(false);
                }
            }, 4, null);
            this.btn6 = Ui.button$default(Ui.INSTANCE, this, "6DoF", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.19
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MainActivity.this.setMode(true);
                }
            }, 4, null);
            LinearLayout linearLayout2 = this.seg;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seg");
                linearLayout2 = null;
            }
            Button button = this.btn3;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btn3");
                button = null;
            }
            LinearLayout.LayoutParams $this$buildUi_u24lambda_u2442 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            $this$buildUi_u24lambda_u2442.rightMargin = buildUi$dp(this, 6);
            Unit unit7 = Unit.INSTANCE;
            linearLayout2.addView(button, $this$buildUi_u24lambda_u2442);
            LinearLayout linearLayout3 = this.seg;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seg");
                linearLayout3 = null;
            }
            Button button2 = this.btn6;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btn6");
                button2 = null;
            }
            LinearLayout.LayoutParams $this$buildUi_u24lambda_u2443 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            $this$buildUi_u24lambda_u2443.leftMargin = buildUi$dp(this, 6);
            Unit unit8 = Unit.INSTANCE;
            linearLayout3.addView(button2, $this$buildUi_u24lambda_u2443);
            LinearLayout linearLayout4 = this.seg;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seg");
                linearLayout4 = null;
            }
            trk.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
            this.tvHint = Ui.INSTANCE.label(this, "", 12.0f, Ui.INSTANCE.getMUTED());
            TextView textView4 = this.tvHint;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvHint");
                textView4 = null;
            }
            trk.addView(textView4);
            TextView $this$buildUi_u24lambda_u2444 = Ui.INSTANCE.label(this, "Imagem", 12.0f, Ui.INSTANCE.getMUTED());
            $this$buildUi_u24lambda_u2444.setPadding(0, buildUi$dp(this, 8), 0, 0);
            trk.addView($this$buildUi_u24lambda_u2444);
            LinearLayout imgRow = new LinearLayout(this);
            imgRow.setOrientation(0);
            Button button3 = btn3d;
            LinearLayout.LayoutParams $this$buildUi_u24lambda_u2446 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            $this$buildUi_u24lambda_u2446.rightMargin = buildUi$dp(this, 6);
            Unit unit9 = Unit.INSTANCE;
            imgRow.addView(button3, $this$buildUi_u24lambda_u2446);
            LinearLayout.LayoutParams $this$buildUi_u24lambda_u2447 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            $this$buildUi_u24lambda_u2447.leftMargin = buildUi$dp(this, 6);
            Unit unit10 = Unit.INSTANCE;
            imgRow.addView(btn2d, $this$buildUi_u24lambda_u2447);
            trk.addView(imgRow, new LinearLayout.LayoutParams(-1, -2));
            Button button4 = Ui.INSTANCE.button(this, "▶   Iniciar SteamVR", true, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.25
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    SteamVrFlow.INSTANCE.start(MainActivity.this);
                }
            });
            LinearLayout.LayoutParams $this$buildUi_u24lambda_u2448 = new LinearLayout.LayoutParams(-1, buildUi$dp(this, 60));
            $this$buildUi_u24lambda_u2448.topMargin = buildUi$dp(this, 10);
            Unit unit11 = Unit.INSTANCE;
            trk.addView(button4, $this$buildUi_u24lambda_u2448);
            this.tvStatus = Ui.INSTANCE.label(this, "", 12.0f, Ui.INSTANCE.getMUTED());
            TextView textView5 = this.tvStatus;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                textView5 = null;
            }
            trk.addView(textView5);
            $this$buildUi_u24lambda_u2416.addView(trk);
        } else {
            this.pcBox = new LinearLayout(this);
            this.seg = new LinearLayout(this);
            this.btn3 = new Button(this);
            this.btn6 = new Button(this);
            this.tvHint = new TextView(this);
            this.tvStatus = new TextView(this);
        }
        Function0<Unit> function0 = this.refreshStereoUi;
        if (function0 != null) {
            function0.invoke();
            Unit unit12 = Unit.INSTANCE;
        }
        Button button5 = Ui.INSTANCE.button(this, "🥽   Sala VR\nnavegador, TV, apps e mãos — toque para entrar", true, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.27
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) VrRoomActivity.class).putExtra(VrRoomActivity.EXTRA_AUTO_ENTER, true));
            }
        });
        LinearLayout.LayoutParams $this$buildUi_u24lambda_u2449 = new LinearLayout.LayoutParams(-1, buildUi$dp(this, 78));
        $this$buildUi_u24lambda_u2449.topMargin = buildUi$dp(this, 12);
        Unit unit13 = Unit.INSTANCE;
        $this$buildUi_u24lambda_u2416.addView(button5, $this$buildUi_u24lambda_u2449);
        final LinearLayout $this$buildUi_u24lambda_u2450 = new LinearLayout(this);
        $this$buildUi_u24lambda_u2450.setOrientation(1);
        $this$buildUi_u24lambda_u2450.setVisibility(8);
        final Button moreBtn = Ui.button$default(Ui.INSTANCE, this, "⋯   Mais opções  ▾", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity$buildUi$moreBtn$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        }, 4, null);
        moreBtn.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MainActivity.buildUi$lambda$51($this$buildUi_u24lambda_u2450, moreBtn, view2);
            }
        });
        LinearLayout.LayoutParams $this$buildUi_u24lambda_u2452 = new LinearLayout.LayoutParams(-1, buildUi$dp(this, 52));
        $this$buildUi_u24lambda_u2452.topMargin = buildUi$dp(this, 12);
        Unit unit14 = Unit.INSTANCE;
        $this$buildUi_u24lambda_u2416.addView(moreBtn, $this$buildUi_u24lambda_u2452);
        $this$buildUi_u24lambda_u2416.addView($this$buildUi_u24lambda_u2450);
        $this$buildUi_u24lambda_u2450.addView(Ui.INSTANCE.row(this, Ui.tile$default(Ui.INSTANCE, this, "⚔️", "StormSaber", "jogo de sabres", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.31
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) StormSaberActivity.class));
            }
        }, 16, null), Ui.tile$default(Ui.INSTANCE, this, "📺", "Moonlight", "espelhar o PC", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.32
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppNav.go$default(AppNav.INSTANCE, MainActivity.this, 2, null, 4, null);
            }
        }, 16, null)));
        $this$buildUi_u24lambda_u2450.addView(Ui.INSTANCE.row(this, Ui.tile$default(Ui.INSTANCE, this, "🕹", "Modo controle", "este celular vira controle", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.33
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppNav.go$default(AppNav.INSTANCE, MainActivity.this, 3, null, 4, null);
            }
        }, 16, null), Ui.tile$default(Ui.INSTANCE, this, "🎮", "Gamepad", "mapear botões", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.34
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppNav.go$default(AppNav.INSTANCE, MainActivity.this, 4, null, 4, null);
            }
        }, 16, null)));
        $this$buildUi_u24lambda_u2450.addView(Ui.INSTANCE.row(this, Ui.tile$default(Ui.INSTANCE, this, "📱", "Aplicativos", "apps do Android na TV", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.35
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) AppLauncherActivity.class));
            }
        }, 16, null), Ui.tile$default(Ui.INSTANCE, this, "✋", "Mãos", "rastreamento e ajustes", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.36
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppNav.INSTANCE.go(MainActivity.this, 5, new Function1<Intent, Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.36.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
                        invoke2(intent);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Intent it3) {
                        Intrinsics.checkNotNullParameter(it3, "it");
                        it3.putExtra(SettingsActivity.EXTRA_TAB, 1);
                    }
                });
            }
        }, 16, null)));
        $this$buildUi_u24lambda_u2450.addView(Ui.button$default(Ui.INSTANCE, this, "🎮   Controles: escolher direito / esquerdo", false, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.37
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerPicker.INSTANCE.showDialog(MainActivity.this);
            }
        }, 4, null));
        this.joy = new JoyConSection(this);
        JoyConSection joyConSection = this.joy;
        if (joyConSection == null) {
            Intrinsics.throwUninitializedPropertyAccessException("joy");
            joyConSection = null;
        }
        $this$buildUi_u24lambda_u2450.addView(joyConSection.getView());
        TextView $this$buildUi_u24lambda_u2453 = Ui.INSTANCE.label(this, "Projetos do OLUKE, criador do StormVR", 16.0f, -1);
        $this$buildUi_u24lambda_u2453.setPadding(buildUi$dp(this, 4), buildUi$dp(this, 14), 0, buildUi$dp(this, 8));
        $this$buildUi_u24lambda_u2450.addView($this$buildUi_u24lambda_u2453);
        $this$buildUi_u24lambda_u2450.addView(Ui.INSTANCE.row(this, buildUi$projectCard(this, this, R.drawable.ic_smartphone, "Janus", "Um porte do Scrcpy para Android, com interface amigável e conexão facilitada.", "https://github.com/oluke0f-art/Janus/releases"), buildUi$projectCard(this, this, R.drawable.ic_shizuku, "Shizuku", "Funções avançadas sem ROOT. Requer Android 11 ou superior.", "https://play.google.com/store/apps/details?id=moe.shizuku.privileged.api&hl=pt_BR")));
        LinearLayout.LayoutParams $this$buildUi_u24lambda_u2459 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildUi_u24lambda_u2459.topMargin = buildUi$dp(this, 14);
        Unit unit15 = Unit.INSTANCE;
        $this$buildUi_u24lambda_u2450.addView($this$buildUi_u24lambda_u2422, $this$buildUi_u24lambda_u2459);
        Button button6 = Ui.INSTANCE.button(this, "💜  Me ajude a continuar melhorando o StormVR", true, new Function0<Unit>() { // from class: com.stormvr.app.MainActivity.buildUi.40
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) SettingsActivity.class).putExtra(SettingsActivity.EXTRA_TAB, 6));
            }
        });
        LinearLayout.LayoutParams $this$buildUi_u24lambda_u2460 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildUi_u24lambda_u2460.topMargin = buildUi$dp(this, 12);
        Unit unit16 = Unit.INSTANCE;
        $this$buildUi_u24lambda_u2450.addView(button6, $this$buildUi_u24lambda_u2460);
        TextView $this$buildUi_u24lambda_u2461 = Ui.INSTANCE.label(this, "Engrenagem ⚙ no topo: ajustes do headset, Bluetooth, Moonlight e mais.", 12.0f, Ui.INSTANCE.getMUTED());
        $this$buildUi_u24lambda_u2461.setPadding(0, buildUi$dp(this, 10), 0, 0);
        $this$buildUi_u24lambda_u2416.addView($this$buildUi_u24lambda_u2461);
        ScrollView $this$buildUi_u24lambda_u2462 = new ScrollView(this);
        $this$buildUi_u24lambda_u2462.addView($this$buildUi_u24lambda_u2416);
        $this$buildUi_u24lambda_u2462.setBackground(Ui.INSTANCE.screenBg());
        $this$buildUi_u24lambda_u2462.setVerticalScrollBarEnabled(false);
        return $this$buildUi_u24lambda_u2462;
    }

    private static final int buildUi$dp(MainActivity c, int v) {
        return Ui.INSTANCE.dp(c, v);
    }

    private static final void buildUi$openUrl(MainActivity this$0, String url) {
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildUi$lambda$25$lambda$24(Pair l, MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(l, "$l");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        buildUi$openUrl(this$0, (String) l.getSecond());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildUi$lambda$28$lambda$27(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        buildUi$openUrl(this$0, SupportUi.LIVEPIX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildUi$lambda$33$lambda$32(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AppNav.go$default(AppNav.INSTANCE, this$0, 5, null, 4, null);
    }

    private static final TextView buildUi$chip(MainActivity c, float weight, final Function0<Unit> function0) {
        TextView $this$buildUi_u24chip_u24lambda_u2437 = new TextView(c);
        $this$buildUi_u24chip_u24lambda_u2437.setTextSize(11.0f);
        $this$buildUi_u24chip_u24lambda_u2437.setTextColor(Color.rgb(124, 147, 168));
        $this$buildUi_u24chip_u24lambda_u2437.setGravity(16);
        $this$buildUi_u24chip_u24lambda_u2437.setMaxLines(1);
        $this$buildUi_u24chip_u24lambda_u2437.setClickable(true);
        $this$buildUi_u24chip_u24lambda_u2437.setPadding(0, buildUi$dp(c, 4), buildUi$dp(c, 6), buildUi$dp(c, 4));
        $this$buildUi_u24chip_u24lambda_u2437.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.buildUi$chip$lambda$37$lambda$36(function0, view);
            }
        });
        return $this$buildUi_u24chip_u24lambda_u2437;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildUi$chip$lambda$37$lambda$36(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildUi$lambda$51(LinearLayout more, Button moreBtn, View it) {
        Intrinsics.checkNotNullParameter(more, "$more");
        Intrinsics.checkNotNullParameter(moreBtn, "$moreBtn");
        boolean open = more.getVisibility() != 0;
        more.setVisibility(open ? 0 : 8);
        moreBtn.setText(open ? "⋯   Menos opções  ▴" : "⋯   Mais opções  ▾");
    }

    private static final LinearLayout buildUi$projectCard(MainActivity c, final MainActivity this$0, int iconRes, String name, String desc, final String url) {
        LinearLayout $this$buildUi_u24projectCard_u24lambda_u2458 = new LinearLayout(c);
        $this$buildUi_u24projectCard_u24lambda_u2458.setOrientation(1);
        $this$buildUi_u24projectCard_u24lambda_u2458.setClickable(true);
        $this$buildUi_u24projectCard_u24lambda_u2458.setBackground(Ui.INSTANCE.soft(c, Ui.INSTANCE.getPROJECT(), 15));
        $this$buildUi_u24projectCard_u24lambda_u2458.setPadding(buildUi$dp(c, 14), buildUi$dp(c, 14), buildUi$dp(c, 14), buildUi$dp(c, 14));
        LinearLayout head = new LinearLayout(c);
        head.setOrientation(0);
        head.setGravity(16);
        head.addView(Ui.icon$default(Ui.INSTANCE, c, iconRes, 26, null, 8, null));
        TextView $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2455 = new TextView(c);
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2455.setText(name);
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2455.setTextSize(16.0f);
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2455.setTextColor(Color.argb(190, 255, 255, 255));
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2455.setPadding(buildUi$dp(c, 8), 0, 0, 0);
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2455.setTypeface(Typeface.create("sans-serif-medium", 1));
        head.addView($this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2455, new LinearLayout.LayoutParams(0, -2, 1.0f));
        head.addView(Ui.icon$default(Ui.INSTANCE, c, R.drawable.ic_external_link, 18, null, 8, null));
        $this$buildUi_u24projectCard_u24lambda_u2458.addView(head);
        TextView $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2456 = new TextView(c);
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2456.setText(desc);
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2456.setTextSize(10.5f);
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2456.setTextColor(Color.argb(110, 255, 255, 255));
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2456.setPadding(0, buildUi$dp(c, 6), 0, 0);
        $this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2456.setLineSpacing(0.0f, 1.1f);
        $this$buildUi_u24projectCard_u24lambda_u2458.addView($this$buildUi_u24projectCard_u24lambda_u2458_u24lambda_u2456);
        $this$buildUi_u24projectCard_u24lambda_u2458.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.MainActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.buildUi$projectCard$lambda$58$lambda$57(this$0, url, view);
            }
        });
        return $this$buildUi_u24projectCard_u24lambda_u2458;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildUi$projectCard$lambda$58$lambda$57(MainActivity this$0, String url, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(url, "$url");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMode(boolean six) {
        Prefs prefs = null;
        if (six) {
            Prefs prefs2 = this.prefs;
            if (prefs2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs2 = null;
            }
            if (!prefs2.getDev6dof()) {
                Toast.makeText(this, "6DoF está DESATIVADO. Libere em Configurações › Desenvolvedor (experimental).", 1).show();
                return;
            }
        }
        Prefs prefs3 = this.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs3 = null;
        }
        if (prefs3.getSixDof() == six) {
            return;
        }
        Prefs prefs4 = this.prefs;
        if (prefs4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            prefs = prefs4;
        }
        prefs.setSixDof(six);
        refreshMode();
    }

    private final void refreshMode() {
        String str;
        Prefs prefs = this.prefs;
        Prefs prefs2 = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        boolean six = prefs.getSixDof();
        LinearLayout linearLayout = this.seg;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seg");
            linearLayout = null;
        }
        Prefs prefs3 = this.prefs;
        if (prefs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs3 = null;
        }
        linearLayout.setVisibility(prefs3.getDev6dof() ? 0 : 8);
        TextView textView = this.tvHint;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHint");
            textView = null;
        }
        LinearLayout linearLayout2 = this.seg;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seg");
            linearLayout2 = null;
        }
        textView.setVisibility(linearLayout2.getVisibility());
        Button button = this.btn3;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btn3");
            button = null;
        }
        refreshMode$style(this, button, !six);
        Button button2 = this.btn6;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btn6");
            button2 = null;
        }
        refreshMode$style(this, button2, six);
        Button button3 = this.btn3;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btn3");
            button3 = null;
        }
        button3.setText((!six ? "● " : "") + "3DoF");
        Button button4 = this.btn6;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btn6");
            button4 = null;
        }
        button4.setText((six ? "● " : "") + "6DoF");
        TextView textView2 = this.tvHint;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHint");
            textView2 = null;
        }
        if (!six) {
            Prefs prefs4 = this.prefs;
            if (prefs4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                prefs2 = prefs4;
            }
            str = prefs2.getDevHandsToSteam() ? "3DoF + mãos: rotação pelo giroscópio e mãos pela câmera (experimental). Liga ao tocar em SteamVR." : "3DoF: rotação pelo giroscópio. Liga sozinho ao tocar em SteamVR.";
        } else {
            str = "6DoF: posição + rotação + mãos pela câmera (ARCore). Liga ao tocar em SteamVR; o app precisa ficar na tela, aberto e com a tela ligada.";
        }
        textView2.setText(str);
    }

    private static final void refreshMode$style(MainActivity this$0, Button b, boolean on) {
        Ui ui = Ui.INSTANCE;
        Ui ui2 = Ui.INSTANCE;
        b.setBackground(Ui.round$default(ui, on ? ui2.getACCENT() : ui2.getCARD2(), 14, this$0, 0, 8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshStatus() {
        String t;
        if (this.tvStatus == null) {
            return;
        }
        refreshMode();
        Prefs prefs = this.prefs;
        TextView textView = null;
        if (prefs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            prefs = null;
        }
        if (StringsKt.isBlank(prefs.getHost())) {
            t = "Selecione um PC acima.";
        } else {
            Prefs prefs2 = this.prefs;
            if (prefs2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                prefs2 = null;
            }
            t = "Rastreamento " + (prefs2.getSixDof() ? "6DoF" : "3DoF") + " liga sozinho ao iniciar.";
        }
        TextView textView2 = this.tvStatus;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView2 = null;
        }
        if (!Intrinsics.areEqual(textView2.getText().toString(), t)) {
            TextView textView3 = this.tvStatus;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            } else {
                textView = textView3;
            }
            textView.setText(t);
        }
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 4242 || this.joy == null) {
            return;
        }
        JoyConSection joyConSection = this.joy;
        if (joyConSection == null) {
            Intrinsics.throwUninitializedPropertyAccessException("joy");
            joyConSection = null;
        }
        joyConSection.onPermissionResult();
    }
}
