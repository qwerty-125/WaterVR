package com.stormvr.app;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleController.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/stormvr/app/BleController$scanCb$1", "Landroid/bluetooth/le/ScanCallback;", "onScanFailed", "", "errorCode", "", "onScanResult", "callbackType", "result", "Landroid/bluetooth/le/ScanResult;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BleController$scanCb$1 extends ScanCallback {
    BleController$scanCb$1() {
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int callbackType, ScanResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        String addr = result.getDevice().getAddress();
        if (BleController.pending != null || BleController.gatts.containsKey(addr) || BleController.gatts.size() >= 2) {
            return;
        }
        BleController bleController = BleController.INSTANCE;
        BleController.pending = addr;
        BleController.INSTANCE.stopScan();
        BleController bleController2 = BleController.INSTANCE;
        BluetoothDevice device = result.getDevice();
        Intrinsics.checkNotNullExpressionValue(device, "getDevice(...)");
        bleController2.connect(device);
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanFailed(int errorCode) {
        BleController bleController = BleController.INSTANCE;
        BleController.scanning = false;
        BleController.INSTANCE.status("Falha na busca Bluetooth (" + errorCode + ")");
        BleController.handler.postDelayed(new Runnable() { // from class: com.stormvr.app.BleController$scanCb$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BleController$scanCb$1.onScanFailed$lambda$0();
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScanFailed$lambda$0() {
        BleController.INSTANCE.scan();
    }
}
