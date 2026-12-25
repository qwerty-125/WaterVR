package com.stormvr.app.applauncher;

import android.os.Bundle;
import android.widget.FrameLayout;
import com.stormvr.app.StormActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppLauncherActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\t\u001a\u00020\u0006H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/stormvr/app/applauncher/AppLauncherActivity;", "Lcom/stormvr/app/StormActivity;", "()V", "launcher", "Lcom/stormvr/app/applauncher/AppLauncher;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppLauncherActivity extends StormActivity {
    private AppLauncher launcher;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppLauncher l = new AppLauncher(this);
        this.launcher = l;
        FrameLayout root = new FrameLayout(this);
        int top = (int) (28 * getResources().getDisplayMetrics().density);
        root.setPadding(0, top, 0, 0);
        root.addView(new AppLauncherPane(this, l, false, 4, null), new FrameLayout.LayoutParams(-1, -1));
        setContentView(root);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        AppLauncher appLauncher = this.launcher;
        if (appLauncher != null) {
            appLauncher.release();
        }
        this.launcher = null;
        super.onDestroy();
    }
}
