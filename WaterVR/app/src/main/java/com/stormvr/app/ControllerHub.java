package com.stormvr.app;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ControllerHub.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001cJ\u001e\u0010'\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140)0(J\u0010\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020,H\u0002J\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\u0004J\b\u0010/\u001a\u00020$H\u0002J\u0016\u00100\u001a\u00020$2\u0006\u0010.\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0014J\u0010\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0014H\u0002J\u000e\u00104\u001a\u00020$2\u0006\u00105\u001a\u00020,J\u0006\u00106\u001a\u00020$JU\u00107\u001a\u0004\u0018\u00010\u001c2\u0006\u0010.\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020\u0004¢\u0006\u0002\u0010AJ\u0006\u0010B\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140\u0013j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0019j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/stormvr/app/ControllerHub;", "", "()V", "bleStatus", "", "getBleStatus", "()Ljava/lang/String;", "setBleStatus", "(Ljava/lang/String;)V", "left", "Lcom/stormvr/app/ControllerState;", "getLeft", "()Lcom/stormvr/app/ControllerState;", "owner", "", "[Ljava/lang/String;", "pinPrefs", "Landroid/content/SharedPreferences;", "pins", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "right", "getRight", "seen", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "swapHands", "", "getSwapHands", "()Z", "setSwapHands", "(Z)V", "udp", "Lcom/stormvr/app/ControllerUdp;", "clearPins", "", "hand", "isLeft", "known", "", "Lkotlin/Triple;", "loadPins", "ctx", "Landroid/content/Context;", "release", "key", "savePins", "setPin", "slot", "slotState", "i", "start", "context", "stop", "submit", "wantLeft", "buttons", "jx", "", "jy", "roll", "pitch", "yaw", "source", "(Ljava/lang/String;ZIFFFFFLjava/lang/String;)Ljava/lang/Boolean;", "summary", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ControllerHub {
    private static SharedPreferences pinPrefs;
    private static volatile boolean swapHands;
    private static ControllerUdp udp;
    public static final ControllerHub INSTANCE = new ControllerHub();
    private static final ControllerState right = new ControllerState();
    private static final ControllerState left = new ControllerState();
    private static volatile String bleStatus = "Bluetooth: parado";
    private static final String[] owner = new String[2];
    private static final HashMap<String, Integer> pins = new HashMap<>();
    private static final LinkedHashMap<String, String> seen = new LinkedHashMap<>();

    private ControllerHub() {
    }

    public final ControllerState getRight() {
        return right;
    }

    public final ControllerState getLeft() {
        return left;
    }

    public final String getBleStatus() {
        return bleStatus;
    }

    public final void setBleStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        bleStatus = str;
    }

    public final boolean getSwapHands() {
        return swapHands;
    }

    public final void setSwapHands(boolean z) {
        swapHands = z;
    }

    private final void loadPins(Context ctx) {
        SharedPreferences p = ctx.getApplicationContext().getSharedPreferences("hubpins", 0);
        pinPrefs = p;
        pins.clear();
        Map<String, ?> all = p.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String k = entry.getKey();
            Object v = entry.getValue();
            if (v instanceof Integer) {
                AbstractMap abstractMap = pins;
                Intrinsics.checkNotNull(k);
                abstractMap.put(k, v);
            }
        }
    }

    private final void savePins() {
        SharedPreferences p = pinPrefs;
        if (p == null) {
            return;
        }
        SharedPreferences.Editor e = p.edit().clear();
        for (Map.Entry<String, Integer> entry : pins.entrySet()) {
            String k = entry.getKey();
            int v = entry.getValue().intValue();
            e.putInt(k, v);
        }
        e.apply();
    }

    public final synchronized void setPin(String key, int slot) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (slot < 0) {
            pins.remove(key);
        } else {
            Iterator<Map.Entry<String, Integer>> it = pins.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Integer> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Map.Entry<String, Integer> entry = next;
                Integer value = entry.getValue();
                if (value != null && value.intValue() == slot && !Intrinsics.areEqual(entry.getKey(), key)) {
                    it.remove();
                }
            }
            pins.put(key, Integer.valueOf(slot));
        }
        for (int i = 0; i < 2; i++) {
            if (Intrinsics.areEqual(owner[i], key) || (slot >= 0 && i == slot)) {
                owner[i] = null;
            }
        }
        savePins();
    }

    public final synchronized void clearPins() {
        pins.clear();
        owner[0] = null;
        owner[1] = null;
        savePins();
    }

    public final synchronized List<Triple<String, String, Integer>> known() {
        Collection destination$iv$iv;
        Map<String, String> $this$map$iv = seen;
        destination$iv$iv = new ArrayList($this$map$iv.size());
        for (Map.Entry<String, String> entry : $this$map$iv.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Integer num = pins.get(entry.getKey());
            if (num == null) {
                num = -1;
            }
            destination$iv$iv.add(new Triple(key, value, num));
        }
        return (List) destination$iv$iv;
    }

    public final ControllerState hand(boolean isLeft) {
        return isLeft ? left : right;
    }

    private final ControllerState slotState(int i) {
        return i == 1 ? left : right;
    }

    public final synchronized Boolean submit(String key, boolean wantLeft, int buttons, float jx, float jy, float roll, float pitch, float yaw, String source) {
        int i;
        int slot;
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        seen.put(key, source);
        Integer pin = pins.get(key);
        boolean z2 = true;
        if (pin != null) {
            owner[pin.intValue()] = key;
            if (Intrinsics.areEqual(owner[1 - pin.intValue()], key)) {
                owner[1 - pin.intValue()] = null;
            }
            slotState(pin.intValue()).set(buttons, jx, jy, roll, pitch, yaw, source);
            return Boolean.valueOf(pin.intValue() == 1);
        }
        int want = wantLeft != swapHands ? 1 : 0;
        int i2 = -1;
        if (Intrinsics.areEqual(owner[0], key)) {
            i = 0;
        } else {
            i = Intrinsics.areEqual(owner[1], key) ? 1 : -1;
        }
        int slot2 = i;
        if (slot2 < 0) {
            if (submit$free(want)) {
                i2 = want;
            } else if (submit$free(1 - want)) {
                i2 = 1 - want;
            }
            int slot3 = i2;
            if (slot3 < 0) {
                return null;
            }
            owner[slot3] = key;
            slot = slot3;
        } else if (slot2 != want && submit$free(want)) {
            owner[slot2] = null;
            owner[want] = key;
            slot = want;
        } else {
            slot = slot2;
        }
        int slot4 = slot;
        slotState(slot).set(buttons, jx, jy, roll, pitch, yaw, source);
        if (!pins.containsKey(key)) {
            Iterable iterableValues = pins.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$none$iv = iterableValues;
            if (!((Collection) $this$none$iv).isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        Integer it2 = (Integer) element$iv;
                        if (it2 != null && it2.intValue() == slot4) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                pins.put(key, Integer.valueOf(slot4));
                savePins();
            }
        }
        if (slot4 != 1) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    private static final boolean submit$free(int i) {
        boolean z;
        if (owner[i] != null && INSTANCE.slotState(i).active()) {
            return false;
        }
        Iterable iterableValues = pins.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$none$iv = iterableValues;
        if (((Collection) $this$none$iv).isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$none$iv) {
                Integer it = (Integer) element$iv;
                if (it != null && it.intValue() == i) {
                    return false;
                }
            }
            z = true;
        }
        return z;
    }

    public final synchronized void release(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        for (int i = 0; i < 2; i++) {
            if (Intrinsics.areEqual(owner[i], key)) {
                owner[i] = null;
            }
        }
    }

    public final String summary() {
        String r;
        String l;
        if (right.active()) {
            r = "direita: " + right.getSource();
        } else {
            r = "direita: —";
        }
        if (left.active()) {
            l = "esquerda: " + left.getSource();
        } else {
            l = "esquerda: —";
        }
        return r + "  |  " + l;
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (pinPrefs == null) {
            loadPins(context);
        }
        if (udp == null) {
            ControllerUdp u = new ControllerUdp();
            udp = u;
            u.start();
        }
        BleController bleController = BleController.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        bleController.start(applicationContext);
    }

    public final synchronized void stop() {
        ControllerUdp controllerUdp = udp;
        if (controllerUdp != null) {
            controllerUdp.shutdown();
        }
        udp = null;
        BleController.INSTANCE.stop();
        owner[0] = null;
        owner[1] = null;
    }
}
