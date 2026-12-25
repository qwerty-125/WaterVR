package com.stormvr.app.shizuku;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShizukuShell.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/stormvr/app/shizuku/ShizukuShell$conn$1", "Landroid/content/ServiceConnection;", "onServiceConnected", "", "name", "Landroid/content/ComponentName;", "binder", "Landroid/os/IBinder;", "onServiceDisconnected", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShizukuShell$conn$1 implements ServiceConnection {
    ShizukuShell$conn$1() {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder binder) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(binder, "binder");
        ShizukuShell shizukuShell = ShizukuShell.INSTANCE;
        ShizukuShell.service = binder.pingBinder() ? IShellService.Stub.asInterface(binder) : null;
        ShizukuShell shizukuShell2 = ShizukuShell.INSTANCE;
        ShizukuShell.binding = false;
        CountDownLatch countDownLatch = ShizukuShell.latch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        ShizukuShell.main.post(new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuShell$conn$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuShell$conn$1.onServiceConnected$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onServiceConnected$lambda$0() {
        Function0 function0 = ShizukuShell.onStateChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ShizukuShell shizukuShell = ShizukuShell.INSTANCE;
        ShizukuShell.service = null;
        ShizukuShell shizukuShell2 = ShizukuShell.INSTANCE;
        ShizukuShell.binding = false;
        ShizukuShell.main.post(new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuShell$conn$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuShell$conn$1.onServiceDisconnected$lambda$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onServiceDisconnected$lambda$1() {
        Function0 function0 = ShizukuShell.onStateChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
