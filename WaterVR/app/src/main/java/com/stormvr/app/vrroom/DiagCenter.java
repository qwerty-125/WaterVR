package com.stormvr.app.vrroom;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.PowerManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.stormvr.app.Prefs;
import com.stormvr.app.Ui;
import com.stormvr.app.UpdateChecker;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;

/** Tela da central de diagnóstico: estado de agora, última sessão e teste de rede. */
final class DiagCenter {
    private static final int PINGS = 10;
    private static final int PING_TIMEOUT_MS = 700;

    private DiagCenter() {
    }

    static void save(Context c, DiagLog log) {
        if (log == null || !log.enough()) {
            return;
        }
        c.getSharedPreferences("diag", 0).edit()
                .putString("items", DiagLog.pack(log.report()))
                .putInt("seconds", log.seconds())
                .putLong("when", System.currentTimeMillis()).apply();
    }

    static float batteryTemp(Context c) {
        Intent i = c.registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        return i == null ? 0.0f : i.getIntExtra("temperature", 0) / 10.0f;
    }

    /** Sinal em dBm; 0 = sem Wi-Fi. */
    static int rssi(Context c) {
        WifiInfo w = wifi(c);
        return w == null || w.getNetworkId() == -1 && w.getLinkSpeed() <= 0 || w.getRssi() <= -127 ? 0 : w.getRssi();
    }

    private static WifiInfo wifi(Context c) {
        try {
            return ((WifiManager) c.getApplicationContext().getSystemService(Context.WIFI_SERVICE)).getConnectionInfo();
        } catch (Throwable t) {
            return null;
        }
    }

    private static List<DiagLog.Item> now(Activity a) {
        List<DiagLog.Item> out = new ArrayList<>();
        boolean cam = a.checkSelfPermission("android.permission.CAMERA") == PackageManager.PERMISSION_GRANTED;
        out.add(new DiagLog.Item(cam ? DiagLog.OK : DiagLog.BAD, "Permissão da câmera", cam ? "liberada" : "negada",
                cam ? "" : "Libere a câmera nas permissões do app: mãos, 6DoF e visão real dependem dela."));
        String ar = null;
        try {
            ar = a.getPackageManager().getPackageInfo("com.google.ar.core", 0).versionName;
        } catch (PackageManager.NameNotFoundException ignored) {
            // Tratado abaixo como não instalado.
        }
        out.add(new DiagLog.Item(ar != null ? DiagLog.OK : DiagLog.BAD, "Serviços de RA do Google (ARCore)", ar != null ? "instalado" : "não instalado",
                ar != null ? "" : "Instale \"Google Play Services para RA\" na Play Store."));
        SensorManager sm = (SensorManager) a.getSystemService(Context.SENSOR_SERVICE);
        boolean gyro = sm.getDefaultSensor(Sensor.TYPE_GYROSCOPE) != null;
        out.add(new DiagLog.Item(gyro ? DiagLog.OK : DiagLog.BAD, "Giroscópio", gyro ? "presente" : "ausente", gyro ? "" : "Sem giroscópio a cabeça não gira na sala."));
        float t = batteryTemp(a);
        int ts = t >= 44.0f ? DiagLog.BAD : t >= 41.5f ? DiagLog.WARN : DiagLog.OK;
        out.add(new DiagLog.Item(ts, "Temperatura da bateria", String.format(Locale.ROOT, "%.1f °C", t), ts == DiagLog.OK ? "" : "Deixe o celular esfriar antes de entrar na sala."));
        boolean save = ((PowerManager) a.getSystemService(Context.POWER_SERVICE)).isPowerSaveMode();
        out.add(new DiagLog.Item(save ? DiagLog.WARN : DiagLog.OK, "Economia de energia do Android", save ? "ligada" : "desligada", save ? "Ela reduz o desempenho. Desligue para usar o VR." : ""));
        ActivityManager.MemoryInfo mem = new ActivityManager.MemoryInfo();
        ((ActivityManager) a.getSystemService(Context.ACTIVITY_SERVICE)).getMemoryInfo(mem);
        out.add(new DiagLog.Item(mem.lowMemory ? DiagLog.WARN : DiagLog.OK, "Memória livre", String.format(Locale.ROOT, "%.1f GB", mem.availMem / 1.0E9f), mem.lowMemory ? "Feche outros apps." : ""));
        int r = rssi(a);
        if (r == 0) {
            out.add(new DiagLog.Item(DiagLog.INFO, "Wi-Fi", "desconectado", "Necessário só para internet, Moonlight e SteamVR."));
        } else {
            WifiInfo w = wifi(a);
            boolean slow = w.getFrequency() < 4000;
            int st = Math.max(DiagLog.wifiStatus(r), slow ? DiagLog.WARN : DiagLog.OK);
            out.add(new DiagLog.Item(st, "Wi-Fi", (slow ? "2,4 GHz" : w.getFrequency() >= 5925 ? "6 GHz" : "5 GHz") + ", " + r + " dBm, " + w.getLinkSpeed() + " Mbps",
                    st == DiagLog.OK ? "" : slow ? "Para Moonlight e SteamVR, prefira a rede de 5 GHz." : "Sinal fraco: fique mais perto do roteador."));
        }
        return out;
    }

