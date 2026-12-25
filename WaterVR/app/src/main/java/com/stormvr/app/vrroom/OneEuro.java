package com.stormvr.app.vrroom;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandTracker.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0017R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/stormvr/app/vrroom/OneEuro;", "", "n", "", "minCutoff", "", "beta", "dCutoff", "(IFFF)V", "dxPrev", "", "init", "", "getMinCutoff", "()F", "setMinCutoff", "(F)V", "tPrev", "xPrev", "alpha", "cutoff", "dt", "apply", "", "x", "t", "reset", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OneEuro {
    private final float beta;
    private final float dCutoff;
    private final float[] dxPrev;
    private boolean init;
    private float minCutoff;
    private final int n;
    private float tPrev;
    private final float[] xPrev;

    public OneEuro(int n, float minCutoff, float beta, float dCutoff) {
        this.n = n;
        this.minCutoff = minCutoff;
        this.beta = beta;
        this.dCutoff = dCutoff;
        this.xPrev = new float[this.n];
        this.dxPrev = new float[this.n];
    }

    public final float getMinCutoff() {
        return this.minCutoff;
    }

    public final void setMinCutoff(float f) {
        this.minCutoff = f;
    }

    public final void reset() {
        this.init = false;
    }

    private final float alpha(float cutoff, float dt) {
        float tau = 1.0f / (6.2831855f * cutoff);
        return 1.0f / ((tau / dt) + 1.0f);
    }

    public final void apply(float[] x, float t) {
        Intrinsics.checkNotNullParameter(x, "x");
        if (!this.init) {
            System.arraycopy(x, 0, this.xPrev, 0, this.n);
            Arrays.fill(this.dxPrev, 0.0f);
            this.tPrev = t;
            this.init = true;
            return;
        }
        float dt = Math.max(t - this.tPrev, 0.001f);
        this.tPrev = t;
        float aD = alpha(this.dCutoff, dt);
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            float dx = (x[i2] - this.xPrev[i2]) / dt;
            float dxh = (aD * dx) + ((1.0f - aD) * this.dxPrev[i2]);
            this.dxPrev[i2] = dxh;
            float a = alpha(this.minCutoff + (this.beta * Math.abs(dxh)), dt);
            float xh = (x[i2] * a) + ((1.0f - a) * this.xPrev[i2]);
            this.xPrev[i2] = xh;
            x[i2] = xh;
        }
    }
}
