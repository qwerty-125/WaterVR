package com.stormvr.app.vrroom;

import com.stormvr.app.util.KtDefaults;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.hardware.SensorManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.stormvr.app.Prefs;
import com.stormvr.app.applauncher.ExternalAppSession;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StormSaberPane.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\bO\u0018\u00002\u00020\u0001:\nâ\u0002ã\u0002ä\u0002å\u0002æ\u0002B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010Ò\u0001\u001a\u00020\u0006H\u0002J\n\u0010Ó\u0001\u001a\u00030\u008d\u0001H\u0002J\n\u0010Ô\u0001\u001a\u00030\u008d\u0001H\u0002J.\u0010Õ\u0001\u001a\u00020.2\u0007\u0010Ö\u0001\u001a\u00020u2\t\b\u0002\u0010×\u0001\u001a\u00020\u001e2\u000f\u0010Ø\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u008c\u0001H\u0002J\n\u0010Ù\u0001\u001a\u00030\u008d\u0001H\u0002J%\u0010Ú\u0001\u001a\u0004\u0018\u00010N2\u0006\u0010\u001d\u001a\u00020N2\u0007\u0010Û\u0001\u001a\u00020\u00062\u0007\u0010Ü\u0001\u001a\u00020\u0006H\u0002J\t\u0010Ý\u0001\u001a\u00020(H\u0002J,\u0010Þ\u0001\u001a\u00020.2\u0007\u0010ß\u0001\u001a\u00020u2\u0007\u0010à\u0001\u001a\u00020\u001e2\u000f\u0010Ø\u0001\u001a\n\u0012\u0005\u0012\u00030\u008d\u00010\u008c\u0001H\u0002J\u0012\u0010á\u0001\u001a\u00020\r2\u0007\u0010ß\u0001\u001a\u00020uH\u0002J\t\u0010â\u0001\u001a\u00020\u0006H\u0002J\u001d\u0010ã\u0001\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\u0007\u0010æ\u0001\u001a\u00020:H\u0002J\u0014\u0010ç\u0001\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u0001H\u0002J&\u0010è\u0001\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\u0007\u0010é\u0001\u001a\u00020\u00062\u0007\u0010ê\u0001\u001a\u00020\u0006H\u0002J\u0014\u0010ë\u0001\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u0001H\u0002J\u0014\u0010ì\u0001\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u0001H\u0002J\u001d\u0010í\u0001\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\u0007\u0010î\u0001\u001a\u00020\rH\u0002J8\u0010ï\u0001\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\u0007\u0010é\u0001\u001a\u00020\u00062\u0007\u0010ð\u0001\u001a\u00020\u00062\u0007\u0010ñ\u0001\u001a\u00020\u00062\u0007\u0010ê\u0001\u001a\u00020\u0006H\u0002J\u001e\u0010ò\u0001\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\b\u0010ð\u0001\u001a\u00030Ë\u0001H\u0002J\t\u0010ó\u0001\u001a\u00020\u001eH\u0002J\n\u0010ô\u0001\u001a\u00030\u008d\u0001H\u0002J\u001d\u0010õ\u0001\u001a\u0004\u0018\u00010N2\u0007\u0010ö\u0001\u001a\u00020\u00062\u0007\u0010÷\u0001\u001a\u00020\u0006H\u0002J\u0010\u0010ø\u0001\u001a\u00020\u001e2\u0007\u0010î\u0001\u001a\u00020\rJ\u0014\u0010ù\u0001\u001a\u00030\u008d\u00012\b\u0010ú\u0001\u001a\u00030û\u0001H\u0002J\"\u0010ü\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u00012\u000f\u0010ý\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u0001H\u0002J$\u0010þ\u0001\u001a\u00030\u0084\u00012\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020N0k\"\u00020NH\u0002¢\u0006\u0003\u0010ÿ\u0001JA\u0010\u0080\u0002\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\u0007\u0010\u0081\u0002\u001a\u00020(2\u0007\u0010Û\u0001\u001a\u00020\u00062\u0007\u0010Ü\u0001\u001a\u00020\u00062\u0007\u0010\u0082\u0002\u001a\u00020\u00062\u0007\u0010\u0083\u0002\u001a\u00020\rH\u0002J\u0012\u0010\u0084\u0002\u001a\u00020(2\u0007\u0010\u0085\u0002\u001a\u00020\rH\u0002J\"\u0010\u0086\u0002\u001a\u00030\u008d\u00012\u000f\u0010\u0087\u0002\u001a\n\u0012\u0005\u0012\u00030\u0088\u00020\u0089\u00012\u0007\u0010\u0089\u0002\u001a\u00020\u001eJ\u001b\u0010\u008a\u0002\u001a\u00020\r2\u0007\u0010\u008b\u0002\u001a\u00020\r2\u0007\u0010Ö\u0001\u001a\u00020\u0006H\u0002J\n\u0010\u008c\u0002\u001a\u00030\u008d\u0001H\u0002J\t\u0010\u008d\u0002\u001a\u00020(H\u0002J\u0012\u0010\u008e\u0002\u001a\u00020(2\u0007\u0010\u008b\u0002\u001a\u00020\rH\u0002J\u0012\u0010\u008f\u0002\u001a\u00020\r2\u0007\u0010ä\u0001\u001a\u00020\rH\u0002J\n\u0010\u0090\u0002\u001a\u00030\u008d\u0001H\u0014J\u0014\u0010\u0091\u0002\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u0001H\u0014J\u0013\u0010\u0092\u0002\u001a\u00020\u001e2\b\u0010ú\u0001\u001a\u00030û\u0001H\u0016J\u001c\u0010\u0093\u0002\u001a\u00030\u008d\u00012\u0007\u0010\u0094\u0002\u001a\u00020N2\u0007\u0010\u0095\u0002\u001a\u00020\rH\u0014J\n\u0010\u0096\u0002\u001a\u00030\u008d\u0001H\u0002J\n\u0010\u0097\u0002\u001a\u00030\u0098\u0002H\u0002J\u0013\u0010\u0099\u0002\u001a\u00030\u008d\u00012\u0007\u0010\u009a\u0002\u001a\u00020\u001eH\u0002JA\u0010\u009b\u0002\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\u0007\u0010\u009c\u0002\u001a\u00020\r2\u0007\u0010\u009d\u0002\u001a\u00020\r2\u0007\u0010\u009e\u0002\u001a\u00020\r2\u0007\u0010\u009f\u0002\u001a\u00020\r2\u0007\u0010 \u0002\u001a\u00020*H\u0002J\u0013\u0010¡\u0002\u001a\u00030\u008d\u00012\u0007\u0010¢\u0002\u001a\u00020?H\u0002J\u001b\u0010ö\u0001\u001a\u00020\u00062\u0007\u0010Û\u0001\u001a\u00020\u00062\u0007\u0010\u009f\u0002\u001a\u00020\u0006H\u0002J\u001b\u0010÷\u0001\u001a\u00020\u00062\u0007\u0010£\u0002\u001a\u00020\u00062\u0007\u0010\u009f\u0002\u001a\u00020\u0006H\u0002J\u001b\u0010¤\u0002\u001a\u00020u2\u0007\u0010¥\u0002\u001a\u00020\u00062\u0007\u0010¦\u0002\u001a\u00020\u001eH\u0002J\b\u0010§\u0002\u001a\u00030\u008d\u0001J\n\u0010¨\u0002\u001a\u00030\u008d\u0001H\u0002J\u0013\u0010©\u0002\u001a\u00030\u008d\u00012\u0007\u0010ª\u0002\u001a\u00020\rH\u0002J%\u0010«\u0002\u001a\u00030\u008d\u00012\u0007\u0010Û\u0001\u001a\u00020\u00062\u0007\u0010£\u0002\u001a\u00020\u00062\u0007\u0010\u0085\u0002\u001a\u00020\rH\u0002J\b\u0010¬\u0002\u001a\u00030\u008d\u0001J\n\u0010\u00ad\u0002\u001a\u00030\u008d\u0001H\u0002JQ\u0010®\u0002\u001a\u00020\u001e2\u0007\u0010\u009c\u0002\u001a\u00020l2\u0007\u0010\u009d\u0002\u001a\u00020l2\u0007\u0010¯\u0002\u001a\u00020\u00062\u0007\u0010°\u0002\u001a\u00020\u00062\u0007\u0010±\u0002\u001a\u00020\u00062\u0007\u0010²\u0002\u001a\u00020\u00062\u0007\u0010³\u0002\u001a\u00020\u00062\u0007\u0010´\u0002\u001a\u00020\u0006H\u0002J\u001a\u0010µ\u0002\u001a\u00030\u008d\u00012\u0007\u0010Û\u0001\u001a\u00020\u00062\u0007\u0010£\u0002\u001a\u00020\u0006J\u001a\u0010¶\u0002\u001a\u00030\u008d\u00012\u0007\u0010·\u0002\u001a\u00020\u00062\u0007\u0010¸\u0002\u001a\u00020\u0006J\u001a\u0010¹\u0002\u001a\u00030\u008d\u00012\u0007\u0010º\u0002\u001a\u00020\u00062\u0007\u0010¸\u0002\u001a\u00020\u0006J5\u0010»\u0002\u001a\u00030\u008d\u00012\u0007\u0010î\u0001\u001a\u00020\r2\u0007\u0010¼\u0002\u001a\u00020\u00062\u0007\u0010½\u0002\u001a\u00020\u00062\u0007\u0010¾\u0002\u001a\u00020\u00062\u0007\u0010¿\u0002\u001a\u00020\u001eJ\u001a\u0010À\u0002\u001a\u00030\u008d\u00012\u0007\u0010î\u0001\u001a\u00020\r2\u0007\u0010¿\u0002\u001a\u00020\u001eJ\u001b\u0010Á\u0002\u001a\u00020\r2\u0007\u0010\u008b\u0002\u001a\u00020\r2\u0007\u0010Â\u0002\u001a\u00020\u0006H\u0002J\n\u0010Ã\u0002\u001a\u00030\u008d\u0001H\u0002J\n\u0010Ä\u0002\u001a\u00030\u008d\u0001H\u0002J\n\u0010Å\u0002\u001a\u00030\u008d\u0001H\u0002J\u0013\u0010Æ\u0002\u001a\u00030\u008d\u00012\u0007\u0010¦\u0002\u001a\u00020\u001eH\u0002J\n\u0010Ç\u0002\u001a\u00030\u008d\u0001H\u0002J\n\u0010È\u0002\u001a\u00030\u008d\u0001H\u0002J\u001c\u0010É\u0002\u001a\u00030\u008d\u00012\u0007\u0010¢\u0002\u001a\u00020?2\u0007\u0010\u009f\u0002\u001a\u00020=H\u0002J\u0013\u0010Ê\u0002\u001a\u00030\u008d\u00012\u0007\u0010Ë\u0002\u001a\u00020\u0006H\u0002J\b\u0010Ì\u0002\u001a\u00030\u008d\u0001J\n\u0010Í\u0002\u001a\u00030\u008d\u0001H\u0002J\n\u0010Î\u0002\u001a\u00030\u008d\u0001H\u0002J\\\u0010Ï\u0002\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\u0007\u0010Ð\u0002\u001a\u00020\u00062\u0007\u0010Ñ\u0002\u001a\u00020\u00062\u0007\u0010Ò\u0002\u001a\u00020\u00062\u0007\u0010Ó\u0002\u001a\u00020\u00062\u0007\u0010Ô\u0002\u001a\u00020\u00062\u0007\u0010Õ\u0002\u001a\u00020\u00062\u0007\u0010\u0085\u0002\u001a\u00020\r2\u0007\u0010 \u0002\u001a\u00020*H\u0002J\u0012\u0010Ö\u0002\u001a\u00020l2\u0007\u0010\u009f\u0002\u001a\u00020\rH\u0002J\n\u0010×\u0002\u001a\u00030\u008d\u0001H\u0002J%\u0010Ø\u0002\u001a\u00030\u008d\u00012\u0007\u0010Û\u0001\u001a\u00020\u00062\u0007\u0010\u009f\u0002\u001a\u00020\u00062\u0007\u0010£\u0002\u001a\u00020\u0006H\u0002J9\u0010Ù\u0002\u001a\u00020.2\u0007\u0010Ú\u0002\u001a\u00020u2\u000e\u0010¿\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008c\u00012\u0015\u0010Û\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0005\u0012\u00030\u008d\u00010\u0093\u0001H\u0002J&\u0010Ü\u0002\u001a\u00020.2\u0007\u0010Ö\u0001\u001a\u00020u2\u0007\u0010Ý\u0002\u001a\u00020\u00062\t\b\u0002\u0010\u0085\u0002\u001a\u00020\rH\u0002J\u0013\u0010Þ\u0002\u001a\u00030\u008d\u00012\u0007\u0010Ë\u0002\u001a\u00020\u0006H\u0002JA\u0010ß\u0002\u001a\u00030\u008d\u00012\b\u0010ä\u0001\u001a\u00030å\u00012\u0007\u0010\u009c\u0002\u001a\u00020\r2\u0007\u0010\u009d\u0002\u001a\u00020\r2\u0007\u0010\u009e\u0002\u001a\u00020\r2\u0007\u0010\u009f\u0002\u001a\u00020\r2\u0007\u0010 \u0002\u001a\u00020*H\u0002J\u0013\u0010à\u0002\u001a\u00020\u00062\b\u0010ð\u0001\u001a\u00030Ë\u0001H\u0002J\u0013\u0010á\u0002\u001a\u00020\u00062\b\u0010ð\u0001\u001a\u00030Ë\u0001H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00108\u001a\u0012\u0012\u0004\u0012\u00020:09j\b\u0012\u0004\u0012\u00020:`;X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010E\u001a\n G*\u0004\u0018\u00010F0FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010S\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010!\"\u0004\bU\u0010#R\u001e\u0010V\u001a\u0012\u0012\u0004\u0012\u00020W09j\b\u0012\u0004\u0012\u00020W`;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010j\u001a\b\u0012\u0004\u0012\u00020l0kX\u0082\u0004¢\u0006\u0004\n\u0002\u0010mR\u001a\u0010n\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010!\"\u0004\bp\u0010#R\u000e\u0010q\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020uX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010v\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010!\"\u0004\bx\u0010#R\u000e\u0010y\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020uX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0083\u0001\u001a\u00030\u0084\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\u008b\u0001\u001a\f\u0012\u0005\u0012\u00030\u008d\u0001\u0018\u00010\u008c\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R/\u0010\u0092\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0005\u0012\u00030\u008d\u0001\u0018\u00010\u0093\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R)\u0010\u0098\u0001\u001a\f\u0012\u0005\u0012\u00030\u008d\u0001\u0018\u00010\u008c\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u008f\u0001\"\u0006\b\u009a\u0001\u0010\u0091\u0001R\u000f\u0010\u009b\u0001\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u009c\u0001\u001a\u00030\u009d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u009e\u0001\u001a\u0014\u0012\u0005\u0012\u00030\u009f\u000109j\t\u0012\u0005\u0012\u00030\u009f\u0001`;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010¡\u0001\u001a\u0014\u0012\u0005\u0012\u00030¢\u000109j\t\u0012\u0005\u0012\u00030¢\u0001`;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020l0kX\u0082\u0004¢\u0006\u0004\n\u0002\u0010mR\u0011\u0010¥\u0001\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u00ad\u0001\u001a\f G*\u0005\u0018\u00010®\u00010®\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¯\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010°\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010±\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00020?0\u0089\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010³\u0001\u001a\u00030´\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020uX\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010¶\u0001\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b·\u0001\u0010!\"\u0005\b¸\u0001\u0010#R\u000f\u0010¹\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010º\u0001\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010»\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020l0kX\u0082\u0004¢\u0006\u0004\n\u0002\u0010mR\u000f\u0010¾\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0001\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010À\u0001\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010Á\u0001\u001a\u00020\u001eX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÂ\u0001\u0010!\"\u0005\bÃ\u0001\u0010#R\u000f\u0010Ä\u0001\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020l0kX\u0082\u0004¢\u0006\u0004\n\u0002\u0010mR\u0010\u0010Æ\u0001\u001a\u00030Ç\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010È\u0001\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010É\u0001\u001a\u00030\u009d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010Ê\u0001\u001a\n\u0012\u0005\u0012\u00030Ë\u00010\u0089\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010Ì\u0001\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÍ\u0001\u0010!\"\u0005\bÎ\u0001\u0010#R\u000f\u0010Ï\u0001\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ð\u0001\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ñ\u0001\u001a\u00020lX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ç\u0002"}, d2 = {"Lcom/stormvr/app/vrroom/StormSaberPane;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)V", "AIM_GAIN", "", "ANTIC", "CUBE", "HAND_D", "HAND_X", "HAND_Z", "MAX_CUT", "", "MAX_LIVES", "MISS_D", "NOTE_PLANE", "PURPLE", "SABER_LEN", "SPAWN", "SPEED", "T", "UI_D", "active", "", "aim", "Lcom/stormvr/app/vrroom/FingerAim;", "appPrefs", "Lcom/stormvr/app/Prefs;", "v", "", "arMode", "getArMode", "()Z", "setArMode", "(Z)V", "audioDone", "audioReady", "audioStarted", "bg", "Landroid/graphics/Bitmap;", "bmpP", "Landroid/graphics/Paint;", "bodyX", "bodyZ", "btnMenu", "Landroid/widget/TextView;", "btnSabers", "btnTitleSabers", "btnTitleView", "btnView", "colors", "", "combo", "cooldown", "cover", "cubes", "Ljava/util/ArrayList;", "Lcom/stormvr/app/vrroom/StormSaberPane$Cube;", "Lkotlin/collections/ArrayList;", "curDiff", "Lcom/stormvr/app/vrroom/SongLibrary$Diff;", "curSong", "Lcom/stormvr/app/vrroom/SongLibrary$Song;", "cursorOn", "cursorPx", "cursorPy", "cutCount", "diffIdx", "dm", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "doneAtMs", "", "dst", "Landroid/graphics/RectF;", "dwellT", "dwellView", "Landroid/view/View;", "face", "Landroid/graphics/Typeface;", "failed", "fingerPtr", "fingerSabers", "getFingerSabers", "setFingerSabers", "flashes", "Lcom/stormvr/app/vrroom/StormSaberPane$Flash;", "fpsFrames", "fpsShow", "fpsT", "fpsVal", "gCx", "gCy", "gEye", "gF", "game", "Landroid/media/MediaPlayer;", "glowP", "hCp", "hCy", "hSp", "hSy", "haloBlue", "haloRed", "haloWhite", "hand", "", "", "[[F", "handleTouch", "getHandleTouch", "setHandleTouch", "hasPrev", "hits", "hud", "importMsg", "", "inRoom", "getInRoom", "setInRoom", "ipd", "lanes", "lastHud", "lastNs", "lastWallMs", "layers", "lives", "maxCombo", "maxSoFar", "maxTotal", "menu", "Landroid/widget/LinearLayout;", "menuShown", "misses", "noteI", "notes", "", "Lcom/stormvr/app/vrroom/SongLibrary$Note;", "onCameraConfig", "Lkotlin/Function0;", "", "getOnCameraConfig", "()Lkotlin/jvm/functions/Function0;", "setOnCameraConfig", "(Lkotlin/jvm/functions/Function0;)V", "onImport", "Lkotlin/Function1;", "getOnImport", "()Lkotlin/jvm/functions/Function1;", "setOnImport", "(Lkotlin/jvm/functions/Function1;)V", "onQuit", "getOnQuit", "setOnQuit", "p", "path", "Landroid/graphics/Path;", "pieces", "Lcom/stormvr/app/vrroom/StormSaberPane$Piece;", "pitchDownDeg", "popups", "Lcom/stormvr/app/vrroom/StormSaberPane$Popup;", "preload", "prevTip", "preview", "processed", "qx", "qy", "rails", "rect", "resultShown", "rv", "sabPrefs", "Landroid/content/SharedPreferences;", "score", "scroll", "songIdx", "songs", "st", "Lcom/stormvr/app/vrroom/StormSaberPane$St;", "status", "stereo", "getStereo", "setStereo", "tiltDeg", "tiltInv", "tiltNeutral", "tiltSens", "tip", "totalNotes", "trig", "trigPrev", "twoSabers", "getTwoSabers", "setTwoSabers", "unit", "vel", "wallHitAt", "", "wallHits", "wallPath", "walls", "Lcom/stormvr/app/vrroom/SongLibrary$Wall;", "wallsOn", "getWallsOn", "setWallsOn", "wcd", "wcx", "wcz", "accuracy", "applyAim", "applyVis", "btn", "t", "primary", "onClick", "clearMenu", "clickableAt", "x", "y", "coverBitmap", "diffChip", "name", "selected", "diffColor", "dodgeX", "drawCube", "c", "Landroid/graphics/Canvas;", "b0", "drawHud", "drawOverlay", "ox", "eye", "drawPopups", "drawRails", "drawSaber", "i", "drawScene", "w", "h", "drawWall", "ducking", "endGame", "findHit", "px", "py", "fingerHolds", "fingerTouch", "e", "Landroid/view/MotionEvent;", "fixNotes", "src", "hRow", "([Landroid/view/View;)Landroid/widget/LinearLayout;", "halo", "bmp", "r", "alpha", "haloOf", "color", "importUris", "uris", "Landroid/net/Uri;", "folder", "lighten", "col", "loadSaberPrefs", "makeBg", "makeHalo", "multAt", "onDetachedFromWindow", "onDraw", "onTouchEvent", "onVisibilityChanged", "changedView", "visibility", "openBeatSaver", "panelBg", "Landroid/graphics/drawable/GradientDrawable;", "play", "vr", "poly4", "a", "b", "cc", "d", "paint", "previewSong", "s", "z", "rankOf", "pct", "fail", "recenterTilt", "refreshLabels", "registerHit", "pts", "registerMiss", "resetGame", "saveSaberPrefs", "segBox", "cx", "cy", "cz", "hx", "hy", "hz", "setBody", "setHead", "yawDeg", "pitchDeg", "setHeadAttitude", "rollRightDeg", "setSaber", "dx", "dy", "dz", "on", "setTrigger", "shade", "k", "showAdjust", "showImport", "showOptions", "showResult", "showSongs", "showTitle", "startGame", "step", "dt", "stopEverything", "stopGameAudio", "stopPreview", "strip", "ax", "ay", "aw", "bx", "by", "bw", "swipe", "tickFps", "toCam", "toggle", "label", "set", "tv", "size", "updatePointer", "wallQuad", "wallX0", "wallX1", "Cube", "Flash", "Piece", "Popup", "St", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StormSaberPane extends FrameLayout {
    private float AIM_GAIN;
    private final float ANTIC;
    private final float CUBE;
    private float HAND_D;
    private float HAND_X;
    private float HAND_Z;
    private final int MAX_CUT;
    private final int MAX_LIVES;
    private final float MISS_D;
    private final float NOTE_PLANE;
    private final int PURPLE;
    private float SABER_LEN;
    private final float SPAWN;
    private final float SPEED;
    private float T;
    private final float UI_D;
    private final boolean[] active;
    private final FingerAim aim;
    private final Prefs appPrefs;
    private volatile boolean arMode;
    private boolean audioDone;
    private boolean audioReady;
    private boolean audioStarted;
    private final Bitmap bg;
    private final Paint bmpP;
    private volatile float bodyX;
    private volatile float bodyZ;
    private final TextView btnMenu;
    private final TextView btnSabers;
    private TextView btnTitleSabers;
    private TextView btnTitleView;
    private final TextView btnView;
    private final int[] colors;
    private int combo;
    private float cooldown;
    private Bitmap cover;
    private final ArrayList<Cube> cubes;
    private SongLibrary.Diff curDiff;
    private SongLibrary.Song curSong;
    private boolean cursorOn;
    private float cursorPx;
    private float cursorPy;
    private int cutCount;
    private int diffIdx;
    private final DisplayMetrics dm;
    private long doneAtMs;
    private final RectF dst;
    private float dwellT;
    private View dwellView;
    private final Typeface face;
    private boolean failed;
    private final int[] fingerPtr;
    private volatile boolean fingerSabers;
    private final ArrayList<Flash> flashes;
    private int fpsFrames;
    private boolean fpsShow;
    private long fpsT;
    private int fpsVal;
    private float gCx;
    private float gCy;
    private float gEye;
    private float gF;
    private MediaPlayer game;
    private final Paint glowP;
    private float hCp;
    private float hCy;
    private float hSp;
    private float hSy;
    private final Bitmap haloBlue;
    private final Bitmap haloRed;
    private final Bitmap haloWhite;
    private final float[][] hand;
    private boolean handleTouch;
    private final boolean[] hasPrev;
    private int hits;
    private final TextView hud;
    private String importMsg;
    private boolean inRoom;
    private final float ipd;
    private final float[] lanes;
    private String lastHud;
    private long lastNs;
    private long lastWallMs;
    private final float[] layers;
    private int lives;
    private int maxCombo;
    private int maxSoFar;
    private int maxTotal;
    private final LinearLayout menu;
    private boolean menuShown;
    private int misses;
    private int noteI;
    private List<SongLibrary.Note> notes;
    private Function0<Unit> onCameraConfig;
    private Function1<? super Boolean, Unit> onImport;
    private Function0<Unit> onQuit;
    private final Paint p;
    private final Path path;
    private final ArrayList<Piece> pieces;
    private volatile float pitchDownDeg;
    private final ArrayList<Popup> popups;
    private float preload;
    private final float[][] prevTip;
    private MediaPlayer preview;
    private int processed;
    private final float[] qx;
    private final float[] qy;
    private final float[] rails;
    private final RectF rect;
    private boolean resultShown;
    private final float[] rv;
    private final SharedPreferences sabPrefs;
    private int score;
    private float scroll;
    private int songIdx;
    private List<SongLibrary.Song> songs;
    private St st;
    private String status;
    private volatile boolean stereo;
    private volatile float tiltDeg;
    private volatile boolean tiltInv;
    private float tiltNeutral;
    private volatile int tiltSens;
    private final float[][] tip;
    private int totalNotes;
    private final boolean[] trig;
    private final boolean[] trigPrev;
    private volatile boolean twoSabers;
    private final int unit;
    private final float[][] vel;
    private long[] wallHitAt;
    private int wallHits;
    private final Path wallPath;
    private List<SongLibrary.Wall> walls;
    private volatile boolean wallsOn;
    private final float[] wcd;
    private final float[] wcx;
    private final float[] wcz;

    /* JADX INFO: compiled from: StormSaberPane.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/stormvr/app/vrroom/StormSaberPane$St;", "", "(Ljava/lang/String;I)V", "TITLE", "OPTIONS", "SONGS", "PLAY", "RESULT", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private enum St {
        TITLE,
        OPTIONS,
        SONGS,
        PLAY,
        RESULT;


    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StormSaberPane(Context ctx) {
        super(ctx);
        Typeface typefaceCreateFromAsset;
        List<SongLibrary.Song> listEmptyList;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.SPAWN = 10.5f;
        this.SPEED = 8.0f;
        this.ANTIC = 1.1f;
        this.CUBE = 0.3f;
        this.HAND_D = 0.3f;
        this.SABER_LEN = 1.8f;
        this.HAND_X = 0.22f;
        this.HAND_Z = -0.3f;
        this.AIM_GAIN = 1.7f;
        this.appPrefs = new Prefs(ctx);
        this.arMode = this.appPrefs.getSaberAr();
        this.NOTE_PLANE = 1.7f;
        this.sabPrefs = ctx.getSharedPreferences("stormvr_saber", 0);
        this.lanes = new float[]{-0.75f, -0.35f, 0.35f, 0.75f};
        this.layers = new float[]{-0.7f, -0.2f, 0.3f};
        this.colors = new int[]{Color.rgb(255, 28, 40), Color.rgb(0, 144, 255)};
        this.popups = new ArrayList<>();
        this.walls = CollectionsKt.emptyList();
        this.wallHitAt = new long[0];
        this.tiltNeutral = Float.NaN;
        this.tiltInv = this.appPrefs.getSaberTiltInvert();
        this.tiltSens = this.appPrefs.getSaberTiltSens();
        this.wallsOn = ctx.getSharedPreferences("stormvr_saber", 0).getBoolean("walls", true);
        this.MAX_LIVES = 10;
        this.MAX_CUT = 115;
        this.lives = this.MAX_LIVES;
        this.flashes = new ArrayList<>();
        this.cubes = new ArrayList<>();
        this.pieces = new ArrayList<>();
        float[][] fArr = new float[2][];
        for (int i = 0; i < 2; i++) {
            fArr[i] = new float[3];
        }
        this.hand = fArr;
        float[][] fArr2 = new float[2][];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = new float[3];
        }
        this.tip = fArr2;
        float[][] fArr3 = new float[2][];
        for (int i3 = 0; i3 < 2; i3++) {
            fArr3[i3] = new float[3];
        }
        this.prevTip = fArr3;
        float[][] fArr4 = new float[2][];
        for (int i4 = 0; i4 < 2; i4++) {
            fArr4[i4] = new float[3];
        }
        this.vel = fArr4;
        this.active = new boolean[2];
        this.hasPrev = new boolean[2];
        this.stereo = new Prefs(ctx).getSaberStart() == 1;
        this.twoSabers = true;
        this.fingerSabers = ctx.getSharedPreferences("stormvr_saber", 0).getBoolean("finger", true);
        this.handleTouch = true;
        int[] iArr = new int[2];
        for (int i5 = 0; i5 < 2; i5++) {
            iArr[i5] = -1;
        }
        this.fingerPtr = iArr;
        this.st = St.TITLE;
        this.songs = CollectionsKt.emptyList();
        this.notes = CollectionsKt.emptyList();
        this.ipd = 0.064f;
        this.lastHud = "";
        this.status = "";
        this.menuShown = true;
        this.UI_D = 2.2f;
        this.trig = new boolean[2];
        this.trigPrev = new boolean[2];
        this.p = new Paint(1);
        Paint $this$glowP_u24lambda_u242 = new Paint(1);
        $this$glowP_u24lambda_u242.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        this.glowP = $this$glowP_u24lambda_u242;
        this.bmpP = new Paint(2);
        this.path = new Path();
        this.dst = new RectF();
        this.qx = new float[8];
        this.qy = new float[8];
        this.gF = 1.0f;
        this.rect = new RectF();
        this.dm = getResources().getDisplayMetrics();
        this.unit = Math.min(this.dm.widthPixels, this.dm.heightPixels);
        try {
            typefaceCreateFromAsset = Typeface.createFromAsset(ctx.getAssets(), "opensaber/Gugi-Regular.ttf");
        } catch (Throwable th) {
            typefaceCreateFromAsset = null;
        }
        this.face = typefaceCreateFromAsset;
        this.PURPLE = Color.rgb(23, 126, 244);
        setBackgroundColor(this.arMode ? 0 : Color.rgb(4, 7, 10));
        setWillNotDraw(false);
        this.btnView = _init_$chip(this, "Visão: MONO", new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.setStereo(!StormSaberPane.this.getStereo());
                StormSaberPane.this.refreshLabels();
            }
        });
        this.btnSabers = _init_$chip(this, "Sabres: 2", new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.setTwoSabers(!StormSaberPane.this.getTwoSabers());
                StormSaberPane.this.refreshLabels();
            }
        });
        this.btnMenu = _init_$chip(this, "Menu", new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (StormSaberPane.this.st == St.PLAY) {
                    StormSaberPane.this.endGame();
                    StormSaberPane.this.showSongs();
                } else {
                    StormSaberPane.this.showTitle();
                }
            }
        });
        TextView textView = this.btnView;
        FrameLayout.LayoutParams $this$_init__u24lambda_u2420 = new FrameLayout.LayoutParams(-2, -2, 8388661);
        $this$_init__u24lambda_u2420.setMargins(0, 24, 24, 0);
        Unit unit = Unit.INSTANCE;
        addView(textView, $this$_init__u24lambda_u2420);
        TextView textView2 = this.btnSabers;
        FrameLayout.LayoutParams $this$_init__u24lambda_u2421 = new FrameLayout.LayoutParams(-2, -2, 8388661);
        $this$_init__u24lambda_u2421.setMargins(0, ((int) (this.unit * 0.07f)) + 24, 24, 0);
        Unit unit2 = Unit.INSTANCE;
        addView(textView2, $this$_init__u24lambda_u2421);
        TextView textView3 = this.btnMenu;
        FrameLayout.LayoutParams $this$_init__u24lambda_u2422 = new FrameLayout.LayoutParams(-2, -2, 8388661);
        $this$_init__u24lambda_u2422.setMargins(0, ((int) (this.unit * 0.14f)) + 24, 24, 0);
        Unit unit3 = Unit.INSTANCE;
        addView(textView3, $this$_init__u24lambda_u2422);
        TextView $this$_init__u24lambda_u2423 = tv$default(this, "", 0.04f, 0, 4, null);
        $this$_init__u24lambda_u2423.setShadowLayer(8.0f, 0.0f, 0.0f, -16777216);
        this.hud = $this$_init__u24lambda_u2423;
        TextView textView4 = this.hud;
        FrameLayout.LayoutParams $this$_init__u24lambda_u2424 = new FrameLayout.LayoutParams(-1, -2, 80);
        $this$_init__u24lambda_u2424.setMargins(0, 0, 0, 24);
        Unit unit4 = Unit.INSTANCE;
        addView(textView4, $this$_init__u24lambda_u2424);
        LinearLayout $this$_init__u24lambda_u2425 = new LinearLayout(getContext());
        $this$_init__u24lambda_u2425.setOrientation(1);
        $this$_init__u24lambda_u2425.setGravity(1);
        $this$_init__u24lambda_u2425.setPadding(this.unit / 22, this.unit / 26, this.unit / 22, this.unit / 26);
        $this$_init__u24lambda_u2425.setBackground(panelBg());
        $this$_init__u24lambda_u2425.setMinimumWidth((int) (this.unit * 1.05f));
        this.menu = $this$_init__u24lambda_u2425;
        addView(this.menu, new FrameLayout.LayoutParams(-2, -2, 17));
        this.haloRed = makeHalo(this.colors[0]);
        this.haloBlue = makeHalo(this.colors[1]);
        this.haloWhite = makeHalo(-1);
        this.bg = makeBg();
        loadSaberPrefs();
        try {
            listEmptyList = SongLibrary.INSTANCE.scan(ctx);
        } catch (Throwable th2) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.songs = listEmptyList;
        refreshLabels();
        showTitle();
        applyVis();
        this.importMsg = "";
        this.hCy = 1.0f;
        this.hCp = 1.0f;
        this.rv = new float[3];
        this.MISS_D = -1.1f;
        this.aim = new FingerAim(32.0f, 26.0f);
        this.rails = new float[]{-1.9f, -0.9f, -2.8f, 0.6f, -3.6f, -0.2f, -4.8f, 1.4f, -2.3f, 1.8f, -1.3f, -1.5f, 1.9f, -0.9f, 2.8f, 0.6f, 3.6f, -0.2f, 4.8f, 1.4f, 2.3f, 1.8f, 1.3f, -1.5f};
        this.wallPath = new Path();
        this.wcx = new float[8];
        this.wcd = new float[8];
        this.wcz = new float[8];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StormSaberPane.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/stormvr/app/vrroom/StormSaberPane$Cube;", "", "d", "", "x", "z", "color", "", "dir", "(FFFII)V", "getColor", "()I", "getD", "()F", "setD", "(F)V", "getDir", "getX", "getZ", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class Cube {
        private final int color;
        private float d;
        private final int dir;
        private final float x;
        private final float z;

        public Cube(float d, float x, float z, int color, int dir) {
            this.d = d;
            this.x = x;
            this.z = z;
            this.color = color;
            this.dir = dir;
        }

        public final int getColor() {
            return this.color;
        }

        public final float getD() {
            return this.d;
        }

        public final int getDir() {
            return this.dir;
        }

        public final float getX() {
            return this.x;
        }

        public final float getZ() {
            return this.z;
        }

        public final void setD(float f) {
            this.d = f;
        }
    }

    /* JADX INFO: compiled from: StormSaberPane.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0019\b\u0002\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0017¨\u0006$"}, d2 = {"Lcom/stormvr/app/vrroom/StormSaberPane$Piece;", "", "x", "", "d", "z", "vx", "vz", "rot", "vr", "color", "", "life", "side", "ang", "(FFFFFFFIFIF)V", "getAng", "()F", "getColor", "()I", "getD", "getLife", "setLife", "(F)V", "getRot", "setRot", "getSide", "getVr", "getVx", "setVx", "getVz", "setVz", "getX", "setX", "getZ", "setZ", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Piece {
        private final float ang;
        private final int color;
        private final float d;
        private float life;
        private float rot;
        private final int side;
        private final float vr;
        private float vx;
        private float vz;
        private float x;
        private float z;

        public Piece(float x, float d, float z, float vx, float vz, float rot, float vr, int color, float life, int side, float ang) {
            this.x = x;
            this.d = d;
            this.z = z;
            this.vx = vx;
            this.vz = vz;
            this.rot = rot;
            this.vr = vr;
            this.color = color;
            this.life = life;
            this.side = side;
            this.ang = ang;
        }

        public final float getAng() {
            return this.ang;
        }

        public final int getColor() {
            return this.color;
        }

        public final float getD() {
            return this.d;
        }

        public final float getLife() {
            return this.life;
        }

        public final float getRot() {
            return this.rot;
        }

        public final int getSide() {
            return this.side;
        }

        public final float getVr() {
            return this.vr;
        }

        public final float getVx() {
            return this.vx;
        }

        public final float getVz() {
            return this.vz;
        }

        public final float getX() {
            return this.x;
        }

        public final float getZ() {
            return this.z;
        }

        public final void setLife(float f) {
            this.life = f;
        }

        public final void setRot(float f) {
            this.rot = f;
        }

        public final void setVx(float f) {
            this.vx = f;
        }

        public final void setVz(float f) {
            this.vz = f;
        }

        public final void setX(float f) {
            this.x = f;
        }

        public final void setZ(float f) {
            this.z = f;
        }
    }

    public final boolean getInRoom() {
        return this.inRoom;
    }

    public final void setInRoom(boolean z) {
        this.inRoom = z;
    }

    public final Function1<Boolean, Unit> getOnImport() {
        return (Function1) this.onImport;
    }

    public final void setOnImport(Function1<? super Boolean, Unit> function1) {
        this.onImport = function1;
    }

    public final boolean getArMode() {
        return this.arMode;
    }

    public final void setArMode(boolean v) {
        this.arMode = v;
        this.appPrefs.setSaberAr(v);
        setBackgroundColor(v ? 0 : Color.rgb(4, 7, 10));
        Function0<Unit> function0 = this.onCameraConfig;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final Function0<Unit> getOnCameraConfig() {
        return this.onCameraConfig;
    }

    public final void setOnCameraConfig(Function0<Unit> function0) {
        this.onCameraConfig = function0;
    }

    private final void loadSaberPrefs() {
        this.HAND_D = RangesKt.coerceIn(this.sabPrefs.getFloat("hand_d", 0.3f), 0.1f, 1.2f);
        this.SABER_LEN = RangesKt.coerceIn(this.sabPrefs.getFloat("len", 1.8f), 0.8f, 3.0f);
        this.HAND_X = RangesKt.coerceIn(this.sabPrefs.getFloat("hand_x", 0.22f), 0.05f, 0.7f);
        this.HAND_Z = RangesKt.coerceIn(this.sabPrefs.getFloat("hand_z", -0.3f), -0.9f, 0.3f);
        this.AIM_GAIN = RangesKt.coerceIn(this.sabPrefs.getFloat("aim_gain", 1.7f), 1.0f, 3.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveSaberPrefs() {
        this.sabPrefs.edit().putFloat("hand_d", this.HAND_D).putFloat("len", this.SABER_LEN).putFloat("hand_x", this.HAND_X).putFloat("hand_z", this.HAND_Z).putFloat("aim_gain", this.AIM_GAIN).apply();
    }

    /* JADX INFO: compiled from: StormSaberPane.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/stormvr/app/vrroom/StormSaberPane$Flash;", "", "x", "", "d", "z", "life", "color", "", "(FFFFI)V", "getColor", "()I", "getD", "()F", "getLife", "setLife", "(F)V", "getX", "getZ", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Flash {
        private final int color;
        private final float d;
        private float life;
        private final float x;
        private final float z;

        public Flash(float x, float d, float z, float life, int color) {
            this.x = x;
            this.d = d;
            this.z = z;
            this.life = life;
            this.color = color;
        }

        public final int getColor() {
            return this.color;
        }

        public final float getD() {
            return this.d;
        }

        public final float getLife() {
            return this.life;
        }

        public final float getX() {
            return this.x;
        }

        public final float getZ() {
            return this.z;
        }

        public final void setLife(float f) {
            this.life = f;
        }
    }

    /* JADX INFO: compiled from: StormSaberPane.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/stormvr/app/vrroom/StormSaberPane$Popup;", "", "x", "", "d", "z", "life", "text", "", "color", "", "(FFFFLjava/lang/String;I)V", "getColor", "()I", "getD", "()F", "getLife", "setLife", "(F)V", "getText", "()Ljava/lang/String;", "getX", "getZ", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Popup {
        private final int color;
        private final float d;
        private float life;
        private final String text;
        private final float x;
        private final float z;

        public Popup(float x, float d, float z, float life, String text, int color) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.x = x;
            this.d = d;
            this.z = z;
            this.life = life;
            this.text = text;
            this.color = color;
        }

        public final int getColor() {
            return this.color;
        }

        public final float getD() {
            return this.d;
        }

        public final float getLife() {
            return this.life;
        }

        public final String getText() {
            return this.text;
        }

        public final float getX() {
            return this.x;
        }

        public final float getZ() {
            return this.z;
        }

        public final void setLife(float f) {
            this.life = f;
        }
    }

    private final float wallX0(SongLibrary.Wall w) {
        return this.lanes[w.getLane()] - 0.2f;
    }

    private final float wallX1(SongLibrary.Wall w) {
        return this.lanes[RangesKt.coerceAtMost((w.getLane() + w.getWidth()) - 1, 3)] + 0.2f;
    }

    public final void setHeadAttitude(float rollRightDeg, float pitchDeg) {
        if (Float.isNaN(this.tiltNeutral)) {
            this.tiltNeutral = rollRightDeg;
        }
        float d = rollRightDeg - this.tiltNeutral;
        if (Math.abs(d) < 3.5f) {
            this.tiltNeutral += 0.004f * d;
        }
        this.tiltDeg += ((rollRightDeg - this.tiltNeutral) - this.tiltDeg) * 0.45f;
        this.pitchDownDeg = pitchDeg;
    }

    public final void recenterTilt() {
        this.tiltNeutral = Float.NaN;
        this.tiltDeg = 0.0f;
    }

    private final float dodgeX() {
        float full = new float[]{22.0f, 16.0f, 11.0f}[this.tiltSens];
        float m = RangesKt.coerceIn((Math.abs(this.tiltDeg) - 3.5f) / (full - 3.5f), 0.0f, 1.0f) * 0.8f * (this.tiltDeg < 0.0f ? -1.0f : 1.0f) * (this.tiltInv ? -1.0f : 1.0f);
        return Math.abs(m) > Math.abs(this.bodyX) ? m : this.bodyX;
    }

    private final boolean ducking() {
        return this.bodyZ <= -0.28f || this.pitchDownDeg <= -28.0f;
    }

    public final void setBody(float x, float z) {
        this.bodyX = x;
        this.bodyZ = z;
    }

    public final boolean getWallsOn() {
        return this.wallsOn;
    }

    public final void setWallsOn(boolean v) {
        this.wallsOn = v;
        this.sabPrefs.edit().putBoolean("walls", v).apply();
    }

    private final int multAt(int c) {
        if (c < 2) {
            return 1;
        }
        if (c < 6) {
            return 2;
        }
        return c < 14 ? 4 : 8;
    }

    private final float accuracy() {
        if (this.maxSoFar <= 0) {
            return 100.0f;
        }
        return (this.score * 100.0f) / this.maxSoFar;
    }

    private final String rankOf(float pct, boolean fail) {
        if (fail) {
            return "F";
        }
        if (pct >= 90.0f) {
            return "SS";
        }
        if (pct >= 80.0f) {
            return "S";
        }
        if (pct >= 65.0f) {
            return "A";
        }
        if (pct >= 50.0f) {
            return "B";
        }
        if (pct >= 35.0f) {
            return "C";
        }
        return pct >= 20.0f ? "D" : "E";
    }

    public final boolean getStereo() {
        return this.stereo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_stereo_$lambda$0(StormSaberPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.applyVis();
        this$0.refreshLabels();
    }

    public final void setStereo(boolean v) {
        this.stereo = v;
        post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                StormSaberPane._set_stereo_$lambda$0(StormSaberPane.this);
            }
        });
    }

    public final boolean getTwoSabers() {
        return this.twoSabers;
    }

    public final void setTwoSabers(boolean z) {
        this.twoSabers = z;
    }

    public final boolean getFingerSabers() {
        return this.fingerSabers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_fingerSabers_$lambda$1(StormSaberPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.refreshLabels();
    }

    public final void setFingerSabers(boolean v) {
        this.fingerSabers = v;
        this.sabPrefs.edit().putBoolean("finger", v).apply();
        post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                StormSaberPane._set_fingerSabers_$lambda$1(StormSaberPane.this);
            }
        });
    }

    public final boolean getHandleTouch() {
        return this.handleTouch;
    }

    public final void setHandleTouch(boolean z) {
        this.handleTouch = z;
    }

    public final Function0<Unit> getOnQuit() {
        return this.onQuit;
    }

    public final void setOnQuit(Function0<Unit> function0) {
        this.onQuit = function0;
    }

    private final TextView tv(String t, float size, int color) {
        TextView $this$tv_u24lambda_u244 = new TextView(getContext());
        $this$tv_u24lambda_u244.setText(t);
        $this$tv_u24lambda_u244.setTextColor(color);
        $this$tv_u24lambda_u244.setTextSize((this.unit * size) / this.dm.scaledDensity);
        $this$tv_u24lambda_u244.setGravity(17);
        Typeface it = this.face;
        if (it != null) {
            $this$tv_u24lambda_u244.setTypeface(it);
        }
        return $this$tv_u24lambda_u244;
    }

    static /* synthetic */ TextView tv$default(StormSaberPane stormSaberPane, String str, float f, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = -1;
        }
        return stormSaberPane.tv(str, f, i);
    }

    private final TextView btn(String t, boolean primary, final Function0<Unit> onClick) {
        GradientDrawable gradientDrawable;
        TextView $this$btn_u24lambda_u249 = tv$default(this, t, primary ? 0.04f : 0.032f, 0, 4, null);
        $this$btn_u24lambda_u249.setPadding(this.unit / 14, this.unit / 50, this.unit / 14, this.unit / 50);
        $this$btn_u24lambda_u249.setClickable(true);
        if (primary) {
            GradientDrawable $this$btn_u24lambda_u249_u24lambda_u245 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.rgb(25, 84, 145), Color.rgb(30, 135, 255)});
            $this$btn_u24lambda_u249_u24lambda_u245.setCornerRadius(90.0f);
            $this$btn_u24lambda_u249_u24lambda_u245.setStroke(3, Color.argb(220, 186, 218, 255));
            gradientDrawable = $this$btn_u24lambda_u249_u24lambda_u245;
        } else {
            GradientDrawable $this$btn_u24lambda_u249_u24lambda_u246 = new GradientDrawable();
            $this$btn_u24lambda_u249_u24lambda_u246.setColor(Color.argb(210, 13, 28, 44));
            $this$btn_u24lambda_u249_u24lambda_u246.setStroke(3, Color.argb(170, 23, 126, 244));
            $this$btn_u24lambda_u249_u24lambda_u246.setCornerRadius(90.0f);
            gradientDrawable = $this$btn_u24lambda_u249_u24lambda_u246;
        }
        $this$btn_u24lambda_u249.setBackground(gradientDrawable);
        $this$btn_u24lambda_u249.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StormSaberPane.btn$lambda$9$lambda$7(onClick, view);
            }
        });
        LinearLayout.LayoutParams $this$btn_u24lambda_u249_u24lambda_u248 = new LinearLayout.LayoutParams(-2, -2);
        $this$btn_u24lambda_u249_u24lambda_u248.setMargins(this.unit / 70, this.unit / 70, this.unit / 70, this.unit / 70);
        $this$btn_u24lambda_u249.setLayoutParams($this$btn_u24lambda_u249_u24lambda_u248);
        return $this$btn_u24lambda_u249;
    }

    static /* synthetic */ TextView btn$default(StormSaberPane stormSaberPane, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return stormSaberPane.btn(str, z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void btn$lambda$9$lambda$7(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    private final TextView toggle(final String label, final Function0<Boolean> on, final Function1<? super Boolean, Unit> set) {
        final TextView b = btn$default(this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.toggle.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                set.invoke(Boolean.valueOf(!on.invoke().booleanValue()));
            }
        }, 2, null);
        toggle$lambda$11$upd(b, on, label);
        b.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StormSaberPane.toggle$lambda$11$lambda$10(set, on, StormSaberPane.this, b, label, view);
            }
        });
        return b;
    }

    private static final void toggle$lambda$11$upd(TextView $b, Function0<Boolean> function0, String $label) {
        $b.setText((function0.invoke().booleanValue() ? "●  " : "○  ") + $label + (function0.invoke().booleanValue() ? ": LIGADO" : ": DESLIGADO"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggle$lambda$11$lambda$10(Function1 set, Function0 on, StormSaberPane this$0, TextView b, String label, View it) {
        Intrinsics.checkNotNullParameter(set, "$set");
        Intrinsics.checkNotNullParameter(on, "$on");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(b, "$b");
        Intrinsics.checkNotNullParameter(label, "$label");
        set.invoke(Boolean.valueOf(!((Boolean) on.invoke()).booleanValue()));
        toggle$lambda$11$upd(b, on, label);
        this$0.invalidate();
    }

    private final GradientDrawable panelBg() {
        GradientDrawable $this$panelBg_u24lambda_u2412 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(235, 9, 25, 41), Color.argb(235, 4, 10, 16)});
        $this$panelBg_u24lambda_u2412.setStroke(3, Color.argb(200, 23, 126, 244));
        $this$panelBg_u24lambda_u2412.setCornerRadius(44.0f);
        return $this$panelBg_u24lambda_u2412;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final int diffColor(String name) {
        int i;
        int i2;
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strReplace$default = KtDefaults.replace(KtDefaults.replace(lowerCase, " ", "", false, 4, (Object) null), "+", "plus", false, 4, (Object) null);
        int i3 = 255;
        switch (strReplace$default.hashCode()) {
            case -1289163222:
                if (strReplace$default.equals("expert")) {
                    return Color.rgb(244, 67, 54);
                }
                return Color.rgb(168, 85, 247);
            case -1039745817:
                if (strReplace$default.equals("normal")) {
                    i = 150;
                    i2 = 243;
                    i3 = 33;
                    break;
                }
                return Color.rgb(168, 85, 247);
            case -75082044:
                if (strReplace$default.equals("expertplus")) {
                    return Color.rgb(186, 85, 255);
                }
                return Color.rgb(168, 85, 247);
            case 3105794:
                if (strReplace$default.equals("easy")) {
                    i = 175;
                    i2 = 80;
                    i3 = 76;
                    break;
                }
                return Color.rgb(168, 85, 247);
            case 3195115:
                if (strReplace$default.equals("hard")) {
                    i = 152;
                    i2 = 0;
                    break;
                }
                return Color.rgb(168, 85, 247);
            default:
                return Color.rgb(168, 85, 247);
        }
        return Color.rgb(i3, i, i2);
    }

    private final TextView diffChip(String name, boolean selected, final Function0<Unit> onClick) {
        TextView $this$diffChip_u24lambda_u2416 = tv$default(this, KtDefaults.replace(name, "ExpertPlus", "Expert+", false, 4, (Object) null), 0.028f, 0, 4, null);
        int c = diffColor(name);
        $this$diffChip_u24lambda_u2416.setPadding(this.unit / 22, this.unit / 90, this.unit / 22, this.unit / 90);
        $this$diffChip_u24lambda_u2416.setClickable(true);
        $this$diffChip_u24lambda_u2416.setTextColor(selected ? -1 : Color.argb(220, 188, 215, 242));
        GradientDrawable $this$diffChip_u24lambda_u2416_u24lambda_u2413 = new GradientDrawable();
        $this$diffChip_u24lambda_u2416_u24lambda_u2413.setColor(selected ? c : Color.argb(150, 8, 20, 31));
        $this$diffChip_u24lambda_u2416_u24lambda_u2413.setStroke(selected ? 4 : 2, c);
        $this$diffChip_u24lambda_u2416_u24lambda_u2413.setCornerRadius(70.0f);
        $this$diffChip_u24lambda_u2416.setBackground($this$diffChip_u24lambda_u2416_u24lambda_u2413);
        $this$diffChip_u24lambda_u2416.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StormSaberPane.diffChip$lambda$16$lambda$14(onClick, view);
            }
        });
        LinearLayout.LayoutParams $this$diffChip_u24lambda_u2416_u24lambda_u2415 = new LinearLayout.LayoutParams(-2, -2);
        $this$diffChip_u24lambda_u2416_u24lambda_u2415.setMargins(this.unit / 110, this.unit / 90, this.unit / 110, this.unit / 90);
        $this$diffChip_u24lambda_u2416.setLayoutParams($this$diffChip_u24lambda_u2416_u24lambda_u2415);
        return $this$diffChip_u24lambda_u2416;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void diffChip$lambda$16$lambda$14(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    private static final TextView _init_$chip(StormSaberPane this$0, String t, final Function0<Unit> function0) {
        TextView $this$chip_u24lambda_u2419 = tv$default(this$0, t, 0.028f, 0, 4, null);
        $this$chip_u24lambda_u2419.setPadding(26, 12, 26, 12);
        $this$chip_u24lambda_u2419.setClickable(true);
        GradientDrawable $this$chip_u24lambda_u2419_u24lambda_u2417 = new GradientDrawable();
        $this$chip_u24lambda_u2419_u24lambda_u2417.setColor(Color.argb(190, 11, 25, 39));
        $this$chip_u24lambda_u2419_u24lambda_u2417.setStroke(2, this$0.PURPLE);
        $this$chip_u24lambda_u2419_u24lambda_u2417.setCornerRadius(40.0f);
        $this$chip_u24lambda_u2419.setBackground($this$chip_u24lambda_u2419_u24lambda_u2417);
        $this$chip_u24lambda_u2419.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StormSaberPane.chip$lambda$19$lambda$18(function0, view);
            }
        });
        return $this$chip_u24lambda_u2419;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chip$lambda$19$lambda$18(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshLabels() {
        String v = this.stereo ? "Visão: ESTÉREO SBS" : "Visão: MONO";
        String sb = "Sabres: " + (this.twoSabers ? "2" : "1");
        this.btnView.setText(v);
        this.btnSabers.setText(sb);
        TextView textView = this.btnTitleView;
        if (textView != null) {
            textView.setText(v);
        }
        TextView textView2 = this.btnTitleSabers;
        if (textView2 == null) {
            return;
        }
        textView2.setText(sb);
    }

    private final void applyVis() {
        int i;
        LinearLayout linearLayout = this.menu;
        int i2 = 4;
        if (this.menuShown) {
            i = this.stereo ? 4 : 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        this.hud.setVisibility(this.stereo ? 4 : 0);
        this.btnView.setVisibility(this.stereo ? 8 : 0);
        this.btnSabers.setVisibility(this.stereo ? 8 : 0);
        TextView textView = this.btnMenu;
        if (!this.stereo) {
            i2 = 0;
        } else if (this.st != St.PLAY) {
            i2 = 8;
        }
        textView.setVisibility(i2);
    }

    private final void clearMenu() {
        this.menu.removeAllViews();
        this.menuShown = true;
        applyVis();
    }

    private final LinearLayout hRow(View... v) {
        LinearLayout $this$hRow_u24lambda_u2426 = new LinearLayout(getContext());
        $this$hRow_u24lambda_u2426.setOrientation(0);
        $this$hRow_u24lambda_u2426.setGravity(17);
        for (View x : v) {
            $this$hRow_u24lambda_u2426.addView(x);
        }
        return $this$hRow_u24lambda_u2426;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTitle() {
        this.st = St.TITLE;
        this.status = "";
        stopPreview();
        stopGameAudio();
        clearMenu();
        try {
            LinearLayout linearLayout = this.menu;
            ImageView $this$showTitle_u24lambda_u2427 = new ImageView(getContext());
            $this$showTitle_u24lambda_u2427.setImageBitmap(coverBitmap());
            $this$showTitle_u24lambda_u2427.setAdjustViewBounds(true);
            linearLayout.addView($this$showTitle_u24lambda_u2427, new LinearLayout.LayoutParams((int) (this.unit * 0.95f), -2));
        } catch (Throwable th) {
            this.menu.addView(tv("STORMSABER", 0.08f, this.PURPLE));
        }
        LinearLayout linearLayout2 = this.menu;
        TextView $this$showTitle_u24lambda_u2428 = tv("Corte os blocos no ritmo da música", 0.026f, Color.argb(200, 172, 213, 255));
        $this$showTitle_u24lambda_u2428.setPadding(0, 0, 0, this.unit / 40);
        linearLayout2.addView($this$showTitle_u24lambda_u2428);
        int def = this.appPrefs.getSaberStart();
        if (this.inRoom) {
            this.menu.addView(btn("▶   Jogar", true, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showTitle.3
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    StormSaberPane.this.showSongs();
                }
            }));
        } else {
            final boolean vrFirst = def != 2;
            this.menu.addView(btn((vrFirst ? "🥽   Jogar em VR" : "📱   Jogar em tela cheia (sem VR)") + (def != 0 ? "   · padrão" : ""), true, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showTitle.4
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    StormSaberPane.this.play(vrFirst);
                }
            }));
            this.menu.addView(btn$default(this, vrFirst ? "📱   Jogar em tela cheia (sem VR)" : "🥽   Jogar em VR", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showTitle.5
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    StormSaberPane.this.play(!vrFirst);
                }
            }, 2, null));
        }
        this.menu.addView(hRow(btn$default(this, "⚙   Opções", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showTitle.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showOptions();
            }
        }, 2, null), btn$default(this, "＋  Importar músicas", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showTitle.7
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showImport();
            }
        }, 2, null)));
        this.menu.addView(btn$default(this, "🌐   Baixar músicas — BeatSaver.com", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showTitle.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.openBeatSaver();
            }
        }, 2, null));
        if (this.onQuit != null) {
            this.menu.addView(btn$default(this, "Sair", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showTitle.9
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function0<Unit> onQuit = StormSaberPane.this.getOnQuit();
                    if (onQuit != null) {
                        onQuit.invoke();
                    }
                }
            }, 2, null));
        }
    }

    private final Bitmap coverBitmap() {
        try {
            Bitmap b;
            Bitmap it = this.cover;
            if (it != null) {
                return it;
            }
            try {
                b = BitmapFactory.decodeStream(getContext().getAssets().open("stormsaber/cover.png"));
            } catch (Throwable th) {
                b = BitmapFactory.decodeStream(getContext().getAssets().open("opensaber/Title.png"));
            }
            this.cover = b;
            Intrinsics.checkNotNull(b);
            return b;
        } catch (java.io.IOException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openBeatSaver() {
        try {
            getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://beatsaver.com")).addFlags(268435456));
        } catch (Throwable th) {
            this.status = "Não consegui abrir o navegador.";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void play(boolean vr) {
        setStereo(vr);
        refreshLabels();
        applyVis();
        showSongs();
    }

    private final void tickFps() {
        this.fpsFrames++;
        long now = SystemClock.uptimeMillis();
        if (this.fpsT == 0) {
            this.fpsT = now;
        }
        if (now - this.fpsT >= 1000) {
            this.fpsVal = this.fpsFrames;
            this.fpsFrames = 0;
            this.fpsT = now;
            this.fpsShow = this.appPrefs.getShowFps();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showImport() {
        this.st = St.OPTIONS;
        clearMenu();
        this.menu.addView(tv("Importar músicas", 0.046f, this.PURPLE));
        LinearLayout linearLayout = this.menu;
        TextView $this$showImport_u24lambda_u2430 = tv$default(this, "Escolha o arquivo .zip da música (pode marcar vários)\nou uma pasta com a música. Elas entram na lista na hora.", 0.026f, 0, 4, null);
        $this$showImport_u24lambda_u2430.setPadding(0, this.unit / 60, 0, this.unit / 60);
        linearLayout.addView($this$showImport_u24lambda_u2430);
        if (this.importMsg.length() > 0) {
            LinearLayout linearLayout2 = this.menu;
            TextView $this$showImport_u24lambda_u2431 = tv(this.importMsg, 0.028f, Color.rgb(255, 214, 90));
            $this$showImport_u24lambda_u2431.setPadding(0, 0, 0, this.unit / 60);
            linearLayout2.addView($this$showImport_u24lambda_u2431);
        }
        this.menu.addView(btn("🌐   Abrir BeatSaver.com (baixar músicas)", true, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showImport.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.openBeatSaver();
            }
        }));
        this.menu.addView(btn$default(this, "📦   Importar arquivo(s) .zip", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showImport.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (StormSaberPane.this.getOnImport() == null) {
                    StormSaberPane.this.importMsg = "Neste modo, coloque os .zip em Android/data/com.watervr.app/files/Playlists/";
                    return;
                }
                Function1<Boolean, Unit> onImport = StormSaberPane.this.getOnImport();
                if (onImport != null) {
                    onImport.invoke(false);
                }
            }
        }, 2, null));
        this.menu.addView(btn$default(this, "📁   Importar pasta", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showImport.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (StormSaberPane.this.getOnImport() == null) {
                    StormSaberPane.this.importMsg = "Neste modo, coloque as pastas em Android/data/com.watervr.app/files/Playlists/";
                    return;
                }
                Function1<Boolean, Unit> onImport = StormSaberPane.this.getOnImport();
                if (onImport != null) {
                    onImport.invoke(true);
                }
            }
        }, 2, null));
        this.menu.addView(btn$default(this, "‹  Voltar", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showImport.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.importMsg = "";
                StormSaberPane.this.showTitle();
            }
        }, 2, null));
    }

    public final void importUris(final List<? extends Uri> uris, final boolean folder) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (uris.isEmpty()) {
            return;
        }
        this.importMsg = "Importando " + uris.size() + " item(ns)...";
        this.status = this.importMsg;
        if (this.st == St.OPTIONS) {
            showImport();
        }
        final Context appCtx = getContext().getApplicationContext();
        new Thread(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                StormSaberPane.importUris$lambda$34(uris, folder, appCtx, StormSaberPane.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void importUris$lambda$34(List uris, boolean $folder, Context $appCtx, final StormSaberPane this$0) {
        List<SongLibrary.Song> listEmptyListValor;
        List<String> listEmptyList2;
        Intrinsics.checkNotNullParameter(uris, "$uris");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final ArrayList names = new ArrayList();
        final Ref.IntRef bad = new Ref.IntRef();
        Iterator it = uris.iterator();
        while (it.hasNext()) {
            Uri u = (Uri) it.next();
            try {
                Intrinsics.checkNotNull($appCtx);
                listEmptyList2 = $folder ? SongLibrary.INSTANCE.importTree($appCtx, u) : SongLibrary.INSTANCE.importZip($appCtx, u);
            } catch (Throwable th) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            if (listEmptyList2.isEmpty()) {
                bad.element++;
            } else {
                names.addAll(listEmptyList2);
            }
        }
        try {
            SongLibrary songLibrary3 = SongLibrary.INSTANCE;
            Intrinsics.checkNotNull($appCtx);
            listEmptyListValor = songLibrary3.scan($appCtx);
        } catch (Throwable th2) {
            listEmptyListValor = CollectionsKt.emptyList();
        }
        final List<SongLibrary.Song> listEmptyList = listEmptyListValor;
        this$0.post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                StormSaberPane.importUris$lambda$34$lambda$33(this$0, listEmptyList, names, bad);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void importUris$lambda$34$lambda$33(StormSaberPane this$0, List list, ArrayList names, Ref.IntRef bad) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(list, "$list");
        Intrinsics.checkNotNullParameter(names, "$names");
        Intrinsics.checkNotNullParameter(bad, "$bad");
        this$0.songs = list;
        int i = -1;
        if (!names.isEmpty()) {
            int index$iv = 0;
            for (Object item$iv : list) {
                SongLibrary.Song it = (SongLibrary.Song) item$iv;
                if (Intrinsics.areEqual(it.getName(), CollectionsKt.last((List) names)) || Intrinsics.areEqual(it.getDir().getName(), CollectionsKt.last((List) names))) {
                    i = index$iv;
                    break;
                }
                index$iv++;
            }
        }
        int idx = i;
        if (idx >= 0) {
            this$0.songIdx = idx;
            this$0.diffIdx = 0;
        }
        this$0.importMsg = (!names.isEmpty() ? "✔ " + names.size() + " música(s) importada(s)" : "Nenhuma música válida encontrada") + (bad.element > 0 ? " · " + bad.element + " item(ns) com erro" : "");
        this$0.status = this$0.importMsg;
        if (this$0.st == St.OPTIONS || this$0.st == St.TITLE) {
            if (!(true ^ names.isEmpty())) {
                this$0.showImport();
                return;
            }
        } else if (this$0.st != St.SONGS) {
            return;
        }
        this$0.showSongs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOptions() {
        boolean hasGyro;
        this.st = St.OPTIONS;
        clearMenu();
        this.menu.addView(tv("Opções", 0.046f, this.PURPLE));
        this.btnTitleView = btn$default(this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.setStereo(!StormSaberPane.this.getStereo());
                StormSaberPane.this.refreshLabels();
            }
        }, 2, null);
        this.menu.addView(this.btnTitleView);
        this.btnTitleSabers = btn$default(this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.setTwoSabers(!StormSaberPane.this.getTwoSabers());
                StormSaberPane.this.refreshLabels();
            }
        }, 2, null);
        this.menu.addView(this.btnTitleSabers);
        refreshLabels();
        this.menu.addView(hRow(toggle("Dedos como sabres", new Function0<Boolean>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(StormSaberPane.this.getFingerSabers());
            }
        }, new Function1<Boolean, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                StormSaberPane.this.setFingerSabers(it);
            }
        }), toggle("Paredes", new Function0<Boolean>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(StormSaberPane.this.getWallsOn());
            }
        }, new Function1<Boolean, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                StormSaberPane.this.setWallsOn(it);
            }
        })));
        this.menu.addView(hRow(toggle("Modo RA", new Function0<Boolean>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(StormSaberPane.this.getArMode());
            }
        }, new Function1<Boolean, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.8
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                StormSaberPane.this.setArMode(it);
            }
        }), toggle("Mãos (câmera)", new Function0<Boolean>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(StormSaberPane.this.appPrefs.getSaberHands());
            }
        }, new Function1<Boolean, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.10
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                StormSaberPane.this.appPrefs.setSaberHands(it);
                Function0<Unit> onCameraConfig = StormSaberPane.this.getOnCameraConfig();
                if (onCameraConfig != null) {
                    onCameraConfig.invoke();
                }
            }
        })));
        try {
            Object systemService = getContext().getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            SensorManager it = (SensorManager) systemService;
            hasGyro = (it.getDefaultSensor(15) == null && it.getDefaultSensor(11) == null) ? false : true;
        } catch (Throwable th) {
            hasGyro = false;
        }
        if (hasGyro) {
            this.menu.addView(toggle("Giroscópio (olhar em volta)", new Function0<Boolean>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.11
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(StormSaberPane.this.appPrefs.getSaberGyro());
                }
            }, new Function1<Boolean, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean it2) {
                    StormSaberPane.this.appPrefs.setSaberGyro(it2);
                }
            }));
        } else {
            LinearLayout linearLayout = this.menu;
            TextView $this$showOptions_u24lambda_u2436 = tv("Este celular não tem sensor de rotação: o StormSaber roda sem giroscópio (cena fixa).", 0.022f, Color.argb(220, 255, 200, 120));
            $this$showOptions_u24lambda_u2436.setPadding(0, 0, 0, this.unit / 60);
            linearLayout.addView($this$showOptions_u24lambda_u2436);
        }
        this.menu.addView(toggle("Inclinação: inverter o lado", new Function0<Boolean>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.14
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(StormSaberPane.this.tiltInv);
            }
        }, new Function1<Boolean, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.15
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it2) {
                StormSaberPane.this.tiltInv = it2;
                StormSaberPane.this.appPrefs.setSaberTiltInvert(it2);
            }
        }));
        TextView bSens = btn$default(this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane$showOptions$bSens$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.tiltSens = (StormSaberPane.this.tiltSens + 1) % 3;
                StormSaberPane.this.appPrefs.setSaberTiltSens(StormSaberPane.this.tiltSens);
                StormSaberPane.this.showOptions();
            }
        }, 2, null);
        bSens.setText("Inclinação da cabeça: sensibilidade " + new String[]{"baixa", "média", "alta"}[this.tiltSens]);
        this.menu.addView(bSens);
        TextView bStart = btn$default(this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane$showOptions$bStart$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.appPrefs.setSaberStart((StormSaberPane.this.appPrefs.getSaberStart() + 1) % 3);
                StormSaberPane.this.showOptions();
            }
        }, 2, null);
        bStart.setText("Ao abrir: " + new String[]{"perguntar (VR ou tela cheia)", "VR", "tela cheia (sem VR)"}[this.appPrefs.getSaberStart()]);
        this.menu.addView(bStart);
        LinearLayout linearLayout2 = this.menu;
        TextView $this$showOptions_u24lambda_u2437 = tv("Desvio das paredes: incline a cabeça para os lados · olhe para baixo para abaixar\nModo RA: a câmera mostra o mundo real e os blocos vêm até você · Mãos: seus dedos viram os sabres (usa a câmera)", 0.02f, Color.argb(190, 210, 190, ExternalAppSession.DPI));
        $this$showOptions_u24lambda_u2437.setPadding(0, 0, 0, this.unit / 70);
        linearLayout2.addView($this$showOptions_u24lambda_u2437);
        this.menu.addView(hRow(btn$default(this, "Ajustar sabres", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.17
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showAdjust();
            }
        }, 2, null), btn$default(this, "＋  Importar músicas", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.18
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showImport();
            }
        }, 2, null)));
        this.menu.addView(btn$default(this, "‹  Voltar", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showOptions.19
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showTitle();
            }
        }, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAdjust() {
        clearMenu();
        this.menu.addView(tv("Ajustar sabres", 0.045f, this.PURPLE));
        showAdjust$row$default(this, "Comprimento", new Function0<Float>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(StormSaberPane.this.SABER_LEN);
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                StormSaberPane.this.SABER_LEN = RangesKt.coerceIn(it, 0.8f, 3.0f);
            }
        }, 0.1f, null, 32, null);
        showAdjust$row$default(this, "Afastamento lateral", new Function0<Float>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(StormSaberPane.this.HAND_X);
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                StormSaberPane.this.HAND_X = RangesKt.coerceIn(it, 0.05f, 0.7f);
            }
        }, 0.03f, null, 32, null);
        showAdjust$row$default(this, "Altura da mão", new Function0<Float>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(StormSaberPane.this.HAND_Z);
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                StormSaberPane.this.HAND_Z = RangesKt.coerceIn(it, -0.9f, 0.3f);
            }
        }, 0.05f, null, 32, null);
        showAdjust$row$default(this, "Distância da mão", new Function0<Float>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(StormSaberPane.this.HAND_D);
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.8
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                StormSaberPane.this.HAND_D = RangesKt.coerceIn(it, 0.1f, 1.2f);
            }
        }, 0.05f, null, 32, null);
        showAdjust$row(this, "Alcance (ângulo ×)", new Function0<Float>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(StormSaberPane.this.AIM_GAIN);
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.10
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                StormSaberPane.this.AIM_GAIN = RangesKt.coerceIn(it, 1.0f, 3.0f);
            }
        }, 0.1f, " ×");
        this.menu.addView(hRow(btn$default(this, "Restaurar", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.11
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.HAND_D = 0.3f;
                StormSaberPane.this.SABER_LEN = 1.8f;
                StormSaberPane.this.HAND_X = 0.22f;
                StormSaberPane.this.HAND_Z = -0.3f;
                StormSaberPane.this.AIM_GAIN = 1.7f;
                StormSaberPane.this.saveSaberPrefs();
                StormSaberPane.this.showAdjust();
            }
        }, 2, null), btn$default(this, "‹  Voltar", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showAdjust.12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showOptions();
            }
        }, 2, null)));
    }

    static /* synthetic */ void showAdjust$row$default(StormSaberPane stormSaberPane, String str, Function0 function0, Function1 function1, float f, String str2, int i, Object obj) {
        if ((i & 32) != 0) {
            str2 = " m";
        }
        showAdjust$row(stormSaberPane, str, function0, function1, f, str2);
    }

    private static final void showAdjust$row(final StormSaberPane this$0, final String name, final Function0<Float> function0, final Function1<? super Float, Unit> function1, final float step, final String unit2) {
        final TextView lbl = tv$default(this$0, "", 0.027f, 0, 4, null);
        showAdjust$row$upd$38(lbl, name, function0, unit2);
        LinearLayout $this$showAdjust_u24row_u24lambda_u2439 = new LinearLayout(this$0.getContext());
        $this$showAdjust_u24row_u24lambda_u2439.setOrientation(0);
        $this$showAdjust_u24row_u24lambda_u2439.setGravity(17);
        $this$showAdjust_u24row_u24lambda_u2439.addView(btn$default(this$0, "−", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane$showAdjust$row$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                function1.invoke(Float.valueOf(function0.invoke().floatValue() - step));
                this$0.saveSaberPrefs();
                StormSaberPane.showAdjust$row$upd$38(lbl, name, function0, unit2);
            }
        }, 2, null));
        $this$showAdjust_u24row_u24lambda_u2439.addView(lbl, new LinearLayout.LayoutParams((this$0.unit * 6) / 10, -2));
        $this$showAdjust_u24row_u24lambda_u2439.addView(btn$default(this$0, "+", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane$showAdjust$row$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                function1.invoke(Float.valueOf(function0.invoke().floatValue() + step));
                this$0.saveSaberPrefs();
                StormSaberPane.showAdjust$row$upd$38(lbl, name, function0, unit2);
            }
        }, 2, null));
        this$0.menu.addView($this$showAdjust_u24row_u24lambda_u2439);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdjust$row$upd$38(TextView lbl, String $name, Function0<Float> function0, String $unit2) {
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{function0.invoke()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        lbl.setText($name + ": " + str + $unit2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSongs() {
        this.st = St.SONGS;
        stopGameAudio();
        clearMenu();
        if (this.songs.isEmpty()) {
            this.menu.addView(tv("Nenhuma música encontrada", 0.045f, this.PURPLE));
            this.menu.addView(btn("🌐   Baixar músicas — BeatSaver.com", true, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showSongs.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    StormSaberPane.this.openBeatSaver();
                }
            }));
            LinearLayout linearLayout = this.menu;
            TextView $this$showSongs_u24lambda_u2440 = tv$default(this, "Baixe músicas do BeatSaver / BeastSaber e coloque (pasta ou .zip) em:\nAndroid/data/com.watervr.app/files/Playlists/", 0.026f, 0, 4, null);
            $this$showSongs_u24lambda_u2440.setPadding(0, this.unit / 40, 0, this.unit / 40);
            linearLayout.addView($this$showSongs_u24lambda_u2440);
            this.menu.addView(btn("＋  Importar músicas", true, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showSongs.3
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    StormSaberPane.this.showImport();
                }
            }));
            this.menu.addView(hRow(btn$default(this, "Atualizar lista", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showSongs.4
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    List<SongLibrary.Song> listEmptyList;
                    StormSaberPane stormSaberPane = StormSaberPane.this;
                    try {
                        SongLibrary songLibrary = SongLibrary.INSTANCE;
                        Context context = StormSaberPane.this.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        listEmptyList = songLibrary.scan(context);
                    } catch (Throwable th) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    stormSaberPane.songs = listEmptyList;
                    StormSaberPane.this.showSongs();
                }
            }, 2, null), btn$default(this, "‹  Voltar", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showSongs.5
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    StormSaberPane.this.showTitle();
                }
            }, 2, null)));
            return;
        }
        this.songIdx = RangesKt.coerceIn(this.songIdx, 0, this.songs.size() - 1);
        final SongLibrary.Song s = this.songs.get(this.songIdx);
        this.curSong = s;
        this.diffIdx = RangesKt.coerceIn(this.diffIdx, 0, s.getDiffs().size() - 1);
        this.menu.addView(tv("ESCOLHA A MÚSICA", 0.024f, Color.argb(210, 131, 189, 248)));
        ImageView $this$showSongs_u24lambda_u2442 = new ImageView(getContext());
        $this$showSongs_u24lambda_u2442.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GradientDrawable $this$showSongs_u24lambda_u2442_u24lambda_u2441 = new GradientDrawable();
        $this$showSongs_u24lambda_u2442_u24lambda_u2441.setColor(Color.rgb(11, 25, 39));
        $this$showSongs_u24lambda_u2442_u24lambda_u2441.setStroke(4, Color.argb(220, 23, 126, 244));
        $this$showSongs_u24lambda_u2442_u24lambda_u2441.setCornerRadius(28.0f);
        $this$showSongs_u24lambda_u2442.setBackground($this$showSongs_u24lambda_u2442_u24lambda_u2441);
        $this$showSongs_u24lambda_u2442.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        $this$showSongs_u24lambda_u2442.setClipToOutline(true);
        File f = s.getCover();
        if (f != null) {
            try {
                BitmapFactory.Options o = new BitmapFactory.Options();
                o.inSampleSize = 4;
                $this$showSongs_u24lambda_u2442.setImageBitmap(BitmapFactory.decodeFile(f.getPath(), o));
            } catch (Throwable th) {
            }
        }
        int side = (int) (this.unit * 0.3f);
        TextView $this$showSongs_u24lambda_u2445 = btn$default(this, "◀", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane$showSongs$prev$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.songIdx = ((StormSaberPane.this.songIdx - 1) + StormSaberPane.this.songs.size()) % StormSaberPane.this.songs.size();
                StormSaberPane.this.diffIdx = 0;
                StormSaberPane.this.showSongs();
            }
        }, 2, null);
        $this$showSongs_u24lambda_u2445.setPadding(this.unit / 24, this.unit / 14, this.unit / 24, this.unit / 14);
        TextView $this$showSongs_u24lambda_u2446 = btn$default(this, "▶", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane$showSongs$next$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.songIdx = (StormSaberPane.this.songIdx + 1) % StormSaberPane.this.songs.size();
                StormSaberPane.this.diffIdx = 0;
                StormSaberPane.this.showSongs();
            }
        }, 2, null);
        $this$showSongs_u24lambda_u2446.setPadding(this.unit / 24, this.unit / 14, this.unit / 24, this.unit / 14);
        LinearLayout $this$showSongs_u24lambda_u2447 = new LinearLayout(getContext());
        $this$showSongs_u24lambda_u2447.setOrientation(0);
        $this$showSongs_u24lambda_u2447.setGravity(16);
        $this$showSongs_u24lambda_u2447.addView($this$showSongs_u24lambda_u2445);
        LinearLayout.LayoutParams $this$showSongs_u24lambda_u2448 = new LinearLayout.LayoutParams(side, side);
        $this$showSongs_u24lambda_u2448.setMargins(this.unit / 40, this.unit / 60, this.unit / 40, this.unit / 60);
        Unit unit = Unit.INSTANCE;
        $this$showSongs_u24lambda_u2447.addView($this$showSongs_u24lambda_u2442, $this$showSongs_u24lambda_u2448);
        $this$showSongs_u24lambda_u2447.addView($this$showSongs_u24lambda_u2446);
        this.menu.addView($this$showSongs_u24lambda_u2447);
        LinearLayout linearLayout2 = this.menu;
        TextView $this$showSongs_u24lambda_u2449 = tv(s.getName(), 0.046f, -1);
        $this$showSongs_u24lambda_u2449.setMaxWidth((int) (this.unit * 0.95f));
        $this$showSongs_u24lambda_u2449.setMaxLines(2);
        $this$showSongs_u24lambda_u2449.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout2.addView($this$showSongs_u24lambda_u2449);
        LinearLayout linearLayout3 = this.menu;
        TextView $this$showSongs_u24lambda_u2450 = tv(s.getArtist(), 0.028f, this.PURPLE);
        $this$showSongs_u24lambda_u2450.setMaxWidth((int) (this.unit * 0.95f));
        $this$showSongs_u24lambda_u2450.setMaxLines(1);
        $this$showSongs_u24lambda_u2450.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout3.addView($this$showSongs_u24lambda_u2450);
        LinearLayout linearLayout4 = this.menu;
        TextView $this$showSongs_u24lambda_u2451 = tv("♪ " + ((int) s.getBpm()) + " BPM    ·    " + (this.songIdx + 1) + " / " + this.songs.size(), 0.024f, Color.argb(210, 172, 213, 255));
        $this$showSongs_u24lambda_u2451.setPadding(0, this.unit / 90, 0, this.unit / 90);
        linearLayout4.addView($this$showSongs_u24lambda_u2451);
        LinearLayout $this$showSongs_u24lambda_u2452 = new LinearLayout(getContext());
        $this$showSongs_u24lambda_u2452.setOrientation(0);
        $this$showSongs_u24lambda_u2452.setGravity(17);
        int i = 0;
        for (SongLibrary.Diff d : s.getDiffs()) {
            final int k = i;
            i++;
            $this$showSongs_u24lambda_u2452.addView(diffChip(d.getName(), k == this.diffIdx, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showSongs.11
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    StormSaberPane.this.diffIdx = k;
                    StormSaberPane.this.showSongs();
                }
            }));
        }
        this.menu.addView($this$showSongs_u24lambda_u2452);
        this.menu.addView(hRow(btn("▶   Jogar", true, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showSongs.12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.startGame(s, s.getDiffs().get(RangesKt.coerceIn(StormSaberPane.this.diffIdx, 0, s.getDiffs().size() - 1)));
            }
        }), btn$default(this, "＋  Importar", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showSongs.13
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showImport();
            }
        }, 2, null), btn$default(this, "‹  Voltar", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showSongs.14
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showTitle();
            }
        }, 2, null)));
        previewSong(s);
    }

    private final void showResult(boolean fail) {
        String name;
        String name2;
        this.st = St.RESULT;
        this.resultShown = true;
        stopGameAudio();
        clearMenu();
        int total = RangesKt.coerceAtLeast(this.maxTotal, 1);
        float pct = fail ? accuracy() : (this.score * 100.0f) / total;
        String rank = rankOf(pct, fail);
        this.menu.addView(tv(fail ? "VOCÊ PERDEU" : "MÚSICA CONCLUÍDA", 0.04f, fail ? Color.rgb(255, 90, 100) : this.PURPLE));
        LinearLayout linearLayout = this.menu;
        SongLibrary.Song song = this.curSong;
        if (song == null || (name = song.getName()) == null) {
            name = "";
        }
        SongLibrary.Diff diff = this.curDiff;
        TextView $this$showResult_u24lambda_u2453 = tv(name + "  ·  " + KtDefaults.replace((diff == null || (name2 = diff.getName()) == null) ? "" : name2, "ExpertPlus", "Expert+", false, 4, (Object) null), 0.024f, Color.argb(210, 172, 213, 255));
        $this$showResult_u24lambda_u2453.setMaxWidth((int) (this.unit * 0.95f));
        $this$showResult_u24lambda_u2453.setMaxLines(1);
        $this$showResult_u24lambda_u2453.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView($this$showResult_u24lambda_u2453);
        LinearLayout linearLayout2 = this.menu;
        TextView $this$showResult_u24lambda_u2454 = tv(rank, 0.15f, fail ? Color.rgb(255, 90, 100) : Color.rgb(255, 214, 90));
        $this$showResult_u24lambda_u2454.setShadowLayer(14.0f, 0.0f, 0.0f, Color.argb(200, 255, 190, 60));
        linearLayout2.addView($this$showResult_u24lambda_u2454);
        LinearLayout linearLayout3 = this.menu;
        String str = String.format("%,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.score)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        linearLayout3.addView(showResult$stat$default(this, "Pontuação", KtDefaults.replace(str, ',', '.', false, 4, (Object) null), 0, 8, null));
        LinearLayout linearLayout4 = this.menu;
        String str2 = String.format("%.1f %%", Arrays.copyOf(new Object[]{Float.valueOf(pct)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        linearLayout4.addView(showResult$stat(this, "Precisão", str2, Color.rgb(255, 214, 90)));
        this.menu.addView(showResult$stat(this, "Acertos", this.hits + " / " + this.totalNotes, Color.rgb(120, 230, 140)));
        this.menu.addView(showResult$stat(this, "Erros", String.valueOf(this.misses), this.misses == 0 ? Color.rgb(120, 230, 140) : Color.rgb(255, 110, 120)));
        this.menu.addView(showResult$stat$default(this, "Melhor combo", String.valueOf(this.maxCombo), 0, 8, null));
        if (!this.walls.isEmpty()) {
            this.menu.addView(showResult$stat(this, "Paredes batidas", String.valueOf(this.wallHits), this.wallHits == 0 ? Color.rgb(120, 230, 140) : Color.rgb(255, 150, 40)));
        }
        if (fail) {
            this.menu.addView(showResult$stat(this, "Notas restantes", String.valueOf(RangesKt.coerceAtLeast(this.totalNotes - this.processed, 0)), Color.argb(200, 172, 213, 255)));
        }
        this.menu.addView(hRow(btn("↻   Tentar de novo", true, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showResult.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SongLibrary.Song a = StormSaberPane.this.curSong;
                SongLibrary.Diff d = StormSaberPane.this.curDiff;
                if (a == null || d == null) {
                    StormSaberPane.this.showSongs();
                } else {
                    StormSaberPane.this.startGame(a, d);
                }
            }
        }), btn$default(this, "Músicas", false, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.StormSaberPane.showResult.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                StormSaberPane.this.showSongs();
            }
        }, 2, null)));
    }

    private static final LinearLayout showResult$stat(StormSaberPane this$0, String k, String v, int c) {
        LinearLayout $this$showResult_u24stat_u24lambda_u2457 = new LinearLayout(this$0.getContext());
        $this$showResult_u24stat_u24lambda_u2457.setOrientation(0);
        TextView $this$showResult_u24stat_u24lambda_u2457_u24lambda_u2455 = this$0.tv(k, 0.026f, Color.argb(210, 200, 180, ExternalAppSession.DPI));
        $this$showResult_u24stat_u24lambda_u2457_u24lambda_u2455.setGravity(8388611);
        $this$showResult_u24stat_u24lambda_u2457.addView($this$showResult_u24stat_u24lambda_u2457_u24lambda_u2455, new LinearLayout.LayoutParams((int) (this$0.unit * 0.48f), -2));
        TextView $this$showResult_u24stat_u24lambda_u2457_u24lambda_u2456 = this$0.tv(v, 0.03f, c);
        $this$showResult_u24stat_u24lambda_u2457_u24lambda_u2456.setGravity(8388613);
        $this$showResult_u24stat_u24lambda_u2457.addView($this$showResult_u24stat_u24lambda_u2457_u24lambda_u2456, new LinearLayout.LayoutParams((int) (this$0.unit * 0.42f), -2));
        return $this$showResult_u24stat_u24lambda_u2457;
    }

    static /* synthetic */ LinearLayout showResult$stat$default(StormSaberPane stormSaberPane, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = -1;
        }
        return showResult$stat(stormSaberPane, str, str2, i);
    }

    public final void stopEverything() {
        try {
            stopPreview();
            showTitle();
        } catch (Throwable th) {
        }
    }

    private final void stopPreview() {
        try {
            MediaPlayer mediaPlayer = this.preview;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
        }
        this.preview = null;
    }

    private final void stopGameAudio() {
        try {
            MediaPlayer mediaPlayer = this.game;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
        }
        this.game = null;
        this.audioReady = false;
        this.audioStarted = false;
    }

    private final void previewSong(SongLibrary.Song s) {
        stopPreview();
        File f = s.getAudio();
        if (f == null) {
            return;
        }
        try {
            MediaPlayer $this$previewSong_u24lambda_u2459 = new MediaPlayer();
            $this$previewSong_u24lambda_u2459.setDataSource(f.getPath());
            $this$previewSong_u24lambda_u2459.setVolume(0.6f, 0.6f);
            $this$previewSong_u24lambda_u2459.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda7
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    StormSaberPane.previewSong$lambda$59$lambda$58(mediaPlayer);
                }
            });
            $this$previewSong_u24lambda_u2459.prepareAsync();
            this.preview = $this$previewSong_u24lambda_u2459;
        } catch (Throwable th) {
            stopPreview();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void previewSong$lambda$59$lambda$58(MediaPlayer m) {
        try {
            if (m.getDuration() > 45000) {
                m.seekTo(40000);
            }
            m.start();
        } catch (Throwable th) {
        }
    }

    private final List<SongLibrary.Note> fixNotes(List<SongLibrary.Note> src) {
        ArrayList out = new ArrayList(src.size());
        SongLibrary.Note[] last = new SongLibrary.Note[2];
        List<SongLibrary.Note> $this$sortedBy$iv = src;
        for (SongLibrary.Note n : (List<SongLibrary.Note>) CollectionsKt.sortedWith((Iterable<SongLibrary.Note>) $this$sortedBy$iv, new Comparator() { // from class: com.stormvr.app.vrroom.StormSaberPane$fixNotes$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                SongLibrary.Note it = (SongLibrary.Note) t;
                SongLibrary.Note it2 = (SongLibrary.Note) t2;
                return ComparisonsKt.compareValues(Float.valueOf(it.getT()), Float.valueOf(it2.getT()));
            }
        })) {
            int c = RangesKt.coerceIn(n.getColor(), 0, 1);
            SongLibrary.Note p = last[c];
            if (p != null) {
                float dx = this.lanes[RangesKt.coerceIn(n.getLane(), 0, 3)] - this.lanes[RangesKt.coerceIn(p.getLane(), 0, 3)];
                float dz = this.layers[RangesKt.coerceIn(n.getLayer(), 0, 2)] - this.layers[RangesKt.coerceIn(p.getLayer(), 0, 2)];
                float dist = (float) Math.hypot(dx, dz);
                float need = dist < 0.01f ? 0.07f : (dist / 5.0f) + 0.09f;
                if (n.getT() - p.getT() < need) {
                    continue;
                }
            }
            out.add(n);
            last[c] = n;
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startGame(SongLibrary.Song s, SongLibrary.Diff d) {
        List<SongLibrary.Note> listEmptyList;
        List<SongLibrary.Wall> listEmptyList2;
        stopPreview();
        stopGameAudio();
        try {
            listEmptyList = SongLibrary.INSTANCE.notes(s, d);
        } catch (Throwable th) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            showSongs();
            this.status = "Mapa sem notas ou formato não suportado";
            return;
        }
        List<SongLibrary.Note> listFixNotes = fixNotes(listEmptyList);
        this.curSong = s;
        this.curDiff = d;
        this.notes = listFixNotes;
        this.noteI = 0;
        this.cutCount = 0;
        this.cubes.clear();
        this.pieces.clear();
        this.flashes.clear();
        this.popups.clear();
        this.preload = 0.0f;
        this.T = -this.ANTIC;
        this.audioDone = false;
        this.lastHud = "";
        this.aim.reset();
        if (this.fingerSabers && this.handleTouch) {
            this.aim.showBoth();
            applyAim();
        }
        this.lives = this.MAX_LIVES;
        this.score = 0;
        this.combo = 0;
        this.maxCombo = 0;
        this.hits = 0;
        this.misses = 0;
        this.processed = 0;
        this.maxSoFar = 0;
        this.failed = false;
        this.resultShown = false;
        this.totalNotes = listFixNotes.size();
        if (this.wallsOn) {
            try {
                listEmptyList2 = SongLibrary.INSTANCE.walls(s, d);
            } catch (Throwable th2) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        this.walls = listEmptyList2;
        this.wallHits = 0;
        this.lastWallMs = 0L;
        this.wallHitAt = new long[this.walls.size()];
        int mt = 0;
        int size = listFixNotes.size();
        for (int k = 0; k < size; k++) {
            mt += this.MAX_CUT * multAt(k);
        }
        this.maxTotal = mt;
        File f = s.getAudio();
        if (f != null) {
            try {
                MediaPlayer $this$startGame_u24lambda_u2464 = new MediaPlayer();
                $this$startGame_u24lambda_u2464.setDataSource(f.getPath());
                $this$startGame_u24lambda_u2464.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda1
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer) {
                        StormSaberPane.startGame$lambda$64$lambda$61(StormSaberPane.this, mediaPlayer);
                    }
                });
                $this$startGame_u24lambda_u2464.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda2
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        StormSaberPane.startGame$lambda$64$lambda$62(StormSaberPane.this, mediaPlayer);
                    }
                });
                $this$startGame_u24lambda_u2464.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda3
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                        return StormSaberPane.startGame$lambda$64$lambda$63(StormSaberPane.this, mediaPlayer, i, i2);
                    }
                });
                $this$startGame_u24lambda_u2464.prepareAsync();
                this.game = $this$startGame_u24lambda_u2464;
            } catch (Throwable th3) {
                this.audioReady = true;
                this.game = null;
            }
        } else {
            this.audioReady = true;
        }
        this.status = "";
        this.st = St.PLAY;
        this.menuShown = false;
        applyVis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startGame$lambda$64$lambda$61(StormSaberPane this$0, MediaPlayer it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.audioReady = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startGame$lambda$64$lambda$62(StormSaberPane this$0, MediaPlayer it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.audioDone = true;
        this$0.doneAtMs = SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startGame$lambda$64$lambda$63(StormSaberPane this$0, MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.audioReady = true;
        this$0.game = null;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endGame() {
        stopGameAudio();
        this.cubes.clear();
        this.pieces.clear();
        this.popups.clear();
    }

    public final void resetGame() {
        SongLibrary.Song s = this.curSong;
        SongLibrary.Diff d = this.curDiff;
        if (this.st != St.PLAY || s == null || d == null) {
            return;
        }
        startGame(s, d);
    }

    public final void setSaber(int i, float dx, float dy, float dz, boolean on) {
        if (i >= 0 && i < 2) {
            synchronized (this) {
                this.active[i] = on;
                if (!on) {
                    this.hasPrev[i] = false;
                    return;
                }
                this.hand[i][0] = i == 0 ? -this.HAND_X : this.HAND_X;
                this.hand[i][1] = this.HAND_D;
                this.hand[i][2] = this.HAND_Z;
                float n = RangesKt.coerceAtLeast((float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz)), 1.0E-4f);
                float ux = dx / n;
                float uy = dy / n;
                float uz = dz / n;
                if (!(this.AIM_GAIN == 1.0f) && uy > 0.05f) {
                    float yaw = (float) Math.atan2(ux, uy);
                    float pit = (float) Math.atan2(uz, (float) Math.hypot(ux, uy));
                    float y2 = RangesKt.coerceIn(this.AIM_GAIN * yaw, -1.45f, 1.45f);
                    float p2 = RangesKt.coerceIn(this.AIM_GAIN * pit, -1.45f, 1.45f);
                    ux = ((float) Math.sin(y2)) * ((float) Math.cos(p2));
                    uy = ((float) Math.cos(y2)) * ((float) Math.cos(p2));
                    uz = (float) Math.sin(p2);
                }
                this.tip[i][0] = this.hand[i][0] + (this.SABER_LEN * ux);
                this.tip[i][1] = this.hand[i][1] + (this.SABER_LEN * uy);
                this.tip[i][2] = this.hand[i][2] + (this.SABER_LEN * uz);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void setHead(float yawDeg, float pitchDeg) {
        double y = Math.toRadians(yawDeg);
        double pch = Math.toRadians(pitchDeg);
        this.hCy = (float) Math.cos(y);
        this.hSy = (float) Math.sin(y);
        this.hCp = (float) Math.cos(pch);
        this.hSp = (float) Math.sin(pch);
    }

    private final void toCam(float x, float d, float z) {
        float x1 = (this.hCy * x) + (this.hSy * d);
        float d1 = ((-x) * this.hSy) + (this.hCy * d);
        this.rv[0] = x1;
        this.rv[1] = (this.hCp * d1) + (this.hSp * z);
        this.rv[2] = ((-d1) * this.hSp) + (this.hCp * z);
    }

    public final void setTrigger(int i, boolean on) {
        boolean z = false;
        if (i >= 0 && i < 2) {
            z = true;
        }
        if (z) {
            this.trig[i] = on;
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        MediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility != 0) {
            try {
                MediaPlayer mediaPlayer2 = this.game;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.pause();
                }
            } catch (Throwable th) {
            }
            try {
                MediaPlayer mediaPlayer3 = this.preview;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.pause();
                    return;
                }
                return;
            } catch (Throwable th2) {
                return;
            }
        }
        this.lastNs = 0L;
        try {
            if (this.audioStarted && !this.audioDone && (mediaPlayer = this.game) != null) {
                mediaPlayer.start();
            }
        } catch (Throwable th3) {
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        stopPreview();
        stopGameAudio();
        super.onDetachedFromWindow();
    }

    private final float[] swipe(int d) {
        float[] fArr;
        switch (d) {
            case 0:
                return new float[]{0.0f, 1.0f};
            case 1:
                fArr = new float[]{0.0f, -1.0f};
                break;
            case 2:
                fArr = new float[]{-1.0f, 0.0f};
                break;
            case 3:
                return new float[]{1.0f, 0.0f};
            case 4:
                return new float[]{-0.7071f, 0.7071f};
            case 5:
                return new float[]{0.7071f, 0.7071f};
            case 6:
                return new float[]{-0.7071f, -0.7071f};
            case 7:
                return new float[]{0.7071f, -0.7071f};
            default:
                return new float[]{0.0f, 0.0f};
        }
        return fArr;
    }

    private final boolean segBox(float[] a, float[] b, float cx, float cy, float cz, float hx, float hy, float hz) {
        float t0 = 0.0f;
        float t1 = 1.0f;
        float[] c = {cx, cy, cz};
        float[] h = {hx, hy, hz};
        for (int k = 0; k < 3; k++) {
            float d = b[k] - a[k];
            float lo = c[k] - h[k];
            float hi = c[k] + h[k];
            if (Math.abs(d) >= 1.0E-6f) {
                float ta = (lo - a[k]) / d;
                float tb = (hi - a[k]) / d;
                if (ta > tb) {
                    float troca = ta;
                    ta = tb;
                    tb = troca;
                }
                t0 = Math.max(t0, ta);
                t1 = Math.min(t1, tb);
                if (t0 > t1) {
                    return false;
                }
            } else if (a[k] < lo || a[k] > hi) {
                return false;
            }
        }
        return true;
    }

    private final void step(float dt) {
        int i;
        float f;
        char c;
        int i2;
        float bx;
        long nowMs;
        Cube c2;
        int i3;
        char c3;
        if (this.st != St.PLAY) {
            return;
        }
        synchronized (this) {
            int i4 = 0;
            while (true) {
                i = 2;
                f = 0.0f;
                c = 0;
                i2 = 1;
                if (i4 >= 2) {
                    break;
                }
                if (this.active[i4] && this.hasPrev[i4]) {
                    for (int k = 0; k < 3; k++) {
                        this.vel[i4][k] = (this.tip[i4][k] - this.prevTip[i4][k]) / dt;
                    }
                } else {
                    this.vel[i4][0] = 0.0f;
                    this.vel[i4][1] = 0.0f;
                    this.vel[i4][2] = 0.0f;
                }
                if (this.active[i4]) {
                    System.arraycopy(this.tip[i4], 0, this.prevTip[i4], 0, 3);
                    this.hasPrev[i4] = true;
                }
                i4++;
            }
            Unit unit = Unit.INSTANCE;
        }
        float f2 = 0.2f;
        if (!this.audioStarted) {
            this.preload += dt;
            this.T = this.preload - this.ANTIC;
            if (this.preload >= this.ANTIC && this.audioReady) {
                this.audioStarted = true;
                this.T = 0.0f;
                try {
                    MediaPlayer mediaPlayer = this.game;
                    if (mediaPlayer != null) {
                        mediaPlayer.start();
                        Unit unit2 = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                }
                if (this.game == null) {
                    this.audioDone = false;
                }
            }
        } else {
            this.T += dt;
            MediaPlayer g = this.game;
            if (g != null && !this.audioDone) {
                try {
                    if (g.isPlaying()) {
                        this.T += ((g.getCurrentPosition() / 1000.0f) - this.T) * 0.2f;
                    }
                } catch (Throwable th2) {
                }
            }
            if (g == null && this.noteI >= this.notes.size()) {
                float f3 = this.T;
                SongLibrary.Note note = (SongLibrary.Note) CollectionsKt.lastOrNull((List) this.notes);
                if (f3 > (note != null ? note.getT() : 0.0f) + 2.0f && !this.audioDone) {
                    this.audioDone = true;
                    this.doneAtMs = SystemClock.uptimeMillis();
                }
            }
        }
        while (this.noteI < this.notes.size() && this.notes.get(this.noteI).getT() - this.ANTIC <= this.T) {
            List<SongLibrary.Note> list = this.notes;
            int i5 = this.noteI;
            this.noteI = i5 + 1;
            SongLibrary.Note n = list.get(i5);
            float late = this.T - (n.getT() - this.ANTIC);
            this.cubes.add(new Cube(this.SPAWN - (this.SPEED * late), this.lanes[n.getLane()], this.layers[n.getLayer()], n.getColor(), n.getDir()));
        }
        Iterator<Cube> it2 = this.cubes.iterator();
        while (it2.hasNext()) {
            Cube c4 = it2.next();
            c4.setD(c4.getD() - (this.SPEED * dt));
            boolean cut = false;
            if (c4.getD() < this.HAND_D + this.SABER_LEN + 1.0f && c4.getD() > this.MISS_D) {
                for (int s = 0; s < 2 && !cut; s++) {
                    if (!this.active[s] || (s == 0 && !this.twoSabers) || (this.twoSabers && s != c4.getColor())) {
                        continue;
                    }
                    if (!segBox(this.hand[s], this.tip[s], c4.getX(), c4.getD(), c4.getZ(), (this.CUBE / 2) + 0.2f, 0.75f, (this.CUBE / 2) + 0.2f)) {
                        continue;
                    }
                    float vx = this.vel[s][0];
                    float vz = this.vel[s][2];
                    float sp = (float) Math.hypot(vx, vz);
                    if (sp < 0.25f) {
                        continue;
                    }
                    float dirQ = 1.0f;
                    if (c4.getDir() != 8) {
                        float[] sw = swipe(c4.getDir());
                        float al = ((sw[0] * vx) + (sw[1] * vz)) / sp;
                        // Golpe fora da direção da seta não corta.
                        if (al <= 0.3f) {
                            continue;
                        }
                        dirQ = RangesKt.coerceIn((al - 0.3f) / 0.7f, 0.0f, 1.0f);
                    }
                    cut = true;
                    this.cutCount++;
                    float hy = this.hand[s][1];
                    float ty = this.tip[s][1];
                    float tt = Math.abs(ty - hy) < 1.0E-4f ? 1.0f : RangesKt.coerceIn((c4.getD() - hy) / (ty - hy), 0.0f, 1.0f);
                    float ex = (this.hand[s][0] + ((this.tip[s][0] - this.hand[s][0]) * tt)) - c4.getX();
                    float ez = (this.hand[s][2] + ((this.tip[s][2] - this.hand[s][2]) * tt)) - c4.getZ();
                    float centerQ = RangesKt.coerceIn(1.0f - (((float) Math.hypot(ex, ez)) / 0.4f), 0.0f, 1.0f);
                    float speedQ = RangesKt.coerceIn((sp - 0.25f) / 3.0f, 0.0f, 1.0f);
                    int pts = Math.max(10, (int) ((50 * dirQ) + (35 * speedQ) + (30 * centerQ)));
                    registerHit(pts);
                    float nx = (-vz) / sp;
                    float nz = vx / sp;
                    float ang = (float) Math.toDegrees(Math.atan2(vz, vx));
                    this.flashes.add(new Flash(c4.getX(), c4.getD(), c4.getZ(), 0.35f, c4.getColor()));
                    this.pieces.add(new Piece(c4.getX(), c4.getD(), c4.getZ(), (vx * 0.15f) + (nx * 0.9f), (vz * 0.15f) + (nz * 0.9f), 0.0f, 60.0f, c4.getColor(), 2.0f, 0, ang));
                    this.pieces.add(new Piece(c4.getX(), c4.getD(), c4.getZ(), (vx * 0.15f) - (nx * 0.9f), (0.15f * vz) - (0.9f * nz), 0.0f, -60.0f, c4.getColor(), 2.0f, 1, ang));
                }
            }
            if (cut) {
                it2.remove();
            } else if (c4.getD() <= this.MISS_D) {
                it2.remove();
                if (this.active[0] || this.active[1]) {
                    registerMiss(c4.getX(), c4.getZ(), c4.getColor());
                }
            }
        }
        if (this.audioStarted && (!this.walls.isEmpty()) && this.lives > 0) {
            long nowMs2 = SystemClock.uptimeMillis();
            float bx2 = dodgeX();
            boolean duck = ducking();
            int i7 = 0;
            for (SongLibrary.Wall w : this.walls) {
                int k2 = i7;
                i7++;
                float front = ((w.getT() - this.T) * this.SPEED) + this.NOTE_PLANE;
                float back = (w.getDur() * this.SPEED) + front;
                if (front > 0.15f) {
                    break;
                }
                if (back < -0.15f) {
                    bx = bx2;
                    nowMs = nowMs2;
                } else {
                    float x0 = wallX0(w);
                    float x1 = wallX1(w);
                    boolean inX = bx2 > x0 - 0.05f && bx2 < x1 + 0.05f;
                    boolean hit = inX && (w.getType() == 0 || !duck);
                    if (!hit || nowMs2 - this.wallHitAt[k2] <= RadialController.LOST_CLOSE_MS) {
                        bx = bx2;
                        nowMs = nowMs2;
                    } else {
                        this.wallHitAt[k2] = nowMs2;
                        this.wallHits++;
                        this.combo = 0;
                        this.lives = Math.max(0, this.lives - 1);
                        bx = bx2;
                        nowMs = nowMs2;
                        this.popups.add(new Popup(0.0f, 1.3f, 0.0f, 0.9f, w.getType() == 0 ? "PAREDE" : "ABAIXE", Color.rgb(255, 150, 40)));
                        if (this.lives <= 0) {
                            this.failed = true;
                        }
                    }
                }
                bx2 = bx;
                nowMs2 = nowMs;
            }
        }
        Iterator<Piece> it3 = this.pieces.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        Iterator<Flash> it4 = this.flashes.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Flash next2 = it4.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            Flash q = next2;
            q.setLife(q.getLife() - dt);
            if (q.getLife() <= 0.0f) {
                it4.remove();
            }
        }
        while (it3.hasNext()) {
            Piece next3 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
            Piece q2 = next3;
            q2.setLife(q2.getLife() - dt);
            q2.setVz(q2.getVz() - (9.8f * dt));
            q2.setX(q2.getX() + (q2.getVx() * dt));
            q2.setZ(q2.getZ() + (q2.getVz() * dt));
            q2.setRot(q2.getRot() + (q2.getVr() * dt));
            if (q2.getLife() <= 0.0f) {
                it3.remove();
            }
        }
        for (Popup q3 : this.popups) {
            q3.setLife(q3.getLife() - dt);
        }
        CollectionsKt.removeAll((List) this.popups, (Function1) new Function1<Popup, Boolean>() { // from class: com.stormvr.app.vrroom.StormSaberPane.step.2
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Popup q4) {
                Intrinsics.checkNotNullParameter(q4, "q");
                return Boolean.valueOf(q4.getLife() <= 0.0f);
            }
        });
        if (!this.resultShown) {
            if (this.failed) {
                post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        StormSaberPane.step$lambda$67(StormSaberPane.this);
                    }
                });
                this.resultShown = true;
                return;
            }
            if (this.audioDone && this.noteI >= this.notes.size() && this.cubes.isEmpty() && SystemClock.uptimeMillis() - this.doneAtMs > RadialController.LOST_CLOSE_MS) {
                this.resultShown = true;
                post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        StormSaberPane.step$lambda$68(StormSaberPane.this);
                    }
                });
            } else if (this.audioDone && SystemClock.uptimeMillis() - this.doneAtMs > 9000) {
                this.resultShown = true;
                post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        StormSaberPane.step$lambda$69(StormSaberPane.this);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void step$lambda$67(StormSaberPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showResult(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void step$lambda$68(StormSaberPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showResult(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void step$lambda$69(StormSaberPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showResult(false);
    }

    private final void registerHit(int pts) {
        int mult = multAt(this.combo);
        this.score += pts * mult;
        this.combo++;
        if (this.combo > this.maxCombo) {
            this.maxCombo = this.combo;
        }
        this.hits++;
        this.processed++;
        this.maxSoFar += this.MAX_CUT * multAt(this.processed - 1);
        this.lives = Math.min(this.MAX_LIVES, this.lives + 1);
    }

    private final void registerMiss(float x, float z, int color) {
        this.combo = 0;
        this.misses++;
        this.processed++;
        this.maxSoFar += this.MAX_CUT * multAt(this.processed - 1);
        this.lives = Math.max(0, this.lives - 1);
        this.popups.add(new Popup(x, 1.6f, z, 0.9f, "ERROU", Color.rgb(255, 70, 80)));
        if (this.lives <= 0) {
            this.failed = true;
        }
    }

    private final View clickableAt(View v, float x, float y) {
        if (v.getVisibility() == 8 || x < 0.0f || y < 0.0f || x > v.getWidth() || y > v.getHeight()) {
            return null;
        }
        if (v instanceof ViewGroup) {
            int i = ((ViewGroup) v).getChildCount();
            while (true) {
                i--;
                if (-1 >= i) {
                    break;
                }
                View ch = ((ViewGroup) v).getChildAt(i);
                if (ch.getVisibility() != 8) {
                    Intrinsics.checkNotNull(ch);
                    View it = clickableAt(ch, x - ch.getLeft(), y - ch.getTop());
                    if (it != null) {
                        return it;
                    }
                }
            }
        }
        if (v.isClickable()) {
            return v;
        }
        return null;
    }

    private final View findHit(float px, float py) {
        View it;
        View it2;
        float w = getWidth();
        float vc = (getHeight() / 2.0f) - py;
        for (TextView chip : CollectionsKt.listOf(new TextView[]{this.btnMenu, this.btnView, this.btnSabers})) {
            if (chip.getVisibility() != 8 && (it2 = clickableAt(chip, ((0.75f * w) + px) - chip.getLeft(), vc - chip.getTop())) != null) {
                return it2;
            }
        }
        if (this.menuShown && (it = clickableAt(this.menu, ((w / 2.0f) + px) - this.menu.getLeft(), vc - this.menu.getTop())) != null) {
            return it;
        }
        return null;
    }

    private final void updatePointer(float dt) {
        int i;
        boolean dwell = false;
        this.cursorOn = false;
        if (!this.stereo || getWidth() == 0) {
            this.dwellView = null;
            return;
        }
        if (this.active[1]) {
            i = 1;
        } else {
            i = this.active[0] ? 0 : -1;
        }
        if (i < 0) {
            this.dwellView = null;
            return;
        }
        float dx = this.tip[i][0] - this.hand[i][0];
        float dy = this.tip[i][1] - this.hand[i][1];
        float dz = this.tip[i][2] - this.hand[i][2];
        if (dy < 0.2f) {
            this.dwellView = null;
            return;
        }
        float t = (this.UI_D - this.hand[i][1]) / dy;
        float f = getHeight() * 1.05f;
        this.cursorPx = ((this.hand[i][0] + (dx * t)) * f) / this.UI_D;
        this.cursorPy = ((this.hand[i][2] + (dz * t)) * f) / this.UI_D;
        this.cursorOn = true;
        boolean rising = this.trig[i] && !this.trigPrev[i];
        this.trigPrev[i] = this.trig[i];
        this.cooldown -= dt;
        final View hit = findHit(this.cursorPx, this.cursorPy);
        if (this.st == St.PLAY && hit == null) {
            this.cursorOn = false;
        }
        if (hit == null) {
            this.dwellView = null;
            this.dwellT = 0.0f;
            return;
        }
        if (hit == this.dwellView) {
            this.dwellT += dt;
        } else {
            this.dwellView = hit;
            this.dwellT = 0.0f;
        }
        if (this.st != St.PLAY && this.dwellT > 1.0f) {
            dwell = true;
        }
        if ((rising || dwell) && this.cooldown <= 0.0f) {
            this.cooldown = 0.8f;
            this.dwellT = 0.0f;
            this.dwellView = null;
            post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    hit.performClick();
                }
            });
        }
    }

    public final boolean fingerHolds(int i) {
        if (this.fingerSabers && this.handleTouch) {
            return (i >= 0 && i < 2) && this.aim.getUsed()[i] && this.st == St.PLAY;
        }
        return false;
    }

    private final void fingerTouch(MotionEvent e) {
        this.aim.onTouch(e, RangesKt.coerceAtLeast(getWidth(), 1.0f), RangesKt.coerceAtLeast(getHeight(), 1.0f), SystemClock.uptimeMillis());
        applyAim();
        long now = SystemClock.uptimeMillis();
        for (int i = 0; i < 2; i++) {
            this.trig[i] = this.aim.click(i, now);
        }
    }

    private final void applyAim() {
        for (int i = 0; i < 2; i++) {
            if (this.aim.getUsed()[i]) {
                double yr = Math.toRadians(this.aim.getYaw()[i]);
                double pr = Math.toRadians(this.aim.getPitch()[i]);
                setSaber(i, (float) (Math.sin(yr) * Math.cos(pr)), (float) (Math.cos(yr) * Math.cos(pr)), (float) Math.sin(pr), true);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent e) {
        boolean left;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.st == St.PLAY && this.fingerSabers && this.handleTouch) {
            if (this.stereo && e.getActionMasked() == 0) {
                float w = getWidth();
                float f = getHeight() * 1.05f;
                float f2 = 2;
                float disp = ((this.ipd / f2) * f) / this.UI_D;
                left = e.getX() < w / f2;
                float px0 = left ? (e.getX() - (w / 4)) - disp : (e.getX() - ((3 * w) / 4)) + disp;
                if (this.btnMenu.getVisibility() != 8 && clickableAt(this.btnMenu, ((0.75f * w) + px0) - this.btnMenu.getLeft(), ((getHeight() / 2.0f) - ((getHeight() / 2.0f) - e.getY())) - this.btnMenu.getTop()) != null) {
                    post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda13
                        @Override // java.lang.Runnable
                        public final void run() {
                            StormSaberPane.onTouchEvent$lambda$74(StormSaberPane.this);
                        }
                    });
                    return true;
                }
            }
            fingerTouch(e);
            return true;
        }
        if (!this.stereo) {
            return super.onTouchEvent(e);
        }
        if (e.getActionMasked() == 0) {
            float w2 = getWidth();
            float f3 = getHeight() * 1.05f;
            float f4 = 2;
            float disp2 = ((this.ipd / f4) * f3) / this.UI_D;
            left = e.getX() < w2 / f4;
            float px = left ? (e.getX() - (w2 / 4)) - disp2 : (e.getX() - ((3 * w2) / 4)) + disp2;
            final View v = findHit(px, (getHeight() / 2.0f) - e.getY());
            if (v != null) {
                post(new Runnable() { // from class: com.stormvr.app.vrroom.StormSaberPane$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        StormSaberPane.onTouchEvent$lambda$76$lambda$75(v);
                    }
                });
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTouchEvent$lambda$74(StormSaberPane this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.endGame();
        this$0.showSongs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTouchEvent$lambda$76$lambda$75(View v) {
        Intrinsics.checkNotNullParameter(v, "$v");
        v.performClick();
    }

    private final void drawOverlay(Canvas c, float ox, float eye) {
        float w = getWidth();
        float f = getHeight() * 1.05f;
        float disp = ((-eye) * f) / this.UI_D;
        drawOverlay$item(c, ox, w, disp, this.menu, true);
        drawOverlay$item(c, ox, w, disp, this.hud, true);
        drawOverlay$item(c, ox, w, disp, this.btnMenu, false);
        if (this.cursorOn) {
            float x = ox + (w / 4) + this.cursorPx + disp;
            float y = (getHeight() / 2.0f) - this.cursorPy;
            float r = this.unit * 0.014f;
            this.p.setStyle(Paint.Style.FILL);
            this.p.setColor(Color.argb(230, 255, 255, 255));
            c.drawCircle(x, y, r, this.p);
            if (this.dwellView != null && this.st != St.PLAY) {
                this.p.setStyle(Paint.Style.STROKE);
                this.p.setStrokeWidth(0.5f * r);
                this.p.setColor(this.PURPLE);
                float f2 = 2;
                this.rect.set(x - (r * f2), y - (r * f2), (r * f2) + x, (f2 * r) + y);
                c.drawArc(this.rect, -90.0f, RangesKt.coerceIn(this.dwellT / 1.0f, 0.0f, 1.0f) * 360.0f, false, this.p);
                this.p.setStyle(Paint.Style.FILL);
            }
        }
    }

    private static final void drawOverlay$item(Canvas $c, float $ox, float w, float disp, View v, boolean center) {
        if (v.getVisibility() == 8 || v.getWidth() == 0) {
            return;
        }
        $c.save();
        $c.translate(((v.getLeft() + $ox) - (w / (center ? 4 : 2))) + disp, v.getTop());
        v.draw($c);
        $c.restore();
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        String ht;
        Intrinsics.checkNotNullParameter(c, "c");
        long now = System.nanoTime();
        float dt = this.lastNs == 0 ? 0.016f : RangesKt.coerceIn((now - this.lastNs) / 1.0E9f, 0.001f, 0.05f);
        this.lastNs = now;
        tickFps();
        step(dt);
        this.scroll += (this.st == St.PLAY ? this.SPEED : 1.5f) * dt;
        updatePointer(dt);
        float w = getWidth();
        float h = getHeight();
        if (this.stereo) {
            c.save();
            float f = 2;
            c.clipRect(0.0f, 0.0f, w / f, h);
            drawScene(c, 0.0f, w / f, h, (-this.ipd) / f);
            drawOverlay(c, 0.0f, (-this.ipd) / f);
            c.restore();
            c.save();
            c.clipRect(w / f, 0.0f, w, h);
            drawScene(c, w / f, w / f, h, this.ipd / f);
            drawOverlay(c, w / f, this.ipd / f);
            c.restore();
        } else {
            drawScene(c, 0.0f, w, h, 0.0f);
        }
        if (this.st != St.PLAY) {
            ht = this.status;
        } else if (this.active[0] || this.active[1] || (this.fingerSabers && this.handleTouch)) {
            ht = (this.active[0] || this.active[1]) ? "" : "Arraste os dedos na tela para mover os sabres";
        } else {
            ht = "Ligue os controles (ESP32/celular) para jogar";
        }
        if (!Intrinsics.areEqual(ht, this.lastHud)) {
            this.lastHud = ht;
            this.hud.setText(ht);
        }
        postInvalidateOnAnimation();
    }

    private final Bitmap makeHalo(int col) {
        Bitmap b = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(b, "createBitmap(...)");
        Canvas cv = new Canvas(b);
        Paint pp = new Paint(1);
        int r = Color.red(col);
        int g = Color.green(col);
        int bl = Color.blue(col);
        pp.setShader(new RadialGradient(128 / 2.0f, 128 / 2.0f, 128 / 2.0f, new int[]{Color.argb(255, r, g, bl), Color.argb(90, r, g, bl), Color.argb(0, r, g, bl)}, new float[]{0.0f, 0.35f, 1.0f}, Shader.TileMode.CLAMP));
        cv.drawCircle(128 / 2.0f, 128 / 2.0f, 128 / 2.0f, pp);
        return b;
    }

    private final Bitmap makeBg() {
        Bitmap b = Bitmap.createBitmap(256, 144, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(b, "createBitmap(...)");
        Canvas cv = new Canvas(b);
        Paint pp = new Paint();
        pp.setShader(new LinearGradient(0.0f, 0.0f, 256, 0.0f, new int[]{Color.rgb(120, 22, 46), Color.rgb(32, 64, 100), Color.rgb(8, 72, 156)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        cv.drawRect(0.0f, 0.0f, 256, 144, pp);
        pp.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 144, new int[]{Color.argb(150, 0, 0, 0), Color.argb(0, 0, 0, 0), Color.argb(175, 0, 0, 0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        cv.drawRect(0.0f, 0.0f, 256, 144, pp);
        pp.setShader(new RadialGradient(256 / 2.0f, 144 * 0.46f, 144 * 0.62f, Color.argb(160, 204, 222, 255), Color.argb(0, 204, 222, 255), Shader.TileMode.CLAMP));
        cv.drawRect(0.0f, 0.0f, 256, 144, pp);
        return b;
    }

    private final int shade(int col, float k) {
        return Color.rgb(RangesKt.coerceIn((int) (Color.red(col) * k), 0, 255), RangesKt.coerceIn((int) (Color.green(col) * k), 0, 255), RangesKt.coerceIn((int) (Color.blue(col) * k), 0, 255));
    }

    private final int lighten(int col, float t) {
        return Color.rgb((int) (Color.red(col) + ((255 - Color.red(col)) * t)), (int) (Color.green(col) + ((255 - Color.green(col)) * t)), (int) (Color.blue(col) + ((255 - Color.blue(col)) * t)));
    }

    private final float px(float x, float d) {
        return this.gCx + ((this.gF * (x - this.gEye)) / d);
    }

    private final float py(float z, float d) {
        return this.gCy - ((this.gF * z) / d);
    }

    private final Bitmap haloOf(int color) {
        return color == 0 ? this.haloRed : this.haloBlue;
    }

    private final void halo(Canvas c, Bitmap bmp, float x, float y, float r, int alpha) {
        this.glowP.setColor(Color.argb(alpha, 255, 255, 255));
        this.dst.set(x - r, y - r, x + r, y + r);
        c.drawBitmap(bmp, (Rect) null, this.dst, this.glowP);
    }

    private final void poly4(Canvas c, int a, int b, int cc, int d, Paint paint) {
        this.path.reset();
        this.path.moveTo(this.qx[a], this.qy[a]);
        this.path.lineTo(this.qx[b], this.qy[b]);
        this.path.lineTo(this.qx[cc], this.qy[cc]);
        this.path.lineTo(this.qx[d], this.qy[d]);
        this.path.close();
        c.drawPath(this.path, paint);
    }

    private final void strip(Canvas c, float ax, float ay, float aw, float bx, float by, float bw, int color, Paint paint) {
        float dx = bx - ax;
        float dy = by - ay;
        float len = RangesKt.coerceAtLeast((float) Math.hypot(dx, dy), 0.001f);
        float nx = (-dy) / len;
        float ny = dx / len;
        this.path.reset();
        this.path.moveTo((nx * aw) + ax, (ny * aw) + ay);
        this.path.lineTo((nx * bw) + bx, by + (ny * bw));
        this.path.lineTo(bx - (nx * bw), by - (ny * bw));
        this.path.lineTo(ax - (nx * aw), ay - (ny * aw));
        this.path.close();
        paint.setColor(color);
        c.drawPath(this.path, paint);
    }

    private final void drawRails(Canvas c) {
        float cycle = 24.0f;
        this.p.setStyle(Paint.Style.STROKE);
        this.p.setStrokeCap(Paint.Cap.ROUND);
        this.glowP.setStyle(Paint.Style.STROKE);
        this.glowP.setStrokeCap(Paint.Cap.ROUND);
        char c2 = 2;
        int length = this.rails.length / 2;
        for (int r = 0; r < length; r++) {
            float x = this.rails[r * 2];
            char c3 = 1;
            float z = this.rails[(r * 2) + 1];
            float f = 0.0f;
            char c4 = 0;
            int col = x < 0.0f ? this.colors[0] : this.colors[1];
            int k = 0;
            while (k < 3) {
                float d0 = ((((((r * 3.7f) + (k * 8.0f)) - this.scroll) % cycle) + cycle) % cycle) + 0.5f;
                float d1 = 3.4f + d0;
                if (d0 < 0.5f) {
                    d0 = 0.5f;
                }
                float a = RangesKt.coerceIn(((1.0f - (d0 / cycle)) * 0.75f) + 0.25f, f, 1.0f);
                toCam(x, d0, z);
                float cx0 = this.rv[c4];
                float cd0 = this.rv[c3];
                float cz0 = this.rv[c2];
                toCam(x, d1, z);
                float cx1 = this.rv[c4];
                float cd1 = this.rv[1];
                float cycle2 = cycle;
                float cz1 = this.rv[2];
                int i = length;
                if (cd0 >= 0.2f || cd1 >= 0.2f) {
                    float dd0 = Math.max(cd0, 0.2f);
                    float dd1 = Math.max(cd1, 0.2f);
                    float x0 = px(cx0, dd0);
                    float y0 = py(cz0, dd0);
                    float x1 = px(cx1, dd1);
                    float y1 = py(cz1, dd1);
                    float cz2 = this.gF;
                    float wd = RangesKt.coerceIn((cz2 * 0.07f) / ((dd0 + dd1) / 2.0f), 1.5f, 40.0f);
                    this.glowP.setStrokeWidth(3.2f * wd);
                    this.glowP.setColor(Color.argb((int) (60 * a), Color.red(col), Color.green(col), Color.blue(col)));
                    c.drawLine(x0, y0, x1, y1, this.glowP);
                    this.glowP.setStrokeWidth(1.6f * wd);
                    this.glowP.setColor(Color.argb((int) (120 * a), Color.red(col), Color.green(col), Color.blue(col)));
                    c.drawLine(x0, y0, x1, y1, this.glowP);
                    this.glowP.setStrokeWidth(0.6f * wd);
                    int lc = lighten(col, 0.7f);
                    this.glowP.setColor(Color.argb((int) (230 * a), Color.red(lc), Color.green(lc), Color.blue(lc)));
                    c.drawLine(x0, y0, x1, y1, this.glowP);
                }
                k++;
                c3 = 1;
                c2 = 2;
                cycle = cycle2;
                length = i;
                x = x;
                z = z;
                f = 0.0f;
                c4 = 0;
            }
        }
        this.glowP.setStyle(Paint.Style.FILL);
        this.p.setStyle(Paint.Style.FILL);
    }

    private final void drawCube(Canvas c, Cube b0) {
        float fAtan2;
        float[] bxs;
        float[] bzs;
        int col;
        toCam(b0.getX(), b0.getD(), b0.getZ());
        Cube b = new Cube(this.rv[1], this.rv[0], this.rv[2], b0.getColor(), b0.getDir());
        float f = 2;
        float hh = this.CUBE / f;
        float df = b.getD() - hh;
        float db = b.getD() + hh;
        if (df < 0.12f) {
            return;
        }
        int i = this.colors[b.getColor()];
        if (b.getDir() == 8) {
            fAtan2 = 0.0f;
        } else {
            float[] sw = swipe(b.getDir());
            fAtan2 = (float) Math.atan2(sw[0], -sw[1]);
        }
        float phi = fAtan2;
        float cs = (float) Math.cos(phi);
        float sn = (float) Math.sin(phi);
        float[] lx = {-hh, hh, hh, -hh};
        float[] lz = {-hh, -hh, hh, hh};
        int k = 0;
        for (int i2 = 4; k < i2; i2 = 4) {
            float wx = (b.getX() + (lx[k] * cs)) - (lz[k] * sn);
            float wz = b.getZ() + (lx[k] * sn) + (lz[k] * cs);
            this.qx[k] = px(wx, df);
            this.qy[k] = py(wz, df);
            this.qx[k + 4] = px(wx, db);
            this.qy[k + 4] = py(wz, db);
            k++;
        }
        float s = (this.gF * this.CUBE) / b.getD();
        float ccx = px(b.getX(), b.getD());
        float ccy = py(b.getZ(), b.getD());
        int e = i;
        halo(c, haloOf(b.getColor()), ccx, ccy, s * 2.0f, 150);
        float[] nxl = {0.0f, 1.0f, 0.0f, -1.0f};
        float[] nzl = {-1.0f, 0.0f, 1.0f, 0.0f};
        this.p.setStyle(Paint.Style.FILL);
        int e2 = 0;
        for (int col2 = 4; e2 < col2; col2 = 4) {
            int i3 = e2;
            int j = (e2 + 1) % 4;
            float nx = (nxl[e2] * cs) - (nzl[e2] * sn);
            float nz = (nxl[e2] * sn) + (nzl[e2] * cs);
            float fx = (b.getX() + (((lx[i3] + lx[j]) / f) * cs)) - (((lz[i3] + lz[j]) / f) * sn);
            float fz = b.getZ() + (((lx[i3] + lx[j]) / f) * sn) + (((lz[i3] + lz[j]) / f) * cs);
            if (((this.gEye - fx) * nx) + ((0.0f - fz) * nz) <= 0.0f) {
                col = e;
            } else {
                float lit = RangesKt.coerceIn(((-0.45f) * nx) + (0.85f * nz), -1.0f, 1.0f);
                int col3 = e;
                this.p.setColor(shade(lighten(col3, 0.12f), RangesKt.coerceIn((0.38f * lit) + 0.62f, 0.25f, 1.0f)));
                int e3 = i3 + 4;
                col = col3;
                poly4(c, i3, j, j + 4, e3, this.p);
            }
            e2++;
            e = col;
        }
        int col4 = e;
        this.p.setColor(shade(col4, 0.5f));
        poly4(c, 0, 1, 2, 3, this.p);
        this.p.setStyle(Paint.Style.STROKE);
        this.p.setStrokeWidth(Math.max(2.0f, 0.07f * s));
        this.p.setColor(lighten(col4, 0.35f));
        poly4(c, 0, 1, 2, 3, this.p);
        this.p.setStyle(Paint.Style.FILL);
        if (b.getDir() == 8) {
            float[] bxs2 = {hh * (-0.28f), hh * 0.28f, hh * 0.28f, hh * (-0.28f)};
            float[] bxs3 = {hh * (-0.28f), (-0.28f) * hh, hh * 0.28f, 0.28f * hh};
            bzs = bxs3;
            bxs = bxs2;
        } else {
            bxs = new float[]{hh * (-0.7f), hh * 0.7f, 0.7f * hh, (-0.7f) * hh};
            bzs = new float[]{hh * (-0.82f), (-0.82f) * hh, hh * (-0.42f), (-0.42f) * hh};
        }
        this.path.reset();
        for (int k2 = 0; k2 < 4; k2++) {
            float wx2 = (b.getX() + (bxs[k2] * cs)) - (bzs[k2] * sn);
            float wz2 = b.getZ() + (bxs[k2] * sn) + (bzs[k2] * cs);
            if (k2 == 0) {
                this.path.moveTo(px(wx2, df), py(wz2, df));
            } else {
                this.path.lineTo(px(wx2, df), py(wz2, df));
            }
        }
        this.path.close();
        this.p.setColor(lighten(col4, 0.88f));
        c.drawPath(this.path, this.p);
        this.glowP.setStyle(Paint.Style.FILL);
        this.glowP.setColor(Color.argb(110, Color.red(col4), Color.green(col4), Color.blue(col4)));
        c.drawPath(this.path, this.glowP);
    }

    private final void drawSaber(Canvas c, int i) {
        int col = this.colors[i];
        toCam(this.hand[i][0], this.hand[i][1], this.hand[i][2]);
        float hx = this.rv[0];
        float hy = this.rv[1];
        float hz = this.rv[2];
        toCam(this.tip[i][0], this.tip[i][1], this.tip[i][2]);
        float tx = this.rv[0];
        float ty = this.rv[1];
        float tz = this.rv[2];
        float dx = tx - hx;
        float dy = ty - hy;
        float dz = tz - hz;
        float d0 = Math.max(hy, 0.12f);
        float d1 = Math.max((dy * 0.16f) + hy, 0.12f);
        float d2 = Math.max(ty, 0.12f);
        float x0 = px(hx, d0);
        float y0 = py(hz, d0);
        float x1 = px((dx * 0.16f) + hx, d1);
        float y1 = py((dz * 0.16f) + hz, d1);
        float x2 = px(tx, d2);
        float y2 = py(tz, d2);
        float w0 = (this.gF * 0.03f) / d0;
        float w1 = (this.gF * 0.027f) / d1;
        float w2 = (this.gF * 0.027f) / d2;
        this.p.setStyle(Paint.Style.FILL);
        strip(c, x0, y0, w0, x1, y1, w1, Color.rgb(42, 48, 52), this.p);
        strip(c, x0, y0, w0 * 0.55f, x1, y1, w1 * 0.55f, Color.rgb(112, 123, 131), this.p);
        this.glowP.setStyle(Paint.Style.FILL);
        float f = 2;
        halo(c, haloOf(i), (x1 + x2) / f, (y1 + y2) / f, ((float) Math.hypot(x2 - x1, y2 - y1)) * 0.75f, 70);
        strip(c, x1, y1, w1 * 3.4f, x2, y2, w2 * 3.4f, Color.argb(55, Color.red(col), Color.green(col), Color.blue(col)), this.glowP);
        strip(c, x1, y1, w1 * 1.9f, x2, y2, w2 * 1.9f, Color.argb(120, Color.red(col), Color.green(col), Color.blue(col)), this.glowP);
        strip(c, x1, y1, w1, x2, y2, w2, col, this.p);
        strip(c, x1, y1, w1 * 0.45f, x2, y2, w2 * 0.45f, Color.argb(255, 255, 255, 255), this.glowP);
        halo(c, this.haloWhite, x2, y2, w2 * 5.0f, 120);
    }

    private final void wallQuad(Canvas c, int a, int b, int cc, int d, Paint paint) {
        this.wallPath.reset();
        this.wallPath.moveTo(this.qx[a], this.qy[a]);
        this.wallPath.lineTo(this.qx[b], this.qy[b]);
        this.wallPath.lineTo(this.qx[cc], this.qy[cc]);
        this.wallPath.lineTo(this.qx[d], this.qy[d]);
        this.wallPath.close();
        c.drawPath(this.wallPath, paint);
    }

    private final void drawWall(Canvas c, SongLibrary.Wall w) {
        float front = ((w.getT() - this.T) * this.SPEED) + this.NOTE_PLANE;
        float back = front + (w.getDur() * this.SPEED);
        if (back >= 0.25f && front <= this.SPAWN) {
            float df = Math.max(front, 0.25f);
            float db = Math.min(back, this.SPAWN);
            float x0 = wallX0(w);
            float x1 = wallX1(w);
            float z0 = w.getType() == 0 ? -1.6f : -0.12f;
            float fade = RangesKt.coerceIn((this.SPAWN - df) / 2.5f, 0.12f, 1.0f);
            int di = 0;
            int k = 0;
            while (true) {
                int i = 2;
                if (di >= 2) {
                    break;
                }
                int zi = 0;
                while (zi < i) {
                    int xi = 0;
                    while (xi < i) {
                        toCam(xi == 0 ? x0 : x1, di == 0 ? df : db, zi == 0 ? z0 : 1.0f);
                        this.wcx[k] = this.rv[0];
                        this.wcd[k] = Math.max(this.rv[1], 0.12f);
                        this.wcz[k] = this.rv[2];
                        k++;
                        xi++;
                        i = 2;
                    }
                    zi++;
                }
                di++;
            }
            for (int i2 = 0; i2 < 8; i2++) {
                this.qx[i2] = px(this.wcx[i2], this.wcd[i2]);
                this.qy[i2] = py(this.wcz[i2], this.wcd[i2]);
            }
            this.p.setStyle(Paint.Style.FILL);
            this.p.setColor(Color.argb((int) (50 * fade), 255, 40, 70));
            wallQuad(c, 4, 5, 7, 6, this.p);
            this.p.setColor(Color.argb((int) (70 * fade), 255, 40, 70));
            wallQuad(c, 0, 1, 5, 4, this.p);
            wallQuad(c, 2, 3, 7, 6, this.p);
            wallQuad(c, 0, 2, 6, 4, this.p);
            wallQuad(c, 1, 3, 7, 5, this.p);
            this.p.setColor(Color.argb((int) (120 * fade), 255, 40, 70));
            wallQuad(c, 0, 1, 3, 2, this.p);
            this.p.setStyle(Paint.Style.STROKE);
            this.p.setStrokeWidth(Math.max(2.0f, (this.gF * 0.012f) / this.wcd[0]));
            this.p.setColor(Color.argb((int) (235 * fade), 255, 110, 130));
            wallQuad(c, 0, 1, 3, 2, this.p);
            this.p.setStyle(Paint.Style.FILL);
        }
    }

    private final void drawScene(Canvas c, float ox, float w, float h, float eye) {
        float f;
        this.gF = 1.05f * h;
        char c2 = 2;
        float f2 = 2;
        this.gCx = (w / f2) + ox;
        this.gCy = 0.46f * h;
        this.gEye = eye;
        float fz = 0.0f;
        this.dst.set(ox, 0.0f, ox + w, h);
        char c3 = 0;
        if (!this.arMode || this.inRoom) {
            c.drawBitmap(this.bg, (Rect) null, this.dst, this.bmpP);
        } else {
            this.p.setStyle(Paint.Style.FILL);
            this.p.setColor(Color.argb(70, 0, 0, 0));
            c.drawRect(this.dst, this.p);
        }
        drawRails(c);
        if (this.st != St.PLAY) {
            this.p.setStyle(Paint.Style.FILL);
            return;
        }
        for (SongLibrary.Wall wl : this.walls) {
            drawWall(c, wl);
        }
        Iterable $this$sortedByDescending$iv = this.cubes;
        for (Cube b : (List<Cube>) CollectionsKt.sortedWith((Iterable<Cube>) $this$sortedByDescending$iv, new Comparator() { // from class: com.stormvr.app.vrroom.StormSaberPane$drawScene$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                StormSaberPane.Cube it = (StormSaberPane.Cube) t2;
                StormSaberPane.Cube it2 = (StormSaberPane.Cube) t;
                return ComparisonsKt.compareValues(Float.valueOf(it.getD()), Float.valueOf(it2.getD()));
            }
        })) {
            drawCube(c, b);
        }
        Iterator<Flash> it = this.flashes.iterator();
        while (true) {
            f = 0.3f;
            if (!it.hasNext()) {
                break;
            }
            Flash q = it.next();
            toCam(q.getX(), q.getD(), q.getZ());
            if (this.rv[1] < 0.15f) {
                c2 = 2;
                fz = 0.0f;
                c3 = 0;
            } else {
                float a = RangesKt.coerceIn(q.getLife() / 0.35f, fz, 1.0f);
                float dd = Math.max(this.rv[1], 0.3f);
                float fx = this.rv[c3];
                float fz2 = this.rv[c2];
                halo(c, this.haloWhite, px(fx, dd), py(fz2, dd), ((this.gF * this.CUBE) / dd) * (((1.0f - a) * 3.0f) + 1.2f), (int) (220 * a));
                halo(c, haloOf(q.getColor()), px(fx, dd), py(fz2, dd), (((1.0f - a) * 4.0f) + 2.0f) * ((this.gF * this.CUBE) / dd), (int) (160 * a));
                c2 = 2;
                fz = 0.0f;
                c3 = 0;
            }
        }
        for (Piece q2 : this.pieces) {
            toCam(q2.getX(), q2.getD(), q2.getZ());
            if (this.rv[1] >= 0.15f) {
                float dd2 = Math.max(this.rv[1], f);
                float s = (this.gF * this.CUBE) / dd2;
                float x = px(this.rv[0], dd2);
                float y = py(this.rv[2], dd2);
                float a2 = RangesKt.coerceIn(q2.getLife() / 2.0f, 0.0f, 1.0f);
                float f3 = f;
                halo(c, haloOf(q2.getColor()), x, y, s * 1.6f, (int) (120 * a2));
                c.save();
                c.translate(x, y);
                c.rotate((-q2.getAng()) + q2.getRot());
                if (q2.getSide() == 0) {
                    c.clipRect(-s, -s, s, 0.0f);
                } else {
                    c.clipRect(-s, 0.0f, s, s);
                }
                this.p.setStyle(Paint.Style.FILL);
                this.p.setColor(Color.argb((int) (255 * a2), Color.red(lighten(this.colors[q2.getColor()], 0.2f)), Color.green(lighten(this.colors[q2.getColor()], 0.2f)), Color.blue(lighten(this.colors[q2.getColor()], 0.2f))));
                this.rect.set((-s) / f2, (-s) / f2, s / f2, s / f2);
                c.drawRoundRect(this.rect, s * 0.1f, 0.1f * s, this.p);
                c.restore();
                f = f3;
            }
        }
        for (int i = 0; i < 2; i++) {
            if (this.active[i] && (i != 0 || this.twoSabers)) {
                drawSaber(c, i);
            }
        }
        drawPopups(c);
        drawHud(c);
        this.p.setStyle(Paint.Style.FILL);
    }

    private final void drawPopups(Canvas c) {
        if (this.popups.isEmpty()) {
            return;
        }
        this.p.setStyle(Paint.Style.FILL);
        this.p.setTextAlign(Paint.Align.CENTER);
        Typeface it = this.face;
        if (it != null) {
            this.p.setTypeface(it);
        }
        for (Popup q : this.popups) {
            float a = RangesKt.coerceIn(q.getLife() / 0.9f, 0.0f, 1.0f);
            float rise = (1.0f - a) * 0.25f;
            float d = Math.max(q.getD(), 0.4f);
            float x = px(q.getX(), d);
            float y = py(q.getZ() + rise, d);
            this.p.setTextSize((this.gF * 0.085f) / d);
            this.p.setColor(Color.argb((int) (120 * a), 0, 0, 0));
            c.drawText(q.getText(), x + 3.0f, 3.0f + y, this.p);
            this.p.setColor(Color.argb((int) (255 * a), Color.red(q.getColor()), Color.green(q.getColor()), Color.blue(q.getColor())));
            c.drawText(q.getText(), x, y, this.p);
        }
        this.p.setTextAlign(Paint.Align.LEFT);
    }

    private final void drawHud(Canvas c) {
        float d = this.UI_D;
        Typeface it = this.face;
        if (it != null) {
            this.p.setTypeface(it);
        }
        float pip = 0.058f;
        float gap = 0.016f;
        float total = (this.MAX_LIVES * 0.058f) + ((this.MAX_LIVES - 1) * 0.016f);
        this.p.setStyle(Paint.Style.FILL);
        int k = 0;
        int i = this.MAX_LIVES;
        while (k < i) {
            float x0 = ((-total) / 2) + (k * (pip + 0.016f));
            this.rect.set(px(x0, d), py(0.66f, d), px(x0 + pip, d), py(0.66f - (0.55f * pip), d));
            boolean on = k < this.lives;
            boolean low = this.lives <= 3;
            this.p.setColor(on ? low ? Color.rgb(255, 80, 90) : Color.rgb(30, 135, 255) : Color.argb(90, 89, 111, 134));
            c.drawRoundRect(this.rect, this.rect.height() * 0.45f, this.rect.height() * 0.45f, this.p);
            k++;
            pip = pip;
        }
        this.p.setTextAlign(Paint.Align.CENTER);
        float a1 = 0.0f;
        float cx = px(0.0f, d);
        this.p.setTextSize((this.gF * 0.062f) / d);
        this.p.setColor(-1);
        String str = String.format("%,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.score)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        c.drawText(KtDefaults.replace(str, ',', '.', false, 4, (Object) null), cx, py(-0.5f, d), this.p);
        this.p.setTextSize((this.gF * 0.04f) / d);
        this.p.setColor(Color.argb(235, 255, 214, 90));
        String str2 = String.format("%.1f%%   ·   x%d   ·   combo %d", Arrays.copyOf(new Object[]{Float.valueOf(accuracy()), Integer.valueOf(multAt(this.combo)), Integer.valueOf(this.combo)}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        c.drawText(str2, cx, py(-0.6f, d), this.p);
        this.p.setTextAlign(Paint.Align.LEFT);
        if (!this.walls.isEmpty()) {
            this.p.setColor(Color.argb(110, 117, 154, 189));
            this.rect.set(px(-0.62f, d), py((-0.78f) + 0.012f, d), px(0.62f, d), py((-0.78f) - 0.012f, d));
            c.drawRoundRect(this.rect, 6.0f, 6.0f, this.p);
            for (SongLibrary.Wall w : this.walls) {
                float front = ((w.getT() - this.T) * this.SPEED) + this.NOTE_PLANE;
                if (front > 5.0f) {
                    a1 = 0.0f;
                } else if ((w.getDur() * this.SPEED) + front >= a1) {
                    float a0 = RangesKt.coerceIn(wallX0(w), -0.62f, 0.62f);
                    float a2 = RangesKt.coerceIn(wallX1(w), -0.62f, 0.62f);
                    this.p.setColor(Color.argb(w.getType() == 0 ? 190 : 130, 255, 60, 90));
                    this.rect.set(px(a0, d), py((-0.78f) + 0.02f, d), px(a2, d), py((-0.78f) - 0.02f, d));
                    c.drawRect(this.rect, this.p);
                    gap = gap;
                    total = total;
                    a1 = 0.0f;
                }
            }
            float dx = RangesKt.coerceIn(dodgeX(), -0.62f, 0.62f);
            this.p.setColor(ducking() ? Color.rgb(255, 214, 90) : -1);
            c.drawCircle(px(dx, d), py(-0.78f, d), (this.gF * 0.018f) / d, this.p);
        }
        if (this.fpsShow && this.fpsVal > 0) {
            this.p.setStyle(Paint.Style.FILL);
            this.p.setTextAlign(Paint.Align.RIGHT);
            this.p.setTextSize((this.gF * 0.038f) / d);
            this.p.setColor(Color.argb(210, 99, 174, 255));
            c.drawText(this.fpsVal + " fps", px(0.78f, d), py(-0.84f, d), this.p);
            this.p.setTextAlign(Paint.Align.LEFT);
        }
    }
}
