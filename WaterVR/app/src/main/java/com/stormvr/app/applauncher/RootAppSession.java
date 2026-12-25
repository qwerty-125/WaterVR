package com.stormvr.app.applauncher;

import com.stormvr.app.util.KtDefaults;

import android.app.Activity;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import com.stormvr.app.vrroom.RadialController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: RootAppSession.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 52\u00020\u0001:\u00015B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u001d\u001a\u00020\rJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\tH\u0002J\"\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00102\b\b\u0002\u0010$\u001a\u00020\u0010H\u0002J\u0006\u0010%\u001a\u00020\rJ\r\u0010&\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u0012J\b\u0010*\u001a\u00020\rH\u0002J\b\u0010+\u001a\u00020\rH\u0002J\u0010\u0010,\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\tJ\u0006\u0010-\u001a\u00020\rJ\b\u0010.\u001a\u00020\rH\u0002J\u000e\u0010/\u001a\u00020\r2\u0006\u0010\u001f\u001a\u000200J\u001e\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/stormvr/app/applauncher/RootAppSession;", "", "activity", "Landroid/app/Activity;", "app", "Lcom/stormvr/app/applauncher/AppEntry;", "client", "Lcom/stormvr/app/applauncher/RootHelperClient;", "initialSurface", "Landroid/view/Surface;", "onDone", "Lkotlin/Function1;", "Lcom/stormvr/app/applauncher/LaunchReport;", "", "(Landroid/app/Activity;Lcom/stormvr/app/applauncher/AppEntry;Lcom/stormvr/app/applauncher/RootHelperClient;Landroid/view/Surface;Lkotlin/jvm/functions/Function1;)V", "closed", "", "displayId", "", "main", "Landroid/os/Handler;", "report", "<set-?>", "running", "getRunning", "()Z", "surface", "vd", "Landroid/hardware/display/VirtualDisplay;", "close", "createDisplay", "s", "done", "v", "Lcom/stormvr/app/applauncher/Verdict;", "keep", "stop", "hideSystemKeyboard", "imeShown", "()Ljava/lang/Boolean;", "key", "code", "releaseDisplay", "runSteps", "setSurface", "start", "stopAndRelease", "text", "", "touch", "action", "x", "y", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RootAppSession {
    private static final long SETTLE_MS = 2500;
    private static final String TAG = "StormVR/AppLauncher";
    private final Activity activity;
    private final AppEntry app;
    private final RootHelperClient client;
    private volatile boolean closed;
    private volatile int displayId;
    private final Handler main;
    private final Function1<LaunchReport, Unit> onDone;
    private final LaunchReport report;
    private volatile boolean running;
    private volatile Surface surface;
    private volatile VirtualDisplay vd;

    /* JADX WARN: Multi-variable type inference failed */
    public RootAppSession(Activity activity, AppEntry app, RootHelperClient client, Surface initialSurface, Function1<? super LaunchReport, Unit> onDone) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        this.activity = activity;
        this.app = app;
        this.client = client;
        this.onDone = (Function1) onDone;
        this.main = new Handler(Looper.getMainLooper());
        this.report = new LaunchReport();
        this.surface = initialSurface;
        this.displayId = -1;
    }

    public final boolean getRunning() {
        return this.running;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(RootAppSession this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.runSteps();
    }

    public final void start() {
        Thread $this$start_u24lambda_u241 = new Thread(new Runnable() { // from class: com.stormvr.app.applauncher.RootAppSession$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                RootAppSession.start$lambda$0(RootAppSession.this);
            }
        }, "AppLauncher-root-session");
        $this$start_u24lambda_u241.setDaemon(true);
        $this$start_u24lambda_u241.start();
    }

    private final void runSteps() {
        String strRemovePrefix;
        Integer intOrNull;
        LaunchReport r = this.report;
        r.add("Modo: ROOT (helper via su + app_process)");
        r.add("Aplicativo: " + this.app.getLabel() + " (" + this.app.getPackageName() + ")");
        r.add("Aparelho: " + Build.MANUFACTURER + " " + Build.MODEL + ", Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")");
        String err = this.client.ensureStarted();
        if (err != null) {
            r.add("Helper root: FALHOU — " + err);
            done$default(this, Verdict.ROOT_UNAVAILABLE, false, false, 4, null);
            return;
        }
        r.add("Helper root: " + this.client.getInfo());
        if (this.closed) {
            return;
        }
        Surface s = this.surface;
        if (s == null || !s.isValid()) {
            r.add("Superfície da aba Ao vivo indisponível");
            done$default(this, Verdict.DISPLAY_FAILED, false, false, 4, null);
            return;
        }
        VirtualDisplay d = createDisplay(s);
        if (d == null) {
            done$default(this, Verdict.DISPLAY_FAILED, false, false, 4, null);
            return;
        }
        this.vd = d;
        this.displayId = d.getDisplay().getDisplayId();
        if (this.closed) {
            releaseDisplay();
            return;
        }
        String imeRes = this.client.request("IMEPOLICY " + this.displayId + " 2", "IMEPOLICY", 3000L);
        if (imeRes == null || (strRemovePrefix = StringsKt.removePrefix(imeRes, (CharSequence) "IMEPOLICY ")) == null) {
            strRemovePrefix = "sem resposta do helper";
        }
        r.add("Teclado do sistema neste display: " + strRemovePrefix + " (escondido = o teclado virtual da Sala VR escreve no app)");
        String comp = this.app.getComponent().flattenToString();
        Intrinsics.checkNotNullExpressionValue(comp, "flattenToString(...)");
        String launch = this.client.request("LAUNCH " + this.displayId + " " + comp, "LAUNCHED", 20000L);
        if (launch == null) {
            r.add("am start: sem resposta do helper");
            done$default(this, Verdict.ROOT_LAUNCH_FAILED, false, false, 4, null);
            return;
        }
        r.add("am start --display " + this.displayId + " -n " + comp + ": " + StringsKt.take(KtDefaults.replace(StringsKt.removePrefix(launch, (CharSequence) "LAUNCHED "), Typography.paragraph, ' ', false, 4, (Object) null), 300));
        String str = (String) CollectionsKt.getOrNull(KtDefaults.split((CharSequence) launch, new char[]{' '}, false, 0, 6, (Object) null), 1);
        int code = (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? -1 : intOrNull.intValue();
        String low = launch.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(low, "toLowerCase(...)");
        if (KtDefaults.startsWith(launch, "ERR", false, 2, (Object) null) || code != 0 || KtDefaults.contains((CharSequence) low, (CharSequence) "error", false, 2, (Object) null) || KtDefaults.contains((CharSequence) low, (CharSequence) "exception", false, 2, (Object) null) || KtDefaults.contains((CharSequence) low, (CharSequence) "not started", false, 2, (Object) null)) {
            done$default(this, Verdict.ROOT_LAUNCH_FAILED, false, false, 4, null);
            return;
        }
        try {
            Thread.sleep(2500L);
        } catch (InterruptedException e) {
        }
        if (this.closed) {
            stopAndRelease();
            return;
        }
        String where = this.client.request("WHERE " + this.app.getPackageName(), "WHERE", 20000L);
        if (where == null) {
            r.add("dumpsys: sem resposta do helper");
            this.running = true;
            done$default(this, Verdict.ROOT_UNVERIFIED, true, false, 4, null);
            return;
        }
        String body = StringsKt.removePrefix(where, (CharSequence) "WHERE ");
        String ids = StringsKt.trim((CharSequence) KtDefaults.substringBefore(body, " :: ", (String) null, 2, (Object) null)).toString();
        String evidence = KtDefaults.replace(StringsKt.substringAfter(body, " :: ", ""), Typography.paragraph, ' ', false, 4, (Object) null);
        r.add("dumpsys: Activity do app vista no(s) display(s): " + ids + "  (display virtual do WaterVR = " + this.displayId + ")");
        for (String e2 : KtDefaults.split((CharSequence) evidence, new String[]{" ¦ "}, false, 0, 6, (Object) null)) {
            if (!StringsKt.isBlank(e2)) {
                r.add("   evidência: " + StringsKt.trim((CharSequence) e2).toString());
                where = where;
            }
        }
        Iterable $this$mapNotNull$iv = KtDefaults.split((CharSequence) ids, new char[]{','}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it).toString());
            if (intOrNull2 != null) {
                destination$iv$iv.add(intOrNull2);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        List seen = (List) destination$iv$iv;
        if (seen.contains(Integer.valueOf(this.displayId))) {
            this.running = true;
            done$default(this, Verdict.ROOT_RUNNING, true, false, 4, null);
        } else if (!seen.isEmpty()) {
            done(Verdict.ROOT_WRONG_DISPLAY, false, true);
        } else {
            this.running = true;
            done$default(this, Verdict.ROOT_UNVERIFIED, true, false, 4, null);
        }
    }

    private final VirtualDisplay createDisplay(Surface s) {
        Object systemService = this.activity.getSystemService("display");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        DisplayManager dm = (DisplayManager) systemService;
        int[] attempts = {9, 8};
        for (int flags : attempts) {
            String names = (flags & 1) != 0 ? "PUBLIC|OWN_CONTENT_ONLY" : "OWN_CONTENT_ONLY";
            try {
                VirtualDisplay d = dm.createVirtualDisplay("stormvr-root-app", ExternalAppSession.W, ExternalAppSession.H, ExternalAppSession.DPI, s, flags);
                if (d == null) {
                    this.report.add("Display virtual (" + names + "): o sistema devolveu null");
                } else {
                    this.report.add("Display virtual criado: SIM (id=" + d.getDisplay().getDisplayId() + ", 1280x720 @240dpi, flags=" + names + ")");
                    return d;
                }
            } catch (Throwable e) {
                this.report.add("Display virtual (" + names + "): ERRO " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
        return null;
    }

    static /* synthetic */ void done$default(RootAppSession rootAppSession, Verdict verdict, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        rootAppSession.done(verdict, z, z2);
    }

    private final void done(Verdict v, boolean keep, boolean stop) {
        String interaction;
        this.report.setVerdict(v);
        if (v == Verdict.ROOT_RUNNING || v == Verdict.ROOT_UNVERIFIED) {
            interaction = "toque (arrastar/rolar) e tecla Voltar pelo helper root; texto ainda não ligado";
        } else {
            interaction = "não avaliável";
        }
        this.report.add("Interação: " + interaction);
        this.report.add("Conclusão: " + v.getShort());
        Log.i(TAG, "relatório (root):\n" + this.report.text());
        if (this.closed) {
            this.running = false;
            if (keep || stop) {
                stopAndRelease();
                return;
            } else {
                releaseDisplay();
                return;
            }
        }
        if (!keep) {
            if (stop) {
                stopAndRelease();
            } else {
                releaseDisplay();
            }
        }
        this.main.post(new Runnable() { // from class: com.stormvr.app.applauncher.RootAppSession$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                RootAppSession.done$lambda$3(RootAppSession.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void done$lambda$3(RootAppSession this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onDone.invoke(this$0.report);
    }

    public final void setSurface(Surface s) {
        this.surface = s;
        try {
            VirtualDisplay virtualDisplay = this.vd;
            if (virtualDisplay == null) {
                return;
            }
            virtualDisplay.setSurface(s);
        } catch (Throwable th) {
        }
    }

    public final void touch(int action, int x, int y) {
        if (!this.running || this.displayId < 0) {
            return;
        }
        this.client.send("T " + this.displayId + " " + action + " " + x + " " + y, action == 2);
    }

    public final void key(int code) {
        if (!this.running || this.displayId < 0) {
            return;
        }
        RootHelperClient.send$default(this.client, "K " + this.displayId + " " + code, false, 2, null);
    }

    public final void text(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (!this.running || this.displayId < 0) {
            return;
        }
        if (s.length() == 0) {
            return;
        }
        RootHelperClient rootHelperClient = this.client;
        int i = this.displayId;
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        RootHelperClient.send$default(rootHelperClient, "X " + i + " " + Base64.encodeToString(bytes, 2), false, 2, null);
    }

    public final Boolean imeShown() {
        String r;
        if (this.running && (r = this.client.request("IME?", "IME", RadialController.LOST_CLOSE_MS)) != null) {
            return Boolean.valueOf(KtDefaults.endsWith(StringsKt.trim((CharSequence) r).toString(), "1", false, 2, (Object) null));
        }
        return null;
    }

    public final void hideSystemKeyboard() {
        key(4);
    }

    private final void releaseDisplay() {
        try {
            VirtualDisplay virtualDisplay = this.vd;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Throwable th) {
        }
        this.vd = null;
    }

    private final void stopAndRelease() {
        RootHelperClient.send$default(this.client, "STOP " + this.app.getPackageName(), false, 2, null);
        this.client.awaitReply("STOPPED", 6000L);
        releaseDisplay();
    }

    public final void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        boolean wasRunning = this.running;
        this.running = false;
        if (wasRunning) {
            RootHelperClient.send$default(this.client, "STOP " + this.app.getPackageName(), false, 2, null);
            Thread $this$close_u24lambda_u245 = new Thread(new Runnable() { // from class: com.stormvr.app.applauncher.RootAppSession$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RootAppSession.close$lambda$4(RootAppSession.this);
                }
            }, "AppLauncher-root-close");
            $this$close_u24lambda_u245.setDaemon(true);
            $this$close_u24lambda_u245.start();
            return;
        }
        releaseDisplay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$4(RootAppSession this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.client.awaitReply("STOPPED", 6000L);
        this$0.releaseDisplay();
    }
}
