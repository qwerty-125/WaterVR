package com.stormvr.app.vrroom;

import com.stormvr.app.PadKeys;
import com.stormvr.app.util.KtDefaults;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.app.Presentation;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.hardware.input.InputManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Choreographer;
import android.view.Display;
import android.view.InputDevice;
import android.view.KeyCharacterMap;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.google.ar.core.ArCoreApk;
import com.google.ar.core.CameraConfig;
import com.google.ar.core.CameraConfigFilter;
import com.google.ar.core.Config;
import com.google.ar.core.Session;
import com.stormvr.app.AppNav;
import com.stormvr.app.BleController;
import com.stormvr.app.BtForward;
import com.stormvr.app.ControllerHub;
import com.stormvr.app.ControllerPicker;
import com.stormvr.app.ControllerState;
import com.stormvr.app.ControllerUdp;
import com.stormvr.app.CrashLog;
import com.stormvr.app.ExtrasUi;
import com.stormvr.app.GamepadMap;
import com.stormvr.app.HandCameras;
import com.stormvr.app.HandPrefs;
import com.stormvr.app.HeadAttitude;
import com.stormvr.app.HeadExtras;
import com.stormvr.app.Immersive;
import com.stormvr.app.Prefs;
import com.stormvr.app.SPenUi;
import com.stormvr.app.SettingsActivity;
import com.stormvr.app.StormSaberCamera;
import com.stormvr.app.Ui;
import com.stormvr.app.applauncher.AppLauncher;
import com.stormvr.app.applauncher.AppLauncherPane;
import com.stormvr.app.applauncher.ExternalAppSession;
import com.stormvr.app.net.Discovery;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VrRoomActivity.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ô\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\f\n\u0002\b\u000b*\u0006M\u007f\u0083\u0001\u00ad\u0001\u0018\u0000 Ì\u00032\u00020\u0001:\bÌ\u0003Í\u0003Î\u0003Ï\u0003B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0080\u0002\u001a\u00030Ò\u00012\u0007\u0010\u0081\u0002\u001a\u00020\u0006H\u0002J\t\u0010\u0082\u0002\u001a\u00020\u0011H\u0002J\u0016\u0010\u0083\u0002\u001a\u00030Ò\u00012\n\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0085\u0002H\u0002J\u0013\u0010\u0086\u0002\u001a\u00030Ò\u00012\u0007\u0010\u0087\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010\u0088\u0002\u001a\u00030Ò\u00012\u0007\u0010\u0089\u0002\u001a\u00020\u0006H\u0002J\n\u0010\u008a\u0002\u001a\u00030Ò\u0001H\u0002J\u0013\u0010\u008b\u0002\u001a\u00030Ò\u00012\u0007\u0010\u008c\u0002\u001a\u00020\u000fH\u0002J\u0013\u0010\u008d\u0002\u001a\u00030Ò\u00012\u0007\u0010\u008e\u0002\u001a\u00020\u0011H\u0002J\n\u0010\u008f\u0002\u001a\u00030Ò\u0001H\u0002J\n\u0010\u0090\u0002\u001a\u00030Ò\u0001H\u0002J\n\u0010\u0091\u0002\u001a\u00030Ò\u0001H\u0002J\n\u0010\u0092\u0002\u001a\u00030Ò\u0001H\u0002J\u001d\u0010\u0093\u0002\u001a\u00030Ò\u00012\b\u0010\u0094\u0002\u001a\u00030Ù\u00012\u0007\u0010\u0095\u0002\u001a\u00020\u0006H\u0003J\n\u0010\u0096\u0002\u001a\u00030É\u0001H\u0002J\n\u0010\u0097\u0002\u001a\u00030Ò\u0001H\u0002J\u0016\u0010\u0098\u0002\u001a\u00030Ò\u00012\n\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0085\u0002H\u0002J\u0013\u0010\u0099\u0002\u001a\u00020\u00112\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0002J\n\u0010\u009c\u0002\u001a\u00030Ò\u0001H\u0002J\n\u0010\u009d\u0002\u001a\u00030Ò\u0001H\u0002J\u0013\u0010\u009e\u0002\u001a\u00020\u00112\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0016J\u0013\u0010\u009f\u0002\u001a\u00020\u00112\b\u0010 \u0002\u001a\u00030¡\u0002H\u0016J\u0012\u0010¢\u0002\u001a\u00020\u00062\u0007\u0010£\u0002\u001a\u00020\u0006H\u0002J\t\u0010¤\u0002\u001a\u00020\u0006H\u0002J\t\u0010¥\u0002\u001a\u00020\u0006H\u0002J\n\u0010¦\u0002\u001a\u00030Ò\u0001H\u0002J\u0015\u0010§\u0002\u001a\u00030Ò\u00012\t\b\u0002\u0010¨\u0002\u001a\u00020\u0011H\u0002J\n\u0010©\u0002\u001a\u00030Ò\u0001H\u0002J\n\u0010ª\u0002\u001a\u00030Ò\u0001H\u0002J\u0014\u0010«\u0002\u001a\u00030Ò\u00012\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0002J\t\u0010¬\u0002\u001a\u00020\u0006H\u0002J\n\u0010\u00ad\u0002\u001a\u00030Ò\u0001H\u0002J\n\u0010®\u0002\u001a\u00030Ò\u0001H\u0002J\u0014\u0010¯\u0002\u001a\u00030Ò\u00012\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0002J\t\u0010°\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010±\u0002\u001a\u00030Ò\u00012\u0007\u0010²\u0002\u001a\u00020!H\u0002J\u0012\u0010³\u0002\u001a\u00020\u00062\u0007\u0010´\u0002\u001a\u00020!H\u0002J6\u0010µ\u0002\u001a\u00020\u00112\u0007\u0010¶\u0002\u001a\u00020\u00062\u0007\u0010·\u0002\u001a\u00020\u00042\u0007\u0010¸\u0002\u001a\u00020\u00042\u0007\u0010¹\u0002\u001a\u00020\u00042\u0007\u0010º\u0002\u001a\u00020\u0015H\u0002J\n\u0010»\u0002\u001a\u00030Ò\u0001H\u0002J%\u0010¼\u0002\u001a\u00020\u00112\b\u0010½\u0002\u001a\u00030¾\u00022\u0007\u0010¿\u0002\u001a\u00020\u00042\u0007\u0010À\u0002\u001a\u00020\u0004H\u0002J\u0013\u0010Á\u0002\u001a\u00030Ò\u00012\u0007\u0010¶\u0002\u001a\u00020\u0006H\u0002J\t\u0010Â\u0002\u001a\u00020\u0006H\u0002J\u0013\u0010Ã\u0002\u001a\u00030Ò\u00012\u0007\u0010Ä\u0002\u001a\u00020\u001bH\u0002J\n\u0010Å\u0002\u001a\u00030Ò\u0001H\u0002J3\u0010Æ\u0002\u001a\u00030Ç\u00022\u0007\u0010È\u0002\u001a\u00020\u00062\u0007\u0010É\u0002\u001a\u00020\u00062\u0015\u0010Ê\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ò\u00010Ë\u0002H\u0002J\t\u0010Ì\u0002\u001a\u00020\u0004H\u0002J\t\u0010Í\u0002\u001a\u00020\u0011H\u0002J\u001c\u0010Î\u0002\u001a\u00030Ò\u00012\u0007\u0010¶\u0002\u001a\u00020\u00062\u0007\u0010º\u0002\u001a\u00020\u0015H\u0002J\u0012\u0010Ï\u0002\u001a\u00020!2\u0007\u0010²\u0002\u001a\u00020!H\u0002J(\u0010Ð\u0002\u001a\u00030Ò\u00012\u0007\u0010Ñ\u0002\u001a\u00020\u00062\u0007\u0010Ò\u0002\u001a\u00020\u00062\n\u0010Ó\u0002\u001a\u0005\u0018\u00010Ô\u0002H\u0015J\n\u0010Õ\u0002\u001a\u00030Ò\u0001H\u0017J\u0014\u0010Ö\u0002\u001a\u00030Ò\u00012\b\u0010×\u0002\u001a\u00030Ø\u0002H\u0016J\u0016\u0010Ù\u0002\u001a\u00030Ò\u00012\n\u0010Ú\u0002\u001a\u0005\u0018\u00010Û\u0002H\u0014J\n\u0010Ü\u0002\u001a\u00030Ò\u0001H\u0014J\u001c\u0010Ý\u0002\u001a\u00030Ò\u00012\u0007\u0010Þ\u0002\u001a\u00020\u00062\u0007\u0010ß\u0002\u001a\u00020\u0006H\u0002J\n\u0010à\u0002\u001a\u00030Ò\u0001H\u0014J3\u0010á\u0002\u001a\u00030Ò\u00012\u0007\u0010\u0081\u0002\u001a\u00020\u00062\u000f\u0010â\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0\t2\u0007\u0010ã\u0002\u001a\u00020-H\u0016¢\u0006\u0003\u0010ä\u0002J\n\u0010å\u0002\u001a\u00030Ò\u0001H\u0014J\u0016\u0010æ\u0002\u001a\u00030Ò\u00012\n\u0010\u0094\u0002\u001a\u0005\u0018\u00010Ù\u0001H\u0002J\u0013\u0010ç\u0002\u001a\u00030Ò\u00012\u0007\u0010è\u0002\u001a\u00020\u0011H\u0016J\u0012\u0010é\u0002\u001a\u00020\u00062\u0007\u0010\u0081\u0002\u001a\u00020\u0006H\u0002J&\u0010ê\u0002\u001a\u00030Ò\u00012\b\u0010ë\u0002\u001a\u00030ì\u00022\u0007\u0010í\u0002\u001a\u00020\u00112\u0007\u0010î\u0002\u001a\u00020\u0011H\u0002J\n\u0010ï\u0002\u001a\u00030Ò\u0001H\u0002J\u0013\u0010ð\u0002\u001a\u00030Ò\u00012\u0007\u0010¶\u0002\u001a\u00020\u0006H\u0002J\u0013\u0010ñ\u0002\u001a\u00030Ò\u00012\u0007\u0010\u008c\u0002\u001a\u00020\u000fH\u0002J\u0013\u0010ò\u0002\u001a\u00030Ò\u00012\u0007\u0010ó\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010ô\u0002\u001a\u00030Ò\u00012\u0007\u0010õ\u0002\u001a\u00020\u0006H\u0002J\u0013\u0010ö\u0002\u001a\u00030Ò\u00012\u0007\u0010÷\u0002\u001a\u00020\u0006H\u0002J\u001c\u0010ø\u0002\u001a\u00030Ò\u00012\u0007\u0010¶\u0002\u001a\u00020\u00062\u0007\u0010º\u0002\u001a\u00020\u0015H\u0002J\u0013\u0010ù\u0002\u001a\u00030Ò\u00012\u0007\u0010ú\u0002\u001a\u000208H\u0002J\n\u0010û\u0002\u001a\u00030Ò\u0001H\u0002J\n\u0010ü\u0002\u001a\u00030Ò\u0001H\u0002J\u001c\u0010ý\u0002\u001a\u00030Ò\u00012\u0007\u0010þ\u0002\u001a\u00020\u00062\u0007\u0010ÿ\u0002\u001a\u00020\u0011H\u0002J\n\u0010\u0080\u0003\u001a\u00030Ò\u0001H\u0002J\u0013\u0010\u0081\u0003\u001a\u00030Ò\u00012\u0007\u0010Ä\u0002\u001a\u00020\u001bH\u0002J\u0013\u0010\u0082\u0003\u001a\u00030Ò\u00012\u0007\u0010\u0083\u0003\u001a\u00020\u0011H\u0002J\u001c\u0010\u0084\u0003\u001a\u00030Ò\u00012\u0007\u0010¿\u0002\u001a\u00020\u00042\u0007\u0010\u0085\u0003\u001a\u00020\u0004H\u0002J%\u0010\u0086\u0003\u001a\u00030Ò\u00012\u0007\u0010¿\u0002\u001a\u00020\u00042\u0007\u0010\u0085\u0003\u001a\u00020\u00042\u0007\u0010£\u0002\u001a\u00020\u0004H\u0002J\u0013\u0010\u0087\u0003\u001a\u00030Ò\u00012\u0007\u0010\u008e\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010\u0088\u0003\u001a\u00030Ò\u00012\u0007\u0010\u008e\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010\u0089\u0003\u001a\u00030Ò\u00012\u0007\u0010\u008a\u0003\u001a\u00020\u0006H\u0002J\u0013\u0010\u008b\u0003\u001a\u00030Ò\u00012\u0007\u0010\u008c\u0003\u001a\u00020\u0011H\u0002J\n\u0010\u008d\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010\u008e\u0003\u001a\u00030Ò\u0001H\u0002J\u0013\u0010\u008f\u0003\u001a\u00030Ò\u00012\u0007\u0010\u008e\u0002\u001a\u00020\u0011H\u0002J\u0013\u0010\u0090\u0003\u001a\u00030Ò\u00012\u0007\u0010\u0091\u0003\u001a\u00020\u0006H\u0002J\n\u0010\u0092\u0003\u001a\u00030Ò\u0001H\u0002J\u0019\u0010\u0093\u0003\u001a\u00030Ò\u00012\r\u0010\u0094\u0003\u001a\b0\u0095\u0003j\u0003`\u0096\u0003H\u0002J\n\u0010\u0097\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010\u0098\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010\u0099\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010\u009a\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010\u009b\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010\u009c\u0003\u001a\u00030Ò\u0001H\u0002J\t\u0010\u009d\u0003\u001a\u00020\u0011H\u0002J\n\u0010\u009e\u0003\u001a\u00030Ò\u0001H\u0002J\u0013\u0010\u009f\u0003\u001a\u00030Ò\u00012\u0007\u0010 \u0003\u001a\u00020\u0006H\u0002J\n\u0010¡\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¢\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010£\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¤\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¥\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¦\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010§\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¨\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010©\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010ª\u0003\u001a\u00030Ò\u0001H\u0002J\u0013\u0010«\u0003\u001a\u00030Ò\u00012\u0007\u0010\u0094\u0002\u001a\u00020!H\u0002J\n\u0010¬\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010\u00ad\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010®\u0003\u001a\u00030Ò\u0001H\u0002J\u0013\u0010¯\u0003\u001a\u00030Ò\u00012\u0007\u0010÷\u0002\u001a\u00020\u0006H\u0002J\t\u0010°\u0003\u001a\u00020\u0011H\u0002J\u001c\u0010±\u0003\u001a\u00030Ò\u00012\u0007\u0010²\u0003\u001a\u00020\u00062\u0007\u0010¶\u0002\u001a\u00020\u0006H\u0002J\u0014\u0010³\u0003\u001a\u00030Ò\u00012\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0002J\n\u0010´\u0003\u001a\u00030Ò\u0001H\u0002J\u0013\u0010µ\u0003\u001a\u00030Ò\u00012\u0007\u0010\u0094\u0002\u001a\u00020!H\u0002J\u0013\u0010¶\u0003\u001a\u00030Ò\u00012\u0007\u0010ú\u0002\u001a\u000208H\u0002J\n\u0010·\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¸\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¹\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010º\u0003\u001a\u00030Ò\u0001H\u0002J\u0013\u0010»\u0003\u001a\u00030Ò\u00012\u0007\u0010ú\u0002\u001a\u000208H\u0002J\n\u0010¼\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010½\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¾\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010¿\u0003\u001a\u00030Ò\u0001H\u0002J\n\u0010À\u0003\u001a\u00030Ò\u0001H\u0002J%\u0010Á\u0003\u001a\u00030Ò\u00012\u0007\u0010Â\u0003\u001a\u00020!2\u0007\u0010²\u0002\u001a\u00020!2\u0007\u0010Ã\u0003\u001a\u000208H\u0002J\u0014\u0010Ä\u0003\u001a\u00030Ò\u00012\b\u0010Ä\u0002\u001a\u00030Å\u0003H\u0002J\u0014\u0010Æ\u0003\u001a\u00030Ò\u00012\b\u0010Ç\u0003\u001a\u00030¡\u0002H\u0002J\u0013\u0010È\u0003\u001a\u00030Ò\u00012\u0007\u0010\u0081\u0002\u001a\u00020\u0006H\u0002J\n\u0010É\u0003\u001a\u00030Ò\u0001H\u0002J\u0012\u0010Ê\u0003\u001a\u00020\u00042\u0007\u0010Ë\u0003\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R\u000e\u0010+\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u00020MX\u0082\u0004¢\u0006\u0004\n\u0002\u0010NR\u000e\u0010O\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010V\u001a\b\u0012\u0004\u0012\u00020!0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010WR\u000e\u0010X\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00150\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R\u000e\u0010g\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020|X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010~\u001a\u00020\u007fX\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0080\u0001R\u000f\u0010\u0081\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0082\u0001\u001a\u00030\u0083\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0084\u0001R\u000f\u0010\u0085\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0087\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u000f\u0010\u008d\u0001\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0096\u0001\u001a\n\u0018\u00010\u0097\u0001R\u00030\u0098\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010§\u0001\u001a\u00030¨\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0001\u0010\u008c\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u0013\u0010¬\u0001\u001a\u00030\u00ad\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010®\u0001R\u000f\u0010¯\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010°\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010±\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010²\u0001\u001a\u00030³\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000f\u0010´\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010µ\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u000204X\u0082.¢\u0006\u0002\n\u0000R\"\u0010º\u0001\u001a\u0005\u0018\u00010»\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R\u000f\u0010À\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010È\u0001\u001a\u00030É\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ë\u0001\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010Ì\u0001\u001a\u00030Í\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Î\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ï\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010Ð\u0001\u001a\f\u0012\u0005\u0012\u00030Ò\u0001\u0018\u00010Ñ\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ó\u0001\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ô\u0001\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010×\u0001\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Ø\u0001\u001a\u0005\u0018\u00010Ù\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Ú\u0001\u001a\u0005\u0018\u00010Û\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ü\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ý\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Þ\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010ß\u0001\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010à\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010á\u0001\u001a\u0005\u0018\u00010â\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ã\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010ä\u0001\u001a\u0005\u0018\u00010å\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010æ\u0001\u001a\u0005\u0018\u00010ç\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010è\u0001\u001a\u0005\u0018\u00010é\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ê\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010ë\u0001\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010ì\u0001\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010í\u0001\u001a\u0005\u0018\u00010î\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010ï\u0001\u001a\u0005\u0018\u00010ð\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010ñ\u0001\u001a\u00030ò\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010ó\u0001\u001a\u00030ô\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0015\u0010õ\u0001\u001a\b0ö\u0001j\u0003`÷\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010ø\u0001\u001a\u0005\u0018\u00010ù\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ú\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010û\u0001\u001a\u0005\u0018\u00010ü\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ý\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010þ\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ÿ\u0001\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Ð\u0003"}, d2 = {"Lcom/stormvr/app/vrroom/VrRoomActivity;", "Landroid/app/Activity;", "()V", "CLICK_MOVE_PX", "", "REQ_SONG_DIR", "", "REQ_SONG_ZIP", "aimFilter", "", "Lcom/stormvr/app/vrroom/CursorFilter;", "[Lcom/stormvr/app/vrroom/CursorFilter;", "appLauncher", "Lcom/stormvr/app/applauncher/AppLauncher;", "arSession", "Lcom/google/ar/core/Session;", "autoSession", "", "axL2", "axR2", "bp", "", "browserDpi", "buildingSecond", "cam2", "Lcom/stormvr/app/StormSaberCamera;", "ctxOther", "Lcom/stormvr/app/vrroom/VrRoomActivity$TvCtx;", "curInit", "", "curS", "curZ", "currentUrl", "", "customCb", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "customView", "Landroid/view/View;", "dOffS0", "dOffZ0", "dOrb0", "[[F", "dRay0", "dSide", "dSliderIdx", "", "dStartAx", "dStartAz", "dStartW", "dStartWx", "dStartWz", "diagLabel", "Landroid/widget/TextView;", "downAt", "", "downTime", "", "downX", "downY", "drag", "dragOn", "dwellFired", "dwellHoldUntil", "dwellKey", "dwellStart", "dzInit", "dzS", "dzZ", "exQ", "extras", "Lcom/stormvr/app/HeadExtras;", "fAim", "Lcom/stormvr/app/vrroom/FingerAim;", "fingerCtl", "flashUntil", "fpsSteps", "frameCb", "com/stormvr/app/vrroom/VrRoomActivity$frameCb$1", "Lcom/stormvr/app/vrroom/VrRoomActivity$frameCb$1;", "frzS", "frzZ", "gazeOn", "glView", "Landroid/opengl/GLSurfaceView;", "gripHeld", "gripMapBits", "gripMapNames", "[Ljava/lang/String;", "hState", "handCamUsed", "hatDx", "hatDy", "hatNext", "hatRawUp", "hatUpSwallow", "hatX", "hatY", "hitTmp", "homeUrl", "hrInit", "hrPitch", "hrYaw", "hsDir", "hsHave", "hsOn", "hubCalAt", "hubChordPrev", "hubFollowRot", "hubHave", "hubHit", "hubInvPitch", "hubInvYaw", "hubLastMs", "hubPad", "hubPrevBtn", "hubRecenterSeen", "hubSInit", "hubSP", "hubSY", "hubScrollNext", "hubSkipPrompt", "hubYaw0", "hudSig", "imeHandler", "Landroid/os/Handler;", "imeWas", "imeWatch", "com/stormvr/app/vrroom/VrRoomActivity$imeWatch$1", "Lcom/stormvr/app/vrroom/VrRoomActivity$imeWatch$1;", "imeWatching", "inputListener", "com/stormvr/app/vrroom/VrRoomActivity$inputListener$1", "Lcom/stormvr/app/vrroom/VrRoomActivity$inputListener$1;", "installRequested", "kbTargetUrl", "kcm", "Landroid/view/KeyCharacterMap;", "getKcm", "()Landroid/view/KeyCharacterMap;", "kcm$delegate", "Lkotlin/Lazy;", "keyDx", "keyDy", "keyL2", "keyR2", "keyUpSwallow", "lastFrameNs", "lastHud", "lastMx", "lastMy", "mcastLock", "Landroid/net/wifi/WifiManager$MulticastLock;", "Landroid/net/wifi/WifiManager;", "mouseLaser", "offS", "offZ", "padBtns", "padMode", "pcLink", "Lcom/stormvr/app/vrroom/PcLink;", "pokeDown", "pokeFront", "pres", "Landroid/app/Presentation;", "prevFilter", "prevPressed", "pt", "radial", "Lcom/stormvr/app/vrroom/RadialController;", "getRadial", "()Lcom/stormvr/app/vrroom/RadialController;", "radial$delegate", "radialHost", "com/stormvr/app/vrroom/VrRoomActivity$radialHost$1", "Lcom/stormvr/app/vrroom/VrRoomActivity$radialHost$1;", "rayTmp", "refS", "refZ", "renderer", "Lcom/stormvr/app/vrroom/VrRenderer;", "returningFromHandCfg", "saQ", "saberFixedPref", "saberHandsOn", "saberHandsSession", "scaleLabel", "screenSource", "Lcom/stormvr/app/vrroom/VrRoomActivity$ScreenSource;", "getScreenSource", "()Lcom/stormvr/app/vrroom/VrRoomActivity$ScreenSource;", "setScreenSource", "(Lcom/stormvr/app/vrroom/VrRoomActivity$ScreenSource;)V", "selectChord", "selectHeld", "selectSent", "showFps", "sigKb", "sigTb", "startChord", "startHeld", "startPanel", "Landroid/widget/LinearLayout;", "startSent", "startWrap", "state", "Lcom/stormvr/app/vrroom/VrState;", "steamVrPendingFs", "steamVrSession", "stereoBigRefresh", "Lkotlin/Function0;", "", "t0Ns", "tDown", "tX", "tY", "tbFlashUntil", "texSurface", "Landroid/view/Surface;", "thermal", "Lcom/stormvr/app/vrroom/ThermalGovernor;", "thermalLevel", "tmp", "tmp2", "trackLabel", "trackSession", "tracker", "Lcom/stormvr/app/vrroom/HandTracker;", "tvApp", "tvApps", "Lcom/stormvr/app/applauncher/AppLauncherPane;", "tvBox", "Landroid/widget/FrameLayout;", "tvCtl", "Landroid/widget/ScrollView;", "tvDpi", "tvHome", "tvHomeBtn", "tvMoon", "Lcom/stormvr/app/vrroom/MoonlightPane;", "tvSaber", "Lcom/stormvr/app/vrroom/StormSaberPane;", "ui", "Lcom/stormvr/app/vrroom/VrUi;", "urlField", "Landroid/widget/EditText;", "urlText", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "vd", "Landroid/hardware/display/VirtualDisplay;", "vrMode", "web", "Landroid/webkit/WebView;", "webPadConnected", "webPadDirty", "widthIdx", "appKey", "code", "appLive", "applyCardboard", "p", "Lcom/stormvr/app/vrroom/CardboardViewer$Params;", "applyDefaultPadMode", "onEnter", "applyDisplayRate", "fps", "applyExtras", "applyFocus", "sess", "applyImmersive", "on", "applyLite", "applyPerf", "applyTvVisibility", "backspace", "buildBrowser", "s", "dpi", "buildStartPanel", "cardboardLoad", "cardboardSave", "cbHudTouch", "ev", "Landroid/view/MotionEvent;", "clearTv", "closeScreen2", "dispatchGenericMotionEvent", "dispatchKeyEvent", "e0", "Landroid/view/KeyEvent;", "dp", "v", "dpiFor", "effectiveFps", "enterKey", "enterVr", "fullscreen", "exitVr", "exitWebFullscreen", "fingerTouch", "fixedRotation", "flushPendingPad", "flushWebPad", "forwardFullscreenTouch", "gamepadConnected", "go", "text", "gripMapGet", "key", "handAimPoint", "i", "px", "py", "pz", "out", "hoverMouse", "inRect", "g", "Lcom/stormvr/app/vrroom/Geom;", "x", "z", "interact", "landscapeOri", "loadFrom", "c", "loadPrefs", "makeBar", "Landroid/widget/SeekBar;", "maxV", "value", "onChange", "Lkotlin/Function1;", "maxDisplayHz", "moonLive", "mousePos", "normalizeUrl", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onDpad", "dx", "dy", "onPause", "onRequestPermissionsResult", "perms", "res", "(I[Ljava/lang/String;[I)V", "onResume", "onTexSurface", "onWindowFocusChanged", "hasFocus", "padBit", "padButton", "b", "Lcom/stormvr/app/vrroom/VrRoomActivity$PadBtn;", "down", "first", "padSend", "pick", "pickCameraConfig", "pickSongs", "folder", "pressKey", "idx", "radialAction", "id", "rayAngles", "refreshStatus", "now", "refreshUi", "releaseTouches", "s0LaserOff", "k", "off", "savePrefs", "saveTo", "scrollPage", "up", "sendHover", "y", "sendScroll", "setHubPad", "setPadMode", "setRoomTheme", "n", "setScreenHidden", "h", "showCardboardDialog", "showDistortionDialog", "showKeyboard", "showTv", "app", "startAr", "startCam2Hands", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "startHands", "startHub", "startImeWatch", "startNotices", "startPcLink", "startPerf", "steamBlocking", "steamVrMode", "stepScale", "delta", "stopAr", "stopHands", "stopHub", "stopImeWatch", "stopNotices", "stopPcLink", "stopPerf", "swapScreens", "teardownBrowser", "tickExtras", "toast", "toggleAllScreens", "toggleScreen2", "toggleStereoShortcut", "toolbarAction", "touchAny", "touchEvent", "kind", "touchTarget", "trackUiTick", "typeText", "updateDwell", "updateFingerControllers", "updateGaze", "updateHandSabers", "updateHandsAndTriggers", "updateHubControllers", "updateHubPad", "updatePoke", "updateScaleLabel", "updateSepFrac", "updateTriggers", "vrNotice", "title", "ms", "webChar", "", "webDispatchKey", "e", "webKey", "webPadOff", "wrap180", "a", "Companion", "PadBtn", "ScreenSource", "TvCtx", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VrRoomActivity extends Activity {
    private static final String DESKTOP_UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
    private static final int D_KBMOVE = 5;
    private static final int D_MOUSE = 1;
    private static final int D_MOVE = 3;
    private static final int D_NONE = 0;
    private static final int D_RESIZE = 2;
    private static final int D_SLIDER = 6;
    public static final String EXTRA_AUTO_ENTER = "autoenter";
    public static final String EXTRA_SABER = "saberhands";
    public static final String EXTRA_SABER_FULLSCREEN = "saberfs";
    public static final String EXTRA_STEAMVR_ROOM = "steamvrroom";
    public static final String EXTRA_TRACK_ONLY = "trackonly";
    private static final String HOOK_JS = "(function(){if(window.__vrHook)return;window.__vrHook=1;function ed(t){if(!t)return false;var n=(t.tagName||'').toLowerCase();return n==='textarea'||(n==='input'&&!/^(button|checkbox|radio|submit|reset|file|image|range|color)$/i.test(t.type||'text'))||t.isContentEditable;}document.addEventListener('focusin',function(e){VR.onFocus(ed(e.target));},true);document.addEventListener('focusout',function(){setTimeout(function(){if(!ed(document.activeElement))VR.onFocus(false);},80);},true);})();";
    private static final String PAD_JS = "(function(){if(window.__spInit)return;window.__spInit=1;var on=false,P={b:[],a:[0,0,0,0]};for(var i=0;i<17;i++)P.b.push(0);function snap(){var bs=[];for(var i=0;i<17;i++){var v=P.b[i];bs.push({pressed:v>0.5,touched:v>0.05,value:v});}return {id:'Xbox 360 Controller (STANDARD GAMEPAD Vendor: 045e Product: 028e)',index:0,connected:true,mapping:'standard',timestamp:performance.now(),axes:P.a.slice(),buttons:bs,vibrationActuator:null,hapticActuators:[]};}navigator.getGamepads=function(){return on?[snap(),null,null,null]:[null,null,null,null];};function fire(t){try{var e=new Event(t);e.gamepad=snap();window.dispatchEvent(e);}catch(x){}}window.__sp=function(b,a){for(var i=0;i<17;i++)P.b[i]=b[i]||0;P.a=a;if(!on){on=true;fire('gamepadconnected');}};window.__spOff=function(){if(on){on=false;fire('gamepaddisconnected');}};})();";
    private final float CLICK_MOVE_PX;
    private final int REQ_SONG_DIR;
    private final int REQ_SONG_ZIP;
    private final CursorFilter[] aimFilter;
    AppLauncher appLauncher;
    private Session arSession;
    private boolean screenOn;
    /** Modo leve com que a câmera atual foi escolhida. */
    private boolean camLight;
    private Ui.ChoiceBox perfBox;
    /** Repassa os ajustes do perfil escolhido para os controles do painel. */
    private Runnable perfSync;
    private Switch lightSwitch;
    private boolean autoSession;
    private float axL2;
    private float axR2;
    private final float[] bp;
    private int browserDpi;
    private boolean buildingSecond;
    private StormSaberCamera cam2;
    private TvCtx ctxOther;
    private final boolean[] curInit;
    private final float[] curS;
    private final float[] curZ;
    private WebChromeClient.CustomViewCallback customCb;
    private View customView;
    private final float[][] dOrb0;
    private final float[][] dRay0;
    private TextView diagLabel;
    private final long[] downAt;
    private long downTime;
    private final float[] downX;
    private final float[] downY;
    private final boolean[] dragOn;
    private boolean dwellFired;
    private long dwellHoldUntil;
    private int dwellKey;
    private long dwellStart;
    private final boolean[] dzInit;
    private final float[] dzS;
    private final float[] dzZ;
    private final float[] exQ;
    HeadExtras extras;
    private final FingerAim fAim;
    private volatile boolean fingerCtl;
    private long flashUntil;
    private final int[] fpsSteps;
    private final Choreographer.FrameCallback frameCb;
    private final float[] frzS;
    private final float[] frzZ;
    private boolean gazeOn;
    private GLSurfaceView glView;
    private final int[] gripMapBits;
    private final String[] gripMapNames;
    private final int[] hState;
    private volatile String handCamUsed;
    private int hatDx;
    private int hatDy;
    private long hatNext;
    private boolean hatRawUp;
    private boolean hatUpSwallow;
    private float hatX;
    private float hatY;
    private final float[] hitTmp;
    private final boolean[] hrInit;
    private final float[] hrPitch;
    private final float[] hrYaw;
    private final float[][] hsDir;
    private final boolean[] hsHave;
    private final boolean[] hsOn;
    private final long[] hubCalAt;
    private final boolean[] hubChordPrev;
    private volatile boolean hubFollowRot;
    private final boolean[] hubHave;
    private final float[] hubHit;
    private boolean hubInvPitch;
    private boolean hubInvYaw;
    private long hubLastMs;
    private boolean hubPad;
    private final int[] hubPrevBtn;
    private boolean hubRecenterSeen;
    private final boolean[] hubSInit;
    private final float[] hubSP;
    private final float[] hubSY;
    private long hubScrollNext;
    private final boolean[] hubSkipPrompt;
    private final float[] hubYaw0;
    private String hudSig;
    final Handler imeHandler;
    boolean imeWas;
    private final VrRoomActivity$imeWatch$1 imeWatch;
    boolean imeWatching;
    private final InputManager.InputDeviceListener inputListener;
    private boolean installRequested;
    private boolean kbTargetUrl;

    /* JADX INFO: renamed from: kcm$delegate, reason: from kotlin metadata */
    private final Lazy kcm;
    private float keyDx;
    private float keyDy;
    private boolean keyL2;
    /** Botões escolhidos para clicar que estão apertados agora, um bit por botão. */
    private int clickL;
    private int clickR;
    private boolean keyR2;
    private boolean keyUpSwallow;
    private long lastFrameNs;
    private long lastHud;
    private float lastMx;
    private float lastMy;
    private WifiManager.MulticastLock mcastLock;
    private final float[] offS;
    private final float[] offZ;
    private int padBtns;
    private boolean padMode;
    private PcLink pcLink;
    private final boolean[] pokeDown;
    private final float[] pokeFront;
    private Presentation pres;
    private int prevFilter;
    private final float[] pt;

    /* JADX INFO: renamed from: radial$delegate, reason: from kotlin metadata */
    private final Lazy radial;
    private final VrRoomActivity$radialHost$1 radialHost;
    private final float[] rayTmp;
    private final float[] refS;
    private final float[] refZ;
    private VrRenderer renderer;
    private boolean returningFromHandCfg;
    private final float[] saQ;
    private volatile boolean saberFixedPref;
    private boolean saberHandsOn;
    private boolean saberHandsSession;
    private TextView scaleLabel;
    private TextView camZoomLabel;
    private SeekBar camZoomBar;
    private volatile ScreenSource screenSource;
    private boolean selectChord;
    private boolean selectHeld;
    private boolean selectSent;
    private boolean showFps;
    private int sigKb;
    private int sigTb;
    private boolean startChord;
    private boolean startHeld;
    private LinearLayout startPanel;
    private boolean startSent;
    private View startWrap;
    private boolean steamVrPendingFs;
    private volatile boolean steamVrSession;
    private Function0<Unit> stereoBigRefresh;
    private final long t0Ns;
    private final boolean[] tDown;
    private final float[] tX;
    private final float[] tY;
    private long tbFlashUntil;
    private volatile Surface texSurface;
    private ThermalGovernor thermal;
    private int thermalLevel;
    private final float[] tmp;
    private final float[] tmp2;
    private TextView trackLabel;
    private boolean trackSession;
    private HandTracker tracker;
    private int tvApp;
    private AppLauncherPane tvApps;
    private FrameLayout tvBox;
    private ScrollView tvCtl;
    private int tvDpi;
    private View tvHome;
    private View tvHomeBtn;
    private MoonlightPane tvMoon;
    private StormSaberPane tvSaber;
    private EditText urlField;
    private final StringBuilder urlText;
    private VirtualDisplay vd;
    boolean vrMode;
    private WebView web;
    private boolean webPadConnected;
    private boolean webPadDirty;
    private static final int[] WIDTHS = {960, 1100, ExternalAppSession.W, 1440, 1600, 1920};
    final VrState state = new VrState();
    private final VrUi ui = new VrUi();
    private int widthIdx = 2;
    private String homeUrl = "https://www.google.com";
    private volatile String currentUrl = "";
    private final boolean[] prevPressed = new boolean[2];
    private final int[] dSliderIdx = new int[2];
    private final int[] drag = new int[2];
    private int mouseLaser = -1;
    private final boolean[] gripHeld = new boolean[2];
    private final float[] dSide = new float[2];
    private final float[] dStartW = new float[2];
    private final float[] dStartAx = new float[2];
    private final float[] dStartAz = new float[2];
    private final float[] dOffS0 = new float[2];
    private final float[] dOffZ0 = new float[2];
    private final float[] dStartWx = new float[2];
    private final float[] dStartWz = new float[2];

    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/stormvr/app/vrroom/VrRoomActivity$PadBtn;", "", "(Ljava/lang/String;I)V", "A", "B", "X", "Y", "START", "SELECT", "L1", "R1", "THUMB", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private enum PadBtn {
        A,
        B,
        X,
        Y,
        START,
        SELECT,
        L1,
        R1,
        THUMB;


    }

    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/stormvr/app/vrroom/VrRoomActivity$ScreenSource;", "", "attach", "", "surface", "Landroid/view/Surface;", "width", "", "height", "detach", "touch", "ev", "Landroid/view/MotionEvent;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface ScreenSource {
        void attach(Surface surface, int width, int height);

        void detach();

        void touch(MotionEvent ev);
    }

    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PadBtn.values().length];
            try {
                iArr[PadBtn.A.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PadBtn.X.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PadBtn.Y.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[PadBtn.B.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[PadBtn.START.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[PadBtn.SELECT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[PadBtn.L1.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[PadBtn.R1.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[PadBtn.THUMB.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r2v23, types: [com.stormvr.app.vrroom.VrRoomActivity$frameCb$1] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.stormvr.app.vrroom.VrRoomActivity$inputListener$1] */
    public VrRoomActivity() {
        float[][] fArr = new float[2][];
        for (int i = 0; i < 2; i++) {
            fArr[i] = new float[2];
        }
        this.dRay0 = fArr;
        float[][] fArr2 = new float[2][];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = new float[2];
        }
        this.dOrb0 = fArr2;
        this.rayTmp = new float[2];
        this.hrYaw = new float[2];
        this.hrInit = new boolean[2];
        this.hrPitch = new float[2];
        this.lastMx = -1.0f;
        this.lastMy = -1.0f;
        this.tmp = new float[2];
        this.urlText = new StringBuilder();
        this.kcm = LazyKt.lazy(new Function0<KeyCharacterMap>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$kcm$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final KeyCharacterMap invoke() {
                return KeyCharacterMap.load(-1);
            }
        });
        this.tvDpi = 160;
        this.prevFilter = -1;
        this.fpsSteps = new int[]{30, 45, 60, 90, 120, 144, 165};
        this.inputListener = new InputManager.InputDeviceListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$inputListener$1
            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceAdded(int deviceId) {
                InputDevice d = InputDevice.getDevice(deviceId);
                if (d != null && !d.isVirtual() && (d.getSources() & 1025) == 1025) {
                    VrRoomActivity.this.applyDefaultPadMode(false);
                }
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceRemoved(int deviceId) {
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceChanged(int deviceId) {
            }
        };
        this.handCamUsed = "";
        this.hubYaw0 = new float[2];
        this.hubHave = new boolean[2];
        this.hubPrevBtn = new int[2];
        this.hubCalAt = new long[2];
        this.hubSkipPrompt = new boolean[2];
        this.hubHit = new float[2];
        this.dwellKey = -1;
        float[][] fArr3 = new float[2][];
        for (int i3 = 0; i3 < 2; i3++) {
            fArr3[i3] = new float[3];
        }
        this.hsDir = fArr3;
        this.hsHave = new boolean[2];
        this.hsOn = new boolean[2];
        this.REQ_SONG_ZIP = 8801;
        this.REQ_SONG_DIR = 8802;
        this.exQ = new float[4];
        this.saQ = new float[4];
        this.fingerCtl = true;
        this.fAim = new FingerAim(40.0f, 28.0f);
        this.hubChordPrev = new boolean[2];
        this.gripMapBits = new int[]{0, 256, 512, 4096, 8192, 16384, 32768, 16, 32, 64, 128};
        this.gripMapNames = new String[]{"nenhum", "LB", "RB", "A", "B", "X", "Y", "Start", "Select", "L3", "R3"};
        this.hubSY = new float[2];
        this.hubSP = new float[2];
        this.hubSInit = new boolean[2];
        this.radialHost = new VrRoomActivity$radialHost$1(this);
        this.radial = LazyKt.lazy(new Function0<RadialController>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$radial$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final RadialController invoke() {
                return new RadialController(VrRoomActivity.this.state, VrRoomActivity.this.ui, VrRoomActivity.this.radialHost);
            }
        });
        this.frameCb = new Choreographer.FrameCallback() { // from class: com.stormvr.app.vrroom.VrRoomActivity$frameCb$1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long frameTimeNanos) {
                try {
                    doFrameInner(frameTimeNanos);
                } catch (Throwable t) {
                    CrashLog crashLog = CrashLog.INSTANCE;
                    Context applicationContext = VrRoomActivity.this.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    crashLog.soft(applicationContext, "doFrame", t);
                    if (VrRoomActivity.this.vrMode) {
                        Choreographer.getInstance().postFrameCallback(this);
                    }
                }
            }

            private final void doFrameInner(long frameTimeNanos) throws Throwable {
                if (VrRoomActivity.this.vrMode) {
                    float dt = VrRoomActivity.this.lastFrameNs == 0 ? 0.016f : (frameTimeNanos - VrRoomActivity.this.lastFrameNs) / 1.0E9f;
                    VrRoomActivity.this.lastFrameNs = frameTimeNanos;
                    long now = SystemClock.uptimeMillis();
                    VrRoomActivity.this.state.setRotation(VrRoomActivity.this.fixedRotation());
                    boolean z = true;
                    if (!VrRoomActivity.this.padMode) {
                        if (!VrRoomActivity.this.state.getKbVisible()) {
                            float dx = !((VrRoomActivity.this.hatX > 0.0f ? 1 : (VrRoomActivity.this.hatX == 0.0f ? 0 : -1)) == 0) ? VrRoomActivity.this.hatX : VrRoomActivity.this.keyDx;
                            float dy = !((VrRoomActivity.this.hatY > 0.0f ? 1 : (VrRoomActivity.this.hatY == 0.0f ? 0 : -1)) == 0) ? VrRoomActivity.this.hatY : VrRoomActivity.this.keyDy;
                            if (!(dy == 0.0f)) {
                                VrRoomActivity.this.state.setWidth(RangesKt.coerceIn(VrRoomActivity.this.state.getWidth() - ((dy * 1.5f) * dt), 1.2f, 7.5f));
                            }
                            if (!(dx == 0.0f)) {
                                VrRoomActivity.this.state.setDistance(RangesKt.coerceIn(VrRoomActivity.this.state.getDistance() + (dx * 1.5f * dt), 1.5f, 4.5f));
                            }
                        } else if ((VrRoomActivity.this.hatDx != 0 || VrRoomActivity.this.hatDy != 0) && now >= VrRoomActivity.this.hatNext) {
                            VrRoomActivity.this.onDpad(VrRoomActivity.this.hatDx, VrRoomActivity.this.hatDy);
                            VrRoomActivity.this.hatNext = ((long) 110) + now;
                        }
                    }
                    if (VrRoomActivity.this.steamVrSession) {
                        MoonlightPane moonlightPane = VrRoomActivity.this.tvMoon;
                        if (moonlightPane != null) {
                            MoonlightPane moonlightPane2 = VrRoomActivity.this.tvMoon;
                            moonlightPane.setBlockInput(moonlightPane2 != null && moonlightPane2.getStreaming());
                        }
                        if (!VrRoomActivity.this.trackSession && !VrRoomActivity.this.state.getFullscreen() && !VrRoomActivity.this.steamVrPendingFs) {
                            VrRoomActivity.this.steamVrSession = false;
                            MoonlightPane moonlightPane3 = VrRoomActivity.this.tvMoon;
                            if (moonlightPane3 != null) {
                                moonlightPane3.setBlockInput(false);
                            }
                        }
                    }
                    if (VrRoomActivity.this.state.getFullscreen() && VrRoomActivity.this.tvApp != 3) {
                        z = false;
                    }
                    boolean roomLogic = z;
                    if (!VrRoomActivity.this.state.getFullscreen()) {
                        VrRoomActivity.this.moveSticks(dt);
                        VrRoomActivity.this.updateHandsAndTriggers();
                        VrRoomActivity.this.getRadial().update(now);
                    } else if (roomLogic) {
                        VrRoomActivity.this.updateHandsAndTriggers();
                    }
                    VrRoomActivity.this.updateHubControllers(now);
                    VrRoomActivity.this.updatePadRest(now);
                    if (roomLogic) {
                        VrRoomActivity.this.updateFingerControllers();
                        VrRoomActivity.this.updateHandSabers();
                        VrRoomActivity.this.updatePadMotion(now);
                        VrRoomActivity.this.updateStickLasers(now);
                    }
                    if (VrRoomActivity.this.padMode || VrRoomActivity.this.hubPad) {
                        VrRoomActivity.this.flushWebPad();
                    }
                    VrRoomActivity.this.tickExtras();
                    VrRoomActivity.this.tickSafeArea();
                    VrRoomActivity.this.tickObstacle();
                    VrRoomActivity.this.tickDiag(now);
                    if (!VrRoomActivity.this.state.getFullscreen() || roomLogic) {
                        VrRoomActivity.this.updateGaze();
                        VrRoomActivity.this.state.updateGeom();
                        for (int i4 = 0; i4 < 2; i4++) {
                            VrRoomActivity.this.pick(i4);
                        }
                        VrRoomActivity.this.updateDwell(now);
                        VrRoomActivity.this.updatePoke();
                        for (int i5 = 0; i5 < 2; i5++) {
                            VrRoomActivity.this.interact(i5);
                        }
                        if (!VrRoomActivity.this.vrMode) {
                            return;
                        }
                        VrRoomActivity.this.updateGestures(now);
                        VrRoomActivity.this.state.updateGeom();
                        VrRoomActivity.this.hoverMouse();
                    } else {
                        for (int i6 = 0; i6 < 2; i6++) {
                            VrRoomActivity.this.state.getPressed()[i6] = false;
                            VrRoomActivity.this.state.getCtlFree()[i6] = false;
                        }
                    }
                    if (VrRoomActivity.this.ui.getKbFlash() != -1 && now > VrRoomActivity.this.flashUntil) {
                        VrRoomActivity.this.ui.setKbFlash(-1);
                    }
                    if (VrRoomActivity.this.ui.getTbFlash() != -1 && now > VrRoomActivity.this.tbFlashUntil) {
                        VrRoomActivity.this.ui.setTbFlash(-1);
                    }
                    if (!VrRoomActivity.this.state.getFullscreen()) {
                        VrRoomActivity.this.refreshUi();
                    }
                    VrRoomActivity.this.refreshStatus(now);
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        };
        this.hudSig = "";
        this.hitTmp = new float[2];
        this.bp = new float[3];
        this.tmp2 = new float[2];
        this.t0Ns = System.nanoTime();
        CursorFilter[] cursorFilterArr = new CursorFilter[2];
        for (int i4 = 0; i4 < 2; i4++) {
            cursorFilterArr[i4] = new CursorFilter(0.0f, 1, null);
        }
        this.aimFilter = cursorFilterArr;
        this.dzInit = new boolean[2];
        this.dzS = new float[2];
        this.dzZ = new float[2];
        this.dragOn = new boolean[2];
        this.hState = new int[2];
        this.curInit = new boolean[2];
        this.curS = new float[2];
        this.curZ = new float[2];
        this.frzS = new float[2];
        this.frzZ = new float[2];
        this.refS = new float[2];
        this.refZ = new float[2];
        this.offS = new float[2];
        this.offZ = new float[2];
        this.pokeDown = new boolean[2];
        this.pokeFront = new float[]{1.0f, 1.0f};
        this.pt = new float[3];
        this.tDown = new boolean[2];
        this.downAt = new long[2];
        this.downX = new float[2];
        this.downY = new float[2];
        this.CLICK_MOVE_PX = 22.0f;
        this.tX = new float[2];
        this.tY = new float[2];
        this.imeHandler = new Handler(Looper.getMainLooper());
        this.imeWatch = new VrRoomActivity$imeWatch$1(this);
    }

    private final void rayAngles(int i, float[] out) {
        if (this.state.getLaserHand()[i]) {
            out[0] = this.hrYaw[i];
            out[1] = this.hrPitch[i];
            return;
        }
        float dx = this.state.getHitX()[i] - this.state.getRox()[i];
        float dy = this.state.getHitY()[i] - this.state.getRoy()[i];
        float dz = this.state.getHitZ()[i] - this.state.getRoz()[i];
        out[0] = (float) Math.toDegrees(Math.atan2(dx, dy));
        out[1] = (float) Math.toDegrees(Math.atan2(dz, (float) Math.hypot(dx, dy)));
    }

    private final float wrap180(float a) {
        float x = (540.0f + a) % 360.0f;
        if (x < 0.0f) {
            x += 360.0f;
        }
        return x - 180.0f;
    }

    private final KeyCharacterMap getKcm() {
        Object value = this.kcm.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (KeyCharacterMap) value;
    }

    private final void loadPrefs() {
        HandPrefs.INSTANCE.migrate(this);
        SharedPreferences p = getSharedPreferences("vrroom", 0);
        this.state.setIpdMm(RangesKt.coerceIn(p.getFloat("ipd", 64.0f), 50.0f, 80.0f));
        this.state.setSepMm(RangesKt.coerceIn(p.getFloat("sep", 0.0f), -20.0f, 20.0f));
        this.state.setTolPct(RangesKt.coerceIn(p.getInt("tol", 50), 0, 100));
        this.state.setFovDeg(RangesKt.coerceIn(p.getFloat("fov", 90.0f), 60.0f, 120.0f));
        this.state.setK1(RangesKt.coerceIn(p.getFloat("k1", 0.0f), 0.0f, 0.8f));
        this.state.setK2(RangesKt.coerceIn(p.getFloat("k2", 0.0f), 0.0f, 1.0f));
        this.state.setSbs(false);
        this.fingerCtl = p.getBoolean("fingerctl", true);
        this.state.setDwell(p.getBoolean("dwell", false));
        this.state.setFsFill(p.getBoolean("fsfill", false));
        this.state.setPcMode(p.getBoolean("pcmode", false));
        this.state.setPcSendPos(p.getBoolean("pcpos", true));
        this.state.setPcSendPinch(p.getBoolean("pcpinch", true));
        ControllerHub.INSTANCE.setSwapHands(p.getBoolean("swap", false));
        this.hubInvYaw = p.getBoolean("iy", false);
        this.hubInvPitch = p.getBoolean("ip", false);
        this.state.setHandScale(RangesKt.coerceIn(p.getFloat("hscale", 1.0f), 0.3f, 3.0f));
        this.state.setHandSource(RangesKt.coerceIn(p.getInt("hsrc", 0), 0, 1));
        this.state.setDotsLeft(p.getBoolean("dleft", false));
        this.state.setDotsScreenW(RangesKt.coerceIn(p.getFloat("dscrw", 71.0f), 40.0f, 120.0f));
        this.state.setDotsScreenH(RangesKt.coerceIn(p.getFloat("dscrh", 153.0f), 80.0f, 220.0f));
        if (this.state.getHandSource() == 1) {
            this.state.setHandsOn(true);
        }
        this.state.setImuPos(p.getBoolean("imupos", true));
        this.state.setHandMaxFps(RangesKt.coerceIn(p.getInt("handfps67", 45), 10, 120));
        this.state.setScrAz(RangesKt.coerceIn(p.getFloat("scraz", 0.0f), -180.0f, 180.0f));
        this.state.setScrEl(RangesKt.coerceIn(p.getFloat("screl", 0.0f), -80.0f, 80.0f));
        this.state.setScrYaw(RangesKt.coerceIn(p.getFloat("scryaw", 0.0f), -180.0f, 180.0f));
        this.state.setScrPitch(RangesKt.coerceIn(p.getFloat("scrpitch", 0.0f), -180.0f, 180.0f));
        this.state.setScrRoll(RangesKt.coerceIn(p.getFloat("scrroll", 0.0f), -180.0f, 180.0f));
        this.state.setStereo(p.getBoolean("stereo", true));
        this.state.setCurved(p.getBoolean("curved67", true));
        this.state.setHandLasers(p.getBoolean("hlaser", true));
        this.state.setTwoHands(p.getBoolean("twohands", true));
        this.state.setLite(p.getBoolean("lite", false));
        this.state.setResScale(RangesKt.coerceIn(p.getInt("resscale", 100), 40, 100));
        this.state.setFpsLimit(RangesKt.coerceIn(p.contains("fpslimit67") ? p.getInt("fpslimit67", 60) : (int) maxDisplayHz(), 30, 165));
        this.state.setSustain(p.getBoolean("sustain", true));
        this.state.heatGuard = p.getBoolean("heatguard", true);
        this.state.lightTrack = p.getBoolean("lighttrack", false);
        this.state.handSaver = p.getBoolean("handsaver", true);
        this.state.padRest = p.getBoolean("padrest", false);
        this.state.stillSaver = p.getBoolean("stillsaver", false);
        this.state.edgeHands = p.getBoolean("edgehands", false);
        for (int g = 0; g < HandGesture.COUNT; g++) {
            this.gestureAction[g] = RangesKt.coerceIn(p.getInt("gesture" + g, HandGesture.DO_NOTHING), 0, HandGesture.ACTIONS.length - 1);
        }
        this.state.eyeGlare = EyeCare.level(p.getInt("eyeglare", 0));
        this.state.eyeBlue = EyeCare.level(p.getInt("eyeblue", 0));
        this.state.headSteady = HeadSteady.level(p.getInt("headsteady", 0));
        this.state.safeCm = RangesKt.coerceIn(p.getInt("safecm", SafeArea.DEFAULT_CM), 0, 300);
        this.state.safeWarn = SafeArea.WARN_PCT[SafeArea.warnIndex(p.getInt("safewarn", SafeArea.DEFAULT_WARN))];
        this.state.obstCm = ObstacleSense.validCm(p.getInt("obstcm", 0));
        this.state.setAutoKb(p.getBoolean("autokb", true));
        this.voiceKey = p.getBoolean("voicekey", false);
        // Sem a permissão, o microfone deixaria a sala sem nenhum teclado.
        this.voiceOnly = p.getBoolean("voiceonly", false) && VoiceTyping.allowed(this);
        this.ui.setVoice(this.voiceKey, this.voiceOnly);
        this.state.setKbScale(RangesKt.coerceIn(p.getFloat("kbscale", 1.3f), 1.0f, 2.0f));
        this.state.setPassthrough(p.getBoolean("passthrough", false));
        this.state.setCamFill(p.getBoolean("camfill", true));
        this.state.setCamZoom(p.getFloat("camzoom", CamZoom.DEFAULT));
        this.state.setWidth(RangesKt.coerceIn(p.getFloat("swidth", this.state.getWidth()), 1.2f, 7.5f));
        this.state.setDistance(RangesKt.coerceIn(p.getFloat("sdist", this.state.getDistance()), 1.5f, 4.5f));
        this.state.setKbAz(RangesKt.coerceIn(p.getFloat("kbaz", 0.0f), -80.0f, 80.0f));
        this.state.setKbEl(RangesKt.coerceIn(p.getFloat("kbel", 0.0f), -45.0f, 45.0f));
        this.widthIdx = RangesKt.coerceIn(p.getInt("widthidx", 2), 0, WIDTHS.length - 1);
        this.state.setHandsOn(new Prefs(this).getDevHands());
        this.state.setDevMenu(new Prefs(this).getDevRadial());
        this.state.setStableAim(p.getBoolean("stableaim", true));
        this.state.setHandOutline(p.getBoolean("handoutline", true));
        this.state.setOutlineFlip(new Prefs(this).getHandOutlineFlip());
        this.state.setScreenAlpha(RangesKt.coerceIn(p.getFloat("scralpha", 1.0f), 0.25f, 1.0f));
        this.state.setRoomTheme(RangesKt.coerceIn(p.getInt("roomtheme", 0), 0, 2));
        this.state.setBgBright(RangesKt.coerceIn(p.getFloat("bgbright", 1.0f), 0.0f, 1.0f));
        this.showFps = new Prefs(this).getShowFps();
        String string = p.getString("homeurl", this.homeUrl);
        if (string == null) {
            string = this.homeUrl;
        }
        this.homeUrl = string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void savePrefs() {
        getSharedPreferences("vrroom", 0).edit().putFloat("ipd", this.state.getIpdMm()).putFloat("sep", this.state.getSepMm()).putInt("tol", this.state.getTolPct()).putFloat("fov", this.state.getFovDeg()).putFloat("k1", this.state.getK1()).putFloat("k2", this.state.getK2()).putBoolean("sbs", this.state.getSbs()).putBoolean("dwell", this.state.getDwell()).putBoolean("fsfill", this.state.getFsFill()).putBoolean("pcmode", this.state.getPcMode()).putBoolean("pcpos", this.state.getPcSendPos()).putBoolean("pcpinch", this.state.getPcSendPinch()).putBoolean("swap", ControllerHub.INSTANCE.getSwapHands()).putBoolean("iy", this.hubInvYaw).putBoolean("fingerctl", this.fingerCtl).putBoolean("ip", this.hubInvPitch).putFloat("hscale", this.state.getHandScale()).putInt("hsrc", this.state.getHandSource()).putBoolean("dleft", this.state.getDotsLeft()).putFloat("dscrw", this.state.getDotsScreenW()).putFloat("dscrh", this.state.getDotsScreenH()).putBoolean("imupos", this.state.getImuPos()).putInt("handfps67", this.state.getHandMaxFps()).putFloat("scraz", this.state.getScrAz()).putFloat("screl", this.state.getScrEl()).putFloat("scryaw", this.state.getScrYaw()).putFloat("scrpitch", this.state.getScrPitch()).putFloat("scrroll", this.state.getScrRoll()).putBoolean("stereo", this.state.getStereo()).putBoolean("curved67", this.state.getCurved()).putBoolean("hlaser", this.state.getHandLasers()).putBoolean("twohands", this.state.getTwoHands()).putBoolean("lite", this.state.getLite()).putInt("resscale", this.state.getResScale()).putInt("fpslimit67", this.state.getFpsLimit()).putBoolean("sustain", this.state.getSustain()).putBoolean("heatguard", this.state.heatGuard).putBoolean("lighttrack", this.state.lightTrack).putBoolean("handsaver", this.state.handSaver).putBoolean("padrest", this.state.padRest).putBoolean("stillsaver", this.state.stillSaver).putBoolean("voicekey", this.voiceKey).putBoolean("voiceonly", this.voiceOnly).putBoolean("edgehands", this.state.edgeHands).putInt("eyeglare", this.state.eyeGlare).putInt("eyeblue", this.state.eyeBlue).putInt("headsteady", this.state.headSteady).putInt("safecm", this.state.safeCm).putInt("safewarn", this.state.safeWarn).putInt("obstcm", this.state.obstCm).putBoolean("autokb", this.state.getAutoKb()).putFloat("kbscale", this.state.getKbScale()).putBoolean("passthrough", this.state.getPassthrough()).putBoolean("camfill", this.state.getCamFill()).putFloat("camzoom", this.state.getCamZoom()).putFloat("swidth", this.state.getWidth()).putFloat("sdist", this.state.getDistance()).putFloat("kbaz", this.state.getKbAz()).putFloat("kbel", this.state.getKbEl()).putInt("widthidx", this.widthIdx).putString("homeurl", this.homeUrl).putBoolean("stableaim", this.state.getStableAim()).putBoolean("handoutline", this.state.getHandOutline()).putFloat("scralpha", this.state.getScreenAlpha()).putFloat("bgbright", this.state.getBgBright()).putInt("roomtheme", this.state.getRoomTheme()).apply();
        showPerfProfile();
        if (this.trackSession || this.saberHandsSession) {
            return;
        }
        new Prefs(this).setDevHands(this.state.getHandsOn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSepFrac() {
        int fullW;
        GLSurfaceView gLSurfaceView = this.glView;
        GLSurfaceView gLSurfaceView2 = null;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView = null;
        }
        if (gLSurfaceView.getWidth() > 0) {
            GLSurfaceView gLSurfaceView3 = this.glView;
            if (gLSurfaceView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glView");
            } else {
                gLSurfaceView2 = gLSurfaceView3;
            }
            fullW = gLSurfaceView2.getWidth();
        } else {
            fullW = getResources().getDisplayMetrics().widthPixels;
        }
        float px = ((this.state.getSepMm() / 2.0f) * getResources().getDisplayMetrics().xdpi) / 25.4f;
        this.state.setSepOffFrac(fullW > 0 ? px / fullW : 0.0f);
    }

    private final SeekBar makeBar(int maxV, int value, final Function1<? super Integer, Unit> onChange) {
        SeekBar $this$makeBar_u24lambda_u240 = new SeekBar(this);
        $this$makeBar_u24lambda_u240.setMax(maxV);
        $this$makeBar_u24lambda_u240.setProgress(value);
        $this$makeBar_u24lambda_u240.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$makeBar$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb, int p, boolean fromUser) {
                onChange.invoke(Integer.valueOf(p));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb) {
                VrRoomActivity.this.savePrefs();
            }
        });
        return $this$makeBar_u24lambda_u240;
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toast(String s) {
        if (!this.vrMode || !this.state.getStereo() || this.state.getFullscreen()) {
            Toast.makeText(this, s, 1).show();
        } else {
            vrNotice("WaterVR", s, 4200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vrNotice(String title, String text, long ms) {
        this.ui.drawNotice(title, text);
        this.state.setNoticeUntilMs(SystemClock.uptimeMillis() + ms);
    }

    private final void startNotices() {
        Prefs prefs = new Prefs(this);
        Function2 onNotice = new VrRoomActivity$startNotices$onNotice$1(this);
        NoticeBus.INSTANCE.setListener(prefs.getVrNotifs() ? onNotice : null);
        if (prefs.getVrMuteSystem()) {
            try {
                Object systemService = getSystemService("notification");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationManager nm = (NotificationManager) systemService;
                if (nm.isNotificationPolicyAccessGranted()) {
                    this.prevFilter = nm.getCurrentInterruptionFilter();
                    nm.setInterruptionFilter(4);
                }
            } catch (Throwable th) {
            }
        }
    }

    private final void stopNotices() {
        NoticeBus.INSTANCE.setListener(null);
        if (this.prevFilter >= 0) {
            try {
                Object systemService = getSystemService("notification");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationManager nm = (NotificationManager) systemService;
                if (nm.isNotificationPolicyAccessGranted()) {
                    nm.setInterruptionFilter(this.prevFilter);
                }
            } catch (Throwable th) {
            }
        }
        this.prevFilter = -1;
    }

    private final int dpiFor() {
        return (int) (256000.0f / WIDTHS[this.widthIdx]);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            Immersive.INSTANCE.apply(this);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        int iLandscapeOri;
        super.onCreate(savedInstanceState);
        Immersive.INSTANCE.apply(this);
        GamepadMap.INSTANCE.init(this);
        Object systemService = getSystemService("input");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.input.InputManager");
        ((InputManager) systemService).registerInputDeviceListener(this.inputListener, new Handler(Looper.getMainLooper()));
        GamepadMap.INSTANCE.addLost(this.padLost);
        getWindow().addFlags(128);
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        loadPrefs();
        this.renderer = new VrRenderer(this, this.state, this.ui, new C01641());
        VrRenderer vrRenderer = this.renderer;
        if (vrRenderer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer = null;
        }
        vrRenderer.setOnSoftError(new Function2<String, Throwable, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.onCreate.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th) {
                invoke2(str, th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String w, Throwable t) {
                Intrinsics.checkNotNullParameter(w, "w");
                Intrinsics.checkNotNullParameter(t, "t");
                CrashLog crashLog = CrashLog.INSTANCE;
                Context applicationContext = VrRoomActivity.this.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                crashLog.soft(applicationContext, w, t);
            }
        });
        GLSurfaceView $this$onCreate_u24lambda_u242 = new GLSurfaceView(this);
        $this$onCreate_u24lambda_u242.setOnTouchListener(new View.OnTouchListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda50
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return VrRoomActivity.onCreate$lambda$2$lambda$1(VrRoomActivity.this, view, motionEvent);
            }
        });
        int i = 2;
        $this$onCreate_u24lambda_u242.setEGLContextClientVersion(2);
        $this$onCreate_u24lambda_u242.setZOrderOnTop(true);
        VrRenderer vrRenderer2 = this.renderer;
        if (vrRenderer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer2 = null;
        }
        $this$onCreate_u24lambda_u242.setRenderer(vrRenderer2);
        $this$onCreate_u24lambda_u242.setRenderMode(1);
        $this$onCreate_u24lambda_u242.setVisibility(8);
        this.glView = $this$onCreate_u24lambda_u242;
        this.startPanel = buildStartPanel();
        FrameLayout $this$onCreate_u24lambda_u243 = new FrameLayout(this);
        $this$onCreate_u24lambda_u243.setBackgroundColor(Color.rgb(14, 17, 19));
        GLSurfaceView gLSurfaceView = this.glView;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView = null;
        }
        $this$onCreate_u24lambda_u243.addView(gLSurfaceView, new FrameLayout.LayoutParams(-1, -1));
        AppNav appNav = AppNav.INSTANCE;
        VrRoomActivity vrRoomActivity = this;
        LinearLayout linearLayout = this.startPanel;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startPanel");
            linearLayout = null;
        }
        this.startWrap = appNav.wrap(vrRoomActivity, linearLayout, 1);
        View view = this.startWrap;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startWrap");
            view = null;
        }
        $this$onCreate_u24lambda_u243.addView(view, new FrameLayout.LayoutParams(-1, -1));
        setContentView($this$onCreate_u24lambda_u243);
        if (getIntent().getBooleanExtra(EXTRA_SABER, false) || getIntent().getBooleanExtra(EXTRA_STEAMVR_ROOM, false) || getIntent().getBooleanExtra(EXTRA_TRACK_ONLY, false) || getIntent().getBooleanExtra(EXTRA_AUTO_ENTER, false)) {
            iLandscapeOri = landscapeOri();
        } else {
            iLandscapeOri = 1;
        }
        setRequestedOrientation(iLandscapeOri);
        this.state.setRotation(fixedRotation());
        this.state.setSixDof(new Prefs(this).getSixDof());
        this.state.setPredMs(new Prefs(this).getPredictionMs());
        this.state.setHeadHz(RangesKt.coerceIn(new Prefs(this).getRateHz(), 50, 120));
        this.state.setPinchSmooth(RangesKt.coerceIn(getSharedPreferences("vrroom", 0).getFloat("pinchsmooth", 0.5f), 0.0f, 1.0f));
        this.state.setClickFreezeMs(RangesKt.coerceIn(getSharedPreferences("vrroom", 0).getInt("clickfreeze", 120), 0, 400));
        this.state.setCursorSmooth(RangesKt.coerceIn(getSharedPreferences("vrroom", 0).getInt("cursorsmooth", 65), 0, 100));
        HandPrefs.INSTANCE.apply(this, this.state);
        if (getIntent().getBooleanExtra(EXTRA_SABER, false)) {
            this.tvApp = 3;
            this.state.setHandsOn(true);
            this.saberHandsSession = true;
            final boolean fs = getIntent().getBooleanExtra(EXTRA_SABER_FULLSCREEN, false);
            this.state.setTrackInFs(fs);
            if (fs) {
                this.state.setStereo(false);
            }
            GLSurfaceView gLSurfaceView2 = this.glView;
            if (gLSurfaceView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glView");
                gLSurfaceView2 = null;
            }
            gLSurfaceView2.post(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda51
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.onCreate$lambda$4(VrRoomActivity.this, fs);
                }
            });
        }
        if (getIntent().getBooleanExtra(EXTRA_STEAMVR_ROOM, false)) {
            this.tvApp = 2;
            this.state.setPcMode(true);
            GLSurfaceView gLSurfaceView3 = this.glView;
            if (gLSurfaceView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glView");
                gLSurfaceView3 = null;
            }
            gLSurfaceView3.post(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda52
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.onCreate$lambda$5(VrRoomActivity.this);
                }
            });
        }
        if (getIntent().getBooleanExtra(EXTRA_AUTO_ENTER, false) && !getIntent().getBooleanExtra(EXTRA_TRACK_ONLY, false) && !getIntent().getBooleanExtra(EXTRA_STEAMVR_ROOM, false) && !getIntent().getBooleanExtra(EXTRA_SABER, false)) {
            this.autoSession = true;
            GLSurfaceView gLSurfaceView4 = this.glView;
            if (gLSurfaceView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glView");
                gLSurfaceView4 = null;
            }
            gLSurfaceView4.post(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda53
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.onCreate$lambda$6(VrRoomActivity.this);
                }
            });
        }
        if (getIntent().getBooleanExtra(EXTRA_TRACK_ONLY, false)) {
            this.trackSession = true;
            this.steamVrSession = true;
            this.tvApp = 2;
            this.state.setPcMode(true);
            this.state.setHandsOn(new Prefs(this).getDevHandsToSteam());
            GLSurfaceView gLSurfaceView5 = this.glView;
            if (gLSurfaceView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glView");
                gLSurfaceView5 = null;
            }
            gLSurfaceView5.post(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda54
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.onCreate$lambda$7(VrRoomActivity.this);
                }
            });
        }
        if (!getIntent().getBooleanExtra(EXTRA_SABER, false)) {
            Prefs pr = new Prefs(this);
            int choice = getIntent().getBooleanExtra(EXTRA_TRACK_ONLY, false) ? pr.getStartNormalApp() : pr.getStartVrApp();
            switch (choice) {
                case 1:
                    i = 0;
                    break;
                case 2:
                    break;
                case 3:
                    i = 1;
                    break;
                case 4:
                    i = 3;
                    break;
                case 5:
                    i = 4;
                    break;
                default:
                    i = -1;
                    break;
            }
            int chosen = i;
            if (chosen >= 0) {
                this.tvApp = chosen;
            }
        }
        if (checkSelfPermission("android.permission.CAMERA") != 0) {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 77);
        }
    }

    /* JADX INFO: renamed from: com.stormvr.app.vrroom.VrRoomActivity$onCreate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "s", "Landroid/view/Surface;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class C01641 implements Function1<Surface, Unit> {
        C01641() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(VrRoomActivity this$0, Surface $s) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.onTexSurface($s);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Surface surface) {
            invoke2(surface);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Surface s) {
            VrRoomActivity vrRoomActivity = VrRoomActivity.this;
            final VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
            vrRoomActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$onCreate$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.C01641.invoke$lambda$0(vrRoomActivity2, s);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$2$lambda$1(VrRoomActivity this$0, View view, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.vrMode && this$0.steamBlocking()) {
            Intrinsics.checkNotNull(ev);
            this$0.cbHudTouch(ev);
            return true;
        }
        if (this$0.vrMode && this$0.state.getFullscreen()) {
            Intrinsics.checkNotNull(ev);
            this$0.forwardFullscreenTouch(ev);
            return true;
        }
        if (this$0.vrMode) {
            Intrinsics.checkNotNull(ev);
            if (this$0.cbHudTouch(ev)) {
                return true;
            }
        }
        if (!this$0.vrMode || !this$0.fingerCtl) {
            return false;
        }
        Intrinsics.checkNotNull(ev);
        this$0.fingerTouch(ev);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(VrRoomActivity this$0, boolean $fs) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.enterVr($fs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(VrRoomActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.enterVr(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(VrRoomActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.enterVr(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(VrRoomActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.enterVr(true);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int code, String[] perms, int[] res) {
        Intrinsics.checkNotNullParameter(perms, "perms");
        Intrinsics.checkNotNullParameter(res, "res");
        super.onRequestPermissionsResult(code, perms, res);
        switch (code) {
            case 77:
                if ((!(res.length == 0)) && res[0] == 0) {
                    if (this.vrMode) {
                        startAr();
                    }
                } else {
                    this.state.setSixDof(false);
                    this.state.setHandsOn(false);
                    toast("Sem permissão da câmera: 6DoF e mãos desativados (só rotação).");
                }
                break;
            case 79:
                if (res.length > 0 && res[0] == 0) {
                    setVoice(this.voiceAskOnly, true);
                } else {
                    toast("Sem permissão do microfone: a digitação por voz continua desligada.");
                }
                break;
            case 78:
                if (this.vrMode && BleController.INSTANCE.hasPermission(this)) {
                    BleController bleController = BleController.INSTANCE;
                    Context applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    bleController.start(applicationContext);
                } else if (!BleController.INSTANCE.hasPermission(this)) {
                    toast("Sem permissão de Bluetooth: os controles ESP32 só funcionam por Wi-Fi.");
                }
                break;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.screenOn = true;
        if (this.returningFromHandCfg) {
            this.returningFromHandCfg = false;
            SharedPreferences sp = getSharedPreferences("vrroom", 0);
            HandPrefs.INSTANCE.apply(this, this.state);
            this.state.setHandsOn(new Prefs(this).getDevHands());
            this.state.setHandLasers(sp.getBoolean("hlaser", true));
            this.state.setHandOutline(sp.getBoolean("handoutline", true));
            this.state.setStableAim(sp.getBoolean("stableaim", true));
            this.state.setOutlineFlip(new Prefs(this).getHandOutlineFlip());
            this.state.setPinchSmooth(RangesKt.coerceIn(sp.getFloat("pinchsmooth", 0.5f), 0.0f, 1.0f));
            this.state.setClickFreezeMs(RangesKt.coerceIn(sp.getInt("clickfreeze", 120), 0, 400));
            this.state.setCursorSmooth(RangesKt.coerceIn(sp.getInt("cursorsmooth", 65), 0, 100));
            this.state.setPcSendPos(sp.getBoolean("pcpos", true));
            this.state.setPcSendPinch(sp.getBoolean("pcpinch", true));
            PcLink pcLink = this.pcLink;
            if (pcLink != null) {
                pcLink.setSendPos(this.state.getPcSendPos());
            }
            PcLink pcLink2 = this.pcLink;
            if (pcLink2 != null) {
                pcLink2.setSendPinch(this.state.getPcSendPinch());
            }
            PcLink pcLink3 = this.pcLink;
            if (pcLink3 != null) {
                pcLink3.setHandSwap(sp.getInt("handswap", 0));
            }
            HandTracker handTracker = this.tracker;
            if (handTracker != null) {
                handTracker.setWantHands(this.state.getTwoHands() ? 2 : 1);
            }
        }
        GLSurfaceView gLSurfaceView = this.glView;
        VrRenderer vrRenderer = null;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView = null;
        }
        gLSurfaceView.onResume();
        Discovery.INSTANCE.setLocalState("headset");
        Discovery.INSTANCE.acquire(this);
        Discovery.INSTANCE.setOnAuthRequest(new Function1<Discovery.AuthRequest, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.onResume.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Discovery.AuthRequest authRequest) {
                invoke2(authRequest);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Discovery.AuthRequest r) {
                Intrinsics.checkNotNullParameter(r, "r");
                VrRoomActivity.this.toast("\"" + r.getName() + "\" pediu para controlar este celular. Tire-o do headset e abra o WaterVR para permitir.");
            }
        });
        if (this.vrMode) {
            VrRenderer vrRenderer2 = this.renderer;
            if (vrRenderer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderer");
            } else {
                vrRenderer = vrRenderer2;
            }
            vrRenderer.startSensors();
            startAr();
            this.lastFrameNs = 0L;
            Choreographer.getInstance().postFrameCallback(this.frameCb);
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        GLSurfaceView gLSurfaceView = null;
        this.screenOn = false;
        this.voice.cancel();
        stopPadMotion();
        DiagCenter.save(this, this.diag);
        Discovery.INSTANCE.setOnAuthRequest(null);
        Discovery.INSTANCE.release();
        savePrefs();
        Choreographer.getInstance().removeFrameCallback(this.frameCb);
        stopAr();
        VrRenderer vrRenderer = this.renderer;
        if (vrRenderer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer = null;
        }
        vrRenderer.stopSensors();
        try {
            VirtualDisplay virtualDisplay = this.vd;
            if (virtualDisplay != null) {
                virtualDisplay.setSurface(null);
            }
        } catch (Exception e) {
        }
        GLSurfaceView gLSurfaceView2 = this.glView;
        if (gLSurfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
        } else {
            gLSurfaceView = gLSurfaceView2;
        }
        gLSurfaceView.onPause();
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        MoonlightPane moonlightPane;
        GamepadMap.INSTANCE.removeLost(this.padLost);
        try {
            Object systemService = getSystemService("input");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.input.InputManager");
            ((InputManager) systemService).unregisterInputDeviceListener(this.inputListener);
        } catch (Throwable th) {
        }
        ThermalGovernor thermalGovernor = this.thermal;
        if (thermalGovernor != null) {
            thermalGovernor.stop();
        }
        if (isFinishing()) {
            try {
                MoonlightPane moonlightPane2 = this.tvMoon;
                boolean z = false;
                if (moonlightPane2 != null && moonlightPane2.getStreaming()) {
                    z = true;
                }
                if (z && (moonlightPane = this.tvMoon) != null) {
                    moonlightPane.endSession();
                }
            } catch (Throwable th2) {
            }
        }
        stopImeWatch();
        stopNotices();
        closeScreen2();
        stopPcLink();
        stopHub();
        stopAr();
        this.tracker = null;
        VrRenderer vrRenderer = this.renderer;
        if (vrRenderer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer = null;
        }
        vrRenderer.setTracker(null);
        try {
            Session session = this.arSession;
            if (session != null) {
                session.close();
            }
        } catch (Exception e) {
        }
        this.arSession = null;
        VrRenderer vrRenderer2 = this.renderer;
        if (vrRenderer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer2 = null;
        }
        vrRenderer2.setArSession(null);
        teardownBrowser();
        try {
            AppLauncher appLauncher = this.appLauncher;
            if (appLauncher != null) {
                appLauncher.release();
            }
        } catch (Exception e2) {
        }
        this.appLauncher = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        if (this.trackSession || this.autoSession) {
            exitVr();
            finish();
        } else if (this.vrMode) {
            exitVr();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v32, types: [T, com.stormvr.app.Ui$ChoiceBox] */
    /* JADX WARN: Type inference failed for: r10v9, types: [T, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v28, types: [T, com.stormvr.app.Ui$ChoiceBox] */
    /* JADX WARN: Type inference failed for: r1v150, types: [T, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v81, types: [T, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v185, types: [T, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v232, types: [T, com.stormvr.app.Ui$ChoiceBox] */
    /* JADX WARN: Type inference failed for: r4v48, types: [T, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v68, types: [T, com.stormvr.app.Ui$ChoiceBox] */
    /* JADX WARN: Type inference failed for: r5v24, types: [T, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v81, types: [T, com.stormvr.app.Ui$ChoiceBox] */
    /* JADX WARN: Type inference failed for: r6v16, types: [T, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v32, types: [T, com.stormvr.app.Ui$ChoiceBox] */
    private final LinearLayout buildStartPanel() {
        String str;
        Ui.ChoiceBox choiceBox;
        Ui.ChoiceBox choiceBox2;
        Ui.ChoiceBox choiceBox3;
        Ui.ChoiceBox choiceBox4;
        Ui.ChoiceBox choiceBox5;
        Ui.ChoiceBox choiceBox6;
        TextView $this$buildStartPanel_u24lambda_u248 = new TextView(this);
        $this$buildStartPanel_u24lambda_u248.setText("WaterVR — Sala VR");
        $this$buildStartPanel_u24lambda_u248.setTextSize(26.0f);
        $this$buildStartPanel_u24lambda_u248.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u248.setGravity(17);
        EditText $this$buildStartPanel_u24lambda_u249 = new EditText(this);
        $this$buildStartPanel_u24lambda_u249.setSingleLine();
        $this$buildStartPanel_u24lambda_u249.setText(this.homeUrl);
        $this$buildStartPanel_u24lambda_u249.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u249.setInputType(17);
        $this$buildStartPanel_u24lambda_u249.setImeOptions(6);
        Unit unit = Unit.INSTANCE;
        this.urlField = $this$buildStartPanel_u24lambda_u249;
        TextView $this$buildStartPanel_u24lambda_u2410 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2410.setTextColor(-3355444);
        $this$buildStartPanel_u24lambda_u2410.setGravity(17);
        Unit unit2 = Unit.INSTANCE;
        this.scaleLabel = $this$buildStartPanel_u24lambda_u2410;
        Button $this$buildStartPanel_u24lambda_u2412 = new Button(this);
        $this$buildStartPanel_u24lambda_u2412.setText("Página −");
        $this$buildStartPanel_u24lambda_u2412.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$12$lambda$11(VrRoomActivity.this, view);
            }
        });
        Button $this$buildStartPanel_u24lambda_u2414 = new Button(this);
        $this$buildStartPanel_u24lambda_u2414.setText("Página +");
        $this$buildStartPanel_u24lambda_u2414.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$14$lambda$13(VrRoomActivity.this, view);
            }
        });
        LinearLayout $this$buildStartPanel_u24lambda_u2416 = new LinearLayout(this);
        $this$buildStartPanel_u24lambda_u2416.setOrientation(0);
        $this$buildStartPanel_u24lambda_u2416.setGravity(17);
        $this$buildStartPanel_u24lambda_u2416.addView($this$buildStartPanel_u24lambda_u2412, new LinearLayout.LayoutParams(-2, -2));
        TextView textView = this.scaleLabel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scaleLabel");
            textView = null;
        }
        LinearLayout.LayoutParams $this$buildStartPanel_u24lambda_u2416_u24lambda_u2415 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$buildStartPanel_u24lambda_u2416_u24lambda_u2415.leftMargin = dp(8);
        $this$buildStartPanel_u24lambda_u2416_u24lambda_u2415.rightMargin = dp(8);
        Unit unit3 = Unit.INSTANCE;
        $this$buildStartPanel_u24lambda_u2416.addView(textView, $this$buildStartPanel_u24lambda_u2416_u24lambda_u2415);
        $this$buildStartPanel_u24lambda_u2416.addView($this$buildStartPanel_u24lambda_u2414, new LinearLayout.LayoutParams(-2, -2));
        final CheckBox $this$buildStartPanel_u24lambda_u2418 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2418.setText("Modo 3D (estéreo)");
        $this$buildStartPanel_u24lambda_u2418.setChecked(this.state.getStereo());
        $this$buildStartPanel_u24lambda_u2418.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2418.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda17
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$18$lambda$17(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2420 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2420.setText("Tela curva");
        $this$buildStartPanel_u24lambda_u2420.setChecked(this.state.getCurved());
        $this$buildStartPanel_u24lambda_u2420.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2420.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda29
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$20$lambda$19(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2422 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2422.setText("6DoF (câmera + ARCore)");
        $this$buildStartPanel_u24lambda_u2422.setChecked(this.state.getSixDof());
        $this$buildStartPanel_u24lambda_u2422.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2422.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda38
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$22$lambda$21(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2424 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2424.setText("Rastreamento de mãos");
        $this$buildStartPanel_u24lambda_u2424.setChecked(this.state.getHandsOn());
        $this$buildStartPanel_u24lambda_u2424.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2424.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda39
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$24$lambda$23(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2426 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2426.setText("Ponteiro das mãos (bolinha na pinça)");
        $this$buildStartPanel_u24lambda_u2426.setChecked(this.state.getHandLasers());
        $this$buildStartPanel_u24lambda_u2426.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2426.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda40
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$26$lambda$25(VrRoomActivity.this, compoundButton, z);
            }
        });
        Button $this$buildStartPanel_u24lambda_u2428 = new Button(this);
        $this$buildStartPanel_u24lambda_u2428.setText("✋  Configurar as mãos  (Opções › Mãos)");
        $this$buildStartPanel_u24lambda_u2428.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u2428.setTextSize(15.0f);
        $this$buildStartPanel_u24lambda_u2428.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2428.setStateListAnimator(null);
        $this$buildStartPanel_u24lambda_u2428.setBackground(Ui.gradient$default(Ui.INSTANCE, this, 16, 0, 0, 12, null));
        $this$buildStartPanel_u24lambda_u2428.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$28$lambda$27(VrRoomActivity.this, view);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2430 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2430.setText("Mira estável (usa os nós dos dedos; a pinça não mexe o ponto)");
        $this$buildStartPanel_u24lambda_u2430.setChecked(this.state.getStableAim());
        $this$buildStartPanel_u24lambda_u2430.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2430.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda42
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$30$lambda$29(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2432 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2432.setText("Mostrar FPS");
        $this$buildStartPanel_u24lambda_u2432.setChecked(this.showFps);
        $this$buildStartPanel_u24lambda_u2432.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2432.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda43
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$32$lambda$31(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2434 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2434.setText("Mão só em contorno (em vez da mão 3D)");
        $this$buildStartPanel_u24lambda_u2434.setChecked(this.state.getHandOutline());
        $this$buildStartPanel_u24lambda_u2434.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2434.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda44
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$34$lambda$33(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2436 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2436.setText("Rastrear as duas mãos (mais pesado; desmarcado = 1 mão, mais fluido)");
        $this$buildStartPanel_u24lambda_u2436.setChecked(this.state.getTwoHands());
        $this$buildStartPanel_u24lambda_u2436.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2436.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda55
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$36$lambda$35(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2438 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2438.setText("Modo leve (menos detalhes e resolução, mais FPS)");
        $this$buildStartPanel_u24lambda_u2438.setChecked(this.state.getLite());
        $this$buildStartPanel_u24lambda_u2438.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2438.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda57
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$38$lambda$37(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2440 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2440.setText("Modo câmera (sem sala, só a tela flutuante)");
        $this$buildStartPanel_u24lambda_u2440.setChecked(this.state.getPassthrough());
        $this$buildStartPanel_u24lambda_u2440.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2440.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda58
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$40$lambda$39(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2442 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2442.setText("Modo câmera com Cardboard: preencher a visão (amplia a câmera; desligado = tamanho real, com bordas pretas)");
        $this$buildStartPanel_u24lambda_u2442.setChecked(this.state.getCamFill());
        $this$buildStartPanel_u24lambda_u2442.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2442.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda59
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$42$lambda$41(VrRoomActivity.this, compoundButton, z);
            }
        });
        Button $this$buildStartPanel_u24lambda_u2444 = new Button(this);
        $this$buildStartPanel_u24lambda_u2444.setBackground(Ui.gradient$default(Ui.INSTANCE, this, 30, 0, 0, 12, null));
        $this$buildStartPanel_u24lambda_u2444.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2444.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u2444.setStateListAnimator(null);
        $this$buildStartPanel_u24lambda_u2444.setText("ENTRAR NO MODO VR");
        $this$buildStartPanel_u24lambda_u2444.setTextSize(18.0f);
        $this$buildStartPanel_u24lambda_u2444.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda60
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$44$lambda$43(VrRoomActivity.this, view);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2446 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2446.setText("MODO PC (SteamVR): enviar cabeça e mãos ao driver (IP do PC: o da tela inicial)");
        $this$buildStartPanel_u24lambda_u2446.setChecked(this.state.getPcMode());
        $this$buildStartPanel_u24lambda_u2446.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2446.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$46$lambda$45(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2448 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2448.setText("   Enviar controles Bluetooth (ESP32) ao PC");
        $this$buildStartPanel_u24lambda_u2448.setChecked(new Prefs(this).getBtForward());
        $this$buildStartPanel_u24lambda_u2448.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2448.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$48$lambda$47(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2450 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2450.setText("   Enviar a POSIÇÃO das mãos");
        $this$buildStartPanel_u24lambda_u2450.setChecked(this.state.getPcSendPos());
        $this$buildStartPanel_u24lambda_u2450.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2450.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$50$lambda$49(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2452 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2452.setText("   Enviar a PINÇA (vira Trigger no SteamVR)");
        $this$buildStartPanel_u24lambda_u2452.setChecked(this.state.getPcSendPinch());
        $this$buildStartPanel_u24lambda_u2452.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2452.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$52$lambda$51(VrRoomActivity.this, compoundButton, z);
            }
        });
        Button $this$buildStartPanel_u24lambda_u2454 = new Button(this);
        $this$buildStartPanel_u24lambda_u2454.setBackground(Ui.INSTANCE.soft(this, Ui.INSTANCE.getCARD(), 30));
        $this$buildStartPanel_u24lambda_u2454.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2454.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u2454.setStateListAnimator(null);
        $this$buildStartPanel_u24lambda_u2454.setText("TELA CHEIA (usar a tela toda do celular, toque direto)");
        $this$buildStartPanel_u24lambda_u2454.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$54$lambda$53(VrRoomActivity.this, view);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2456 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2456.setText("Tela cheia: esticar até as bordas (senão mantém a proporção 16:9)");
        $this$buildStartPanel_u24lambda_u2456.setChecked(this.state.getFsFill());
        $this$buildStartPanel_u24lambda_u2456.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2456.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$56$lambda$55(VrRoomActivity.this, compoundButton, z);
            }
        });
        TextView $this$buildStartPanel_u24lambda_u2457 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2457.setText("Botões (iguais no gamepad e nos controles ESP32/celular): B = voltar (fecha o teclado) • X = recarregar (apagar) • Y = centrar (espaço) • Start (segurado) + ↑ = estéreo ↔ tela cheia • Start + Select = modo controle ↔ gamepad • clique do analógico = teclado • A = tecla em foco\nClique/arrastar: Trigger, R2/L2 ou pinça (polegar+indicador). Dois controles ou duas mãos ao mesmo tempo = dois dedos (zoom). Analógico dos controles e L1/R1 do gamepad rolam a página.\nTeclado virtual: D-pad move o foco, A digita\nSelect/Voltar: sair do VR");
        $this$buildStartPanel_u24lambda_u2457.setTextColor(-7829368);
        $this$buildStartPanel_u24lambda_u2457.setTextSize(12.0f);
        $this$buildStartPanel_u24lambda_u2457.setGravity(17);
        TextView $this$buildStartPanel_u24lambda_u2458 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2458.setTextColor(Color.rgb(255, 205, 110));
        $this$buildStartPanel_u24lambda_u2458.setTextSize(11.0f);
        $this$buildStartPanel_u24lambda_u2458.setGravity(17);
        $this$buildStartPanel_u24lambda_u2458.setTextIsSelectable(true);
        Unit unit4 = Unit.INSTANCE;
        this.diagLabel = $this$buildStartPanel_u24lambda_u2458;
        final TextView $this$buildStartPanel_u24lambda_u2459 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2459.setTextColor(-1);
        final TextView $this$buildStartPanel_u24lambda_u2460 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2460.setTextColor(-1);
        final TextView $this$buildStartPanel_u24lambda_u2461 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2461.setTextColor(-1);
        final TextView $this$buildStartPanel_u24lambda_u2462 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2462.setTextColor(-1);
        makeBar(30, (int) (this.state.getIpdMm() - 50.0f), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$ipdBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setIpdMm(p + 50.0f);
                VrRoomActivity.buildStartPanel$refreshLabels($this$buildStartPanel_u24lambda_u2459, VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2460, $this$buildStartPanel_u24lambda_u2461, $this$buildStartPanel_u24lambda_u2462);
            }
        });
        makeBar(40, (int) (this.state.getSepMm() + 20.0f), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$sepBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setSepMm(p - 20.0f);
                VrRoomActivity.this.updateSepFrac();
                VrRoomActivity.buildStartPanel$refreshLabels($this$buildStartPanel_u24lambda_u2459, VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2460, $this$buildStartPanel_u24lambda_u2461, $this$buildStartPanel_u24lambda_u2462);
            }
        });
        SeekBar tolBar = makeBar(100, this.state.getTolPct(), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$tolBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setTolPct(p);
                VrRoomActivity.buildStartPanel$refreshLabels($this$buildStartPanel_u24lambda_u2459, VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2460, $this$buildStartPanel_u24lambda_u2461, $this$buildStartPanel_u24lambda_u2462);
            }
        });
        final TextView $this$buildStartPanel_u24lambda_u2463 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2463.setTextColor(-1);
        final TextView $this$buildStartPanel_u24lambda_u2464 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2464.setTextColor(-1);
        SeekBar fovBar = makeBar(60, (int) (this.state.getFovDeg() - 60.0f), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$fovBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setFovDeg(p + 60.0f);
                VrRoomActivity.buildStartPanel$refreshLens($this$buildStartPanel_u24lambda_u2463, VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2464);
            }
        });
        SeekBar lensBar = makeBar(80, (int) (this.state.getK1() * 100.0f), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$lensBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setK1(p / 100.0f);
                VrRoomActivity.this.state.setK2(p == 0 ? 0.0f : (p / 100.0f) * 1.6f);
                VrRoomActivity.buildStartPanel$refreshLens($this$buildStartPanel_u24lambda_u2463, VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2464);
            }
        });
        final TextView $this$buildStartPanel_u24lambda_u2465 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2465.setTextColor(-1);
        buildStartPanel$refreshFreeze($this$buildStartPanel_u24lambda_u2465, this);
        makeBar(400, this.state.getClickFreezeMs(), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$freezeBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setClickFreezeMs(p);
                VrRoomActivity.buildStartPanel$refreshFreeze($this$buildStartPanel_u24lambda_u2465, VrRoomActivity.this);
                VrRoomActivity.this.getSharedPreferences("vrroom", 0).edit().putInt("clickfreeze", p).apply();
            }
        });
        final Button $this$buildStartPanel_u24lambda_u2466 = new Button(this);
        $this$buildStartPanel_u24lambda_u2466.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u2466.setTextSize(14.0f);
        $this$buildStartPanel_u24lambda_u2466.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2466.setStateListAnimator(null);
        buildStartPanel$refreshHandMode($this$buildStartPanel_u24lambda_u2466, this);
        $this$buildStartPanel_u24lambda_u2466.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$67(VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2466, view);
            }
        });
        final TextView $this$buildStartPanel_u24lambda_u2468 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2468.setTextColor(-1);
        buildStartPanel$refreshStab($this$buildStartPanel_u24lambda_u2468, this);
        makeBar(100, this.state.getHandStabilize(), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$stabBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setHandStabilize(p);
                VrRoomActivity.buildStartPanel$refreshStab($this$buildStartPanel_u24lambda_u2468, VrRoomActivity.this);
                VrRoomActivity.this.getSharedPreferences("vrroom", 0).edit().putInt("handstab", p).apply();
            }
        });
        final TextView $this$buildStartPanel_u24lambda_u2469 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2469.setTextColor(-1);
        buildStartPanel$refreshCursor($this$buildStartPanel_u24lambda_u2469, this);
        makeBar(100, this.state.getCursorSmooth(), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$cursorBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setCursorSmooth(p);
                VrRoomActivity.buildStartPanel$refreshCursor($this$buildStartPanel_u24lambda_u2469, VrRoomActivity.this);
                VrRoomActivity.this.getSharedPreferences("vrroom", 0).edit().putInt("cursorsmooth", p).apply();
            }
        });
        final TextView pinchLabel = new TextView(this);
        pinchLabel.setTextColor(-1);
        buildStartPanel$refreshPinch(pinchLabel, this);
        makeBar(100, (int) (this.state.getPinchSmooth() * 100.0f), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$pinchBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setPinchSmooth(p / 100.0f);
                VrRoomActivity.buildStartPanel$refreshPinch(pinchLabel, VrRoomActivity.this);
                VrRoomActivity.this.getSharedPreferences("vrroom", 0).edit().putFloat("pinchsmooth", VrRoomActivity.this.state.getPinchSmooth()).apply();
            }
        });
        makeBar(50, RangesKt.coerceIn((int) ((this.state.getHandScale() * 100.0f) - 80.0f), 0, 50), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$hsBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setHandScale((p + 80) / 100.0f);
                VrRoomActivity.buildStartPanel$refreshLabels($this$buildStartPanel_u24lambda_u2459, VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2460, $this$buildStartPanel_u24lambda_u2461, $this$buildStartPanel_u24lambda_u2462);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2472 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2472.setText("6DoF assistido pelo acelerômetro (menos atraso na posição)");
        $this$buildStartPanel_u24lambda_u2472.setChecked(this.state.getImuPos());
        $this$buildStartPanel_u24lambda_u2472.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2472.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda9
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$72$lambda$71(VrRoomActivity.this, compoundButton, z);
            }
        });
        buildStartPanel$refreshLabels($this$buildStartPanel_u24lambda_u2459, this, $this$buildStartPanel_u24lambda_u2460, $this$buildStartPanel_u24lambda_u2461, $this$buildStartPanel_u24lambda_u2462);
        buildStartPanel$refreshLens($this$buildStartPanel_u24lambda_u2463, this, $this$buildStartPanel_u24lambda_u2464);
        CheckBox $this$buildStartPanel_u24lambda_u2474 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2474.setText("Conteúdo 3D lado a lado (SBS): cada olho vê uma metade da tela");
        $this$buildStartPanel_u24lambda_u2474.setChecked(this.state.getSbs());
        $this$buildStartPanel_u24lambda_u2474.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2474.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda10
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$74$lambda$73(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2476 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2476.setText("Clique por olhar (botões e teclado, sem controle nem mãos)");
        $this$buildStartPanel_u24lambda_u2476.setChecked(this.state.getDwell());
        $this$buildStartPanel_u24lambda_u2476.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2476.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda12
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$76$lambda$75(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u2478 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u2478.setText("Controles ESP32/celular: trocar mãos (direita ↔ esquerda)");
        $this$buildStartPanel_u24lambda_u2478.setChecked(ControllerHub.INSTANCE.getSwapHands());
        $this$buildStartPanel_u24lambda_u2478.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u2478.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda13
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$78$lambda$77(VrRoomActivity.this, compoundButton, z);
            }
        });
        LinearLayout $this$buildStartPanel_u24lambda_u2485 = new LinearLayout(this);
        $this$buildStartPanel_u24lambda_u2485.setOrientation(1);
        buildStartPanel$lambda$85$rebuild($this$buildStartPanel_u24lambda_u2485, this);
        LinearLayout $this$buildStartPanel_u24lambda_u2489 = new LinearLayout(this);
        $this$buildStartPanel_u24lambda_u2489.setOrientation(1);
        TextView $this$buildStartPanel_u24lambda_u2489_u24lambda_u2486 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2489_u24lambda_u2486.setText("Modo gamepad Xbox (Start + A nos controles VR): GRIP e botão extra são botões EXTRAS. Toque para escolher qual botão do Xbox cada um aciona.");
        $this$buildStartPanel_u24lambda_u2489_u24lambda_u2486.setTextColor(Color.rgb(137, 201, 255));
        $this$buildStartPanel_u24lambda_u2489_u24lambda_u2486.setTextSize(12.0f);
        $this$buildStartPanel_u24lambda_u2489.addView($this$buildStartPanel_u24lambda_u2489_u24lambda_u2486);
        Pair[] pairArr = {TuplesKt.to("gripl", "Grip ESQUERDO"), TuplesKt.to("gripr", "Grip DIREITO"), TuplesKt.to("extral", "Extra (D4) ESQUERDO"), TuplesKt.to("extrar", "Extra (D4) DIREITO")};
        int i = 0;
        for (int i2 = 4; i < i2; i2 = 4) {
            Pair pair = pairArr[i];
            final String key = (String) pair.component1();
            final String rotulo = (String) pair.component2();
            final Button $this$buildStartPanel_u24lambda_u2489_u24lambda_u2488 = new Button(this);
            $this$buildStartPanel_u24lambda_u2489_u24lambda_u2488.setAllCaps(false);
            buildStartPanel$lambda$89$lambda$88$refresh($this$buildStartPanel_u24lambda_u2489_u24lambda_u2488, rotulo, this, key);
            $this$buildStartPanel_u24lambda_u2489_u24lambda_u2488.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VrRoomActivity.buildStartPanel$lambda$89$lambda$88$lambda$87(VrRoomActivity.this, key, $this$buildStartPanel_u24lambda_u2489_u24lambda_u2488, rotulo, view);
                }
            });
            $this$buildStartPanel_u24lambda_u2489.addView($this$buildStartPanel_u24lambda_u2489_u24lambda_u2488);
            i++;
            pairArr = pairArr;
        }
        LinearLayout $this$buildStartPanel_u24lambda_u2498 = new LinearLayout(this);
        int i3 = 0;
        $this$buildStartPanel_u24lambda_u2498.setOrientation(1);
        final TextView $this$buildStartPanel_u24lambda_u2498_u24lambda_u2491 = new TextView(this);
        $this$buildStartPanel_u24lambda_u2498_u24lambda_u2491.setTextColor(Color.rgb(137, 201, 255));
        $this$buildStartPanel_u24lambda_u2498_u24lambda_u2491.setTextSize(12.0f);
        buildStartPanel$lambda$98$lambda$91$refresh$90($this$buildStartPanel_u24lambda_u2498_u24lambda_u2491, this);
        $this$buildStartPanel_u24lambda_u2498_u24lambda_u2491.setTag(new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$cardboardBox$1$info$1$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VrRoomActivity.buildStartPanel$lambda$98$lambda$91$refresh$90($this$buildStartPanel_u24lambda_u2498_u24lambda_u2491, VrRoomActivity.this);
            }
        });
        $this$buildStartPanel_u24lambda_u2498.addView($this$buildStartPanel_u24lambda_u2498_u24lambda_u2491);
        Pair[] pairArr2 = {TuplesKt.to("Cardboard V2 (2015: lentes 64 mm, FOV 60°)", new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$cardboardBox$1$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VrRoomActivity.this.cardboardSave(CardboardViewer.INSTANCE.presetV2());
                VrRoomActivity.this.toast("Visor: Cardboard V2");
            }
        }), TuplesKt.to("Cardboard V1 (2014: lentes 60 mm, FOV 40°)", new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$cardboardBox$1$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VrRoomActivity.this.cardboardSave(CardboardViewer.INSTANCE.presetV1());
                VrRoomActivity.this.toast("Visor: Cardboard V1");
            }
        }), TuplesKt.to("Desligar (usar ajustes manuais)", new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$cardboardBox$1$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VrRoomActivity.this.cardboardSave(null);
                VrRoomActivity.this.toast("Visor Cardboard desligado");
            }
        })};
        int i4 = 0;
        while (i4 < 3) {
            Pair pair2 = pairArr2[i4];
            String rot = (String) pair2.component1();
            final Function0 act = (Function0) pair2.component2();
            Button $this$buildStartPanel_u24lambda_u2498_u24lambda_u2493 = new Button(this);
            $this$buildStartPanel_u24lambda_u2498_u24lambda_u2493.setText(rot);
            $this$buildStartPanel_u24lambda_u2498_u24lambda_u2493.setAllCaps(false);
            $this$buildStartPanel_u24lambda_u2498_u24lambda_u2493.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VrRoomActivity.buildStartPanel$lambda$98$lambda$93$lambda$92(act, $this$buildStartPanel_u24lambda_u2498_u24lambda_u2491, view);
                }
            });
            $this$buildStartPanel_u24lambda_u2498.addView($this$buildStartPanel_u24lambda_u2498_u24lambda_u2493);
            i4++;
            i3 = i3;
            pairArr2 = pairArr2;
        }
        Button $this$buildStartPanel_u24lambda_u2498_u24lambda_u2497 = new Button(this);
        $this$buildStartPanel_u24lambda_u2498_u24lambda_u2497.setText("Colar o link do QR do meu visor");
        $this$buildStartPanel_u24lambda_u2498_u24lambda_u2497.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u2498_u24lambda_u2497.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$98$lambda$97$lambda$96(VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2498_u24lambda_u2491, view);
            }
        });
        $this$buildStartPanel_u24lambda_u2498.addView($this$buildStartPanel_u24lambda_u2498_u24lambda_u2497);
        CheckBox $this$buildStartPanel_u24lambda_u24100 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u24100.setText("Controles giram junto com a cabeça (desligado = a cabeça só leva a posição; a direção é só do controle — recomendado)");
        $this$buildStartPanel_u24lambda_u24100.setChecked(this.hubFollowRot);
        $this$buildStartPanel_u24lambda_u24100.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24100.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda18
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$100$lambda$99(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u24102 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u24102.setText("Visor Cardboard: mostrar a interface (divisor central, engrenagem, voltar)");
        $this$buildStartPanel_u24lambda_u24102.setChecked(this.state.getCbHud());
        $this$buildStartPanel_u24lambda_u24102.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24102.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda19
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$102$lambda$101(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u24104 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u24104.setText("Controles: inverter esquerda/direita do apontar");
        $this$buildStartPanel_u24lambda_u24104.setChecked(this.hubInvYaw);
        $this$buildStartPanel_u24lambda_u24104.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24104.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda20
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$104$lambda$103(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u24106 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u24106.setText("Controles: inverter cima/baixo do apontar");
        $this$buildStartPanel_u24lambda_u24106.setChecked(this.hubInvPitch);
        $this$buildStartPanel_u24lambda_u24106.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24106.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda21
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$106$lambda$105(VrRoomActivity.this, compoundButton, z);
            }
        });
        CheckBox $this$buildStartPanel_u24lambda_u24108 = new CheckBox(this);
        $this$buildStartPanel_u24lambda_u24108.setText("Dedos na tela como controles (metade esquerda = esquerdo, direita = direito). Tocar = clique; segurar um instante e arrastar = mover a mira");
        $this$buildStartPanel_u24lambda_u24108.setChecked(this.fingerCtl);
        $this$buildStartPanel_u24lambda_u24108.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24108.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda23
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$108$lambda$107(VrRoomActivity.this, compoundButton, z);
            }
        });
        updateScaleLabel();
        LinearLayout BuildStartPanel$mkPage = buildStartPanel$mkPage(this);
        LinearLayout BuildStartPanel$mkPage2 = buildStartPanel$mkPage(this);
        LinearLayout BuildStartPanel$mkPage3 = buildStartPanel$mkPage(this);
        LinearLayout BuildStartPanel$mkPage4 = buildStartPanel$mkPage(this);
        LinearLayout BuildStartPanel$mkPage5 = buildStartPanel$mkPage(this);
        LinearLayout BuildStartPanel$mkPage6 = buildStartPanel$mkPage(this);
        LinearLayout BuildStartPanel$mkPage7 = buildStartPanel$mkPage(this);
        LinearLayout $this$buildStartPanel_u24lambda_u24138 = new LinearLayout(this);
        $this$buildStartPanel_u24lambda_u24138.setOrientation(1);
        Ref.ObjectRef tgt = new Ref.ObjectRef();
        tgt.element = BuildStartPanel$mkPage;
        EditText editText = this.urlField;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlField");
            editText = null;
        }
        buildStartPanel$lambda$138$addView(tgt, editText);
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2416);
        tgt.element = BuildStartPanel$mkPage2;
        buildStartPanel$lambda$138$addView(tgt, buildStartPanel$lambda$138$head(this, "Tela e mundo"));
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2418);
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2420);
        TextView $this$buildStartPanel_u24lambda_u24138_u24lambda_u24110 = new TextView(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24110.setText("Posição e rotação da tela");
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24110.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24110.setTextSize(15.0f);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24110.setPadding(0, dp(10), 0, dp(2));
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24110);
        buildStartPanel$lambda$138$scrBar(this, tgt, "Órbita em volta de você (← esquerda / direita →)", new Function0<Float>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(VrRoomActivity.this.state.getScrAz());
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                VrRoomActivity.this.state.setScrAz(it);
            }
        }, -180, 180);
        buildStartPanel$lambda$138$scrBar(this, tgt, "Órbita para cima / baixo", new Function0<Float>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(VrRoomActivity.this.state.getScrEl());
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                VrRoomActivity.this.state.setScrEl(it);
            }
        }, -80, 80);
        buildStartPanel$lambda$138$scrBar(this, tgt, "Girar a tela — esquerda/direita (eixo vertical)", new Function0<Float>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(VrRoomActivity.this.state.getScrYaw());
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                VrRoomActivity.this.state.setScrYaw(it);
            }
        }, -180, 180);
        buildStartPanel$lambda$138$scrBar(this, tgt, "Girar a tela — inclinar para cima/baixo", new Function0<Float>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(VrRoomActivity.this.state.getScrPitch());
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$9
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                VrRoomActivity.this.state.setScrPitch(it);
            }
        }, -180, 180);
        buildStartPanel$lambda$138$scrBar(this, tgt, "Girar a tela — rolar (eixo da tela)", new Function0<Float>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(VrRoomActivity.this.state.getScrRoll());
            }
        }, new Function1<Float, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$11
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float it) {
                VrRoomActivity.this.state.setScrRoll(it);
            }
        }, -180, 180);
        Button $this$buildStartPanel_u24lambda_u24138_u24lambda_u24113 = new Button(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24113.setText("Tela reta à frente (zerar)");
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24113.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24113.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$138$lambda$113$lambda$112(VrRoomActivity.this, view);
            }
        });
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24113);
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2440);
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2442);
        buildStartPanel$lambda$138$addView(tgt, buildCamZoomControls());
        buildStartPanel$lambda$138$addView(tgt, buildStartPanel$lambda$138$head(this, "Ambiente da sala 3D"));
        Pair[] pairArr3 = {TuplesKt.to(0, "Sala (padrão)"), TuplesKt.to(1, "Na Lua (superfície lunar, Terra no céu estrelado)"), TuplesKt.to(2, "Aurora boreal (ar livre, fogueira)")};
        int i5 = 0;
        for (int i6 = 3; i5 < i6; i6 = 3) {
            Pair pair3 = pairArr3[i5];
            final int idx = ((Number) pair3.component1()).intValue();
            final String nome = (String) pair3.component2();
            Button $this$buildStartPanel_u24lambda_u24138_u24lambda_u24115 = new Button(this);
            $this$buildStartPanel_u24lambda_u24138_u24lambda_u24115.setText(nome);
            $this$buildStartPanel_u24lambda_u24138_u24lambda_u24115.setAllCaps(false);
            $this$buildStartPanel_u24lambda_u24138_u24lambda_u24115.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda25
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VrRoomActivity.buildStartPanel$lambda$138$lambda$115$lambda$114(VrRoomActivity.this, idx, nome, view);
                }
            });
            buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24115);
            i5++;
        }
        tgt.element = BuildStartPanel$mkPage3;
        buildStartPanel$lambda$138$addView(tgt, buildStartPanel$lambda$138$head(this, "Rastreamento"));
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2428);
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u24108);
        buildStartPanel$lambda$138$addView(tgt, ExtrasUi.INSTANCE.build(this));
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2432);
        TextView $this$buildStartPanel_u24lambda_u24138_u24lambda_u24116 = new TextView(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24116.setText("3DoF/6DoF e controles Bluetooth: escolha na tela inicial do WaterVR.");
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24116.setTextSize(12.0f);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24116.setTextColor(-7829368);
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24116);
        tgt.element = BuildStartPanel$mkPage4;
        buildStartPanel$lambda$138$addView(tgt, buildStartPanel$lambda$138$head(this, "Modo PC (SteamVR)"));
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2446);
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2450);
        buildStartPanel$lambda$138$addView(tgt, $this$buildStartPanel_u24lambda_u2452);
        Ref.ObjectRef advTgt = new Ref.ObjectRef();
        advTgt.element = BuildStartPanel$mkPage5;
        Button $this$buildStartPanel_u24lambda_u24138_u24lambda_u24118 = new Button(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24118.setText("📏  Ajustar distância entre as duas telas e profundidade 3D");
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24118.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24118.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$138$lambda$118$lambda$117(VrRoomActivity.this, view);
            }
        });
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24118);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2461);
        buildStartPanel$lambda$138$av(advTgt, tolBar);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2463);
        buildStartPanel$lambda$138$av(advTgt, fovBar);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2464);
        buildStartPanel$lambda$138$av(advTgt, lensBar);
        advTgt.element = BuildStartPanel$mkPage3;
        final TextView $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119 = new TextView(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119.setTextColor(Color.rgb(147, 199, 255));
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119.setTextSize(12.0f);
        final Button $this$buildStartPanel_u24lambda_u24138_u24lambda_u24120 = new Button(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24120.setAllCaps(false);
        final Button $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121 = new Button(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121.setAllCaps(false);
        Button $this$buildStartPanel_u24lambda_u24138_u24lambda_u24122 = new Button(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24122.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24122.setText("Calibrar escala: controle a 40 cm da câmera (agora)");
        final TextView $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123 = new TextView(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123.setTextColor(-1);
        final TextView $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124 = new TextView(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24120.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$138$lambda$125(VrRoomActivity.this, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24120, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119, view);
            }
        });
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$138$lambda$126(VrRoomActivity.this, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24120, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119, view);
            }
        });
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24122.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$138$lambda$127(VrRoomActivity.this, $this$buildStartPanel_u24lambda_u2459, $this$buildStartPanel_u24lambda_u2460, $this$buildStartPanel_u24lambda_u2461, $this$buildStartPanel_u24lambda_u2462, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24120, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119, view);
            }
        });
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24120);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123);
        buildStartPanel$lambda$138$av(advTgt, makeBar(80, RangesKt.coerceIn((int) (this.state.getDotsScreenW() - 40.0f), 0, 80), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$19
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setDotsScreenW(p + 40.0f);
                VrRoomActivity.this.savePrefs();
                VrRoomActivity.buildStartPanel$lambda$138$refreshDots($this$buildStartPanel_u24lambda_u24138_u24lambda_u24120, VrRoomActivity.this, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119);
            }
        }));
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124);
        buildStartPanel$lambda$138$av(advTgt, makeBar(140, RangesKt.coerceIn((int) (this.state.getDotsScreenH() - 80.0f), 0, 140), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$20
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setDotsScreenH(p + 80.0f);
                VrRoomActivity.this.savePrefs();
                VrRoomActivity.buildStartPanel$lambda$138$refreshDots($this$buildStartPanel_u24lambda_u24138_u24lambda_u24120, VrRoomActivity.this, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119);
            }
        }));
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24122);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119);
        buildStartPanel$lambda$138$refreshDots($this$buildStartPanel_u24lambda_u24138_u24lambda_u24120, this, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24121, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24123, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24124, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24119);
        advTgt.element = BuildStartPanel$mkPage6;
        SPenUi.addTo$default(SPenUi.INSTANCE, this, BuildStartPanel$mkPage6, 0, 4, null);
        advTgt.element = BuildStartPanel$mkPage7;
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2456);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2476);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2498);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24102);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24100);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2478);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2485);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2489);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24104);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24106);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2472);
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u2457);
        TextView textView2 = this.diagLabel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diagLabel");
            textView2 = null;
        }
        buildStartPanel$lambda$138$av(advTgt, textView2);
        final Button $this$buildStartPanel_u24lambda_u24138_u24lambda_u24132 = new Button(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24132.setAllCaps(false);
        buildStartPanel$lambda$138$lambda$132$upd$128($this$buildStartPanel_u24lambda_u24138_u24lambda_u24132, this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24132.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda31
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$138$lambda$132$lambda$131(VrRoomActivity.this, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24132, view);
            }
        });
        buildStartPanel$lambda$138$av(advTgt, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24132);
        final Button $this$buildStartPanel_u24lambda_u24138_u24lambda_u24137 = new Button(this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24137.setAllCaps(false);
        buildStartPanel$lambda$138$lambda$137$upd$133($this$buildStartPanel_u24lambda_u24138_u24lambda_u24137, this);
        $this$buildStartPanel_u24lambda_u24138_u24lambda_u24137.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$138$lambda$137$lambda$136(VrRoomActivity.this, $this$buildStartPanel_u24lambda_u24138_u24lambda_u24137, view);
            }
        });
        final Button $this$buildStartPanel_u24lambda_u24139 = new Button(this);
        $this$buildStartPanel_u24lambda_u24139.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u24139.setTextSize(16.0f);
        $this$buildStartPanel_u24lambda_u24139.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24139.setStateListAnimator(null);
        this.stereoBigRefresh = new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                boolean on = VrRoomActivity.this.state.getStereo();
                $this$buildStartPanel_u24lambda_u24139.setText(on ? "👁  3D (estéreo): LIGADO   ·   toque para usar em 2D" : "🖥  2D (sem 3D): toque para ligar o 3D");
                $this$buildStartPanel_u24lambda_u24139.setBackground(Ui.INSTANCE.soft(VrRoomActivity.this, on ? Color.rgb(36, 110, 56) : Ui.INSTANCE.getCARD(), 30));
                if ($this$buildStartPanel_u24lambda_u2418.isChecked() != on) {
                    $this$buildStartPanel_u24lambda_u2418.setChecked(on);
                }
            }
        };
        $this$buildStartPanel_u24lambda_u24139.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda34
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$140(VrRoomActivity.this, view);
            }
        });
        Function0<Unit> function0 = this.stereoBigRefresh;
        if (function0 != null) {
            function0.invoke();
            Unit unit5 = Unit.INSTANCE;
        }
        DisplayMetrics dmx = getResources().getDisplayMetrics();
        final int landW = Math.max(dmx.widthPixels, dmx.heightPixels);
        final int landH = Math.min(dmx.widthPixels, dmx.heightPixels);
        final int vivid = Color.rgb(255, 196, 0);
        final Button $this$buildStartPanel_u24lambda_u24141 = new Button(this);
        $this$buildStartPanel_u24lambda_u24141.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u24141.setTextSize(16.0f);
        $this$buildStartPanel_u24lambda_u24141.setStateListAnimator(null);
        $this$buildStartPanel_u24lambda_u24141.setGravity(17);
        final Ref.ObjectRef resBox = new Ref.ObjectRef();
        $this$buildStartPanel_u24lambda_u24141.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda35
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$142(VrRoomActivity.this, resBox, $this$buildStartPanel_u24lambda_u24141, vivid, VrRoomActivity.this, landW, landH, view);
            }
        });
        buildStartPanel$liteRefresh(this, $this$buildStartPanel_u24lambda_u24141, vivid, this);
        final int[] resValues = {100, 90, 80, 70, 60, 50};
        resBox.element = new Ui.ChoiceBox(this, "Resolução da tela", buildStartPanel$resText(this, landW, landH), new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String str2;
                int[] $this$map$iv = resValues;
                int i7 = landW;
                int i8 = landH;
                Collection destination$iv$iv = new ArrayList($this$map$iv.length);
                int length = $this$map$iv.length;
                int i9 = 0;
                while (i9 < length) {
                    int item$iv$iv = $this$map$iv[i9];
                    int i10 = (i7 * item$iv$iv) / 100;
                    int i11 = (i8 * item$iv$iv) / 100;
                    switch (item$iv$iv) {
                        case 60:
                            str2 = "bem leve, imagem suave";
                            break;
                        case 70:
                            str2 = "leve (é a do modo leve)";
                            break;
                        case 80:
                            str2 = "equilíbrio entre nitidez e FPS";
                            break;
                        case 90 /* 90 */:
                            str2 = "quase igual à nativa";
                            break;
                        case 100:
                            str2 = "nativa: mais nítida e mais pesada";
                            break;
                        default:
                            str2 = "levíssima, imagem borrada";
                            break;
                    }
                    String str3 = str2;
                    int[] $this$map$iv2 = $this$map$iv;
                    String sub = i10 + " × " + i11 + " px · " + str3;
                    destination$iv$iv.add(new Ui.Opt(item$iv$iv + "%" + (item$iv$iv == 100 ? "  (nativa)" : ""), sub, false, 4, null));
                    i9++;
                    $this$map$iv = $this$map$iv2;
                    i7 = i7;
                }
                List opts = (List) destination$iv$iv;
                Ui ui = Ui.INSTANCE;
                VrRoomActivity vrRoomActivity = VrRoomActivity.this;
                int iCoerceAtLeast = RangesKt.coerceAtLeast(ArraysKt.indexOf(resValues, VrRoomActivity.this.state.getResScale()), 0);
                final VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
                final int[] iArr = resValues;
                final Ref.ObjectRef<Ui.ChoiceBox> objectRef = resBox;
                final int i12 = landW;
                final int i13 = landH;
                ui.pickCard(vrRoomActivity, "Resolução da tela", "Quanto MENOS resolução, mais FPS e menos calor — mas a imagem fica mais borrada. O modo leve já limita a 70 %.", opts, iCoerceAtLeast, new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.8.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i14) {
                        Ui.ChoiceBox choiceBox7;
                        vrRoomActivity2.state.setResScale(iArr[i14]);
                        vrRoomActivity2.savePrefs();
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("resBox");
                            choiceBox7 = null;
                        } else {
                            choiceBox7 = objectRef.element;
                        }
                        choiceBox7.setValue(VrRoomActivity.buildStartPanel$resText(vrRoomActivity2, i12, i13));
                    }
                });
            }
        });
        final float maxHz = maxDisplayHz();
        final Ref.ObjectRef fpsLimitBox = new Ref.ObjectRef();
        fpsLimitBox.element = new Ui.ChoiceBox(this, "Limite de FPS da Sala VR", buildStartPanel$fpsText(this, maxHz), new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.9
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String sub;
                int[] $this$map$iv = VrRoomActivity.this.fpsSteps;
                float f = maxHz;
                Collection destination$iv$iv = new ArrayList($this$map$iv.length);
                int length = $this$map$iv.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        List opts = (List) destination$iv$iv;
                        Ui ui = Ui.INSTANCE;
                        VrRoomActivity vrRoomActivity = VrRoomActivity.this;
                        String str2 = "O limite NÃO pode ser maior que a taxa de atualização (Hz) da tela — a sua vai até " + ((int) maxHz) + " Hz. Quanto MAIS FPS, mais o celular esquenta e mais bateria gasta.";
                        int[] $this$indexOfFirst$iv = VrRoomActivity.this.fpsSteps;
                        VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
                        int index$iv = 0;
                        int length2 = $this$indexOfFirst$iv.length;
                        while (index$iv < length2 && $this$indexOfFirst$iv[index$iv] < vrRoomActivity2.state.getFpsLimit()) {
                            index$iv++;
                        }
                        if (index$iv >= length2) {
                            index$iv = -1;
                        }
                        int it = index$iv;
                        int length3 = it < 0 ? VrRoomActivity.this.fpsSteps.length - 1 : it;
                        final VrRoomActivity vrRoomActivity3 = VrRoomActivity.this;
                        final Ref.ObjectRef<Ui.ChoiceBox> objectRef = fpsLimitBox;
                        final float f2 = maxHz;
                        ui.pickCard(vrRoomActivity, "Limite de FPS da Sala VR", str2, opts, length3, new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.9.3
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                invoke(num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int i8) {
                                Ui.ChoiceBox choiceBox7;
                                vrRoomActivity3.state.setFpsLimit(vrRoomActivity3.fpsSteps[i8]);
                                vrRoomActivity3.savePrefs();
                                if (objectRef.element == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("fpsLimitBox");
                                    choiceBox7 = null;
                                } else {
                                    choiceBox7 = objectRef.element;
                                }
                                choiceBox7.setValue(VrRoomActivity.buildStartPanel$fpsText(vrRoomActivity3, f2));
                            }
                        });
                        return;
                    }
                    int item$iv$iv = $this$map$iv[i7];
                    boolean ok = ((float) item$iv$iv) <= 0.5f + f;
                    if (ok) {
                        switch (item$iv$iv) {
                            case 30:
                                sub = "economiza bateria e esfria; movimento menos fluido";
                                break;
                            case 45:
                                sub = "meio-termo: fluido e ainda frio";
                                break;
                            case 60:
                                sub = "fluido — recomendado";
                                break;
                            case 90 /* 90 */:
                                sub = "muito fluido; esquenta mais";
                                break;
                            case 120:
                                sub = "ultra fluido; esquenta bastante";
                                break;
                            default:
                                sub = "máximo; só vale em telas gamer e esquenta muito";
                                break;
                        }
                    } else {
                        sub = "acima da sua tela (" + ((int) f) + " Hz) — indisponível";
                    }
                    destination$iv$iv.add(new Ui.Opt(item$iv$iv + " FPS", sub, ok));
                    i7++;
                    $this$map$iv = $this$map$iv;
                }
            }
        });
        Switch $this$buildStartPanel_u24lambda_u24144 = new Switch(this);
        $this$buildStartPanel_u24lambda_u24144.setText("🌡  Modo sustentável (recomendado)");
        $this$buildStartPanel_u24lambda_u24144.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24144.setTextSize(15.0f);
        $this$buildStartPanel_u24lambda_u24144.setChecked(this.state.getSustain());
        $this$buildStartPanel_u24lambda_u24144.setPadding(0, dp(10), 0, dp(2));
        $this$buildStartPanel_u24lambda_u24144.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda36
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                VrRoomActivity.buildStartPanel$lambda$144$lambda$143(VrRoomActivity.this, compoundButton, z);
            }
        });
        float tempNow = new ThermalGovernor(this, new Function2<Integer, Float, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$tempNow$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Float f) {
                invoke(num.intValue(), f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i7, float f) {
            }
        }).batteryTempC();
        TextView $this$buildStartPanel_u24lambda_u24145 = new TextView(this);
        if (tempNow > 0.0f) {
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(tempNow)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = "\nTemperatura da bateria agora: " + str2 + " °C.";
        } else {
            str = "";
        }
        $this$buildStartPanel_u24lambda_u24145.setText("Baixa o FPS sozinho quando o celular esquenta muito e volta ao normal quando esfria — evita superaquecimento e travamentos. Vale só dentro da Sala VR." + str);
        $this$buildStartPanel_u24lambda_u24145.setTextSize(12.0f);
        $this$buildStartPanel_u24lambda_u24145.setTextColor(Ui.INSTANCE.getMUTED());
        $this$buildStartPanel_u24lambda_u24145.setLineSpacing(0.0f, 1.1f);
        LinearLayout $this$buildStartPanel_u24lambda_u24146 = Ui.INSTANCE.section(this, "⚡", "Desempenho", "Menos calor e mais fluidez no seu celular.");
        this.perfBox = new Ui.ChoiceBox(this, "Perfil de desempenho", "", () -> {
            pickPerfProfile();
            return Unit.INSTANCE;
        });
        showPerfProfile();
        $this$buildStartPanel_u24lambda_u24146.addView(this.perfBox);
        $this$buildStartPanel_u24lambda_u24146.addView($this$buildStartPanel_u24lambda_u24141, new LinearLayout.LayoutParams(-1, -2));
        if (resBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resBox");
            choiceBox = null;
        } else {
            choiceBox = (Ui.ChoiceBox) resBox.element;
        }
        $this$buildStartPanel_u24lambda_u24146.addView(choiceBox);
        if (fpsLimitBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fpsLimitBox");
            choiceBox2 = null;
        } else {
            choiceBox2 = (Ui.ChoiceBox) fpsLimitBox.element;
        }
        $this$buildStartPanel_u24lambda_u24146.addView(choiceBox2);
        $this$buildStartPanel_u24lambda_u24146.addView($this$buildStartPanel_u24lambda_u24144);
        $this$buildStartPanel_u24lambda_u24146.addView($this$buildStartPanel_u24lambda_u24145);
        addSwitch($this$buildStartPanel_u24lambda_u24146, "🛡  Proteção de calor (recomendado)",
                "Se o celular ficar quente demais, avisa, reduz a carga e pausa a câmera e as mãos até esfriar. Funciona mesmo com o modo sustentável desligado, e também no Storm Saber aberto fora da sala.",
                this.state.heatGuard, (b, on) -> {
                    this.state.heatGuard = on;
                    savePrefs();
                });
        this.lightSwitch = addSwitch($this$buildStartPanel_u24lambda_u24146, "🪶  Câmera e mãos leves",
                "Procura as mãos 15 vezes por segundo, em meia resolução, e usa a menor imagem de câmera disponível. As mãos respondem um pouco mais devagar.",
                this.state.lightTrack, (b, on) -> {
                    this.state.lightTrack = on;
                    savePrefs();
                });
        addSwitch($this$buildStartPanel_u24lambda_u24146, "💤  Descansar sem mãos à vista",
                "Sem nenhuma mão por 3 segundos, procura 10 vezes por segundo e esquenta menos. Quando a mão aparece, volta à velocidade cheia.",
                this.state.handSaver, (b, on) -> {
                    this.state.handSaver = on;
                    savePrefs();
                });
        addSwitch($this$buildStartPanel_u24lambda_u24146, "✋  Ajudar a mão na borda da câmera",
                "Com o polegar ou o indicador fora da imagem, não cria pinça falsa e segura por até 1 segundo a que já existia. A mão que some pela borda espera meio segundo antes de apagar.",
                this.state.edgeHands, (b, on) -> {
                    this.state.edgeHands = on;
                    savePrefs();
                });
        addSwitch($this$buildStartPanel_u24lambda_u24146, "✋  Poupar com as mãos paradas",
                "Com as mãos à vista mas paradas por 1,5 segundo, faz 15 leituras por segundo. Qualquer movimento ou pinça volta à velocidade cheia. No StormSaber com as mãos e no Modo PC, não reduz.",
                this.state.stillSaver, (b, on) -> {
                    this.state.stillSaver = on;
                    savePrefs();
                });
        this.padRestSwitch = addSwitch($this$buildStartPanel_u24lambda_u24146, "🎮  Descansar as mãos com o controle em uso",
                "Enquanto você usa o gamepad, a câmera para de procurar as mãos. Elas voltam 4 segundos depois que você larga o controle. No StormSaber com as mãos e no Modo PC, continuam sempre ativas.",
                this.state.padRest, (b, on) -> {
                    this.state.padRest = on;
                    savePrefs();
                });
        final int[] handFpsValues = {15, 20, 30, 45, 60, 90, 120};
        final Ref.ObjectRef handFpsBox = new Ref.ObjectRef();
        handFpsBox.element = new Ui.ChoiceBox(this, "FPS do rastreamento das mãos", this.state.getHandMaxFps() + " FPS", new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.10
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String str3;
                int[] $this$map$iv = handFpsValues;
                Collection destination$iv$iv = new ArrayList($this$map$iv.length);
                for (int item$iv$iv : $this$map$iv) {
                    String str4 = item$iv$iv + " FPS";
                    switch (item$iv$iv) {
                        case 15:
                            str3 = "bem leve; as mãos ficam \"travadinhas\"";
                            break;
                        case 20:
                            str3 = "leve";
                            break;
                        case 30:
                            str3 = "bom equilíbrio";
                            break;
                        case 45:
                            str3 = "fluido";
                            break;
                        case 60:
                            str3 = "muito fluido — padrão";
                            break;
                        case 90 /* 90 */:
                            str3 = "só em celular forte";
                            break;
                        default:
                            str3 = "só em celular muito forte";
                            break;
                    }
                    destination$iv$iv.add(new Ui.Opt(str4, str3, false, 4, null));
                }
                List opts = (List) destination$iv$iv;
                Ui ui = Ui.INSTANCE;
                VrRoomActivity vrRoomActivity = VrRoomActivity.this;
                int[] $this$indexOfFirst$iv = handFpsValues;
                VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
                int index$iv = 0;
                int length = $this$indexOfFirst$iv.length;
                while (index$iv < length && $this$indexOfFirst$iv[index$iv] < vrRoomActivity2.state.getHandMaxFps()) {
                    index$iv++;
                }
                if (index$iv >= length) {
                    index$iv = -1;
                }
                int it = index$iv;
                int length2 = it < 0 ? handFpsValues.length - 1 : it;
                final VrRoomActivity vrRoomActivity3 = VrRoomActivity.this;
                final int[] iArr = handFpsValues;
                final Ref.ObjectRef<Ui.ChoiceBox> objectRef = handFpsBox;
                ui.pickCard(vrRoomActivity, "FPS do rastreamento das mãos", "Quantas vezes por segundo o app procura as suas mãos na câmera. Mais FPS = mãos mais fluidas, mas mais calor. A câmera entrega no máximo 60 imagens por segundo, então acima disso quase não faz diferença.", opts, length2, new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.10.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i7) {
                        Ui.ChoiceBox choiceBox7;
                        vrRoomActivity3.state.setHandMaxFps(iArr[i7]);
                        vrRoomActivity3.savePrefs();
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("handFpsBox");
                            choiceBox7 = null;
                        } else {
                            choiceBox7 = objectRef.element;
                        }
                        choiceBox7.setValue(vrRoomActivity3.state.getHandMaxFps() + " FPS");
                    }
                });
            }
        });
        final TextView smoothLabel = new TextView(this);
        smoothLabel.setTextColor(-1);
        smoothLabel.setTextSize(14.0f);
        smoothLabel.setPadding(0, dp(12), 0, 0);
        buildStartPanel$smoothText(smoothLabel, this);
        SeekBar smoothBar = makeBar(100, this.state.getHandStabilize(), new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$smoothBar$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int p) {
                VrRoomActivity.this.state.setHandStabilize(p);
                VrRoomActivity.buildStartPanel$smoothText(smoothLabel, VrRoomActivity.this);
                VrRoomActivity.this.getSharedPreferences("vrroom", 0).edit().putInt("handstab", p).apply();
            }
        });
        final Ref.ObjectRef steamBox = new Ref.ObjectRef();
        steamBox.element = new Ui.ChoiceBox(this, "Mãos no SteamVR", buildStartPanel$steamText(this), new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.11
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                int cur;
                List<Ui.Opt> listListOf = CollectionsKt.listOf(new Ui.Opt[]{new Ui.Opt("Completo", "Posição + gestos (pinça = trigger, punho = grip).", false, 4, null), new Ui.Opt("Só movimento", "Só a posição. Os botões vêm de outros controles (ESP32 ou outros celulares); o driver junta posição da câmera + rotação/botões do controle.", false, 4, null), new Ui.Opt("Só gestos", "Só pinça/punho, sem posição.", false, 4, null), new Ui.Opt("Desligado", "Não manda as mãos ao SteamVR.", false, 4, null)});
                if (VrRoomActivity.this.state.getPcSendPos() && VrRoomActivity.this.state.getPcSendPinch()) {
                    cur = 0;
                } else if (VrRoomActivity.this.state.getPcSendPos()) {
                    cur = 1;
                } else {
                    cur = VrRoomActivity.this.state.getPcSendPinch() ? 2 : 3;
                }
                Ui ui = Ui.INSTANCE;
                VrRoomActivity vrRoomActivity = VrRoomActivity.this;
                final VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
                final Ref.ObjectRef<Ui.ChoiceBox> objectRef = steamBox;
                ui.pickCard(vrRoomActivity, "Mãos no SteamVR", "Com controles físicos, use “Só movimento”: a câmera cuida da posição e o controle, de botões e rotação.", listListOf, cur, new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.11.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i7) {
                        Ui.ChoiceBox choiceBox7;
                        vrRoomActivity2.state.setPcSendPos(i7 == 0 || i7 == 1);
                        vrRoomActivity2.state.setPcSendPinch(i7 == 0 || i7 == 2);
                        PcLink pcLink = vrRoomActivity2.pcLink;
                        if (pcLink != null) {
                            pcLink.setSendPos(vrRoomActivity2.state.getPcSendPos());
                        }
                        PcLink pcLink2 = vrRoomActivity2.pcLink;
                        if (pcLink2 != null) {
                            pcLink2.setSendPinch(vrRoomActivity2.state.getPcSendPinch());
                        }
                        vrRoomActivity2.savePrefs();
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("steamBox");
                            choiceBox7 = null;
                        } else {
                            choiceBox7 = objectRef.element;
                        }
                        choiceBox7.setValue(VrRoomActivity.buildStartPanel$steamText(vrRoomActivity2));
                    }
                });
            }
        });
        LinearLayout $this$buildStartPanel_u24lambda_u24149 = Ui.INSTANCE.section(this, "✋", "Mãos", "Rastreamento pela câmera: fluidez e firmeza.");
        this.perfSync = () -> {
            ((Ui.ChoiceBox) resBox.element).setValue(buildStartPanel$resText(this, landW, landH));
            ((Ui.ChoiceBox) fpsLimitBox.element).setValue(buildStartPanel$fpsText(this, maxHz));
            ((Ui.ChoiceBox) handFpsBox.element).setValue(this.state.getHandMaxFps() + " FPS");
            $this$buildStartPanel_u24lambda_u24144.setChecked(this.state.getSustain());
            this.lightSwitch.setChecked(this.state.lightTrack);
        };
        if (handFpsBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handFpsBox");
            choiceBox3 = null;
        } else {
            choiceBox3 = (Ui.ChoiceBox) handFpsBox.element;
        }
        $this$buildStartPanel_u24lambda_u24149.addView(choiceBox3);
        $this$buildStartPanel_u24lambda_u24149.addView(smoothLabel);
        $this$buildStartPanel_u24lambda_u24149.addView(smoothBar);
        addGestureCard($this$buildStartPanel_u24lambda_u24149);
        if (steamBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("steamBox");
            choiceBox4 = null;
        } else {
            choiceBox4 = (Ui.ChoiceBox) steamBox.element;
        }
        $this$buildStartPanel_u24lambda_u24149.addView(choiceBox4);
        TextView $this$buildStartPanel_u24lambda_u24149_u24lambda_u24148 = new TextView(this);
        $this$buildStartPanel_u24lambda_u24149_u24lambda_u24148.setText("Mais opções (duas mãos, mão simples, sensibilidade…): Opções › Mãos.");
        $this$buildStartPanel_u24lambda_u24149_u24lambda_u24148.setTextSize(12.0f);
        $this$buildStartPanel_u24lambda_u24149_u24lambda_u24148.setTextColor(Ui.INSTANCE.getMUTED());
        $this$buildStartPanel_u24lambda_u24149_u24lambda_u24148.setPadding(0, dp(6), 0, 0);
        $this$buildStartPanel_u24lambda_u24149.addView($this$buildStartPanel_u24lambda_u24149_u24lambda_u24148);
        final Ref.ObjectRef sepBox = new Ref.ObjectRef();
        sepBox.element = new Ui.ChoiceBox(this, "Distância entre as duas telas", buildStartPanel$sepText(this, this), new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (VrRoomActivity.this.lensViewerReady()) {
                    VrRoomActivity.this.pickLensSeparation();
                    return;
                }
                SeparationCard separationCard = SeparationCard.INSTANCE;
                VrRoomActivity vrRoomActivity = VrRoomActivity.this;
                VrState vrState = VrRoomActivity.this.state;
                final VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
                Function0<Unit> function1 = new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.12.1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        vrRoomActivity2.updateSepFrac();
                        vrRoomActivity2.savePrefs();
                    }
                };
                final Ref.ObjectRef<Ui.ChoiceBox> objectRef = sepBox;
                final VrRoomActivity vrRoomActivity3 = VrRoomActivity.this;
                final VrRoomActivity vrRoomActivity4 = VrRoomActivity.this;
                separationCard.show(vrRoomActivity, vrState, function1, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.12.2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Ui.ChoiceBox choiceBox7;
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sepBox");
                            choiceBox7 = null;
                        } else {
                            choiceBox7 = objectRef.element;
                        }
                        choiceBox7.setValue(VrRoomActivity.buildStartPanel$sepText(vrRoomActivity3, vrRoomActivity4));
                    }
                });
            }
        });
        final Ref.ObjectRef kbSizeBox = new Ref.ObjectRef();
        final float[] kbSizes = {1.0f, 1.15f, 1.3f, 1.5f, 1.75f, 2.0f};
        kbSizeBox.element = new Ui.ChoiceBox(this, "Tamanho do teclado virtual", buildStartPanel$kbSizeText(this), new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.13
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String str3;
                String str4;
                float[] $this$map$iv = kbSizes;
                Collection destination$iv$iv = new ArrayList($this$map$iv.length);
                int length = $this$map$iv.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        break;
                    }
                    float item$iv$iv = $this$map$iv[i7];
                    int iRound = Math.round(100 * item$iv$iv);
                    if (item$iv$iv == 1.0f) {
                        str3 = "  (tamanho antigo)";
                    } else {
                        str3 = item$iv$iv == 1.3f ? "  (padrão)" : "";
                    }
                    String str5 = iRound + "%" + str3;
                    if (item$iv$iv <= 1.0f) {
                        str4 = "compacto";
                    } else if (item$iv$iv <= 1.3f) {
                        str4 = "confortável";
                    } else {
                        str4 = item$iv$iv <= 1.5f ? "grande: teclas fáceis de mirar" : "enorme: ocupa bastante da vista, bom para laser ou mão distante";
                    }
                    destination$iv$iv.add(new Ui.Opt(str5, str4, false, 4, null));
                    i7++;
                }
                List opts = (List) destination$iv$iv;
                Ui ui = Ui.INSTANCE;
                VrRoomActivity vrRoomActivity = VrRoomActivity.this;
                float[] $this$indexOfFirst$iv = kbSizes;
                VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
                int index$iv = 0;
                int length2 = $this$indexOfFirst$iv.length;
                while (true) {
                    if (index$iv >= length2) {
                        index$iv = -1;
                        break;
                    } else {
                        if ($this$indexOfFirst$iv[index$iv] >= vrRoomActivity2.state.getKbScale() - 0.01f) {
                            break;
                        } else {
                            index$iv++;
                        }
                    }
                }
                int it = index$iv;
                int length3 = it < 0 ? kbSizes.length - 1 : it;
                final VrRoomActivity vrRoomActivity3 = VrRoomActivity.this;
                final float[] fArr = kbSizes;
                final Ref.ObjectRef<Ui.ChoiceBox> objectRef = kbSizeBox;
                ui.pickCard(vrRoomActivity, "Tamanho do teclado virtual", "O teclado já nasce logo ABAIXO da tela, sem tapá-la. Teclas maiores são mais fáceis de acertar com o laser ou com a mão.", opts, length3, new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildStartPanel.13.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i8) {
                        Ui.ChoiceBox choiceBox7;
                        vrRoomActivity3.state.setKbScale(fArr[i8]);
                        vrRoomActivity3.state.updateGeom();
                        vrRoomActivity3.savePrefs();
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("kbSizeBox");
                            choiceBox7 = null;
                        } else {
                            choiceBox7 = objectRef.element;
                        }
                        choiceBox7.setValue(VrRoomActivity.buildStartPanel$kbSizeText(vrRoomActivity3));
                    }
                });
            }
        });
        LinearLayout $this$buildStartPanel_u24lambda_u24150 = Ui.INSTANCE.section(this, "📏", "Imagem do headset", "Alinhe as duas imagens com as lentes e ajuste o teclado.");
        this.sepChoice = (Ui.ChoiceBox) sepBox.element;
        if (sepBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sepBox");
            choiceBox5 = null;
        } else {
            choiceBox5 = (Ui.ChoiceBox) sepBox.element;
        }
        $this$buildStartPanel_u24lambda_u24150.addView(choiceBox5);
        if (kbSizeBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kbSizeBox");
            choiceBox6 = null;
        } else {
            choiceBox6 = (Ui.ChoiceBox) kbSizeBox.element;
        }
        $this$buildStartPanel_u24lambda_u24150.addView(choiceBox6);
        this.voiceSwitch = addSwitch($this$buildStartPanel_u24lambda_u24150, "🎤  Digitar por voz",
                "Põe a tecla Voz no teclado da sala. O microfone só abre depois do toque na tecla e fecha no fim da frase. Quem entende a fala é o serviço de voz do celular, que pode enviar o áudio pela internet.",
                this.voiceKey, (b, on) -> setVoice(false, on));
        this.voiceOnlySwitch = addSwitch($this$buildStartPanel_u24lambda_u24150, "🎤  Teclado apenas por voz",
                "Troca o teclado inteiro por um botão de microfone do mesmo tamanho. Toque nele e fale. Dizer só \"enter\" confirma, e só \"apagar\" desfaz a última frase.",
                this.voiceOnly, (b, on) -> setVoice(true, on));
        LinearLayout $this$buildStartPanel_u24lambda_u24160 = new LinearLayout(this);
        $this$buildStartPanel_u24lambda_u24160.setOrientation(1);
        $this$buildStartPanel_u24lambda_u24160.addView($this$buildStartPanel_u24lambda_u248);
        LinearLayout.LayoutParams $this$buildStartPanel_u24lambda_u24160_u24lambda_u24151 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24151.topMargin = dp(4);
        Unit unit6 = Unit.INSTANCE;
        $this$buildStartPanel_u24lambda_u24160.addView($this$buildStartPanel_u24lambda_u2444, $this$buildStartPanel_u24lambda_u24160_u24lambda_u24151);
        LinearLayout.LayoutParams $this$buildStartPanel_u24lambda_u24160_u24lambda_u24152 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24152.topMargin = dp(10);
        Unit unit7 = Unit.INSTANCE;
        $this$buildStartPanel_u24lambda_u24160.addView($this$buildStartPanel_u24lambda_u24139, $this$buildStartPanel_u24lambda_u24160_u24lambda_u24152);
        LinearLayout.LayoutParams $this$buildStartPanel_u24lambda_u24160_u24lambda_u24153 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24153.topMargin = dp(10);
        Unit unit8 = Unit.INSTANCE;
        $this$buildStartPanel_u24lambda_u24160.addView($this$buildStartPanel_u24lambda_u2454, $this$buildStartPanel_u24lambda_u24160_u24lambda_u24153);
        LinearLayout.LayoutParams $this$buildStartPanel_u24lambda_u24160_u24lambda_u24154 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24154.topMargin = dp(14);
        Unit unit9 = Unit.INSTANCE;
        addEyeCareSection($this$buildStartPanel_u24lambda_u24160);
        addSafeAreaSection($this$buildStartPanel_u24lambda_u24160);
        addDiagSection($this$buildStartPanel_u24lambda_u24160);
        $this$buildStartPanel_u24lambda_u24160.addView($this$buildStartPanel_u24lambda_u24146, $this$buildStartPanel_u24lambda_u24160_u24lambda_u24154);
        LinearLayout.LayoutParams $this$buildStartPanel_u24lambda_u24160_u24lambda_u24155 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24155.topMargin = dp(12);
        Unit unit10 = Unit.INSTANCE;
        $this$buildStartPanel_u24lambda_u24160.addView($this$buildStartPanel_u24lambda_u24149, $this$buildStartPanel_u24lambda_u24160_u24lambda_u24155);
        LinearLayout.LayoutParams $this$buildStartPanel_u24lambda_u24160_u24lambda_u24156 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24156.topMargin = dp(12);
        Unit unit11 = Unit.INSTANCE;
        $this$buildStartPanel_u24lambda_u24160.addView($this$buildStartPanel_u24lambda_u24150, $this$buildStartPanel_u24lambda_u24160_u24lambda_u24156);
        Button $this$buildStartPanel_u24lambda_u24160_u24lambda_u24158 = new Button(this);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24158.setText("💜  Me ajude a continuar melhorando o StormVR");
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24158.setAllCaps(false);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24158.setTextColor(-1);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24158.setStateListAnimator(null);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24158.setBackground(Ui.INSTANCE.round(Ui.INSTANCE.getCARD(), 30, this, Ui.INSTANCE.getACCENT()));
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24158.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda37
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VrRoomActivity.buildStartPanel$lambda$160$lambda$158$lambda$157(VrRoomActivity.this, view);
            }
        });
        LinearLayout.LayoutParams $this$buildStartPanel_u24lambda_u24160_u24lambda_u24159 = new LinearLayout.LayoutParams(-1, -2);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24159.topMargin = dp(10);
        $this$buildStartPanel_u24lambda_u24160_u24lambda_u24159.bottomMargin = dp(6);
        Unit unit12 = Unit.INSTANCE;
        $this$buildStartPanel_u24lambda_u24160.addView($this$buildStartPanel_u24lambda_u24160_u24lambda_u24158, $this$buildStartPanel_u24lambda_u24160_u24lambda_u24159);
        View tabsView = Ui.INSTANCE.tabs(this, (List) CollectionsKt.listOf(new Pair[]{TuplesKt.to("🌐 Navegador", BuildStartPanel$mkPage), TuplesKt.to("🖥 Tela", BuildStartPanel$mkPage2), TuplesKt.to("✋ Mãos e 6DoF", BuildStartPanel$mkPage3), TuplesKt.to("🔭 Lente", BuildStartPanel$mkPage5), TuplesKt.to("✒️ S Pen", BuildStartPanel$mkPage6), TuplesKt.to("🎮 Modo PC", BuildStartPanel$mkPage4), TuplesKt.to("⚙ Avançado", BuildStartPanel$mkPage7)}), 0, $this$buildStartPanel_u24lambda_u24160, 16);
        LinearLayout $this$buildStartPanel_u24lambda_u24161 = new LinearLayout(this);
        $this$buildStartPanel_u24lambda_u24161.setOrientation(1);
        $this$buildStartPanel_u24lambda_u24161.setPadding(dp(16), dp(14), dp(16), dp(4));
        $this$buildStartPanel_u24lambda_u24161.setBackground(Ui.INSTANCE.screenBg());
        $this$buildStartPanel_u24lambda_u24161.addView(tabsView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        Ui.INSTANCE.polish(this, $this$buildStartPanel_u24lambda_u24161);
        return $this$buildStartPanel_u24lambda_u24161;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$12$lambda$11(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.stepScale(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$14$lambda$13(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.stepScale(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$18$lambda$17(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setStereo(c);
        this$0.savePrefs();
        Function0<Unit> function0 = this$0.stereoBigRefresh;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$20$lambda$19(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setCurved(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$22$lambda$21(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setSixDof(c && new Prefs(this$0).getDev6dof());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$24$lambda$23(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setHandsOn(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$26$lambda$25(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setHandLasers(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$28$lambda$27(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.savePrefs();
        this$0.returningFromHandCfg = true;
        this$0.startActivity(new Intent(this$0, (Class<?>) SettingsActivity.class).putExtra(SettingsActivity.EXTRA_TAB, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$30$lambda$29(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setStableAim(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$32$lambda$31(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showFps = c;
        new Prefs(this$0).setShowFps(c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$34$lambda$33(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setHandOutline(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$36$lambda$35(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setTwoHands(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$38$lambda$37(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setLite(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$40$lambda$39(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setPassthrough(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$42$lambda$41(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setCamFill(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$44$lambda$43(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        enterVr$default(this$0, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$46$lambda$45(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setPcMode(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$48$lambda$47(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Prefs pr = new Prefs(this$0);
        pr.setBtForward(c);
        BtForward.INSTANCE.setHost(pr.getHost());
        BtForward.INSTANCE.setEnabled(c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$50$lambda$49(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setPcSendPos(c);
        PcLink pcLink = this$0.pcLink;
        if (pcLink != null) {
            pcLink.setSendPos(c);
        }
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$52$lambda$51(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setPcSendPinch(c);
        PcLink pcLink = this$0.pcLink;
        if (pcLink != null) {
            pcLink.setSendPinch(c);
        }
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$54$lambda$53(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.enterVr(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$56$lambda$55(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setFsFill(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$refreshLabels(TextView ipdLabel, VrRoomActivity this$0, TextView sepLabel, TextView tolLabel, TextView hsLabel) {
        ipdLabel.setText("Distância entre os olhos (profundidade 3D): " + ((int) this$0.state.getIpdMm()) + " mm");
        sepLabel.setText("Distância entre o centro das 2 imagens: " + (this$0.state.getSepMm() > 0.0f ? "+" : "") + ((int) this$0.state.getSepMm()) + " mm");
        tolLabel.setText("Tolerância de clique / estabilização da mão: " + this$0.state.getTolPct() + "%");
        hsLabel.setText("Tamanho da mão (calibra a distância das mãos): " + ((int) (this$0.state.getHandScale() * 100)) + "%");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$refreshLens(TextView fovLabel, VrRoomActivity this$0, TextView lensLabel) {
        String str;
        fovLabel.setText("FOV de cada olho (modo 3D): " + ((int) this$0.state.getFovDeg()) + "°");
        if (this$0.state.getK1() >= 0.005f || this$0.state.getK2() >= 0.005f) {
            str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this$0.state.getK1())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "desligada";
        }
        lensLabel.setText("Distorção da lente: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$refreshFreeze(TextView freezeLabel, VrRoomActivity this$0) {
        freezeLabel.setText("Estabilizar o clique: " + this$0.state.getClickFreezeMs() + " ms (ponteiro parado ao apertar o gatilho)");
    }

    private static final void buildStartPanel$refreshHandMode(Button handModeBtn, VrRoomActivity this$0) {
        handModeBtn.setText(this$0.state.getHandMode() == 0 ? "Mãos: SIMPLES (aberta · punho · pinça) — toque para articulada" : "Mãos: ARTICULADA (todos os dedos) — toque para simples");
        handModeBtn.setBackground(Ui.INSTANCE.round(this$0.state.getHandMode() == 0 ? Color.rgb(36, 110, 56) : Ui.INSTANCE.getCARD2(), 14, this$0, this$0.state.getHandMode() == 0 ? Color.rgb(102, 187, 106) : Ui.INSTANCE.getSTROKE()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$67(VrRoomActivity this$0, Button handModeBtn, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(handModeBtn, "$handModeBtn");
        this$0.state.setHandMode(1 - this$0.state.getHandMode());
        buildStartPanel$refreshHandMode(handModeBtn, this$0);
        this$0.getSharedPreferences("vrroom", 0).edit().putInt("handmode42", this$0.state.getHandMode()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$refreshStab(TextView stabLabel, VrRoomActivity this$0) {
        String str;
        if (this$0.state.getHandStabilize() == 0) {
            str = "Estabilizar mãos: DESLIGADO (mãos sem filtro)";
        } else {
            str = "Estabilizar mãos: " + this$0.state.getHandStabilize() + "% (menos tremor nas pontas; 0 = sem filtro)";
        }
        stabLabel.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$refreshCursor(TextView cursorLabel, VrRoomActivity this$0) {
        cursorLabel.setText("Suavização do cursor: " + this$0.state.getCursorSmooth() + "% (mais = mais firme parado; movimento rápido continua sem atraso)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$refreshPinch(TextView pinchLabel, VrRoomActivity this$0) {
        pinchLabel.setText("Suavização da bolinha da pinça: " + ((int) (this$0.state.getPinchSmooth() * 100)) + "% (0 = cola nos dedos)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$72$lambda$71(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setImuPos(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$74$lambda$73(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setSbs(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$76$lambda$75(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setDwell(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$78$lambda$77(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ControllerHub.INSTANCE.setSwapHands(c);
        this$0.savePrefs();
    }

    private static final void buildStartPanel$lambda$85$rebuild(final LinearLayout $this_apply, final VrRoomActivity this$0) {
        String str;
        $this_apply.removeAllViews();
        TextView $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2479 = new TextView(this$0);
        $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2479.setText("Qual controle é qual (fica salvo, mesmo se reconectar). Ligue os controles antes de abrir esta tela.");
        $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2479.setTextColor(Color.rgb(137, 201, 255));
        $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2479.setTextSize(12.0f);
        $this_apply.addView($this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2479);
        List<Triple<String, String, Integer>> listKnown = ControllerHub.INSTANCE.known();
        int i = -1;
        if (listKnown.isEmpty()) {
            TextView $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2480 = new TextView(this$0);
            $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2480.setText("Nenhum controle visto ainda.");
            $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2480.setTextColor(-1);
            $this_apply.addView($this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2480);
        }
        for (Triple<String, String, Integer> triple : listKnown) {
            final String key = triple.component1();
            String desc = triple.component2();
            int slot = triple.component3().intValue();
            TextView $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2481 = new TextView(this$0);
            switch (slot) {
                case 0:
                    str = "● DIREITO  ";
                    break;
                case 1:
                    str = "● ESQUERDO  ";
                    break;
                default:
                    str = "○ automático  ";
                    break;
            }
            $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2481.setText(str + (desc.length() > 0 ? desc : key));
            $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2481.setTextColor(i);
            $this_apply.addView($this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2481);
            LinearLayout $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484 = new LinearLayout(this$0);
            $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484.setOrientation(0);
            Pair[] pairArr = {TuplesKt.to("É o DIREITO", 0), TuplesKt.to("É o ESQUERDO", 1), TuplesKt.to("Automático", Integer.valueOf(i))};
            int i2 = 0;
            while (i2 < 3) {
                Pair pair = pairArr[i2];
                String lab = (String) pair.component1();
                final int v = ((Number) pair.component2()).intValue();
                Button $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484_u24lambda_u2483 = new Button(this$0);
                $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484_u24lambda_u2483.setText(lab);
                $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484_u24lambda_u2483.setAllCaps(false);
                $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484_u24lambda_u2483.setTextSize(12.0f);
                $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484_u24lambda_u2483.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VrRoomActivity.buildStartPanel$lambda$85$rebuild$lambda$84$lambda$83$lambda$82(key, v, $this_apply, this$0, view);
                    }
                });
                $this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484.addView($this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484_u24lambda_u2483);
                i2++;
                listKnown = listKnown;
            }
            $this_apply.addView($this$buildStartPanel_u24lambda_u2485_u24rebuild_u24lambda_u2484);
            i = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$85$rebuild$lambda$84$lambda$83$lambda$82(String key, int $v, LinearLayout this_apply, VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ControllerHub.INSTANCE.setPin(key, $v);
        buildStartPanel$lambda$85$rebuild(this_apply, this$0);
    }

    private static final void buildStartPanel$lambda$89$lambda$88$refresh(Button $this_apply, String rotulo, VrRoomActivity this$0, String key) {
        $this_apply.setText(rotulo + ": " + this$0.gripMapNames[this$0.gripMapGet(key)]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$89$lambda$88$lambda$87(VrRoomActivity this$0, String key, Button this_apply, String rotulo, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(rotulo, "$rotulo");
        this$0.getSharedPreferences("hubpad", 0).edit().putInt(key, (this$0.gripMapGet(key) + 1) % this$0.gripMapBits.length).apply();
        buildStartPanel$lambda$89$lambda$88$refresh(this_apply, rotulo, this$0, key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$98$lambda$91$refresh$90(TextView $this_apply, VrRoomActivity this$0) {
        $this_apply.setText("Visor Google Cardboard (SDK 1.36): " + (this$0.state.getCbOn() ? "LIGADO — lentes e FOV do visor, distorção do SDK (a distorção manual fica ignorada)" : "desligado — usa a distorção/FOV manuais"));
    }

    private static final void buildStartPanel$lambda$98$refreshInfo(TextView info) {
        Object tag = info.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Function0<kotlin.Unit>");
        ((Function0) TypeIntrinsics.beforeCheckcastToFunctionOfArity(tag, 0)).invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$98$lambda$93$lambda$92(Function0 act, TextView info, View it) {
        Intrinsics.checkNotNullParameter(act, "$act");
        Intrinsics.checkNotNullParameter(info, "$info");
        act.invoke();
        buildStartPanel$lambda$98$refreshInfo(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$98$lambda$97$lambda$96(final VrRoomActivity this$0, final TextView info, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        final EditText $this$buildStartPanel_u24lambda_u2498_u24lambda_u2497_u24lambda_u2496_u24lambda_u2494 = new EditText(this$0);
        $this$buildStartPanel_u24lambda_u2498_u24lambda_u2497_u24lambda_u2496_u24lambda_u2494.setHint("https://google.com/cardboard/cfg?p=...");
        new AlertDialog.Builder(this$0).setTitle("Link do QR do visor").setView($this$buildStartPanel_u24lambda_u2498_u24lambda_u2497_u24lambda_u2496_u24lambda_u2494).setPositiveButton("Usar", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda45
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                VrRoomActivity.buildStartPanel$lambda$98$lambda$97$lambda$96$lambda$95($this$buildStartPanel_u24lambda_u2498_u24lambda_u2497_u24lambda_u2496_u24lambda_u2494, this$0, info, dialogInterface, i);
            }
        }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$98$lambda$97$lambda$96$lambda$95(EditText et, VrRoomActivity this$0, TextView info, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(et, "$et");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(info, "$info");
        CardboardViewer.Params p = CardboardViewer.INSTANCE.fromUrl(et.getText().toString());
        if (p != null) {
            this$0.cardboardSave(p);
            this$0.toast("Visor: " + p.getVendor() + " " + p.getModel());
            buildStartPanel$lambda$98$refreshInfo(info);
            return;
        }
        this$0.toast("Link não reconhecido (precisa ser o link do QR do visor)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$100$lambda$99(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hubFollowRot = c;
        this$0.getSharedPreferences("hubpad", 0).edit().putBoolean("followrot65", c).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$102$lambda$101(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setCbHud(c);
        this$0.getSharedPreferences("cardboard", 0).edit().putBoolean("hud", c).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$104$lambda$103(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hubInvYaw = c;
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$106$lambda$105(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hubInvPitch = c;
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$108$lambda$107(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.fingerCtl = c;
        if (!c) {
            this$0.fAim.reset();
        }
        this$0.savePrefs();
    }

    private static final LinearLayout buildStartPanel$mkPage(VrRoomActivity this$0) {
        return Ui.INSTANCE.page(this$0);
    }

    private static final void buildStartPanel$lambda$138$addView(Ref.ObjectRef<LinearLayout> objectRef, View v) {
        objectRef.element.addView(v);
    }

    private static final TextView buildStartPanel$lambda$138$head(VrRoomActivity this$0, String t) {
        TextView $this$buildStartPanel_u24lambda_u24138_u24head_u24lambda_u24109 = new TextView(this$0);
        $this$buildStartPanel_u24lambda_u24138_u24head_u24lambda_u24109.setText(t);
        $this$buildStartPanel_u24lambda_u24138_u24head_u24lambda_u24109.setTextSize(15.0f);
        $this$buildStartPanel_u24lambda_u24138_u24head_u24lambda_u24109.setTextColor(Ui.INSTANCE.getACCENT());
        $this$buildStartPanel_u24lambda_u24138_u24head_u24lambda_u24109.setPadding(0, this$0.dp(14), 0, this$0.dp(4));
        return $this$buildStartPanel_u24lambda_u24138_u24head_u24lambda_u24109;
    }

    private static final void buildStartPanel$lambda$138$scrBar(VrRoomActivity this$0, Ref.ObjectRef<LinearLayout> objectRef, final String name, final Function0<Float> function0, final Function1<? super Float, Unit> function1, final int lo, int hi) {
        final TextView $this$buildStartPanel_u24lambda_u24138_u24scrBar_u24lambda_u24111 = new TextView(this$0);
        $this$buildStartPanel_u24lambda_u24138_u24scrBar_u24lambda_u24111.setTextColor(Color.rgb(147, 199, 255));
        $this$buildStartPanel_u24lambda_u24138_u24scrBar_u24lambda_u24111.setTextSize(13.0f);
        buildStartPanel$lambda$138$scrBar$upd($this$buildStartPanel_u24lambda_u24138_u24scrBar_u24lambda_u24111, name, function0);
        buildStartPanel$lambda$138$addView(objectRef, $this$buildStartPanel_u24lambda_u24138_u24scrBar_u24lambda_u24111);
        buildStartPanel$lambda$138$addView(objectRef, this$0.makeBar(hi - lo, ((int) function0.invoke().floatValue()) - lo, new Function1<Integer, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$scrBar$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int v) {
                function1.invoke(Float.valueOf(lo + v));
                VrRoomActivity.buildStartPanel$lambda$138$scrBar$upd($this$buildStartPanel_u24lambda_u24138_u24scrBar_u24lambda_u24111, name, function0);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$scrBar$upd(TextView lb, String $name, Function0<Float> function0) {
        lb.setText($name + ": " + ((int) function0.invoke().floatValue()) + "°");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$lambda$113$lambda$112(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setScrAz(0.0f);
        this$0.state.setScrEl(0.0f);
        this$0.state.setScrYaw(0.0f);
        this$0.state.setScrPitch(0.0f);
        this$0.state.setScrRoll(0.0f);
        this$0.savePrefs();
        this$0.toast("Tela zerada: reinicie a Sala para atualizar os controles do painel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$lambda$115$lambda$114(VrRoomActivity this$0, int $idx, String nome, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(nome, "$nome");
        this$0.state.setRoomTheme($idx);
        this$0.savePrefs();
        this$0.toast("Ambiente: " + nome);
    }

    private static final void buildStartPanel$lambda$138$av(Ref.ObjectRef<LinearLayout> objectRef, View v) {
        objectRef.element.addView(v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$lambda$118$lambda$117(final VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SeparationCard.INSTANCE.show(this$0, this$0.state, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$15$1$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this$0.updateSepFrac();
                this$0.savePrefs();
            }
        }, new Function0<Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildStartPanel$options$1$15$1$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$refreshDots(Button srcBtn, VrRoomActivity this$0, Button dotHandBtn, TextView wLabel, TextView hLabel, TextView dotsInfo) {
        CharSequence charSequence;
        String str;
        srcBtn.setText(this$0.state.getHandSource() == 1 ? "Fonte do 6DoF das mãos: CONTROLE COM BOLINHAS (prévia)" : "Fonte do 6DoF das mãos: MÃOS (câmera)");
        dotHandBtn.setText("O controle com bolinhas vale como a mão: " + (this$0.state.getDotsLeft() ? "ESQUERDA" : "DIREITA"));
        wLabel.setText("Largura da TELA do celular-controle: " + ((int) this$0.state.getDotsScreenW()) + " mm");
        hLabel.setText("Altura da TELA do celular-controle: " + ((int) this$0.state.getDotsScreenH()) + " mm");
        if (this$0.state.getHandSource() == 1) {
            if (this$0.state.getDotsSeen()) {
                str = String.format("vendo as 5 (distância %.0f cm)", Arrays.copyOf(new Object[]{Float.valueOf(this$0.state.getDotsDepthRaw() * this$0.state.getHandScale() * 100.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = "não vejo as 5 bolinhas";
            }
            charSequence = "Bolinhas: " + str;
        } else {
            charSequence = "No celular-controle: Modo controle > Posição > Bolinhas, e abra o controle. Ele mostra 5 bolinhas coloridas.";
        }
        dotsInfo.setText(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$lambda$125(VrRoomActivity this$0, Button srcBtn, Button dotHandBtn, TextView wLabel, TextView hLabel, TextView dotsInfo, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(srcBtn, "$srcBtn");
        Intrinsics.checkNotNullParameter(dotHandBtn, "$dotHandBtn");
        Intrinsics.checkNotNullParameter(wLabel, "$wLabel");
        Intrinsics.checkNotNullParameter(hLabel, "$hLabel");
        Intrinsics.checkNotNullParameter(dotsInfo, "$dotsInfo");
        this$0.state.setHandSource(1 - this$0.state.getHandSource());
        if (this$0.state.getHandSource() == 1) {
            this$0.state.setHandsOn(true);
        }
        this$0.savePrefs();
        buildStartPanel$lambda$138$refreshDots(srcBtn, this$0, dotHandBtn, wLabel, hLabel, dotsInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$lambda$126(VrRoomActivity this$0, Button srcBtn, Button dotHandBtn, TextView wLabel, TextView hLabel, TextView dotsInfo, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(srcBtn, "$srcBtn");
        Intrinsics.checkNotNullParameter(dotHandBtn, "$dotHandBtn");
        Intrinsics.checkNotNullParameter(wLabel, "$wLabel");
        Intrinsics.checkNotNullParameter(hLabel, "$hLabel");
        Intrinsics.checkNotNullParameter(dotsInfo, "$dotsInfo");
        this$0.state.setDotsLeft(!this$0.state.getDotsLeft());
        this$0.savePrefs();
        buildStartPanel$lambda$138$refreshDots(srcBtn, this$0, dotHandBtn, wLabel, hLabel, dotsInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$lambda$127(VrRoomActivity this$0, TextView ipdLabel, TextView sepLabel, TextView tolLabel, TextView hsLabel, Button srcBtn, Button dotHandBtn, TextView wLabel, TextView hLabel, TextView dotsInfo, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ipdLabel, "$ipdLabel");
        Intrinsics.checkNotNullParameter(sepLabel, "$sepLabel");
        Intrinsics.checkNotNullParameter(tolLabel, "$tolLabel");
        Intrinsics.checkNotNullParameter(hsLabel, "$hsLabel");
        Intrinsics.checkNotNullParameter(srcBtn, "$srcBtn");
        Intrinsics.checkNotNullParameter(dotHandBtn, "$dotHandBtn");
        Intrinsics.checkNotNullParameter(wLabel, "$wLabel");
        Intrinsics.checkNotNullParameter(hLabel, "$hLabel");
        Intrinsics.checkNotNullParameter(dotsInfo, "$dotsInfo");
        if (this$0.state.getHandSource() == 1 && this$0.state.getDotsSeen() && this$0.state.getDotsDepthRaw() > 0.05f) {
            this$0.state.setHandScale(RangesKt.coerceIn(0.4f / this$0.state.getDotsDepthRaw(), 0.3f, 3.0f));
            this$0.savePrefs();
            buildStartPanel$refreshLabels(ipdLabel, this$0, sepLabel, tolLabel, hsLabel);
            buildStartPanel$lambda$138$refreshDots(srcBtn, this$0, dotHandBtn, wLabel, hLabel, dotsInfo);
            this$0.toast("Escala calibrada: " + ((int) (this$0.state.getHandScale() * 100)) + "%");
            return;
        }
        this$0.toast("Precisa estar na Sala com o modo bolinhas ligado e vendo as 5 bolinhas");
    }

    private static final void buildStartPanel$lambda$138$lambda$132$upd$128(Button $this_apply, VrRoomActivity this$0) {
        String str;
        if (this$0.state.getPredMs() <= 0.0f) {
            str = "desligada";
        } else {
            str = String.format("%.0f ms", Arrays.copyOf(new Object[]{Float.valueOf(this$0.state.getPredMs())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        $this_apply.setText("Previsão de rotação: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$lambda$132$lambda$131(VrRoomActivity this$0, Button this_apply, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        float[] o = {0.0f, 15.0f, 22.0f, 30.0f, 40.0f, 60.0f};
        int index$iv = 0;
        int length = o.length;
        while (true) {
            if (index$iv >= length) {
                index$iv = -1;
                break;
            }
            float it2 = o[index$iv];
            if (it2 >= this$0.state.getPredMs() - 0.5f) {
                break;
            } else {
                index$iv++;
            }
        }
        int it3 = index$iv;
        this$0.state.setPredMs(o[((it3 >= 0 ? it3 : 0) + 1) % o.length]);
        new Prefs(this$0).setPredictionMs((int) this$0.state.getPredMs());
        buildStartPanel$lambda$138$lambda$132$upd$128(this_apply, this$0);
    }

    private static final void buildStartPanel$lambda$138$lambda$137$upd$133(Button $this_apply, VrRoomActivity this$0) {
        $this_apply.setText("Rastreamento de mãos: no máximo " + this$0.state.getHandMaxFps() + " quadros/s (a câmera do ARCore entrega até 60; 90/120 só valem em câmeras mais rápidas)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$138$lambda$137$lambda$136(VrRoomActivity this$0, Button this_apply, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        int[] o = {15, 20, 30, 45, 60, 90, 120};
        int index$iv = 0;
        int length = o.length;
        while (true) {
            if (index$iv >= length) {
                index$iv = -1;
                break;
            }
            int it2 = o[index$iv];
            if (it2 >= this$0.state.getHandMaxFps()) {
                break;
            } else {
                index$iv++;
            }
        }
        int it3 = index$iv;
        this$0.state.setHandMaxFps(o[((it3 >= 0 ? it3 : 0) + 1) % o.length]);
        this$0.savePrefs();
        buildStartPanel$lambda$138$lambda$137$upd$133(this_apply, this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$140(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setStereo(!this$0.state.getStereo());
        this$0.savePrefs();
        Function0<Unit> function0 = this$0.stereoBigRefresh;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildStartPanel$resText(VrRoomActivity this$0, int landW, int landH) {
        int eff = this$0.state.getLite() ? Math.min(this$0.state.getResScale(), 70) : this$0.state.getResScale();
        return eff + "%  (" + ((landW * eff) / 100) + " × " + ((landH * eff) / 100) + " px)" + ((!this$0.state.getLite() || this$0.state.getResScale() <= 70) ? "" : "  · limitada pelo modo leve");
    }

    private static final void buildStartPanel$liteRefresh(VrRoomActivity this$0, Button liteBig, int vivid, VrRoomActivity ctx) {
        boolean on = this$0.state.getLite();
        liteBig.setText(on ? "⚡  MODO LEVE: LIGADO\ntoque para desligar" : "⚡  MODO LEVE: desligado\ntoque para ligar — mais FPS e menos calor");
        liteBig.setTextColor(on ? Color.rgb(24, 18, 0) : vivid);
        Ui ui = Ui.INSTANCE;
        liteBig.setBackground(on ? ui.soft(ctx, vivid, 30) : ui.round(Ui.INSTANCE.getCARD(), 30, ctx, vivid));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void buildStartPanel$lambda$142(VrRoomActivity this$0, Ref.ObjectRef resBox, Button liteBig, int $vivid, VrRoomActivity ctx, int $landW, int $landH, View it) {
        Ui.ChoiceBox choiceBox;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(resBox, "$resBox");
        Intrinsics.checkNotNullParameter(liteBig, "$liteBig");
        Intrinsics.checkNotNullParameter(ctx, "$ctx");
        this$0.state.setLite(!this$0.state.getLite());
        this$0.savePrefs();
        buildStartPanel$liteRefresh(this$0, liteBig, $vivid, ctx);
        if (resBox.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resBox");
            choiceBox = null;
        } else {
            choiceBox = (Ui.ChoiceBox) resBox.element;
        }
        choiceBox.setValue(buildStartPanel$resText(this$0, $landW, $landH));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildStartPanel$fpsText(VrRoomActivity this$0, float maxHz) {
        String str;
        int fpsLimit = this$0.state.getFpsLimit();
        if (this$0.state.getFpsLimit() > 0.5f + maxHz) {
            str = "  (a sua tela só faz " + ((int) maxHz) + " Hz)";
        } else {
            str = "";
        }
        return fpsLimit + " FPS" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$144$lambda$143(VrRoomActivity this$0, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.state.setSustain(c);
        this$0.savePrefs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$smoothText(TextView smoothLabel, VrRoomActivity this$0) {
        String str;
        int handStabilize = this$0.state.getHandStabilize();
        if (this$0.state.getHandStabilize() == 0) {
            str = "(sem filtro: mais direta, treme mais)";
        } else if (this$0.state.getHandStabilize() < 40) {
            str = "(pouca: reage rápido)";
        } else {
            str = this$0.state.getHandStabilize() < 75 ? "(equilibrada)" : "(muita: bem firme, com um pouco de atraso)";
        }
        smoothLabel.setText("Suavidade das mãos: " + handStabilize + "%  " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildStartPanel$steamText(VrRoomActivity this$0) {
        if (this$0.state.getPcSendPos() && this$0.state.getPcSendPinch()) {
            return "Completo: posição + gestos";
        }
        if (this$0.state.getPcSendPos()) {
            return "SÓ MOVIMENTO (sem gestos nem botões)";
        }
        return this$0.state.getPcSendPinch() ? "Só gestos" : "Desligado";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildStartPanel$sepText(VrRoomActivity ctx, VrRoomActivity this$0) {
        if (this$0.lensViewerReady()) {
            return this$0.lensTune.separation(this$0.lensViewerMm()) + " mm  (centro a centro)";
        }
        String str = String.format("%.1f mm  (centro a centro)", Arrays.copyOf(new Object[]{Float.valueOf(SeparationCard.INSTANCE.centerMm(ctx, this$0.state))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildStartPanel$kbSizeText(VrRoomActivity this$0) {
        return Math.round(this$0.state.getKbScale() * 100) + "%";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStartPanel$lambda$160$lambda$158$lambda$157(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startActivity(new Intent(this$0, (Class<?>) SettingsActivity.class).putExtra(SettingsActivity.EXTRA_TAB, 6));
    }

    private LinearLayout buildCamZoomControls() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(0, dp(10), 0, dp(10));
        this.camZoomLabel = new TextView(this);
        this.camZoomLabel.setTextColor(-1);
        box.addView(this.camZoomLabel);

        this.camZoomBar = new SeekBar(this);
        this.camZoomBar.setMax(CamZoom.STEPS);
        this.camZoomBar.setContentDescription("Zoom da câmera");
        this.camZoomBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar sb, int p, boolean fromUser) {
                if (fromUser) {
                    VrRoomActivity.this.state.setCamZoom(CamZoom.fromStep(p));
                    VrRoomActivity.this.updateCamZoomControls();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar sb) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar sb) {
                VrRoomActivity.this.savePrefs();
            }
        });
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.addView(camZoomButton("−", () -> CamZoom.step(this.state.getCamZoom(), -1)), new LinearLayout.LayoutParams(-2, -2));
        row.addView(this.camZoomBar, new LinearLayout.LayoutParams(0, -2, 1.0f));
        row.addView(camZoomButton("+", () -> CamZoom.step(this.state.getCamZoom(), 1)), new LinearLayout.LayoutParams(-2, -2));
        box.addView(row);

        LinearLayout presets = new LinearLayout(this);
        presets.addView(camZoomButton("Usar " + CamZoom.label(CamZoom.PRESET), () -> CamZoom.PRESET), new LinearLayout.LayoutParams(0, -2, 1.0f));
        presets.addView(camZoomButton("Padrão " + CamZoom.label(CamZoom.DEFAULT), () -> CamZoom.DEFAULT), new LinearLayout.LayoutParams(0, -2, 1.0f));
        box.addView(presets);

        TextView hint = new TextView(this);
        hint.setTextColor(-3355444);
        hint.setTextSize(12.0f);
        hint.setText("Vale no modo câmera e muda só a imagem da câmera, não o IPD nem o FOV. Fora de " + CamZoom.label(CamZoom.DEFAULT) + " as distâncias parecem diferentes: cuidado ao andar.");
        box.addView(hint);
        updateCamZoomControls();
        return box;
    }

    private Button camZoomButton(String text, final Function0<Float> value) {
        Button b = new Button(this);
        b.setText(text);
        b.setAllCaps(false);
        b.setOnClickListener(v -> setCamZoom(value.invoke()));
        return b;
    }

    private void setCamZoom(float zoom) {
        this.state.setCamZoom(zoom);
        updateCamZoomControls();
        savePrefs();
    }

    void updateCamZoomControls() {
        if (this.camZoomLabel == null || this.camZoomBar == null) {
            return;
        }
        this.camZoomLabel.setText("Zoom da câmera: " + CamZoom.label(this.state.getCamZoom()));
        this.camZoomBar.setProgress(CamZoom.toStep(this.state.getCamZoom()));
    }

    /** Muda o zoom pelo menu da mão e mostra o novo valor dentro da sala. */
    private void radialCamZoom(float zoom) {
        setCamZoom(zoom);
        this.radialHost.notice("Zoom da câmera: " + CamZoom.label(this.state.getCamZoom()) + (this.state.getPassthrough() ? "" : " (ligue a Câmera para ver)"));
    }

    private final void updateScaleLabel() {
        TextView textView = this.scaleLabel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scaleLabel");
            textView = null;
        }
        textView.setText("Largura da página: " + WIDTHS[this.widthIdx] + " px");
    }

    private final void stepScale(int delta) {
        Surface it;
        int n = RangesKt.coerceIn(this.widthIdx + delta, 0, WIDTHS.length - 1);
        if (n == this.widthIdx) {
            return;
        }
        this.widthIdx = n;
        savePrefs();
        updateScaleLabel();
        if (this.vrMode && (it = this.texSurface) != null) {
            buildBrowser(it, dpiFor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTexSurface(Surface s) {
        this.texSurface = s;
        if (s == null) {
            return;
        }
        ScreenSource src = this.screenSource;
        if (src != null) {
            src.attach(s, 1600, 900);
            return;
        }
        int dpi = dpiFor();
        if (this.vd == null || dpi != this.browserDpi) {
            buildBrowser(s, dpi);
            return;
        }
        try {
            VirtualDisplay virtualDisplay = this.vd;
            if (virtualDisplay == null) {
                return;
            }
            virtualDisplay.setSurface(s);
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0271  */
    /* JADX WARN: Code duplicated, block: B:52:0x0292 A[Catch: Exception -> 0x02bd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x02bd, blocks: (B:44:0x022f, B:52:0x0292), top: B:85:0x022f }] */
    /* JADX WARN: Code duplicated, block: B:54:0x029b  */
    /* JADX WARN: Code duplicated, block: B:57:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x02af  */
    /* JADX WARN: Code duplicated, block: B:66:0x02b5  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private final void buildBrowser(Surface s, int dpi) {
        String url;
        VirtualDisplay virtualDisplayCreateVirtualDisplay;
        if (!this.buildingSecond) {
            closeScreen2();
        }
        this.tvDpi = dpi;
        Bundle saved = new Bundle();
        WebView old = this.web;
        boolean hadPage = old != null;
        if (old == null || (url = old.getUrl()) == null) {
            url = this.homeUrl;
        }
        Intrinsics.checkNotNull(url);
        String prevUrl = url;
        if (old != null) {
            old.saveState(saved);
        }
        teardownBrowser();
        Object systemService = getSystemService("display");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        DisplayManager dm = (DisplayManager) systemService;
        try {
            virtualDisplayCreateVirtualDisplay = dm.createVirtualDisplay("vr-browser", 1600, 900, dpi, s, 10);
        } catch (Exception e) {
            virtualDisplayCreateVirtualDisplay = null;
        }
        VirtualDisplay v = virtualDisplayCreateVirtualDisplay;
        if (v == null) {
            toast("Não consegui criar o display virtual do navegador.");
            return;
        }
        this.vd = v;
        this.browserDpi = dpi;
        try {
            Presentation p = new Presentation(this, v.getDisplay());
            WebView w = new WebView(p.getContext());
            WebSettings $this$buildBrowser_u24lambda_u24163 = w.getSettings();
            $this$buildBrowser_u24lambda_u24163.setJavaScriptEnabled(true);
            $this$buildBrowser_u24lambda_u24163.setDomStorageEnabled(true);
            $this$buildBrowser_u24lambda_u24163.setMediaPlaybackRequiresUserGesture(false);
            $this$buildBrowser_u24lambda_u24163.setUseWideViewPort(false);
            $this$buildBrowser_u24lambda_u24163.setLoadWithOverviewMode(false);
            $this$buildBrowser_u24lambda_u24163.setUserAgentString(DESKTOP_UA);
            $this$buildBrowser_u24lambda_u24163.setSupportZoom(true);
            $this$buildBrowser_u24lambda_u24163.setBuiltInZoomControls(true);
            $this$buildBrowser_u24lambda_u24163.setDisplayZoomControls(false);
            w.setBackgroundColor(-1);
            w.setWebChromeClient(new WebChromeClient() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildBrowser.2
                @Override // android.webkit.WebChromeClient
                public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (VrRoomActivity.this.customView != null) {
                        callback.onCustomViewHidden();
                        return;
                    }
                    VrRoomActivity.this.customView = view;
                    VrRoomActivity.this.customCb = callback;
                    FrameLayout frameLayout = VrRoomActivity.this.tvBox;
                    if (frameLayout != null) {
                        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
                    }
                    view.bringToFront();
                }

                @Override // android.webkit.WebChromeClient
                public void onHideCustomView() {
                    VrRoomActivity.this.exitWebFullscreen();
                }
            });
            w.addJavascriptInterface(new AnonymousClass3(), "VR");
            w.setWebViewClient(new WebViewClient() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildBrowser.4
                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView view, String url2, Bitmap favicon) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    VrRoomActivity.this.currentUrl = url2;
                    view.evaluateJavascript(VrRoomActivity.PAD_JS, null);
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url2) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    VrRoomActivity.this.currentUrl = url2;
                    view.evaluateJavascript(VrRoomActivity.PAD_JS, null);
                    view.evaluateJavascript(VrRoomActivity.HOOK_JS, null);
                }
            });
            FrameLayout box = new FrameLayout(p.getContext());
            box.addView(w, new FrameLayout.LayoutParams(-1, -1));
            Context context = p.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TvHome home = new TvHome(context, this.homeHost);
            box.addView(home, new FrameLayout.LayoutParams(-1, -1));
            Context context2 = p.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            MoonlightPane moon = new MoonlightPane(context2, this);
            moon.setOnExit(new AnonymousClass5());
            moon.setOnStreamStarted(new AnonymousClass6());
            moon.setAutoHost(new Function0<String>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.buildBrowser.7
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    if (VrRoomActivity.this.trackSession || VrRoomActivity.this.getIntent().getBooleanExtra(VrRoomActivity.EXTRA_STEAMVR_ROOM, false)) {
                        return new Prefs(VrRoomActivity.this).getHost();
                    }
                    return null;
                }
            });
            box.addView(moon, new FrameLayout.LayoutParams(-1, -1));
            Context context3 = p.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            StormSaberPane saber = new StormSaberPane(context3);
            saber.setHandleTouch(false);
            saber.setInRoom(true);
            saber.setOnImport(new VrRoomActivity$buildBrowser$saber$1$1(this));
            box.addView(saber, new FrameLayout.LayoutParams(-1, -1));
            AppLauncher al = this.appLauncher;
            if (al == null) {
                al = new AppLauncher(this);
                this.appLauncher = al;
            }
            Context context4 = p.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            AppLauncherPane apps = new AppLauncherPane(context4, al, false);
            box.addView(apps, new FrameLayout.LayoutParams(-1, -1));
            ScrollView ctlPane = new ScrollView(p.getContext());
            ctlPane.setBackgroundColor(Color.rgb(4, 9, 13));
            ctlPane.setVisibility(8);
            ControllerPicker controllerPicker = ControllerPicker.INSTANCE;
            Context context5 = p.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            ctlPane.addView(controllerPicker.build(context5, true));
            box.addView(ctlPane, new FrameLayout.LayoutParams(-1, -1));
            this.tvCtl = ctlPane;
            TextView $this$buildBrowser_u24lambda_u24169 = new TextView(p.getContext());
            $this$buildBrowser_u24lambda_u24169.setText("⌂  Home");
            $this$buildBrowser_u24lambda_u24169.setTextColor(-1);
            $this$buildBrowser_u24lambda_u24169.setTextSize(15.0f);
            $this$buildBrowser_u24lambda_u24169.setGravity(17);
            $this$buildBrowser_u24lambda_u24169.setPadding(26, 12, 26, 12);
            $this$buildBrowser_u24lambda_u24169.setClickable(true);
            GradientDrawable $this$buildBrowser_u24lambda_u24169_u24lambda_u24167 = new GradientDrawable();
            $this$buildBrowser_u24lambda_u24169_u24lambda_u24167.setColor(Color.argb(170, 9, 19, 28));
            $this$buildBrowser_u24lambda_u24169_u24lambda_u24167.setCornerRadius(40.0f);
            $this$buildBrowser_u24lambda_u24169.setBackground($this$buildBrowser_u24lambda_u24169_u24lambda_u24167);
            $this$buildBrowser_u24lambda_u24169.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda47
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VrRoomActivity.buildBrowser$lambda$169$lambda$168(VrRoomActivity.this, view);
                }
            });
            this.tvBox = box;
            this.tvHome = home;
            this.tvMoon = moon;
            this.tvSaber = saber;
            this.tvHomeBtn = $this$buildBrowser_u24lambda_u24169;
            this.tvApps = apps;
            p.setContentView(box, new ViewGroup.LayoutParams(-1, -1));
            Window window = p.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(-1));
                window.setLayout(-1, -1);
                window.addFlags(131072);
                window.setSoftInputMode(3);
            }
            p.show();
            this.pres = p;
            this.web = w;
            boolean restored = hadPage && w.restoreState(saved) != null;
            if (!restored) {
                w.loadUrl(prevUrl);
            }
            applyTvVisibility();
        } catch (Exception e) {
            toast("Erro ao criar o navegador: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.stormvr.app.vrroom.VrRoomActivity$buildBrowser$3, reason: invalid class name */
    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"com/stormvr/app/vrroom/VrRoomActivity$buildBrowser$3", "", "onFocus", "", "editable", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class AnonymousClass3 {
        AnonymousClass3() {
        }

        @JavascriptInterface
        public final void onFocus(final boolean editable) {
            VrRoomActivity vrRoomActivity = VrRoomActivity.this;
            final VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
            vrRoomActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildBrowser$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.AnonymousClass3.onFocus$lambda$0(editable, vrRoomActivity2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onFocus$lambda$0(boolean $editable, VrRoomActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if ($editable) {
                if (!this$0.state.getKbVisible()) {
                    this$0.kbTargetUrl = false;
                    this$0.showKeyboard(true);
                    return;
                }
                return;
            }
            if (this$0.state.getKbVisible() && !this$0.kbTargetUrl) {
                this$0.showKeyboard(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.stormvr.app.vrroom.VrRoomActivity$buildBrowser$5, reason: invalid class name */
    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class AnonymousClass5 implements Function0<Unit> {
        AnonymousClass5() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(VrRoomActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.showTv(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            VrRoomActivity vrRoomActivity = VrRoomActivity.this;
            final VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
            vrRoomActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildBrowser$5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.AnonymousClass5.invoke$lambda$0(vrRoomActivity2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.stormvr.app.vrroom.VrRoomActivity$buildBrowser$6, reason: invalid class name */
    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class AnonymousClass6 implements Function0<Unit> {
        AnonymousClass6() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(VrRoomActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (this$0.steamVrPendingFs) {
                this$0.steamVrPendingFs = false;
                MoonlightPane moonlightPane = this$0.tvMoon;
                if (moonlightPane != null) {
                    moonlightPane.setBlockInput(true);
                }
                this$0.state.setFullscreen(true);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            VrRoomActivity vrRoomActivity = VrRoomActivity.this;
            final VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
            vrRoomActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$buildBrowser$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.AnonymousClass6.invoke$lambda$0(vrRoomActivity2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildBrowser$lambda$169$lambda$168(VrRoomActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showTv(0);
    }

    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00103\"\u0004\b8\u00105R\u001c\u00109\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010?\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010E\u001a\u0004\u0018\u00010FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010K\u001a\u0004\u0018\u00010LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lcom/stormvr/app/vrroom/VrRoomActivity$TvCtx;", "", "()V", "appLauncher", "Lcom/stormvr/app/applauncher/AppLauncher;", "getAppLauncher", "()Lcom/stormvr/app/applauncher/AppLauncher;", "setAppLauncher", "(Lcom/stormvr/app/applauncher/AppLauncher;)V", "browserDpi", "", "getBrowserDpi", "()I", "setBrowserDpi", "(I)V", "currentUrl", "", "getCurrentUrl", "()Ljava/lang/String;", "setCurrentUrl", "(Ljava/lang/String;)V", "pres", "Landroid/app/Presentation;", "getPres", "()Landroid/app/Presentation;", "setPres", "(Landroid/app/Presentation;)V", "tvApp", "getTvApp", "setTvApp", "tvApps", "Lcom/stormvr/app/applauncher/AppLauncherPane;", "getTvApps", "()Lcom/stormvr/app/applauncher/AppLauncherPane;", "setTvApps", "(Lcom/stormvr/app/applauncher/AppLauncherPane;)V", "tvBox", "Landroid/widget/FrameLayout;", "getTvBox", "()Landroid/widget/FrameLayout;", "setTvBox", "(Landroid/widget/FrameLayout;)V", "tvCtl", "Landroid/widget/ScrollView;", "getTvCtl", "()Landroid/widget/ScrollView;", "setTvCtl", "(Landroid/widget/ScrollView;)V", "tvHome", "Landroid/view/View;", "getTvHome", "()Landroid/view/View;", "setTvHome", "(Landroid/view/View;)V", "tvHomeBtn", "getTvHomeBtn", "setTvHomeBtn", "tvMoon", "Lcom/stormvr/app/vrroom/MoonlightPane;", "getTvMoon", "()Lcom/stormvr/app/vrroom/MoonlightPane;", "setTvMoon", "(Lcom/stormvr/app/vrroom/MoonlightPane;)V", "tvSaber", "Lcom/stormvr/app/vrroom/StormSaberPane;", "getTvSaber", "()Lcom/stormvr/app/vrroom/StormSaberPane;", "setTvSaber", "(Lcom/stormvr/app/vrroom/StormSaberPane;)V", "vd", "Landroid/hardware/display/VirtualDisplay;", "getVd", "()Landroid/hardware/display/VirtualDisplay;", "setVd", "(Landroid/hardware/display/VirtualDisplay;)V", "web", "Landroid/webkit/WebView;", "getWeb", "()Landroid/webkit/WebView;", "setWeb", "(Landroid/webkit/WebView;)V", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class TvCtx {
        AppLauncher appLauncher;
        private int browserDpi;
        private String currentUrl = "";
        private Presentation pres;
        private int tvApp;
        private AppLauncherPane tvApps;
        private FrameLayout tvBox;
        private ScrollView tvCtl;
        private View tvHome;
        private View tvHomeBtn;
        private MoonlightPane tvMoon;
        private StormSaberPane tvSaber;
        private VirtualDisplay vd;
        private WebView web;

        public final int getBrowserDpi() {
            return this.browserDpi;
        }

        public final Presentation getPres() {
            return this.pres;
        }

        public final VirtualDisplay getVd() {
            return this.vd;
        }

        public final WebView getWeb() {
            return this.web;
        }

        public final void setBrowserDpi(int i) {
            this.browserDpi = i;
        }

        public final void setPres(Presentation presentation) {
            this.pres = presentation;
        }

        public final void setVd(VirtualDisplay virtualDisplay) {
            this.vd = virtualDisplay;
        }

        public final void setWeb(WebView webView) {
            this.web = webView;
        }

        public final String getCurrentUrl() {
            return this.currentUrl;
        }

        public final FrameLayout getTvBox() {
            return this.tvBox;
        }

        public final View getTvHome() {
            return this.tvHome;
        }

        public final MoonlightPane getTvMoon() {
            return this.tvMoon;
        }

        public final void setCurrentUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.currentUrl = str;
        }

        public final void setTvBox(FrameLayout frameLayout) {
            this.tvBox = frameLayout;
        }

        public final void setTvHome(View view) {
            this.tvHome = view;
        }

        public final void setTvMoon(MoonlightPane moonlightPane) {
            this.tvMoon = moonlightPane;
        }

        public final View getTvHomeBtn() {
            return this.tvHomeBtn;
        }

        public final StormSaberPane getTvSaber() {
            return this.tvSaber;
        }

        public final void setTvHomeBtn(View view) {
            this.tvHomeBtn = view;
        }

        public final void setTvSaber(StormSaberPane stormSaberPane) {
            this.tvSaber = stormSaberPane;
        }

        public final AppLauncherPane getTvApps() {
            return this.tvApps;
        }

        public final void setTvApps(AppLauncherPane appLauncherPane) {
            this.tvApps = appLauncherPane;
        }

        public final ScrollView getTvCtl() {
            return this.tvCtl;
        }

        public final void setTvCtl(ScrollView scrollView) {
            this.tvCtl = scrollView;
        }

        public final AppLauncher getAppLauncher() {
            return this.appLauncher;
        }

        public final void setAppLauncher(AppLauncher appLauncher) {
            this.appLauncher = appLauncher;
        }

        public final int getTvApp() {
            return this.tvApp;
        }

        public final void setTvApp(int i) {
            this.tvApp = i;
        }
    }

    private final void saveTo(TvCtx c) {
        c.setVd(this.vd);
        c.setPres(this.pres);
        c.setWeb(this.web);
        c.setBrowserDpi(this.browserDpi);
        c.setCurrentUrl(this.currentUrl);
        c.setTvBox(this.tvBox);
        c.setTvHome(this.tvHome);
        c.setTvMoon(this.tvMoon);
        c.setTvSaber(this.tvSaber);
        c.setTvHomeBtn(this.tvHomeBtn);
        c.setTvApps(this.tvApps);
        c.setTvCtl(this.tvCtl);
        c.setAppLauncher(this.appLauncher);
        c.setTvApp(this.tvApp);
    }

    private final void loadFrom(TvCtx c) {
        this.vd = c.getVd();
        this.pres = c.getPres();
        this.web = c.getWeb();
        this.browserDpi = c.getBrowserDpi();
        this.currentUrl = c.getCurrentUrl();
        this.tvBox = c.getTvBox();
        this.tvHome = c.getTvHome();
        this.tvMoon = c.getTvMoon();
        this.tvSaber = c.getTvSaber();
        this.tvHomeBtn = c.getTvHomeBtn();
        this.tvApps = c.getTvApps();
        this.tvCtl = c.getTvCtl();
        this.appLauncher = c.getAppLauncher();
        this.tvApp = c.getTvApp();
    }

    private final void clearTv() {
        this.vd = null;
        this.pres = null;
        this.web = null;
        this.browserDpi = 0;
        this.currentUrl = "";
        this.tvBox = null;
        this.tvHome = null;
        this.tvMoon = null;
        this.tvSaber = null;
        this.tvHomeBtn = null;
        this.tvApps = null;
        this.tvCtl = null;
        this.appLauncher = null;
        this.tvApp = 0;
    }

    private final void swapScreens() {
        TvCtx other = this.ctxOther;
        if (other == null) {
            return;
        }
        TvCtx cur = new TvCtx();
        saveTo(cur);
        loadFrom(other);
        this.ctxOther = cur;
        VrState s = this.state;
        float ax = s.getOffS();
        s.setOffS(s.getWx2());
        s.setWx2(ax);
        float az = s.getOffZ();
        s.setOffZ(s.getWz2());
        s.setWz2(az);
        float aw = s.getWidth();
        s.setWidth(s.getWidth2());
        s.setWidth2(aw);
        boolean ah = s.getScreenHidden();
        s.setScreenHidden(s.getHidden2());
        s.setHidden2(ah);
        s.setLiveTex(1 - s.getLiveTex());
        s.updateGeom();
        releaseTouches();
        this.sigTb = 0;
        applyTvVisibility();
    }

    private final void toggleScreen2() {
        if (this.ctxOther != null) {
            closeScreen2();
            return;
        }
        VrRenderer vrRenderer = this.renderer;
        if (vrRenderer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer = null;
        }
        Surface surf = vrRenderer.getSurface2();
        if (surf == null) {
            toast("A 2ª tela ainda não está pronta. Tente de novo em instantes.");
            return;
        }
        TvCtx a = new TvCtx();
        saveTo(a);
        clearTv();
        this.buildingSecond = true;
        try {
            buildBrowser(surf, this.tvDpi);
        } catch (Exception e) {
            this.buildingSecond = false;
            loadFrom(a);
            toast("Não consegui criar a 2ª tela: " + e.getMessage());
            return;
        }
        this.buildingSecond = false;
        TvCtx b = new TvCtx();
        saveTo(b);
        loadFrom(a);
        this.ctxOther = b;
        Geom g = this.state.getWin();
        this.state.setWidth2(this.state.getWidth());
        this.state.setWx2(this.state.getOffS() + g.getW() + 0.05f);
        this.state.setWz2(this.state.getOffZ());
        this.state.setHidden2(false);
        this.state.setWin2On(true);
        this.state.updateGeom();
        this.ui.setS2On(true);
        toast("2ª tela criada à DIREITA. Aponte e aperte nela para selecionar (a barra, o L e a barra de mover passam para ela).");
    }

    private final void closeScreen2() {
        TvCtx other = this.ctxOther;
        if (other != null) {
            TvCtx cur = new TvCtx();
            saveTo(cur);
            loadFrom(other);
            try {
                MoonlightPane moonlightPane = this.tvMoon;
                if (moonlightPane != null) {
                    moonlightPane.close();
                }
            } catch (Exception e) {
            }
            try {
                teardownBrowser();
            } catch (Exception e2) {
            }
            loadFrom(cur);
            this.ctxOther = null;
        }
        this.state.setWin2On(false);
        this.state.setOffS(0.0f);
        this.state.setOffZ(0.0f);
        this.state.updateGeom();
        this.ui.setS2On(false);
    }

    private final void teardownBrowser() {
        try {
            MoonlightPane moonlightPane = this.tvMoon;
            if (moonlightPane != null) {
                moonlightPane.close();
            }
        } catch (Exception e) {
        }
        this.tvBox = null;
        this.tvHome = null;
        this.tvMoon = null;
        this.tvSaber = null;
        this.tvHomeBtn = null;
        this.tvApps = null;
        this.tvCtl = null;
        try {
            Presentation presentation = this.pres;
            if (presentation != null) {
                presentation.dismiss();
            }
        } catch (Exception e2) {
        }
        try {
            WebView webView = this.web;
            if (webView != null) {
                webView.destroy();
            }
        } catch (Exception e3) {
        }
        try {
            VirtualDisplay virtualDisplay = this.vd;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Exception e4) {
        }
        this.pres = null;
        this.web = null;
        this.vd = null;
    }

    private final String normalizeUrl(String text) {
        String t = StringsKt.trim((CharSequence) text).toString();
        if (t.length() == 0) {
            return "https://www.google.com";
        }
        if (KtDefaults.startsWith(t, "http://", false, 2, (Object) null) || KtDefaults.startsWith(t, "https://", false, 2, (Object) null)) {
            return t;
        }
        if (KtDefaults.contains((CharSequence) t, (CharSequence) " ", false, 2, (Object) null) || !KtDefaults.contains((CharSequence) t, (CharSequence) ".", false, 2, (Object) null)) {
            return "https://www.google.com/search?q=" + Uri.encode(t);
        }
        return "https://" + t;
    }

    private final void go(String text) {
        WebView webView = this.web;
        if (webView != null) {
            webView.loadUrl(normalizeUrl(text));
        }
    }

    private final void applyImmersive(boolean on) {
        int i;
        View decorView = getWindow().getDecorView();
        if (on) {
            i = 5894;
        } else {
            i = 0;
        }
        decorView.setSystemUiVisibility(i);
    }

    private final void applyLite() {
        GLSurfaceView gLSurfaceView = this.glView;
        GLSurfaceView gLSurfaceView2 = null;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView = null;
        }
        int w = gLSurfaceView.getWidth();
        GLSurfaceView gLSurfaceView3 = this.glView;
        if (gLSurfaceView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView3 = null;
        }
        int h = gLSurfaceView3.getHeight();
        if (w <= 0 || h <= 0) {
            return;
        }
        int pct = Math.min(this.heatRes, this.state.getLite() ? Math.min(this.state.getResScale(), 70) : this.state.getResScale());
        if (pct < 100) {
            GLSurfaceView gLSurfaceView4 = this.glView;
            if (gLSurfaceView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glView");
            } else {
                gLSurfaceView2 = gLSurfaceView4;
            }
            gLSurfaceView2.getHolder().setFixedSize(RangesKt.coerceAtLeast((int) ((w * pct) / 100.0f), 480), RangesKt.coerceAtLeast((int) ((h * pct) / 100.0f), 270));
            return;
        }
        GLSurfaceView gLSurfaceView5 = this.glView;
        if (gLSurfaceView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
        } else {
            gLSurfaceView2 = gLSurfaceView5;
        }
        gLSurfaceView2.getHolder().setSizeFromLayout();
    }

    private final float maxDisplayHz() {
        Float fValueOf;
        try {
            Display d = getWindowManager().getDefaultDisplay();
            Display.Mode cur = d.getMode();
            Display.Mode[] supportedModes = d.getSupportedModes();
            Intrinsics.checkNotNullExpressionValue(supportedModes, "getSupportedModes(...)");
            Collection destination$iv$iv = new ArrayList();
            for (Display.Mode mode : supportedModes) {
                Display.Mode it = mode;
                if (it.getPhysicalWidth() == cur.getPhysicalWidth() && it.getPhysicalHeight() == cur.getPhysicalHeight()) {
                    destination$iv$iv.add(mode);
                }
            }
            Iterator it2 = ((List) destination$iv$iv).iterator();
            if (it2.hasNext()) {
                Display.Mode it3 = (Display.Mode) it2.next();
                float refreshRate = it3.getRefreshRate();
                while (it2.hasNext()) {
                    Display.Mode it4 = (Display.Mode) it2.next();
                    refreshRate = Math.max(refreshRate, it4.getRefreshRate());
                }
                fValueOf = Float.valueOf(refreshRate);
            } else {
                fValueOf = null;
            }
            return fValueOf != null ? fValueOf.floatValue() : d.getRefreshRate();
        } catch (Throwable th) {
            return 60.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int effectiveFps() {
        int base = this.state.getFpsLimit();
        if (ThermalGovernor.limits(this.thermalLevel, this.state.getSustain(), this.state.heatGuard)) {
            int[] $this$indexOfLast$iv = this.fpsSteps;
            int i = -1;
            int length = $this$indexOfLast$iv.length - 1;
            if (length >= 0) {
                do {
                    int index$iv = length;
                    length--;
                    int it = $this$indexOfLast$iv[index$iv];
                    if (it <= base) {
                        i = index$iv;
                        break;
                    }
                } while (length >= 0);
            }
            int idx = RangesKt.coerceAtLeast(i, 0);
            return this.thermalLevel >= 3 ? 30 : this.fpsSteps[RangesKt.coerceAtLeast(idx - this.thermalLevel, 0)];
        }
        return base;
    }

    private final void applyDisplayRate(int fps) {
        Object minElem$iv;
        Object minElem$iv2;
        try {
            Display d = getWindowManager().getDefaultDisplay();
            Display.Mode cur = d.getMode();
            Display.Mode[] supportedModes = d.getSupportedModes();
            Intrinsics.checkNotNullExpressionValue(supportedModes, "getSupportedModes(...)");
            Collection destination$iv$iv = new ArrayList();
            for (Display.Mode mode : supportedModes) {
                Display.Mode it = mode;
                if (it.getPhysicalWidth() == cur.getPhysicalWidth() && it.getPhysicalHeight() == cur.getPhysicalHeight()) {
                    destination$iv$iv.add(mode);
                }
            }
            Iterable same = (List) destination$iv$iv;
            Iterable $this$filter$iv = same;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Display.Mode it2 = (Display.Mode) element$iv$iv;
                if (it2.getRefreshRate() >= ((float) fps) - 0.6f) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            Iterable cands = (List) destination$iv$iv2;
            Iterable $this$filter$iv2 = cands;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                Display.Mode it3 = (Display.Mode) element$iv$iv2;
                float k = it3.getRefreshRate() / fps;
                if (Math.abs(k - ((float) Math.round(k))) < 0.03f) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            Iterable even = (List) destination$iv$iv3;
            Iterable $this$minByOrNull$iv = even;
            Iterator iterator$iv = $this$minByOrNull$iv.iterator();
            Object maxElem$iv = null;
            if (iterator$iv.hasNext()) {
                minElem$iv = iterator$iv.next();
                if (iterator$iv.hasNext()) {
                    Display.Mode it4 = (Display.Mode) minElem$iv;
                    float minValue$iv = it4.getRefreshRate();
                    do {
                        Object e$iv = iterator$iv.next();
                        Display.Mode it5 = (Display.Mode) e$iv;
                        float v$iv = it5.getRefreshRate();
                        if (Float.compare(minValue$iv, v$iv) > 0) {
                            minElem$iv = e$iv;
                            minValue$iv = v$iv;
                        }
                    } while (iterator$iv.hasNext());
                }
            } else {
                minElem$iv = null;
            }
            Display.Mode mode2 = (Display.Mode) minElem$iv;
            if (mode2 == null) {
                Iterable $this$minByOrNull$iv2 = cands;
                Iterator iterator$iv2 = $this$minByOrNull$iv2.iterator();
                if (iterator$iv2.hasNext()) {
                    minElem$iv2 = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        Display.Mode it6 = (Display.Mode) minElem$iv2;
                        float minValue$iv2 = it6.getRefreshRate();
                        do {
                            Object e$iv2 = iterator$iv2.next();
                            Display.Mode it7 = (Display.Mode) e$iv2;
                            float v$iv2 = it7.getRefreshRate();
                            if (Float.compare(minValue$iv2, v$iv2) > 0) {
                                minElem$iv2 = e$iv2;
                                minValue$iv2 = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                } else {
                    minElem$iv2 = null;
                }
                mode2 = (Display.Mode) minElem$iv2;
                if (mode2 == null) {
                    Iterable $this$maxByOrNull$iv = same;
                    Iterator iterator$iv3 = $this$maxByOrNull$iv.iterator();
                    if (iterator$iv3.hasNext()) {
                        maxElem$iv = iterator$iv3.next();
                        if (iterator$iv3.hasNext()) {
                            Display.Mode it8 = (Display.Mode) maxElem$iv;
                            float maxValue$iv = it8.getRefreshRate();
                            do {
                                Object e$iv3 = iterator$iv3.next();
                                Display.Mode it9 = (Display.Mode) e$iv3;
                                float v$iv3 = it9.getRefreshRate();
                                if (Float.compare(maxValue$iv, v$iv3) < 0) {
                                    maxElem$iv = e$iv3;
                                    maxValue$iv = v$iv3;
                                }
                            } while (iterator$iv3.hasNext());
                        }
                    }
                    mode2 = (Display.Mode) maxElem$iv;
                }
            }
            Display.Mode want = mode2;
            if (want != null) {
                WindowManager.LayoutParams lp = getWindow().getAttributes();
                lp.preferredDisplayModeId = want.getModeId();
                getWindow().setAttributes(lp);
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyPerf() {
        int eff = effectiveFps();
        this.state.setFpsCapEff(((float) eff) >= maxDisplayHz() - 0.5f ? 0 : eff);
        applyDisplayRate(eff);
        this.state.handHeatCap = ThermalGovernor.limits(this.thermalLevel, this.state.getSustain(), this.state.heatGuard)
                ? ThermalGovernor.handCap(this.thermalLevel) : 0;
        int res = ThermalGovernor.limits(this.thermalLevel, this.state.getSustain(), this.state.heatGuard)
                ? ThermalGovernor.resCap(this.thermalLevel) : 100;
        if (res != this.heatRes) {
            this.heatRes = res;
            Log.i("VRRoom", "proteção de calor: resolução até " + res + "%");
            applyLite();
        }
    }

    private int heatRes = 100;

    private final void startPerf() {
        this.thermalLevel = 0;
        applyPerf();
        ThermalGovernor thermalGovernor = this.thermal;
        if (thermalGovernor != null) {
            thermalGovernor.stop();
        }
        if (!this.state.getSustain() && !this.state.heatGuard) {
            this.thermal = null;
            return;
        }
        ThermalGovernor it = new ThermalGovernor(this, new Function2<Integer, Float, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.startPerf.1
            public final void invoke(int lvl, float t) {
                String str;
                int prev = VrRoomActivity.this.thermalLevel;
                VrRoomActivity.this.thermalLevel = lvl;
                VrRoomActivity.this.applyPerf();
                if (VrRoomActivity.this.applyHeatPause(t)) {
                    return;
                }
                if (VrRoomActivity.this.state.heatPaused || (!VrRoomActivity.this.state.getSustain() && lvl < 2 && prev < 2)) {
                    return;
                }
                if (VrRoomActivity.this.vrMode) {
                    VrRoomActivity vrRoomActivity = VrRoomActivity.this;
                    if (lvl > prev) {
                        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(t)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        str = "🌡 Celular esquentando (bateria " + str2 + " °C): FPS limitado a " + VrRoomActivity.this.effectiveFps() + " e imagem mais leve para esfriar.";
                    } else {
                        str = "✅ Celular esfriou: FPS em " + VrRoomActivity.this.effectiveFps() + ".";
                    }
                    vrRoomActivity.toast(str);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Float f) {
                invoke(num.intValue(), f.floatValue());
                return Unit.INSTANCE;
            }
        });
        it.start();
        this.thermal = it;
    }

    /** Pausa ou devolve a câmera conforme o calor; true se mudou alguma coisa. */
    private boolean applyHeatPause(float tempC) {
        boolean pause = this.vrMode && ThermalGovernor.pausesCamera(this.thermalLevel, this.state.heatGuard, this.state.heatPaused);
        if (pause == this.state.heatPaused) {
            return false;
        }
        this.state.heatPaused = pause;
        Log.i("VRRoom", "proteção de calor: câmera " + (pause ? "pausada" : "liberada") + ", bateria " + tempC + " °C");
        if (pause) {
            stopAr();
            heatNotice("Celular quente demais (bateria " + String.format("%.1f", tempC)
                    + " °C). Câmera e mãos pausadas. Tire os óculos e deixe esfriar.");
        } else {
            // Em segundo plano a câmera fica fechada; o onResume a religa.
            if (this.screenOn) {
                startAr();
            }
            heatNotice("Celular esfriou: câmera e mãos de volta.");
        }
        return true;
    }

    /** Liga ou desliga a visão real; com a câmera pausada por calor, explica em vez de trocar a opção sem efeito. */
    private boolean toggleSeeThrough() {
        if (this.state.heatPaused) {
            String temp = this.thermal == null ? "" : " (bateria " + String.format("%.1f", this.thermal.batteryTempC()) + " °C)";
            vrNotice("Câmera pausada pelo calor", "O celular está quente" + temp + ". Ela volta sozinha quando ele esfriar.", 5000L);
            Log.i("VRRoom", "visão real recusada: câmera pausada por calor");
            return false;
        }
        this.state.setPassthrough(!this.state.getPassthrough());
        stopAr();
        startAr();
        return true;
    }

    private void heatNotice(String text) {
        if (this.state.getStereo() && !this.state.getFullscreen()) {
            vrNotice("WaterVR", text, 12000L);
        } else {
            Toast.makeText(this, text, Toast.LENGTH_LONG).show();
        }
    }

    private int perfProfile() {
        return PerfProfile.match(this.state.getFpsLimit(), this.state.getResScale(), this.state.getHandMaxFps(),
                this.state.lightTrack, this.state.getSustain(), maxDisplayHz(), this.fpsSteps);
    }

    private void showPerfProfile() {
        if (this.perfBox != null) {
            int i = perfProfile();
            this.perfBox.setValue(i == PerfProfile.CUSTOM ? "Personalizado" : PerfProfile.ALL[i].name);
        }
    }

    private void pickPerfProfile() {
        List<Ui.Opt> opts = new ArrayList<>();
        for (PerfProfile p : PerfProfile.ALL) {
            opts.add(new Ui.Opt(p.name, p.fpsFor(maxDisplayHz(), this.fpsSteps) + " FPS · imagem " + p.res + "% · mãos " + p.handFps + " FPS — " + p.hint, true));
        }
        Ui.INSTANCE.pickCard(this, "Perfil de desempenho",
                "Ajusta de uma vez os itens abaixo. Você ainda pode mudar cada um; aí o perfil vira Personalizado. A proteção de calor não é alterada.",
                opts, perfProfile(), i -> {
                    PerfProfile.ALL[i].applyTo(this.state, maxDisplayHz(), this.fpsSteps);
                    savePrefs();
                    if (this.perfSync != null) {
                        this.perfSync.run();
                    }
                    return Unit.INSTANCE;
                });
    }

    private static final int[] HOME_AREA_CM = {50, 100, 150, 200, 300};
    private static final int[] HOME_BG_PCT = {100, 70, 40, 20};
    private Runnable safeSync;

    private void countHomeClick() {
        if (this.diag != null) {
            this.diag.homeClick();
        }
    }

    private final TvHome.Host homeHost = new TvHome.Host() {
        @Override
        public void open(int app) {
            countHomeClick();
            showTv(app);
        }

        @Override
        public int lastApp() {
            int app = getSharedPreferences("vrroom", 0).getInt("homelast", 0);
            return app >= 1 && app <= 4 ? app : 0;
        }

        @Override
        public String status() {
            Intent b = registerReceiver(null, new android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            int scale = b == null ? 0 : b.getIntExtra("scale", 0);
            String battery = scale <= 0 ? "" : "🔋 " + b.getIntExtra("level", 0) * 100 / scale + "%   🌡 " + Math.round(b.getIntExtra("temperature", 0) / 10.0f) + " °C   ";
            int rssi = DiagCenter.rssi(VrRoomActivity.this);
            return battery + (rssi == 0 ? "sem Wi-Fi" : "📶 " + (rssi >= -60 ? "bom" : rssi >= -70 ? "médio" : "fraco"));
        }

        @Override
        public String actionValue(int action) {
            switch (action) {
                case TvHome.SEE_THROUGH:
                    return state.heatPaused ? "pausada: calor" : state.getPassthrough() ? "ligada" : "desligada";
                case TvHome.PROFILE:
                    int i = perfProfile();
                    return i == PerfProfile.CUSTOM ? "Personalizado" : PerfProfile.ALL[i].name;
                case TvHome.AREA:
                    return state.safeCm > 0 && state.getArState() == 0 ? SafeArea.label(state.safeCm) + " (sem câmera)" : SafeArea.label(state.safeCm);
                case TvHome.COMFORT:
                    return state.getCbOn() ? lensTune.value(LensTune.SEPARATION, lensViewerMm()) : "visor desligado";
                case TvHome.PAD:
                    return padValue(TvHome.PAD_MODE);
                case TvHome.BACKGROUND:
                    return Math.round(state.getBgBright() * 100.0f) + "%";
                default:
                    return "";
            }
        }

        @Override
        public String lensValue(int item) {
            if (item >= EyeCare.GLARE) {
                return item == EyeCare.STEADY && !state.getSixDof() ? "sem 6DoF" : levelNames(item)[eyeLevel(item)];
            }
            return state.getCbOn() ? lensTune.value(item, lensViewerMm()) : "visor desligado";
        }

        @Override
        public void lensStep(int item, int dir) {
            countHomeClick();
            if (item >= EyeCare.GLARE) {
                setEyeLevel(item, eyeLevel(item) + dir);
                return;
            }
            if (!state.getCbOn()) {
                return;
            }
            lensTune.step(item, dir, lensViewerMm());
            lensChanged();
        }

        @Override
        public String padValue(int item) {
            GamepadMap map = GamepadMap.INSTANCE;
            switch (item) {
                case TvHome.PAD_MODE:
                    return map.getPointer() == 0 ? "Desligado" : map.getPointer() == 1 ? "Analógicos" : "Movimento";
                case TvHome.PAD_SPEED:
                    return map.getAimSpeed() + "%";
                case TvHome.PAD_REST:
                    return state.padRest ? "Ligado" : "Desligado";
                default:
                    return map.isAimFixed() ? "Fixa" : "Progressiva";
            }
        }

        @Override
        public void padStep(int item, int dir) {
            countHomeClick();
            GamepadMap map = GamepadMap.INSTANCE;
            switch (item) {
                case TvHome.PAD_MODE:
                    map.setPointer(RangesKt.coerceIn(map.getPointer() + dir, 0, 2));
                    if (map.getPointer() != 0 && padMode && !moonLive()) {
                        setPadMode(false);
                    }
                    break;
                case TvHome.PAD_SPEED:
                    map.setAimSpeed(com.stormvr.app.AimSpeed.step(map.getAimSpeed(), dir));
                    break;
                case TvHome.PAD_REST:
                    state.padRest = dir > 0;
                    if (padRestSwitch != null) {
                        padRestSwitch.setChecked(state.padRest);
                    }
                    savePrefs();
                    break;
                default:
                    map.setAimFixed(dir > 0);
                    break;
            }
        }

        @Override
        public void padReset() {
            countHomeClick();
            GamepadMap.INSTANCE.setAimSpeed(com.stormvr.app.AimSpeed.DEFAULT);
            GamepadMap.INSTANCE.setAimFixed(false);
        }

        @Override
        public void lensDone() {
            countHomeClick();
        }

        @Override
        public void lensReset() {
            countHomeClick();
            if (state.getCbOn()) {
                lensTune.reset();
                lensChanged();
            }
        }

        @Override
        public void runAction(int action) {
            countHomeClick();
            switch (action) {
                case TvHome.RECENTER:
                    state.setRecenter(true);
                    if (extras != null) {
                        extras.recenter();
                    }
                    break;
                case TvHome.SEE_THROUGH:
                    toggleSeeThrough();
                    break;
                case TvHome.COMFORT:
                case TvHome.PAD:
                    break;
                case TvHome.PROFILE:
                    nextPerfProfile();
                    break;
                case TvHome.AREA:
                    // Não passa por "Desligado": desligar a proteção só pelo painel, de propósito.
                    state.safeCm = TvHome.next(HOME_AREA_CM, state.safeCm, SafeArea.DEFAULT_CM);
                    savePrefs();
                    if (safeSync != null) {
                        safeSync.run();
                    }
                    break;
                case TvHome.BACKGROUND:
                    state.setBgBright(TvHome.next(HOME_BG_PCT, Math.round(state.getBgBright() * 100.0f), 100) / 100.0f);
                    savePrefs();
                    break;
                default:
                    break;
            }
        }
    };

    /** Troca o perfil com a sala aberta: reaplica resolução, limites e, se preciso, a câmera. */
    private void nextPerfProfile() {
        boolean light = this.state.lightTrack;
        PerfProfile.ALL[(perfProfile() + 1) % PerfProfile.ALL.length].applyTo(this.state, maxDisplayHz(), this.fpsSteps);
        boolean cameraChanged = light != this.state.lightTrack;
        savePrefs();
        if (this.perfSync != null) {
            this.perfSync.run();
        }
        applyLite();
        if (this.thermal == null) {
            // Entrou sem controle de calor e o perfil novo pode pedir um.
            startPerf();
        } else {
            applyPerf();
        }
        if (cameraChanged && !this.state.heatPaused) {
            stopAr();
            startAr();
        }
    }

    private void tickSafeArea() {
        SafeArea area = this.state.safeArea;
        area.tick(this.state.heatPaused ? 0 : this.state.safeCm, System.nanoTime());
        switch (area.takeEvent()) {
            case SafeArea.NEAR:
                vrNotice("Limite de área", "Você está perto do limite. Volte um pouco.", 2500L);
                buzz(120);
                break;
            case SafeArea.OUT:
                vrNotice("PARE", "Você saiu da área. Volte ao ponto inicial ou tire os óculos.", 6000L);
                buzz(500);
                break;
            case SafeArea.BACK:
                vrNotice("Limite de área", "Você voltou para a área.", 1800L);
                break;
            case SafeArea.LOST:
                vrNotice("Limite de área pausado", "A câmera não está medindo a sua posição. Fique no lugar.", 4000L);
                break;
            default:
                break;
        }
    }

    /** Continua contando com a câmera pausada por calor: é justamente quando a pessoa precisa saber que o aviso parou. */
    private void tickObstacle() {
        ObstacleSense o = this.state.obstacle;
        o.tick(this.state.obstCm, System.nanoTime());
        switch (o.takeEvent()) {
            case ObstacleSense.NEAR:
                vrNotice("Obstáculo à frente", "Algo a cerca de " + SafeArea.label(Math.round(o.distance() * 10.0f) * 10) + ". Pare e confira.", 3000L);
                buzz(250);
                break;
            case ObstacleSense.BLIND:
                vrNotice("Aviso de obstáculo parado", "A câmera não reconhece o que está à frente. Não ande.", 4000L);
                // Em tela cheia o texto não é desenhado: a vibração é o único sinal.
                buzz(120);
                break;
            default:
                break;
        }
    }

    private void buzz(long ms) {
        try {
            android.os.Vibrator v = (android.os.Vibrator) getSystemService(VIBRATOR_SERVICE);
            if (v != null) {
                v.vibrate(android.os.VibrationEffect.createOneShot(ms, android.os.VibrationEffect.DEFAULT_AMPLITUDE));
            }
        } catch (Throwable ignored) {
            // Sem vibração, o aviso visual continua.
        }
    }

    private DiagLog diag;
    private long diagNextMs;
    private float diagTemp;
    private int diagRssi;

    /** Uma amostra por segundo; bateria e Wi-Fi, a cada cinco. */
    private void tickDiag(long nowMs) {
        DiagLog log = this.diag;
        if (log == null || nowMs < this.diagNextMs) {
            return;
        }
        this.diagNextMs = nowMs + 1000L;
        if (log.seconds() % 5 == 0) {
            this.diagTemp = DiagCenter.batteryTemp(this);
            this.diagRssi = DiagCenter.rssi(this);
        }
        VrState st = this.state;
        DiagLog.Sample s = new DiagLog.Sample();
        if (!st.getTrackOnly()) {
            s.fps = st.getGlFps();
            int cap = st.getFpsCapEff();
            s.fpsTarget = cap > 0 ? cap : Math.round(maxDisplayHz());
        }
        s.camWanted = st.getSixDof() || st.getHandsOn() || st.getPassthrough();
        s.camTracking = st.getArState() == 2;
        s.camFail = st.getArState() == 0 ? "NONE" : st.arFail;
        s.handsWanted = st.getHandsOn();
        s.handsRest = st.handsRest;
        s.handState = st.getHandState();
        s.handLoss = st.handLoss.snapshot();
        if (st.obstCm > 0) {
            s.obstacle = st.obstacle.measuring() ? 1 : 0;
            s.obstDepth = st.obstDepth;
            s.obstM = st.obstacle.distance();
            s.obstWarnings = st.obstacle.warnings();
        }
        HandTracker t = this.tracker;
        s.handFps = t != null ? t.getProcFps() : 0;
        s.handsPartial = t != null && (st.getHandValid()[0] && t.isPartial(0) || st.getHandValid()[1] && t.isPartial(1));
        if (st.getSixDof()) {
            s.shakeMm = st.steady.shakeMm();
            s.shakeCut = st.steady.cutPct();
        }
        s.handsStill = t != null && t.isStill() && st.stillSaver && !st.handsNeeded;
        int camera = st.lightTrack ? ThermalGovernor.LIGHT_HAND_FPS : 30;
        s.handTarget = ThermalGovernor.handFps(Math.min(st.getHandMaxFps(), camera), st.handHeatCap);
        if (t != null && t.getTargetFps() > 0) {
            s.handTarget = Math.min(s.handTarget, t.getTargetFps());
        }
        s.tempC = this.diagTemp;
        s.rssi = this.diagRssi;
        s.heatPaused = st.heatPaused;
        s.heatLimited = ThermalGovernor.limits(this.thermalLevel, st.getSustain(), st.heatGuard);
        ThermalGovernor heat = this.thermal;
        s.heatCause = heat != null ? heat.getCause() : 0;
        PcLink pc = this.pcLink;
        if (pc != null) {
            s.pcRate = pc.headRate();
            s.pcTarget = st.getHeadHz();
        }
        log.add(s);
    }

    private void addDiagSection(LinearLayout parent) {
        LinearLayout box = Ui.INSTANCE.section(this, "🩺", "Diagnóstico", "Mostra o que atrapalhou a última sessão e como resolver.");
        box.addView(Ui.INSTANCE.button(this, "Abrir a central de diagnóstico", true, () -> {
            DiagCenter.show(this);
            return Unit.INSTANCE;
        }));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(14);
        parent.addView(box, lp);
    }

    private String safeWarnText() {
        return SafeArea.WARN_NAMES[SafeArea.warnIndex(this.state.safeWarn)] + " · " + SafeArea.warnHint(this.state.safeCm, this.state.safeWarn);
    }

    private final Ui.ChoiceBox[] eyeChoice = new Ui.ChoiceBox[3];

    private static String[] levelNames(int item) {
        return item == EyeCare.STEADY ? HeadSteady.LEVELS : EyeCare.LEVELS;
    }

    private int eyeLevel(int item) {
        if (item == EyeCare.STEADY) {
            return this.state.headSteady;
        }
        return item == EyeCare.GLARE ? this.state.eyeGlare : this.state.eyeBlue;
    }

    private void setEyeLevel(int item, int level) {
        if (item == EyeCare.GLARE) {
            this.state.eyeGlare = EyeCare.level(level);
        } else if (item == EyeCare.STEADY) {
            this.state.headSteady = HeadSteady.level(level);
        } else {
            this.state.eyeBlue = EyeCare.level(level);
        }
        savePrefs();
        Ui.ChoiceBox box = this.eyeChoice[item - EyeCare.GLARE];
        if (box != null) {
            box.setValue(levelNames(item)[eyeLevel(item)]);
        }
    }

    private void addEyeCareSection(LinearLayout parent) {
        addLevels(parent, Ui.INSTANCE.section(this, "👓", "Proteção dos olhos", "Deixa a imagem do VR mais suave. Se os olhos doerem, pare e descanse."), 0, 2);
        addLevels(parent, Ui.INSTANCE.section(this, "⚓", "Conforto de movimento", "Precisa do 6DoF. Se ficar enjoado, pare e descanse."), 2, 3);
    }

    private void addLevels(LinearLayout parent, LinearLayout box, int from, int to) {
        for (int k = from; k < to; k++) {
            final int item = EyeCare.GLARE + k;
            final String[] names = levelNames(item);
            final String[] hints = k == 0 ? EyeCare.GLARE_HINTS : k == 1 ? EyeCare.BLUE_HINTS : HeadSteady.HINTS;
            final String title = EyeCare.TITLES[k];
            final String about = k == 0 ? "Enfraquece o branco e as luzes fortes; as partes escuras quase não mudam."
                    : k == 2 ? "Tira o tremor da sala com a cabeça parada. Ao andar, a posição atrasa só os milímetros do nível; virar a cabeça continua imediato."
                    : "Deixa a tela mais quente, com menos azul. Alivia para algumas pessoas, principalmente à noite.";
            this.eyeChoice[k] = new Ui.ChoiceBox(this, title, names[eyeLevel(item)], () -> {
                List<Ui.Opt> opts = new ArrayList<>();
                for (int i = 0; i < names.length; i++) {
                    opts.add(new Ui.Opt(names[i], hints[i], true));
                }
                Ui.INSTANCE.pickCard(this, title, about, opts, eyeLevel(item), i -> {
                    setEyeLevel(item, i);
                    return Unit.INSTANCE;
                });
                return Unit.INSTANCE;
            });
            box.addView(this.eyeChoice[k]);
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(14);
        parent.addView(box, lp);
    }

    private void addSafeAreaSection(LinearLayout parent) {
        LinearLayout box = Ui.INSTANCE.section(this, "🛡", "Segurança", "Avisa quando você se afasta do ponto em que entrou na sala ou quando há algo perto, à sua frente.");
        final Ui.ChoiceBox[] choice = new Ui.ChoiceBox[3];
        choice[0] = new Ui.ChoiceBox(this, "Limite de área", SafeArea.label(this.state.safeCm), () -> {
            List<Ui.Opt> opts = new ArrayList<>();
            int now = 0;
            for (int i = 0; i < SafeArea.CHOICES_CM.length; i++) {
                int cm = SafeArea.CHOICES_CM[i];
                opts.add(new Ui.Opt(SafeArea.label(cm), cm == 0 ? "nenhum aviso" : cm == SafeArea.DEFAULT_CM ? "padrão" : "distância do ponto inicial", true));
                if (cm == this.state.safeCm) {
                    now = i;
                }
            }
            Ui.INSTANCE.pickCard(this, "Limite de área", "Escolha menos que a distância até a parede ou o móvel mais próximo.", opts, now, i -> {
                this.state.safeCm = SafeArea.CHOICES_CM[i];
                savePrefs();
                choice[0].setValue(SafeArea.label(this.state.safeCm));
                choice[1].setValue(safeWarnText());
                return Unit.INSTANCE;
            });
            return Unit.INSTANCE;
        });
        box.addView(choice[0]);
        choice[1] = new Ui.ChoiceBox(this, "Sensibilidade do aviso", safeWarnText(), () -> {
            List<Ui.Opt> opts = new ArrayList<>();
            for (int i = 0; i < SafeArea.WARN_PCT.length; i++) {
                opts.add(new Ui.Opt(SafeArea.WARN_NAMES[i], SafeArea.warnHint(this.state.safeCm, SafeArea.WARN_PCT[i]), true));
            }
            Ui.INSTANCE.pickCard(this, "Sensibilidade do aviso", "Mais sensível avisa mais cedo, longe do limite. Menos sensível avisa só bem perto dele.", opts, SafeArea.warnIndex(this.state.safeWarn), i -> {
                this.state.safeWarn = SafeArea.WARN_PCT[i];
                savePrefs();
                choice[1].setValue(safeWarnText());
                return Unit.INSTANCE;
            });
            return Unit.INSTANCE;
        });
        box.addView(choice[1]);
        this.safeSync = () -> {
            choice[0].setValue(SafeArea.label(this.state.safeCm));
            choice[1].setValue(safeWarnText());
        };
        choice[2] = new Ui.ChoiceBox(this, "Aviso de obstáculo (experimental)", SafeArea.label(this.state.obstCm), () -> {
            List<Ui.Opt> opts = new ArrayList<>();
            int now = 0;
            for (int i = 0; i < ObstacleSense.CHOICES_CM.length; i++) {
                int cm = ObstacleSense.CHOICES_CM[i];
                opts.add(new Ui.Opt(SafeArea.label(cm), cm == 0 ? "padrão" : "avisa a cerca desta distância", true));
                if (cm == this.state.obstCm) {
                    now = i;
                }
            }
            Ui.INSTANCE.pickCard(this, "Aviso de obstáculo", "Estima pela câmera se há algo perto, só à sua frente. Pode falhar com parede lisa, vidro, pouca luz, degraus e objetos baixos.", opts, now, i -> {
                this.state.obstCm = ObstacleSense.CHOICES_CM[i];
                savePrefs();
                choice[2].setValue(SafeArea.label(this.state.obstCm));
                return Unit.INSTANCE;
            });
            return Unit.INSTANCE;
        });
        box.addView(choice[2]);
        TextView t = new TextView(this);
        t.setText("O Limite de área mede só o quanto você se moveu: ele NÃO enxerga paredes, móveis, pessoas ou escadas. "
                + "O Aviso de obstáculo é uma estimativa e não substitui um espaço livre em volta de você. "
                + "Os dois funcionam com a câmera em uso (6DoF, mãos ou visão real). O centro é onde você entra na sala; recentrar a tela não muda o centro.");
        t.setTextSize(12.0f);
        t.setTextColor(Ui.INSTANCE.getMUTED());
        t.setLineSpacing(0.0f, 1.1f);
        box.addView(t);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(14);
        parent.addView(box, lp);
    }

    private Switch addSwitch(LinearLayout box, String title, String text, boolean on, CompoundButton.OnCheckedChangeListener change) {
        Switch s = new Switch(this);
        s.setText(title);
        s.setTextColor(-1);
        s.setTextSize(15.0f);
        s.setChecked(on);
        s.setPadding(0, dp(10), 0, dp(2));
        s.setOnCheckedChangeListener(change);
        box.addView(s);
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextSize(12.0f);
        t.setTextColor(Ui.INSTANCE.getMUTED());
        t.setLineSpacing(0.0f, 1.1f);
        box.addView(t);
        return s;
    }

    private final void stopPerf() {
        ThermalGovernor thermalGovernor = this.thermal;
        if (thermalGovernor != null) {
            thermalGovernor.stop();
        }
        this.thermal = null;
        this.thermalLevel = 0;
        this.state.handHeatCap = 0;
        this.state.heatPaused = false;
        this.state.setFpsCapEff(0);
        try {
            WindowManager.LayoutParams lp = getWindow().getAttributes();
            lp.preferredDisplayModeId = 0;
            getWindow().setAttributes(lp);
        } catch (Throwable th) {
        }
    }

    private final int landscapeOri() {
        return new Prefs(this).getOrientation() == 1 ? 0 : 8;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (this.vrMode) {
            GLSurfaceView gLSurfaceView = this.glView;
            if (gLSurfaceView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("glView");
                gLSurfaceView = null;
            }
            gLSurfaceView.post(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda56
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.onConfigurationChanged$lambda$185(VrRoomActivity.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigurationChanged$lambda$185(VrRoomActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.applyLite();
        this$0.updateSepFrac();
    }

    static /* synthetic */ void enterVr$default(VrRoomActivity vrRoomActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        vrRoomActivity.enterVr(z);
    }

    private final void enterVr(boolean fullscreen) {
        setRequestedOrientation(landscapeOri());
        this.state.setFullscreen(fullscreen);
        VrRenderer vrRenderer = this.renderer;
        VrRenderer vrRenderer2 = null;
        if (vrRenderer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer = null;
        }
        if (!vrRenderer.getHasSensor() && !fullscreen) {
            toast("Este aparelho não tem sensor de rotação (giroscópio).");
        }
        EditText editText = this.urlField;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlField");
            editText = null;
        }
        this.homeUrl = normalizeUrl(editText.getText().toString());
        if (this.currentUrl.length() == 0) {
            this.currentUrl = this.homeUrl;
        }
        savePrefs();
        this.vrMode = true;
        cardboardLoad();
        this.state.setDevMenu(new Prefs(this).getDevRadial());
        getRadial().reset();
        applyExtras();
        HeadExtras headExtras = this.extras;
        if (headExtras != null) {
            headExtras.recenter();
        }
        View view = this.startWrap;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startWrap");
            view = null;
        }
        view.setVisibility(8);
        GLSurfaceView gLSurfaceView = this.glView;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView = null;
        }
        gLSurfaceView.setVisibility(0);
        GLSurfaceView gLSurfaceView2 = this.glView;
        if (gLSurfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView2 = null;
        }
        gLSurfaceView2.post(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                VrRoomActivity.enterVr$lambda$186(VrRoomActivity.this);
            }
        });
        applyImmersive(true);
        this.state.enterFront();
        this.state.safeArea.reset();
        this.state.obstacle.reset();
        this.diag = new DiagLog();
        this.diagNextMs = 0L;
        if (!fullscreen) {
            startHub();
            VrRenderer vrRenderer3 = this.renderer;
            if (vrRenderer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderer");
            } else {
                vrRenderer2 = vrRenderer3;
            }
            vrRenderer2.startSensors();
            startAr();
        } else if (this.state.getPcMode() || this.state.getTrackInFs()) {
            VrRenderer vrRenderer4 = this.renderer;
            if (vrRenderer4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderer");
            } else {
                vrRenderer2 = vrRenderer4;
            }
            vrRenderer2.startSensors();
            startAr();
            if (new Prefs(this).getBtForward()) {
                startHub();
            }
        }
        startPcLink();
        this.lastFrameNs = 0L;
        Choreographer.getInstance().postFrameCallback(this.frameCb);
        startPerf();
        startImeWatch();
        startNotices();
        applyDefaultPadMode(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enterVr$lambda$186(VrRoomActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.applyLite();
        this$0.updateSepFrac();
    }

    private final boolean gamepadConnected() {
        int id;
        try {
            int[] $this$any$iv = InputDevice.getDeviceIds();
            Intrinsics.checkNotNullExpressionValue($this$any$iv, "getDeviceIds(...)");
            for (int element$iv : $this$any$iv) {
                InputDevice d = InputDevice.getDevice(element$iv);
                if (d == null) {
                    id = 0;
                } else {
                    Intrinsics.checkNotNull(d);
                    id = (d.isVirtual() || (d.getSources() & 1025) != 1025) ? 0 : 1;
                }
                if (id != 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyDefaultPadMode(boolean onEnter) {
        if (this.vrMode) {
            // Com "Apontar com o controle" ligado, ele começa apontando; na transmissão do PC, começa como gamepad.
            if (new Prefs(this).getPadDefault() == 0 && (GamepadMap.INSTANCE.getPointer() == 0 || moonLive())) {
                if (this.padMode || !gamepadConnected()) {
                    return;
                }
                setPadMode(true);
                return;
            }
            if (!onEnter || !this.padMode) {
                return;
            }
            setPadMode(false);
        }
    }

    private final void exitVr() {
        String it;
        closeScreen2();
        savePrefs();
        DiagCenter.save(this, this.diag);
        this.diag = null;
        this.vrMode = false;
        this.gestures[0].reset();
        this.gestures[1].reset();
        this.padRest.reset();
        this.state.handsRest = false;
        stopPadMotion();
        HeadExtras headExtras = this.extras;
        if (headExtras != null) {
            headExtras.stop();
        }
        stopHub();
        stopPcLink();
        this.state.setFullscreen(false);
        HandTracker handTracker = this.tracker;
        View view = null;
        if (handTracker == null || (it = handTracker.info()) == null) {
            it = null;
        } else if (this.handCamUsed.length() > 0) {
            it = it + " | " + this.handCamUsed;
        }
        stopAr();
        TextView textView = this.diagLabel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diagLabel");
            textView = null;
        }
        textView.setText(it != null ? "Último diagnóstico das mãos: " + it : "");
        Log.i("VRRoom", "diag mãos: " + it);
        Choreographer.getInstance().removeFrameCallback(this.frameCb);
        stopPerf();
        stopImeWatch();
        stopNotices();
        VrRenderer vrRenderer = this.renderer;
        if (vrRenderer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer = null;
        }
        vrRenderer.stopSensors();
        releaseTouches();
        for (int i = 0; i < 2; i++) {
            this.drag[i] = 0;
            this.prevPressed[i] = false;
        }
        this.fAim.reset();
        getRadial().reset();
        this.hubPad = false;
        this.voice.cancel();
        this.state.setKbVisible(false);
        this.ui.setKbOn(false);
        try {
            VirtualDisplay virtualDisplay = this.vd;
            if (virtualDisplay != null) {
                virtualDisplay.setSurface(null);
            }
        } catch (Exception e) {
        }
        GLSurfaceView gLSurfaceView = this.glView;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView = null;
        }
        gLSurfaceView.setVisibility(8);
        View view2 = this.startWrap;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startWrap");
        } else {
            view = view2;
        }
        view.setVisibility(0);
        applyImmersive(false);
        if (!this.trackSession && !this.autoSession) {
            setRequestedOrientation(1);
        }
        if (this.autoSession) {
            finish();
        }
    }

    private final void startAr() {
        if (this.state.heatPaused) {
            return;
        }
        if (!this.state.getSixDof() && !this.state.getHandsOn() && !this.state.getPassthrough()) {
            this.state.setArState(0);
            return;
        }
        if (checkSelfPermission("android.permission.CAMERA") != 0) {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 77);
            return;
        }
        try {
            ArCoreApk.InstallStatus status = ArCoreApk.getInstance().requestInstall(this, !this.installRequested);
            Intrinsics.checkNotNullExpressionValue(status, "requestInstall(...)");
            if (status == ArCoreApk.InstallStatus.INSTALL_REQUESTED) {
                this.installRequested = true;
                return;
            }
            Session sess = this.arSession;
            VrRenderer vrRenderer = null;
            if (sess == null) {
                sess = new Session(this);
                Config cfg = new Config(sess);
                cfg.setUpdateMode(Config.UpdateMode.LATEST_CAMERA_IMAGE);
                cfg.setPlaneFindingMode(Config.PlaneFindingMode.DISABLED);
                cfg.setLightEstimationMode(Config.LightEstimationMode.DISABLED);
                cfg.setDepthMode(Config.DepthMode.DISABLED);
                cfg.setInstantPlacementMode(Config.InstantPlacementMode.DISABLED);
                cfg.setCloudAnchorMode(Config.CloudAnchorMode.DISABLED);
                sess.configure(cfg);
                pickCameraConfig(sess);
                try {
                    String camId = sess.getCameraConfig().getCameraId();
                    Object systemService = getSystemService("camera");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
                    CameraManager cm = (CameraManager) systemService;
                    VrRenderer vrRenderer2 = this.renderer;
                    if (vrRenderer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("renderer");
                        vrRenderer2 = null;
                    }
                    Integer num = (Integer) cm.getCameraCharacteristics(camId).get(CameraCharacteristics.SENSOR_ORIENTATION);
                    vrRenderer2.setSensorOrientation(num == null ? 90 : num.intValue());
                } catch (Exception e) {
                    VrRenderer vrRenderer3 = this.renderer;
                    if (vrRenderer3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("renderer");
                        vrRenderer3 = null;
                    }
                    vrRenderer3.setSensorOrientation(90);
                }
                this.arSession = sess;
                VrRenderer vrRenderer4 = this.renderer;
                if (vrRenderer4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("renderer");
                    vrRenderer4 = null;
                }
                vrRenderer4.setArSession(sess);
            }
            if (this.camLight != this.state.lightTrack) {
                pickCameraConfig(sess);
            }
            applyFocus(sess);
            sess.resume();
            VrRenderer vrRenderer5 = this.renderer;
            if (vrRenderer5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderer");
            } else {
                vrRenderer = vrRenderer5;
            }
            vrRenderer.setArRunning(true);
            this.state.setArState(1);
            startHands();
        } catch (Exception e2) {
            this.state.setSixDof(false);
            this.state.setPassthrough(false);
            this.state.setArState(0);
            if (this.state.getHandsOn()) {
                startCam2Hands(e2);
            } else {
                toast("6DoF/câmera indisponíveis (" + e2.getClass().getSimpleName() + "). Usando só rotação.");
            }
        }
    }

    private final void startCam2Hands(Exception cause) {
        if (this.cam2 != null) {
            return;
        }
        startHands();
        StormSaberCamera c = new StormSaberCamera(this, new Function0<HandTracker>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$startCam2Hands$c$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final HandTracker invoke() {
                return VrRoomActivity.this.tracker;
            }
        }, new Function0<float[]>() { // from class: com.stormvr.app.vrroom.VrRoomActivity$startCam2Hands$c$2
            @Override // kotlin.jvm.functions.Function0
            public final float[] invoke() {
                VrRenderer vrRenderer = VrRoomActivity.this.renderer;
                if (vrRenderer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("renderer");
                    vrRenderer = null;
                }
                return vrRenderer.getCamPose();
            }
        });
        this.cam2 = c;
        this.handCamUsed = "Camera2: " + HandCameras.INSTANCE.describe(this);
        c.start(CollectionsKt.emptyList(), true);
        toast("ARCore indisponível (" + cause.getClass().getSimpleName() + "): mãos pela câmera comum, só 3DoF.");
    }

    private final void applyFocus(Session sess) {
        try {
            Config cfg = new Config(sess);
            cfg.setUpdateMode(Config.UpdateMode.LATEST_CAMERA_IMAGE);
            cfg.setPlaneFindingMode(Config.PlaneFindingMode.DISABLED);
            cfg.setLightEstimationMode(Config.LightEstimationMode.DISABLED);
            this.state.obstDepth = this.state.obstCm > 0 && sess.isDepthModeSupported(Config.DepthMode.RAW_DEPTH_ONLY);
            cfg.setDepthMode(this.state.obstDepth ? Config.DepthMode.RAW_DEPTH_ONLY : Config.DepthMode.DISABLED);
            if (this.state.obstCm > 0) {
                Log.i("VRRoom", "aviso de obstáculo: " + (this.state.obstDepth ? "profundidade do ARCore" : "pontos da câmera"));
            }
            cfg.setInstantPlacementMode(Config.InstantPlacementMode.DISABLED);
            cfg.setCloudAnchorMode(Config.CloudAnchorMode.DISABLED);
            cfg.setFocusMode((this.state.getHandsOn() || this.state.getPassthrough()) ? Config.FocusMode.AUTO : Config.FocusMode.FIXED);
            sess.configure(cfg);
        } catch (Exception e) {
        }
    }

    private final void pickCameraConfig(Session sess) {
        String wantId = HandCameras.INSTANCE.chosenId(this);
        CameraConfig.TargetFps[] order = {CameraConfig.TargetFps.TARGET_FPS_60, CameraConfig.TargetFps.TARGET_FPS_30};
        // Primeiro só a câmera escolhida; se o ARCore não a oferecer, qualquer uma.
        for (boolean onlyWanted : new boolean[]{true, false}) {
            if (onlyWanted && wantId == null) {
                continue;
            }
            for (CameraConfig.TargetFps fps : order) {
                try {
                    CameraConfigFilter filter = new CameraConfigFilter(sess).setTargetFps(EnumSet.of(fps))
                            .setDepthSensorUsage(EnumSet.of(CameraConfig.DepthSensorUsage.DO_NOT_USE));
                    List<CameraConfig> list = sess.getSupportedCameraConfigs(filter);
                    if (onlyWanted) {
                        ArrayList<CameraConfig> filtradas = new ArrayList<>();
                        for (CameraConfig c : list) {
                            if (Intrinsics.areEqual(c.getCameraId(), wantId)) {
                                filtradas.add(c);
                            }
                        }
                        list = filtradas;
                    }
                    if (list.isEmpty()) {
                        continue;
                    }
                    CameraConfig best = list.get(0);
                    long bestScore = Long.MAX_VALUE;
                    for (CameraConfig c : list) {
                        long area = ((long) c.getImageSize().getWidth()) * ((long) c.getImageSize().getHeight());
                        long score = Math.abs(area - 307200);
                        if (this.state.lightTrack) {
                            // A imagem mostrada pesa mais que a das mãos: decide por ela primeiro.
                            score += ((long) c.getTextureSize().getWidth()) * c.getTextureSize().getHeight() * 10000L;
                        }
                        if (score < bestScore) {
                            bestScore = score;
                            best = c;
                        }
                    }
                    sess.setCameraConfig(best);
                    this.camLight = this.state.lightTrack;
                    Log.i("VRRoom", "câmera ARCore " + best.getCameraId() + ": mãos " + best.getImageSize() + ", imagem " + best.getTextureSize()
                            + ", fps " + best.getFpsRange() + ", opções " + list.size());
                    String camId = best.getCameraId();
                    String other = wantId == null || Intrinsics.areEqual(best.getCameraId(), wantId) ? ""
                            : " (a escolhida, " + wantId + ", não é oferecida pelo ARCore)";
                    this.handCamUsed = "ARCore: câmera " + camId + other;
                    return;
                } catch (Exception ignored) {
                }
            }
        }
    }

    private final void startHands() {
        if (this.state.getHandsOn()) {
            HandTracker t = this.tracker;
            if (t == null) {
                t = new HandTracker(this, this.state, new C01671());
                this.tracker = t;
                VrRenderer vrRenderer = this.renderer;
                if (vrRenderer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("renderer");
                    vrRenderer = null;
                }
                vrRenderer.setTracker(t);
            }
            t.setWantHands(this.state.getTwoHands() ? 2 : 1);
            t.start();
        }
    }

    /* JADX INFO: renamed from: com.stormvr.app.vrroom.VrRoomActivity$startHands$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VrRoomActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "msg", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    final class C01671 implements Function1<String, Unit> {
        C01671() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(VrRoomActivity this$0, String msg) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(msg, "$msg");
            this$0.toast(msg);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            VrRoomActivity vrRoomActivity = VrRoomActivity.this;
            final VrRoomActivity vrRoomActivity2 = VrRoomActivity.this;
            vrRoomActivity.runOnUiThread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$startHands$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VrRoomActivity.C01671.invoke$lambda$0(vrRoomActivity2, msg);
                }
            });
        }
    }

    private final void stopHands() {
        HandTracker handTracker = this.tracker;
        if (handTracker != null) {
            handTracker.stop();
        }
        this.state.setHandState(0);
    }

    private final void stopAr() {
        try {
            StormSaberCamera stormSaberCamera = this.cam2;
            if (stormSaberCamera != null) {
                stormSaberCamera.stop();
            }
        } catch (Exception e) {
        }
        VrRenderer vrRenderer = null;
        this.cam2 = null;
        stopHands();
        VrRenderer vrRenderer2 = this.renderer;
        if (vrRenderer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
        } else {
            vrRenderer = vrRenderer2;
        }
        vrRenderer.setArRunning(false);
        this.state.setArState(0);
        try {
            Session session = this.arSession;
            if (session != null) {
                session.pause();
            }
        } catch (Exception e2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int fixedRotation() {
        int r = getWindowManager().getDefaultDisplay().getRotation();
        switch (r) {
            case 1:
            case 3:
                return r;
            case 2:
            default:
                return new Prefs(this).getOrientation() == 1 ? 1 : 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exitWebFullscreen() {
        View v = this.customView;
        if (v == null) {
            return;
        }
        try {
            FrameLayout frameLayout = this.tvBox;
            if (frameLayout != null) {
                frameLayout.removeView(v);
            }
        } catch (Exception e) {
        }
        this.customView = null;
        try {
            WebChromeClient.CustomViewCallback customViewCallback = this.customCb;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
        } catch (Exception e2) {
        }
        this.customCb = null;
        applyTvVisibility();
    }

    private final boolean steamBlocking() {
        if (!this.steamVrSession) {
            return false;
        }
        MoonlightPane moonlightPane = this.tvMoon;
        return moonlightPane != null && moonlightPane.getStreaming();
    }

    private final void steamVrMode() {
        try {
            WebView webView = this.web;
            if (webView != null) {
                webView.loadUrl("about:blank");
            }
        } catch (Exception e) {
        }
        try {
            AppLauncherPane appLauncherPane = this.tvApps;
            if (appLauncherPane != null) {
                appLauncherPane.closeAll();
            }
        } catch (Exception e2) {
        }
        try {
            StormSaberPane stormSaberPane = this.tvSaber;
            if (stormSaberPane != null) {
                stormSaberPane.stopEverything();
            }
        } catch (Exception e3) {
        }
        if (this.webPadConnected) {
            webPadOff();
        }
        toast("Modo SteamVR: escolha o monitor na telona. A tela cheia entra quando a transmissão começar.");
        MoonlightPane moonlightPane = this.tvMoon;
        if (moonlightPane != null) {
            moonlightPane.setForceAskApp(true);
        }
        this.steamVrPendingFs = true;
        this.steamVrSession = true;
        showTv(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTv(int app) {
        MoonlightPane moonlightPane;
        if (app == 5) {
            steamVrMode();
            return;
        }
        if (this.customView != null) {
            exitWebFullscreen();
        }
        int leaving = this.tvApp;
        this.tvApp = app;
        if (app >= 1 && app <= 4) {
            getSharedPreferences("vrroom", 0).edit().putInt("homelast", app).apply();
        }
        if (app != 2) {
            this.steamVrPendingFs = false;
            this.steamVrSession = false;
            MoonlightPane moonlightPane2 = this.tvMoon;
            if (moonlightPane2 != null) {
                moonlightPane2.setForceAskApp(false);
            }
        }
        if (leaving == 2 && app != 2 && (moonlightPane = this.tvMoon) != null) {
            moonlightPane.close();
        }
        if (leaving == 1 && app != 1 && this.webPadConnected) {
            webPadOff();
        }
        applyTvVisibility();
    }

    private final void applyTvVisibility() {
        WebView webView;
        MoonlightPane moonlightPane;
        WebView webView2 = this.web;
        boolean z = false;
        if (webView2 != null) {
            webView2.setVisibility(this.tvApp == 1 ? 0 : 8);
        }
        View view = this.tvHome;
        if (view != null) {
            view.setVisibility(this.tvApp == 0 ? 0 : 8);
        }
        MoonlightPane moonlightPane2 = this.tvMoon;
        if (moonlightPane2 != null) {
            moonlightPane2.setVisibility(this.tvApp == 2 ? 0 : 8);
        }
        StormSaberPane stormSaberPane = this.tvSaber;
        if (stormSaberPane != null) {
            stormSaberPane.setVisibility(this.tvApp == 3 ? 0 : 8);
        }
        AppLauncherPane appLauncherPane = this.tvApps;
        if (appLauncherPane != null) {
            appLauncherPane.setVisibility(this.tvApp == 4 ? 0 : 8);
        }
        ScrollView sv = this.tvCtl;
        if (sv != null) {
            sv.setVisibility(this.tvApp == 6 ? 0 : 8);
            if (this.tvApp == 6) {
                sv.removeAllViews();
                ControllerPicker controllerPicker = ControllerPicker.INSTANCE;
                Context context = sv.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                sv.addView(controllerPicker.build(context, true));
            }
        }
        View view2 = this.tvHomeBtn;
        if (view2 != null) {
            view2.setVisibility(this.tvApp != 0 ? 0 : 8);
        }
        if (this.tvApp == 2 && (moonlightPane = this.tvMoon) != null) {
            moonlightPane.open();
        }
        if (this.tvApp == 1 && (webView = this.web) != null) {
            webView.requestFocus();
        }
        if (this.tvApp == 3 && (this.saberHandsSession || new Prefs(this).getSaberHands())) {
            z = true;
        }
        this.saberHandsOn = z;
        if (this.tvApp == 3) {
            HandTracker handTracker = this.tracker;
            if (handTracker == null) {
                return;
            }
            handTracker.setWantHands((this.saberHandsOn || this.state.getTwoHands()) ? 2 : 1);
            return;
        }
        HandTracker handTracker2 = this.tracker;
        if (handTracker2 == null) {
            return;
        }
        handTracker2.setWantHands(this.state.getTwoHands() ? 2 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateHandSabers() throws Throwable {
        boolean ok;
        float dz;
        float dy;
        float dz2;
        StormSaberPane pane = this.tvSaber;
        if (pane == null || !this.saberHandsOn || !this.state.getHandsOn() || this.tvApp != 3) {
            for (int i = 0; i < 2; i++) {
                if (this.hsOn[i]) {
                    this.hsOn[i] = false;
                    this.hsHave[i] = false;
                    if (pane != null) {
                        pane.setSaber(i, 0.0f, 1.0f, 0.0f, false);
                    }
                }
            }
            return;
        }
        VrState s = this.state;
        for (int i2 = 0; i2 < 2; i2++) {
            synchronized (s.getHandLock()) {
                if (!s.getHandValid()[i2]) {
                    ok = false;
                    dz = 0.0f;
                    dy = 0.0f;
                    dz2 = 0.0f;
                } else {
                    float[] p = s.getHandPts()[i2];
                    float dx = p[27] - p[0];
                    float dy2 = p[28] - p[1];
                    float dz3 = p[29] - p[2];
                    ok = true;
                    dy = dy2;
                    dz2 = dz3;
                    dz = dx;
                }
            }
            if (!ok) {
                if (this.hsOn[i2]) {
                    this.hsOn[i2] = false;
                    this.hsHave[i2] = false;
                    pane.setSaber(i2, 0.0f, 1.0f, 0.0f, false);
                }
            } else {
                float n = RangesKt.coerceAtLeast((float) Math.sqrt((dz * dz) + (dy * dy) + (dz2 * dz2)), 1.0E-4f);
                float dx2 = dz / n;
                float dy3 = dy / n;
                float dz4 = dz2 / n;
                float[] d = this.hsDir[i2];
                if (!this.hsHave[i2]) {
                    d[0] = dx2;
                    d[1] = dy3;
                    d[2] = dz4;
                    this.hsHave[i2] = true;
                } else {
                    d[0] = d[0] + ((dx2 - d[0]) * 0.35f);
                    d[1] = d[1] + ((dy3 - d[1]) * 0.35f);
                    d[2] = d[2] + ((dz4 - d[2]) * 0.35f);
                }
                float m = RangesKt.coerceAtLeast((float) Math.sqrt((d[0] * d[0]) + (d[1] * d[1]) + (d[2] * d[2])), 1.0E-4f);
                aimSaber(pane, i2, d[0] / m, d[1] / m, d[2] / m);
                this.hsOn[i2] = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickSongs(boolean folder) {
        try {
            if (folder) {
                startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), this.REQ_SONG_DIR);
            } else {
                Intent $this$pickSongs_u24lambda_u24192 = new Intent("android.intent.action.OPEN_DOCUMENT");
                $this$pickSongs_u24lambda_u24192.addCategory("android.intent.category.OPENABLE");
                $this$pickSongs_u24lambda_u24192.setType("*/*");
                $this$pickSongs_u24lambda_u24192.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                $this$pickSongs_u24lambda_u24192.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/zip", "application/x-zip-compressed", "application/octet-stream"});
                startActivityForResult($this$pickSongs_u24lambda_u24192, this.REQ_SONG_ZIP);
            }
        } catch (Exception e) {
            toast("Não consegui abrir o seletor de arquivos.");
        }
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri it;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1 || data == null) {
            return;
        }
        if (requestCode != this.REQ_SONG_ZIP && requestCode != this.REQ_SONG_DIR) {
            return;
        }
        ArrayList uris = new ArrayList();
        ClipData it2 = data.getClipData();
        if (it2 != null) {
            int itemCount = it2.getItemCount();
            for (int k = 0; k < itemCount; k++) {
                uris.add(it2.getItemAt(k).getUri());
            }
        }
        if (uris.isEmpty() && (it = data.getData()) != null) {
            uris.add(it);
        }
        StormSaberPane stormSaberPane = this.tvSaber;
        if (stormSaberPane != null) {
            stormSaberPane.importUris(uris, requestCode == this.REQ_SONG_DIR);
        }
    }

    private final void trackUiTick() {
        String str;
        TextView l = this.trackLabel;
        if (l == null || isFinishing() || isDestroyed()) {
            return;
        }
        PcLink pl = this.pcLink;
        String str2 = String.format("Cabeça → SteamVR: %.0f pacotes/s\n", Arrays.copyOf(new Object[]{Float.valueOf(pl != null ? pl.headRate() : 0.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        if (this.state.getSixDof()) {
            str = this.state.getArState() == 2 ? "rastreando" : "procurando/perdido";
        } else {
            str = "desligado";
        }
        l.setText("WaterVR — rastreamento ativo (sem Sala 3D)\n" + str2 + "6DoF (ARCore): " + str + "\nMãos: " + (this.state.getHandsOn() ? "ligadas" : "desligadas") + "\n\nVoltar = parar");
        l.postDelayed(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda49
            @Override // java.lang.Runnable
            public final void run() {
                VrRoomActivity.trackUiTick$lambda$195(VrRoomActivity.this);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackUiTick$lambda$195(VrRoomActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.trackUiTick();
    }

    private final void startPcLink() {
        if (this.state.getPcMode()) {
            Prefs prefs = new Prefs(this);
            BtForward.INSTANCE.setHost(prefs.getHost());
            BtForward.INSTANCE.setEnabled(prefs.getBtForward());
            if (StringsKt.isBlank(prefs.getHost())) {
                toast("Modo PC: defina o IP do PC na tela inicial do WaterVR.");
                return;
            }
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            PcLink l = new PcLink(applicationContext, this.state, prefs.getHost(), prefs.getPort(), ControllerUdp.PORT_HAND, prefs.getDeviceId(), prefs.getRateHz(), true, prefs.getOrientation());
            l.setSendPos(this.state.getPcSendPos());
            l.setSendPinch(this.state.getPcSendPinch());
            l.setHandSwap(getSharedPreferences("vrroom", 0).getInt("handswap", 0));
            l.setHandOrient(prefs.getHandOrient());
            this.pcLink = l;
            l.start();
            toast("Modo PC: enviando cabeça e mãos para " + prefs.getHost());
        }
    }

    private final void stopPcLink() {
        PcLink pcLink = this.pcLink;
        if (pcLink != null) {
            pcLink.stop();
        }
        this.pcLink = null;
    }

    private final void startHub() {
        try {
            Object systemService = getApplicationContext().getSystemService("wifi");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            WifiManager wm = (WifiManager) systemService;
            if (this.mcastLock == null) {
                WifiManager.MulticastLock $this$startHub_u24lambda_u24196 = wm.createMulticastLock("stormvr-sala");
                $this$startHub_u24lambda_u24196.setReferenceCounted(false);
                this.mcastLock = $this$startHub_u24lambda_u24196;
            }
            WifiManager.MulticastLock multicastLock = this.mcastLock;
            if (multicastLock != null) {
                multicastLock.acquire();
            }
        } catch (Exception e) {
        }
        if (!BleController.INSTANCE.hasPermission(this)) {
            requestPermissions(BleController.INSTANCE.permissionsNeeded(), 78);
        }
        ControllerHub.INSTANCE.start(this);
        for (int i = 0; i < 2; i++) {
            this.hubHave[i] = false;
            this.hubPrevBtn[i] = 0;
        }
    }

    private final void stopHub() {
        ControllerHub.INSTANCE.stop();
        try {
            WifiManager.MulticastLock multicastLock = this.mcastLock;
            if (multicastLock != null) {
                multicastLock.release();
            }
        } catch (Exception e) {
        }
    }

    private final void applyExtras() {
        Prefs p = new Prefs(this);
        HeadExtras it = this.extras;
        if (it == null) {
            it = new HeadExtras(this);
            this.extras = it;
        }
        it.apply(p);
        this.saberFixedPref = p.getSaberLookFixed();
        this.state.setExtrasSend(p.getExtrasToSteam());
        this.state.setExtrasActive(it.getActive());
        if (!it.getActive()) {
            this.state.setExtraLean(0.0f);
            this.state.setExtraDrop(0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tickExtras() {
        this.state.setFreezeHead(this.saberFixedPref && this.tvApp == 3 && !this.state.getFullscreen());
        if (this.tvApp == 3) {
            StormSaberPane stormSaberPane = this.tvSaber;
            if (stormSaberPane != null) {
                stormSaberPane.setBody(BodyFrame.screenX(this.state.getHeadX(), this.state.getHeadY(), this.state.getScrAz()), this.state.getHeadZ());
            }
            synchronized (this.state.getPoseLock()) {
                for (int k = 0; k < 4; k++) {
                    this.saQ[k] = this.state.getHeadQ()[k];
                }
                Unit unit = Unit.INSTANCE;
            }
            StormSaberPane stormSaberPane2 = this.tvSaber;
            if (stormSaberPane2 != null) {
                stormSaberPane2.setHeadAttitude(HeadAttitude.INSTANCE.rollRightDeg(this.saQ), HeadAttitude.INSTANCE.pitchDeg(this.saQ));
            }
        }
        HeadExtras ex = this.extras;
        if (ex == null) {
            return;
        }
        if (!ex.getActive() || this.state.getSixDof()) {
            if (this.state.getExtraLean() == 0.0f) {
                if (this.state.getExtraDrop() == 0.0f) {
                    return;
                }
            }
            this.state.setExtraLean(0.0f);
            this.state.setExtraDrop(0.0f);
            return;
        }
        synchronized (this.state.getPoseLock()) {
            for (int k2 = 0; k2 < 4; k2++) {
                this.exQ[k2] = this.state.getHeadQ()[k2];
            }
            Unit unit2 = Unit.INSTANCE;
        }
        ex.updateLean(this.exQ);
        this.state.setExtraLean(ex.getLeanOn() ? ex.getLean() : 0.0f);
        this.state.setExtraDrop(ex.getBaroOn() ? ex.getDrop() : 0.0f);
    }

    private final void fingerTouch(MotionEvent ev) {
        FingerAim fingerAim = this.fAim;
        GLSurfaceView gLSurfaceView = this.glView;
        GLSurfaceView gLSurfaceView2 = null;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView = null;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(gLSurfaceView.getWidth(), 1.0f);
        GLSurfaceView gLSurfaceView3 = this.glView;
        if (gLSurfaceView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
        } else {
            gLSurfaceView2 = gLSurfaceView3;
        }
        fingerAim.onTouch(ev, fCoerceAtLeast, RangesKt.coerceAtLeast(gLSurfaceView2.getHeight(), 1.0f), SystemClock.uptimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFingerControllers() {
        StormSaberPane stormSaberPane;
        if (this.fingerCtl) {
            VrState s = this.state;
            long now = SystemClock.uptimeMillis();
            int i = 0;
            while (i < 2) {
                if (this.fAim.getUsed()[i]) {
                    if (!ControllerHub.INSTANCE.hand(i == 0).active() && (!s.getLaserHand()[i] || this.tvApp == 3)) {
                        // O dedo aponta em relação à tela, esteja ela onde estiver na sala.
                        float yr = (float) Math.toRadians(this.fAim.getYaw()[i] + fingerFrame(i));
                        float pr = (float) Math.toRadians(this.fAim.getPitch()[i]);
                        float dx = ((float) Math.sin(yr)) * ((float) Math.cos(pr));
                        float dy = ((float) Math.cos(yr)) * ((float) Math.cos(pr));
                        float dz = (float) Math.sin(pr);
                        float ox = s.getHeadX() + this.body.x(i == 0 ? -0.22f : 0.22f, 0.4f);
                        float oy = s.getHeadY() + this.body.y(i == 0 ? -0.22f : 0.22f, 0.4f);
                        float oz = s.getHeadZ() - 0.35f;
                        s.getLaserHand()[i] = false;
                        s.getLox()[i] = ox;
                        s.getLoy()[i] = oy;
                        s.getLoz()[i] = oz;
                        s.getRox()[i] = ox;
                        s.getRoy()[i] = oy;
                        s.getRoz()[i] = oz;
                        if (s.intersectSurface(ox, oy, oz, dx, dy, dz, this.hubHit)) {
                            s.getAx()[i] = RangesKt.coerceIn(this.hubHit[0], -7.0f, 7.0f);
                            s.getAz()[i] = RangesKt.coerceIn(this.hubHit[1], -3.0f, 3.6f);
                        }
                        if (this.tvApp == 3 && (stormSaberPane = this.tvSaber) != null) {
                            aimSaber(stormSaberPane, i, dx, dy, dz);
                        }
                        s.getPressed()[i] = s.getPressed()[i] || this.fAim.click(i, now) || this.fAim.held(i, now);
                    }
                }
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyCardboard(CardboardViewer.Params p) {
        CardboardViewer.Params pk;
        if (p == null) {
            this.lensViewer = null;
            this.state.setCbOn(false);
            return;
        }
        DisplayMetrics dm = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(dm);
        float wpx = Math.max(dm.widthPixels, dm.heightPixels);
        float hpx = Math.min(dm.widthPixels, dm.heightPixels);
        float xdpi = dm.xdpi > 50.0f ? dm.xdpi : dm.densityDpi;
        float ydpi = dm.ydpi > 50.0f ? dm.ydpi : dm.densityDpi;
        this.lensTune.curvePct = Math.round(RangesKt.coerceIn(getSharedPreferences("cardboard", 0).getFloat("kscale66", 0.7f), 0.0f, 1.3f) * 100.0f);
        this.lensViewer = p;
        pk = this.lensTune.apply(p, CardboardViewer.INSTANCE.yEyeOffset(p, (hpx / ydpi) * 0.0254f));
        CardboardViewer.Lens lens = CardboardViewer.INSTANCE.compute(pk, (wpx / xdpi) * 0.0254f, (hpx / ydpi) * 0.0254f);
        System.arraycopy(lens.getFovTan(), 0, this.state.getCbFovTan(), 0, 8);
        System.arraycopy(lens.getScr(), 0, this.state.getCbScr(), 0, 8);
        System.arraycopy(lens.getTex(), 0, this.state.getCbTex(), 0, 8);
        System.arraycopy(lens.getK(), 0, this.state.getCbK(), 0, 3);
        this.state.setIpdMm(p.getInterLens() * 1000.0f);
        this.state.setCbIld(p.getInterLens());
        this.state.setCbOn(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cardboardSave(CardboardViewer.Params p) {
        getSharedPreferences("cardboard", 0).edit().putString("viewer", p == null ? "" : CardboardViewer.INSTANCE.toStorage(p)).apply();
        // O ajuste fino vale para o visor em que foi feito.
        this.lensTune.reset();
        saveLensTune();
        applyCardboard(p);
        savePrefs();
        if (this.sepChoice != null) {
            this.sepChoice.setValue(buildStartPanel$sepText(this, this));
        }
    }

    private final LensTune lensTune = new LensTune();
    private CardboardViewer.Params lensViewer;
    private Ui.ChoiceBox sepChoice;

    private void loadLensTune(SharedPreferences sp) {
        this.lensTune.sepMm = sp.getInt("tunesep", 0);
        this.lensTune.sizePct = RangesKt.coerceIn(sp.getInt("tunesize", 100), 70, 130);
        this.lensTune.heightMm = RangesKt.coerceIn(sp.getInt("tuneheight", 0), -10, 10);
        this.lensTune.curvePct = Math.round(RangesKt.coerceIn(sp.getFloat("kscale66", 0.7f), 0.0f, 1.3f) * 100.0f);
    }

    /** No painel recém-aberto o visor ainda não foi aplicado: consulta o que está salvo. */
    private boolean lensViewerReady() {
        if (this.state.getCbOn()) {
            return true;
        }
        SharedPreferences sp = getSharedPreferences("cardboard", 0);
        String saved = sp.getString("viewer", null);
        this.lensViewer = saved == null ? CardboardViewer.INSTANCE.presetV2() : saved.isEmpty() ? null : CardboardViewer.INSTANCE.fromStorage(saved);
        loadLensTune(sp);
        return this.lensViewer != null;
    }

    private float lensViewerMm() {
        CardboardViewer.Params p = this.lensViewer;
        return p == null ? 64.0f : p.getInterLens() * 1000.0f;
    }

    private void saveLensTune() {
        getSharedPreferences("cardboard", 0).edit().putInt("tunesep", this.lensTune.sepMm).putInt("tunesize", this.lensTune.sizePct)
                .putInt("tuneheight", this.lensTune.heightMm).putFloat("kscale66", this.lensTune.curvePct / 100.0f).apply();
    }

    private void lensChanged() {
        saveLensTune();
        applyCardboard(this.lensViewer);
        if (this.sepChoice != null) {
            this.sepChoice.setValue(buildStartPanel$sepText(this, this));
        }
    }

    private void pickLensSeparation() {
        List<Ui.Opt> opts = new ArrayList<>();
        int viewer = Math.round(lensViewerMm());
        for (int mm = LensTune.SEP_MIN; mm <= LensTune.SEP_MAX; mm++) {
            opts.add(new Ui.Opt(mm + " mm", mm == viewer ? "padrão do visor" : mm < viewer ? "imagens mais perto uma da outra" : "imagens mais longe uma da outra", true));
        }
        Ui.INSTANCE.pickCard(this, "Distância entre as duas telas", "O centro de cada imagem deve ficar na frente da sua lente. Dentro do VR, ajuste em Conforto visual e veja na hora.",
                opts, this.lensTune.separation(lensViewerMm()) - LensTune.SEP_MIN, i -> {
                    this.lensTune.setSeparation(LensTune.SEP_MIN + i, lensViewerMm());
                    lensChanged();
                    return Unit.INSTANCE;
                });
    }

    private final void cardboardLoad() {
        SharedPreferences sp = getSharedPreferences("cardboard", 0);
        loadLensTune(sp);
        if (!sp.contains("viewer")) {
            sp.edit().putString("viewer", CardboardViewer.INSTANCE.toStorage(CardboardViewer.INSTANCE.presetV2())).apply();
        }
        String string = sp.getString("viewer", "");
        String s = string != null ? string : "";
        if ((s.length() > 0) && CardboardViewer.INSTANCE.fromStorage(s) == null) {
            s = "";
        }
        this.state.setCbHud(sp.getBoolean("hud", true));
        this.ui.getCbHud().draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.cardboardLoad.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CardboardViewer.INSTANCE.drawHud(it);
            }
        });
        this.ui.getCbSplash().draw(new Function1<Canvas, Unit>() { // from class: com.stormvr.app.vrroom.VrRoomActivity.cardboardLoad.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                invoke2(canvas);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Canvas it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CardboardViewer.INSTANCE.drawSplash(it);
            }
        });
        applyCardboard(s.length() == 0 ? null : CardboardViewer.INSTANCE.fromStorage(s));
        if (this.state.getCbOn()) {
            this.state.setCbSplashUntil(System.currentTimeMillis() + 3200);
        }
        this.hubFollowRot = getSharedPreferences("hubpad", 0).getBoolean("followrot65", false);
    }

    private final void showCardboardDialog() {
        String[] itens = {"Cardboard V2 (2015)", "Cardboard V1 (2014)", "Colar o link do QR do meu visor", "Intensidade da distorção da lente…", "Desligar o Cardboard"};
        new AlertDialog.Builder(this).setTitle("Visor Cardboard").setItems(itens, new DialogInterface.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                VrRoomActivity.showCardboardDialog$lambda$202(VrRoomActivity.this, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCardboardDialog$lambda$202(final VrRoomActivity this$0, DialogInterface dialogInterface, int w) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        switch (w) {
            case 0:
                this$0.cardboardSave(CardboardViewer.INSTANCE.presetV2());
                this$0.toast("Visor: Cardboard V2");
                break;
            case 1:
                this$0.cardboardSave(CardboardViewer.INSTANCE.presetV1());
                this$0.toast("Visor: Cardboard V1");
                break;
            case 2:
                final EditText $this$showCardboardDialog_u24lambda_u24202_u24lambda_u24200 = new EditText(this$0);
                $this$showCardboardDialog_u24lambda_u24202_u24lambda_u24200.setHint("https://google.com/cardboard/cfg?p=...");
                new AlertDialog.Builder(this$0).setTitle("Link do QR do visor").setView($this$showCardboardDialog_u24lambda_u24202_u24lambda_u24200).setPositiveButton("Usar", new DialogInterface.OnClickListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda48
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface2, int i) {
                        VrRoomActivity.showCardboardDialog$lambda$202$lambda$201($this$showCardboardDialog_u24lambda_u24202_u24lambda_u24200, this$0, dialogInterface2, i);
                    }
                }).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
                break;
            case 3:
                this$0.showDistortionDialog();
                break;
            default:
                this$0.cardboardSave(null);
                this$0.toast("Cardboard desligado");
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCardboardDialog$lambda$202$lambda$201(EditText et, VrRoomActivity this$0, DialogInterface dialogInterface, int i) {
        String str;
        Intrinsics.checkNotNullParameter(et, "$et");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CardboardViewer.Params p = CardboardViewer.INSTANCE.fromUrl(et.getText().toString());
        if (p == null) {
            str = "Link não reconhecido";
        } else {
            this$0.cardboardSave(p);
            str = "Visor: " + p.getVendor() + " " + p.getModel();
        }
        this$0.toast(str);
    }

    private final void showDistortionDialog() {
        final SharedPreferences sp = getSharedPreferences("cardboard", 0);
        int cur = RangesKt.coerceIn((int) (sp.getFloat("kscale66", 0.7f) * 100.0f), 0, 120);
        final TextView $this$showDistortionDialog_u24lambda_u24203 = new TextView(this);
        $this$showDistortionDialog_u24lambda_u24203.setTextColor(-1);
        $this$showDistortionDialog_u24lambda_u24203.setTextSize(16.0f);
        $this$showDistortionDialog_u24lambda_u24203.setText("Distorção: " + cur + " %");
        $this$showDistortionDialog_u24lambda_u24203.setPadding(40, 30, 40, 0);
        SeekBar $this$showDistortionDialog_u24lambda_u24204 = new SeekBar(this);
        $this$showDistortionDialog_u24lambda_u24204.setMax(120);
        $this$showDistortionDialog_u24lambda_u24204.setProgress(cur);
        $this$showDistortionDialog_u24lambda_u24204.setPadding(40, 20, 40, 30);
        $this$showDistortionDialog_u24lambda_u24204.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.stormvr.app.vrroom.VrRoomActivity$showDistortionDialog$sb$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar b, int v, boolean fromUser) {
                String st = "";
                $this$showDistortionDialog_u24lambda_u24203.setText("Distorção: " + v + " %");
                if (fromUser) {
                    sp.edit().putFloat("kscale66", v / 100.0f).apply();
                    try {
                        String string = sp.getString("viewer", "");
                        if (string != null) {
                            st = string;
                        }
                        if (st.length() > 0) {
                            VrRoomActivity.this.applyCardboard(CardboardViewer.INSTANCE.fromStorage(st));
                        }
                    } catch (Throwable th) {
                    }
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar b) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar b) {
            }
        });
        LinearLayout $this$showDistortionDialog_u24lambda_u24205 = new LinearLayout(this);
        $this$showDistortionDialog_u24lambda_u24205.setOrientation(1);
        $this$showDistortionDialog_u24lambda_u24205.addView($this$showDistortionDialog_u24lambda_u24203);
        $this$showDistortionDialog_u24lambda_u24205.addView($this$showDistortionDialog_u24lambda_u24204);
        new AlertDialog.Builder(this).setTitle("Intensidade da distorção").setMessage("Menos = linhas mais retas se a imagem parecer \"esticada numa bola\". 100 % = valores do Cardboard do perfil.").setView($this$showDistortionDialog_u24lambda_u24205).setPositiveButton("Pronto", (DialogInterface.OnClickListener) null).show();
    }

    private final boolean cbHudTouch(MotionEvent ev) {
        if (!this.state.getCbOn() || !this.state.getCbHud() || !this.state.getStereo()) {
            return false;
        }
        float w = getWindow().getDecorView().getWidth();
        float h = getWindow().getDecorView().getHeight();
        if (w < 10.0f || h < 10.0f) {
            return false;
        }
        float fx = ev.getX() / w;
        float fy = ev.getY() / h;
        boolean gear = ((0.44f > fx ? 1 : (0.44f == fx ? 0 : -1)) <= 0 && (fx > 0.56f ? 1 : (fx == 0.56f ? 0 : -1)) <= 0) && fy > 0.8f;
        boolean back = fx < 0.09f && fy < 0.16f;
        if (!gear && !back) {
            return false;
        }
        if (ev.getAction() == 1) {
            if (gear) {
                showCardboardDialog();
            } else {
                exitVr();
            }
        }
        return true;
    }

    private final int gripMapGet(String key) {
        return RangesKt.coerceIn(getSharedPreferences("hubpad", 0).getInt(key, 0), 0, this.gripMapBits.length - 1);
    }

    private final void setHubPad(boolean on) {
        this.hubPad = on;
        this.padBtns = 0;
        this.hatDx = 0;
        this.hatDy = 0;
        this.state.setL2(0.0f);
        this.state.setR2(0.0f);
        this.state.setLx(0.0f);
        this.state.setLy(0.0f);
        this.state.setRx(0.0f);
        this.state.setRy(0.0f);
        padSend();
        for (int k = 0; k < 2; k++) {
            s0LaserOff(k, on);
        }
        vrNotice("WaterVR", on ? "Controles VR = gamepad Xbox padrão (Start + A para voltar)" : "Controles VR = modo normal", 2600L);
    }

    private final void s0LaserOff(int k, boolean off) {
        if (off) {
            this.state.getPressed()[k] = false;
            this.state.getCtlFree()[k] = false;
        }
    }

    private final void updateHubPad() {
        int b = 0;
        float lt = 0.0f;
        float rt = 0.0f;
        float lx = 0.0f;
        float ly = 0.0f;
        float rx = 0.0f;
        float ry = 0.0f;
        ControllerState L = ControllerHub.INSTANCE.hand(true);
        ControllerState R = ControllerHub.INSTANCE.hand(false);
        if (L.active()) {
            int k = L.getButtons();
            lx = L.getJoyX();
            ly = -L.getJoyY();
            lt = (k & 2) != 0 ? 1.0f : 0.0f;
            b = (k & 16) != 0 ? 0 | 16384 : 0;
            if ((k & 32) != 0) {
                b |= 32768;
            }
            if ((k & 64) != 0) {
                b |= 32;
            }
            if ((k & 128) != 0) {
                b |= 64;
            }
            if ((k & 1) != 0) {
                b |= this.gripMapBits[gripMapGet("gripl")];
            }
            if ((k & 256) != 0) {
                b |= this.gripMapBits[gripMapGet("extral")];
            }
        }
        if (R.active()) {
            int k2 = R.getButtons();
            rx = R.getJoyX();
            ry = -R.getJoyY();
            rt = (k2 & 2) != 0 ? 1.0f : 0.0f;
            if ((k2 & 4) != 0) {
                b |= 4096;
            }
            if ((k2 & 8) != 0) {
                b |= 8192;
            }
            if ((k2 & 64) != 0) {
                b |= 16;
            }
            if ((k2 & 128) != 0) {
                b |= 128;
            }
            if ((k2 & 1) != 0) {
                b |= this.gripMapBits[gripMapGet("gripr")];
            }
            if ((k2 & 256) != 0) {
                b |= this.gripMapBits[gripMapGet("extrar")];
            }
        }
        VrState s = this.state;
        if (b == this.padBtns) {
            if (lt == s.getL2()) {
                if (rt == s.getR2()) {
                    if (lx == s.getLx()) {
                        if (ly == s.getLy()) {
                            if (rx == s.getRx()) {
                                if (ry == s.getRy()) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.padBtns = b;
        this.hatDx = 0;
        this.hatDy = 0;
        s.setL2(lt);
        s.setR2(rt);
        s.setLx(lx);
        s.setLy(ly);
        s.setRx(rx);
        s.setRy(ry);
        padSend();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x02b5  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void updateHubControllers(long now) {
        int i;
        float degrees;
        float f;
        float f2;
        int i2;
        int i3;
        boolean z;
        StormSaberPane stormSaberPane;
        StormSaberPane stormSaberPane2;
        VrState vrState = this.state;
        if (this.hubPad) {
            updateHubPad();
        }
        int i4 = 2;
        boolean z2 = false;
        boolean z3 = true;
        if (vrState.getRecenter()) {
            this.hubRecenterSeen = true;
        } else if (this.hubRecenterSeen) {
            this.hubRecenterSeen = false;
            for (int i5 = 0; i5 < 2; i5++) {
                this.hubHave[i5] = false;
                this.hubSkipPrompt[i5] = true;
            }
            PcLink pcLink = this.pcLink;
            if (pcLink != null) {
                pcLink.recenter();
            }
        }
        int i6 = 0;
        while (i6 < i4) {
            ControllerState controllerStateHand = ControllerHub.INSTANCE.hand(i6 == 0);
            if (!controllerStateHand.active()) {
                if (this.hubHave[i6]) {
                    toast("Controle " + (i6 != 0 ? "direito" : "esquerdo") + " desconectado");
                }
                this.hubHave[i6] = z2;
                this.hubPrevBtn[i6] = z2 ? 1 : 0;
                this.hubSInit[i6] = z2;
                vrState.getCtlFree()[i6] = z2;
                if ((!this.fingerCtl || !this.fAim.getUsed()[i6]) && (stormSaberPane2 = this.tvSaber) != null) {
                    stormSaberPane2.setSaber(i6, 0.0f, 1.0f, 0.0f, false);
                }
                i2 = i4;
                i3 = i6;
            } else {
                if (!this.hubHave[i6]) {
                    this.hubHave[i6] = z3;
                    this.hubYaw0[i6] = controllerStateHand.getYaw();
                    if (this.hubSkipPrompt[i6]) {
                        this.hubSkipPrompt[i6] = z2;
                    } else {
                        this.hubCalAt[i6] = now + 3000;
                        vrNotice("WaterVR", "Aponte o controle " + (i6 == 0 ? "ESQUERDO" : "DIREITO") + " para a FRENTE: calibrando em 3 s", 3000L);
                    }
                    toast("Controle " + (i6 == 0 ? "esquerdo" : "direito") + " conectado (" + controllerStateHand.getSource() + ")");
                }
                if (this.hubCalAt[i6] != 0 && now >= this.hubCalAt[i6]) {
                    this.hubCalAt[i6] = 0;
                    this.hubYaw0[i6] = controllerStateHand.getYaw();
                    this.hubSInit[i6] = z2;
                    vrNotice("WaterVR", "Controle " + (i6 != 0 ? "direito" : "esquerdo") + " calibrado", RadialController.LOST_CLOSE_MS);
                }
                int buttons = controllerStateHand.getButtons();
                boolean z4 = (buttons & 68) == 68;
                if (z4 && !this.hubChordPrev[i6]) {
                    this.hubChordPrev[i6] = z3;
                    this.hubPrevBtn[i6] = buttons;
                    setHubPad(this.hubPad ^ z3);
                    i3 = i6;
                    i2 = 2;
                } else {
                    if (!z4) {
                        this.hubChordPrev[i6] = z2;
                    }
                    if (this.hubPad) {
                        this.hubPrevBtn[i6] = buttons;
                        vrState.getPressed()[i6] = z2;
                        vrState.getCtlFree()[i6] = z2;
                        i3 = i6;
                        i2 = 2;
                    } else if (!vrState.getFullscreen() || this.tvApp == 3) {
                        float yaw = controllerStateHand.getYaw() - this.hubYaw0[i6];
                        while (yaw > 180.0f) {
                            yaw -= 360.0f;
                        }
                        while (yaw < -180.0f) {
                            yaw += 360.0f;
                        }
                        float pitch = controllerStateHand.getPitch();
                        if (this.hubInvYaw) {
                            yaw = -yaw;
                        }
                        if (this.hubInvPitch) {
                            pitch = -pitch;
                        }
                        VrRoomActivity vrRoomActivity = this;
                        float fCoerceIn = RangesKt.coerceIn(now - vrRoomActivity.hubLastMs, 1L, 50L) / 1000.0f;
                        if (vrRoomActivity.hubSInit[i6]) {
                            float f3 = yaw - vrRoomActivity.hubSY[i6];
                            while (f3 > 180.0f) {
                                f3 -= 360.0f;
                            }
                            while (f3 < -180.0f) {
                                f3 += 360.0f;
                            }
                            float f4 = pitch - vrRoomActivity.hubSP[i6];
                            i = i6;
                            float fExp = 1.0f - ((float) Math.exp((-fCoerceIn) / (0.05f / ((((float) Math.sqrt((f3 * f3) + (f4 * f4))) / 6.0f) + 1.0f))));
                            float[] fArr = vrRoomActivity.hubSY;
                            fArr[i] = fArr[i] + (f3 * fExp);
                            float[] fArr2 = vrRoomActivity.hubSP;
                            fArr2[i] = fArr2[i] + (f4 * fExp);
                        } else {
                            vrRoomActivity.hubSY[i6] = yaw;
                            vrRoomActivity.hubSP[i6] = pitch;
                            vrRoomActivity.hubSInit[i6] = z3;
                            i = i6;
                        }
                        float f5 = vrRoomActivity.hubSY[i];
                        float f6 = vrRoomActivity.hubSP[i];
                        if (this.hubFollowRot) {
                            float[] gaze = vrState.getGaze();
                            if (Math.abs(gaze[0]) + Math.abs(gaze[1]) > 0.1f) {
                                degrees = (float) Math.toDegrees(Math.atan2(-gaze[0], gaze[1]));
                            } else {
                                degrees = 0.0f;
                            }
                        } else {
                            degrees = 0.0f;
                        }
                        float radians = (float) Math.toRadians(f5 + degrees);
                        float radians2 = (float) Math.toRadians(f6);
                        float fCos = (-((float) Math.sin(radians))) * ((float) Math.cos(radians2));
                        float fCos2 = ((float) Math.cos(radians)) * ((float) Math.cos(radians2));
                        float fSin = (float) Math.sin(radians2);
                        if (this.tvApp == 3 && (stormSaberPane = this.tvSaber) != null) {
                            aimSaber(stormSaberPane, i, fCos, fCos2, fSin);
                        }
                        float[] gaze2 = vrState.getGaze();
                        float f7 = gaze2[0];
                        float f8 = gaze2[1];
                        float fSqrt = (float) Math.sqrt((f7 * f7) + (f8 * f8));
                        if (fSqrt < 0.2f) {
                            f = 0.0f;
                            f2 = 1.0f;
                        } else {
                            f = f7 / fSqrt;
                            f2 = f8 / fSqrt;
                        }
                        float f9 = f;
                        float f10 = f2;
                        float f11 = i == 0 ? -0.22f : 0.22f;
                        float headX = vrState.getHeadX() + (f10 * f11) + (f9 * 0.4f);
                        float headY = (vrState.getHeadY() - (f9 * f11)) + (0.4f * f10);
                        float headZ = vrState.getHeadZ() - 0.35f;
                        vrState.getLaserHand()[i] = false;
                        vrState.getLox()[i] = headX;
                        vrState.getLoy()[i] = headY;
                        vrState.getLoz()[i] = headZ;
                        vrState.getRox()[i] = headX;
                        vrState.getRoy()[i] = headY;
                        vrState.getRoz()[i] = headZ;
                        vrState.getCtlDir()[i * 3] = fCos;
                        vrState.getCtlDir()[(i * 3) + 1] = fCos2;
                        i2 = 2;
                        vrState.getCtlDir()[(i * 3) + 2] = fSin;
                        if (vrState.intersectSurface(headX, headY, headZ, fCos, fCos2, fSin, this.hubHit)) {
                            vrState.getAx()[i] = RangesKt.coerceIn(this.hubHit[0], -7.0f, 7.0f);
                            vrState.getAz()[i] = RangesKt.coerceIn(this.hubHit[1], -3.0f, 3.6f);
                            vrState.getCtlFree()[i] = false;
                        } else {
                            vrState.getCtlFree()[i] = true;
                        }
                        int buttons2 = controllerStateHand.getButtons();
                        vrState.getPressed()[i] = vrState.getPressed()[i] || ((buttons2 & 258) != 0);
                        boolean z5 = (buttons2 & 1) != 0 && vrState.getHoverKind()[i] == 1;
                        if (z5 == this.gripHeld[i]) {
                            i3 = i;
                        } else {
                            this.gripHeld[i] = z5;
                            i3 = i;
                            mousePos(i3, this.tmp);
                            MoonlightPane moonlightPane = this.tvMoon;
                            if (moonlightPane != null) {
                                moonlightPane.gripRight(i3, z5, this.tmp[0], this.tmp[1]);
                            }
                        }
                        int i7 = (~this.hubPrevBtn[i3]) & buttons2;
                        this.hubPrevBtn[i3] = buttons2;
                        if (i7 != 0) {
                            if ((i7 & 4) != 0) {
                                z = true;
                                padButton(PadBtn.A, true, true);
                            } else {
                                z = true;
                            }
                            if ((i7 & 8) != 0) {
                                padButton(PadBtn.B, z, z);
                            }
                            if ((i7 & 16) != 0) {
                                padButton(PadBtn.X, z, z);
                            }
                            if ((i7 & 32) != 0) {
                                padButton(PadBtn.Y, z, z);
                            }
                            if ((i7 & 64) != 0) {
                                padButton(PadBtn.START, z, z);
                            }
                            if ((i7 & 128) != 0) {
                                padButton(PadBtn.THUMB, z, z);
                            }
                        }
                        if (!vrState.getKbVisible() && now >= this.hubScrollNext && Math.abs(controllerStateHand.getJoyY()) > 0.6f) {
                            scrollPage(controllerStateHand.getJoyY() > 0.0f);
                            this.hubScrollNext = ((long) 160) + now;
                        }
                    } else {
                        this.hubPrevBtn[i6] = buttons;
                        vrState.getPressed()[i6] = z2;
                        vrState.getCtlFree()[i6] = z2;
                        this.hubSInit[i6] = z2;
                        i3 = i6;
                        i2 = 2;
                    }
                }
            }
            i6 = i3 + 1;
            i4 = i2;
            z2 = false;
            z3 = true;
        }
        this.hubLastMs = now;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateGaze() {
        VrState s = this.state;
        this.gazeOn = s.getDwell() && !ControllerHub.INSTANCE.hand(false).active() && (!s.getHandsOn() || s.getHandState() < 3);
        if (this.gazeOn) {
            float[] g = s.getGaze();
            float ox = s.getHeadX();
            float oy = s.getHeadY();
            float oz = s.getHeadZ();
            s.getLaserHand()[1] = false;
            s.getLox()[1] = ox;
            s.getLoy()[1] = 0.05f + oy;
            s.getLoz()[1] = oz - 0.12f;
            s.getRox()[1] = ox;
            s.getRoy()[1] = oy;
            s.getRoz()[1] = oz;
            if (s.intersectSurface(ox, oy, oz, g[0], g[1], g[2], this.hubHit)) {
                s.getAx()[1] = RangesKt.coerceIn(this.hubHit[0], -7.0f, 7.0f);
                s.getAz()[1] = RangesKt.coerceIn(this.hubHit[1], -3.0f, 3.6f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDwell(long now) {
        VrState s = this.state;
        if (!this.gazeOn) {
            this.dwellKey = -1;
            return;
        }
        int kind = s.getHoverKind()[1];
        boolean ui = kind == 2 || kind == 3 || kind == 5 || kind == 4 || kind == 6;
        int key = ui ? (kind * 1000) + s.getHoverIdx()[1] : -1;
        if (key != this.dwellKey) {
            this.dwellKey = key;
            this.dwellStart = now;
            this.dwellFired = false;
        } else if (key >= 0 && !this.dwellFired && now - this.dwellStart >= RadialController.NAV_DWELL_MS) {
            this.dwellFired = true;
            this.dwellHoldUntil = 180 + now;
        }
        if (now < this.dwellHoldUntil) {
            s.getPressed()[1] = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RadialController getRadial() {
        return (RadialController) this.radial.getValue();
    }

    private final void toggleAllScreens() {
        boolean anyOpen = !this.state.getScreenHidden() || (this.state.getWin2On() && !this.state.getHidden2());
        if (anyOpen) {
            setScreenHidden(true);
            if (this.state.getWin2On()) {
                this.state.setHidden2(true);
                return;
            }
            return;
        }
        setScreenHidden(false);
        if (this.state.getWin2On()) {
            this.state.setHidden2(false);
        }
    }

    private final void setRoomTheme(int n) {
        String str;
        this.state.setRoomTheme(n);
        savePrefs();
        VrRoomActivity$radialHost$1 vrRoomActivity$radialHost$1 = this.radialHost;
        switch (n) {
            case 1:
                str = "Ambiente: você está na Lua";
                break;
            case 2:
                str = "Ambiente: aurora boreal";
                break;
            default:
                str = "Ambiente: sala";
                break;
        }
        vrRoomActivity$radialHost$1.notice(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void radialAction(int id) {
        switch (id) {
            case 1:
                toolbarAction(14);
                break;
            case 2:
                toolbarAction(28);
                break;
            case 3:
                toggleAllScreens();
                break;
            case 4:
                toolbarAction(7);
                break;
            case 6:
                getRadial().openRect();
                break;
            case 7:
                this.radialHost.recenter();
                this.radialHost.notice("Tela recentralizada");
                break;
            case 10:
                toolbarAction(17);
                break;
            case 11:
                toolbarAction(8);
                break;
            case 12:
                toolbarAction(11);
                break;
            case 13:
                this.state.setWidth(RangesKt.coerceAtMost(this.state.getWidth() * 1.15f, 7.5f));
                savePrefs();
                break;
            case 14:
                this.state.setWidth(RangesKt.coerceAtLeast(this.state.getWidth() / 1.15f, 1.2f));
                savePrefs();
                break;
            case 15:
                toolbarAction(13);
                break;
            case 16:
                toolbarAction(0);
                break;
            case 17:
                toolbarAction(1);
                break;
            case 18:
                toolbarAction(2);
                break;
            case 19:
                toolbarAction(12);
                break;
            case 21:
                setRoomTheme(0);
                break;
            case 22:
                setRoomTheme(1);
                break;
            case 23:
                setRoomTheme(2);
                break;
            case 24:
                getRadial().openBrightness();
                break;
            case Radial.A_ZOOM:
                getRadial().openZoom();
                break;
            case Radial.A_ZOOM_IN:
                radialCamZoom(CamZoom.step(this.state.getCamZoom(), 2));
                break;
            case Radial.A_ZOOM_OUT:
                radialCamZoom(CamZoom.step(this.state.getCamZoom(), -2));
                break;
            case Radial.A_ZOOM_PRESET:
                radialCamZoom(CamZoom.PRESET);
                break;
            case 25:
                setRoomTheme((this.state.getRoomTheme() + 1) % 3);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshStatus(long now) {
        String ar;
        String l2;
        if (!this.state.getHandsOn() || now - this.lastHud < 250) {
            return;
        }
        this.lastHud = now;
        String hs = "rastreando";
        switch (this.state.getArState()) {
            case 0:
                ar = "desligado";
                break;
            case 1:
                ar = "sem rastreio de posição (mãos funcionam)";
                break;
            default:
                ar = "rastreando";
                break;
        }
        switch (this.state.getHandState()) {
            case 0:
                hs = "desligado";
                break;
            case 1:
                hs = "carregando modelo";
                break;
            case 2:
                hs = "procurando mãos";
                break;
        }
        String l1 = "GL " + this.state.getGlFps() + " fps  |  ARCore: " + ar + "  |  Mãos: " + hs;
        HandTracker handTracker = this.tracker;
        if (handTracker == null || (l2 = handTracker.info()) == null) {
            l2 = "tracker não iniciado";
        }
        VrRenderer vrRenderer = this.renderer;
        VrRenderer vrRenderer2 = null;
        if (vrRenderer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer = null;
        }
        if (vrRenderer.getCamErr().length() > 0) {
            VrRenderer vrRenderer3 = this.renderer;
            if (vrRenderer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderer");
                vrRenderer3 = null;
            }
            l2 = l2 + " | " + vrRenderer3.getCamErr();
        }
        VrRenderer vrRenderer4 = this.renderer;
        if (vrRenderer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("renderer");
            vrRenderer4 = null;
        }
        if (vrRenderer4.getArErr().length() > 0) {
            VrRenderer vrRenderer5 = this.renderer;
            if (vrRenderer5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderer");
            } else {
                vrRenderer2 = vrRenderer5;
            }
            l2 = l2 + " | erro AR: " + vrRenderer2.getArErr();
        }
        String sig = l1 + l2;
        if (!Intrinsics.areEqual(sig, this.hudSig)) {
            this.hudSig = sig;
            this.ui.drawStatus(l1, l2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00c9  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshUi() {
        String string;
        boolean z;
        boolean z2 = true;
        this.ui.setEditing(this.kbTargetUrl && this.state.getKbVisible());
        VrUi vrUi = this.ui;
        if (this.ui.getEditing()) {
            string = this.urlText.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = this.currentUrl;
        }
        vrUi.setUrl(string);
        this.ui.setKbOn(this.state.getKbVisible());
        this.ui.setCurvedOn(this.state.getCurved());
        this.ui.setDofOn(this.state.getSixDof());
        this.ui.setDofState(this.state.getArState());
        this.ui.setHandsOn(this.state.getHandsOn());
        this.ui.setHandsState(this.state.getHandState());
        this.ui.setHlaserOn(this.state.getHandLasers());
        this.ui.setAimEye(true);
        this.ui.setLiteOn(this.state.getLite());
        this.ui.setTwoOn(this.state.getTwoHands());
        this.ui.setCamOn(this.state.getPassthrough());
        this.ui.setBrightOn(getRadial().isBrightOpen());
        VrUi vrUi2 = this.ui;
        if (this.tvApp != 2) {
            z = false;
        } else {
            MoonlightPane moonlightPane = this.tvMoon;
            if ((moonlightPane != null && moonlightPane.getStreaming()) == true) {
                z = true;
            } else {
                z = false;
            }
        }
        vrUi2.setEndAvail(z);
        this.ui.setPadMode(this.padMode);
        this.ui.setAlphaPct((int) ((this.state.getScreenAlpha() * 100.0f) + 0.5f));
        this.ui.setBgPct((int) ((this.state.getBgBright() * 100.0f) + 0.5f));
        this.ui.setFps(this.showFps ? RangesKt.coerceAtLeast(this.state.getGlFps(), 1) : 0);
        int tbFlash = (((((((((((((this.ui.getTbHov()[0] * 31) + this.ui.getTbHov()[1]) * 31) + this.ui.getTbFlash()) * 31) + this.ui.getUrl().hashCode()) * 31) + (this.ui.getKbOn() ? 1 : 0) + (this.ui.getEditing() ? 2 : 0)) * 31) + (this.ui.getCurvedOn() ? 1 : 0) + (this.ui.getDofOn() ? 2 : 0) + (this.ui.getDofState() * 4)) * 31) + (this.ui.getHandsOn() ? 1 : 0) + (this.ui.getHlaserOn() ? 2 : 0) + (this.ui.getHandsState() * 4)) * 31) + (this.ui.getAimEye() ? 1 : 0) + (this.ui.getCamOn() ? 2 : 0) + (this.ui.getLiteOn() ? 4 : 0) + (this.ui.getTwoOn() ? 8 : 0) + (this.ui.getPadMode() ? 16 : 0) + (this.ui.getFps() * 32) + (this.ui.getAlphaPct() * 8192) + (this.ui.getBgPct() * 1048576) + (this.ui.getAdjPage() ? 536870912 : 0) + (this.ui.getS2Page() ? 1073741824 : 0) + (this.ui.getS2On() ? 268435456 : 0) + (this.ui.getBrightOn() ? 134217728 : 0) + (this.ui.getEndAvail() ? 67108864 : 0);
        if (tbFlash != this.sigTb) {
            this.sigTb = tbFlash;
            this.ui.drawToolbar();
        }
        if (this.state.getKbVisible()) {
            int kbFocus = (this.ui.getVoiceOn() ? 7919 : 0) + (((((((this.ui.getKbHov()[0] * 31) + this.ui.getKbHov()[1]) * 31) + this.ui.getKbFocus()) * 31) + this.ui.getKbFlash()) * 31) + (this.ui.getShift() ? 1 : 0);
            VrUi vrUi3 = this.ui;
            if (this.state.getHoverKind()[0] != 6 && this.state.getHoverKind()[1] != 6 && this.drag[0] != 5 && this.drag[1] != 5) {
                z2 = false;
            }
            vrUi3.setKbBarHot(z2);
            int i = (kbFocus * 31) + (this.ui.getKbBarHot() ? 1 : 0);
            if (i != this.sigKb) {
                this.sigKb = i;
                this.ui.drawKeyboard();
            }
        }
    }

    private final boolean handAimPoint(int i, float px, float py, float pz, float[] out) {
        float dy;
        float dz;
        float dx;
        VrState s = this.state;
        float ex = s.getHeadX();
        float ey = s.getHeadY();
        float ez = s.getHeadZ();
        if (s.getHandAim() == 0) {
            dx = px - ex;
            dy = py - ey;
            dz = pz - ez;
        } else {
            float side = i == 0 ? -1.0f : 1.0f;
            float shx = (0.17f * side) + ex;
            float shy = ey - 0.05f;
            float shz = ez - 0.27f;
            float vx = px - shx;
            float vy = py - shy;
            float vz = pz - shz;
            float yaw = (float) Math.atan2(vx, vy);
            float vz2 = (vx * vx) + (vy * vy);
            float pitch = (float) Math.atan2(vz, (float) Math.sqrt(vz2));
            float nvx = ex - shx;
            float nvy = (0.45f + ey) - shy;
            float nvz = (ez - 0.1f) - shz;
            float yawN = (float) Math.atan2(nvx, nvy);
            float pitchN = (float) Math.atan2(nvz, (float) Math.sqrt((nvx * nvx) + (nvy * nvy)));
            float[] sc3 = new float[3];
            s.screenCenter(sc3);
            float scx = sc3[0] - ex;
            float scy = sc3[1] - ey;
            float nvx2 = sc3[2] - ez;
            float yawS = (float) Math.atan2(scx, scy);
            float pitchS = (float) Math.atan2(nvx2, (float) Math.sqrt((scx * scx) + (scy * scy)));
            float yw = ((yaw - yawN) * 2.2f) + yawS;
            float pt = ((pitch - pitchN) * 2.2f) + pitchS;
            float dx2 = ((float) Math.cos(pt)) * ((float) Math.sin(yw));
            dy = ((float) Math.cos(yw)) * ((float) Math.cos(pt));
            dz = (float) Math.sin(pt);
            dx = dx2;
        }
        float l = (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
        if (l < 0.05f) {
            return false;
        }
        return s.intersectSurface(ex, ey, ez, dx / l, dy / l, dz / l, out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x0575  */
    /* JADX WARN: Code duplicated, block: B:108:0x059e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    public final void updateHandsAndTriggers() {
        boolean gatilho;
        float f;
        float f2;
        float f3;
        boolean z;
        boolean z2;
        float f4;
        float f5;
        boolean z3;
        float f6;
        float f7;
        float f8;
        float f9;
        boolean z4;
        boolean z5;
        boolean z6;
        VrState vrState = this.state;
        boolean z7 = false;
        vrState.setGesturesOff(ControllerHub.INSTANCE.hand(true).active() || ControllerHub.INSTANCE.hand(false).active());
        this.body.look(vrState.getGaze()[0], vrState.getGaze()[1]);
        int i = 0;
        while (i < 2) {
            vrState.getLaserHand()[i] = z7;
            vrState.getBallOn()[i] = z7;
            float headX = vrState.getHeadX() + this.body.x(i == 0 ? -0.28f : 0.28f, 0.45f);
            float headY = vrState.getHeadY() + this.body.y(i == 0 ? -0.28f : 0.28f, 0.45f);
            float headZ = vrState.getHeadZ() - 0.4f;
            vrState.getLox()[i] = headX;
            vrState.getLoy()[i] = headY;
            vrState.getLoz()[i] = headZ;
            vrState.getRox()[i] = headX;
            vrState.getRoy()[i] = headY;
            vrState.getRoz()[i] = headZ;
            gatilho = !this.padMode && (i == 0 ? vrState.getL2() : vrState.getR2()) > 0.5f;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            float f10 = 1.0f;
            float f11 = 0.0f;
            float f12 = 0.0f;
            float f13 = 0.0f;
            float f14 = 0.0f;
            float f15 = 0.0f;
            float f16 = 0.0f;
            if (vrState.getHandsOn() && !vrState.getGesturesOff()) {
                synchronized (vrState.getHandLock()) {
                    if (vrState.getHandValid()[i]) {
                        z8 = true;
                        z9 = vrState.getHandPinch()[i];
                        z10 = vrState.getHandClosing()[i];
                        f10 = vrState.getHandRatio()[i];
                        float[] fArr = vrState.getHandPts()[i];
                        f11 = (fArr[12] + fArr[24]) * 0.5f;
                        f12 = (fArr[13] + fArr[25]) * 0.5f;
                        f13 = (fArr[14] + fArr[26]) * 0.5f;
                        float f17 = (fArr[15] + fArr[27]) * 0.5f;
                        float f18 = (fArr[16] + fArr[28]) * 0.5f;
                        float f19 = (fArr[17] + fArr[29]) * 0.5f;
                        f14 = f17 + ((f17 - fArr[0]) * 0.55f);
                        f15 = f18 + ((f18 - fArr[1]) * 0.55f);
                        f16 = f19 + ((f19 - fArr[2]) * 0.55f);
                    }
                    Unit unit = Unit.INSTANCE;
                }
                f = f12;
                f2 = f13;
                f3 = f15;
                z = z8;
                z2 = z9;
                f4 = f14;
                f5 = f16;
                z3 = z10;
                f6 = f11;
            } else {
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.0f;
                z = false;
                z2 = false;
                f4 = 0.0f;
                f5 = 0.0f;
                z3 = false;
                f6 = 0.0f;
            }
            if (!z || vrState.getStableAim()) {
                f7 = f4;
                f8 = f3;
                f9 = f5;
            } else {
                f7 = f6;
                f8 = f;
                f9 = f2;
            }
            if (z) {
                float headX2 = f7 - vrState.getHeadX();
                float headY2 = f8 - vrState.getHeadY();
                float headZ2 = f9 - vrState.getHeadZ();
                float degrees = (float) Math.toDegrees(Math.atan2(headX2, headY2));
                float degrees2 = (float) Math.toDegrees(Math.atan2(headZ2, (float) Math.hypot(headX2, headY2)));
                if (!this.hrInit[i]) {
                    this.hrInit[i] = true;
                    this.hrYaw[i] = degrees;
                    this.hrPitch[i] = degrees2;
                } else {
                    float[] fArr2 = this.hrYaw;
                    fArr2[i] = fArr2[i] + (wrap180(degrees - this.hrYaw[i]) * 0.6f);
                    float[] fArr3 = this.hrPitch;
                    fArr3[i] = fArr3[i] + ((degrees2 - this.hrPitch[i]) * 0.6f);
                }
            } else {
                this.hrInit[i] = false;
            }
            if (z && vrState.getHandLasers()) {
                if (handAimPoint(i, f7, f8, f9, this.hitTmp)) {
                    this.tmp2[0] = this.hitTmp[0];
                    this.tmp2[1] = this.hitTmp[1];
                    this.aimFilter[i].setStrength(vrState.getCursorSmooth() / 100.0f);
                    this.aimFilter[i].apply(this.tmp2, (System.nanoTime() - this.t0Ns) / 1.0E9f, vrState.getWidth());
                    float f20 = 1600;
                    float tolPct = (((vrState.getTolPct() * 0.03f) + 0.6f) / f20) * vrState.getWidth();
                    if (!this.dzInit[i]) {
                        this.dzInit[i] = true;
                        this.dzS[i] = this.tmp2[0];
                        this.dzZ[i] = this.tmp2[1];
                    } else {
                        float f21 = this.tmp2[0] - this.dzS[i];
                        float f22 = this.tmp2[1] - this.dzZ[i];
                        float fSqrt = (float) Math.sqrt((f21 * f21) + (f22 * f22));
                        if (fSqrt > tolPct) {
                            float f23 = (fSqrt - tolPct) / fSqrt;
                            float[] fArr4 = this.dzS;
                            fArr4[i] = fArr4[i] + (f21 * f23);
                            float[] fArr5 = this.dzZ;
                            fArr5[i] = fArr5[i] + (f22 * f23);
                        }
                    }
                    float f24 = this.dzS[i];
                    float f25 = this.dzZ[i];
                    float tolPct2 = (((vrState.getTolPct() * 0.7f) + 8.0f) / f20) * vrState.getWidth();
                    if (!this.curInit[i]) {
                        this.curInit[i] = true;
                        this.curS[i] = f24;
                        this.curZ[i] = f25;
                        this.offS[i] = 0.0f;
                        this.offZ[i] = 0.0f;
                        this.hState[i] = 0;
                    }
                    switch (this.hState[i]) {
                        case 0:
                            if (z2) {
                                this.hState[i] = 2;
                                this.dragOn[i] = false;
                                this.frzS[i] = this.curS[i];
                                this.frzZ[i] = this.curZ[i];
                                this.refS[i] = f24;
                                this.refZ[i] = f25;
                            } else if (z3) {
                                this.hState[i] = 1;
                                this.frzS[i] = this.curS[i];
                                this.frzZ[i] = this.curZ[i];
                            } else {
                                float[] fArr6 = this.offS;
                                fArr6[i] = fArr6[i] * 0.8f;
                                float[] fArr7 = this.offZ;
                                fArr7[i] = fArr7[i] * 0.8f;
                                this.curS[i] = this.offS[i] + f24;
                                this.curZ[i] = this.offZ[i] + f25;
                            }
                            Unit unit2 = Unit.INSTANCE;
                            break;
                        case 1:
                            if (z2) {
                                this.hState[i] = 2;
                                this.dragOn[i] = false;
                                this.refS[i] = f24;
                                this.refZ[i] = f25;
                            } else if (!z3) {
                                this.hState[i] = 0;
                                this.offS[i] = this.frzS[i] - f24;
                                this.offZ[i] = this.frzZ[i] - f25;
                            }
                            this.curS[i] = this.frzS[i];
                            this.curZ[i] = this.frzZ[i];
                            Unit unit3 = Unit.INSTANCE;
                            break;
                        default:
                            if (!z2) {
                                if (z3) {
                                    this.hState[i] = 1;
                                    this.frzS[i] = this.curS[i];
                                    this.frzZ[i] = this.curZ[i];
                                } else {
                                    this.hState[i] = 0;
                                    this.offS[i] = this.curS[i] - f24;
                                    this.offZ[i] = this.curZ[i] - f25;
                                }
                            } else if (this.dragOn[i]) {
                                this.curS[i] = this.frzS[i] + (f24 - this.refS[i]);
                                this.curZ[i] = this.frzZ[i] + (f25 - this.refZ[i]);
                            } else {
                                float f26 = f24 - this.refS[i];
                                float f27 = f25 - this.refZ[i];
                                if (((float) Math.sqrt((f26 * f26) + (f27 * f27))) > tolPct2) {
                                    this.dragOn[i] = true;
                                    this.refS[i] = f24;
                                    this.refZ[i] = f25;
                                }
                                this.curS[i] = this.frzS[i];
                                this.curZ[i] = this.frzZ[i];
                            }
                            Unit unit4 = Unit.INSTANCE;
                            break;
                    }
                    float fCoerceIn = RangesKt.coerceIn(this.curS[i], -7.0f, 7.0f);
                    float fCoerceIn2 = RangesKt.coerceIn(this.curZ[i], -3.0f, 3.6f);
                    if (Math.abs(fCoerceIn - vrState.getAx()[i]) + Math.abs(fCoerceIn2 - vrState.getAz()[i]) > 0.002f) {
                        vrState.getLastMove()[i] = SystemClock.uptimeMillis();
                    }
                    vrState.getAx()[i] = fCoerceIn;
                    vrState.getAz()[i] = fCoerceIn2;
                    vrState.getLox()[i] = f6;
                    vrState.getLoy()[i] = f;
                    vrState.getLoz()[i] = f2;
                    vrState.getRox()[i] = vrState.getHeadX();
                    vrState.getRoy()[i] = vrState.getHeadY();
                    vrState.getRoz()[i] = vrState.getHeadZ();
                    vrState.getLaserHand()[i] = true;
                    vrState.surfPoint(fCoerceIn, fCoerceIn2, 0.0f, this.bp);
                    float headX3 = this.bp[0] - vrState.getHeadX();
                    float headY3 = this.bp[1] - vrState.getHeadY();
                    float headZ3 = this.bp[2] - vrState.getHeadZ();
                    float fCoerceAtLeast = RangesKt.coerceAtLeast((float) Math.sqrt((headX3 * headX3) + (headY3 * headY3) + (headZ3 * headZ3)), 1.0E-4f);
                    float headX4 = f6 - vrState.getHeadX();
                    float headY4 = f - vrState.getHeadY();
                    float headZ4 = f2 - vrState.getHeadZ();
                    float fSqrt2 = (float) Math.sqrt((headX4 * headX4) + (headY4 * headY4) + (headZ4 * headZ4));
                    vrState.getBall()[i][0] = vrState.getHeadX() + ((headX3 / fCoerceAtLeast) * fSqrt2);
                    z4 = true;
                    vrState.getBall()[i][1] = vrState.getHeadY() + ((headY3 / fCoerceAtLeast) * fSqrt2);
                    vrState.getBall()[i][2] = vrState.getHeadZ() + ((headZ3 / fCoerceAtLeast) * fSqrt2);
                    vrState.getBallOn()[i] = true;
                    z6 = this.hState[i] == 2;
                    z5 = false;
                } else {
                    z4 = true;
                    z5 = false;
                    this.hState[i] = 0;
                    this.curInit[i] = false;
                    this.dzInit[i] = false;
                    this.aimFilter[i].reset();
                    this.dragOn[i] = false;
                    this.offS[i] = 0.0f;
                    this.offZ[i] = 0.0f;
                    z6 = z2;
                }
            } else {
                z4 = true;
                z5 = false;
                this.hState[i] = 0;
                this.curInit[i] = false;
                this.dzInit[i] = false;
                this.aimFilter[i].reset();
                this.dragOn[i] = false;
                this.offS[i] = 0.0f;
                this.offZ[i] = 0.0f;
                // Sem laser, a pinça de uma mão válida ainda conta como toque.
                z6 = z && z2;
            }
            vrState.getPressed()[i] = gatilho || z6;
            i++;
            z7 = z5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    public final void updatePoke() {
        boolean inside;
        VrState s = this.state;
        Geom g = s.getKb();
        float f = 1.0f;
        if (s.getKbVisible() && s.getHandsOn()) {
            if (s.getHandState() >= 2 && g.getCy() - s.getHeadY() <= 1.2f) {
                int i = 0;
                for (int i2 = 2; i < i2; i2 = 2) {
                    float tx = 0.0f;
                    float ty = 0.0f;
                    float tz = 0.0f;
                    boolean ok = false;
                    synchronized (s.getHandLock()) {
                        if (s.getHandValid()[i]) {
                            float[] p = s.getHandPts()[i];
                            tx = p[24];
                            ty = p[25];
                            tz = p[26];
                            ok = true;
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    if (!ok) {
                        this.pokeDown[i] = false;
                        this.pokeFront[i] = f;
                    } else {
                        float front = g.getCy() - ty;
                        float u = (tx - (g.getCx() - (g.getW() / 2.0f))) / g.getW();
                        float v = ((g.getCz() + (g.getH() / 2.0f)) - tz) / g.getH();
                        if (!(0.0f <= u && u <= f)) {
                            inside = false;
                        } else if (0.0f <= v && v <= f) {
                            inside = true;
                        } else {
                            inside = false;
                        }
                        int idx = inside ? this.ui.keyAt(u, v) : -1;
                        if (inside && idx >= 0 && front > -0.05f && front < 0.12f) {
                            this.ui.getKbHov()[i] = idx;
                        }
                        if (this.pokeDown[i]) {
                            if (front > 0.045f || !inside) {
                                this.pokeDown[i] = false;
                            }
                        } else if (idx >= 0 && front < 0.015f && front > -0.06f && this.pokeFront[i] > 0.03f) {
                            this.pokeDown[i] = true;
                            pressKey(idx);
                        }
                        this.pokeFront[i] = front;
                    }
                    i++;
                    f = 1.0f;
                }
                return;
            }
        }
        this.pokeDown[0] = false;
        this.pokeDown[1] = false;
        this.pokeFront[0] = 1.0f;
        this.pokeFront[1] = 1.0f;
    }

    private final boolean inRect(Geom g, float x, float z) {
        return Math.abs(x - g.getCx()) <= g.getW() / 2.0f && Math.abs(z - g.getCz()) <= g.getH() / 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x02c9  */
    public final void pick(int i) {
        int kind;
        int idx;
        float t;
        int kind2;
        int idx2;
        float t2;
        VrState s = this.state;
        if (s.getRadialOn()) {
            s.getHoverKind()[i] = 0;
            s.getHoverIdx()[i] = -1;
            this.ui.getTbHov()[i] = -1;
            this.ui.getKbHov()[i] = -1;
            return;
        }
        float ox = s.getRox()[i];
        float oy = s.getRoy()[i];
        float oz = s.getRoz()[i];
        float sA = s.getAx()[i];
        float zA = s.getAz()[i];
        if (s.getCtlFree()[i]) {
            this.pt[0] = (s.getCtlDir()[i * 3] * 10.0f) + ox;
            this.pt[1] = (s.getCtlDir()[(i * 3) + 1] * 10.0f) + oy;
            this.pt[2] = (s.getCtlDir()[(i * 3) + 2] * 10.0f) + oz;
        } else {
            s.surfPoint(sA, zA, 0.0f, this.pt);
        }
        int kR = 0;
        int iR = -1;
        float tR = 2.0f;
        int kK = 0;
        int iK = -1;
        float tK = 2.0f;
        if (s.getRectOn()) {
            float[] rr = s.getOvR();
            float[] ru = s.getOvU();
            float[] rc = s.getOvC();
            float nx = (rr[1] * ru[2]) - (rr[2] * ru[1]);
            float ny = (rr[2] * ru[0]) - (rr[0] * ru[2]);
            float nz = (rr[0] * ru[1]) - (rr[1] * ru[0]);
            float dx = this.pt[0] - ox;
            float dy = this.pt[1] - oy;
            float dz = this.pt[2] - oz;
            float den = (dx * nx) + (dy * ny) + (dz * nz);
            if (Math.abs(den) > 1.0E-4f) {
                float tt = ((((rc[0] - ox) * nx) + ((rc[1] - oy) * ny)) + ((rc[2] - oz) * nz)) / den;
                if (tt > 0.0f && tt <= 1.02f) {
                    float hx = (ox + (tt * dx)) - rc[0];
                    float hy = (oy + (tt * dy)) - rc[1];
                    float hz = (oz + (tt * dz)) - rc[2];
                    float uu = ((((rr[0] * hx) + (rr[1] * hy)) + (rr[2] * hz)) / s.getOvSize()[0]) + 0.5f;
                    float vv = 0.5f - ((((ru[0] * hx) + (ru[1] * hy)) + (ru[2] * hz)) / s.getOvSize()[1]);
                    s.getRectUV()[i * 2] = uu;
                    s.getRectUV()[(i * 2) + 1] = vv;
                    if (0.0f <= uu && uu <= 1.0f) {
                        if (0.0f <= vv && vv <= 1.0f) {
                            kR = 8;
                            iR = getRadial().rectAt(uu, vv);
                            tR = tt;
                        }
                    }
                }
            }
        }
        if (!s.getKbVisible()) {
            kind = 0;
            idx = -1;
            t = 1.0f;
        } else {
            Geom g = s.getKb();
            float[] kr = s.getKbRot();
            float nx2 = -kr[1];
            float ny2 = -kr[4];
            float nz2 = -kr[7];
            kind = 0;
            float dx2 = this.pt[0] - ox;
            idx = -1;
            float dy2 = this.pt[1] - oy;
            t = 1.0f;
            float dz2 = this.pt[2] - oz;
            float den2 = (dx2 * nx2) + (dy2 * ny2) + (dz2 * nz2);
            if (Math.abs(den2) > 1.0E-4f) {
                float tt2 = ((((g.getCx() - ox) * nx2) + ((g.getCy() - oy) * ny2)) + ((g.getCz() - oz) * nz2)) / den2;
                if (tt2 > 0.0f && tt2 < 1.0f) {
                    float rx = (ox + (tt2 * dx2)) - g.getCx();
                    float ry = (oy + (tt2 * dy2)) - g.getCy();
                    float rz = (oz + (tt2 * dz2)) - g.getCz();
                    float nx3 = ((((kr[0] * rx) + (kr[3] * ry)) + (kr[6] * rz)) / g.getW()) + 0.5f;
                    float v = 0.5f - ((((kr[2] * rx) + (kr[5] * ry)) + (kr[8] * rz)) / g.getH());
                    if (0.0f <= nx3 && nx3 <= 1.0f) {
                        if (0.0f <= v && v <= 1.0f) {
                            if (this.ui.inKbBar(nx3, v)) {
                                kK = 6;
                            } else {
                                kK = 3;
                                iK = this.ui.keyAt(nx3, v);
                            }
                            tK = tt2;
                        }
                    }
                }
            }
        }
        if (kR != 0 && (kK == 0 || tR <= tK)) {
            kind2 = kR;
            idx2 = iR;
            t2 = tR;
        } else if (kK != 0) {
            kind2 = kK;
            idx2 = iK;
            t2 = tK;
        } else {
            kind2 = kind;
            idx2 = idx;
            t2 = t;
        }
        if (kind2 == 0 && !s.getCtlFree()[i]) {
            if (!s.getScreenHidden() && s.cornerHit(sA, zA)) {
                kind2 = 5;
                idx2 = 3;
            }
            if (kind2 == 0 && inRect(s.getTb(), sA, zA)) {
                Geom g2 = s.getTb();
                kind2 = 2;
                idx2 = this.ui.toolbarAt((sA - (g2.getCx() - (g2.getW() / 2.0f))) / g2.getW(), ((g2.getCz() + (g2.getH() / 2.0f)) - zA) / g2.getH());
            }
            if (kind2 == 0 && s.getWin2On() && !s.getHidden2() && inRect(s.getWin2(), sA, zA)) {
                kind2 = 7;
            }
            if (kind2 == 0 && (inRect(s.getBar(), sA, zA) || (Math.abs(sA - s.getBar().getCx()) < (s.getBar().getW() / 2.0f) + 0.07f && Math.abs(zA - s.getBar().getCz()) < (s.getBar().getH() / 2.0f) + 0.07f))) {
                kind2 = 4;
            }
            if (kind2 == 0 && !s.getScreenHidden() && inRect(s.getWin(), sA, zA)) {
                kind2 = 1;
            }
        }
        if (kind2 == 3 || kind2 == 6 || kind2 == 8) {
            s.getHitX()[i] = ((this.pt[0] - ox) * t2) + ox;
            s.getHitY()[i] = ((this.pt[1] - oy) * t2) + oy;
            s.getHitZ()[i] = ((this.pt[2] - oz) * t2) + oz;
        } else if (s.getCtlFree()[i]) {
            s.getHitX()[i] = (s.getCtlDir()[i * 3] * 5.0f) + ox;
            s.getHitY()[i] = (s.getCtlDir()[(i * 3) + 1] * 5.0f) + oy;
            s.getHitZ()[i] = (s.getCtlDir()[(i * 3) + 2] * 5.0f) + oz;
        } else {
            s.surfPoint(sA, zA, 0.012f, this.pt);
            s.getHitX()[i] = this.pt[0];
            s.getHitY()[i] = this.pt[1];
            s.getHitZ()[i] = this.pt[2];
        }
        s.getHoverKind()[i] = kind2;
        s.getHoverIdx()[i] = idx2;
        this.ui.getTbHov()[i] = kind2 == 2 ? idx2 : -1;
        this.ui.getKbHov()[i] = kind2 == 3 ? idx2 : -1;
    }

    private final void mousePos(int i, float[] out) {
        Geom g = this.state.getWin();
        float u = RangesKt.coerceIn((this.state.getAx()[i] - (g.getCx() - (g.getW() / 2.0f))) / g.getW(), 0.0f, 1.0f);
        float v = RangesKt.coerceIn(((g.getCz() + (g.getH() / 2.0f)) - this.state.getAz()[i]) / g.getH(), 0.0f, 1.0f);
        out[0] = 1599 * u;
        out[1] = 899 * v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:76:0x0398  */
    public final void interact(int i) {
        boolean pressed = this.state.getPressed()[i];
        boolean rising = pressed && !this.prevPressed[i];
        boolean falling = !pressed && this.prevPressed[i];
        int kind = this.state.getHoverKind()[i];
        int idx = this.state.getHoverIdx()[i];
        if (rising) {
            Log.i("VRRoom", "aperto: mão " + i + ", alvo " + kind + "/" + idx + ", tela " + this.tvApp
                    + (this.tDown[1 - i] ? ", a outra mão está segurando" : "") + (this.tDown[i] ? ", toque preso" : "")
                    + (steamBlocking() ? ", bloqueado pelo Modo SteamVR" : ""));
        }
        if (rising && this.diag != null) {
            this.diag.press(kind != 0);
        }
        if (rising && kind == 7) {
            swapScreens();
            kind = 1;
        }
        if (rising) {
            switch (kind) {
                case 1:
                    if (!this.tDown[i]) {
                        if (this.mouseLaser == -1) {
                            this.mouseLaser = i;
                        }
                        this.drag[i] = 1;
                        mousePos(i, this.tmp);
                        this.lastMx = this.tmp[0];
                        this.lastMy = this.tmp[1];
                        this.tX[i] = this.tmp[0];
                        this.tY[i] = this.tmp[1];
                        this.tDown[i] = true;
                        this.downAt[i] = SystemClock.uptimeMillis();
                        this.downX[i] = this.tX[i];
                        this.downY[i] = this.tY[i];
                        touchEvent(0, i);
                    }
                    break;
                case 2:
                    if (idx >= 0) {
                        toolbarAction(idx);
                    }
                    break;
                case 3:
                    if (idx >= 0) {
                        pressKey(idx);
                    }
                    break;
                case 4:
                    this.drag[i] = 3;
                    rayAngles(i, this.rayTmp);
                    this.dRay0[i][0] = this.rayTmp[0];
                    this.dRay0[i][1] = this.rayTmp[1];
                    this.dOrb0[i][0] = this.state.getScrAz();
                    this.dOrb0[i][1] = this.state.getScrEl();
                    this.dFinger0[i] = this.state.getScrAz();
                    this.dStartAx[i] = this.state.getAx()[i];
                    this.dStartAz[i] = this.state.getAz()[i];
                    this.dOffS0[i] = this.state.getOffS();
                    this.dOffZ0[i] = this.state.getOffZ();
                    break;
                case 5:
                    this.drag[i] = 2;
                    this.dStartW[i] = this.state.getWidth();
                    this.dStartAx[i] = this.state.getAx()[i];
                    this.dSide[i] = idx % 2 == 0 ? -1.0f : 1.0f;
                    break;
                case 6:
                    this.drag[i] = 5;
                    rayAngles(i, this.rayTmp);
                    this.dRay0[i][0] = this.rayTmp[0];
                    this.dRay0[i][1] = this.rayTmp[1];
                    this.dOrb0[i][0] = this.state.getKbAz();
                    this.dOrb0[i][1] = this.state.getKbEl();
                    break;
                case 8:
                    if (idx >= 0) {
                        getRadial().rectPress(idx, this.state.getRectUV()[i * 2]);
                        if (getRadial().rectIsTrack(idx)) {
                            this.drag[i] = 6;
                            this.dSliderIdx[i] = idx;
                        }
                    }
                    break;
            }
        } else if (pressed) {
            switch (this.drag[i]) {
                case 1:
                    mousePos(i, this.tmp);
                    if (SystemClock.uptimeMillis() - this.downAt[i] < this.state.getClickFreezeMs()) {
                        float ddx = this.tmp[0] - this.downX[i];
                        float ddy = this.tmp[1] - this.downY[i];
                        if ((ddx * ddx) + (ddy * ddy) > this.CLICK_MOVE_PX * this.CLICK_MOVE_PX) {
                            this.downAt[i] = 0;
                        }
                    }
                    if (SystemClock.uptimeMillis() - this.downAt[i] >= this.state.getClickFreezeMs()) {
                        if (!(this.tmp[0] == this.tX[i])) {
                            this.lastMx = this.tmp[0];
                            this.lastMy = this.tmp[1];
                            this.tX[i] = this.tmp[0];
                            this.tY[i] = this.tmp[1];
                            touchEvent(1, i);
                        } else if (!(this.tmp[1] == this.tY[i])) {
                            this.lastMx = this.tmp[0];
                            this.lastMy = this.tmp[1];
                            this.tX[i] = this.tmp[0];
                            this.tY[i] = this.tmp[1];
                            touchEvent(1, i);
                        }
                    }
                    break;
                case 2:
                    float oldW = this.state.getWidth();
                    this.state.setWidth(RangesKt.coerceIn(this.dStartW[i] + (this.dSide[i] * 2.0f * (this.state.getAx()[i] - this.dStartAx[i])), 1.2f, 7.5f));
                    if (this.state.getWin2On() && oldW > 0.01f) {
                        float k = this.state.getWidth() / oldW;
                        this.state.setWx2(this.state.getOffS() + ((this.state.getWx2() - this.state.getOffS()) * k));
                        this.state.setWz2(this.state.getOffZ() + ((this.state.getWz2() - this.state.getOffZ()) * k));
                    }
                    break;
                case 3:
                    if (this.state.getWin2On()) {
                        float nS = this.dOffS0[i] + (this.state.getAx()[i] - this.dStartAx[i]);
                        float nZ = this.dOffZ0[i] + (this.state.getAz()[i] - this.dStartAz[i]);
                        VrState vrState = this.state;
                        vrState.setWx2(vrState.getWx2() + (nS - this.state.getOffS()));
                        VrState vrState2 = this.state;
                        vrState2.setWz2(vrState2.getWz2() + (nZ - this.state.getOffZ()));
                        this.state.setOffS(nS);
                        this.state.setOffZ(nZ);
                        this.state.updateGeom();
                    } else if (stickDrives(i)) {
                        float[] ax = this.state.getAx();
                        float[] az = this.state.getAz();
                        this.state.setScrAz(wrap180(this.state.getScrAz() + ScreenDrag.degrees(ax[i] - this.dStartAx[i], this.state.getDistance())));
                        this.state.setScrEl(RangesKt.coerceIn(this.state.getScrEl() + ScreenDrag.degrees(az[i] - this.dStartAz[i], this.state.getDistance()), -60.0f, 60.0f));
                        // A mira fica presa na barra: quem anda é a tela.
                        ax[i] = this.dStartAx[i];
                        az[i] = this.dStartAz[i];
                        this.stickAx[i] = ax[i];
                        this.stickAz[i] = az[i];
                        // Se outra entrada assumir o arraste no meio, ela continua daqui.
                        rayAngles(i, this.dRay0[i]);
                        this.dOrb0[i][0] = this.state.getScrAz();
                        this.dOrb0[i][1] = this.state.getScrEl();
                    } else {
                        rayAngles(i, this.rayTmp);
                        this.state.setScrAz(wrap180(this.dOrb0[i][0] + wrap180(this.rayTmp[0] - this.dRay0[i][0])));
                        this.state.setScrEl(RangesKt.coerceIn(this.dOrb0[i][1] + (this.rayTmp[1] - this.dRay0[i][1]), -60.0f, 60.0f));
                    }
                    break;
                case 5:
                    rayAngles(i, this.rayTmp);
                    this.state.setKbAz(RangesKt.coerceIn(this.dOrb0[i][0] + wrap180(this.rayTmp[0] - this.dRay0[i][0]), -80.0f, 80.0f));
                    this.state.setKbEl(RangesKt.coerceIn(this.dOrb0[i][1] + (this.rayTmp[1] - this.dRay0[i][1]), -45.0f, 45.0f));
                    this.state.updateGeom();
                    break;
                case 6:
                    getRadial().rectDrag(this.dSliderIdx[i], this.state.getRectUV()[i * 2]);
                    break;
            }
        }
        if (falling) {
            if (this.drag[i] == 1 && this.tDown[i]) {
                touchEvent(2, i);
                this.tDown[i] = false;
                this.mouseLaser = this.tDown[1 - i] ? 1 - i : -1;
            }
            if (this.drag[i] == 6) {
                getRadial().rectRelease();
            }
            if (this.drag[i] == 3 && !this.state.getWin2On() && this.fingerCtl && this.fAim.getUsed()[i]
                    && !this.state.getLaserHand()[i] && !stickDrives(i) && !ControllerHub.INSTANCE.hand(i == 0).active()) {
                // O laser do dedo não pode saltar quando a tela volta a ser a referência.
                this.fAim.getYaw()[i] = wrap180(this.fAim.getYaw()[i] + this.dFinger0[i] - this.state.getScrAz());
            }
            if (this.drag[i] == 2 || this.drag[i] == 3 || this.drag[i] == 5) {
                savePrefs();
            }
            this.drag[i] = 0;
        }
        this.prevPressed[i] = pressed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hoverMouse() {
        if (this.mouseLaser != -1 && !this.tDown[this.mouseLaser]) {
            this.mouseLaser = -1;
        }
        if (this.mouseLaser != -1) {
            return;
        }
        int cl = -1;
        for (int i = 0; i < 2; i++) {
            if (this.state.getHoverKind()[i] == 1 && (cl == -1 || this.state.getLastMove()[i] > this.state.getLastMove()[cl])) {
                cl = i;
            }
        }
        if (cl == -1) {
            return;
        }
        mousePos(cl, this.tmp);
        if (this.tmp[0] == this.lastMx) {
            if (this.tmp[1] == this.lastMy) {
                return;
            }
        }
        this.lastMx = this.tmp[0];
        this.lastMy = this.tmp[1];
        sendHover(this.lastMx, this.lastMy);
    }

    public final ScreenSource getScreenSource() {
        return this.screenSource;
    }

    public final void setScreenSource(ScreenSource screenSource) {
        this.screenSource = screenSource;
    }

    private final HomePress homePress = new HomePress();

    /** Verdadeiro = o movimento não deve chegar ao VR Home. */
    private boolean holdHomePress(MotionEvent ev) {
        int action = ev.getActionMasked();
        if (action == MotionEvent.ACTION_DOWN) {
            this.homePress.down(ev.getX(), ev.getY());
            if (this.diag != null) {
                this.diag.homePress();
            }
            return false;
        }
        if (ev.getPointerCount() != 1) {
            this.homePress.end();
            return false;
        }
        boolean holds = this.homePress.holds(ev.getX(), ev.getY());
        if (action == MotionEvent.ACTION_UP) {
            if (holds) {
                ev.setLocation(this.homePress.x(), this.homePress.y());
            }
            this.homePress.end();
            return false;
        }
        return holds && action == MotionEvent.ACTION_MOVE;
    }

    private final TapAssist tapAssist = new TapAssist();
    private final android.os.Handler tapClock = new android.os.Handler(android.os.Looper.getMainLooper());
    private boolean laserTouch;
    private ViewGroup tapTarget;
    private int tapPointer;
    private long tapDownMs;

    private final Runnable tapTick = new Runnable() {
        @Override
        public void run() {
            long now = SystemClock.uptimeMillis();
            int what = tapAssist.tick(now);
            applyTap(what, now);
            if (what == TapAssist.CANCEL) {
                tapClock.postAtTime(this, tapDownMs + TapAssist.CLICK_MS);
            }
        }
    };

    /** Verdadeiro = o evento já foi tratado aqui. O sabre e o PC transmitido precisam do movimento direto. */
    private boolean assistTap(ViewGroup target, MotionEvent ev) {
        int action = ev.getActionMasked();
        long now = SystemClock.uptimeMillis();
        if (action == MotionEvent.ACTION_DOWN) {
            this.tapClock.removeCallbacks(this.tapTick);
            this.tapAssist.release();
            if (this.tvApp != 3 && !(this.tvApp == 2 && this.tvMoon != null && this.tvMoon.getStreaming())) {
                this.tapAssist.down(ev.getX(), ev.getY(), now);
                this.tapTarget = target;
                this.tapPointer = ev.getPointerId(0);
                this.tapDownMs = now;
                this.tapClock.postAtTime(this.tapTick, now + TapAssist.CANCEL_MS);
            }
            return false;
        }
        int what;
        if (ev.getPointerCount() != 1) {
            what = this.tapAssist.release();
        } else if (action == MotionEvent.ACTION_UP) {
            what = this.tapAssist.up(ev.getX(), ev.getY(), now);
        } else {
            what = this.tapAssist.move(ev.getX(), ev.getY(), now);
        }
        return applyTap(what, now);
    }

    /** Verdadeiro = o evento original não deve seguir para a tela. */
    private boolean applyTap(int what, long now) {
        switch (what) {
            case TapAssist.HOLD:
                return true;
            case TapAssist.CANCEL:
                sendTap(MotionEvent.ACTION_CANCEL, now);
                return true;
            case TapAssist.CLICK:
                sendTap(MotionEvent.ACTION_UP, now);
                logTap("clique", now);
                return true;
            case TapAssist.RESTART_CLICK:
                this.downTime = now;
                sendTap(MotionEvent.ACTION_DOWN, now);
                sendTap(MotionEvent.ACTION_UP, now + 40);
                logTap("clique lento", now);
                return true;
            case TapAssist.RESTART:
                this.downTime = now;
                sendTap(MotionEvent.ACTION_DOWN, now);
                logTap("segurar ou arrastar", now);
                return false;
            default:
                return false;
        }
    }

    private void logTap(String result, long now) {
        Log.i("VRRoom", "toque na tela " + this.tvApp + ": " + result + ", " + (now - this.tapDownMs) + " ms, em "
                + Math.round(this.tapAssist.x()) + "," + Math.round(this.tapAssist.y()));
    }

    /** Um evento de um dedo só no ponto em que a pinça começou, com a mesma identidade do original. */
    private void sendTap(int action, long time) {
        if (this.tapTarget == null) {
            return;
        }
        MotionEvent.PointerProperties props = new MotionEvent.PointerProperties();
        props.id = this.tapPointer;
        props.toolType = MotionEvent.TOOL_TYPE_FINGER;
        MotionEvent.PointerCoords coords = new MotionEvent.PointerCoords();
        coords.x = this.tapAssist.x();
        coords.y = this.tapAssist.y();
        coords.pressure = 1.0f;
        coords.size = 1.0f;
        MotionEvent e = MotionEvent.obtain(this.downTime, time, action, 1, new MotionEvent.PointerProperties[]{props}, new MotionEvent.PointerCoords[]{coords}, 0, 0, 1.0f, 1.0f, 0, 0, 4098, 0);
        this.tapTarget.dispatchTouchEvent(e);
        e.recycle();
    }

    private final void touchTarget(MotionEvent ev) {
        if (steamBlocking()) {
            return;
        }
        ScreenSource src = this.screenSource;
        if (src != null) {
            src.touch(ev);
            return;
        }
        ViewGroup viewGroup = this.tvBox;
        if (viewGroup == null) {
            viewGroup = this.web;
        }
        ViewGroup viewGroup2 = viewGroup;
        if (viewGroup2 != null) {
            if (this.tvApp == 0 && holdHomePress(ev)) {
                return;
            }
            if (this.tvApp != 0 && this.laserTouch && assistTap(viewGroup2, ev)) {
                return;
            }
            viewGroup2.dispatchTouchEvent(ev);
        }
    }

    private final void touchEvent(int kind, int i) {
        long now = SystemClock.uptimeMillis();
        int i2 = 2;
        int[] ids = new int[2];
        int n = 0;
        int idx = 0;
        for (int k = 0; k < 2; k++) {
            if (this.tDown[k] || (kind == 2 && k == i)) {
                if (k == i) {
                    idx = n;
                }
                ids[n] = k;
                n++;
            }
        }
        if (n == 0) {
            return;
        }
        switch (kind) {
            case 0:
                i2 = n == 1 ? 0 : (idx << 8) | 5;
                break;
            case 2:
                i2 = n == 1 ? 1 : (idx << 8) | 6;
                break;
        }
        int action = i2;
        if (action == 0) {
            this.downTime = now;
        }
        MotionEvent.PointerProperties[] props = new MotionEvent.PointerProperties[n];
        for (int i3 = 0; i3 < n; i3++) {
            MotionEvent.PointerProperties $this$touchEvent_u24lambda_u24209 = new MotionEvent.PointerProperties();
            $this$touchEvent_u24lambda_u24209.id = ids[i3];
            $this$touchEvent_u24lambda_u24209.toolType = 1;
            Unit unit = Unit.INSTANCE;
            props[i3] = $this$touchEvent_u24lambda_u24209;
        }
        MotionEvent.PointerCoords[] coords = new MotionEvent.PointerCoords[n];
        for (int i4 = 0; i4 < n; i4++) {
            MotionEvent.PointerCoords $this$touchEvent_u24lambda_u24210 = new MotionEvent.PointerCoords();
            $this$touchEvent_u24lambda_u24210.x = this.tX[ids[i4]];
            $this$touchEvent_u24lambda_u24210.y = this.tY[ids[i4]];
            $this$touchEvent_u24lambda_u24210.pressure = 1.0f;
            $this$touchEvent_u24lambda_u24210.size = 1.0f;
            Unit unit2 = Unit.INSTANCE;
            coords[i4] = $this$touchEvent_u24lambda_u24210;
        }
        MotionEvent ev = MotionEvent.obtain(this.downTime, now, action, n, props, coords, 0, 0, 1.0f, 1.0f, 0, 0, 4098, 0);
        Intrinsics.checkNotNull(ev);
        this.laserTouch = true;
        touchTarget(ev);
        this.laserTouch = false;
        ev.recycle();
    }

    private final boolean touchAny() {
        return this.tDown[0] || this.tDown[1];
    }

    private final void releaseTouches() {
        for (int k = 0; k < 2; k++) {
            if (this.tDown[k]) {
                touchEvent(2, k);
                this.tDown[k] = false;
            }
        }
        this.mouseLaser = -1;
    }

    private final void forwardFullscreenTouch(MotionEvent ev) {
        GLSurfaceView gLSurfaceView = this.glView;
        GLSurfaceView gLSurfaceView2 = null;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
            gLSurfaceView = null;
        }
        float w = gLSurfaceView.getWidth();
        GLSurfaceView gLSurfaceView3 = this.glView;
        if (gLSurfaceView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glView");
        } else {
            gLSurfaceView2 = gLSurfaceView3;
        }
        float h = gLSurfaceView2.getHeight();
        if (w <= 0.0f || h <= 0.0f) {
            return;
        }
        float sx = 1.0f;
        float sy = 1.0f;
        if (!this.state.getFsFill()) {
            float sa = w / h;
            float ta = 1600.0f / 900.0f;
            if (sa > ta) {
                sx = ta / sa;
            } else {
                sy = sa / ta;
            }
        }
        Matrix m = new Matrix();
        m.postScale(1600.0f / (w * sx), 900.0f / (h * sy));
        m.postTranslate((0.5f - (0.5f / sx)) * 1600.0f, (0.5f - (0.5f / sy)) * 900.0f);
        MotionEvent c = MotionEvent.obtain(ev);
        c.transform(m);
        c.setSource(4098);
        Intrinsics.checkNotNull(c);
        touchTarget(c);
        c.recycle();
    }

    private final void sendHover(float x, float y) {
        ViewGroup viewGroup = this.tvBox;
        if (viewGroup == null && (viewGroup = this.web) == null) {
            return;
        }
        ViewGroup w = viewGroup;
        long now = SystemClock.uptimeMillis();
        MotionEvent ev = MotionEvent.obtain(now, now, 7, x, y, 0);
        ev.setSource(8194);
        w.dispatchGenericMotionEvent(ev);
        ev.recycle();
    }

    private final void sendScroll(float x, float y, float v) {
        ViewGroup viewGroup = this.tvBox;
        if (viewGroup == null && (viewGroup = this.web) == null) {
            return;
        }
        ViewGroup w = viewGroup;
        long now = SystemClock.uptimeMillis();
        MotionEvent.PointerProperties $this$sendScroll_u24lambda_u24211 = new MotionEvent.PointerProperties();
        $this$sendScroll_u24lambda_u24211.id = 0;
        $this$sendScroll_u24lambda_u24211.toolType = 3;
        MotionEvent.PointerCoords $this$sendScroll_u24lambda_u24212 = new MotionEvent.PointerCoords();
        $this$sendScroll_u24lambda_u24212.x = x;
        $this$sendScroll_u24lambda_u24212.y = y;
        $this$sendScroll_u24lambda_u24212.setAxisValue(9, v);
        MotionEvent ev = MotionEvent.obtain(now, now, 8, 1, new MotionEvent.PointerProperties[]{$this$sendScroll_u24lambda_u24211}, new MotionEvent.PointerCoords[]{$this$sendScroll_u24lambda_u24212}, 0, 0, 1.0f, 1.0f, 0, 0, 8194, 0);
        w.dispatchGenericMotionEvent(ev);
        ev.recycle();
    }

    private final void scrollPage(boolean up) {
        float x = this.lastMx < 0.0f ? 800.0f : this.lastMx;
        float y = this.lastMy < 0.0f ? 450.0f : this.lastMy;
        sendScroll(x, y, up ? 2.0f : -2.0f);
    }

    private final void webDispatchKey(KeyEvent e) {
        WebView webView = this.web;
        if (webView != null) {
            webView.dispatchKeyEvent(e);
        }
    }

    private final void webKey(int code) {
        long t = SystemClock.uptimeMillis();
        webDispatchKey(new KeyEvent(t, t, 0, code, 0));
        webDispatchKey(new KeyEvent(t, t, 1, code, 0));
    }

    private final void webChar(char c) {
        InputConnection inputConnectionOnCreateInputConnection;
        KeyEvent[] evs = getKcm().getEvents(new char[]{c});
        if (evs != null) {
            for (KeyEvent e : evs) {
                Intrinsics.checkNotNull(e);
                webDispatchKey(e);
            }
            return;
        }
        WebView webView = this.web;
        if (webView == null || (inputConnectionOnCreateInputConnection = webView.onCreateInputConnection(new EditorInfo())) == null) {
            return;
        }
        inputConnectionOnCreateInputConnection.commitText(String.valueOf(c), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showKeyboard(boolean on) {
        if (on && !this.state.getKbVisible()) {
            this.state.setKbAz(0.0f);
            this.state.setKbEl(0.0f);
        }
        this.state.setKbVisible(on);
        this.ui.setKbOn(on);
        if (on && this.ui.getKbFocus() < 0) {
            this.ui.setKbFocus(this.ui.defaultFocus());
        }
        if (!on) {
            this.voice.cancel();
            this.voiceLen = 0;
            this.kbTargetUrl = false;
        }
    }

    private final boolean moonLive() {
        MoonlightPane moonlightPane = this.tvMoon;
        return (moonlightPane != null && moonlightPane.isLive()) && !this.kbTargetUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean appLive() {
        if (this.tvApp != 4) {
            return false;
        }
        AppLauncher appLauncher = this.appLauncher;
        return (!(appLauncher != null && appLauncher.getRootActive()) || this.kbTargetUrl || moonLive()) ? false : true;
    }

    private final void appKey(int code) {
        AppLauncher appLauncher = this.appLauncher;
        if (appLauncher != null) {
            appLauncher.sendKey(code);
        }
    }

    private boolean voiceKey;
    private boolean voiceOnly;
    private boolean voiceAskOnly;
    private Switch voiceSwitch;
    private Switch voiceOnlySwitch;
    /** Letras da última frase ditada, para o "apagar". */
    private int voiceLen;
    /** Onde o texto entraria quando a escuta começou. */
    private String voiceTarget = "";
    private final VoiceTyping voice = new VoiceTyping(this, new VoiceTyping.Host() {
        @Override
        public void voiceState(boolean listening) {
            VrRoomActivity.this.ui.setVoiceOn(listening);
        }

        @Override
        public void voiceText(String text) {
            VrRoomActivity.this.typeVoice(text);
        }

        @Override
        public void voiceError(String message) {
            VrRoomActivity.this.toast(message);
        }
    });

    private void setVoice(boolean only, boolean on) {
        if (on && !VoiceTyping.available(this)) {
            toast("Este celular não tem um serviço de voz ativo.");
            on = false;
        } else if (on && !VoiceTyping.allowed(this)) {
            // A opção só liga depois da resposta, em onRequestPermissionsResult.
            this.voiceAskOnly = only;
            requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 79);
            on = false;
        }
        if (!on) {
            this.voice.cancel();
        }
        if (only) {
            this.voiceOnly = on;
        } else {
            this.voiceKey = on;
        }
        this.ui.setVoice(this.voiceKey, this.voiceOnly);
        Switch sw = only ? this.voiceOnlySwitch : this.voiceSwitch;
        if (sw != null && sw.isChecked() != on) {
            sw.setChecked(on);
        }
        savePrefs();
    }

    private String typingTarget() {
        return this.kbTargetUrl ? "url" : moonLive() ? "moonlight" : "app" + this.tvApp;
    }

    private void toggleVoice() {
        if (!typingTarget().equals(this.voiceTarget)) {
            this.voiceTarget = typingTarget();
            this.voiceLen = 0;
        }
        this.voice.toggle();
    }

    private void typeVoice(String said) {
        // Trocou de lugar enquanto falava: digitar agora mandaria a frase para o lugar errado.
        if (!this.state.getKbVisible() || !typingTarget().equals(this.voiceTarget)) {
            return;
        }
        int command = this.voiceOnly ? VoiceText.command(said) : VoiceText.TYPE;
        if (command == VoiceText.ENTER) {
            this.voiceLen = 0;
            enterKey();
            return;
        }
        if (command == VoiceText.ERASE) {
            for (int i = Math.max(this.voiceLen, 1); i > 0; i--) {
                backspace();
            }
            this.voiceLen = 0;
            return;
        }
        String text = VoiceText.join(said, this.kbTargetUrl, this.urlText);
        this.voiceLen = this.kbTargetUrl ? text.length() : text.codePointCount(0, text.length());
        if (this.voiceTarget.startsWith("app") && !appLive()) {
            // Letra por letra, as acentuadas passam na frente das outras: a frase vai inteira.
            WebView webView = this.web;
            InputConnection field = webView == null ? null : webView.onCreateInputConnection(new EditorInfo());
            if (field != null) {
                field.commitText(text, 1);
                return;
            }
        }
        for (int i = 0; i < text.length(); ) {
            int n = Character.charCount(text.codePointAt(i));
            typeText(text.substring(i, i + n));
            i += n;
        }
    }

    private final void typeText(String s) {
        if (this.kbTargetUrl) {
            this.urlText.append(s);
            return;
        }
        if (moonLive()) {
            MoonlightPane moonlightPane = this.tvMoon;
            if (moonlightPane != null) {
                moonlightPane.sendText(s);
                return;
            }
            return;
        }
        if (appLive()) {
            AppLauncher appLauncher = this.appLauncher;
            if (appLauncher != null) {
                appLauncher.sendText(s);
                return;
            }
            return;
        }
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char ch = s.charAt(i);
            webChar(ch);
        }
    }

    private final void backspace() {
        if (this.kbTargetUrl) {
            if (this.urlText.length() > 0) {
                this.urlText.deleteCharAt(this.urlText.length() - 1);
            }
        } else {
            if (moonLive()) {
                MoonlightPane moonlightPane = this.tvMoon;
                if (moonlightPane != null) {
                    MoonlightPane.sendVk$default(moonlightPane, 8, false, 2, null);
                    return;
                }
                return;
            }
            if (appLive()) {
                appKey(67);
            } else {
                webKey(67);
            }
        }
    }

    private final void enterKey() {
        if (this.kbTargetUrl) {
            String string = this.urlText.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            go(string);
            showKeyboard(false);
            return;
        }
        if (moonLive()) {
            MoonlightPane moonlightPane = this.tvMoon;
            if (moonlightPane != null) {
                MoonlightPane.sendVk$default(moonlightPane, 13, false, 2, null);
                return;
            }
            return;
        }
        if (appLive()) {
            appKey(66);
        } else {
            webKey(66);
        }
    }

    private final void startImeWatch() {
        if (this.imeWatching) {
            return;
        }
        this.imeWatching = true;
        this.imeWas = false;
        this.imeHandler.postDelayed(this.imeWatch, 600L);
    }

    private final void stopImeWatch() {
        this.imeWatching = false;
        this.imeHandler.removeCallbacks(this.imeWatch);
    }

    private final void pressKey(int idx) {
        Key key = this.ui.getKeys().get(idx);
        Intrinsics.checkNotNullExpressionValue(key, "get(...)");
        Key k = key;
        this.ui.setKbFlash(idx);
        this.flashUntil = SystemClock.uptimeMillis() + ((long) 130);
        switch (k.getType()) {
            case 0:
                typeText(this.ui.getShift() ? k.getUpper() : k.getLower());
                this.ui.setShift(false);
                break;
            case 1:
                backspace();
                break;
            case 2:
                enterKey();
                break;
            case 3:
                this.ui.setShift(!this.ui.getShift());
                break;
            case 4:
                typeText(" ");
                break;
            case 5:
                showKeyboard(false);
                break;
            case 6:
                typeText(".com");
                break;
            case 8:
                toggleVoice();
                break;
            case 7:
                if (moonLive()) {
                    MoonlightPane moonlightPane = this.tvMoon;
                    if (moonlightPane != null) {
                        MoonlightPane.sendVk$default(moonlightPane, k.getVk(), false, 2, null);
                    }
                    break;
                } else if (appLive()) {
                    switch (k.getVk()) {
                        case 9:
                            appKey(61);
                            break;
                        case 27:
                            appKey(111);
                            break;
                        case 91 /* 91 */:
                            appKey(117);
                            break;
                        default:
                            appKey((k.getVk() - 112) + 131);
                            break;
                    }
                } else {
                    switch (k.getVk()) {
                        case 9:
                            webKey(61);
                            break;
                        case 27:
                            webKey(111);
                            break;
                        case 91 /* 91 */:
                            webKey(117);
                            break;
                        default:
                            webKey((k.getVk() - 112) + 131);
                            break;
                    }
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDpad(int dx, int dy) {
        this.ui.setKbFocus(this.ui.navigate(this.ui.getKbFocus(), dx, dy));
    }

    private final void setScreenHidden(boolean h) {
        this.state.setScreenHidden(h);
        this.ui.setScreenHidden(h);
        this.ui.setMenu(this.ui.getMenuOpen());
    }

    private final void toolbarAction(int id) {
        if (id == 0 && this.customView != null) {
            exitWebFullscreen();
            return;
        }
        this.ui.setTbFlash(id);
        this.tbFlashUntil = SystemClock.uptimeMillis() + ((long) 130);
        switch (id) {
            case 0:
                if (this.tvApp == 1) {
                    WebView it = this.web;
                    if (it != null && it.canGoBack()) {
                        it.goBack();
                    }
                } else if (this.tvApp != 0) {
                    showTv(0);
                }
                break;
            case 1:
                WebView it2 = this.web;
                if (it2 != null && it2.canGoForward()) {
                    it2.goForward();
                }
                break;
            case 2:
                WebView webView = this.web;
                if (webView != null) {
                    webView.reload();
                }
                break;
            case 3:
                if (this.tvApp != 1) {
                    showTv(1);
                }
                WebView webView2 = this.web;
                if (webView2 != null) {
                    webView2.loadUrl(this.homeUrl);
                }
                break;
            case 4:
                this.urlText.setLength(0);
                this.kbTargetUrl = true;
                showKeyboard(true);
                this.kbTargetUrl = true;
                break;
            case 5:
                stepScale(1);
                break;
            case 6:
                stepScale(-1);
                break;
            case 7:
                if (!this.state.getKbVisible()) {
                    this.kbTargetUrl = false;
                    showKeyboard(true);
                } else {
                    showKeyboard(false);
                }
                break;
            case 8:
                this.state.setCurved(!this.state.getCurved());
                break;
            case 9:
                if (!this.state.getSixDof() && !new Prefs(this).getDev6dof()) {
                    toast("6DoF está DESATIVADO. Libere em Configurações › Desenvolvedor (experimental).");
                    return;
                }
                this.state.setSixDof(!this.state.getSixDof());
                if (this.state.getSixDof()) {
                    startAr();
                } else if (!this.state.getHandsOn() && !this.state.getPassthrough()) {
                    stopAr();
                    this.state.setArState(0);
                }
                break;
            case 10:
                this.state.setHandsOn(!this.state.getHandsOn());
                stopAr();
                startAr();
                break;
            case 11:
                this.state.setHandLasers(!this.state.getHandLasers());
                break;
            case 12:
                this.state.setTwoHands(!this.state.getTwoHands());
                HandTracker handTracker = this.tracker;
                if (handTracker != null) {
                    handTracker.setWantHands(this.state.getTwoHands() ? 2 : 1);
                }
                break;
            case 13:
                this.state.setLite(!this.state.getLite());
                applyLite();
                break;
            case 14:
                toggleSeeThrough();
                break;
            case 15:
                this.state.setRecenter(true);
                HeadExtras headExtras = this.extras;
                if (headExtras != null) {
                    headExtras.recenter();
                }
                break;
            case 16:
                exitVr();
                break;
            case 17:
                setScreenHidden(false);
                showTv(0);
                break;
            case 18:
                this.ui.setMenu(!this.ui.getMenuOpen());
                break;
            case 19:
                setScreenHidden(!this.state.getScreenHidden());
                break;
            case 20:
                this.ui.setMenu(false);
                break;
            case 21:
                this.ui.openAdjPage(true);
                break;
            case 22:
                if (!this.ui.getS2Page()) {
                    this.ui.openAdjPage(false);
                } else {
                    this.ui.openAdjPage(true);
                }
                break;
            case 23:
                this.state.setScreenAlpha(RangesKt.coerceAtLeast(this.state.getScreenAlpha() - 0.15f, 0.25f));
                savePrefs();
                break;
            case 24:
                this.state.setScreenAlpha(RangesKt.coerceAtMost(this.state.getScreenAlpha() + 0.15f, 1.0f));
                savePrefs();
                break;
            case 25:
                this.state.setBgBright(RangesKt.coerceAtLeast(this.state.getBgBright() - 0.2f, 0.0f));
                savePrefs();
                break;
            case 26:
                this.state.setBgBright(RangesKt.coerceAtMost(this.state.getBgBright() + 0.2f, 1.0f));
                savePrefs();
                break;
            case 27:
                this.ui.openS2Page(true);
                break;
            case 28:
                toggleScreen2();
                break;
            case 29:
                VrState vrState = this.state;
                vrState.setWx2(vrState.getWx2() - 0.25f);
                this.state.updateGeom();
                break;
            case 30:
                VrState vrState2 = this.state;
                vrState2.setWx2(vrState2.getWx2() + 0.25f);
                this.state.updateGeom();
                break;
            case 31:
                VrState vrState3 = this.state;
                vrState3.setWz2(vrState3.getWz2() + 0.2f);
                this.state.updateGeom();
                break;
            case 32:
                VrState vrState4 = this.state;
                vrState4.setWz2(vrState4.getWz2() - 0.2f);
                this.state.updateGeom();
                break;
            case 33:
                this.state.setWidth2(RangesKt.coerceAtMost(this.state.getWidth2() * 1.12f, 6.0f));
                this.state.updateGeom();
                break;
            case 34:
                this.state.setWidth2(RangesKt.coerceAtLeast(this.state.getWidth2() / 1.12f, 1.0f));
                this.state.updateGeom();
                break;
            case 35:
                if (!getRadial().isBrightOpen()) {
                    getRadial().openBrightness();
                } else {
                    getRadial().closeRect();
                }
                break;
            case 36:
                MoonlightPane moonlightPane = this.tvMoon;
                if (moonlightPane != null) {
                    moonlightPane.endSession();
                }
                break;
        }
        switch (id) {
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                savePrefs();
                break;
        }
    }

    private final void padButton(PadBtn b, boolean down, boolean first) {
        WebView webView;
        boolean kb = this.state.getKbVisible();
        switch (WhenMappings.$EnumSwitchMapping$0[b.ordinal()]) {
            case 1:
                if (first && kb) {
                    if (this.ui.getKbFocus() < 0) {
                        enterKey();
                    } else {
                        pressKey(this.ui.getKbFocus());
                    }
                    break;
                }
                break;
            case 2:
                if (kb) {
                    if (down) {
                        backspace();
                    }
                    break;
                } else if (first && (webView = this.web) != null) {
                    webView.reload();
                    break;
                }
                break;
            case 3:
                if (first) {
                    if (!kb) {
                        this.state.setRecenter(true);
                    } else {
                        typeText(" ");
                    }
                }
                break;
            case 4:
                if (first) {
                    if (kb) {
                        showKeyboard(false);
                        break;
                    } else {
                        WebView it = this.web;
                        if (it != null && it.canGoBack()) {
                            it.goBack();
                            break;
                        }
                    }
                }
                break;
            case 5:
                if (first && kb) {
                    enterKey();
                    break;
                }
                break;
            case 6:
                if (first) {
                    if (!kb) {
                        exitVr();
                    } else {
                        showKeyboard(false);
                    }
                }
                break;
            case 7:
                if (down) {
                    scrollPage(true);
                }
                break;
            case 8:
                if (down) {
                    scrollPage(false);
                }
                break;
            case 9:
                if (first) {
                    toolbarAction(7);
                }
                break;
        }
    }

    /** Tempo sem usar o analógico nem o gatilho até a mão daquele lado voltar a mandar no laser. */
    private static final long STICK_KEEP_MS = 6000L;
    private final float[] stickDx = new float[2];
    private final float[] stickDz = new float[2];
    private final float[] stickAx = new float[2];
    private final float[] stickAz = new float[2];
    private final long[] stickUsedMs = new long[2];
    private boolean stickTold;

    /** Mira que anda aos poucos sobre a tela. As outras entradas trazem um raio próprio, fixo na sala. */
    private boolean stickDrives(int i) {
        if (this.state.getLaserHand()[i] || i == MOTION_HAND && (this.motionHave || this.gazeOn) || ControllerHub.INSTANCE.hand(i == 0).active()) {
            return false;
        }
        return this.state.padAim[i] || !(this.fingerCtl && this.fAim.getUsed()[i]);
    }

    /** Durante o arraste o dedo aponta a partir de onde a tela estava; senão a tela o levaria junto. */
    private float fingerFrame(int i) {
        return this.drag[i] == 3 && !this.state.getWin2On() ? this.dFinger0[i] : this.state.getScrAz();
    }

    private final float[] dFinger0 = new float[2];

    /** Move as miras e guarda quanto cada analógico andou neste quadro. */
    private void moveSticks(float dt) {
        float[] ax = this.state.getAx();
        float[] az = this.state.getAz();
        for (int i = 0; i < 2; i++) {
            this.stickDx[i] = ax[i];
            this.stickDz[i] = az[i];
        }
        this.state.moveAim(dt);
        for (int i = 0; i < 2; i++) {
            this.stickDx[i] = ax[i] - this.stickDx[i];
            this.stickDz[i] = az[i] - this.stickDz[i];
        }
    }

    /**
     * Cada analógico com o seu laser e cada gatilho com o seu clique. Segurando o controle, as mãos aparecem
     * para a câmera: enquanto ele está em uso, elas não podem puxar a mira nem clicar.
     */
    private void updateStickLasers(long now) {
        VrState s = this.state;
        s.padAim[0] = false;
        s.padAim[1] = false;
        if (GamepadMap.INSTANCE.getPointer() == 0 || this.padMode || s.getFullscreen()) {
            this.stickUsedMs[0] = 0L;
            this.stickUsedMs[1] = 0L;
            return;
        }
        boolean center = false;
        if (!this.motionHave && this.motionRecenter && !s.getRecenter()) {
            this.motionRecenter = false;
            float[] g = s.getGaze();
            center = s.intersectSurface(s.getHeadX(), s.getHeadY(), s.getHeadZ(), g[0], g[1], g[2], this.hubHit);
        }
        for (int i = 0; i < 2; i++) {
            if (i == MOTION_HAND && this.motionHave) {
                s.padAim[i] = !s.getLaserHand()[i];
            }
            if (i == MOTION_HAND && this.motionHave || ControllerHub.INSTANCE.hand(i == 0).active()) {
                this.stickUsedMs[i] = 0L;
                continue;
            }
            float trigger = i == 0 ? s.getL2() : s.getR2();
            boolean kept = this.stickUsedMs[i] != 0 && now - this.stickUsedMs[i] < STICK_KEEP_MS;
            if (center) {
                // Lado a lado, para um laser não esconder o outro.
                this.stickAx[i] = this.hubHit[0] + (i == 0 ? -0.15f : 0.15f);
                this.stickAz[i] = this.hubHit[1];
            } else if (!kept) {
                // Sem mão no comando, o deslocamento deste quadro já está somado.
                boolean own = s.getLaserHand()[i];
                this.stickAx[i] = s.getAx()[i] - (own ? 0.0f : this.stickDx[i]);
                this.stickAz[i] = s.getAz()[i] - (own ? 0.0f : this.stickDz[i]);
            }
            if (center || trigger > 0.1f || this.stickDx[i] != 0.0f || this.stickDz[i] != 0.0f) {
                this.stickUsedMs[i] = now;
                kept = true;
            }
            if (!kept) {
                continue;
            }
            if (!center) {
                this.stickAx[i] = RangesKt.coerceIn(this.stickAx[i] + this.stickDx[i], -7.0f, 7.0f);
                this.stickAz[i] = RangesKt.coerceIn(this.stickAz[i] + this.stickDz[i], -3.0f, 3.6f);
            }
            s.getAx()[i] = this.stickAx[i];
            s.getAz()[i] = this.stickAz[i];
            s.getLastMove()[i] = this.stickUsedMs[i];
            s.getLaserHand()[i] = false;
            s.getBallOn()[i] = false;
            float x = s.getHeadX() + this.body.x(i == 0 ? -0.28f : 0.28f, 0.45f);
            float y = s.getHeadY() + this.body.y(i == 0 ? -0.28f : 0.28f, 0.45f);
            float z = s.getHeadZ() - 0.4f;
            s.getLox()[i] = x;
            s.getLoy()[i] = y;
            s.getLoz()[i] = z;
            s.getRox()[i] = x;
            s.getRoy()[i] = y;
            s.getRoz()[i] = z;
            s.getPressed()[i] = trigger > 0.5f;
            s.padAim[i] = true;
        }
        if (!this.stickTold && GamepadMap.INSTANCE.getPointer() == 1 && gamepadConnected()) {
            this.stickTold = true;
            vrNotice("Apontar com o controle", "Cada analógico move um laser. L2 e R2 clicam. OPTIONS (Start) traz os lasers para onde você olha.", 5000L);
        }
    }

    private final int[] gestureAction = new int[HandGesture.COUNT];
    private final HandGesture[] gestures = {new HandGesture(), new HandGesture()};
    private final float[] gesturePts = new float[63];

    private void addGestureCard(LinearLayout box) {
        TextView about = new TextView(this);
        about.setTextColor(-1);
        about.setTextSize(14.0f);
        about.setPadding(0, dp(12), 0, dp(4));
        about.setText("Gestos das mãos: faça a pose com a mão em pé e segure por quase 1 segundo. Não valem no StormSaber, na tela cheia nem no Modo PC.");
        box.addView(about);
        for (int g = 0; g < HandGesture.COUNT; g++) {
            final int gesture = g;
            final Ui.ChoiceBox[] choice = new Ui.ChoiceBox[1];
            choice[0] = new Ui.ChoiceBox(this, HandGesture.NAMES[g], HandGesture.ACTIONS[this.gestureAction[g]], () -> {
                ArrayList<Ui.Opt> opts = new ArrayList<>();
                for (String name : HandGesture.ACTIONS) {
                    opts.add(new Ui.Opt(name, "", true));
                }
                Ui.INSTANCE.pickCard(this, HandGesture.NAMES[gesture], "O que este gesto faz na Sala VR.", opts, this.gestureAction[gesture], i -> {
                    this.gestureAction[gesture] = i;
                    getSharedPreferences("vrroom", 0).edit().putInt("gesture" + gesture, i).apply();
                    choice[0].setValue(HandGesture.ACTIONS[i]);
                    return Unit.INSTANCE;
                });
                return Unit.INSTANCE;
            });
            box.addView(choice[0]);
        }
    }

    private void updateGestures(long now) {
        VrState s = this.state;
        boolean blocked = !s.getHandsOn() || s.getGesturesOff() || s.handsRest || s.getFullscreen() || s.getPcMode() || this.tvApp == 3
                || this.drag[0] != 0 || this.drag[1] != 0;
        HandTracker tr = this.tracker;
        for (int i = 0; i < 2; i++) {
            boolean seen = false;
            boolean cut = s.edgeHands && tr != null && tr.isPartial(i);
            if (!blocked) {
                synchronized (s.getHandLock()) {
                    seen = s.getHandValid()[i] && !s.getHandPinch()[i] && !cut;
                    if (seen) {
                        System.arraycopy(s.getHandPts()[i], 0, this.gesturePts, 0, this.gesturePts.length);
                    }
                }
            }
            int pose = seen ? HandGesture.classify(this.gesturePts) : HandGesture.NONE;
            if (pose != HandGesture.NONE && this.gestureAction[pose] == HandGesture.DO_NOTHING) {
                pose = HandGesture.NONE;
            }
            int done = this.gestures[i].tick(pose, now);
            if (done != HandGesture.NONE) {
                runGesture(done, i);
            }
        }
    }

    /** Faz o que foi escolhido para o botão; false deixa valer a função de fábrica. */
    private boolean padKey(int code, boolean down, boolean first) {
        int b = PadKeys.button(code);
        if (b < 0) {
            return false;
        }
        int bit = 1 << b;
        if (!down && ((this.clickL | this.clickR) & bit) != 0) {
            this.clickL &= ~bit;
            this.clickR &= ~bit;
            updateTriggers();
            return true;
        }
        int action = GamepadMap.INSTANCE.getButtonAction(b);
        if (!PadKeys.applies(b, action, this.state.getKbVisible())) {
            return false;
        }
        if (action == PadKeys.SCROLL_UP || action == PadKeys.SCROLL_DOWN) {
            if (down) {
                scrollPage(action == PadKeys.SCROLL_UP);
            }
            return true;
        }
        if (!first) {
            return true;
        }
        Log.i("VRRoom", "botão " + b + " = " + PadKeys.ACTIONS[action]);
        switch (action) {
            case PadKeys.RECENTER:
                runAction(HandGesture.RECENTER);
                break;
            case PadKeys.SEE_THROUGH:
                runAction(HandGesture.SEE_THROUGH);
                break;
            case PadKeys.HOME:
                runAction(HandGesture.HOME);
                break;
            case PadKeys.BACK:
                runAction(HandGesture.BACK);
                break;
            case PadKeys.KEYBOARD:
                runAction(HandGesture.KEYBOARD);
                break;
            case PadKeys.RELOAD:
                toolbarAction(2);
                break;
            case PadKeys.CLICK_LEFT:
                this.clickL |= bit;
                updateTriggers();
                break;
            case PadKeys.CLICK_RIGHT:
                this.clickR |= bit;
                updateTriggers();
                break;
            case PadKeys.VOICE:
                if (!VoiceTyping.available(this) || !VoiceTyping.allowed(this)) {
                    vrNotice("Voz desligada", "Ligue uma das opções de voz no painel da Sala VR, em Imagem do headset.", 4000L);
                    break;
                }
                if (!this.state.getKbVisible()) {
                    runAction(HandGesture.KEYBOARD);
                }
                toggleVoice();
                break;
            default:
                break;
        }
        return true;
    }

    private void runGesture(int gesture, int hand) {
        int action = this.gestureAction[gesture];
        Log.i("VRRoom", "gesto: mão " + hand + ", " + HandGesture.NAMES[gesture] + " = " + HandGesture.ACTIONS[action]);
        if (runAction(action)) {
            buzz(40);
            vrNotice(HandGesture.NAMES[gesture], HandGesture.ACTIONS[action], 1500L);
        }
    }

    /** Ações que gestos e botões têm em comum; false se não deu para fazer. */
    private boolean runAction(int action) {
        switch (action) {
            case HandGesture.RECENTER:
                this.state.setRecenter(true);
                if (this.extras != null) {
                    this.extras.recenter();
                }
                break;
            case HandGesture.SEE_THROUGH:
                if (!toggleSeeThrough()) {
                    return false;
                }
                break;
            case HandGesture.HOME:
                if (this.tvApp != 0) {
                    showTv(0);
                }
                break;
            case HandGesture.BACK:
                toolbarAction(0);
                break;
            case HandGesture.KEYBOARD:
                toolbarAction(7);
                break;
            default:
                return false;
        }
        return true;
    }

    private final PadRest padRest = new PadRest();
    private android.widget.CompoundButton padRestSwitch;

    private void updatePadRest(long now) {
        VrState s = this.state;
        boolean busy = s.getLx() != 0.0f || s.getLy() != 0.0f || s.getRx() != 0.0f || s.getRy() != 0.0f || s.getL2() > 0.1f || s.getR2() > 0.1f
                || this.padMode && this.padBtns != 0 || Math.abs(this.hatX) + Math.abs(this.hatY) > 0.5f
                || this.motionHave && this.padMotion.aim.still() < 1.0f;
        s.handsNeeded = s.getPcMode() || this.tvApp == 3 && this.saberHandsOn;
        boolean rest = this.padRest.tick(s.padRest && s.getHandsOn(), busy, s.handsNeeded, now);
        if (rest != s.handsRest) {
            s.handsRest = rest;
            Log.i("VRRoom", rest ? "mãos: descansando, controle em uso" : "mãos: de volta");
        }
    }

    private static final int MOTION_HAND = 1;
    private final com.stormvr.app.PadMotion padMotion = new com.stormvr.app.PadMotion();
    private volatile boolean motionRecenter;
    private boolean motionHave;
    private boolean motionInit;
    private float motionYaw;
    private float motionPitch;
    private long motionLastMs;
    private long motionReadyMs;
    private long motionLogMs;

    private final BodyFrame body = new BodyFrame();

    /** O jogo desenha os sabres em relação à tela, e as direções chegam em relação à sala. */
    private void aimSaber(StormSaberPane pane, int i, float dx, float dy, float dz) {
        float az = this.state.getScrAz();
        pane.setSaber(i, BodyFrame.screenX(dx, dy, az), BodyFrame.screenY(dx, dy, az), dz, true);
    }

    private void stopPadMotion() {
        this.stickTold = this.vrMode && this.stickTold;
        this.padMotion.stop();
        this.motionHave = false;
        this.motionInit = false;
        this.state.getCtlFree()[MOTION_HAND] = false;
    }

    /** Laser direito guiado pelos sensores do gamepad. Um controle próprio do WaterVR tem preferência. */
    private void updatePadMotion(long now) {
        if (!GamepadMap.INSTANCE.motionOn() || this.padMode || ControllerHub.INSTANCE.hand(false).active()) {
            if (this.motionHave) {
                stopPadMotion();
            }
            return;
        }
        float dt = RangesKt.coerceIn(now - this.motionLastMs, 1L, 50L) / 1000.0f;
        this.motionLastMs = now;
        VrState s = this.state;
        if (!this.padMotion.ensure() || !this.padMotion.active()) {
            if (this.motionHave) {
                this.motionHave = false;
                this.motionInit = false;
                s.getCtlFree()[MOTION_HAND] = false;
            }
            return;
        }
        com.stormvr.app.MotionAim aim = this.padMotion.aim;
        if (!this.motionHave) {
            this.motionHave = true;
            this.motionReadyMs = now + 1000L;
            aim.setInvert(GamepadMap.INSTANCE.motionInvYaw(), GamepadMap.INSTANCE.motionInvPitch());
            vrNotice("Mira por movimento", "R2 clica. Para recentrar, aponte para onde você olha e aperte OPTIONS (Start).", 5000L);
        }
        if (this.motionReadyMs != 0 && now >= this.motionReadyMs) {
            this.motionReadyMs = 0L;
            this.motionRecenter = true;
        }
        float[] gaze = s.getGaze();
        float len = (float) Math.hypot(gaze[0], gaze[1]);
        float gx = len < 0.2f ? 0.0f : gaze[0] / len;
        float gy = len < 0.2f ? 1.0f : gaze[1] / len;
        float ox = s.getHeadX() + gy * 0.22f + gx * 0.4f;
        float oy = s.getHeadY() - gx * 0.22f + gy * 0.4f;
        float oz = s.getHeadZ() - 0.35f;
        if (s.getRecenter()) {
            // A sala vai girar: recentra junto, no quadro em que ela terminar.
            this.motionRecenter = true;
        } else if (this.motionRecenter) {
            this.motionRecenter = false;
            this.motionInit = false;
            float tx = gx;
            float ty = gy;
            float tz = len < 0.2f ? 0.0f : gaze[2];
            if (len >= 0.2f && s.intersectSurface(s.getHeadX(), s.getHeadY(), s.getHeadZ(), gaze[0], gaze[1], gaze[2], this.hubHit)) {
                // O laser sai da mão: para cair no ponto olhado, a direção parte dela, e não dos olhos.
                float[] p = new float[3];
                s.surfPoint(this.hubHit[0], this.hubHit[1], 0.0f, p);
                tx = p[0] - ox;
                ty = p[1] - oy;
                tz = p[2] - oz;
            }
            aim.recenter((float) Math.toDegrees(Math.atan2(tx, ty)), (float) Math.toDegrees(Math.atan2(tz, Math.hypot(tx, ty))));
        }
        float[] a = aim.aim(s.getR2(), dt);
        // Controle largado na mesa: a mão direita volta a mandar.
        if (aim.still() > 6.0f && s.getLaserHand()[MOTION_HAND] && s.getR2() < 0.1f) {
            return;
        }
        if (!this.motionInit) {
            this.motionInit = true;
            this.motionYaw = a[0];
            this.motionPitch = a[1];
        } else {
            float dy = a[0] - this.motionYaw;
            dy = dy > 180.0f ? dy - 360.0f : dy < -180.0f ? dy + 360.0f : dy;
            float dp = a[1] - this.motionPitch;
            float k = 1.0f - (float) Math.exp(-dt / (0.05f / ((float) Math.hypot(dy, dp) / 3.0f + 1.0f)));
            this.motionYaw += dy * k;
            this.motionPitch += dp * k;
        }
        float yr = (float) Math.toRadians(this.motionYaw);
        float pr = (float) Math.toRadians(this.motionPitch);
        float dx = (float) (Math.sin(yr) * Math.cos(pr));
        float dy = (float) (Math.cos(yr) * Math.cos(pr));
        float dz = (float) Math.sin(pr);
        if (this.tvApp == 3 && this.tvSaber != null) {
            aimSaber(this.tvSaber, MOTION_HAND, dx, dy, dz);
        }
        s.getLaserHand()[MOTION_HAND] = false;
        s.getLox()[MOTION_HAND] = ox;
        s.getLoy()[MOTION_HAND] = oy;
        s.getLoz()[MOTION_HAND] = oz;
        s.getRox()[MOTION_HAND] = ox;
        s.getRoy()[MOTION_HAND] = oy;
        s.getRoz()[MOTION_HAND] = oz;
        s.getCtlDir()[MOTION_HAND * 3] = dx;
        s.getCtlDir()[MOTION_HAND * 3 + 1] = dy;
        s.getCtlDir()[MOTION_HAND * 3 + 2] = dz;
        boolean hit = s.intersectSurface(ox, oy, oz, dx, dy, dz, this.hubHit);
        s.getCtlFree()[MOTION_HAND] = !hit;
        if (hit) {
            float nx = RangesKt.coerceIn(this.hubHit[0], -7.0f, 7.0f);
            float nz = RangesKt.coerceIn(this.hubHit[1], -3.0f, 3.6f);
            if (Math.abs(nx - s.getAx()[MOTION_HAND]) + Math.abs(nz - s.getAz()[MOTION_HAND]) > 0.002f) {
                s.getLastMove()[MOTION_HAND] = now;
            }
            s.getAx()[MOTION_HAND] = nx;
            s.getAz()[MOTION_HAND] = nz;
        }
        s.getPressed()[MOTION_HAND] = s.getR2() > 0.5f;
        if (now - this.motionLogMs > 2000L) {
            float secs = Math.min(10.0f, (now - this.motionLogMs) / 1000.0f);
            this.motionLogMs = now;
            Log.i("VRRoom", "mira do controle: " + Math.round(this.motionYaw) + "° lado, " + Math.round(this.motionPitch) + "° altura, "
                    + Math.round(this.padMotion.takeSamples() / secs) + " leituras/s, parado " + Math.round(aim.still()) + " s");
        }
    }

    private final Runnable padLost = this::onPadLost;

    /** O controle desligou: sem isto, o que estava apertado continuaria apertado na sala e no PC. */
    private void onPadLost() {
        this.padRest.reset();
        this.padBtns = 0;
        this.hatDx = 0;
        this.hatDy = 0;
        this.hatX = 0.0f;
        this.hatY = 0.0f;
        this.hatRawUp = false;
        this.hatUpSwallow = false;
        this.keyUpSwallow = false;
        this.keyL2 = false;
        this.clickL = 0;
        this.clickR = 0;
        this.keyR2 = false;
        this.axL2 = 0.0f;
        this.axR2 = 0.0f;
        this.startHeld = false;
        this.startChord = false;
        this.startSent = false;
        this.selectHeld = false;
        this.selectChord = false;
        this.selectSent = false;
        this.state.setLx(0.0f);
        this.state.setLy(0.0f);
        this.state.setRx(0.0f);
        this.state.setRy(0.0f);
        updateTriggers();
        if (!this.vrMode) {
            return;
        }
        releaseTouches();
        if (this.padMode) {
            padSend();
        }
        vrNotice("Controle desconectado", "Os botões dele foram soltos.", 2500L);
    }

    private final void updateTriggers() {
        this.state.setL2(Math.max(this.axL2, this.keyL2 || this.clickL != 0 ? 1.0f : 0.0f));
        this.state.setR2(Math.max(this.axR2, this.keyR2 || this.clickR != 0 ? 1.0f : 0.0f));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent ev) {
        int ndx;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.vrMode && (ev.getSource() & 16777232) == 16777232 && ev.getAction() == 2) {
            GamepadMap.INSTANCE.onMotion(ev);
            this.state.setLx(GamepadMap.INSTANCE.analog(GamepadMap.Fn.LSX));
            this.state.setLy(GamepadMap.INSTANCE.analog(GamepadMap.Fn.LSY));
            this.state.setRx(GamepadMap.INSTANCE.analog(GamepadMap.Fn.RSX));
            this.state.setRy(GamepadMap.INSTANCE.analog(GamepadMap.Fn.RSY));
            this.axL2 = GamepadMap.INSTANCE.analog(GamepadMap.Fn.LT);
            this.axR2 = GamepadMap.INSTANCE.analog(GamepadMap.Fn.RT);
            updateTriggers();
            this.hatX = ev.getAxisValue(15);
            this.hatY = ev.getAxisValue(16);
            int i = -1;
            if (this.hatX > 0.5f) {
                ndx = 1;
            } else {
                ndx = this.hatX < -0.5f ? -1 : 0;
            }
            if (this.hatY > 0.5f) {
                i = 1;
            } else if (this.hatY >= -0.5f) {
                i = 0;
            }
            int ndyRaw = i;
            boolean rawUp = ndyRaw < 0;
            if (rawUp && !this.hatRawUp && this.startHeld) {
                this.startChord = true;
                toggleStereoShortcut();
                this.hatUpSwallow = true;
            }
            this.hatRawUp = rawUp;
            if (!rawUp) {
                this.hatUpSwallow = false;
            }
            int ndy = this.hatUpSwallow ? 0 : ndyRaw;
            if (this.padMode) {
                if (ndx != 0 || ndy != 0) {
                    flushPendingPad();
                }
                this.hatDx = ndx;
                this.hatDy = ndy;
                padSend();
                return true;
            }
            if (this.state.getKbVisible() && ((ndx != 0 || ndy != 0) && (ndx != this.hatDx || ndy != this.hatDy))) {
                onDpad(ndx, ndy);
                this.hatNext = SystemClock.uptimeMillis() + ((long) 350);
            }
            this.hatDx = ndx;
            this.hatDy = ndy;
            return true;
        }
        return super.dispatchGenericMotionEvent(ev);
    }

    private final int padBit(int code) {
        switch (code) {
            case 19:
                return 1;
            case 20:
                return 2;
            case 21:
                return 4;
            case 22:
                return 8;
            case 96:
                return 4096;
            case 97:
                return 8192;
            case 99:
                return 16384;
            case 100:
                return 32768;
            case 102:
                return 256;
            case 103:
                return 512;
            case 106:
                return 64;
            case 107:
                return 128;
            case 108:
                return 16;
            case 109:
                return 32;
            default:
                return 0;
        }
    }

    private final void padSend() {
        int b = this.padBtns;
        if (this.hatDx < 0) {
            b |= 4;
        } else if (this.hatDx > 0) {
            b |= 8;
        }
        if (this.hatDy < 0) {
            b |= 1;
        } else if (this.hatDy > 0) {
            b |= 2;
        }
        if (!moonLive()) {
            if (this.tvApp == 1) {
                this.webPadDirty = true;
                return;
            }
            return;
        }
        MoonlightPane moonlightPane = this.tvMoon;
        if (moonlightPane != null) {
            moonlightPane.sendPad(b, this.state.getL2(), this.state.getR2(), this.state.getLx(), this.state.getLy(), this.state.getRx(), this.state.getRy());
        }
    }

    private final void toggleStereoShortcut() {
        this.state.setStereo(!this.state.getStereo());
        savePrefs();
        Toast.makeText(this, this.state.getStereo() ? "Modo ESTÉREO (3D para o headset)" : "Modo TELA CHEIA (sem 3D)", 0).show();
    }

    private final void flushPendingPad() {
        if (this.startHeld && !this.startChord && !this.startSent) {
            this.startSent = true;
            this.padBtns |= 16;
            padSend();
        }
        if (!this.selectHeld || this.selectChord || this.selectSent) {
            return;
        }
        this.selectSent = true;
        this.padBtns |= 32;
        padSend();
    }

    private final void setPadMode(boolean on) {
        String str;
        if (this.padMode == on) {
            return;
        }
        this.padMode = on;
        this.state.setPadMode(on);
        this.ui.setPadMode(on);
        this.sigTb = 0;
        this.padBtns = 0;
        this.hatDx = 0;
        this.hatDy = 0;
        this.keyL2 = false;
        this.clickL = 0;
        this.clickR = 0;
        this.keyR2 = false;
        this.keyDx = 0.0f;
        this.keyDy = 0.0f;
        this.hatX = 0.0f;
        this.hatY = 0.0f;
        updateTriggers();
        releaseTouches();
        if (on) {
            for (int i = 0; i < 2; i++) {
                this.state.getPressed()[i] = false;
            }
            this.webPadDirty = true;
        } else {
            MoonlightPane moonlightPane = this.tvMoon;
            if (moonlightPane != null) {
                moonlightPane.sendPad(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
            }
            webPadOff();
        }
        VrRoomActivity vrRoomActivity = this;
        if (on) {
            if (moonLive()) {
                str = "MODO GAMEPAD: o controle agora é um Xbox 360 no PC. Start + Select volta ao modo controle.";
            } else {
                str = this.tvApp == 1 ? "MODO GAMEPAD: o controle agora joga no navegador. Start + Select volta ao modo controle." : "MODO GAMEPAD: o controle não comanda mais a Sala VR. Start + Select volta ao modo controle.";
            }
        } else {
            str = "MODO CONTROLE: o controle comanda a Sala VR de novo.";
        }
        Toast.makeText(vrRoomActivity, str, 1).show();
    }

    private final void webPadOff() {
        this.webPadConnected = false;
        this.webPadDirty = false;
        WebView webView = this.web;
        if (webView != null) {
            webView.evaluateJavascript("window.__spOff&&window.__spOff();", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flushWebPad() {
        if (this.tvApp != 1 || moonLive()) {
            if (this.webPadConnected) {
                webPadOff();
                return;
            }
            return;
        }
        if (!this.webPadConnected || this.webPadDirty) {
            this.webPadDirty = false;
            this.webPadConnected = true;
            int b = this.padBtns;
            float up = this.hatDy < 0 ? 1.0f : flushWebPad$bit(b, 1);
            float down = this.hatDy > 0 ? 1.0f : flushWebPad$bit(b, 2);
            float left = this.hatDx < 0 ? 1.0f : flushWebPad$bit(b, 4);
            float right = this.hatDx <= 0 ? flushWebPad$bit(b, 8) : 1.0f;
            float[] v = {flushWebPad$bit(b, 4096), flushWebPad$bit(b, 8192), flushWebPad$bit(b, 16384), flushWebPad$bit(b, 32768), flushWebPad$bit(b, 256), flushWebPad$bit(b, 512), this.state.getL2(), this.state.getR2(), flushWebPad$bit(b, 32), flushWebPad$bit(b, 16), flushWebPad$bit(b, 64), flushWebPad$bit(b, 128), up, down, left, right, 0.0f};
            StringBuilder sb = new StringBuilder("window.__sp&&window.__sp([");
            int length = v.length;
            for (int k = 0; k < length; k++) {
                if (k > 0) {
                    sb.append(',');
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(v[k])}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
            }
            sb.append("],[");
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%.3f,%.3f,%.3f,%.3f", Arrays.copyOf(new Object[]{Float.valueOf(flushWebPad$dz(this.state.getLx())), Float.valueOf(flushWebPad$dz(this.state.getLy())), Float.valueOf(flushWebPad$dz(this.state.getRx())), Float.valueOf(flushWebPad$dz(this.state.getRy()))}, 4));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb.append(str2);
            sb.append("]);");
            WebView webView = this.web;
            if (webView != null) {
                webView.evaluateJavascript(sb.toString(), null);
            }
        }
    }

    private static final float flushWebPad$bit(int b, int m) {
        return (b & m) != 0 ? 1.0f : 0.0f;
    }

    private static final float flushWebPad$dz(float x) {
        if (Math.abs(x) < 0.08f) {
            return 0.0f;
        }
        return x;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent e0) {
        boolean z;
        Intrinsics.checkNotNullParameter(e0, "e0");
        if (!this.vrMode) {
            return super.dispatchKeyEvent(e0);
        }
        KeyEvent e = GamepadMap.INSTANCE.translate(e0);
        if (e == null) {
            return true;
        }
        boolean down = e.getAction() == 0;
        boolean first = down && e.getRepeatCount() == 0;
        boolean fromPad = (e.getSource() & 1025) == 1025;
        boolean kb = this.state.getKbVisible();
        if (fromPad) {
            this.padRest.touch(SystemClock.uptimeMillis());
            int code = e.getKeyCode();
            boolean isStart = code == 108;
            boolean isSelect = code == 109 || code == 4;
            if (isStart || isSelect) {
                if (down) {
                    if (!first) {
                        return true;
                    }
                    if (isStart) {
                        this.startHeld = true;
                    } else {
                        this.selectHeld = true;
                    }
                    if (this.startHeld && this.selectHeld) {
                        this.startChord = true;
                        this.selectChord = true;
                        this.startSent = false;
                        this.selectSent = false;
                        setPadMode(!this.padMode);
                        return true;
                    }
                    if (isStart) {
                        this.startChord = false;
                    } else {
                        this.selectChord = false;
                    }
                    return true;
                }
                boolean chord = isStart ? this.startChord : this.selectChord;
                boolean sent = isStart ? this.startSent : this.selectSent;
                if (isStart) {
                    this.startHeld = false;
                    this.startChord = false;
                    this.startSent = false;
                } else {
                    this.selectHeld = false;
                    this.selectChord = false;
                    this.selectSent = false;
                }
                if (chord) {
                    return true;
                }
                if (this.padMode) {
                    final int b = isStart ? 16 : 32;
                    if (!sent) {
                        this.padBtns |= b;
                        padSend();
                        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.stormvr.app.vrroom.VrRoomActivity$$ExternalSyntheticLambda46
                            @Override // java.lang.Runnable
                            public final void run() {
                                VrRoomActivity.dispatchKeyEvent$lambda$216(VrRoomActivity.this, b);
                            }
                        }, 70L);
                        return true;
                    }
                    this.padBtns &= ~b;
                    padSend();
                    return true;
                }
                if (isStart) {
                    if (kb) {
                        enterKey();
                        return true;
                    }
                    this.motionRecenter = true;
                    return true;
                }
                if (kb) {
                    showKeyboard(false);
                    return true;
                }
                exitVr();
                return true;
            }
            if (code == 19) {
                if (down) {
                    if (this.startHeld && first) {
                        this.startChord = true;
                        toggleStereoShortcut();
                        this.keyUpSwallow = true;
                        return true;
                    }
                    if (this.keyUpSwallow) {
                        return true;
                    }
                } else if (this.keyUpSwallow) {
                    this.keyUpSwallow = false;
                    return true;
                }
            }
            if (this.padMode && down) {
                flushPendingPad();
            }
        }
        if (!this.padMode || !fromPad) {
            boolean down2 = down;
            if (fromPad && padKey(e.getKeyCode(), down2, first)) {
                return true;
            }
            switch (e.getKeyCode()) {
                case 4:
                case 109:
                    padButton(PadBtn.SELECT, down2, first);
                    return true;
                case 19:
                    if (!fromPad) {
                        z = true;
                    } else {
                        if (!kb) {
                            this.keyDy = down2 ? -1.0f : 0.0f;
                            return true;
                        }
                        if (down2) {
                            onDpad(0, -1);
                            return true;
                        }
                        return true;
                    }
                    break;
                case 20:
                    if (!fromPad) {
                        z = true;
                    } else {
                        if (!kb) {
                            this.keyDy = down2 ? 1.0f : 0.0f;
                            return true;
                        }
                        if (down2) {
                            onDpad(0, 1);
                            return true;
                        }
                        return true;
                    }
                    break;
                case 21:
                    if (!fromPad) {
                        z = true;
                    } else {
                        if (!kb) {
                            this.keyDx = down2 ? -1.0f : 0.0f;
                            return true;
                        }
                        if (down2) {
                            onDpad(-1, 0);
                            return true;
                        }
                        return true;
                    }
                    break;
                case 22:
                    if (!fromPad) {
                        z = true;
                    } else {
                        if (!kb) {
                            this.keyDx = down2 ? 1.0f : 0.0f;
                            return true;
                        }
                        if (down2) {
                            onDpad(1, 0);
                            return true;
                        }
                        return true;
                    }
                    break;
                case 96:
                    padButton(PadBtn.A, down2, first);
                    return true;
                case 97:
                    padButton(PadBtn.B, down2, first);
                    return true;
                case 99:
                    padButton(PadBtn.X, down2, first);
                    return true;
                case 100:
                    padButton(PadBtn.Y, down2, first);
                    return true;
                case 102:
                    padButton(PadBtn.L1, down2, first);
                    return true;
                case 103:
                    padButton(PadBtn.R1, down2, first);
                    return true;
                case 104:
                    this.keyL2 = down2;
                    updateTriggers();
                    return true;
                case 105:
                    this.keyR2 = down2;
                    updateTriggers();
                    return true;
                case 106:
                case 107:
                    padButton(PadBtn.THUMB, down2, first);
                    return true;
                case 108:
                    padButton(PadBtn.START, down2, first);
                    return true;
                default:
                    z = true;
                    break;
            }
            webDispatchKey(e);
            return z;
        }
        int bit = padBit(e.getKeyCode());
        if (e.getKeyCode() == 104) {
            this.keyL2 = down;
            updateTriggers();
            padSend();
            return true;
        }
        boolean down3 = down;
        if (e.getKeyCode() == 105) {
            this.keyR2 = down3;
            updateTriggers();
            padSend();
            return true;
        }
        if (bit == 0) {
            return true;
        }
        int i = this.padBtns;
        this.padBtns = down3 ? i | bit : i & (~bit);
        padSend();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchKeyEvent$lambda$216(VrRoomActivity this$0, int $b) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.padBtns &= ~$b;
        this$0.padSend();
    }
}
