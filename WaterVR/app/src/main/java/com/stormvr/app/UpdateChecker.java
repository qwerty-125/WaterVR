package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.common.net.HttpHeaders;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001)B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ4\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u001c\u0010\r\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\b0\u000eJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004J>\u0010\u0018\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2.\u0010\r\u001a*\u0012\u0018\u0012\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u001a\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\b0\u000eJ\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00192\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0014\u0010 \u001a\u0004\u0018\u00010\u00042\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010'\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/stormvr/app/UpdateChecker;", "", "()V", "DEFAULT_REPO", "", "shownThisRun", "", "autoCheck", "", "act", "Landroid/app/Activity;", "check", "force", "cb", "Lkotlin/Function2;", "Lcom/stormvr/app/UpdateChecker$Info;", "cleanVersion", "v", "currentVersion", "ctx", "Landroid/content/Context;", "isNewer", "latest", "current", "listReleases", "", "Lkotlin/Pair;", "matchesFlavor", "name", "flavor", "nums", "", "pickApk", "assets", "Lorg/json/JSONArray;", "plain", "md", "realVersion", "repo", "showDialog", "info", "Info", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UpdateChecker {
    public static final String DEFAULT_REPO = "qwerty-125/WaterVR";
    public static final UpdateChecker INSTANCE = new UpdateChecker();
    private static volatile boolean shownThisRun;

    private UpdateChecker() {
    }

    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0006\u0010\u000f\u001a\u00020\u0003R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/stormvr/app/UpdateChecker$Info;", "", "tag", "", "title", "pageUrl", "apkUrl", "notes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApkUrl", "()Ljava/lang/String;", "getNotes", "getPageUrl", "getTag", "getTitle", "toJson", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Info {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String apkUrl;
        private final String notes;
        private final String pageUrl;
        private final String tag;
        private final String title;

        public Info(String tag, String title, String pageUrl, String apkUrl, String notes) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
            Intrinsics.checkNotNullParameter(notes, "notes");
            this.tag = tag;
            this.title = title;
            this.pageUrl = pageUrl;
            this.apkUrl = apkUrl;
            this.notes = notes;
        }

        public final String getApkUrl() {
            return this.apkUrl;
        }

        public final String getNotes() {
            return this.notes;
        }

        public final String getPageUrl() {
            return this.pageUrl;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/stormvr/app/UpdateChecker$Info$Companion;", "", "()V", "fromJson", "Lcom/stormvr/app/UpdateChecker$Info;", "s", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Info fromJson(String s) {
                Intrinsics.checkNotNullParameter(s, "s");
                try {
                    JSONObject j = new JSONObject(s);
                    String string = j.getString("tag");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String strOptString = j.optString("title");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = j.optString("page");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = j.optString("apk");
                    if (StringsKt.isBlank(strOptString3)) {
                        strOptString3 = null;
                    }
                    String strOptString4 = j.optString("notes");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    return new Info(string, strOptString, strOptString2, strOptString3, strOptString4);
                } catch (Throwable th) {
                    return null;
                }
            }
        }

        public final String toJson() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put("tag", this.tag).put("title", this.title).put("page", this.pageUrl);
            String str = this.apkUrl;
            if (str == null) {
                str = "";
            }
            String string = jSONObjectPut.put("apk", str).put("notes", this.notes).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    public final String repo(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String string = StringsKt.trim((CharSequence) new Prefs(ctx).getUpdateRepo()).toString();
        if (StringsKt.isBlank(string)) {
            string = DEFAULT_REPO;
        }
        return StringsKt.trim(StringsKt.trim((CharSequence) string).toString(), '/');
    }

    public final String realVersion(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            String str = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0).versionName;
            return str == null ? "0" : str;
        } catch (Throwable th) {
            return "0";
        }
    }

    public final String currentVersion(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String versionOverride = new Prefs(ctx).getVersionOverride();
        if (StringsKt.isBlank(versionOverride)) {
            versionOverride = INSTANCE.realVersion(ctx);
        }
        return versionOverride;
    }

    public final String cleanVersion(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return KtDefaults.joinToString(nums(v), ".", null, null, 0, null, null, 62, null);
    }

    public final void listReleases(final Activity act, final Function2<? super List<Pair<String, Boolean>>, ? super String, Unit> cb) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(cb, "cb");
        final String repo = repo(act);
        new Thread(new Runnable() { // from class: com.stormvr.app.UpdateChecker$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                UpdateChecker.listReleases$lambda$5(repo, act, cb);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listReleases$lambda$5(String repo, final Activity act, final Function2 cb) {
        Intrinsics.checkNotNullParameter(repo, "$repo");
        Intrinsics.checkNotNullParameter(act, "$act");
        Intrinsics.checkNotNullParameter(cb, "$cb");
        List out = null;
        String err = null;
        try {
            if (repo.isEmpty()) {
                throw new java.io.IOException("sem repositório");
            }
            URLConnection uRLConnectionOpenConnection = new URL("https://api.github.com/repos/" + repo + "/releases?per_page=30").openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
            c.setConnectTimeout(8000);
            c.setReadTimeout(8000);
            c.setRequestProperty(HttpHeaders.ACCEPT, "application/vnd.github+json");
            c.setRequestProperty(HttpHeaders.USER_AGENT, "WaterVR-Android");
            if (c.getResponseCode() != 200) {
                err = "GitHub respondeu " + c.getResponseCode() + " (repositório " + repo + ").";
            } else {
                InputStream inputStream = c.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, null);
                    JSONArray arr = new JSONArray(text);
                    ArrayList l = new ArrayList();
                    int length = arr.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject j = arr.getJSONObject(i);
                        if (!j.optBoolean("draft")) {
                            String tag = j.optString("tag_name");
                            UpdateChecker updateChecker = INSTANCE;
                            Intrinsics.checkNotNull(tag);
                            if (!updateChecker.nums(tag).isEmpty()) {
                                l.add(TuplesKt.to(tag, Boolean.valueOf(j.optBoolean("prerelease"))));
                            }
                        }
                    }
                    CollectionsKt.sortWith(l, new Comparator() { // from class: com.stormvr.app.UpdateChecker$$ExternalSyntheticLambda3
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return UpdateChecker.listReleases$lambda$5$lambda$3((Pair) obj, (Pair) obj2);
                        }
                    });
                    out = l;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception e) {
            err = repo.isEmpty() ? "Informe o repositório do GitHub (dono/repositório)." : "Sem conexão com o GitHub (" + e.getClass().getSimpleName() + ").";
        }
        final List r = out;
        final String e2 = err;
        act.runOnUiThread(new Runnable() { // from class: com.stormvr.app.UpdateChecker$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                UpdateChecker.listReleases$lambda$5$lambda$4(act, cb, r, e2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int listReleases$lambda$5$lambda$3(Pair a, Pair b) {
        if (INSTANCE.isNewer((String) a.getFirst(), (String) b.getFirst())) {
            return -1;
        }
        return INSTANCE.isNewer((String) b.getFirst(), (String) a.getFirst()) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listReleases$lambda$5$lambda$4(Activity act, Function2 cb, List $r, String $e) {
        Intrinsics.checkNotNullParameter(act, "$act");
        Intrinsics.checkNotNullParameter(cb, "$cb");
        if (act.isFinishing()) {
            return;
        }
        cb.invoke($r, $e);
    }

    private final List<Integer> nums(String v) {
        MatchResult m = KtDefaults.find(new Regex("\\d+(?:\\.\\d+)+"), v, 0, 2, null);
        if (m == null && (m = KtDefaults.find(new Regex("\\d+"), v, 0, 2, null)) == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = KtDefaults.split((CharSequence) m.getValue(), new char[]{'.'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            Integer intOrNull = StringsKt.toIntOrNull(it);
            destination$iv$iv.add(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
        }
        return (List) destination$iv$iv;
    }

    public final boolean isNewer(String latest, String current) {
        Intrinsics.checkNotNullParameter(latest, "latest");
        Intrinsics.checkNotNullParameter(current, "current");
        List<Integer> listNums = nums(latest);
        List<Integer> listNums2 = nums(current);
        if (listNums.isEmpty()) {
            return false;
        }
        int i = 0;
        int iMax = Math.max(listNums.size(), listNums2.size());
        while (i < iMax) {
            int x = i > CollectionsKt.getLastIndex(listNums) ? 0 : listNums.get(i);
            int y = i > CollectionsKt.getLastIndex(listNums2) ? 0 : listNums2.get(i);
            if (x != y) {
                return x > y;
            }
            i++;
        }
        return VersionStage.of(latest) > VersionStage.of(current);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final boolean matchesFlavor(String name, String flavor) {
        String n = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(n, "toLowerCase(...)");
        boolean noAr = KtDefaults.contains((CharSequence) n, (CharSequence) "noarcore", false, 2, (Object) null) || KtDefaults.contains((CharSequence) n, (CharSequence) "no-arcore", false, 2, (Object) null) || KtDefaults.contains((CharSequence) n, (CharSequence) "no_arcore", false, 2, (Object) null) || KtDefaults.contains((CharSequence) n, (CharSequence) "sem-arcore", false, 2, (Object) null) || KtDefaults.contains((CharSequence) n, (CharSequence) "sem_arcore", false, 2, (Object) null) || KtDefaults.contains((CharSequence) n, (CharSequence) "semarcore", false, 2, (Object) null);
        switch (flavor.hashCode()) {
            case -1409598640:
                if (flavor.equals(BuildConfig.FLAVOR)) {
                    return KtDefaults.contains((CharSequence) n, (CharSequence) BuildConfig.FLAVOR, false, 2, (Object) null) && !noAr;
                }
                break;
            case 109192065:
                if (flavor.equals("saber")) {
                    return KtDefaults.contains((CharSequence) n, (CharSequence) "saber", false, 2, (Object) null);
                }
                break;
            case 1049637969:
                if (flavor.equals("noarcore")) {
                    return noAr;
                }
                break;
        }
        return (flavor.length() > 0) && KtDefaults.contains((CharSequence) n, (CharSequence) flavor, false, 2, (Object) null);
    }

    private final String pickApk(JSONArray assets) throws JSONException {
        if (assets == null) {
            return null;
        }
        String flavor = BuildConfig.FLAVOR.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(flavor, "toLowerCase(...)");
        String same = null;
        String generic = null;
        int length = assets.length();
        for (int i = 0; i < length; i++) {
            JSONObject a = assets.getJSONObject(i);
            String n = a.optString("name");
            String u = a.optString("browser_download_url");
            Intrinsics.checkNotNull(n);
            String lowerCase = n.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (KtDefaults.endsWith(lowerCase, ".apk", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(u);
                if (!StringsKt.isBlank(u)) {
                    if (same == null && matchesFlavor(n, flavor)) {
                        same = u;
                    }
                    if (generic == null) {
                        String lowerCase2 = n.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (!KtDefaults.contains((CharSequence) lowerCase2, (CharSequence) "saber", false, 2, (Object) null)) {
                            generic = u;
                        }
                    }
                }
            }
        }
        return same == null ? generic : same;
    }

    private final String plain(String md) {
        return StringsKt.trim((CharSequence) new Regex("\\n{3,}").replace(new Regex("[#*`>_]+").replace(new Regex("!?\\[([^\\]]*)\\]\\([^)]*\\)").replace(md, "$1"), ""), "\n\n")).toString();
    }

    public final void check(final Activity act, boolean force, final Function2<? super Info, ? super String, Unit> cb) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(cb, "cb");
        final Prefs prefs = new Prefs(act);
        final String repo = repo(act);
        if ((repo.length() == 0) || !KtDefaults.contains((CharSequence) repo, '/', false, 2, (Object) null)) {
            if (force) {
                act.runOnUiThread(new Runnable() { // from class: com.stormvr.app.UpdateChecker$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        UpdateChecker.check$lambda$9(cb);
                    }
                });
            }
        } else if (force || System.currentTimeMillis() - prefs.getUpdateCheckedAt() >= 3600000) {
            new Thread(new Runnable() { // from class: com.stormvr.app.UpdateChecker$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    UpdateChecker.check$lambda$13(repo, prefs, act, cb);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void check$lambda$9(Function2 cb) {
        Intrinsics.checkNotNullParameter(cb, "$cb");
        cb.invoke(null, "Informe o repositório do GitHub (dono/repositório) abaixo.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0125  */
    /* JADX WARN: Code duplicated, block: B:35:0x019d A[Catch: Exception -> 0x01ac, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ac, blocks: (B:3:0x001f, B:5:0x0067, B:6:0x0083, B:8:0x008b, B:9:0x00ab, B:11:0x00c1, B:13:0x00cc, B:16:0x00da, B:19:0x00f5, B:21:0x0101, B:24:0x0116, B:27:0x0126, B:29:0x012b, B:31:0x0143, B:34:0x015a, B:35:0x019d, B:42:0x01a8, B:43:0x01ab, B:12:0x00c4, B:14:0x00ce, B:39:0x01a5), top: B:50:0x001f, inners: #0, #2 }] */
    public static final void check$lambda$13(String repo, Prefs prefs, final Activity act, final Function2 cb) {
        Intrinsics.checkNotNullParameter(repo, "$repo");
        Intrinsics.checkNotNullParameter(prefs, "$prefs");
        Intrinsics.checkNotNullParameter(act, "$act");
        Intrinsics.checkNotNullParameter(cb, "$cb");
        String err = null;
        Info info = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL("https://api.github.com/repos/" + repo + "/releases?per_page=20").openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
            c.setConnectTimeout(8000);
            c.setReadTimeout(8000);
            c.setRequestProperty(HttpHeaders.ACCEPT, "application/vnd.github+json");
            c.setRequestProperty(HttpHeaders.USER_AGENT, "WaterVR-Android");
            if (c.getResponseCode() == 404) {
                err = "Nenhuma release publicada em github.com/" + repo + " (ou o repositório é privado).";
            } else if (c.getResponseCode() != 200) {
                err = "GitHub respondeu " + c.getResponseCode() + ".";
            } else {
                InputStream inputStream = c.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, null);
                    JSONArray arr = new JSONArray(text);
                    prefs.setUpdateCheckedAt(System.currentTimeMillis());
                    JSONObject best = null;
                    int length = arr.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject j = arr.getJSONObject(i);
                        if (!j.optBoolean("draft")) {
                            String tag = j.optString("tag_name");
                            UpdateChecker updateChecker = INSTANCE;
                            Intrinsics.checkNotNull(tag);
                            if (!updateChecker.nums(tag).isEmpty()) {
                                if (best != null) {
                                    UpdateChecker updateChecker2 = INSTANCE;
                                    String strOptString = best.optString("tag_name");
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                    if (updateChecker2.isNewer(tag, strOptString)) {
                                        best = j;
                                    }
                                } else {
                                    best = j;
                                }
                            }
                        }
                    }
                    if (best != null) {
                        UpdateChecker updateChecker3 = INSTANCE;
                        String strOptString2 = best.optString("tag_name");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        if (updateChecker3.isNewer(strOptString2, INSTANCE.currentVersion(act))) {
                            String tag2 = best.optString("tag_name");
                            Intrinsics.checkNotNull(tag2);
                            String strOptString3 = best.optString("name");
                            if (StringsKt.isBlank(strOptString3)) {
                                strOptString3 = tag2;
                            }
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "ifBlank(...)");
                            String str = strOptString3;
                            String strOptString4 = best.optString("html_url");
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                            String strPickApk = INSTANCE.pickApk(best.optJSONArray("assets"));
                            UpdateChecker updateChecker4 = INSTANCE;
                            String strOptString5 = best.optString("body");
                            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                            info = new Info(tag2, str, strOptString4, strPickApk, StringsKt.take(updateChecker4.plain(strOptString5), 700));
                            prefs.setUpdateInfo(info.toJson());
                        } else {
                            prefs.setUpdateInfo("");
                        }
                    } else {
                        prefs.setUpdateInfo("");
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception e) {
            err = "Sem conexão com o GitHub (" + e.getClass().getSimpleName() + ").";
        }
        final Info r = info;
        final String e2 = err;
        act.runOnUiThread(new Runnable() { // from class: com.stormvr.app.UpdateChecker$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                UpdateChecker.check$lambda$13$lambda$12(act, cb, r, e2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void check$lambda$13$lambda$12(Activity act, Function2 cb, Info $r, String $e) {
        Intrinsics.checkNotNullParameter(act, "$act");
        Intrinsics.checkNotNullParameter(cb, "$cb");
        if (act.isFinishing()) {
            return;
        }
        cb.invoke($r, $e);
    }

    public final void autoCheck(final Activity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        final Prefs prefs = new Prefs(act);
        Info cached = Info.INSTANCE.fromJson(prefs.getUpdateInfo());
        if (cached != null && isNewer(cached.getTag(), currentVersion(act)) && !Intrinsics.areEqual(prefs.getSkipVersion(), cached.getTag()) && !shownThisRun) {
            shownThisRun = true;
            showDialog(act, cached);
        }
        check(act, false, new Function2<Info, String, Unit>() { // from class: com.stormvr.app.UpdateChecker.autoCheck.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Info info, String str) {
                invoke2(info, str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Info info, String str) {
                if (info == null || Intrinsics.areEqual(prefs.getSkipVersion(), info.getTag()) || UpdateChecker.shownThisRun) {
                    return;
                }
                UpdateChecker updateChecker = UpdateChecker.INSTANCE;
                UpdateChecker.shownThisRun = true;
                UpdateChecker.INSTANCE.showDialog(act, info);
            }
        });
    }

    public final void showDialog(final Activity act, final Info info) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(info, "info");
        final Dialog d = new Dialog(act);
        d.requestWindowFeature(1);
        Window window = d.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Function1<Integer, Integer> function1 = new Function1<Integer, Integer>() { // from class: com.stormvr.app.UpdateChecker$showDialog$dp$1
            public final Integer invoke(int v) {
                return Integer.valueOf(Ui.INSTANCE.dp(act, v));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }
        };
        LinearLayout card = new LinearLayout(act);
        card.setOrientation(1);
        card.setBackground(Ui.INSTANCE.round(Ui.INSTANCE.getCARD(), 24, act, Ui.INSTANCE.getACCENT()));
        card.setPadding(function1.invoke(22).intValue(), function1.invoke(20).intValue(), function1.invoke(22).intValue(), function1.invoke(16).intValue());
        TextView $this$showDialog_u24lambda_u2415 = new TextView(act);
        $this$showDialog_u24lambda_u2415.setText("⬆  Nova versão do StormVR");
        $this$showDialog_u24lambda_u2415.setTextSize(19.0f);
        $this$showDialog_u24lambda_u2415.setTextColor(-1);
        $this$showDialog_u24lambda_u2415.setTypeface(Typeface.create("sans-serif-medium", 1));
        card.addView($this$showDialog_u24lambda_u2415);
        TextView $this$showDialog_u24lambda_u2416 = Ui.INSTANCE.label(act, "Instalada: " + currentVersion(act) + "   →   Nova: " + info.getTag(), 13.5f, Ui.INSTANCE.getOK());
        $this$showDialog_u24lambda_u2416.setPadding(0, function1.invoke(6).intValue(), 0, function1.invoke(8).intValue());
        card.addView($this$showDialog_u24lambda_u2416);
        if (!StringsKt.isBlank(info.getNotes())) {
            TextView $this$showDialog_u24lambda_u2417 = Ui.INSTANCE.label(act, StringsKt.trim((CharSequence) info.getNotes()).toString(), 12.5f, Ui.INSTANCE.getMUTED());
            $this$showDialog_u24lambda_u2417.setMaxLines(7);
            $this$showDialog_u24lambda_u2417.setEllipsize(TextUtils.TruncateAt.END);
            card.addView($this$showDialog_u24lambda_u2417);
        }
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.stormvr.app.UpdateChecker$showDialog$go$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    Activity activity = act;
                    String apkUrl = info.getApkUrl();
                    if (apkUrl == null) {
                        apkUrl = info.getPageUrl();
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(apkUrl)));
                } catch (Exception e) {
                }
                d.dismiss();
            }
        };
        Button button = Ui.INSTANCE.button(act, info.getApkUrl() != null ? "Baixar e atualizar agora" : "Abrir a página da versão", true, new Function0<Unit>() { // from class: com.stormvr.app.UpdateChecker.showDialog.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                function0.invoke();
            }
        });
        LinearLayout.LayoutParams $this$showDialog_u24lambda_u2418 = new LinearLayout.LayoutParams(-1, -2);
        $this$showDialog_u24lambda_u2418.topMargin = function1.invoke(14).intValue();
        Unit unit = Unit.INSTANCE;
        card.addView(button, $this$showDialog_u24lambda_u2418);
        card.addView(Ui.button$default(Ui.INSTANCE, act, "Depois", false, new Function0<Unit>() { // from class: com.stormvr.app.UpdateChecker.showDialog.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                d.dismiss();
            }
        }, 4, null));
        card.addView(Ui.button$default(Ui.INSTANCE, act, "Ignorar esta versão", false, new Function0<Unit>() { // from class: com.stormvr.app.UpdateChecker.showDialog.7
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                new Prefs(act).setSkipVersion(info.getTag());
                d.dismiss();
            }
        }, 4, null));
        TextView $this$showDialog_u24lambda_u2419 = Ui.INSTANCE.label(act, "O download abre no navegador; ao terminar, toque no arquivo para instalar por cima (seus ajustes são mantidos).", 11.5f, Ui.INSTANCE.getMUTED());
        $this$showDialog_u24lambda_u2419.setGravity(17);
        $this$showDialog_u24lambda_u2419.setPadding(0, function1.invoke(6).intValue(), 0, 0);
        card.addView($this$showDialog_u24lambda_u2419);
        d.setContentView(card);
        Window window2 = d.getWindow();
        if (window2 != null) {
            window2.setLayout((int) (act.getResources().getDisplayMetrics().widthPixels * 0.9f), -2);
        }
        d.show();
    }
}
