package com.stormvr.app;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HeadAttitude.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/stormvr/app/HeadAttitude;", "", "()V", "pitchDeg", "", "q", "", "rollRightDeg", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HeadAttitude {
    public static final HeadAttitude INSTANCE = new HeadAttitude();

    private HeadAttitude() {
    }

    public final float rollRightDeg(float[] q) {
        Intrinsics.checkNotNullParameter(q, "q");
        float ry = ((q[1] * q[2]) + (q[0] * q[3])) * 2.0f;
        return (float) Math.toDegrees((float) Math.asin(RangesKt.coerceIn(-ry, -1.0f, 1.0f)));
    }

    public final float pitchDeg(float[] q) {
        Intrinsics.checkNotNullParameter(q, "q");
        float fy = ((q[2] * q[3]) - (q[0] * q[1])) * (-2.0f);
        return (float) Math.toDegrees((float) Math.asin(RangesKt.coerceIn(fy, -1.0f, 1.0f)));
    }
}
