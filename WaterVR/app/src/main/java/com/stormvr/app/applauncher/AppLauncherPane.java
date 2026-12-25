package com.stormvr.app.applauncher;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ScrollView;
import android.widget.TextView;
import com.stormvr.app.SettingsActivity;
import com.stormvr.app.Ui;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AppLauncherPane.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0003qrsB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020:H\u0002J\u0006\u0010<\u001a\u00020:J\b\u0010=\u001a\u00020:H\u0002J\u0018\u0010>\u001a\u00020:2\u0006\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u0012H\u0002J,\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u00172\u0006\u0010C\u001a\u0002062\b\b\u0002\u0010D\u001a\u00020\u00122\b\b\u0002\u0010E\u001a\u00020\bH\u0002J\u0018\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020IH\u0002J\b\u0010J\u001a\u00020:H\u0002J\b\u0010K\u001a\u00020:H\u0016J\b\u0010L\u001a\u00020:H\u0014J\b\u0010M\u001a\u00020:H\u0014J\b\u0010N\u001a\u00020:H\u0016J(\u0010O\u001a\u00020:2\u0006\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u0012H\u0014J\u0018\u0010T\u001a\u00020:2\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u0012H\u0014J\b\u0010W\u001a\u00020:H\u0016J\u0018\u0010X\u001a\u00020:2\u0006\u0010Y\u001a\u00020-2\u0006\u0010Z\u001a\u00020\bH\u0002J:\u0010[\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u00122\b\b\u0002\u0010C\u001a\u0002062\b\b\u0002\u0010]\u001a\u0002062\f\u0010^\u001a\b\u0012\u0004\u0012\u00020:0_H\u0002J\u0010\u0010`\u001a\u00020\u00122\u0006\u0010a\u001a\u000206H\u0002J\b\u0010b\u001a\u00020:H\u0002J\b\u0010c\u001a\u00020:H\u0002J\u001a\u0010d\u001a\u00020e2\u0006\u0010D\u001a\u00020\u00122\b\b\u0002\u0010f\u001a\u000206H\u0002J\u0010\u0010g\u001a\u00020:2\u0006\u0010h\u001a\u00020\u0012H\u0002J\u0012\u0010i\u001a\u00020:2\b\u0010Y\u001a\u0004\u0018\u00010-H\u0002J\u0010\u0010j\u001a\u00020:2\u0006\u0010k\u001a\u000200H\u0002J\b\u0010l\u001a\u00020:H\u0002J\b\u0010m\u001a\u00020:H\u0002J\b\u0010n\u001a\u00020:H\u0002J\u0010\u0010o\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020pH\u0002R\u0012\u0010\n\u001a\u00060\u000bR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u001d02j\b\u0012\u0004\u0012\u00020\u001d`3X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/stormvr/app/applauncher/AppLauncherPane;", "Landroid/widget/FrameLayout;", "Lcom/stormvr/app/applauncher/AppLauncher$Listener;", "ctx", "Landroid/content/Context;", "launcher", "Lcom/stormvr/app/applauncher/AppLauncher;", "homeInset", "", "(Landroid/content/Context;Lcom/stormvr/app/applauncher/AppLauncher;Z)V", "adapter", "Lcom/stormvr/app/applauncher/AppLauncherPane$AppAdapter;", "chrome", "", "Landroid/view/View;", "col", "Landroid/widget/LinearLayout;", "colPad", "", "cols", "grid", "Landroid/widget/GridView;", "intro", "", "liveBox", "liveFrame", "liveFull", "liveHead", "liveMsg", "Landroid/widget/TextView;", "liveOverlay", "liveSv", "Landroid/view/SurfaceView;", "liveTitle", "ready", "reportBox", "reportPreview", "Landroid/widget/ImageView;", "reportScroll", "Landroid/widget/ScrollView;", "reportText", "selBar", "selIcon", "selInfo", "selected", "Lcom/stormvr/app/applauncher/AppEntry;", "statusLine", SettingsActivity.EXTRA_TAB, "Lcom/stormvr/app/applauncher/AppLauncherPane$Tab;", "tabViews", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "title", "unit", "", "windowsList", "windowsScroll", "applyFull", "", "applyTab", "closeAll", "closeLive", "fitLive", "cw", "ch", "label", "text", "size", "color", "bold", "liveTouch", "v", "ev", "Landroid/view/MotionEvent;", "minimizeLive", "onAppsChanged", "onAttachedToWindow", "onDetachedFromWindow", "onReportChanged", "onSizeChanged", "w", "h", "ow", "oh", "onVisibilityChanged", "changedView", "visibility", "onWindowsChanged", "openApp", "app", "root", "pill", "bg", "padH", "onClick", "Lkotlin/Function0;", "px", "f", "rebuildWindows", "refreshReport", "rounded", "Landroid/graphics/drawable/GradientDrawable;", "r", "scrollPage", "dir", "select", "setTab", "t", "syncApps", "syncWatching", "toggleLiveFull", "windowRow", "Lcom/stormvr/app/applauncher/AppWindow;", "AppAdapter", "Cell", "Tab", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppLauncherPane extends FrameLayout implements AppLauncher.Listener {
    private final AppAdapter adapter;
    private List<? extends View> chrome;
    private final LinearLayout col;
    private int colPad;
    private int cols;
    private final GridView grid;
    private final String intro;
    private final AppLauncher launcher;
    private final LinearLayout liveBox;
    private final FrameLayout liveFrame;
    private boolean liveFull;
    private final LinearLayout liveHead;
    private final TextView liveMsg;
    private final LinearLayout liveOverlay;
    private final SurfaceView liveSv;
    private final TextView liveTitle;
    private boolean ready;
    private final LinearLayout reportBox;
    private final ImageView reportPreview;
    private final ScrollView reportScroll;
    private final TextView reportText;
    private final LinearLayout selBar;
    private final ImageView selIcon;
    private final TextView selInfo;
    private AppEntry selected;
    private final TextView statusLine;
    private Tab tab;
    private final ArrayList<TextView> tabViews;
    private final TextView title;
    private final float unit;
    private final LinearLayout windowsList;
    private final ScrollView windowsScroll;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AppLauncherPane.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/stormvr/app/applauncher/AppLauncherPane$Tab;", "", "(Ljava/lang/String;I)V", "APPS", "WINDOWS", "LIVE", "REPORT", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    enum Tab {
        APPS,
        WINDOWS,
        LIVE,
        REPORT;


    }

    /* JADX INFO: compiled from: AppLauncherPane.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Tab.values().length];
            try {
                iArr[Tab.APPS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Tab.WINDOWS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Tab.LIVE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Tab.REPORT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ AppLauncherPane(Context context, AppLauncher appLauncher, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, appLauncher, (i & 4) != 0 ? false : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLauncherPane(Context ctx, AppLauncher launcher, boolean homeInset) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.launcher = launcher;
        this.intro = "Nenhum teste executado ainda.\n\n“Abrir em janela 3D” TENTA abrir o app num display virtual do WaterVR usando só APIs públicas do Android (sem root).\n“Abrir com root” usa um helper root (su): o app abre no display virtual, aparece na aba “Ao vivo” e aceita toque.\nO relatório mostra, passo a passo, o que o sistema respondeu. Nada é simulado: se o Android bloquear, o motivo aparece aqui.";
        this.unit = Math.min(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
        this.tab = Tab.APPS;
        this.cols = 4;
        this.adapter = new AppAdapter();
        this.grid = new GridView(ctx);
        this.windowsList = new LinearLayout(ctx);
        this.windowsScroll = new ScrollView(ctx);
        this.liveBox = new LinearLayout(ctx);
        this.col = new LinearLayout(ctx);
        this.chrome = CollectionsKt.emptyList();
        this.liveTitle = new TextView(ctx);
        this.liveHead = new LinearLayout(ctx);
        this.liveOverlay = new LinearLayout(ctx);
        this.liveFrame = new FrameLayout(ctx);
        this.liveSv = new SurfaceView(ctx);
        this.liveMsg = new TextView(ctx);
        this.reportBox = new LinearLayout(ctx);
        this.reportScroll = new ScrollView(ctx);
        this.reportPreview = new ImageView(ctx);
        this.reportText = new TextView(ctx);
        this.title = new TextView(ctx);
        this.tabViews = new ArrayList<>();
        this.selBar = new LinearLayout(ctx);
        this.selIcon = new ImageView(ctx);
        this.selInfo = new TextView(ctx);
        this.statusLine = new TextView(ctx);
        setBackgroundColor(Ui.INSTANCE.getBG());
        this.col.setOrientation(1);
        int pad = px(0.025f);
        this.colPad = pad;
        this.col.setPadding(pad, pad, pad, pad);
        LinearLayout row1 = new LinearLayout(ctx);
        row1.setOrientation(0);
        row1.setGravity(16);
        this.title.setTextColor(-1);
        this.title.setTextSize(0, this.unit * 0.052f);
        this.title.setTypeface(Typeface.create("sans-serif-medium", 1));
        this.title.setSingleLine(true);
        this.title.setEllipsize(TextUtils.TruncateAt.END);
        this.title.setPadding(homeInset ? px(0.02f) : 0, 0, 0, 0);
        row1.addView(this.title, new LinearLayout.LayoutParams(0, -2, 1.0f));
        int i = 0;
        row1.addView(pill$default(this, "▲", Ui.INSTANCE.getCARD2(), 0.0f, 0.0f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.scrollPage(-1);
            }
        }, 12, null));
        TextView textViewPill$default = pill$default(this, "▼", Ui.INSTANCE.getCARD2(), 0.0f, 0.0f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.scrollPage(1);
            }
        }, 12, null);
        LinearLayout.LayoutParams $this$_init__u24lambda_u242 = new LinearLayout.LayoutParams(-2, -2);
        $this$_init__u24lambda_u242.leftMargin = px(0.015f);
        Unit unit = Unit.INSTANCE;
        row1.addView(textViewPill$default, $this$_init__u24lambda_u242);
        this.col.addView(row1, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout row2 = new LinearLayout(ctx);
        row2.setOrientation(0);
        String[] names = {"▦  Apps", "◫  Janelas", "●  Ao vivo", "☰  Relatório"};
        Tab[] tabs = Tab.values();
        int length = tabs.length;
        int i2 = 0;
        while (i2 < length) {
            final Tab t = tabs[i2];
            int i3 = i2;
            int i4 = length;
            TextView v = pill(names[i2], Ui.INSTANCE.getCARD2(), 0.03f, 0.008f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane$v$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AppLauncherPane.this.setTab(t);
                }
            });
            this.tabViews.add(v);
            LinearLayout.LayoutParams $this$_init__u24lambda_u243 = new LinearLayout.LayoutParams(i, -2, 1.0f);
            $this$_init__u24lambda_u243.setMargins(px(0.005f), px(0.012f), px(0.005f), px(0.012f));
            Unit unit2 = Unit.INSTANCE;
            row2.addView(v, $this$_init__u24lambda_u243);
            i2 = i3 + 1;
            length = i4;
            tabs = tabs;
            i = 0;
        }
        this.col.addView(row2, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout content = new FrameLayout(ctx);
        this.grid.setNumColumns(this.cols);
        this.grid.setHorizontalSpacing(px(0.012f));
        this.grid.setVerticalSpacing(px(0.012f));
        this.grid.setAdapter((ListAdapter) this.adapter);
        this.grid.setSelector(new ColorDrawable(0));
        this.grid.setVerticalScrollBarEnabled(false);
        this.grid.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.stormvr.app.applauncher.AppLauncherPane$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i5, long j) {
                AppLauncherPane._init_$lambda$4(AppLauncherPane.this, adapterView, view, i5, j);
            }
        });
        content.addView(this.grid, new FrameLayout.LayoutParams(-1, -1));
        this.windowsList.setOrientation(1);
        this.windowsScroll.setVerticalScrollBarEnabled(false);
        this.windowsScroll.addView(this.windowsList, new FrameLayout.LayoutParams(-1, -2));
        content.addView(this.windowsScroll, new FrameLayout.LayoutParams(-1, -1));
        this.liveBox.setOrientation(1);
        this.liveSv.getHolder().setFixedSize(ExternalAppSession.W, ExternalAppSession.H);
        this.liveSv.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.stormvr.app.applauncher.AppLauncherPane.6
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                AppLauncher appLauncher = AppLauncherPane.this.launcher;
                Surface surface = holder.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                appLauncher.attachLive(surface);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                AppLauncherPane.this.launcher.detachLive();
            }
        });
        this.liveSv.setOnTouchListener(new View.OnTouchListener() { // from class: com.stormvr.app.applauncher.AppLauncherPane$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AppLauncherPane._init_$lambda$5(AppLauncherPane.this, view, motionEvent);
            }
        });
        this.liveFrame.setBackgroundColor(-16777216);
        this.liveFrame.addView(this.liveSv, new FrameLayout.LayoutParams(1, 1));
        this.liveMsg.setTextColor(-1);
        this.liveMsg.setTextSize(0, this.unit * 0.032f);
        this.liveMsg.setGravity(17);
        this.liveFrame.addView(this.liveMsg, new FrameLayout.LayoutParams(-1, -2, 17));
        this.liveFrame.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.stormvr.app.applauncher.AppLauncherPane$$ExternalSyntheticLambda4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                AppLauncherPane._init_$lambda$6(AppLauncherPane.this, view, i5, i6, i7, i8, i9, i10, i11, i12);
            }
        });
        this.liveHead.setOrientation(0);
        this.liveHead.setGravity(16);
        this.liveHead.setBackground(rounded(Ui.INSTANCE.getCARD(), 0.025f));
        this.liveHead.setPadding(px(0.02f), px(0.006f), px(0.01f), px(0.006f));
        this.liveTitle.setTextColor(-1);
        this.liveTitle.setTextSize(0, this.unit * 0.03f);
        this.liveTitle.setSingleLine(true);
        this.liveTitle.setEllipsize(TextUtils.TruncateAt.END);
        this.liveTitle.setText("App Android");
        this.liveHead.addView(this.liveTitle, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.liveHead.addView(pill("─", Ui.INSTANCE.getCARD2(), 0.03f, 0.012f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.9
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.minimizeLive();
            }
        }));
        LinearLayout linearLayout = this.liveHead;
        TextView textViewPill = pill("□", Ui.INSTANCE.getCARD2(), 0.03f, 0.012f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.10
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.toggleLiveFull();
            }
        });
        LinearLayout.LayoutParams $this$_init__u24lambda_u247 = new LinearLayout.LayoutParams(-2, -2);
        $this$_init__u24lambda_u247.leftMargin = px(0.01f);
        Unit unit3 = Unit.INSTANCE;
        linearLayout.addView(textViewPill, $this$_init__u24lambda_u247);
        LinearLayout linearLayout2 = this.liveHead;
        TextView textViewPill2 = pill("✕", Color.rgb(200, 40, 80), 0.03f, 0.012f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.closeLive();
            }
        });
        LinearLayout.LayoutParams $this$_init__u24lambda_u248 = new LinearLayout.LayoutParams(-2, -2);
        $this$_init__u24lambda_u248.leftMargin = px(0.01f);
        Unit unit4 = Unit.INSTANCE;
        linearLayout2.addView(textViewPill2, $this$_init__u24lambda_u248);
        LinearLayout linearLayout3 = this.liveBox;
        LinearLayout linearLayout4 = this.liveHead;
        LinearLayout.LayoutParams $this$_init__u24lambda_u249 = new LinearLayout.LayoutParams(-1, -2);
        $this$_init__u24lambda_u249.bottomMargin = px(0.008f);
        Unit unit5 = Unit.INSTANCE;
        linearLayout3.addView(linearLayout4, $this$_init__u24lambda_u249);
        this.liveBox.addView(this.liveFrame, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.liveOverlay.setOrientation(0);
        this.liveOverlay.setVisibility(8);
        this.liveOverlay.addView(pill("─", Color.argb(190, 16, 32, 48), 0.03f, 0.012f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.15
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.minimizeLive();
            }
        }));
        LinearLayout linearLayout5 = this.liveOverlay;
        TextView textViewPill3 = pill("⤡", Color.argb(190, 16, 32, 48), 0.03f, 0.012f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.16
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.toggleLiveFull();
            }
        });
        LinearLayout.LayoutParams $this$_init__u24lambda_u2410 = new LinearLayout.LayoutParams(-2, -2);
        $this$_init__u24lambda_u2410.leftMargin = px(0.008f);
        Unit unit6 = Unit.INSTANCE;
        linearLayout5.addView(textViewPill3, $this$_init__u24lambda_u2410);
        LinearLayout linearLayout6 = this.liveOverlay;
        TextView textViewPill4 = pill("✕", Color.argb(210, 200, 40, 80), 0.03f, 0.012f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.18
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.closeLive();
            }
        });
        LinearLayout.LayoutParams $this$_init__u24lambda_u2411 = new LinearLayout.LayoutParams(-2, -2);
        $this$_init__u24lambda_u2411.leftMargin = px(0.008f);
        Unit unit7 = Unit.INSTANCE;
        linearLayout6.addView(textViewPill4, $this$_init__u24lambda_u2411);
        FrameLayout frameLayout = this.liveFrame;
        LinearLayout linearLayout7 = this.liveOverlay;
        FrameLayout.LayoutParams $this$_init__u24lambda_u2412 = new FrameLayout.LayoutParams(-2, -2, 8388661);
        $this$_init__u24lambda_u2412.topMargin = px(0.008f);
        $this$_init__u24lambda_u2412.rightMargin = px(0.008f);
        Unit unit8 = Unit.INSTANCE;
        frameLayout.addView(linearLayout7, $this$_init__u24lambda_u2412);
        content.addView(this.liveBox, new FrameLayout.LayoutParams(-1, -1));
        this.reportBox.setOrientation(1);
        this.reportPreview.setAdjustViewBounds(true);
        this.reportPreview.setScaleType(ImageView.ScaleType.FIT_START);
        this.reportPreview.setVisibility(8);
        LinearLayout linearLayout8 = this.reportBox;
        ImageView imageView = this.reportPreview;
        LinearLayout.LayoutParams $this$_init__u24lambda_u2413 = new LinearLayout.LayoutParams(px(0.5f), -2);
        $this$_init__u24lambda_u2413.bottomMargin = px(0.015f);
        Unit unit9 = Unit.INSTANCE;
        linearLayout8.addView(imageView, $this$_init__u24lambda_u2413);
        this.reportText.setTextColor(-1);
        this.reportText.setTextSize(0, this.unit * 0.03f);
        this.reportText.setTypeface(Typeface.MONOSPACE);
        this.reportBox.addView(this.reportText, new LinearLayout.LayoutParams(-1, -2));
        this.reportScroll.setVerticalScrollBarEnabled(false);
        this.reportScroll.addView(this.reportBox, new FrameLayout.LayoutParams(-1, -2));
        content.addView(this.reportScroll, new FrameLayout.LayoutParams(-1, -1));
        this.col.addView(content, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.selBar.setOrientation(1);
        this.selBar.setBackground(rounded$default(this, Ui.INSTANCE.getCARD(), 0.0f, 2, null));
        this.selBar.setPadding(px(0.02f), px(0.012f), px(0.02f), px(0.012f));
        this.selBar.setVisibility(8);
        LinearLayout selTop = new LinearLayout(ctx);
        selTop.setOrientation(0);
        selTop.setGravity(16);
        selTop.addView(this.selIcon, new LinearLayout.LayoutParams(px(0.085f), px(0.085f)));
        this.selInfo.setTextColor(-1);
        this.selInfo.setTextSize(0, this.unit * 0.032f);
        this.selInfo.setMaxLines(2);
        this.selInfo.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView = this.selInfo;
        LinearLayout.LayoutParams $this$_init__u24lambda_u2414 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$_init__u24lambda_u2414.setMargins(px(0.02f), 0, px(0.02f), 0);
        Unit unit10 = Unit.INSTANCE;
        selTop.addView(textView, $this$_init__u24lambda_u2414);
        selTop.addView(pill$default(this, "✕", Ui.INSTANCE.getCARD2(), 0.0f, 0.0f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.23
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.select(null);
            }
        }, 12, null));
        this.selBar.addView(selTop, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout selBtns = new LinearLayout(ctx);
        selBtns.setOrientation(0);
        TextView textViewPill5 = pill("Janela 3D", Ui.INSTANCE.getCARD2(), 0.032f, 0.01f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.24
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppEntry a = AppLauncherPane.this.selected;
                if (a != null) {
                    AppLauncherPane.this.openApp(a, false);
                }
            }
        });
        LinearLayout.LayoutParams $this$_init__u24lambda_u2415 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$_init__u24lambda_u2415.setMargins(0, px(0.01f), px(0.01f), 0);
        Unit unit11 = Unit.INSTANCE;
        selBtns.addView(textViewPill5, $this$_init__u24lambda_u2415);
        TextView textViewPill6 = pill("▶  Abrir (tela cheia)", Ui.INSTANCE.getACCENT(), 0.034f, 0.01f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.26
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppEntry a = AppLauncherPane.this.selected;
                if (a != null) {
                    AppLauncherPane.this.openApp(a, true);
                }
            }
        });
        LinearLayout.LayoutParams $this$_init__u24lambda_u2416 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$_init__u24lambda_u2416.setMargins(px(0.01f), px(0.01f), 0, 0);
        Unit unit12 = Unit.INSTANCE;
        selBtns.addView(textViewPill6, $this$_init__u24lambda_u2416);
        this.selBar.addView(selBtns, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout9 = this.col;
        LinearLayout linearLayout10 = this.selBar;
        LinearLayout.LayoutParams $this$_init__u24lambda_u2417 = new LinearLayout.LayoutParams(-1, -2);
        $this$_init__u24lambda_u2417.topMargin = px(0.01f);
        Unit unit13 = Unit.INSTANCE;
        linearLayout9.addView(linearLayout10, $this$_init__u24lambda_u2417);
        this.statusLine.setTextColor(Ui.INSTANCE.getMUTED());
        this.statusLine.setTextSize(0, this.unit * 0.026f);
        this.statusLine.setMaxLines(2);
        this.statusLine.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout linearLayout11 = this.col;
        TextView textView2 = this.statusLine;
        LinearLayout.LayoutParams $this$_init__u24lambda_u2418 = new LinearLayout.LayoutParams(-1, -2);
        $this$_init__u24lambda_u2418.topMargin = px(0.008f);
        Unit unit14 = Unit.INSTANCE;
        linearLayout11.addView(textView2, $this$_init__u24lambda_u2418);
        this.chrome = CollectionsKt.listOf(new View[]{row1, row2, this.statusLine, this.title});
        addView(this.col, new FrameLayout.LayoutParams(-1, -1));
        this.ready = true;
        applyTab();
        syncApps();
        refreshReport();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int px(float f) {
        return (int) (this.unit * f);
    }

    static /* synthetic */ GradientDrawable rounded$default(AppLauncherPane appLauncherPane, int i, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.04f;
        }
        return appLauncherPane.rounded(i, f);
    }

    private final GradientDrawable rounded(int color, float r) {
        GradientDrawable $this$rounded_u24lambda_u240 = new GradientDrawable();
        $this$rounded_u24lambda_u240.setColor(color);
        $this$rounded_u24lambda_u240.setCornerRadius(this.unit * r);
        return $this$rounded_u24lambda_u240;
    }

    static /* synthetic */ TextView label$default(AppLauncherPane appLauncherPane, String str, float f, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        return appLauncherPane.label(str, f, i, z);
    }

    private final TextView label(String text, float size, int color, boolean bold) {
        TextView t = new TextView(getContext());
        t.setText(text);
        t.setTextColor(color);
        t.setTextSize(0, this.unit * size);
        if (bold) {
            t.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return t;
    }

    static /* synthetic */ TextView pill$default(AppLauncherPane appLauncherPane, String str, int i, float f, float f2, Function0 function0, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f = 0.034f;
        }
        float f3 = f;
        if ((i2 & 8) != 0) {
            f2 = 0.03f;
        }
        return appLauncherPane.pill(str, i, f3, f2, function0);
    }

    private final TextView pill(String text, int bg, float size, float padH, final Function0<Unit> onClick) {
        TextView t = label$default(this, text, size, 0, false, 12, null);
        t.setGravity(17);
        t.setPadding(px(padH), px(0.014f), px(padH), px(0.014f));
        t.setBackground(rounded(bg, 0.05f));
        t.setClickable(true);
        t.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.applauncher.AppLauncherPane$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppLauncherPane.pill$lambda$1(onClick, view);
            }
        });
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pill$lambda$1(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$4(AppLauncherPane this$0, AdapterView adapterView, View view, int pos, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AppEntry e = (AppEntry) CollectionsKt.getOrNull(this$0.adapter.getItems(), pos);
        if (e != null) {
            this$0.select(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$5(AppLauncherPane this$0, View v, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(v);
        Intrinsics.checkNotNull(ev);
        return this$0.liveTouch(v, ev);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$6(AppLauncherPane this$0, View view, int l, int t, int r, int b, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.fitLive(r - l, b - t);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.launcher.addListener(this);
        syncApps();
        rebuildWindows();
        refreshReport();
        syncWatching();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.launcher.removeListener(this);
        this.launcher.setWatching(false);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (this.ready) {
            syncWatching();
        }
    }

    private final void syncWatching() {
        this.launcher.setWatching(isAttachedToWindow() && isShown());
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        int c;
        super.onSizeChanged(w, h, ow, oh);
        if (this.ready && (c = Math.max(2, w / px(0.26f))) != this.cols) {
            this.cols = c;
            this.grid.setNumColumns(c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTab(Tab t) {
        this.tab = t;
        applyTab();
    }

    private final void applyTab() {
        GradientDrawable $this$applyTab_u24lambda_u2419;
        this.grid.setVisibility(this.tab == Tab.APPS ? 0 : 8);
        this.windowsScroll.setVisibility(this.tab == Tab.WINDOWS ? 0 : 8);
        this.liveBox.setVisibility(this.tab == Tab.LIVE ? 0 : 8);
        this.reportScroll.setVisibility(this.tab != Tab.REPORT ? 8 : 0);
        Tab[] tabs = Tab.values();
        int length = tabs.length;
        for (int i = 0; i < length; i++) {
            TextView textView = this.tabViews.get(i);
            if (tabs[i] == this.tab) {
                $this$applyTab_u24lambda_u2419 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Ui.INSTANCE.getACCENT_DK(), Ui.INSTANCE.getACCENT()});
                $this$applyTab_u24lambda_u2419.setCornerRadius(this.unit * 0.05f);
            } else {
                $this$applyTab_u24lambda_u2419 = rounded(Ui.INSTANCE.getCARD2(), 0.05f);
            }
            textView.setBackground($this$applyTab_u24lambda_u2419);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollPage(int dir) {
        int d = ((int) (getHeight() * 0.6f)) * dir;
        switch (WhenMappings.$EnumSwitchMapping$0[this.tab.ordinal()]) {
            case 1:
                this.grid.smoothScrollBy(d, 220);
                break;
            case 2:
                this.windowsScroll.smoothScrollBy(0, d);
                break;
            case 4:
                this.reportScroll.smoothScrollBy(0, d);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void select(AppEntry app) {
        this.selected = app;
        if (app == null) {
            this.selBar.setVisibility(8);
        } else {
            this.selIcon.setImageBitmap(app.getIcon());
            this.selInfo.setText(app.getLabel() + "\n" + app.getPackageName());
            this.selBar.setVisibility(0);
        }
        this.adapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleLiveFull() {
        this.liveFull = !this.liveFull;
        applyFull();
    }

    private final void applyFull() {
        int v = this.liveFull ? 8 : 0;
        for (View c : this.chrome) {
            c.setVisibility(v);
        }
        this.selBar.setVisibility((this.liveFull || this.selected == null) ? 8 : 0);
        this.liveHead.setVisibility(v);
        this.liveOverlay.setVisibility(this.liveFull ? 0 : 8);
        int p = this.liveFull ? 0 : this.colPad;
        this.col.setPadding(p, p, p, p);
        this.col.requestLayout();
        this.liveFrame.post(new Runnable() { // from class: com.stormvr.app.applauncher.AppLauncherPane$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AppLauncherPane.applyFull$lambda$20(AppLauncherPane.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyFull$lambda$20(AppLauncherPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.fitLive(this$0.liveFrame.getWidth(), this$0.liveFrame.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void minimizeLive() {
        if (this.liveFull) {
            this.liveFull = false;
            applyFull();
        }
        setTab(Tab.APPS);
    }

    public final void closeAll() {
        try {
            this.launcher.closeActive();
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeLive() {
        this.launcher.closeActive();
        if (this.liveFull) {
            this.liveFull = false;
            applyFull();
        }
        setTab(Tab.APPS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openApp(AppEntry app, boolean root) {
        this.liveTitle.setText(app.getLabel());
        if (root) {
            this.launcher.openRoot(app);
            if (!this.liveFull) {
                this.liveFull = true;
                applyFull();
            }
            setTab(Tab.LIVE);
            return;
        }
        this.launcher.open(app);
        setTab(Tab.WINDOWS);
    }

    private final void fitLive(int cw, int ch) {
        if (cw <= 0 || ch <= 0) {
            return;
        }
        if (this.liveFull) {
            ViewGroup.LayoutParams layoutParams = this.liveSv.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams lpf = (FrameLayout.LayoutParams) layoutParams;
            if (lpf.width != -1 || lpf.height != -1) {
                lpf.width = -1;
                lpf.height = -1;
                lpf.gravity = 17;
                this.liveSv.setLayoutParams(lpf);
                return;
            }
            return;
        }
        int w = cw;
        int h = (cw * ExternalAppSession.H) / ExternalAppSession.W;
        if (h > ch) {
            h = ch;
            w = (ch * ExternalAppSession.W) / ExternalAppSession.H;
        }
        ViewGroup.LayoutParams layoutParams2 = this.liveSv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) layoutParams2;
        if (lp.width != w || lp.height != h) {
            lp.width = w;
            lp.height = h;
            lp.gravity = 17;
            this.liveSv.setLayoutParams(lp);
        }
    }

    private final boolean liveTouch(View v, MotionEvent ev) {
        int action;
        switch (ev.getActionMasked()) {
            case 0:
                action = 0;
                break;
            case 1:
                action = 1;
                break;
            case 2:
                action = 2;
                break;
            case 3:
                action = 3;
                break;
            default:
                return true;
        }
        int x = RangesKt.coerceIn((int) ((ev.getX() / RangesKt.coerceAtLeast(v.getWidth(), 1)) * ExternalAppSession.W), 0, 1279);
        int y = RangesKt.coerceIn((int) ((ev.getY() / RangesKt.coerceAtLeast(v.getHeight(), 1)) * ExternalAppSession.H), 0, 719);
        this.launcher.sendTouch(action, x, y);
        return true;
    }

    private final void syncApps() {
        String str;
        AppRepository repo = this.launcher.getRepository();
        List<AppEntry> apps = repo.getApps();
        this.adapter.setItems(apps);
        this.adapter.notifyDataSetChanged();
        AppEntry sel = this.selected;
        if (sel != null) {
            List<AppEntry> $this$none$iv = apps;
            boolean z = true;
            if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                for (Object element$iv : $this$none$iv) {
                    AppEntry it = (AppEntry) element$iv;
                    if (Intrinsics.areEqual(it.getPackageName(), sel.getPackageName())) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                select(null);
            }
        }
        String err = repo.getError();
        TextView textView = this.title;
        if (repo.getLoaded()) {
            str = "Aplicativos (" + apps.size() + ")";
        } else {
            str = err != null ? "Aplicativos — erro: " + err : "Aplicativos — carregando…";
        }
        textView.setText(str);
    }

    private final void refreshReport() {
        Bitmap p = this.launcher.getPreview();
        ImageView imageView = this.reportPreview;
        if (p != null) {
            imageView.setImageBitmap(p);
            this.reportPreview.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        LaunchReport r = this.launcher.getLastReport();
        this.reportText.setText(r != null ? r.text() : this.intro);
        this.statusLine.setText(this.launcher.getStatus());
        this.liveMsg.setVisibility(this.launcher.getRootActive() ? 8 : 0);
        this.liveMsg.setText(this.launcher.getStatus().length() == 0 ? "Nenhum app aberto com root.\nEscolha um app em “Apps” e toque em “Abrir com root”." : this.launcher.getStatus());
    }

    @Override // com.stormvr.app.applauncher.AppLauncher.Listener
    public void onAppsChanged() {
        if (this.ready) {
            syncApps();
        }
    }

    @Override // com.stormvr.app.applauncher.AppLauncher.Listener
    public void onWindowsChanged() {
        if (this.ready) {
            rebuildWindows();
        }
    }

    @Override // com.stormvr.app.applauncher.AppLauncher.Listener
    public void onReportChanged() {
        if (this.ready) {
            refreshReport();
        }
    }

    private final void rebuildWindows() {
        this.windowsList.removeAllViews();
        List<AppWindow> listAll = this.launcher.getWindows().all();
        this.tabViews.get(1).setText("◫  Janelas (" + listAll.size() + ")");
        if (listAll.isEmpty()) {
            this.windowsList.addView(label$default(this, "Nenhuma janela. Em “Apps”, escolha um aplicativo e toque em “Abrir em janela 3D”.", 0.032f, Ui.INSTANCE.getMUTED(), false, 8, null));
            return;
        }
        for (AppWindow w : listAll) {
            LinearLayout linearLayout = this.windowsList;
            View viewWindowRow = windowRow(w);
            LinearLayout.LayoutParams $this$rebuildWindows_u24lambda_u2422 = new LinearLayout.LayoutParams(-1, -2);
            $this$rebuildWindows_u24lambda_u2422.bottomMargin = px(0.015f);
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(viewWindowRow, $this$rebuildWindows_u24lambda_u2422);
        }
    }

    private final View windowRow(final AppWindow w) {
        String label;
        LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setBackground(rounded$default(this, Ui.INSTANCE.getCARD(), 0.0f, 2, null));
        box.setPadding(px(0.025f), px(0.018f), px(0.025f), px(0.018f));
        box.addView(label((w.getFocused() ? "● " : "○ ") + w.getAppName() + (w.getVisible() ? "" : "  (oculta)"), 0.04f, -1, true));
        if (w.getStatus().length() == 0) {
            label = w.getState().getLabel();
        } else {
            label = w.getState().getLabel() + " — " + w.getStatus();
        }
        String st = label;
        box.addView(label$default(this, w.getPackageName() + "\nEstado: " + st, 0.029f, Ui.INSTANCE.getMUTED(), false, 8, null));
        String str = String.format("Pose (m): x=%.2f y=%.2f z=%.2f · giro %.0f° · tamanho %.1f×%.1f m · superfície %d×%d", Arrays.copyOf(new Object[]{Float.valueOf(w.getX()), Float.valueOf(w.getY()), Float.valueOf(w.getZ()), Float.valueOf(w.getYawDeg()), Float.valueOf(w.getWidthM()), Float.valueOf(w.getHeightM()), Integer.valueOf(w.getPixelWidth()), Integer.valueOf(w.getPixelHeight())}, 8));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        box.addView(label$default(this, str, 0.026f, Ui.INSTANCE.getMUTED(), false, 8, null));
        LinearLayout btns = new LinearLayout(getContext());
        btns.setOrientation(0);
        final int id = w.getId();
        btns.addView(pill$default(this, w.getVisible() ? "Ocultar" : "Mostrar", Ui.INSTANCE.getCARD2(), 0.0f, 0.0f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.windowRow.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.launcher.getWindows().setVisible(id, !w.getVisible());
            }
        }, 12, null));
        TextView textViewPill$default = pill$default(this, "Foco", Ui.INSTANCE.getCARD2(), 0.0f, 0.0f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.windowRow.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.launcher.getWindows().focus(id);
            }
        }, 12, null);
        LinearLayout.LayoutParams $this$windowRow_u24lambda_u2423 = new LinearLayout.LayoutParams(-2, -2);
        $this$windowRow_u24lambda_u2423.leftMargin = px(0.015f);
        Unit unit = Unit.INSTANCE;
        btns.addView(textViewPill$default, $this$windowRow_u24lambda_u2423);
        TextView textViewPill$default2 = pill$default(this, "Fechar", Ui.INSTANCE.getACCENT_DK(), 0.0f, 0.0f, new Function0<Unit>() { // from class: com.stormvr.app.applauncher.AppLauncherPane.windowRow.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppLauncherPane.this.launcher.closeWindow(id);
            }
        }, 12, null);
        LinearLayout.LayoutParams $this$windowRow_u24lambda_u2424 = new LinearLayout.LayoutParams(-2, -2);
        $this$windowRow_u24lambda_u2424.leftMargin = px(0.015f);
        Unit unit2 = Unit.INSTANCE;
        btns.addView(textViewPill$default2, $this$windowRow_u24lambda_u2424);
        LinearLayout.LayoutParams $this$windowRow_u24lambda_u2425 = new LinearLayout.LayoutParams(-2, -2);
        $this$windowRow_u24lambda_u2425.topMargin = px(0.012f);
        Unit unit3 = Unit.INSTANCE;
        box.addView(btns, $this$windowRow_u24lambda_u2425);
        return box;
    }

    /* JADX INFO: compiled from: AppLauncherPane.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/stormvr/app/applauncher/AppLauncherPane$AppAdapter;", "Landroid/widget/BaseAdapter;", "(Lcom/stormvr/app/applauncher/AppLauncherPane;)V", "items", "", "Lcom/stormvr/app/applauncher/AppEntry;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getCount", "", "getItem", "", "position", "getItemId", "", "getView", "Landroid/view/View;", "convertView", "parent", "Landroid/view/ViewGroup;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private final class AppAdapter extends BaseAdapter {
        private List<AppEntry> items = CollectionsKt.emptyList();

        public AppAdapter() {
        }

        public final List<AppEntry> getItems() {
            return this.items;
        }

        public final void setItems(List<AppEntry> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.items = list;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.items.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return this.items.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            Cell cell = convertView instanceof Cell ? (Cell) convertView : null;
            if (cell == null) {
                AppLauncherPane appLauncherPane = AppLauncherPane.this;
                Context context = AppLauncherPane.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                cell = new Cell(appLauncherPane, context);
            }
            AppEntry e = this.items.get(position);
            String packageName = e.getPackageName();
            AppEntry appEntry = AppLauncherPane.this.selected;
            cell.bind(e, Intrinsics.areEqual(packageName, appEntry != null ? appEntry.getPackageName() : null));
            return cell;
        }
    }

    /* JADX INFO: compiled from: AppLauncherPane.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/stormvr/app/applauncher/AppLauncherPane$Cell;", "Landroid/widget/LinearLayout;", "c", "Landroid/content/Context;", "(Lcom/stormvr/app/applauncher/AppLauncherPane;Landroid/content/Context;)V", "img", "Landroid/widget/ImageView;", "name", "Landroid/widget/TextView;", "bind", "", "e", "Lcom/stormvr/app/applauncher/AppEntry;", "sel", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private final class Cell extends LinearLayout {
        private final ImageView img;
        private final TextView name;
        final /* synthetic */ AppLauncherPane this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cell(AppLauncherPane this$0, Context c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.this$0 = this$0;
            this.img = new ImageView(c);
            this.name = AppLauncherPane.label$default(this.this$0, "", 0.03f, 0, false, 12, null);
            setOrientation(1);
            setGravity(1);
            setPadding(this.this$0.px(0.008f), this.this$0.px(0.016f), this.this$0.px(0.008f), this.this$0.px(0.01f));
            setLayoutParams(new AbsListView.LayoutParams(-1, this.this$0.px(0.275f)));
            this.img.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.name.setGravity(17);
            this.name.setMaxLines(2);
            this.name.setEllipsize(TextUtils.TruncateAt.END);
            addView(this.img, new LinearLayout.LayoutParams(this.this$0.px(0.135f), this.this$0.px(0.135f)));
            TextView textView = this.name;
            LinearLayout.LayoutParams $this$_init__u24lambda_u240 = new LinearLayout.LayoutParams(-1, -2);
            $this$_init__u24lambda_u240.topMargin = this.this$0.px(0.008f);
            Unit unit = Unit.INSTANCE;
            addView(textView, $this$_init__u24lambda_u240);
        }

        public final void bind(AppEntry e, boolean sel) {
            GradientDrawable gradientDrawable;
            Intrinsics.checkNotNullParameter(e, "e");
            this.img.setImageBitmap(e.getIcon());
            this.name.setText(e.getLabel());
            if (!sel) {
                GradientDrawable $this$bind_u24lambda_u242 = new GradientDrawable();
                AppLauncherPane appLauncherPane = this.this$0;
                $this$bind_u24lambda_u242.setColor(Color.argb(70, 14, 30, 46));
                $this$bind_u24lambda_u242.setCornerRadius(appLauncherPane.unit * 0.045f);
                gradientDrawable = $this$bind_u24lambda_u242;
            } else {
                GradientDrawable $this$bind_u24lambda_u241 = new GradientDrawable();
                AppLauncherPane appLauncherPane2 = this.this$0;
                $this$bind_u24lambda_u241.setColor(Ui.INSTANCE.getCARD2());
                $this$bind_u24lambda_u241.setCornerRadius(appLauncherPane2.unit * 0.045f);
                $this$bind_u24lambda_u241.setStroke(RangesKt.coerceAtLeast(appLauncherPane2.px(0.006f), 2), Ui.INSTANCE.getACCENT());
                gradientDrawable = $this$bind_u24lambda_u241;
            }
            setBackground(gradientDrawable);
        }
    }
}
