package com.stormvr.app.vrroom;

import com.stormvr.app.util.KtDefaults;
import android.content.Context;
import android.os.SystemClock;
import com.stormvr.app.PoseSender;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PcLink.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 H2\u00020\u0001:\u0001HBM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0002\u0010\u0010J \u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\tH\u0002J\b\u0010@\u001a\u00020AH\u0002J\u0006\u0010B\u001a\u00020!J\u0006\u0010C\u001a\u00020AJ\u0006\u0010D\u001a\u00020AJ\u0006\u0010E\u001a\u00020AJ\u0018\u0010F\u001a\u00020A2\u0006\u0010G\u001a\u00020\t2\u0006\u0010<\u001a\u00020=H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\u001a\u00100\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001d\"\u0004\b2\u0010\u001fR\u001e\u00103\u001a\u00020%2\u0006\u0010 \u001a\u00020%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u000e\u00105\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/stormvr/app/vrroom/PcLink;", "", "ctx", "Landroid/content/Context;", "st", "Lcom/stormvr/app/vrroom/VrState;", "host", "", "headPort", "", "handPort", "deviceId", "rateHz", "sendHead", "", "orientationMode", "(Landroid/content/Context;Lcom/stormvr/app/vrroom/VrState;Ljava/lang/String;IIIIZI)V", "fist", "", "handOrient", "getHandOrient", "()I", "setHandOrient", "(I)V", "handSwap", "getHandSwap", "setHandSwap", "handsInverted", "getHandsInverted", "()Z", "setHandsInverted", "(Z)V", "<set-?>", "", "headHz", "getHeadHz", "()F", "", "headSent", "getHeadSent", "()J", "lastError", "getLastError", "()Ljava/lang/String;", "running", "sendPinch", "getSendPinch", "setSendPinch", "sendPos", "getSendPos", "setSendPos", "sent", "getSent", "session", "sideEv", "swapAuto", "sysG", "th", "Ljava/lang/Thread;", "dist", "p", "", "a", "b", "handLoop", "", "headRate", "recenter", "start", "stop", "updateGestures", "i", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PcLink {
    public static final int F_GESTURES = 4;
    public static final int F_PINCH = 2;
    public static final int F_POS = 1;
    public static final int KBT_HAND_MAGIC = 826819147;
    private final Context ctx;
    private final int deviceId;
    private final boolean[] fist;
    private volatile int handOrient;
    private final int handPort;
    private volatile int handSwap;
    private volatile boolean handsInverted;
    private volatile float headHz;
    private final int headPort;
    private volatile long headSent;
    private final String host;
    private volatile String lastError;
    private final int orientationMode;
    private final int rateHz;
    private volatile boolean running;
    private final boolean sendHead;
    private volatile boolean sendPinch;
    private volatile boolean sendPos;
    private volatile long sent;
    private final int session;
    private float sideEv;
    private final VrState st;
    private boolean swapAuto;
    private final boolean[] sysG;
    private Thread th;

    public PcLink(Context ctx, VrState st, String host, int headPort, int handPort, int deviceId, int rateHz, boolean sendHead, int orientationMode) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(host, "host");
        this.ctx = ctx;
        this.st = st;
        this.host = host;
        this.headPort = headPort;
        this.handPort = handPort;
        this.deviceId = deviceId;
        this.rateHz = rateHz;
        this.sendHead = sendHead;
        this.orientationMode = orientationMode;
        this.sendPos = true;
        this.sendPinch = true;
        this.handOrient = 1;
        this.fist = new boolean[2];
        this.sysG = new boolean[2];
        this.lastError = "";
        this.session = 1 | ((int) (System.nanoTime() & 2147483647L));
    }

    public final boolean getSendPos() {
        return this.sendPos;
    }

    public final void setSendPos(boolean z) {
        this.sendPos = z;
    }

    public final boolean getSendPinch() {
        return this.sendPinch;
    }

    public final void setSendPinch(boolean z) {
        this.sendPinch = z;
    }

    public final int getHandSwap() {
        return this.handSwap;
    }

    public final void setHandSwap(int i) {
        this.handSwap = i;
    }

    public final boolean getHandsInverted() {
        return this.handsInverted;
    }

    public final void setHandsInverted(boolean z) {
        this.handsInverted = z;
    }

    public final int getHandOrient() {
        return this.handOrient;
    }

    public final void setHandOrient(int i) {
        this.handOrient = i;
    }

    private final float dist(float[] p, int a, int b) {
        float dx = p[a * 3] - p[b * 3];
        float dy = p[(a * 3) + 1] - p[(b * 3) + 1];
        float dz = p[(a * 3) + 2] - p[(b * 3) + 2];
        return (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
    }

    private final void updateGestures(int i, float[] p) {
        int[] tips = {12, 16, 20};
        int[] mcps = {9, 13, 17};
        int curled = 0;
        float lim = this.fist[i] ? 1.65f : 1.3f;
        for (int k = 0; k < 3; k++) {
            if (dist(p, tips[k], 0) / RangesKt.coerceAtLeast(dist(p, mcps[k], 0), 0.02f) < lim) {
                curled++;
            }
        }
        boolean z = true;
        this.fist[i] = curled == 3;
        float hl = RangesKt.coerceAtLeast(dist(p, 0, 9), 0.02f);
        float rs = dist(p, 4, 20) / hl;
        boolean[] zArr = this.sysG;
        if (!this.sysG[i] ? rs >= 0.5f : rs >= 0.8f) {
            z = false;
        }
        zArr[i] = z;
        if (this.sysG[i]) {
            this.fist[i] = false;
        }
    }

    public final long getSent() {
        return this.sent;
    }

    public final String getLastError() {
        return this.lastError;
    }

    public final long getHeadSent() {
        return this.headSent;
    }

    public final float getHeadHz() {
        return this.headHz;
    }

    public final void start() {
        if (this.running) {
            return;
        }
        this.running = true;
        Thread it = new Thread(new Runnable() { // from class: com.stormvr.app.vrroom.PcLink$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    PcLink.start$lambda$0(PcLink.this);
                } catch (Throwable e) {
                    throw KtDefaults.sneaky(e);
                }
            }
        }, "StormVR-PoseSender");
        it.setPriority(10);
        it.start();
        this.th = it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(PcLink this$0) throws Throwable {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.handLoop();
    }

    public final void stop() {
        this.running = false;
        Thread thread = this.th;
        if (thread != null) {
            thread.interrupt();
        }
        this.th = null;
    }

    public final void recenter() {
        this.st.setRecenter(true);
    }

    public final float headRate() {
        return this.headHz;
    }

    private final void handLoop() {
        ByteBuffer buf = ByteBuffer.allocate(92).order(ByteOrder.LITTLE_ENDIAN);
        float[][] pts = {new float[63], new float[63]};
        boolean[] valid = new boolean[2];
        boolean[] pinch = new boolean[2];
        float[] ratio = new float[2];
        ByteBuffer hbuf = ByteBuffer.allocate(60).order(ByteOrder.LITTLE_ENDIAN);
        long lastCount = -1;
        long winStart = System.nanoTime();
        ByteBuffer lbuf = ByteBuffer.allocate(56).order(ByteOrder.LITTLE_ENDIAN);
        int winCount = 0;
        long lastHandNs = 0;
        long lastLensNs = 0;
        InetAddress addr = null;
        DatagramSocket socket = null;
        float fx = 0.0f;
        float fy = 1.0f;
        int lseq = 0;
        int hseq = 0;
        int seq = 0;
        while (this.running) {
            try {
                if (socket == null) {
                    addr = InetAddress.getByName(this.host);
                    socket = new DatagramSocket();
                    socket.setTrafficClass(16);
                }
                // Acorda a cada pose nova da cabeça, ou em até 25 ms.
                synchronized (this.st.getPoseLock()) {
                    if (this.st.getPoseCount() == lastCount) {
                        this.st.getPoseLock().wait(25L);
                    }
                    lastCount = this.st.getPoseCount();
                }
                if (!this.running) {
                    break;
                }
                if (this.sendHead) {
                    float[] hp = new float[3];
                    float qw;
                    float qx;
                    float qy;
                    float qz;
                    boolean posOk;
                    long stampUs;
                    int rc;
                    synchronized (this.st.getPoseLock()) {
                        qw = this.st.getHeadQ()[0];
                        qx = this.st.getHeadQ()[1];
                        qy = this.st.getHeadQ()[2];
                        qz = this.st.getHeadQ()[3];
                        hp[0] = this.st.getHeadPosSv()[0];
                        hp[1] = this.st.getHeadPosSv()[1];
                        hp[2] = this.st.getHeadPosSv()[2];
                        posOk = this.st.getHeadPosOk();
                        stampUs = this.st.getHeadStampUs();
                        rc = this.st.getHeadRecenterCount();
                    }
                    hbuf.clear();
                    hbuf.putInt(PoseSender.MAGIC);
                    hbuf.putInt(this.deviceId);
                    hbuf.putInt(this.session);
                    hbuf.putInt(hseq++);
                    hbuf.putLong(stampUs);
                    boolean exOn = !posOk && this.st.getExtrasActive() && this.st.getExtrasSend();
                    if (exOn) {
                        hp[0] = this.st.getExtraLean();
                        hp[1] = this.st.getExtraDrop();
                        hp[2] = 0.0f;
                    }
                    hbuf.putShort((short) (posOk ? 1 : exOn ? 2 : 0));
                    hbuf.put((byte) (posOk ? 1 : 0));
                    hbuf.put((byte) 0);
                    hbuf.putFloat(qw);
                    hbuf.putFloat(qx);
                    hbuf.putFloat(qy);
                    hbuf.putFloat(qz);
                    hbuf.putInt(rc);
                    hbuf.putFloat(hp[0]);
                    hbuf.putFloat(hp[1]);
                    hbuf.putFloat(hp[2]);
                    socket.send(new DatagramPacket(hbuf.array(), 60, addr, this.headPort));
                    this.headSent++;
                    winCount++;
                    long nowN = System.nanoTime();
                    if (nowN - winStart >= 1000000000) {
                        this.headHz = (winCount * 1.0E9f) / (nowN - winStart);
                        winCount = 0;
                        winStart = nowN;
                    }
                }
                long nowL = System.nanoTime();
                if (this.st.getCbOn() && nowL - lastLensNs > 2000000000L) {
                    // Perfil da lente (FOV e distância entre lentes), reenviado a cada 2 s.
                    lastLensNs = nowL;
                    lbuf.clear();
                    lbuf.putInt(827085907);
                    lbuf.putInt(this.deviceId);
                    lbuf.putInt(this.session);
                    lbuf.putInt(lseq++);
                    for (int k = 0; k < 8; k++) {
                        lbuf.putFloat(this.st.getCbFovTan()[k]);
                    }
                    lbuf.putFloat(this.st.getCbIld());
                    lbuf.putInt(0);
                    socket.send(new DatagramPacket(lbuf.array(), 56, addr, 5559));
                }
                long nowH = System.nanoTime();
                if (nowH - lastHandNs < 16000000) {
                    continue;
                }
                lastHandNs = nowH;
                synchronized (this.st.getHandLock()) {
                    for (int i = 0; i < 2; i++) {
                        valid[i] = this.st.getHandsOn() && this.st.getHandValid()[i];
                        pinch[i] = this.st.getHandPinch()[i];
                        ratio[i] = this.st.getHandRatio()[i];
                        if (valid[i]) {
                            System.arraycopy(this.st.getHandPts()[i], 0, pts[i], 0, 63);
                        }
                    }
                }
                float gx = this.st.getGaze()[0];
                float gy = this.st.getGaze()[1];
                float gn = (float) Math.sqrt((gx * gx) + (gy * gy));
                if (gn > 0.25f) {
                    fx = gx / gn;
                    fy = gy / gn;
                }
                float rx = fy;
                float ry = -fx;
                float hx = this.st.getHeadX();
                float hy = this.st.getHeadY();
                float hz = this.st.getHeadZ();
                for (int i = 0; i < 2; i++) {
                    if (valid[i]) {
                        float[] p = pts[i];
                        float ccx = ((((p[0] + p[15]) + p[27]) + p[39]) + p[51]) / 5.0f;
                        float ccy = ((((p[1] + p[16]) + p[28]) + p[40]) + p[52]) / 5.0f;
                        float lat = ((ccx - hx) * rx) + ((ccy - hy) * ry);
                        if (Math.abs(lat) > 0.12f) {
                            float side = (lat > 0.0f) == (i == 1) ? 1.0f : -1.0f;
                            this.sideEv += (side - this.sideEv) * 0.01f;
                        }
                    }
                }
                if (this.sideEv < -0.6f) {
                    this.swapAuto = true;
                } else if (this.sideEv > 0.2f) {
                    this.swapAuto = false;
                }
                boolean inv;
                switch (this.handSwap) {
                    case 1:
                        inv = false;
                        break;
                    case 2:
                        inv = true;
                        break;
                    default:
                        inv = this.swapAuto;
                        break;
                }
                this.handsInverted = inv;
                buf.clear();
                buf.putInt(KBT_HAND_MAGIC);
                buf.putInt(this.deviceId);
                buf.putInt(this.session);
                buf.putInt(seq++);
                buf.putLong(SystemClock.elapsedRealtimeNanos() / 1000);
                int fl = 0;
                if (this.sendPos) {
                    fl |= 1;
                }
                if (this.sendPinch) {
                    fl |= 2 | 4;
                }
                buf.putShort((short) fl);
                buf.putShort((short) 0);
                for (int i = 0; i < 2; i++) {
                    int r = inv ? 1 - i : i;
                    int sf = 0;
                    float px = 0.0f;
                    float py = 0.0f;
                    float pz = 0.0f;
                    float ax = 0.0f;
                    float ay = 0.0f;
                    float az = 0.0f;
                    if (valid[r]) {
                        sf = 1;
                        if (pinch[r]) {
                            sf |= 2;
                        }
                        float[] p = pts[r];
                        updateGestures(r, p);
                        if (this.fist[r]) {
                            sf |= 4;
                        }
                        if (this.sysG[r]) {
                            sf |= 8;
                        }
                        float dx = (((((p[0] + p[15]) + p[27]) + p[39]) + p[51]) / 5.0f) - hx;
                        float dy = (((((p[1] + p[16]) + p[28]) + p[40]) + p[52]) / 5.0f) - hy;
                        float dz = (((((p[2] + p[17]) + p[29]) + p[41]) + p[53]) / 5.0f) - hz;
                        px = (dx * rx) + (dy * ry);
                        py = dz;
                        pz = -((dx * fx) + (dy * fy));
                        if (this.handOrient == 1) {
                            // Mira a partir de um ombro estimado, em vez da orientação da mão.
                            float sx = (px - (i == 0 ? -0.16f : 0.16f)) * 2.5f;
                            float sy = (dz + 0.2f) * 2.5f;
                            float n = (float) Math.sqrt(((sx * sx) + (sy * sy)) + 1.0f);
                            ax = sx / n;
                            ay = sy / n;
                            az = (-1.0f) / n;
                        } else if (this.handOrient == 2) {
                            az = -1.0f;
                        } else {
                            float vx = p[27] - p[0];
                            float vy = p[28] - p[1];
                            float vz = p[29] - p[2];
                            float vn = RangesKt.coerceAtLeast((float) Math.sqrt(((vx * vx) + (vy * vy)) + (vz * vz)), 1.0E-5f);
                            vx /= vn;
                            vy /= vn;
                            vz /= vn;
                            ax = (vx * rx) + (vy * ry);
                            ay = vz;
                            az = -((vx * fx) + (vy * fy));
                        }
                    }
                    buf.put((byte) sf);
                    buf.put((byte) 0);
                    buf.put((byte) 0);
                    buf.put((byte) 0);
                    buf.putFloat(px);
                    buf.putFloat(py);
                    buf.putFloat(pz);
                    buf.putFloat(ax);
                    buf.putFloat(ay);
                    buf.putFloat(az);
                    buf.putFloat(ratio[r]);
                }
                socket.send(new DatagramPacket(buf.array(), 92, addr, this.handPort));
                this.sent++;
            } catch (InterruptedException e) {
                break;
            } catch (Exception e) {
                String message = e.getMessage();
                this.lastError = e.getClass().getSimpleName() + ": " + (message == null ? "" : message);
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (Exception ignored) {
                    }
                }
                socket = null;
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException interrupted) {
                    break;
                }
            }
        }
        if (socket != null) {
            try {
                socket.close();
            } catch (Exception ignored) {
            }
        }
    }
}
