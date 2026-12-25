package com.stormvr.app;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: StormSaberActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class StormSaberActivity$onCreate$1$3 implements Function0<Unit> {
    final /* synthetic */ StormSaberActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StormSaberActivity$onCreate$1$3(StormSaberActivity stormSaberActivity) {
        this.this$0 = stormSaberActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(StormSaberActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.applyCamera();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Handler handler = this.this$0.handler;
        final StormSaberActivity stormSaberActivity = this.this$0;
        handler.post(new Runnable() { // from class: com.stormvr.app.StormSaberActivity$onCreate$1$3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StormSaberActivity$onCreate$1$3.invoke$lambda$0(stormSaberActivity);
            }
        });
    }
}
