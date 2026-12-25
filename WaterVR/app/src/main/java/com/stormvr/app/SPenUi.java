package com.stormvr.app;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SPenUi.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/stormvr/app/SPenUi;", "", "()V", "addTo", "", "ctx", "Landroid/content/Context;", "parent", "Landroid/widget/LinearLayout;", "labelColor", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SPenUi {
    public static final SPenUi INSTANCE = new SPenUi();

    private SPenUi() {
    }

    public static /* synthetic */ void addTo$default(SPenUi sPenUi, Context context, LinearLayout linearLayout, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        sPenUi.addTo(context, linearLayout, i);
    }

    public final void addTo(Context ctx, LinearLayout parent, int labelColor) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!SPenBridge.INSTANCE.sdkPresent()) {
            parent.addView(Ui.INSTANCE.label(ctx, SPenBridge.MISSING, 13.0f, labelColor));
            return;
        }
        TextView title = new TextView(ctx);
        title.setText("S Pen como controle (quando removida do celular)");
        title.setTextColor(labelColor);
        title.setTextSize(15.0f);
        title.setPadding(0, 18, 0, 4);
        final TextView status = new TextView(ctx);
        status.setTextColor(Color.rgb(147, 199, 255));
        status.setTextSize(12.0f);
        final Button bOn = new Button(ctx);
        bOn.setAllCaps(false);
        final Button bHand = new Button(ctx);
        bHand.setAllCaps(false);
        final Button bGain = new Button(ctx);
        bGain.setAllCaps(false);
        final Button $this$addTo_u24lambda_u245 = new Button(ctx);
        $this$addTo_u24lambda_u245.setAllCaps(false);
        Button $this$addTo_u24lambda_u246 = new Button(ctx);
        $this$addTo_u24lambda_u246.setAllCaps(false);
        $this$addTo_u24lambda_u246.setText("Recentrar a S Pen");
        bOn.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.SPenUi$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SPenUi.addTo$lambda$7(bOn, bHand, bGain, $this$addTo_u24lambda_u245, status, view);
            }
        });
        bHand.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.SPenUi$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SPenUi.addTo$lambda$8(bOn, bHand, bGain, $this$addTo_u24lambda_u245, status, view);
            }
        });
        bGain.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.SPenUi$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SPenUi.addTo$lambda$9(bOn, bHand, bGain, $this$addTo_u24lambda_u245, status, view);
            }
        });
        $this$addTo_u24lambda_u245.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.SPenUi$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SPenUi.addTo$lambda$10(bOn, bHand, bGain, $this$addTo_u24lambda_u245, status, view);
            }
        });
        $this$addTo_u24lambda_u246.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.SPenUi$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SPenUi.addTo$lambda$11(bOn, bHand, bGain, $this$addTo_u24lambda_u245, status, view);
            }
        });
        status.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.SPenUi$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SPenUi.addTo$lambda$12(bOn, bHand, bGain, $this$addTo_u24lambda_u245, status, view);
            }
        });
        for (View v : CollectionsKt.listOf(new View[]{title, bOn, bHand, bGain, $this$addTo_u24lambda_u245, $this$addTo_u24lambda_u246, status})) {
            parent.addView(v);
        }
        addTo$refresh(bOn, bHand, bGain, $this$addTo_u24lambda_u245, status);
    }

    private static final void addTo$refresh(Button bOn, Button bHand, Button bGain, Button bMode, TextView status) {
        bOn.setText(SPenBridge.INSTANCE.getEnabled() ? "S Pen como controle: LIGADA" : "S Pen como controle: desligada");
        bHand.setText("Mão da S Pen: " + new String[]{"AUTOMÁTICA (direita; esquerda se o celular-controle usar a direita)", "DIREITA", "ESQUERDA"}[SPenBridge.INSTANCE.getHandMode()]);
        String str = String.format("Sensibilidade da S Pen: %.2fx (toque para mudar)", Arrays.copyOf(new Object[]{Float.valueOf(SPenBridge.INSTANCE.getGain())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        bGain.setText(str);
        bMode.setText(SPenBridge.INSTANCE.getButtonMode() == 0 ? "Botão lateral: trigger direto" : "Botão lateral: clique = trigger, segurar = só mirar");
        status.setText(SPenBridge.INSTANCE.getStatus() + "  (eventos: botão " + SPenBridge.INSTANCE.getEvButton() + ", movimento " + SPenBridge.INSTANCE.getEvMotion() + ")" + (SPenBridge.INSTANCE.getLastError().length() > 0 ? "\n" + SPenBridge.INSTANCE.getLastError() : ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$lambda$7(Button bOn, Button bHand, Button bGain, Button bMode, TextView status, View it) {
        Intrinsics.checkNotNullParameter(bOn, "$bOn");
        Intrinsics.checkNotNullParameter(bHand, "$bHand");
        Intrinsics.checkNotNullParameter(bGain, "$bGain");
        Intrinsics.checkNotNullParameter(bMode, "$bMode");
        Intrinsics.checkNotNullParameter(status, "$status");
        SPenBridge.INSTANCE.setEnabled(!SPenBridge.INSTANCE.getEnabled());
        addTo$refresh(bOn, bHand, bGain, bMode, status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$lambda$8(Button bOn, Button bHand, Button bGain, Button bMode, TextView status, View it) {
        Intrinsics.checkNotNullParameter(bOn, "$bOn");
        Intrinsics.checkNotNullParameter(bHand, "$bHand");
        Intrinsics.checkNotNullParameter(bGain, "$bGain");
        Intrinsics.checkNotNullParameter(bMode, "$bMode");
        Intrinsics.checkNotNullParameter(status, "$status");
        SPenBridge.INSTANCE.setHandMode((SPenBridge.INSTANCE.getHandMode() + 1) % 3);
        addTo$refresh(bOn, bHand, bGain, bMode, status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$lambda$9(Button bOn, Button bHand, Button bGain, Button bMode, TextView status, View it) {
        Intrinsics.checkNotNullParameter(bOn, "$bOn");
        Intrinsics.checkNotNullParameter(bHand, "$bHand");
        Intrinsics.checkNotNullParameter(bGain, "$bGain");
        Intrinsics.checkNotNullParameter(bMode, "$bMode");
        Intrinsics.checkNotNullParameter(status, "$status");
        float g = SPenBridge.INSTANCE.getGain();
        SPenBridge.INSTANCE.setGain(g >= 3.9f ? 0.25f : 1.5f * g);
        addTo$refresh(bOn, bHand, bGain, bMode, status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$lambda$10(Button bOn, Button bHand, Button bGain, Button bMode, TextView status, View it) {
        Intrinsics.checkNotNullParameter(bOn, "$bOn");
        Intrinsics.checkNotNullParameter(bHand, "$bHand");
        Intrinsics.checkNotNullParameter(bGain, "$bGain");
        Intrinsics.checkNotNullParameter(bMode, "$bMode");
        Intrinsics.checkNotNullParameter(status, "$status");
        SPenBridge.INSTANCE.setButtonMode(1 - SPenBridge.INSTANCE.getButtonMode());
        addTo$refresh(bOn, bHand, bGain, bMode, status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$lambda$11(Button bOn, Button bHand, Button bGain, Button bMode, TextView status, View it) {
        Intrinsics.checkNotNullParameter(bOn, "$bOn");
        Intrinsics.checkNotNullParameter(bHand, "$bHand");
        Intrinsics.checkNotNullParameter(bGain, "$bGain");
        Intrinsics.checkNotNullParameter(bMode, "$bMode");
        Intrinsics.checkNotNullParameter(status, "$status");
        SPenBridge.INSTANCE.recenter();
        addTo$refresh(bOn, bHand, bGain, bMode, status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTo$lambda$12(Button bOn, Button bHand, Button bGain, Button bMode, TextView status, View it) {
        Intrinsics.checkNotNullParameter(bOn, "$bOn");
        Intrinsics.checkNotNullParameter(bHand, "$bHand");
        Intrinsics.checkNotNullParameter(bGain, "$bGain");
        Intrinsics.checkNotNullParameter(bMode, "$bMode");
        Intrinsics.checkNotNullParameter(status, "$status");
        addTo$refresh(bOn, bHand, bGain, bMode, status);
    }
}
