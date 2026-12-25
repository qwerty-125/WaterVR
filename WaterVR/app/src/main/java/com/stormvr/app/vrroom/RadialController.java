package com.stormvr.app.vrroom;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.google.common.net.HttpHeaders;
import com.stormvr.app.applauncher.ExternalAppSession;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RadialMenu.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\u0018\u0000 g2\u00020\u0001:\u0004ghijB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002J\u0006\u00108\u001a\u000205J\u0006\u00109\u001a\u000205J\u0006\u0010:\u001a\u000205J\b\u0010;\u001a\u000205H\u0002J\b\u0010<\u001a\u000205H\u0002J\b\u0010=\u001a\u000205H\u0002J\u0010\u0010>\u001a\u0002052\u0006\u0010?\u001a\u000202H\u0002J0\u0010@\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u0010A\u001a\u0002022\u0006\u0010B\u001a\u0002022\u0006\u0010C\u001a\u0002022\u0006\u0010D\u001a\u00020\nH\u0002J \u0010E\u001a\u0002052\u0006\u0010F\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u00122\u0006\u0010H\u001a\u00020\nH\u0002J\u0006\u0010I\u001a\u00020\u0014J\u0006\u0010J\u001a\u00020\u0014J\u0006\u0010K\u001a\u000205J\u0018\u0010L\u001a\u0002052\u0006\u0010M\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u0012H\u0002J\u0006\u0010N\u001a\u000205J\u0018\u0010O\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u001cH\u0002J\b\u0010Q\u001a\u000205H\u0002J\u0016\u0010R\u001a\u00020\n2\u0006\u00103\u001a\u0002022\u0006\u0010S\u001a\u000202J\u0016\u0010T\u001a\u0002052\u0006\u0010U\u001a\u00020\n2\u0006\u00103\u001a\u000202J\u000e\u0010V\u001a\u00020\u00142\u0006\u0010U\u001a\u00020\nJ\u0016\u0010W\u001a\u0002052\u0006\u0010U\u001a\u00020\n2\u0006\u00103\u001a\u000202J\u0006\u0010X\u001a\u000205J\b\u0010Y\u001a\u000205H\u0002J\u0006\u0010Z\u001a\u000205J\u0018\u0010[\u001a\u00020\n2\u0006\u0010\\\u001a\u0002022\u0006\u0010]\u001a\u000202H\u0002J\u0010\u0010^\u001a\u0002052\u0006\u0010G\u001a\u00020\u0012H\u0002J\u0010\u0010_\u001a\u0002052\u0006\u0010D\u001a\u000202H\u0002J\u0010\u0010`\u001a\u0002052\u0006\u0010a\u001a\u000202H\u0002J\u0010\u0010b\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\b\u0010c\u001a\u000205H\u0002J\u0018\u0010d\u001a\u0002052\u0006\u0010e\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u0012H\u0002J\u000e\u0010f\u001a\u0002052\u0006\u0010G\u001a\u00020\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u000e\u0010&\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010(\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/stormvr/app/vrroom/RadialController;", "", "st", "Lcom/stormvr/app/vrroom/VrState;", "ui", "Lcom/stormvr/app/vrroom/VrUi;", "host", "Lcom/stormvr/app/vrroom/RadialController$Host;", "(Lcom/stormvr/app/vrroom/VrState;Lcom/stormvr/app/vrroom/VrUi;Lcom/stormvr/app/vrroom/RadialController$Host;)V", "PURPLE", "", "blocked", "brightHit", "", "Landroid/graphics/RectF;", "[Landroid/graphics/RectF;", "dwellQ", "joinStart", "", "joined", "", "lastJoinT", "lostSince", "menuHand", "menuOpen", "needCenter", "needRelease", "neutral", "", "neutralInit", "outQ", "outSince", "p", "Landroid/graphics/Paint;", "page", "pages", "Lcom/stormvr/app/vrroom/RadialController$Page;", "[Lcom/stormvr/app/vrroom/RadialController$Page;", "pinchPrev", "rectHit", "rectMode", "rectOpen", "releaseAt", "sel", "selSince", "sigRadial", "sigRect", "sigRing", "tmpC", "brFrac", "", "u", "clear", "", "c", "Landroid/graphics/Canvas;", "closeAll", "closeMenu", "closeRect", "drawBright", "drawRadial", "drawRect", "drawRing", "prog", "drawSun", "cx", "cy", "r", "a", "flipPage", "np", "now", "fromSector", "isBrightOpen", "isMenuOpen", "openBrightness", "openMenu", "h", "openRect", "palmCenter", "out", "placeOverlay", "rectAt", "v", "rectDrag", "idx", "rectIsTrack", "rectPress", "rectRelease", "redraw", "reset", "sectorOf", "dx", "dy", "selectionStep", "setAlpha", "setDark", "f", "trackFrac", "trackNeutral", "trigger", "k", "update", "Companion", HttpHeaders.HOST, "Item", "Page", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RadialController {
    public static final float DEAD_M = 0.04f;
    public static final long DWELL_MS = 2000;
    public static final long GRACE_MS = 450;
    public static final long HOLD_MS = 2500;
    public static final long LOST_CLOSE_MS = 1500;
    public static final long NAV_DWELL_MS = 1200;
    public static final long OPEN_MS = 500;
    public static final long OUT_CLOSE_MS = 350;
    public static final float OUT_M = 0.26f;
    public static final float OUT_WARN_M = 0.18f;
    public static final long SHOW_MS = 120;
    private final int PURPLE;
    private int blocked;
    private final RectF[] brightHit;
    private int dwellQ;
    private final Host host;
    private long joinStart;
    private boolean joined;
    private long lastJoinT;
    private long lostSince;
    private int menuHand;
    private boolean menuOpen;
    private boolean needCenter;
    private boolean needRelease;
    private final float[] neutral;
    private boolean neutralInit;
    private int outQ;
    private long outSince;
    private final Paint p;
    private int page;
    private final Page[] pages;
    private boolean pinchPrev;
    private final RectF[] rectHit;
    private final RectF[] zoomHit;
    private int rectMode;
    private boolean rectOpen;
    private long releaseAt;
    private int sel;
    private long selSince;
    private int sigRadial;
    private int sigRect;
    private int sigRing;
    private final VrState st;
    private final float[] tmpC;
    private final VrUi ui;
    private static final int[] PALM = {0, 5, 9, 13, 17};

    /* JADX INFO: compiled from: RadialMenu.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH&¨\u0006\f"}, d2 = {"Lcom/stormvr/app/vrroom/RadialController$Host;", "", "changed", "", "notice", "text", "", "onAction", "id", "", "recenter", "stateOf", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Host {
        void changed();

        void notice(String text);

        void onAction(int id);

        void recenter();

        int stateOf(int id);
    }

    public RadialController(VrState st, VrUi ui, Host host) {
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(host, "host");
        this.st = st;
        this.ui = ui;
        this.host = host;
        this.pages = new Page[]{new Page("Principal", new Item[]{new Item(1, "📷", "Câmera"), new Item(2, "🖥", "2ª tela"), new Item(3, "🚫", "Fechar telas"), new Item(4, "⌨", "Teclado"), new Item(5, "✕", "Fechar"), new Item(25, "🌙", "Ambiente"), new Item(7, "◎", "Centralizar"), new Item(8, "›", "Mais")}), new Page("Tela e mãos", new Item[]{new Item(11, "📺", "Curva"), new Item(13, "➕", "Tela maior"), new Item(12, "🔦", "Lasers"), new Item(19, "🙌", "2 mãos"), new Item(5, "✕", "Fechar"), new Item(14, "➖", "Tela menor"), new Item(9, "‹", "Anterior"), new Item(8, "›", "Mais")}), new Page("Zoom da câmera", new Item[]{new Item(Radial.A_ZOOM, "🔍", "Ajustar"), new Item(Radial.A_ZOOM_IN, "➕", "Ampliar"), new Item(1, "📷", "Câmera"), new Item(Radial.A_ZOOM_PRESET, "½", "Zoom 0,5"), new Item(5, "✕", "Fechar"), new Item(Radial.A_ZOOM_OUT, "➖", "Reduzir"), new Item(9, "‹", "Anterior"), new Item(8, "›", "Mais")}), new Page("Navegador", new Item[]{new Item(10, "🏠", "Home"), new Item(18, "🔄", "Recarregar"), new Item(17, "➡", "Pág. seguinte"), new Item(15, "🍃", "Modo leve"), new Item(5, "✕", "Fechar"), new Item(16, "⬅", "Pág. anterior"), new Item(9, "‹", "Anterior"), new Item(8, "›", "Mais")}), new Page("Ambiente", new Item[]{new Item(21, "🏠", "Sala"), new Item(22, "🌙", "Na Lua"), new Item(23, "🌌", "Aurora"), new Item(24, "☀", "Brilho"), new Item(5, "✕", "Fechar"), new Item(6, "🎚", "Ajustes"), new Item(9, "‹", "Anterior"), new Item(20, "⟲", "Início")})};
        this.menuHand = 1;
        this.sel = -1;
        this.neutral = new float[3];
        this.tmpC = new float[3];
        this.blocked = -1;
        this.sigRadial = Integer.MIN_VALUE;
        this.sigRect = Integer.MIN_VALUE;
        this.sigRing = -1;
        this.rectHit = new RectF[]{new RectF(30.0f, 150.0f, 150.0f, 220.0f), new RectF(750.0f, 150.0f, 870.0f, 220.0f), new RectF(160.0f, 150.0f, 740.0f, 220.0f), new RectF(30.0f, 310.0f, 150.0f, 380.0f), new RectF(750.0f, 310.0f, 870.0f, 380.0f), new RectF(160.0f, 310.0f, 740.0f, 380.0f), new RectF(290.0f, 410.0f, 610.0f, 500.0f)};
        this.zoomHit = new RectF[]{new RectF(30.0f, 150.0f, 150.0f, 220.0f), new RectF(750.0f, 150.0f, 870.0f, 220.0f), new RectF(160.0f, 150.0f, 740.0f, 220.0f), new RectF(60.0f, 270.0f, 440.0f, 350.0f), new RectF(460.0f, 270.0f, 840.0f, 350.0f), new RectF(0.0f, 0.0f, 0.0f, 0.0f), new RectF(290.0f, 410.0f, 610.0f, 500.0f)};
        this.brightHit = new RectF[]{new RectF(10.0f, 110.0f, 150.0f, 250.0f), new RectF(750.0f, 110.0f, 890.0f, 250.0f), new RectF(140.0f, 100.0f, 760.0f, 260.0f), new RectF(0.0f, 0.0f, 0.0f, 0.0f), new RectF(0.0f, 0.0f, 0.0f, 0.0f), new RectF(0.0f, 0.0f, 0.0f, 0.0f), new RectF(800.0f, 8.0f, 892.0f, 92.0f)};
        this.p = new Paint(1);
        this.PURPLE = Color.rgb(0, 119, 247);
    }

    /* JADX INFO: compiled from: RadialMenu.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/stormvr/app/vrroom/RadialController$Item;", "", "id", "", "icon", "", "label", "(ILjava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getId", "()I", "isNav", "", "()Z", "getLabel", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Item {
        private final String icon;
        private final int id;
        private final String label;

        public Item(int id, String icon, String label) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(label, "label");
            this.id = id;
            this.icon = icon;
            this.label = label;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final int getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean isNav() {
            return this.id == 8 || this.id == 9 || this.id == 20;
        }
    }

    /* JADX INFO: compiled from: RadialMenu.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/stormvr/app/vrroom/RadialController$Page;", "", "title", "", "items", "", "Lcom/stormvr/app/vrroom/RadialController$Item;", "(Ljava/lang/String;[Lcom/stormvr/app/vrroom/RadialController$Item;)V", "getItems", "()[Lcom/stormvr/app/vrroom/RadialController$Item;", "[Lcom/stormvr/app/vrroom/RadialController$Item;", "getTitle", "()Ljava/lang/String;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Page {
        private final Item[] items;
        private final String title;

        public Page(String title, Item[] items) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(items, "items");
            this.title = title;
            this.items = items;
        }

        public final Item[] getItems() {
            return this.items;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: isMenuOpen, reason: from getter */
    public final boolean getMenuOpen() {
        return this.menuOpen;
    }

    public final void reset() {
        this.joined = false;
        this.needRelease = false;
        this.menuOpen = false;
        this.rectOpen = false;
        this.st.setHoldProg(0.0f);
        this.st.setRadialOn(false);
        this.st.setRectOn(false);
        this.st.setRectBelow(false);
        this.st.setRectBright(false);
        this.sel = -1;
        this.sigRadial = Integer.MIN_VALUE;
        this.sigRect = Integer.MIN_VALUE;
        this.sigRing = -1;
    }

    public final void update(long now) {
        VrState s = this.st;
        if (s.getFullscreen() || !s.getHandsOn() || s.getGesturesOff()) {
            if (this.joined || this.menuOpen || s.getHoldProg() > 0.0f) {
                this.joined = false;
                this.needRelease = false;
                s.setHoldProg(0.0f);
                if (this.menuOpen) {
                    closeMenu();
                }
                this.sigRing = -1;
            }
            if (s.getFullscreen() && this.rectOpen) {
                closeRect();
            }
            redraw();
            return;
        }
        int h = -1;
        synchronized (s.getHandLock()) {
            for (int i = 0; i < 2; i++) {
                if (s.getHandValid()[i] && s.getHandPalm()[i]) {
                    h = i;
                    break;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        if (h >= 0) {
            this.lastJoinT = now;
            if (!this.joined) {
                this.joined = true;
                this.joinStart = now;
                this.needRelease = false;
            }
            long el = now - this.joinStart;
            if (!this.needRelease) {
                s.setHoldProg(el >= 120 ? RangesKt.coerceIn((float) el / HOLD_MS, 0.0f, 1.0f) : 0.0f);
                if (s.getDevMenu() && !this.menuOpen && !this.rectOpen && el >= 500) {
                    openMenu(h, now);
                }
                if (el >= HOLD_MS) {
                    this.needRelease = true;
                    s.setHoldProg(0.0f);
                    closeAll();
                    this.host.recenter();
                    this.host.notice("Tela recentralizada");
                }
            }
            if (this.menuOpen) {
                trackNeutral();
            }
        } else if (this.joined && now - this.lastJoinT > 450) {
            this.joined = false;
            s.setHoldProg(0.0f);
            if (this.menuOpen && !this.needRelease) {
                this.releaseAt = now;
                this.sel = -1;
                this.selSince = now;
                this.needCenter = false;
                this.pinchPrev = s.getHandPinch()[this.menuHand];
                this.outSince = 0L;
                this.lostSince = 0L;
            }
            this.needRelease = false;
        }
        if (this.menuOpen && !this.joined) {
            selectionStep(now);
        }
        redraw();
    }

    private final boolean palmCenter(int h, float[] out) {
        boolean ok = false;
        synchronized (this.st.getHandLock()) {
            if (this.st.getHandValid()[h]) {
                float[] p = this.st.getHandPts()[h];
                float x = 0.0f;
                float y = 0.0f;
                float z = 0.0f;
                for (int i : PALM) {
                    x += p[i * 3];
                    y += p[(i * 3) + 1];
                    z += p[(i * 3) + 2];
                }
                out[0] = x / 5.0f;
                out[1] = y / 5.0f;
                out[2] = z / 5.0f;
                ok = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        return ok;
    }

    private final void trackNeutral() {
        if (palmCenter(this.menuHand, this.tmpC)) {
            if (this.neutralInit) {
                for (int k = 0; k < 3; k++) {
                    float[] fArr = this.neutral;
                    fArr[k] = fArr[k] + ((this.tmpC[k] - this.neutral[k]) * 0.3f);
                }
                return;
            }
            for (int k2 = 0; k2 < 3; k2++) {
                this.neutral[k2] = this.tmpC[k2];
            }
            this.neutralInit = true;
        }
    }

    private final void placeOverlay() {
        float fx;
        float fy;
        float fz;
        float rx;
        float ry;
        VrState s = this.st;
        float[] g = s.getGaze();
        float fx2 = g[0];
        float fy2 = g[1];
        float fz2 = g[2];
        float fl = (float) Math.sqrt((fx2 * fx2) + (fy2 * fy2) + (fz2 * fz2));
        if (fl < 0.001f) {
            fx = 0.0f;
            fy = 1.0f;
            fz = 0.0f;
        } else {
            fx = fx2 / fl;
            fy = fy2 / fl;
            fz = fz2 / fl;
        }
        float rx2 = fy;
        float ry2 = -fx;
        float rl = (float) Math.hypot(rx2, ry2);
        if (rl < 0.2f) {
            rx = 1.0f;
            ry = 0.0f;
        } else {
            rx = rx2 / rl;
            ry = ry2 / rl;
        }
        float ux = ry * fz;
        float uy = (-rx) * fz;
        float uz = (rx * fy) - (ry * fx);
        s.getOvR()[0] = rx;
        s.getOvR()[1] = ry;
        s.getOvR()[2] = 0.0f;
        s.getOvU()[0] = ux;
        s.getOvU()[1] = uy;
        s.getOvU()[2] = uz;
        s.getOvC()[0] = s.getHeadX() + (fx * 1.4f);
        s.getOvC()[1] = s.getHeadY() + (fy * 1.4f);
        s.getOvC()[2] = s.getHeadZ() + (1.4f * fz);
    }

    private final void openMenu(int h, long now) {
        VrState s = this.st;
        placeOverlay();
        this.menuHand = h;
        this.menuOpen = true;
        s.setRadialOn(true);
        this.page = 0;
        this.sel = -1;
        this.selSince = now;
        this.blocked = -1;
        this.neutralInit = false;
        trackNeutral();
        this.sigRadial = Integer.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    private final void selectionStep(long now) {
        VrState s = this.st;
        if (!palmCenter(this.menuHand, this.tmpC)) {
            if (this.lostSince == 0) {
                this.lostSince = now;
            } else if (now - this.lostSince > LOST_CLOSE_MS) {
                closeMenu();
                return;
            }
            this.sel = -1;
            this.dwellQ = 0;
            return;
        }
        this.lostSince = 0L;
        if (!this.neutralInit) {
            for (int k = 0; k < 3; k++) {
                this.neutral[k] = this.tmpC[k];
            }
            this.neutralInit = true;
        }
        float dxw = this.tmpC[0] - this.neutral[0];
        float dyw = this.tmpC[1] - this.neutral[1];
        float dzw = this.tmpC[2] - this.neutral[2];
        float dx = (s.getOvR()[0] * dxw) + (s.getOvR()[1] * dyw) + (s.getOvR()[2] * dzw);
        float dy = (s.getOvU()[0] * dxw) + (s.getOvU()[1] * dyw) + (s.getOvU()[2] * dzw);
        float mag = (float) Math.hypot(dx, dy);
        if (mag <= 0.26f) {
            this.outSince = 0L;
        } else if (this.outSince == 0) {
            this.outSince = now;
        } else if (now - this.outSince > 350) {
            closeMenu();
            return;
        }
        this.outQ = (int) (RangesKt.coerceIn((mag - 0.18f) / 0.07999998f, 0.0f, 1.0f) * 8.0f);
        if (mag < 0.04f) {
            this.needCenter = false;
        }
        int newSel = mag >= 0.04f && mag <= 0.26f && !this.needCenter ? sectorOf(dx, dy) : -1;
        if (this.blocked >= 0) {
            if (newSel != this.blocked) {
                this.blocked = -1;
            } else {
                newSel = -1;
            }
        }
        if (newSel != this.sel) {
            this.sel = newSel;
            this.selSince = now;
        }
        this.dwellQ = 0;
        boolean pinch = s.getHandPinch()[this.menuHand];
        boolean pinchRise = pinch && !this.pinchPrev;
        this.pinchPrev = pinch;
        if (this.sel >= 0 && pinchRise && now - this.releaseAt > 500) {
            trigger(this.sel, now);
        }
    }

    private final int sectorOf(float dx, float dy) {
        double ang = Math.toDegrees(Math.atan2(dy, dx));
        int k = (int) Math.round((90.0d - ang) / 45.0d);
        return ((k % 8) + 8) % 8;
    }

    private final void trigger(int k, long now) {
        Item it = this.pages[this.page].getItems()[k];
        this.needCenter = true;
        this.sel = -1;
        this.selSince = now;
        this.dwellQ = 0;
        switch (it.getId()) {
            case 5:
                closeMenu();
                break;
            case 8:
                flipPage(RangesKt.coerceAtMost(this.page + 1, this.pages.length - 1), now, k);
                break;
            case 9:
                flipPage(RangesKt.coerceAtLeast(this.page - 1, 0), now, k);
                break;
            case 20:
                flipPage(0, now, k);
                break;
            default:
                closeMenu();
                this.host.onAction(it.getId());
                break;
        }
    }

    private final void flipPage(int np, long now, int fromSector) {
        this.page = np;
        this.sel = -1;
        this.selSince = now;
        this.dwellQ = 0;
        this.needCenter = false;
        this.blocked = -1;
        this.outSince = 0L;
        this.sigRadial = Integer.MIN_VALUE;
    }

    public final void closeMenu() {
        this.menuOpen = false;
        this.st.setRadialOn(false);
        this.sel = -1;
        this.dwellQ = 0;
        this.outQ = 0;
        this.sigRadial = Integer.MIN_VALUE;
    }

    public final void openRect() {
        this.rectMode = 0;
        this.st.setRectBright(false);
        this.st.setRectBelow(false);
        this.st.getOvSize()[0] = 1.05f;
        this.st.getOvSize()[1] = 0.6066667f;
        this.rectOpen = true;
        this.st.setRectOn(true);
        this.sigRect = Integer.MIN_VALUE;
    }

    public final void openZoom() {
        openRect();
        this.rectMode = 2;
    }

    public final void openBrightness() {
        if (this.menuOpen) {
            closeMenu();
        }
        this.rectMode = 1;
        this.st.setRectBright(true);
        this.st.setRectBelow(true);
        this.rectOpen = true;
        this.st.setRectOn(true);
        this.st.updateGeom();
        this.sigRect = Integer.MIN_VALUE;
    }

    public final boolean isBrightOpen() {
        return this.rectOpen && this.rectMode == 1;
    }

    public final void closeRect() {
        this.rectOpen = false;
        this.st.setRectBelow(false);
        this.st.setRectBright(false);
        this.st.setRectOn(false);
        this.sigRect = Integer.MIN_VALUE;
    }

    public final void closeAll() {
        closeMenu();
        closeRect();
    }

    public final int rectAt(float u, float v) {
        float px = 900.0f * u;
        float py = (this.rectMode == 1 ? 300.0f : 520.0f) * v;
        RectF[] hits = this.rectMode == 1 ? this.brightHit : this.rectMode == 2 ? this.zoomHit : this.rectHit;
        int length = hits.length;
        for (int i = 0; i < length; i++) {
            if (hits[i].contains(px, py)) {
                return i;
            }
        }
        return -1;
    }

    private final float trackFrac(float u) {
        return RangesKt.coerceIn(((900.0f * u) - 170.0f) / 560.0f, 0.0f, 1.0f);
    }

    private final float brFrac(float u) {
        return RangesKt.coerceIn(((900.0f * u) - 150.0f) / 600.0f, 0.0f, 1.0f);
    }

    private final void setDark(float f) {
        this.st.setBgBright(1.0f - (((float) Math.rint(RangesKt.coerceIn(f, 0.0f, 1.0f) * 20.0f)) / 20.0f));
    }

    private final void setAlpha(float a) {
        this.st.setScreenAlpha(RangesKt.coerceIn(((float) Math.rint(a * 20.0f)) / 20.0f, 0.25f, 1.0f));
    }

    public final boolean rectIsTrack(int idx) {
        return idx == 2 || idx == 5;
    }

    public final void rectPress(int idx, float u) {
        if (this.rectMode == 1) {
            switch (idx) {
                case 0:
                    this.st.setBgBright(RangesKt.coerceIn(this.st.getBgBright() - 0.1f, 0.0f, 1.0f));
                    break;
                case 1:
                    this.st.setBgBright(RangesKt.coerceIn(this.st.getBgBright() + 0.1f, 0.0f, 1.0f));
                    break;
                case 2:
                    this.st.setBgBright(brFrac(u));
                    break;
                case 6:
                    closeRect();
                    break;
            }
            if (!rectIsTrack(idx)) {
                this.host.changed();
                return;
            }
            return;
        }
        if (this.rectMode == 2) {
            switch (idx) {
                case 0:
                    this.st.setCamZoom(CamZoom.step(this.st.getCamZoom(), -1));
                    break;
                case 1:
                    this.st.setCamZoom(CamZoom.step(this.st.getCamZoom(), 1));
                    break;
                case 2:
                    this.st.setCamZoom(CamZoom.fromFrac(trackFrac(u)));
                    break;
                case 3:
                    this.st.setCamZoom(CamZoom.PRESET);
                    break;
                case 4:
                    this.st.setCamZoom(CamZoom.DEFAULT);
                    break;
                case 6:
                    closeRect();
                    break;
            }
            if (!rectIsTrack(idx)) {
                this.host.changed();
            }
            return;
        }
        switch (idx) {
            case 0:
                setDark((1.0f - this.st.getBgBright()) - 0.1f);
                break;
            case 1:
                setDark((1.0f - this.st.getBgBright()) + 0.1f);
                break;
            case 2:
                setDark(trackFrac(u));
                break;
            case 3:
                setAlpha(this.st.getScreenAlpha() - 0.05f);
                break;
            case 4:
                setAlpha(this.st.getScreenAlpha() + 0.05f);
                break;
            case 5:
                setAlpha((trackFrac(u) * 0.75f) + 0.25f);
                break;
            case 6:
                closeRect();
                break;
        }
        if (!rectIsTrack(idx)) {
            this.host.changed();
        }
    }

    public final void rectDrag(int idx, float u) {
        if (this.rectMode == 1) {
            if (idx == 2) {
                this.st.setBgBright(brFrac(u));
            }
        } else if (this.rectMode == 2) {
            if (idx == 2) {
                this.st.setCamZoom(CamZoom.fromFrac(trackFrac(u)));
            }
        } else {
            switch (idx) {
                case 2:
                    setDark(trackFrac(u));
                    break;
                case 5:
                    setAlpha((trackFrac(u) * 0.75f) + 0.25f);
                    break;
            }
        }
    }

    public final void rectRelease() {
        this.host.changed();
    }

    private final void redraw() {
        VrState s = this.st;
        if (s.getRadialOn()) {
            int sig = (this.page * 100) + ((this.sel + 1) * 7) + (this.dwellQ * 1009) + (this.outQ * 31337) + (this.joined ? 17 : 0);
            for (Item it : this.pages[this.page].getItems()) {
                sig = (sig * 31) + this.host.stateOf(it.getId());
            }
            if (sig != this.sigRadial) {
                this.sigRadial = sig;
                drawRadial();
            }
        }
        if (s.getRectOn()) {
            int sig2 = (((((MathKt.roundToInt(s.getBgBright() * 200.0f) * 1000) + MathKt.roundToInt(s.getScreenAlpha() * 100.0f) + (this.rectMode * 7919) + (CamZoom.toStep(s.getCamZoom()) * 104729) + (s.getPassthrough() ? 15485863 : 0)) * 31) + (s.getHoverKind()[0] == 8 ? s.getHoverIdx()[0] : -1)) * 31) + (s.getHoverKind()[1] == 8 ? s.getHoverIdx()[1] : -1);
            if (sig2 != this.sigRect) {
                this.sigRect = sig2;
                drawRect();
            }
        }
        if (s.getHoldProg() > 0.0f) {
            int q = (int) (s.getHoldProg() * 50.0f);
            if (q != this.sigRing) {
                this.sigRing = q;
                drawRing(s.getHoldProg());
                return;
            }
            return;
        }
        this.sigRing = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clear(Canvas c) {
        c.drawColor(0, PorterDuff.Mode.CLEAR);
    }

    private final void drawRing(final float prog) {
        this.ui.getRing().draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.RadialController.drawRing.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas c) {
                Intrinsics.checkNotNullParameter(c, "c");
                RadialController.this.clear(c);
                RadialController.this.p.setShader(null);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(Color.argb(220, 11, 16, 20));
                c.drawCircle(128.0f, 128.0f, 122.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.STROKE);
                RadialController.this.p.setStrokeWidth(18.0f);
                RadialController.this.p.setStrokeCap(Paint.Cap.BUTT);
                RadialController.this.p.setColor(Color.argb(70, 255, 255, 255));
                c.drawCircle(128.0f, 128.0f, 98.0f, RadialController.this.p);
                RadialController.this.p.setStrokeCap(Paint.Cap.ROUND);
                RadialController.this.p.setColor(RadialController.this.PURPLE);
                c.drawArc(new RectF(128.0f - 98.0f, 128.0f - 98.0f, 128.0f + 98.0f, 98.0f + 128.0f), -90.0f, prog * 360.0f, false, RadialController.this.p);
                RadialController.this.p.setStrokeCap(Paint.Cap.BUTT);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(-1);
                RadialController.this.p.setTextAlign(Paint.Align.CENTER);
                RadialController.this.p.setTypeface(Typeface.DEFAULT_BOLD);
                RadialController.this.p.setTextSize(92.0f);
                int rem = RangesKt.coerceAtLeast((int) Math.ceil((1.0f - prog) * 2.5f), 0);
                c.drawText(String.valueOf(rem), 128.0f, 32.0f + 128.0f, RadialController.this.p);
            }
        });
    }

    private final void drawRadial() {
        final Page pg = this.pages[this.page];
        final Item[] items = pg.getItems();
        this.ui.getRadial().draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.RadialController.drawRadial.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas c) {
                int i;
                int i2;
                int i3;
                String title;
                String sub;
                String label;
                int iRgb;
                float f;
                String label2;
                int iArgb;
                Intrinsics.checkNotNullParameter(c, "c");
                RadialController.this.clear(c);
                RadialController.this.p.setShader(null);
                RadialController.this.p.setTypeface(Typeface.DEFAULT);
                RadialController.this.p.setTextAlign(Paint.Align.CENTER);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(Color.argb(228, 11, 16, 20));
                c.drawCircle(384.0f, 384.0f, 378.0f, RadialController.this.p);
                int k = 0;
                while (true) {
                    i = 8;
                    i2 = 255;
                    if (k >= 8) {
                        break;
                    }
                    Item it = items[k];
                    float start = (((k * 45.0f) - 90.0f) - 22.5f) + 1.5f;
                    boolean isSel = k == RadialController.this.sel;
                    float rr = isSel ? 372.0f : 360.0f;
                    RadialController.this.p.setStyle(Paint.Style.FILL);
                    Paint paint = RadialController.this.p;
                    if (isSel) {
                        iArgb = RadialController.this.PURPLE;
                    } else if (it.getId() == 5) {
                        iArgb = Color.argb(235, 74, 30, 56);
                    } else {
                        iArgb = it.isNav() ? Color.argb(235, 34, 36, 84) : Color.argb(235, 34, 44, 52);
                    }
                    paint.setColor(iArgb);
                    c.drawArc(new RectF(384.0f - rr, 384.0f - rr, 384.0f + rr, 384.0f + rr), start, 42.0f, true, RadialController.this.p);
                    if (isSel) {
                        RadialController.this.p.setStyle(Paint.Style.STROKE);
                        RadialController.this.p.setStrokeWidth(4.0f);
                        RadialController.this.p.setColor(Color.argb(200, 204, 229, 255));
                        c.drawArc(new RectF(384.0f - rr, 384.0f - rr, 384.0f + rr, 384.0f + rr), start, 42.0f, true, RadialController.this.p);
                    }
                    k++;
                }
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(Color.rgb(11, 16, 20));
                c.drawCircle(384.0f, 384.0f, 140.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.STROKE);
                RadialController.this.p.setStrokeWidth(5.0f);
                RadialController.this.p.setColor(RadialController.this.PURPLE);
                c.drawCircle(384.0f, 384.0f, 140.0f, RadialController.this.p);
                if (RadialController.this.outQ > 0) {
                    RadialController.this.p.setStrokeWidth(12.0f);
                    RadialController.this.p.setColor(Color.argb((RadialController.this.outQ * 255) / 8, 255, 70, 70));
                    c.drawCircle(384.0f, 384.0f, 374.0f, RadialController.this.p);
                }
                int k2 = 0;
                while (k2 < i) {
                    Item it2 = items[k2];
                    double a = Math.toRadians((((double) k2) * 45.0d) - 90.0d);
                    float ix = (((float) Math.cos(a)) * 252.0f) + 384.0f;
                    float iy = (((float) Math.sin(a)) * 252.0f) + 384.0f;
                    boolean isSel2 = k2 == RadialController.this.sel;
                    int stv = RadialController.this.host.stateOf(it2.getId());
                    RadialController.this.p.setStyle(Paint.Style.FILL);
                    Paint paint2 = RadialController.this.p;
                    if (isSel2) {
                        iRgb = -1;
                    } else {
                        iRgb = it2.isNav() ? Color.rgb(170, 180, i2) : Color.rgb(212, 227, 241);
                    }
                    paint2.setColor(iRgb);
                    RadialController.this.p.setTypeface(it2.isNav() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                    Paint paint3 = RadialController.this.p;
                    if (it2.getId() == 5) {
                        f = 82.0f;
                    } else {
                        f = it2.isNav() ? 96.0f : 66.0f;
                    }
                    paint3.setTextSize(f);
                    c.drawText(it2.getIcon(), ix, (it2.isNav() ? 22.0f : 8.0f) + iy, RadialController.this.p);
                    RadialController.this.p.setTextSize(25.0f);
                    RadialController.this.p.setTypeface(Typeface.DEFAULT_BOLD);
                    if (it2.getId() == 3 && stv == 1) {
                        label2 = "Abrir telas";
                    } else if (it2.getId() == 11) {
                        label2 = stv == 1 ? "Tela curva" : "Tela plana";
                    } else if (it2.getId() == 19) {
                        label2 = stv == 1 ? "2 mãos" : "1 mão";
                    } else {
                        label2 = it2.getId() == 25 ? "Ambiente: " + new String[]{"sala", "na Lua", "aurora"}[RangesKt.coerceIn(stv, 0, 2)] : it2.getLabel();
                    }
                    String lab = label2;
                    c.drawText(lab, ix, 48.0f + iy, RadialController.this.p);
                    if (stv >= 0 && it2.getId() != 3 && it2.getId() != 11 && it2.getId() != 19 && it2.getId() != 25) {
                        RadialController.this.p.setStyle(Paint.Style.FILL);
                        RadialController.this.p.setColor(stv == 1 ? Color.rgb(90, 235, 140) : Color.argb(150, 153, 163, 169));
                        c.drawCircle(40.0f + ix, iy - 44.0f, 10.0f, RadialController.this.p);
                    }
                    k2++;
                    i = 8;
                    i2 = 255;
                }
                if (RadialController.this.sel >= 0 && RadialController.this.dwellQ > 0) {
                    float start2 = (((RadialController.this.sel * 45.0f) - 90.0f) - 22.5f) + 1.5f;
                    RadialController.this.p.setStyle(Paint.Style.STROKE);
                    RadialController.this.p.setStrokeWidth(14.0f);
                    RadialController.this.p.setStrokeCap(Paint.Cap.ROUND);
                    RadialController.this.p.setColor(-1);
                    i3 = 8;
                    c.drawArc(new RectF(384.0f - 352.0f, 384.0f - 352.0f, 384.0f + 352.0f, 352.0f + 384.0f), start2, (RadialController.this.dwellQ / 20.0f) * 42.0f, false, RadialController.this.p);
                    RadialController.this.p.setStrokeCap(Paint.Cap.BUTT);
                } else {
                    i3 = 8;
                }
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(-1);
                RadialController.this.p.setTypeface(Typeface.DEFAULT_BOLD);
                if (RadialController.this.joined) {
                    title = "Solte os dedos";
                    sub = "e empurre a mão";
                } else if (RadialController.this.sel >= 0) {
                    Item it3 = items[RadialController.this.sel];
                    if (it3.getId() == 3 && RadialController.this.host.stateOf(it3.getId()) == 1) {
                        label = "Abrir telas";
                    } else if (it3.getId() == i3) {
                        label = "Mais opções";
                    } else if (it3.getId() == 9) {
                        label = "Página anterior";
                    } else if (it3.getId() == 20) {
                        label = "Ir ao início";
                    } else {
                        label = it3.getId() == 25 ? "Ambiente: " + new String[]{"sala", "na Lua", "aurora"}[RangesKt.coerceIn(RadialController.this.host.stateOf(it3.getId()), 0, 2)] : it3.getLabel();
                    }
                    title = label;
                    sub = "faça a pinça para confirmar";
                } else {
                    title = pg.getTitle();
                    sub = "empurre a mão";
                }
                RadialController.this.p.setTextSize(title.length() > 12 ? 28.0f : 36.0f);
                c.drawText(title, 384.0f, 384.0f - 6.0f, RadialController.this.p);
                RadialController.this.p.setTypeface(Typeface.DEFAULT);
                RadialController.this.p.setTextSize(22.0f);
                RadialController.this.p.setColor(Color.argb(200, 137, 201, 255));
                c.drawText(sub, 384.0f, 30.0f + 384.0f, RadialController.this.p);
                int n = RadialController.this.pages.length;
                int i4 = 0;
                while (i4 < n) {
                    RadialController.this.p.setStyle(Paint.Style.FILL);
                    RadialController.this.p.setColor(i4 == RadialController.this.page ? RadialController.this.PURPLE : Color.argb(110, 137, 201, 255));
                    c.drawCircle(((i4 - ((n - 1) / 2.0f)) * 30.0f) + 384.0f, 78.0f + 384.0f, i4 == RadialController.this.page ? 9.0f : 7.0f, RadialController.this.p);
                    i4++;
                }
            }
        });
    }

    private final void drawRect() {
        if (this.rectMode == 1) {
            drawBright();
            return;
        }
        VrState s = this.st;
        final float dark = 1.0f - s.getBgBright();
        final float al = s.getScreenAlpha();
        final boolean zoomCard = this.rectMode == 2;
        final float zoom = s.getCamZoom();
        final boolean camOn = s.getPassthrough();
        final int[] hov = {s.getHoverKind()[0] == 8 ? s.getHoverIdx()[0] : -1, s.getHoverKind()[1] == 8 ? s.getHoverIdx()[1] : -1};
        this.ui.getRect().draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.RadialController.drawRect.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas c) {
                Intrinsics.checkNotNullParameter(c, "c");
                RadialController.this.clear(c);
                RadialController.this.p.setShader(null);
                RadialController.this.p.setTypeface(Typeface.DEFAULT_BOLD);
                RectF r = new RectF(6.0f, 6.0f, 894.0f, 514.0f);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(Color.argb(238, 11, 16, 20));
                c.drawRoundRect(r, 52.0f, 52.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.STROKE);
                RadialController.this.p.setStrokeWidth(5.0f);
                RadialController.this.p.setColor(RadialController.this.PURPLE);
                c.drawRoundRect(r, 52.0f, 52.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(-1);
                RadialController.this.p.setTextAlign(Paint.Align.CENTER);
                RadialController.this.p.setTextSize(40.0f);
                c.drawText(zoomCard ? "Zoom da câmera" : "Ajustes da sala", 450.0f, 68.0f, RadialController.this.p);
                if (zoomCard) {
                    invoke$row(RadialController.this, c, hov, 90.0f, camOn ? "Só a imagem da câmera" : "Ligue a Câmera para ver o efeito", CamZoom.toFrac(zoom), CamZoom.label(zoom), 0, 1, 2);
                    zoomButton(c, 70.0f, "Usar " + CamZoom.label(CamZoom.PRESET), 3, zoom == CamZoom.PRESET);
                    zoomButton(c, 470.0f, "Padrão " + CamZoom.label(CamZoom.DEFAULT), 4, zoom == CamZoom.DEFAULT);
                } else {
                invoke$row(RadialController.this, c, hov, 90.0f, "Escurecer a sala", dark, MathKt.roundToInt(dark * 100.0f) + "%", 0, 1, 2);
                invoke$row(RadialController.this, c, hov, 250.0f, "Opacidade da tela", RangesKt.coerceIn((al - 0.25f) / 0.75f, 0.0f, 1.0f), MathKt.roundToInt(al * 100.0f) + "%", 3, 4, 5);
                }
                RectF d = new RectF(300.0f, 420.0f, 600.0f, 490.0f);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(RadialController.drawRect$hot(hov, 6) ? RadialController.this.PURPLE : Color.argb(235, 70, 30, 56));
                c.drawRoundRect(d, 30.0f, 30.0f, RadialController.this.p);
                RadialController.this.p.setColor(-1);
                RadialController.this.p.setTextAlign(Paint.Align.CENTER);
                RadialController.this.p.setTextSize(34.0f);
                c.drawText("Pronto", d.centerX(), d.centerY() + 12.0f, RadialController.this.p);
            }

            private void zoomButton(Canvas c, float x, String text, int idx, boolean active) {
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(RadialController.drawRect$hot(hov, idx) ? RadialController.this.PURPLE : active ? Color.argb(235, 49, 77, 103) : Color.argb(235, 39, 51, 61));
                c.drawRoundRect(new RectF(x, 280.0f, x + 360.0f, 340.0f), 26.0f, 26.0f, RadialController.this.p);
                RadialController.this.p.setColor(-1);
                RadialController.this.p.setTextAlign(Paint.Align.CENTER);
                RadialController.this.p.setTextSize(30.0f);
                c.drawText(text, x + 180.0f, 321.0f, RadialController.this.p);
            }

            private static final void invoke$row(RadialController this$0, Canvas $c, int[] hov2, float r0, String label, float frac, String value, int iMinus, int iPlus, int iTrack) {
                this$0.p.setStyle(Paint.Style.FILL);
                this$0.p.setColor(Color.argb(230, 188, 219, 248));
                this$0.p.setTextSize(30.0f);
                this$0.p.setTextAlign(Paint.Align.LEFT);
                $c.drawText(label, 50.0f, r0 + 36.0f, this$0.p);
                this$0.p.setTextAlign(Paint.Align.RIGHT);
                this$0.p.setColor(-1);
                $c.drawText(value, 850.0f, r0 + 36.0f, this$0.p);
                int i = 0;
                Pair[] pairArr = {TuplesKt.to(Integer.valueOf(iMinus), "−"), TuplesKt.to(Integer.valueOf(iPlus), "+")};
                for (int i2 = 2; i < i2; i2 = 2) {
                    Pair pair = pairArr[i];
                    int i3 = ((Number) pair.component1()).intValue();
                    String sym = (String) pair.component2();
                    RectF b = new RectF(40.0f, r0 + 60.0f, 140.0f, r0 + 130.0f);
                    if (i3 == iPlus) {
                        b.set(760.0f, r0 + 60.0f, 860.0f, r0 + 130.0f);
                    }
                    this$0.p.setStyle(Paint.Style.FILL);
                    this$0.p.setColor(RadialController.drawRect$hot(hov2, i3) ? this$0.PURPLE : Color.argb(235, 39, 51, 61));
                    $c.drawRoundRect(b, 22.0f, 22.0f, this$0.p);
                    this$0.p.setColor(-1);
                    this$0.p.setTextAlign(Paint.Align.CENTER);
                    this$0.p.setTextSize(52.0f);
                    $c.drawText(sym, b.centerX(), b.centerY() + 18.0f, this$0.p);
                    i++;
                }
                RectF t = new RectF(170.0f, r0 + 84.0f, 730.0f, r0 + 106.0f);
                this$0.p.setStyle(Paint.Style.FILL);
                this$0.p.setColor(Color.argb(235, 39, 51, 61));
                $c.drawRoundRect(t, 11.0f, 11.0f, this$0.p);
                RectF f = new RectF(170.0f, r0 + 84.0f, (frac * 560.0f) + 170.0f, r0 + 106.0f);
                this$0.p.setColor(this$0.PURPLE);
                $c.drawRoundRect(f, 11.0f, 11.0f, this$0.p);
                this$0.p.setColor(-1);
                $c.drawCircle((frac * 560.0f) + 170.0f, r0 + 95.0f, RadialController.drawRect$hot(hov2, iTrack) ? 24.0f : 19.0f, this$0.p);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean drawRect$hot(int[] hov, int i) {
        return hov[0] == i || hov[1] == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawSun(Canvas c, float cx, float cy, float r, int a) {
        this.p.setStyle(Paint.Style.FILL);
        this.p.setColor(Color.argb(a, 255, 235, 170));
        c.drawCircle(cx, cy, r, this.p);
        this.p.setStyle(Paint.Style.STROKE);
        this.p.setStrokeWidth(0.22f * r);
        this.p.setStrokeCap(Paint.Cap.ROUND);
        for (int k = 0; k < 8; k++) {
            double ang = Math.toRadians(((double) k) * 45.0d);
            float ca = (float) Math.cos(ang);
            float sa = (float) Math.sin(ang);
            c.drawLine(cx + (ca * r * 1.45f), cy + (sa * r * 1.45f), cx + (ca * r * 1.95f), cy + (sa * r * 1.95f), this.p);
        }
        this.p.setStrokeCap(Paint.Cap.BUTT);
    }

    private final void drawBright() {
        VrState s = this.st;
        final float b = RangesKt.coerceIn(s.getBgBright(), 0.0f, 1.0f);
        final int[] hov = {s.getHoverKind()[0] == 8 ? s.getHoverIdx()[0] : -1, s.getHoverKind()[1] == 8 ? s.getHoverIdx()[1] : -1};
        this.ui.getBright().draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.RadialController.drawBright.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas c) {
                Intrinsics.checkNotNullParameter(c, "c");
                RadialController.this.clear(c);
                RadialController.this.p.setShader(null);
                RectF r = new RectF(6.0f, 6.0f, 894.0f, 294.0f);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(Color.argb(242, 11, 16, 20));
                c.drawRoundRect(r, 56.0f, 56.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.STROKE);
                RadialController.this.p.setStrokeWidth(5.0f);
                RadialController.this.p.setColor(RadialController.this.PURPLE);
                c.drawRoundRect(r, 56.0f, 56.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(-1);
                RadialController.this.p.setTypeface(Typeface.DEFAULT_BOLD);
                RadialController.this.p.setTextAlign(Paint.Align.LEFT);
                RadialController.this.p.setTextSize(34.0f);
                c.drawText("Brilho do fundo", 44.0f, 66.0f, RadialController.this.p);
                RadialController.this.p.setTextAlign(Paint.Align.RIGHT);
                RadialController.this.p.setTextSize(44.0f);
                c.drawText(MathKt.roundToInt(b * 100.0f) + "%", 770.0f, 68.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(RadialController.drawBright$hot$2(hov, 6) ? RadialController.this.PURPLE : Color.argb(235, 70, 30, 56));
                c.drawCircle(846.0f, 50.0f, 36.0f, RadialController.this.p);
                RadialController.this.p.setColor(-1);
                RadialController.this.p.setTextAlign(Paint.Align.CENTER);
                RadialController.this.p.setTextSize(40.0f);
                c.drawText("✕", 846.0f, 64.0f, RadialController.this.p);
                RadialController.this.drawSun(c, 80.0f, 180.0f, RadialController.drawBright$hot$2(hov, 0) ? 24.0f : 20.0f, 120);
                RadialController.this.drawSun(c, 820.0f, 180.0f, RadialController.drawBright$hot$2(hov, 1) ? 30.0f : 26.0f, 255);
                RectF t = new RectF(150.0f, 152.0f, 750.0f, 208.0f);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setColor(Color.argb(ExternalAppSession.DPI, 39, 51, 61));
                c.drawRoundRect(t, 28.0f, 28.0f, RadialController.this.p);
                float kx = (b * 600.0f) + 150.0f;
                if (kx - 150.0f > 2.0f) {
                    RadialController.this.p.setColor(RadialController.this.PURPLE);
                    c.drawRoundRect(new RectF(150.0f, 152.0f, kx, 208.0f), 28.0f, 28.0f, RadialController.this.p);
                }
                RadialController.this.p.setColor(-1);
                c.drawCircle(kx, 180.0f, RadialController.drawBright$hot$2(hov, 2) ? 44.0f : 38.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.STROKE);
                RadialController.this.p.setStrokeWidth(4.0f);
                RadialController.this.p.setColor(Color.argb(180, 0, 119, 247));
                c.drawCircle(kx, 180.0f, RadialController.drawBright$hot$2(hov, 2) ? 44.0f : 38.0f, RadialController.this.p);
                RadialController.this.p.setStyle(Paint.Style.FILL);
                RadialController.this.p.setTypeface(Typeface.DEFAULT);
                RadialController.this.p.setTextAlign(Paint.Align.CENTER);
                RadialController.this.p.setTextSize(24.0f);
                RadialController.this.p.setColor(Color.argb(190, 137, 201, 255));
                c.drawText("aponte e clique na barra, ou segure e arraste", 450.0f, 266.0f, RadialController.this.p);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean drawBright$hot$2(int[] hov, int i) {
        return hov[0] == i || hov[1] == i;
    }
}
