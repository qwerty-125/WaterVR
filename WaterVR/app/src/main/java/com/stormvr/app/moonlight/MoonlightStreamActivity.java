package com.stormvr.app.moonlight;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.limelight.nvstream.NvConnection;
import com.limelight.nvstream.http.NvApp;
import com.stormvr.app.GamepadMapActivity;
import com.stormvr.app.Prefs;
import com.stormvr.app.Ui;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MoonlightStreamActivity.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u001eH\u0014J\u0018\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0016J\b\u0010'\u001a\u00020\u001eH\u0016J\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u000bH\u0016J\b\u0010*\u001a\u00020\u001eH\u0002J(\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020%H\u0016J\u0010\u00101\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u00102\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020-H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/stormvr/app/moonlight/MoonlightStreamActivity;", "Landroid/app/Activity;", "Landroid/view/SurfaceHolder$Callback;", "Lcom/stormvr/app/moonlight/MoonlightSession$Events;", "()V", "ended", "", "mouse", "Lcom/stormvr/app/moonlight/MoonMouse;", "mouseNames", "", "", "[Ljava/lang/String;", "msg", "Landroid/widget/TextView;", "pad", "Lcom/stormvr/app/moonlight/MoonPad;", "session", "Lcom/stormvr/app/moonlight/MoonlightSession;", "started", "store", "Lcom/stormvr/app/moonlight/MoonlightStore;", "surface", "Landroid/view/SurfaceView;", "dispatchGenericMotionEvent", "ev", "Landroid/view/MotionEvent;", "dispatchKeyEvent", "Landroid/view/KeyEvent;", "endSession", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onEnded", "errorCode", "", "message", "onStarted", "onStatus", "text", "showMenu", "surfaceChanged", "holder", "Landroid/view/SurfaceHolder;", "format", "width", "height", "surfaceCreated", "surfaceDestroyed", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MoonlightStreamActivity extends Activity implements SurfaceHolder.Callback, MoonlightSession.Events {
    private boolean ended;
    private MoonMouse mouse;
    private final String[] mouseNames = {"Mouse: ABSOLUTO (o dedo é o cursor)", "Mouse: TOUCHPAD (arrastar move o cursor)", "Mouse: TOQUE nativo (multitoque no PC)"};
    private TextView msg;
    private MoonPad pad;
    private final Runnable padLost = () -> {
        if (this.pad != null) {
            this.pad.releaseAll();
        }
    };
    private MoonlightSession session;
    private boolean started;
    private MoonlightStore store;
    private SurfaceView surface;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(128);
        this.store = new MoonlightStore(this);
        MoonlightStore moonlightStore = this.store;
        TextView textView = null;
        if (moonlightStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
            moonlightStore = null;
        }
        this.mouse = new MoonMouse(moonlightStore, new Function0<NvConnection>() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity.onCreate.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final NvConnection invoke() {
                MoonlightSession moonlightSession = MoonlightStreamActivity.this.session;
                if (moonlightSession != null) {
                    return moonlightSession.connection();
                }
                return null;
            }
        }, new AnonymousClass2());
        Function0<NvConnection> function0 = new Function0<NvConnection>() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity.onCreate.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final NvConnection invoke() {
                MoonlightSession moonlightSession = MoonlightStreamActivity.this.session;
                if (moonlightSession != null) {
                    return moonlightSession.connection();
                }
                return null;
            }
        };
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        MoonlightStore moonlightStore2 = this.store;
        if (moonlightStore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
            moonlightStore2 = null;
        }
        com.stormvr.app.GamepadMap.INSTANCE.addLost(this.padLost);
        this.pad = new MoonPad(function0, anonymousClass4, moonlightStore2.padToPc(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity.onCreate.5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean on) {
                MoonlightStore moonlightStore3 = MoonlightStreamActivity.this.store;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("store");
                    moonlightStore3 = null;
                }
                moonlightStore3.setPadToPc(on);
            }
        });
        setRequestedOrientation(new Prefs(this).getOrientation() == 1 ? 0 : 8);
        getWindow().getDecorView().setSystemUiVisibility(5638);
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(-16777216);
        this.surface = new SurfaceView(this);
        SurfaceView surfaceView = this.surface;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surface");
            surfaceView = null;
        }
        surfaceView.getHolder().addCallback(this);
        SurfaceView surfaceView2 = this.surface;
        if (surfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surface");
            surfaceView2 = null;
        }
        surfaceView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MoonlightStreamActivity.onCreate$lambda$1(MoonlightStreamActivity.this, view, motionEvent);
            }
        });
        SurfaceView surfaceView3 = this.surface;
        if (surfaceView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surface");
            surfaceView3 = null;
        }
        root.addView(surfaceView3, new FrameLayout.LayoutParams(-1, -1));
        root.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                MoonlightStreamActivity.onCreate$lambda$2(MoonlightStreamActivity.this, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        TextView $this$onCreate_u24lambda_u243 = new TextView(this);
        $this$onCreate_u24lambda_u243.setTextColor(-1);
        $this$onCreate_u24lambda_u243.setTextSize(16.0f);
        $this$onCreate_u24lambda_u243.setGravity(17);
        $this$onCreate_u24lambda_u243.setText("Conectando...");
        this.msg = $this$onCreate_u24lambda_u243;
        TextView textView2 = this.msg;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msg");
        } else {
            textView = textView2;
        }
        root.addView(textView, new FrameLayout.LayoutParams(-1, -2, 17));
        TextView $this$onCreate_u24lambda_u245 = new TextView(this);
        $this$onCreate_u24lambda_u245.setText("■");
        $this$onCreate_u24lambda_u245.setTextColor(-1);
        $this$onCreate_u24lambda_u245.setTextSize(18.0f);
        $this$onCreate_u24lambda_u245.setGravity(17);
        $this$onCreate_u24lambda_u245.setBackground(Ui.INSTANCE.round(Color.argb(150, 25, 72, 120), 22, this, Ui.INSTANCE.getACCENT()));
        $this$onCreate_u24lambda_u245.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoonlightStreamActivity.onCreate$lambda$5$lambda$4(MoonlightStreamActivity.this, view);
            }
        });
        int sz = (int) (getResources().getDisplayMetrics().density * 44);
        FrameLayout.LayoutParams $this$onCreate_u24lambda_u246 = new FrameLayout.LayoutParams(sz, sz, 8388661);
        $this$onCreate_u24lambda_u246.setMargins(0, sz / 3, sz / 3, 0);
        Unit unit = Unit.INSTANCE;
        root.addView($this$onCreate_u24lambda_u245, $this$onCreate_u24lambda_u246);
        setContentView(root);
    }

    /* JADX INFO: renamed from: com.stormvr.app.moonlight.MoonlightStreamActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: MoonlightStreamActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class AnonymousClass2 implements Function1<String, Unit> {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(MoonlightStreamActivity this$0, String t) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(t, "$t");
            Toast.makeText(this$0, t, 1).show();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final String t) {
            Intrinsics.checkNotNullParameter(t, "t");
            MoonlightStreamActivity moonlightStreamActivity = MoonlightStreamActivity.this;
            final MoonlightStreamActivity moonlightStreamActivity2 = MoonlightStreamActivity.this;
            moonlightStreamActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$onCreate$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightStreamActivity.AnonymousClass2.invoke$lambda$0(moonlightStreamActivity2, t);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.stormvr.app.moonlight.MoonlightStreamActivity$onCreate$4, reason: invalid class name */
    /* JADX INFO: compiled from: MoonlightStreamActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class AnonymousClass4 implements Function1<String, Unit> {
        AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(MoonlightStreamActivity this$0, String t) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(t, "$t");
            Toast.makeText(this$0, t, 0).show();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final String t) {
            Intrinsics.checkNotNullParameter(t, "t");
            MoonlightStreamActivity moonlightStreamActivity = MoonlightStreamActivity.this;
            final MoonlightStreamActivity moonlightStreamActivity2 = MoonlightStreamActivity.this;
            moonlightStreamActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$onCreate$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MoonlightStreamActivity.AnonymousClass4.invoke$lambda$0(moonlightStreamActivity2, t);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$1(MoonlightStreamActivity this$0, View v, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MoonMouse moonMouse = this$0.mouse;
        if (moonMouse == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mouse");
            moonMouse = null;
        }
        Intrinsics.checkNotNull(v);
        Intrinsics.checkNotNull(ev);
        return moonMouse.onTouch(v, ev);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(MoonlightStreamActivity this$0, View view, int l, int t, int r, int b, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MoonlightStore st0 = new MoonlightStore(this$0);
        int cw = r - l;
        int ch = b - t;
        if (cw > 0 && ch > 0) {
            int w = cw;
            int h = ch;
            if (!st0.fill()) {
                float ar = (float) st0.width() / st0.height();
                if ((float) cw / ch > ar) {
                    w = (int) (ch * ar);
                } else {
                    h = (int) (cw / ar);
                }
            }
            SurfaceView surfaceView = this$0.surface;
            SurfaceView surfaceView2 = null;
            if (surfaceView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surface");
                surfaceView = null;
            }
            ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) layoutParams;
            if (lp.width != w || lp.height != h) {
                lp.width = w;
                lp.height = h;
                lp.gravity = 17;
                SurfaceView surfaceView3 = this$0.surface;
                if (surfaceView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("surface");
                } else {
                    surfaceView2 = surfaceView3;
                }
                surfaceView2.setLayoutParams(lp);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5$lambda$4(MoonlightStreamActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showMenu();
    }

    private final void showMenu() {
        String[] items = new String[5];
        items[0] = "■ Encerrar sessão (fecha o app no PC)";
        items[1] = "⏏ Só sair (o PC continua rodando)";
        String[] strArr = this.mouseNames;
        MoonlightStore moonlightStore = this.store;
        if (moonlightStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
            moonlightStore = null;
        }
        items[2] = strArr[RangesKt.coerceIn(moonlightStore.mouseMode(), 0, 2)] + " — trocar";
        MoonPad moonPad = this.pad;
        if (moonPad == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            moonPad = null;
        }
        items[3] = "Gamepad → PC: " + (moonPad.getEnabled() ? "LIGADO" : "desligado") + "  (Start + Select alterna)";
        items[4] = "Mapear gamepad…";
        new AlertDialog.Builder(this).setTitle("Moonlight").setItems(items, new DialogInterface.OnClickListener() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MoonlightStreamActivity.showMenu$lambda$7(MoonlightStreamActivity.this, dialogInterface, i);
            }
        }).setNegativeButton("Fechar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMenu$lambda$7(MoonlightStreamActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        switch (i) {
            case 0:
                this$0.endSession();
                break;
            case 1:
                this$0.finish();
                break;
            case 2:
                MoonlightStore moonlightStore = this$0.store;
                MoonlightStore moonlightStore2 = null;
                if (moonlightStore == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("store");
                    moonlightStore = null;
                }
                MoonlightStore moonlightStore3 = this$0.store;
                if (moonlightStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("store");
                    moonlightStore3 = null;
                }
                moonlightStore.setMouseMode((moonlightStore3.mouseMode() + 1) % 3);
                MoonlightStreamActivity moonlightStreamActivity = this$0;
                String[] strArr = this$0.mouseNames;
                MoonlightStore moonlightStore4 = this$0.store;
                if (moonlightStore4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("store");
                } else {
                    moonlightStore2 = moonlightStore4;
                }
                Toast.makeText(moonlightStreamActivity, strArr[moonlightStore2.mouseMode()], 0).show();
                break;
            case 4:
                this$0.startActivity(new Intent(this$0, (Class<?>) GamepadMapActivity.class));
                break;
        }
    }

    private final void endSession() {
        MoonlightSession s = this.session;
        if (s == null) {
            finish();
            return;
        }
        MoonlightStore moonlightStore = null;
        this.session = null;
        this.ended = true;
        TextView textView = this.msg;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msg");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.msg;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msg");
            textView2 = null;
        }
        textView2.setText("Encerrando a sessão no PC...");
        MoonlightStore moonlightStore2 = this.store;
        if (moonlightStore2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
        } else {
            moonlightStore = moonlightStore2;
        }
        s.endSession(moonlightStore, new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightStreamActivity.endSession$lambda$8(MoonlightStreamActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endSession$lambda$8(MoonlightStreamActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        MoonPad moonPad = this.pad;
        if (moonPad == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            moonPad = null;
        }
        if (moonPad.key(ev)) {
            return true;
        }
        return super.dispatchKeyEvent(ev);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        MoonPad moonPad = this.pad;
        if (moonPad == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            moonPad = null;
        }
        if (moonPad.motion(ev)) {
            return true;
        }
        return super.dispatchGenericMotionEvent(ev);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.started) {
            return;
        }
        this.started = true;
        String ip = getIntent().getStringExtra("ip");
        if (ip == null) {
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("appName");
        if (stringExtra == null) {
            stringExtra = "Desktop";
        }
        String stringExtra2 = getIntent().getStringExtra("appUuid");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        NvApp app = new NvApp(stringExtra, stringExtra2, getIntent().getIntExtra("appId", 0), false);
        MoonlightStore st = this.store;
        if (st == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
            st = null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                holder.getSurface().setFrameRate(st.fps(), 1);
            }
        } catch (Throwable th) {
        }
        try {
            getWindow().setSustainedPerformanceMode(true);
        } catch (Throwable th2) {
        }
        this.session = new MoonlightSession(this, this);
        try {
            MoonlightSession moonlightSession = this.session;
            Intrinsics.checkNotNull(moonlightSession);
            moonlightSession.start(ip, app, st, holder.getSurface());
        } catch (Throwable e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            onEnded(-1, "Falha ao iniciar: " + message);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStatus$lambda$9(MoonlightStreamActivity this$0, String text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(text, "$text");
        if (this$0.ended) {
            return;
        }
        TextView textView = this$0.msg;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msg");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView3 = this$0.msg;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msg");
        } else {
            textView2 = textView3;
        }
        textView2.setText(text);
    }

    @Override // com.stormvr.app.moonlight.MoonlightSession.Events
    public void onStatus(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightStreamActivity.onStatus$lambda$9(MoonlightStreamActivity.this, text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStarted$lambda$10(MoonlightStreamActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = this$0.msg;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msg");
            textView = null;
        }
        textView.setVisibility(8);
    }

    @Override // com.stormvr.app.moonlight.MoonlightSession.Events
    public void onStarted() {
        runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightStreamActivity.onStarted$lambda$10(MoonlightStreamActivity.this);
            }
        });
    }

    @Override // com.stormvr.app.moonlight.MoonlightSession.Events
    public void onEnded(final int errorCode, final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        runOnUiThread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightStreamActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightStreamActivity.onEnded$lambda$11(MoonlightStreamActivity.this, errorCode, message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onEnded$lambda$11(MoonlightStreamActivity this$0, int $errorCode, String message) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(message, "$message");
        if (this$0.ended) {
            return;
        }
        this$0.ended = true;
        TextView textView = this$0.msg;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msg");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView3 = this$0.msg;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("msg");
        } else {
            textView2 = textView3;
        }
        textView2.setText("Transmissão encerrada" + ($errorCode != 0 ? " (erro " + $errorCode + ")" : "") + (message.length() > 0 ? "\n" + message : "") + "\n\nToque em Voltar para sair.");
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        com.stormvr.app.GamepadMap.INSTANCE.removeLost(this.padLost);
        MoonlightSession moonlightSession = this.session;
        if (moonlightSession != null) {
            moonlightSession.stop();
        }
        super.onDestroy();
    }
}
