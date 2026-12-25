package com.stormvr.app.vrroom;

import com.stormvr.app.applauncher.AppLauncher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VrRoomActivity.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/stormvr/app/vrroom/VrRoomActivity$imeWatch$1", "Ljava/lang/Runnable;", "run", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VrRoomActivity$imeWatch$1 implements Runnable {
    final /* synthetic */ VrRoomActivity this$0;

    VrRoomActivity$imeWatch$1(VrRoomActivity $receiver) {
        this.this$0 = $receiver;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$0.imeWatching) {
            if (!this.this$0.vrMode || !this.this$0.state.getAutoKb() || !this.this$0.appLive()) {
                this.this$0.imeWas = false;
            } else {
                final VrRoomActivity vrRoomActivity = this.this$0;
                new Thread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$imeWatch$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        VrRoomActivity$imeWatch$1.run$lambda$1(vrRoomActivity);
                    }
                }).start();
            }
            this.this$0.imeHandler.postDelayed(this, 600L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$1(final VrRoomActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Boolean found = null;
        try {
            AppLauncher appLauncher = this$0.appLauncher;
            if (appLauncher != null) {
                found = appLauncher.systemKeyboardShown();
            }
        } catch (Throwable th) {
        }
        final Boolean shown = found;
        this$0.imeHandler.post(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$imeWatch$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VrRoomActivity$imeWatch$1.run$lambda$1$lambda$0(shown, this$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$1$lambda$0(Boolean $shown, VrRoomActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual((Object) $shown, (Object) true) && !this$0.imeWas && this$0.vrMode && this$0.appLive()) {
            AppLauncher appLauncher = this$0.appLauncher;
            if (appLauncher != null) {
                appLauncher.hideSystemKeyboard();
            }
            if (!this$0.state.getKbVisible()) {
                this$0.showKeyboard(true);
            }
        }
        if ($shown != null) {
            this$0.imeWas = $shown.booleanValue();
        }
    }
}
