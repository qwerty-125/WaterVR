package com.stormvr.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Toast;
import com.stormvr.app.moonlight.MoonlightActivity;
import com.stormvr.app.moonlight.MoonlightStore;
import com.stormvr.app.vrroom.VrRoomActivity;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SteamVrFlow.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u000e"}, d2 = {"Lcom/stormvr/app/SteamVrFlow;", "", "()V", "askIp", "", "a", "Landroid/app/Activity;", "chooseScreen", "ip", "", "go", "screen", "", "start", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SteamVrFlow {
    public static final SteamVrFlow INSTANCE = new SteamVrFlow();

    private SteamVrFlow() {
    }

    public final void start(final Activity a) {
        Intrinsics.checkNotNullParameter(a, "a");
        Prefs p = new Prefs(a);
        if (!StringsKt.isBlank(p.getHost())) {
            chooseScreen(a, p.getHost());
            return;
        }
        MoonlightStore store = new MoonlightStore(a);
        final ArrayList items = new ArrayList(store.hosts());
        if ((!StringsKt.isBlank(p.getHost())) && !items.contains(p.getHost())) {
            items.add(0, p.getHost());
        }
        ArrayList $this$map$iv = items;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            if (Intrinsics.areEqual(it, p.getHost())) {
                it = it + "   (último usado)";
            }
            destination$iv$iv.add(it);
        }
        ArrayList labels = new ArrayList((List) destination$iv$iv);
        labels.add("Digitar outro IP...");
        ArrayList $this$toTypedArray$iv = labels;
        new AlertDialog.Builder(a).setTitle("Escolha o PC").setItems((CharSequence[]) $this$toTypedArray$iv.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.stormvr.app.SteamVrFlow$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SteamVrFlow.start$lambda$1(items, a, dialogInterface, i);
            }
        }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(ArrayList items, Activity a, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(items, "$items");
        Intrinsics.checkNotNullParameter(a, "$a");
        if (i < items.size()) {
            SteamVrFlow steamVrFlow = INSTANCE;
            Object obj = items.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            steamVrFlow.chooseScreen(a, (String) obj);
            return;
        }
        INSTANCE.askIp(a);
    }

    private final void askIp(final Activity a) {
        final EditText $this$askIp_u24lambda_u242 = new EditText(a);
        $this$askIp_u24lambda_u242.setHint("ex.: 192.168.0.10");
        $this$askIp_u24lambda_u242.setInputType(1);
        $this$askIp_u24lambda_u242.setSingleLine();
        new AlertDialog.Builder(a).setTitle("IP do PC").setView($this$askIp_u24lambda_u242).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.SteamVrFlow$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SteamVrFlow.askIp$lambda$3($this$askIp_u24lambda_u242, a, dialogInterface, i);
            }
        }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askIp$lambda$3(EditText et, Activity a, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(et, "$et");
        Intrinsics.checkNotNullParameter(a, "$a");
        String ip = StringsKt.trim((CharSequence) et.getText().toString()).toString();
        if (ip.length() == 0) {
            return;
        }
        try {
            new MoonlightStore(a).addHost(ip);
        } catch (Throwable th) {
        }
        INSTANCE.chooseScreen(a, ip);
    }

    private final void chooseScreen(final Activity a, final String ip) {
        Prefs p = new Prefs(a);
        if (p.getSteamVrScreen() != 0) {
            go(a, ip, p.getSteamVrScreen());
        } else {
            new AlertDialog.Builder(a).setTitle("Tela").setItems(new String[]{"Tela cheia (Moonlight)", "Sala 3D (tela flutuante)"}, new DialogInterface.OnClickListener() { // from class: com.stormvr.app.SteamVrFlow$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SteamVrFlow.chooseScreen$lambda$4(a, ip, dialogInterface, i);
                }
            }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chooseScreen$lambda$4(Activity a, String ip, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(a, "$a");
        Intrinsics.checkNotNullParameter(ip, "$ip");
        INSTANCE.go(a, ip, i + 1);
    }

    private final void go(Activity a, final String ip, int screen) {
        boolean paired;
        Prefs p = new Prefs(a);
        try {
            paired = new MoonlightStore(a).paired(ip);
        } catch (Throwable th) {
            paired = false;
        }
        if (!paired) {
            Toast.makeText(a, "Primeiro pareie o PC com o Moonlight.", 0).show();
            a.startActivity(new Intent(a, (Class<?>) MoonlightActivity.class).putExtra("pairIp", ip).putExtra("returnHome", true));
            return;
        }
        try {
            if (PoseService.State.INSTANCE.getRunning()) {
                a.startService(new Intent(a, (Class<?>) PoseService.class).setAction(PoseService.ACTION_STOP));
            }
        } catch (Throwable th2) {
        }
        p.setHost(ip);
        try {
            new MoonlightStore(a).setLastHost(ip);
        } catch (Throwable th3) {
        }
        if (p.getSteamVrLaunch()) {
            new Thread(new Runnable() { // from class: com.stormvr.app.SteamVrFlow$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    SteamVrFlow.go$lambda$6(ip);
                }
            }).start();
        }
        Intent i = new Intent(a, (Class<?>) VrRoomActivity.class);
        if (screen == 1) {
            i.putExtra(VrRoomActivity.EXTRA_TRACK_ONLY, true);
        } else {
            i.putExtra(VrRoomActivity.EXTRA_STEAMVR_ROOM, true);
        }
        Toast.makeText(a, "SteamVR → " + ip + " (" + (p.getSixDof() ? "6DoF" : "3DoF") + ")", 0).show();
        a.startActivity(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void go$lambda$6(String ip) {
        Intrinsics.checkNotNullParameter(ip, "$ip");
        try {
            DatagramSocket datagramSocket = new DatagramSocket();
            try {
                DatagramSocket sock = datagramSocket;
                byte[] data = "STORMVR_LAUNCH".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(data, "getBytes(...)");
                sock.send(new DatagramPacket(data, data.length, InetAddress.getByName(ip), 5560));
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(datagramSocket, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(datagramSocket, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
        }
    }
}
