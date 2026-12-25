package com.stormvr.app;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import com.stormvr.app.net.Discovery;
import com.stormvr.app.shizuku.ShizukuManager;
import com.stormvr.app.vrroom.SongLibrary;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StormApp.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/stormvr/app/StormApp;", "Landroid/app/Application;", "()V", "started", "", "immersive", "", "a", "Landroid/app/Activity;", "onCreate", "prepare", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StormApp extends Application {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile Context instance;
    private int started;

    /* JADX INFO: compiled from: StormApp.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/stormvr/app/StormApp$Companion;", "", "()V", "instance", "Landroid/content/Context;", "getInstance", "()Landroid/content/Context;", "setInstance", "(Landroid/content/Context;)V", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Context getInstance() {
            return StormApp.instance;
        }

        public final void setInstance(Context context) {
            StormApp.instance = context;
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        instance = getApplicationContext();
        Discovery.INSTANCE.init(this);
        CrashLog.INSTANCE.install(this);
        SPenBridge.INSTANCE.init(this);
        GamepadMap.INSTANCE.init(this);
        ShizukuManager.INSTANCE.init(this);
        try {
            SongLibrary.INSTANCE.root(this);
        } catch (Throwable th) {
        }
        registerActivityLifecycleCallbacks(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.stormvr.app.StormApp$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: StormApp.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"com/stormvr/app/StormApp$onCreate$1", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onActivityCreated", "", "a", "Landroid/app/Activity;", "b", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "onActivityStarted", "onActivityStopped", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        AnonymousClass1() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity a, Bundle b) {
            Intrinsics.checkNotNullParameter(a, "a");
            StormApp.this.prepare(a);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity a) {
            Intrinsics.checkNotNullParameter(a, "a");
            StormApp.this.prepare(a);
            StormApp stormApp = StormApp.this;
            stormApp.started++;
            if (stormApp.started == 1) {
                SPenBridge.INSTANCE.onForeground(true);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(final Activity a) {
            Intrinsics.checkNotNullParameter(a, "a");
            SPenBridge.INSTANCE.setActivity(a);
            StormApp.this.immersive(a);
            View decorView = a.getWindow().getDecorView();
            final StormApp stormApp = StormApp.this;
            decorView.post(new Runnable() { // from class: com.stormvr.app.StormApp$onCreate$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StormApp.AnonymousClass1.onActivityResumed$lambda$0(stormApp, a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onActivityResumed$lambda$0(StormApp this$0, Activity a) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(a, "$a");
            this$0.immersive(a);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity a) {
            Intrinsics.checkNotNullParameter(a, "a");
            if (SPenBridge.INSTANCE.getActivity() == a) {
                SPenBridge.INSTANCE.setActivity(null);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity a) {
            Intrinsics.checkNotNullParameter(a, "a");
            if (StormApp.this.started > 0) {
                StormApp stormApp = StormApp.this;
                stormApp.started--;
                if (stormApp.started == 0) {
                    SPenBridge.INSTANCE.onForeground(false);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity a, Bundle b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity a) {
            Intrinsics.checkNotNullParameter(a, "a");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepare(final Activity a) {
        try {
            Window w = a.getWindow();
            w.addFlags(1536);
            w.clearFlags(2048);
            w.setStatusBarColor(0);
            w.setNavigationBarColor(0);
            if (Build.VERSION.SDK_INT >= 29) {
                w.setNavigationBarContrastEnforced(false);
                w.setStatusBarContrastEnforced(false);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams lp = w.getAttributes();
                lp.layoutInDisplayCutoutMode = Build.VERSION.SDK_INT >= 30 ? 3 : 1;
                w.setAttributes(lp);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                w.setDecorFitsSystemWindows(false);
            }
            w.getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.stormvr.app.StormApp$$ExternalSyntheticLambda0
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public final void onSystemUiVisibilityChange(int i) {
                    StormApp.prepare$lambda$0(StormApp.this, a, i);
                }
            });
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepare$lambda$0(StormApp this$0, Activity a, int vis) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(a, "$a");
        if ((vis & 4) == 0) {
            this$0.immersive(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void immersive(Activity a) {
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                a.getWindow().setDecorFitsSystemWindows(false);
                WindowInsetsController it = a.getWindow().getInsetsController();
                if (it != null) {
                    it.hide(WindowInsets.Type.systemBars());
                    it.setSystemBarsBehavior(2);
                }
            }
            a.getWindow().getDecorView().setSystemUiVisibility(5894);
        } catch (Throwable th) {
        }
    }
}
