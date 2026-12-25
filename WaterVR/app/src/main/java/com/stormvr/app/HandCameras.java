package com.stormvr.app;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.util.SizeF;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandCameras.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0010"}, d2 = {"Lcom/stormvr/app/HandCameras;", "", "()V", "chosenId", "", "ctx", "Landroid/content/Context;", "describe", "fovDeg", "", "ch", "Landroid/hardware/camera2/CameraCharacteristics;", "list", "", "Lcom/stormvr/app/HandCameras$Cam;", "Cam", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandCameras {
    public static final HandCameras INSTANCE = new HandCameras();

    /* JADX INFO: compiled from: HandCameras.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/stormvr/app/HandCameras$Cam;", "", "id", "", "fovDeg", "", "focalMm", "(Ljava/lang/String;FF)V", "getFocalMm", "()F", "getFovDeg", "getId", "()Ljava/lang/String;", "label", "getLabel", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Cam {
        private final float focalMm;
        private final float fovDeg;
        private final String id;

        public Cam(String id, float fovDeg, float focalMm) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.fovDeg = fovDeg;
            this.focalMm = focalMm;
        }

        public final float getFocalMm() {
            return this.focalMm;
        }

        public final float getFovDeg() {
            return this.fovDeg;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLabel() {
            String str;
            String str2 = this.id;
            int i = (int) this.fovDeg;
            if (this.fovDeg >= 100.0f) {
                str = "  (ultra grande-angular)";
            } else {
                str = this.fovDeg >= 75.0f ? "  (grande-angular)" : "";
            }
            return "Câmera " + str2 + "  ·  " + i + "°" + str;
        }
    }

    private HandCameras() {
    }

    public final float fovDeg(CameraCharacteristics ch) {
        Float fFirstOrNull;
        Intrinsics.checkNotNullParameter(ch, "ch");
        float[] fArr = (float[]) ch.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        if (fArr == null || (fFirstOrNull = ArraysKt.firstOrNull(fArr)) == null) {
            return 0.0f;
        }
        float focal = fFirstOrNull.floatValue();
        SizeF phys = (SizeF) ch.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
        if (phys == null) {
            return 0.0f;
        }
        float w = Math.max(phys.getWidth(), phys.getHeight());
        if (focal <= 0.0f || w <= 0.0f) {
            return 0.0f;
        }
        return (float) Math.toDegrees(Math.atan(w / (2.0f * focal)) * 2.0d);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0083  */
    /* JADX WARN: Code duplicated, block: B:20:0x008a A[Catch: all -> 0x00b6, TryCatch #0 {all -> 0x00b6, blocks: (B:3:0x0008, B:5:0x0030, B:20:0x008a, B:21:0x008f, B:8:0x0051, B:11:0x005e, B:13:0x0075, B:15:0x007e, B:17:0x0084, B:22:0x009b), top: B:27:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008f A[SYNTHETIC] */
    public final List<Cam> list(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            CameraManager cm = (CameraManager) ctx.getSystemService("camera");
            List<Cam> cams = new ArrayList<>();
            for (String id : cm.getCameraIdList()) {
                CameraCharacteristics ch = cm.getCameraCharacteristics(id);
                Integer facing = (Integer) ch.get(CameraCharacteristics.LENS_FACING);
                if (facing != null && facing.intValue() == 1) {
                    float fov = INSTANCE.fovDeg(ch);
                    float[] focals = (float[]) ch.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
                    Float focal = focals != null ? ArraysKt.firstOrNull(focals) : null;
                    cams.add(new Cam(id, fov, focal != null ? focal.floatValue() : 0.0f));
                }
            }
            return CollectionsKt.sortedWith(cams, new Comparator() { // from class: com.stormvr.app.HandCameras$list$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    HandCameras.Cam it = (HandCameras.Cam) t2;
                    HandCameras.Cam it2 = (HandCameras.Cam) t;
                    return ComparisonsKt.compareValues(Float.valueOf(it.getFovDeg()), Float.valueOf(it2.getFovDeg()));
                }
            });
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
    }

    public final String chosenId(Context ctx) {
        Cam it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        List<Cam> list = list(ctx);
        String pref = new Prefs(ctx).getHandCam();
        boolean z = true;
        if (pref.length() > 0) {
            List<Cam> $this$any$iv = list;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it2.next();
                    it = (Cam) element$iv;
                } while (!Intrinsics.areEqual(it.getId(), pref));
            } else {
                z = false;
            }
            if (z) {
                return pref;
            }
        }
        Cam cam = (Cam) CollectionsKt.firstOrNull((List) list);
        if (cam != null) {
            return cam.getId();
        }
        return null;
    }

    public final String describe(Context ctx) {
        Object element$iv;
        Cam it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        boolean auto = new Prefs(ctx).getHandCam().length() == 0;
        Iterable $this$firstOrNull$iv = list(ctx);
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Cam) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), INSTANCE.chosenId(ctx)));
        Cam c = (Cam) element$iv;
        if (c != null) {
            return (auto ? "Automática → " : "") + c.getLabel();
        }
        if (auto) {
            return "Automática (maior campo de visão)";
        }
        return "câmera " + new Prefs(ctx).getHandCam() + " (indisponível)";
    }
}
