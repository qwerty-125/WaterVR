package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Ui.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003ijkB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00132\b\b\u0002\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$J\u000e\u0010&\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010(\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u0004J&\u0010*\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/J*\u00100\u001a\u0002012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u00042\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u0004J\u000e\u00105\u001a\u00020%2\u0006\u0010)\u001a\u000206J\u000e\u00107\u001a\u00020%2\u0006\u0010)\u001a\u00020+J/\u00108\u001a\u0002092\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00042\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010<J\u0016\u0010=\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u0013J(\u0010>\u001a\u00020?2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u00132\b\b\u0002\u0010B\u001a\u00020\"J*\u0010C\u001a\u0002062\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00132\b\b\u0002\u0010D\u001a\u00020/2\b\b\u0002\u0010E\u001a\u00020\u0004J\u001c\u0010F\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020+0$J\u000e\u0010H\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001fJJ\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u00132\b\u0010M\u001a\u0004\u0018\u00010\u00132\f\u0010N\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u0010Q\u001a\u00020\u00042\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020%0SJ\u0016\u0010T\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020+J(\u0010U\u001a\u0002012\u0006\u0010E\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010V\u001a\u00020\u0004J'\u0010W\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010X\u001a\n\u0012\u0006\b\u0001\u0012\u00020+0Y\"\u00020+¢\u0006\u0002\u0010ZJ\u0006\u0010[\u001a\u000201J*\u0010\\\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\u00132\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u0013J\u001e\u0010^\u001a\u00020_2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010`\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0004JH\u0010a\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u0010b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020+0c0O2\b\b\u0002\u0010d\u001a\u00020\u00042\n\b\u0002\u0010e\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010f\u001a\u00020\u0004J>\u0010g\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u00132\b\b\u0002\u0010h\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$J\"\u0010L\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00132\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0006R\u0011\u0010\u0016\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0006R\u0011\u0010\u0018\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0006R\u0011\u0010\u001a\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0006¨\u0006l"}, d2 = {"Lcom/stormvr/app/Ui;", "", "()V", "ACCENT", "", "getACCENT", "()I", "ACCENT_DK", "getACCENT_DK", "BG", "getBG", "BG2", "getBG2", "CARD", "getCARD", "CARD2", "getCARD2", "EMOJI_ICON", "", "", "MUTED", "getMUTED", "OK", "getOK", "PROJECT", "getPROJECT", "STROKE", "getSTROKE", "button", "Landroid/widget/Button;", "c", "Landroid/content/Context;", "t", "primary", "", "onClick", "Lkotlin/Function0;", "", "card", "Landroid/widget/LinearLayout;", "dp", "v", "glyph", "Landroid/view/View;", "emoji", "sizeDp", "textSp", "", "gradient", "Landroid/graphics/drawable/GradientDrawable;", "radiusDp", "from", "to", "gravityCenter", "Landroid/widget/TextView;", "hide", "icon", "Landroid/widget/ImageView;", "res", "tint", "(Landroid/content/Context;IILjava/lang/Integer;)Landroid/widget/ImageView;", "iconFor", "input", "Landroid/widget/EditText;", "hint", "value", "number", "label", "size", "color", "lazy", "build", "page", "pickCard", "a", "Landroid/app/Activity;", "title", "note", "opts", "", "Lcom/stormvr/app/Ui$Opt;", "selected", "onPick", "Lkotlin/Function1;", "polish", "round", "stroke", "row", "tiles", "", "(Landroid/content/Context;[Landroid/view/View;)Landroid/widget/LinearLayout;", "screenBg", "section", "sub", "soft", "Landroid/graphics/drawable/Drawable;", "fill", "tabs", "items", "Lkotlin/Pair;", "startIndex", "header", "bleedDp", "tile", "highlight", "ChoiceBox", "LazyPage", "Opt", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Ui {
    public static final Ui INSTANCE = new Ui();
    private static final int BG = Color.rgb(11, 20, 34);
    private static final int BG2 = Color.rgb(18, 35, 52);
    private static final int CARD = Color.rgb(21, 35, 56);
    private static final int CARD2 = Color.rgb(29, 46, 72);
    private static final int ACCENT = Color.rgb(0, 119, 247);
    private static final int OK = Color.rgb(99, 174, 255);
    private static final int ACCENT_DK = Color.rgb(23, 44, 66);
    private static final int PROJECT = Color.rgb(23, 44, 66);
    private static final int MUTED = Color.argb(154, 255, 255, 255);
    private static final int STROKE = Color.argb(20, 255, 255, 255);
    private static final Map<String, String> EMOJI_ICON = MapsKt.mapOf(TuplesKt.to("🥽", "ic_vr_headset"), TuplesKt.to("📺", "ic_monitor"), TuplesKt.to("🖥", "ic_monitor"), TuplesKt.to("🕹", "ic_smartphone"), TuplesKt.to("📱", "ic_smartphone"), TuplesKt.to("🎮", "ic_gamepad"), TuplesKt.to("🏠", "ic_home"), TuplesKt.to("⚙", "ic_settings"), TuplesKt.to("🔧", "ic_wrench"), TuplesKt.to("🎧", "ic_headphones"), TuplesKt.to("📷", "ic_camera"), TuplesKt.to("⬆", "ic_download"), TuplesKt.to("⌨", "ic_keyboard"), TuplesKt.to("🌐", "ic_globe"), TuplesKt.to("💜", "ic_heart"), TuplesKt.to("🧪", "ic_code"), TuplesKt.to("⚔️", "ic_zap"), TuplesKt.to("⚔", "ic_zap"), TuplesKt.to("⚡", "ic_zap"), TuplesKt.to("🔓", "ic_shield"), TuplesKt.to("🔌", "ic_zap"), TuplesKt.to("📶", "ic_wifi"), TuplesKt.to("🔗", "ic_link"), TuplesKt.to("🖱", "ic_mouse"), TuplesKt.to("☕", "ic_coffee"), TuplesKt.to("💠", "ic_pix"), TuplesKt.to("🐙", "ic_github"), TuplesKt.to("📸", "ic_instagram"), TuplesKt.to("▶", "ic_youtube"), TuplesKt.to("🎵", "ic_tiktok"), TuplesKt.to("🔍", "ic_search"), TuplesKt.to("ℹ", "ic_info"), TuplesKt.to("👆", "ic_mouse"), TuplesKt.to("🛰", "ic_server"), TuplesKt.to("📡", "ic_wifi"), TuplesKt.to("🧩", "ic_app_window"), TuplesKt.to("📦", "ic_app_window"));

    private Ui() {
    }

    public final int getBG() {
        return BG;
    }

    public final int getBG2() {
        return BG2;
    }

    public final int getCARD() {
        return CARD;
    }

    public final int getCARD2() {
        return CARD2;
    }

    public final int getACCENT() {
        return ACCENT;
    }

    public final int getOK() {
        return OK;
    }

    public final int getACCENT_DK() {
        return ACCENT_DK;
    }

    public final int getPROJECT() {
        return PROJECT;
    }

    public final int getMUTED() {
        return MUTED;
    }

    public final int getSTROKE() {
        return STROKE;
    }

    public final Drawable soft(Context c, int fill, int radiusDp) {
        Intrinsics.checkNotNullParameter(c, "c");
        float r = dp(c, radiusDp);
        GradientDrawable outer = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(70, 255, 255, 255), Color.argb(22, 255, 255, 255)});
        outer.setCornerRadius(r);
        GradientDrawable inner = new GradientDrawable();
        inner.setColor(fill);
        inner.setCornerRadius(RangesKt.coerceAtLeast(r - INSTANCE.dp(c, 1), 0.0f));
        LayerDrawable $this$soft_u24lambda_u242 = new LayerDrawable(new GradientDrawable[]{outer, inner});
        int px = RangesKt.coerceAtLeast(INSTANCE.dp(c, 1), 1);
        $this$soft_u24lambda_u242.setLayerInset(1, px, px, px, px);
        return $this$soft_u24lambda_u242;
    }

    public final int dp(Context c, int v) {
        Intrinsics.checkNotNullParameter(c, "c");
        return (int) (v * c.getResources().getDisplayMetrics().density);
    }

    public final int iconFor(Context c, String emoji) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        String n = EMOJI_ICON.get(StringsKt.trim((CharSequence) KtDefaults.replace(emoji, "️", "", false, 4, (Object) null)).toString());
        if (n == null) {
            return 0;
        }
        return c.getResources().getIdentifier(n, "drawable", c.getPackageName());
    }

    public static /* synthetic */ ImageView icon$default(Ui ui, Context context, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        return ui.icon(context, i, i2, num);
    }

    public final ImageView icon(Context c, int res, int sizeDp, Integer tint) {
        Intrinsics.checkNotNullParameter(c, "c");
        ImageView $this$icon_u24lambda_u243 = new ImageView(c);
        $this$icon_u24lambda_u243.setImageResource(res);
        $this$icon_u24lambda_u243.setScaleType(ImageView.ScaleType.FIT_CENTER);
        $this$icon_u24lambda_u243.setLayoutParams(new LinearLayout.LayoutParams(INSTANCE.dp(c, sizeDp), INSTANCE.dp(c, sizeDp)));
        if (tint != null) {
            $this$icon_u24lambda_u243.setImageTintList(ColorStateList.valueOf(tint.intValue()));
        }
        return $this$icon_u24lambda_u243;
    }

    public final View glyph(Context c, String emoji, int sizeDp, float textSp) {
        View viewIcon$default;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        int iIconFor = iconFor(c, emoji);
        if (iIconFor != 0) {
            viewIcon$default = icon$default(this, c, iIconFor, sizeDp, null, 8, null);
        } else {
            TextView textView = new TextView(c);
            textView.setText(emoji);
            textView.setTextSize(textSp);
            textView.setGravity(17);
            viewIcon$default = textView;
        }
        return viewIcon$default;
    }

    /* JADX INFO: compiled from: Ui.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/stormvr/app/Ui$Opt;", "", "label", "", "sub", "enabled", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getEnabled", "()Z", "getLabel", "()Ljava/lang/String;", "getSub", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Opt {
        private final boolean enabled;
        private final String label;
        private final String sub;

        public Opt(String label, String sub, boolean enabled) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.sub = sub;
            this.enabled = enabled;
        }

        public /* synthetic */ Opt(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? true : z);
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getSub() {
            return this.sub;
        }
    }

    /* JADX INFO: compiled from: Ui.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/stormvr/app/Ui$ChoiceBox;", "Landroid/widget/LinearLayout;", "c", "Landroid/content/Context;", "title", "", "value", "onClick", "Lkotlin/Function0;", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "valueTv", "Landroid/widget/TextView;", "setValue", "t", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ChoiceBox extends LinearLayout {
        private final Context c;
        private final TextView valueTv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChoiceBox(Context c, String title, String value, final Function0<Unit> onClick) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.c = c;
            this.valueTv = new TextView(this.c);
            setOrientation(0);
            setGravity(16);
            setClickable(true);
            setBackground(Ui.INSTANCE.soft(this.c, Ui.INSTANCE.getCARD2(), 22));
            setPadding(Ui.INSTANCE.dp(this.c, 16), Ui.INSTANCE.dp(this.c, 10), Ui.INSTANCE.dp(this.c, 14), Ui.INSTANCE.dp(this.c, 10));
            LinearLayout col = new LinearLayout(this.c);
            col.setOrientation(1);
            TextView $this$_init__u24lambda_u241 = new TextView(this.c);
            $this$_init__u24lambda_u241.setText(title);
            $this$_init__u24lambda_u241.setTextSize(12.0f);
            $this$_init__u24lambda_u241.setTextColor(Ui.INSTANCE.getMUTED());
            col.addView($this$_init__u24lambda_u241);
            TextView $this$_init__u24lambda_u242 = this.valueTv;
            $this$_init__u24lambda_u242.setText(value);
            $this$_init__u24lambda_u242.setTextSize(16.0f);
            $this$_init__u24lambda_u242.setTextColor(-1);
            $this$_init__u24lambda_u242.setTypeface(Typeface.create("sans-serif-medium", 0));
            col.addView(this.valueTv);
            addView(col, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView $this$_init__u24lambda_u243 = new TextView(this.c);
            $this$_init__u24lambda_u243.setText("▾");
            $this$_init__u24lambda_u243.setTextSize(20.0f);
            $this$_init__u24lambda_u243.setTextColor(Ui.INSTANCE.getACCENT());
            addView($this$_init__u24lambda_u243);
            LinearLayout.LayoutParams $this$_init__u24lambda_u244 = new LinearLayout.LayoutParams(-1, -2);
            $this$_init__u24lambda_u244.topMargin = Ui.INSTANCE.dp(this.c, 8);
            setLayoutParams($this$_init__u24lambda_u244);
            setMinimumHeight(Ui.INSTANCE.dp(this.c, 56));
            setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.Ui$ChoiceBox$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ui.ChoiceBox._init_$lambda$5(onClick, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$5(Function0 onClick, View it) {
            Intrinsics.checkNotNullParameter(onClick, "$onClick");
            onClick.invoke();
        }

        public final void setValue(String t) {
            Intrinsics.checkNotNullParameter(t, "t");
            this.valueTv.setText(t);
        }
    }

    public final void pickCard(Activity a, String title, String note, List<Opt> opts, int selected, final Function1<? super Integer, Unit> onPick) {
        int i;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(opts, "opts");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        final Dialog d = new Dialog(a);
        int i2 = 1;
        d.requestWindowFeature(1);
        LinearLayout box = new LinearLayout(a);
        box.setOrientation(1);
        box.setBackground(INSTANCE.soft(a, CARD, 26));
        box.setPadding(INSTANCE.dp(a, 18), INSTANCE.dp(a, 18), INSTANCE.dp(a, 18), INSTANCE.dp(a, 14));
        TextView $this$pickCard_u24lambda_u246 = new TextView(a);
        $this$pickCard_u24lambda_u246.setText(title);
        $this$pickCard_u24lambda_u246.setTextSize(19.0f);
        $this$pickCard_u24lambda_u246.setTextColor(-1);
        $this$pickCard_u24lambda_u246.setTypeface(Typeface.create("sans-serif-medium", 1));
        box.addView($this$pickCard_u24lambda_u246);
        int i3 = 0;
        if (note != null) {
            TextView $this$pickCard_u24lambda_u247 = new TextView(a);
            $this$pickCard_u24lambda_u247.setText(note);
            $this$pickCard_u24lambda_u247.setTextSize(13.0f);
            $this$pickCard_u24lambda_u247.setTextColor(MUTED);
            $this$pickCard_u24lambda_u247.setPadding(0, INSTANCE.dp(a, 6), 0, INSTANCE.dp(a, 8));
            $this$pickCard_u24lambda_u247.setLineSpacing(0.0f, 1.1f);
            box.addView($this$pickCard_u24lambda_u247);
        }
        LinearLayout list = new LinearLayout(a);
        list.setOrientation(1);
        Iterator<Opt> it = opts.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            final int i5 = i4;
            int i6 = i4 + i2;
            Opt o = it.next();
            int i7 = i5 == selected ? i2 : i3;
            LinearLayout $this$pickCard_u24lambda_u2410 = new LinearLayout(a);
            $this$pickCard_u24lambda_u2410.setOrientation(i3);
            $this$pickCard_u24lambda_u2410.setGravity(16);
            $this$pickCard_u24lambda_u2410.setClickable(o.getEnabled());
            $this$pickCard_u24lambda_u2410.setBackground(i7 != 0 ? gradient$default(INSTANCE, a, 20, 0, 0, 12, null) : INSTANCE.soft(a, CARD2, 20));
            Iterator<Opt> it2 = it;
            $this$pickCard_u24lambda_u2410.setPadding(INSTANCE.dp(a, 14), INSTANCE.dp(a, 12), INSTANCE.dp(a, 14), INSTANCE.dp(a, 12));
            $this$pickCard_u24lambda_u2410.setAlpha(o.getEnabled() ? 1.0f : 0.4f);
            if (o.getEnabled()) {
                $this$pickCard_u24lambda_u2410.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.Ui$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Ui.pickCard$lambda$10$lambda$9(d, onPick, i5, view);
                    }
                });
            }
            LinearLayout txt = new LinearLayout(a);
            txt.setOrientation(1);
            TextView $this$pickCard_u24lambda_u2412 = new TextView(a);
            $this$pickCard_u24lambda_u2412.setText(o.getLabel());
            $this$pickCard_u24lambda_u2412.setTextSize(16.0f);
            $this$pickCard_u24lambda_u2412.setTextColor(-1);
            $this$pickCard_u24lambda_u2412.setTypeface(Typeface.create("sans-serif-medium", 0));
            txt.addView($this$pickCard_u24lambda_u2412);
            if (o.getSub() != null) {
                TextView $this$pickCard_u24lambda_u2413 = new TextView(a);
                $this$pickCard_u24lambda_u2413.setText(o.getSub());
                $this$pickCard_u24lambda_u2413.setTextSize(12.0f);
                $this$pickCard_u24lambda_u2413.setTextColor(i7 != 0 ? Color.argb(220, 255, 255, 255) : MUTED);
                txt.addView($this$pickCard_u24lambda_u2413);
            }
            $this$pickCard_u24lambda_u2410.addView(txt, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (i7 != 0) {
                TextView $this$pickCard_u24lambda_u2414 = new TextView(a);
                $this$pickCard_u24lambda_u2414.setText("✓");
                $this$pickCard_u24lambda_u2414.setTextSize(20.0f);
                i = -1;
                $this$pickCard_u24lambda_u2414.setTextColor(-1);
                $this$pickCard_u24lambda_u2410.addView($this$pickCard_u24lambda_u2414);
            } else {
                i = -1;
            }
            LinearLayout.LayoutParams $this$pickCard_u24lambda_u2415 = new LinearLayout.LayoutParams(i, -2);
            $this$pickCard_u24lambda_u2415.topMargin = INSTANCE.dp(a, 8);
            Unit unit = Unit.INSTANCE;
            list.addView($this$pickCard_u24lambda_u2410, $this$pickCard_u24lambda_u2415);
            it = it2;
            i4 = i6;
            i2 = 1;
            i3 = 0;
        }
        ScrollView $this$pickCard_u24lambda_u2416 = new ScrollView(a);
        $this$pickCard_u24lambda_u2416.addView(list);
        $this$pickCard_u24lambda_u2416.setVerticalScrollBarEnabled(false);
        box.addView($this$pickCard_u24lambda_u2416, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        box.addView(button$default(this, a, "Fechar", false, new Function0<Unit>() { // from class: com.stormvr.app.Ui.pickCard.8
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
        d.setContentView(box);
        Window $this$pickCard_u24lambda_u2417 = d.getWindow();
        if ($this$pickCard_u24lambda_u2417 != null) {
            $this$pickCard_u24lambda_u2417.setBackgroundDrawable(new ColorDrawable(0));
            DisplayMetrics dm = a.getResources().getDisplayMetrics();
            $this$pickCard_u24lambda_u2417.setLayout((int) (Math.min(dm.widthPixels, dm.heightPixels) * 0.92f), RangesKt.coerceAtLeast((int) (dm.heightPixels * 0.86f), INSTANCE.dp(a, 200)));
        }
        d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickCard$lambda$10$lambda$9(Dialog d, Function1 onPick, int $i, View it) {
        Intrinsics.checkNotNullParameter(d, "$d");
        Intrinsics.checkNotNullParameter(onPick, "$onPick");
        d.dismiss();
        onPick.invoke(Integer.valueOf($i));
    }

    /* JADX INFO: compiled from: Ui.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0014J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/stormvr/app/Ui$LazyPage;", "Landroid/widget/FrameLayout;", "c", "Landroid/content/Context;", "build", "Lkotlin/Function0;", "Landroid/view/View;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "built", "", "ensure", "", "onAttachedToWindow", "onVisibilityChanged", "changedView", "visibility", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LazyPage extends FrameLayout {
        private final Function0<View> build;
        private boolean built;
        private final Context c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LazyPage(Context c, Function0<? extends View> build) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(build, "build");
            this.c = c;
            this.build = (Function0) build;
        }

        private final void ensure() {
            if (this.built || getVisibility() != 0) {
                return;
            }
            this.built = true;
            View v = this.build.invoke();
            addView(v, new FrameLayout.LayoutParams(-1, -2));
            Ui.INSTANCE.polish(this.c, v);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            ensure();
        }

        @Override // android.view.View
        protected void onVisibilityChanged(View changedView, int visibility) {
            Intrinsics.checkNotNullParameter(changedView, "changedView");
            super.onVisibilityChanged(changedView, visibility);
            ensure();
        }
    }

    public final View lazy(Context c, Function0<? extends View> build) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(build, "build");
        return new LazyPage(c, build);
    }

    public final void polish(Context c, View v) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(v, "v");
        if (v instanceof ViewGroup) {
            int childCount = ((ViewGroup) v).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) v).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                polish(c, childAt);
            }
        }
        if (v instanceof CompoundButton) {
            ((CompoundButton) v).setMinimumHeight(dp(c, 48));
            v.setPadding(((CompoundButton) v).getPaddingLeft(), Math.max(((CompoundButton) v).getPaddingTop(), dp(c, 8)), ((CompoundButton) v).getPaddingRight(), Math.max(((CompoundButton) v).getPaddingBottom(), dp(c, 8)));
            if (v instanceof CheckBox) {
                ((CheckBox) v).setButtonTintList(ColorStateList.valueOf(ACCENT));
                return;
            }
            return;
        }
        if (v instanceof Button) {
            ((Button) v).setMinHeight(dp(c, 52));
            ((Button) v).setMinimumHeight(dp(c, 52));
            ((Button) v).setAllCaps(false);
            ((Button) v).setSingleLine(false);
            ((Button) v).setMaxLines(Integer.MAX_VALUE);
            ((Button) v).setEllipsize(null);
            ((Button) v).setGravity(17);
            v.setPadding(Math.max(((Button) v).getPaddingLeft(), dp(c, 16)), Math.max(((Button) v).getPaddingTop(), dp(c, 12)), Math.max(((Button) v).getPaddingRight(), dp(c, 16)), Math.max(((Button) v).getPaddingBottom(), dp(c, 12)));
            ViewGroup.LayoutParams lp = ((Button) v).getLayoutParams();
            if (lp != null) {
                if (lp.height > 0) {
                    lp.height = -2;
                }
                ViewParent par = ((Button) v).getParent();
                if ((lp instanceof ViewGroup.MarginLayoutParams) && (par instanceof LinearLayout) && ((LinearLayout) par).getOrientation() == 1 && ((LinearLayout) par).indexOfChild(v) > 0 && ((ViewGroup.MarginLayoutParams) lp).topMargin < dp(c, 8)) {
                    ((ViewGroup.MarginLayoutParams) lp).topMargin = dp(c, 8);
                }
                ((Button) v).setLayoutParams(lp);
            }
            Drawable bg = ((Button) v).getBackground();
            if ((bg instanceof GradientDrawable) || (bg instanceof LayerDrawable)) {
                return;
            }
            ((Button) v).setBackground(soft(c, CARD, 28));
            ((Button) v).setTextColor(-1);
            ((Button) v).setStateListAnimator(null);
            return;
        }
        if (v instanceof EditText) {
            ((EditText) v).setMinHeight(dp(c, 48));
        }
    }

    public static /* synthetic */ GradientDrawable round$default(Ui ui, int i, int i2, Context context, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        return ui.round(i, i2, context, i3);
    }

    public final GradientDrawable round(int color, int radiusDp, Context c, int stroke) {
        Intrinsics.checkNotNullParameter(c, "c");
        GradientDrawable $this$round_u24lambda_u2418 = new GradientDrawable();
        $this$round_u24lambda_u2418.setColor(color);
        $this$round_u24lambda_u2418.setCornerRadius(INSTANCE.dp(c, radiusDp));
        if (stroke != 0) {
            $this$round_u24lambda_u2418.setStroke(INSTANCE.dp(c, 1), stroke);
        }
        return $this$round_u24lambda_u2418;
    }

    public final GradientDrawable screenBg() {
        return new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{BG2, BG, BG, BG});
    }

    public static /* synthetic */ GradientDrawable gradient$default(Ui ui, Context context, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = ACCENT_DK;
        }
        if ((i4 & 8) != 0) {
            i3 = ACCENT;
        }
        return ui.gradient(context, i, i2, i3);
    }

    public final GradientDrawable gradient(Context c, int radiusDp, int from, int to) {
        Intrinsics.checkNotNullParameter(c, "c");
        GradientDrawable $this$gradient_u24lambda_u2419 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{from, to});
        $this$gradient_u24lambda_u2419.setCornerRadius(INSTANCE.dp(c, radiusDp));
        return $this$gradient_u24lambda_u2419;
    }

    public static /* synthetic */ LinearLayout title$default(Ui ui, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return ui.title(context, str, str2);
    }

    public final LinearLayout title(Context c, String t, String sub) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(t, "t");
        LinearLayout $this$title_u24lambda_u2422 = new LinearLayout(c);
        $this$title_u24lambda_u2422.setOrientation(1);
        $this$title_u24lambda_u2422.setPadding(0, INSTANCE.dp(c, 8), 0, INSTANCE.dp(c, 14));
        TextView $this$title_u24lambda_u2422_u24lambda_u2420 = new TextView(c);
        $this$title_u24lambda_u2422_u24lambda_u2420.setText(t);
        $this$title_u24lambda_u2422_u24lambda_u2420.setTextSize(28.0f);
        $this$title_u24lambda_u2422_u24lambda_u2420.setTextColor(-1);
        $this$title_u24lambda_u2422_u24lambda_u2420.setTypeface(Typeface.create("sans-serif-medium", 0));
        $this$title_u24lambda_u2422.addView($this$title_u24lambda_u2422_u24lambda_u2420);
        if (sub != null) {
            TextView $this$title_u24lambda_u2422_u24lambda_u2421 = new TextView(c);
            $this$title_u24lambda_u2422_u24lambda_u2421.setText(sub);
            $this$title_u24lambda_u2422_u24lambda_u2421.setTextSize(14.0f);
            $this$title_u24lambda_u2422_u24lambda_u2421.setTextColor(MUTED);
            $this$title_u24lambda_u2422_u24lambda_u2421.setPadding(0, INSTANCE.dp(c, 4), 0, 0);
            $this$title_u24lambda_u2422_u24lambda_u2421.setLineSpacing(0.0f, 1.1f);
            $this$title_u24lambda_u2422.addView($this$title_u24lambda_u2422_u24lambda_u2421);
        }
        return $this$title_u24lambda_u2422;
    }

    public final LinearLayout card(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        LinearLayout $this$card_u24lambda_u2424 = new LinearLayout(c);
        $this$card_u24lambda_u2424.setOrientation(1);
        $this$card_u24lambda_u2424.setBackground(INSTANCE.soft(c, CARD, 18));
        $this$card_u24lambda_u2424.setPadding(INSTANCE.dp(c, 18), INSTANCE.dp(c, 16), INSTANCE.dp(c, 18), INSTANCE.dp(c, 16));
        LinearLayout.LayoutParams $this$card_u24lambda_u2424_u24lambda_u2423 = new LinearLayout.LayoutParams(-1, -2);
        $this$card_u24lambda_u2424_u24lambda_u2423.bottomMargin = INSTANCE.dp(c, 14);
        $this$card_u24lambda_u2424.setLayoutParams($this$card_u24lambda_u2424_u24lambda_u2423);
        return $this$card_u24lambda_u2424;
    }

    public static /* synthetic */ LinearLayout section$default(Ui ui, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return ui.section(context, str, str2, str3);
    }

    public final LinearLayout section(Context c, String emoji, String title, String sub) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(title, "title");
        LinearLayout card = card(c);
        LinearLayout $this$section_u24lambda_u2425 = new LinearLayout(c);
        $this$section_u24lambda_u2425.setOrientation(0);
        $this$section_u24lambda_u2425.setGravity(16);
        int ic = iconFor(c, emoji);
        FrameLayout $this$section_u24lambda_u2428 = new FrameLayout(c);
        GradientDrawable $this$section_u24lambda_u2428_u24lambda_u2426 = new GradientDrawable();
        $this$section_u24lambda_u2428_u24lambda_u2426.setShape(1);
        $this$section_u24lambda_u2428_u24lambda_u2426.setColor(PROJECT);
        $this$section_u24lambda_u2428.setBackground($this$section_u24lambda_u2428_u24lambda_u2426);
        if (ic != 0) {
            $this$section_u24lambda_u2428.addView(icon$default(INSTANCE, c, ic, 24, null, 8, null), new FrameLayout.LayoutParams(INSTANCE.dp(c, 24), INSTANCE.dp(c, 24), 17));
        } else {
            TextView $this$section_u24lambda_u2428_u24lambda_u2427 = new TextView(c);
            $this$section_u24lambda_u2428_u24lambda_u2427.setText(emoji);
            $this$section_u24lambda_u2428_u24lambda_u2427.setTextSize(20.0f);
            $this$section_u24lambda_u2428_u24lambda_u2427.setGravity(17);
            $this$section_u24lambda_u2428.addView($this$section_u24lambda_u2428_u24lambda_u2427, new FrameLayout.LayoutParams(-1, -1));
        }
        $this$section_u24lambda_u2425.addView($this$section_u24lambda_u2428, new LinearLayout.LayoutParams(dp(c, 44), dp(c, 44)));
        LinearLayout col = new LinearLayout(c);
        col.setOrientation(1);
        col.setPadding(INSTANCE.dp(c, 12), 0, 0, 0);
        TextView $this$section_u24lambda_u2430 = new TextView(c);
        $this$section_u24lambda_u2430.setText(title);
        $this$section_u24lambda_u2430.setTextSize(17.0f);
        $this$section_u24lambda_u2430.setTextColor(-1);
        $this$section_u24lambda_u2430.setTypeface(Typeface.create("sans-serif-medium", 0));
        col.addView($this$section_u24lambda_u2430);
        if (sub != null) {
            TextView $this$section_u24lambda_u2431 = new TextView(c);
            $this$section_u24lambda_u2431.setText(sub);
            $this$section_u24lambda_u2431.setTextSize(12.5f);
            $this$section_u24lambda_u2431.setTextColor(MUTED);
            col.addView($this$section_u24lambda_u2431);
        }
        $this$section_u24lambda_u2425.addView(col, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout.LayoutParams $this$section_u24lambda_u2432 = new LinearLayout.LayoutParams(-1, -2);
        $this$section_u24lambda_u2432.bottomMargin = INSTANCE.dp(c, 12);
        Unit unit = Unit.INSTANCE;
        card.addView($this$section_u24lambda_u2425, $this$section_u24lambda_u2432);
        return card;
    }

    public static /* synthetic */ TextView label$default(Ui ui, Context context, String str, float f, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f = 13.0f;
        }
        if ((i2 & 8) != 0) {
            i = MUTED;
        }
        return ui.label(context, str, f, i);
    }

    public final TextView label(Context c, String t, float size, int color) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(t, "t");
        TextView $this$label_u24lambda_u2433 = new TextView(c);
        $this$label_u24lambda_u2433.setText(t);
        $this$label_u24lambda_u2433.setTextSize(size);
        $this$label_u24lambda_u2433.setTextColor(color);
        $this$label_u24lambda_u2433.setPadding(0, INSTANCE.dp(c, 8), 0, INSTANCE.dp(c, 2));
        $this$label_u24lambda_u2433.setLineSpacing(0.0f, 1.08f);
        return $this$label_u24lambda_u2433;
    }

    public static /* synthetic */ Button button$default(Ui ui, Context context, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return ui.button(context, str, z, function0);
    }

    public final Button button(Context c, String t, boolean primary, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Button $this$button_u24lambda_u2436 = new Button(c);
        $this$button_u24lambda_u2436.setText(t);
        $this$button_u24lambda_u2436.setAllCaps(false);
        $this$button_u24lambda_u2436.setTextSize(15.0f);
        $this$button_u24lambda_u2436.setTextColor(-1);
        $this$button_u24lambda_u2436.setStateListAnimator(null);
        $this$button_u24lambda_u2436.setTypeface(Typeface.create("sans-serif-medium", 0));
        Ui ui = INSTANCE;
        $this$button_u24lambda_u2436.setBackground(primary ? gradient$default(ui, c, 30, 0, 0, 12, null) : ui.soft(c, CARD, 30));
        $this$button_u24lambda_u2436.setMinHeight(INSTANCE.dp(c, 52));
        $this$button_u24lambda_u2436.setMinimumHeight(INSTANCE.dp(c, 52));
        $this$button_u24lambda_u2436.setGravity(17);
        $this$button_u24lambda_u2436.setSingleLine(false);
        $this$button_u24lambda_u2436.setMaxLines(Integer.MAX_VALUE);
        $this$button_u24lambda_u2436.setPadding(INSTANCE.dp(c, 18), INSTANCE.dp(c, 12), INSTANCE.dp(c, 18), INSTANCE.dp(c, 12));
        LinearLayout.LayoutParams $this$button_u24lambda_u2436_u24lambda_u2434 = new LinearLayout.LayoutParams(-1, -2);
        $this$button_u24lambda_u2436_u24lambda_u2434.topMargin = INSTANCE.dp(c, 10);
        $this$button_u24lambda_u2436.setLayoutParams($this$button_u24lambda_u2436_u24lambda_u2434);
        $this$button_u24lambda_u2436.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.Ui$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ui.button$lambda$36$lambda$35(onClick, view);
            }
        });
        return $this$button_u24lambda_u2436;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void button$lambda$36$lambda$35(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public static /* synthetic */ LinearLayout tile$default(Ui ui, Context context, String str, String str2, String str3, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return ui.tile(context, str, str2, str3, z, function0);
    }

    public final LinearLayout tile(Context c, String emoji, String title, String sub, boolean highlight, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        LinearLayout $this$tile_u24lambda_u2441 = new LinearLayout(c);
        $this$tile_u24lambda_u2441.setOrientation(1);
        $this$tile_u24lambda_u2441.setGravity(1);
        $this$tile_u24lambda_u2441.setBackground(INSTANCE.soft(c, highlight ? PROJECT : CARD, 18));
        $this$tile_u24lambda_u2441.setPadding(INSTANCE.dp(c, 10), INSTANCE.dp(c, 18), INSTANCE.dp(c, 10), INSTANCE.dp(c, 16));
        $this$tile_u24lambda_u2441.setClickable(true);
        View $this$tile_u24lambda_u2441_u24lambda_u2437 = INSTANCE.glyph(c, emoji, 36, 30.0f);
        ViewGroup.LayoutParams layoutParams = $this$tile_u24lambda_u2441_u24lambda_u2437.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = 1;
        }
        $this$tile_u24lambda_u2441.addView($this$tile_u24lambda_u2441_u24lambda_u2437);
        TextView $this$tile_u24lambda_u2441_u24lambda_u2438 = new TextView(c);
        $this$tile_u24lambda_u2441_u24lambda_u2438.setText(title);
        $this$tile_u24lambda_u2441_u24lambda_u2438.setTextSize(15.5f);
        $this$tile_u24lambda_u2441_u24lambda_u2438.setTextColor(-1);
        $this$tile_u24lambda_u2441_u24lambda_u2438.setGravity(17);
        $this$tile_u24lambda_u2441_u24lambda_u2438.setPadding(0, INSTANCE.dp(c, 6), 0, 0);
        $this$tile_u24lambda_u2441_u24lambda_u2438.setTypeface(Typeface.create("sans-serif-medium", 0));
        $this$tile_u24lambda_u2441.addView($this$tile_u24lambda_u2441_u24lambda_u2438);
        TextView $this$tile_u24lambda_u2441_u24lambda_u2439 = new TextView(c);
        $this$tile_u24lambda_u2441_u24lambda_u2439.setText(sub);
        $this$tile_u24lambda_u2441_u24lambda_u2439.setTextSize(11.5f);
        $this$tile_u24lambda_u2441_u24lambda_u2439.setTextColor(highlight ? Color.argb(220, 255, 255, 255) : MUTED);
        $this$tile_u24lambda_u2441_u24lambda_u2439.setGravity(17);
        $this$tile_u24lambda_u2441_u24lambda_u2439.setPadding(0, INSTANCE.dp(c, 2), 0, 0);
        $this$tile_u24lambda_u2441.addView($this$tile_u24lambda_u2441_u24lambda_u2439);
        $this$tile_u24lambda_u2441.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.Ui$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ui.tile$lambda$41$lambda$40(onClick, view);
            }
        });
        return $this$tile_u24lambda_u2441;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tile$lambda$41$lambda$40(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public final LinearLayout row(Context c, View... tiles) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(tiles, "tiles");
        LinearLayout $this$row_u24lambda_u2444 = new LinearLayout(c);
        $this$row_u24lambda_u2444.setOrientation(0);
        $this$row_u24lambda_u2444.setBaselineAligned(false);
        int length = tiles.length;
        for (int i = 0; i < length; i++) {
            int i2 = i;
            View t = tiles[i];
            LinearLayout.LayoutParams $this$row_u24lambda_u2444_u24lambda_u2442 = new LinearLayout.LayoutParams(0, -1, 1.0f);
            if (i2 > 0) {
                $this$row_u24lambda_u2444_u24lambda_u2442.leftMargin = INSTANCE.dp(c, 10);
            }
            Unit unit = Unit.INSTANCE;
            $this$row_u24lambda_u2444.addView(t, $this$row_u24lambda_u2444_u24lambda_u2442);
        }
        LinearLayout.LayoutParams $this$row_u24lambda_u2444_u24lambda_u2443 = new LinearLayout.LayoutParams(-1, -2);
        $this$row_u24lambda_u2444_u24lambda_u2443.bottomMargin = INSTANCE.dp(c, 12);
        $this$row_u24lambda_u2444.setLayoutParams($this$row_u24lambda_u2444_u24lambda_u2443);
        return $this$row_u24lambda_u2444;
    }

    public static /* synthetic */ EditText input$default(Ui ui, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return ui.input(context, str, str2, z);
    }

    public final EditText input(Context c, String hint, String value, boolean number) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(value, "value");
        EditText $this$input_u24lambda_u2446 = new EditText(c);
        $this$input_u24lambda_u2446.setText(value);
        $this$input_u24lambda_u2446.setHint(hint);
        $this$input_u24lambda_u2446.setTextColor(-1);
        $this$input_u24lambda_u2446.setHintTextColor(-7829368);
        $this$input_u24lambda_u2446.setTextSize(16.0f);
        $this$input_u24lambda_u2446.setInputType(number ? 2 : 17);
        $this$input_u24lambda_u2446.setBackground(INSTANCE.soft(c, CARD2, 22));
        $this$input_u24lambda_u2446.setPadding(INSTANCE.dp(c, 16), INSTANCE.dp(c, 12), INSTANCE.dp(c, 16), INSTANCE.dp(c, 12));
        LinearLayout.LayoutParams $this$input_u24lambda_u2446_u24lambda_u2445 = new LinearLayout.LayoutParams(-1, -2);
        $this$input_u24lambda_u2446_u24lambda_u2445.topMargin = INSTANCE.dp(c, 4);
        $this$input_u24lambda_u2446.setLayoutParams($this$input_u24lambda_u2446_u24lambda_u2445);
        return $this$input_u24lambda_u2446;
    }

    public static /* synthetic */ View tabs$default(Ui ui, Context context, List list, int i, View view, int i2, int i3, Object obj) {
        int i4 = (i3 & 4) != 0 ? 0 : i;
        if ((i3 & 8) != 0) {
            view = null;
        }
        return ui.tabs(context, list, i4, view, (i3 & 16) != 0 ? 0 : i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v20 */
    public final View tabs(final Context c, List<? extends Pair<String, ? extends View>> items, int startIndex, View header, int bleedDp) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(items, "items");
        LinearLayout col = new LinearLayout(c);
        col.setOrientation(1);
        LinearLayout bar = new LinearLayout(c);
        bar.setOrientation(0);
        bar.setPadding(INSTANCE.dp(c, bleedDp + 4), INSTANCE.dp(c, 6), INSTANCE.dp(c, bleedDp + 4), INSTANCE.dp(c, 10));
        HorizontalScrollView $this$tabs_u24lambda_u2449 = new HorizontalScrollView(c);
        $this$tabs_u24lambda_u2449.setHorizontalScrollBarEnabled(false);
        $this$tabs_u24lambda_u2449.addView(bar);
        FrameLayout body = new FrameLayout(c);
        final ArrayList pills = new ArrayList();
        final ArrayList pages = new ArrayList();
        Iterator<? extends Pair<String, ? extends View>> it = items.iterator();
        int i = 0;
        while (it.hasNext()) {
            final int i2 = i;
            int i3 = i + 1;
            Pair<String, ? extends View> next = it.next();
            TextView textView = new TextView(c);
            textView.setText(next.getFirst());
            textView.setTextSize(14.0f);
            textView.setGravity(17);
            textView.setSingleLine(true);
            Iterator<? extends Pair<String, ? extends View>> it2 = it;
            textView.setPadding(INSTANCE.dp(c, 16), INSTANCE.dp(c, 9), INSTANCE.dp(c, 16), INSTANCE.dp(c, 9));
            textView.setClickable(true);
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.Ui$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ui.tabs$lambda$51$lambda$50(i2, pills, pages, c, view);
                }
            });
            pills.add(textView);
            LinearLayout.LayoutParams $this$tabs_u24lambda_u2452 = new LinearLayout.LayoutParams(-2, -2);
            $this$tabs_u24lambda_u2452.rightMargin = INSTANCE.dp(c, 8);
            Unit unit = Unit.INSTANCE;
            bar.addView(textView, $this$tabs_u24lambda_u2452);
            if (header == null) {
                ScrollView sv = new ScrollView(c);
                sv.addView(next.getSecond());
                sv.setVerticalScrollBarEnabled(false);
                pages.add(sv);
                body.addView(sv, new FrameLayout.LayoutParams(-1, -1));
            } else {
                pages.add(next.getSecond());
                body.addView(next.getSecond(), new FrameLayout.LayoutParams(-1, -2));
            }
            i = i3;
            it = it2;
        }
        tabs$select(pills, pages, c, RangesKt.coerceIn(startIndex, 0, RangesKt.coerceAtLeast(items.size() - 1, 0)));
        if (header == null) {
            col.addView($this$tabs_u24lambda_u2449, new LinearLayout.LayoutParams(-1, -2));
            col.addView(body, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            return col;
        }
        ViewParent parent = header.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(header);
        }
        col.addView(header, new LinearLayout.LayoutParams(-1, -2));
        col.addView($this$tabs_u24lambda_u2449, new LinearLayout.LayoutParams(-1, -2));
        col.addView(body, new LinearLayout.LayoutParams(-1, -2));
        ScrollView $this$tabs_u24lambda_u2454 = new ScrollView(c);
        $this$tabs_u24lambda_u2454.setVerticalScrollBarEnabled(false);
        $this$tabs_u24lambda_u2454.addView(col, new ViewGroup.LayoutParams(-1, -2));
        return $this$tabs_u24lambda_u2454;
    }

    private static final void tabs$select(ArrayList<TextView> arrayList, ArrayList<View> arrayList2, Context $c, int i) {
        int k = 0;
        int size = arrayList.size();
        while (k < size) {
            boolean on = k == i;
            arrayList2.get(k).setVisibility(on ? 0 : 8);
            TextView textView = arrayList.get(k);
            Ui ui = INSTANCE;
            textView.setBackground(on ? gradient$default(ui, $c, 30, 0, 0, 12, null) : ui.soft($c, CARD, 30));
            arrayList.get(k).setTextColor(on ? -1 : MUTED);
            k++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tabs$lambda$51$lambda$50(int $i, ArrayList pills, ArrayList pages, Context c, View it) {
        Intrinsics.checkNotNullParameter(pills, "$pills");
        Intrinsics.checkNotNullParameter(pages, "$pages");
        Intrinsics.checkNotNullParameter(c, "$c");
        tabs$select(pills, pages, c, $i);
    }

    public final LinearLayout page(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        LinearLayout $this$page_u24lambda_u2455 = new LinearLayout(c);
        $this$page_u24lambda_u2455.setOrientation(1);
        $this$page_u24lambda_u2455.setPadding(INSTANCE.dp(c, 4), INSTANCE.dp(c, 6), INSTANCE.dp(c, 4), INSTANCE.dp(c, 24));
        return $this$page_u24lambda_u2455;
    }

    public final void gravityCenter(TextView v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setGravity(17);
    }

    public final void hide(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.setVisibility(8);
    }
}
