package com.stormvr.app.vrroom;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HandStabilizer.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\fJ\u0006\u0010\u0019\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/stormvr/app/vrroom/HandStabilizer;", "", "()V", "ctr", "", "init", "", "inn", "rc", "rv", "sh", "strength", "", "getStrength", "()F", "setStrength", "(F)V", "tPrev", "alpha", "cutoffHz", "dt", "apply", "", "p", "tSec", "reset", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandStabilizer {

    @Deprecated
    public static final float CATCH_DEAD = 0.012f;

    @Deprecated
    public static final float CATCH_UP = 450.0f;
    private boolean init;
    private float tPrev;
    private static final Companion Companion = new Companion(null);
    private static final int[] CENTER = {0, 5, 9, 13, 17};
    private volatile float strength = 0.7f;
    private final float[] rc = new float[3];
    private final float[] rv = new float[3];
    private final float[] sh = new float[63];
    private final float[] inn = new float[63];
    private final float[] ctr = new float[3];

    public final float getStrength() {
        return this.strength;
    }

    public final void setStrength(float f) {
        this.strength = f;
    }

    public final void reset() {
        this.init = false;
    }

    private final float alpha(float cutoffHz, float dt) {
        float tau = 1.0f / (6.2831855f * cutoffHz);
        return 1.0f / ((tau / dt) + 1.0f);
    }

    public final void apply(float[] p, float tSec) {
        Intrinsics.checkNotNullParameter(p, "p");
        float s = RangesKt.coerceIn(this.strength, 0.0f, 1.0f);
        if (s <= 0.001f) {
            this.init = false;
            return;
        }
        this.ctr[0] = 0.0f;
        this.ctr[1] = 0.0f;
        this.ctr[2] = 0.0f;
        for (int i : CENTER) {
            float[] fArr = this.ctr;
            fArr[0] = fArr[0] + p[i * 3];
            float[] fArr2 = this.ctr;
            fArr2[1] = fArr2[1] + p[(i * 3) + 1];
            float[] fArr3 = this.ctr;
            fArr3[2] = fArr3[2] + p[(i * 3) + 2];
        }
        float[] fArr4 = this.ctr;
        fArr4[0] = fArr4[0] * 0.2f;
        float[] fArr5 = this.ctr;
        fArr5[1] = fArr5[1] * 0.2f;
        float[] fArr6 = this.ctr;
        fArr6[2] = fArr6[2] * 0.2f;
        float px = p[27] - p[0];
        float py = p[28] - p[1];
        float pz = p[29] - p[2];
        float palm = Math.max((float) Math.sqrt((px * px) + (py * py) + (pz * pz)), 0.03f);
        boolean jump = false;
        if (this.init) {
            float jx = this.ctr[0] - this.rc[0];
            float jy = this.ctr[1] - this.rc[1];
            float jz = this.ctr[2] - this.rc[2];
            jump = ((jx * jx) + (jy * jy)) + (jz * jz) > 0.122499995f;
        }
        if (!this.init || jump) {
            this.init = true;
            this.tPrev = tSec;
            for (int c = 0; c < 3; c++) {
                this.rc[c] = this.ctr[c];
                this.rv[c] = 0.0f;
            }
            for (int k = 0; k < 21; k++) {
                for (int c2 = 0; c2 < 3; c2++) {
                    this.sh[(k * 3) + c2] = p[(k * 3) + c2] - this.ctr[c2];
                    this.inn[(k * 3) + c2] = 0.0f;
                }
            }
            return;
        }
        float dt = RangesKt.coerceIn(tSec - this.tPrev, 0.005f, 0.2f);
        this.tPrev = tSec;
        float aD = alpha(2.0f, dt);
        float sp2 = 0.0f;
        int c3 = 0;
        for (int i2 = 3; c3 < i2; i2 = 3) {
            float[] fArr7 = this.rv;
            fArr7[c3] = fArr7[c3] + ((((this.ctr[c3] - this.rc[c3]) / dt) - this.rv[c3]) * aD);
            sp2 += this.rv[c3] * this.rv[c3];
            c3++;
        }
        float ex0 = this.ctr[0] - this.rc[0];
        float ey0 = this.ctr[1] - this.rc[1];
        float ez0 = this.ctr[2] - this.rc[2];
        float ex1 = ex0;
        float errRoot = (float) Math.sqrt((ex0 * ex0) + (ey0 * ey0) + (ez0 * ez0));
        float py2 = py;
        float rootCut = (4.0f - (2.8f * s)) + (((float) Math.sqrt(sp2)) * 12.0f) + (Math.max(0.0f, errRoot - 0.012f) * 450.0f);
        float aR = alpha(rootCut, dt);
        int c4 = 0;
        while (true) {
            float errRoot2 = errRoot;
            if (c4 >= 3) {
                break;
            }
            float[] fArr8 = this.rc;
            fArr8[c4] = fArr8[c4] + ((this.ctr[c4] - this.rc[c4]) * aR);
            c4++;
            errRoot = errRoot2;
            py2 = py2;
            rootCut = rootCut;
        }
        float aI = alpha(3.0f, dt);
        float mx = 0.0f;
        float my = 0.0f;
        float mz = 0.0f;
        float sumNorm = 0.0f;
        int k2 = 0;
        while (true) {
            float aD2 = aD;
            if (k2 >= 21) {
                break;
            }
            float pz2 = pz;
            float ex = (p[k2 * 3] - this.ctr[0]) - this.sh[k2 * 3];
            boolean jump2 = jump;
            float ey = (p[(k2 * 3) + 1] - this.ctr[1]) - this.sh[(k2 * 3) + 1];
            float ex2 = ex1;
            float ez = (p[(k2 * 3) + 2] - this.ctr[2]) - this.sh[(k2 * 3) + 2];
            float[] fArr9 = this.inn;
            int i3 = k2 * 3;
            float sp3 = sp2;
            fArr9[i3] = fArr9[i3] + ((ex - this.inn[k2 * 3]) * aI);
            float[] fArr10 = this.inn;
            int i4 = (k2 * 3) + 1;
            fArr10[i4] = fArr10[i4] + ((ey - this.inn[(k2 * 3) + 1]) * aI);
            float[] fArr11 = this.inn;
            int i5 = (k2 * 3) + 2;
            fArr11[i5] = fArr11[i5] + ((ez - this.inn[(k2 * 3) + 2]) * aI);
            float mx2 = mx + this.inn[k2 * 3];
            float my2 = my + this.inn[(k2 * 3) + 1];
            mz += this.inn[(k2 * 3) + 2];
            float a = this.inn[k2 * 3];
            float b = this.inn[(k2 * 3) + 1];
            float c5 = this.inn[(k2 * 3) + 2];
            float aI2 = aI;
            float aI3 = (a * a) + (b * b) + (c5 * c5);
            sumNorm += (float) Math.sqrt(aI3);
            k2++;
            aD = aD2;
            pz = pz2;
            jump = jump2;
            ex1 = ex2;
            mx = mx2;
            sp2 = sp3;
            my = my2;
            aI = aI2;
        }
        float aI4 = mx * mx;
        float lag = (((float) Math.sqrt((aI4 + (my * my)) + (mz * mz))) / 21.0f) / palm;
        float lagPk = ((sumNorm / 21.0f) / palm) * 0.08f;
        float eff = Math.max(0.0f, (lag + lagPk) - 0.04f);
        float aS = alpha((6.0f - (4.4f * s)) + (1500.0f * eff), dt);
        int k3 = 0;
        while (k3 < 21) {
            float[] fArr12 = this.sh;
            int i6 = k3 * 3;
            float s2 = s;
            fArr12[i6] = fArr12[i6] + (((p[k3 * 3] - this.ctr[0]) - this.sh[k3 * 3]) * aS);
            float[] fArr13 = this.sh;
            int i7 = (k3 * 3) + 1;
            float lag2 = lag;
            fArr13[i7] = fArr13[i7] + (((p[(k3 * 3) + 1] - this.ctr[1]) - this.sh[(k3 * 3) + 1]) * aS);
            float[] fArr14 = this.sh;
            int i8 = (k3 * 3) + 2;
            fArr14[i8] = fArr14[i8] + (((p[(k3 * 3) + 2] - this.ctr[2]) - this.sh[(k3 * 3) + 2]) * aS);
            k3++;
            lag = lag2;
            s = s2;
            dt = dt;
        }
        for (int k4 = 0; k4 < 21; k4++) {
            p[k4 * 3] = this.sh[k4 * 3] + this.rc[0];
            p[(k4 * 3) + 1] = this.sh[(k4 * 3) + 1] + this.rc[1];
            p[(k4 * 3) + 2] = this.sh[(k4 * 3) + 2] + this.rc[2];
        }
    }

    /* JADX INFO: compiled from: HandStabilizer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/stormvr/app/vrroom/HandStabilizer$Companion;", "", "()V", "CATCH_DEAD", "", "CATCH_UP", "CENTER", "", "getCENTER", "()[I", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int[] getCENTER() {
            return HandStabilizer.CENTER;
        }
    }
}
