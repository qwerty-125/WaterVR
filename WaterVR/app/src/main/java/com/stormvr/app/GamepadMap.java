package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import android.content.SharedPreferences;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.limelight.preferences.PreferenceConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GamepadMap.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001AB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\fJ\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\tH\u0002J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\fJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130#J\u000e\u0010$\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\fJ\u000e\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0013J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0013H\u0002J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\fJ\u000e\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\tH\u0002J\b\u00103\u001a\u00020)H\u0002J\b\u00104\u001a\u00020)H\u0002J\u0006\u00105\u001a\u00020\tJ\u000e\u00106\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u00107\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!J\u000e\u00108\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\fJ\b\u00109\u001a\u00020)H\u0002J\u0006\u0010:\u001a\u00020)J\u0016\u0010;\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010<\u001a\u00020\u0019J\u0016\u0010=\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0013J\u000e\u0010>\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\fJ\u0010\u0010?\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010@\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000ej\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00130\u000ej\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0013`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/stormvr/app/GamepadMap;", "", "()V", "AXES", "", "ax", "", "down", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "inv", "Lcom/stormvr/app/GamepadMap$Fn;", "keyToFn", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "prefs", "Landroid/content/SharedPreferences;", "src", "", "analog", "", "f", "autoRs", "x", "", "axisRaw", "a", "captureKey", "e", "Landroid/view/KeyEvent;", "captureMotion", "ev", "Landroid/view/MotionEvent;", "connectedPads", "", PreferenceConfiguration.DEFAULT_LANGUAGE, "describe", "s", "eval", "init", "", "ctx", "Landroid/content/Context;", "isInverted", "isJoyCon", "d", "Landroid/view/InputDevice;", "isPad", "isPadKey", "code", "load", "loadInv", "moonButtons", "onKey", "onMotion", "pressed", "rebuild", "reset", "setInverted", "v", "setSource", "sourceOf", "translate", "vrBits", "Fn", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GamepadMap {
    private static SharedPreferences prefs;
    public static final GamepadMap INSTANCE = new GamepadMap();
    private static final int[] AXES = {0, 1, 11, 12, 13, 14, 15, 16, 17, 18, 22, 23, 19, 20};
    private static final HashMap<Fn, String> src = new HashMap<>();
    private static final HashMap<Integer, Fn> keyToFn = new HashMap<>();
    private static final HashSet<Integer> down = new HashSet<>();
    private static final float[] ax = new float[32];
    private static final HashSet<Fn> inv = new HashSet<>();

    /* JADX INFO: compiled from: GamepadMap.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Fn.values().length];
            try {
                iArr[Fn.LT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Fn.RT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Fn.UP.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Fn.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Fn.LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Fn.RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[Fn.LSX.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[Fn.LSY.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[Fn.RSX.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[Fn.RSY.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'B' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: GamepadMap.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/stormvr/app/GamepadMap$Fn;", "", "label", "", "key", "", "moon", "analog", "", "(Ljava/lang/String;ILjava/lang/String;IIZ)V", "getAnalog", "()Z", "getKey", "()I", "getLabel", "()Ljava/lang/String;", "getMoon", "A", "B", "X", "Y", "LB", "RB", "LT", "RT", "L3", "R3", "START", "BACK", "GUIDE", "UP", "DOWN", "LEFT", "RIGHT", "LSX", "LSY", "RSX", "RSY", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum Fn {
        A("A (baixo)", 96, 4096, false),
        B("B (direita)", 97, 8192, false),
        X("X (esquerda)", 99, 16384, false),
        Y("Y (cima)", 100, 32768, false),
        LB("LB / L1", 102, 256, false),
        RB("RB / R1", 103, 512, false),
        LT("LT / L2 (gatilho)", 104, 0, true),
        RT("RT / R2 (gatilho)", 105, 0, true),
        L3("Clique do analógico esq. (L3)", 106, 64, false),
        R3("Clique do analógico dir. (R3)", 107, 128, false),
        START("Start", 108, 16, false),
        BACK("Select / Back", 109, 32, false),
        GUIDE("Guide / Home", 110, 1024, false),
        UP("Direcional ↑", 19, 1, false),
        DOWN("Direcional ↓", 20, 2, false),
        LEFT("Direcional ←", 21, 4, false),
        RIGHT("Direcional →", 22, 8, false),
        LSX("Analógico esq. — eixo X", 0, 0, true),
        LSY("Analógico esq. — eixo Y", 0, 0, true),
        RSX("Analógico dir. — eixo X", 0, 0, true),
        RSY("Analógico dir. — eixo Y", 0, 0, true);

        private final String label;
        private final int key;
        private final int moon;
        private final boolean analog;

        Fn(String label, int key, int moon, boolean analog) {
            this.label = label;
            this.key = key;
            this.moon = moon;
            this.analog = analog;
        }

        public final boolean getAnalog() {
            return this.analog;
        }

        public final int getKey() {
            return this.key;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getMoon() {
            return this.moon;
        }
    }

    private GamepadMap() {
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (prefs != null) {
            return;
        }
        prefs = ctx.getApplicationContext().getSharedPreferences("stormvr_gamepad", 0);
        load();
        loadInv();
        deadZone = StickTune.valid(prefs.getInt("deadzone", StickTune.DEFAULT_PCT));
        rumble = Math.max(PadRumble.OFF, Math.min(PadRumble.PAD_OR_PHONE, prefs.getInt("rumble", PadRumble.PAD)));
        motion = prefs.getInt("motion", 0) & 15;
        aimSpeed = AimSpeed.valid(prefs.getInt("aimspeed", AimSpeed.DEFAULT));
        aimFixed = prefs.getBoolean("aimfixed", false);
        for (int i = 0; i < PadKeys.COUNT; i++) {
            buttonAction[i] = PadKeys.valid(prefs.getInt("btn" + i, PadKeys.DEFAULT));
        }
        InputManager im = (InputManager) ctx.getApplicationContext().getSystemService(Context.INPUT_SERVICE);
        if (im != null) {
            im.registerInputDeviceListener(REMOVED, new Handler(Looper.getMainLooper()));
        }
    }

    private static volatile int deadZone = StickTune.DEFAULT_PCT;
    private static volatile int rumble = PadRumble.PAD;
    /** Aparelhos que já mandaram algum comando: depois de desligados, o Android não diz mais o que eram. */
    private static final HashSet<Integer> usedIds = new HashSet<>();
    private static final List<Runnable> lost = new ArrayList<>();

    private static final InputManager.InputDeviceListener REMOVED = new InputManager.InputDeviceListener() {
        @Override
        public void onInputDeviceAdded(int id) {
        }

        @Override
        public void onInputDeviceChanged(int id) {
        }

        @Override
        public void onInputDeviceRemoved(int id) {
            if (!usedIds.remove(id)) {
                return;
            }
            // Quem desliga no meio do aperto nunca manda o "soltou".
            down.clear();
            Arrays.fill(ax, 0.0f);
            for (Runnable r : new ArrayList<>(lost)) {
                r.run();
            }
        }
    };

    /** Avisa, na thread principal, quando um controle em uso desliga. */
    public void addLost(Runnable r) {
        lost.add(r);
    }

    public void removeLost(Runnable r) {
        lost.remove(r);
    }

    public int getDeadZone() {
        return deadZone;
    }

    public void setDeadZone(int pct) {
        deadZone = StickTune.valid(pct);
        prefs.edit().putInt("deadzone", deadZone).apply();
    }

    /** Como o controle aponta na sala: 1 = movimento, 8 = analógicos, nenhum = gamepad de jogo; +2 inverte os lados, +4 inverte cima e baixo. */
    private static volatile int motion;

    public boolean motionOn() {
        return (motion & 1) != 0;
    }

    /** 0 = gamepad de jogo, 1 = analógicos, 2 = movimento. */
    public int getPointer() {
        return motionOn() ? 2 : (motion & 8) != 0 ? 1 : 0;
    }

    public void setPointer(int mode) {
        motion = (motion & 6) | (mode == 2 ? 1 : mode == 1 ? 8 : 0);
        prefs.edit().putInt("motion", motion).apply();
    }

    public boolean motionInvYaw() {
        return (motion & 2) != 0;
    }

    public boolean motionInvPitch() {
        return (motion & 4) != 0;
    }

    public void setMotionInvert(boolean invYaw, boolean invPitch) {
        motion = (motion & 9) | (invYaw ? 2 : 0) | (invPitch ? 4 : 0);
        prefs.edit().putInt("motion", motion).apply();
    }

    public int getRumble() {
        return rumble;
    }

    private static final int[] buttonAction = new int[PadKeys.COUNT];

    public int getButtonAction(int button) {
        return buttonAction[button];
    }

    public void setButtonAction(int button, int action) {
        buttonAction[button] = PadKeys.valid(action);
        prefs.edit().putInt("btn" + button, buttonAction[button]).apply();
    }

    private static volatile int aimSpeed = AimSpeed.DEFAULT;
    private static volatile boolean aimFixed;

    /** Sensibilidade dos analógicos nos lasers da sala, em %. */
    public int getAimSpeed() {
        return aimSpeed;
    }

    public void setAimSpeed(int pct) {
        aimSpeed = AimSpeed.valid(pct);
        prefs.edit().putInt("aimspeed", aimSpeed).apply();
    }

    /** Verdadeiro = o laser anda sempre na mesma velocidade, empurrando pouco ou muito. */
    public boolean isAimFixed() {
        return aimFixed;
    }

    public void setAimFixed(boolean on) {
        aimFixed = on;
        prefs.edit().putBoolean("aimfixed", on).apply();
    }

    public void setRumble(int mode) {
        rumble = mode;
        prefs.edit().putInt("rumble", mode).apply();
    }

    public static boolean isGamepad(InputDevice d) {
        return d != null && ((d.getSources() & 1025) == 1025 || (d.getSources() & 16777232) == 16777232);
    }

    private float rawAxis(Fn f) {
        String s = sourceOf(f);
        return "auto".equals(s) ? autoRs(f == Fn.RSX) : eval(s);
    }

    /** Quanto o analógico está fora do centro agora, sem zona morta. */
    public float stickOffset(boolean left) {
        return (float) Math.hypot(rawAxis(left ? Fn.LSX : Fn.RSX), rawAxis(left ? Fn.LSY : Fn.RSY));
    }

    private static Fn pair(Fn f) {
        return f == Fn.LSX ? Fn.LSY : f == Fn.LSY ? Fn.LSX : f == Fn.RSX ? Fn.RSY : Fn.RSX;
    }

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public final String m244default(Fn f) {
        Intrinsics.checkNotNullParameter(f, "f");
        switch (WhenMappings.$EnumSwitchMapping$0[f.ordinal()]) {
            case 1:
                return "k:" + f.getKey() + "|a:17:+";
            case 2:
                return "k:" + f.getKey() + "|a:18:+";
            case 3:
                return "k:" + f.getKey() + "|a:16:-";
            case 4:
                return "k:" + f.getKey() + "|a:16:+";
            case 5:
                return "k:" + f.getKey() + "|a:15:-";
            case 6:
                return "k:" + f.getKey() + "|a:15:+";
            case 7:
                return "a:0";
            case 8:
                return "a:1";
            case 9:
            case 10:
                return "auto";
            default:
                return "k:" + f.getKey();
        }
    }

    public final String sourceOf(Fn f) {
        Intrinsics.checkNotNullParameter(f, "f");
        String str = src.get(f);
        return str == null ? m244default(f) : str;
    }

    public final boolean isInverted(Fn f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return inv.contains(f);
    }

    public final void setInverted(Fn f, boolean v) {
        SharedPreferences.Editor editorEdit;
        Intrinsics.checkNotNullParameter(f, "f");
        HashSet<Fn> hashSet = inv;
        if (v) {
            hashSet.add(f);
        } else {
            hashSet.remove(f);
        }
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        SharedPreferences.Editor editorPutBoolean = editorEdit.putBoolean("inv_" + f.name(), v);
        if (editorPutBoolean != null) {
            editorPutBoolean.apply();
        }
    }

    private final void loadInv() {
        inv.clear();
        Fn[] fnArr = {Fn.LSX, Fn.LSY, Fn.RSX, Fn.RSY};
        for (int i = 0; i < 4; i++) {
            Fn f = fnArr[i];
            SharedPreferences sharedPreferences = prefs;
            if (sharedPreferences != null && sharedPreferences.getBoolean(new StringBuilder().append("inv_").append(f.name()).toString(), false)) {
                inv.add(f);
            }
        }
    }

    public final void setSource(Fn f, String s) {
        SharedPreferences.Editor editorEdit;
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(s, "s");
        src.put(f, s);
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
            SharedPreferences.Editor editorPutString = editorEdit.putString("src_" + f.name(), s);
            if (editorPutString != null) {
                editorPutString.apply();
            }
        }
        rebuild();
    }

    public final void reset() {
        src.clear();
        inv.clear();
        SharedPreferences sharedPreferences = prefs;
        SharedPreferences.Editor e = sharedPreferences != null ? sharedPreferences.edit() : null;
        for (Fn f : Fn.values()) {
            if (e != null) {
                e.remove("src_" + f.name());
            }
            if (e != null) {
                e.remove("inv_" + f.name());
            }
        }
        for (int i = 0; i < PadKeys.COUNT; i++) {
            buttonAction[i] = PadKeys.DEFAULT;
            if (e != null) {
                e.remove("btn" + i);
            }
        }
        deadZone = StickTune.DEFAULT_PCT;
        rumble = PadRumble.PAD;
        motion = 0;
        aimSpeed = AimSpeed.DEFAULT;
        aimFixed = false;
        if (e != null) {
            e.remove("deadzone").remove("rumble").remove("motion").remove("aimspeed").remove("aimfixed");
            e.apply();
        }
        rebuild();
    }

    private final void load() {
        for (Fn f : Fn.values()) {
            SharedPreferences sharedPreferences = prefs;
            if (sharedPreferences != null) {
                String it = sharedPreferences.getString("src_" + f.name(), null);
                if (it != null) {
                    src.put(f, it);
                }
            }
        }
        rebuild();
    }

    private final void rebuild() {
        String str;
        Integer intOrNull;
        keyToFn.clear();
        for (Fn f : Fn.values()) {
            if (f.getKey() != 0) {
                for (String p : KtDefaults.split((CharSequence) sourceOf(f), new char[]{'|'}, false, 0, 6, (Object) null)) {
                    List t = KtDefaults.split((CharSequence) p, new char[]{':'}, false, 0, 6, (Object) null);
                    if (Intrinsics.areEqual(t.get(0), "k") && (str = (String) CollectionsKt.getOrNull(t, 1)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                        int it = intOrNull.intValue();
                        keyToFn.put(Integer.valueOf(it), f);
                    }
                }
            }
        }
    }

    private final boolean isPadKey(int code) {
        if (96 <= code && code < 111) {
            return true;
        }
        return (19 <= code && code < 23) || code == 23;
    }

    public final boolean isPad(KeyEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return isPadKey(e.getKeyCode()) && (e.getSource() & 16778257) != 0;
    }

    public final boolean onKey(KeyEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isPad(e)) {
            return false;
        }
        usedIds.add(e.getDeviceId());
        if (e.getAction() == 0) {
            down.add(Integer.valueOf(e.getKeyCode()));
        } else if (e.getAction() == 1) {
            down.remove(Integer.valueOf(e.getKeyCode()));
        }
        return true;
    }

    public final boolean onMotion(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if ((ev.getSource() & 16777232) != 16777232) {
            return false;
        }
        usedIds.add(ev.getDeviceId());
        for (int a : AXES) {
            ax[a] = ev.getAxisValue(a);
        }
        return true;
    }

    public final KeyEvent translate(KeyEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!onKey(e)) {
            return e;
        }
        Fn f = keyToFn.get(Integer.valueOf(e.getKeyCode()));
        if (f == null) {
            return null;
        }
        return (f.getKey() == 0 || f.getKey() == e.getKeyCode()) ? e : new KeyEvent(e.getDownTime(), e.getEventTime(), e.getAction(), f.getKey(), e.getRepeatCount(), e.getMetaState(), e.getDeviceId(), e.getScanCode(), e.getFlags(), e.getSource());
    }

    private final float axisRaw(int a) {
        switch (a) {
            case 17:
                return Math.max(ax[17], ax[23]);
            case 18:
                return Math.max(ax[18], ax[22]);
            default:
                float[] fArr = ax;
                if (a < 0 || a > ArraysKt.getLastIndex(fArr)) {
                    return 0.0f;
                }
                return fArr[a];
        }
    }

    private final float eval(String s) {
        Integer intOrNull;
        Integer intOrNull2;
        float best = 0.0f;
        for (String part : KtDefaults.split((CharSequence) s, new char[]{'|'}, false, 0, 6, (Object) null)) {
            List t = KtDefaults.split((CharSequence) part, new char[]{':'}, false, 0, 6, (Object) null);
            String str = (String) t.get(0);
            float fMax = 0.0f;
            if (Intrinsics.areEqual(str, "k")) {
                HashSet<Integer> hashSet = down;
                String str2 = (String) CollectionsKt.getOrNull(t, 1);
                fMax = hashSet.contains(Integer.valueOf((str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) ? -1 : intOrNull2.intValue())) ? 1.0f : 0.0f;
            } else if (Intrinsics.areEqual(str, "a")) {
                String str3 = (String) CollectionsKt.getOrNull(t, 1);
                float raw = axisRaw((str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) ? 0 : intOrNull.intValue());
                String str4 = (String) CollectionsKt.getOrNull(t, 2);
                fMax = Intrinsics.areEqual(str4, "+") ? Math.max(0.0f, raw) : Intrinsics.areEqual(str4, "-") ? Math.max(0.0f, -raw) : raw;
            }
            float v = fMax;
            if (Math.abs(v) > Math.abs(best)) {
                best = v;
            }
        }
        return best;
    }

    private final float autoRs(boolean x) {
        float[] fArr = ax;
        float a = x ? fArr[11] : fArr[14];
        float[] fArr2 = ax;
        float b = x ? fArr2[12] : fArr2[13];
        return Math.abs(b) > Math.abs(a) ? b : a;
    }

    public final boolean pressed(Fn f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return eval(sourceOf(f)) > 0.5f;
    }

    public final float analog(Fn f) {
        float v;
        Intrinsics.checkNotNullParameter(f, "f");
        String s = sourceOf(f);
        if (Intrinsics.areEqual(s, "auto")) {
            v = autoRs(f == Fn.RSX);
        } else {
            v = eval(s);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[f.ordinal()]) {
            case 1:
            case 2:
                return RangesKt.coerceIn(v, 0.0f, 1.0f);
            default:
                float z = StickTune.axis(v, rawAxis(pair(f)), deadZone);
                return inv.contains(f) ? -z : z;
        }
    }

    public final int moonButtons() {
        int b = 0;
        for (Fn f : Fn.values()) {
            if (!f.getAnalog() && f.getMoon() != 0 && pressed(f)) {
                b |= f.getMoon();
            }
        }
        return b;
    }

    public final int vrBits() {
        int b = analog(Fn.RT) > 0.5f ? 0 | 2 : 0;
        if (pressed(Fn.RB) || analog(Fn.LT) > 0.5f) {
            b |= 1;
        }
        if (pressed(Fn.LB)) {
            b |= 256;
        }
        if (pressed(Fn.A)) {
            b |= 4;
        }
        if (pressed(Fn.B)) {
            b |= 8;
        }
        if (pressed(Fn.X)) {
            b |= 16;
        }
        if (pressed(Fn.Y)) {
            b |= 32;
        }
        if (pressed(Fn.START)) {
            b |= 64;
        }
        return pressed(Fn.L3) ? b | 128 : b;
    }

    public final String captureKey(KeyEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getAction() != 0 || !isPad(e)) {
            return null;
        }
        return "k:" + e.getKeyCode();
    }

    public final String captureMotion(MotionEvent ev, Fn f) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(f, "f");
        if ((ev.getSource() & 16777232) != 16777232) {
            return null;
        }
        for (int a : AXES) {
            float v = ev.getAxisValue(a);
            if (Math.abs(v) >= 0.6f) {
                return ((!f.getAnalog() || f == Fn.LT || f == Fn.RT) ? new StringBuilder().append("a:").append(a).append(":").append(v > 0.0f ? "+" : "-") : new StringBuilder().append("a:").append(a)).toString();
            }
        }
        return null;
    }

    public final String describe(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return KtDefaults.joinToString(KtDefaults.split((CharSequence) s, new char[]{'|'}, false, 0, 6, (Object) null), " ou ", null, null, 0, null, new Function1<String, CharSequence>() { // from class: com.stormvr.app.GamepadMap.describe.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(String p) {
                Integer intOrNull;
                Integer intOrNull2;
                Intrinsics.checkNotNullParameter(p, "p");
                int iIntValue = 0;
                List t = KtDefaults.split((CharSequence) p, new char[]{':'}, false, 0, 6, (Object) null);
                String str = (String) t.get(0);
                if (Intrinsics.areEqual(str, "k")) {
                    String str2 = (String) CollectionsKt.getOrNull(t, 1);
                    if (str2 != null && (intOrNull2 = StringsKt.toIntOrNull(str2)) != null) {
                        iIntValue = intOrNull2.intValue();
                    }
                    String strKeyCodeToString = KeyEvent.keyCodeToString(iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strKeyCodeToString, "keyCodeToString(...)");
                    return StringsKt.removePrefix(strKeyCodeToString, (CharSequence) "KEYCODE_");
                }
                if (!Intrinsics.areEqual(str, "a")) {
                    return "automático";
                }
                String str3 = (String) CollectionsKt.getOrNull(t, 1);
                if (str3 != null && (intOrNull = StringsKt.toIntOrNull(str3)) != null) {
                    iIntValue = intOrNull.intValue();
                }
                String strAxisToString = MotionEvent.axisToString(iIntValue);
                Intrinsics.checkNotNullExpressionValue(strAxisToString, "axisToString(...)");
                String strRemovePrefix = StringsKt.removePrefix(strAxisToString, (CharSequence) "AXIS_");
                String str4 = (String) CollectionsKt.getOrNull(t, 2);
                if (str4 == null) {
                    str4 = "";
                }
                return strRemovePrefix + str4;
            }
        }, 30, null);
    }

    public final List<String> connectedPads() {
        ArrayList out = new ArrayList();
        int[] deviceIds = InputDevice.getDeviceIds();
        Intrinsics.checkNotNullExpressionValue(deviceIds, "getDeviceIds(...)");
        for (int id : deviceIds) {
            InputDevice d = InputDevice.getDevice(id);
            if (d != null && ((d.getSources() & 1025) == 1025 || (d.getSources() & 16777232) == 16777232)) {
                out.add(d.getName() + (isJoyCon(d) ? " [Joy-Con]" : ""));
            }
        }
        return out;
    }

    public final boolean isJoyCon(InputDevice d) {
        Intrinsics.checkNotNullParameter(d, "d");
        if (d.getVendorId() == 1406) {
            return true;
        }
        String name = d.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (StringsKt.contains((CharSequence) name, (CharSequence) "Joy-Con", true)) {
            return true;
        }
        String name2 = d.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return StringsKt.contains((CharSequence) name2, (CharSequence) "Pro Controller", true);
    }
}
