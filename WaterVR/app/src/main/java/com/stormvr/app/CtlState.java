package com.stormvr.app;

import kotlin.Metadata;

/* JADX INFO: compiled from: CtlState.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0018\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u001b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00108\u001a\u00020\u0004J\u0006\u00109\u001a\u00020\nJ\u0006\u0010:\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR\u001a\u0010&\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000eR\u001a\u0010)\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\f\"\u0004\b+\u0010\u000eR\u001a\u0010,\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\f\"\u0004\b.\u0010\u000eR\u001a\u0010/\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\f\"\u0004\b1\u0010\u000eR\u001a\u00102\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\f\"\u0004\b4\u0010\u000eR\u001a\u00105\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\b¨\u0006;"}, d2 = {"Lcom/stormvr/app/CtlState;", "", "()V", "gpBits", "", "getGpBits", "()I", "setGpBits", "(I)V", "gpX", "", "getGpX", "()F", "setGpX", "(F)V", "gpY", "getGpY", "setGpY", "hasPos", "", "getHasPos", "()Z", "setHasPos", "(Z)V", "pInv", "", "getPInv", "()[Z", "pScale", "getPScale", "setPScale", "pSrc", "", "getPSrc", "()[I", "padBits", "getPadBits", "setPadBits", "padX", "getPadX", "setPadX", "padY", "getPadY", "setPadY", "posF", "getPosF", "setPosF", "posL", "getPosL", "setPosL", "posU", "getPosU", "setPosU", "volBits", "getVolBits", "setVolBits", "bits", "x", "y", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CtlState {
    private volatile int gpBits;
    private volatile float gpX;
    private volatile float gpY;
    private volatile boolean hasPos;
    private volatile int padBits;
    private volatile float padX;
    private volatile float padY;
    private volatile float posF;
    private volatile float posL;
    private volatile float posU;
    private volatile int volBits;
    private final int[] pSrc = {0, 1, 2};
    private final boolean[] pInv = {false, false, false};
    private volatile float pScale = 1.0f;

    public final int getPadBits() {
        return this.padBits;
    }

    public final void setPadBits(int i) {
        this.padBits = i;
    }

    public final float getPadX() {
        return this.padX;
    }

    public final void setPadX(float f) {
        this.padX = f;
    }

    public final float getPadY() {
        return this.padY;
    }

    public final void setPadY(float f) {
        this.padY = f;
    }

    public final int getGpBits() {
        return this.gpBits;
    }

    public final void setGpBits(int i) {
        this.gpBits = i;
    }

    public final float getGpX() {
        return this.gpX;
    }

    public final void setGpX(float f) {
        this.gpX = f;
    }

    public final float getGpY() {
        return this.gpY;
    }

    public final void setGpY(float f) {
        this.gpY = f;
    }

    public final int getVolBits() {
        return this.volBits;
    }

    public final void setVolBits(int i) {
        this.volBits = i;
    }

    public final boolean getHasPos() {
        return this.hasPos;
    }

    public final void setHasPos(boolean z) {
        this.hasPos = z;
    }

    public final float getPosF() {
        return this.posF;
    }

    public final void setPosF(float f) {
        this.posF = f;
    }

    public final float getPosL() {
        return this.posL;
    }

    public final void setPosL(float f) {
        this.posL = f;
    }

    public final float getPosU() {
        return this.posU;
    }

    public final void setPosU(float f) {
        this.posU = f;
    }

    public final int[] getPSrc() {
        return this.pSrc;
    }

    public final boolean[] getPInv() {
        return this.pInv;
    }

    public final float getPScale() {
        return this.pScale;
    }

    public final void setPScale(float f) {
        this.pScale = f;
    }

    public final int bits() {
        return (this.padBits | this.gpBits | this.volBits) & 65535;
    }

    public final float x() {
        return Math.abs(this.padX) >= Math.abs(this.gpX) ? this.padX : this.gpX;
    }

    public final float y() {
        return Math.abs(this.padY) >= Math.abs(this.gpY) ? this.padY : this.gpY;
    }
}
