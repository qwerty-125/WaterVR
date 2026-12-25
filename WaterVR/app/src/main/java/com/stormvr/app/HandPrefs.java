package com.stormvr.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.stormvr.app.vrroom.VrState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HandPrefs.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/stormvr/app/HandPrefs;", "", "()V", "MIGRATED", "", "apply", "", "c", "Landroid/content/Context;", "st", "Lcom/stormvr/app/vrroom/VrState;", "migrate", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandPrefs {
    public static final HandPrefs INSTANCE = new HandPrefs();
    private static final String MIGRATED = "hands43";

    private HandPrefs() {
    }

    public final SharedPreferences sp(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return c.getSharedPreferences("vrroom", 0);
    }

    public final void migrate(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        SharedPreferences p = sp(c);
        if (p.getBoolean(MIGRATED, false)) {
            return;
        }
        p.edit().putInt("handmode42", 1).putBoolean("twohands", true).putInt("handstab", 50).putBoolean("handhalf43", false).putBoolean(MIGRATED, true).apply();
    }

    public final void apply(Context c, VrState st) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(st, "st");
        migrate(c);
        SharedPreferences p = sp(c);
        st.setHandMode(RangesKt.coerceIn(p.getInt("handmode42", 1), 0, 1));
        st.setTwoHands(p.getBoolean("twohands", true));
        st.setHandStabilize(RangesKt.coerceIn(p.getInt("handstab", 50), 0, 100));
        st.setHandPrior(RangesKt.coerceIn(p.getInt("handprior43", 0), 0, 2));
        st.setHandDetectConf(RangesKt.coerceIn(p.getInt("handconf43", 45), 20, 80));
        st.setHandHalfRes(p.getBoolean("handhalf43", false));
        st.setHandAutoRes(p.getBoolean("handauto43", false));
        st.setHandScale(RangesKt.coerceIn(p.getFloat("hscale", 1.0f), 0.3f, 3.0f));
        st.setHandMaxFps(RangesKt.coerceIn(p.getInt("handfps67", 45), 10, 120));
    }
}
