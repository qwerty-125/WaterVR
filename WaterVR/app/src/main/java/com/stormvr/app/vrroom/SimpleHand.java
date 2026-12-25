package com.stormvr.app.vrroom;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SimpleHand.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 52\u00020\u0001:\u00015B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0013J\u0018\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002JH\u0010%\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004H\u0002J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0004H\u0002J\u0010\u0010.\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0004H\u0002J\u0006\u0010/\u001a\u00020\u001eJ(\u00100\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/stormvr/app/vrroom/SimpleHand;", "", "()V", "d", "", "dOpen", "fing", "fist", "", "fu", "fv", "fw", "jf", "jp", "outJ", "outT", "p2", "pos", "tPrev", "", "tf", "tmp", "tp", "tv", "vo", "vol", "vs", "wf", "wp", "apply", "", "p", "pinch", "tSec", "dot", "a", "b", "ik", "tx", "ty", "tz", "a2", "b2", "oj", "ot", "len", "norm", "reset", "sub", "i", "", "j", "o", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SimpleHand {

    @Deprecated
    public static final float CURL_ON = 1.25f;
    private boolean fist;
    private float vs;
    private float wf;
    private float wp;
    private static final Companion Companion = new Companion(null);
    private static final float[][] LEN = {new float[]{0.4f, 0.25f, 0.2f}, new float[]{0.45f, 0.28f, 0.22f}, new float[]{0.42f, 0.27f, 0.21f}, new float[]{0.33f, 0.19f, 0.19f}};
    private static final float[] THUMB = {0.42f, 0.33f, 0.26f};
    private static final float[] ANG_OPEN = {4.0f, 6.0f, 4.0f};
    private static final float[] ANG_FIST = {85.0f, 100.0f, 60.0f};
    private static final float[] ANG_PINCH_IDX = {48.0f, 52.0f, 28.0f};
    private static final float[] ANG_PINCH_REST = {25.0f, 30.0f, 15.0f};
    private float tPrev = -1.0f;
    private final float[] fu = new float[3];
    private final float[] fv = new float[3];
    private final float[] fw = new float[3];
    private final float[] vol = new float[3];
    private final float[] dOpen = new float[3];
    private final float[] vo = new float[3];
    private final float[] d = new float[3];
    private final float[] pos = new float[3];
    private final float[] fing = new float[36];
    private final float[] p2 = new float[3];
    private final float[] tv = new float[3];
    private final float[] jp = new float[3];
    private final float[] tp = new float[3];
    private final float[] jf = new float[3];
    private final float[] tf = new float[3];
    private final float[] tmp = new float[3];
    private final float[] outJ = new float[3];
    private final float[] outT = new float[3];

    public final void reset() {
        this.fist = false;
        this.wf = 0.0f;
        this.wp = 0.0f;
        this.tPrev = -1.0f;
    }

    private final float len(float[] a) {
        return (float) Math.sqrt((a[0] * a[0]) + (a[1] * a[1]) + (a[2] * a[2]));
    }

    private final void norm(float[] a) {
        float n = len(a);
        if (n > 1.0E-9f) {
            a[0] = a[0] / n;
            a[1] = a[1] / n;
            a[2] = a[2] / n;
        }
    }

    private final float dot(float[] a, float[] b) {
        return (a[0] * b[0]) + (a[1] * b[1]) + (a[2] * b[2]);
    }

    private final void sub(float[] p, int i, int j, float[] o) {
        o[0] = p[i * 3] - p[j * 3];
        o[1] = p[(i * 3) + 1] - p[(j * 3) + 1];
        o[2] = p[(i * 3) + 2] - p[(j * 3) + 2];
    }

    public final void apply(float[] p, boolean pinch, float tSec) {
        int i;
        SimpleHand simpleHand = this;
        Intrinsics.checkNotNullParameter(p, "p");
        int i2 = 0;
        simpleHand.sub(p, 9, 0, simpleHand.fu);
        float palm = Math.max(simpleHand.len(simpleHand.fu), 0.03f);
        simpleHand.norm(simpleHand.fu);
        int i3 = 5;
        simpleHand.sub(p, 5, 17, simpleHand.tmp);
        float tu = simpleHand.dot(simpleHand.tmp, simpleHand.fu);
        simpleHand.fv[0] = simpleHand.tmp[0] - (simpleHand.fu[0] * tu);
        int i4 = 1;
        simpleHand.fv[1] = simpleHand.tmp[1] - (simpleHand.fu[1] * tu);
        int i5 = 2;
        simpleHand.fv[2] = simpleHand.tmp[2] - (simpleHand.fu[2] * tu);
        simpleHand.norm(simpleHand.fv);
        simpleHand.fw[0] = (simpleHand.fu[1] * simpleHand.fv[2]) - (simpleHand.fu[2] * simpleHand.fv[1]);
        simpleHand.fw[1] = (simpleHand.fu[2] * simpleHand.fv[0]) - (simpleHand.fu[0] * simpleHand.fv[2]);
        simpleHand.fw[2] = (simpleHand.fu[0] * simpleHand.fv[1]) - (simpleHand.fu[1] * simpleHand.fv[0]);
        float dt = simpleHand.tPrev < 0.0f ? 0.016f : RangesKt.coerceIn(tSec - simpleHand.tPrev, 0.001f, 0.2f);
        simpleHand.tPrev = tSec;
        int k = 0;
        int curled = 0;
        float meas = 0.0f;
        while (true) {
            i = 4;
            if (k >= 4) {
                break;
            }
            int tip = (k * 4) + 8;
            int m = (k * 4) + i3;
            simpleHand.sub(p, tip, 0, simpleHand.tmp);
            float dt0 = simpleHand.len(simpleHand.tmp);
            simpleHand.sub(p, m, 0, simpleHand.tmp);
            float dm = Math.max(simpleHand.len(simpleHand.tmp), 1.0E-6f);
            if (dt0 / dm < 1.25f) {
                curled++;
            }
            simpleHand.sub(p, tip, m, simpleHand.tmp);
            meas += simpleHand.dot(simpleHand.tmp, simpleHand.fw);
            k++;
            i3 = 5;
        }
        if (!simpleHand.fist && curled >= 3) {
            simpleHand.fist = true;
        } else if (simpleHand.fist && curled <= 1) {
            simpleHand.fist = false;
        }
        if (curled >= 2) {
            simpleHand.vs += ((meas >= 0.0f ? 1.0f : -1.0f) - simpleHand.vs) * 0.25f;
        }
        float vsg = simpleHand.vs >= 0.0f ? 1.0f : -1.0f;
        simpleHand.vol[0] = simpleHand.fw[0] * vsg;
        simpleHand.vol[1] = simpleHand.fw[1] * vsg;
        simpleHand.vol[2] = simpleHand.fw[2] * vsg;
        float a = 1.0f - ((float) Math.exp((-dt) / 0.05f));
        simpleHand.wf += ((simpleHand.fist ? 1.0f : 0.0f) - simpleHand.wf) * a;
        simpleHand.wp += (((!pinch || simpleHand.fist) ? 0.0f : 1.0f) - simpleHand.wp) * a;
        float wo = Math.max(0.0f, (1.0f - simpleHand.wf) - simpleHand.wp);
        int c = 0;
        while (c < i) {
            int m2 = (c * 4) + 5;
            simpleHand.sub(p, m2, i2, simpleHand.dOpen);
            simpleHand.norm(simpleHand.dOpen);
            float vd = simpleHand.dot(simpleHand.vol, simpleHand.dOpen);
            simpleHand.vo[i2] = simpleHand.vol[i2] - (simpleHand.dOpen[i2] * vd);
            simpleHand.vo[i4] = simpleHand.vol[i4] - (simpleHand.dOpen[i4] * vd);
            simpleHand.vo[i5] = simpleHand.vol[i5] - (simpleHand.dOpen[i5] * vd);
            simpleHand.norm(simpleHand.vo);
            simpleHand.pos[i2] = p[m2 * 3];
            simpleHand.pos[i4] = p[(m2 * 3) + i4];
            simpleHand.pos[i5] = p[(m2 * 3) + i5];
            float cum = 0.0f;
            int k2 = 0;
            while (k2 < 3) {
                float pinchA = c == 0 ? ANG_PINCH_IDX[k2] : ANG_PINCH_REST[k2];
                float cum2 = cum + (ANG_OPEN[k2] * wo) + (simpleHand.wf * ANG_FIST[k2]) + (simpleHand.wp * pinchA);
                float r = (float) Math.toRadians(cum2);
                float cr = (float) Math.cos(r);
                float palm2 = palm;
                float sr = (float) Math.sin(r);
                float l = LEN[c][k2] * palm2;
                simpleHand = this;
                float vd2 = vd;
                float[] fArr = simpleHand.pos;
                int m3 = m2;
                fArr[0] = fArr[0] + (((simpleHand.dOpen[0] * cr) + (simpleHand.vo[0] * sr)) * l);
                float[] fArr2 = simpleHand.pos;
                fArr2[1] = fArr2[1] + (((simpleHand.dOpen[1] * cr) + (simpleHand.vo[1] * sr)) * l);
                float[] fArr3 = simpleHand.pos;
                fArr3[2] = fArr3[2] + (((simpleHand.dOpen[2] * cr) + (simpleHand.vo[2] * sr)) * l);
                simpleHand.fing[(c * 9) + (k2 * 3)] = simpleHand.pos[0];
                simpleHand.fing[(c * 9) + (k2 * 3) + 1] = simpleHand.pos[1];
                simpleHand.fing[(c * 9) + (k2 * 3) + 2] = simpleHand.pos[2];
                k2++;
                palm = palm2;
                vd = vd2;
                curled = curled;
                m2 = m3;
                cum = cum2;
                dt = dt;
            }
            c++;
            i = 4;
            i5 = 2;
            i4 = 1;
            i2 = 0;
        }
        float palm3 = palm;
        float a2 = THUMB[1] * palm3;
        float b2 = THUMB[2] * palm3;
        simpleHand.sub(p, 2, 1, simpleHand.tmp);
        simpleHand.norm(simpleHand.tmp);
        float tx = simpleHand.fing[6];
        float ty = simpleHand.fing[7];
        float tz = simpleHand.fing[8];
        simpleHand.tv[0] = tx - p[3];
        simpleHand.tv[1] = ty - p[4];
        simpleHand.tv[2] = tz - p[5];
        simpleHand.norm(simpleHand.tv);
        float k70 = simpleHand.wp * 0.7f;
        simpleHand.d[0] = (simpleHand.tmp[0] * (1.0f - k70)) + (simpleHand.tv[0] * k70);
        simpleHand.d[1] = (simpleHand.tmp[1] * (1.0f - k70)) + (simpleHand.tv[1] * k70);
        simpleHand.d[2] = (simpleHand.tmp[2] * (1.0f - k70)) + (simpleHand.tv[2] * k70);
        simpleHand.norm(simpleHand.d);
        simpleHand.p2[0] = p[3] + (simpleHand.d[0] * THUMB[0] * palm3);
        simpleHand.p2[1] = p[4] + (simpleHand.d[1] * THUMB[0] * palm3);
        simpleHand.p2[2] = p[5] + (simpleHand.d[2] * THUMB[0] * palm3);
        float[] dth0 = simpleHand.d;
        double d = 0.1f;
        float cA = (float) Math.cos(d);
        float sA = (float) Math.sin(d);
        simpleHand.tmp[0] = (dth0[0] * cA) + (simpleHand.vol[0] * sA);
        simpleHand.tmp[1] = (dth0[1] * cA) + (simpleHand.vol[1] * sA);
        simpleHand.tmp[2] = (dth0[2] * cA) + (simpleHand.vol[2] * sA);
        simpleHand.norm(simpleHand.tmp);
        float ojx = simpleHand.p2[0] + (simpleHand.tmp[0] * a2);
        float ojy = simpleHand.p2[1] + (simpleHand.tmp[1] * a2);
        float ojz = simpleHand.p2[2] + (simpleHand.tmp[2] * a2);
        double d2 = 0.05f;
        float cB = (float) Math.cos(d2);
        float sB = (float) Math.sin(d2);
        simpleHand.tmp[0] = (dth0[0] * cB) + (simpleHand.vol[0] * sB);
        simpleHand.tmp[1] = (dth0[1] * cB) + (simpleHand.vol[1] * sB);
        simpleHand.tmp[2] = (dth0[2] * cB) + (simpleHand.vol[2] * sB);
        simpleHand.norm(simpleHand.tmp);
        float otx = ojx + (simpleHand.tmp[0] * b2);
        float oty = ojy + (simpleHand.tmp[1] * b2);
        float otz = ojz + (simpleHand.tmp[2] * b2);
        ik(simpleHand.p2, tx, ty, tz, a2, b2, simpleHand.outJ, simpleHand.outT);
        System.arraycopy(simpleHand.outJ, 0, simpleHand.jp, 0, 3);
        System.arraycopy(simpleHand.outT, 0, simpleHand.tp, 0, 3);
        float fx = p[27] + (simpleHand.vol[0] * 0.3f * palm3) + (simpleHand.fu[0] * 0.1f * palm3);
        float fy = p[28] + (simpleHand.vol[1] * 0.3f * palm3) + (simpleHand.fu[1] * 0.1f * palm3);
        float fz = p[29] + (simpleHand.vol[2] * 0.3f * palm3) + (simpleHand.fu[2] * 0.1f * palm3);
        ik(simpleHand.p2, fx, fy, fz, a2, b2, simpleHand.outJ, simpleHand.outT);
        System.arraycopy(simpleHand.outJ, 0, simpleHand.jf, 0, 3);
        System.arraycopy(simpleHand.outT, 0, simpleHand.tf, 0, 3);
        p[6] = simpleHand.p2[0];
        p[7] = simpleHand.p2[1];
        p[8] = simpleHand.p2[2];
        p[9] = (wo * ojx) + (simpleHand.wf * simpleHand.jf[0]) + (simpleHand.wp * simpleHand.jp[0]);
        p[10] = (wo * ojy) + (simpleHand.wf * simpleHand.jf[1]) + (simpleHand.wp * simpleHand.jp[1]);
        p[11] = (wo * ojz) + (simpleHand.wf * simpleHand.jf[2]) + (simpleHand.wp * simpleHand.jp[2]);
        p[12] = (wo * otx) + (simpleHand.wf * simpleHand.tf[0]) + (simpleHand.wp * simpleHand.tp[0]);
        p[13] = (wo * oty) + (simpleHand.wf * simpleHand.tf[1]) + (simpleHand.wp * simpleHand.tp[1]);
        p[14] = (wo * otz) + (simpleHand.wf * simpleHand.tf[2]) + (simpleHand.wp * simpleHand.tp[2]);
        for (int c2 = 0; c2 < 4; c2++) {
            int m4 = (c2 * 4) + 5;
            for (int k3 = 0; k3 < 3; k3++) {
                for (int q = 0; q < 3; q++) {
                    p[((m4 + 1 + k3) * 3) + q] = simpleHand.fing[(c2 * 9) + (k3 * 3) + q];
                }
            }
        }
    }

    private final void ik(float[] p2, float tx, float ty, float tz, float a2, float b2, float[] oj, float[] ot) {
        this.tv[0] = tx - p2[0];
        this.tv[1] = ty - p2[1];
        this.tv[2] = tz - p2[2];
        float dist = Math.min(Math.max(len(this.tv), Math.abs(a2 - b2) + 1.0E-4f), (a2 + b2) - 1.0E-4f);
        norm(this.tv);
        float x = (((a2 * a2) - (b2 * b2)) + (dist * dist)) / (2.0f * dist);
        float h = (float) Math.sqrt(Math.max((a2 * a2) - (x * x), 0.0f));
        float pd = dot(this.vol, this.tv);
        this.tmp[0] = this.vol[0] - (this.tv[0] * pd);
        this.tmp[1] = this.vol[1] - (this.tv[1] * pd);
        this.tmp[2] = this.vol[2] - (this.tv[2] * pd);
        norm(this.tmp);
        oj[0] = p2[0] + (this.tv[0] * x) + (this.tmp[0] * h);
        oj[1] = p2[1] + (this.tv[1] * x) + (this.tmp[1] * h);
        oj[2] = p2[2] + (this.tv[2] * x) + (this.tmp[2] * h);
        ot[0] = p2[0] + (this.tv[0] * dist);
        ot[1] = p2[1] + (this.tv[1] * dist);
        ot[2] = p2[2] + (this.tv[2] * dist);
    }

    /* JADX INFO: compiled from: SimpleHand.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/stormvr/app/vrroom/SimpleHand$Companion;", "", "()V", "ANG_FIST", "", "getANG_FIST", "()[F", "ANG_OPEN", "getANG_OPEN", "ANG_PINCH_IDX", "getANG_PINCH_IDX", "ANG_PINCH_REST", "getANG_PINCH_REST", "CURL_ON", "", "LEN", "", "getLEN", "()[[F", "[[F", "THUMB", "getTHUMB", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float[][] getLEN() {
            return SimpleHand.LEN;
        }

        public final float[] getTHUMB() {
            return SimpleHand.THUMB;
        }

        public final float[] getANG_OPEN() {
            return SimpleHand.ANG_OPEN;
        }

        public final float[] getANG_FIST() {
            return SimpleHand.ANG_FIST;
        }

        public final float[] getANG_PINCH_IDX() {
            return SimpleHand.ANG_PINCH_IDX;
        }

        public final float[] getANG_PINCH_REST() {
            return SimpleHand.ANG_PINCH_REST;
        }
    }
}
