package com.stormvr.app;

import kotlin.Metadata;

/* JADX INFO: compiled from: DotPattern.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/stormvr/app/DotPattern;", "", "()V", "RADIUS", "", "n", "", "getN", "()I", "u", "", "getU", "()[F", "v", "getV", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DotPattern {
    public static final float RADIUS = 0.034f;
    public static final DotPattern INSTANCE = new DotPattern();
    private static final float[] u = {0.1f, 0.52f, 0.91f, 0.27f, 0.73f, 0.12f, 0.47f, 0.88f, 0.31f, 0.68f, 0.16f, 0.57f, 0.9f, 0.4f};
    private static final float[] v = {0.07f, 0.04f, 0.1f, 0.21f, 0.27f, 0.42f, 0.5f, 0.55f, 0.69f, 0.76f, 0.9f, 0.93f, 0.88f, 0.34f};

    private DotPattern() {
    }

    public final float[] getU() {
        return u;
    }

    public final float[] getV() {
        return v;
    }

    public final int getN() {
        return u.length;
    }
}
