package com.stormvr.app.vrroom;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.stormvr.app.Ui;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SeparationCard.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¨\u0006\u0012"}, d2 = {"Lcom/stormvr/app/vrroom/SeparationCard;", "", "()V", "centerMm", "", "c", "Landroid/content/Context;", "st", "Lcom/stormvr/app/vrroom/VrState;", "screenLongMm", "show", "", "a", "Landroid/app/Activity;", "onChange", "Lkotlin/Function0;", "onClosed", "Preview", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SeparationCard {
    public static final SeparationCard INSTANCE = new SeparationCard();

    private SeparationCard() {
    }

    public final float screenLongMm(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        DisplayMetrics dm = c.getResources().getDisplayMetrics();
        return Math.max(dm.widthPixels / dm.xdpi, dm.heightPixels / dm.ydpi) * 25.4f;
    }

    public final float centerMm(Context c, VrState st) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(st, "st");
        return (screenLongMm(c) / 2.0f) + st.getSepMm();
    }

    public final void show(Activity a, final VrState st, final Function0<Unit> onChange, final Function0<Unit> onClosed) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Intrinsics.checkNotNullParameter(onClosed, "onClosed");
        final Dialog d = new Dialog(a);
        d.requestWindowFeature(1);
        final float longMm = screenLongMm(a);
        LinearLayout $this$show_u24lambda_u240 = new LinearLayout(a);
        $this$show_u24lambda_u240.setOrientation(1);
        $this$show_u24lambda_u240.setBackground(Ui.INSTANCE.soft(a, Ui.INSTANCE.getCARD(), 26));
        $this$show_u24lambda_u240.setPadding(Ui.INSTANCE.dp(a, 18), Ui.INSTANCE.dp(a, 18), Ui.INSTANCE.dp(a, 18), Ui.INSTANCE.dp(a, 14));
        TextView $this$show_u24lambda_u241 = new TextView(a);
        $this$show_u24lambda_u241.setText("📏  Distância entre as duas telas");
        $this$show_u24lambda_u241.setTextSize(19.0f);
        $this$show_u24lambda_u241.setTextColor(-1);
        $this$show_u24lambda_u241.setTypeface(Typeface.DEFAULT_BOLD);
        $this$show_u24lambda_u240.addView($this$show_u24lambda_u241);
        TextView $this$show_u24lambda_u242 = new TextView(a);
        $this$show_u24lambda_u242.setText("Cada olho vê uma metade da tela. Para a imagem ficar única e nítida, o CENTRO de cada imagem tem que ficar bem na frente da sua lente.");
        $this$show_u24lambda_u242.setTextSize(13.0f);
        $this$show_u24lambda_u242.setTextColor(Ui.INSTANCE.getMUTED());
        $this$show_u24lambda_u242.setPadding(0, Ui.INSTANCE.dp(a, 6), 0, Ui.INSTANCE.dp(a, 10));
        $this$show_u24lambda_u242.setLineSpacing(0.0f, 1.1f);
        $this$show_u24lambda_u240.addView($this$show_u24lambda_u242);
        final Preview preview = new Preview(a, longMm, st);
        $this$show_u24lambda_u240.addView(preview, new LinearLayout.LayoutParams(-1, Ui.INSTANCE.dp(a, 150)));
        final TextView $this$show_u24lambda_u243 = new TextView(a);
        $this$show_u24lambda_u243.setTextSize(22.0f);
        $this$show_u24lambda_u243.setTextColor(-1);
        $this$show_u24lambda_u243.setGravity(17);
        $this$show_u24lambda_u243.setTypeface(Typeface.DEFAULT_BOLD);
        $this$show_u24lambda_u243.setPadding(0, Ui.INSTANCE.dp(a, 8), 0, 0);
        final TextView $this$show_u24lambda_u244 = new TextView(a);
        $this$show_u24lambda_u244.setTextSize(13.0f);
        $this$show_u24lambda_u244.setTextColor(Ui.INSTANCE.getMUTED());
        $this$show_u24lambda_u244.setGravity(17);
        $this$show_u24lambda_u244.setPadding(0, Ui.INSTANCE.dp(a, 2), 0, Ui.INSTANCE.dp(a, 6));
        $this$show_u24lambda_u244.setLineSpacing(0.0f, 1.1f);
        $this$show_u24lambda_u240.addView($this$show_u24lambda_u243);
        $this$show_u24lambda_u240.addView($this$show_u24lambda_u244);
        final SeekBar bar = new SeekBar(a);
        bar.setMax(80);
        bar.setProgress(RangesKt.coerceIn((int) ((st.getSepMm() + 20.0f) * 2.0f), 0, 80));
        bar.setProgressTintList(ColorStateList.valueOf(Ui.INSTANCE.getACCENT()));
        bar.setThumbTintList(ColorStateList.valueOf(Ui.INSTANCE.getACCENT()));
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.stormvr.app.vrroom.SeparationCard$show$3$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                if (fromUser) {
                    st.setSepMm((p / 2.0f) - 20.0f);
                    SeparationCard.show$refresh(longMm, st, $this$show_u24lambda_u243, $this$show_u24lambda_u244, preview);
                    onChange.invoke();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar s) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar s) {
            }
        });
        LinearLayout $this$show_u24lambda_u246 = new LinearLayout(a);
        $this$show_u24lambda_u246.setOrientation(0);
        $this$show_u24lambda_u246.setGravity(16);
        $this$show_u24lambda_u246.addView(Ui.button$default(Ui.INSTANCE, a, "−  mais perto", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.SeparationCard.show.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SeparationCard.show$nudge(st, bar, onChange, longMm, $this$show_u24lambda_u243, $this$show_u24lambda_u244, preview, -1.0f);
            }
        }, 4, null), new LinearLayout.LayoutParams(0, -2, 1.0f));
        Button buttonButton$default = Ui.button$default(Ui.INSTANCE, a, "mais longe  +", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.SeparationCard.show.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SeparationCard.show$nudge(st, bar, onChange, longMm, $this$show_u24lambda_u243, $this$show_u24lambda_u244, preview, 1.0f);
            }
        }, 4, null);
        LinearLayout.LayoutParams $this$show_u24lambda_u247 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$show_u24lambda_u247.leftMargin = Ui.INSTANCE.dp(a, 8);
        Unit unit = Unit.INSTANCE;
        $this$show_u24lambda_u246.addView(buttonButton$default, $this$show_u24lambda_u247);
        LinearLayout.LayoutParams $this$show_u24lambda_u248 = new LinearLayout.LayoutParams(-1, -2);
        $this$show_u24lambda_u248.topMargin = Ui.INSTANCE.dp(a, 4);
        Unit unit2 = Unit.INSTANCE;
        $this$show_u24lambda_u240.addView(bar, $this$show_u24lambda_u248);
        $this$show_u24lambda_u240.addView($this$show_u24lambda_u246);
        $this$show_u24lambda_u240.addView(Ui.button$default(Ui.INSTANCE, a, "Voltar ao padrão (centro de cada metade)", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.SeparationCard.show.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                st.setSepMm(0.0f);
                bar.setProgress(40);
                SeparationCard.show$refresh(longMm, st, $this$show_u24lambda_u243, $this$show_u24lambda_u244, preview);
                onChange.invoke();
            }
        }, 4, null));
        TextView $this$show_u24lambda_u249 = new TextView(a);
        $this$show_u24lambda_u249.setText("Profundidade do 3D");
        $this$show_u24lambda_u249.setTextSize(16.0f);
        $this$show_u24lambda_u249.setTextColor(-1);
        $this$show_u24lambda_u249.setTypeface(Typeface.DEFAULT_BOLD);
        $this$show_u24lambda_u249.setPadding(0, Ui.INSTANCE.dp(a, 16), 0, 0);
        $this$show_u24lambda_u240.addView($this$show_u24lambda_u249);
        final TextView ipdTv = new TextView(a);
        ipdTv.setTextSize(13.0f);
        ipdTv.setTextColor(Ui.INSTANCE.getMUTED());
        ipdTv.setLineSpacing(0.0f, 1.1f);
        show$ipdRefresh(ipdTv, st);
        $this$show_u24lambda_u240.addView(ipdTv);
        SeekBar $this$show_u24lambda_u2411 = new SeekBar(a);
        $this$show_u24lambda_u2411.setMax(30);
        $this$show_u24lambda_u2411.setProgress(RangesKt.coerceIn((int) (st.getIpdMm() - 50.0f), 0, 30));
        $this$show_u24lambda_u2411.setProgressTintList(ColorStateList.valueOf(Ui.INSTANCE.getACCENT()));
        $this$show_u24lambda_u2411.setThumbTintList(ColorStateList.valueOf(Ui.INSTANCE.getACCENT()));
        $this$show_u24lambda_u2411.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.stormvr.app.vrroom.SeparationCard$show$10$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                if (fromUser) {
                    st.setIpdMm(p + 50.0f);
                    SeparationCard.show$ipdRefresh(ipdTv, st);
                    onChange.invoke();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar s) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar s) {
            }
        });
        $this$show_u24lambda_u240.addView($this$show_u24lambda_u2411, new LinearLayout.LayoutParams(-1, -2));
        $this$show_u24lambda_u240.addView(Ui.INSTANCE.button(a, "Pronto", true, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.SeparationCard.show.11
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                d.dismiss();
            }
        }));
        show$refresh(longMm, st, $this$show_u24lambda_u243, $this$show_u24lambda_u244, preview);
        ScrollView $this$show_u24lambda_u2412 = new ScrollView(a);
        $this$show_u24lambda_u2412.addView($this$show_u24lambda_u240);
        $this$show_u24lambda_u2412.setVerticalScrollBarEnabled(false);
        $this$show_u24lambda_u2412.setBackground(null);
        d.setContentView($this$show_u24lambda_u2412);
        d.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.stormvr.app.vrroom.SeparationCard$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SeparationCard.show$lambda$13(onClosed, dialogInterface);
            }
        });
        Window $this$show_u24lambda_u2414 = d.getWindow();
        if ($this$show_u24lambda_u2414 != null) {
            $this$show_u24lambda_u2414.setBackgroundDrawable(new ColorDrawable(0));
            DisplayMetrics dm = a.getResources().getDisplayMetrics();
            $this$show_u24lambda_u2414.setLayout((int) (Math.min(dm.widthPixels, dm.heightPixels) * 0.94f), (int) (dm.heightPixels * 0.92f));
        }
        d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$refresh(float longMm, VrState $st, TextView value, TextView hint, Preview preview) {
        CharSequence charSequence;
        float c = (longMm / 2.0f) + $st.getSepMm();
        String str = String.format("%.1f mm", Arrays.copyOf(new Object[]{Float.valueOf(c)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        value.setText(str);
        if ($st.getSepMm() >= -0.5f) {
            charSequence = $st.getSepMm() > 0.5f ? "Imagens mais LONGE uma da outra que o padrão. Se você precisa forçar os olhos para dentro, diminua." : "Padrão: centros das imagens no meio de cada metade da tela. Teste assim primeiro.";
        } else {
            charSequence = "Imagens mais PERTO uma da outra que o padrão. Se a imagem parece dupla ou cortada nas laterais, aumente.";
        }
        hint.setText(charSequence);
        preview.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$nudge(VrState $st, SeekBar bar, Function0<Unit> function0, float longMm, TextView value, TextView hint, Preview preview, float delta) {
        $st.setSepMm(RangesKt.coerceIn($st.getSepMm() + delta, -20.0f, 20.0f));
        bar.setProgress(RangesKt.coerceIn((int) (($st.getSepMm() + 20.0f) * 2.0f), 0, 80));
        show$refresh(longMm, $st, value, hint, preview);
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$ipdRefresh(TextView ipdTv, VrState $st) {
        ipdTv.setText("Distância entre os olhos: " + ((int) $st.getIpdMm()) + " mm — só mexa se o 3D parecer exagerado ou achatado (o comum é 62 a 66 mm).");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$13(Function0 onClosed, DialogInterface it) {
        Intrinsics.checkNotNullParameter(onClosed, "$onClosed");
        onClosed.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SeparationCard.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/stormvr/app/vrroom/SeparationCard$Preview;", "Landroid/view/View;", "c", "Landroid/content/Context;", "longMm", "", "st", "Lcom/stormvr/app/vrroom/VrState;", "(Landroid/content/Context;FLcom/stormvr/app/vrroom/VrState;)V", "dm", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "p", "Landroid/graphics/Paint;", "onDraw", "", "cv", "Landroid/graphics/Canvas;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class Preview extends View {
        private final DisplayMetrics dm;
        private final float longMm;
        private final Paint p;
        private final VrState st;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Preview(Context c, float longMm, VrState st) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(st, "st");
            this.longMm = longMm;
            this.st = st;
            this.p = new Paint(1);
            this.dm = c.getResources().getDisplayMetrics();
        }

        @Override // android.view.View
        protected void onDraw(Canvas cv) {
            Intrinsics.checkNotNullParameter(cv, "cv");
            float w = getWidth();
            float h = getHeight();
            float shortMm = Math.min(this.dm.widthPixels / this.dm.xdpi, this.dm.heightPixels / this.dm.ydpi) * 25.4f;
            Ui ui = Ui.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float pad = ui.dp(context, 6);
            float f = 2;
            float pw = w - (pad * f);
            float ph = Math.min(h - (pad * f), (pw * shortMm) / this.longMm);
            float top = (h - ph) / 2.0f;
            RectF body = new RectF(pad, top, pad + pw, top + ph);
            this.p.setStyle(Paint.Style.FILL);
            this.p.setColor(Color.rgb(24, 24, 28));
            Ui ui2 = Ui.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            float fDp = ui2.dp(context2, 14);
            Ui ui3 = Ui.INSTANCE;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            cv.drawRoundRect(body, fDp, ui3.dp(context3, 14), this.p);
            this.p.setStyle(Paint.Style.STROKE);
            Paint paint = this.p;
            Ui ui4 = Ui.INSTANCE;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            paint.setStrokeWidth(ui4.dp(context4, 2));
            this.p.setColor(Color.argb(90, 255, 255, 255));
            Ui ui5 = Ui.INSTANCE;
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            float fDp2 = ui5.dp(context5, 14);
            Ui ui6 = Ui.INSTANCE;
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            cv.drawRoundRect(body, fDp2, ui6.dp(context6, 14), this.p);
            float pxPerMm = pw / this.longMm;
            float midX = body.centerX();
            float cy = body.centerY();
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setColor(Color.argb(120, 255, 255, 255));
            this.p.setPathEffect(new DashPathEffect(new float[]{10.0f, 8.0f}, 0.0f));
            float f2 = body.top + 6.0f;
            float left = body.bottom - 6.0f;
            cv.drawLine(midX, f2, midX, left, this.p);
            this.p.setPathEffect(null);
            float half = pw / 4.0f;
            float off = (this.st.getSepMm() / 2.0f) * pxPerMm;
            float lx0 = body.left + half;
            float rx0 = body.right - half;
            float lx = lx0 - off;
            float rx = rx0 + off;
            Ui ui7 = Ui.INSTANCE;
            Context context7 = getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            float imgW = (pw / 2.0f) - ui7.dp(context7, 10);
            Ui ui8 = Ui.INSTANCE;
            Context context8 = getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            float imgH = ph - ui8.dp(context8, 16);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeWidth(2.0f);
            this.p.setColor(Color.argb(170, 0, 119, 247));
            cv.drawRoundRect(new RectF(lx - (imgW / f), cy - (imgH / f), (imgW / f) + lx, (imgH / f) + cy), 12.0f, 12.0f, this.p);
            cv.drawRoundRect(new RectF(rx - (imgW / f), cy - (imgH / f), (imgW / f) + rx, (imgH / f) + cy), 12.0f, 12.0f, this.p);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeWidth(2.0f);
            this.p.setColor(Color.argb(150, 255, 255, 255));
            cv.drawCircle(lx0, cy, 10.0f, this.p);
            cv.drawCircle(rx0, cy, 10.0f, this.p);
            this.p.setStyle(Paint.Style.FILL);
            this.p.setColor(Ui.INSTANCE.getACCENT());
            cv.drawCircle(lx, cy, 7.0f, this.p);
            cv.drawCircle(rx, cy, 7.0f, this.p);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeWidth(3.0f);
            this.p.setColor(Color.argb(230, 255, 255, 255));
            cv.drawLine(lx + 10.0f, cy, rx - 10.0f, cy, this.p);
            this.p.setStyle(Paint.Style.FILL);
            this.p.setTextAlign(Paint.Align.CENTER);
            Paint paint2 = this.p;
            Ui ui9 = Ui.INSTANCE;
            Context context9 = getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
            paint2.setTextSize(ui9.dp(context9, 11));
            this.p.setColor(Color.argb(200, 255, 255, 255));
            float f3 = body.top;
            Ui ui10 = Ui.INSTANCE;
            Context context10 = getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
            cv.drawText("esq.", lx, f3 + ui10.dp(context10, 14), this.p);
            float f4 = body.top;
            Ui ui11 = Ui.INSTANCE;
            Context context11 = getContext();
            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
            cv.drawText("dir.", rx, f4 + ui11.dp(context11, 14), this.p);
        }
    }
}
