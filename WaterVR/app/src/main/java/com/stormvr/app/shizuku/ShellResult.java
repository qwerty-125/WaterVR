package com.stormvr.app.shizuku;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShizukuState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u001b\u001a\u00020\u0005J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/stormvr/app/shizuku/ShellResult;", "", "exitCode", "", "stdout", "", "stderr", "error", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getExitCode", "()I", "ok", "", "getOk", "()Z", "getStderr", "getStdout", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "text", "toString", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ShellResult {
    private final String error;
    private final int exitCode;
    private final String stderr;
    private final String stdout;

    public static /* synthetic */ ShellResult copy$default(ShellResult shellResult, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = shellResult.exitCode;
        }
        if ((i2 & 2) != 0) {
            str = shellResult.stdout;
        }
        if ((i2 & 4) != 0) {
            str2 = shellResult.stderr;
        }
        if ((i2 & 8) != 0) {
            str3 = shellResult.error;
        }
        return shellResult.copy(i, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getExitCode() {
        return this.exitCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStdout() {
        return this.stdout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStderr() {
        return this.stderr;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final ShellResult copy(int exitCode, String stdout, String stderr, String error) {
        Intrinsics.checkNotNullParameter(stdout, "stdout");
        Intrinsics.checkNotNullParameter(stderr, "stderr");
        return new ShellResult(exitCode, stdout, stderr, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShellResult)) {
            return false;
        }
        ShellResult shellResult = (ShellResult) other;
        return this.exitCode == shellResult.exitCode && Intrinsics.areEqual(this.stdout, shellResult.stdout) && Intrinsics.areEqual(this.stderr, shellResult.stderr) && Intrinsics.areEqual(this.error, shellResult.error);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.exitCode) * 31) + this.stdout.hashCode()) * 31) + this.stderr.hashCode()) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public String toString() {
        return "ShellResult(exitCode=" + this.exitCode + ", stdout=" + this.stdout + ", stderr=" + this.stderr + ", error=" + this.error + ")";
    }

    public ShellResult(int exitCode, String stdout, String stderr, String error) {
        Intrinsics.checkNotNullParameter(stdout, "stdout");
        Intrinsics.checkNotNullParameter(stderr, "stderr");
        this.exitCode = exitCode;
        this.stdout = stdout;
        this.stderr = stderr;
        this.error = error;
    }

    public /* synthetic */ ShellResult(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (i2 & 8) != 0 ? null : str3);
    }





    public final boolean getOk() {
        return this.error == null && this.exitCode == 0;
    }

    public final String text() {
        String str;
        if (this.error != null) {
            return this.error;
        }
        String string = StringsKt.trim((CharSequence) this.stdout).toString();
        if (!StringsKt.isBlank(this.stderr)) {
            str = "\n" + StringsKt.trim((CharSequence) this.stderr).toString();
        } else {
            str = "";
        }
        return StringsKt.trim((CharSequence) (string + str)).toString();
    }
}
