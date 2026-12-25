package com.stormvr.app.applauncher;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppWindowSurface.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0003J\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u0017J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/stormvr/app/applauncher/AppWindowSurface;", "", "width", "", "height", "(II)V", "frameAvailable", "", "getFrameAvailable", "()Z", "setFrameAvailable", "(Z)V", "getHeight", "()I", "released", "surface", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", "tex", "Landroid/graphics/SurfaceTexture;", "getWidth", "attachToGl", "", "texName", "detachFromGl", "release", "updateTexImage", "matrix", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppWindowSurface {
    private volatile boolean frameAvailable;
    private final int height;
    private boolean released;
    private final Surface surface;
    private final SurfaceTexture tex = new SurfaceTexture(false);
    private final int width;

    public AppWindowSurface(int width, int height) {
        this.width = width;
        this.height = height;
        this.tex.setDefaultBufferSize(this.width, this.height);
        this.tex.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.stormvr.app.applauncher.AppWindowSurface$$ExternalSyntheticLambda0
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                AppWindowSurface._init_$lambda$0(AppWindowSurface.this, surfaceTexture);
            }
        });
        this.surface = new Surface(this.tex);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final boolean getFrameAvailable() {
        return this.frameAvailable;
    }

    public final void setFrameAvailable(boolean z) {
        this.frameAvailable = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(AppWindowSurface this$0, SurfaceTexture it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.frameAvailable = true;
    }

    public final void attachToGl(int texName) {
        if (this.released) {
            return;
        }
        this.tex.attachToGLContext(texName);
    }

    public final void updateTexImage(float[] matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        if (this.released) {
            return;
        }
        this.tex.updateTexImage();
        this.tex.getTransformMatrix(matrix);
        this.frameAvailable = false;
    }

    public final void detachFromGl() {
        if (this.released) {
            return;
        }
        try {
            this.tex.detachFromGLContext();
        } catch (Throwable th) {
        }
    }

    public final void release() {
        if (this.released) {
            return;
        }
        this.released = true;
        try {
            this.surface.release();
        } catch (Throwable th) {
        }
        try {
            this.tex.release();
        } catch (Throwable th2) {
        }
    }
}
