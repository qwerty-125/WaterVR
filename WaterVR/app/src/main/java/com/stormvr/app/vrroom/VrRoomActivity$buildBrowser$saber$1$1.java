package com.stormvr.app.vrroom;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: VrRoomActivity.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "folder", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class VrRoomActivity$buildBrowser$saber$1$1 implements Function1<Boolean, Unit> {
    final /* synthetic */ VrRoomActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VrRoomActivity$buildBrowser$saber$1$1(VrRoomActivity vrRoomActivity) {
        this.this$0 = vrRoomActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(VrRoomActivity this$0, boolean $folder) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.pickSongs($folder);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(final boolean folder) {
        VrRoomActivity vrRoomActivity = this.this$0;
        final VrRoomActivity vrRoomActivity2 = this.this$0;
        vrRoomActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildBrowser$saber$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VrRoomActivity$buildBrowser$saber$1$1.invoke$lambda$0(vrRoomActivity2, folder);
            }
        });
    }
}
