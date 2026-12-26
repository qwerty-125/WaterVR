package com.stormvr.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.widget.ScrollView;
import android.widget.TextView;

/** Novidades de cada versão, em assets/changelog.txt. Linhas com "# " são títulos. */
public final class Changelog {
    private static final String PREFS = "changelog";
    private static final String SEEN = "vista";

    private Changelog() {
    }

    /** Mostra só na primeira abertura de cada versão; {@code then} roda depois de fechar, ou já, se não houver o que mostrar. */
    static void showIfNew(Activity a, Runnable then) {
        String version = UpdateChecker.INSTANCE.realVersion(a);
        if (version.equals(a.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(SEEN, ""))) {
            then.run();
            return;
        }
        show(a, () -> {
            a.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(SEEN, version).apply();
            then.run();
        });
    }

    static void show(Activity a, Runnable closed) {
        float d = a.getResources().getDisplayMetrics().density;
        TextView text = new TextView(a);
        text.setText(styled(Licenses.readAsset(a, "changelog.txt")));
        text.setTextSize(14.0f);
        text.setLineSpacing(3 * d, 1.0f);
        text.setPadding((int) (22 * d), (int) (12 * d), (int) (22 * d), (int) (12 * d));
        ScrollView scroll = new ScrollView(a);
        scroll.addView(text);
        AlertDialog dialog = new AlertDialog.Builder(a, android.R.style.Theme_DeviceDefault_Dialog_Alert)
                .setTitle("Changelog").setView(scroll).setPositiveButton("Fechar", null).create();
        // Recriar a tela também dispensa o diálogo; aí ele ainda não foi lido.
        dialog.setOnDismissListener(x -> {
            if (closed != null && !a.isDestroyed()) {
                closed.run();
            }
        });
        dialog.show();
    }

    private static CharSequence styled(String raw) {
        SpannableStringBuilder out = new SpannableStringBuilder();
        for (String line : raw.trim().split("\r?\n")) {
            int from = out.length();
            boolean title = line.startsWith("# ");
            out.append(title ? line.substring(2) : line);
            if (title) {
                out.setSpan(new StyleSpan(Typeface.BOLD), from, out.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                out.setSpan(new RelativeSizeSpan(1.2f), from, out.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            out.append('\n');
        }
        return out;
    }
}
