package com.stormvr.app.vrroom;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandTracker.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/stormvr/app/vrroom/HandsFrame;", "", "valid", "", "pts", "", "", "vel", "pinch", "ratio", "closing", "latNs", "", "arrivalNs", "palmPinky", "([Z[[F[[F[Z[F[ZJJ[Z)V", "getArrivalNs", "()J", "getClosing", "()[Z", "getLatNs", "getPalmPinky", "getPinch", "getPts", "()[[F", "[[F", "getRatio", "()[F", "getValid", "getVel", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandsFrame {
    private final long arrivalNs;
    private final boolean[] closing;
    private final long latNs;
    private final boolean[] palmPinky;
    private final boolean[] pinch;
    private final float[][] pts;
    private final float[] ratio;
    private final boolean[] valid;
    private final float[][] vel;

    public HandsFrame(boolean[] valid, float[][] pts, float[][] vel, boolean[] pinch, float[] ratio, boolean[] closing, long latNs, long arrivalNs, boolean[] palmPinky) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        Intrinsics.checkNotNullParameter(pts, "pts");
        Intrinsics.checkNotNullParameter(vel, "vel");
        Intrinsics.checkNotNullParameter(pinch, "pinch");
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        Intrinsics.checkNotNullParameter(closing, "closing");
        Intrinsics.checkNotNullParameter(palmPinky, "palmPinky");
        this.valid = valid;
        this.pts = pts;
        this.vel = vel;
        this.pinch = pinch;
        this.ratio = ratio;
        this.closing = closing;
        this.latNs = latNs;
        this.arrivalNs = arrivalNs;
        this.palmPinky = palmPinky;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HandsFrame(boolean[] zArr, float[][] fArr, float[][] fArr2, boolean[] zArr2, float[] fArr3, boolean[] zArr3, long j, long j2, boolean[] zArr4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(zArr, fArr, fArr2, zArr2, fArr3, zArr3, j, j2, (i & 256) == 0 ? zArr4 : new boolean[2]);
    }

    public final boolean[] getValid() {
        return this.valid;
    }

    public final float[][] getPts() {
        return this.pts;
    }

    public final float[][] getVel() {
        return this.vel;
    }

    public final boolean[] getPinch() {
        return this.pinch;
    }

    public final float[] getRatio() {
        return this.ratio;
    }

    public final boolean[] getClosing() {
        return this.closing;
    }

    public final long getLatNs() {
        return this.latNs;
    }

    public final long getArrivalNs() {
        return this.arrivalNs;
    }

    public final boolean[] getPalmPinky() {
        return this.palmPinky;
    }
}
