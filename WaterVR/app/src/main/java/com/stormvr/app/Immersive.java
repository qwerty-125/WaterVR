package com.stormvr.app;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Immersive.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/stormvr/app/Immersive;", "", "()V", "apply", "", "a", "Landroid/app/Activity;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Immersive {
    public static final Immersive INSTANCE = new Immersive();

    private Immersive() {
    }

    public final void apply(Activity a) {
        Intrinsics.checkNotNullParameter(a, "a");
        Window w = a.getWindow();
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams lp = w.getAttributes();
            lp.layoutInDisplayCutoutMode = Build.VERSION.SDK_INT >= 30 ? 3 : 1;
            w.setAttributes(lp);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            w.setDecorFitsSystemWindows(false);
            WindowInsetsController it = w.getInsetsController();
            if (it != null) {
                it.hide(WindowInsets.Type.systemBars());
                it.setSystemBarsBehavior(2);
            }
        }
        w.getDecorView().setSystemUiVisibility(5894);
    }
}
