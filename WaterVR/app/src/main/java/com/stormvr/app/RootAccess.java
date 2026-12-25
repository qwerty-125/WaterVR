package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.os.Handler;
import android.os.Looper;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RootAccess.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/stormvr/app/RootAccess;", "", "()V", "<set-?>", "Lcom/stormvr/app/RootAccess$Result;", "last", "getLast", "()Lcom/stormvr/app/RootAccess$Result;", "request", "", "onResult", "Lkotlin/Function1;", "Result", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RootAccess {
    public static final RootAccess INSTANCE = new RootAccess();
    private static volatile Result last;

    /* JADX INFO: compiled from: RootAccess.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/stormvr/app/RootAccess$Result;", "", "granted", "", "message", "", "(ZLjava/lang/String;)V", "getGranted", "()Z", "getMessage", "()Ljava/lang/String;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Result {
        private final boolean granted;
        private final String message;

        public Result(boolean granted, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.granted = granted;
            this.message = message;
        }

        public final boolean getGranted() {
            return this.granted;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    private RootAccess() {
    }

    public final Result getLast() {
        return last;
    }

    /* JADX INFO: renamed from: com.stormvr.app.RootAccess$request$1, reason: invalid class name */
    /* JADX INFO: compiled from: RootAccess.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    static final class AnonymousClass1 implements Function0<Unit> {
        final /* synthetic */ Handler $main;
        final /* synthetic */ Function1<Result, Unit> $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Handler handler, Function1<Result, Unit> function1) {
            this.$main = handler;
            this.$onResult = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Result resValor;
            try {
                final Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", "id"});
                final Ref.ObjectRef out = new Ref.ObjectRef();
                out.element = "";
                Thread reader = ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : null, (21 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.stormvr.app.RootAccess$request$1$res$reader$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        try {
                            Ref.ObjectRef<String> objectRef = out;
                            InputStream inputStream = p.getInputStream();
                            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                            objectRef.element = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                        } catch (Throwable th) {
                        }
                    }
                });
                final Ref.IntRef code = new Ref.IntRef();
                code.element = -1;
                Thread waiter = ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : null, (21 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.stormvr.app.RootAccess$request$1$res$waiter$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        try {
                            code.element = p.waitFor();
                        } catch (Throwable th) {
                        }
                    }
                });
                waiter.join(45000L);
                if (waiter.isAlive()) {
                    try {
                        p.destroy();
                    } catch (Throwable th) {
                    }
                    resValor = new Result(false, "Sem resposta em 45 s. Toque em “Permitir” na caixa do gerenciador de root e tente de novo.");
                } else {
                    reader.join(1000L);
                    if (code.element == 0 && KtDefaults.contains((CharSequence) out.element, (CharSequence) "uid=0", false, 2, (Object) null)) {
                        resValor = new Result(true, "Root concedido: " + StringsKt.trim((CharSequence) out.element).toString());
                    } else {
                        resValor = new Result(false, "Root negado (código " + code.element + ")" + (true ^ StringsKt.isBlank((CharSequence) out.element) ? ": " + StringsKt.trim((CharSequence) out.element).toString() : "") + ". Autorize o WaterVR no gerenciador de root.");
                    }
                }
            } catch (Throwable th2) {
                resValor = new Result(false, "Este aparelho não tem root (su não encontrado).");
            }
            final Result res = resValor;
            RootAccess rootAccess = RootAccess.INSTANCE;
            RootAccess.last = res;
            Handler handler = this.$main;
            final Function1<Result, Unit> function1 = this.$onResult;
            handler.post(new Runnable() { // from class: com.stormvr.app.RootAccess$request$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RootAccess.AnonymousClass1.invoke$lambda$0(function1, res);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Function1 onResult, Result res) {
            Intrinsics.checkNotNullParameter(onResult, "$onResult");
            Intrinsics.checkNotNullParameter(res, "$res");
            onResult.invoke(res);
        }
    }

    public final void request(Function1<? super Result, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Handler main = new Handler(Looper.getMainLooper());
        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "StormVR-root-check", (21 & 16) != 0 ? -1 : 0, new AnonymousClass1(main, (Function1) onResult));
    }
}
