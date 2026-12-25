package com.stormvr.app.shizuku;

import com.stormvr.app.util.KtDefaults;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.stormvr.app.vrroom.RadialController;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rikka.shizuku.Shizuku;

/* JADX INFO: compiled from: ShizukuManager.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u001a\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001;B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0015J,\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001e0$J\u0018\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\u0004J\u0006\u0010'\u001a\u00020\fJ\u000e\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\nJ\u0006\u0010*\u001a\u00020\fJ\u0006\u0010+\u001a\u00020\fJ\u0006\u0010,\u001a\u00020\fJ\u0006\u0010-\u001a\u00020\bJ\b\u0010.\u001a\u00020\u001eH\u0002J\b\u0010/\u001a\u00020\u001eH\u0002J\u0010\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\fH\u0002J\u000e\u00102\u001a\u00020\f2\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020\f2\u0006\u00103\u001a\u000204J\u0012\u00106\u001a\u0004\u0018\u0001072\b\b\u0002\u0010\"\u001a\u00020\u0004J\u0006\u00108\u001a\u00020\u000eJ\u000e\u00109\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0015J\u0006\u0010:\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/stormvr/app/shizuku/ShizukuManager;", "", "()V", "POLL_MS", "", "REQ_CODE", "", "SHIZUKU_PACKAGE", "", "app", "Landroid/app/Application;", "deniedNow", "", "<set-?>", "Lcom/stormvr/app/shizuku/ShizukuInfo;", "info", "getInfo", "()Lcom/stormvr/app/shizuku/ShizukuInfo;", "inited", "listeners", "Ljava/util/LinkedHashSet;", "Lcom/stormvr/app/shizuku/ShizukuManager$Listener;", "Lkotlin/collections/LinkedHashSet;", "main", "Landroid/os/Handler;", "poll", "com/stormvr/app/shizuku/ShizukuManager$poll$1", "Lcom/stormvr/app/shizuku/ShizukuManager$poll$1;", "shellWanted", "addListener", "", "l", "exec", "command", "timeoutMs", "onResult", "Lkotlin/Function1;", "Lcom/stormvr/app/shizuku/ShellResult;", "execBlocking", "hasPermission", "init", "application", "isInstalled", "isReady", "isServiceRunning", "notReadyMessage", "onBinderDead", "onBinderReceived", "onPermissionResult", "granted", "openDeveloperOptions", "ctx", "Landroid/content/Context;", "openShizuku", "privilegedService", "Lcom/stormvr/app/shizuku/IShellService;", "refresh", "removeListener", "requestPermission", "Listener", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShizukuManager {
    private static final long POLL_MS = 2500;
    private static final int REQ_CODE = 4242;
    public static final String SHIZUKU_PACKAGE = "moe.shizuku.privileged.api";
    private static Application app;
    private static boolean deniedNow;
    private static boolean inited;
    private static boolean shellWanted;
    public static final ShizukuManager INSTANCE = new ShizukuManager();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final LinkedHashSet<Listener> listeners = new LinkedHashSet<>();
    private static volatile ShizukuInfo info = new ShizukuInfo(ShizukuState.NOT_INSTALLED, false, false, false, 0, 0, false, false, false, 0, 1008, null);
    private static final Runnable poll = new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuManager$poll$1
        @Override // java.lang.Runnable
        public void run() {
            ShizukuManager.INSTANCE.refresh();
            if (!ShizukuManager.listeners.isEmpty()) {
                ShizukuManager.main.postDelayed(this, RadialController.HOLD_MS);
            }
        }
    };

    /* JADX INFO: compiled from: ShizukuManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/stormvr/app/shizuku/ShizukuManager$Listener;", "", "onShizukuChanged", "", "info", "Lcom/stormvr/app/shizuku/ShizukuInfo;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Listener {
        void onShizukuChanged(ShizukuInfo info);
    }

    /* JADX INFO: compiled from: ShizukuManager.kt */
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

    private ShizukuManager() {
    }

    public final ShizukuInfo getInfo() {
        return info;
    }

    public final void init(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (inited) {
            return;
        }
        inited = true;
        app = application;
        ShizukuShell.INSTANCE.init(application, new Function0<Unit>() { // from class: com.stormvr.app.shizuku.ShizukuManager.init.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ShizukuManager.INSTANCE.refresh();
            }
        });
        try {
            Shizuku.addBinderReceivedListenerSticky(new Shizuku.OnBinderReceivedListener() { // from class: com.stormvr.app.shizuku.ShizukuManager$$ExternalSyntheticLambda4
                @Override // rikka.shizuku.Shizuku.OnBinderReceivedListener
                public final void onBinderReceived() {
                    ShizukuManager.init$lambda$0();
                }
            });
            Shizuku.addBinderDeadListener(new Shizuku.OnBinderDeadListener() { // from class: com.stormvr.app.shizuku.ShizukuManager$$ExternalSyntheticLambda5
                @Override // rikka.shizuku.Shizuku.OnBinderDeadListener
                public final void onBinderDead() {
                    ShizukuManager.init$lambda$1();
                }
            });
            Shizuku.addRequestPermissionResultListener(new Shizuku.OnRequestPermissionResultListener() { // from class: com.stormvr.app.shizuku.ShizukuManager$$ExternalSyntheticLambda6
                @Override // rikka.shizuku.Shizuku.OnRequestPermissionResultListener
                public final void onRequestPermissionResult(int i, int i2) {
                    ShizukuManager.init$lambda$3(i, i2);
                }
            });
        } catch (Throwable th) {
        }
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0() {
        INSTANCE.onBinderReceived();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1() {
        INSTANCE.onBinderDead();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$3(int requestCode, final int grantResult) {
        if (requestCode == 4242) {
            main.post(new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ShizukuManager.init$lambda$3$lambda$2(grantResult);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$3$lambda$2(int $grantResult) {
        INSTANCE.onPermissionResult($grantResult == 0);
    }

    public final void addListener(Listener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        listeners.add(l);
        if (listeners.size() == 1) {
            main.postDelayed(poll, 2500L);
        }
        l.onShizukuChanged(info);
    }

    public final void removeListener(Listener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        listeners.remove(l);
        if (listeners.isEmpty()) {
            main.removeCallbacks(poll);
        }
    }

    public final boolean isInstalled() {
        try {
            Application application = null;
            if (Build.VERSION.SDK_INT >= 33) {
                Application application2 = app;
                if (application2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("app");
                } else {
                    application = application2;
                }
                application.getPackageManager().getPackageInfo("moe.shizuku.privileged.api", PackageManager.PackageInfoFlags.of(0L));
            } else {
                Application application3 = app;
                if (application3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("app");
                } else {
                    application = application3;
                }
                application.getPackageManager().getPackageInfo("moe.shizuku.privileged.api", 0);
            }
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public final boolean isServiceRunning() {
        try {
            return Shizuku.pingBinder();
        } catch (Throwable th) {
            return false;
        }
    }

    public final boolean hasPermission() {
        try {
            return Shizuku.pingBinder() && !Shizuku.isPreV11() && Shizuku.checkSelfPermission() == 0;
        } catch (Throwable th) {
            return false;
        }
    }

    public final boolean isReady() {
        return hasPermission();
    }

    public final ShizukuInfo refresh() {
        boolean running;
        boolean preV11;
        boolean authorized;
        boolean perm;
        int ver;
        int uid;
        ShizukuState shizukuState;
        if (!inited) {
            return info;
        }
        boolean installed = isInstalled();
        boolean preV12 = false;
        int ver2 = -1;
        int uid2 = -1;
        try {
            boolean running2 = Shizuku.pingBinder();
            if (!running2) {
                running = running2;
                preV11 = false;
                authorized = false;
                perm = false;
                ver = -1;
                uid = -1;
            } else {
                preV12 = Shizuku.isPreV11();
                try {
                    ver2 = Shizuku.getVersion();
                } catch (Throwable th) {
                }
                try {
                    uid2 = Shizuku.getUid();
                } catch (Throwable th) {
                }
                if (preV12) {
                    running = running2;
                    preV11 = preV12;
                    authorized = false;
                    perm = false;
                    ver = ver2;
                    uid = uid2;
                } else {
                    boolean authorized2 = Shizuku.checkSelfPermission() == 0;
                    boolean perm2 = authorized2 ? false : Shizuku.shouldShowRequestPermissionRationale();
                    running = running2;
                    preV11 = preV12;
                    authorized = authorized2;
                    perm = perm2;
                    ver = ver2;
                    uid = uid2;
                }
            }
        } catch (Throwable th2) {
            running = false;
            preV11 = preV12;
            authorized = false;
            perm = false;
            ver = ver2;
            uid = uid2;
        }
        if (authorized) {
            deniedNow = false;
        }
        if (running && preV11) {
            shizukuState = ShizukuState.OUTDATED;
        } else if (running && authorized) {
            shizukuState = ShizukuState.CONNECTED;
        } else if (running) {
            shizukuState = ShizukuState.WAITING_PERMISSION;
        } else {
            shizukuState = installed ? ShizukuState.NOT_RUNNING : ShizukuState.NOT_INSTALLED;
        }
        ShizukuState state = shizukuState;
        if (state != ShizukuState.CONNECTED && ShizukuShell.INSTANCE.isReady()) {
            ShizukuShell.INSTANCE.unbind();
        }
        if (state == ShizukuState.CONNECTED && shellWanted && !ShizukuShell.INSTANCE.isReady()) {
            ShizukuShell.INSTANCE.bind();
        }
        ShizukuInfo n = new ShizukuInfo(state, installed, running, authorized, ver, uid, deniedNow && !authorized, perm && !authorized, ShizukuShell.INSTANCE.isReady(), Build.VERSION.SDK_INT);
        if (!Intrinsics.areEqual(n, info)) {
            info = n;
            for (Listener l : CollectionsKt.toList(listeners)) {
                l.onShizukuChanged(n);
            }
        }
        return info;
    }

    private final void onBinderReceived() {
        main.post(new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuManager.onBinderReceived$lambda$4();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBinderReceived$lambda$4() {
        INSTANCE.refresh();
    }

    private final void onBinderDead() {
        ShizukuShell.INSTANCE.forget();
        main.post(new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuManager.onBinderDead$lambda$5();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBinderDead$lambda$5() {
        INSTANCE.refresh();
    }

    private final void onPermissionResult(boolean granted) {
        deniedNow = !granted;
        refresh();
    }

    public final boolean requestPermission() {
        ShizukuInfo i = refresh();
        if (i.getState() != ShizukuState.WAITING_PERMISSION || i.getDeniedPermanently()) {
            return false;
        }
        try {
            deniedNow = false;
            Shizuku.requestPermission(4242);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public final boolean openShizuku(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intent launch = ctx.getPackageManager().getLaunchIntentForPackage("moe.shizuku.privileged.api");
        Intent intent = launch == null ? new Intent("android.intent.action.VIEW", Uri.parse("https://shizuku.rikka.app/download/")) : launch;
        try {
            ctx.startActivity(intent.addFlags(268435456));
            return launch != null;
        } catch (Throwable th) {
            return false;
        }
    }

    public final boolean openDeveloperOptions(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            ctx.startActivity(new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS").addFlags(268435456));
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public static /* synthetic */ void exec$default(ShizukuManager shizukuManager, String str, long j, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 15000;
        }
        shizukuManager.exec(str, j, function1);
    }

    public final void exec(String command, long timeoutMs, Function1<? super ShellResult, Unit> onResult) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (hasPermission()) {
            shellWanted = true;
            ShizukuShell.INSTANCE.exec(new String[]{"sh", "-c", command}, timeoutMs, onResult);
        } else {
            refresh();
            onResult.invoke(new ShellResult(-1, "", "", notReadyMessage()));
        }
    }

    public static /* synthetic */ ShellResult execBlocking$default(ShizukuManager shizukuManager, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 15000;
        }
        return shizukuManager.execBlocking(str, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execBlocking$lambda$6() {
        INSTANCE.refresh();
    }

    public final ShellResult execBlocking(String command, long timeoutMs) {
        try {
            Intrinsics.checkNotNullParameter(command, "command");
            if (hasPermission()) {
                shellWanted = true;
                return ShizukuShell.INSTANCE.execBlocking(new String[]{"sh", "-c", command}, timeoutMs);
            }
            main.post(new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ShizukuManager.execBlocking$lambda$6();
                }
            });
            return new ShellResult(-1, "", "", notReadyMessage());
        } catch (InterruptedException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    public static /* synthetic */ IShellService privilegedService$default(ShizukuManager shizukuManager, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 8000;
        }
        return shizukuManager.privilegedService(j);
    }

    public final IShellService privilegedService(long timeoutMs) {
        try {
            if (!hasPermission()) {
                return null;
            }
            shellWanted = true;
            return ShizukuShell.INSTANCE.connect(timeoutMs);
        } catch (InterruptedException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    public final String notReadyMessage() {
        switch (WhenMappings.$EnumSwitchMapping$0[info.getState().ordinal()]) {
            case 1:
                return "Shizuku não está instalado.";
            case 2:
                return "Shizuku não está ativado.";
            case 3:
                return "Shizuku desatualizado: atualize o app Shizuku.";
            case 4:
                return "O WaterVR ainda não foi autorizado no Shizuku.";
            case 5:
                return "Shizuku conectado.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
