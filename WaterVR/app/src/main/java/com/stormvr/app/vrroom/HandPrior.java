package com.stormvr.app.vrroom;

import com.stormvr.app.util.KtDefaults;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HandPrior.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0002J \u0010#\u001a\u00020$2\u0006\u0010 \u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000e2\b\b\u0002\u0010&\u001a\u00020\u0013J\u0018\u0010'\u001a\u00020$2\u0006\u0010 \u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0013H\u0002J\u0010\u0010)\u001a\u00020$2\u0006\u0010 \u001a\u00020\bH\u0002J\u0018\u0010*\u001a\u00020$2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\bH\u0002J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\bH\u0002J\u0006\u0010-\u001a\u00020$J\u0018\u0010.\u001a\u00020$2\u0006\u0010 \u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000eH\u0002J\u0010\u0010/\u001a\u00020$2\u0006\u0010 \u001a\u00020\bH\u0002J\u0010\u00100\u001a\u00020$2\u0006\u0010 \u001a\u00020\bH\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/stormvr/app/vrroom/HandPrior;", "", "()V", "chains", "", "", "[[I", "d0", "", "d1", "dv", "flexSign", "", "frameOk", "", "fu", "fv", "fw", "learned", "", "len", "[[F", "mcp", "nv", "prv", "pv", "t1", "tmpS", "tpl", "tplIdx", "tplN", "dist", "p", "a", "b", "enforce", "", "reliable", "level", "fingerChain", "c", "learnLengths", "mcpLimit", "d", "palmFrame", "reset", "rigidPalm", "softBones", "thumbChain", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandPrior {
    private final int[][] chains = {new int[]{0, 1, 2, 3, 4}, new int[]{0, 5, 6, 7, 8}, new int[]{0, 9, 10, 11, 12}, new int[]{0, 13, 14, 15, 16}, new int[]{0, 17, 18, 19, 20}};
    private final float[] d0;
    private final float[] d1;
    private final float[] dv;
    private float flexSign;
    private boolean frameOk;
    private final float[] fu;
    private final float[] fv;
    private final float[] fw;
    private int learned;
    private final float[][] len;
    private final float[] mcp;
    private final float[] nv;
    private final float[] prv;
    private final float[] pv;
    private final float[] t1;
    private final float[] tmpS;
    private final float[] tpl;
    private final int[] tplIdx;
    private int tplN;

    public HandPrior() {
        float[][] fArr = new float[5][];
        for (int i = 0; i < 5; i++) {
            fArr[i] = new float[4];
        }
        this.len = fArr;
        this.d0 = new float[3];
        this.d1 = new float[3];
        this.tplIdx = new int[]{1, 5, 9, 13, 17};
        this.tpl = new float[15];
        this.fu = new float[3];
        this.fv = new float[3];
        this.fw = new float[3];
        this.tmpS = new float[63];
        this.t1 = new float[3];
        this.pv = new float[3];
        this.nv = new float[3];
        this.dv = new float[3];
        this.prv = new float[3];
        this.mcp = new float[3];
    }

    private final boolean palmFrame(float[] p) {
        float ux = 0.0f;
        float uy = 0.0f;
        float uz = 0.0f;
        int[] iArr = {5, 9, 13, 17};
        for (int i = 0; i < 4; i++) {
            int i2 = iArr[i];
            ux += p[i2 * 3] - p[0];
            uy += p[(i2 * 3) + 1] - p[1];
            uz += p[(i2 * 3) + 2] - p[2];
        }
        float n = (float) Math.sqrt((ux * ux) + (uy * uy) + (uz * uz));
        if (n < 1.0E-5f) {
            return false;
        }
        float ux2 = ux / n;
        float uy2 = uy / n;
        float uz2 = uz / n;
        float vx = (p[15] - p[51]) + ((p[15] - p[39]) * 0.5f) + ((p[27] - p[51]) * 0.5f) + ((p[27] - p[39]) * 0.5f);
        float vy = (p[16] - p[52]) + ((p[16] - p[40]) * 0.5f) + ((p[28] - p[52]) * 0.5f) + ((p[28] - p[40]) * 0.5f);
        float vz = (p[17] - p[53]) + ((p[17] - p[41]) * 0.5f) + ((p[29] - p[53]) * 0.5f) + ((p[29] - p[41]) * 0.5f);
        float dv = (vx * ux2) + (vy * uy2) + (vz * uz2);
        float vx2 = vx - (ux2 * dv);
        float vy2 = vy - (uy2 * dv);
        float vz2 = vz - (uz2 * dv);
        float n2 = (float) Math.sqrt((vx2 * vx2) + (vy2 * vy2) + (vz2 * vz2));
        if (n2 < 1.0E-5f) {
            return false;
        }
        float vx3 = vx2 / n2;
        float vy3 = vy2 / n2;
        float vz3 = vz2 / n2;
        this.fu[0] = ux2;
        this.fu[1] = uy2;
        this.fu[2] = uz2;
        this.fv[0] = vx3;
        this.fv[1] = vy3;
        this.fv[2] = vz3;
        this.fw[0] = (uy2 * vz3) - (uz2 * vy3);
        this.fw[1] = (uz2 * vx3) - (ux2 * vz3);
        this.fw[2] = (ux2 * vy3) - (uy2 * vx3);
        return true;
    }

    private final void rigidPalm(float[] p, boolean reliable) {
        this.frameOk = palmFrame(p);
        if (this.frameOk) {
            char c = 0;
            if (reliable) {
                int k = 0;
                int length = this.tplIdx.length;
                while (k < length) {
                    int i = this.tplIdx[k];
                    float dx = p[i * 3] - p[c];
                    float dy = p[(i * 3) + 1] - p[1];
                    float dz = p[(i * 3) + 2] - p[2];
                    float a = (this.fu[c] * dx) + (this.fu[1] * dy) + (this.fu[2] * dz);
                    float b = (this.fv[c] * dx) + (this.fv[1] * dy) + (this.fv[2] * dz);
                    float c2 = (this.fw[c] * dx) + (this.fw[1] * dy) + (this.fw[2] * dz);
                    if (this.tplN == 0) {
                        this.tpl[k * 3] = a;
                        this.tpl[(k * 3) + 1] = b;
                        this.tpl[(k * 3) + 2] = c2;
                    } else {
                        float[] fArr = this.tpl;
                        int i2 = k * 3;
                        fArr[i2] = fArr[i2] + ((a - this.tpl[k * 3]) * 0.04f);
                        float[] fArr2 = this.tpl;
                        int i3 = (k * 3) + 1;
                        fArr2[i3] = fArr2[i3] + ((b - this.tpl[(k * 3) + 1]) * 0.04f);
                        float[] fArr3 = this.tpl;
                        int i4 = (k * 3) + 2;
                        fArr3[i4] = fArr3[i4] + ((c2 - this.tpl[(k * 3) + 2]) * 0.04f);
                    }
                    k++;
                    c = 0;
                }
                if (this.tplN < 1000) {
                    this.tplN++;
                }
            }
            if (this.tplN < 8) {
                return;
            }
            int length2 = this.tplIdx.length;
            for (int k2 = 0; k2 < length2; k2++) {
                int i5 = this.tplIdx[k2];
                float a2 = this.tpl[k2 * 3];
                float b2 = this.tpl[(k2 * 3) + 1];
                float c3 = this.tpl[(k2 * 3) + 2];
                p[i5 * 3] = p[0] + (this.fu[0] * a2) + (this.fv[0] * b2) + (this.fw[0] * c3);
                p[(i5 * 3) + 1] = p[1] + (this.fu[1] * a2) + (this.fv[1] * b2) + (this.fw[1] * c3);
                p[(i5 * 3) + 2] = p[2] + (this.fu[2] * a2) + (this.fv[2] * b2) + (this.fw[2] * c3);
            }
        }
    }

    public final void reset() {
        this.learned = 0;
        this.tplN = 0;
        for (float[] c : this.len) {
            KtDefaults.fill(c, 0.0f, 0, 0, 6, (Object) null);
        }
    }

    private final float dist(float[] p, int a, int b) {
        float x = p[a * 3] - p[b * 3];
        float y = p[(a * 3) + 1] - p[(b * 3) + 1];
        float z = p[(a * 3) + 2] - p[(b * 3) + 2];
        return (float) Math.sqrt((x * x) + (y * y) + (z * z));
    }

    private final void learnLengths(float[] p) {
        int length = this.chains.length;
        for (int c = 0; c < length; c++) {
            for (int k = 0; k < 4; k++) {
                float l = dist(p, this.chains[c][k], this.chains[c][k + 1]);
                if (l >= 0.005f && l <= 0.15f) {
                    this.len[c][k] = (this.len[c][k] > 0.0f ? 1 : (this.len[c][k] == 0.0f ? 0 : -1)) == 0 ? l : this.len[c][k] + ((l - this.len[c][k]) * 0.05f);
                }
            }
        }
        int c2 = this.learned;
        if (c2 < 1000) {
            this.learned++;
        }
    }

    private final void softBones(float[] p) {
        System.arraycopy(p, 0, this.tmpS, 0, 63);
        int length = this.chains.length;
        for (int c = 0; c < length; c++) {
            for (int k = 0; k < 4; k++) {
                float l = this.len[c][k];
                if (l > 0.0f) {
                    int a = this.chains[c][k];
                    int b = this.chains[c][k + 1];
                    float dx = this.tmpS[b * 3] - this.tmpS[a * 3];
                    float dy = this.tmpS[(b * 3) + 1] - this.tmpS[(a * 3) + 1];
                    float dz = this.tmpS[(b * 3) + 2] - this.tmpS[(a * 3) + 2];
                    float n = (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
                    if (n >= 1.0E-5f) {
                        float s = (((l - n) * 0.6f) + n) / n;
                        p[b * 3] = p[a * 3] + (dx * s);
                        p[(b * 3) + 1] = p[(a * 3) + 1] + (dy * s);
                        p[(b * 3) + 2] = p[(a * 3) + 2] + (dz * s);
                    }
                }
            }
        }
    }

    public static /* synthetic */ void enforce$default(HandPrior handPrior, float[] fArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 2;
        }
        handPrior.enforce(fArr, z, i);
    }

    public final void enforce(float[] p, boolean reliable, int level) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (level <= 0) {
            return;
        }
        if (level == 1) {
            if (reliable) {
                learnLengths(p);
            }
            if (this.learned >= 8) {
                softBones(p);
                return;
            }
            return;
        }
        rigidPalm(p, reliable);
        if (reliable) {
            int length = this.chains.length;
            for (int c = 0; c < length; c++) {
                for (int k = 0; k < 4; k++) {
                    float l = dist(p, this.chains[c][k], this.chains[c][k + 1]);
                    if (l >= 0.005f && l <= 0.15f) {
                        this.len[c][k] = (this.len[c][k] > 0.0f ? 1 : (this.len[c][k] == 0.0f ? 0 : -1)) == 0 ? l : this.len[c][k] + ((l - this.len[c][k]) * 0.05f);
                    }
                }
            }
            int c2 = this.learned;
            if (c2 < 1000) {
                this.learned++;
            }
        }
        if (this.learned < 8) {
            return;
        }
        int length2 = this.chains.length;
        for (int c3 = 0; c3 < length2; c3++) {
            if (c3 == 0) {
                thumbChain(p);
            } else {
                fingerChain(p, c3);
            }
        }
    }

    private final void thumbChain(float[] p) {
        int c;
        int c2 = 0;
        float maxA = 85.0f;
        boolean prevDirOk = false;
        int k = 0;
        while (k < 4) {
            int a = this.chains[c2][k];
            int b = this.chains[c2][k + 1];
            float l = this.len[c2][k];
            if (l <= 0.0f) {
                prevDirOk = false;
                c = c2;
                maxA = maxA;
            } else {
                float dx = p[b * 3] - p[a * 3];
                float dy = p[(b * 3) + 1] - p[(a * 3) + 1];
                float dz = p[(b * 3) + 2] - p[(a * 3) + 2];
                float n = (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
                if (n < 1.0E-5f) {
                    dx = this.d1[0];
                    dy = this.d1[1];
                    dz = this.d1[2];
                    n = 1.0f;
                }
                float dx2 = dx / n;
                float dy2 = dy / n;
                float dz2 = dz / n;
                if (k == 1 && this.frameOk) {
                    float du = (this.fu[0] * dx2) + (this.fu[1] * dy2) + (this.fu[2] * dz2);
                    if (du < -0.17f) {
                        dx2 -= this.fu[0] * (du + 0.17f);
                        dy2 -= this.fu[1] * (du + 0.17f);
                        dz2 -= this.fu[2] * (du + 0.17f);
                        float mn = (float) Math.sqrt((dx2 * dx2) + (dy2 * dy2) + (dz2 * dz2));
                        if (mn > 1.0E-5f) {
                            dx2 /= mn;
                            dy2 /= mn;
                            dz2 /= mn;
                        }
                    }
                }
                if (k == 2) {
                    this.t1[0] = this.d0[0];
                    this.t1[1] = this.d0[1];
                    this.t1[2] = this.d0[2];
                }
                if (k == 3 && prevDirOk) {
                    float nx = (this.t1[1] * this.d0[2]) - (this.t1[2] * this.d0[1]);
                    float ny = (this.t1[2] * this.d0[0]) - (this.t1[0] * this.d0[2]);
                    float nz = (this.t1[0] * this.d0[1]) - (this.t1[1] * this.d0[0]);
                    float nn = (float) Math.sqrt((nx * nx) + (ny * ny) + (nz * nz));
                    if (nn <= 0.25f) {
                        c = c2;
                    } else {
                        float nx2 = nx / nn;
                        float ny2 = ny / nn;
                        float nz2 = nz / nn;
                        float lat = (dx2 * nx2) + (dy2 * ny2) + (dz2 * nz2);
                        dx2 -= nx2 * lat;
                        dy2 -= ny2 * lat;
                        dz2 -= nz2 * lat;
                        c = c2;
                        float pn = (float) Math.sqrt((dx2 * dx2) + (dy2 * dy2) + (dz2 * dz2));
                        if (pn > 1.0E-4f) {
                            dx2 /= pn;
                            dy2 /= pn;
                            dz2 /= pn;
                        }
                    }
                } else {
                    c = c2;
                }
                if (prevDirOk && k >= 2) {
                    float cs = RangesKt.coerceIn((this.d0[0] * dx2) + (this.d0[1] * dy2) + (this.d0[2] * dz2), -1.0f, 1.0f);
                    float ang = (float) Math.toDegrees((float) Math.acos(cs));
                    if (ang > maxA) {
                        float px = dx2 - (this.d0[0] * cs);
                        float py = dy2 - (this.d0[1] * cs);
                        float pz = dz2 - (this.d0[2] * cs);
                        float pn2 = (float) Math.sqrt((px * px) + (py * py) + (pz * pz));
                        if (pn2 > 1.0E-5f) {
                            float px2 = px / pn2;
                            float py2 = py / pn2;
                            float pz2 = pz / pn2;
                            float ma2 = (float) Math.toRadians(maxA);
                            maxA = maxA;
                            float co = (float) Math.cos(ma2);
                            float si = (float) Math.sin(ma2);
                            dx2 = (this.d0[0] * co) + (px2 * si);
                            dy2 = (this.d0[1] * co) + (py2 * si);
                            dz2 = (this.d0[2] * co) + (pz2 * si);
                        }
                    }
                }
                p[b * 3] = p[a * 3] + (dx2 * l);
                p[(b * 3) + 1] = p[(a * 3) + 1] + (dy2 * l);
                p[(b * 3) + 2] = p[(a * 3) + 2] + (dz2 * l);
                this.d0[0] = dx2;
                this.d0[1] = dy2;
                this.d0[2] = dz2;
                this.d1[0] = dx2;
                this.d1[1] = dy2;
                this.d1[2] = dz2;
                prevDirOk = true;
            }
            k++;
            maxA = maxA;
            c2 = c;
        }
    }

    private final void mcpLimit(int c, float[] d) {
        float cv;
        if (!this.frameOk || this.tplN < 8) {
            return;
        }
        float du = (d[0] * this.fu[0]) + (d[1] * this.fu[1]) + (d[2] * this.fu[2]);
        float cv2 = (d[0] * this.fv[0]) + (d[1] * this.fv[1]) + (d[2] * this.fv[2]);
        float dw = (d[0] * this.fw[0]) + (d[1] * this.fw[1]) + (d[2] * this.fw[2]);
        float hyp = (float) Math.sqrt((du * du) + (dw * dw));
        if (hyp < 1.0E-4f) {
            return;
        }
        float lam0 = (float) Math.atan2(this.tpl[(c * 3) + 1], this.tpl[c * 3]);
        float maxLat = (float) Math.toRadians(c == 4 ? 30.0d : 22.0d);
        float lam = (float) Math.atan2(cv2, hyp);
        float lc = RangesKt.coerceIn(lam, lam0 - maxLat, lam0 + maxLat);
        float su = du / hyp;
        float sw = dw / hyp;
        boolean changed = !(lc == lam);
        if (Math.abs(this.flexSign) > 0.5f) {
            float sg = this.flexSign >= 0.0f ? 1.0f : -1.0f;
            cv = cv2;
            float phi = (float) Math.atan2(sg * sw, su);
            float pc = RangesKt.coerceIn(phi, -0.4363f, 1.8326f);
            if (!(pc == phi)) {
                su = (float) Math.cos(pc);
                sw = sg * ((float) Math.sin(pc));
                changed = true;
            }
        } else {
            cv = cv2;
        }
        if (changed) {
            float cl = (float) Math.cos(lc);
            float sl = (float) Math.sin(lc);
            float nx = (this.fu[0] * su * cl) + (this.fv[0] * sl) + (this.fw[0] * sw * cl);
            float ny = (this.fu[1] * su * cl) + (this.fv[1] * sl) + (this.fw[1] * sw * cl);
            float nz = (this.fu[2] * su * cl) + (this.fv[2] * sl) + (this.fw[2] * sw * cl);
            float nn = (float) Math.sqrt((nx * nx) + (ny * ny) + (nz * nz));
            if (nn > 1.0E-5f) {
                d[0] = nx / nn;
                d[1] = ny / nn;
                d[2] = nz / nn;
            }
        }
    }

    private final void fingerChain(float[] p, int c) {
        int[] ch;
        char c2;
        float f;
        float f2;
        float f3;
        float f4;
        int i = c;
        int[] ch2 = this.chains[i];
        boolean planeOk = false;
        float pipFlex = 0.0f;
        float f5 = 0.0f;
        float sgn = this.flexSign >= 0.0f ? 1.0f : -1.0f;
        char c3 = 0;
        int i2 = 1;
        boolean conf = Math.abs(this.flexSign) > 0.5f;
        int k = 0;
        while (k < 4) {
            int a = ch2[k];
            int b = ch2[k + 1];
            float l = this.len[i][k];
            if (l <= f5) {
                return;
            }
            float dx = p[b * 3] - p[a * 3];
            float dy = p[(b * 3) + 1] - p[(a * 3) + 1];
            float dz = p[(b * 3) + 2] - p[(a * 3) + 2];
            boolean conf2 = conf;
            float n = (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
            if (n < 1.0E-5f) {
                dx = this.prv[c3];
                dy = this.prv[i2];
                dz = this.prv[2];
                n = 1.0f;
            }
            float dx2 = dx / n;
            float dy2 = dy / n;
            float dz2 = dz / n;
            if (k == i2) {
                this.mcp[c3] = dx2;
                this.mcp[i2] = dy2;
                this.mcp[2] = dz2;
                mcpLimit(i, this.mcp);
                dx2 = this.mcp[c3];
                dy2 = this.mcp[i2];
                dz2 = this.mcp[2];
                this.pv[c3] = dx2;
                this.pv[i2] = dy2;
                this.pv[2] = dz2;
                if (this.frameOk) {
                    float dw = (this.fw[c3] * dx2) + (this.fw[i2] * dy2) + (this.fw[2] * dz2);
                    float wx = this.fw[c3] - (dx2 * dw);
                    float wy = this.fw[i2] - (dy2 * dw);
                    float wz = this.fw[2] - (dz2 * dw);
                    ch = ch2;
                    float wn = (float) Math.sqrt((wx * wx) + (wy * wy) + (wz * wz));
                    if (wn > 0.25f) {
                        float wx2 = wx / wn;
                        float wy2 = wy / wn;
                        float wz2 = wz / wn;
                        float nx = (dy2 * wz2) - (dz2 * wy2);
                        float ny = (dz2 * wx2) - (dx2 * wz2);
                        float nz = (dx2 * wy2) - (dy2 * wx2);
                        float nn = (float) Math.sqrt((nx * nx) + (ny * ny) + (nz * nz));
                        if (nn > 1.0E-4f) {
                            this.nv[0] = nx / nn;
                            this.nv[1] = ny / nn;
                            this.nv[2] = nz / nn;
                            planeOk = true;
                            conf = conf2;
                            c2 = 0;
                            f = 0.0f;
                        }
                    }
                } else {
                    ch = ch2;
                }
                conf = conf2;
                c2 = 0;
                f = 0.0f;
            } else {
                ch = ch2;
                if (k >= 2 && planeOk) {
                    float lat = (this.nv[0] * dx2) + (this.nv[1] * dy2) + (this.nv[2] * dz2);
                    float dx3 = dx2 - (this.nv[0] * lat);
                    float dy3 = dy2 - (this.nv[1] * lat);
                    float dz3 = dz2 - (this.nv[2] * lat);
                    float pn = (float) Math.sqrt((dx3 * dx3) + (dy3 * dy3) + (dz3 * dz3));
                    if (pn > 1.0E-4f) {
                        dx3 /= pn;
                        dy3 /= pn;
                        dz3 /= pn;
                    }
                    float cs = RangesKt.coerceIn((this.prv[0] * dx3) + (this.prv[1] * dy3) + (this.prv[2] * dz3), -1.0f, 1.0f);
                    float sx = (this.prv[1] * dz3) - (this.prv[2] * dy3);
                    float sy = (this.prv[2] * dx3) - (this.prv[0] * dz3);
                    float sz = (this.prv[0] * dy3) - (this.prv[1] * dx3);
                    float sn = (this.nv[0] * sx) + (this.nv[1] * sy) + (this.nv[2] * sz);
                    float th = (float) Math.toDegrees(Math.atan2(sn, cs));
                    if (k == 2) {
                        if (Math.abs(th) > 35.0f) {
                            f3 = 1.0f;
                            f4 = -1.0f;
                            this.flexSign = RangesKt.coerceIn(this.flexSign + (((th > 0.0f ? 1.0f : -1.0f) - this.flexSign) * 0.15f), -1.0f, 1.0f);
                        } else {
                            f3 = 1.0f;
                            f4 = -1.0f;
                        }
                        f = 0.0f;
                        sgn = this.flexSign >= 0.0f ? f3 : f4;
                        c2 = 0;
                        boolean conf3 = Math.abs(this.flexSign) > 0.5f;
                        float f6 = RangesKt.coerceIn(th * sgn, conf3 ? -12.0f : -100.0f, 105.0f);
                        pipFlex = f6;
                        f2 = f6 * sgn;
                        conf2 = conf3;
                    } else {
                        c2 = 0;
                        f = 0.0f;
                        float lo = conf2 ? Math.max(-8.0f, (0.25f * pipFlex) - 10.0f) : -100.0f;
                        float f7 = RangesKt.coerceIn(th * sgn, lo, Math.min(95.0f, (1.15f * pipFlex) + 25.0f));
                        f2 = f7 * sgn;
                    }
                    float tr = (float) Math.toRadians(f2);
                    float co = (float) Math.cos(tr);
                    float si = (float) Math.sin(tr);
                    float cx = (this.nv[1] * this.prv[2]) - (this.nv[2] * this.prv[1]);
                    float cy = (this.nv[2] * this.prv[0]) - (this.nv[0] * this.prv[2]);
                    float cz = (this.nv[0] * this.prv[1]) - (this.nv[1] * this.prv[0]);
                    dx2 = (this.prv[0] * co) + (cx * si);
                    dy2 = (this.prv[1] * co) + (cy * si);
                    dz2 = (this.prv[2] * co) + (cz * si);
                    conf = conf2;
                    planeOk = planeOk;
                    pipFlex = pipFlex;
                    sgn = sgn;
                } else {
                    c2 = 0;
                    f = 0.0f;
                    conf = conf2;
                    planeOk = planeOk;
                }
            }
            p[b * 3] = p[a * 3] + (dx2 * l);
            p[(b * 3) + 1] = p[(a * 3) + 1] + (dy2 * l);
            p[(b * 3) + 2] = p[(a * 3) + 2] + (dz2 * l);
            this.prv[0] = dx2;
            this.prv[1] = dy2;
            this.prv[2] = dz2;
            k++;
            i = c;
            c3 = 0;
            i2 = 1;
            f5 = f;
            ch2 = ch;
        }
    }
}