    static void show(final Activity a) {
        final Dialog d = new Dialog(a);
        d.requestWindowFeature(1);
        LinearLayout box = new LinearLayout(a);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackground(Ui.INSTANCE.soft(a, Ui.INSTANCE.getCARD(), 26));
        int p = Ui.INSTANCE.dp(a, 18);
        box.setPadding(p, p, p, p);
        box.addView(text(a, "Central de diagnóstico", 20.0f, -1));

        final List<DiagLog.Item> cur = now(a);
        final StringBuilder report = new StringBuilder("WaterVR " + UpdateChecker.INSTANCE.realVersion(a) + "\n" + Build.MANUFACTURER + " " + Build.MODEL + " · Android " + Build.VERSION.RELEASE + "\n");
        SharedPreferences sp = a.getSharedPreferences("diag", 0);
        List<DiagLog.Item> last = DiagLog.unpack(sp.getString("items", ""));
        String head = last.isEmpty() ? "Última sessão na Sala VR" : "Última sessão · " + new SimpleDateFormat("dd/MM HH:mm", Locale.ROOT).format(new Date(sp.getLong("when", 0L))) + " · " + DiagLog.time(sp.getInt("seconds", 0));
        section(a, box, report, head);
        if (last.isEmpty()) {
            box.addView(text(a, "Ainda sem dados. Fique pelo menos " + DiagLog.MIN_SECONDS + " segundos na sala, saia e abra de novo.", 13.0f, Ui.INSTANCE.getMUTED()));
        } else {
            String v = DiagLog.verdict(last);
            box.addView(text(a, v, 14.0f, -1));
            report.append(v).append('\n');
            items(a, box, report, last);
        }
        section(a, box, report, "Agora");
        items(a, box, report, cur);

        section(a, box, report, "Rede");
        final LinearLayout net = new LinearLayout(a);
        net.setOrientation(LinearLayout.VERTICAL);
        box.addView(net);
        final StringBuilder netReport = new StringBuilder();
        final boolean[] busy = new boolean[1];
        gap(a, box, Ui.INSTANCE.button(a, "Testar a rede", true, () -> {
            if (!busy[0]) {
                busy[0] = true;
                testNet(a, d, net, netReport, busy);
            }
            return Unit.INSTANCE;
        }));
        gap(a, box, Ui.INSTANCE.button(a, "Copiar relatório", false, () -> {
            ((ClipboardManager) a.getSystemService(Context.CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("WaterVR diagnóstico", report.toString() + netReport));
            Toast.makeText(a, "Relatório copiado. Ele não inclui IP nem nome da rede.", Toast.LENGTH_LONG).show();
            return Unit.INSTANCE;
        }));
        gap(a, box, Ui.INSTANCE.button(a, "Fechar", false, () -> {
            d.dismiss();
            return Unit.INSTANCE;
        }));
        ScrollView sv = new ScrollView(a);
        sv.addView(box);
        d.setContentView(sv);
        if (d.getWindow() != null) {
            d.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            d.getWindow().setLayout((int) (a.getResources().getDisplayMetrics().widthPixels * 0.94f), -2);
        }
        d.show();
    }

    private static void testNet(final Activity a, final Dialog d, final LinearLayout net, final StringBuilder report, final boolean[] busy) {
        net.removeAllViews();
        net.addView(text(a, "Testando por alguns segundos…", 13.0f, Ui.INSTANCE.getMUTED()));
        final String pc = new Prefs(a).getHost();
        final int gw = gateway(a);
        new Thread(() -> {
            final List<DiagLog.Item> res = new ArrayList<>();
            if (gw == 0) {
                res.add(new DiagLog.Item(DiagLog.INFO, "Roteador", "sem Wi-Fi", "Conecte ao Wi-Fi e teste de novo."));
            } else {
                res.add(ping("Roteador", (gw & 255) + "." + (gw >> 8 & 255) + "." + (gw >> 16 & 255) + "." + (gw >>> 24)));
            }
            if (pc == null || pc.trim().isEmpty()) {
                res.add(new DiagLog.Item(DiagLog.INFO, "PC", "nenhum escolhido", "Escolha o PC na tela inicial para testar."));
            } else {
                res.add(ping("PC", pc.trim()));
            }
            a.runOnUiThread(() -> {
                busy[0] = false;
                if (d.isShowing()) {
                    net.removeAllViews();
                    report.setLength(0);
                    items(a, net, report, res);
                }
            });
        }, "watervr-diag").start();
    }

    private static int gateway(Context c) {
        try {
            return ((WifiManager) c.getApplicationContext().getSystemService(Context.WIFI_SERVICE)).getDhcpInfo().gateway;
        } catch (Throwable t) {
            return 0;
        }
    }

    private static DiagLog.Item ping(String name, String host) {
        List<Float> ms = new ArrayList<>();
        int sent = 0;
        try {
            InetAddress addr = InetAddress.getByName(host);
            while (sent < PINGS) {
                sent++;
                long t0 = System.nanoTime();
                if (addr.isReachable(PING_TIMEOUT_MS)) {
                    ms.add((System.nanoTime() - t0) / 1000000.0f);
                } else if (sent == 3 && ms.isEmpty()) {
                    break;
                }
                Thread.sleep(100L);
            }
        } catch (Exception ignored) {
            // Sem resposta: o resultado abaixo já diz isso.
        }
        return DiagLog.ping(name, sent, ms);
    }

    private static void section(Activity a, LinearLayout box, StringBuilder report, String title) {
        TextView t = text(a, title, 16.0f, Ui.INSTANCE.getOK());
        t.setPadding(0, Ui.INSTANCE.dp(a, 16), 0, Ui.INSTANCE.dp(a, 4));
        box.addView(t);
        report.append("\n== ").append(title).append(" ==\n");
    }

    private static void items(Activity a, LinearLayout box, StringBuilder report, List<DiagLog.Item> list) {
        for (DiagLog.Item i : list) {
            TextView t = text(a, DiagLog.mark(i.status) + "  " + i.title + ": " + i.value, 14.0f, -1);
            t.setPadding(0, Ui.INSTANCE.dp(a, 8), 0, 0);
            box.addView(t);
            if (!i.tip.isEmpty()) {
                box.addView(text(a, i.tip, 12.5f, Ui.INSTANCE.getMUTED()));
            }
            report.append(DiagLog.mark(i.status)).append(' ').append(i.title).append(": ").append(i.value).append('\n');
        }
    }

    private static void gap(Activity a, LinearLayout box, android.view.View v) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = Ui.INSTANCE.dp(a, 10);
        box.addView(v, lp);
    }

    private static TextView text(Activity a, String s, float size, int color) {
        TextView t = new TextView(a);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setLineSpacing(0.0f, 1.1f);
        return t;
    }
}
