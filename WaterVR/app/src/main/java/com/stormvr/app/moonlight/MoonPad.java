package com.stormvr.app.moonlight;

import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.limelight.nvstream.NvConnection;
import com.stormvr.app.GamepadMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MoonPad.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BG\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\u0010\fJ\u0010\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000eH\u0002J\u0010\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u000eH\u0002J\u000e\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020,J\u000e\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020/J\b\u00100\u001a\u00020\bH\u0002J\b\u00101\u001a\u00020\bH\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/stormvr/app/moonlight/MoonPad;", "", "conn", "Lkotlin/Function0;", "Lcom/limelight/nvstream/NvConnection;", "say", "Lkotlin/Function1;", "", "", "startEnabled", "", "onToggle", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;)V", "btns", "", "<set-?>", "enabled", "getEnabled", "()Z", "handler", "Landroid/os/Handler;", "hatX", "hatY", "keyL2", "keyR2", "lt", "", "lx", "ly", "rt", "rx", "ry", "selChord", "selHeld", "selSent", "startChord", "startHeld", "startSent", "bit", "code", "isPad", "src", "key", "ev", "Landroid/view/KeyEvent;", "motion", "e", "Landroid/view/MotionEvent;", "release", "send", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MoonPad {
    private int btns;
    private final Function0<NvConnection> conn;
    private boolean enabled;
    private final Handler handler;
    private int hatX;
    private int hatY;
    private boolean keyL2;
    private boolean keyR2;
    private float lt;
    private float lx;
    private float ly;
    private final Function1<Boolean, Unit> onToggle;
    private float rt;
    private float rx;
    private float ry;
    private final Function1<String, Unit> say;
    private boolean selChord;
    private boolean selHeld;
    private boolean selSent;
    private boolean startChord;
    private boolean startHeld;
    private boolean startSent;

    /* JADX WARN: Multi-variable type inference failed */
    public MoonPad(Function0<? extends NvConnection> conn, Function1<? super String, Unit> say, boolean startEnabled, Function1<? super Boolean, Unit> onToggle) {
        Intrinsics.checkNotNullParameter(conn, "conn");
        Intrinsics.checkNotNullParameter(say, "say");
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        this.conn = (Function0) conn;
        this.say = (Function1) say;
        this.onToggle = (Function1) onToggle;
        this.enabled = startEnabled;
        this.handler = new Handler(Looper.getMainLooper());
    }

    public /* synthetic */ MoonPad(Function0 function0, Function1 function1, boolean z, Function1 function12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, z, (i & 8) != 0 ? new Function1<Boolean, Unit>() { // from class: com.stormvr.app.moonlight.MoonPad.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
            }
        } : function12);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    private final boolean isPad(int src) {
        return (src & 1025) == 1025 || (src & 16777232) == 16777232;
    }

    private final int bit(int code) {
        switch (code) {
            case 19:
                return 1;
            case 20:
                return 2;
            case 21:
                return 4;
            case 22:
                return 8;
            case 96:
                return 4096;
            case 97:
                return 8192;
            case 99:
                return 16384;
            case 100:
                return 32768;
            case 102:
                return 256;
            case 103:
                return 512;
            case 106:
                return 64;
            case 107:
                return 128;
            case 108:
                return 16;
            case 109:
                return 32;
            default:
                return 0;
        }
    }

    private final void send() {
        NvConnection c = this.conn.invoke();
        if (c == null) {
            return;
        }
        int b = this.btns;
        if (this.hatX < 0) {
            b |= 4;
        } else if (this.hatX > 0) {
            b |= 8;
        }
        if (this.hatY < 0) {
            b |= 1;
        } else if (this.hatY > 0) {
            b |= 2;
        }
        float l2 = Math.max(this.lt, this.keyL2 ? 1.0f : 0.0f);
        float r2 = Math.max(this.rt, this.keyR2 ? 1.0f : 0.0f);
        c.sendControllerInput((short) 0, (short) 1, b, (byte) (l2 * 255.0f), (byte) (255.0f * r2), send$s16(this.lx), send$s16(-this.ly), send$s16(this.rx), send$s16(-this.ry));
    }

    private static final short send$s16(float v) {
        return (short) (RangesKt.coerceIn(v, -1.0f, 1.0f) * 32766.0f);
    }

    private final void release() {
        this.btns = 0;
        this.lt = 0.0f;
        this.rt = 0.0f;
        this.lx = 0.0f;
        this.ly = 0.0f;
        this.rx = 0.0f;
        this.ry = 0.0f;
        this.hatX = 0;
        this.hatY = 0;
        this.keyL2 = false;
        this.keyR2 = false;
        send();
    }

    public final boolean key(KeyEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!isPad(ev.getSource())) {
            return false;
        }
        KeyEvent e = GamepadMap.INSTANCE.translate(ev);
        if (e == null) {
            return true;
        }
        boolean down = e.getAction() == 0;
        boolean isStart = e.getKeyCode() == 108;
        boolean isSel = e.getKeyCode() == 109;
        if (isStart || isSel) {
            if (down) {
                if (e.getRepeatCount() != 0) {
                    return true;
                }
                if (isStart) {
                    this.startHeld = true;
                } else {
                    this.selHeld = true;
                }
                if (this.startHeld && this.selHeld) {
                    this.startChord = true;
                    this.selChord = true;
                    this.startSent = false;
                    this.selSent = false;
                    this.enabled = !this.enabled;
                    if (!this.enabled) {
                        release();
                    }
                    this.onToggle.invoke(Boolean.valueOf(this.enabled));
                    this.say.invoke(this.enabled ? "Gamepad → PC (Xbox 360)" : "Gamepad → desligado");
                    return true;
                }
                if (isStart) {
                    this.startChord = false;
                } else {
                    this.selChord = false;
                }
                return true;
            }
            boolean chord = isStart ? this.startChord : this.selChord;
            boolean sent = isStart ? this.startSent : this.selSent;
            if (isStart) {
                this.startHeld = false;
                this.startChord = false;
                this.startSent = false;
            } else {
                this.selHeld = false;
                this.selChord = false;
                this.selSent = false;
            }
            if (chord || !this.enabled) {
                return true;
            }
            final int b = isStart ? 16 : 32;
            if (sent) {
                this.btns &= ~b;
                send();
            } else {
                this.btns |= b;
                send();
                this.handler.postDelayed(new Runnable() { // from class: com.stormvr.app.moonlight.MoonPad$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MoonPad.key$lambda$0(MoonPad.this, b);
                    }
                }, 70L);
            }
            return true;
        }
        if (this.enabled && down) {
            if (this.startHeld && !this.startChord && !this.startSent) {
                this.startSent = true;
                this.btns = 16 | this.btns;
                send();
            }
            if (this.selHeld && !this.selChord && !this.selSent) {
                this.selSent = true;
                this.btns = 32 | this.btns;
                send();
            }
        }
        if (!this.enabled) {
            return e.getKeyCode() != 4;
        }
        if (e.getKeyCode() == 104) {
            this.keyL2 = down;
            send();
            return true;
        }
        if (e.getKeyCode() == 105) {
            this.keyR2 = down;
            send();
            return true;
        }
        int b2 = bit(e.getKeyCode());
        if (b2 == 0) {
            return false;
        }
        int i = this.btns;
        this.btns = down ? i | b2 : i & (~b2);
        send();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void key$lambda$0(MoonPad this$0, int $b) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.btns &= ~$b;
        this$0.send();
    }

    /** O controle desligou: solta no PC tudo o que estava apertado. */
    public void releaseAll() {
        this.btns = 0;
        this.hatX = 0;
        this.hatY = 0;
        this.keyL2 = false;
        this.keyR2 = false;
        this.lt = 0.0f;
        this.rt = 0.0f;
        this.lx = 0.0f;
        this.ly = 0.0f;
        this.rx = 0.0f;
        this.ry = 0.0f;
        this.startHeld = false;
        this.startChord = false;
        this.startSent = false;
        this.selHeld = false;
        this.selChord = false;
        this.selSent = false;
        if (this.enabled) {
            send();
        }
    }

    public final boolean motion(MotionEvent e) {
        int i;
        Intrinsics.checkNotNullParameter(e, "e");
        int i2 = 0;
        if (!isPad(e.getSource()) || e.getAction() != 2) {
            return false;
        }
        if (!this.enabled) {
            return true;
        }
        GamepadMap.INSTANCE.onMotion(e);
        this.lx = GamepadMap.INSTANCE.analog(GamepadMap.Fn.LSX);
        this.ly = GamepadMap.INSTANCE.analog(GamepadMap.Fn.LSY);
        this.rx = GamepadMap.INSTANCE.analog(GamepadMap.Fn.RSX);
        this.ry = GamepadMap.INSTANCE.analog(GamepadMap.Fn.RSY);
        this.lt = GamepadMap.INSTANCE.analog(GamepadMap.Fn.LT);
        this.rt = GamepadMap.INSTANCE.analog(GamepadMap.Fn.RT);
        if (GamepadMap.INSTANCE.pressed(GamepadMap.Fn.RIGHT)) {
            i = 1;
        } else {
            i = GamepadMap.INSTANCE.pressed(GamepadMap.Fn.LEFT) ? -1 : 0;
        }
        this.hatX = i;
        if (GamepadMap.INSTANCE.pressed(GamepadMap.Fn.DOWN)) {
            i2 = 1;
        } else if (GamepadMap.INSTANCE.pressed(GamepadMap.Fn.UP)) {
            i2 = -1;
        }
        this.hatY = i2;
        send();
        return true;
    }
}
