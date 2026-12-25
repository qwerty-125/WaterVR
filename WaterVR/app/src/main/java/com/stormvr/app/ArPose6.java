package com.stormvr.app;

import android.app.Activity;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.ar.core.ArCoreApk;
import com.google.ar.core.Camera;
import com.google.ar.core.Config;
import com.google.ar.core.Pose;
import com.google.ar.core.Session;
import com.google.ar.core.TrackingState;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ArPose6.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0015\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&H\u0002J\u0006\u0010'\u001a\u00020#J\u0006\u0010(\u001a\u00020#J\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\nJ\u0006\u0010+\u001a\u00020#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/stormvr/app/ArPose6;", "", "act", "Landroid/app/Activity;", "ori", "Lcom/stormvr/app/PhoneOrientation;", "st", "Lcom/stormvr/app/CtlState;", "(Landroid/app/Activity;Lcom/stormvr/app/PhoneOrientation;Lcom/stormvr/app/CtlState;)V", "container", "Landroid/view/ViewGroup;", "gl", "Landroid/opengl/GLSurfaceView;", "recenterReq", "", "ref", "", "refHead", "", "refSet", "renderer", "com/stormvr/app/ArPose6$renderer$1", "Lcom/stormvr/app/ArPose6$renderer$1;", "running", "session", "Lcom/google/ar/core/Session;", "sm", "smInit", "<set-?>", "", "status", "getStatus", "()Ljava/lang/String;", "tmp", "pause", "", "process", "pose", "Lcom/google/ar/core/Pose;", "recenter", "resume", "start", "parent", "stop", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ArPose6 {
    private final Activity act;
    private ViewGroup container;
    private GLSurfaceView gl;
    private final PhoneOrientation ori;
    private volatile boolean recenterReq;
    private float[] ref;
    private double refHead;
    private boolean refSet;
    private final GLSurfaceView.Renderer renderer;
    private volatile boolean running;
    private Session session;
    private final float[] sm;
    private boolean smInit;
    private final CtlState st;
    private volatile String status;
    private final float[] tmp;

    /* JADX INFO: compiled from: ArPose6.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ArCoreApk.InstallStatus.values().length];
            try {
                iArr[ArCoreApk.InstallStatus.INSTALLED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.stormvr.app.ArPose6$renderer$1] */
    public ArPose6(Activity act, PhoneOrientation ori, CtlState st) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(ori, "ori");
        Intrinsics.checkNotNullParameter(st, "st");
        this.act = act;
        this.ori = ori;
        this.st = st;
        this.status = "6DoF: desligado";
        this.recenterReq = true;
        this.ref = new float[3];
        this.renderer = new GLSurfaceView.Renderer() { // from class: com.stormvr.app.ArPose6$renderer$1
            private int w = 1;
            private int h = 1;

            @Override // android.opengl.GLSurfaceView.Renderer
            public void onSurfaceCreated(GL10 g, EGLConfig c) {
                int[] t = new int[1];
                GLES20.glGenTextures(1, t, 0);
                GLES20.glBindTexture(36197, t[0]);
                GLES20.glTexParameteri(36197, 10241, 9729);
                GLES20.glTexParameteri(36197, 10240, 9729);
                try {
                    Session session = ArPose6.this.session;
                    if (session != null) {
                        session.setCameraTextureName(t[0]);
                    }
                } catch (Throwable th) {
                }
            }

            @Override // android.opengl.GLSurfaceView.Renderer
            public void onSurfaceChanged(GL10 g, int width, int height) {
                this.w = width;
                this.h = height;
                GLES20.glViewport(0, 0, width, height);
            }

            @Override // android.opengl.GLSurfaceView.Renderer
            public void onDrawFrame(GL10 g) {
                Session s = ArPose6.this.session;
                if (s == null) {
                    return;
                }
                GLES20.glClear(16384);
                try {
                    s.setDisplayGeometry(ArPose6.this.act.getWindowManager().getDefaultDisplay().getRotation(), this.w, this.h);
                    Camera cam = s.update().getCamera();
                    Intrinsics.checkNotNullExpressionValue(cam, "getCamera(...)");
                    if (cam.getTrackingState() != TrackingState.TRACKING) {
                        ArPose6.this.status = "6DoF: perdeu o rastreamento (mova o celular devagar, com luz)";
                    } else {
                        ArPose6 arPose6 = ArPose6.this;
                        Pose displayOrientedPose = cam.getDisplayOrientedPose();
                        Intrinsics.checkNotNullExpressionValue(displayOrientedPose, "getDisplayOrientedPose(...)");
                        arPose6.process(displayOrientedPose);
                        ArPose6.this.status = "6DoF: rastreando";
                    }
                } catch (Throwable th) {
                }
            }
        };
        this.tmp = new float[3];
        this.sm = new float[3];
    }

    public final String getStatus() {
        return this.status;
    }

    public final void recenter() {
        this.recenterReq = true;
        this.refSet = false;
    }

    public final boolean start(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.running) {
            return true;
        }
        try {
            if (WhenMappings.$EnumSwitchMapping$0[ArCoreApk.getInstance().requestInstall(this.act, true).ordinal()] != 1) {
                this.status = "6DoF: instale/atualize \"Google Play Services para RA\" e tente de novo";
                return false;
            }
            Session s = new Session(this.act);
            Config cfg = new Config(s);
            cfg.setUpdateMode(Config.UpdateMode.LATEST_CAMERA_IMAGE);
            cfg.setFocusMode(Config.FocusMode.AUTO);
            cfg.setLightEstimationMode(Config.LightEstimationMode.DISABLED);
            cfg.setPlaneFindingMode(Config.PlaneFindingMode.DISABLED);
            s.configure(cfg);
            this.session = s;
            GLSurfaceView v = new GLSurfaceView(this.act);
            v.setEGLContextClientVersion(2);
            v.setPreserveEGLContextOnPause(true);
            v.setRenderer(this.renderer);
            v.setRenderMode(1);
            this.container = parent;
            parent.addView(v, new FrameLayout.LayoutParams(1, 1));
            this.gl = v;
            s.resume();
            this.running = true;
            this.recenterReq = true;
            this.refSet = false;
            this.smInit = false;
            this.st.setHasPos(false);
            this.status = "6DoF: iniciando (mova o celular devagar para o ARCore achar o ambiente)";
            return true;
        } catch (Throwable t) {
            this.status = "6DoF indisponível: " + t.getClass().getSimpleName();
            stop();
            return false;
        }
    }

    public final void pause() {
        if (this.running) {
            this.st.setHasPos(false);
            try {
                GLSurfaceView gLSurfaceView = this.gl;
                if (gLSurfaceView != null) {
                    gLSurfaceView.onPause();
                }
                Session session = this.session;
                if (session != null) {
                    session.pause();
                }
            } catch (Throwable th) {
            }
        }
    }

    public final void resume() {
        if (this.running) {
            try {
                Session session = this.session;
                if (session != null) {
                    session.resume();
                }
                GLSurfaceView gLSurfaceView = this.gl;
                if (gLSurfaceView != null) {
                    gLSurfaceView.onResume();
                }
            } catch (Throwable th) {
            }
        }
    }

    public final void stop() {
        this.running = false;
        this.st.setHasPos(false);
        try {
            GLSurfaceView gLSurfaceView = this.gl;
            if (gLSurfaceView != null) {
                gLSurfaceView.onPause();
            }
        } catch (Throwable th) {
        }
        try {
            ViewGroup viewGroup = this.container;
            if (viewGroup != null) {
                viewGroup.removeView(this.gl);
            }
        } catch (Throwable th2) {
        }
        try {
            Session session = this.session;
            if (session != null) {
                session.close();
            }
        } catch (Throwable th3) {
        }
        this.gl = null;
        this.session = null;
        this.container = null;
        this.status = "6DoF: desligado";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void process(Pose pose) {
        float[] t = pose.getTranslation();
        float[] f = pose.rotateVector(new float[]{0.0f, 1.0f, 0.0f});
        float fx = f[0];
        float fy = -f[2];
        float hl = (float) Math.hypot(fx, fy);
        float px = t[0];
        float py = -t[2];
        float pz = t[1];
        if (this.recenterReq || !this.refSet) {
            if (hl < 0.35f) {
                this.status = "6DoF: aponte o TOPO do celular para a frente (na horizontal) e toque em Recentrar";
                return;
            }
            this.ref = new float[]{px, py, pz};
            this.refHead = Math.atan2(fy, fx);
            this.refSet = true;
            this.recenterReq = false;
            this.smInit = false;
        }
        float dx = px - this.ref[0];
        float dy = py - this.ref[1];
        float du = pz - this.ref[2];
        double ch = Math.cos(this.refHead);
        double sh = Math.sin(this.refHead);
        this.tmp[0] = (float) ((((double) dx) * ch) + (((double) dy) * sh));
        this.tmp[1] = (float) ((((double) (-dx)) * sh) + (((double) dy) * ch));
        this.tmp[2] = du;
        if (!this.smInit) {
            for (int i = 0; i < 3; i++) {
                this.sm[i] = this.tmp[i];
            }
            this.smInit = true;
        } else {
            double err = Math.hypot(Math.hypot(this.tmp[0] - this.sm[0], this.tmp[1] - this.sm[1]), this.tmp[2] - this.sm[2]);
            float a = (float) RangesKt.coerceIn((18.0d * err) + 0.25d, 0.25d, 1.0d);
            int i2 = 0;
            while (i2 < 3) {
                float[] fArr = this.sm;
                fArr[i2] = fArr[i2] + ((this.tmp[i2] - this.sm[i2]) * a);
                i2++;
                t = t;
                dx = dx;
            }
        }
        float k = this.st.getPScale();
        this.st.setPosF(this.sm[RangesKt.coerceIn(this.st.getPSrc()[0], 0, 2)] * k * (this.st.getPInv()[0] ? -1.0f : 1.0f));
        this.st.setPosL(this.sm[RangesKt.coerceIn(this.st.getPSrc()[1], 0, 2)] * k * (this.st.getPInv()[1] ? -1.0f : 1.0f));
        this.st.setPosU(this.sm[RangesKt.coerceIn(this.st.getPSrc()[2], 0, 2)] * k * (this.st.getPInv()[2] ? -1.0f : 1.0f));
        this.st.setHasPos(true);
    }
}
