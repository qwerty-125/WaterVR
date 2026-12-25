package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PadView.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001rB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010P\u001a\u00020\b2\b\b\u0002\u0010Q\u001a\u00020\bH\u0002J\u0010\u0010R\u001a\u00020)2\u0006\u0010S\u001a\u00020TH\u0002J\u0006\u0010U\u001a\u00020\bJ\u0010\u0010V\u001a\u00020\u00112\u0006\u0010W\u001a\u00020\u0011H\u0002J\u001a\u0010X\u001a\u0004\u0018\u00010\u00182\u0006\u0010W\u001a\u00020\u00112\u0006\u0010Y\u001a\u00020\u0011H\u0002J\u0010\u0010Z\u001a\u0004\u0018\u00010\u001f2\u0006\u0010[\u001a\u00020\u0018J\u0006\u0010\\\u001a\u00020)J\u0010\u0010]\u001a\u00020)2\u0006\u0010S\u001a\u00020TH\u0014J\u0010\u0010^\u001a\u00020\n2\u0006\u0010_\u001a\u00020`H\u0002J\u0010\u0010a\u001a\u00020\n2\u0006\u0010_\u001a\u00020`H\u0016J \u0010b\u001a\u00020)2\u0006\u0010S\u001a\u00020T2\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020\nH\u0002J\u0010\u0010f\u001a\u00020d2\u0006\u0010g\u001a\u00020\u001fH\u0002J\b\u0010h\u001a\u00020)H\u0002J\u0006\u0010i\u001a\u00020)J\u0006\u0010j\u001a\u00020)J\u000e\u0010k\u001a\u00020)2\u0006\u0010l\u001a\u00020\u0011J\u0006\u0010m\u001a\u00020\nJ\b\u0010n\u001a\u00020\u0011H\u0002J\b\u0010o\u001a\u00020\u0011H\u0002J\b\u0010G\u001a\u00020\u0011H\u0002J\u0006\u0010p\u001a\u00020)J\u0006\u0010q\u001a\u00020)R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R$\u0010\"\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R*\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020)\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010:\u001a\u0004\u0018\u00010\u00182\b\u00109\u001a\u0004\u0018\u00010\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001aR\u000e\u0010<\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010>\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\r\"\u0004\b@\u0010\u000fR\u001a\u0010A\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\r\"\u0004\bC\u0010\u000fR\u000e\u0010D\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010I\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001e\u0010L\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bM\u0010KR\u001e\u0010N\u001a\u00020\b2\u0006\u00109\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bO\u0010$¨\u0006s"}, d2 = {"Lcom/stormvr/app/PadView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "prefs", "Landroid/content/SharedPreferences;", "(Landroid/content/Context;Landroid/content/SharedPreferences;)V", "bits", "", "v", "", "dots", "getDots", "()Z", "setDots", "(Z)V", "dragDx", "", "dragDy", "dragPtr", "editMode", "getEditMode", "setEditMode", "info", "", "getInfo", "()Ljava/lang/String;", "setInfo", "(Ljava/lang/String;)V", "items", "", "Lcom/stormvr/app/PadView$Item;", "getItems", "()Ljava/util/List;", "layout", "getLayout", "()I", "setLayout", "(I)V", "onChange", "Lkotlin/Function0;", "", "getOnChange", "()Lkotlin/jvm/functions/Function0;", "setOnChange", "(Lkotlin/jvm/functions/Function0;)V", "onMenu", "getOnMenu", "setOnMenu", "onSelect", "Lkotlin/Function1;", "getOnSelect", "()Lkotlin/jvm/functions/Function1;", "setOnSelect", "(Lkotlin/jvm/functions/Function1;)V", "p", "Landroid/graphics/Paint;", "<set-?>", "selectedId", "getSelectedId", "stickCx", "stickCy", "stickEnabled", "getStickEnabled", "setStickEnabled", "stickFloating", "getStickFloating", "setStickFloating", "stickOx", "stickOy", "stickPtr", "stickR", "stickScale", "stickX", "getStickX", "()F", "stickY", "getStickY", "touchBits", "getTouchBits", "accent", "a", "drawDots", "c", "Landroid/graphics/Canvas;", "enabledMask", "fx", "x", "hitItem", "y", "item", "id", "load", "onDraw", "onEdit", "e", "Landroid/view/MotionEvent;", "onTouchEvent", "outline", "r", "Landroid/graphics/RectF;", "round", "rectOf", "b", "releaseAll", "resetLayout", "save", "scaleSelected", "f", "selectedEnabled", "stickCenterX", "stickCenterY", "toggleFloating", "toggleSelected", "Item", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PadView extends View {
    private int bits;
    private boolean dots;
    private float dragDx;
    private float dragDy;
    private int dragPtr;
    private boolean editMode;
    private String info;
    private final List<Item> items;
    private int layout;
    private Function0<Unit> onChange;
    private Function0<Unit> onMenu;
    private Function1<? super String, Unit> onSelect;
    private final Paint p;
    private final SharedPreferences prefs;
    private String selectedId;
    private float stickCx;
    private float stickCy;
    private boolean stickEnabled;
    private boolean stickFloating;
    private float stickOx;
    private float stickOy;
    private int stickPtr;
    private final float stickR;
    private float stickScale;
    private volatile float stickX;
    private volatile float stickY;
    private volatile int touchBits;

    /* JADX INFO: compiled from: PadView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001c\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u001a\u0010&\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lcom/stormvr/app/PadView$Item;", "", "id", "", "label", "bit", "", "dcx", "", "dcy", "dw", "dh", "round", "", "(Ljava/lang/String;Ljava/lang/String;IFFFFZ)V", "getBit", "()I", "cx", "getCx", "()F", "setCx", "(F)V", "cy", "getCy", "setCy", "getDcx", "getDcy", "getDh", "getDw", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "getId", "()Ljava/lang/String;", "getLabel", "getRound", "scale", "getScale", "setScale", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Item {
        private final int bit;
        private float cx;
        private float cy;
        private final float dcx;
        private final float dcy;
        private final float dh;
        private final float dw;
        private boolean enabled;
        private final String id;
        private final String label;
        private final boolean round;
        private float scale;

        public Item(String id, String label, int bit, float dcx, float dcy, float dw, float dh, boolean round) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(label, "label");
            this.id = id;
            this.label = label;
            this.bit = bit;
            this.dcx = dcx;
            this.dcy = dcy;
            this.dw = dw;
            this.dh = dh;
            this.round = round;
            this.enabled = true;
            this.cx = this.dcx;
            this.cy = this.dcy;
            this.scale = 1.0f;
        }

        public final int getBit() {
            return this.bit;
        }

        public final float getDcx() {
            return this.dcx;
        }

        public final float getDcy() {
            return this.dcy;
        }

        public final float getDh() {
            return this.dh;
        }

        public final float getDw() {
            return this.dw;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean getRound() {
            return this.round;
        }

        public final float getCx() {
            return this.cx;
        }

        public final float getCy() {
            return this.cy;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final float getScale() {
            return this.scale;
        }

        public final void setCx(float f) {
            this.cx = f;
        }

        public final void setCy(float f) {
            this.cy = f;
        }

        public final void setEnabled(boolean z) {
            this.enabled = z;
        }

        public final void setScale(float f) {
            this.scale = f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadView(Context context, SharedPreferences prefs) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
        this.info = "";
        this.items = CollectionsKt.listOf(new Item[]{new Item("trigger", "Trigger", 2, 0.83f, 0.89f, 0.3f, 0.2f, false), new Item("r2", "R2", 256, 0.5f, 0.89f, 0.28f, 0.2f, false), new Item("grip", "Grip", 1, 0.17f, 0.89f, 0.28f, 0.2f, false), new Item("a", "A", 4, 0.62f, 0.62f, 0.19f, 0.19f, true), new Item("b", "B", 8, 0.86f, 0.62f, 0.19f, 0.19f, true), new Item("x", "X", 16, 0.62f, 0.47f, 0.15f, 0.15f, true), new Item("y", "Y", 32, 0.86f, 0.47f, 0.15f, 0.15f, true), new Item("start", "Start", 64, 0.74f, 0.36f, 0.3f, 0.07f, false), new Item("l3", "L3", 128, 0.27f, 0.42f, 0.14f, 0.14f, true)});
        this.stickEnabled = true;
        this.stickCx = 0.27f;
        this.stickCy = 0.64f;
        this.stickScale = 1.0f;
        this.stickR = 0.21f;
        this.p = new Paint(1);
        this.stickPtr = -1;
        this.dragPtr = -1;
        load();
    }

    public final int getTouchBits() {
        return this.touchBits;
    }

    public final float getStickX() {
        return this.stickX;
    }

    public final float getStickY() {
        return this.stickY;
    }

    public final int getLayout() {
        return this.layout;
    }

    public final void setLayout(int v) {
        this.layout = v;
        invalidate();
    }

    public final String getInfo() {
        return this.info;
    }

    public final void setInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.info = str;
    }

    public final boolean getDots() {
        return this.dots;
    }

    public final void setDots(boolean v) {
        this.dots = v;
        invalidate();
    }

    public final Function0<Unit> getOnMenu() {
        return this.onMenu;
    }

    public final void setOnMenu(Function0<Unit> function0) {
        this.onMenu = function0;
    }

    public final Function0<Unit> getOnChange() {
        return this.onChange;
    }

    public final void setOnChange(Function0<Unit> function0) {
        this.onChange = function0;
    }

    public final Function1<String, Unit> getOnSelect() {
        return (Function1) this.onSelect;
    }

    public final void setOnSelect(Function1<? super String, Unit> function1) {
        this.onSelect = function1;
    }

    public final boolean getEditMode() {
        return this.editMode;
    }

    public final void setEditMode(boolean v) {
        this.editMode = v;
        if (!v) {
            this.selectedId = null;
            Function1<? super String, Unit> function1 = this.onSelect;
            if (function1 != null) {
                function1.invoke(null);
            }
        }
        releaseAll();
        invalidate();
    }

    public final String getSelectedId() {
        return this.selectedId;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final boolean getStickEnabled() {
        return this.stickEnabled;
    }

    public final void setStickEnabled(boolean z) {
        this.stickEnabled = z;
    }

    public final boolean getStickFloating() {
        return this.stickFloating;
    }

    public final void setStickFloating(boolean z) {
        this.stickFloating = z;
    }

    private final float fx(float x) {
        return this.layout == 1 ? 1.0f - x : x;
    }

    public final Item item(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = this.items;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            Item it2 = (Item) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (Item) element$iv;
            }
        }
        element$iv = null;
        return (Item) element$iv;
    }

    public final int enabledMask() {
        int m = 0;
        for (Item i : this.items) {
            if (i.getEnabled()) {
                m |= i.getBit();
            }
        }
        return m;
    }

    private final RectF rectOf(Item b) {
        float cx = fx(b.getCx()) * getWidth();
        float cy = b.getCy() * getHeight();
        float hw = ((b.getDw() * b.getScale()) * getWidth()) / 2.0f;
        float hh = b.getRound() ? hw : ((b.getDh() * b.getScale()) * getHeight()) / 2.0f;
        return new RectF(cx - hw, cy - hh, cx + hw, cy + hh);
    }

    private final float stickR() {
        return this.stickR * this.stickScale * getWidth();
    }

    private final float stickCenterX() {
        return fx(this.stickCx) * getWidth();
    }

    private final float stickCenterY() {
        return this.stickCy * getHeight();
    }

    public final void load() {
        List v;
        Iterator<Item> it = this.items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Item i = it.next();
            String string = this.prefs.getString("pad_" + i.getId(), null);
            if (string != null && (v = KtDefaults.split((CharSequence) string, new String[]{"|"}, false, 0, 6, (Object) null)) != null && v.size() >= 4) {
                i.setEnabled(Intrinsics.areEqual(v.get(0), "1"));
                Float floatOrNull = StringsKt.toFloatOrNull((String) v.get(1));
                i.setCx(floatOrNull != null ? floatOrNull.floatValue() : i.getDcx());
                Float floatOrNull2 = StringsKt.toFloatOrNull((String) v.get(2));
                i.setCy(floatOrNull2 != null ? floatOrNull2.floatValue() : i.getDcy());
                Float floatOrNull3 = StringsKt.toFloatOrNull((String) v.get(3));
                i.setScale(RangesKt.coerceIn(floatOrNull3 != null ? floatOrNull3.floatValue() : 1.0f, 0.5f, 2.2f));
            }
        }
        String string2 = this.prefs.getString("pad_stick", null);
        List s = string2 != null ? KtDefaults.split((CharSequence) string2, new String[]{"|"}, false, 0, 6, (Object) null) : null;
        if (s != null && s.size() >= 5) {
            this.stickEnabled = Intrinsics.areEqual(s.get(0), "1");
            Float floatOrNull4 = StringsKt.toFloatOrNull((String) s.get(1));
            this.stickCx = floatOrNull4 != null ? floatOrNull4.floatValue() : 0.27f;
            Float floatOrNull5 = StringsKt.toFloatOrNull((String) s.get(2));
            this.stickCy = floatOrNull5 != null ? floatOrNull5.floatValue() : 0.64f;
            Float floatOrNull6 = StringsKt.toFloatOrNull((String) s.get(3));
            this.stickScale = RangesKt.coerceIn(floatOrNull6 != null ? floatOrNull6.floatValue() : 1.0f, 0.5f, 2.2f);
            this.stickFloating = Intrinsics.areEqual(s.get(4), "1");
        }
    }

    public final void save() {
        SharedPreferences.Editor e = this.prefs.edit();
        Iterator<Item> it = this.items.iterator();
        while (true) {
            String str = "1";
            if (!it.hasNext()) {
                break;
            }
            Item i = it.next();
            String str2 = "pad_" + i.getId();
            if (!i.getEnabled()) {
                str = "0";
            }
            e.putString(str2, str + "|" + i.getCx() + "|" + i.getCy() + "|" + i.getScale());
        }
        e.putString("pad_stick", (this.stickEnabled ? "1" : "0") + "|" + this.stickCx + "|" + this.stickCy + "|" + this.stickScale + "|" + (this.stickFloating ? "1" : "0"));
        e.apply();
    }

    public final void resetLayout() {
        for (Item i : this.items) {
            i.setEnabled(true);
            i.setCx(i.getDcx());
            i.setCy(i.getDcy());
            i.setScale(1.0f);
        }
        this.stickEnabled = true;
        this.stickFloating = false;
        this.stickCx = 0.27f;
        this.stickCy = 0.64f;
        this.stickScale = 1.0f;
        save();
        invalidate();
    }

    public final boolean selectedEnabled() {
        if (Intrinsics.areEqual(this.selectedId, "stick")) {
            return this.stickEnabled;
        }
        String str = this.selectedId;
        if (str == null) {
            str = "";
        }
        Item item = item(str);
        if (item != null) {
            return item.getEnabled();
        }
        return false;
    }

    public final void toggleSelected() {
        String id = this.selectedId;
        if (id == null) {
            return;
        }
        if (Intrinsics.areEqual(id, "stick")) {
            this.stickEnabled = !this.stickEnabled;
        } else {
            Item it = item(id);
            if (it != null) {
                it.setEnabled(!it.getEnabled());
            }
        }
        save();
        invalidate();
        Function0<Unit> function0 = this.onChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void scaleSelected(float f) {
        String id = this.selectedId;
        if (id == null) {
            return;
        }
        if (Intrinsics.areEqual(id, "stick")) {
            this.stickScale = RangesKt.coerceIn(this.stickScale * f, 0.5f, 2.2f);
        } else {
            Item it = item(id);
            if (it != null) {
                it.setScale(RangesKt.coerceIn(it.getScale() * f, 0.5f, 2.2f));
            }
        }
        save();
        invalidate();
    }

    public final void toggleFloating() {
        this.stickFloating = !this.stickFloating;
        save();
        invalidate();
    }

    private final int accent(int a) {
        return Color.argb(a, 0, 119, 247);
    }

    static /* synthetic */ int accent$default(PadView padView, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 255;
        }
        return padView.accent(i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        boolean z;
        Intrinsics.checkNotNullParameter(c, "c");
        this.p.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), Color.rgb(6, 12, 18), Color.rgb(10, 24, 39), Shader.TileMode.CLAMP));
        this.p.setStyle(Paint.Style.FILL);
        c.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.p);
        this.p.setShader(null);
        if (this.dots) {
            drawDots(c);
        }
        this.p.setTextAlign(Paint.Align.CENTER);
        this.p.setTextSize(getWidth() * 0.045f);
        this.p.setColor(Color.argb(200, 255, 255, 255));
        c.drawText(this.editMode ? "MODO EDIÇÃO — arraste os itens" : this.info, getWidth() / 2.0f, getHeight() * 0.07f, this.p);
        this.p.setColor(Color.argb(130, 143, 198, 255));
        this.p.setTextSize(getWidth() * 0.035f);
        c.drawText(this.editMode ? "toque num item para ativar/desativar ou mudar o tamanho" : "Aponte com a borda de cima do celular", getWidth() / 2.0f, getHeight() * 0.13f, this.p);
        this.p.setColor(Color.argb(200, 255, 255, 255));
        this.p.setTextSize(getWidth() * 0.09f);
        c.drawText("≡", getWidth() * 0.92f, getHeight() * 0.06f, this.p);
        if (this.stickEnabled || this.editMode) {
            float sr = stickR();
            boolean active = this.stickPtr >= 0;
            float scx = active ? this.stickOx : stickCenterX();
            float scy = active ? this.stickOy : stickCenterY();
            boolean dim = !this.stickEnabled;
            this.p.setStyle(Paint.Style.FILL);
            this.p.setColor(dim ? Color.argb(60, 49, 77, 107) : (!this.stickFloating || active || this.editMode) ? Color.rgb(17, 37, 57) : Color.argb(60, 24, 52, 79));
            c.drawCircle(scx, scy, sr, this.p);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeWidth(4.0f);
            this.p.setColor(dim ? Color.argb(90, 0, 119, 247) : accent((!this.stickFloating || active) ? 255 : 120));
            c.drawCircle(scx, scy, sr, this.p);
            this.p.setStyle(Paint.Style.FILL);
            this.p.setColor(dim ? Color.argb(80, 99, 174, 255) : Color.rgb(42, 144, 255));
            c.drawCircle((this.stickX * sr * 0.7f) + scx, scy - ((this.stickY * sr) * 0.7f), 0.36f * sr, this.p);
            if (this.editMode || (this.stickFloating && !active)) {
                this.p.setColor(Color.argb(150, 255, 255, 255));
                this.p.setTextSize(getWidth() * 0.032f);
                c.drawText(this.stickFloating ? "analógico (flutuante)" : "analógico", scx, scy + sr + (getWidth() * 0.045f), this.p);
            }
            if (this.editMode && Intrinsics.areEqual(this.selectedId, "stick")) {
                z = true;
                outline(c, new RectF(scx - sr, scy - sr, scx + sr, scy + sr), true);
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        for (Item b : this.items) {
            if (b.getEnabled() || this.editMode) {
                RectF r = rectOf(b);
                boolean on = (this.editMode || (this.bits & b.getBit()) == 0) ? false : z;
                this.p.setStyle(Paint.Style.FILL);
                this.p.setColor(b.getEnabled() ? on ? Color.rgb(99, 174, 255) : Color.rgb(22, 45, 67) : Color.argb(60, 51, 72, 93));
                if (b.getRound()) {
                    c.drawOval(r, this.p);
                } else {
                    c.drawRoundRect(r, 26.0f, 26.0f, this.p);
                }
                this.p.setStyle(Paint.Style.STROKE);
                this.p.setStrokeWidth(3.0f);
                this.p.setColor(accent(b.getEnabled() ? 230 : 80));
                if (b.getRound()) {
                    c.drawOval(r, this.p);
                } else {
                    c.drawRoundRect(r, 26.0f, 26.0f, this.p);
                }
                this.p.setStyle(Paint.Style.FILL);
                this.p.setColor(on ? Color.rgb(5, 16, 26) : b.getEnabled() ? -1 : Color.argb(110, 255, 255, 255));
                this.p.setTextSize(getWidth() * 0.05f);
                c.drawText(b.getLabel(), r.centerX(), r.centerY() + (this.p.getTextSize() * 0.35f), this.p);
                if (this.editMode && Intrinsics.areEqual(this.selectedId, b.getId())) {
                    outline(c, r, b.getRound());
                    z = true;
                } else {
                    z = true;
                }
            }
        }
    }

    private final void drawDots(Canvas c) {
        float r = getWidth() * 0.034f;
        this.p.setStyle(Paint.Style.FILL);
        this.p.setColor(-1);
        int n = DotPattern.INSTANCE.getN();
        for (int k = 0; k < n; k++) {
            c.drawCircle(DotPattern.INSTANCE.getU()[k] * getWidth(), DotPattern.INSTANCE.getV()[k] * getHeight(), r, this.p);
        }
    }

    private final void outline(Canvas c, RectF r, boolean round) {
        RectF q = new RectF(r);
        q.inset(-10.0f, -10.0f);
        this.p.setStyle(Paint.Style.STROKE);
        this.p.setStrokeWidth(5.0f);
        this.p.setColor(-1);
        this.p.setPathEffect(new DashPathEffect(new float[]{18.0f, 12.0f}, 0.0f));
        Paint paint = this.p;
        if (round) {
            c.drawOval(q, paint);
        } else {
            c.drawRoundRect(q, 30.0f, 30.0f, paint);
        }
        this.p.setPathEffect(null);
        this.p.setStyle(Paint.Style.FILL);
    }

    private final void releaseAll() {
        this.stickPtr = -1;
        this.bits = 0;
        this.touchBits = 0;
        this.stickX = 0.0f;
        this.stickY = 0.0f;
        this.dragPtr = -1;
        Function0<Unit> function0 = this.onChange;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final String hitItem(float x, float y) {
        for (Item b : CollectionsKt.reversed(this.items)) {
            RectF r = rectOf(b);
            RectF $this$hitItem_u24lambda_u244_u24lambda_u243 = new RectF(r);
            $this$hitItem_u24lambda_u244_u24lambda_u243.inset(-8.0f, -8.0f);
            if ($this$hitItem_u24lambda_u244_u24lambda_u243.contains(x, y)) {
                return b.getId();
            }
        }
        float sr = stickR();
        if (((float) Math.hypot(x - stickCenterX(), y - stickCenterY())) <= 1.1f * sr) {
            return "stick";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final boolean onEdit(MotionEvent e) {
        Pair pair;
        switch (e.getActionMasked()) {
            case 0:
                if (e.getX() > getWidth() * 0.8f && e.getY() < getHeight() * 0.1f) {
                    Function0<Unit> function0 = this.onMenu;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return true;
                }
                String id = hitItem(e.getX(), e.getY());
                this.selectedId = id;
                Function1<? super String, Unit> function1 = this.onSelect;
                if (function1 != null) {
                    function1.invoke(id);
                }
                if (id != null) {
                    this.dragPtr = e.getPointerId(0);
                    if (Intrinsics.areEqual(id, "stick")) {
                        pair = new Pair(Float.valueOf(stickCenterX()), Float.valueOf(stickCenterY()));
                    } else {
                        Item it = item(id);
                        Intrinsics.checkNotNull(it);
                        pair = new Pair(Float.valueOf(fx(it.getCx()) * getWidth()), Float.valueOf(it.getCy() * getHeight()));
                    }
                    float cx = ((Number) pair.component1()).floatValue();
                    float cy = ((Number) pair.component2()).floatValue();
                    this.dragDx = cx - e.getX();
                    this.dragDy = cy - e.getY();
                }
                invalidate();
                return true;
            case 1:
            case 3:
                this.dragPtr = -1;
                save();
                return true;
            case 2:
                String id2 = this.selectedId;
                int i = e.findPointerIndex(this.dragPtr);
                if (id2 != null && i >= 0 && getWidth() > 0 && getHeight() > 0) {
                    float nx = fx(RangesKt.coerceIn((e.getX(i) + this.dragDx) / getWidth(), 0.04f, 0.96f));
                    float ny = RangesKt.coerceIn((e.getY(i) + this.dragDy) / getHeight(), 0.1f, 0.97f);
                    if (Intrinsics.areEqual(id2, "stick")) {
                        this.stickCx = nx;
                        this.stickCy = ny;
                    } else {
                        Item it2 = item(id2);
                        if (it2 != null) {
                            it2.setCx(nx);
                            it2.setCy(ny);
                        }
                    }
                    invalidate();
                }
                return true;
            default:
                return true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent e) {
        float sr;
        boolean z;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.editMode) {
            return onEdit(e);
        }
        int act = e.getActionMasked();
        if (act == 0 && e.getX() > getWidth() * 0.8f && e.getY() < getHeight() * 0.1f) {
            Function0<Unit> function0 = this.onMenu;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (this.stickEnabled && this.stickPtr < 0 && (act == 0 || act == 5)) {
            int i = e.getActionIndex();
            float x = e.getX(i);
            float y = e.getY(i);
            Iterable $this$any$iv = this.items;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        Item it2 = (Item) element$iv;
                        if (it2.getEnabled() && rectOf(it2).contains(x, y)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            boolean onButton = z;
            boolean inStick = ((float) Math.hypot((double) (x - stickCenterX()), (double) (y - stickCenterY()))) <= stickR() * 1.25f;
            boolean menuZone = x > ((float) getWidth()) * 0.8f && y < ((float) getHeight()) * 0.1f;
            if (!onButton && !menuZone && (this.stickFloating || inStick)) {
                this.stickPtr = e.getPointerId(i);
                if (this.stickFloating) {
                    this.stickOx = x;
                    this.stickOy = y;
                } else {
                    this.stickOx = stickCenterX();
                    this.stickOy = stickCenterY();
                }
            }
        }
        int i2 = 6;
        if (act == 1 || act == 3) {
            this.stickPtr = -1;
        } else if (act == 6 && e.getPointerId(e.getActionIndex()) == this.stickPtr) {
            this.stickPtr = -1;
        }
        int nb = 0;
        float sx = 0.0f;
        float sy = 0.0f;
        if (act != 1 && act != 3) {
            float sr2 = stickR();
            int i3 = 0;
            int pointerCount = e.getPointerCount();
            while (i3 < pointerCount) {
                if (act == i2 && i3 == e.getActionIndex()) {
                    sr = sr2;
                } else {
                    float x2 = e.getX(i3);
                    float y2 = e.getY(i3);
                    if (e.getPointerId(i3) == this.stickPtr) {
                        float dx = x2 - this.stickOx;
                        float dy = y2 - this.stickOy;
                        int nb2 = nb;
                        sr = sr2;
                        float len = (float) Math.hypot(dx, dy);
                        if (len > 1.0f) {
                            float k = len > sr ? sr / len : 1.0f;
                            float sx2 = RangesKt.coerceIn((dx * k) / sr, -1.0f, 1.0f);
                            sy = RangesKt.coerceIn(((-dy) * k) / sr, -1.0f, 1.0f);
                            sx = sx2;
                        }
                        nb = nb2;
                    } else {
                        sr = sr2;
                        for (Item b : this.items) {
                            if (b.getEnabled() && rectOf(b).contains(x2, y2)) {
                                nb |= b.getBit();
                            }
                        }
                    }
                }
                i3++;
                sr2 = sr;
                i2 = 6;
            }
        }
        this.bits = nb;
        this.touchBits = nb;
        this.stickX = sx;
        this.stickY = sy;
        invalidate();
        Function0<Unit> function1 = this.onChange;
        if (function1 != null) {
            function1.invoke();
            return true;
        }
        return true;
    }
}
