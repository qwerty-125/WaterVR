package com.stormvr.app;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.input.InputManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.InputDevice;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: JoyConUi.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f*\u0002\u000f\u0014\u0018\u0000 *2\u00020\u0001:\u0001*B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u000bH\u0002J\b\u0010\"\u001a\u00020\u0017H\u0002J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\fH\u0003J\u0006\u0010%\u001a\u00020\u001fJ\b\u0010&\u001a\u00020\u001fH\u0003J\b\u0010'\u001a\u00020\u001fH\u0003J\u0006\u0010(\u001a\u00020\u001fJ\b\u0010)\u001a\u00020\u001fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/stormvr/app/JoyConSection;", "", "a", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "adapter", "Landroid/bluetooth/BluetoothAdapter;", "box", "Landroid/widget/LinearLayout;", "found", "Ljava/util/LinkedHashMap;", "", "Landroid/bluetooth/BluetoothDevice;", "Lkotlin/collections/LinkedHashMap;", "inputListener", "com/stormvr/app/JoyConSection$inputListener$1", "Lcom/stormvr/app/JoyConSection$inputListener$1;", "main", "Landroid/os/Handler;", "rx", "com/stormvr/app/JoyConSection$rx$1", "Lcom/stormvr/app/JoyConSection$rx$1;", "scanning", "", "started", "status", "Landroid/widget/TextView;", "view", "getView", "()Landroid/widget/LinearLayout;", "askPerm", "", "granted", "p", "hasPerm", "isPad", "d", "onPermissionResult", "render", "scan", "start", "stop", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JoyConSection {
    public static final int REQ = 4242;
    private final Activity a;
    private final BluetoothAdapter adapter;
    private final LinearLayout box;
    private final LinkedHashMap<String, BluetoothDevice> found;
    private final InputManager.InputDeviceListener inputListener;
    private final Handler main;
    private final BroadcastReceiver rx;
    private boolean scanning;
    private boolean started;
    private final TextView status;
    private final LinearLayout view;

    /* JADX WARN: Type inference failed for: r0v13, types: [com.stormvr.app.JoyConSection$rx$1] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.stormvr.app.JoyConSection$inputListener$1] */
    public JoyConSection(Activity a) {
        BluetoothAdapter adapter;
        Intrinsics.checkNotNullParameter(a, "a");
        this.a = a;
        this.view = Ui.INSTANCE.section(this.a, "🎮", "Joy-Cons e controles", "Procure e pareie Joy-Con (L/R) ou Pro Controller. Segure o botão de sincronização do Joy-Con (entre SL e SR) até as luzes piscarem e toque em Procurar.");
        this.status = Ui.INSTANCE.label(this.a, "", 12.5f, Ui.INSTANCE.getMUTED());
        LinearLayout $this$box_u24lambda_u240 = new LinearLayout(this.a);
        $this$box_u24lambda_u240.setOrientation(1);
        this.box = $this$box_u24lambda_u240;
        this.found = new LinkedHashMap<>();
        this.main = new Handler(Looper.getMainLooper());
        try {
            Object systemService = this.a.getSystemService("bluetooth");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
            adapter = ((BluetoothManager) systemService).getAdapter();
        } catch (Throwable th) {
            adapter = null;
        }
        this.adapter = adapter;
        this.view.addView(this.status);
        this.view.addView(this.box);
        this.rx = new BroadcastReceiver() { // from class: com.stormvr.app.JoyConSection$rx$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context c, Intent i) {
                BluetoothDevice d;
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(i, "i");
                String action = i.getAction();
                if (action != null) {
                    switch (action.hashCode()) {
                        case -1780914469:
                            if (action.equals("android.bluetooth.adapter.action.DISCOVERY_FINISHED")) {
                                JoyConSection.this.scanning = false;
                                JoyConSection.this.render();
                                break;
                            }
                            break;
                        case 1167529923:
                            if (action.equals("android.bluetooth.device.action.FOUND") && (d = (BluetoothDevice) i.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) != null && JoyConSection.this.isPad(d)) {
                                LinkedHashMap linkedHashMap = JoyConSection.this.found;
                                String address = d.getAddress();
                                Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
                                linkedHashMap.put(address, d);
                                JoyConSection.this.render();
                            }
                            break;
                        case 2116862345:
                            if (action.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                                JoyConSection.this.render();
                                break;
                            }
                            break;
                    }
                }
            }
        };
        this.inputListener = new InputManager.InputDeviceListener() { // from class: com.stormvr.app.JoyConSection$inputListener$1
            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceAdded(int id) {
                JoyConSection.this.render();
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceRemoved(int id) {
                JoyConSection.this.render();
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceChanged(int id) {
                JoyConSection.this.render();
            }
        };
    }

    public final LinearLayout getView() {
        return this.view;
    }

    private final boolean granted(String p) {
        return this.a.checkSelfPermission(p) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasPerm() {
        if (Build.VERSION.SDK_INT >= 31) {
            return granted("android.permission.BLUETOOTH_SCAN") && granted("android.permission.BLUETOOTH_CONNECT");
        }
        return granted("android.permission.ACCESS_FINE_LOCATION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void askPerm() {
        if (Build.VERSION.SDK_INT < 31) {
            this.a.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, REQ);
        } else {
            this.a.requestPermissions(new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"}, REQ);
        }
    }

    public final void onPermissionResult() {
        if (hasPerm()) {
            scan();
        } else {
            Toast.makeText(this.a, "Sem a permissão de Bluetooth não dá para procurar o controle.", 1).show();
        }
        render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPad(BluetoothDevice d) {
        String n;
        int cls;
        try {
            n = d.getName();
        } catch (Throwable th) {
            n = null;
        }
        if (n == null) {
            n = "";
        }
        if (StringsKt.contains((CharSequence) n, (CharSequence) "Joy-Con", true) || StringsKt.contains((CharSequence) n, (CharSequence) "Pro Controller", true) || StringsKt.contains((CharSequence) n, (CharSequence) "Nintendo", true) || StringsKt.contains((CharSequence) n, (CharSequence) "Gamepad", true) || StringsKt.contains((CharSequence) n, (CharSequence) "Controller", true)) {
            return true;
        }
        try {
            BluetoothClass bluetoothClass = d.getBluetoothClass();
            cls = bluetoothClass != null ? bluetoothClass.getDeviceClass() : 0;
        } catch (Throwable th2) {
            cls = 0;
        }
        return (cls & 8191) == 1288 || (cls & 8191) == 1284;
    }

    public final void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        IntentFilter f = new IntentFilter();
        f.addAction("android.bluetooth.device.action.FOUND");
        f.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        f.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        try {
            this.a.registerReceiver(this.rx, f);
        } catch (Throwable th) {
        }
        Object systemService = this.a.getSystemService("input");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.input.InputManager");
        ((InputManager) systemService).registerInputDeviceListener(this.inputListener, this.main);
        render();
    }

    public final void stop() {
        BluetoothAdapter bluetoothAdapter;
        if (this.started) {
            this.started = false;
            try {
                this.a.unregisterReceiver(this.rx);
            } catch (Throwable th) {
            }
            Object systemService = this.a.getSystemService("input");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.input.InputManager");
            ((InputManager) systemService).unregisterInputDeviceListener(this.inputListener);
            try {
                if (hasPerm() && (bluetoothAdapter = this.adapter) != null) {
                    bluetoothAdapter.cancelDiscovery();
                }
            } catch (Throwable th2) {
            }
            this.scanning = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scan() {
        final BluetoothAdapter ad = this.adapter;
        if (ad == null) {
            return;
        }
        if (!ad.isEnabled()) {
            Toast.makeText(this.a, "Ligue o Bluetooth do celular.", 1).show();
            try {
                this.a.startActivity(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
            } catch (Throwable th) {
            }
        } else {
            if (!hasPerm()) {
                askPerm();
                return;
            }
            this.found.clear();
            try {
                ad.cancelDiscovery();
                this.scanning = ad.startDiscovery();
            } catch (Throwable th2) {
                this.scanning = false;
            }
            render();
            this.main.postDelayed(new Runnable() { // from class: com.stormvr.app.JoyConSection$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    JoyConSection.scan$lambda$2(JoyConSection.this, ad);
                }
            }, 20000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scan$lambda$2(JoyConSection this$0, BluetoothAdapter ad) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ad, "$ad");
        if (this$0.scanning) {
            try {
                ad.cancelDiscovery();
            } catch (Throwable th) {
            }
            this$0.scanning = false;
            this$0.render();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void render() {
        String str;
        List<BluetoothDevice> bonded;
        String nameValor;
        this.box.removeAllViews();
        float d = this.a.getResources().getDisplayMetrics().density;
        ArrayList<String> pads = new ArrayList();
        int[] deviceIds = InputDevice.getDeviceIds();
        Intrinsics.checkNotNullExpressionValue(deviceIds, "getDeviceIds(...)");
        boolean z = false;
        for (int id : deviceIds) {
            InputDevice dev = InputDevice.getDevice(id);
            if (dev != null && ((dev.getSources() & 1025) == 1025 || (dev.getSources() & 16777232) == 16777232)) {
                pads.add(dev.getName());
            }
        }
        TextView textView = this.status;
        if (this.adapter == null) {
            str = "Este aparelho não tem Bluetooth.";
        } else if (this.scanning) {
            str = "Procurando… deixe o Joy-Con em modo de sincronização (luzes piscando).";
        } else {
            str = pads.isEmpty() ? "Nenhum controle conectado." : pads.size() + " controle(s) conectado(s).";
        }
        textView.setText(str);
        for (String n : pads) {
            LinearLayout linearLayout = this.box;
            TextView $this$render_u24lambda_u243 = new TextView(this.a);
            $this$render_u24lambda_u243.setText("●  " + n + "   —   conectado");
            $this$render_u24lambda_u243.setTextSize(14.0f);
            $this$render_u24lambda_u243.setTextColor(Ui.INSTANCE.getOK());
            float f = 4;
            $this$render_u24lambda_u243.setPadding(0, (int) (f * d), 0, (int) (f * d));
            linearLayout.addView($this$render_u24lambda_u243);
        }
        try {
            Iterable<BluetoothDevice> devices = hasPerm() && this.adapter != null ? this.adapter.getBondedDevices() : null;
            bonded = new ArrayList<>();
            if (devices != null) {
                for (BluetoothDevice device : devices) {
                    if (isPad(device)) {
                        bonded.add(device);
                    }
                }
            }
        } catch (Throwable th) {
            bonded = CollectionsKt.emptyList();
        }
        for (BluetoothDevice b : bonded) {
            String bondedName = null;
            try {
                bondedName = b.getName();
            } catch (Throwable th) {
            }
            if (bondedName == null) {
                bondedName = b.getAddress();
            }
            if (!pads.contains(bondedName)) {
                TextView row = new TextView(this.a);
                row.setText("○  " + bondedName + "   —   pareado (aperte um botão nele para conectar)");
                row.setTextSize(13.0f);
                row.setTextColor(Ui.INSTANCE.getMUTED());
                row.setPadding(0, (int) (4.0f * d), 0, (int) (4.0f * d));
                this.box.addView(row);
            }
        }
        Iterator<Map.Entry<String, BluetoothDevice>> it5 = this.found.entrySet().iterator();
        while (it5.hasNext()) {
            final BluetoothDevice dev2 = it5.next().getValue();
            List $this$any$iv2 = bonded;
            if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                Iterator it6 = $this$any$iv2.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it6.next();
                    BluetoothDevice it7 = (BluetoothDevice) element$iv2;
                    if (Intrinsics.areEqual(it7.getAddress(), dev2.getAddress())) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                z = false;
            } else {
                try {
                    nameValor = dev2.getName();
                } catch (Throwable th3) {
                    nameValor = null;
                }
                final String name = nameValor != null ? nameValor : dev2.getAddress();
                this.box.addView(Ui.INSTANCE.button(this.a, "Parear  " + name, true, new Function0<Unit>() { // from class: com.stormvr.app.JoyConSection.render.5
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Toast toastMakeText;
                        try {
                            if (!dev2.createBond()) {
                                toastMakeText = Toast.makeText(JoyConSection.this.a, "Não consegui iniciar o pareamento. Tente de novo.", 1);
                            } else {
                                toastMakeText = Toast.makeText(JoyConSection.this.a, "Pareando com " + name + "…", 0);
                            }
                            toastMakeText.show();
                        } catch (Throwable th4) {
                        }
                    }
                }));
                z = false;
            }
        }
        this.box.addView(Ui.INSTANCE.button(this.a, this.scanning ? "Procurando…" : "🔎  Procurar Joy-Cons", pads.isEmpty() && this.found.isEmpty(), new Function0<Unit>() { // from class: com.stormvr.app.JoyConSection.render.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (JoyConSection.this.scanning) {
                    return;
                }
                if (JoyConSection.this.hasPerm()) {
                    JoyConSection.this.scan();
                } else {
                    JoyConSection.this.askPerm();
                }
            }
        }));
        this.box.addView(Ui.button$default(Ui.INSTANCE, this.a, "Mapear botões do controle", false, new Function0<Unit>() { // from class: com.stormvr.app.JoyConSection.render.7
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                JoyConSection.this.a.startActivity(new Intent(JoyConSection.this.a, (Class<?>) GamepadMapActivity.class));
            }
        }, 4, null));
    }
}
