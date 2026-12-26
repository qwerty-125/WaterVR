package com.stormvr.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/** Créditos e licenças embutidos em assets/licencas. */
public final class Licenses {
    private Licenses() {
    }

    public static void show(Activity a) {
        open(a, "Créditos e licenças", "AVISOS.txt", true);
    }

    private static void open(Activity a, String title, String file, boolean more) {
        float d = a.getResources().getDisplayMetrics().density;
        TextView text = new TextView(a);
        text.setText(readAsset(a, "licencas/" + file));
        text.setTextSize(13.0f);
        text.setTextIsSelectable(true);
        text.setPadding((int) (20 * d), (int) (12 * d), (int) (20 * d), (int) (12 * d));
        ScrollView scroll = new ScrollView(a);
        scroll.addView(text);
        AlertDialog.Builder b = new AlertDialog.Builder(a, android.R.style.Theme_DeviceDefault_Dialog_Alert).setTitle(title).setView(scroll).setPositiveButton("Fechar", null);
        if (more) {
            b.setNeutralButton("AGPL-3.0", (dialog, which) -> open(a, "GNU AGPL v3", "AGPL-3.0.txt", false));
            b.setNegativeButton("Terceiros", (dialog, which) -> open(a, "Licenças de terceiros", "TERCEIROS.txt", false));
        }
        b.show();
    }

    static String readAsset(Activity a, String file) {
        try (InputStream in = a.getAssets().open(file)) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            return "Não foi possível abrir o texto.";
        }
    }
}
