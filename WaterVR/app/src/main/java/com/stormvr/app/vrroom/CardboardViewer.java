package com.stormvr.app.vrroom;

import com.stormvr.app.util.KtDefaults;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.Base64;
import com.stormvr.app.applauncher.ExternalAppSession;
import java.io.ByteArrayOutputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: CardboardViewer.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003,-.B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JH\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\fH\u0002J\u0010\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u00020\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010%\u001a\u00020\u0016J\u0010\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010'\u001a\u00020\u0014J\b\u0010(\u001a\u0004\u0018\u00010\nJ\u0006\u0010)\u001a\u00020\nJ\u000e\u0010*\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010+\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/stormvr/app/vrroom/CardboardViewer;", "", "()V", "V1", "", "hp", "Landroid/graphics/Paint;", "compute", "Lcom/stormvr/app/vrroom/CardboardViewer$Lens;", "p", "Lcom/stormvr/app/vrroom/CardboardViewer$Params;", "screenW", "", "screenH", "drawHud", "", "c", "Landroid/graphics/Canvas;", "drawSplash", "encode", "", "vendor", "", "model", "stl", "ild", "fov", "", "va", "", "tray", "k", "factor", "r2", "fromStorage", "s", "fromUrl", "url", "parse", "b", "presetV1", "presetV2", "toStorage", "yEyeOffset", "Lens", "Params", "Rd", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CardboardViewer {
    public static final CardboardViewer INSTANCE = new CardboardViewer();
    private static final int[] V1 = {10, 12, 71, 111, 111, 103, 108, 101, 44, 32, 73, 110, 99, 46, 18, 12, 67, 97, 114, 100, 98, 111, 97, 114, 100, 32, 118, 49, 29, 49, 8, 44, 61, 37, 143, 194, 117, 61, 42, 16, 0, 0, 32, 66, 0, 0, 32, 66, 0, 0, 32, 66, 0, 0, 32, 66, 53, 41, 92, 15, 61, 58, 8, 193, 202, 225, 62, 119, 190, 31, 62, 88, 0, 96, 1};
    private static final Paint hp = new Paint(1);

    /* JADX INFO: compiled from: CardboardViewer.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0002\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/stormvr/app/vrroom/CardboardViewer$Params;", "", "raw", "", "vendor", "", "model", "screenToLens", "", "interLens", "fovDeg", "", "vAlign", "", "trayToLens", "k", "([BLjava/lang/String;Ljava/lang/String;FF[FIF[F)V", "getFovDeg", "()[F", "getInterLens", "()F", "getK", "getModel", "()Ljava/lang/String;", "getRaw", "()[B", "getScreenToLens", "getTrayToLens", "getVAlign", "()I", "getVendor", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Params {
        private final float[] fovDeg;
        private final float interLens;
        private final float[] k;
        private final String model;
        private final byte[] raw;
        private final float screenToLens;
        private final float trayToLens;
        private final int vAlign;
        private final String vendor;

        public Params(byte[] raw, String vendor, String model, float screenToLens, float interLens, float[] fovDeg, int vAlign, float trayToLens, float[] k) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(fovDeg, "fovDeg");
            Intrinsics.checkNotNullParameter(k, "k");
            this.raw = raw;
            this.vendor = vendor;
            this.model = model;
            this.screenToLens = screenToLens;
            this.interLens = interLens;
            this.fovDeg = fovDeg;
            this.vAlign = vAlign;
            this.trayToLens = trayToLens;
            this.k = k;
        }

        public final byte[] getRaw() {
            return this.raw;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getVendor() {
            return this.vendor;
        }

        public final float getScreenToLens() {
            return this.screenToLens;
        }

        public final float getInterLens() {
            return this.interLens;
        }

        public final float[] getFovDeg() {
            return this.fovDeg;
        }

        public final int getVAlign() {
            return this.vAlign;
        }

        public final float getTrayToLens() {
            return this.trayToLens;
        }

        public final float[] getK() {
            return this.k;
        }
    }

    private CardboardViewer() {
    }

    /* JADX INFO: compiled from: CardboardViewer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/stormvr/app/vrroom/CardboardViewer$Lens;", "", "fovTan", "", "scr", "tex", "k", "([F[F[F[F)V", "getFovTan", "()[F", "getK", "getScr", "getTex", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Lens {
        private final float[] fovTan;
        private final float[] k;
        private final float[] scr;
        private final float[] tex;

        public Lens(float[] fovTan, float[] scr, float[] tex, float[] k) {
            Intrinsics.checkNotNullParameter(fovTan, "fovTan");
            Intrinsics.checkNotNullParameter(scr, "scr");
            Intrinsics.checkNotNullParameter(tex, "tex");
            Intrinsics.checkNotNullParameter(k, "k");
            this.fovTan = fovTan;
            this.scr = scr;
            this.tex = tex;
            this.k = k;
        }

        public final float[] getFovTan() {
            return this.fovTan;
        }

        public final float[] getScr() {
            return this.scr;
        }

        public final float[] getTex() {
            return this.tex;
        }

        public final float[] getK() {
            return this.k;
        }
    }

    public final Params presetV1() {
        int length = V1.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) V1[i];
        }
        return parse(bArr);
    }

    public final Params presetV2() {
        byte[] raw = encode("Google, Inc.", "Cardboard v2", 0.039f, 0.064f, new float[]{60.0f, 60.0f, 60.0f, 60.0f}, 0, 0.035f, new float[]{0.34f, 0.55f});
        Params params = parse(raw);
        return params == null ? new Params(raw, "Google, Inc.", "Cardboard v2", 0.039f, 0.064f, new float[]{60.0f, 60.0f, 60.0f, 60.0f}, 0, 0.035f, new float[]{0.34f, 0.55f}) : params;
    }

    private final byte[] encode(String vendor, String model, float stl, float ild, float[] fov, int va, float tray, float[] k) {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        encode$str(o, 1, vendor);
        encode$str(o, 2, model);
        encode$flt(o, 3, stl);
        encode$flt(o, 4, ild);
        for (float x : fov) {
            encode$flt(o, 5, x);
        }
        encode$flt(o, 6, tray);
        for (float x2 : k) {
            encode$flt(o, 7, x2);
        }
        o.write(88);
        o.write(va);
        byte[] byteArray = o.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private static final void encode$str(ByteArrayOutputStream o, int f, String s) {
        try {
            byte[] b = s.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(b, "getBytes(...)");
            o.write((f << 3) | 2);
            o.write(b.length);
            o.write(b);
        } catch (java.io.IOException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    private static final void encode$flt(ByteArrayOutputStream o, int f, float v) {
        o.write((f << 3) | 5);
        int i = Float.floatToIntBits(v);
        o.write(i & 255);
        o.write((i >> 8) & 255);
        o.write((i >> 16) & 255);
        o.write((i >> 24) & 255);
    }

    /* JADX INFO: compiled from: CardboardViewer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/stormvr/app/vrroom/CardboardViewer$Rd;", "", "b", "", "([B)V", "getB", "()[B", "p", "", "getP", "()I", "setP", "(I)V", "f32", "", "more", "", "varint", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Rd {
        private final byte[] b;
        private int p;

        public Rd(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            this.b = b;
        }

        public final byte[] getB() {
            return this.b;
        }

        public final int getP() {
            return this.p;
        }

        public final void setP(int i) {
            this.p = i;
        }

        public final boolean more() {
            return this.p < this.b.length;
        }

        public final long varint() {
            long r = 0;
            int s = 0;
            while (this.p < this.b.length) {
                byte[] bArr = this.b;
                int i = this.p;
                this.p = i + 1;
                int x = bArr[i] & 255;
                r |= ((long) (x & 127)) << s;
                if ((x & 128) == 0) {
                    break;
                }
                s += 7;
            }
            return r;
        }

        public final float f32() {
            int v = (this.b[this.p] & 255) | ((this.b[this.p + 1] & 255) << 8) | ((this.b[this.p + 2] & 255) << 16) | ((this.b[this.p + 3] & 255) << 24);
            this.p += 4;
            return Float.intBitsToFloat(v);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Params parse(byte[] b) {
        String model = "";
        Intrinsics.checkNotNullParameter(b, "b");
        try {
            Rd r = new Rd(b);
            ArrayList fov = new ArrayList();
            ArrayList ks = new ArrayList();
            String vendor = "";
            float stl = 0.0f;
            float ild = 0.0f;
            float tray = 0.0f;
            int va = 0;
            while (r.more()) {
                int key = (int) r.varint();
                int field = key >>> 3;
                int wt = key & 7;
                switch (wt) {
                    case 0:
                        int v = (int) r.varint();
                        if (field == 11) {
                            va = v;
                        }
                        break;
                    case 1:
                        r.setP(r.getP() + 8);
                        break;
                    case 2:
                        int len = (int) r.varint();
                        int end = r.getP() + len;
                        if (end > b.length) {
                            return null;
                        }
                        switch (field) {
                            case 1:
                                vendor = new String(b, r.getP(), len, Charsets.UTF_8);
                                break;
                            case 2:
                                model = new String(b, r.getP(), len, Charsets.UTF_8);
                                break;
                            case 5:
                                while (r.getP() + 4 <= end) {
                                    fov.add(Float.valueOf(r.f32()));
                                }
                                break;
                            case 7:
                                while (r.getP() + 4 <= end) {
                                    ks.add(Float.valueOf(r.f32()));
                                }
                                break;
                        }
                        r.setP(end);
                        break;
                    case 3:
                    case 4:
                    default:
                        return null;
                    case 5:
                        float f = r.f32();
                        switch (field) {
                            case 3:
                                stl = f;
                                continue;
                            case 4:
                                ild = f;
                                continue;
                            case 5:
                                fov.add(Float.valueOf(f));
                                continue;
                            case 6:
                                tray = f;
                                continue;
                            case 7:
                                ks.add(Float.valueOf(f));
                                break;
                        }
                        break;
                }
            }
            if (stl > 0.0f && ild > 0.0f && fov.size() >= 4) {
                Object obj = fov.get(0);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                float fFloatValue = ((Number) obj).floatValue();
                Object obj2 = fov.get(1);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                float fFloatValue2 = ((Number) obj2).floatValue();
                Object obj3 = fov.get(2);
                Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                float fFloatValue3 = ((Number) obj3).floatValue();
                Object obj4 = fov.get(3);
                Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                return new Params(b, vendor, model, stl, ild, new float[]{fFloatValue, fFloatValue2, fFloatValue3, ((Number) obj4).floatValue()}, va, tray, CollectionsKt.toFloatArray(ks));
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public final Params fromUrl(String url) {
        String v;
        Intrinsics.checkNotNullParameter(url, "url");
        String u = StringsKt.trim((CharSequence) url).toString();
        int i = KtDefaults.indexOf((CharSequence) u, "p=", 0, false, 6, (Object) null);
        if (i < 0) {
            if (KtDefaults.contains((CharSequence) u, (CharSequence) "google.com/cardboard", false, 2, (Object) null)) {
                return presetV1();
            }
            return null;
        }
        String v2 = u.substring(i + 2);
        Intrinsics.checkNotNullExpressionValue(v2, "substring(...)");
        int amp = KtDefaults.indexOf((CharSequence) v2, Typography.amp, 0, false, 6, (Object) null);
        if (amp >= 0) {
            String strSubstring = v2.substring(0, amp);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            v2 = strSubstring;
        }
        try {
            v = URLDecoder.decode(v2, "UTF-8");
            Intrinsics.checkNotNull(v);
        } catch (Exception e) {
            v = v2;
        }
        while (v.length() % 4 != 0) {
            v = v + "=";
        }
        try {
            byte[] bArrDecode = Base64.decode(v, 10);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return parse(bArrDecode);
        } catch (Exception e2) {
            return null;
        }
    }

    public final String toStorage(Params p) {
        Intrinsics.checkNotNullParameter(p, "p");
        String strEncodeToString = Base64.encodeToString(p.getRaw(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final Params fromStorage(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        try {
            byte[] bArrDecode = Base64.decode(s, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return parse(bArrDecode);
        } catch (Exception e) {
            return null;
        }
    }

    private final float factor(float[] k, float r2) {
        float rf = 1.0f;
        float d = 1.0f;
        for (float ki : k) {
            rf *= r2;
            d += ki * rf;
        }
        return d;
    }

    final float yEyeOffset(Params p, float screenH) {
        switch (p.getVAlign()) {
            case 1:
                return screenH / 2.0f;
            case 2:
                return (screenH - p.getTrayToLens()) - 0.003f;
            default:
                return p.getTrayToLens() - 0.003f;
        }
    }

    public final Lens compute(Params p, float screenW, float screenH) {
        float[] fr;
        float f;
        float interLens;
        CardboardViewer cardboardViewer = this;
        Params p2 = p;
        Intrinsics.checkNotNullParameter(p2, "p");
        float stl = p.getScreenToLens();
        float[] dev = new float[4];
        for (int i = 0; i < 4; i++) {
            dev[i] = (float) Math.toRadians(p.getFovDeg()[i]);
        }
        float outerD = (screenW - p.getInterLens()) / 2.0f;
        float innerD = p.getInterLens() / 2.0f;
        float bottomD = cardboardViewer.yEyeOffset(p2, screenH);
        float topD = screenH - bottomD;
        float outerA = (float) Math.atan((outerD / stl) * cardboardViewer.factor(p.getK(), (outerD / stl) * (outerD / stl)));
        float innerA = (float) Math.atan((innerD / stl) * cardboardViewer.factor(p.getK(), (innerD / stl) * (innerD / stl)));
        float bottomA = (float) Math.atan((bottomD / stl) * cardboardViewer.factor(p.getK(), (bottomD / stl) * (bottomD / stl)));
        float topA = (float) Math.atan((topD / stl) * cardboardViewer.factor(p.getK(), (topD / stl) * (topD / stl)));
        float fMin = Math.min(outerA, dev[0]);
        float fMin2 = Math.min(innerA, dev[1]);
        float fMin3 = Math.min(bottomA, dev[2]);
        float bottomA2 = dev[3];
        float[] fl = {fMin, fMin2, fMin3, Math.min(topA, bottomA2)};
        float[] fr2 = {fl[1], fl[0], fl[2], fl[3]};
        float[] fovTan = new float[8];
        float[] scr = new float[8];
        float[] tex = new float[8];
        int e = 0;
        while (true) {
            float[] fl2 = fl;
            if (e >= 2) {
                break;
            }
            float[] f2 = e == 0 ? fl2 : fr2;
            float[] dev2 = dev;
            int j = 0;
            while (true) {
                fr = fr2;
                if (j >= 4) {
                    break;
                }
                fovTan[(e * 4) + j] = (float) Math.tan(f2[j]);
                j++;
                fr2 = fr;
                innerD = innerD;
                bottomD = bottomD;
            }
            float innerD2 = innerD;
            float bottomD2 = bottomD;
            int j2 = e * 4;
            scr[j2] = screenW / stl;
            scr[(e * 4) + 1] = screenH / stl;
            int i2 = (e * 4) + 2;
            if (e == 0) {
                interLens = screenW - p.getInterLens();
                f = 2.0f;
            } else {
                f = 2.0f;
                interLens = screenW + p.getInterLens();
            }
            scr[i2] = (interLens / f) / stl;
            scr[(e * 4) + 3] = cardboardViewer.yEyeOffset(p2, screenH) / stl;
            tex[e * 4] = ((float) Math.tan(f2[0])) + ((float) Math.tan(f2[1]));
            tex[(e * 4) + 1] = ((float) Math.tan(f2[2])) + ((float) Math.tan(f2[3]));
            tex[(e * 4) + 2] = (float) Math.tan(f2[0]);
            tex[(e * 4) + 3] = (float) Math.tan(f2[2]);
            e++;
            cardboardViewer = this;
            p2 = p;
            fl = fl2;
            fr2 = fr;
            dev = dev2;
            innerD = innerD2;
            bottomD = bottomD2;
        }
        float[] k = new float[3];
        int i3 = 0;
        while (i3 < 3) {
            k[i3] = i3 < p.getK().length ? p.getK()[i3] : 0.0f;
            i3++;
        }
        return new Lens(fovTan, scr, tex, k);
    }

    public final void drawHud(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        c.drawColor(0, PorterDuff.Mode.CLEAR);
        hp.setStyle(Paint.Style.FILL);
        hp.setColor(Color.argb(150, 200, 200, 200));
        c.drawRect(798.0f, 0.0f, 802.0f, 720.0f, hp);
        hp.setStyle(Paint.Style.STROKE);
        hp.setStrokeWidth(5.0f);
        hp.setColor(Color.argb(215, 235, 235, 235));
        c.drawCircle(800.0f, 662.0f, 17.0f, hp);
        hp.setStrokeWidth(9.0f);
        hp.setStrokeCap(Paint.Cap.ROUND);
        for (int k = 0; k < 8; k++) {
            double a = Math.toRadians(((double) k) * 45.0d);
            float ca = (float) Math.cos(a);
            float sa = (float) Math.sin(a);
            c.drawLine((ca * 25.0f) + 800.0f, 662.0f + (25.0f * sa), (ca * 33.0f) + 800.0f, 662.0f + (33.0f * sa), hp);
        }
        hp.setStrokeWidth(7.0f);
        hp.setStrokeCap(Paint.Cap.ROUND);
        hp.setStrokeJoin(Paint.Join.ROUND);
        c.drawLine(40.0f, 56.0f, 104.0f, 56.0f, hp);
        c.drawLine(40.0f, 56.0f, 64.0f, 34.0f, hp);
        c.drawLine(40.0f, 56.0f, 64.0f, 78.0f, hp);
    }

    public final void drawSplash(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        c.drawColor(-16777216);
        hp.setStyle(Paint.Style.FILL);
        hp.setColor(Color.argb(150, 200, 200, 200));
        c.drawRect(798.0f, 0.0f, 802.0f, 720.0f, hp);
        float[] fArr = {400.0f, 1200.0f};
        for (int i = 0; i < 2; i++) {
            float cx = fArr[i];
            hp.setStyle(Paint.Style.STROKE);
            hp.setStrokeWidth(6.0f);
            hp.setColor(Color.argb(230, 235, 235, 235));
            c.drawRoundRect(new RectF(cx - 70.0f, 250.0f, 70.0f + cx, 340.0f), 12.0f, 12.0f, hp);
            c.drawCircle(56.0f + cx, 295.0f, 4.0f, hp);
            c.drawArc(new RectF(cx - 100.0f, 215.0f, 100.0f + cx, 375.0f), 200.0f, 140.0f, false, hp);
            hp.setStyle(Paint.Style.FILL);
            hp.setColor(Color.argb(ExternalAppSession.DPI, ExternalAppSession.DPI, ExternalAppSession.DPI, ExternalAppSession.DPI));
            hp.setTextAlign(Paint.Align.CENTER);
            hp.setTypeface(Typeface.DEFAULT_BOLD);
            hp.setTextSize(34.0f);
            c.drawText("Coloque o celular", cx, 440.0f, hp);
            c.drawText("no visor Cardboard", cx, 484.0f, hp);
            hp.setTypeface(Typeface.DEFAULT);
            hp.setTextSize(24.0f);
            hp.setColor(Color.argb(180, 200, 200, 200));
            c.drawText("WaterVR", cx, 540.0f, hp);
        }
    }
}
