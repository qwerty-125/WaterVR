package com.stormvr.app.vrroom;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: VrRoomActivity.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "t", "", "x", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class VrRoomActivity$startNotices$onNotice$1 implements Function2<String, String, Unit> {
    final /* synthetic */ VrRoomActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VrRoomActivity$startNotices$onNotice$1(VrRoomActivity vrRoomActivity) {
        this.this$0 = vrRoomActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(VrRoomActivity this$0, String t, String x) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(t, "$t");
        Intrinsics.checkNotNullParameter(x, "$x");
        if (this$0.vrMode && this$0.state.getStereo() && !this$0.state.getFullscreen()) {
            this$0.vrNotice(t, x, 6000L);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final String t, final String x) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(x, "x");
        VrRoomActivity vrRoomActivity = this.this$0;
        final VrRoomActivity vrRoomActivity2 = this.this$0;
        vrRoomActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$startNotices$onNotice$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VrRoomActivity$startNotices$onNotice$1.invoke$lambda$0(vrRoomActivity2, t, x);
            }
        });
    }
}
