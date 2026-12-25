package com.stormvr.app;

import android.app.Activity;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StormActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/stormvr/app/StormActivity;", "Landroid/app/Activity;", "()V", "autoNav", "", "getAutoNav", "()Z", "navId", "", "getNavId", "()I", "finish", "", "setContentView", "view", "Landroid/view/View;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class StormActivity extends Activity {
    protected int getNavId() {
        return -1;
    }

    protected boolean getAutoNav() {
        return true;
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (getAutoNav()) {
            Ui.INSTANCE.polish(this, view);
        }
        super.setContentView(getAutoNav() ? AppNav.INSTANCE.wrap(this, view, getNavId()) : view);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }
}
