package com.stormvr.app.shizuku;

import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: PrivilegedOps.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ,\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000fJ2\u0010\u0011\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\b\b\u0002\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000fJ\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\bR\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0018"}, d2 = {"Lcom/stormvr/app/shizuku/PrivilegedOps;", "", "()V", "available", "", "getAvailable", "()Z", "modeName", "", "run", "", "command", "timeoutMs", "", "onResult", "Lkotlin/Function1;", "Lcom/stormvr/app/shizuku/ShellResult;", "runAll", "commands", "", "runBlocking", "uid", "", "whyNot", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PrivilegedOps {
    public static final PrivilegedOps INSTANCE = new PrivilegedOps();

    private PrivilegedOps() {
    }

    public final boolean getAvailable() {
        return ShizukuManager.INSTANCE.isReady();
    }

    public final String whyNot() {
        return ShizukuManager.INSTANCE.notReadyMessage();
    }

    public static /* synthetic */ void run$default(PrivilegedOps privilegedOps, String str, long j, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 15000;
        }
        privilegedOps.run(str, j, function1);
    }

    public final void run(String command, long timeoutMs, Function1<? super ShellResult, Unit> onResult) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        ShizukuManager.INSTANCE.exec(command, timeoutMs, onResult);
    }

    public static /* synthetic */ ShellResult runBlocking$default(PrivilegedOps privilegedOps, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 15000;
        }
        return privilegedOps.runBlocking(str, j);
    }

    public final ShellResult runBlocking(String command, long timeoutMs) {
        Intrinsics.checkNotNullParameter(command, "command");
        return ShizukuManager.INSTANCE.execBlocking(command, timeoutMs);
    }

    public static /* synthetic */ void runAll$default(PrivilegedOps privilegedOps, List list, long j, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 15000;
        }
        privilegedOps.runAll(list, j, function1);
    }

    public final void runAll(final List<String> commands, final long timeoutMs, final Function1<? super ShellResult, Unit> onResult) {
        Intrinsics.checkNotNullParameter(commands, "commands");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (!getAvailable()) {
            onResult.invoke(new ShellResult(-1, "", "", whyNot()));
            return;
        }
        Thread $this$runAll_u24lambda_u242 = new Thread(new Runnable() { // from class: com.stormvr.app.shizuku.PrivilegedOps$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PrivilegedOps.runAll$lambda$1(commands, timeoutMs, onResult);
            }
        });
        $this$runAll_u24lambda_u242.setDaemon(true);
        $this$runAll_u24lambda_u242.setName("stormvr-privileged");
        $this$runAll_u24lambda_u242.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.stormvr.app.shizuku.ShellResult] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, com.stormvr.app.shizuku.ShellResult] */
    public static final void runAll$lambda$1(List commands, long $timeoutMs, final Function1 onResult) {
        Intrinsics.checkNotNullParameter(commands, "$commands");
        Intrinsics.checkNotNullParameter(onResult, "$onResult");
        final Ref.ObjectRef last = new Ref.ObjectRef();
        last.element = new ShellResult(0, "", "", null, 8, null);
        Iterator it = commands.iterator();
        while (it.hasNext()) {
            String c = (String) it.next();
            last.element = INSTANCE.runBlocking(c, $timeoutMs);
            if (!((ShellResult) last.element).getOk()) {
                break;
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.stormvr.app.shizuku.PrivilegedOps$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PrivilegedOps.runAll$lambda$1$lambda$0(onResult, last);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runAll$lambda$1$lambda$0(Function1 onResult, Ref.ObjectRef last) {
        Intrinsics.checkNotNullParameter(onResult, "$onResult");
        Intrinsics.checkNotNullParameter(last, "$last");
        onResult.invoke(last.element);
    }

    public final String modeName() {
        return ShizukuManager.INSTANCE.getInfo().getModeName();
    }

    public final int uid() {
        return ShizukuManager.INSTANCE.getInfo().getServerUid();
    }
}
