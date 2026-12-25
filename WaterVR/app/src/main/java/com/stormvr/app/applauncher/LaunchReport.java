package com.stormvr.app.applauncher;

import com.stormvr.app.util.KtDefaults;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaunchReport.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/stormvr/app/applauncher/LaunchReport;", "", "()V", "lines", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "verdict", "Lcom/stormvr/app/applauncher/Verdict;", "getVerdict", "()Lcom/stormvr/app/applauncher/Verdict;", "setVerdict", "(Lcom/stormvr/app/applauncher/Verdict;)V", "add", "", "line", "text", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LaunchReport {
    private final ArrayList<String> lines = new ArrayList<>();
    private Verdict verdict;

    public final Verdict getVerdict() {
        return this.verdict;
    }

    public final void setVerdict(Verdict verdict) {
        this.verdict = verdict;
    }

    public final void add(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        this.lines.add(line);
    }

    public final String text() {
        return KtDefaults.joinToString(this.lines, "\n", null, null, 0, null, null, 62, null);
    }
}
