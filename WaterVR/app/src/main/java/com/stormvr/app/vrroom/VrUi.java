package com.stormvr.app.vrroom;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import com.stormvr.app.applauncher.ExternalAppSession;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VrUi.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b!\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b \u0018\u0000 Â\u00012\u00020\u0001:\u0002Â\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0002J\u001b\u0010\u0098\u0001\u001a\u00020[2\u0007\u0010\u0099\u0001\u001a\u00020C2\u0007\u0010\u009a\u0001\u001a\u00020CH\u0002J\u0012\u0010\u009b\u0001\u001a\u00020C2\u0007\u0010\u009c\u0001\u001a\u00020\u0004H\u0002J\u0007\u0010\u009d\u0001\u001a\u00020\u0004J:\u0010\u009e\u0001\u001a\u00030\u0097\u00012\b\u0010\u009f\u0001\u001a\u00030 \u00012\u0007\u0010¡\u0001\u001a\u00020\u00042\b\u0010¢\u0001\u001a\u00030£\u00012\b\u0010¤\u0001\u001a\u00030£\u00012\u0007\u0010¥\u0001\u001a\u00020\u0004H\u0002J\b\u0010¦\u0001\u001a\u00030\u0097\u0001J\u001a\u0010§\u0001\u001a\u00030\u0097\u00012\u0007\u0010¨\u0001\u001a\u00020C2\u0007\u0010©\u0001\u001a\u00020CJ\u001a\u0010ª\u0001\u001a\u00030\u0097\u00012\u0007\u0010«\u0001\u001a\u00020C2\u0007\u0010¬\u0001\u001a\u00020CJ\b\u0010\u00ad\u0001\u001a\u00030\u0097\u0001J\u0012\u0010®\u0001\u001a\u00020\u00042\u0007\u0010\u009c\u0001\u001a\u00020\u0004H\u0002J\u001b\u0010¯\u0001\u001a\u00020\b2\b\u0010\u009a\u0001\u001a\u00030£\u00012\b\u0010°\u0001\u001a\u00030£\u0001J\u001b\u0010±\u0001\u001a\u00020\u00042\b\u0010\u009a\u0001\u001a\u00030£\u00012\b\u0010°\u0001\u001a\u00030£\u0001J\u0012\u0010²\u0001\u001a\u00020C2\u0007\u0010³\u0001\u001a\u00020[H\u0002J\u0012\u0010´\u0001\u001a\u00020C2\u0007\u0010\u009c\u0001\u001a\u00020\u0004H\u0002J\n\u0010µ\u0001\u001a\u00030\u0097\u0001H\u0002J\"\u0010¶\u0001\u001a\u00020\u00042\u0007\u0010·\u0001\u001a\u00020\u00042\u0007\u0010¸\u0001\u001a\u00020\u00042\u0007\u0010¹\u0001\u001a\u00020\u0004J\u0011\u0010º\u0001\u001a\u00030\u0097\u00012\u0007\u0010»\u0001\u001a\u00020\bJ\u0011\u0010¼\u0001\u001a\u00030\u0097\u00012\u0007\u0010»\u0001\u001a\u00020\bJ\u0011\u0010½\u0001\u001a\u00030\u0097\u00012\u0007\u0010¾\u0001\u001a\u00020\bJ\u0013\u0010¿\u0001\u001a\u00030£\u00012\u0007\u0010À\u0001\u001a\u00020FH\u0002J\u001b\u0010Á\u0001\u001a\u00020\u00042\b\u0010\u009a\u0001\u001a\u00030£\u00012\b\u0010°\u0001\u001a\u00030£\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR\u001a\u0010\u001f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR\u0011\u0010\"\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010$\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u001a\u0010&\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\n\"\u0004\b(\u0010\fR\u001a\u0010)\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\n\"\u0004\b+\u0010\fR\u001a\u0010,\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0012\"\u0004\b.\u0010\u0014R\u001a\u0010/\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\n\"\u0004\b1\u0010\fR\u001a\u00102\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\n\"\u0004\b4\u0010\fR\u001a\u00105\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0012\"\u0004\b7\u0010\u0014R\u001a\u00108\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\n\"\u0004\b:\u0010\fR\u001a\u0010;\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0012\"\u0004\b=\u0010\u0014R\u001a\u0010>\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\n\"\u0004\b@\u0010\fR\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010DR\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010G\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\n\"\u0004\bI\u0010\fR\u001a\u0010J\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0012\"\u0004\bL\u0010\u0014R\u001a\u0010M\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0012\"\u0004\bO\u0010\u0014R\u0011\u0010P\u001a\u00020Q¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u001a\u0010T\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\n\"\u0004\bV\u0010\fR\u0011\u0010W\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\u001bR!\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020[0Zj\b\u0012\u0004\u0012\u00020[`\\¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0016\u0010_\u001a\b\u0012\u0004\u0012\u00020C0BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010DR\u001a\u0010`\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\n\"\u0004\bb\u0010\fR\u001e\u0010d\u001a\u00020\b2\u0006\u0010c\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\be\u0010\nR\u0011\u0010f\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u001bR\u001a\u0010h\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\n\"\u0004\bj\u0010\fR\u000e\u0010k\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010m\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\u001bR\u0011\u0010o\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bp\u0010\u001bR\u0011\u0010q\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\br\u0010\u001bR\u001e\u0010s\u001a\u0012\u0012\u0004\u0012\u00020\u00040Zj\b\u0012\u0004\u0012\u00020\u0004`\\X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010t\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0u0Zj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0u`\\¢\u0006\b\n\u0000\u001a\u0004\bv\u0010^R\u001a\u0010w\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\n\"\u0004\by\u0010\fR\u001a\u0010z\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\n\"\u0004\b|\u0010\fR\u001a\u0010}\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\n\"\u0004\b\u007f\u0010\fR\u001d\u0010\u0080\u0001\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\n\"\u0005\b\u0082\u0001\u0010\fR\u0013\u0010\u0083\u0001\u001a\u00020\u0019¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u001bR\u001d\u0010\u0085\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u0012\"\u0005\b\u0087\u0001\u0010\u0014R\u0013\u0010\u0088\u0001\u001a\u00020Q¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010SR\u0018\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020F0BX\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008b\u0001R\u0013\u0010\u008c\u0001\u001a\u00020\u0019¢\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u001bR\u001d\u0010\u008e\u0001\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010\n\"\u0005\b\u0090\u0001\u0010\fR\u001f\u0010\u0091\u0001\u001a\u00020CX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006Ã\u0001"}, d2 = {"Lcom/stormvr/app/vrroom/VrUi;", "", "()V", "PURPLE", "", "PURPLE_DK", "PURPLE_LT", "adjPage", "", "getAdjPage", "()Z", "setAdjPage", "(Z)V", "aimEye", "getAimEye", "setAimEye", "alphaPct", "getAlphaPct", "()I", "setAlphaPct", "(I)V", "bgPct", "getBgPct", "setBgPct", "bright", "Lcom/stormvr/app/vrroom/UiPanel;", "getBright", "()Lcom/stormvr/app/vrroom/UiPanel;", "brightOn", "getBrightOn", "setBrightOn", "camOn", "getCamOn", "setCamOn", "cbHud", "getCbHud", "cbSplash", "getCbSplash", "curvedOn", "getCurvedOn", "setCurvedOn", "dofOn", "getDofOn", "setDofOn", "dofState", "getDofState", "setDofState", "editing", "getEditing", "setEditing", "endAvail", "getEndAvail", "setEndAvail", "fps", "getFps", "setFps", "handsOn", "getHandsOn", "setHandsOn", "handsState", "getHandsState", "setHandsState", "hlaserOn", "getHlaserOn", "setHlaserOn", "icons", "", "", "[Ljava/lang/String;", "kbBar", "Landroid/graphics/RectF;", "kbBarHot", "getKbBarHot", "setKbBarHot", "kbFlash", "getKbFlash", "setKbFlash", "kbFocus", "getKbFocus", "setKbFocus", "kbHov", "", "getKbHov", "()[I", "kbOn", "getKbOn", "setKbOn", "keyboard", "getKeyboard", "keys", "Ljava/util/ArrayList;", "Lcom/stormvr/app/vrroom/Key;", "Lkotlin/collections/ArrayList;", "getKeys", "()Ljava/util/ArrayList;", "labels", "liteOn", "getLiteOn", "setLiteOn", "<set-?>", "menuOpen", "getMenuOpen", "notice", "getNotice", "padMode", "getPadMode", "setPadMode", "paint", "Landroid/graphics/Paint;", "radial", "getRadial", "rect", "getRect", "ring", "getRing", "rowOf", "rows", "", "getRows", "s2On", "getS2On", "setS2On", "s2Page", "getS2Page", "setS2Page", "screenHidden", "getScreenHidden", "setScreenHidden", "shift", "getShift", "setShift", "status", "getStatus", "tbFlash", "getTbFlash", "setTbFlash", "tbHov", "getTbHov", "tbRects", "[Landroid/graphics/RectF;", "toolbar", "getToolbar", "twoOn", "getTwoOn", "setTwoOn", "url", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "buildKeyboard", "", "ch", "l", "u", "compactLabel", "i", "defaultFocus", "drawIcon", "c", "Landroid/graphics/Canvas;", "id", "cx", "", "cy", "col", "drawKeyboard", "drawNotice", "title", "text", "drawStatus", "l1", "l2", "drawToolbar", "hl", "inKbBar", "v", "keyAt", "keyLabel", "k", "labelOf", "layoutToolbar", "navigate", "from", "dx", "dy", "openAdjPage", "on", "openS2Page", "setMenu", "open", "textY", "r", "toolbarAt", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VrUi {
    public static final int B_ADJ = 21;
    public static final int B_AL_DN = 23;
    public static final int B_AL_UP = 24;
    public static final int B_BACK = 0;
    public static final int B_BACKMENU = 22;
    public static final int B_BG_DN = 25;
    public static final int B_BG_UP = 26;
    public static final int B_BRIGHT = 35;
    public static final int B_CAM = 14;
    public static final int B_CENTER = 15;
    public static final int B_CLOSEMENU = 20;
    public static final int B_COUNT = 37;
    public static final int B_CURVE = 8;
    public static final int B_DOF = 9;
    public static final int B_END = 36;
    public static final int B_EXIT = 16;
    public static final int B_FWD = 1;
    public static final int B_HANDS = 10;
    public static final int B_HIDE = 19;
    public static final int B_HLASER = 11;
    public static final int B_HOME = 3;
    public static final int B_KB = 7;
    public static final int B_LITE = 13;
    public static final int B_MENU = 18;
    public static final int B_RELOAD = 2;
    public static final int B_S2BIG = 33;
    public static final int B_S2D = 32;
    public static final int B_S2L = 29;
    public static final int B_S2PAGE = 27;
    public static final int B_S2R = 30;
    public static final int B_S2SM = 34;
    public static final int B_S2TOG = 28;
    public static final int B_S2U = 31;
    public static final int B_TVHOME = 17;
    public static final int B_TWO = 12;
    public static final int B_URL = 4;
    public static final int B_ZM = 5;
    public static final int B_ZP = 6;
    public static final float KB_BAR_ZONE = 76.0f;
    public static final int K_BKSP = 1;
    public static final int K_CHAR = 0;
    public static final int K_CLOSE = 5;
    public static final int K_DOTCOM = 6;
    public static final int K_ENTER = 2;
    public static final int K_FN = 7;
    public static final int K_SHIFT = 3;
    public static final int K_SPACE = 4;
    public static final float TB_BTN = 150.0f;
    public static final float TB_GAP = 10.0f;
    public static final float TB_ICON_K = 1.75f;
    private final int PURPLE;
    private final int PURPLE_DK;
    private final int PURPLE_LT;
    private volatile boolean adjPage;
    private boolean aimEye;
    private volatile boolean brightOn;
    private boolean camOn;
    private boolean curvedOn;
    private boolean dofOn;
    private int dofState;
    private boolean editing;
    private volatile boolean endAvail;
    private volatile int fps;
    private boolean handsOn;
    private int handsState;
    private boolean hlaserOn;
    private final RectF kbBar;
    private volatile boolean kbBarHot;
    private int kbFlash;
    private int kbFocus;
    private final int[] kbHov;
    private boolean kbOn;
    private final ArrayList<Key> keys;
    private boolean liteOn;
    private volatile boolean menuOpen;
    private volatile boolean padMode;
    private final ArrayList<Integer> rowOf;
    private final ArrayList<List<Key>> rows;
    private volatile boolean s2On;
    private volatile boolean s2Page;
    private volatile boolean screenHidden;
    private boolean shift;
    private int tbFlash;
    private final int[] tbHov;
    private final RectF[] tbRects;
    private boolean twoOn;
    private String url;
    private final UiPanel toolbar = new UiPanel(3000, 200);
    private final UiPanel keyboard = new UiPanel(1400, VrState.KB_H);
    private final UiPanel status = new UiPanel(1400, 120);
    private final UiPanel notice = new UiPanel(1400, 200);
    private final UiPanel radial = new UiPanel(768, 768);
    private final UiPanel rect = new UiPanel(900, 520);
    private final UiPanel bright = new UiPanel(900, 300);
    private final UiPanel cbHud = new UiPanel(1600, ExternalAppSession.H);
    private final UiPanel cbSplash = new UiPanel(1600, ExternalAppSession.H);
    private final UiPanel ring = new UiPanel(256, 256);
    private final Paint paint = new Paint(1);
    private final String[] labels = {"Voltar", "Avançar", "Recarregar", "Início", "", "Z−", "Z+", "Teclado", "Curva", "6DoF", "Mãos", "Ponteiro", "2 Mãos", "Leve", "Câmera", "Centrar", "Sair", "Home", "Menu", "Fechar tela", "✕  Fechar menu", "Ajustes  ▸", "‹  Botões", "Tela  −", "Tela  +", "Fundo  −", "Fundo  +", "Tela 2  ▸", "2ª tela", "◀", "▶", "▲", "▼", "−", "+", "Brilho", "Encerrar"};
    private final String[] icons = {"◀", "▶", "⟳", "⌂", "", "", "", "⌨", "", "", "", "", "", "", "", "", "", "▣", "☰", ""};
    private volatile int alphaPct = 100;
    private volatile int bgPct = 100;

    public VrUi() {
        RectF[] rectFArr = new RectF[37];
        for (int i = 0; i < 37; i++) {
            rectFArr[i] = new RectF();
        }
        this.tbRects = rectFArr;
        this.tbHov = new int[]{-1, -1};
        this.tbFlash = -1;
        this.url = "";
        this.curvedOn = true;
        this.dofOn = true;
        this.handsOn = true;
        this.hlaserOn = true;
        this.aimEye = true;
        this.rows = new ArrayList<>();
        this.keys = new ArrayList<>();
        this.rowOf = new ArrayList<>();
        this.kbHov = new int[]{-1, -1};
        this.kbFocus = -1;
        this.kbFlash = -1;
        this.kbBar = new RectF(440.0f, 552.0f, 960.0f, 592.0f);
        layoutToolbar();
        buildKeyboard();
        drawToolbar();
        drawKeyboard();
        this.PURPLE = Color.rgb(0, 119, 247);
        this.PURPLE_DK = Color.rgb(25, 72, 120);
        this.PURPLE_LT = Color.rgb(99, 174, 255);
    }

    public final UiPanel getToolbar() {
        return this.toolbar;
    }

    public final UiPanel getKeyboard() {
        return this.keyboard;
    }

    public final UiPanel getStatus() {
        return this.status;
    }

    public final UiPanel getNotice() {
        return this.notice;
    }

    public final UiPanel getRadial() {
        return this.radial;
    }

    public final UiPanel getRect() {
        return this.rect;
    }

    public final UiPanel getBright() {
        return this.bright;
    }

    public final UiPanel getCbHud() {
        return this.cbHud;
    }

    public final UiPanel getCbSplash() {
        return this.cbSplash;
    }

    public final UiPanel getRing() {
        return this.ring;
    }

    /** Recua o corte até o último espaço, para não partir palavra. */
    static int wrapAt(String text, int fits) {
        if (fits >= text.length() || text.charAt(fits) == ' ') {
            return fits;
        }
        int space = text.lastIndexOf(' ', fits);
        return space > 0 ? space : fits;
    }

    public final void drawNotice(final String title, final String text) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        this.notice.draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.VrUi.drawNotice.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas c) {
                Intrinsics.checkNotNullParameter(c, "c");
                Typeface oldTf = VrUi.this.paint.getTypeface();
                Paint.Align oldAlign = VrUi.this.paint.getTextAlign();
                float oldSize = VrUi.this.paint.getTextSize();
                Paint.Style oldStyle = VrUi.this.paint.getStyle();
                float oldW = VrUi.this.paint.getStrokeWidth();
                c.drawColor(0, PorterDuff.Mode.CLEAR);
                RectF r = new RectF(8.0f, 8.0f, 1392.0f, 192.0f);
                VrUi.this.paint.setStyle(Paint.Style.FILL);
                VrUi.this.paint.setShader(null);
                VrUi.this.paint.setColor(Color.argb(ExternalAppSession.DPI, 17, 22, 26));
                c.drawRoundRect(r, 44.0f, 44.0f, VrUi.this.paint);
                VrUi.this.paint.setStyle(Paint.Style.STROKE);
                VrUi.this.paint.setStrokeWidth(4.0f);
                VrUi.this.paint.setColor(Color.argb(255, 0, 119, 247));
                c.drawRoundRect(r, 44.0f, 44.0f, VrUi.this.paint);
                VrUi.this.paint.setStyle(Paint.Style.FILL);
                VrUi.this.paint.setColor(Color.rgb(0, 119, 247));
                c.drawCircle(70.0f, 100.0f, 22.0f, VrUi.this.paint);
                VrUi.this.paint.setTypeface(Typeface.DEFAULT_BOLD);
                VrUi.this.paint.setTextAlign(Paint.Align.LEFT);
                VrUi.this.paint.setTextSize(30.0f);
                VrUi.this.paint.setColor(Color.argb(200, 133, 197, 255));
                c.drawText(TextUtils.ellipsize(title, new TextPaint(VrUi.this.paint), 1180.0f, TextUtils.TruncateAt.END).toString(), 120.0f, 66.0f, VrUi.this.paint);
                VrUi.this.paint.setTextSize(40.0f);
                VrUi.this.paint.setColor(-1);
                TextPaint tp = new TextPaint(VrUi.this.paint);
                int n1 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(tp.breakText(text, true, 1200.0f, null), 1), text.length());
                n1 = wrapAt(text, n1);
                String l1 = text.substring(0, n1);
                Intrinsics.checkNotNullExpressionValue(l1, "substring(...)");
                String strSubstring = text.substring(n1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String rest = StringsKt.trimStart((CharSequence) strSubstring).toString();
                c.drawText(l1, 120.0f, 116.0f, VrUi.this.paint);
                if (rest.length() > 0) {
                    c.drawText(TextUtils.ellipsize(rest, tp, 1200.0f, TextUtils.TruncateAt.END).toString(), 120.0f, 164.0f, VrUi.this.paint);
                }
                VrUi.this.paint.setTypeface(oldTf);
                VrUi.this.paint.setTextAlign(oldAlign);
                VrUi.this.paint.setTextSize(oldSize);
                VrUi.this.paint.setStyle(oldStyle);
                VrUi.this.paint.setStrokeWidth(oldW);
            }
        });
    }

    public final boolean getPadMode() {
        return this.padMode;
    }

    public final void setPadMode(boolean z) {
        this.padMode = z;
    }

    public final int getFps() {
        return this.fps;
    }

    public final void setFps(int i) {
        this.fps = i;
    }

    public final boolean getScreenHidden() {
        return this.screenHidden;
    }

    public final void setScreenHidden(boolean z) {
        this.screenHidden = z;
    }

    public final int getAlphaPct() {
        return this.alphaPct;
    }

    public final void setAlphaPct(int i) {
        this.alphaPct = i;
    }

    public final int getBgPct() {
        return this.bgPct;
    }

    public final void setBgPct(int i) {
        this.bgPct = i;
    }

    public final boolean getAdjPage() {
        return this.adjPage;
    }

    public final void setAdjPage(boolean z) {
        this.adjPage = z;
    }

    public final boolean getS2Page() {
        return this.s2Page;
    }

    public final void setS2Page(boolean z) {
        this.s2Page = z;
    }

    public final boolean getS2On() {
        return this.s2On;
    }

    public final void setS2On(boolean z) {
        this.s2On = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String labelOf(int i) {
        int i2;
        StringBuilder sb;
        String str;
        if (i == 18 && this.menuOpen) {
            return "Fechar";
        }
        if (i == 19 && this.screenHidden) {
            return "Abrir tela";
        }
        if (i == 24) {
            i2 = this.alphaPct;
            sb = new StringBuilder();
            str = "Tela  +   ";
        } else {
            if (i != 26) {
                if (i == 28) {
                    return this.s2On ? "2ª tela: DESLIGAR" : "2ª tela: LIGAR";
                }
                return (i == 22 && this.s2Page) ? "‹  Ajustes" : this.labels[i];
            }
            i2 = this.bgPct;
            sb = new StringBuilder();
            str = "Fundo  +   ";
        }
        return sb.append(str).append(i2).append("%").toString();
    }

    private final String compactLabel(int i) {
        String[] strArr = this.icons;
        if (((i < 0 || i > ArraysKt.getLastIndex(strArr)) ? "" : strArr[i]).length() == 0) {
            return labelOf(i);
        }
        return this.icons[i] + "  " + labelOf(i);
    }

    public final boolean getMenuOpen() {
        return this.menuOpen;
    }

    public final void setMenu(boolean open) {
        this.menuOpen = open;
        if (!open) {
            this.adjPage = false;
            this.s2Page = false;
        }
        layoutToolbar();
        drawToolbar();
    }

    public final void openAdjPage(boolean on) {
        this.adjPage = on;
        if (on) {
            this.s2Page = false;
        }
        layoutToolbar();
        drawToolbar();
    }

    public final void openS2Page(boolean on) {
        this.s2Page = on;
        this.adjPage = !on;
        layoutToolbar();
        drawToolbar();
    }

    public final int[] getTbHov() {
        return this.tbHov;
    }

    public final int getTbFlash() {
        return this.tbFlash;
    }

    public final void setTbFlash(int i) {
        this.tbFlash = i;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final boolean getEditing() {
        return this.editing;
    }

    public final void setEditing(boolean z) {
        this.editing = z;
    }

    public final boolean getKbOn() {
        return this.kbOn;
    }

    public final void setKbOn(boolean z) {
        this.kbOn = z;
    }

    public final boolean getCurvedOn() {
        return this.curvedOn;
    }

    public final void setCurvedOn(boolean z) {
        this.curvedOn = z;
    }

    public final boolean getDofOn() {
        return this.dofOn;
    }

    public final void setDofOn(boolean z) {
        this.dofOn = z;
    }

    public final int getDofState() {
        return this.dofState;
    }

    public final void setDofState(int i) {
        this.dofState = i;
    }

    public final boolean getHandsOn() {
        return this.handsOn;
    }

    public final void setHandsOn(boolean z) {
        this.handsOn = z;
    }

    public final int getHandsState() {
        return this.handsState;
    }

    public final void setHandsState(int i) {
        this.handsState = i;
    }

    public final boolean getHlaserOn() {
        return this.hlaserOn;
    }

    public final void setHlaserOn(boolean z) {
        this.hlaserOn = z;
    }

    public final boolean getAimEye() {
        return this.aimEye;
    }

    public final void setAimEye(boolean z) {
        this.aimEye = z;
    }

    public final boolean getCamOn() {
        return this.camOn;
    }

    public final void setCamOn(boolean z) {
        this.camOn = z;
    }

    public final boolean getEndAvail() {
        return this.endAvail;
    }

    public final void setEndAvail(boolean z) {
        this.endAvail = z;
    }

    public final boolean getBrightOn() {
        return this.brightOn;
    }

    public final void setBrightOn(boolean z) {
        this.brightOn = z;
    }

    public final boolean getLiteOn() {
        return this.liteOn;
    }

    public final void setLiteOn(boolean z) {
        this.liteOn = z;
    }

    public final boolean getTwoOn() {
        return this.twoOn;
    }

    public final void setTwoOn(boolean z) {
        this.twoOn = z;
    }

    public final ArrayList<List<Key>> getRows() {
        return this.rows;
    }

    public final ArrayList<Key> getKeys() {
        return this.keys;
    }

    public final int[] getKbHov() {
        return this.kbHov;
    }

    public final int getKbFocus() {
        return this.kbFocus;
    }

    public final void setKbFocus(int i) {
        this.kbFocus = i;
    }

    public final int getKbFlash() {
        return this.kbFlash;
    }

    public final void setKbFlash(int i) {
        this.kbFlash = i;
    }

    public final boolean getShift() {
        return this.shift;
    }

    public final void setShift(boolean z) {
        this.shift = z;
    }

    public final boolean getKbBarHot() {
        return this.kbBarHot;
    }

    public final void setKbBarHot(boolean z) {
        this.kbBarHot = z;
    }

    private final void layoutToolbar() {
        float f;
        float f2;
        this.paint.setTextSize(30.0f);
        float bot = 126.0f + 37.0f;
        int i = 0;
        for (RectF r : this.tbRects) {
            r.setEmpty();
        }
        if (!this.menuOpen) {
            int[] ids = this.endAvail ? new int[]{0, 14, 35, 36, 17, 7, 28, 19, 18} : new int[]{0, 14, 35, 17, 7, 28, 19, 18};
            float total = (ids.length * 150.0f) + ((ids.length - 1) * 10.0f);
            float x = (3000 - total) / 2.0f;
            float t2 = (200 - 150.0f) / 2.0f;
            int length = ids.length;
            while (i < length) {
                int id = ids[i];
                this.tbRects[id].set(x, t2, x + 150.0f, t2 + 150.0f);
                x += 150.0f + 10.0f;
                i++;
                ids = ids;
            }
            return;
        }
        if (this.s2Page) {
            float xs = 12.0f;
            int[] iArr = {20, 22, 28, 29, 30, 31, 32, 34, 33};
            while (i < 9) {
                int i2 = iArr[i];
                float w = layoutToolbar$bw(this, i2) + (i2 == 20 ? 24.0f : 0.0f);
                this.tbRects[i2].set(xs, 37.0f, xs + w, bot);
                switch (i2) {
                    case 20:
                    case 22:
                        f2 = 8.0f * 3.0f;
                        break;
                    case 21:
                    default:
                        f2 = 8.0f;
                        break;
                }
                xs += f2 + w;
                i++;
            }
            return;
        }
        if (this.adjPage) {
            float xa = 12.0f;
            int[] iArr2 = {20, 22, 23, 24, 25, 26, 5, 6};
            while (i < 8) {
                int i3 = iArr2[i];
                float w2 = layoutToolbar$bw(this, i3) + (i3 == 20 ? 24.0f : 0.0f);
                this.tbRects[i3].set(xa, 37.0f, xa + w2, bot);
                switch (i3) {
                    case 20:
                    case 22:
                        f = 8.0f * 3.0f;
                        break;
                    case 21:
                    default:
                        f = 8.0f;
                        break;
                }
                xa += f + w2;
                i++;
            }
            return;
        }
        float cw = layoutToolbar$bw(this, 20) + 24.0f;
        this.tbRects[20].set(12.0f, 37.0f, 12.0f + cw, bot);
        float x2 = 12.0f + (3.0f * 8.0f) + cw;
        int[] iArr3 = {0, 1, 2, 3, 17, 7};
        for (int i4 = 0; i4 < 6; i4++) {
            int i5 = iArr3[i4];
            this.tbRects[i5].set(x2, 37.0f, layoutToolbar$bw(this, i5) + x2, bot);
            x2 += layoutToolbar$bw(this, i5) + 8.0f;
        }
        float xr = 3000 - 12.0f;
        int[] iArr4 = {21, 19, 16, 15, 14, 13, 12, 11, 10, 9, 8};
        while (i < 11) {
            int i6 = iArr4[i];
            float w3 = layoutToolbar$bw(this, i6);
            this.tbRects[i6].set(xr - w3, 37.0f, xr, bot);
            xr -= w3 + 8.0f;
            i++;
        }
        this.tbRects[4].set(x2, 37.0f, xr, bot);
    }

    private static final float layoutToolbar$bw(VrUi this$0, int i) {
        return this$0.paint.measureText(this$0.labelOf(i)) + 36.0f;
    }

    public final int toolbarAt(float u, float v) {
        float px = 3000 * u;
        float py = 200 * v;
        if (!this.menuOpen) {
            int length = this.tbRects.length;
            for (int i = 0; i < length; i++) {
                RectF r = this.tbRects[i];
                if (!r.isEmpty() && px >= r.left - 5.0f && px <= r.right + 5.0f && py >= r.top - 34.0f && py <= r.bottom + 34.0f) {
                    return i;
                }
            }
            return -1;
        }
        int length2 = this.tbRects.length;
        for (int i2 = 0; i2 < length2; i2++) {
            if (this.tbRects[i2].contains(px, py)) {
                return i2;
            }
        }
        return -1;
    }

    public final void drawStatus(final String l1, final String l2) {
        Intrinsics.checkNotNullParameter(l1, "l1");
        Intrinsics.checkNotNullParameter(l2, "l2");
        this.status.draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.VrUi.drawStatus.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas c) {
                Intrinsics.checkNotNullParameter(c, "c");
                c.drawColor(0, PorterDuff.Mode.CLEAR);
                VrUi.this.paint.setStyle(Paint.Style.FILL);
                VrUi.this.paint.setColor(Color.argb(235, 17, 21, 24));
                c.drawRoundRect(0.0f, 0.0f, 1400.0f, 120.0f, 26.0f, 26.0f, VrUi.this.paint);
                VrUi.this.paint.setTextAlign(Paint.Align.LEFT);
                VrUi.this.paint.setTextSize(34.0f);
                VrUi.this.paint.setColor(-1);
                c.drawText(l1, 24.0f, 46.0f, VrUi.this.paint);
                VrUi.this.paint.setTextSize(30.0f);
                VrUi.this.paint.setColor((StringsKt.contains((CharSequence) l2, (CharSequence) "erro", true) || StringsKt.contains((CharSequence) l2, (CharSequence) "falha", true)) ? Color.rgb(255, 190, 70) : Color.rgb(147, 199, 255));
                c.save();
                c.clipRect(0.0f, 60.0f, 1400.0f, 120.0f);
                c.drawText(l2, 24.0f, 98.0f, VrUi.this.paint);
                c.restore();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float textY(RectF r) {
        return r.centerY() - ((this.paint.ascent() + this.paint.descent()) / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int hl(int i) {
        if (i == 20) {
            return Color.rgb(176, 48, 84);
        }
        if (i == 7 && this.kbOn) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 28 && this.s2On) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 18 && this.menuOpen) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 8 && this.curvedOn) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 9 && this.dofOn && this.dofState == 2) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 9 && this.dofOn) {
            return Color.rgb(200, 130, 40);
        }
        if (i == 10 && this.handsOn && this.handsState == 3) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 10 && this.handsOn) {
            return Color.rgb(200, 130, 40);
        }
        if (i == 11 && this.hlaserOn) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 14 && this.camOn) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 35 && this.brightOn) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 36) {
            return Color.rgb(170, 40, 90);
        }
        if (i == 13 && this.liteOn) {
            return Color.rgb(35, 99, 168);
        }
        if (i == 12 && this.twoOn) {
            return Color.rgb(35, 99, 168);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawIcon(Canvas c, int id, float cx, float cy, int col) {
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(5.5f);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        this.paint.setStrokeJoin(Paint.Join.ROUND);
        this.paint.setColor(col);
        this.paint.setShader(null);
        Path p = new Path();
        int i = 2;
        switch (id) {
            case 0:
                p.moveTo(cx + 8.0f, cy - 17.0f);
                p.lineTo(cx - 9.0f, cy);
                p.lineTo(cx + 8.0f, cy + 17.0f);
                c.drawPath(p, this.paint);
                break;
            case 3:
                p.moveTo(cx - 19.0f, cy - 1.0f);
                p.lineTo(cx, cy - 18.0f);
                p.lineTo(19.0f + cx, cy - 1.0f);
                p.moveTo(cx - 13.0f, cy - 3.0f);
                p.lineTo(cx - 13.0f, cy + 17.0f);
                p.lineTo(cx + 13.0f, cy + 17.0f);
                p.lineTo(cx + 13.0f, cy - 3.0f);
                c.drawPath(p, this.paint);
                break;
            case 7:
                c.drawRoundRect(cx - 21.0f, cy - 14.0f, cx + 21.0f, cy + 14.0f, 6.0f, 6.0f, this.paint);
                this.paint.setStyle(Paint.Style.FILL);
                for (int k = -2; k < 3; k++) {
                    c.drawCircle((k * 8.0f) + cx, cy - 5.0f, 1.9f, this.paint);
                }
                for (int k2 = -1; k2 < 2; k2++) {
                    c.drawCircle((k2 * 9.0f) + cx, cy + 1.0f, 1.9f, this.paint);
                }
                c.drawRoundRect(cx - 9.0f, cy + 6.5f, cx + 9.0f, cy + 9.5f, 1.5f, 1.5f, this.paint);
                break;
            case 14:
                p.moveTo(cx - 8.0f, cy - 13.0f);
                p.lineTo(cx - 5.0f, cy - 18.0f);
                p.lineTo(cx + 5.0f, cy - 18.0f);
                p.lineTo(cx + 8.0f, cy - 13.0f);
                c.drawPath(p, this.paint);
                c.drawRoundRect(cx - 21.0f, cy - 13.0f, cx + 21.0f, cy + 16.0f, 6.0f, 6.0f, this.paint);
                c.drawCircle(cx, 1.5f + cy, 7.5f, this.paint);
                break;
            case 17:
                this.paint.setStyle(Paint.Style.FILL);
                int i2 = 1;
                int[] iArr = {-1, 1};
                int i3 = 0;
                while (i3 < i) {
                    int dx = iArr[i3];
                    int[] iArr2 = {-1, i2};
                    int i4 = 0;
                    while (i4 < i) {
                        int dy = iArr2[i4];
                        c.drawRoundRect(((dx * 9.5f) + cx) - 8.0f, ((dy * 9.5f) + cy) - 8.0f, (dx * 9.5f) + cx + 8.0f, (dy * 9.5f) + cy + 8.0f, 3.5f, 3.5f, this.paint);
                        i4++;
                        i = i;
                        dx = dx;
                        i3 = i3;
                    }
                    i3++;
                    i2 = 1;
                }
                break;
            case 18:
                for (int k3 = -1; k3 < 2; k3++) {
                    c.drawLine(cx - 16.0f, cy + (k3 * 11.0f), cx + 16.0f, cy + (k3 * 11.0f), this.paint);
                }
                break;
            case 19:
                c.drawRoundRect(cx - 21.0f, cy - 16.0f, cx + 21.0f, cy + 10.0f, 6.0f, 6.0f, this.paint);
                c.drawLine(cx - 8.0f, cy + 18.0f, cx + 8.0f, cy + 18.0f, this.paint);
                if (this.screenHidden) {
                    c.drawLine(cx - 7.0f, cy - 3.0f, cx + 7.0f, cy - 3.0f, this.paint);
                    c.drawLine(cx, cy - 10.0f, cx, cy + 4.0f, this.paint);
                } else {
                    c.drawLine(cx - 6.0f, cy - 9.0f, cx + 6.0f, cy + 3.0f, this.paint);
                    c.drawLine(cx + 6.0f, cy - 9.0f, cx - 6.0f, cy + 3.0f, this.paint);
                }
                break;
            case 28:
                c.drawRoundRect(cx - 24.0f, cy - 15.0f, cx + 6.0f, cy + 7.0f, 5.0f, 5.0f, this.paint);
                c.drawRoundRect(cx - 7.0f, cy - 4.0f, cx + 24.0f, cy + 17.0f, 5.0f, 5.0f, this.paint);
                break;
            case 35:
                c.drawCircle(cx, cy, 9.0f, this.paint);
                for (int k4 = 0; k4 < 8; k4++) {
                    double a = ((double) k4) * 0.7853981633974483d;
                    float ca = (float) Math.cos(a);
                    float sa = (float) Math.sin(a);
                    c.drawLine(cx + (ca * 15.0f), cy + (sa * 15.0f), cx + (22.0f * ca), cy + (22.0f * sa), this.paint);
                }
                break;
            case 36:
                c.drawRoundRect(new RectF(cx - 15.0f, cy - 15.0f, cx + 15.0f, cy + 15.0f), 6.0f, 6.0f, this.paint);
                c.drawLine(cx - 7.0f, cy - 7.0f, cx + 7.0f, cy + 7.0f, this.paint);
                c.drawLine(cx + 7.0f, cy - 7.0f, cx - 7.0f, cy + 7.0f, this.paint);
                break;
        }
        this.paint.setStyle(Paint.Style.FILL);
    }

    public final void drawToolbar() {
        this.toolbar.draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.VrUi.drawToolbar.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:80:0x0378  */
            /* JADX WARN: Code duplicated, block: B:81:0x03b8  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas c) {
                float pl;
                float pr;
                float rad;
                RectF panel;
                int fill;
                int stroke;
                int txt;
                int iRgb;
                Intrinsics.checkNotNullParameter(c, "c");
                c.drawColor(0, PorterDuff.Mode.CLEAR);
                if (VrUi.this.getMenuOpen()) {
                    pl = 0.0f;
                    pr = 3000.0f;
                } else {
                    float pl2 = Float.MAX_VALUE;
                    float pr2 = 0.0f;
                    for (RectF r : VrUi.this.tbRects) {
                        if (!r.isEmpty()) {
                            pl2 = Math.min(pl2, r.left);
                            pr2 = Math.max(pr2, r.right);
                        }
                    }
                    pl = pl2 - 18.0f;
                    pr = pr2 + 18.0f;
                }
                float ph = VrUi.this.getMenuOpen() ? 140.0f : 174.0f;
                RectF panel2 = new RectF(pl, (200.0f - ph) / 2.0f, pr, (200.0f + ph) / 2.0f);
                float rad2 = panel2.height() / 2.0f;
                VrUi.this.paint.setShader(null);
                VrUi.this.paint.setStyle(Paint.Style.STROKE);
                Pair[] pairArr = {TuplesKt.to(Float.valueOf(14.0f), 14), TuplesKt.to(Float.valueOf(8.0f), 24), TuplesKt.to(Float.valueOf(4.0f), 46)};
                int i2 = 0;
                for (int i3 = 3; i2 < i3; i3 = 3) {
                    Pair pair = pairArr[i2];
                    float w = ((Number) pair.component1()).floatValue();
                    int al = ((Number) pair.component2()).intValue();
                    VrUi.this.paint.setStrokeWidth(w);
                    VrUi.this.paint.setColor(Color.argb(al, 0, 119, 247));
                    c.drawRoundRect(panel2, rad2, rad2, VrUi.this.paint);
                    i2++;
                }
                VrUi.this.paint.setStyle(Paint.Style.FILL);
                VrUi.this.paint.setColor(Color.argb(250, 0, 0, 0));
                c.drawRoundRect(panel2, rad2, rad2, VrUi.this.paint);
                VrUi.this.paint.setStyle(Paint.Style.STROKE);
                VrUi.this.paint.setStrokeWidth(2.5f);
                VrUi.this.paint.setColor(Color.argb(170, 0, 119, 247));
                c.drawRoundRect(panel2, rad2, rad2, VrUi.this.paint);
                VrUi.this.paint.setStyle(Paint.Style.FILL);
                VrUi.this.paint.setTextSize(30.0f);
                if (VrUi.this.getPadMode()) {
                    float tw = VrUi.this.paint.measureText("🎮  MODO GAMEPAD  ·  Start + Select volta ao modo controle");
                    float bx = VrUi.this.getMenuOpen() ? (1500.0f - (tw / 2.0f)) - 24.0f : Math.max(30.0f, (pl - tw) - 80.0f);
                    RectF br = new RectF(bx, (200.0f - 98.0f) / 2.0f, bx + tw + 48.0f, (200.0f + 98.0f) / 2.0f);
                    VrUi.this.paint.setColor(VrUi.this.PURPLE);
                    c.drawRoundRect(br, 30.0f, 30.0f, VrUi.this.paint);
                    VrUi.this.paint.setColor(-1);
                    VrUi.this.paint.setTextAlign(Paint.Align.CENTER);
                    c.drawText("🎮  MODO GAMEPAD  ·  Start + Select volta ao modo controle", br.centerX(), VrUi.this.textY(br), VrUi.this.paint);
                }
                if (VrUi.this.getFps() > 0) {
                    VrUi.this.paint.setTextSize(26.0f);
                    VrUi.this.paint.setColor(VrUi.this.PURPLE_LT);
                    VrUi.this.paint.setTextAlign(VrUi.this.getMenuOpen() ? Paint.Align.RIGHT : Paint.Align.LEFT);
                    RectF fr = new RectF(0.0f, 0.0f, 1.0f, 200.0f);
                    c.drawText(VrUi.this.getFps() + " fps", VrUi.this.getMenuOpen() ? 2976.0f : 26.0f + pr, VrUi.this.textY(fr), VrUi.this.paint);
                    VrUi.this.paint.setTextSize(30.0f);
                }
                int i4 = 0;
                while (i4 < 37) {
                    RectF r2 = VrUi.this.tbRects[i4];
                    if (r2.isEmpty()) {
                        rad = rad2;
                        panel = panel2;
                    } else {
                        boolean hov = VrUi.this.getTbHov()[0] == i4 || VrUi.this.getTbHov()[1] == i4;
                        boolean on = VrUi.this.hl(i4) != 0;
                        if (!VrUi.this.getMenuOpen()) {
                            float cx = r2.centerX();
                            float cy = r2.centerY();
                            if (VrUi.this.getTbFlash() == i4) {
                                VrUi.this.paint.setColor(-1);
                                c.drawCircle(cx, cy, (r2.height() / 2.0f) - 3.0f, VrUi.this.paint);
                            } else if (hov) {
                                VrUi.this.paint.setColor(Color.argb(235, 35, 99, 168));
                                c.drawCircle(cx, cy, (r2.height() / 2.0f) - 3.0f, VrUi.this.paint);
                            }
                            c.save();
                            c.translate(cx, cy - ((!on || hov) ? 0.0f : 3.0f));
                            c.scale(1.75f, 1.75f);
                            VrUi vrUi = VrUi.this;
                            if (VrUi.this.getTbFlash() == i4) {
                                iRgb = -16777216;
                            } else if (hov) {
                                iRgb = -1;
                            } else if (on) {
                                iRgb = VrUi.this.PURPLE_LT;
                            } else {
                                iRgb = Color.rgb(211, 230, 248);
                            }
                            vrUi.drawIcon(c, i4, 0.0f, 0.0f, iRgb);
                            c.restore();
                            if (on) {
                                VrUi.this.paint.setStyle(Paint.Style.FILL);
                                VrUi.this.paint.setColor(VrUi.this.PURPLE);
                                rad = rad2;
                                panel = panel2;
                                c.drawRoundRect(cx - 12.0f, cy + 44.0f, cx + 12.0f, cy + 50.0f, 3.0f, 3.0f, VrUi.this.paint);
                            } else {
                                rad = rad2;
                                panel = panel2;
                            }
                        } else {
                            rad = rad2;
                            panel = panel2;
                            if (VrUi.this.getTbFlash() == i4) {
                                fill = -1;
                                stroke = -1;
                                txt = -16777216;
                            } else if (i4 == 20) {
                                VrUi vrUi2 = VrUi.this;
                                fill = hov ? vrUi2.PURPLE_LT : vrUi2.PURPLE;
                                stroke = VrUi.this.PURPLE_LT;
                                txt = -1;
                            } else if (hov) {
                                fill = Color.rgb(35, 99, 168);
                                stroke = VrUi.this.PURPLE_LT;
                                txt = -1;
                            } else if (i4 == 4) {
                                fill = Color.rgb(4, 7, 10);
                                stroke = VrUi.this.getEditing() ? VrUi.this.PURPLE_LT : Color.argb(150, 0, 119, 247);
                                txt = -1;
                            } else if (on) {
                                fill = VrUi.this.PURPLE_DK;
                                stroke = VrUi.this.PURPLE;
                                txt = -1;
                            } else {
                                fill = Color.rgb(6, 10, 13);
                                stroke = Color.argb(120, 0, 119, 247);
                                txt = Color.rgb(201, 224, 245);
                            }
                            RectF rr = new RectF(r2.left, r2.top + 6.0f, r2.right, r2.bottom - 6.0f);
                            VrUi.this.paint.setStyle(Paint.Style.FILL);
                            VrUi.this.paint.setColor(fill);
                            c.drawRoundRect(rr, rr.height() / 2.0f, rr.height() / 2.0f, VrUi.this.paint);
                            VrUi.this.paint.setStyle(Paint.Style.STROKE);
                            VrUi.this.paint.setStrokeWidth(2.0f);
                            VrUi.this.paint.setColor(stroke);
                            c.drawRoundRect(rr, rr.height() / 2.0f, rr.height() / 2.0f, VrUi.this.paint);
                            VrUi.this.paint.setStyle(Paint.Style.FILL);
                            VrUi.this.paint.setColor(txt);
                            if (i4 != 4) {
                                VrUi.this.paint.setTextAlign(Paint.Align.CENTER);
                                c.drawText(VrUi.this.labelOf(i4), rr.centerX(), VrUi.this.textY(rr), VrUi.this.paint);
                            } else {
                                String s = VrUi.this.getEditing() ? VrUi.this.getUrl() + "|" : VrUi.this.getUrl();
                                float tw2 = VrUi.this.paint.measureText(s);
                                float x = tw2 > rr.width() - 40.0f ? (rr.right - 20.0f) - tw2 : rr.left + 20.0f;
                                c.save();
                                c.clipRect(rr);
                                VrUi.this.paint.setTextAlign(Paint.Align.LEFT);
                                c.drawText(s, x, VrUi.this.textY(rr), VrUi.this.paint);
                                c.restore();
                            }
                        }
                    }
                    i4++;
                    rad2 = rad;
                    panel2 = panel;
                }
            }
        });
    }

    private final Key ch(String l, String u) {
        return new Key(0, l, u, 0.0f, 0, 24, null);
    }

    private boolean voiceKey;
    private volatile boolean voiceOn;

    /** O teclado inteiro vira um botão de microfone. */
    private boolean voiceOnly;

    /** Tecla de voz no fim do teclado, ou o teclado inteiro trocado pelo microfone. */
    final void setVoice(boolean key, boolean only) {
        if (key == this.voiceKey && only == this.voiceOnly) {
            return;
        }
        this.voiceKey = key;
        this.voiceOnly = only;
        this.rows.clear();
        this.keys.clear();
        this.rowOf.clear();
        buildKeyboard();
        if (this.kbFocus >= 0) {
            this.kbFocus = defaultFocus();
        }
        drawKeyboard();
    }

    final void setVoiceOn(boolean on) {
        this.voiceOn = on;
    }

    final boolean getVoiceOn() {
        return this.voiceOn;
    }

    private void drawMic(Canvas c, Key k, boolean hot) {
        RectF r = k.getR();
        // Sem clarão: é grande demais para piscar em branco como as outras teclas.
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.voiceOn ? Color.rgb(140, 30, 30) : hot ? Color.rgb(24, 58, 92) : Color.rgb(39, 46, 51));
        c.drawRoundRect(r, 28.0f, 28.0f, this.paint);
        if (hot || this.kbFocus == 0) {
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(8.0f);
            this.paint.setColor(hot ? Color.rgb(0, 119, 247) : Color.rgb(255, 205, 40));
            c.drawRoundRect(r, 28.0f, 28.0f, this.paint);
        }
        float x = r.centerX();
        float y = r.top + 150.0f;
        this.paint.setColor(-1);
        this.paint.setStyle(Paint.Style.FILL);
        c.drawRoundRect(x - 48.0f, y - 105.0f, x + 48.0f, y + 65.0f, 48.0f, 48.0f, this.paint);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(16.0f);
        c.drawArc(x - 82.0f, y - 66.0f, x + 82.0f, y + 98.0f, 0.0f, 180.0f, false, this.paint);
        c.drawLine(x, y + 98.0f, x, y + 140.0f, this.paint);
        c.drawLine(x - 52.0f, y + 140.0f, x + 52.0f, y + 140.0f, this.paint);
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setTextAlign(Paint.Align.CENTER);
        this.paint.setTextSize(64.0f);
        c.drawText(this.voiceOn ? "Ouvindo…" : "Toque para falar", x, r.top + 385.0f, this.paint);
        this.paint.setTextSize(36.0f);
        this.paint.setColor(Color.rgb(190, 200, 208));
        c.drawText(this.voiceOn ? "Toque de novo para terminar" : "Diga só “enter” para confirmar ou “apagar” para desfazer a frase",
                x, r.top + 450.0f, this.paint);
    }

    private final void buildKeyboard() {
        if (this.voiceOnly) {
            Key mic = new Key(8, "", "", 1.0f, 0);
            mic.getR().set(16.0f, 16.0f, 1384.0f, 518.0f);
            this.rows.add(CollectionsKt.listOf(mic));
            this.keys.add(mic);
            this.rowOf.add(0);
            return;
        }
        ArrayList<List<Key>> arrayList = this.rows;
        List listListOf = CollectionsKt.listOf(new Key(7, "Esc", "Esc", 1.3f, 27));
        Iterable $this$map$iv = new IntRange(1, 12);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(new Key(7, "F" + item$iv$iv, "F" + item$iv$iv, 1.0f, (item$iv$iv + 112) - 1));
        }
        arrayList.add(CollectionsKt.plus((Collection<? extends Key>) CollectionsKt.plus((Collection) listListOf, destination$iv$iv), new Key(7, "Tab", "Tab", 1.3f, 9)));
        String digits = "1234567890";
        String syms = "!@#$%^&*()";
        ArrayList<List<Key>> arrayList2 = this.rows;
        Iterable $this$map$iv2 = StringsKt.getIndices("1234567890");
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        Iterator<Integer> it2 = $this$map$iv2.iterator();
        while (it2.hasNext()) {
            int item$iv$iv2 = ((IntIterator) it2).nextInt();
            destination$iv$iv2.add(new Key(0, String.valueOf("1234567890".charAt(item$iv$iv2)), String.valueOf("!@#$%^&*()".charAt(item$iv$iv2)), 0.0f, 0, 24, null));
        }
        arrayList2.add(CollectionsKt.plus((Collection<? extends Key>) destination$iv$iv2, new Key(1, "", "", 2.0f, 0, 16, null)));
        ArrayList<List<Key>> arrayList3 = this.rows;
        Collection destination$iv$iv3 = new ArrayList();
        for (char item$iv$iv3 : "qwertyuiop".toCharArray()) {
            destination$iv$iv3.add(ch(String.valueOf(item$iv$iv3), String.valueOf(Character.toUpperCase(item$iv$iv3))));
        }
        arrayList3.add(CollectionsKt.plus((Collection<? extends Key>) destination$iv$iv3, ch("-", "_")));
        ArrayList<List<Key>> arrayList4 = this.rows;
        Collection destination$iv$iv4 = new ArrayList();
        for (char item$iv$iv4 : "asdfghjkl".toCharArray()) {
            destination$iv$iv4.add(ch(String.valueOf(item$iv$iv4), String.valueOf(Character.toUpperCase(item$iv$iv4))));
        }
        arrayList4.add(CollectionsKt.plus((Collection<? extends Key>) CollectionsKt.plus((Collection<? extends Key>) destination$iv$iv4, ch("ç", "Ç")), new Key(2, "", "", 2.0f, 0, 16, null)));
        ArrayList<List<Key>> arrayList5 = this.rows;
        List listListOf2 = CollectionsKt.listOf(new Key(3, "", "", 2.0f, 0, 16, null));
        Collection destination$iv$iv5 = new ArrayList();
        for (char item$iv$iv5 : "zxcvbnm".toCharArray()) {
            destination$iv$iv5.add(ch(String.valueOf(item$iv$iv5), String.valueOf(Character.toUpperCase(item$iv$iv5))));
        }
        arrayList5.add(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listListOf2, destination$iv$iv5), (Iterable) CollectionsKt.listOf(new Key[]{ch(",", ";"), ch(".", ":"), ch("/", "?")})));
        int i4 = 0;
        this.rows.add(CollectionsKt.listOf(new Key[]{new Key(5, "", "", 2.0f, 0, 16, null), new Key(7, "Win/⌘", "Win/⌘", 1.8f, 91), ch("@", "#"), new Key(4, " ", " ", 5.0f, 0, 16, null), new Key(6, ".com", ".com", 2.0f, 0, 16, null)}));
        if (this.voiceKey) {
            this.rows.set(this.rows.size() - 1, CollectionsKt.plus((Collection<? extends Key>) this.rows.get(this.rows.size() - 1), new Key(8, "", "", 2.2f, 0)));
        }
        float pad = 16.0f;
        float f = 2;
        float rowH = ((534.0f - (f * 16.0f)) - (5 * 8.0f)) / 6.0f;
        for (List<Key> list : this.rows) {
            int ri = i4;
            i4++;
            float sum = 0.0f;
            Iterator<Key> it3 = list.iterator();
            while (it3.hasNext()) {
                sum += it3.next().getWeight();
            }
            float avail = (1400 - (f * pad)) - ((list.size() - 1) * 8.0f);
            float x = pad;
            float y = (ri * (rowH + 8.0f)) + pad;
            for (Key k : list) {
                float w = (k.getWeight() * avail) / sum;
                float pad2 = pad;
                float pad3 = y + rowH;
                k.getR().set(x, y, x + w, pad3);
                x += w + 8.0f;
                this.keys.add(k);
                this.rowOf.add(Integer.valueOf(ri));
                digits = digits;
                syms = syms;
                pad = pad2;
            }
        }
    }

    public final boolean inKbBar(float u, float v) {
        float px = 1400 * u;
        float py = VrState.KB_H * v;
        return px >= this.kbBar.left - 30.0f && px <= this.kbBar.right + 30.0f && py >= this.kbBar.top - 14.0f && py <= 610.0f;
    }

    public final int keyAt(float u, float v) {
        float px = 1400 * u;
        float py = VrState.KB_H * v;
        int size = this.keys.size();
        for (int i = 0; i < size; i++) {
            RectF r = this.keys.get(i).getR();
            float f = 4;
            if (px >= r.left - f && px <= r.right + f && py >= r.top - f && py <= r.bottom + f) {
                return i;
            }
        }
        return -1;
    }

    public final int defaultFocus() {
        return this.voiceOnly ? 0 : this.rowOf.indexOf(3) + 4;
    }

    public final int navigate(int from, int dx, int dy) {
        if (from < 0 || from >= this.keys.size()) {
            return defaultFocus();
        }
        Integer num = this.rowOf.get(from);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        int row = num.intValue();
        if (dx != 0) {
            int first = this.rowOf.indexOf(Integer.valueOf(row));
            int last = this.rowOf.lastIndexOf(Integer.valueOf(row));
            return RangesKt.coerceIn(from + dx, first, last);
        }
        int first2 = row + dy;
        int nr = (first2 + this.rows.size()) % this.rows.size();
        float cx = this.keys.get(from).getR().centerX();
        int best = from;
        float bd = Float.MAX_VALUE;
        int size = this.keys.size();
        for (int i = 0; i < size; i++) {
            Integer num2 = this.rowOf.get(i);
            if (num2 != null && num2.intValue() == nr) {
                float d = Math.abs(this.keys.get(i).getR().centerX() - cx);
                if (d < bd) {
                    bd = d;
                    best = i;
                }
            }
        }
        return best;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String keyLabel(Key k) {
        switch (k.getType()) {
            case 0:
                return this.shift ? k.getUpper() : k.getLower();
            case 1:
                return "Apagar";
            case 2:
                return "Enter";
            case 3:
                return "Shift";
            case 4:
                return "Espaço";
            case 5:
                return "Fechar";
            case 6:
                return ".com";
            case 7:
                return k.getLower();
            case 8:
                return this.voiceOn ? "Ouvindo…" : "🎤 Voz";
            default:
                return "";
        }
    }

    public final void drawKeyboard() {
        this.keyboard.draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.VrUi.drawKeyboard.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas c) {
                int iRgb;
                Intrinsics.checkNotNullParameter(c, "c");
                char c2 = 0;
                c.drawColor(0, PorterDuff.Mode.CLEAR);
                VrUi.this.paint.setStyle(Paint.Style.FILL);
                VrUi.this.paint.setColor(Color.rgb(21, 25, 28));
                c.drawRoundRect(0.0f, 0.0f, 1400.0f, 610.0f, 34.0f, 34.0f, VrUi.this.paint);
                VrUi.this.paint.setStyle(Paint.Style.FILL);
                int i = 157;
                VrUi.this.paint.setColor(VrUi.this.getKbBarHot() ? Color.rgb(0, 119, 247) : Color.rgb(49, 83, 118));
                c.drawRoundRect(VrUi.this.kbBar, 20.0f, 20.0f, VrUi.this.paint);
                VrUi.this.paint.setColor(Color.argb(200, 255, 255, 255));
                for (int g = -1; g < 2; g++) {
                    c.drawRoundRect(VrUi.this.kbBar.centerX() - 60.0f, (g * 11.0f) + (VrUi.this.kbBar.centerY() - 4.0f), VrUi.this.kbBar.centerX() + 60.0f, VrUi.this.kbBar.centerY() + 1.0f + (g * 11.0f), 3.0f, 3.0f, VrUi.this.paint);
                }
                int i2 = 0;
                for (Key k : VrUi.this.getKeys()) {
                    int i3 = i2;
                    i2++;
                    char c3 = (VrUi.this.getKbHov()[c2] == i3 || VrUi.this.getKbHov()[1] == i3) ? (char) 1 : c2;
                    if (VrUi.this.voiceOnly) {
                        VrUi.this.drawMic(c, k, c3 != 0);
                        break;
                    }
                    VrUi.this.paint.setStyle(Paint.Style.FILL);
                    Paint paint = VrUi.this.paint;
                    if (VrUi.this.getKbFlash() == i3) {
                        iRgb = -1;
                    } else if (c3 != 0) {
                        iRgb = Color.rgb(0, 119, 247);
                    } else if (k.getType() == 3 && VrUi.this.getShift()) {
                        iRgb = Color.rgb(35, 99, 168);
                    } else if (k.getType() == 8 && VrUi.this.voiceOn) {
                        iRgb = Color.rgb(196, 40, 40);
                    } else if (k.getType() == 7) {
                        iRgb = Color.rgb(20, 42, 62);
                    } else if (k.getType() == 0 || k.getType() == 4) {
                        iRgb = Color.rgb(56, 65, 70);
                    } else {
                        iRgb = Color.rgb(39, 46, 51);
                    }
                    paint.setColor(iRgb);
                    c.drawRoundRect(k.getR(), 16.0f, 16.0f, VrUi.this.paint);
                    if (i3 == VrUi.this.getKbFocus()) {
                        VrUi.this.paint.setStyle(Paint.Style.STROKE);
                        VrUi.this.paint.setStrokeWidth(6.0f);
                        VrUi.this.paint.setColor(Color.rgb(255, 205, 40));
                        c.drawRoundRect(k.getR(), 16.0f, 16.0f, VrUi.this.paint);
                        VrUi.this.paint.setStyle(Paint.Style.FILL);
                    }
                    String label = VrUi.this.keyLabel(k);
                    VrUi.this.paint.setColor(VrUi.this.getKbFlash() == i3 ? -16777216 : -1);
                    VrUi.this.paint.setTextSize(k.getType() == 7 ? 26.0f : label.length() > 1 ? 32.0f : 46.0f);
                    VrUi.this.paint.setTextAlign(Paint.Align.CENTER);
                    c.drawText(label, k.getR().centerX(), VrUi.this.textY(k.getR()), VrUi.this.paint);
                    c2 = 0;
                    i = 157;
                }
            }
        });
    }
}
