package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SPenBridge.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010I\u001a\u00020\u00062\u0006\u0010J\u001a\u00020KH\u0002J\u0006\u0010L\u001a\u00020MJ\b\u0010N\u001a\u00020MH\u0002J\u000e\u0010O\u001a\u00020M2\u0006\u0010P\u001a\u00020\u0010J\u0006\u0010Q\u001a\u00020\u0012J*\u0010R\u001a\u00020\u00012\n\u0010S\u001a\u0006\u0012\u0002\b\u00030T2\u0014\u0010U\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020M0VH\u0002J\u0010\u0010W\u001a\u00020M2\u0006\u0010X\u001a\u00020\u0012H\u0002J\u0012\u0010Y\u001a\u00020M2\b\u0010Z\u001a\u0004\u0018\u00010\u0001H\u0002J\u0010\u0010[\u001a\u00020M2\u0006\u0010\\\u001a\u00020\u0014H\u0002J\u000e\u0010]\u001a\u00020M2\u0006\u0010^\u001a\u00020\u0012J\u0018\u0010_\u001a\u00020M2\u0006\u0010`\u001a\u00020)2\u0006\u0010a\u001a\u00020)H\u0002J\n\u0010b\u001a\u0004\u0018\u00010cH\u0002J\u0006\u0010d\u001a\u00020MJ\u0006\u0010e\u001a\u00020\u0012J\u0018\u0010f\u001a\u00020M2\u0006\u0010g\u001a\u00020\u00122\u0006\u0010h\u001a\u00020\u0014H\u0002J\b\u0010i\u001a\u00020MH\u0002J\u0006\u0010j\u001a\u00020MR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010 \u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u001e\u0010&\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u000e\u0010(\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010*\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R\u001e\u00102\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010D\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bE\u00104R\u0010\u0010F\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/stormvr/app/SPenBridge;", "", "()V", "IDLE_MS", "", "P", "", "PREFS", "activeUntil", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "app", "Landroid/app/Application;", "btnDown", "", "v", "", "buttonMode", "getButtonMode", "()I", "setButtonMode", "(I)V", "<set-?>", "connected", "getConnected", "()Z", "connecting", "downAt", "enabled", "getEnabled", "setEnabled", "(Z)V", "evButton", "getEvButton", "evMotion", "getEvMotion", "foreground", "", "gain", "getGain", "()F", "setGain", "(F)V", "handMode", "getHandMode", "setHandMode", "lastError", "getLastError", "()Ljava/lang/String;", "main", "Landroid/os/Handler;", "manager", "pitch", "pulseUntil", "remote", "retry", "Ljava/lang/Runnable;", "sender", "Ljava/lang/Thread;", "sending", "seqUdp", "", "sock", "Ljava/net/DatagramSocket;", "status", "getStatus", "unitAir", "unitBtn", "yaw", "describe", "t", "", "disconnect", "", "disconnectQuiet", "init", "a", "isLeft", "listener", "lc", "Ljava/lang/Class;", "h", "Lkotlin/Function1;", "onButton", "down", "onConnected", "mgr", "onFail", "code", "onForeground", "fg", "onMotion", "dx", "dy", "prefs", "Landroid/content/SharedPreferences;", "recenter", "sdkPresent", "sendDirect", "left", "bits", "startSender", "tryConnect", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SPenBridge {
    public static final String MISSING = "Esta versão não inclui a S Pen: ela depende de um componente da Samsung que não pode ser distribuído junto.";
    private static final long IDLE_MS = 20000;
    private static final String P = "com.samsung.android.sdk.penremote.";
    private static final String PREFS = "stormvr_ctl";
    private static volatile long activeUntil;
    private static volatile Activity activity;
    private static Application app;
    private static volatile boolean btnDown;
    private static volatile boolean connected;
    private static volatile boolean connecting;
    private static long downAt;
    private static volatile int evButton;
    private static volatile int evMotion;
    private static boolean foreground;
    private static Object manager;
    private static volatile float pitch;
    private static volatile long pulseUntil;
    private static Object remote;
    private static Thread sender;
    private static volatile boolean sending;
    private static DatagramSocket sock;
    private static Object unitAir;
    private static Object unitBtn;
    private static volatile float yaw;
    public static final SPenBridge INSTANCE = new SPenBridge();
    private static volatile String lastError = "";
    private static final int[] seqUdp = new int[2];
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static volatile String status = "S Pen: desligada";
    private static final Runnable retry = new Runnable() { // from class: com.stormvr.app.SPenBridge$$ExternalSyntheticLambda5
        @Override // java.lang.Runnable
        public final void run() {
            SPenBridge.retry$lambda$0();
        }
    };

    private SPenBridge() {
    }

    public final Activity getActivity() {
        return activity;
    }

    public final void setActivity(Activity activity2) {
        activity = activity2;
    }

    public final int getEvButton() {
        return evButton;
    }

    public final int getEvMotion() {
        return evMotion;
    }

    public final String getLastError() {
        return lastError;
    }

    public final boolean getConnected() {
        return connected;
    }

    public final String getStatus() {
        return status;
    }

    private final SharedPreferences prefs() {
        Application application = app;
        if (application != null) {
            return application.getSharedPreferences(PREFS, 0);
        }
        return null;
    }

    public final boolean getEnabled() {
        SharedPreferences sharedPreferencesPrefs = prefs();
        if (sharedPreferencesPrefs != null) {
            return sharedPreferencesPrefs.getBoolean("spen_on", true);
        }
        return false;
    }

    public final void setEnabled(boolean v) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferencesPrefs = prefs();
        if (sharedPreferencesPrefs != null && (editorEdit = sharedPreferencesPrefs.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("spen_on", v)) != null) {
            editorPutBoolean.apply();
        }
        if (v) {
            tryConnect();
        } else {
            disconnect();
        }
    }

    public final int getHandMode() {
        SharedPreferences sharedPreferencesPrefs = prefs();
        if (sharedPreferencesPrefs != null) {
            return sharedPreferencesPrefs.getInt("spen_hand", 0);
        }
        return 0;
    }

    public final void setHandMode(int v) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences sharedPreferencesPrefs = prefs();
        if (sharedPreferencesPrefs == null || (editorEdit = sharedPreferencesPrefs.edit()) == null || (editorPutInt = editorEdit.putInt("spen_hand", RangesKt.coerceIn(v, 0, 2))) == null) {
            return;
        }
        editorPutInt.apply();
    }

    public final boolean isLeft() {
        switch (getHandMode()) {
            case 1:
                return false;
            case 2:
                return true;
            default:
                SharedPreferences sharedPreferencesPrefs = prefs();
                return !(sharedPreferencesPrefs != null ? sharedPreferencesPrefs.getBoolean("left", false) : false);
        }
    }

    public final float getGain() {
        SharedPreferences sharedPreferencesPrefs = prefs();
        if (sharedPreferencesPrefs != null) {
            return sharedPreferencesPrefs.getFloat("spen_gain", 1.0f);
        }
        return 1.0f;
    }

    public final void setGain(float v) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutFloat;
        SharedPreferences sharedPreferencesPrefs = prefs();
        if (sharedPreferencesPrefs == null || (editorEdit = sharedPreferencesPrefs.edit()) == null || (editorPutFloat = editorEdit.putFloat("spen_gain", RangesKt.coerceIn(v, 0.2f, 4.0f))) == null) {
            return;
        }
        editorPutFloat.apply();
    }

    public final int getButtonMode() {
        SharedPreferences sharedPreferencesPrefs = prefs();
        if (sharedPreferencesPrefs != null) {
            return sharedPreferencesPrefs.getInt("spen_btnmode", 0);
        }
        return 0;
    }

    public final void setButtonMode(int v) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences sharedPreferencesPrefs = prefs();
        if (sharedPreferencesPrefs == null || (editorEdit = sharedPreferencesPrefs.edit()) == null || (editorPutInt = editorEdit.putInt("spen_btnmode", v)) == null) {
            return;
        }
        editorPutInt.apply();
    }

    public final boolean sdkPresent() {
        try {
            Class.forName("com.samsung.android.sdk.penremote.SpenRemote");
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public final void recenter() {
        yaw = 0.0f;
        pitch = 0.0f;
    }

    public final void init(Application a) {
        Intrinsics.checkNotNullParameter(a, "a");
        app = a;
        try {
            a.registerReceiver(new AnonymousClass1(), new IntentFilter("com.samsung.pen.INSERT"));
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: com.stormvr.app.SPenBridge$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: SPenBridge.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/stormvr/app/SPenBridge$init$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "c", "Landroid/content/Context;", "i", "Landroid/content/Intent;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends BroadcastReceiver {
        AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context c, Intent i) {
            SPenBridge sPenBridge = SPenBridge.INSTANCE;
            SPenBridge.activeUntil = SystemClock.elapsedRealtime() + SPenBridge.IDLE_MS;
            if (SPenBridge.foreground) {
                SPenBridge.main.removeCallbacks(SPenBridge.retry);
                SPenBridge.main.postDelayed(new Runnable() { // from class: com.stormvr.app.SPenBridge$init$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SPenBridge.AnonymousClass1.onReceive$lambda$0();
                    }
                }, 500L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onReceive$lambda$0() {
            SPenBridge.INSTANCE.disconnectQuiet();
            SPenBridge.INSTANCE.tryConnect();
        }
    }

    public final void onForeground(boolean fg) {
        foreground = fg;
        if (fg) {
            tryConnect();
        } else {
            main.removeCallbacks(retry);
            disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retry$lambda$0() {
        INSTANCE.tryConnect();
    }

    public final void tryConnect() {
        Context a = app;
        if (a == null) {
            return;
        }
        Context context = activity;
        Context ctx = context != null ? context : a;
        if (!foreground || !getEnabled() || connected || connecting) {
            return;
        }
        if (!sdkPresent()) {
            status = "";
            return;
        }
        connecting = true;
        try {
            Class<?> cls = Class.forName("com.samsung.android.sdk.penremote.SpenRemote");
            Object r = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            remote = r;
            Object objInvoke = cls.getMethod("isConnected", new Class[0]).invoke(r, new Object[0]);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) objInvoke).booleanValue()) {
                try {
                    cls.getMethod("disconnect", Context.class).invoke(r, a);
                } catch (Throwable th) {
                }
            }
            Class<?> cls2 = Class.forName("com.samsung.android.sdk.penremote.SpenRemote$ConnectionResultCallback");
            Object cb = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: com.stormvr.app.SPenBridge$$ExternalSyntheticLambda1
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return SPenBridge.tryConnect$lambda$3(obj, method, objArr);
                }
            });
            cls.getMethod("connect", Context.class, cls2).invoke(r, ctx, cb);
            status = "S Pen: conectando...";
            main.postDelayed(new Runnable() { // from class: com.stormvr.app.SPenBridge$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    SPenBridge.tryConnect$lambda$4();
                }
            }, 7000L);
        } catch (Throwable t) {
            connecting = false;
            lastError = describe(t);
            status = "S Pen: indisponível — " + lastError;
            if (!foreground || !getEnabled()) {
                return;
            }
            main.postDelayed(retry, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object tryConnect$lambda$3(Object obj, Method m, final Object[] args) {
        String name = m.getName();
        if (name == null) {
            return null;
        }
        switch (name.hashCode()) {
            case -1776922004:
                if (name.equals("toString")) {
                    return "StormVR-SPenCallback";
                }
                return null;
            case -1295482945:
                return !name.equals("equals") ? null : false;
            case -530890460:
                if (!name.equals("onSuccess")) {
                    return null;
                }
                main.post(new Runnable() { // from class: com.stormvr.app.SPenBridge$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        SPenBridge.tryConnect$lambda$3$lambda$1(args);
                    }
                });
                return null;
            case 147696667:
                return !name.equals("hashCode") ? null : 0;
            case 249705131:
                if (!name.equals("onFailure")) {
                    return null;
                }
                main.post(new Runnable() { // from class: com.stormvr.app.SPenBridge$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        SPenBridge.tryConnect$lambda$3$lambda$2(args);
                    }
                });
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryConnect$lambda$3$lambda$1(Object[] $args) {
        SPenBridge sPenBridge = INSTANCE;
        Intrinsics.checkNotNull($args);
        sPenBridge.onConnected($args[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryConnect$lambda$3$lambda$2(Object[] $args) {
        SPenBridge sPenBridge = INSTANCE;
        Object orNull = $args != null ? ArraysKt.getOrNull($args, 0) : null;
        Integer num = orNull instanceof Integer ? (Integer) orNull : null;
        sPenBridge.onFail(num != null ? num.intValue() : -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryConnect$lambda$4() {
        if (!connecting || connected) {
            return;
        }
        connecting = false;
        status = "S Pen: o SDK não respondeu (a caneta está FORA do celular?)";
        main.postDelayed(retry, 3000L);
    }

    private final String describe(Throwable t) {
        String str;
        Throwable r = t;
        while (r.getCause() != null && r.getCause() != r) {
            Throwable cause = r.getCause();
            Intrinsics.checkNotNull(cause);
            r = cause;
        }
        StackTraceElement[] stackTrace = r.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        StackTraceElement st = (StackTraceElement) ArraysKt.firstOrNull(stackTrace);
        String simpleName = r.getClass().getSimpleName();
        String message = r.getMessage();
        String str2 = "";
        if (message == null || StringsKt.isBlank(message)) {
            str = "";
        } else {
            str = ": " + r.getMessage();
        }
        if (st != null) {
            String className = st.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            str2 = " @" + KtDefaults.substringAfterLast(className, '.', (String) null, 2, (Object) null) + "." + st.getMethodName();
        }
        return simpleName + str + str2;
    }

    private final void onFail(int code) {
        connecting = false;
        connected = false;
        status = "S Pen: sem conexao (erro " + code + ") - tentando de novo";
        if (!foreground || !getEnabled() || code == 0) {
            return;
        }
        main.postDelayed(retry, 4000L);
    }

    private final Object listener(Class<?> lc, final Function1<Object, Unit> h) {
        Object objNewProxyInstance = Proxy.newProxyInstance(lc.getClassLoader(), new Class[]{lc}, new InvocationHandler() { // from class: com.stormvr.app.SPenBridge$$ExternalSyntheticLambda0
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return SPenBridge.listener$lambda$5(h, obj, method, objArr);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objNewProxyInstance, "newProxyInstance(...)");
        return objNewProxyInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object listener$lambda$5(Function1 h, Object obj, Method m, Object[] args) {
        Intrinsics.checkNotNullParameter(h, "$h");
        String name = m.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return "StormVR-SPenListener";
                    }
                    break;
                case -1295482945:
                    if (name.equals("equals")) {
                        return false;
                    }
                    break;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return 0;
                    }
                    break;
            }
        }
        try {
            h.invoke(args != null ? ArraysKt.getOrNull(args, 0) : null);
        } catch (Throwable th) {
        }
        return null;
    }

    private final void onConnected(Object mgr) {
        connecting = false;
        if (mgr == null) {
            status = "S Pen: sem gerenciador";
            return;
        }
        try {
            manager = mgr;
            Class<?> cls = Class.forName("com.samsung.android.sdk.penremote.SpenUnitManager");
            Class<?> cls2 = Class.forName("com.samsung.android.sdk.penremote.SpenUnit");
            Class<?> cls3 = Class.forName("com.samsung.android.sdk.penremote.SpenEventListener");
            Method getUnit = cls.getMethod("getUnit", Integer.TYPE);
            Method reg = cls.getMethod("registerSpenEventListener", cls3, cls2);
            unitBtn = getUnit.invoke(mgr, Integer.valueOf(cls2.getField("TYPE_BUTTON").getInt(null)));
            unitAir = getUnit.invoke(mgr, Integer.valueOf(cls2.getField("TYPE_AIR_MOTION").getInt(null)));
            Class<?> cls4 = Class.forName("com.samsung.android.sdk.penremote.ButtonEvent");
            Class<?> cls5 = Class.forName("com.samsung.android.sdk.penremote.AirMotionEvent");
            Class<?> cls6 = Class.forName("com.samsung.android.sdk.penremote.SpenEvent");
            final Constructor<?> constructor = cls4.getConstructor(cls6);
            final Constructor<?> constructor2 = cls5.getConstructor(cls6);
            final Method bAct = cls4.getMethod("getAction", new Class[0]);
            final int down = cls4.getField("ACTION_DOWN").getInt(null);
            final Method dxM = cls5.getMethod("getDeltaX", new Class[0]);
            final Method dyM = cls5.getMethod("getDeltaY", new Class[0]);
            if (unitBtn != null) {
                Intrinsics.checkNotNull(cls3);
                reg.invoke(mgr, listener(cls3, new Function1<Object, Unit>() { // from class: com.stormvr.app.SPenBridge.onConnected.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Object p1) {
                        try {
                            invoke2(p1);
                        } catch (ReflectiveOperationException e) {
                            throw KtDefaults.sneaky(e);
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object ev) throws IllegalAccessException, InvocationTargetException {
                        try {
                            SPenBridge sPenBridge = SPenBridge.INSTANCE;
                            Object objInvoke = bAct.invoke(constructor.newInstance(ev), new Object[0]);
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                            sPenBridge.onButton(((Integer) objInvoke).intValue() == down);
                        } catch (InstantiationException e) {
                            throw KtDefaults.sneaky(e);
                        }
                    }
                }), unitBtn);
            }
            if (unitAir != null) {
                Intrinsics.checkNotNull(cls3);
                reg.invoke(mgr, listener(cls3, new Function1<Object, Unit>() { // from class: com.stormvr.app.SPenBridge.onConnected.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Object p1) {
                        try {
                            invoke2(p1);
                        } catch (ReflectiveOperationException e) {
                            throw KtDefaults.sneaky(e);
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object ev) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                        Object o = constructor2.newInstance(ev);
                        SPenBridge sPenBridge = SPenBridge.INSTANCE;
                        Object objInvoke = dxM.invoke(o, new Object[0]);
                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) objInvoke).floatValue();
                        Object objInvoke2 = dyM.invoke(o, new Object[0]);
                        Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Float");
                        sPenBridge.onMotion(fFloatValue, ((Float) objInvoke2).floatValue());
                    }
                }), unitAir);
            }
            connected = true;
            yaw = 0.0f;
            pitch = 0.0f;
            activeUntil = SystemClock.elapsedRealtime() + IDLE_MS;
            status = "S Pen: conectada (botao lateral = trigger)";
            startSender();
        } catch (Throwable t) {
            connected = false;
            lastError = describe(t);
            status = "S Pen: falha ao ligar os sensores — " + lastError;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onButton(boolean down) {
        evButton++;
        long now = SystemClock.elapsedRealtime();
        activeUntil = IDLE_MS + now;
        if (getButtonMode() == 0) {
            btnDown = down;
        } else if (down) {
            downAt = now;
        } else if (now - downAt < 350) {
            pulseUntil = 160 + now;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMotion(float dx, float dy) {
        evMotion++;
        activeUntil = SystemClock.elapsedRealtime() + IDLE_MS;
        float k = getGain() * 22.0f;
        float y = yaw - (dx * k);
        while (y > 180.0f) {
            y -= 360.0f;
        }
        while (y < -180.0f) {
            y += 360.0f;
        }
        yaw = y;
        pitch = RangesKt.coerceIn(pitch + (dy * k), -85.0f, 85.0f);
    }

    private final void startSender() {
        if (sending) {
            return;
        }
        sending = true;
        Thread t = new Thread(new Runnable() { // from class: com.stormvr.app.SPenBridge$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                SPenBridge.startSender$lambda$6();
            }
        }, "StormVR-SPenSender");
        t.setDaemon(true);
        sender = t;
        t.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSender$lambda$6() {
        while (sending && connected) {
            long now = SystemClock.elapsedRealtime();
            if (now < activeUntil) {
                boolean trig = btnDown || now < pulseUntil;
                int bits = trig ? 2 : 0;
                boolean left = INSTANCE.isLeft();
                Boolean h = ControllerHub.INSTANCE.submit("spen", left, bits, 0.0f, 0.0f, 0.0f, pitch, yaw, "S Pen");
                BtForward.INSTANCE.onBle(h != null ? h.booleanValue() : left, bits, 0.0f, 0.0f, 0.0f, pitch, yaw, (896 & 128) != 0 ? null : null, (896 & 256) != 0 ? 0 : 0, (896 & 512) != 0 ? -1 : 0);
                INSTANCE.sendDirect(left, bits);
            }
            try {
                Thread.sleep(11L);
            } catch (InterruptedException e) {
            }
        }
        sending = false;
    }

    private final void sendDirect(boolean left, int bits) {
        int i;
        SharedPreferences p = prefs();
        if (p == null) {
            return;
        }
        LinkedHashSet ips = new LinkedHashSet();
        String string = p.getString("pc", "");
        if (string == null) {
            string = "";
        }
        String string2 = p.getString("hmd", "");
        Iterable $this$map$iv = KtDefaults.split((CharSequence) (string + "," + (string2 != null ? string2 : "")), new char[]{',', ';', ' '}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            if ((((String) element$iv$iv).length() <= 0 ? 0 : 1) != 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List<String> all = (List) destination$iv$iv2;
        for (String ip : all) {
            if (!BtForward.INSTANCE.getEnabled() || !Intrinsics.areEqual(StringsKt.trim((CharSequence) BtForward.INSTANCE.getHost()).toString(), ip)) {
                ips.add(ip);
            }
        }
        if (ips.isEmpty()) {
            return;
        }
        try {
            DatagramSocket it2 = sock;
            if (it2 == null) {
                it2 = new DatagramSocket();
                it2.setTrafficClass(16);
                sock = it2;
            }
            if (!left) {
                i = 0;
            }
            int i2 = i;
            ByteBuffer buf = ByteBuffer.allocate(42).order(ByteOrder.LITTLE_ENDIAN);
            buf.putInt(ControllerUdp.MAGIC);
            int[] iArr = seqUdp;
            int i3 = iArr[i2];
            iArr[i2] = i3 + 1;
            buf.putShort((short) (i3 & 65535));
            buf.putShort((short) (bits & 65535));
            buf.putShort((short) 2048);
            buf.putShort((short) 2048);
            buf.putFloat(0.0f);
            buf.putFloat(pitch);
            buf.putFloat(yaw);
            buf.putFloat(0.0f);
            buf.putFloat(0.0f);
            buf.putFloat(0.0f);
            buf.putInt((int) SystemClock.elapsedRealtime());
            buf.put((byte) 0);
            buf.put((byte) (4 | (left ? 8 : 0)));
            Iterator it3 = ips.iterator();
            while (it3.hasNext()) {
                it2.send(new DatagramPacket(buf.array(), 42, InetAddress.getByName((String) it3.next()), left ? ControllerUdp.PORT_LEFT : ControllerUdp.PORT));
            }
        } catch (Throwable t) {
            lastError = "UDP: " + describe(t);
            try {
                DatagramSocket datagramSocket = sock;
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
            } catch (Throwable th) {
            }
            sock = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0051 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #0 {all -> 0x006b, blocks: (B:6:0x0010, B:8:0x0014, B:10:0x002f, B:16:0x003d, B:17:0x003f, B:23:0x004d, B:25:0x0051, B:20:0x0044, B:13:0x0034), top: B:30:0x0010, inners: #1, #2 }] */
    public final void disconnectQuiet() {
        sending = false;
        Thread thread = sender;
        if (thread != null) {
            thread.interrupt();
        }
        sender = null;
        Application a = app;
        try {
            Object r = remote;
            if (r != null) {
                Method un = Class.forName("com.samsung.android.sdk.penremote.SpenUnitManager").getMethod("unregisterSpenEventListener", Class.forName("com.samsung.android.sdk.penremote.SpenUnit"));
                Object m = manager;
                if (m != null) {
                    Object it = unitBtn;
                    if (it != null) {
                        try {
                            un.invoke(m, it);
                        } catch (Throwable th) {
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    Object it2 = unitAir;
                    if (it2 != null) {
                        try {
                            un.invoke(m, it2);
                        } catch (Throwable th2) {
                            Unit unit2 = Unit.INSTANCE;
                        }
                        if (a != null) {
                            Class.forName("com.samsung.android.sdk.penremote.SpenRemote").getMethod("disconnect", Context.class).invoke(r, a);
                        }
                    } else if (a != null) {
                        Class.forName("com.samsung.android.sdk.penremote.SpenRemote").getMethod("disconnect", Context.class).invoke(r, a);
                    }
                } else if (a != null) {
                    Class.forName("com.samsung.android.sdk.penremote.SpenRemote").getMethod("disconnect", Context.class).invoke(r, a);
                }
            }
        } catch (Throwable th3) {
        }
        manager = null;
        unitBtn = null;
        unitAir = null;
        connected = false;
        connecting = false;
        btnDown = false;
        ControllerHub.INSTANCE.release("spen");
    }

    public final void disconnect() {
        disconnectQuiet();
        status = getEnabled() ? "S Pen: aguardando o WaterVR ficar aberto" : "S Pen: desligada";
    }
}
