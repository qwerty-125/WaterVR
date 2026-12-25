package com.stormvr.app.vrroom;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PalmPinky.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004J \u0010\u0013\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/stormvr/app/vrroom/PalmPinky;", "", "()V", "n", "", "on", "", "palmIdx", "", "side", "", "d", "p", "i", "", "j", "reset", "", "update", "wd", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PalmPinky {
    private boolean on;
    private float side;
    private final float[] n = new float[3];
    private final int[] palmIdx = {0, 5, 9, 13, 17};

    public final void reset() {
        this.on = false;
        this.side = 0.0f;
    }

    private final float wd(float[] p, int i, int j) {
        float x = p[i * 3] - p[j * 3];
        float y = (p[(i * 3) + 1] - p[(j * 3) + 1]) * 0.5f;
        float z = p[(i * 3) + 2] - p[(j * 3) + 2];
        return (float) Math.sqrt((x * x) + (y * y) + (z * z));
    }

    private final float d(float[] p, int i, int j) {
        float x = p[i * 3] - p[j * 3];
        float y = p[(i * 3) + 1] - p[(j * 3) + 1];
        float z = p[(i * 3) + 2] - p[(j * 3) + 2];
        return (float) Math.sqrt((x * x) + (y * y) + (z * z));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0174  */
    /* JADX WARN: Code duplicated, block: B:43:0x0177  */
    /* JADX WARN: Code duplicated, block: B:45:0x017a  */
    /* JADX WARN: Code duplicated, block: B:47:0x017e  */
    public final boolean update(float[] p) {
        Intrinsics.checkNotNullParameter(p, "p");
        float size = Math.max(d(p, 9, 0), 0.03f);
        float tp = Math.min(wd(p, 4, 20), wd(p, 4, 19)) / size;
        float ti = d(p, 4, 8) / size;
        boolean joined = tp < (this.on ? 0.95f : 0.55f);
        if (!joined || ti < 0.4f) {
            this.on = false;
            this.side = 0.0f;
            return false;
        }
        int ext = 0;
        for (int k = 0; k < 3; k++) {
            int tip = (k * 4) + 8;
            int mcp = (k * 4) + 5;
            float dm = Math.max(d(p, mcp, 0), 1.0E-6f);
            if (d(p, tip, 0) / dm > 1.1f) {
                ext++;
            }
        }
        if (ext < 1) {
            this.on = false;
            this.side = 0.0f;
            return false;
        }
        float ax = p[15] - p[0];
        float ay = p[16] - p[1];
        float az = p[17] - p[2];
        float bx = p[51] - p[0];
        float by = p[52] - p[1];
        float bz = p[53] - p[2];
        float nx = (ay * bz) - (az * by);
        float ny = (az * bx) - (ax * bz);
        float nz = (ax * by) - (ay * bx);
        float ln = (float) Math.sqrt((nx * nx) + (ny * ny) + (nz * nz));
        if (ln < 1.0E-9f) {
            this.on = false;
            return false;
        }
        float nx2 = nx / ln;
        float ny2 = ny / ln;
        float nz2 = nz / ln;
        this.n[0] = nx2;
        this.n[1] = ny2;
        this.n[2] = nz2;
        float cx = 0.0f;
        float cy = 0.0f;
        float cz = 0.0f;
        for (int i : this.palmIdx) {
            cx += p[i * 3];
            cy += p[(i * 3) + 1];
            cz += p[(i * 3) + 2];
        }
        float mx = ((p[12] + p[60]) * 0.5f) - (cx / 5.0f);
        float my = ((p[13] + p[61]) * 0.5f) - (cy / 5.0f);
        float mz = ((p[14] + p[62]) * 0.5f) - (cz / 5.0f);
        float s = (nx2 * mx) + (ny2 * my) + (nz2 * mz);
        if (s > 0.008f) {
            this.side = 1.0f;
        } else if (s < -0.008f) {
            this.side = -1.0f;
        }
        if (this.side == 0.0f) {
            this.on = false;
            return false;
        }
        float upZ = this.side * nz2;
        this.on = upZ > (this.on ? 0.3f : 0.5f);
        return this.on;
    }
}
