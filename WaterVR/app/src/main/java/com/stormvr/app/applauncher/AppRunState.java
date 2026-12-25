package com.stormvr.app.applauncher;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AppWindow.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/stormvr/app/applauncher/AppRunState;", "", "label", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "CREATED", "STARTING", "RUNNING", "UNVERIFIED", "BLOCKED", "FAILED", "CLOSED", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum AppRunState {
    CREATED("criada"),
    STARTING("iniciando"),
    RUNNING("executando"),
    UNVERIFIED("iniciou, sem imagem verificada"),
    BLOCKED("bloqueada pelo Android"),
    FAILED("falhou"),
    CLOSED("fechada");

    private final String label;


    AppRunState(String label) {
        this.label = label;
    }

    public final String getLabel() {
        return this.label;
    }
}
