package com.stormvr.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import kotlin.Metadata;

/* JADX INFO: compiled from: SPenActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/stormvr/app/SPenActivity;", "Landroid/app/Activity;", "()V", "ui", "Landroid/os/Handler;", "onCreate", "", "b", "Landroid/os/Bundle;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SPenActivity extends Activity {
    private final Handler ui = new Handler(Looper.getMainLooper());

    @Override // android.app.Activity
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        float d = getResources().getDisplayMetrics().density;
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        float f = 18;
        root.setPadding((int) (f * d), (int) (34 * d), (int) (f * d), (int) (28 * d));
        root.setBackgroundColor(Ui.INSTANCE.getBG());
        root.addView(Ui.INSTANCE.title(this, "S Pen como controle", "Com o WaterVR aberto, tire a S Pen do celular: o botão lateral é o trigger e mover a caneta no ar aponta. Vai para a Sala VR e para o SteamVR (3DoF/6DoF). Funciona também com o S23 Ultra como HEADSET."));
        SPenUi.addTo$default(SPenUi.INSTANCE, this, root, 0, 4, null);
        ScrollView $this$onCreate_u24lambda_u241 = new ScrollView(this);
        $this$onCreate_u24lambda_u241.addView(root);
        $this$onCreate_u24lambda_u241.setBackgroundColor(Ui.INSTANCE.getBG());
        setContentView($this$onCreate_u24lambda_u241);
    }
}
