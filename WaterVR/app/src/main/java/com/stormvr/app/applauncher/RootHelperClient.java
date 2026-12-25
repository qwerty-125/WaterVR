package com.stormvr.app.applauncher;

import com.stormvr.app.util.KtDefaults;

import android.os.SystemClock;
import android.util.Log;
import com.stormvr.app.shizuku.IShellService;
import com.stormvr.app.shizuku.ShizukuManager;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RootHelperClient.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 +2\u00020\u0001:\u0001+B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003J \u0010 \u001a\u0004\u0018\u00010\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u0006J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u0016H\u0002J\b\u0010&\u001a\u00020\u001eH\u0002J\n\u0010'\u001a\u0004\u0018\u00010\u0003H\u0002J\n\u0010(\u001a\u0004\u0018\u00010\u0003H\u0002J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00060\bj\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000f¨\u0006,"}, d2 = {"Lcom/stormvr/app/applauncher/RootHelperClient;", "", "apkPath", "", "(Ljava/lang/String;)V", "alive", "", "errText", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "<set-?>", "info", "getInfo", "()Ljava/lang/String;", "isAlive", "()Z", "outQ", "Ljava/util/concurrent/LinkedBlockingQueue;", "proc", "Ljava/lang/Process;", "replies", "shizuku", "Lcom/stormvr/app/shizuku/IShellService;", "usingShizuku", "getUsingShizuku", "awaitReply", "prefix", "timeoutMs", "", "close", "", "ensureStarted", "request", "line", "send", "droppable", "shizukuLoop", "svc", "shutdownProcess", "startRoot", "startShizuku", "writerLoop", "p", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RootHelperClient {
    private static final String TAG = "StormVR/AppLauncher";
    private volatile boolean alive;
    private final String apkPath;
    private final StringBuilder errText;
    private volatile String info;
    private final LinkedBlockingQueue<String> outQ;
    private Process proc;
    private final LinkedBlockingQueue<String> replies;
    private IShellService shizuku;

    public RootHelperClient(String apkPath) {
        Intrinsics.checkNotNullParameter(apkPath, "apkPath");
        this.apkPath = apkPath;
        this.replies = new LinkedBlockingQueue<>();
        this.outQ = new LinkedBlockingQueue<>();
        this.errText = new StringBuilder();
        this.info = "";
    }

    public final boolean getUsingShizuku() {
        return this.shizuku != null;
    }

    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: isAlive, reason: from getter */
    public final boolean getAlive() {
        return this.alive;
    }

    public final synchronized String ensureStarted() {
        if (this.alive) {
            return null;
        }
        String rootErr = startRoot();
        if (rootErr == null) {
            return null;
        }
        String sErr = startShizuku();
        if (sErr == null) {
            return null;
        }
        return rootErr + " | Shizuku: " + sErr;
    }

    private final String startShizuku() {
        if (!ShizukuManager.INSTANCE.isReady()) {
            return ShizukuManager.INSTANCE.notReadyMessage() + " (abra Configurações › Shizuku)";
        }
        final IShellService svc = ShizukuManager.INSTANCE.privilegedService(10000L);
        if (svc == null) {
            return "o processo privilegiado do Shizuku não abriu";
        }
        try {
            String ready = svc.helper("READY?");
            String str = ready;
            if (str == null || str.length() == 0) {
                return "o helper dentro do Shizuku não respondeu";
            }
            Intrinsics.checkNotNull(ready);
            if (!KtDefaults.startsWith(ready, "READY", false, 2, (Object) null)) {
                return "o helper dentro do Shizuku não respondeu";
            }
            this.replies.clear();
            this.outQ.clear();
            this.shizuku = svc;
            this.info = KtDefaults.replace(ready, "READY", "READY(Shizuku)", false, 4, (Object) null);
            this.alive = true;
            ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "AppLauncher-shizuku-in", (21 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.RootHelperClient.startShizuku.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    RootHelperClient.this.shizukuLoop(svc);
                }
            });
            return null;
        } catch (Throwable t) {
            return "falha ao falar com o Shizuku: " + t.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shizukuLoop(IShellService svc) {
        while (true) {
            try {
                String l = this.outQ.take();
                if (Intrinsics.areEqual(l, "QUIT")) {
                    break;
                }
                Intrinsics.checkNotNull(l);
                String first = KtDefaults.substringBefore(l, ' ', (String) null, 2, (Object) null);
                if (Intrinsics.areEqual(first, "T") || Intrinsics.areEqual(first, "K")) {
                    svc.helperSend(l);
                } else {
                    String r = svc.helper(l);
                    String str = r;
                    if (!(str == null || str.length() == 0)) {
                        this.replies.offer(r);
                    }
                }
            } catch (Throwable t) {
                Log.w(TAG, "Shizuku helper caiu: " + t.getMessage());
            break;
            }
        }
        this.alive = false;
        this.shizuku = null;
    }

    private final String startRoot() {
        shutdownProcess();
        this.replies.clear();
        this.outQ.clear();
        this.errText.setLength(0);
        try {
            final Process p = Runtime.getRuntime().exec("su");
            this.proc = p;
            final LinkedBlockingQueue ready = new LinkedBlockingQueue();
            ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "AppLauncher-root-out", (21 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.RootHelperClient.startRoot.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(p.getInputStream(), "UTF-8"));
                        LinkedBlockingQueue<String> linkedBlockingQueue = ready;
                        RootHelperClient rootHelperClient = RootHelperClient.this;
                        try {
                            BufferedReader r = bufferedReader;
                            while (true) {
                                String l = r.readLine();
                                if (l == null) {
                                    break;
                                }
                                Intrinsics.checkNotNull(l);
                                if (KtDefaults.startsWith(l, "READY", false, 2, (Object) null)) {
                                    linkedBlockingQueue.offer(l);
                                } else if (KtDefaults.startsWith(l, "EVT", false, 2, (Object) null)) {
                                    Log.i(RootHelperClient.TAG, "helper: " + l);
                                } else {
                                    rootHelperClient.replies.offer(l);
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(bufferedReader, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                    }
                    RootHelperClient.this.alive = false;
                }
            });
            ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "AppLauncher-root-err", (21 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.RootHelperClient.startRoot.2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(p.getErrorStream(), "UTF-8"));
                        RootHelperClient rootHelperClient = RootHelperClient.this;
                        try {
                            BufferedReader r = bufferedReader;
                            while (true) {
                                String l = r.readLine();
                                if (l == null) {
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(bufferedReader, null);
                                    return;
                                } else {
                                    Intrinsics.checkNotNull(l);
                                    Log.w(RootHelperClient.TAG, "helper stderr: " + l);
                                    if (rootHelperClient.errText.length() < 600) {
                                        rootHelperClient.errText.append(l).append(' ');
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                    }
                }
            });
            try {
                OutputStream os = p.getOutputStream();
                byte[] bytes = ("CLASSPATH='" + this.apkPath + "' exec /system/bin/app_process /system/bin --nice-name=stormvr-helper com.stormvr.app.applauncher.RootHelper\n").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                os.write(bytes);
                os.flush();
                String line = (String) ready.poll(25L, TimeUnit.SECONDS);
                if (line == null) {
                    String string = this.errText.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String why = StringsKt.trim((CharSequence) string).toString();
                    shutdownProcess();
                    return "o helper root não respondeu em 25 s (root negado, su sem suporte a stdin ou app_process bloqueado)" + (why.length() > 0 ? ": " + why : "");
                }
                this.info = line;
                this.alive = true;
                ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "AppLauncher-root-in", (21 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.RootHelperClient.startRoot.3
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        RootHelperClient rootHelperClient = RootHelperClient.this;
                        Process p2 = p;
                        Intrinsics.checkNotNullExpressionValue(p2, "$p");
                        rootHelperClient.writerLoop(p2);
                    }
                });
                return null;
            } catch (Throwable t) {
                shutdownProcess();
                return "não consegui falar com o su (" + t.getMessage() + ")";
            }
        } catch (Throwable t2) {
            return "su não encontrado (" + t2.getMessage() + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writerLoop(Process p) {
        String l;
        try {
            OutputStream os = p.getOutputStream();
            do {
                l = this.outQ.take();
                byte[] bytes = (l + "\n").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                os.write(bytes);
                if (this.outQ.isEmpty()) {
                    os.flush();
                }
            } while (!Intrinsics.areEqual(l, "QUIT"));
        } catch (Throwable th) {
        }
    }

    public static /* synthetic */ void send$default(RootHelperClient rootHelperClient, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        rootHelperClient.send(str, z);
    }

    public final void send(String line, boolean droppable) {
        Intrinsics.checkNotNullParameter(line, "line");
        if (this.alive) {
            if (!droppable || this.outQ.size() <= 24) {
                this.outQ.offer(line);
            }
        }
    }

    public final String awaitReply(String prefix, long timeoutMs) {
        try {
            String r;
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            long end = SystemClock.uptimeMillis() + timeoutMs;
            while (this.alive) {
                long left = end - SystemClock.uptimeMillis();
                if (left <= 0 || (r = this.replies.poll(left, TimeUnit.MILLISECONDS)) == null) {
                    return null;
                }
                if (KtDefaults.startsWith(r, prefix, false, 2, (Object) null) || KtDefaults.startsWith(r, "ERR", false, 2, (Object) null)) {
                    return r;
                }
            }
            return null;
        } catch (InterruptedException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    public final String request(String line, String prefix, long timeoutMs) {
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!this.alive) {
            return null;
        }
        this.outQ.offer(line);
        return awaitReply(prefix, timeoutMs);
    }

    public final void close() {
        if (this.shizuku != null) {
            if (this.alive) {
                this.outQ.offer("QUIT");
                return;
            }
            return;
        }
        final Process p = this.proc;
        if (p == null) {
            return;
        }
        if (this.alive) {
            this.outQ.offer("QUIT");
        }
        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "AppLauncher-root-reap", (21 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.RootHelperClient.close.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    if (!p.waitFor(6L, TimeUnit.SECONDS)) {
                        p.destroy();
                    }
                } catch (Throwable th) {
                    try {
                        p.destroy();
                    } catch (Throwable th2) {
                    }
                }
            }
        });
        this.proc = null;
    }

    private final void shutdownProcess() {
        this.alive = false;
        try {
            Process process = this.proc;
            if (process != null) {
                process.destroy();
            }
        } catch (Throwable th) {
        }
        this.proc = null;
    }
}
