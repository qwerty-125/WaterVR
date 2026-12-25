package com.stormvr.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ControllerPicker.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ6\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¨\u0006\u0016"}, d2 = {"Lcom/stormvr/app/ControllerPicker;", "", "()V", "build", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "big", "", "showDialog", "", "a", "Landroid/app/Activity;", "styled", "Landroid/widget/Button;", "label", "", "size", "", "selected", "onClick", "Lkotlin/Function0;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ControllerPicker {
    public static final ControllerPicker INSTANCE = new ControllerPicker();

    private ControllerPicker() {
    }

    public static /* synthetic */ LinearLayout build$default(ControllerPicker controllerPicker, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return controllerPicker.build(context, z);
    }

    public final LinearLayout build(Context ctx, boolean big) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            ControllerHub.INSTANCE.start(ctx);
        } catch (Throwable th) {
        }
        DisplayMetrics dm = ctx.getResources().getDisplayMetrics();
        float unit = Math.min(dm.widthPixels, dm.heightPixels);
        float tsz = big ? (0.034f * unit) / dm.scaledDensity : 15.0f;
        float bsz = big ? (unit * 0.03f) / dm.scaledDensity : 13.0f;
        int pad = big ? (int) (0.03f * unit) : 16;
        LinearLayout root = new LinearLayout(ctx);
        root.setOrientation(1);
        root.setPadding(pad, pad, pad, pad);
        build$rebuild(root, ctx, tsz, pad, bsz);
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$rebuild(final LinearLayout root, final Context $ctx, final float tsz, final int pad, final float bsz) {
        String mao;
        float f = tsz;
        root.removeAllViews();
        TextView $this$build_u24rebuild_u24lambda_u241 = new TextView($ctx);
        $this$build_u24rebuild_u24lambda_u241.setText("Controles disponíveis");
        int i = -1;
        $this$build_u24rebuild_u24lambda_u241.setTextColor(-1);
        $this$build_u24rebuild_u24lambda_u241.setTextSize(1.25f * f);
        $this$build_u24rebuild_u24lambda_u241.setPadding(0, 0, 0, pad / 2);
        root.addView($this$build_u24rebuild_u24lambda_u241);
        TextView $this$build_u24rebuild_u24lambda_u242 = new TextView($ctx);
        $this$build_u24rebuild_u24lambda_u242.setText("Escolha qual é o DIREITO e qual é o ESQUERDO. Fica salvo e vale sempre que o controle reconectar (e vai para o SteamVR).");
        int i2 = 255;
        $this$build_u24rebuild_u24lambda_u242.setTextColor(Color.rgb(137, 201, 255));
        $this$build_u24rebuild_u24lambda_u242.setTextSize(0.8f * f);
        $this$build_u24rebuild_u24lambda_u242.setPadding(0, 0, 0, pad / 2);
        root.addView($this$build_u24rebuild_u24lambda_u242);
        List<Triple<String, String, Integer>> listKnown = ControllerHub.INSTANCE.known();
        if (listKnown.isEmpty()) {
            TextView $this$build_u24rebuild_u24lambda_u243 = new TextView($ctx);
            $this$build_u24rebuild_u24lambda_u243.setText("Nenhum controle visto ainda. Ligue os controles e toque em Atualizar.");
            $this$build_u24rebuild_u24lambda_u243.setTextColor(-1);
            $this$build_u24rebuild_u24lambda_u243.setTextSize(f);
            root.addView($this$build_u24rebuild_u24lambda_u243);
        }
        for (Triple<String, String, Integer> triple : listKnown) {
            final String key = triple.component1();
            String desc = triple.component2();
            int slot = triple.component3().intValue();
            TextView $this$build_u24rebuild_u24lambda_u244 = new TextView($ctx);
            switch (slot) {
                case 0:
                    mao = "●  DIREITO";
                    break;
                case 1:
                    mao = "●  ESQUERDO";
                    break;
                default:
                    mao = "○  automático";
                    break;
            }
            $this$build_u24rebuild_u24lambda_u244.setText(mao + "    " + (desc.length() > 0 ? desc : key));
            $this$build_u24rebuild_u24lambda_u244.setTextColor(slot >= 0 ? Color.rgb(95, 174, 255) : i);
            $this$build_u24rebuild_u24lambda_u244.setTextSize(f);
            $this$build_u24rebuild_u24lambda_u244.setPadding(0, pad / 2, 0, pad / 4);
            root.addView($this$build_u24rebuild_u24lambda_u244);
            LinearLayout linearLayout = new LinearLayout($ctx);
            LinearLayout $this$build_u24rebuild_u24lambda_u246 = linearLayout;
            $this$build_u24rebuild_u24lambda_u246.setOrientation(0);
            int i3 = 3;
            Pair[] pairArr = {TuplesKt.to("É o DIREITO", 0), TuplesKt.to("É o ESQUERDO", 1), TuplesKt.to("Automático", Integer.valueOf(i))};
            int i4 = 0;
            while (i4 < i3) {
                Pair pair = pairArr[i4];
                String lab = (String) pair.component1();
                final int v = ((Number) pair.component2()).intValue();
                int i5 = i4;
                LinearLayout $this$build_u24rebuild_u24lambda_u247 = $this$build_u24rebuild_u24lambda_u246;
                Button buttonStyled = INSTANCE.styled($ctx, lab, bsz, slot == v, new Function0<Unit>() { // from class: com.stormvr.app.ControllerPicker$build$rebuild$5$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ControllerHub.INSTANCE.setPin(key, v);
                        ControllerPicker.build$rebuild(root, $ctx, tsz, pad, bsz);
                    }
                });
                LinearLayout.LayoutParams $this$build_u24rebuild_u24lambda_u246_u24lambda_u245 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                $this$build_u24rebuild_u24lambda_u246_u24lambda_u245.setMargins(4, 4, 4, 4);
                Unit unit = Unit.INSTANCE;
                $this$build_u24rebuild_u24lambda_u247.addView(buttonStyled, $this$build_u24rebuild_u24lambda_u246_u24lambda_u245);
                i4 = i5 + 1;
                $this$build_u24rebuild_u24lambda_u246 = $this$build_u24rebuild_u24lambda_u247;
                i3 = i3;
                linearLayout = linearLayout;
                pairArr = pairArr;
                slot = slot;
            }
            root.addView(linearLayout);
            f = tsz;
            i = -1;
            i2 = 255;
        }
        LinearLayout $this$build_u24rebuild_u24lambda_u249 = new LinearLayout($ctx);
        $this$build_u24rebuild_u24lambda_u249.setOrientation(0);
        $this$build_u24rebuild_u24lambda_u249.setPadding(0, pad / 2, 0, 0);
        Button buttonStyled2 = INSTANCE.styled($ctx, "↻ Atualizar", bsz, false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerPicker$build$rebuild$6$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerPicker.build$rebuild(root, $ctx, tsz, pad, bsz);
            }
        });
        LinearLayout.LayoutParams $this$build_u24rebuild_u24lambda_u249_u24lambda_u247 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$build_u24rebuild_u24lambda_u249_u24lambda_u247.setMargins(4, 4, 4, 4);
        Unit unit2 = Unit.INSTANCE;
        $this$build_u24rebuild_u24lambda_u249.addView(buttonStyled2, $this$build_u24rebuild_u24lambda_u249_u24lambda_u247);
        Button buttonStyled3 = INSTANCE.styled($ctx, "Esquecer escolhas", bsz, false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerPicker$build$rebuild$6$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerHub.INSTANCE.clearPins();
                ControllerPicker.build$rebuild(root, $ctx, tsz, pad, bsz);
            }
        });
        LinearLayout.LayoutParams $this$build_u24rebuild_u24lambda_u249_u24lambda_u248 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$build_u24rebuild_u24lambda_u249_u24lambda_u248.setMargins(4, 4, 4, 4);
        Unit unit3 = Unit.INSTANCE;
        $this$build_u24rebuild_u24lambda_u249.addView(buttonStyled3, $this$build_u24rebuild_u24lambda_u249_u24lambda_u248);
        root.addView($this$build_u24rebuild_u24lambda_u249);
    }

    private final Button styled(Context ctx, String label, float size, boolean selected, final Function0<Unit> onClick) {
        Button $this$styled_u24lambda_u2412 = new Button(ctx);
        $this$styled_u24lambda_u2412.setText(label);
        $this$styled_u24lambda_u2412.setAllCaps(false);
        $this$styled_u24lambda_u2412.setTextSize(size);
        $this$styled_u24lambda_u2412.setTextColor(-1);
        $this$styled_u24lambda_u2412.setGravity(17);
        GradientDrawable $this$styled_u24lambda_u2412_u24lambda_u2410 = new GradientDrawable();
        $this$styled_u24lambda_u2412_u24lambda_u2410.setColor(selected ? Color.rgb(35, 99, 168) : Color.argb(235, 34, 44, 52));
        $this$styled_u24lambda_u2412_u24lambda_u2410.setCornerRadius(28.0f);
        $this$styled_u24lambda_u2412_u24lambda_u2410.setStroke(2, Color.argb(160, 0, 119, 247));
        $this$styled_u24lambda_u2412.setBackground($this$styled_u24lambda_u2412_u24lambda_u2410);
        $this$styled_u24lambda_u2412.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.ControllerPicker$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControllerPicker.styled$lambda$12$lambda$11(onClick, view);
            }
        });
        return $this$styled_u24lambda_u2412;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void styled$lambda$12$lambda$11(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public final void showDialog(Activity a) {
        Intrinsics.checkNotNullParameter(a, "a");
        ScrollView $this$showDialog_u24lambda_u2413 = new ScrollView(a);
        $this$showDialog_u24lambda_u2413.addView(build$default(INSTANCE, a, false, 2, null));
        new AlertDialog.Builder(a).setView($this$showDialog_u24lambda_u2413).setPositiveButton("Fechar", (DialogInterface.OnClickListener) null).show();
    }
}
