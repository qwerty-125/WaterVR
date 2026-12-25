package com.stormvr.app;

import com.stormvr.app.vrroom.ThermalGovernor;
import android.widget.TextView;
import android.view.WindowManager;
import android.view.View;
import android.view.Gravity;
import android.util.Log;
import android.graphics.Color;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.TextureView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.stormvr.app.vrroom.HandsFrame;
import com.stormvr.app.vrroom.StormSaberPane;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StormSaberActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0097\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b*\u0001'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020.H\u0002J\"\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\b\u00103\u001a\u0004\u0018\u000104H\u0015J\u0012\u00105\u001a\u00020.2\b\u00106\u001a\u0004\u0018\u000107H\u0014J\b\u00108\u001a\u00020.H\u0014J-\u00109\u001a\u00020.2\u0006\u00101\u001a\u00020\u00042\u000e\u0010:\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0\u00142\u0006\u0010<\u001a\u00020=H\u0016¢\u0006\u0002\u0010>J\b\u0010?\u001a\u00020.H\u0014J\u0010\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020\u0007H\u0016J\u0010\u0010B\u001a\u00020.2\u0006\u0010C\u001a\u00020\u0007H\u0002J\b\u0010D\u001a\u00020.H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/stormvr/app/StormSaberActivity;", "Landroid/app/Activity;", "()V", "REQ_SONG_DIR", "", "REQ_SONG_ZIP", "camAr", "", "camCheckMs", "", "camHands", "camHost", "Landroid/widget/LinearLayout;", "camStereo", "camera", "Lcom/stormvr/app/StormSaberCamera;", "extras", "Lcom/stormvr/app/HeadExtras;", "gyroOn", "handDir", "", "", "[[F", "handHave", "", "handOn", "handler", "Landroid/os/Handler;", "have", "head", "Lcom/stormvr/app/HeadTracker;", "hq", "lastMs", "lookFixed", "pane", "Lcom/stormvr/app/vrroom/StormSaberPane;", "sp", "sy", "tick", "com/stormvr/app/StormSaberActivity$tick$1", "Lcom/stormvr/app/StormSaberActivity$tick$1;", "warnedNoGyro", "yaw0", "yawRef", "", "applyCamera", "", "applyGyro", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "b", "Landroid/os/Bundle;", "onPause", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "onWindowFocusChanged", "hasFocus", "pickSongs", "folder", "updateHandSabers", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StormSaberActivity extends Activity {
    private final int REQ_SONG_DIR;
    private final int REQ_SONG_ZIP;
    private boolean camAr;
    private long camCheckMs;
    private boolean camHands;
    private LinearLayout camHost;
    private boolean camStereo = true;
    private StormSaberCamera camera;
    private ThermalGovernor thermal;
    private boolean heatPaused;
    private LinearLayout heatNote;
    private final Runnable hideHeatNote = () -> this.heatNote.setVisibility(View.GONE);

    /** Mesma proteção da Sala VR, com a mesma chave de ligar e desligar. */
    private void startHeatGuard() {
        this.heatPaused = false;
        applyHeat(0);
        if (!getSharedPreferences("vrroom", 0).getBoolean("heatguard", true)) {
            return;
        }
        this.thermal = new ThermalGovernor(this, (level, temp) -> {
            onHeat(level, temp);
            return Unit.INSTANCE;
        });
        this.thermal.start();
    }

    private void stopHeatGuard() {
        if (this.thermal != null) {
            this.thermal.stop();
            this.thermal = null;
        }
        this.handler.removeCallbacks(this.hideHeatNote);
        this.heatNote.setVisibility(View.GONE);
    }

    private void applyHeat(int level) {
        boolean limit = ThermalGovernor.limits(level, false, true);
        this.camera.setHandCap(limit ? ThermalGovernor.handCap(level) : 0);
        WindowManager.LayoutParams lp = getWindow().getAttributes();
        float hz = limit ? 60.0f : 0.0f;
        if (lp.preferredRefreshRate != hz) {
            lp.preferredRefreshRate = hz;
            getWindow().setAttributes(lp);
        }
    }

    private void onHeat(int level, float temp) {
        boolean wasLimited = getWindow().getAttributes().preferredRefreshRate > 0.0f;
        applyHeat(level);
        boolean pause = ThermalGovernor.pausesCamera(level, true, this.heatPaused);
        Log.i("StormSaber", "calor: nível " + level + ", bateria " + temp + " °C, câmera " + (pause ? "pausada" : "liberada"));
        String t = String.format("%.1f", temp);
        if (pause != this.heatPaused) {
            this.heatPaused = pause;
            boolean usesCamera = this.pane.getArMode() || new Prefs(this).getSaberHands();
            if (usesCamera) {
                applyCamera();
            }
            heatNotice(!pause ? "Celular esfriou." + (usesCamera ? " Câmera e mãos de volta." : "")
                    : "Celular quente demais (bateria " + t + " °C)." + (usesCamera ? " Câmera e mãos pausadas." : "") + " Tire os óculos e deixe esfriar.");
        } else if (!pause && level >= 2 && !wasLimited) {
            heatNotice("Celular esquentando (bateria " + t + " °C): jogo a 60 FPS para esfriar.");
        }
    }

    private TextView heatText() {
        TextView v = new TextView(this);
        v.setTextColor(-1);
        v.setTextSize(15.0f);
        v.setGravity(Gravity.CENTER);
        v.setBackgroundColor(Color.argb(215, 20, 24, 28));
        v.setPadding(24, 16, 24, 16);
        return v;
    }

    private void buildHeatNote(FrameLayout root) {
        this.heatNote = new LinearLayout(this);
        this.heatNote.setVisibility(View.GONE);
        for (int i = 0; i < 2; i++) {
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1.0f);
            int m = getResources().getDisplayMetrics().widthPixels / 12;
            lp.setMargins(m, 0, m, 0);
            this.heatNote.addView(heatText(), lp);
        }
        root.addView(this.heatNote, new FrameLayout.LayoutParams(-1, -2, Gravity.CENTER_VERTICAL));
    }

    /** Em estéreo o aviso aparece uma vez para cada olho. */
    private void heatNotice(String text) {
        for (int i = 0; i < 2; i++) {
            TextView v = (TextView) this.heatNote.getChildAt(i);
            v.setText(text);
            v.setVisibility(i == 0 || this.pane.getStereo() ? View.VISIBLE : View.GONE);
        }
        this.heatNote.setVisibility(View.VISIBLE);
        this.handler.removeCallbacks(this.hideHeatNote);
        this.handler.postDelayed(this.hideHeatNote, 12000L);
    }

    private HeadExtras extras;
    private boolean gyroOn;
    private final float[][] handDir;
    private final boolean[] handHave;
    private final boolean[] handOn;
    final Handler handler;
    private final boolean[] have;
    private HeadTracker head;
    private final float[] hq;
    private long lastMs;
    private boolean lookFixed;
    private StormSaberPane pane;
    private final float[] sp;
    private final float[] sy;
    private final Runnable tick;
    private boolean warnedNoGyro;
    private final float[] yaw0;
    private float yawRef;

    /* JADX WARN: Type inference failed for: r0v6, types: [com.stormvr.app.StormSaberActivity$tick$1] */
    public StormSaberActivity() {
        float[][] fArr = new float[2][];
        for (int i = 0; i < 2; i++) {
            fArr[i] = new float[3];
        }
        this.handDir = fArr;
        this.handHave = new boolean[2];
        this.handOn = new boolean[2];
        this.handler = new Handler(Looper.getMainLooper());
        this.yaw0 = new float[2];
        this.have = new boolean[2];
        this.sy = new float[2];
        this.sp = new float[2];
        this.hq = new float[4];
        this.yawRef = Float.NaN;
        this.tick = new Runnable() { // from class: com.stormvr.app.StormSaberActivity$tick$1
            /* JADX WARN: Code duplicated, block: B:140:0x03d5  */
            @Override // java.lang.Runnable
            public void run() {
                StormSaberPane stormSaberPane;
                float lean;
                float drop;
                long now = SystemClock.uptimeMillis();
                float dt = RangesKt.coerceIn(now - StormSaberActivity.this.lastMs, 1L, 50L) / 1000.0f;
                StormSaberActivity.this.lastMs = now;
                StormSaberActivity stormSaberActivity = StormSaberActivity.this;
                HeadTracker headTracker = stormSaberActivity.head;
                if (headTracker == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("head");
                    headTracker = null;
                }
                headTracker.setDisplayRotation(stormSaberActivity.getWindowManager().getDefaultDisplay().getRotation());
                String str = "pane";
                if (StormSaberActivity.this.gyroOn) {
                    HeadTracker headTracker2 = StormSaberActivity.this.head;
                    if (headTracker2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("head");
                        headTracker2 = null;
                    }
                    if (headTracker2.getHasData()) {
                        HeadTracker headTracker3 = StormSaberActivity.this.head;
                        if (headTracker3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("head");
                            headTracker3 = null;
                        }
                        headTracker3.read(StormSaberActivity.this.hq);
                        float w = StormSaberActivity.this.hq[0];
                        float x = StormSaberActivity.this.hq[1];
                        float y = StormSaberActivity.this.hq[2];
                        float z = StormSaberActivity.this.hq[3];
                        float fx = ((x * z) + (w * y)) * (-2.0f);
                        float fy = ((y * z) - (w * x)) * (-2.0f);
                        float fz = -(1.0f - (((x * x) + (y * y)) * 2.0f));
                        float yaw = (float) Math.toDegrees(Math.atan2(-fx, -fz));
                        float pitch = (float) Math.toDegrees(Math.asin(RangesKt.coerceIn(fy, -1.0d, 1.0d)));
                        if (Float.isNaN(StormSaberActivity.this.yawRef)) {
                            StormSaberActivity.this.yawRef = yaw;
                        }
                        float dyw = yaw - StormSaberActivity.this.yawRef;
                        while (dyw > 180.0f) {
                            dyw -= 360.0f;
                        }
                        while (dyw < -180.0f) {
                            dyw += 360.0f;
                        }
                        StormSaberPane stormSaberPane2 = StormSaberActivity.this.pane;
                        if (stormSaberPane2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pane");
                            stormSaberPane2 = null;
                        }
                        stormSaberPane2.setHeadAttitude(HeadAttitude.INSTANCE.rollRightDeg(StormSaberActivity.this.hq), pitch);
                        if (StormSaberActivity.this.lookFixed) {
                            StormSaberPane stormSaberPane3 = StormSaberActivity.this.pane;
                            if (stormSaberPane3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pane");
                                stormSaberPane3 = null;
                            }
                            stormSaberPane3.setHead(0.0f, 0.0f);
                        } else {
                            StormSaberPane stormSaberPane4 = StormSaberActivity.this.pane;
                            if (stormSaberPane4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pane");
                                stormSaberPane4 = null;
                            }
                            stormSaberPane4.setHead(dyw, pitch);
                        }
                        HeadExtras headExtras = StormSaberActivity.this.extras;
                        if (headExtras == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("extras");
                            headExtras = null;
                        }
                        if (headExtras.getActive()) {
                            HeadExtras headExtras2 = StormSaberActivity.this.extras;
                            if (headExtras2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("extras");
                                headExtras2 = null;
                            }
                            headExtras2.updateLean(StormSaberActivity.this.hq);
                            StormSaberPane stormSaberPane5 = StormSaberActivity.this.pane;
                            if (stormSaberPane5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pane");
                                stormSaberPane5 = null;
                            }
                            HeadExtras headExtras3 = StormSaberActivity.this.extras;
                            if (headExtras3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("extras");
                                headExtras3 = null;
                            }
                            if (headExtras3.getLeanOn()) {
                                HeadExtras headExtras4 = StormSaberActivity.this.extras;
                                if (headExtras4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("extras");
                                    headExtras4 = null;
                                }
                                lean = headExtras4.getLean();
                            } else {
                                lean = 0.0f;
                            }
                            HeadExtras headExtras5 = StormSaberActivity.this.extras;
                            if (headExtras5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("extras");
                                headExtras5 = null;
                            }
                            if (headExtras5.getBaroOn()) {
                                HeadExtras headExtras6 = StormSaberActivity.this.extras;
                                if (headExtras6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("extras");
                                    headExtras6 = null;
                                }
                                drop = headExtras6.getDrop();
                            } else {
                                drop = 0.0f;
                            }
                            stormSaberPane5.setBody(lean, drop);
                        } else {
                            StormSaberPane stormSaberPane6 = StormSaberActivity.this.pane;
                            if (stormSaberPane6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pane");
                                stormSaberPane6 = null;
                            }
                            stormSaberPane6.setBody(0.0f, 0.0f);
                        }
                    }
                }
                int i2 = 0;
                while (i2 < 2) {
                    ControllerState c = ControllerHub.INSTANCE.hand(i2 == 0);
                    if (!c.active()) {
                        StormSaberActivity.this.have[i2] = false;
                        StormSaberPane stormSaberPane7 = StormSaberActivity.this.pane;
                        if (stormSaberPane7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str);
                            stormSaberPane7 = null;
                        }
                        if (!stormSaberPane7.fingerHolds(i2)) {
                            StormSaberPane stormSaberPane8 = StormSaberActivity.this.pane;
                            if (stormSaberPane8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(str);
                                stormSaberPane8 = null;
                            }
                            stormSaberPane8.setSaber(i2, 0.0f, 1.0f, 0.0f, false);
                            StormSaberPane stormSaberPane9 = StormSaberActivity.this.pane;
                            if (stormSaberPane9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(str);
                                stormSaberPane9 = null;
                            }
                            stormSaberPane9.setTrigger(i2, false);
                        }
                    } else {
                        StormSaberPane stormSaberPane10 = StormSaberActivity.this.pane;
                        if (stormSaberPane10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str);
                            stormSaberPane10 = null;
                        }
                        stormSaberPane10.setTrigger(i2, (c.getButtons() & 2) != 0);
                        if (!StormSaberActivity.this.have[i2]) {
                            StormSaberActivity.this.have[i2] = true;
                            StormSaberActivity.this.yaw0[i2] = c.getYaw();
                            StormSaberActivity.this.sy[i2] = 0.0f;
                            StormSaberActivity.this.sp[i2] = c.getPitch();
                        }
                        float ey = (c.getYaw() - StormSaberActivity.this.yaw0[i2]) - StormSaberActivity.this.sy[i2];
                        while (ey > 180.0f) {
                            ey -= 360.0f;
                        }
                        float ey2 = ey;
                        while (ey2 < -180.0f) {
                            ey2 += 360.0f;
                        }
                        float ep = c.getPitch() - StormSaberActivity.this.sp[i2];
                        float err = (float) Math.sqrt((ey2 * ey2) + (ep * ep));
                        float al = 1.0f - ((float) Math.exp((-dt) / (0.05f / ((err / 6.0f) + 1.0f))));
                        float[] fArr2 = StormSaberActivity.this.sy;
                        fArr2[i2] = fArr2[i2] + (ey2 * al);
                        float[] fArr3 = StormSaberActivity.this.sp;
                        fArr3[i2] = fArr3[i2] + (ep * al);
                        float yr = (float) Math.toRadians(StormSaberActivity.this.sy[i2]);
                        float pr = (float) Math.toRadians(StormSaberActivity.this.sp[i2]);
                        StormSaberPane stormSaberPane11 = StormSaberActivity.this.pane;
                        if (stormSaberPane11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str);
                            stormSaberPane11 = null;
                        }
                        float fCos = ((float) Math.cos(pr)) * (-((float) Math.sin(yr)));
                        float yr2 = ((float) Math.cos(pr)) * ((float) Math.cos(yr));
                        float err2 = (float) Math.sin(pr);
                        stormSaberPane11.setSaber(i2, fCos, yr2, err2, true);
                    }
                    i2++;
                    str = str;
                }
                String str2 = str;
                if (StormSaberActivity.this.camHands) {
                    StormSaberActivity.this.updateHandSabers();
                }
                if (now - StormSaberActivity.this.camCheckMs > 500) {
                    StormSaberActivity.this.camCheckMs = now;
                    StormSaberPane stormSaberPane12 = StormSaberActivity.this.pane;
                    if (stormSaberPane12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str2);
                        stormSaberPane12 = null;
                    }
                    if (stormSaberPane12.getArMode() != StormSaberActivity.this.camAr || new Prefs(StormSaberActivity.this).getSaberHands() != StormSaberActivity.this.camHands) {
                        StormSaberActivity.this.applyCamera();
                    } else {
                        StormSaberPane stormSaberPane13 = StormSaberActivity.this.pane;
                        if (stormSaberPane13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str2);
                            stormSaberPane = null;
                        } else {
                            stormSaberPane = stormSaberPane13;
                        }
                        if (stormSaberPane.getStereo() != StormSaberActivity.this.camStereo) {
                            StormSaberActivity.this.applyCamera();
                        }
                    }
                    StormSaberActivity.this.applyGyro();
                }
                StormSaberActivity.this.handler.postDelayed(this, 8L);
            }
        };
        this.REQ_SONG_ZIP = 8801;
        this.REQ_SONG_DIR = 8802;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyGyro() {
        HeadTracker headTracker = this.head;
        StormSaberPane stormSaberPane = null;
        HeadTracker headTracker2 = null;
        if (headTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("head");
            headTracker = null;
        }
        boolean zAvailable = headTracker.available();
        boolean z = new Prefs(this).getSaberGyro() && zAvailable;
        if (!zAvailable && new Prefs(this).getSaberGyro() && !this.warnedNoGyro) {
            this.warnedNoGyro = true;
            Toast.makeText(this, "Este celular não tem sensor de rotação: o StormSaber segue sem giroscópio (cena fixa; sabres por controle, mãos ou toque).", 1).show();
        }
        if (z == this.gyroOn) {
            return;
        }
        this.gyroOn = z;
        if (!z) {
            HeadTracker headTracker3 = this.head;
            if (headTracker3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("head");
                headTracker3 = null;
            }
            headTracker3.stop();
            StormSaberPane stormSaberPane2 = this.pane;
            if (stormSaberPane2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pane");
                stormSaberPane2 = null;
            }
            stormSaberPane2.setHead(0.0f, 0.0f);
            StormSaberPane stormSaberPane3 = this.pane;
            if (stormSaberPane3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pane");
                stormSaberPane3 = null;
            }
            stormSaberPane3.setHeadAttitude(0.0f, 0.0f);
            StormSaberPane stormSaberPane4 = this.pane;
            if (stormSaberPane4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pane");
            } else {
                stormSaberPane = stormSaberPane4;
            }
            stormSaberPane.setBody(0.0f, 0.0f);
            return;
        }
        HeadTracker headTracker4 = this.head;
        if (headTracker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("head");
        } else {
            headTracker2 = headTracker4;
        }
        headTracker2.start();
        this.yawRef = Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateHandSabers() {
        long nowNs;
        StormSaberPane stormSaberPane;
        StormSaberCamera stormSaberCamera = this.camera;
        if (stormSaberCamera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
            stormSaberCamera = null;
        }
        HandsFrame fr = stormSaberCamera.getHands();
        long nowNs2 = System.nanoTime();
        int h = 0;
        while (h < 2) {
            boolean ok = fr != null && fr.getValid()[h] && nowNs2 - fr.getArrivalNs() < 300000000;
            if (ok) {
                Intrinsics.checkNotNull(fr);
                float[] p = fr.getPts()[h];
                float dx = p[27] - p[0];
                float dy = p[28] - p[1];
                float dz = p[29] - p[2];
                nowNs = nowNs2;
                float n = RangesKt.coerceAtLeast((float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz)), 1.0E-4f);
                float dx2 = dx / n;
                float dy2 = dy / n;
                float dz2 = dz / n;
                float[] d = this.handDir[h];
                if (!this.handHave[h]) {
                    d[0] = dx2;
                    d[1] = dy2;
                    d[2] = dz2;
                    this.handHave[h] = true;
                } else {
                    d[0] = d[0] + ((dx2 - d[0]) * 0.45f);
                    d[1] = d[1] + ((dy2 - d[1]) * 0.45f);
                    d[2] = d[2] + ((dz2 - d[2]) * 0.45f);
                }
                float m = RangesKt.coerceAtLeast((float) Math.sqrt((d[0] * d[0]) + (d[1] * d[1]) + (d[2] * d[2])), 1.0E-4f);
                StormSaberPane stormSaberPane2 = this.pane;
                if (stormSaberPane2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pane");
                    stormSaberPane2 = null;
                }
                stormSaberPane2.setSaber(h, d[0] / m, d[1] / m, d[2] / m, true);
                this.handOn[h] = true;
            } else {
                nowNs = nowNs2;
                if (this.handOn[h]) {
                    this.handOn[h] = false;
                    this.handHave[h] = false;
                    StormSaberPane stormSaberPane3 = this.pane;
                    if (stormSaberPane3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pane");
                        stormSaberPane3 = null;
                    }
                    if (!stormSaberPane3.fingerHolds(h)) {
                        if (!ControllerHub.INSTANCE.hand(h == 0).active()) {
                            StormSaberPane stormSaberPane4 = this.pane;
                            if (stormSaberPane4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pane");
                                stormSaberPane = null;
                            } else {
                                stormSaberPane = stormSaberPane4;
                            }
                            stormSaberPane.setSaber(h, 0.0f, 1.0f, 0.0f, false);
                        }
                    }
                }
            }
            h++;
            nowNs2 = nowNs;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyCamera() {
        StormSaberPane stormSaberPane = this.pane;
        StormSaberCamera stormSaberCamera = null;
        if (stormSaberPane == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pane");
            stormSaberPane = null;
        }
        boolean wantAr = stormSaberPane.getArMode();
        boolean wantHands = new Prefs(this).getSaberHands();
        this.camAr = wantAr;
        this.camHands = wantHands;
        StormSaberPane stormSaberPane2 = this.pane;
        if (stormSaberPane2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pane");
            stormSaberPane2 = null;
        }
        this.camStereo = stormSaberPane2.getStereo();
        LinearLayout linearLayout = this.camHost;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camHost");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        if (this.heatPaused || (!wantAr && !wantHands)) {
            StormSaberCamera stormSaberCamera2 = this.camera;
            if (stormSaberCamera2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("camera");
            } else {
                stormSaberCamera = stormSaberCamera2;
            }
            stormSaberCamera.stop();
            return;
        }
        int i = 1;
        if (checkSelfPermission("android.permission.CAMERA") != 0) {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 41);
            return;
        }
        if (wantAr) {
            StormSaberPane stormSaberPane3 = this.pane;
            if (stormSaberPane3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pane");
                stormSaberPane3 = null;
            }
            if (stormSaberPane3.getStereo()) {
                i = 2;
            }
        } else {
            i = 0;
        }
        int n = i;
        ArrayList arrayList = new ArrayList(n);
        for (int i2 = 0; i2 < n; i2++) {
            arrayList.add(new TextureView(this));
        }
        ArrayList<TextureView> views = arrayList;
        for (TextureView v : views) {
            LinearLayout linearLayout2 = this.camHost;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("camHost");
                linearLayout2 = null;
            }
            linearLayout2.addView(v, new LinearLayout.LayoutParams(0, -1, 1.0f));
        }
        StormSaberCamera stormSaberCamera3 = this.camera;
        if (stormSaberCamera3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
        } else {
            stormSaberCamera = stormSaberCamera3;
        }
        stormSaberCamera.start(views, wantHands);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 41) {
            if (!(!(grantResults.length == 0)) || grantResults[0] != 0) {
                StormSaberPane stormSaberPane = this.pane;
                if (stormSaberPane == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pane");
                    stormSaberPane = null;
                }
                stormSaberPane.setArMode(false);
                new Prefs(this).setSaberHands(false);
                Toast.makeText(this, "Sem permissão da câmera: RA e Mãos desligados.", 1).show();
                return;
            }
            applyCamera();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            Immersive.INSTANCE.apply(this);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Immersive.INSTANCE.apply(this);
        setRequestedOrientation(6);
        getWindow().addFlags(128);
        ControllerHub.INSTANCE.start(this);
        if (BleController.INSTANCE.hasPermission(this)) {
            BleController bleController = BleController.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            bleController.start(applicationContext);
        } else {
            requestPermissions(BleController.INSTANCE.permissionsNeeded(), 79);
        }
        this.head = new HeadTracker(this);
        this.extras = new HeadExtras(this);
        StormSaberPane $this$onCreate_u24lambda_u241 = new StormSaberPane(this);
        $this$onCreate_u24lambda_u241.setStereo(new Prefs(this).getSaberStart() != 2);
        $this$onCreate_u24lambda_u241.setOnQuit(new Function0<Unit>() { // from class: com.stormvr.app.StormSaberActivity$onCreate$1$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberActivity.this.finish();
            }
        });
        $this$onCreate_u24lambda_u241.setOnImport(new Function1<Boolean, Unit>() { // from class: com.stormvr.app.StormSaberActivity$onCreate$1$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean folder) {
                StormSaberActivity.this.pickSongs(folder);
            }
        });
        $this$onCreate_u24lambda_u241.setOnCameraConfig(new StormSaberActivity$onCreate$1$3(this));
        this.pane = $this$onCreate_u24lambda_u241;
        LinearLayout $this$onCreate_u24lambda_u242 = new LinearLayout(this);
        $this$onCreate_u24lambda_u242.setOrientation(0);
        $this$onCreate_u24lambda_u242.setBackgroundColor(-16777216);
        this.camHost = $this$onCreate_u24lambda_u242;
        FrameLayout rootView = new FrameLayout(this);
        LinearLayout linearLayout = this.camHost;
        StormSaberPane stormSaberPane = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camHost");
            linearLayout = null;
        }
        rootView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        StormSaberPane stormSaberPane2 = this.pane;
        if (stormSaberPane2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pane");
        } else {
            stormSaberPane = stormSaberPane2;
        }
        rootView.addView(stormSaberPane, new FrameLayout.LayoutParams(-1, -1));
        buildHeatNote(rootView);
        setContentView(rootView);
        this.camera = new StormSaberCamera(this, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickSongs(boolean folder) {
        try {
            if (folder) {
                startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), this.REQ_SONG_DIR);
            } else {
                Intent $this$pickSongs_u24lambda_u243 = new Intent("android.intent.action.OPEN_DOCUMENT");
                $this$pickSongs_u24lambda_u243.addCategory("android.intent.category.OPENABLE");
                $this$pickSongs_u24lambda_u243.setType("*/*");
                $this$pickSongs_u24lambda_u243.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                $this$pickSongs_u24lambda_u243.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/zip", "application/x-zip-compressed", "application/octet-stream"});
                startActivityForResult($this$pickSongs_u24lambda_u243, this.REQ_SONG_ZIP);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Não consegui abrir o seletor de arquivos.", 1).show();
        }
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri it;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1 || data == null) {
            return;
        }
        if (requestCode != this.REQ_SONG_ZIP && requestCode != this.REQ_SONG_DIR) {
            return;
        }
        ArrayList uris = new ArrayList();
        ClipData it2 = data.getClipData();
        if (it2 != null) {
            int itemCount = it2.getItemCount();
            for (int k = 0; k < itemCount; k++) {
                uris.add(it2.getItemAt(k).getUri());
            }
        }
        if (uris.isEmpty() && (it = data.getData()) != null) {
            uris.add(it);
        }
        StormSaberPane stormSaberPane = this.pane;
        if (stormSaberPane == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pane");
            stormSaberPane = null;
        }
        stormSaberPane.importUris(uris, requestCode == this.REQ_SONG_DIR);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.lastMs = SystemClock.uptimeMillis();
        this.yawRef = Float.NaN;
        this.gyroOn = false;
        applyGyro();
        StormSaberPane stormSaberPane = this.pane;
        HeadExtras headExtras = null;
        if (stormSaberPane == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pane");
            stormSaberPane = null;
        }
        stormSaberPane.recenterTilt();
        Prefs p = new Prefs(this);
        HeadExtras headExtras2 = this.extras;
        if (headExtras2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extras");
            headExtras2 = null;
        }
        headExtras2.apply(p);
        this.lookFixed = p.getSaberLookFixed();
        HeadExtras headExtras3 = this.extras;
        if (headExtras3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extras");
        } else {
            headExtras = headExtras3;
        }
        headExtras.recenter();
        this.camAr = false;
        this.camHands = false;
        this.camCheckMs = 0L;
        // Antes do tick: se já estiver quente, a câmera nem chega a abrir.
        startHeatGuard();
        this.handler.post(this.tick);
    }

    @Override // android.app.Activity
    protected void onPause() {
        stopHeatGuard();
        this.handler.removeCallbacks(this.tick);
        StormSaberCamera stormSaberCamera = this.camera;
        HeadExtras headExtras = null;
        if (stormSaberCamera == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camera");
            stormSaberCamera = null;
        }
        stormSaberCamera.stop();
        LinearLayout linearLayout = this.camHost;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("camHost");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        HeadTracker headTracker = this.head;
        if (headTracker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("head");
            headTracker = null;
        }
        headTracker.stop();
        this.gyroOn = false;
        HeadExtras headExtras2 = this.extras;
        if (headExtras2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extras");
        } else {
            headExtras = headExtras2;
        }
        headExtras.stop();
        super.onPause();
    }
}
