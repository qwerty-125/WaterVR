package com.stormvr.app;

import android.os.SystemClock;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ControllerSender.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 )2\u00020\u0001:\u0001)BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\b\u0010&\u001a\u00020'H\u0016J\u0006\u0010(\u001a\u00020'R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\"@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/stormvr/app/ControllerSender;", "Ljava/lang/Thread;", "ori", "Lcom/stormvr/app/PhoneOrientation;", "st", "Lcom/stormvr/app/CtlState;", "pcIp", "", "hmdIp", "leftHand", "", "hz", "", "axSrc", "", "axInv", "", "(Lcom/stormvr/app/PhoneOrientation;Lcom/stormvr/app/CtlState;Ljava/lang/String;Ljava/lang/String;ZI[I[Z)V", "eul", "", "fixedPose", "getFixedPose", "()Z", "setFixedPose", "(Z)V", "<set-?>", "lastError", "getLastError", "()Ljava/lang/String;", "", "rateHz", "getRateHz", "()F", "running", "", "sent", "getSent", "()J", "run", "", "shutdown", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ControllerSender extends Thread {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int FLAG_POS = 64;
    private final boolean[] axInv;
    private final int[] axSrc;
    private final float[] eul;
    private volatile boolean fixedPose;
    private final String hmdIp;
    private final int hz;
    private volatile String lastError;
    private final boolean leftHand;
    private final PhoneOrientation ori;
    private final String pcIp;
    private volatile float rateHz;
    private volatile boolean running;
    private volatile long sent;
    private final CtlState st;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ControllerSender(PhoneOrientation phoneOrientation, CtlState ctlState, String str, String str2, boolean z, int i, int[] iArr, boolean[] zArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(phoneOrientation, ctlState, str, str2, z, i, (i2 & 64) == 0 ? iArr : new int[]{0, 1, 2}, (i2 & 128) == 0 ? zArr : new boolean[]{false, false, false});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControllerSender(PhoneOrientation ori, CtlState st, String pcIp, String hmdIp, boolean leftHand, int hz, int[] axSrc, boolean[] axInv) {
        super("StormVR-ControllerSender");
        Intrinsics.checkNotNullParameter(ori, "ori");
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(pcIp, "pcIp");
        Intrinsics.checkNotNullParameter(hmdIp, "hmdIp");
        Intrinsics.checkNotNullParameter(axSrc, "axSrc");
        Intrinsics.checkNotNullParameter(axInv, "axInv");
        this.ori = ori;
        this.st = st;
        this.pcIp = pcIp;
        this.hmdIp = hmdIp;
        this.leftHand = leftHand;
        this.hz = hz;
        this.axSrc = axSrc;
        this.axInv = axInv;
        this.eul = new float[3];
        this.running = true;
        this.lastError = "";
    }

    public final boolean getFixedPose() {
        return this.fixedPose;
    }

    public final void setFixedPose(boolean z) {
        this.fixedPose = z;
    }

    public final long getSent() {
        return this.sent;
    }

    public final float getRateHz() {
        return this.rateHz;
    }

    public final String getLastError() {
        return this.lastError;
    }

    public final void shutdown() {
        this.running = false;
        interrupt();
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0355  */
    /* JADX WARN: Code duplicated, block: B:148:0x038c  */
    /* JADX WARN: Code duplicated, block: B:149:0x039d  */
    /* JADX WARN: Code duplicated, block: B:157:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:175:0x0372 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x03dd A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        ByteBuffer buf = ByteBuffer.allocate(54).order(ByteOrder.LITTLE_ENDIAN);
        ArrayList<DatagramPacket> targets = new ArrayList<>();
        ArrayList<Boolean> isPc = new ArrayList<>();
        long period = 1000000000 / ((long) RangesKt.coerceIn(this.hz, 20, 200));
        long next = System.nanoTime();
        long winStart = next;
        int winCount = 0;
        int seq = 0;
        DatagramSocket socket = null;
        while (this.running) {
            try {
                if (socket == null) {
                    // Atribui já aqui para o tratamento de erro fechar o socket se a resolução do IP falhar.
                    socket = new DatagramSocket();
                    socket.setTrafficClass(16);
                    targets.clear();
                    isPc.clear();
                    String[] ips = {this.pcIp, this.hmdIp};
                    for (int idx = 0; idx < 2; idx++) {
                        String ip = ips[idx];
                        if (!StringsKt.isBlank(ip)) {
                            isPc.add(idx == 0);
                            targets.add(new DatagramPacket(new byte[54], 54, InetAddress.getByName(StringsKt.trim((CharSequence) ip).toString()),
                                    this.leftHand ? ControllerUdp.PORT_LEFT : ControllerUdp.PORT));
                        }
                    }
                }
                boolean pos6 = this.st.getHasPos();
                int flags = (this.leftHand ? 8 : 0) | 4 | (pos6 ? 64 : 0);
                buf.clear();
                buf.putInt(ControllerUdp.MAGIC);
                buf.putShort((short) (65535 & seq++));
                buf.putShort((short) this.st.bits());
                buf.putShort((short) (((int) (this.st.x() * 2047.0f)) + 2048));
                buf.putShort((short) (2048 - ((int) (this.st.y() * 2047.0f))));
                if (this.fixedPose) {
                    this.eul[0] = 0.0f;
                    this.eul[1] = 0.0f;
                    this.eul[2] = 0.0f;
                } else {
                    this.eul[0] = this.ori.getRoll();
                    this.eul[1] = this.ori.getPitch();
                    this.eul[2] = this.ori.getYaw();
                }
                for (int o = 0; o < 3; o++) {
                    float v = this.eul[RangesKt.coerceIn(this.axSrc[o], 0, 2)];
                    buf.putFloat(this.axInv[o] ? -v : v);
                }
                buf.putFloat(0.0f);
                buf.putFloat(0.0f);
                buf.putFloat(0.0f);
                buf.putInt((int) SystemClock.elapsedRealtime());
                buf.put((byte) 0);
                buf.put((byte) flags);
                if (pos6) {
                    buf.putFloat(this.st.getPosF());
                    buf.putFloat(this.st.getPosL());
                    buf.putFloat(this.st.getPosU());
                }
                if (this.ori.getHasData() || this.fixedPose) {
                    int k = 0;
                    for (DatagramPacket t : targets) {
                        // Só o PC entende o pacote estendido com posição (54 bytes); o headset recebe o de 42.
                        int l = (pos6 && isPc.get(k)) ? 54 : 42;
                        k++;
                        System.arraycopy(buf.array(), 0, t.getData(), 0, l);
                        t.setLength(l);
                        socket.send(t);
                    }
                    this.sent++;
                    winCount++;
                }
            } catch (Exception e) {
                if ((Throwable) e instanceof InterruptedException) {
                    break;
                }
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
            next += period;
            long wait = next - System.nanoTime();
            if (wait > 0) {
                try {
                    Thread.sleep(wait / 1000000, (int) (wait % 1000000));
                } catch (InterruptedException interrupted) {
                    break;
                }
            } else if (wait < (-period) * 5) {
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

    /* JADX INFO: compiled from: ControllerSender.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/stormvr/app/ControllerSender$Companion;", "", "()V", "FLAG_POS", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
