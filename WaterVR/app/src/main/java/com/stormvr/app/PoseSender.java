package com.stormvr.app;

import android.os.SystemClock;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: PoseSender.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0001'BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ\b\u0010$\u001a\u00020%H\u0016J\u0006\u0010&\u001a\u00020%R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u000e\u0010#\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/stormvr/app/PoseSender;", "Ljava/lang/Thread;", "tracker", "Lcom/stormvr/app/HeadTracker;", "host", "", "port", "", "hz", "deviceId", "extras", "Lcom/stormvr/app/HeadExtras;", "sendExtras", "Lkotlin/Function0;", "", "(Lcom/stormvr/app/HeadTracker;Ljava/lang/String;IIILcom/stormvr/app/HeadExtras;Lkotlin/jvm/functions/Function0;)V", "<set-?>", "", "errors", "getErrors", "()J", "lastError", "getLastError", "()Ljava/lang/String;", "", "rateHz", "getRateHz", "()F", "recenterCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "getRecenterCount", "()Ljava/util/concurrent/atomic/AtomicInteger;", "running", "sent", "getSent", "session", "run", "", "shutdown", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PoseSender extends Thread {
    public static final int MAGIC = 826823763;
    public static final int PACKET_SIZE = 60;
    private final int deviceId;
    private volatile long errors;
    private final HeadExtras extras;
    private final String host;
    private final int hz;
    private volatile String lastError;
    private final int port;
    private volatile float rateHz;
    private final AtomicInteger recenterCount;
    private volatile boolean running;
    private final Function0<Boolean> sendExtras;
    private volatile long sent;
    private final int session;
    private final HeadTracker tracker;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PoseSender(HeadTracker headTracker, String str, int i, int i2, int i3, HeadExtras headExtras, Function0 function0, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(headTracker, str, i, i2, i3, (i4 & 32) == 0 ? headExtras : null, (i4 & 64) == 0 ? function0 : new Function0<Boolean>() {
            @Override
            public Boolean invoke() {
                return true;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoseSender(HeadTracker tracker, String host, int port, int hz, int deviceId, HeadExtras extras, Function0<Boolean> sendExtras) {
        super("StormVR-PoseSender");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(sendExtras, "sendExtras");
        this.tracker = tracker;
        this.host = host;
        this.port = port;
        this.hz = hz;
        this.deviceId = deviceId;
        this.extras = extras;
        this.sendExtras = sendExtras;
        this.running = true;
        this.recenterCount = new AtomicInteger(0);
        this.lastError = "";
        this.session = 1 | ((int) (System.nanoTime() & 2147483647L));
    }

    public final AtomicInteger getRecenterCount() {
        return this.recenterCount;
    }

    public final long getSent() {
        return this.sent;
    }

    public final long getErrors() {
        return this.errors;
    }

    public final String getLastError() {
        return this.lastError;
    }

    public final float getRateHz() {
        return this.rateHz;
    }

    public final void shutdown() {
        this.running = false;
        interrupt();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0298  */
    /* JADX WARN: Code duplicated, block: B:129:0x0247 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x02dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[Catch: InterruptedException -> 0x005f, Exception -> 0x0100, TryCatch #6 {InterruptedException -> 0x005f, blocks: (B:7:0x0044, B:18:0x0079, B:27:0x00a5, B:29:0x00ad, B:30:0x00b1, B:32:0x00b7, B:34:0x00c7, B:36:0x00d2, B:38:0x00d8, B:40:0x00e0), top: B:131:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7 A[Catch: InterruptedException -> 0x005f, Exception -> 0x0100, TryCatch #6 {InterruptedException -> 0x005f, blocks: (B:7:0x0044, B:18:0x0079, B:27:0x00a5, B:29:0x00ad, B:30:0x00b1, B:32:0x00b7, B:34:0x00c7, B:36:0x00d2, B:38:0x00d8, B:40:0x00e0), top: B:131:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x022a  */
    /* JADX WARN: Code duplicated, block: B:96:0x025f  */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        float[] q = new float[4];
        ByteBuffer buf = ByteBuffer.allocate(60).order(ByteOrder.LITTLE_ENDIAN);
        long periodNs = 1000000000 / ((long) RangesKt.coerceIn(this.hz, 20, 500));
        long next = System.nanoTime();
        long winStart = System.nanoTime();
        int winCount = 0;
        long lastEvents = -1;
        long lastSentNs = 0;
        int lastRc = this.recenterCount.get();
        InetAddress addr = null;
        DatagramSocket socket = null;
        int seq = 0;
        while (this.running) {
            try {
                if (socket == null) {
                    addr = InetAddress.getByName(this.host);
                    socket = new DatagramSocket();
                    socket.setTrafficClass(16);
                }
                long ev = this.tracker.getSensorEvents();
                // Só envia com amostra nova; sem amostra nova, repete a cada 25 ms para manter a conexão viva.
                if (this.tracker.getHasData() && (ev != lastEvents || System.nanoTime() - lastSentNs > 25000000)) {
                    lastEvents = ev;
                    lastSentNs = System.nanoTime();
                    this.tracker.read(q);
                    HeadExtras ex = this.extras;
                    int fl = 0;
                    float exLean = 0.0f;
                    float exDrop = 0.0f;
                    if (ex != null) {
                        int rcNow = this.recenterCount.get();
                        if (rcNow != lastRc) {
                            lastRc = rcNow;
                            ex.recenter();
                        }
                        if (ex.getActive() && this.sendExtras.invoke().booleanValue()) {
                            ex.updateLean(q);
                            exLean = ex.getLeanOn() ? ex.getLean() : 0.0f;
                            exDrop = ex.getBaroOn() ? ex.getDrop() : 0.0f;
                            fl = 2;
                        }
                    }
                    buf.clear();
                    buf.putInt(MAGIC);
                    buf.putInt(this.deviceId);
                    buf.putInt(this.session);
                    buf.putInt(seq++);
                    buf.putLong(SystemClock.elapsedRealtimeNanos() / 1000);
                    buf.putShort((short) fl);
                    buf.put((byte) 0);
                    buf.put((byte) 0);
                    buf.putFloat(q[0]);
                    buf.putFloat(q[1]);
                    buf.putFloat(q[2]);
                    buf.putFloat(q[3]);
                    buf.putInt(this.recenterCount.get());
                    buf.putFloat(exLean);
                    buf.putFloat(exDrop);
                    buf.putFloat(0.0f);
                    socket.send(new DatagramPacket(buf.array(), 60, addr, this.port));
                    this.sent++;
                    winCount++;
                }
            } catch (Exception e) {
                if ((Throwable) e instanceof InterruptedException) {
                    break;
                }
                this.errors++;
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
            long now = System.nanoTime();
            if (now - winStart >= 1000000000) {
                this.rateHz = (winCount * 1.0E9f) / (now - winStart);
                winCount = 0;
                winStart = now;
            }
            next += periodNs;
            long wait = next - System.nanoTime();
            if (wait > 0) {
                try {
                    Thread.sleep(wait / 1000000, (int) (wait % 1000000));
                } catch (InterruptedException interrupted) {
                    break;
                }
            } else if (wait < (-periodNs) * 5) {
                next = System.nanoTime();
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
