package com.stormvr.app.vrroom;

import com.stormvr.app.HeadExtras;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VrRoomActivity.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"com/stormvr/app/vrroom/VrRoomActivity$radialHost$1", "Lcom/stormvr/app/vrroom/RadialController$Host;", "changed", "", "notice", "text", "", "onAction", "id", "", "recenter", "stateOf", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VrRoomActivity$radialHost$1 implements RadialController.Host {
    final /* synthetic */ VrRoomActivity this$0;

    VrRoomActivity$radialHost$1(VrRoomActivity $receiver) {
        this.this$0 = $receiver;
    }

    @Override // com.stormvr.app.vrroom.RadialController.Host
    public void onAction(int id) {
        this.this$0.radialAction(id);
    }

    @Override // com.stormvr.app.vrroom.RadialController.Host
    public int stateOf(int id) {
        switch (id) {
            case 1:
                return this.this$0.state.getPassthrough() ? 1 : 0;
            case 2:
                return this.this$0.state.getWin2On() ? 1 : 0;
            case 3:
                if (this.this$0.state.getScreenHidden()) {
                    return (!this.this$0.state.getWin2On() || this.this$0.state.getHidden2()) ? 1 : 0;
                }
                return 0;
            case 4:
                return this.this$0.state.getKbVisible() ? 1 : 0;
            case 11:
                return this.this$0.state.getCurved() ? 1 : 0;
            case 12:
                return this.this$0.state.getHandLasers() ? 1 : 0;
            case 15:
                return this.this$0.state.getLite() ? 1 : 0;
            case 19:
                return this.this$0.state.getTwoHands() ? 1 : 0;
            case 21:
                return this.this$0.state.getRoomTheme() == 0 ? 1 : 0;
            case 22:
                return this.this$0.state.getRoomTheme() == 1 ? 1 : 0;
            case 23:
                return this.this$0.state.getRoomTheme() == 2 ? 1 : 0;
            case 25:
                return this.this$0.state.getRoomTheme();
            default:
                return -1;
        }
    }

    @Override // com.stormvr.app.vrroom.RadialController.Host
    public void recenter() {
        this.this$0.state.setRecenter(true);
        HeadExtras headExtras = this.this$0.extras;
        if (headExtras != null) {
            headExtras.recenter();
        }
    }

    @Override // com.stormvr.app.vrroom.RadialController.Host
    public void notice(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.this$0.vrNotice("WaterVR", text, 2200L);
    }

    @Override // com.stormvr.app.vrroom.RadialController.Host
    public void changed() {
        this.this$0.updateCamZoomControls();
        this.this$0.savePrefs();
    }
}
