package com.stormvr.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.view.WindowManager;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoseService.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\"\u0010\u0019\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u0018H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0018\u00010\fR\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0018\u00010\u000fR\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/stormvr/app/PoseService;", "Landroid/app/Service;", "()V", "extras", "Lcom/stormvr/app/HeadExtras;", "sender", "Lcom/stormvr/app/PoseSender;", "ticker", "Ljava/lang/Thread;", "tracker", "Lcom/stormvr/app/HeadTracker;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "wifiLock", "Landroid/net/wifi/WifiManager$WifiLock;", "Landroid/net/wifi/WifiManager;", "currentRotation", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onDestroy", "", "onStartCommand", "flags", "startId", "snapshot", "", "out", "", "startInForeground", "Companion", "State", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PoseService extends Service {
    public static final String ACTION_RECENTER = "com.stormvr.app.RECENTER";
    public static final String ACTION_STOP = "com.stormvr.app.STOP";
    private static final String CHANNEL = "stormvr";
    private HeadExtras extras;
    private PoseSender sender;
    private final Thread ticker = new Thread(new Runnable() { // from class: com.stormvr.app.PoseService$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            PoseService.ticker$lambda$0(PoseService.this);
        }
    });
    private HeadTracker tracker;
    private PowerManager.WakeLock wakeLock;
    private WifiManager.WifiLock wifiLock;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ticker$lambda$0(PoseService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(200L);
                HeadTracker t = this$0.tracker;
                if (t != null) {
                    t.setDisplayRotation(this$0.currentRotation());
                    HeadExtras headExtras = this$0.extras;
                    if (headExtras != null) {
                        headExtras.apply(new Prefs(this$0));
                    }
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        AtomicInteger recenterCount;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1166564635:
                    if (action.equals(ACTION_STOP)) {
                        stopSelf();
                        return 2;
                    }
                    break;
                case 136483243:
                    if (action.equals(ACTION_RECENTER)) {
                        PoseSender poseSender = this.sender;
                        if (poseSender != null && (recenterCount = poseSender.getRecenterCount()) != null) {
                            recenterCount.incrementAndGet();
                        }
                        return 2;
                    }
                    break;
            }
        }
        if (this.sender != null) {
            return 2;
        }
        Prefs prefs = new Prefs(this);
        startInForeground();
        HeadTracker t = new HeadTracker(this);
        t.setOrientationMode(prefs.getOrientation());
        t.setDisplayRotation(currentRotation());
        if (!t.available() || !t.start()) {
            State.INSTANCE.setError("Sem sensor de rotacao neste aparelho.");
            stopSelf();
            return 2;
        }
        this.tracker = t;
        HeadExtras ex = new HeadExtras(this);
        ex.apply(prefs);
        this.extras = ex;
        PoseSender s = new PoseSender(t, prefs.getHost(), prefs.getPort(), prefs.getRateHz(), prefs.getDeviceId(), ex, new Function0<Boolean>() { // from class: com.stormvr.app.PoseService$onStartCommand$s$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(new Prefs(PoseService.this).getExtrasToSteam());
            }
        });
        this.sender = s;
        s.start();
        this.ticker.start();
        Object systemService = getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager pm = (PowerManager) systemService;
        PowerManager.WakeLock $this$onStartCommand_u24lambda_u242 = pm.newWakeLock(1, "stormvr:pose");
        $this$onStartCommand_u24lambda_u242.acquire();
        this.wakeLock = $this$onStartCommand_u24lambda_u242;
        Object systemService2 = getApplicationContext().getSystemService("wifi");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager wm = (WifiManager) systemService2;
        int mode = Build.VERSION.SDK_INT >= 29 ? 4 : 3;
        WifiManager.WifiLock $this$onStartCommand_u24lambda_u243 = wm.createWifiLock(mode, "stormvr:wifi");
        $this$onStartCommand_u24lambda_u243.acquire();
        this.wifiLock = $this$onStartCommand_u24lambda_u243;
        BtForward.INSTANCE.setHost(prefs.getHost());
        BtForward.INSTANCE.setEnabled(prefs.getBtForward());
        if (prefs.getBtForward()) {
            ControllerHub controllerHub = ControllerHub.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            controllerHub.start(applicationContext);
        }
        State.INSTANCE.setService(this);
        State.INSTANCE.setRunning(true);
        State.INSTANCE.setError("");
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (!new Prefs(this).getBtForward()) {
            BtForward.INSTANCE.setEnabled(false);
        }
        State.INSTANCE.setRunning(false);
        State.INSTANCE.setService(null);
        this.ticker.interrupt();
        PoseSender poseSender = this.sender;
        if (poseSender != null) {
            poseSender.shutdown();
        }
        this.sender = null;
        HeadTracker headTracker = this.tracker;
        if (headTracker != null) {
            headTracker.stop();
        }
        this.tracker = null;
        HeadExtras headExtras = this.extras;
        if (headExtras != null) {
            headExtras.stop();
        }
        this.extras = null;
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null) {
                wakeLock.release();
            }
        } catch (Exception e) {
        }
        try {
            WifiManager.WifiLock wifiLock = this.wifiLock;
            if (wifiLock != null) {
                wifiLock.release();
            }
        } catch (Exception e2) {
        }
        super.onDestroy();
    }

    public final boolean snapshot(float[] out) {
        HeadTracker t;
        Intrinsics.checkNotNullParameter(out, "out");
        PoseSender s = this.sender;
        if (s == null || (t = this.tracker) == null) {
            return false;
        }
        out[0] = s.getRateHz();
        out[1] = s.getSent();
        out[2] = s.getErrors();
        out[3] = t.getSensorEvents();
        State.INSTANCE.setError(s.getLastError());
        return true;
    }

    private final int currentRotation() {
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return ((WindowManager) systemService).getDefaultDisplay().getRotation();
    }

    private final void startInForeground() {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager nm = (NotificationManager) systemService;
        nm.createNotificationChannel(new NotificationChannel(CHANNEL, "WaterVR", 2));
        PendingIntent open = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 67108864);
        Notification n = new Notification.Builder(this, CHANNEL).setSmallIcon(android.R.drawable.ic_menu_compass).setContentTitle("WaterVR: enviando rastreamento da cabeça").setContentText("Toque para abrir").setContentIntent(open).setOngoing(true).addAction(startInForeground$action(this, ACTION_RECENTER, "Recentrar")).addAction(startInForeground$action(this, ACTION_STOP, "Parar")).build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(1, n, 1073741824);
        } else {
            startForeground(1, n);
        }
    }

    private static final Notification.Action startInForeground$action(PoseService this$0, String a, String label) {
        PendingIntent pi = PendingIntent.getService(this$0, a.hashCode(), new Intent(this$0, (Class<?>) PoseService.class).setAction(a), 201326592);
        Notification.Action actionBuild = new Notification.Action.Builder((Icon) null, label, pi).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        return actionBuild;
    }

    /* JADX INFO: compiled from: PoseService.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/stormvr/app/PoseService$State;", "", "()V", "error", "", "getError", "()Ljava/lang/String;", "setError", "(Ljava/lang/String;)V", "running", "", "getRunning", "()Z", "setRunning", "(Z)V", "service", "Lcom/stormvr/app/PoseService;", "getService", "()Lcom/stormvr/app/PoseService;", "setService", "(Lcom/stormvr/app/PoseService;)V", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class State {
        public static final State INSTANCE = new State();
        private static volatile String error = "";
        private static volatile boolean running;
        private static volatile PoseService service;

        private State() {
        }

        public final boolean getRunning() {
            return running;
        }

        public final void setRunning(boolean z) {
            running = z;
        }

        public final String getError() {
            return error;
        }

        public final void setError(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            error = str;
        }

        public final PoseService getService() {
            return service;
        }

        public final void setService(PoseService poseService) {
            service = poseService;
        }
    }
}
