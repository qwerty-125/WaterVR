package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CrashLog.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/stormvr/app/CrashLog;", "", "()V", "lastSoft", "", "clear", "", "c", "Landroid/content/Context;", "file", "Ljava/io/File;", "install", "app", "Landroid/app/Application;", "last", "", "soft", "where", "e", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CrashLog {
    public static final CrashLog INSTANCE = new CrashLog();
    private static long lastSoft;

    private CrashLog() {
    }

    private final File file(Context c) {
        return new File(c.getFilesDir(), "ultima_falha.txt");
    }

    public final void install(final Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        final Thread.UncaughtExceptionHandler prev = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.stormvr.app.CrashLog$$ExternalSyntheticLambda0
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                CrashLog.install$lambda$0(app, prev, thread, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void install$lambda$0(Application app, Thread.UncaughtExceptionHandler $prev, Thread t, Throwable e) {
        String ver;
        Intrinsics.checkNotNullParameter(app, "$app");
        try {
            StringWriter sw = new StringWriter();
            e.printStackTrace(new PrintWriter(sw));
            try {
                ver = app.getPackageManager().getPackageInfo(app.getPackageName(), 0).versionName;
            } catch (Throwable th) {
                ver = "?";
            }
            KtDefaults.writeText(INSTANCE.file(app), "WaterVR " + ver + "\n" + Build.MANUFACTURER + " " + Build.MODEL + " · Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n" + new Date() + "\nThread: " + t.getName() + "\n\n" + sw, null, 2, null);
        } catch (Throwable th2) {
        }
        if ($prev != null) {
            $prev.uncaughtException(t, e);
        }
    }

    public final void soft(Context c, String where, Throwable e) {
        String ver;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(e, "e");
        long now = System.currentTimeMillis();
        if (now - lastSoft < 3000) {
            return;
        }
        lastSoft = now;
        try {
            File f = file(c);
            if (!f.exists() || KtDefaults.startsWith(KtDefaults.readText(f, null, 1, null), "ERRO NÃO FATAL", false, 2, (Object) null)) {
                StringWriter sw = new StringWriter();
                e.printStackTrace(new PrintWriter(sw));
                try {
                    ver = c.getPackageManager().getPackageInfo(c.getPackageName(), 0).versionName;
                } catch (Throwable th) {
                    ver = "?";
                }
                KtDefaults.writeText(f, "ERRO NÃO FATAL (o app continuou rodando) em " + where + "\nWaterVR " + ver + "\n" + Build.MANUFACTURER + " " + Build.MODEL + " · Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n" + new Date() + "\n\n" + sw, null, 2, null);
            }
        } catch (Throwable th2) {
        }
    }

    public final String last(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            File it = file(c);
            if (!it.exists()) {
                it = null;
            }
            if (it != null) {
                return KtDefaults.readText(it, null, 1, null);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    public final void clear(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            file(c).delete();
        } catch (Throwable th) {
        }
    }
}
