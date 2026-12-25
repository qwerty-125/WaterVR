package com.stormvr.app.vrroom;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VrUi.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u001a\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140\u0016J\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/stormvr/app/vrroom/UiPanel;", "", "w", "", "h", "(II)V", "bitmap", "Landroid/graphics/Bitmap;", "canvas", "Landroid/graphics/Canvas;", "dirty", "", "getH", "()I", "texId", "getTexId", "setTexId", "(I)V", "getW", "draw", "", "block", "Lkotlin/Function1;", "initTexture", "uploadIfDirty", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UiPanel {
    private final Bitmap bitmap;
    private final Canvas canvas;
    private boolean dirty;
    private final int h;
    private int texId;
    private final int w;

    public UiPanel(int w, int h) {
        this.w = w;
        this.h = h;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.w, this.h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        this.bitmap = bitmapCreateBitmap;
        this.canvas = new Canvas(this.bitmap);
        this.dirty = true;
    }

    public final int getH() {
        return this.h;
    }

    public final int getW() {
        return this.w;
    }

    public final int getTexId() {
        return this.texId;
    }

    public final void setTexId(int i) {
        this.texId = i;
    }

    public final void draw(Function1<? super Canvas, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this) {
            block.invoke(this.canvas);
            this.dirty = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void initTexture() {
        int[] t = new int[1];
        GLES20.glGenTextures(1, t, 0);
        this.texId = t[0];
        GLES20.glBindTexture(3553, this.texId);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        synchronized (this) {
            this.dirty = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void uploadIfDirty() {
        synchronized (this) {
            if (this.dirty) {
                GLES20.glBindTexture(3553, this.texId);
                GLUtils.texImage2D(3553, 0, this.bitmap, 0);
                this.dirty = false;
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
