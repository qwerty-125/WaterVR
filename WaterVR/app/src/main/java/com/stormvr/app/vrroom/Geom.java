package com.stormvr.app.vrroom;

import kotlin.Metadata;

/* JADX INFO: compiled from: VrState.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/stormvr/app/vrroom/Geom;", "", "()V", "cx", "", "getCx", "()F", "setCx", "(F)V", "cy", "getCy", "setCy", "cz", "getCz", "setCz", "h", "getH", "setH", "w", "getW", "setW", "set", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Geom {
    private float cx;
    private float cy;
    private float cz;
    private float w = 1.0f;
    private float h = 1.0f;

    public final float getCx() {
        return this.cx;
    }

    public final void setCx(float f) {
        this.cx = f;
    }

    public final float getCy() {
        return this.cy;
    }

    public final void setCy(float f) {
        this.cy = f;
    }

    public final float getCz() {
        return this.cz;
    }

    public final void setCz(float f) {
        this.cz = f;
    }

    public final float getW() {
        return this.w;
    }

    public final void setW(float f) {
        this.w = f;
    }

    public final float getH() {
        return this.h;
    }

    public final void setH(float f) {
        this.h = f;
    }

    public final void set(float cx, float cy, float cz, float w, float h) {
        this.cx = cx;
        this.cy = cy;
        this.cz = cz;
        this.w = w;
        this.h = h;
    }
}
