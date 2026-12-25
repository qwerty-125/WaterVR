package com.stormvr.app.vrroom;

import com.stormvr.app.util.KtDefaults;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.limelight.binding.crypto.AndroidCryptoProvider;
import com.limelight.nvstream.NvConnection;
import com.limelight.nvstream.http.ComputerDetails;
import com.limelight.nvstream.http.NvApp;
import com.limelight.nvstream.http.NvHTTP;
import com.limelight.nvstream.http.PairingManager;
import com.stormvr.app.moonlight.MoonMouse;
import com.stormvr.app.moonlight.MoonlightSession;
import com.stormvr.app.moonlight.MoonlightStore;
import com.stormvr.app.moonlight.PcDiscovery;
import java.io.InputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TvApps.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000ã\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001)\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010M\u001a\u00020.2\u0006\u0010N\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020:H\u0002J\u0006\u0010P\u001a\u00020.J\u0010\u0010Q\u001a\u00020.2\u0006\u0010N\u001a\u00020\u000bH\u0002J\b\u0010R\u001a\u00020.H\u0002J\b\u0010S\u001a\u00020.H\u0002J\b\u0010T\u001a\u00020\u0017H\u0002J\u0006\u0010U\u001a\u00020.J\u0018\u0010V\u001a\u00020.2\u0006\u0010W\u001a\u00020'2\u0006\u0010X\u001a\u00020'H\u0002J\u0018\u0010Y\u001a\u00020\u00112\u0006\u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\\H\u0002J&\u0010]\u001a\u00020.2\u0006\u0010^\u001a\u00020'2\u0006\u0010_\u001a\u00020\u00112\u0006\u0010`\u001a\u00020\u00172\u0006\u0010a\u001a\u00020\u0017J\u0006\u0010b\u001a\u00020\u0011J\"\u0010c\u001a\u00020\u001d2\u0006\u0010d\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u00172\b\b\u0002\u0010f\u001a\u00020'H\u0002J\u0010\u0010g\u001a\u00020'2\u0006\u0010^\u001a\u00020'H\u0002J\u0018\u0010h\u001a\u00020.2\u0006\u0010i\u001a\u00020'2\u0006\u0010j\u001a\u00020\u000bH\u0016J(\u0010k\u001a\u00020.2\u0006\u0010l\u001a\u00020'2\u0006\u0010m\u001a\u00020'2\u0006\u0010n\u001a\u00020'2\u0006\u0010o\u001a\u00020'H\u0014J\b\u0010p\u001a\u00020.H\u0016J\u0010\u0010q\u001a\u00020.2\u0006\u0010r\u001a\u00020\u000bH\u0016J\u0006\u0010s\u001a\u00020.J\u0010\u0010t\u001a\u0002072\u0006\u0010N\u001a\u00020\u000bH\u0002J&\u0010u\u001a\u00020\u001d2\u0006\u0010r\u001a\u00020\u000b2\u0006\u0010v\u001a\u00020'2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020.0\nH\u0002J,\u0010x\u001a\u00020.2\u0006\u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\\2\b\b\u0002\u0010y\u001a\u00020\u00112\b\b\u0002\u0010z\u001a\u00020'H\u0002J(\u0010{\u001a\u00020.2\u0006\u0010|\u001a\u00020}2\u0006\u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\\2\u0006\u0010~\u001a\u00020'H\u0002J(\u0010\u007f\u001a\u00020.2\u0006\u0010|\u001a\u00020}2\u0006\u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\\2\u0006\u0010~\u001a\u00020'H\u0002J)\u0010\u0080\u0001\u001a\u00020.2\u0006\u0010|\u001a\u00020}2\u0006\u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\\2\u0006\u0010~\u001a\u00020'H\u0002J\u0011\u0010\u0081\u0001\u001a\u00020.2\u0006\u0010d\u001a\u00020\u000bH\u0002J&\u0010\u0082\u0001\u001a\u00020.2\u001b\u0010\u0083\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0004\u0012\u00020.0\u0084\u0001¢\u0006\u0003\b\u0086\u0001H\u0002J\u0019\u0010\u0087\u0001\u001a\u00020.2\u0006\u0010`\u001a\u00020\u00172\u0006\u0010a\u001a\u00020\u0017H\u0002JF\u0010\u0088\u0001\u001a\u00020.2\u0007\u0010\u0089\u0001\u001a\u00020'2\u0007\u0010\u008a\u0001\u001a\u00020\u00172\u0007\u0010\u008b\u0001\u001a\u00020\u00172\u0007\u0010\u008c\u0001\u001a\u00020\u00172\u0007\u0010\u008d\u0001\u001a\u00020\u00172\u0007\u0010\u008e\u0001\u001a\u00020\u00172\u0007\u0010\u008f\u0001\u001a\u00020\u0017J\u000f\u0010\u0090\u0001\u001a\u00020.2\u0006\u0010d\u001a\u00020\u000bJ;\u0010\u0091\u0001\u001a\u00020.2\u0006\u0010|\u001a\u00020}2\u0006\u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\\2\u0006\u0010~\u001a\u00020'2\u0006\u0010^\u001a\u00020'2\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0002J\u001b\u0010\u0094\u0001\u001a\u00020.2\u0007\u0010\u0095\u0001\u001a\u00020'2\t\b\u0002\u0010\u0096\u0001\u001a\u00020\u0011J\t\u0010\u0097\u0001\u001a\u00020.H\u0002J\t\u0010\u0098\u0001\u001a\u00020.H\u0002J+\u0010\u0099\u0001\u001a\u00020.2\u0006\u0010N\u001a\u00020\u000b2\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\u000e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020:0\u009d\u0001H\u0002J\u0011\u0010\u009e\u0001\u001a\u00020.2\u0006\u0010N\u001a\u00020\u000bH\u0002J\u0012\u0010\u009f\u0001\u001a\u00020\u00172\u0007\u0010 \u0001\u001a\u00020\u0017H\u0002J\t\u0010¡\u0001\u001a\u00020.H\u0002J\u0012\u0010¢\u0001\u001a\u00020.2\u0007\u0010£\u0001\u001a\u00020\u0017H\u0002J\t\u0010¤\u0001\u001a\u00020.H\u0002J.\u0010¥\u0001\u001a\u00020.2\b\u0010¦\u0001\u001a\u00030§\u00012\u0007\u0010¨\u0001\u001a\u00020'2\u0007\u0010©\u0001\u001a\u00020'2\u0007\u0010ª\u0001\u001a\u00020'H\u0016J\u0013\u0010«\u0001\u001a\u00020.2\b\u0010¦\u0001\u001a\u00030§\u0001H\u0016J\u0013\u0010¬\u0001\u001a\u00020.2\b\u0010¦\u0001\u001a\u00030§\u0001H\u0016J\u0019\u0010\u00ad\u0001\u001a\u00020\u00112\u0006\u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\\H\u0002J\u0013\u0010®\u0001\u001a\u00020.2\b\u0010¯\u0001\u001a\u00030°\u0001H\u0002J\t\u0010±\u0001\u001a\u00020.H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R\u000e\u0010!\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0004\n\u0002\u0010*R\u000e\u0010+\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u000fR\"\u00101\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\r\"\u0004\b3\u0010\u000fR\u000e\u00104\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020:\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010B\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0013\"\u0004\bD\u0010\u0015R\u000e\u0010E\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006²\u0001"}, d2 = {"Lcom/stormvr/app/vrroom/MoonlightPane;", "Landroid/widget/FrameLayout;", "Landroid/view/SurfaceHolder$Callback;", "Lcom/stormvr/app/moonlight/MoonlightSession$Events;", "ctx", "Landroid/content/Context;", "act", "Landroid/app/Activity;", "(Landroid/content/Context;Landroid/app/Activity;)V", "autoHost", "Lkotlin/Function0;", "", "getAutoHost", "()Lkotlin/jvm/functions/Function0;", "setAutoHost", "(Lkotlin/jvm/functions/Function0;)V", "blockInput", "", "getBlockInput", "()Z", "setBlockInput", "(Z)V", "curx", "", "cury", "discovery", "Lcom/stormvr/app/moonlight/PcDiscovery;", "down", "endBtn", "Landroid/widget/TextView;", "forceAskApp", "getForceAskApp", "setForceAskApp", "haveCur", "mm", "Lcom/stormvr/app/moonlight/MoonMouse;", "mouseHandler", "Landroid/os/Handler;", "mouseOwner", "", "mouseTick", "com/stormvr/app/vrroom/MoonlightPane$mouseTick$1", "Lcom/stormvr/app/vrroom/MoonlightPane$mouseTick$1;", "mouseTicking", "msg", "onExit", "", "getOnExit", "setOnExit", "onStreamStarted", "getOnStreamStarted", "setOnStreamStarted", "pairing", "pcBtn", "pcScreen", "Landroid/view/View;", "pending", "Lkotlin/Pair;", "Lcom/limelight/nvstream/http/NvApp;", "picker", "sentX", "sentY", "session", "Lcom/stormvr/app/moonlight/MoonlightSession;", "store", "Lcom/stormvr/app/moonlight/MoonlightStore;", "streaming", "getStreaming", "setStreaming", "surfaceReady", "sv", "Landroid/view/SurfaceView;", "tgx", "tgy", "touchActive", "", "touchUnsupported", "begin", "ip", "app", "close", "connect", "dismissPc", "dismissPicker", "dmUnit", "endSession", "fitSurface", "cw", "ch", "generic", "v", "ev", "Landroid/view/MotionEvent;", "gripRight", "k", "pressed", "x", "y", "isLive", "label", "t", "size", "color", "modeOf", "onEnded", "errorCode", "message", "onSizeChanged", "w", "h", "ow", "oh", "onStarted", "onStatus", "text", "open", "pcCard", "pill", "kind", "onClick", "pos", "snap", "idx", "ptrDown", "c", "Lcom/limelight/nvstream/NvConnection;", "i", "ptrMove", "ptrUp", "say", "screen", "content", "Lkotlin/Function1;", "Landroid/widget/LinearLayout;", "Lkotlin/ExtensionFunctionType;", "sendCursor", "sendPad", "buttons", "lt", "rt", "lx", "ly", "rx", "ry", "sendText", "sendTouch", "type", "", "sendVk", "vk", "shift", "showAddIp", "showPcList", "showPicker", "http", "Lcom/limelight/nvstream/http/NvHTTP;", "apps", "", "showPin", "spOf", "px", "startMouseTick", "stepMouse", "dt", "stopMouseTick", "surfaceChanged", "holder", "Landroid/view/SurfaceHolder;", "format", "width", "height", "surfaceCreated", "surfaceDestroyed", "touch", "ui", "r", "Ljava/lang/Runnable;", "updatePcBtn", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MoonlightPane extends FrameLayout implements SurfaceHolder.Callback, MoonlightSession.Events {
    private final Activity act;
    private Function0<String> autoHost;
    private volatile boolean blockInput;
    private float curx;
    private float cury;
    private PcDiscovery discovery;
    private boolean down;
    private final TextView endBtn;
    private volatile boolean forceAskApp;
    private boolean haveCur;
    private final MoonMouse mm;
    private final Handler mouseHandler;
    private int mouseOwner;
    private final Runnable mouseTick;
    private boolean mouseTicking;
    private final TextView msg;
    private Function0<Unit> onExit;
    private Function0<Unit> onStreamStarted;
    private int pairing;
    private final TextView pcBtn;
    private View pcScreen;
    private Pair<String, ? extends NvApp> pending;
    private View picker;
    private int sentX;
    private int sentY;
    private MoonlightSession session;
    private final MoonlightStore store;
    private volatile boolean streaming;
    private boolean surfaceReady;
    private final SurfaceView sv;
    private float tgx;
    private float tgy;
    private final boolean[] touchActive;
    private boolean touchUnsupported;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v28, types: [com.stormvr.app.vrroom.MoonlightPane$mouseTick$1] */
    public MoonlightPane(Context ctx, Activity act) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.store = new MoonlightStore(this.act);
        this.sv = new SurfaceView(ctx);
        this.msg = new TextView(ctx);
        this.mm = new MoonMouse(this.store, new Function0<NvConnection>() { // from class: com.stormvr.app.vrroom.MoonlightPane$mm$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final NvConnection invoke() {
                MoonlightSession moonlightSession = MoonlightPane.this.session;
                if (moonlightSession != null) {
                    return moonlightSession.connection();
                }
                return null;
            }
        }, new Function1<String, Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane$mm$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MoonlightPane.this.say(it);
            }
        });
        this.endBtn = new TextView(ctx);
        this.pcBtn = new TextView(ctx);
        setBackgroundColor(-16777216);
        addView(this.sv, new FrameLayout.LayoutParams(-1, -1));
        this.sv.getHolder().addCallback(this);
        this.msg.setTextColor(-1);
        this.msg.setGravity(17);
        this.msg.setTextSize((Math.min(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels) * 0.04f) / getResources().getDisplayMetrics().scaledDensity);
        addView(this.msg, new FrameLayout.LayoutParams(-1, -2, 17));
        this.sv.setOnTouchListener(new View.OnTouchListener() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MoonlightPane._init_$lambda$0(MoonlightPane.this, view, motionEvent);
            }
        });
        this.sv.setOnGenericMotionListener(new View.OnGenericMotionListener() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda3
            @Override // android.view.View.OnGenericMotionListener
            public final boolean onGenericMotion(View view, MotionEvent motionEvent) {
                return MoonlightPane._init_$lambda$1(MoonlightPane.this, view, motionEvent);
            }
        });
        TextView $this$_init__u24lambda_u244 = this.endBtn;
        $this$_init__u24lambda_u244.setText("■  Encerrar sessão");
        $this$_init__u24lambda_u244.setTextColor(-1);
        $this$_init__u24lambda_u244.setTextSize(15.0f);
        $this$_init__u24lambda_u244.setGravity(17);
        $this$_init__u24lambda_u244.setPadding(26, 12, 26, 12);
        $this$_init__u24lambda_u244.setClickable(true);
        $this$_init__u24lambda_u244.setVisibility(8);
        GradientDrawable $this$lambda_u244_u24lambda_u242 = new GradientDrawable();
        $this$lambda_u244_u24lambda_u242.setColor(Color.argb(200, 28, 87, 155));
        $this$lambda_u244_u24lambda_u242.setCornerRadius(40.0f);
        $this$_init__u24lambda_u244.setBackground($this$lambda_u244_u24lambda_u242);
        $this$_init__u24lambda_u244.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoonlightPane.lambda$4$lambda$3(MoonlightPane.this, view);
            }
        });
        TextView textView = this.endBtn;
        FrameLayout.LayoutParams $this$_init__u24lambda_u245 = new FrameLayout.LayoutParams(-2, -2, 8388661);
        $this$_init__u24lambda_u245.setMargins(0, 24, 24, 0);
        Unit unit = Unit.INSTANCE;
        addView(textView, $this$_init__u24lambda_u245);
        TextView $this$_init__u24lambda_u248 = this.pcBtn;
        $this$_init__u24lambda_u248.setText("🖥  PCs");
        $this$_init__u24lambda_u248.setTextColor(-1);
        $this$_init__u24lambda_u248.setTextSize(15.0f);
        $this$_init__u24lambda_u248.setGravity(17);
        $this$_init__u24lambda_u248.setPadding(26, 12, 26, 12);
        $this$_init__u24lambda_u248.setClickable(true);
        $this$_init__u24lambda_u248.setVisibility(8);
        GradientDrawable $this$lambda_u248_u24lambda_u246 = new GradientDrawable();
        $this$lambda_u248_u24lambda_u246.setColor(Color.argb(200, 16, 32, 48));
        $this$lambda_u248_u24lambda_u246.setCornerRadius(40.0f);
        $this$lambda_u248_u24lambda_u246.setStroke(2, Color.argb(140, 0, 119, 247));
        $this$_init__u24lambda_u248.setBackground($this$lambda_u248_u24lambda_u246);
        $this$_init__u24lambda_u248.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoonlightPane.lambda$8$lambda$7(MoonlightPane.this, view);
            }
        });
        TextView textView2 = this.pcBtn;
        FrameLayout.LayoutParams $this$_init__u24lambda_u249 = new FrameLayout.LayoutParams(-2, -2, 8388659);
        $this$_init__u24lambda_u249.setMargins(24, 24, 0, 0);
        Unit unit2 = Unit.INSTANCE;
        addView(textView2, $this$_init__u24lambda_u249);
        this.sentX = -1;
        this.sentY = -1;
        this.mouseHandler = new Handler(Looper.getMainLooper());
        this.mouseTick = new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$mouseTick$1
            @Override // java.lang.Runnable
            public void run() {
                MoonlightPane.this.stepMouse(0.008f);
                MoonlightPane.this.mouseHandler.postDelayed(this, 8L);
            }
        };
        this.touchActive = new boolean[2];
        this.mouseOwner = -1;
    }

    public final Function0<Unit> getOnExit() {
        return this.onExit;
    }

    public final void setOnExit(Function0<Unit> function0) {
        this.onExit = function0;
    }

    public final boolean getBlockInput() {
        return this.blockInput;
    }

    public final void setBlockInput(boolean z) {
        this.blockInput = z;
    }

    public final boolean getStreaming() {
        return this.streaming;
    }

    public final void setStreaming(boolean z) {
        this.streaming = z;
    }

    public final Function0<Unit> getOnStreamStarted() {
        return this.onStreamStarted;
    }

    public final void setOnStreamStarted(Function0<Unit> function0) {
        this.onStreamStarted = function0;
    }

    public final boolean getForceAskApp() {
        return this.forceAskApp;
    }

    public final void setForceAskApp(boolean z) {
        this.forceAskApp = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(MoonlightPane this$0, View v, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(v);
        Intrinsics.checkNotNull(ev);
        return this$0.touch(v, ev);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(MoonlightPane this$0, View v, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(v);
        Intrinsics.checkNotNull(ev);
        return this$0.generic(v, ev);
    }

    static final void lambda$4$lambda$3(MoonlightPane this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.endSession();
    }

    static final void lambda$8$lambda$7(MoonlightPane this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showPcList();
    }

    private final float dmUnit() {
        DisplayMetrics dm = getResources().getDisplayMetrics();
        return Math.min(dm.widthPixels, dm.heightPixels);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float spOf(float px) {
        return px / getResources().getDisplayMetrics().scaledDensity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePcBtn() {
        boolean show = !this.streaming && this.pcScreen == null;
        this.pcBtn.setVisibility(show ? 0 : 8);
        if (show) {
            this.pcBtn.bringToFront();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissPc() {
        View it = this.pcScreen;
        if (it != null) {
            removeView(it);
        }
        this.pcScreen = null;
        PcDiscovery pcDiscovery = this.discovery;
        if (pcDiscovery != null) {
            pcDiscovery.stop();
        }
        this.discovery = null;
        this.pairing++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView pill(String text, int kind, final Function0<Unit> onClick) {
        int i;
        int i2;
        int i3;
        int iRgb;
        float u = dmUnit();
        TextView $this$pill_u24lambda_u2414 = new TextView(getContext());
        $this$pill_u24lambda_u2414.setText(text);
        $this$pill_u24lambda_u2414.setTextColor(-1);
        $this$pill_u24lambda_u2414.setGravity(17);
        $this$pill_u24lambda_u2414.setTextSize(spOf(0.034f * u));
        $this$pill_u24lambda_u2414.setClickable(true);
        $this$pill_u24lambda_u2414.setPadding((int) (u * 0.04f), (int) (u * 0.022f), (int) (0.04f * u), (int) (0.022f * u));
        GradientDrawable $this$pill_u24lambda_u2414_u24lambda_u2411 = new GradientDrawable();
        switch (kind) {
            case 1:
                i = 99;
                i2 = 168;
                i3 = 35;
                iRgb = Color.rgb(i3, i, i2);
                break;
            case 2:
                iRgb = Color.rgb(150, 40, 70);
                break;
            default:
                i = 42;
                i2 = 62;
                i3 = 22;
                iRgb = Color.rgb(i3, i, i2);
                break;
        }
        $this$pill_u24lambda_u2414_u24lambda_u2411.setColor(iRgb);
        $this$pill_u24lambda_u2414_u24lambda_u2411.setCornerRadius(0.05f * u);
        $this$pill_u24lambda_u2414_u24lambda_u2411.setStroke(2, Color.argb(120, 95, 174, 255));
        $this$pill_u24lambda_u2414.setBackground($this$pill_u24lambda_u2414_u24lambda_u2411);
        LinearLayout.LayoutParams $this$pill_u24lambda_u2414_u24lambda_u2412 = new LinearLayout.LayoutParams(-2, -2);
        $this$pill_u24lambda_u2414_u24lambda_u2412.setMargins((int) (u * 0.008f), (int) (u * 0.008f), (int) (u * 0.008f), (int) (0.008f * u));
        $this$pill_u24lambda_u2414.setLayoutParams($this$pill_u24lambda_u2414_u24lambda_u2412);
        $this$pill_u24lambda_u2414.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoonlightPane.pill$lambda$14$lambda$13(onClick, view);
            }
        });
        return $this$pill_u24lambda_u2414;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pill$lambda$14$lambda$13(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    static /* synthetic */ TextView label$default(MoonlightPane moonlightPane, String str, float f, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        return moonlightPane.label(str, f, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView label(String t, float size, int color) {
        float u = dmUnit();
        TextView $this$label_u24lambda_u2415 = new TextView(getContext());
        $this$label_u24lambda_u2415.setText(t);
        $this$label_u24lambda_u2415.setTextColor(color);
        $this$label_u24lambda_u2415.setGravity(17);
        $this$label_u24lambda_u2415.setTextSize(spOf(u * size));
        return $this$label_u24lambda_u2415;
    }

    private final void screen(Function1<? super LinearLayout, Unit> content) {
        float u = dmUnit();
        dismissPc();
        dismissPicker();
        this.msg.setVisibility(8);
        LinearLayout $this$screen_u24lambda_u2416 = new LinearLayout(getContext());
        $this$screen_u24lambda_u2416.setOrientation(1);
        $this$screen_u24lambda_u2416.setGravity(17);
        $this$screen_u24lambda_u2416.setClickable(true);
        $this$screen_u24lambda_u2416.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.rgb(0, 0, 0), Color.rgb(8, 24, 40)}));
        $this$screen_u24lambda_u2416.setPadding((int) (u * 0.05f), (int) (u * 0.03f), (int) (0.05f * u), (int) (0.03f * u));
        content.invoke($this$screen_u24lambda_u2416);
        this.pcScreen = $this$screen_u24lambda_u2416;
        addView($this$screen_u24lambda_u2416, new FrameLayout.LayoutParams(-1, -1));
        updatePcBtn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPcList() {
        final float u = dmUnit();
        screen(new Function1<LinearLayout, Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showPcList.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinearLayout linearLayout) {
                invoke2(linearLayout);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LinearLayout screen) {
                Intrinsics.checkNotNullParameter(screen, "$this$screen");
                screen.addView(MoonlightPane.label$default(MoonlightPane.this, "Escolha o PC", 0.065f, 0, 4, null));
                List<String> listHosts = MoonlightPane.this.store.hosts();
                TextView $this$invoke_u24lambda_u240 = MoonlightPane.this.label(listHosts.isEmpty() ? "Nenhum PC salvo ainda. Adicione o PC que roda o Sunshine / Apollo." : "Toque em “Conectar” no PC que quer usar", 0.028f, Color.rgb(132, 161, 188));
                $this$invoke_u24lambda_u240.setPadding(0, 0, 0, (int) (u * 0.025f));
                screen.addView($this$invoke_u24lambda_u240);
                Intrinsics.checkNotNull(listHosts);
                if (!listHosts.isEmpty()) {
                    LinearLayout row = new LinearLayout(screen.getContext());
                    row.setOrientation(0);
                    row.setGravity(16);
                    for (String ip : listHosts) {
                        MoonlightPane moonlightPane = MoonlightPane.this;
                        Intrinsics.checkNotNull(ip);
                        View viewPcCard = moonlightPane.pcCard(ip);
                        LinearLayout.LayoutParams $this$invoke_u24lambda_u242 = new LinearLayout.LayoutParams(-2, -2);
                        $this$invoke_u24lambda_u242.setMargins(12, 0, 12, 0);
                        Unit unit = Unit.INSTANCE;
                        row.addView(viewPcCard, $this$invoke_u24lambda_u242);
                    }
                    HorizontalScrollView $this$invoke_u24lambda_u243 = new HorizontalScrollView(screen.getContext());
                    $this$invoke_u24lambda_u243.setHorizontalScrollBarEnabled(false);
                    $this$invoke_u24lambda_u243.addView(row);
                    screen.addView($this$invoke_u24lambda_u243);
                }
                TextView $this$invoke_u24lambda_u244 = MoonlightPane.this.label("Encontrados na rede:", 0.026f, Color.rgb(132, 161, 188));
                float f = u;
                $this$invoke_u24lambda_u244.setVisibility(8);
                $this$invoke_u24lambda_u244.setPadding(0, (int) (f * 0.02f), 0, 0);
                LinearLayout $this$invoke_u24lambda_u245 = new LinearLayout(screen.getContext());
                $this$invoke_u24lambda_u245.setOrientation(0);
                $this$invoke_u24lambda_u245.setGravity(17);
                screen.addView($this$invoke_u24lambda_u244);
                screen.addView($this$invoke_u24lambda_u245);
                HashSet seen = new HashSet();
                MoonlightPane moonlightPane2 = MoonlightPane.this;
                Context context = screen.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                PcDiscovery it = new PcDiscovery(context, new AnonymousClass4(MoonlightPane.this, seen, $this$invoke_u24lambda_u244, $this$invoke_u24lambda_u245));
                it.start();
                moonlightPane2.discovery = it;
                LinearLayout bar = new LinearLayout(screen.getContext());
                float f2 = u;
                bar.setOrientation(0);
                bar.setGravity(17);
                bar.setPadding(0, (int) (f2 * 0.02f), 0, 0);
                MoonlightPane moonlightPane3 = MoonlightPane.this;
                final MoonlightPane moonlightPane4 = MoonlightPane.this;
                bar.addView(moonlightPane3.pill("＋  Adicionar PC (digitar o IP)", 1, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showPcList.1.6
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        moonlightPane4.showAddIp();
                    }
                }));
                MoonlightPane moonlightPane5 = MoonlightPane.this;
                final MoonlightPane moonlightPane6 = MoonlightPane.this;
                bar.addView(moonlightPane5.pill("‹  Home", 0, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showPcList.1.7
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        moonlightPane6.dismissPc();
                        moonlightPane6.updatePcBtn();
                        Function0<Unit> onExit = moonlightPane6.getOnExit();
                        if (onExit != null) {
                            onExit.invoke();
                        }
                    }
                }));
                screen.addView(bar);
            }

            /* JADX INFO: renamed from: com.stormvr.app.vrroom.MoonlightPane$showPcList$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: TvApps.kt */
            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "ip", "", "name", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
            final class AnonymousClass4 implements Function2<String, String, Unit> {
                final /* synthetic */ LinearLayout $foundRow;
                final /* synthetic */ TextView $foundTitle;
                final /* synthetic */ HashSet<String> $seen;
                final /* synthetic */ MoonlightPane this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(MoonlightPane moonlightPane, HashSet<String> hashSet, TextView textView, LinearLayout linearLayout) {
                    this.this$0 = moonlightPane;
                    this.$seen = hashSet;
                    this.$foundTitle = textView;
                    this.$foundRow = linearLayout;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(final String ip, final String name) {
                    Intrinsics.checkNotNullParameter(ip, "ip");
                    Intrinsics.checkNotNullParameter(name, "name");
                    MoonlightPane moonlightPane = this.this$0;
                    final MoonlightPane moonlightPane2 = this.this$0;
                    final HashSet<String> hashSet = this.$seen;
                    final TextView textView = this.$foundTitle;
                    final LinearLayout linearLayout = this.$foundRow;
                    moonlightPane.ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$showPcList$1$4$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass4.invoke$lambda$0(moonlightPane2, ip, hashSet, textView, linearLayout, name);
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$0(final MoonlightPane this$0, final String ip, HashSet seen, TextView foundTitle, LinearLayout foundRow, String name) {
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(ip, "$ip");
                    Intrinsics.checkNotNullParameter(seen, "$seen");
                    Intrinsics.checkNotNullParameter(foundTitle, "$foundTitle");
                    Intrinsics.checkNotNullParameter(foundRow, "$foundRow");
                    Intrinsics.checkNotNullParameter(name, "$name");
                    if (this$0.pcScreen != null && !this$0.store.hosts().contains(ip) && seen.add(ip)) {
                        foundTitle.setVisibility(0);
                        foundRow.addView(this$0.pill("＋  " + name + "  (" + ip + ")", 0, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane$showPcList$1$4$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                this$0.store.addHost(ip);
                                this$0.showPcList();
                            }
                        }));
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                    invoke2(str, str2);
                    return Unit.INSTANCE;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View pcCard(final String ip) {
        float u = dmUnit();
        final boolean isPaired = this.store.paired(ip);
        boolean last = Intrinsics.areEqual(ip, this.store.lastHost());
        LinearLayout $this$pcCard_u24lambda_u2420 = new LinearLayout(getContext());
        $this$pcCard_u24lambda_u2420.setOrientation(1);
        $this$pcCard_u24lambda_u2420.setGravity(1);
        GradientDrawable $this$pcCard_u24lambda_u2420_u24lambda_u2417 = new GradientDrawable();
        $this$pcCard_u24lambda_u2420_u24lambda_u2417.setColor(Color.argb(220, 13, 26, 38));
        $this$pcCard_u24lambda_u2420_u24lambda_u2417.setCornerRadius(u * 0.04f);
        $this$pcCard_u24lambda_u2420_u24lambda_u2417.setStroke(last ? 4 : 2, Color.argb(last ? 230 : 110, 0, 119, 247));
        $this$pcCard_u24lambda_u2420.setBackground($this$pcCard_u24lambda_u2420_u24lambda_u2417);
        $this$pcCard_u24lambda_u2420.setPadding((int) (u * 0.04f), (int) (u * 0.03f), (int) (0.04f * u), (int) (0.03f * u));
        $this$pcCard_u24lambda_u2420.addView(label$default(this, "🖥", 0.11f, 0, 4, null));
        $this$pcCard_u24lambda_u2420.addView(label$default(this, ip, 0.045f, 0, 4, null));
        TextView $this$pcCard_u24lambda_u2420_u24lambda_u2418 = label(isPaired ? "● Pareado" : "● Precisa parear (PIN)", 0.026f, isPaired ? Color.rgb(120, 230, 140) : Color.rgb(255, 190, 90));
        $this$pcCard_u24lambda_u2420_u24lambda_u2418.setPadding(0, 0, 0, (int) (0.012f * u));
        $this$pcCard_u24lambda_u2420.addView($this$pcCard_u24lambda_u2420_u24lambda_u2418);
        $this$pcCard_u24lambda_u2420.addView(pill(isPaired ? "Conectar" : "Parear (PIN)", 1, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane$pcCard$1$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (isPaired) {
                    MoonlightPane.this.connect(ip);
                } else {
                    MoonlightPane.this.showPin(ip);
                }
            }
        }));
        final Ref.BooleanRef armed = new Ref.BooleanRef();
        final TextView rm = pill("Remover PC", 2, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane$pcCard$1$rm$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        });
        rm.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoonlightPane.pcCard$lambda$20$lambda$19(armed, rm, MoonlightPane.this, ip, view);
            }
        });
        $this$pcCard_u24lambda_u2420.addView(rm);
        return $this$pcCard_u24lambda_u2420;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pcCard$lambda$20$lambda$19(Ref.BooleanRef armed, TextView rm, MoonlightPane this$0, String ip, View it) {
        Intrinsics.checkNotNullParameter(armed, "$armed");
        Intrinsics.checkNotNullParameter(rm, "$rm");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        if (armed.element) {
            this$0.store.removeHost(ip);
            this$0.showPcList();
        } else {
            armed.element = true;
            rm.setText("Tocar de novo para remover");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAddIp() {
        final float u = dmUnit();
        final StringBuilder sb = new StringBuilder();
        screen(new Function1<LinearLayout, Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showAddIp.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinearLayout linearLayout) {
                invoke2(linearLayout);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LinearLayout screen) {
                Intrinsics.checkNotNullParameter(screen, "$this$screen");
                screen.addView(MoonlightPane.label$default(MoonlightPane.this, "Adicionar PC", 0.06f, 0, 4, null));
                TextView $this$invoke_u24lambda_u240 = MoonlightPane.this.label("Digite o IP do PC (no Windows: ipconfig › Endereço IPv4)", 0.026f, Color.rgb(132, 161, 188));
                $this$invoke_u24lambda_u240.setPadding(0, 0, 0, (int) (u * 0.015f));
                screen.addView($this$invoke_u24lambda_u240);
                final TextView disp = new TextView(screen.getContext());
                MoonlightPane moonlightPane = MoonlightPane.this;
                float f = u;
                disp.setGravity(17);
                disp.setTextSize(moonlightPane.spOf(0.075f * f));
                disp.setTextColor(-1);
                GradientDrawable $this$invoke_u24lambda_u242_u24lambda_u241 = new GradientDrawable();
                $this$invoke_u24lambda_u242_u24lambda_u241.setColor(Color.argb(230, 6, 13, 18));
                $this$invoke_u24lambda_u242_u24lambda_u241.setCornerRadius(0.03f * f);
                $this$invoke_u24lambda_u242_u24lambda_u241.setStroke(2, Color.argb(160, 0, 119, 247));
                disp.setBackground($this$invoke_u24lambda_u242_u24lambda_u241);
                int i = (int) (f * 0.012f);
                disp.setPadding(0, i, 0, i);
                invoke$refresh(sb, disp);
                screen.addView(disp, new LinearLayout.LayoutParams((int) (u * 1.0f), -2));
                for (List<String> r : CollectionsKt.listOf(new List[]{CollectionsKt.listOf(new String[]{"1", "2", "3"}), CollectionsKt.listOf(new String[]{"4", "5", "6"}), CollectionsKt.listOf(new String[]{"7", "8", "9"}), CollectionsKt.listOf(new String[]{".", "0", "⌫"})})) {
                    LinearLayout row = new LinearLayout(screen.getContext());
                    row.setOrientation(0);
                    row.setGravity(17);
                    for (final String k : r) {
                        MoonlightPane moonlightPane2 = MoonlightPane.this;
                        final StringBuilder sb2 = sb;
                        TextView $this$invoke_u24lambda_u244 = moonlightPane2.pill(k, 0, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showAddIp.1.2
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                if (Intrinsics.areEqual(k, "⌫")) {
                                    if (sb2.length() > 0) {
                                        sb2.deleteCharAt(sb2.length() - 1);
                                    }
                                } else if (sb2.length() < 15) {
                                    sb2.append(k);
                                }
                                invoke$refresh(sb2, disp);
                            }
                        });
                        $this$invoke_u24lambda_u244.setMinWidth((int) (u * 0.2f));
                        row.addView($this$invoke_u24lambda_u244);
                    }
                    screen.addView(row);
                }
                LinearLayout bar = new LinearLayout(screen.getContext());
                bar.setOrientation(0);
                bar.setGravity(17);
                MoonlightPane moonlightPane3 = MoonlightPane.this;
                final StringBuilder sb3 = sb;
                final MoonlightPane moonlightPane4 = MoonlightPane.this;
                bar.addView(moonlightPane3.pill("Adicionar", 1, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showAddIp.1.4
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        String string = sb3.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        String ip = StringsKt.trim(string, '.');
                        if (!(ip.length() == 0)) {
                            moonlightPane4.store.addHost(ip);
                            moonlightPane4.showPcList();
                        } else {
                            disp.setText("Digite o IP");
                        }
                    }
                }));
                MoonlightPane moonlightPane5 = MoonlightPane.this;
                final MoonlightPane moonlightPane6 = MoonlightPane.this;
                bar.addView(moonlightPane5.pill("Cancelar", 0, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showAddIp.1.5
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        moonlightPane6.showPcList();
                    }
                }));
                screen.addView(bar);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$refresh(StringBuilder sb2, TextView disp) {
                int iArgb;
                if (sb2.length() == 0) {
                    disp.setText("192.168.0.10");
                    iArgb = Color.argb(90, 255, 255, 255);
                } else {
                    disp.setText(sb2.toString());
                    iArgb = -1;
                }
                disp.setTextColor(iArgb);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPin(final String ip) {
        final float u = dmUnit();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        final String pin = String.format("%04d", Arrays.copyOf(new Object[]{Integer.valueOf(new SecureRandom().nextInt(10000))}, 1));
        Intrinsics.checkNotNullExpressionValue(pin, "format(...)");
        final TextView $this$showPin_u24lambda_u2421 = new TextView(getContext());
        $this$showPin_u24lambda_u2421.setGravity(17);
        $this$showPin_u24lambda_u2421.setTextColor(Color.rgb(162, 196, 228));
        $this$showPin_u24lambda_u2421.setTextSize(spOf(0.03f * u));
        $this$showPin_u24lambda_u2421.setText("Conectando ao PC...");
        screen(new Function1<LinearLayout, Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showPin.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinearLayout linearLayout) {
                invoke2(linearLayout);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LinearLayout screen) {
                Intrinsics.checkNotNullParameter(screen, "$this$screen");
                screen.addView(MoonlightPane.this.label("Parear com " + ip, 0.045f, Color.rgb(132, 161, 188)));
                screen.addView(MoonlightPane.label$default(MoonlightPane.this, "Digite este PIN no Sunshine do PC:", 0.034f, 0, 4, null));
                MoonlightPane moonlightPane = MoonlightPane.this;
                char[] charArray = pin.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                TextView $this$invoke_u24lambda_u241 = moonlightPane.label(KtDefaults.joinToString(charArray, (CharSequence) "   ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), 0.24f, Color.rgb(255, 214, 90));
                float f = u;
                $this$invoke_u24lambda_u241.setTypeface(Typeface.create("sans-serif-medium", 1));
                $this$invoke_u24lambda_u241.setShadowLayer(18.0f, 0.0f, 0.0f, Color.argb(200, 255, 170, 40));
                GradientDrawable $this$invoke_u24lambda_u241_u24lambda_u240 = new GradientDrawable();
                $this$invoke_u24lambda_u241_u24lambda_u240.setColor(Color.argb(200, 6, 13, 18));
                $this$invoke_u24lambda_u241_u24lambda_u240.setCornerRadius(0.04f * f);
                $this$invoke_u24lambda_u241_u24lambda_u240.setStroke(3, Color.argb(200, 255, 214, 90));
                $this$invoke_u24lambda_u241.setBackground($this$invoke_u24lambda_u241_u24lambda_u240);
                int i = (int) (0.05f * f);
                int i2 = (int) (f * 0.01f);
                $this$invoke_u24lambda_u241.setPadding(i, i2, i, i2);
                screen.addView($this$invoke_u24lambda_u241);
                TextView $this$invoke_u24lambda_u242 = MoonlightPane.this.label("No navegador do PC: https://" + ip + ":47990  ›  aba “PIN”  ›  digite o PIN  ›  Enviar", 0.026f, Color.rgb(132, 161, 188));
                float f2 = u;
                $this$invoke_u24lambda_u242.setPadding(0, (int) (0.02f * f2), 0, (int) (f2 * 0.01f));
                screen.addView($this$invoke_u24lambda_u242);
                screen.addView($this$showPin_u24lambda_u2421);
                MoonlightPane moonlightPane2 = MoonlightPane.this;
                final MoonlightPane moonlightPane3 = MoonlightPane.this;
                screen.addView(moonlightPane2.pill("Cancelar", 0, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.MoonlightPane.showPin.1.3
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        moonlightPane3.showPcList();
                    }
                }));
            }
        });
        this.pairing++;
        final int token = this.pairing;
        new Thread(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.showPin$lambda$26(ip, MoonlightPane.this, pin, token, $this$showPin_u24lambda_u2421);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPin$lambda$26(final String ip, final MoonlightPane this$0, String pin, final int $token, final TextView status) {
        String str;
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(pin, "$pin");
        Intrinsics.checkNotNullParameter(status, "$status");
        try {
            NvHTTP http = new NvHTTP(new ComputerDetails.AddressTuple(ip, NvHTTP.DEFAULT_HTTP_PORT), 0, this$0.store.uniqueId(), null, new AndroidCryptoProvider(this$0.act));
            String info = http.getServerInfo(true);
            Regex regex = new Regex("<hostname>(.*?)</hostname>");
            Intrinsics.checkNotNull(info);
            MatchResult matchResultFind$default = KtDefaults.find(regex, info, 0, 2, null);
            if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
                str = ip;
            }
            final String host = str;
            try {
                this$0.ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        MoonlightPane.showPin$lambda$26$lambda$22($token, this$0, status, host);
                    }
                });
                final PairingManager pm = http.getPairingManager();
                final PairingManager.PairState res = pm.pair(info, pin, null);
                this$0.ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda15
                    @Override // java.lang.Runnable
                    public final void run() {
                        MoonlightPane.showPin$lambda$26$lambda$24($token, this$0, res, pm, ip, status, host);
                    }
                });
            } catch (final Exception e2) {
                this$0.ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        MoonlightPane.showPin$lambda$26$lambda$25($token, this$0, status, ip, e2);
                    }
                });
            }
        } catch (Exception e) {
            this$0.ui(() -> showPin$lambda$26$lambda$25($token, this$0, status, ip, e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPin$lambda$26$lambda$22(int $token, MoonlightPane this$0, TextView status, String host) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(status, "$status");
        Intrinsics.checkNotNullParameter(host, "$host");
        if ($token == this$0.pairing) {
            status.setText("Conectado a “" + host + "”. Digite o PIN no Sunshine para concluir...");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPin$lambda$26$lambda$24(final int $token, final MoonlightPane this$0, PairingManager.PairState $res, PairingManager $pm, final String ip, TextView status, String host) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(status, "$status");
        Intrinsics.checkNotNullParameter(host, "$host");
        if ($token == this$0.pairing) {
            if ($res == PairingManager.PairState.PAIRED && $pm.getPairedCert() != null) {
                this$0.store.saveCert(ip, $pm.getPairedCert());
                this$0.store.setLastHost(ip);
                status.setText("✅ Pareado com “" + host + "”!");
                this$0.postDelayed(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        MoonlightPane.showPin$lambda$26$lambda$24$lambda$23($token, this$0, ip);
                    }
                }, 900L);
                return;
            }
            status.setText("Pareamento falhou (" + $res + "). Confira o PIN no Sunshine e toque em Cancelar para tentar de novo.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPin$lambda$26$lambda$24$lambda$23(int $token, MoonlightPane this$0, String ip) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        if ($token == this$0.pairing) {
            this$0.connect(ip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPin$lambda$26$lambda$25(int $token, MoonlightPane this$0, TextView status, String ip, Exception e) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(status, "$status");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(e, "$e");
        if ($token == this$0.pairing) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            status.setText("Erro ao falar com " + ip + ": " + message);
        }
    }

    public final void endSession() {
        MoonlightSession s = this.session;
        if (s == null) {
            return;
        }
        this.session = null;
        stopMouseTick();
        this.down = false;
        this.streaming = false;
        this.blockInput = false;
        ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.endSession$lambda$27(MoonlightPane.this);
            }
        });
        say("Encerrando a sessão no PC...");
        s.endSession(this.store, new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.endSession$lambda$28(MoonlightPane.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endSession$lambda$27(MoonlightPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.endBtn.setVisibility(8);
        this$0.updatePcBtn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endSession$lambda$28(MoonlightPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.onExit;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        fitSurface(w, h);
    }

    private final void fitSurface(int cw, int ch) {
        if (cw <= 0 || ch <= 0) {
            return;
        }
        int w = cw;
        int h = ch;
        if (!this.store.fill()) {
            float ar = (float) this.store.width() / this.store.height();
            if ((float) cw / ch > ar) {
                w = (int) (ch * ar);
            } else {
                h = (int) (cw / ar);
            }
        }
        ViewGroup.LayoutParams layoutParams = this.sv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) layoutParams;
        if (lp.width != w || lp.height != h) {
            lp.width = w;
            lp.height = h;
            lp.gravity = 17;
            this.sv.setLayoutParams(lp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ui(Runnable r) {
        this.act.runOnUiThread(r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void say(final String t) {
        ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.say$lambda$29(MoonlightPane.this, t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void say$lambda$29(MoonlightPane this$0, String t) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(t, "$t");
        this$0.msg.setVisibility(0);
        this$0.msg.setText(t);
    }

    public final Function0<String> getAutoHost() {
        return this.autoHost;
    }

    public final void setAutoHost(Function0<String> function0) {
        this.autoHost = function0;
    }

    public final void open() {
        if (this.session != null) {
            return;
        }
        Function0<String> function0 = this.autoHost;
        String auto = function0 != null ? function0.invoke() : null;
        String str = auto;
        if (!(str == null || StringsKt.isBlank(str)) && this.store.paired(auto)) {
            connect(auto);
            return;
        }
        List<String> listHosts = this.store.hosts();
        Intrinsics.checkNotNull(listHosts);
        List<String> $this$filter$iv = listHosts;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (this.store.paired(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List paired = (List) destination$iv$iv;
        if (listHosts.size() != 1 || paired.size() != 1) {
            showPcList();
            return;
        }
        Object obj = paired.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        connect((String) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connect(final String ip) {
        this.store.setLastHost(ip);
        dismissPc();
        updatePcBtn();
        say("Conectando a " + ip + "...");
        new Thread(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.connect$lambda$35(ip, MoonlightPane.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connect$lambda$35(final String ip, final MoonlightPane this$0) {
        Object obj;
        Object element$iv;
        NvApp it;
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            final NvHTTP http = new NvHTTP(new ComputerDetails.AddressTuple(ip, NvHTTP.DEFAULT_HTTP_PORT), 0, this$0.store.uniqueId(), this$0.store.cert(ip), new AndroidCryptoProvider(this$0.act));
            final LinkedList<NvApp> appList = http.getAppList();
            if (appList.isEmpty()) {
                this$0.say("O PC não tem apps no Sunshine.");
                return;
            }
            if ((this$0.store.askApp() || this$0.forceAskApp) && appList.size() > 1) {
                this$0.ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        MoonlightPane.connect$lambda$35$lambda$31(this$0, ip, http, appList);
                    }
                });
                return;
            }
            Intrinsics.checkNotNull(appList);
            LinkedList<NvApp> $this$firstOrNull$iv = appList;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                obj = null;
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (NvApp) element$iv;
                }
            } while (!StringsKt.equals(it.getAppName(), this$0.store.tvApp(), true));
            NvApp nvApp = (NvApp) element$iv;
            if (nvApp == null) {
                LinkedList<NvApp> $this$firstOrNull$iv2 = appList;
                for (Object element$iv2 : $this$firstOrNull$iv2) {
                    NvApp it3 = (NvApp) element$iv2;
                    if (StringsKt.equals(it3.getAppName(), "Desktop", true)) {
                        obj = element$iv2;
                        break;
                    }
                }
                nvApp = (NvApp) obj;
                if (nvApp == null) {
                    nvApp = (NvApp) CollectionsKt.first((List) appList);
                }
            }
            final NvApp app = nvApp;
            this$0.ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightPane.connect$lambda$35$lambda$34(this$0, ip, app);
                }
            });
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            this$0.say("Erro ao conectar: " + message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connect$lambda$35$lambda$31(MoonlightPane this$0, String ip, NvHTTP http, LinkedList $apps) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNullParameter(http, "$http");
        Intrinsics.checkNotNull($apps);
        this$0.showPicker(ip, http, CollectionsKt.toList($apps));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connect$lambda$35$lambda$34(MoonlightPane this$0, String ip, NvApp $app) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        Intrinsics.checkNotNull($app);
        this$0.begin(ip, $app);
    }

    private final void dismissPicker() {
        View it = this.picker;
        if (it != null) {
            removeView(it);
        }
        this.picker = null;
    }

    private final void showPicker(final String ip, final NvHTTP http, final List<? extends NvApp> apps) {
        this.msg.setVisibility(8);
        dismissPicker();
        DisplayMetrics dm = getResources().getDisplayMetrics();
        float unit = Math.min(dm.widthPixels, dm.heightPixels);
        int cw = (int) (0.36f * unit);
        int ch = (cw * 4) / 3;
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(0);
        row.setGravity(16);
        int i = 24;
        row.setPadding(24, 24, 24, 24);
        final ArrayList images = new ArrayList();
        for (final NvApp app : apps) {
            ImageView $this$showPicker_u24lambda_u2438 = new ImageView(getContext());
            $this$showPicker_u24lambda_u2438.setScaleType(ImageView.ScaleType.CENTER_CROP);
            $this$showPicker_u24lambda_u2438.setBackgroundColor(Color.rgb(18, 35, 51));
            images.add($this$showPicker_u24lambda_u2438);
            LinearLayout $this$showPicker_u24lambda_u2442 = new LinearLayout(getContext());
            $this$showPicker_u24lambda_u2442.setOrientation(1);
            $this$showPicker_u24lambda_u2442.setGravity(1);
            GradientDrawable $this$showPicker_u24lambda_u2442_u24lambda_u2439 = new GradientDrawable();
            $this$showPicker_u24lambda_u2442_u24lambda_u2439.setColor(Color.rgb(9, 19, 28));
            $this$showPicker_u24lambda_u2442_u24lambda_u2439.setCornerRadius(0.03f * unit);
            $this$showPicker_u24lambda_u2442.setBackground($this$showPicker_u24lambda_u2442_u24lambda_u2439);
            $this$showPicker_u24lambda_u2442.setPadding(10, 10, 10, 14);
            $this$showPicker_u24lambda_u2442.addView($this$showPicker_u24lambda_u2438, new LinearLayout.LayoutParams(cw, ch));
            TextView $this$showPicker_u24lambda_u2442_u24lambda_u2440 = new TextView($this$showPicker_u24lambda_u2442.getContext());
            $this$showPicker_u24lambda_u2442_u24lambda_u2440.setText(app.getAppName());
            $this$showPicker_u24lambda_u2442_u24lambda_u2440.setTextColor(-1);
            $this$showPicker_u24lambda_u2442_u24lambda_u2440.setGravity(17);
            $this$showPicker_u24lambda_u2442_u24lambda_u2440.setTextSize((0.05f * unit) / dm.scaledDensity);
            $this$showPicker_u24lambda_u2442_u24lambda_u2440.setSingleLine(true);
            $this$showPicker_u24lambda_u2442.addView($this$showPicker_u24lambda_u2442_u24lambda_u2440, new LinearLayout.LayoutParams(cw, -2));
            $this$showPicker_u24lambda_u2442.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda22
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MoonlightPane.showPicker$lambda$42$lambda$41(MoonlightPane.this, app, ip, view);
                }
            });
            LinearLayout.LayoutParams $this$showPicker_u24lambda_u2443 = new LinearLayout.LayoutParams(-2, -2);
            int cw2 = cw;
            $this$showPicker_u24lambda_u2443.setMargins(14, 0, 14, 0);
            Unit unit2 = Unit.INSTANCE;
            row.addView($this$showPicker_u24lambda_u2442, $this$showPicker_u24lambda_u2443);
            cw = cw2;
            ch = ch;
            i = 24;
        }
        HorizontalScrollView $this$showPicker_u24lambda_u2444 = new HorizontalScrollView(getContext());
        $this$showPicker_u24lambda_u2444.setHorizontalScrollBarEnabled(false);
        $this$showPicker_u24lambda_u2444.setBackgroundColor(Color.argb(235, 3, 7, 11));
        $this$showPicker_u24lambda_u2444.addView(row);
        TextView $this$showPicker_u24lambda_u2445 = new TextView(getContext());
        $this$showPicker_u24lambda_u2445.setText("Qual app abrir no PC?");
        $this$showPicker_u24lambda_u2445.setTextColor(-1);
        $this$showPicker_u24lambda_u2445.setGravity(17);
        $this$showPicker_u24lambda_u2445.setTextSize((0.06f * unit) / dm.scaledDensity);
        LinearLayout $this$showPicker_u24lambda_u2446 = new LinearLayout(getContext());
        $this$showPicker_u24lambda_u2446.setOrientation(1);
        $this$showPicker_u24lambda_u2446.setGravity(17);
        $this$showPicker_u24lambda_u2446.setBackgroundColor(Color.argb(235, 3, 7, 11));
        $this$showPicker_u24lambda_u2446.addView($this$showPicker_u24lambda_u2445);
        $this$showPicker_u24lambda_u2446.addView($this$showPicker_u24lambda_u2444);
        this.picker = $this$showPicker_u24lambda_u2446;
        addView($this$showPicker_u24lambda_u2446, new FrameLayout.LayoutParams(-1, -1));
        updatePcBtn();
        new Thread(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.showPicker$lambda$50(apps, http, MoonlightPane.this, images);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPicker$lambda$42$lambda$41(MoonlightPane this$0, NvApp app, String ip, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(app, "$app");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        this$0.store.setTvApp(app.getAppName());
        this$0.dismissPicker();
        this$0.msg.setVisibility(0);
        this$0.begin(ip, app);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPicker$lambda$50(List apps, NvHTTP http, MoonlightPane this$0, final ArrayList images) {
        try {
            Intrinsics.checkNotNullParameter(apps, "$apps");
            Intrinsics.checkNotNullParameter(http, "$http");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(images, "$images");
            Iterator it = apps.iterator();
            int i = 0;
            while (it.hasNext()) {
                final int i2 = i;
                i++;
                NvApp app = (NvApp) it.next();
                try {
                    InputStream boxArt = http.getBoxArt(app);
                    try {
                        InputStream st = boxArt;
                        BitmapFactory.Options o = new BitmapFactory.Options();
                        o.inSampleSize = 2;
                        final Bitmap bmp = BitmapFactory.decodeStream(st, null, o);
                        if (bmp != null) {
                            this$0.ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda21
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MoonlightPane.showPicker$lambda$50$lambda$49$lambda$48(images, i2, bmp);
                                }
                            });
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(boxArt, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(boxArt, th);
                            throw th2;
                        }
                    }
                } catch (Throwable ignorado) {
                }
            }
        } catch (Exception e) {
            throw KtDefaults.sneaky(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPicker$lambda$50$lambda$49$lambda$48(ArrayList images, int $i, Bitmap $bmp) {
        Intrinsics.checkNotNullParameter(images, "$images");
        ((ImageView) images.get($i)).setImageBitmap($bmp);
    }

    public final boolean isLive() {
        MoonlightSession moonlightSession = this.session;
        return (moonlightSession != null ? moonlightSession.connection() : null) != null && isShown() && this.picker == null;
    }

    public final void sendText(String t) {
        NvConnection nvConnectionConnection;
        Intrinsics.checkNotNullParameter(t, "t");
        MoonlightSession moonlightSession = this.session;
        if (moonlightSession == null || (nvConnectionConnection = moonlightSession.connection()) == null) {
            return;
        }
        nvConnectionConnection.sendUtf8Text(t);
    }

    public static /* synthetic */ void sendVk$default(MoonlightPane moonlightPane, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        moonlightPane.sendVk(i, z);
    }

    public final void sendVk(int vk, boolean shift) {
        MoonlightSession moonlightSession = this.session;
        NvConnection nvConnectionConnection = moonlightSession != null ? moonlightSession.connection() : null;
        if (nvConnectionConnection == null) {
            return;
        }
        nvConnectionConnection.sendKeyboardInput((short) (vk | 32768), (byte) 3, shift ? (byte) 1 : (byte) 0, (byte) 0);
        nvConnectionConnection.sendKeyboardInput((short) (32768 | vk), (byte) 4, shift ? (byte) 1 : (byte) 0, (byte) 0);
    }

    public final void sendPad(int buttons, float lt, float rt, float lx, float ly, float rx, float ry) {
        MoonlightSession moonlightSession = this.session;
        NvConnection c = moonlightSession != null ? moonlightSession.connection() : null;
        if (c == null) {
            return;
        }
        c.sendControllerInput((short) 0, (short) 1, buttons, (byte) (RangesKt.coerceIn(lt, 0.0f, 1.0f) * 255.0f), (byte) (RangesKt.coerceIn(rt, 0.0f, 1.0f) * 255.0f), sendPad$s16(lx), sendPad$s16(-ly), sendPad$s16(rx), sendPad$s16(-ry));
    }

    private static final short sendPad$s16(float v) {
        return (short) (RangesKt.coerceIn(v, -1.0f, 1.0f) * 32766.0f);
    }

    private final void begin(String ip, NvApp app) {
        fitSurface(getWidth(), getHeight());
        if (!this.surfaceReady) {
            this.pending = TuplesKt.to(ip, app);
            return;
        }
        MoonlightSession s = new MoonlightSession(this.act, this);
        this.session = s;
        try {
            s.start(ip, app, this.store, this.sv.getHolder().getSurface());
        } catch (Throwable e) {
            this.session = null;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            say("Falha ao iniciar: " + message);
        }
    }

    public final void close() {
        dismissPicker();
        dismissPc();
        stopMouseTick();
        this.pending = null;
        MoonlightSession moonlightSession = this.session;
        if (moonlightSession != null) {
            moonlightSession.stop();
        }
        this.session = null;
        this.down = false;
        this.streaming = false;
        this.blockInput = false;
        ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.close$lambda$51(MoonlightPane.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$51(MoonlightPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.endBtn.setVisibility(8);
        this$0.updatePcBtn();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.surfaceReady = true;
        Pair<String, ? extends NvApp> pair = this.pending;
        if (pair != null) {
            this.pending = null;
            begin(pair.getFirst(), pair.getSecond());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.surfaceReady = false;
    }

    @Override // com.stormvr.app.moonlight.MoonlightSession.Events
    public void onStatus(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        say(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStarted$lambda$53(MoonlightPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.msg.setVisibility(8);
        this$0.endBtn.setVisibility(8);
        this$0.updatePcBtn();
        Function0<Unit> function0 = this$0.onStreamStarted;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.stormvr.app.moonlight.MoonlightSession.Events
    public void onStarted() {
        this.streaming = true;
        ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.onStarted$lambda$53(MoonlightPane.this);
            }
        });
    }

    @Override // com.stormvr.app.moonlight.MoonlightSession.Events
    public void onEnded(int errorCode, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.session = null;
        this.streaming = false;
        this.blockInput = false;
        ui(new Runnable() { // from class: com.stormvr.app.vrroom.MoonlightPane$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightPane.onEnded$lambda$54(MoonlightPane.this);
            }
        });
        say("Transmissão encerrada" + (errorCode != 0 ? " (erro " + errorCode + ")" : "") + (message.length() > 0 ? "\n" + message : "") + "\nToque em ⌂ e abra de novo.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEnded$lambda$54(MoonlightPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.endBtn.setVisibility(8);
        this$0.updatePcBtn();
    }

    private final void startMouseTick() {
        if (this.mouseTicking) {
            return;
        }
        this.mouseTicking = true;
        this.mouseHandler.postDelayed(this.mouseTick, 8L);
    }

    private final void stopMouseTick() {
        this.mouseTicking = false;
        this.mouseHandler.removeCallbacks(this.mouseTick);
        this.haveCur = false;
        this.sentX = -1;
        this.sentY = -1;
    }

    private final void sendCursor(float x, float y) {
        if (this.blockInput) {
            return;
        }
        MoonlightSession moonlightSession = this.session;
        NvConnection c = moonlightSession != null ? moonlightSession.connection() : null;
        if (c == null) {
            return;
        }
        int rw = this.store.width();
        int rh = this.store.height();
        int xi = RangesKt.coerceIn((int) x, 0, rw - 1);
        int yi = RangesKt.coerceIn((int) y, 0, rh - 1);
        if (xi == this.sentX && yi == this.sentY) {
            return;
        }
        this.sentX = xi;
        this.sentY = yi;
        c.sendMousePosition((short) xi, (short) yi, (short) rw, (short) rh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stepMouse(float dt) {
        if (!this.haveCur || this.session == null) {
            return;
        }
        float dx = this.tgx - this.curx;
        float dy = this.tgy - this.cury;
        float dist = (float) Math.sqrt((dx * dx) + (dy * dy));
        if (dist < 0.3f) {
            this.curx = this.tgx;
            this.cury = this.tgy;
            sendCursor(this.curx, this.cury);
        } else {
            float tau = 0.05f / ((dist / 10.0f) + 1.0f);
            float a = 1.0f - ((float) Math.exp((-dt) / tau));
            this.curx += dx * a;
            this.cury += dy * a;
            sendCursor(this.curx, this.cury);
        }
    }

    static /* synthetic */ void pos$default(MoonlightPane moonlightPane, View view, MotionEvent motionEvent, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        moonlightPane.pos(view, motionEvent, z, i);
    }

    private final void pos(View v, MotionEvent ev, boolean snap, int idx) {
        MoonlightSession moonlightSession = this.session;
        if ((moonlightSession != null ? moonlightSession.connection() : null) == null) {
            return;
        }
        int rw = this.store.width();
        int rh = this.store.height();
        this.tgx = RangesKt.coerceIn((ev.getX(idx) / RangesKt.coerceAtLeast(v.getWidth(), 1)) * rw, 0.0f, rw - 1.0f);
        this.tgy = RangesKt.coerceIn((ev.getY(idx) / RangesKt.coerceAtLeast(v.getHeight(), 1)) * rh, 0.0f, rh - 1.0f);
        if (!this.haveCur || snap) {
            this.curx = this.tgx;
            this.cury = this.tgy;
            this.haveCur = true;
            sendCursor(this.curx, this.cury);
        }
        startMouseTick();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final boolean touch(View v, MotionEvent ev) {
        if (this.blockInput) {
            return true;
        }
        MoonlightSession moonlightSession = this.session;
        NvConnection c = moonlightSession != null ? moonlightSession.connection() : null;
        if (c == null) {
            return true;
        }
        switch (ev.getActionMasked()) {
            case 0:
            case 5:
                ptrDown(c, v, ev, ev.getActionIndex());
                return true;
            case 1:
            case 6:
                int i = ev.getActionIndex();
                ptrUp(c, v, ev, i);
                return true;
            case 2:
                int pointerCount = ev.getPointerCount();
                for (int i2 = 0; i2 < pointerCount; i2++) {
                    ptrMove(c, v, ev, i2);
                }
                return true;
            case 3:
                for (int k = 0; k < 2; k++) {
                    if (this.touchActive[k]) {
                        c.sendTouchEvent((byte) 7, k, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (short) 0);
                        this.touchActive[k] = false;
                    }
                }
                if (this.down) {
                    c.sendMouseButtonUp((byte) 1);
                }
                this.down = false;
                this.mouseOwner = -1;
                return true;
            case 4:
            default:
                return true;
        }
    }

    private final int modeOf(int k) {
        MoonlightStore moonlightStore;
        int i = 0;
        if (this.touchUnsupported) {
            return 0;
        }
        if (this.store.ptrSame()) {
            moonlightStore = this.store;
        } else {
            moonlightStore = this.store;
            if (k != 0) {
                i = 1;
            }
        }
        return moonlightStore.ptrMode(i);
    }

    private final void sendTouch(NvConnection c, View v, MotionEvent ev, int i, int k, byte type) {
        float w = RangesKt.coerceAtLeast(v.getWidth(), 1);
        float h = RangesKt.coerceAtLeast(v.getHeight(), 1);
        int rc = c.sendTouchEvent(type, k, RangesKt.coerceIn(ev.getX(i) / w, 0.0f, 1.0f), RangesKt.coerceIn(ev.getY(i) / h, 0.0f, 1.0f), 1.0f, 0.0f, 0.0f, (short) 0);
        if (rc == -5501 && !this.touchUnsupported) {
            this.touchUnsupported = true;
            say("O PC não aceita toque (Sunshine antigo): usando mouse nos dois controles");
        }
    }

    private final void ptrDown(NvConnection c, View v, MotionEvent ev, int i) {
        int k = ev.getPointerId(i) == 0 ? 0 : 1;
        if (modeOf(k) == 1) {
            sendTouch(c, v, ev, i, k, (byte) 1);
            if (this.touchUnsupported) {
                return;
            }
            this.touchActive[k] = true;
            return;
        }
        if (this.mouseOwner == -1) {
            this.mouseOwner = k;
            pos(v, ev, true, i);
            c.sendMouseButtonDown((byte) 1);
            this.down = true;
        }
    }

    private final void ptrMove(NvConnection c, View v, MotionEvent ev, int i) {
        int k = ev.getPointerId(i) == 0 ? 0 : 1;
        if (!this.touchActive[k]) {
            if (k == this.mouseOwner) {
                pos(v, ev, false, i);
                return;
            }
            return;
        }
        sendTouch(c, v, ev, i, k, (byte) 3);
    }

    private final void ptrUp(NvConnection c, View v, MotionEvent ev, int i) {
        int k = ev.getPointerId(i) == 0 ? 0 : 1;
        if (this.touchActive[k]) {
            sendTouch(c, v, ev, i, k, (byte) 2);
            this.touchActive[k] = false;
        } else if (k == this.mouseOwner) {
            pos(v, ev, true, i);
            if (this.down) {
                c.sendMouseButtonUp((byte) 1);
            }
            this.down = false;
            this.mouseOwner = -1;
        }
    }

    public final void gripRight(int k, boolean pressed, float x, float y) {
        if (this.blockInput) {
            return;
        }
        MoonlightSession moonlightSession = this.session;
        NvConnection c = moonlightSession != null ? moonlightSession.connection() : null;
        if (c != null && modeOf(k) == 0) {
            if (pressed) {
                int rw = this.store.width();
                int rh = this.store.height();
                this.tgx = RangesKt.coerceIn((x / RangesKt.coerceAtLeast(getWidth(), 1)) * rw, 0.0f, rw - 1.0f);
                this.tgy = RangesKt.coerceIn((y / RangesKt.coerceAtLeast(getHeight(), 1)) * rh, 0.0f, rh - 1.0f);
                this.curx = this.tgx;
                this.cury = this.tgy;
                this.haveCur = true;
                sendCursor(this.curx, this.cury);
                startMouseTick();
                c.sendMouseButtonDown((byte) 3);
                return;
            }
            c.sendMouseButtonUp((byte) 3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final boolean generic(View v, MotionEvent ev) {
        if (this.blockInput) {
            return true;
        }
        MoonlightSession moonlightSession = this.session;
        NvConnection c = moonlightSession != null ? moonlightSession.connection() : null;
        if (c == null) {
            return true;
        }
        switch (ev.getActionMasked()) {
            case 7:
                pos$default(this, v, ev, false, 0, 12, null);
                return true;
            case 8:
                c.sendMouseHighResScroll((short) (ev.getAxisValue(9) * 120.0f));
                return true;
            default:
                return true;
        }
    }
}
