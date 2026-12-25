package com.stormvr.app;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelUuid;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleController.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000e*\u0002\u0012\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0006\u0010)\u001a\u00020\bJ\u000e\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u0010J\u0018\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020/H\u0002J\u0011\u00100\u001a\b\u0012\u0004\u0012\u00020\f01¢\u0006\u0002\u00102J\b\u00103\u001a\u00020&H\u0002J\b\u00104\u001a\u00020&H\u0002J\u0016\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020\bJ\u000e\u00108\u001a\u00020&2\u0006\u0010+\u001a\u00020\u0010J\u0010\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020\fH\u0002J\u0006\u0010;\u001a\u00020&J\b\u0010<\u001a\u00020&H\u0002J\u0018\u0010=\u001a\u00020\b2\u0006\u0010-\u001a\u00020\f2\u0006\u0010>\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R*\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/stormvr/app/BleController;", "", "()V", "CCC", "Ljava/util/UUID;", "CMD", "DATA", "MAX_DEVICES", "", "SERVICE", "cmdChars", "Ljava/util/HashMap;", "", "Landroid/bluetooth/BluetoothGattCharacteristic;", "Lkotlin/collections/HashMap;", "ctx", "Landroid/content/Context;", "gattCb", "com/stormvr/app/BleController$gattCb$1", "Lcom/stormvr/app/BleController$gattCb$1;", "gatts", "Ljava/util/LinkedHashMap;", "Landroid/bluetooth/BluetoothGatt;", "Lkotlin/collections/LinkedHashMap;", "handler", "Landroid/os/Handler;", "pending", "running", "", "scanCb", "com/stormvr/app/BleController$scanCb$1", "Lcom/stormvr/app/BleController$scanCb$1;", "scanner", "Landroid/bluetooth/le/BluetoothLeScanner;", "scanning", "t16Hi", "t16Last", "connect", "", "d", "Landroid/bluetooth/BluetoothDevice;", "connectedCount", "hasPermission", "c", "parse", "addr", "v", "", "permissionsNeeded", "", "()[Ljava/lang/String;", "refreshStatus", "scan", "sendCommand", "cmd", "arg", "start", "status", "s", "stop", "stopScan", "unwrapT16", "t16", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BleController {
    static final UUID CCC;
    static final UUID CMD;
    static final UUID DATA;
    public static final BleController INSTANCE = new BleController();
    private static final int MAX_DEVICES = 2;
    static final UUID SERVICE;
    static final HashMap<String, BluetoothGattCharacteristic> cmdChars;
    private static Context ctx;
    private static final BleController$gattCb$1 gattCb;
    static final LinkedHashMap<String, BluetoothGatt> gatts;
    static final Handler handler;
    static String pending;
    static boolean running;
    private static final BleController$scanCb$1 scanCb;
    private static BluetoothLeScanner scanner;
    static boolean scanning;
    private static final HashMap<String, Integer> t16Hi;
    private static final HashMap<String, Integer> t16Last;

    private BleController() {
    }

    static {
        UUID uuidFromString = UUID.fromString("7d0e0001-5354-4f52-4d56-525f43544c30");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        SERVICE = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("7d0e0002-5354-4f52-4d56-525f43544c30");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
        DATA = uuidFromString2;
        UUID uuidFromString3 = UUID.fromString("7d0e0003-5354-4f52-4d56-525f43544c30");
        Intrinsics.checkNotNullExpressionValue(uuidFromString3, "fromString(...)");
        CMD = uuidFromString3;
        UUID uuidFromString4 = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString4, "fromString(...)");
        CCC = uuidFromString4;
        handler = new Handler(Looper.getMainLooper());
        gatts = new LinkedHashMap<>();
        cmdChars = new HashMap<>();
        scanCb = new BleController$scanCb$1();
        gattCb = new BleController$gattCb$1();
        t16Last = new HashMap<>();
        t16Hi = new HashMap<>();
    }

    public final String[] permissionsNeeded() {
        return Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"} : new String[]{"android.permission.ACCESS_FINE_LOCATION"};
    }

    public final boolean hasPermission(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        String[] strArrPermissionsNeeded = permissionsNeeded();
        int length = strArrPermissionsNeeded.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                return true;
            }
            if (!(c.checkSelfPermission(strArrPermissionsNeeded[i]) == 0)) {
                return false;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void status(String s) {
        ControllerHub.INSTANCE.setBleStatus(s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshStatus() {
        String str;
        int n = gatts.size();
        if (n >= 2) {
            str = "ESP32: 2 controles conectados por Bluetooth";
        } else {
            str = n == 1 ? "ESP32: 1 controle conectado por Bluetooth; procurando o outro…" : "Procurando o ESP32 (StormVR-Ctl)…";
        }
        status(str);
    }

    public final int connectedCount() {
        return gatts.size();
    }

    public final void start(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (running) {
            return;
        }
        ctx = c;
        if (!hasPermission(c)) {
            status("Bluetooth: sem permissão (tela principal > Permissões Bluetooth)");
        } else {
            running = true;
            scan();
        }
    }

    public final void stop() {
        running = false;
        handler.removeCallbacksAndMessages(null);
        stopScan();
        for (BluetoothGatt g : gatts.values()) {
            try {
                g.close();
            } catch (Exception e) {
            }
        }
        gatts.clear();
        cmdChars.clear();
        pending = null;
        status("Bluetooth: parado");
    }

    public final void sendCommand(int cmd, int arg) {
        for (Map.Entry<String, BluetoothGatt> entry : gatts.entrySet()) {
            String addr = entry.getKey();
            BluetoothGatt g = entry.getValue();
            BluetoothGattCharacteristic ch = cmdChars.get(addr);
            if (ch != null) {
                ch.setValue(new byte[]{(byte) cmd, (byte) arg});
                ch.setWriteType(1);
                g.writeCharacteristic(ch);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopScan() {
        if (scanning) {
            scanning = false;
            try {
                BluetoothLeScanner bluetoothLeScanner = scanner;
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan(scanCb);
                }
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scan() {
        Context c = ctx;
        if (c == null || !running || scanning) {
            return;
        }
        if (gatts.size() + (pending != null ? 1 : 0) >= 2) {
            refreshStatus();
            return;
        }
        Object systemService = c.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothManager mgr = (BluetoothManager) systemService;
        BluetoothAdapter ad = mgr.getAdapter();
        if (ad == null || !ad.isEnabled()) {
            status("Bluetooth desligado no celular");
            handler.postDelayed(new Runnable() { // from class: com.stormvr.app.BleController$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BleController.scan$lambda$1();
                }
            }, 3000L);
            return;
        }
        BluetoothLeScanner sc = ad.getBluetoothLeScanner();
        scanner = sc;
        ScanFilter filter = new ScanFilter.Builder().setServiceUuid(new ParcelUuid(SERVICE)).build();
        ScanSettings settings = new ScanSettings.Builder().setScanMode(2).build();
        refreshStatus();
        try {
            sc.startScan(CollectionsKt.listOf(filter), settings, scanCb);
            scanning = true;
        } catch (Exception e) {
            status("Falha ao procurar: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scan$lambda$1() {
        INSTANCE.scan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connect(BluetoothDevice d) {
        Context c = ctx;
        if (c == null) {
            return;
        }
        status("Conectando ao ESP32…");
        d.connectGatt(c, false, gattCb, 2);
        final String addr = d.getAddress();
        handler.postDelayed(new Runnable() { // from class: com.stormvr.app.BleController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BleController.connect$lambda$2(addr);
            }
        }, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connect$lambda$2(String $addr) {
        if (!Intrinsics.areEqual(pending, $addr) || gatts.containsKey($addr)) {
            return;
        }
        pending = null;
        INSTANCE.scan();
    }

    private final int unwrapT16(String addr, int t16) {
        Integer prev = t16Last.get(addr);
        Integer num = t16Hi.get(addr);
        if (num == null) {
            num = 0;
        }
        int hi = num.intValue();
        if (prev != null && t16 < prev.intValue() - 30000) {
            hi += 65536;
        }
        t16Last.put(addr, Integer.valueOf(t16));
        t16Hi.put(addr, Integer.valueOf(hi));
        return hi + t16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parse(String addr, byte[] v) {
        if (v.length < 14) {
            return;
        }
        ByteBuffer bb = ByteBuffer.wrap(v).order(ByteOrder.LITTLE_ENDIAN);
        if (v.length >= 16) {
            int qb = bb.getShort(0) & 65535;
            float qjx = ((bb.getShort(2) & 65535) - 2048) / 2048.0f;
            float qjy = (2048 - (bb.getShort(4) & 65535)) / 2048.0f;
            float[] q = {bb.getShort(6) / 32767.0f, bb.getShort(8) / 32767.0f, bb.getShort(10) / 32767.0f, bb.getShort(12) / 32767.0f};
            int qf = v[14] & 255;
            int ts = v.length >= 18 ? unwrapT16(addr, bb.getShort(16) & 65535) : -1;
            boolean ql = (qf & 8) != 0;
            float[] eul = ControllerUdp.INSTANCE.quatToEuler(q[0], q[1], q[2], q[3]);
            Boolean qh = ControllerHub.INSTANCE.submit("ble:" + addr, ql, qb, qjx, qjy, eul[0], eul[1], eul[2], "ESP32 Bluetooth");
            if (qh != null) {
                BtForward.INSTANCE.onBle(qh.booleanValue(), qb, qjx, qjy, eul[0], eul[1], eul[2], q, qf, ts);
                return;
            }
            return;
        }
        int buttons = bb.getShort(0) & 65535;
        float jx = ((bb.getShort(2) & 65535) - 2048) / 2048.0f;
        float jy = (2048 - (bb.getShort(4) & 65535)) / 2048.0f;
        float roll = bb.getShort(6) / 100.0f;
        float pitch = bb.getShort(8) / 100.0f;
        float yaw = bb.getShort(10) / 100.0f;
        int flags = v[12] & 255;
        boolean left = (flags & 8) != 0;
        Boolean hand = ControllerHub.INSTANCE.submit("ble:" + addr, left, buttons, jx, jy, roll, pitch, yaw, "ESP32 Bluetooth");
        if (hand != null) {
            BtForward.INSTANCE.onBle(hand.booleanValue(), buttons, jx, jy, roll, pitch, yaw, (896 & 128) != 0 ? null : null, (896 & 256) != 0 ? 0 : 0, (896 & 512) != 0 ? -1 : 0);
        }
    }
}
