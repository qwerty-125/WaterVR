package com.stormvr.app;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.util.SizeF;
import android.view.Surface;
import android.view.TextureView;
import com.stormvr.app.applauncher.ExternalAppSession;
import com.stormvr.app.vrroom.HandTracker;
import com.stormvr.app.vrroom.HandsFrame;
import com.stormvr.app.vrroom.VrState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StormSaberCamera.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\f\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020/H\u0002J\u0018\u00103\u001a\u0002012\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001bH\u0003J5\u00106\u001a\u00020\u001f2\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u0001082\u0006\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\rH\u0002¢\u0006\u0002\u0010<J\b\u0010=\u001a\u00020\u000fH\u0002J\u001c\u0010>\u001a\u0002012\f\u0010?\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00105\u001a\u00020\u001bJ \u0010@\u001a\u0002012\u0006\u0010A\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001bH\u0002J\u0006\u0010B\u001a\u000201J\u0018\u0010C\u001a\u0002012\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/stormvr/app/StormSaberCamera;", "", "act", "Landroid/app/Activity;", "externalTracker", "Lkotlin/Function0;", "Lcom/stormvr/app/vrroom/HandTracker;", "poseProvider", "", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "device", "Landroid/hardware/camera2/CameraDevice;", "fx", "", "generation", "", "handler", "Landroid/os/Handler;", "hands", "Lcom/stormvr/app/vrroom/HandsFrame;", "getHands", "()Lcom/stormvr/app/vrroom/HandsFrame;", "handsInfo", "", "getHandsInfo", "()Ljava/lang/String;", "ownsTracker", "", "getOwnsTracker", "()Z", "previewSize", "Landroid/util/Size;", "reader", "Landroid/media/ImageReader;", "rh", "rw", "sensorOri", "session", "Landroid/hardware/camera2/CameraCaptureSession;", "<set-?>", "status", "getStatus", "thread", "Landroid/os/HandlerThread;", "tracker", "views", "", "Landroid/view/TextureView;", "applyTransform", "", "v", "openCamera", "gen", "wantHands", "pick", "sizes", "", "tw", "th", "aspect", "([Landroid/util/Size;IIF)Landroid/util/Size;", "rotation", "start", "preview", "startSession", "cam", "stop", "tryOpen", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StormSaberCamera {
    private final Activity act;
    private CameraDevice device;
    private final Function0<HandTracker> externalTracker;
    private float fx;
    private volatile int generation;
    private Handler handler;
    private final Function0<float[]> poseProvider;
    private Size previewSize;
    private ImageReader reader;
    private int rh;
    private int rw;
    private int sensorOri;
    private CameraCaptureSession session;
    private volatile String status;
    private HandlerThread thread;
    private HandTracker tracker;
    private VrState handState;
    private int handCap;

    /** Teto de FPS das mãos por causa do calor; 0 = sem teto. */
    final void setHandCap(int fps) {
        this.handCap = fps;
        if (this.handState != null) {
            this.handState.handHeatCap = fps;
        }
    }

    private List<? extends TextureView> views;

    public StormSaberCamera(Activity act, Function0<HandTracker> function0, Function0<float[]> function1) {
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.externalTracker = function0;
        this.poseProvider = function1;
        this.views = CollectionsKt.emptyList();
        this.previewSize = new Size(ExternalAppSession.W, ExternalAppSession.H);
        this.sensorOri = 90;
        this.fx = 600.0f;
        this.rw = 640;
        this.rh = 360;
        this.status = "";
    }

    public /* synthetic */ StormSaberCamera(Activity activity, Function0 function0, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i & 2) != 0 ? null : function0, (i & 4) != 0 ? null : function1);
    }

    public final String getStatus() {
        return this.status;
    }

    public final HandsFrame getHands() {
        HandTracker handTracker = this.tracker;
        if (handTracker != null) {
            return handTracker.getLatest();
        }
        return null;
    }

    public final String getHandsInfo() {
        String strInfo;
        HandTracker handTracker = this.tracker;
        return (handTracker == null || (strInfo = handTracker.info()) == null) ? "" : strInfo;
    }

    private final boolean getOwnsTracker() {
        return this.externalTracker == null;
    }

    public final void stop() {
        this.generation++;
        try {
            CameraCaptureSession cameraCaptureSession = this.session;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
            }
        } catch (Throwable th) {
        }
        try {
            CameraDevice cameraDevice = this.device;
            if (cameraDevice != null) {
                cameraDevice.close();
            }
        } catch (Throwable th2) {
        }
        try {
            ImageReader imageReader = this.reader;
            if (imageReader != null) {
                imageReader.close();
            }
        } catch (Throwable th3) {
        }
        this.session = null;
        this.device = null;
        this.reader = null;
        if (getOwnsTracker()) {
            try {
                HandTracker handTracker = this.tracker;
                if (handTracker != null) {
                    handTracker.stop();
                }
            } catch (Throwable th4) {
            }
        }
        this.tracker = null;
        try {
            HandlerThread handlerThread = this.thread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } catch (Throwable th5) {
        }
        this.thread = null;
        this.handler = null;
        for (TextureView v : this.views) {
            v.setSurfaceTextureListener(null);
        }
        this.views = CollectionsKt.emptyList();
    }

    public final void start(List<? extends TextureView> preview, final boolean wantHands) {
        Intrinsics.checkNotNullParameter(preview, "preview");
        stop();
        if (!preview.isEmpty() || wantHands) {
            final int gen = this.generation;
            this.views = preview;
            HandlerThread it = new HandlerThread("storm-saber-cam");
            it.start();
            this.thread = it;
            HandlerThread handlerThread = this.thread;
            Intrinsics.checkNotNull(handlerThread);
            this.handler = new Handler(handlerThread.getLooper());
            if (wantHands) {
                Function0<HandTracker> function0 = this.externalTracker;
                if (function0 != null) {
                    this.tracker = function0.invoke();
                } else {
                    VrState it2 = new VrState();
                    it2.setHandsOn(true);
                    it2.handHeatCap = this.handCap;
                    this.handState = it2;
                    HandPrefs handPrefs = HandPrefs.INSTANCE;
                    Context applicationContext = this.act.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    handPrefs.apply(applicationContext, it2);
                    Context applicationContext2 = this.act.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    HandTracker it3 = new HandTracker(applicationContext2, it2, new Function1<String, Unit>() { // from class: com.stormvr.app.StormSaberCamera.start.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            StormSaberCamera.this.status = msg;
                        }
                    });
                    it3.start();
                    this.tracker = it3;
                }
            }
            for (final TextureView v : preview) {
                v.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.stormvr.app.StormSaberCamera.start.4
                    @Override // android.view.TextureView.SurfaceTextureListener
                    public void onSurfaceTextureAvailable(SurfaceTexture s, int w, int h) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        StormSaberCamera.this.applyTransform(v);
                        StormSaberCamera.this.tryOpen(gen, wantHands);
                    }

                    @Override // android.view.TextureView.SurfaceTextureListener
                    public void onSurfaceTextureSizeChanged(SurfaceTexture s, int w, int h) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        StormSaberCamera.this.applyTransform(v);
                    }

                    @Override // android.view.TextureView.SurfaceTextureListener
                    public boolean onSurfaceTextureDestroyed(SurfaceTexture s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        return true;
                    }

                    @Override // android.view.TextureView.SurfaceTextureListener
                    public void onSurfaceTextureUpdated(SurfaceTexture s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                    }
                });
            }
            tryOpen(gen, wantHands);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryOpen(int gen, boolean wantHands) {
        if (gen != this.generation) {
            return;
        }
        Iterable $this$any$iv = this.views;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                TextureView it = (TextureView) element$iv;
                if (!it.isAvailable()) {
                    z = true;
                    break;
                }
            }
        }
        if (!z && this.device == null) {
            openCamera(gen, wantHands);
        }
    }

    private final Size pick(Size[] sizes, int tw, int th, float aspect) {
        Object minElem$iv = null;
        List all = sizes != null ? ArraysKt.toList(sizes) : null;
        if (all == null) {
            all = CollectionsKt.emptyList();
        }
        if (all.isEmpty()) {
            return new Size(tw, th);
        }
        Iterable $this$filter$iv = all;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            Size it2 = (Size) element$iv$iv;
            if (Math.abs((((float) it2.getWidth()) / ((float) it2.getHeight())) - aspect) < 0.04f) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Collection collection = (List) destination$iv$iv;
        if (collection.isEmpty()) {
            collection = all;
        }
        Iterable good = collection;
        Iterable $this$minByOrNull$iv = good;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Size it3 = (Size) minElem$iv;
                int minValue$iv = Math.abs((it3.getWidth() * it3.getHeight()) - (tw * th));
                do {
                    Object e$iv = iterator$iv.next();
                    Size it4 = (Size) e$iv;
                    int v$iv = Math.abs((it4.getWidth() * it4.getHeight()) - (tw * th));
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        }
        Size size = (Size) minElem$iv;
        return size == null ? (Size) all.get(0) : size;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0042  */
    private final void openCamera(final int gen, final boolean wantHands) {
        float f;
        Float fFirstOrNull;
        Object element$iv;
        boolean z;
        try {
            Object systemService = this.act.getSystemService("camera");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
            CameraManager cm = (CameraManager) systemService;
            String strChosenId = HandCameras.INSTANCE.chosenId(this.act);
            if (strChosenId == null) {
                Object[] cameraIdList = cm.getCameraIdList();
                Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
                Object[] $this$firstOrNull$iv = cameraIdList;
                int length = $this$firstOrNull$iv.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        element$iv = null;
                        break;
                    }
                    element$iv = $this$firstOrNull$iv[i];
                    String it = (String) element$iv;
                    Integer num = (Integer) cm.getCameraCharacteristics(it).get(CameraCharacteristics.LENS_FACING);
                    if (num == null) {
                        z = false;
                    } else {
                        z = true;
                        if (num.intValue() != 1) {
                            z = false;
                        }
                    }
                    if (z) {
                        break;
                    } else {
                        i++;
                    }
                }
                strChosenId = (String) element$iv;
                if (strChosenId == null) {
                    String[] cameraIdList2 = cm.getCameraIdList();
                    Intrinsics.checkNotNullExpressionValue(cameraIdList2, "getCameraIdList(...)");
                    strChosenId = (String) ArraysKt.firstOrNull(cameraIdList2);
                    if (strChosenId == null) {
                        StormSaberCamera $this$openCamera_u24lambda_u248 = this;
                        $this$openCamera_u24lambda_u248.status = "sem câmera";
                        return;
                    }
                }
            }
            String id = strChosenId;
            CameraCharacteristics ch = cm.getCameraCharacteristics(id);
            Intrinsics.checkNotNullExpressionValue(ch, "getCameraCharacteristics(...)");
            Integer num2 = (Integer) ch.get(CameraCharacteristics.SENSOR_ORIENTATION);
            this.sensorOri = num2 == null ? 90 : num2.intValue();
            StreamConfigurationMap map = (StreamConfigurationMap) ch.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            this.previewSize = pick(map != null ? map.getOutputSizes(SurfaceTexture.class) : null, ExternalAppSession.W, ExternalAppSession.H, 1.7777778f);
            float pa = (float) this.previewSize.getWidth() / this.previewSize.getHeight();
            Size rs = pick(map != null ? map.getOutputSizes(35) : null, 640, (int) (640 / pa), pa);
            this.rw = rs.getWidth();
            this.rh = rs.getHeight();
            float[] fArr = (float[]) ch.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
            float fmm = (fArr == null || (fFirstOrNull = ArraysKt.firstOrNull(fArr)) == null) ? 4.5f : fFirstOrNull.floatValue();
            SizeF phys = (SizeF) ch.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
            Rect arr = (Rect) ch.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (phys == null || arr == null || phys.getWidth() <= 0.0f) {
                f = this.rw * 0.9f;
            } else {
                float fArr2 = (arr.width() * fmm) / phys.getWidth();
                float oa = (float) this.rw / this.rh;
                float aa = (float) arr.width() / arr.height();
                float cropW = oa >= aa ? arr.width() : arr.height() * oa;
                f = (this.rw * fArr2) / cropW;
            }
            this.fx = f;
            for (TextureView v : this.views) {
                applyTransform(v);
            }
            try {
                cm.openCamera(id, new CameraDevice.StateCallback() { // from class: com.stormvr.app.StormSaberCamera.openCamera.1
                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onOpened(CameraDevice cam) {
                        Intrinsics.checkNotNullParameter(cam, "cam");
                        if (gen != StormSaberCamera.this.generation) {
                            cam.close();
                        } else {
                            StormSaberCamera.this.device = cam;
                            StormSaberCamera.this.startSession(cam, gen, wantHands);
                        }
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onDisconnected(CameraDevice cam) {
                        Intrinsics.checkNotNullParameter(cam, "cam");
                        cam.close();
                        if (StormSaberCamera.this.device == cam) {
                            StormSaberCamera.this.device = null;
                        }
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onError(CameraDevice cam, int error) {
                        Intrinsics.checkNotNullParameter(cam, "cam");
                        cam.close();
                        if (StormSaberCamera.this.device == cam) {
                            StormSaberCamera.this.device = null;
                        }
                        StormSaberCamera.this.status = "erro da câmera (" + error + ")";
                    }
                }, this.handler);
            } catch (Throwable t) {
                this.status = "câmera: " + t.getClass().getSimpleName();
            }
        } catch (Throwable t) {
            this.status = "câmera: " + t.getClass().getSimpleName();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startSession(final CameraDevice cam, final int gen, boolean wantHands) {
        try {
            final ArrayList<Surface> surfaces = new ArrayList<>();
            for (TextureView v : this.views) {
                SurfaceTexture st = v.getSurfaceTexture();
                if (st != null) {
                    st.setDefaultBufferSize(this.previewSize.getWidth(), this.previewSize.getHeight());
                    surfaces.add(new Surface(st));
                }
            }
            if (wantHands && this.tracker != null) {
                ImageReader r = ImageReader.newInstance(this.rw, this.rh, 35, 2);
                Intrinsics.checkNotNullExpressionValue(r, "newInstance(...)");
                r.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.stormvr.app.StormSaberCamera$$ExternalSyntheticLambda1
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) {
                        StormSaberCamera.startSession$lambda$9(StormSaberCamera.this, gen, imageReader);
                    }
                }, this.handler);
                this.reader = r;
                surfaces.add(r.getSurface());
            }
            if (surfaces.isEmpty()) {
                return;
            }
            cam.createCaptureSession(surfaces, new CameraCaptureSession.StateCallback() { // from class: com.stormvr.app.StormSaberCamera.startSession.2
                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigured(CameraCaptureSession s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    if (gen != StormSaberCamera.this.generation) {
                        s.close();
                        return;
                    }
                    StormSaberCamera.this.session = s;
                    try {
                        CaptureRequest.Builder rq = cam.createCaptureRequest(1);
                        Intrinsics.checkNotNullExpressionValue(rq, "createCaptureRequest(...)");
                        for (Surface sf : surfaces) {
                            rq.addTarget(sf);
                        }
                        rq.set(CaptureRequest.CONTROL_AF_MODE, 3);
                        s.setRepeatingRequest(rq.build(), null, StormSaberCamera.this.handler);
                    } catch (Throwable t) {
                        StormSaberCamera.this.status = "câmera: " + t.getClass().getSimpleName();
                    }
                }

                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigureFailed(CameraCaptureSession s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    StormSaberCamera.this.status = "falha ao configurar a câmera";
                }
            }, this.handler);
        } catch (Throwable t) {
            this.status = "câmera: " + t.getClass().getSimpleName();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSession$lambda$9(final StormSaberCamera this$0, int $gen, ImageReader rd) {
        Image imgValor;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            imgValor = rd.acquireLatestImage();
        } catch (Throwable th) {
            imgValor = null;
        }
        final Image img = imgValor;
        if (img != null) {
            try {
                HandTracker tr = this$0.tracker;
                if (tr != null && tr.getReady() && $gen == this$0.generation) {
                    tr.submit(new Function1<HandTracker.Job, Unit>() { // from class: com.stormvr.app.StormSaberCamera$startSession$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HandTracker.Job job) {
                            invoke2(job);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(HandTracker.Job j) {
                            Intrinsics.checkNotNullParameter(j, "j");
                            j.copyFrom(img);
                            Function0 pp = this$0.poseProvider;
                            if (pp != null) {
                                System.arraycopy(pp.invoke(), 0, j.getPose(), 0, 16);
                            } else {
                                Arrays.fill(j.getPose(), 0.0f);
                                j.getPose()[0] = 1.0f;
                                j.getPose()[9] = -1.0f;
                                j.getPose()[6] = 1.0f;
                                j.getPose()[15] = 1.0f;
                            }
                            j.setFx(this$0.fx);
                            j.setFy(this$0.fx);
                            j.setCx(this$0.rw / 2.0f);
                            j.setCy(this$0.rh / 2.0f);
                            j.setRot(this$0.rotation());
                            j.setTsNs(img.getTimestamp());
                            j.setSubmitNs(System.nanoTime());
                        }
                    });
                }
            } catch (Throwable th2) {
            }
            img.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int rotation() {
        int deg;
        switch (this.act.getWindowManager().getDefaultDisplay().getRotation()) {
            case 1:
                deg = 90;
                break;
            case 2:
                deg = 180;
                break;
            case 3:
                deg = 270;
                break;
            default:
                deg = 0;
                break;
        }
        return (((this.sensorOri - deg) % 360) + 360) % 360;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyTransform(final TextureView v) {
        this.act.runOnUiThread(new Runnable() { // from class: com.stormvr.app.StormSaberCamera$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                StormSaberCamera.applyTransform$lambda$10(v, StormSaberCamera.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyTransform$lambda$10(TextureView v, StormSaberCamera this$0) {
        Intrinsics.checkNotNullParameter(v, "$v");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        float vw = v.getWidth();
        float vh = v.getHeight();
        if (vw <= 0.0f || vh <= 0.0f) {
            return;
        }
        int rot = this$0.act.getWindowManager().getDefaultDisplay().getRotation();
        float cx = vw / 2.0f;
        float cy = vh / 2.0f;
        Matrix m = new Matrix();
        RectF viewRect = new RectF(0.0f, 0.0f, vw, vh);
        RectF bufferRect = new RectF(0.0f, 0.0f, this$0.previewSize.getHeight(), this$0.previewSize.getWidth());
        bufferRect.offset(cx - bufferRect.centerX(), cy - bufferRect.centerY());
        m.setRectToRect(viewRect, bufferRect, Matrix.ScaleToFit.FILL);
        float scale = Math.max(vh / this$0.previewSize.getHeight(), vw / this$0.previewSize.getWidth());
        m.postScale(scale, scale, cx, cy);
        m.postRotate(((rot - 2) * 90.0f) + (this$0.sensorOri == 270 ? 180.0f : 0.0f), cx, cy);
        v.setTransform(m);
    }
}
