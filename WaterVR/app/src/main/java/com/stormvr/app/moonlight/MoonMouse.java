package com.stormvr.app.moonlight;

import android.view.MotionEvent;
import android.view.View;
import com.limelight.nvstream.NvConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MoonMouse.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000bJ \u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0002J\u0006\u0010%\u001a\u00020\u001aJ\u0016\u0010&\u001a\u00020\r2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0018\u0010'\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020#H\u0002J \u0010(\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/stormvr/app/moonlight/MoonMouse;", "", "store", "Lcom/stormvr/app/moonlight/MoonlightStore;", "conn", "Lkotlin/Function0;", "Lcom/limelight/nvstream/NvConnection;", "say", "Lkotlin/Function1;", "", "", "(Lcom/stormvr/app/moonlight/MoonlightStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "absDown", "", "accX", "", "accY", "downT", "", "downX", "downY", "dragging", "lastScrollY", "lastX", "lastY", "maxPtr", "", "moved", "touchUnsupported", "warned", "absolute", "c", "v", "Landroid/view/View;", "ev", "Landroid/view/MotionEvent;", "avgY", "mode", "onTouch", "pad", "touch", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MoonMouse {
    private boolean absDown;
    private float accX;
    private float accY;
    private final Function0<NvConnection> conn;
    private long downT;
    private float downX;
    private float downY;
    private boolean dragging;
    private float lastScrollY;
    private float lastX;
    private float lastY;
    private int maxPtr;
    private boolean moved;
    private final Function1<String, Unit> say;
    private final MoonlightStore store;
    private boolean touchUnsupported;
    private boolean warned;

    /* JADX WARN: Multi-variable type inference failed */
    public MoonMouse(MoonlightStore store, Function0<? extends NvConnection> conn, Function1<? super String, Unit> say) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(conn, "conn");
        Intrinsics.checkNotNullParameter(say, "say");
        this.store = store;
        this.conn = (Function0) conn;
        this.say = (Function1) say;
    }

    public final int mode() {
        int m = this.store.mouseMode();
        if (m == 2 && this.touchUnsupported) {
            return 0;
        }
        return m;
    }

    public final boolean onTouch(View v, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(ev, "ev");
        NvConnection c = this.conn.invoke();
        if (c == null) {
            return true;
        }
        switch (mode()) {
            case 1:
                pad(c, ev);
                return true;
            case 2:
                touch(c, v, ev);
                return true;
            default:
                absolute(c, v, ev);
                return true;
        }
    }

    private final void absolute(NvConnection c, View v, MotionEvent ev) {
        int rw = this.store.width();
        int rh = this.store.height();
        switch (ev.getActionMasked()) {
            case 0:
                absolute$pos(ev, v, rw, rh, c);
                c.sendMouseButtonDown((byte) 1);
                this.absDown = true;
                break;
            case 1:
            case 3:
                absolute$pos(ev, v, rw, rh, c);
                if (this.absDown) {
                    c.sendMouseButtonUp((byte) 1);
                }
                this.absDown = false;
                break;
            case 2:
                absolute$pos(ev, v, rw, rh, c);
                break;
        }
    }

    private static final void absolute$pos(MotionEvent $ev, View $v, int rw, int rh, NvConnection $c) {
        int x = RangesKt.coerceIn((int) (($ev.getX() / RangesKt.coerceAtLeast($v.getWidth(), 1)) * rw), 0, rw - 1);
        int y = RangesKt.coerceIn((int) (($ev.getY() / RangesKt.coerceAtLeast($v.getHeight(), 1)) * rh), 0, rh - 1);
        $c.sendMousePosition((short) x, (short) y, (short) rw, (short) rh);
    }

    private final float avgY(MotionEvent ev) {
        float s = 0.0f;
        int pointerCount = ev.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            s += ev.getY(i);
        }
        int i2 = ev.getPointerCount();
        return s / Math.max(1, i2);
    }

    private final void pad(NvConnection c, MotionEvent ev) {
        switch (ev.getActionMasked()) {
            case 0:
                this.downT = ev.getEventTime();
                this.downX = ev.getX();
                this.downY = ev.getY();
                this.lastX = ev.getX();
                this.lastY = ev.getY();
                this.moved = false;
                this.dragging = false;
                this.maxPtr = 1;
                this.accX = 0.0f;
                this.accY = 0.0f;
                break;
            case 1:
                if (this.dragging) {
                    c.sendMouseButtonUp((byte) 1);
                } else if (!this.moved && ev.getEventTime() - this.downT < 280) {
                    byte b = this.maxPtr >= 2 ? (byte) 3 : (byte) 1;
                    c.sendMouseButtonDown(b);
                    c.sendMouseButtonUp(b);
                }
                this.dragging = false;
                this.moved = false;
                this.maxPtr = 0;
                break;
            case 2:
                if (ev.getPointerCount() >= 2) {
                    float y = avgY(ev);
                    float dy = y - this.lastScrollY;
                    this.lastScrollY = y;
                    if (Math.abs(dy) >= 1.0f) {
                        c.sendMouseHighResScroll((short) (4.0f * dy));
                        this.moved = true;
                    }
                } else {
                    float dx = ev.getX() - this.lastX;
                    float dy2 = ev.getY() - this.lastY;
                    this.lastX = ev.getX();
                    this.lastY = ev.getY();
                    if (((float) Math.hypot(ev.getX() - this.downX, ev.getY() - this.downY)) > 12.0f) {
                        this.moved = true;
                    }
                    if (!this.dragging && !this.moved && ev.getEventTime() - this.downT > 450) {
                        this.dragging = true;
                        c.sendMouseButtonDown((byte) 1);
                    }
                    this.accX += dx * 1.8f;
                    this.accY += dy2 * 1.8f;
                    int ix = (int) this.accX;
                    int iy = (int) this.accY;
                    if (ix != 0 || iy != 0) {
                        this.accX -= ix;
                        this.accY -= iy;
                        c.sendMouseMove((short) ix, (short) iy);
                    }
                }
                break;
            case 3:
                if (this.dragging) {
                    c.sendMouseButtonUp((byte) 1);
                }
                this.dragging = false;
                this.moved = false;
                this.maxPtr = 0;
                break;
            case 5:
                this.maxPtr = Math.max(this.maxPtr, ev.getPointerCount());
                this.lastScrollY = avgY(ev);
                break;
            case 6:
                int idx = ev.getActionIndex() != 0 ? (byte) 0 : (byte) 1;
                if (idx < ev.getPointerCount()) {
                    this.lastX = ev.getX(idx);
                    this.lastY = ev.getY(idx);
                }
                break;
        }
    }

    private final void touch(NvConnection c, View v, MotionEvent ev) {
        float w = RangesKt.coerceAtLeast(v.getWidth(), 1);
        float h = RangesKt.coerceAtLeast(v.getHeight(), 1);
        switch (ev.getActionMasked()) {
            case 0:
            case 5:
                touch$send(c, ev, w, h, this, (byte) 1, ev.getActionIndex());
                break;
            case 1:
            case 6:
                touch$send(c, ev, w, h, this, (byte) 2, ev.getActionIndex());
                break;
            case 2:
                int pointerCount = ev.getPointerCount();
                for (int i = 0; i < pointerCount; i++) {
                    touch$send(c, ev, w, h, this, (byte) 3, i);
                }
                break;
            case 3:
                c.sendTouchEvent((byte) 7, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (short) 0);
                break;
        }
    }

    private static final void touch$send(NvConnection $c, MotionEvent $ev, float w, float h, MoonMouse this$0, byte type, int i) {
        int rc = $c.sendTouchEvent(type, $ev.getPointerId(i), RangesKt.coerceIn($ev.getX(i) / w, 0.0f, 1.0f), RangesKt.coerceIn($ev.getY(i) / h, 0.0f, 1.0f), RangesKt.coerceIn($ev.getPressure(i), 0.0f, 1.0f), 0.0f, 0.0f, (short) 0);
        if (rc == -5501 && !this$0.touchUnsupported) {
            this$0.touchUnsupported = true;
            if (!this$0.warned) {
                this$0.warned = true;
                this$0.say.invoke("O PC não aceita toque (Sunshine antigo): usando mouse absoluto");
            }
        }
    }
}
