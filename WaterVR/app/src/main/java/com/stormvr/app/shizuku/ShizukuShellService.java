package com.stormvr.app.shizuku;

import com.stormvr.app.applauncher.RootHelper;
import com.stormvr.app.vrroom.RadialController;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: ShizukuShellService.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u001c\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0002¨\u0006\u0015"}, d2 = {"Lcom/stormvr/app/shizuku/ShizukuShellService;", "Lcom/stormvr/app/shizuku/IShellService$Stub;", "()V", "destroy", "", "exec", "", "", "argv", "timeoutMs", "", "([Ljava/lang/String;J)[Ljava/lang/String;", "helper", "line", "helperSend", "pump", "r", "Ljava/io/Reader;", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShizukuShellService extends IShellService.Stub {
    @Override // com.stormvr.app.shizuku.IShellService
    public void destroy() {
        System.exit(0);
    }

    @Override // com.stormvr.app.shizuku.IShellService
    public String helper(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        String strHandleLine = RootHelper.handleLine(line);
        return strHandleLine == null ? "" : strHandleLine;
    }

    @Override // com.stormvr.app.shizuku.IShellService
    public void helperSend(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        RootHelper.handleLine(line);
    }

    @Override // com.stormvr.app.shizuku.IShellService
    public String[] exec(String[] argv, long timeoutMs) {
        Intrinsics.checkNotNullParameter(argv, "argv");
        try {
            final Process p = new ProcessBuilder(argv).start();
            final StringBuilder out = new StringBuilder();
            final StringBuilder err = new StringBuilder();
            Thread to = new Thread(() -> exec$lambda$1(p, this, out));
            Thread te = new Thread(() -> exec$lambda$3(p, this, err));
            to.start();
            te.start();
            if (!p.waitFor(RangesKt.coerceIn(timeoutMs, 500L, 120000L), TimeUnit.MILLISECONDS)) {
                p.destroyForcibly();
                return new String[]{"-1", out.toString(), "tempo esgotado (" + timeoutMs + " ms)"};
            }
            to.join(1500L);
            te.join(1500L);
            return new String[]{String.valueOf(p.exitValue()), out.toString(), err.toString()};
        } catch (Throwable t) {
            return new String[]{"-1", "", "falha ao executar: " + t.getClass().getSimpleName() + ": " + t.getMessage()};
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exec$lambda$1(Process $p, ShizukuShellService this$0, StringBuilder out) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(out, "$out");
        try {
            InputStream inputStream = $p.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader r = bufferedReader;
                this$0.pump(r, out);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exec$lambda$3(Process $p, ShizukuShellService this$0, StringBuilder err) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(err, "$err");
        try {
            InputStream errorStream = $p.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader r = bufferedReader;
                this$0.pump(r, err);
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
    }

    private final void pump(Reader r, StringBuilder sb) throws IOException {
        char[] buf = new char[4096];
        while (true) {
            int n = r.read(buf);
            if (n >= 0) {
                if (sb.length() < 200000) {
                    sb.append(buf, 0, n);
                }
            } else {
                return;
            }
        }
    }
}
