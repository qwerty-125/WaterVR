package com.stormvr.app;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleController.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u0011"}, d2 = {"com/stormvr/app/BleController$gattCb$1", "Landroid/bluetooth/BluetoothGattCallback;", "onCharacteristicChanged", "", "g", "Landroid/bluetooth/BluetoothGatt;", "ch", "Landroid/bluetooth/BluetoothGattCharacteristic;", "value", "", "onConnectionStateChange", "st", "", "newState", "onMtuChanged", "mtu", "onServicesDiscovered", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BleController$gattCb$1 extends BluetoothGattCallback {
    BleController$gattCb$1() {
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt g, int st, int newState) {
        Intrinsics.checkNotNullParameter(g, "g");
        String addr = g.getDevice().getAddress();
        switch (newState) {
            case 0:
                try {
                    g.close();
                } catch (Exception e) {
                }
                BleController.gatts.remove(addr);
                BleController.cmdChars.remove(addr);
                if (Intrinsics.areEqual(BleController.pending, addr)) {
                    BleController bleController = BleController.INSTANCE;
                    BleController.pending = null;
                }
                ControllerHub.INSTANCE.release("ble:" + addr);
                BleController.INSTANCE.refreshStatus();
                if (BleController.running) {
                    BleController.handler.postDelayed(new Runnable() { // from class: com.stormvr.app.BleController$gattCb$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            BleController$gattCb$1.onConnectionStateChange$lambda$0();
                        }
                    }, 1000L);
                }
                break;
            case 2:
                BleController.INSTANCE.status("Conectado; configurando…");
                if (!g.requestMtu(64)) {
                    g.discoverServices();
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConnectionStateChange$lambda$0() {
        BleController.INSTANCE.scan();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt g, int mtu, int st) {
        Intrinsics.checkNotNullParameter(g, "g");
        g.discoverServices();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt g, int st) {
        BluetoothGattCharacteristic data;
        BluetoothGattCharacteristic it;
        Intrinsics.checkNotNullParameter(g, "g");
        String addr = g.getDevice().getAddress();
        BluetoothGattService s = g.getService(BleController.SERVICE);
        if (s != null) {
            data = s.getCharacteristic(BleController.DATA);
        } else {
            data = null;
        }
        if (data == null) {
            BleController.INSTANCE.status("Serviço do StormVR não encontrado");
            g.disconnect();
            return;
        }
        if (s != null && (it = s.getCharacteristic(BleController.CMD)) != null) {
            HashMap map = BleController.cmdChars;
            Intrinsics.checkNotNull(addr);
            map.put(addr, it);
        }
        LinkedHashMap linkedHashMap = BleController.gatts;
        Intrinsics.checkNotNull(addr);
        linkedHashMap.put(addr, g);
        if (Intrinsics.areEqual(BleController.pending, addr)) {
            BleController bleController = BleController.INSTANCE;
            BleController.pending = null;
        }
        g.setCharacteristicNotification(data, true);
        BluetoothGattDescriptor d = data.getDescriptor(BleController.CCC);
        if (d != null) {
            d.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
            g.writeDescriptor(d);
        }
        BleController.INSTANCE.refreshStatus();
        BleController.handler.postDelayed(new Runnable() { // from class: com.stormvr.app.BleController$gattCb$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BleController$gattCb$1.onServicesDiscovered$lambda$2();
            }
        }, 600L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onServicesDiscovered$lambda$2() {
        BleController.INSTANCE.scan();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt g, BluetoothGattCharacteristic ch, byte[] value) {
        Intrinsics.checkNotNullParameter(g, "g");
        Intrinsics.checkNotNullParameter(ch, "ch");
        Intrinsics.checkNotNullParameter(value, "value");
        BleController bleController = BleController.INSTANCE;
        String address = g.getDevice().getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        bleController.parse(address, value);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt g, BluetoothGattCharacteristic ch) {
        Intrinsics.checkNotNullParameter(g, "g");
        Intrinsics.checkNotNullParameter(ch, "ch");
        byte[] v = ch.getValue();
        if (v != null) {
            BleController bleController = BleController.INSTANCE;
            String address = g.getDevice().getAddress();
            Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            bleController.parse(address, v);
        }
    }
}
