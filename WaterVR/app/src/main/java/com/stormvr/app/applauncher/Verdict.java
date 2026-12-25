package com.stormvr.app.applauncher;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LaunchReport.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/stormvr/app/applauncher/Verdict;", "", "short", "", "ok", "", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getOk", "()Z", "getShort", "()Ljava/lang/String;", "UNSUPPORTED_DEVICE", "DISPLAY_FAILED", "BLOCKED_BY_SYSTEM", "DENIED", "ERROR", "FELL_BACK_TO_MAIN_DISPLAY", "STARTED_NO_FRAMES", "STARTED_BLANK", "RENDERING", "ROOT_UNAVAILABLE", "ROOT_LAUNCH_FAILED", "ROOT_WRONG_DISPLAY", "ROOT_UNVERIFIED", "ROOT_RUNNING", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum Verdict {
    UNSUPPORTED_DEVICE("o aparelho não declara suporte a Activities em displays secundários", false),
    DISPLAY_FAILED("não foi possível criar o display virtual", false),
    BLOCKED_BY_SYSTEM("o Android bloqueou: um APK comum não pode abrir app de terceiros em display virtual próprio", false),
    DENIED("o Android negou o início (SecurityException)", false),
    ERROR("erro ao iniciar o app", false),
    FELL_BACK_TO_MAIN_DISPLAY("o app parece ter aberto na tela principal (o WaterVR perdeu o primeiro plano)", false),
    STARTED_NO_FRAMES("o app iniciou, mas nenhuma imagem chegou ao WaterVR", false),
    STARTED_BLANK("o app iniciou, mas as imagens recebidas estão em branco/uniformes", false),
    RENDERING("o app está renderizando no display virtual do WaterVR", true),
    ROOT_UNAVAILABLE("root/su indisponível ou o helper não iniciou", false),
    ROOT_LAUNCH_FAILED("o Android recusou o início mesmo com root", false),
    ROOT_WRONG_DISPLAY("com root, o app abriu em outro display (não no virtual do WaterVR)", false),
    ROOT_UNVERIFIED("com root, o início foi aceito, mas não consegui confirmar o app no display (olhe a aba Ao vivo)", false),
    ROOT_RUNNING("com root, o app está rodando no display virtual do WaterVR (confirmado pelo dumpsys)", true);

    private final boolean ok;
    private final String short_;


    Verdict(String str, boolean ok) {
        this.short_ = str;
        this.ok = ok;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final String getShort() {
        return this.short_;
    }
}
