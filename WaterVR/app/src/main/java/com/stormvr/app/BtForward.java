package com.stormvr.app;

import android.os.SystemClock;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BtForward.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J^\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020&2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020$2\b\b\u0002\u0010.\u001a\u00020$R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/stormvr/app/BtForward;", "", "()V", "addr", "Ljava/net/InetAddress;", "addrHost", "", "buf", "Ljava/nio/ByteBuffer;", "kotlin.jvm.PlatformType", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "host", "getHost", "()Ljava/lang/String;", "setHost", "(Ljava/lang/String;)V", "<set-?>", "lastError", "getLastError", "", "sent", "getSent", "()J", "seq", "", "socket", "Ljava/net/DatagramSocket;", "onBle", "", "left", "buttons", "", "jx", "", "jy", "roll", "pitch", "yaw", "quat", "", "srcFlags", "tsMs", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BtForward {
    private static InetAddress addr;
    private static volatile boolean enabled;
    private static volatile long sent;
    private static DatagramSocket socket;
    public static final BtForward INSTANCE = new BtForward();
    private static volatile String host = "";
    private static volatile String lastError = "";
    private static final ByteBuffer buf = ByteBuffer.allocate(42).order(ByteOrder.LITTLE_ENDIAN);
    private static String addrHost = "";
    private static final int[] seq = new int[2];

    private BtForward() {
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final void setEnabled(boolean z) {
        enabled = z;
    }

    public final String getHost() {
        return host;
    }

    public final void setHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        host = str;
    }

    public final long getSent() {
        return sent;
    }

    public final String getLastError() {
        return lastError;
    }

    public final synchronized void onBle(boolean left, int buttons, float jx, float jy, float roll, float pitch, float yaw, float[] quat, int srcFlags, int tsMs) {
        if (!enabled || StringsKt.isBlank(host)) {
            return;
        }
        try {
            if (socket == null) {
                DatagramSocket s = new DatagramSocket();
                s.setTrafficClass(16);
                socket = s;
            }
            if (addr == null || !Intrinsics.areEqual(addrHost, host)) {
                addr = InetAddress.getByName(StringsKt.trim((CharSequence) host).toString());
                addrHost = host;
            }
            int hand = left ? 1 : 0;
            int port = left ? ControllerUdp.PORT_LEFT : ControllerUdp.PORT;
            int leftFlag = left ? 8 : 0;
            if (quat != null) {
                ByteBuffer qb = ByteBuffer.allocate(46).order(ByteOrder.LITTLE_ENDIAN);
                qb.putInt(ControllerUdp.MAGIC_Q);
                qb.putShort((short) (seq[hand]++ & 65535));
                qb.putShort((short) (buttons & 65535));
                qb.putShort((short) (((int) (jx * 2047.0f)) + 2048));
                qb.putShort((short) (2048 - ((int) (2047.0f * jy))));
                qb.putFloat(quat[0]);
                qb.putFloat(quat[1]);
                qb.putFloat(quat[2]);
                qb.putFloat(quat[3]);
                qb.putFloat(0.0f);
                qb.putFloat(0.0f);
                qb.putFloat(0.0f);
                qb.putInt(tsMs >= 0 ? tsMs : (int) SystemClock.elapsedRealtime());
                qb.put((byte) 0);
                qb.put((byte) (leftFlag | 4 | (srcFlags & 16)));
                socket.send(new DatagramPacket(qb.array(), 46, addr, port));
            } else {
                buf.clear();
                buf.putInt(ControllerUdp.MAGIC);
                buf.putShort((short) (seq[hand]++ & 65535));
                buf.putShort((short) (buttons & 65535));
                buf.putShort((short) (((int) (jx * 2047.0f)) + 2048));
                buf.putShort((short) (2048 - ((int) (2047.0f * jy))));
                buf.putFloat(roll);
                buf.putFloat(pitch);
                buf.putFloat(yaw);
                buf.putFloat(0.0f);
                buf.putFloat(0.0f);
                buf.putFloat(0.0f);
                buf.putInt((int) SystemClock.elapsedRealtime());
                buf.put((byte) 0);
                buf.put((byte) (leftFlag | 4));
                socket.send(new DatagramPacket(buf.array(), 42, addr, port));
            }
            sent++;
        } catch (Exception e) {
            String message = e.getMessage();
            lastError = e.getClass().getSimpleName() + ": " + (message == null ? "" : message);
            try {
                if (socket != null) {
                    socket.close();
                }
            } catch (Exception ignored) {
            }
            socket = null;
            addr = null;
        }
    }
}
