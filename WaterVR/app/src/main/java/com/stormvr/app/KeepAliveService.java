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
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeepAliveService.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\"\u0010\u000f\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0014\u0010\u0003\u001a\b\u0018\u00010\u0004R\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0007R\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/stormvr/app/KeepAliveService;", "Landroid/app/Service;", "()V", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "wifiLock", "Landroid/net/wifi/WifiManager$WifiLock;", "Landroid/net/wifi/WifiManager;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onDestroy", "", "onStartCommand", "", "flags", "startId", "startInForeground", "text", "", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class KeepAliveService extends Service {
    public static final String ACTION_STOP = "com.stormvr.app.KEEPALIVE_STOP";
    private static final String CHANNEL = "stormvr_keepalive";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_TEXT = "text";
    private static final int NOTIF_ID = 4412;
    private PowerManager.WakeLock wakeLock;
    private WifiManager.WifiLock wifiLock;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String what;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_STOP)) {
            stopSelf();
            return 2;
        }
        if (intent == null || (what = intent.getStringExtra("text")) == null) {
            what = "Enviando dados ao PC";
        }
        startInForeground(what);
        if (this.wakeLock == null) {
            Object systemService = getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager pm = (PowerManager) systemService;
            PowerManager.WakeLock $this$onStartCommand_u24lambda_u240 = pm.newWakeLock(1, "stormvr:keepalive");
            $this$onStartCommand_u24lambda_u240.acquire();
            this.wakeLock = $this$onStartCommand_u24lambda_u240;
            Object systemService2 = getApplicationContext().getSystemService("wifi");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            WifiManager wm = (WifiManager) systemService2;
            int mode = Build.VERSION.SDK_INT >= 29 ? 4 : 3;
            WifiManager.WifiLock $this$onStartCommand_u24lambda_u241 = wm.createWifiLock(mode, "stormvr:keepalive");
            $this$onStartCommand_u24lambda_u241.acquire();
            this.wifiLock = $this$onStartCommand_u24lambda_u241;
        }
        return 2;
    }

    private final void startInForeground(String text) {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager nm = (NotificationManager) systemService;
        if (nm.getNotificationChannel(CHANNEL) == null) {
            nm.createNotificationChannel(new NotificationChannel(CHANNEL, "WaterVR em segundo plano", 2));
        }
        PendingIntent open = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 67108864);
        PendingIntent stop = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) KeepAliveService.class).setAction(ACTION_STOP), 67108864);
        Notification.Builder b = new Notification.Builder(this, CHANNEL);
        Notification n = b.setSmallIcon(android.R.drawable.stat_sys_upload).setContentTitle("WaterVR ativo").setContentText(text).setContentIntent(open).setOngoing(true).addAction(new Notification.Action.Builder((Icon) null, "Parar", stop).build()).build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        if (Build.VERSION.SDK_INT < 29) {
            startForeground(NOTIF_ID, n);
        } else {
            startForeground(NOTIF_ID, n, 1073741824);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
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
        this.wakeLock = null;
        this.wifiLock = null;
        super.onDestroy();
    }

    /* JADX INFO: compiled from: KeepAliveService.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/stormvr/app/KeepAliveService$Companion;", "", "()V", "ACTION_STOP", "", "CHANNEL", "EXTRA_TEXT", "NOTIF_ID", "", "start", "", "c", "Landroid/content/Context;", "text", "stop", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context c, String text) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(text, "text");
            Intent i = new Intent(c, (Class<?>) KeepAliveService.class).putExtra("text", text);
            Intrinsics.checkNotNullExpressionValue(i, "putExtra(...)");
            c.startForegroundService(i);
        }

        public final void stop(Context c) {
            Intrinsics.checkNotNullParameter(c, "c");
            c.stopService(new Intent(c, (Class<?>) KeepAliveService.class));
        }
    }
}
