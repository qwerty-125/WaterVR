package com.stormvr.app.vrroom;

import com.stormvr.app.DotPattern;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DotDetector.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/stormvr/app/vrroom/DotDetector;", "", "()V", "MAX_BLOBS", "", "STEP", "ba", "", "bx", "", "by", "lastOk", "", "lastScale", "", "mask", "", "nb", "stack", "detect", "Lcom/stormvr/app/vrroom/DotDetector$Result;", "j", "Lcom/stormvr/app/vrroom/HandTracker$Job;", "screenWm", "screenHm", "scale", "findBlobs", "", "Result", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DotDetector {
    private static final int MAX_BLOBS = 18;
    private static final int STEP = 2;
    private static long lastOk;
    private static float lastScale;
    private static int nb;
    public static final DotDetector INSTANCE = new DotDetector();
    private static boolean[] mask = new boolean[0];
    private static int[] stack = new int[0];
    private static final float[] bx = new float[18];
    private static final float[] by = new float[18];
    private static final int[] ba = new int[18];

    /* JADX INFO: compiled from: DotDetector.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/stormvr/app/vrroom/DotDetector$Result;", "", "pts", "", "depthRaw", "", "u", "v", "matched", "", "([FFFFI)V", "getDepthRaw", "()F", "getMatched", "()I", "getPts", "()[F", "getU", "getV", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Result {
        private final float depthRaw;
        private final int matched;
        private final float[] pts;
        private final float u;
        private final float v;

        public Result(float[] pts, float depthRaw, float u, float v, int matched) {
            Intrinsics.checkNotNullParameter(pts, "pts");
            this.pts = pts;
            this.depthRaw = depthRaw;
            this.u = u;
            this.v = v;
            this.matched = matched;
        }

        public final float getDepthRaw() {
            return this.depthRaw;
        }

        public final int getMatched() {
            return this.matched;
        }

        public final float[] getPts() {
            return this.pts;
        }

        public final float getU() {
            return this.u;
        }

        public final float getV() {
            return this.v;
        }
    }

    private DotDetector() {
    }

    private final void findBlobs(HandTracker.Job j) {
        int gw;
        int gh;
        ArrayList cand;
        int i;
        int gw2 = j.getW() / 2;
        int gh2 = j.getH() / 2;
        if (mask.length < gw2 * gh2) {
            mask = new boolean[gw2 * gh2];
            stack = new int[gw2 * gh2];
        }
        boolean z = false;
        Arrays.fill(mask, 0, gw2 * gh2, false);
        for (int gy = 0; gy < gh2; gy++) {
            int y = gy * 2;
            int yRow = j.getYRow() * y;
            int uvBase = (y >> 1) * j.getUvRow();
            for (int gx = 0; gx < gw2; gx++) {
                int x = gx * 2;
                if ((j.getY()[yRow + x] & 255) >= 205) {
                    int ui = ((x >> 1) * j.getUvPix()) + uvBase;
                    int u = (j.getU()[ui] & 255) - 128;
                    int v = (j.getV()[ui] & 255) - 128;
                    if (Math.abs(u) < 26 && Math.abs(v) < 26) {
                        mask[(gy * gw2) + gx] = true;
                    }
                }
            }
        }
        nb = 0;
        ArrayList cand2 = new ArrayList();
        int s0 = 0;
        int i2 = gw2 * gh2;
        while (s0 < i2) {
            if (!mask[s0]) {
                gw = gw2;
                gh = gh2;
                cand = cand2;
                i = i2;
            } else {
                int sp = 0 + 1;
                stack[0] = s0;
                mask[s0] = z;
                int area = 0;
                long sx = 0;
                long sy = 0;
                int minX = gw2;
                int maxX = 0;
                int minY = gh2;
                int minY2 = minY;
                int maxY = 0;
                while (sp > 0) {
                    sp--;
                    int c = stack[sp];
                    int cx = c % gw2;
                    i2 = i2;
                    int cy = c / gw2;
                    area++;
                    gh2 = gh2;
                    cand2 = cand2;
                    sx += (long) cx;
                    sy += (long) cy;
                    if (cx < minX) {
                        minX = cx;
                    }
                    if (cx > maxX) {
                        maxX = cx;
                    }
                    if (cy < minY2) {
                        minY2 = cy;
                    }
                    if (cy > maxY) {
                        maxY = cy;
                    }
                    if (cx > 0 && mask[c - 1]) {
                        mask[c - 1] = false;
                        stack[sp] = c - 1;
                        sp++;
                    }
                    if (cx < gw2 - 1 && mask[c + 1]) {
                        mask[c + 1] = false;
                        stack[sp] = c + 1;
                        sp++;
                    }
                    if (cy > 0 && mask[c - gw2]) {
                        mask[c - gw2] = false;
                        stack[sp] = c - gw2;
                        sp++;
                    }
                    if (cy < gh2 - 1 && mask[c + gw2]) {
                        mask[c + gw2] = false;
                        stack[sp] = c + gw2;
                        sp++;
                    }
                }
                gh = gh2;
                ArrayList cand3 = cand2;
                i = i2;
                int w = (maxX - minX) + 1;
                int h = (maxY - minY2) + 1;
                if (area < 2) {
                    gw = gw2;
                    cand = cand3;
                } else if (area > 500) {
                    gw = gw2;
                    cand = cand3;
                } else if (Math.max(w, h) <= Math.min(w, h) * 2.4f) {
                    gw = gw2;
                    if (area >= w * 0.4f * h) {
                        float f = 2;
                        cand = cand3;
                        cand.add(new float[]{(((float) sx / area) + 0.5f) * f, (((float) sy / area) + 0.5f) * f, area});
                    } else {
                        cand = cand3;
                    }
                } else {
                    gw = gw2;
                    cand = cand3;
                }
            }
            s0++;
            cand2 = cand;
            gw2 = gw;
            i2 = i;
            gh2 = gh;
            z = false;
        }
        ArrayList<float[]> cand4 = cand2;
        ArrayList $this$sortByDescending$iv = cand4;
        if ($this$sortByDescending$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortByDescending$iv, new Comparator() { // from class: com.stormvr.app.vrroom.DotDetector$findBlobs$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    float[] it = (float[]) t2;
                    float[] it2 = (float[]) t;
                    return ComparisonsKt.compareValues(Float.valueOf(it[2]), Float.valueOf(it2[2]));
                }
            });
        }
        for (float[] c2 : cand4) {
            if (nb >= 18) {
                return;
            }
            bx[nb] = c2[0];
            by[nb] = c2[1];
            ba[nb] = (int) c2[2];
            nb++;
        }
    }

    public final Result detect(HandTracker.Job j, float screenWm, float screenHm, float scale) {
        Intrinsics.checkNotNullParameter(j, "j");
        if (j.getW() > 0 && j.getH() > 0) {
            if (!(j.getY().length == 0)) {
                if (!(j.getU().length == 0)) {
                    if (!(j.getV().length == 0)) {
                        findBlobs(j);
                        if (nb < 3) {
                            return null;
                        }
                        int n = DotPattern.INSTANCE.getN();
                        float wM2 = screenWm / 1000.0f;
                        float hM = screenHm / 1000.0f;
                        float[] px = new float[n];
                        for (int i3 = 0; i3 < n; i3++) {
                            px[i3] = (DotPattern.INSTANCE.getU()[i3] - 0.5f) * wM2;
                        }
                        float[] py = new float[n];
                        for (int i4 = 0; i4 < n; i4++) {
                            py[i4] = (DotPattern.INSTANCE.getV()[i4] - 0.5f) * hM;
                        }
                        float f = (j.getFx() + j.getFy()) * 0.5f;
                        float sMin = f / 1.6f;
                        float sMax = f / 0.07f;
                        int[] used = new int[n];
                    float bSn = 0.0f;
                    float bTx = 0.0f;
                    float bTy = 0.0f;
                    int bestIn3 = 0;
                    float bestErr = 1.0E9f;
                    float bS = 0.0f;
                    float bC = 1.0f;
                    int total = nb;
                    for (int a = 0; a < total; a++) {
                        int total2 = nb;
                        for (int b = 0; b < total2; b++) {
                            if (a == b) {
                                continue;
                            }
                            float dax = bx[b] - bx[a];
                            float day = by[b] - by[a];
                            float dl = (float) Math.hypot(dax, day);
                            if (dl < 8.0f) {
                                continue;
                            }
                            float angA = (float) Math.atan2(day, dax);
                            for (int i = 0; i < n; i++) {
                                for (int k = 0; k < n; k++) {
                                    if (i == k) {
                                        continue;
                                    }
                                    float dpx = px[k] - px[i];
                                    float dpy = py[k] - py[i];
                                    float pl = (float) Math.hypot(dpx, dpy);
                                    if (pl < 0.012f) {
                                        continue;
                                    }
                                    float s = dl / pl;
                                    if (s < sMin || s > sMax) {
                                        continue;
                                    }
                                    float th = angA - ((float) Math.atan2(dpy, dpx));
                                    float c = (float) Math.cos(th);
                                    float sn = (float) Math.sin(th);
                                    float tx = bx[a] - (((px[i] * c) - (py[i] * sn)) * s);
                                    float ty = by[a] - (((px[i] * sn) + (py[i] * c)) * s);
                                    float tol = Math.max(4.0f, s * 0.028f * wM2);
                                    int inl = 0;
                                    float err = 0.0f;
                                    for (int q = 0; q < n; q++) {
                                        float qx = tx + (((px[q] * c) - (py[q] * sn)) * s);
                                        float qy = ty + (((px[q] * sn) + (py[q] * c)) * s);
                                        float bd = tol * tol;
                                        int pontos = nb;
                                        for (int m = 0; m < pontos; m++) {
                                            float ex = bx[m] - qx;
                                            float ey = by[m] - qy;
                                            float d2 = (ex * ex) + (ey * ey);
                                            if (d2 < bd) {
                                                bd = d2;
                                            }
                                        }
                                        if (bd < tol * tol) {
                                            inl++;
                                            err += bd;
                                        }
                                    }
                                    if (inl > bestIn3 || (inl == bestIn3 && err < bestErr)) {
                                        bestIn3 = inl;
                                        bestErr = err;
                                        bS = s;
                                        bC = c;
                                        bSn = sn;
                                        bTx = tx;
                                        bTy = ty;
                                    }
                                    used[0] = 0;
                                }
                            }
                        }
                    }
                    float wM3 = wM2;
                        boolean prior = lastScale > 0.0f && System.nanoTime() - lastOk < 500000000;
                        if (bestIn3 < (prior ? 3 : 4)) {
                            return null;
                        }
                        float tol2 = Math.max(4.0f, bS * 0.028f * wM3);
                        ArrayList ip = new ArrayList();
                        ArrayList ib = new ArrayList();
                        int q2 = 0;
                        while (q2 < n) {
                            float qx2 = bTx + (((px[q2] * bC) - (py[q2] * bSn)) * bS);
                            float qy2 = bTy + (((px[q2] * bSn) + (py[q2] * bC)) * bS);
                            int bm = -1;
                            float bd2 = tol2 * tol2;
                            int n2 = n;
                            int n3 = nb;
                            for (int m2 = 0; m2 < n3; m2++) {
                                float ex2 = bx[m2] - qx2;
                                float ey2 = by[m2] - qy2;
                                float d3 = (ex2 * ex2) + (ey2 * ey2);
                                if (d3 < bd2) {
                                    bd2 = d3;
                                    bm = m2;
                                }
                            }
                            if (bm >= 0 && !ib.contains(Integer.valueOf(bm))) {
                                ip.add(Integer.valueOf(q2));
                                ib.add(Integer.valueOf(bm));
                            }
                            q2++;
                            n = n2;
                        }
                        int m3 = ip.size();
                        if (m3 < 3) {
                            return null;
                        }
                        float mpx = 0.0f;
                        float mpy = 0.0f;
                        float mix = 0.0f;
                        float miy = 0.0f;
                        int t = 0;
                        while (t < m3) {
                            int bestIn6 = bestIn3;
                            Object obj = ip.get(t);
                            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                            float mpx2 = mpx + px[((Number) obj).intValue()];
                            Object obj2 = ip.get(t);
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            mpy += py[((Number) obj2).intValue()];
                            float[] fArr = bx;
                            Object obj3 = ib.get(t);
                            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                            mix += fArr[((Number) obj3).intValue()];
                            float[] fArr2 = by;
                            Object obj4 = ib.get(t);
                            Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                            miy += fArr2[((Number) obj4).intValue()];
                            t++;
                            bestIn3 = bestIn6;
                            mpx = mpx2;
                        }
                        float mpx3 = mpx / m3;
                        float mpx4 = m3;
                        float mpy2 = mpy / mpx4;
                        float mix2 = mix / m3;
                        float miy2 = miy / m3;
                        float sxx = 0.0f;
                        float sxy = 0.0f;
                        float den = 0.0f;
                        for (int t2 = 0; t2 < m3; t2++) {
                            Object obj5 = ip.get(t2);
                            Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                            float ax = px[((Number) obj5).intValue()] - mpx3;
                            Object obj6 = ip.get(t2);
                            Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                            float ay = py[((Number) obj6).intValue()] - mpy2;
                            float[] fArr3 = bx;
                            Object obj7 = ib.get(t2);
                            Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
                            float cx = fArr3[((Number) obj7).intValue()] - mix2;
                            float[] fArr4 = by;
                            Object obj8 = ib.get(t2);
                            Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
                            float cy = fArr4[((Number) obj8).intValue()] - miy2;
                            sxx += (ax * cx) + (ay * cy);
                            sxy += (ax * cy) - (ay * cx);
                            den += (ax * ax) + (ay * ay);
                        }
                        if (den < 1.0E-9f) {
                            return null;
                        }
                        float norm = (float) Math.sqrt((sxx * sxx) + (sxy * sxy));
                        if (norm < 1.0E-9f) {
                            return null;
                        }
                        float rc = sxx / norm;
                        float rs = sxy / norm;
                        float sc = norm / den;
                        if (sc >= sMin && sc <= sMax) {
                            float ox = mix2 - (((rc * mpx3) - (rs * mpy2)) * sc);
                            float oy = miy2 - (((rs * mpx3) + (rc * mpy2)) * sc);
                            lastScale = sc;
                            lastOk = System.nanoTime();
                            float zRaw = f / sc;
                            float z = RangesKt.coerceIn(zRaw * scale, 0.05f, 3.0f);
                            float[] out = new float[63];
                            float[] p = j.getPose();
                            float[] t3 = new float[2];
                            int i9 = 0;
                            while (i9 < 21) {
                                int i10 = i9;
                                detect$put(j, z, out, p, i10, ox, oy);
                                i9 = i10 + 1;
                                t3 = t3;
                                out = out;
                                norm = norm;
                            }
                            float[] t4 = t3;
                            float[] out2 = out;
                            detect$img(ox, sc, rc, rs, oy, 0.0f, hM / 2.0f, t4);
                            detect$put(j, z, out2, p, 0, t4[0], t4[1]);
                            detect$img(ox, sc, rc, rs, oy, 0.0f, (-hM) / 2.0f, t4);
                            detect$put(j, z, out2, p, 9, t4[0], t4[1]);
                            detect$img(ox, sc, rc, rs, oy, (-wM3) / 2.0f, (-hM) / 2.0f, t4);
                            detect$put(j, z, out2, p, 5, t4[0], t4[1]);
                            detect$img(ox, sc, rc, rs, oy, wM3 / 2.0f, (-hM) / 2.0f, t4);
                            detect$put(j, z, out2, p, 13, t4[0], t4[1]);
                            detect$put(j, z, out2, p, 17, t4[0], t4[1]);
                            return new Result(out2, zRaw, ox, oy, m3);
                        }
                        return null;
                    }
                }
            }
        }
        return null;
    }

    private static final void detect$put(HandTracker.Job $j, float z, float[] out, float[] p, int i, float u, float v) {
        float ex = ((u - $j.getCx()) / $j.getFx()) * z;
        float ey = -(((v - $j.getCy()) / $j.getFy()) * z);
        float ez = -z;
        out[i * 3] = (p[0] * ex) + (p[4] * ey) + (p[8] * ez) + p[12];
        out[(i * 3) + 1] = (p[1] * ex) + (p[5] * ey) + (p[9] * ez) + p[13];
        out[(i * 3) + 2] = (p[2] * ex) + (p[6] * ey) + (p[10] * ez) + p[14];
    }

    private static final void detect$img(float ox, float sc, float rc, float rs, float oy, float mx, float my, float[] o) {
        o[0] = (((rc * mx) - (rs * my)) * sc) + ox;
        o[1] = (((rs * mx) + (rc * my)) * sc) + oy;
    }
}
