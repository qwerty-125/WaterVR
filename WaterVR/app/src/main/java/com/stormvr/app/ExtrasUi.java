package com.stormvr.app;

import android.content.Context;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ExtrasUi.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/stormvr/app/ExtrasUi;", "", "()V", "build", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ExtrasUi {
    public static final ExtrasUi INSTANCE = new ExtrasUi();

    private ExtrasUi() {
    }

    public final LinearLayout build(Context ctx) {
        boolean hasBaroValor;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final Prefs p = new Prefs(ctx);
        LinearLayout card = Ui.INSTANCE.section(ctx, "🧍", "3DoF avançado", "Só valem no 3DoF (no 6DoF a posição é medida de verdade). Cada opção liga e desliga sozinha.");
        card.addView(build$sw(ctx, "Inclinar a cabeça anda para o lado", p.getLeanOn(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.ExtrasUi.build.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                p.setLeanOn(it);
            }
        }));
        card.addView(build$bar(ctx, new Function1<Integer, String>() { // from class: com.stormvr.app.ExtrasUi.build.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int it) {
                return "Quanto anda ao inclinar (até 30°): " + it + " cm";
            }
        }, 60, p.getLeanCm(), new Function1<Integer, Unit>() { // from class: com.stormvr.app.ExtrasUi.build.3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int it) {
                p.setLeanCm(RangesKt.coerceAtLeast(it, 2));
            }
        }));
        try {
            hasBaroValor = new HeadExtras(ctx).hasBarometer();
        } catch (Throwable th) {
            hasBaroValor = false;
        }
        final boolean hasBaro = hasBaroValor;
        card.addView(build$sw(ctx, hasBaro ? "Barômetro: detectar agachar e levantar" : "Barômetro (este aparelho não tem)", p.getBaroOn() && hasBaro, new Function1<Boolean, Unit>() { // from class: com.stormvr.app.ExtrasUi.build.4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                p.setBaroOn(it && hasBaro);
            }
        }));
        card.addView(build$bar(ctx, new Function1<Integer, String>() { // from class: com.stormvr.app.ExtrasUi.build.5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int it) {
                String str = String.format("Sensibilidade do barômetro: %.1f ×", Arrays.copyOf(new Object[]{Float.valueOf((it / 10.0f) + 0.3f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
        }, 27, RangesKt.coerceIn((int) ((p.getBaroGain() - 0.3f) * 10.0f), 0, 27), new Function1<Integer, Unit>() { // from class: com.stormvr.app.ExtrasUi.build.6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int it) {
                p.setBaroGain((it / 10.0f) + 0.3f);
            }
        }));
        card.addView(Ui.INSTANCE.label(ctx, "Dica: fique de pé, recentre (botão Centrar) e então agache. Se descer pouco, aumente a sensibilidade.", 12.0f, Ui.INSTANCE.getMUTED()));
        card.addView(build$sw(ctx, "Enviar a inclinação e o barômetro ao SteamVR", p.getExtrasToSteam(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.ExtrasUi.build.7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                p.setExtrasToSteam(it);
            }
        }));
        card.addView(build$sw(ctx, "StormSaber: cabeça fixa (ignorar o 3DoF)", p.getSaberLookFixed(), new Function1<Boolean, Unit>() { // from class: com.stormvr.app.ExtrasUi.build.8
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                p.setSaberLookFixed(it);
            }
        }));
        card.addView(Ui.INSTANCE.label(ctx, "Cabeça fixa deixa a tela do StormSaber parada à sua frente enquanto você joga. Padrão: desligado.", 12.0f, Ui.INSTANCE.getMUTED()));
        return card;
    }

    private static final Switch build$sw(Context $ctx, String text, boolean on, final Function1<? super Boolean, Unit> function1) {
        Switch $this$build_u24sw_u24lambda_u241 = new Switch($ctx);
        $this$build_u24sw_u24lambda_u241.setText(text);
        $this$build_u24sw_u24lambda_u241.setTextColor(-1);
        $this$build_u24sw_u24lambda_u241.setTextSize(15.0f);
        $this$build_u24sw_u24lambda_u241.setChecked(on);
        $this$build_u24sw_u24lambda_u241.setPadding(0, Ui.INSTANCE.dp($ctx, 10), 0, Ui.INSTANCE.dp($ctx, 4));
        $this$build_u24sw_u24lambda_u241.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.ExtrasUi$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ExtrasUi.build$sw$lambda$1$lambda$0(function1, compoundButton, z);
            }
        });
        return $this$build_u24sw_u24lambda_u241;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$sw$lambda$1$lambda$0(Function1 set, CompoundButton compoundButton, boolean v) {
        Intrinsics.checkNotNullParameter(set, "$set");
        set.invoke(Boolean.valueOf(v));
    }

    private static final LinearLayout build$bar(Context $ctx, final Function1<? super Integer, String> function1, int max, int cur, final Function1<? super Integer, Unit> function2) {
        LinearLayout box = new LinearLayout($ctx);
        box.setOrientation(1);
        final TextView $this$build_u24bar_u24lambda_u243 = new TextView($ctx);
        $this$build_u24bar_u24lambda_u243.setTextColor(Ui.INSTANCE.getMUTED());
        $this$build_u24bar_u24lambda_u243.setTextSize(13.0f);
        $this$build_u24bar_u24lambda_u243.setText(function1.invoke(Integer.valueOf(cur)));
        box.addView($this$build_u24bar_u24lambda_u243);
        SeekBar $this$build_u24bar_u24lambda_u244 = new SeekBar($ctx);
        $this$build_u24bar_u24lambda_u244.setMax(max);
        $this$build_u24bar_u24lambda_u244.setProgress(cur);
        $this$build_u24bar_u24lambda_u244.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.stormvr.app.ExtrasUi$build$bar$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb, int v, boolean fromUser) {
                $this$build_u24bar_u24lambda_u243.setText(function1.invoke(Integer.valueOf(v)));
                if (fromUser) {
                    function2.invoke(Integer.valueOf(v));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb) {
            }
        });
        box.addView($this$build_u24bar_u24lambda_u244);
        return box;
    }
}
