package com.stormvr.app.shizuku;

import com.stormvr.app.util.KtDefaults;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import rikka.shizuku.Shizuku;

/* JADX INFO: compiled from: ShizukuShell.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\n\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0018\u001a\u00020\u0012J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u001bJ5\u0010\u001c\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00120!¢\u0006\u0002\u0010#J!\u0010$\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\u0012J\u001c\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0006\u0010+\u001a\u00020\bJ\u0006\u0010,\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/stormvr/app/shizuku/ShizukuShell;", "", "()V", "SERVICE_VERSION", "", "args", "Lrikka/shizuku/Shizuku$UserServiceArgs;", "binding", "", "conn", "com/stormvr/app/shizuku/ShizukuShell$conn$1", "Lcom/stormvr/app/shizuku/ShizukuShell$conn$1;", "latch", "Ljava/util/concurrent/CountDownLatch;", "main", "Landroid/os/Handler;", "onStateChanged", "Lkotlin/Function0;", "", "pool", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "service", "Lcom/stormvr/app/shizuku/IShellService;", "bind", "connect", "timeoutMs", "", "exec", "argv", "", "", "cb", "Lkotlin/Function1;", "Lcom/stormvr/app/shizuku/ShellResult;", "([Ljava/lang/String;JLkotlin/jvm/functions/Function1;)V", "execBlocking", "([Ljava/lang/String;J)Lcom/stormvr/app/shizuku/ShellResult;", "forget", "init", "ctx", "Landroid/content/Context;", "changed", "isReady", "unbind", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShizukuShell {
    private static final int SERVICE_VERSION = 1;
    private static Shizuku.UserServiceArgs args;
    static volatile boolean binding;
    static volatile CountDownLatch latch;
    static Function0<Unit> onStateChanged;
    static volatile IShellService service;
    public static final ShizukuShell INSTANCE = new ShizukuShell();
    static final Handler main = new Handler(Looper.getMainLooper());
    private static final ExecutorService pool = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.stormvr.app.shizuku.ShizukuShell$$ExternalSyntheticLambda2
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return ShizukuShell.pool$lambda$1(runnable);
        }
    });
    private static final ShizukuShell$conn$1 conn = new ShizukuShell$conn$1();

    private ShizukuShell() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread pool$lambda$1(Runnable r) {
        Thread $this$pool_u24lambda_u241_u24lambda_u240 = new Thread(r, "stormvr-shizuku-shell");
        $this$pool_u24lambda_u241_u24lambda_u240.setDaemon(true);
        return $this$pool_u24lambda_u241_u24lambda_u240;
    }

    public final void init(Context ctx, Function0<Unit> changed) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(changed, "changed");
        onStateChanged = changed;
        args = new Shizuku.UserServiceArgs(new ComponentName(ctx.getPackageName(), ShizukuShellService.class.getName())).daemon(false).processNameSuffix("shell").debuggable(false).version(1);
    }

    public final boolean isReady() {
        IBinder iBinderAsBinder;
        try {
            IShellService iShellService = service;
            return (iShellService == null || (iBinderAsBinder = iShellService.asBinder()) == null || !iBinderAsBinder.pingBinder()) ? false : true;
        } catch (Throwable th) {
            return false;
        }
    }

    public final synchronized void bind() {
        if (!isReady() && !binding) {
            Shizuku.UserServiceArgs a = args;
            if (a == null) {
                return;
            }
            try {
                binding = true;
                latch = new CountDownLatch(1);
                Shizuku.bindUserService(a, conn);
            } catch (Throwable th) {
                binding = false;
            }
        }
    }

    public final synchronized void unbind() {
        Shizuku.UserServiceArgs a = args;
        if (a != null) {
            try {
                Shizuku.unbindUserService(a, conn, true);
            } catch (Throwable th) {
            }
        }
        service = null;
        binding = false;
        CountDownLatch countDownLatch = latch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final void forget() {
        service = null;
        binding = false;
        CountDownLatch countDownLatch = latch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final IShellService connect(long timeoutMs) throws InterruptedException {
        if (!isReady()) {
            bind();
            CountDownLatch countDownLatch = latch;
            if (countDownLatch != null) {
                countDownLatch.await(timeoutMs, TimeUnit.MILLISECONDS);
            }
        }
        if (isReady()) {
            return service;
        }
        return null;
    }

    public final void exec(final String[] argv, final long timeoutMs, final Function1<? super ShellResult, Unit> cb) {
        Intrinsics.checkNotNullParameter(argv, "argv");
        Intrinsics.checkNotNullParameter(cb, "cb");
        pool.execute(new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuShell$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ShizukuShell.exec$lambda$3(argv, timeoutMs, cb);
                } catch (InterruptedException e) {
                    throw KtDefaults.sneaky(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exec$lambda$3(String[] argv, long $timeoutMs, final Function1 cb) throws InterruptedException {
        Intrinsics.checkNotNullParameter(argv, "$argv");
        Intrinsics.checkNotNullParameter(cb, "$cb");
        final ShellResult r = INSTANCE.execBlocking(argv, $timeoutMs);
        main.post(new Runnable() { // from class: com.stormvr.app.shizuku.ShizukuShell$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ShizukuShell.exec$lambda$3$lambda$2(cb, r);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exec$lambda$3$lambda$2(Function1 cb, ShellResult r) {
        Intrinsics.checkNotNullParameter(cb, "$cb");
        Intrinsics.checkNotNullParameter(r, "$r");
        cb.invoke(r);
    }

    public final ShellResult execBlocking(String[] argv, long timeoutMs) throws InterruptedException {
        ShellResult shellResult;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(argv, "argv");
        if (!isReady()) {
            bind();
            CountDownLatch countDownLatch = latch;
            if (countDownLatch != null) {
                countDownLatch.await(8L, TimeUnit.SECONDS);
            }
        }
        IShellService s = service;
        if (s == null) {
            return new ShellResult(-1, "", "", "O processo privilegiado do Shizuku não abriu (tente \"Verificar novamente\").");
        }
        try {
            String[] o = s.exec(argv, timeoutMs);
            Intrinsics.checkNotNull(o);
            String str = (String) ArraysKt.getOrNull(o, 0);
            int iIntValue = (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? -1 : intOrNull.intValue();
            String str2 = (String) ArraysKt.getOrNull(o, 1);
            String str3 = str2 == null ? "" : str2;
            String str4 = (String) ArraysKt.getOrNull(o, 2);
            shellResult = new ShellResult(iIntValue, str3, str4 == null ? "" : str4, null, 8, null);
        } catch (Throwable t) {
            service = null;
            String message = t.getMessage();
            if (message == null) {
                message = t.getClass().getSimpleName();
            }
            shellResult = new ShellResult(-1, "", "", "Falha de comunicação com o Shizuku: " + message);
        }
        return shellResult;
    }
}
