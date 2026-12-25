package com.stormvr.app;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Ordem entre versões de mesmo número: alpha, beta, rc e, por último, a final. */
public final class VersionStage {
    private static final Pattern PRE = Pattern.compile("(alpha|beta|rc)[.\\-_ ]?(\\d{1,4})?", Pattern.CASE_INSENSITIVE);

    private VersionStage() {
    }

    public static int of(String version) {
        Matcher m = PRE.matcher(version == null ? "" : version);
        if (!m.find()) {
            return Integer.MAX_VALUE;
        }
        String kind = m.group(1).toLowerCase(java.util.Locale.ROOT);
        int base = kind.equals("alpha") ? 10000 : kind.equals("beta") ? 20000 : 30000;
        return base + (m.group(2) == null ? 0 : Integer.parseInt(m.group(2)));
    }
}
