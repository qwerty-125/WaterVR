package com.stormvr.app.applauncher;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.stormvr.app.vrroom.RadialController;
import java.text.Collator;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppRepository.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 >2\u00020\u0001:\u0001>B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\u0012\u0010-\u001a\u0004\u0018\u00010*2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\u000eJ\"\u00103\u001a\u00020\u001d2\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u00105\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\u000eH\u0002J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020/0\u0007H\u0002J\u0006\u00109\u001a\u00020\u001dJ\u0006\u0010:\u001a\u00020\u001dJ\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0006\u0010<\u001a\u00020\u001dJ\u0006\u0010=\u001a\u00020\u001dR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/stormvr/app/applauncher/AppRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "app", "<set-?>", "", "Lcom/stormvr/app/applauncher/AppEntry;", "apps", "getApps", "()Ljava/util/List;", "delayedRefresh", "Ljava/lang/Runnable;", "", "error", "getError", "()Ljava/lang/String;", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "", "loaded", "getLoaded", "()Z", "main", "Landroid/os/Handler;", "onChanged", "Lkotlin/Function0;", "", "getOnChanged", "()Lkotlin/jvm/functions/Function0;", "setOnChanged", "(Lkotlin/jvm/functions/Function0;)V", "pm", "Landroid/content/pm/PackageManager;", "receiver", "Landroid/content/BroadcastReceiver;", "released", "rescanQueued", "scanning", "drawableToBitmap", "Landroid/graphics/Bitmap;", "d", "Landroid/graphics/drawable/Drawable;", "iconOf", "ri", "Landroid/content/pm/ResolveInfo;", "launchIntent", "Landroid/content/Intent;", "pkg", "onScanDone", "result", "err", "placeholder", "label", "queryLaunchers", "refresh", "release", "scan", "startWatching", "stopWatching", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppRepository {
    private static final long DEBOUNCE_MS = 1500;
    public static final int ICON_PX = 96;
    private static final String TAG = "StormVR/AppLauncher";
    private final Context app;
    private volatile List<AppEntry> apps;
    private final Runnable delayedRefresh;
    private volatile String error;
    private final ExecutorService io;
    private volatile boolean loaded;
    private final Handler main;
    private Function0<Unit> onChanged;
    private final PackageManager pm;
    private BroadcastReceiver receiver;
    private volatile boolean released;
    private boolean rescanQueued;
    private boolean scanning;

    public AppRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.app = applicationContext;
        PackageManager packageManager = this.app.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        this.pm = packageManager;
        this.main = new Handler(Looper.getMainLooper());
        this.io = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.stormvr.app.applauncher.AppRepository$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AppRepository.io$lambda$1(runnable);
            }
        });
        this.delayedRefresh = new Runnable() { // from class: com.stormvr.app.applauncher.AppRepository$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AppRepository.delayedRefresh$lambda$2(AppRepository.this);
            }
        };
        this.apps = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread io$lambda$1(Runnable r) {
        Thread $this$io_u24lambda_u241_u24lambda_u240 = new Thread(r, "AppLauncher-scan");
        $this$io_u24lambda_u241_u24lambda_u240.setDaemon(true);
        return $this$io_u24lambda_u241_u24lambda_u240;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void delayedRefresh$lambda$2(AppRepository this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.refresh();
    }

    public final List<AppEntry> getApps() {
        return this.apps;
    }

    public final boolean getLoaded() {
        return this.loaded;
    }

    public final String getError() {
        return this.error;
    }

    public final Function0<Unit> getOnChanged() {
        return this.onChanged;
    }

    public final void setOnChanged(Function0<Unit> function0) {
        this.onChanged = function0;
    }

    public final void refresh() {
        if (this.released) {
            return;
        }
        if (this.scanning) {
            this.rescanQueued = true;
            return;
        }
        this.scanning = true;
        try {
            this.io.execute(new Runnable() { // from class: com.stormvr.app.applauncher.AppRepository$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AppRepository.refresh$lambda$4(AppRepository.this);
                }
            });
        } catch (Throwable th) {
            this.scanning = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.String] */
    public static final void refresh$lambda$4(final AppRepository this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final Ref.ObjectRef result = new Ref.ObjectRef();
        final Ref.ObjectRef err = new Ref.ObjectRef();
        try {
            result.element = this$0.scan();
        } catch (Throwable t) {
            Log.w(TAG, "varredura de apps falhou", t);
            String simpleName = t.getClass().getSimpleName();
            String message = t.getMessage();
            if (message == null) {
                message = "";
            }
            err.element = simpleName + ": " + message;
        }
        this$0.main.post(new Runnable() { // from class: com.stormvr.app.applauncher.AppRepository$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AppRepository.refresh$lambda$4$lambda$3(this$0, result, err);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void refresh$lambda$4$lambda$3(AppRepository this$0, Ref.ObjectRef result, Ref.ObjectRef err) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(err, "$err");
        this$0.onScanDone((List) result.element, (String) err.element);
    }

    private final void onScanDone(List<AppEntry> result, String err) {
        String str;
        this.scanning = false;
        if (this.released) {
            return;
        }
        if (result != null) {
            this.apps = result;
            this.loaded = true;
            str = null;
        } else {
            str = err == null ? "erro desconhecido" : err;
        }
        this.error = str;
        Function0<Unit> function0 = this.onChanged;
        if (function0 != null) {
            function0.invoke();
        }
        if (this.rescanQueued) {
            this.rescanQueued = false;
            refresh();
        }
    }

    private final List<ResolveInfo> queryLaunchers() {
        Intent q = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        Intrinsics.checkNotNullExpressionValue(q, "addCategory(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            List<ResolveInfo> listQueryIntentActivities = this.pm.queryIntentActivities(q, PackageManager.ResolveInfoFlags.of(0L));
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            return listQueryIntentActivities;
        }
        List<ResolveInfo> listQueryIntentActivities2 = this.pm.queryIntentActivities(q, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities2, "queryIntentActivities(...)");
        return listQueryIntentActivities2;
    }

    private final List<AppEntry> scan() {
        String pkg;
        String string;
        LinkedHashMap byPkg = new LinkedHashMap();
        for (ResolveInfo ri : queryLaunchers()) {
            try {
                ActivityInfo ai = ri.activityInfo;
                if (ai != null && (pkg = ai.packageName) != null && !Intrinsics.areEqual(pkg, this.app.getPackageName()) && !byPkg.containsKey(pkg) && ai.exported && ai.enabled) {
                    CharSequence charSequenceLoadLabel = ri.loadLabel(this.pm);
                    if (charSequenceLoadLabel == null || (string = charSequenceLoadLabel.toString()) == null) {
                        string = "";
                    }
                    String string2 = StringsKt.trim((CharSequence) string).toString();
                    if (string2.length() == 0) {
                        string2 = pkg;
                    }
                    String label = string2;
                    Bitmap own = iconOf(ri);
                    Bitmap icon = own == null ? placeholder(label) : own;
                    boolean sys = (ai.applicationInfo == null || (ai.applicationInfo.flags & 1) == 0) ? false : true;
                    byPkg.put(pkg, new AppEntry(pkg, label, new ComponentName(pkg, ai.name), sys, icon, own != null));
                }
            } catch (Throwable t) {
                Log.w(TAG, "app ignorado na varredura", t);
            }
        }
        final Collator col = Collator.getInstance();
        Collection collectionValues = byPkg.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.stormvr.app.applauncher.AppRepository$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AppRepository.scan$lambda$6(col, (AppEntry) obj, (AppEntry) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int scan$lambda$6(Collator $col, AppEntry a, AppEntry b) {
        return $col.compare(a.getLabel(), b.getLabel());
    }

    private final Bitmap iconOf(ResolveInfo ri) {
        try {
            Drawable d = ri.loadIcon(this.pm);
            if (d == null) {
                return null;
            }
            return drawableToBitmap(d);
        } catch (Throwable th) {
            return null;
        }
    }

    private final Bitmap drawableToBitmap(Drawable d) {
        Bitmap bmp = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        Canvas c = new Canvas(bmp);
        d.setBounds(0, 0, 96, 96);
        d.draw(c);
        return bmp;
    }

    private final Bitmap placeholder(String label) {
        Character chValueOf;
        String ch;
        Bitmap bmp = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bmp, "createBitmap(...)");
        Canvas c = new Canvas(bmp);
        Paint p = new Paint(1);
        p.setColor(Color.rgb(25, 72, 120));
        c.drawRoundRect(new RectF(0.0f, 0.0f, 96.0f, 96.0f), 96.0f * 0.22f, 0.22f * 96.0f, p);
        p.setColor(-1);
        p.setTextSize(0.55f * 96.0f);
        p.setTextAlign(Paint.Align.CENTER);
        String $this$firstOrNull$iv = label;
        int i = 0;
        while (true) {
            if (i < $this$firstOrNull$iv.length()) {
                char element$iv = $this$firstOrNull$iv.charAt(i);
                if (Character.isLetterOrDigit(element$iv)) {
                    chValueOf = Character.valueOf(element$iv);
                    break;
                }
                i++;
            } else {
                chValueOf = null;
                break;
            }
        }
        if (chValueOf == null || (ch = Character.valueOf(Character.toUpperCase(chValueOf.charValue())).toString()) == null) {
            ch = "?";
        }
        c.drawText(ch, 96.0f / 2.0f, (96.0f / 2.0f) - ((p.descent() + p.ascent()) / 2.0f), p);
        return bmp;
    }

    public final Intent launchIntent(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        try {
            return this.pm.getLaunchIntentForPackage(pkg);
        } catch (Throwable th) {
            return null;
        }
    }

    public final void startWatching() {
        if (this.released || this.receiver != null) {
            return;
        }
        IntentFilter f = new IntentFilter();
        f.addAction("android.intent.action.PACKAGE_ADDED");
        f.addAction("android.intent.action.PACKAGE_REMOVED");
        f.addAction("android.intent.action.PACKAGE_REPLACED");
        f.addAction("android.intent.action.PACKAGE_CHANGED");
        f.addDataScheme("package");
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.stormvr.app.applauncher.AppRepository$startWatching$r$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context c, Intent i) {
                if (AppRepository.this.released) {
                    return;
                }
                AppRepository.this.main.removeCallbacks(AppRepository.this.delayedRefresh);
                AppRepository.this.main.postDelayed(AppRepository.this.delayedRefresh, RadialController.LOST_CLOSE_MS);
            }
        };
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                this.app.registerReceiver(broadcastReceiver, f, 2);
            } else {
                this.app.registerReceiver(broadcastReceiver, f);
            }
            this.receiver = broadcastReceiver;
        } catch (Throwable t) {
            Log.w(TAG, "não consegui observar instalações", t);
        }
    }

    public final void stopWatching() {
        this.main.removeCallbacks(this.delayedRefresh);
        BroadcastReceiver r = this.receiver;
        if (r == null) {
            return;
        }
        this.receiver = null;
        try {
            this.app.unregisterReceiver(r);
        } catch (Throwable th) {
        }
    }

    public final void release() {
        this.released = true;
        stopWatching();
        this.main.removeCallbacksAndMessages(null);
        this.onChanged = null;
        try {
            this.io.shutdownNow();
        } catch (Throwable th) {
        }
        this.apps = CollectionsKt.emptyList();
    }
}
