package com.stormvr.app.applauncher;

import com.stormvr.app.util.KtDefaults;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.Surface;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExternalAppSession.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 52\u00020\u0001:\u000245B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020\nH\u0002J\b\u0010\"\u001a\u00020 H\u0002J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0002J\b\u0010,\u001a\u00020 H\u0002J\b\u0010-\u001a\u00020 H\u0002J\u0006\u0010.\u001a\u00020 J\u0017\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u00101J\b\u00102\u001a\u00020 H\u0002J\u0010\u00103\u001a\u00020'2\u0006\u00100\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/stormvr/app/applauncher/ExternalAppSession;", "", "activity", "Landroid/app/Activity;", "app", "Lcom/stormvr/app/applauncher/AppEntry;", "cb", "Lcom/stormvr/app/applauncher/ExternalAppSession$Callback;", "(Landroid/app/Activity;Lcom/stormvr/app/applauncher/AppEntry;Lcom/stormvr/app/applauncher/ExternalAppSession$Callback;)V", "closed", "", "contentFrames", "Ljava/util/concurrent/atomic/AtomicInteger;", "finished", "frames", "lastProcessedMs", "", "launched", "lifecycle", "Landroid/app/Application$ActivityLifecycleCallbacks;", "lostForeground", "main", "Landroid/os/Handler;", "reader", "Landroid/media/ImageReader;", "report", "Lcom/stormvr/app/applauncher/LaunchReport;", "thread", "Landroid/os/HandlerThread;", "vd", "Landroid/hardware/display/VirtualDisplay;", "close", "", "createDisplay", "evaluate", "finish", "v", "Lcom/stormvr/app/applauncher/Verdict;", "flagsText", "", "f", "", "onFrame", "rd", "registerLifecycle", "releaseResources", "start", "triText", "b", "(Ljava/lang/Boolean;)Ljava/lang/String;", "unregisterLifecycle", "yn", "Callback", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ExternalAppSession {
    private static final int CONTENT_RANGE = 12;
    public static final int DPI = 240;
    private static final long FRAME_EVERY_MS = 500;
    public static final int H = 720;
    private static final long OBSERVE_MS = 6000;
    private static final int PREVIEW_H = 225;
    private static final int PREVIEW_W = 400;
    private static final String TAG = "StormVR/AppLauncher";
    public static final int W = 1280;
    private final Activity activity;
    private final AppEntry app;
    private final Callback cb;
    private boolean closed;
    private final AtomicInteger contentFrames;
    private boolean finished;
    private final AtomicInteger frames;
    private volatile long lastProcessedMs;
    private boolean launched;
    private Application.ActivityLifecycleCallbacks lifecycle;
    private volatile boolean lostForeground;
    private final Handler main;
    private ImageReader reader;
    private final LaunchReport report;
    private HandlerThread thread;
    private VirtualDisplay vd;

    /* JADX INFO: compiled from: ExternalAppSession.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/stormvr/app/applauncher/ExternalAppSession$Callback;", "", "onFinished", "", "report", "Lcom/stormvr/app/applauncher/LaunchReport;", "onPreview", "frame", "Landroid/graphics/Bitmap;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Callback {
        void onFinished(LaunchReport report);

        void onPreview(Bitmap frame);
    }

    public ExternalAppSession(Activity activity, AppEntry app, Callback cb) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.activity = activity;
        this.app = app;
        this.cb = cb;
        this.main = new Handler(Looper.getMainLooper());
        this.frames = new AtomicInteger(0);
        this.contentFrames = new AtomicInteger(0);
        this.report = new LaunchReport();
    }

    private final String yn(boolean b) {
        return b ? "SIM" : "NÃO";
    }

    private final String flagsText(int f) {
        ArrayList parts = new ArrayList();
        if ((f & 1) != 0) {
            parts.add("PUBLIC");
        }
        if ((f & 8) != 0) {
            parts.add("OWN_CONTENT_ONLY");
        }
        return KtDefaults.joinToString(parts, "|", null, null, 0, null, null, 62, null);
    }

    public final void start() {
        Intent launchIntentForPackage;
        Display display;
        LaunchReport r = this.report;
        PackageManager pm = this.activity.getPackageManager();
        r.add("Aplicativo: " + this.app.getLabel() + " (" + this.app.getPackageName() + ")");
        r.add("Aparelho: " + Build.MANUFACTURER + " " + Build.MODEL + ", Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")");
        boolean feature = pm.hasSystemFeature("android.software.activities_on_secondary_displays");
        r.add("Recurso android.software.activities_on_secondary_displays: " + yn(feature));
        if (!feature) {
            finish(Verdict.UNSUPPORTED_DEVICE);
            return;
        }
        try {
            launchIntentForPackage = pm.getLaunchIntentForPackage(this.app.getPackageName());
        } catch (Throwable th) {
            launchIntentForPackage = null;
        }
        Intent intent = launchIntentForPackage;
        if (intent == null) {
            r.add("Intent de lançamento: AUSENTE (o app não tem mais Activity inicializável)");
            finish(Verdict.ERROR);
            return;
        }
        if (!createDisplay()) {
            finish(Verdict.DISPLAY_FAILED);
            return;
        }
        VirtualDisplay virtualDisplay = this.vd;
        int displayId = (virtualDisplay == null || (display = virtualDisplay.getDisplay()) == null) ? -1 : display.getDisplayId();
        if (displayId < 0) {
            r.add("Display virtual sem id válido");
            finish(Verdict.DISPLAY_FAILED);
            return;
        }
        Boolean allowed = null;
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Method method = ActivityManager.class.getMethod("isActivityStartAllowedOnDisplay", Context.class, Integer.TYPE, Intent.class);
                Object objInvoke = method.invoke(null, this.activity, Integer.valueOf(displayId), intent);
                allowed = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            } catch (Throwable t) {
                r.add("Checagem do sistema: erro " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }
        }
        r.add("Checagem do sistema (ActivityManager.isActivityStartAllowedOnDisplay): " + triText(allowed));
        if (Intrinsics.areEqual((Object) allowed, (Object) false)) {
            r.add("startActivity com setLaunchDisplayId: NÃO TENTADO (o sistema já negou; forçar só arriscaria abrir o app na tela principal)");
            finish(Verdict.BLOCKED_BY_SYSTEM);
            return;
        }
        intent.addFlags(402653184);
        registerLifecycle();
        try {
            ActivityOptions opts = ActivityOptions.makeBasic().setLaunchDisplayId(displayId);
            this.activity.startActivity(intent, opts.toBundle());
            this.launched = true;
            r.add("startActivity com setLaunchDisplayId=" + displayId + ": executado sem exceção");
            this.main.postDelayed(new Runnable() { // from class: com.stormvr.app.applauncher.ExternalAppSession$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ExternalAppSession.start$lambda$0(ExternalAppSession.this);
                }
            }, OBSERVE_MS);
        } catch (ActivityNotFoundException e) {
            r.add("startActivity: ActivityNotFoundException (" + e.getMessage() + ")");
            finish(Verdict.ERROR);
        } catch (SecurityException e2) {
            r.add("startActivity com setLaunchDisplayId=" + displayId + ": NEGADO (SecurityException: " + e2.getMessage() + ")");
            finish(Verdict.DENIED);
        } catch (Throwable e3) {
            r.add("startActivity: " + e3.getClass().getSimpleName() + ": " + e3.getMessage());
            finish(Verdict.ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(ExternalAppSession this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.evaluate();
    }

    private final String triText(Boolean b) {
        if (Intrinsics.areEqual((Object) b, (Object) true)) {
            return "PERMITIDO";
        }
        if (Intrinsics.areEqual((Object) b, (Object) false)) {
            return "NEGADO";
        }
        if (b == null) {
            return "indisponível (API < 29 ou erro)";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean createDisplay() {
        HandlerThread t = new HandlerThread("AppLauncher-probe");
        t.start();
        this.thread = t;
        ImageReader rd = ImageReader.newInstance(W, H, 1, 3);
        this.reader = rd;
        rd.setOnImageAvailableListener(reader -> createDisplay$lambda$1(this, reader), new Handler(t.getLooper()));
        DisplayManager dm = (DisplayManager) this.activity.getSystemService("display");
        for (int flags : new int[]{9, 8}) {
            try {
                VirtualDisplay d = dm.createVirtualDisplay("stormvr-app", W, H, DPI, rd.getSurface(), flags);
                if (d != null) {
                    this.vd = d;
                    this.report.add("Display virtual criado: SIM (id=" + d.getDisplay().getDisplayId() + ", 1280x720 @240dpi, flags=" + flagsText(flags) + ")");
                    return true;
                }
                this.report.add("Display virtual (" + flagsText(flags) + "): o sistema devolveu null");
            } catch (Throwable e) {
                this.report.add("Display virtual (" + flagsText(flags) + "): ERRO " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createDisplay$lambda$1(ExternalAppSession this$0, ImageReader it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(it);
        this$0.onFrame(it);
    }

    private final void registerLifecycle() {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.stormvr.app.applauncher.ExternalAppSession$registerLifecycle$l$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity a) {
                Intrinsics.checkNotNullParameter(a, "a");
                if (a == ExternalAppSession.this.activity && ExternalAppSession.this.launched) {
                    ExternalAppSession.this.lostForeground = true;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity a, Bundle s) {
                Intrinsics.checkNotNullParameter(a, "a");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity a) {
                Intrinsics.checkNotNullParameter(a, "a");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity a) {
                Intrinsics.checkNotNullParameter(a, "a");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity a) {
                Intrinsics.checkNotNullParameter(a, "a");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity a, Bundle s) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity a) {
                Intrinsics.checkNotNullParameter(a, "a");
            }
        };
        this.lifecycle = activityLifecycleCallbacks;
        try {
            this.activity.getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        } catch (Throwable th) {
            this.lifecycle = null;
        }
    }

    private final void unregisterLifecycle() {
        Application.ActivityLifecycleCallbacks l = this.lifecycle;
        if (l == null) {
            return;
        }
        this.lifecycle = null;
        try {
            this.activity.getApplication().unregisterActivityLifecycleCallbacks(l);
        } catch (Throwable th) {
        }
    }

    private final void onFrame(ImageReader rd) {
        Image imageAcquireLatestImage;
        int gy;
        try {
            imageAcquireLatestImage = rd.acquireLatestImage();
        } catch (Throwable th) {
            imageAcquireLatestImage = null;
        }
        Image img = imageAcquireLatestImage;
        if (img == null) {
            return;
        }
        try {
            this.frames.incrementAndGet();
            long now = SystemClock.uptimeMillis();
            if (now - this.lastProcessedMs >= 500) {
                this.lastProcessedMs = now;
                Image.Plane plane = img.getPlanes()[0];
                ByteBuffer buf = plane.getBuffer();
                int rowStride = plane.getRowStride();
                int pix = plane.getPixelStride();
                int w = img.getWidth();
                int h = img.getHeight();
                int mn = 255;
                int mx = 0;
                int gx = 24;
                int gy2 = 14;
                int j = 0;
                while (j < gy2) {
                    int y = ((h - 1) * j) / (gy2 - 1);
                    Image.Plane plane2 = plane;
                    int i = 0;
                    while (i < gx) {
                        int x = ((w - 1) * i) / (gx - 1);
                        long now2 = now;
                        int o = (y * rowStride) + (x * pix);
                        int i2 = o + 2;
                        int gx2 = gx;
                        int gx3 = buf.limit();
                        if (i2 < gx3) {
                            int rr = buf.get(o) & 255;
                            int gg = buf.get(o + 1) & 255;
                            gy = gy2;
                            int gy3 = o + 2;
                            int bb = buf.get(gy3) & 255;
                            int l = (((rr * 30) + (gg * 59)) + (bb * 11)) / 100;
                            if (l < mn) {
                                mn = l;
                            }
                            if (l > mx) {
                                mx = l;
                            }
                        } else {
                            gy = gy2;
                        }
                        i++;
                        gx = gx2;
                        gy2 = gy;
                        now = now2;
                    }
                    j++;
                    plane = plane2;
                }
                if (mx - mn > 12) {
                    this.contentFrames.incrementAndGet();
                }
                int pad = (rowStride - (pix * w)) / pix;
                Bitmap full = Bitmap.createBitmap(w + pad, h, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(full, "createBitmap(...)");
                full.copyPixelsFromBuffer(buf);
                final Bitmap small = Bitmap.createBitmap(400, 225, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(small, "createBitmap(...)");
                new Canvas(small).drawBitmap(full, new Rect(0, 0, w, h), new Rect(0, 0, 400, 225), new Paint(2));
                full.recycle();
                this.main.post(new Runnable() { // from class: com.stormvr.app.applauncher.ExternalAppSession$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ExternalAppSession.onFrame$lambda$2(ExternalAppSession.this, small);
                    }
                });
                try {
                    img.close();
                    return;
                } catch (Throwable th2) {
                    return;
                }
            }
            try {
                img.close();
            } catch (Throwable th3) {
            }
        } catch (Throwable th4) {
            try {
                img.close();
            } catch (Throwable th5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFrame$lambda$2(ExternalAppSession this$0, Bitmap small) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(small, "$small");
        if (this$0.closed) {
            return;
        }
        this$0.cb.onPreview(small);
    }

    private final void evaluate() {
        Verdict v;
        if (this.closed || this.finished) {
            return;
        }
        int n = this.frames.get();
        int c = this.contentFrames.get();
        this.report.add("WaterVR manteve o primeiro plano: " + yn(!this.lostForeground));
        this.report.add("Quadros recebidos na superfície do WaterVR: " + n + " (com conteúdo visível: " + c + ")");
        if (this.lostForeground) {
            v = Verdict.FELL_BACK_TO_MAIN_DISPLAY;
        } else if (n == 0) {
            v = Verdict.STARTED_NO_FRAMES;
        } else {
            v = c == 0 ? Verdict.STARTED_BLANK : Verdict.RENDERING;
        }
        finish(v);
    }

    private final void finish(Verdict v) {
        String interaction;
        if (this.finished) {
            return;
        }
        this.finished = true;
        unregisterLifecycle();
        this.report.setVerdict(v);
        if (v == Verdict.RENDERING) {
            interaction = "NÃO DISPONÍVEL — injetar eventos em outro app exige INJECT_EVENTS (permissão de assinatura; só shell/sistema)";
        } else {
            interaction = "não avaliável (o app não está no display)";
        }
        this.report.add("Interação (toque/teclado) no app externo: " + interaction);
        this.report.add("Conclusão: " + v.getShort());
        Log.i(TAG, "relatório da prova de conceito:\n" + this.report.text());
        if (!this.launched || v == Verdict.FELL_BACK_TO_MAIN_DISPLAY) {
            releaseResources();
        }
        this.cb.onFinished(this.report);
    }

    private final void releaseResources() {
        try {
            VirtualDisplay virtualDisplay = this.vd;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Throwable th) {
        }
        this.vd = null;
        try {
            ImageReader imageReader = this.reader;
            if (imageReader != null) {
                imageReader.setOnImageAvailableListener(null, null);
            }
        } catch (Throwable th2) {
        }
        try {
            ImageReader imageReader2 = this.reader;
            if (imageReader2 != null) {
                imageReader2.close();
            }
        } catch (Throwable th3) {
        }
        this.reader = null;
        try {
            HandlerThread handlerThread = this.thread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } catch (Throwable th4) {
        }
        this.thread = null;
    }

    public final void close() {
        this.closed = true;
        this.main.removeCallbacksAndMessages(null);
        unregisterLifecycle();
        releaseResources();
    }
}
