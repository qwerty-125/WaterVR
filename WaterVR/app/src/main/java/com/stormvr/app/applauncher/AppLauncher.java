package com.stormvr.app.applauncher;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.Surface;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppLauncher.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001VB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\fJ\u000e\u00104\u001a\u0002022\u0006\u00105\u001a\u00020\u000fJ\u0006\u00106\u001a\u000202J\b\u00107\u001a\u000202H\u0002J\u000e\u00108\u001a\u0002022\u0006\u00109\u001a\u00020\u0013J\u0006\u0010:\u001a\u000202J\u0006\u0010;\u001a\u000202J \u0010<\u001a\u0002022\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0006H\u0002J\u000e\u0010@\u001a\u0002022\u0006\u0010>\u001a\u00020\u0011J\u000e\u0010A\u001a\u0002022\u0006\u0010>\u001a\u00020\u0011J\u0006\u0010B\u001a\u000202J\u000e\u0010C\u001a\u0002022\u0006\u00103\u001a\u00020\fJ\b\u0010D\u001a\u000202H\u0002J\u000e\u0010E\u001a\u0002022\u0006\u0010F\u001a\u00020\u0013J\u000e\u0010G\u001a\u0002022\u0006\u00105\u001a\u00020)J\u001e\u0010H\u001a\u0002022\u0006\u0010I\u001a\u00020\u00132\u0006\u0010J\u001a\u00020\u00132\u0006\u0010K\u001a\u00020\u0013J\u0010\u0010L\u001a\u0002022\u0006\u00105\u001a\u00020)H\u0002J\u000e\u0010M\u001a\u0002022\u0006\u0010N\u001a\u00020\u0019J\u0010\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RH\u0002J\r\u0010S\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010TJ\b\u0010U\u001a\u000202H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020)@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006W"}, d2 = {"Lcom/stormvr/app/applauncher/AppLauncher;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "<set-?>", "Lcom/stormvr/app/applauncher/LaunchReport;", "lastReport", "getLastReport", "()Lcom/stormvr/app/applauncher/LaunchReport;", "listeners", "Ljava/util/ArrayList;", "Lcom/stormvr/app/applauncher/AppLauncher$Listener;", "Lkotlin/collections/ArrayList;", "liveSurface", "Landroid/view/Surface;", "pendingRoot", "Lcom/stormvr/app/applauncher/AppEntry;", "pendingRootWindow", "", "Landroid/graphics/Bitmap;", "preview", "getPreview", "()Landroid/graphics/Bitmap;", "released", "", "repository", "Lcom/stormvr/app/applauncher/AppRepository;", "getRepository", "()Lcom/stormvr/app/applauncher/AppRepository;", "rootActive", "getRootActive", "()Z", "rootClient", "Lcom/stormvr/app/applauncher/RootHelperClient;", "rootSession", "Lcom/stormvr/app/applauncher/RootAppSession;", "session", "Lcom/stormvr/app/applauncher/ExternalAppSession;", "sessionBusy", "sessionWindowId", "", "status", "getStatus", "()Ljava/lang/String;", "windows", "Lcom/stormvr/app/applauncher/AppWindowManager;", "getWindows", "()Lcom/stormvr/app/applauncher/AppWindowManager;", "addListener", "", "l", "attachLive", "s", "closeActive", "closeSession", "closeWindow", "id", "detachLive", "hideSystemKeyboard", "onRootFinished", "wid", "app", "report", "open", "openRoot", "release", "removeListener", "reportChanged", "sendKey", "code", "sendText", "sendTouch", "action", "x", "y", "setStatus", "setWatching", "on", "stateFor", "Lcom/stormvr/app/applauncher/AppRunState;", "v", "Lcom/stormvr/app/applauncher/Verdict;", "systemKeyboardShown", "()Ljava/lang/Boolean;", "tryStartRoot", "Listener", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppLauncher {
    private final Activity activity;
    private LaunchReport lastReport;
    private final ArrayList<Listener> listeners;
    private Surface liveSurface;
    private AppEntry pendingRoot;
    private int pendingRootWindow;
    private Bitmap preview;
    private boolean released;
    private final AppRepository repository;
    private RootHelperClient rootClient;
    private RootAppSession rootSession;
    private ExternalAppSession session;
    private boolean sessionBusy;
    private int sessionWindowId;
    private String status;
    private final AppWindowManager windows;

    /* JADX INFO: compiled from: AppLauncher.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verdict.values().length];
            try {
                iArr[Verdict.RENDERING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Verdict.ROOT_RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Verdict.STARTED_NO_FRAMES.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Verdict.STARTED_BLANK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Verdict.ROOT_UNVERIFIED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Verdict.UNSUPPORTED_DEVICE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[Verdict.BLOCKED_BY_SYSTEM.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[Verdict.DENIED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[Verdict.FELL_BACK_TO_MAIN_DISPLAY.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[Verdict.ROOT_LAUNCH_FAILED.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[Verdict.ROOT_WRONG_DISPLAY.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[Verdict.DISPLAY_FAILED.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[Verdict.ERROR.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr[Verdict.ROOT_UNAVAILABLE.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AppLauncher(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.repository = new AppRepository(this.activity);
        this.windows = new AppWindowManager(0, 1, null);
        this.status = "";
        this.listeners = new ArrayList<>();
        this.sessionWindowId = -1;
        this.pendingRootWindow = -1;
        this.repository.setOnChanged(new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncher.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                for (Listener l : new ArrayList<>(AppLauncher.this.listeners)) {
                    l.onAppsChanged();
                }
            }
        });
        this.windows.setOnChanged(new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncher.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                for (Listener l : new ArrayList<>(AppLauncher.this.listeners)) {
                    l.onWindowsChanged();
                }
            }
        });
    }

    /* JADX INFO: compiled from: AppLauncher.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"Lcom/stormvr/app/applauncher/AppLauncher$Listener;", "", "onAppsChanged", "", "onReportChanged", "onWindowsChanged", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Listener {
        void onAppsChanged();

        void onReportChanged();

        void onWindowsChanged();

        /* JADX INFO: compiled from: AppLauncher.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onAppsChanged(Listener $this) {
            }

            public static void onWindowsChanged(Listener $this) {
            }

            public static void onReportChanged(Listener $this) {
            }
        }
    }

    public final AppRepository getRepository() {
        return this.repository;
    }

    public final AppWindowManager getWindows() {
        return this.windows;
    }

    public final LaunchReport getLastReport() {
        return this.lastReport;
    }

    public final Bitmap getPreview() {
        return this.preview;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getRootActive() {
        RootAppSession rootAppSession = this.rootSession;
        return rootAppSession != null && rootAppSession.getRunning();
    }

    public final void addListener(Listener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        if (this.listeners.contains(l)) {
            return;
        }
        this.listeners.add(l);
    }

    public final void removeListener(Listener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.listeners.remove(l);
    }

    public final void setWatching(boolean on) {
        if (this.released) {
            return;
        }
        AppRepository appRepository = this.repository;
        if (on) {
            appRepository.startWatching();
            this.repository.refresh();
        } else {
            appRepository.stopWatching();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportChanged() {
        for (Listener l : new ArrayList<>(this.listeners)) {
            l.onReportChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatus(String s) {
        this.status = s;
        reportChanged();
    }

    public final void open(final AppEntry app) {
        Intrinsics.checkNotNullParameter(app, "app");
        if (this.released) {
            return;
        }
        if (this.sessionBusy) {
            setStatus("Aguarde: o teste anterior ainda está em andamento.");
            return;
        }
        final AppWindow w = this.windows.openFor(app.getPackageName(), app.getLabel());
        if (w == null) {
            setStatus("Limite de " + this.windows.getMaxWindows() + " janelas atingido. Feche uma janela primeiro.");
            return;
        }
        int previousWindowId = this.sessionWindowId;
        closeSession();
        if (previousWindowId != -1 && previousWindowId != w.getId()) {
            this.windows.setState(previousWindowId, AppRunState.CLOSED, "encerrada (só há 1 sessão externa por vez)");
        }
        this.windows.setState(w.getId(), AppRunState.STARTING, "testando a execução externa…");
        setStatus("Testando a abertura de “" + app.getLabel() + "” em um display virtual…");
        ExternalAppSession s = new ExternalAppSession(this.activity, app, new ExternalAppSession.Callback() { // from class: com.stormvr.app.applauncher.AppLauncher$open$s$1
            @Override // com.stormvr.app.applauncher.ExternalAppSession.Callback
            public void onPreview(Bitmap frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                if (AppLauncher.this.released) {
                    return;
                }
                AppLauncher.this.preview = frame;
                AppLauncher.this.reportChanged();
            }

            @Override // com.stormvr.app.applauncher.ExternalAppSession.Callback
            public void onFinished(LaunchReport report) {
                StringBuilder sbAppend;
                String str;
                Intrinsics.checkNotNullParameter(report, "report");
                AppLauncher.this.sessionBusy = false;
                if (AppLauncher.this.released) {
                    return;
                }
                Verdict v = report.getVerdict();
                if (v == null) {
                    v = Verdict.ERROR;
                }
                AppLauncher.this.lastReport = report;
                AppLauncher.this.getWindows().setState(w.getId(), AppLauncher.this.stateFor(v), v.getShort());
                if (!v.getOk() && v != Verdict.STARTED_NO_FRAMES && v != Verdict.STARTED_BLANK && AppLauncher.this.sessionWindowId == w.getId()) {
                    ExternalAppSession externalAppSession = AppLauncher.this.session;
                    if (externalAppSession != null) {
                        externalAppSession.close();
                    }
                    AppLauncher.this.session = null;
                    AppLauncher.this.sessionWindowId = -1;
                }
                AppLauncher appLauncher = AppLauncher.this;
                if (v.getOk()) {
                    String label = app.getLabel();
                    sbAppend = new StringBuilder().append("“").append(label).append("”: ").append(v.getShort());
                    str = ".";
                } else {
                    String label2 = app.getLabel();
                    sbAppend = new StringBuilder().append("“").append(label2).append("”: ").append(v.getShort());
                    str = ". Veja a aba Relatório.";
                }
                appLauncher.setStatus(sbAppend.append(str).toString());
            }
        });
        this.session = s;
        this.sessionWindowId = w.getId();
        this.sessionBusy = true;
        this.preview = null;
        s.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppRunState stateFor(Verdict v) {
        switch (WhenMappings.$EnumSwitchMapping$0[v.ordinal()]) {
            case 1:
            case 2:
                return AppRunState.RUNNING;
            case 3:
            case 4:
            case 5:
                return AppRunState.UNVERIFIED;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return AppRunState.BLOCKED;
            case 12:
            case 13:
            case 14:
                return AppRunState.FAILED;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void closeWindow(int id) {
        if (id == this.sessionWindowId) {
            closeSession();
        }
        this.windows.close(id);
    }

    private final void closeSession() {
        ExternalAppSession s = this.session;
        RootAppSession rs = this.rootSession;
        this.session = null;
        this.rootSession = null;
        this.pendingRoot = null;
        this.sessionWindowId = -1;
        this.sessionBusy = false;
        if (s != null) {
            try {
                s.close();
            } catch (Throwable th) {
            }
        }
        if (rs != null) {
            try {
                rs.close();
            } catch (Throwable th2) {
            }
        }
        this.preview = null;
    }

    public final void closeActive() {
        int id = this.sessionWindowId;
        if (id != -1) {
            closeWindow(id);
        } else {
            closeSession();
        }
        reportChanged();
    }

    public final void openRoot(AppEntry app) {
        Intrinsics.checkNotNullParameter(app, "app");
        if (this.released) {
            return;
        }
        if (this.sessionBusy) {
            setStatus("Aguarde: o teste anterior ainda está em andamento.");
            return;
        }
        AppWindow w = this.windows.openFor(app.getPackageName(), app.getLabel());
        if (w == null) {
            setStatus("Limite de " + this.windows.getMaxWindows() + " janelas atingido. Feche uma janela primeiro.");
            return;
        }
        int previousWindowId = this.sessionWindowId;
        closeSession();
        if (previousWindowId != -1 && previousWindowId != w.getId()) {
            this.windows.setState(previousWindowId, AppRunState.CLOSED, "encerrada (só há 1 sessão externa por vez)");
        }
        this.pendingRoot = app;
        this.pendingRootWindow = w.getId();
        this.sessionWindowId = w.getId();
        this.windows.setState(w.getId(), AppRunState.STARTING, "aguardando a aba Ao vivo…");
        setStatus("Abra a aba “Ao vivo”: o app “" + app.getLabel() + "” começa assim que ela aparecer.");
        tryStartRoot();
    }

    private final void tryStartRoot() {
        Surface surf;
        RootHelperClient client;
        final AppEntry app = this.pendingRoot;
        if (app == null || (surf = this.liveSurface) == null || !surf.isValid()) {
            return;
        }
        this.pendingRoot = null;
        final int wid = this.pendingRootWindow;
        RootHelperClient rootHelperClient = this.rootClient;
        if (rootHelperClient == null) {
            String packageCodePath = this.activity.getPackageCodePath();
            Intrinsics.checkNotNullExpressionValue(packageCodePath, "getPackageCodePath(...)");
            RootHelperClient it = new RootHelperClient(packageCodePath);
            this.rootClient = it;
            client = it;
        } else {
            client = rootHelperClient;
        }
        RootAppSession rs = new RootAppSession(this.activity, app, client, surf, new Function1<LaunchReport, Unit>() { // from class: com.stormvr.app.applauncher.AppLauncher$tryStartRoot$rs$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LaunchReport launchReport) {
                invoke2(launchReport);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LaunchReport report) {
                Intrinsics.checkNotNullParameter(report, "report");
                AppLauncher.this.onRootFinished(wid, app, report);
            }
        });
        this.rootSession = rs;
        this.sessionBusy = true;
        this.preview = null;
        this.windows.setState(wid, AppRunState.STARTING, "iniciando com root…");
        setStatus("Iniciando “" + app.getLabel() + "” com root (a 1ª vez pode pedir permissão no gerenciador de root)…");
        rs.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRootFinished(int wid, AppEntry app, LaunchReport report) {
        StringBuilder sbAppend;
        String str;
        this.sessionBusy = false;
        if (this.released) {
            return;
        }
        Verdict v = report.getVerdict();
        if (v == null) {
            v = Verdict.ERROR;
        }
        this.lastReport = report;
        this.windows.setState(wid, stateFor(v), v.getShort());
        if (v != Verdict.ROOT_RUNNING && v != Verdict.ROOT_UNVERIFIED) {
            this.rootSession = null;
            if (this.sessionWindowId == wid) {
                this.sessionWindowId = -1;
            }
        }
        if (v.getOk()) {
            String label = app.getLabel();
            sbAppend = new StringBuilder().append("“").append(label).append("”: ").append(v.getShort());
            str = ".";
        } else {
            String label2 = app.getLabel();
            sbAppend = new StringBuilder().append("“").append(label2).append("”: ").append(v.getShort());
            str = ". Veja a aba Relatório.";
        }
        setStatus(sbAppend.append(str).toString());
    }

    public final void attachLive(Surface s) {
        Intrinsics.checkNotNullParameter(s, "s");
        this.liveSurface = s;
        RootAppSession rootAppSession = this.rootSession;
        if (rootAppSession != null) {
            rootAppSession.setSurface(s);
        }
        tryStartRoot();
    }

    public final void detachLive() {
        this.liveSurface = null;
        RootAppSession rootAppSession = this.rootSession;
        if (rootAppSession != null) {
            rootAppSession.setSurface(null);
        }
    }

    public final void sendTouch(int action, int x, int y) {
        RootAppSession rootAppSession = this.rootSession;
        if (rootAppSession != null) {
            rootAppSession.touch(action, x, y);
        }
    }

    public final void sendKey(int code) {
        RootAppSession rootAppSession = this.rootSession;
        if (rootAppSession != null) {
            rootAppSession.key(code);
        }
    }

    public final void sendText(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        RootAppSession rootAppSession = this.rootSession;
        if (rootAppSession != null) {
            rootAppSession.text(s);
        }
    }

    public final Boolean systemKeyboardShown() {
        RootAppSession rootAppSession = this.rootSession;
        if (rootAppSession != null) {
            return rootAppSession.imeShown();
        }
        return null;
    }

    public final void hideSystemKeyboard() {
        RootAppSession rootAppSession = this.rootSession;
        if (rootAppSession != null) {
            rootAppSession.hideSystemKeyboard();
        }
    }

    public final void release() {
        if (this.released) {
            return;
        }
        this.released = true;
        closeSession();
        try {
            RootHelperClient rootHelperClient = this.rootClient;
            if (rootHelperClient != null) {
                rootHelperClient.close();
            }
        } catch (Throwable th) {
        }
        this.rootClient = null;
        this.windows.setOnChanged(null);
        this.windows.closeAll();
        this.repository.release();
        this.listeners.clear();
    }
}
