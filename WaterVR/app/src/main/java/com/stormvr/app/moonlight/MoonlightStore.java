package com.stormvr.app.moonlight;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.limelight.nvstream.http.NvHTTP;
import com.limelight.preferences.PreferenceConfiguration;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes12.dex */
public final class MoonlightStore {
    private final SharedPreferences p;

    public MoonlightStore(Context c) {
        this.p = c.getSharedPreferences("stormvr_moonlight", 0);
    }

    public List<String> hosts() {
        List<String> out = new ArrayList<>();
        String s = this.p.getString("hosts", "");
        for (String h : s.split(",")) {
            if (!h.trim().isEmpty()) {
                out.add(h.trim());
            }
        }
        return out;
    }

    public void addHost(String ip) {
        List<String> h = hosts();
        if (!h.contains(ip)) {
            h.add(ip);
            saveHosts(h);
        }
    }

    public void removeHost(String ip) {
        List<String> h = hosts();
        h.remove(ip);
        saveHosts(h);
        this.p.edit().remove("cert_" + ip).apply();
    }

    public String lastHost() {
        return this.p.getString("lasthost", "");
    }

    public void setLastHost(String ip) {
        this.p.edit().putString("lasthost", ip).apply();
    }

    private void saveHosts(List<String> h) {
        this.p.edit().putString("hosts", TextUtils.join(",", h)).apply();
    }

    public String uniqueId() {
        String id = this.p.getString("uid", null);
        if (id == null) {
            Random r = new Random();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 16; i++) {
                sb.append(Integer.toHexString(r.nextInt(16)));
            }
            String id2 = sb.toString();
            this.p.edit().putString("uid", id2).apply();
            return id2;
        }
        return id;
    }

    public void saveCert(String ip, X509Certificate cert) {
        try {
            this.p.edit().putString("cert_" + ip, Base64.encodeToString(cert.getEncoded(), 2)).apply();
        } catch (Exception e) {
        }
    }

    public X509Certificate cert(String ip) {
        String s = this.p.getString("cert_" + ip, null);
        if (s == null) {
            return null;
        }
        try {
            return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(Base64.decode(s, 2)));
        } catch (Exception e) {
            return null;
        }
    }

    public boolean paired(String ip) {
        return cert(ip) != null;
    }

    public int width() {
        return this.p.getInt("w", 1920);
    }

    public int height() {
        return this.p.getInt("h", 1080);
    }

    public int fps() {
        return this.p.getInt("fps", 60);
    }

    public int bitrateKbps() {
        return this.p.getInt("kbps69", 0);
    }

    public int effectiveBitrateKbps() {
        int k = bitrateKbps();
        return k > 0 ? k : autoBitrateKbps(width(), height(), fps());
    }

    public static int autoBitrateKbps(int w, int h, int fps) {
        int b;
        try {
            b = PreferenceConfiguration.getDefaultBitrate(w + "x" + h, String.valueOf(fps));
        } catch (Throwable th) {
            b = 20000;
        }
        return Math.min(150000, Math.max(NvHTTP.LONG_CONNECTION_TIMEOUT, (int) (b * 1.5f)));
    }

    public void setResolution(int w, int h) {
        this.p.edit().putInt("w", w).putInt("h", h).apply();
    }

    public void setFps(int f) {
        this.p.edit().putInt("fps", f).apply();
    }

    public void setBitrateKbps(int k) {
        this.p.edit().putInt("kbps69", k).apply();
    }

    public boolean fill() {
        return this.p.getBoolean("fill", false);
    }

    public void setFill(boolean on) {
        this.p.edit().putBoolean("fill", on).apply();
    }

    public String tvApp() {
        return this.p.getString("tvapp", "Desktop");
    }

    public void setTvApp(String name) {
        this.p.edit().putString("tvapp", name).apply();
    }

    public boolean askApp() {
        return this.p.getBoolean("askapp", true);
    }

    public void setAskApp(boolean on) {
        this.p.edit().putBoolean("askapp", on).apply();
    }

    public boolean localAudio() {
        return this.p.getBoolean("localaudio", true);
    }

    public void setLocalAudio(boolean on) {
        this.p.edit().putBoolean("localaudio", on).apply();
    }

    public int mouseMode() {
        return this.p.getInt("mousemode", 0);
    }

    public void setMouseMode(int m) {
        this.p.edit().putInt("mousemode", m).apply();
    }

    public boolean ptrSame() {
        return this.p.getBoolean("ptrsame", true);
    }

    public void setPtrSame(boolean v) {
        this.p.edit().putBoolean("ptrsame", v).apply();
    }

    public int ptrMode(int k) {
        return this.p.getInt("ptrmode" + (k == 0 ? 0 : 1), 0);
    }

    public void setPtrMode(int k, int m) {
        this.p.edit().putInt("ptrmode" + (k == 0 ? 0 : 1), m).apply();
    }

    public boolean padToPc() {
        return this.p.getBoolean("padtopc", true);
    }

    public void setPadToPc(boolean on) {
        this.p.edit().putBoolean("padtopc", on).apply();
    }
}
