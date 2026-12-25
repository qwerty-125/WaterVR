package com.stormvr.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StarHero.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J(\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/stormvr/app/StarHero;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "radiusDp", "", "(Landroid/content/Context;I)V", "dst", "Landroid/graphics/Rect;", "paint", "Landroid/graphics/Paint;", "screen", "shade", "src", "cover", "", "c", "Landroid/graphics/Canvas;", "b", "Landroid/graphics/Bitmap;", "p", "focusY", "", "onDraw", "onSizeChanged", "w", "h", "ow", "oh", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StarHero extends FrameLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Bitmap[] cache = new Bitmap[2];
    private final Rect dst;
    private final Paint paint;
    private final int radiusDp;
    private final Paint screen;
    private final Paint shade;
    private final Rect src;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarHero(Context ctx, int radiusDp) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.radiusDp = radiusDp;
        this.paint = new Paint(2);
        Paint $this$screen_u24lambda_u240 = new Paint(2);
        $this$screen_u24lambda_u240.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
        this.screen = $this$screen_u24lambda_u240;
        this.shade = new Paint();
        this.src = new Rect();
        this.dst = new Rect();
        setWillNotDraw(false);
        setBackgroundColor(Color.rgb(8, 12, 15));
        final float rad = Ui.INSTANCE.dp(ctx, this.radiusDp);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.stormvr.app.StarHero.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View v, Outline o) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(o, "o");
                o.setRoundRect(0, 0, v.getWidth(), v.getHeight(), rad);
            }
        });
        setClipToOutline(true);
    }

    public /* synthetic */ StarHero(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 28 : i);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        super.onSizeChanged(w, h, ow, oh);
        this.shade.setShader(new LinearGradient(0.0f, h * 0.35f, 0.0f, h, 0, Color.argb(185, 8, 12, 15), Shader.TileMode.CLAMP));
    }

    private final void cover(Canvas c, Bitmap b, Paint p, float focusY) {
        int w = getWidth();
        int h = getHeight();
        float scale = Math.max((float) w / b.getWidth(), (float) h / b.getHeight());
        int sw = RangesKt.coerceAtMost((int) (w / scale), b.getWidth());
        int sh = RangesKt.coerceAtMost((int) (h / scale), b.getHeight());
        int sx = (b.getWidth() - sw) / 2;
        int sy = (int) ((b.getHeight() - sh) * focusY);
        this.src.set(sx, sy, sx + sw, sy + sh);
        this.dst.set(0, 0, w, h);
        c.drawBitmap(b, this.src, this.dst, p);
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Resources r = getResources();
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(r);
        cover(c, companion.load(r, R.drawable.img_estrelas, 0), this.paint, 0.5f);
        cover(c, INSTANCE.load(r, R.drawable.img_galaxia_azul, 1), this.screen, 0.35f);
        c.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.shade);
    }

    /* JADX INFO: compiled from: StarHero.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/stormvr/app/StarHero$Companion;", "", "()V", "cache", "", "Landroid/graphics/Bitmap;", "[Landroid/graphics/Bitmap;", "load", "r", "Landroid/content/res/Resources;", "id", "", "slot", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap load(Resources r, int id, int slot) {
            Bitmap it = StarHero.cache[slot];
            if (it != null) {
                return it;
            }
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inPreferredConfig = Bitmap.Config.RGB_565;
            Bitmap b = BitmapFactory.decodeResource(r, id, o);
            StarHero.cache[slot] = b;
            Intrinsics.checkNotNull(b);
            return b;
        }
    }
}
