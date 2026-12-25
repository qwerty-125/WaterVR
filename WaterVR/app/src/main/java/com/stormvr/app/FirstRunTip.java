package com.stormvr.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Onboarding.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u000f"}, d2 = {"Lcom/stormvr/app/FirstRunTip;", "", "()V", "show", "", "a", "Landroid/app/Activity;", "frame", "Landroid/widget/FrameLayout;", "gear", "Landroid/view/View;", "onDismiss", "Lkotlin/Function0;", "showDialog", "Arrow", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FirstRunTip {
    public static final FirstRunTip INSTANCE = new FirstRunTip();

    /* JADX INFO: compiled from: Onboarding.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/stormvr/app/FirstRunTip$Arrow;", "Landroid/view/View;", "c", "Landroid/content/Context;", "(Landroid/content/Context;)V", "p", "Landroid/graphics/Paint;", "path", "Landroid/graphics/Path;", "onDraw", "", "cv", "Landroid/graphics/Canvas;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Arrow extends View {
        private final Paint p;
        private final Path path;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Arrow(Context c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            Paint $this$p_u24lambda_u240 = new Paint(1);
            $this$p_u24lambda_u240.setColor(Ui.INSTANCE.getACCENT_DK());
            $this$p_u24lambda_u240.setStyle(Paint.Style.FILL);
            this.p = $this$p_u24lambda_u240;
            this.path = new Path();
        }

        @Override // android.view.View
        protected void onDraw(Canvas cv) {
            Intrinsics.checkNotNullParameter(cv, "cv");
            this.path.reset();
            this.path.moveTo(getWidth() / 2.0f, 0.0f);
            this.path.lineTo(getWidth(), getHeight());
            this.path.lineTo(0.0f, getHeight());
            this.path.close();
            cv.drawPath(this.path, this.p);
        }
    }

    private FirstRunTip() {
    }

    public final void show(final Activity a, final FrameLayout frame, View gear, final Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(gear, "gear");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        float d = a.getResources().getDisplayMetrics().density;
        int[] fl = new int[2];
        frame.getLocationInWindow(fl);
        int[] gl = new int[2];
        gear.getLocationInWindow(gl);
        int gearCx = (gl[0] - fl[0]) + (gear.getWidth() / 2);
        int gearBottom = (gl[1] - fl[1]) + gear.getHeight();
        final FrameLayout layer = new FrameLayout(a);
        layer.setBackgroundColor(Color.argb(150, 0, 0, 0));
        layer.setClickable(true);
        View $this$show_u24lambda_u242 = new View(a);
        GradientDrawable it = Ui.INSTANCE.round(0, 24, a, Ui.INSTANCE.getACCENT());
        it.setStroke(show$dp(d, 3), Ui.INSTANCE.getACCENT());
        $this$show_u24lambda_u242.setBackground(it);
        FrameLayout.LayoutParams $this$show_u24lambda_u243 = new FrameLayout.LayoutParams(gear.getWidth() + show$dp(d, 10), gear.getHeight() + show$dp(d, 10));
        $this$show_u24lambda_u243.leftMargin = (gearCx - (gear.getWidth() / 2)) - show$dp(d, 5);
        $this$show_u24lambda_u243.topMargin = (gearBottom - gear.getHeight()) - show$dp(d, 5);
        Unit unit = Unit.INSTANCE;
        layer.addView($this$show_u24lambda_u242, $this$show_u24lambda_u243);
        int arrowW = show$dp(d, 26);
        int arrowH = show$dp(d, 14);
        Arrow arrow = new Arrow(a);
        FrameLayout.LayoutParams $this$show_u24lambda_u244 = new FrameLayout.LayoutParams(arrowW, arrowH);
        $this$show_u24lambda_u244.leftMargin = gearCx - (arrowW / 2);
        $this$show_u24lambda_u244.topMargin = gearBottom + show$dp(d, 8);
        Unit unit2 = Unit.INSTANCE;
        layer.addView(arrow, $this$show_u24lambda_u244);
        LinearLayout $this$show_u24lambda_u245 = new LinearLayout(a);
        $this$show_u24lambda_u245.setOrientation(1);
        $this$show_u24lambda_u245.setBackground(Ui.INSTANCE.round(Ui.INSTANCE.getACCENT_DK(), 20, a, Ui.INSTANCE.getACCENT()));
        $this$show_u24lambda_u245.setPadding(show$dp(d, 18), show$dp(d, 16), show$dp(d, 18), show$dp(d, 14));
        TextView $this$show_u24lambda_u246 = new TextView(a);
        $this$show_u24lambda_u246.setText("⚙  Antes de começar");
        $this$show_u24lambda_u246.setTextSize(18.0f);
        $this$show_u24lambda_u246.setTextColor(-1);
        $this$show_u24lambda_u246.setTypeface(Typeface.create("sans-serif-medium", 1));
        $this$show_u24lambda_u245.addView($this$show_u24lambda_u246);
        TextView $this$show_u24lambda_u247 = new TextView(a);
        $this$show_u24lambda_u247.setText(WelcomeText.BODY);
        $this$show_u24lambda_u247.setTextSize(14.0f);
        $this$show_u24lambda_u247.setTextColor(-1);
        $this$show_u24lambda_u247.setPadding(0, show$dp(d, 8), 0, show$dp(d, 12));
        $this$show_u24lambda_u247.setLineSpacing(0.0f, 1.1f);
        $this$show_u24lambda_u245.addView($this$show_u24lambda_u247);
        LinearLayout btns = new LinearLayout(a);
        btns.setOrientation(0);
        btns.setGravity(8388613);
        TextView $this$show_u24lambda_u2410 = new TextView(a);
        $this$show_u24lambda_u2410.setText("Entendi");
        $this$show_u24lambda_u2410.setTextSize(15.0f);
        $this$show_u24lambda_u2410.setTextColor(-1);
        $this$show_u24lambda_u2410.setPadding(show$dp(d, 18), show$dp(d, 10), show$dp(d, 18), show$dp(d, 10));
        $this$show_u24lambda_u2410.setClickable(true);
        $this$show_u24lambda_u2410.setBackground(Ui.round$default(Ui.INSTANCE, Color.argb(60, 255, 255, 255), 14, a, 0, 8, null));
        $this$show_u24lambda_u2410.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.FirstRunTip$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstRunTip.show$lambda$10$lambda$9(frame, layer, onDismiss, view);
            }
        });
        btns.addView($this$show_u24lambda_u2410);
        TextView $this$show_u24lambda_u2412 = new TextView(a);
        $this$show_u24lambda_u2412.setText("Abrir configurações");
        $this$show_u24lambda_u2412.setTextSize(15.0f);
        $this$show_u24lambda_u2412.setTextColor(-16777216);
        $this$show_u24lambda_u2412.setPadding(show$dp(d, 18), show$dp(d, 10), show$dp(d, 18), show$dp(d, 10));
        $this$show_u24lambda_u2412.setClickable(true);
        $this$show_u24lambda_u2412.setBackground(Ui.round$default(Ui.INSTANCE, -1, 14, a, 0, 8, null));
        $this$show_u24lambda_u2412.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.FirstRunTip$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstRunTip.show$lambda$12$lambda$11(a, frame, layer, onDismiss, view);
            }
        });
        LinearLayout.LayoutParams $this$show_u24lambda_u2413 = new LinearLayout.LayoutParams(-2, -2);
        $this$show_u24lambda_u2413.leftMargin = show$dp(d, 10);
        Unit unit3 = Unit.INSTANCE;
        btns.addView($this$show_u24lambda_u2412, $this$show_u24lambda_u2413);
        $this$show_u24lambda_u245.addView(btns);
        LinearLayout linearLayout = $this$show_u24lambda_u245;
        FrameLayout.LayoutParams $this$show_u24lambda_u2414 = new FrameLayout.LayoutParams(-1, -2);
        $this$show_u24lambda_u2414.leftMargin = show$dp(d, 16);
        $this$show_u24lambda_u2414.rightMargin = show$dp(d, 16);
        $this$show_u24lambda_u2414.topMargin = show$dp(d, 22) + gearBottom;
        Unit unit4 = Unit.INSTANCE;
        layer.addView(linearLayout, $this$show_u24lambda_u2414);
        frame.addView(layer, new FrameLayout.LayoutParams(-1, -1));
    }

    private static final int show$dp(float d, int v) {
        return (int) (v * d);
    }

    private static final void show$close(FrameLayout $frame, FrameLayout layer, Function0<Unit> function0) {
        $frame.removeView(layer);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$10$lambda$9(FrameLayout frame, FrameLayout layer, Function0 onDismiss, View it) {
        Intrinsics.checkNotNullParameter(frame, "$frame");
        Intrinsics.checkNotNullParameter(layer, "$layer");
        Intrinsics.checkNotNullParameter(onDismiss, "$onDismiss");
        show$close(frame, layer, onDismiss);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$12$lambda$11(Activity a, FrameLayout frame, FrameLayout layer, Function0 onDismiss, View it) {
        Intrinsics.checkNotNullParameter(a, "$a");
        Intrinsics.checkNotNullParameter(frame, "$frame");
        Intrinsics.checkNotNullParameter(layer, "$layer");
        Intrinsics.checkNotNullParameter(onDismiss, "$onDismiss");
        show$close(frame, layer, onDismiss);
        a.startActivity(new Intent(a, (Class<?>) SettingsActivity.class));
    }

    public final void showDialog(Activity a) {
        Intrinsics.checkNotNullParameter(a, "a");
        new AlertDialog.Builder(a).setTitle(WelcomeText.TITLE).setMessage("Algumas funções do WaterVR (6DoF, mãos pela câmera, Moonlight, Shizuku, S Pen, controles…) precisam ser ativadas manualmente. Toque na engrenagem ⚙ no canto da tela para ver e ligar o que você vai usar.\n\n(Você já está nas configurações: percorra as abas Headset, Sala VR, Controles, Moonlight e Desenvolvedor.)").setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
    }
}
