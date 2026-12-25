package com.stormvr.app;

import android.content.Context;
import com.stormvr.app.net.Discovery;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ControllerUdp.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0006\u0010\u0014\u001a\u00020\u000fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/stormvr/app/ControllerUdp;", "Ljava/lang/Thread;", "()V", "appCtx", "Landroid/content/Context;", "getAppCtx", "()Landroid/content/Context;", "leftThread", "running", "", "sockets", "Ljava/util/ArrayList;", "Ljava/net/DatagramSocket;", "Lkotlin/collections/ArrayList;", "listen", "", "port", "", "forceLeft", "run", "shutdown", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ControllerUdp extends Thread {
    public static final int BTN_A = 4;
    public static final int BTN_B = 8;
    public static final int BTN_GRIP = 1;
    public static final int BTN_L3 = 128;
    public static final int BTN_R2 = 256;
    public static final int BTN_START = 64;
    public static final int BTN_TRIGGER = 2;
    public static final int BTN_X = 16;
    public static final int BTN_Y = 32;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int FLAG_GAMEPAD = 16;
    public static final int FLAG_HAND_LEFT = 8;
    public static final int MAGIC = 827605579;
    public static final int MAGIC_Q = 827408971;
    public static final int PORT = 5555;
    public static final int PORT_HAND = 5557;
    public static final int PORT_LEFT = 5558;
    private Thread leftThread;
    private volatile boolean running;
    private final ArrayList<DatagramSocket> sockets;

    public ControllerUdp() {
        super("StormVR-ControllerUdp");
        this.running = true;
        this.sockets = new ArrayList<>();
    }

    private final Context getAppCtx() {
        return StormApp.INSTANCE.getInstance();
    }

    public final void shutdown() {
        this.running = false;
        synchronized (this.sockets) {
            for (DatagramSocket s : this.sockets) {
                try {
                    s.close();
                } catch (Exception e) {
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$1(ControllerUdp this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.listen(PORT_LEFT, true);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Thread it = new Thread(new Runnable() { // from class: com.stormvr.app.ControllerUdp$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ControllerUdp.run$lambda$1(ControllerUdp.this);
            }
        }, "StormVR-ControllerUdp-L");
        it.start();
        this.leftThread = it;
        listen(PORT, false);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0199  */
    private final void listen(int port, boolean forceLeft) {
        boolean z;
        DatagramSocket datagramSocket = null;
        try {
            datagramSocket = new DatagramSocket((SocketAddress) null);
            int qButtons = 1;
            datagramSocket.setReuseAddress(true);
            datagramSocket.bind(new InetSocketAddress(port));
            datagramSocket.setSoTimeout(250);
            synchronized (this.sockets) {
                this.sockets.add(datagramSocket);
            }
            byte[] buf = new byte[128];
            DatagramPacket pkt = new DatagramPacket(buf, buf.length);
            while (this.running) {
                try {
                    pkt.setLength(buf.length);
                    datagramSocket.receive(pkt);
                    if (pkt.getLength() == 46) {
                        ByteBuffer qb = ByteBuffer.wrap(buf, 0, 46).order(ByteOrder.LITTLE_ENDIAN);
                        if (qb.getInt(0) != 827408971) {
                            qButtons = 1;
                        } else {
                            int qButtons2 = qb.getShort(6) & 65535;
                            float qjx = ((qb.getShort(8) & 65535) - 2048) / 2048.0f;
                            float qjy = (2048 - (qb.getShort(10) & 65535)) / 2048.0f;
                            int qFlags = buf[45] & 255;
                            boolean qLeft = forceLeft || (qFlags & 8) != 0;
                            InetAddress address = pkt.getAddress();
                            String qIp = address != null ? address.getHostAddress() : null;
                            if (qIp == null) {
                                qButtons = 1;
                            } else {
                                float[] eul = INSTANCE.quatToEuler(qb.getFloat(12), qb.getFloat(16), qb.getFloat(20), qb.getFloat(24));
                                ControllerHub.INSTANCE.submit("udp:" + qIp + ":" + port, qLeft, qButtons2, qjx, qjy, eul[0], eul[1], eul[2], "ESP32 Wi-Fi");
                                qButtons = 1;
                            }
                        }
                    } else if (pkt.getLength() != 42) {
                        qButtons = 1;
                    } else {
                        ByteBuffer bb = ByteBuffer.wrap(buf, 0, 42).order(ByteOrder.LITTLE_ENDIAN);
                        if (bb.getInt(0) != 827605579) {
                            qButtons = 1;
                        } else {
                            int buttons = bb.getShort(6) & 65535;
                            float jx = ((bb.getShort(8) & 65535) - 2048) / 2048.0f;
                            float jy = (2048 - (bb.getShort(10) & 65535)) / 2048.0f;
                            int flags = buf[41] & 255;
                            boolean left = forceLeft || (flags & 8) != 0;
                            InetAddress address2 = pkt.getAddress();
                            String ip = address2 != null ? address2.getHostAddress() : null;
                            if (ip == null) {
                                qButtons = 1;
                            } else {
                                if (buf[40] != 0) {
                                    z = true;
                                } else {
                                    if (!(bb.getFloat(24) == 0.0f)) {
                                        z = true;
                                    } else {
                                        if (!(bb.getFloat(28) == 0.0f)) {
                                            z = true;
                                        } else {
                                            if (bb.getFloat(32) == 0.0f) {
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                        }
                                    }
                                }
                                boolean esp = z;
                                if (!esp) {
                                    Discovery discovery = Discovery.INSTANCE;
                                    Context appCtx = getAppCtx();
                                    if (appCtx == null || !discovery.allowsIp(appCtx, ip)) {
                                        continue;
                                    }
                                }
                                ControllerHub.INSTANCE.submit("udp:" + ip + ":" + port, left, buttons, jx, jy, bb.getFloat(12), bb.getFloat(16), bb.getFloat(20), esp ? "ESP32 Wi-Fi" : "celular Wi-Fi");
                                qButtons = 1;
                            }
                        }
                    }
                } catch (SocketTimeoutException e) {
                    qButtons = qButtons;
                }
            }
            try {
                datagramSocket.close();
            } catch (Exception e2) {
            }
        } catch (Exception e3) {
            try {
                DatagramSocket datagramSocket2 = datagramSocket;
                if (datagramSocket2 != null) {
                    datagramSocket2.close();
                }
            } catch (Exception e4) {
            }
        } catch (Throwable th) {
            try {
                DatagramSocket datagramSocket3 = datagramSocket;
                if (datagramSocket3 == null) {
                    throw th;
                }
                datagramSocket3.close();
                throw th;
            } catch (Exception e5) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: ControllerUdp.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/stormvr/app/ControllerUdp$Companion;", "", "()V", "BTN_A", "", "BTN_B", "BTN_GRIP", "BTN_L3", "BTN_R2", "BTN_START", "BTN_TRIGGER", "BTN_X", "BTN_Y", "FLAG_GAMEPAD", "FLAG_HAND_LEFT", "MAGIC", "MAGIC_Q", "PORT", "PORT_HAND", "PORT_LEFT", "quatToEuler", "", "w", "", "x", "y", "z", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float[] quatToEuler(float w, float x, float y, float z) {
            double roll = Math.atan2(((double) ((w * x) + (y * z))) * 2.0d, 1.0d - (((double) ((x * x) + (y * y))) * 2.0d)) * 57.29577951308232d;
            double sp = RangesKt.coerceIn(((double) ((w * y) - (z * x))) * 2.0d, -1.0d, 1.0d);
            double pitch = Math.asin(sp) * 57.29577951308232d;
            double yaw = Math.atan2(((double) ((w * z) + (x * y))) * 2.0d, 1.0d - (((double) ((y * y) + (z * z))) * 2.0d)) * 57.29577951308232d;
            return new float[]{(float) roll, (float) pitch, (float) yaw};
        }
    }
}
