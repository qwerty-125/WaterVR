package com.stormvr.app.vrroom;

import com.stormvr.app.util.KtDefaults;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SongLibrary.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u00040123B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\rJ\u0018\u0010\u001c\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00062\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0010H\u0002J\u0018\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0010H\u0002J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00062\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/stormvr/app/vrroom/SongLibrary;", "", "()V", "BUILTIN_VERSION", "", "ORDER", "", "", "copyTree", "", "ctx", "Landroid/content/Context;", "tree", "Landroid/net/Uri;", "docId", "dir", "Ljava/io/File;", "depth", "displayName", "uri", "extractZips", "r", "find", "name", "freeDir", "base", "importTree", "importZip", "installBuiltIn", "load", "Lcom/stormvr/app/vrroom/SongLibrary$Song;", "notes", "Lcom/stormvr/app/vrroom/SongLibrary$Note;", "song", "diff", "Lcom/stormvr/app/vrroom/SongLibrary$Diff;", "root", "safeName", "s", "scan", "settle", "work", "unzipTo", "ins", "Ljava/io/InputStream;", "target", "walls", "Lcom/stormvr/app/vrroom/SongLibrary$Wall;", "Diff", "Note", "Song", "Wall", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SongLibrary {
    private static final int BUILTIN_VERSION = 1;
    public static final SongLibrary INSTANCE = new SongLibrary();
    private static final List<String> ORDER = CollectionsKt.listOf(new String[]{"easy", "normal", "hard", "expert", "expertplus"});

    /* JADX INFO: compiled from: SongLibrary.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/stormvr/app/vrroom/SongLibrary$Diff;", "", "name", "", "file", "(Ljava/lang/String;Ljava/lang/String;)V", "getFile", "()Ljava/lang/String;", "getName", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Diff {
        private final String file;
        private final String name;

        public Diff(String name, String file) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(file, "file");
            this.name = name;
            this.file = file;
        }

        public final String getFile() {
            return this.file;
        }

        public final String getName() {
            return this.name;
        }
    }

    private SongLibrary() {
    }

    /* JADX INFO: compiled from: SongLibrary.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/stormvr/app/vrroom/SongLibrary$Song;", "", "dir", "Ljava/io/File;", "name", "", "artist", "bpm", "", "audio", "cover", "diffs", "", "Lcom/stormvr/app/vrroom/SongLibrary$Diff;", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;FLjava/io/File;Ljava/io/File;Ljava/util/List;)V", "getArtist", "()Ljava/lang/String;", "getAudio", "()Ljava/io/File;", "getBpm", "()F", "getCover", "getDiffs", "()Ljava/util/List;", "getDir", "getName", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Song {
        private final String artist;
        private final File audio;
        private final float bpm;
        private final File cover;
        private final List<Diff> diffs;
        private final File dir;
        private final String name;

        public Song(File dir, String name, String artist, float bpm, File audio, File cover, List<Diff> diffs) {
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(artist, "artist");
            Intrinsics.checkNotNullParameter(diffs, "diffs");
            this.dir = dir;
            this.name = name;
            this.artist = artist;
            this.bpm = bpm;
            this.audio = audio;
            this.cover = cover;
            this.diffs = diffs;
        }

        public final String getArtist() {
            return this.artist;
        }

        public final File getAudio() {
            return this.audio;
        }

        public final float getBpm() {
            return this.bpm;
        }

        public final File getCover() {
            return this.cover;
        }

        public final List<Diff> getDiffs() {
            return this.diffs;
        }

        public final File getDir() {
            return this.dir;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: SongLibrary.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/stormvr/app/vrroom/SongLibrary$Note;", "", "t", "", "lane", "", "layer", "color", "dir", "(FIIII)V", "getColor", "()I", "getDir", "getLane", "getLayer", "getT", "()F", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Note {
        private final int color;
        private final int dir;
        private final int lane;
        private final int layer;
        private final float t;

        public Note(float t, int lane, int layer, int color, int dir) {
            this.t = t;
            this.lane = lane;
            this.layer = layer;
            this.color = color;
            this.dir = dir;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getDir() {
            return this.dir;
        }

        public final int getLane() {
            return this.lane;
        }

        public final int getLayer() {
            return this.layer;
        }

        public final float getT() {
            return this.t;
        }
    }

    /* JADX INFO: compiled from: SongLibrary.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/stormvr/app/vrroom/SongLibrary$Wall;", "", "t", "", "dur", "lane", "", "width", "type", "(FFIII)V", "getDur", "()F", "getLane", "()I", "getT", "getType", "getWidth", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Wall {
        private final float dur;
        private final int lane;
        private final float t;
        private final int type;
        private final int width;

        public Wall(float t, float dur, int lane, int width, int type) {
            this.t = t;
            this.dur = dur;
            this.lane = lane;
            this.width = width;
            this.type = type;
        }

        public final float getDur() {
            return this.dur;
        }

        public final int getLane() {
            return this.lane;
        }

        public final float getT() {
            return this.t;
        }

        public final int getType() {
            return this.type;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    public final File root(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        File externalFilesDir = ctx.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = ctx.getFilesDir();
        }
        File $this$root_u24lambda_u240 = new File(externalFilesDir, "Playlists");
        $this$root_u24lambda_u240.mkdirs();
        return $this$root_u24lambda_u240;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00eb */
    /* JADX WARN: Bottom block not found for handler: all -> 0x00fb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void installBuiltIn(Context ctx, File r) {
        SharedPreferences sp = ctx.getSharedPreferences("saberlib", 0);
        if (sp.getInt("builtin", 0) >= 1) {
            return;
        }
        try {
            AssetManager am = ctx.getAssets();
            String[] songs = am.list("stormsaber/songs");
            if (songs == null) {
                songs = new String[0];
            }
            for (String n : songs) {
                File dst = new File(r, n);
                if (dst.exists()) {
                    continue;
                }
                dst.mkdirs();
                try {
                    String[] files = am.list("stormsaber/songs/" + n);
                    if (files == null) {
                        files = new String[0];
                    }
                    for (String f : files) {
                        try (InputStream in = am.open("stormsaber/songs/" + n + "/" + f);
                                FileOutputStream out = new FileOutputStream(new File(dst, f))) {
                            KtDefaults.copyTo(in, out, 0, 2, null);
                        }
                    }
                } catch (Throwable e) {
                    // Não deixa música pela metade: apaga e tenta de novo na próxima abertura.
                    FilesKt.deleteRecursively(dst);
                    throw e;
                }
            }
            sp.edit().putInt("builtin", 1).apply();
        } catch (Throwable ignored) {
        }
    }

    public final List<Song> scan(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        File r = root(ctx);
        installBuiltIn(ctx, r);
        extractZips(r);
        ArrayList out = new ArrayList();
        File[] fileArrListFiles = r.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                destination$iv$iv.add(file);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        for (File d : (List<File>) CollectionsKt.sortedWith((Iterable<File>) $this$sortedBy$iv, new Comparator() { // from class: com.stormvr.app.vrroom.SongLibrary$scan$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                File it = (File) t;
                String name = it.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String lowerCase = name.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                File it2 = (File) t2;
                String name2 = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String lowerCase2 = name2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        })) {
            // Uma música com defeito não pode derrubar a lista inteira.
            try {
                Intrinsics.checkNotNull(d);
                Song it = load(d);
                if (it != null) {
                    out.add(it);
                }
            } catch (Throwable ignored) {
            }
        }
        return out;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    private final void extractZips(File r) {
        boolean z;
        File[] fileArrListFiles = r.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String lowerCase = name.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (KtDefaults.endsWith(lowerCase, ".zip", false, 2, (Object) null)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(file);
            }
        }
        for (File z2 : (List<File>) destination$iv$iv) {
            Intrinsics.checkNotNull(z2);
            File target = new File(r, FilesKt.getNameWithoutExtension(z2));
            if (!target.exists()) {
                try {
                    target.mkdirs();
                    InputStream fileInputStream = new FileInputStream(z2);
                    BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
                    try {
                        BufferedInputStream it = bufferedInputStream;
                        INSTANCE.unzipTo(it, target);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedInputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    FilesKt.deleteRecursively(target);
                }
            }
        }
    }

    private final void unzipTo(InputStream ins, File target) {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(ins);
            try {
                ZipInputStream zin = zipInputStream;
                for (ZipEntry e = zin.getNextEntry(); e != null; e = zin.getNextEntry()) {
                    File f = new File(target, e.getName());
                    String canonicalPath = f.getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                    if (KtDefaults.startsWith(canonicalPath, target.getCanonicalPath() + File.separator, false, 2, (Object) null)) {
                        if (e.isDirectory()) {
                            f.mkdirs();
                        } else {
                            File parentFile = f.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(f);
                            try {
                                FileOutputStream it = fileOutputStream;
                                KtDefaults.copyTo(zin, it, 0, 2, null);
                                CloseableKt.closeFinally(fileOutputStream, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(zipInputStream, null);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(zipInputStream, th3);
                    throw th4;
                }
            }
        } catch (java.io.IOException verificada) {
            throw KtDefaults.sneaky(verificada);
        }
    }

    private final String safeName(String s) {
        String strTrim = StringsKt.trim(StringsKt.trim((CharSequence) new Regex("[\\\\/:*?\"<>|]").replace(s, "_")).toString(), '.');
        if (strTrim.length() == 0) {
            strTrim = "musica";
        }
        return StringsKt.take(strTrim, 80);
    }

    private final String displayName(Context ctx, Uri uri) {
        try {
            Cursor cursorQuery = ctx.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    String string = c.moveToFirst() ? c.getString(0) : null;
                    CloseableKt.closeFinally(cursor, null);
                    return string;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            }
            return null;
        } catch (Throwable th3) {
            return null;
        }
    }

    private final File freeDir(File r, String base) {
        File t = new File(r, safeName(base));
        int n = 2;
        while (t.exists()) {
            t = new File(r, safeName(base) + "_" + n);
            n++;
        }
        return t;
    }

    private final List<String> settle(File r, File work) {
        try {
            File dest;
            List<File> dirs = SequencesKt.toList(SequencesKt.distinct(SequencesKt.mapNotNull(SequencesKt.filter(FilesKt.walkTopDown(work), new Function1<File, Boolean>() { // from class: com.stormvr.app.vrroom.SongLibrary$settle$dirs$1
                /* JADX WARN: Code duplicated, block: B:7:0x0019  */
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(File it) {
                    return Boolean.valueOf(it.isFile() && StringsKt.equals(it.getName(), "info.dat", true));
                }
            }), new Function1<File, File>() { // from class: com.stormvr.app.vrroom.SongLibrary$settle$dirs$2
                @Override // kotlin.jvm.functions.Function1
                public final File invoke(File it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getParentFile();
                }
            })));
            ArrayList out = new ArrayList();
            for (File d : dirs) {
                if (Intrinsics.areEqual(d, work)) {
                    dest = work;
                } else {
                    String name = d.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    dest = freeDir(r, name);
                }
                if (Intrinsics.areEqual(d, work) || d.renameTo(dest)) {
                    if (load(dest) != null) {
                        out.add(dest.getName());
                    } else {
                        FilesKt.deleteRecursively(dest);
                    }
                }
            }
            if (dirs.size() != 1 || !Intrinsics.areEqual(dirs.get(0), work)) {
                FilesKt.deleteRecursively(work);
            }
            return out;
        } catch (org.json.JSONException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    public final List<String> importZip(Context ctx, Uri uri) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(uri, "uri");
        File r = root(ctx);
        String strDisplayName = displayName(ctx, uri);
        if (strDisplayName == null) {
            strDisplayName = "musica";
        }
        String base = StringsKt.removeSuffix(StringsKt.removeSuffix(strDisplayName, (CharSequence) ".zip"), (CharSequence) ".ZIP");
        File work = freeDir(r, base);
        work.mkdirs();
        try {
            InputStream inputStreamOpenInputStream = ctx.getContentResolver().openInputStream(uri);
            Unit unit = null;
            if (inputStreamOpenInputStream != null) {
                BufferedInputStream bufferedInputStream = inputStreamOpenInputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStreamOpenInputStream : new BufferedInputStream(inputStreamOpenInputStream, 8192);
                try {
                    BufferedInputStream it = bufferedInputStream;
                    INSTANCE.unzipTo(it, work);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedInputStream, th);
                        throw th2;
                    }
                }
            }
            return unit == null ? CollectionsKt.emptyList() : settle(r, work);
        } catch (Throwable th3) {
            FilesKt.deleteRecursively(work);
            return CollectionsKt.emptyList();
        }
    }

    public final List<String> importTree(Context ctx, Uri tree) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tree, "tree");
        File r = root(ctx);
        String rootId;
        try {
            rootId = DocumentsContract.getTreeDocumentId(tree);
        } catch (Throwable th) {
            return CollectionsKt.emptyList();
        }
        String nm = displayName(ctx, DocumentsContract.buildDocumentUriUsingTree(tree, rootId));
        if (nm == null) {
            nm = "musica";
        }
        File work = freeDir(r, nm);
        work.mkdirs();
        try {
            Intrinsics.checkNotNull(rootId);
            copyTree(ctx, tree, rootId, work, 0);
            return settle(r, work);
        } catch (Throwable th) {
            FilesKt.deleteRecursively(work);
            return CollectionsKt.emptyList();
        }
    }

    private final void copyTree(Context ctx, Uri tree, String docId, File dir, int depth) throws java.io.IOException {
        if (depth > 4) {
            return;
        }
        Uri kids = DocumentsContract.buildChildDocumentsUriUsingTree(tree, docId);
        try (Cursor c = ctx.getContentResolver().query(kids, new String[]{"document_id", "_display_name", "mime_type"}, null, null, null)) {
            if (c == null) {
                return;
            }
            while (c.moveToNext()) {
                String id = c.getString(0);
                String display = c.getString(1);
                String name = safeName(display == null ? "arquivo" : display);
                if ("vnd.android.document/directory".equals(c.getString(2))) {
                    File sub = new File(dir, name);
                    sub.mkdirs();
                    copyTree(ctx, tree, id, sub, depth + 1);
                    continue;
                }
                try (InputStream in = ctx.getContentResolver().openInputStream(DocumentsContract.buildDocumentUriUsingTree(tree, id))) {
                    if (in != null) {
                        try (FileOutputStream out = new FileOutputStream(new File(dir, name))) {
                            KtDefaults.copyTo(in, out, 0, 2, null);
                        }
                    }
                }
            }
        }
    }

    private final File find(File dir, String name) {
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file : fileArrListFiles) {
            if (StringsKt.equals(file.getName(), name, true)) {
                return file;
            }
        }
        return null;
    }

    public final Song load(File dir) throws JSONException {
        String name;
        String name2;
        String coverName;
        float bpm;
        String audioName;
        String coverName2;
        JSONArray ds;
        Intrinsics.checkNotNullParameter(dir, "dir");
        File info = find(dir, "info.dat");
        if (info == null) {
            return null;
        }
        JSONObject o = new JSONObject(KtDefaults.readText(info, null, 1, null));
        ArrayList diffs = new ArrayList();
        String str = "Standard";
        if (o.has("_songName")) {
            String strOptString = o.optString("_songName", dir.getName());
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String name3 = strOptString;
            float bpm2 = (float) o.optDouble("_beatsPerMinute", 120.0d);
            String audioName2 = o.optString("_songFilename");
            Intrinsics.checkNotNullExpressionValue(audioName2, "optString(...)");
            String strOptString2 = o.optString("_songAuthorName", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String artist = strOptString2;
            String coverName3 = o.optString("_coverImageFilename", "");
            Intrinsics.checkNotNullExpressionValue(coverName3, "optString(...)");
            JSONArray sets = o.optJSONArray("_difficultyBeatmapSets");
            if (sets == null) {
                sets = new JSONArray();
            }
            int i = 0;
            int length = sets.length();
            while (i < length) {
                JSONObject s = sets.getJSONObject(i);
                String name4 = name3;
                String ch = s.optString("_beatmapCharacteristicName", "Standard");
                if (Intrinsics.areEqual(ch, "Standard") && (ds = s.optJSONArray("_difficultyBeatmaps")) != null) {
                    int length2 = ds.length();
                    int k = 0;
                    while (k < length2) {
                        int i2 = length2;
                        JSONObject d = ds.getJSONObject(k);
                        String audioName3 = audioName2;
                        String strOptString3 = d.optString("_difficulty");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        String artist2 = artist;
                        String strOptString4 = d.optString("_beatmapFilename");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        diffs.add(new Diff(strOptString3, strOptString4));
                        k++;
                        length2 = i2;
                        ds = ds;
                        audioName2 = audioName3;
                        artist = artist2;
                    }
                }
                i++;
                name3 = name4;
                coverName3 = coverName3;
                bpm2 = bpm2;
                audioName2 = audioName2;
                artist = artist;
            }
            name2 = name3;
            bpm = bpm2;
            coverName2 = coverName3;
            audioName = audioName2;
            coverName = artist;
        } else {
            JSONObject jSONObjectOptJSONObject = o.optJSONObject("song");
            if (jSONObjectOptJSONObject != null) {
                String name5 = dir.getName();
                name = jSONObjectOptJSONObject.optString("title", name5);
            } else {
                name = null;
            }
            if (name == null) {
                name = dir.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            }
            JSONObject au = o.optJSONObject("audio");
            float bpm3 = au != null ? (float) au.optDouble("bpm", 120.0d) : 120.0f;
            String audioName4 = au != null ? au.optString("songFilename") : null;
            if (audioName4 == null) {
                audioName4 = "";
            }
            JSONObject jSONObjectOptJSONObject2 = o.optJSONObject("song");
            String artist3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("author", "") : null;
            if (artist3 == null) {
                artist3 = "";
            }
            String coverName4 = o.optString("coverImageFilename", "");
            Intrinsics.checkNotNullExpressionValue(coverName4, "optString(...)");
            JSONArray ds2 = o.optJSONArray("difficultyBeatmaps");
            if (ds2 == null) {
                ds2 = new JSONArray();
            }
            int k2 = 0;
            int length3 = ds2.length();
            while (k2 < length3) {
                String name6 = name;
                JSONObject d2 = ds2.getJSONObject(k2);
                String coverName5 = coverName4;
                if (Intrinsics.areEqual(d2.optString("characteristic", str), str)) {
                    String strOptString5 = d2.optString("difficulty");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    String strOptString6 = d2.optString("beatmapDataFilename");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    diffs.add(new Diff(strOptString5, strOptString6));
                }
                k2++;
                name = name6;
                coverName4 = coverName5;
                str = str;
                artist3 = artist3;
            }
            name2 = name;
            coverName = artist3;
            bpm = bpm3;
            audioName = audioName4;
            coverName2 = coverName4;
        }
        if (diffs.isEmpty()) {
            return null;
        }
        ArrayList $this$sortBy$iv = diffs;
        if ($this$sortBy$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortBy$iv, new Comparator() { // from class: com.stormvr.app.vrroom.SongLibrary$load$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    SongLibrary.Diff it = (SongLibrary.Diff) t;
                    List list = SongLibrary.ORDER;
                    String lowerCase = it.getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    int i3 = list.indexOf(lowerCase);
                    if (i3 < 0) {
                        i3 = 99;
                    }
                    Integer numValueOf = Integer.valueOf(i3);
                    SongLibrary.Diff it2 = (SongLibrary.Diff) t2;
                    List list2 = SongLibrary.ORDER;
                    String lowerCase2 = it2.getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    int i4 = list2.indexOf(lowerCase2);
                    return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i4 >= 0 ? i4 : 99));
                }
            });
        }
        return new Song(dir, name2, coverName, bpm, find(dir, audioName), coverName2.length() == 0 ? null : find(dir, coverName2), diffs);
    }

    public final List<Note> notes(Song song, Diff diff) throws JSONException {
        Intrinsics.checkNotNullParameter(song, "song");
        Intrinsics.checkNotNullParameter(diff, "diff");
        File f = find(song.getDir(), diff.getFile());
        if (f == null) {
            return CollectionsKt.emptyList();
        }
        JSONObject o = new JSONObject(KtDefaults.readText(f, null, 1, null));
        ArrayList out = new ArrayList();
        float k = 60.0f / song.getBpm();
        int i = 8;
        int i2 = -1;
        if (o.has("_notes")) {
            JSONArray a = o.getJSONArray("_notes");
            int length = a.length();
            int i3 = 0;
            while (i3 < length) {
                JSONObject n = a.getJSONObject(i3);
                notes$add(out, k, n.optDouble("_time"), n.optInt("_lineIndex"), n.optInt("_lineLayer"), n.optInt("_type", i2), n.optInt("_cutDirection", i));
                i3++;
                i2 = i2;
                length = length;
                a = a;
                i = 8;
            }
        } else {
            String str = "d";
            String str2 = "c";
            String str3 = "y";
            String str4 = "x";
            String str5 = "b";
            if (o.has("colorNotesData")) {
                JSONArray a2 = o.getJSONArray("colorNotes");
                JSONArray dt = o.getJSONArray("colorNotesData");
                int i4 = 0;
                int length2 = a2.length();
                while (i4 < length2) {
                    File f2 = f;
                    JSONObject n2 = a2.getJSONObject(i4);
                    JSONObject m = dt.optJSONObject(n2.optInt("i"));
                    if (m != null) {
                        notes$add(out, k, n2.optDouble(str5), m.optInt(str4), m.optInt(str3), m.optInt(str2, -1), m.optInt(str, 8));
                    }
                    i4++;
                    str5 = str5;
                    str4 = str4;
                    str3 = str3;
                    str2 = str2;
                    str = str;
                    f = f2;
                    length2 = length2;
                    dt = dt;
                    a2 = a2;
                }
            } else if (o.has("colorNotes")) {
                JSONArray a3 = o.getJSONArray("colorNotes");
                int i5 = 0;
                for (int length3 = a3.length(); i5 < length3; length3 = length3) {
                    JSONObject n3 = a3.getJSONObject(i5);
                    double dOptDouble = n3.optDouble("b");
                    int i6 = n3.optInt("x");
                    notes$add(out, k, dOptDouble, i6, n3.optInt("y"), n3.optInt("c", -1), n3.optInt("d", 8));
                    i5++;
                    a3 = a3;
                }
            }
        }
        ArrayList $this$sortBy$iv = out;
        if ($this$sortBy$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortBy$iv, new Comparator() { // from class: com.stormvr.app.vrroom.SongLibrary$notes$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    SongLibrary.Note it = (SongLibrary.Note) t;
                    SongLibrary.Note it2 = (SongLibrary.Note) t2;
                    return ComparisonsKt.compareValues(Float.valueOf(it.getT()), Float.valueOf(it2.getT()));
                }
            });
        }
        return out;
    }

    private static final void notes$add(ArrayList<Note> arrayList, float k, double beat, int x, int y, int c, int d) {
        if (c == 0 || c == 1) {
            arrayList.add(new Note((float) (((double) k) * beat), RangesKt.coerceIn(x, 0, 3), RangesKt.coerceIn(y, 0, 2), c, d >= 0 && d < 8 ? d : 8));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final List<Wall> walls(Song song, Diff diff) {
        ArrayList out;
        Intrinsics.checkNotNullParameter(song, "song");
        Intrinsics.checkNotNullParameter(diff, "diff");
        File f = find(song.getDir(), diff.getFile());
        if (f == null) {
            return CollectionsKt.emptyList();
        }
        JSONObject o;
        try {
            o = new JSONObject(KtDefaults.readText(f, null, 1, null));
        } catch (Throwable ignored) {
            return CollectionsKt.emptyList();
        }
        float k = 60.0f / song.getBpm();
        out = new ArrayList();
        // Um obstáculo inválido encerra a leitura e mantém os anteriores.
        try {
            if (o.has("_obstacles")) {
                JSONArray a = o.getJSONArray("_obstacles");
                int length = a.length();
                for (int i = 0; i < length; i++) {
                    JSONObject n = a.getJSONObject(i);
                    int type = n.optInt("_type", 0);
                    if (type == 0 || type == 1) {
                        int w = RangesKt.coerceIn(n.optInt("_width", 1), 1, 4);
                        int lane = RangesKt.coerceIn(n.optInt("_lineIndex", 0), 0, 3);
                        out.add(new Wall((float) (((double) k) * n.optDouble("_time")), RangesKt.coerceIn((float) (((double) k) * n.optDouble("_duration", 1.0d)), 0.05f, 8.0f), lane, w, type));
                    }
                }
            } else if (o.has("obstacles")) {
                JSONArray a = o.getJSONArray("obstacles");
                int length = a.length();
                for (int i = 0; i < length; i++) {
                    JSONObject n = a.getJSONObject(i);
                    int y = n.optInt("y", 0);
                    int h = n.optInt("h", 5);
                    if (y >= 2 || h >= 3) {
                        int type = y >= 2 ? 1 : 0;
                        int lane = RangesKt.coerceIn(n.optInt("x", 0), 0, 3);
                        out.add(new Wall((float) (((double) k) * n.optDouble("b")), RangesKt.coerceIn((float) (n.optDouble("d", 1.0d) * ((double) k)), 0.05f, 8.0f), lane, RangesKt.coerceIn(n.optInt("w", 1), 1, 4), type));
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        List $this$sortBy$iv = out;
        if ($this$sortBy$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortBy$iv, new Comparator() { // from class: com.stormvr.app.vrroom.SongLibrary$walls$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    SongLibrary.Wall it = (SongLibrary.Wall) t;
                    SongLibrary.Wall it2 = (SongLibrary.Wall) t2;
                    return ComparisonsKt.compareValues(Float.valueOf(it.getT()), Float.valueOf(it2.getT()));
                }
            });
        }
        return out;
    }
}
