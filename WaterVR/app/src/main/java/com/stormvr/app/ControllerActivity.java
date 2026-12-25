package com.stormvr.app;

import com.stormvr.app.util.KtDefaults;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.stormvr.app.net.DevicesSection;
import com.stormvr.app.net.Discovery;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ControllerActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0091\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001M\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010g\u001a\u00020hH\u0002J\u0010\u0010i\u001a\u00020h2\u0006\u0010j\u001a\u00020\bH\u0002J\u0010\u0010k\u001a\u00020\b2\u0006\u0010l\u001a\u000208H\u0002J\b\u0010m\u001a\u00020.H\u0002J\b\u0010n\u001a\u000202H\u0002J\u000e\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000f0pH\u0002J\u000e\u0010q\u001a\b\u0012\u0004\u0012\u00020\u000f0rH\u0002J\b\u0010s\u001a\u00020hH\u0002J\b\u0010t\u001a\u00020hH\u0002J\u0010\u0010u\u001a\u0002082\u0006\u0010v\u001a\u00020\u000fH\u0002J\b\u0010w\u001a\u00020\u000fH\u0002J\u0010\u0010x\u001a\u00020\b2\u0006\u0010y\u001a\u00020zH\u0016J\u0010\u0010{\u001a\u00020\b2\u0006\u0010|\u001a\u00020}H\u0016J\u0010\u0010~\u001a\u0002082\u0006\u0010\u007f\u001a\u000208H\u0002J\t\u0010\u0080\u0001\u001a\u00020\bH\u0002J\t\u0010\u0081\u0001\u001a\u00020\u000fH\u0002J\u0011\u0010\u0082\u0001\u001a\u0002082\u0006\u0010v\u001a\u00020\u000fH\u0002J\u0012\u0010\u0083\u0001\u001a\u00020\b2\u0007\u0010\u0084\u0001\u001a\u000208H\u0002J\t\u0010\u0085\u0001\u001a\u00020hH\u0002J\u0011\u0010\u0086\u0001\u001a\u00020\u000f2\u0006\u0010v\u001a\u00020\u000fH\u0002J\u0012\u0010\u0087\u0001\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u000208H\u0002J\t\u0010\u0089\u0001\u001a\u00020hH\u0016J\u0015\u0010\u008a\u0001\u001a\u00020h2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0014J\t\u0010\u008d\u0001\u001a\u00020hH\u0014J\u001d\u0010\u008e\u0001\u001a\u00020\b2\u0007\u0010\u008f\u0001\u001a\u0002082\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010}H\u0016J\u001d\u0010\u0091\u0001\u001a\u00020\b2\u0007\u0010\u008f\u0001\u001a\u0002082\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010}H\u0016J\t\u0010\u0092\u0001\u001a\u00020hH\u0014J\u0013\u0010\u0093\u0001\u001a\u00020h2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0002J2\u0010\u0096\u0001\u001a\u00020h2\u0007\u0010\u0097\u0001\u001a\u0002082\u000f\u0010\u0098\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e2\u0007\u0010\u0099\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0003\u0010\u009a\u0001J\t\u0010\u009b\u0001\u001a\u00020hH\u0014J\t\u0010\u009c\u0001\u001a\u000208H\u0002J\t\u0010\u009d\u0001\u001a\u00020hH\u0002J\t\u0010\u009e\u0001\u001a\u00020hH\u0002J\t\u0010\u009f\u0001\u001a\u00020hH\u0002J\t\u0010 \u0001\u001a\u00020hH\u0002J\t\u0010¡\u0001\u001a\u00020hH\u0002J\t\u0010¢\u0001\u001a\u00020hH\u0002J\u0012\u0010£\u0001\u001a\u00020h2\u0007\u0010¤\u0001\u001a\u00020\bH\u0002J\"\u0010¥\u0001\u001a\u00020\u00172\u0007\u0010¦\u0001\u001a\u00020\u000f2\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020h0¨\u0001H\u0002J\t\u0010©\u0001\u001a\u00020hH\u0002J\u0011\u0010ª\u0001\u001a\u00020h2\u0006\u0010v\u001a\u00020\u000fH\u0002J\t\u0010«\u0001\u001a\u00020hH\u0002J\t\u0010¬\u0001\u001a\u000208H\u0002J\t\u0010\u00ad\u0001\u001a\u00020hH\u0002J\t\u0010®\u0001\u001a\u000208H\u0002J\t\u0010¯\u0001\u001a\u00020\bH\u0002J\t\u0010°\u0001\u001a\u000208H\u0002J\t\u0010±\u0001\u001a\u00020hH\u0002J\u0012\u0010²\u0001\u001a\u0002082\u0007\u0010\u008f\u0001\u001a\u000208H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0018\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u0018\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010 \u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u001e\u00106\u001a\u0012\u0012\u0004\u0012\u00020807j\b\u0012\u0004\u0012\u000208`9X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00170<j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0017`=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0014\u0010?\u001a\u0002088TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u000e\u0010B\u001a\u00020CX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010E\u001a\u00020FX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u00020MX\u0082\u0004¢\u0006\u0004\n\u0002\u0010NR\u0018\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010P\u001a\u00020QX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020KX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020WX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020WX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020WX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010[\u001a\u00020\\X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\\X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\\X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020`X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010a\u001a\u001e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u00040<j\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u0004`=X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010b\u001a\u001e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020c0<j\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020c`=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0018\u00010eR\u00020fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006³\u0001"}, d2 = {"Lcom/stormvr/app/ControllerActivity;", "Lcom/stormvr/app/StormActivity;", "()V", "VOL_MIN_MS", "", "ar", "Lcom/stormvr/app/ArPose6;", "autoNav", "", "getAutoNav", "()Z", "axInv", "", "axNames", "", "", "[Ljava/lang/String;", "axSrc", "", "axes", "", "bitOf", "btn6", "Landroid/widget/Button;", "btnAx", "[Landroid/widget/Button;", "btnAxInv", "btnFloat", "btnHand", "btnLayout", "btnOpen", "btnP6Ax", "btnP6Scale", "btnSPen", "btnSPenGain", "btnSPenHand", "btnSPenMode", "btnSelToggle", "btnStart", "btnStickSrc", "btnTable", "btnTableHands", "btnTableTop", "btnVolDown", "btnVolUp", "cfgView", "Landroid/view/View;", "devices", "Lcom/stormvr/app/net/DevicesSection;", "dualRoot", "Landroid/widget/LinearLayout;", "editBar", "etPc", "Landroid/widget/EditText;", "keysDown", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "learning", "mapButtons", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "names", "navId", "getNavId", "()I", "ori", "Lcom/stormvr/app/PhoneOrientation;", "p6Names", "pad", "Lcom/stormvr/app/PadView;", "padL", "padOpened", "padR", "padRoot", "Landroid/widget/FrameLayout;", "poll", "com/stormvr/app/ControllerActivity$poll$1", "Lcom/stormvr/app/ControllerActivity$poll$1;", "posInvBtn", "prefs", "Landroid/content/SharedPreferences;", "root", "sender", "Lcom/stormvr/app/ControllerSender;", "senderL", "st", "Lcom/stormvr/app/CtlState;", "stL", "stR", "stickNames", "tvPads", "Landroid/widget/TextView;", "tvSel", "tvStatus", "ui", "Landroid/os/Handler;", "volDownAt", "volRelease", "Ljava/lang/Runnable;", "wifiLock", "Landroid/net/wifi/WifiManager$WifiLock;", "Landroid/net/wifi/WifiManager;", "applyPosMode", "", "applyTableOrientation", "on", "axisDown", "axis", "buildConfig", "buildEditBar", "connectedIps", "", "currentDestinations", "", "cyclePosMode", "cycleStickSource", "defaultMap", "id", "destinationText", "dispatchGenericMotionEvent", "ev", "Landroid/view/MotionEvent;", "dispatchKeyEvent", "ev0", "Landroid/view/KeyEvent;", "dp", "v", "dualTable", "gamepadList", "gpMap", "isPadSource", "source", "loadAxes", "mapText", "mappedDown", "m", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "onKeyUp", "onPause", "onPeerAuthorized", "p", "Lcom/stormvr/app/net/Discovery$Peer;", "onRequestPermissionsResult", "requestCode", "permissions", "grantResults", "(I[Ljava/lang/String;[I)V", "onResume", "posMode", "recomputeGamepad", "refresh", "refreshLabels", "saveAxes", "savePos6", "showConfig", "showPad", "edit", "small", "t", "onClick", "Lkotlin/Function0;", "start6dof", "startLearn", "startSending", "stickSource", "stopSending", "tableHands", "tableOn", "tableTop", "updateEditBar", "volBit", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ControllerActivity extends StormActivity {
    private ArPose6 ar;
    private Button btn6;
    private Button btnFloat;
    private Button btnHand;
    private Button btnLayout;
    private Button btnOpen;
    private Button btnP6Scale;
    private Button btnSPen;
    private Button btnSPenGain;
    private Button btnSPenHand;
    private Button btnSPenMode;
    private Button btnSelToggle;
    private Button btnStart;
    private Button btnStickSrc;
    private Button btnTable;
    private Button btnTableHands;
    private Button btnTableTop;
    private Button btnVolDown;
    private Button btnVolUp;
    private View cfgView;
    private DevicesSection devices;
    private LinearLayout dualRoot;
    private LinearLayout editBar;
    private EditText etPc;
    private String learning;
    private PhoneOrientation ori;
    private PadView pad;
    private PadView padL;
    private boolean padOpened;
    private PadView padR;
    private FrameLayout padRoot;
    private SharedPreferences prefs;
    private FrameLayout root;
    private ControllerSender sender;
    private ControllerSender senderL;
    private TextView tvPads;
    private TextView tvSel;
    private TextView tvStatus;
    private WifiManager.WifiLock wifiLock;
    private final String[] names = {"(nenhum)", "Grip", "Trigger", "A", "B", "X", "Y", "Start", "L3", "R2"};
    private final int[] bitOf = {0, 1, 2, 4, 8, 16, 32, 64, 128, 256};
    private final String[] stickNames = {"Analógico esquerdo", "Analógico direito", "D-pad (setas)", "Nenhum"};
    private final CtlState st = new CtlState();
    private final HashMap<String, Button> mapButtons = new HashMap<>();
    private final int[] axSrc = {0, 1, 2};
    private final boolean[] axInv = {false, false, false};
    private final String[] axNames = {"Roll", "Pitch", "Yaw"};
    private final String[] p6Names = {"frente", "esquerda", "cima"};
    private final Button[] btnAx = new Button[3];
    private final Button[] btnAxInv = new Button[3];
    private final Button[] btnP6Ax = new Button[3];
    private final Button[] posInvBtn = new Button[3];
    private final CtlState stL = new CtlState();
    private final CtlState stR = new CtlState();
    private final float[] axes = new float[48];
    private final HashSet<Integer> keysDown = new HashSet<>();
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final Runnable poll = new Runnable() { // from class: com.stormvr.app.ControllerActivity$poll$1
        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.refresh();
            ControllerActivity.this.ui.postDelayed(this, 300L);
        }
    };
    private final HashMap<Integer, Long> volDownAt = new HashMap<>();
    private final HashMap<Integer, Runnable> volRelease = new HashMap<>();
    private final long VOL_MIN_MS = 140;

    @Override // com.stormvr.app.StormActivity
    protected int getNavId() {
        return 3;
    }

    @Override // com.stormvr.app.StormActivity
    protected boolean getAutoNav() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean tableOn() {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean("table", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int tableTop() {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        return RangesKt.coerceIn(sharedPreferences.getInt("tabletop", 0), 0, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int tableHands() {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        return RangesKt.coerceIn(sharedPreferences.getInt("tablehands", 0), 0, 2);
    }

    private final boolean dualTable() {
        return tableOn() && tableHands() == 2;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(128);
        SharedPreferences sharedPreferences = getSharedPreferences("stormvr_ctl", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        this.ori = new PhoneOrientation(this);
        ControllerActivity controllerActivity = this;
        SharedPreferences sharedPreferences2 = this.prefs;
        FrameLayout frameLayout = null;
        if (sharedPreferences2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences2 = null;
        }
        this.pad = new PadView(controllerActivity, sharedPreferences2);
        PadView padView = this.pad;
        if (padView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView = null;
        }
        SharedPreferences sharedPreferences3 = this.prefs;
        if (sharedPreferences3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences3 = null;
        }
        padView.setLayout(sharedPreferences3.getInt("layout", 0));
        loadAxes();
        PadView padView2 = this.pad;
        if (padView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView2 = null;
        }
        if (padView2.getDots()) {
            Window window = getWindow();
            WindowManager.LayoutParams $this$onCreate_u24lambda_u240 = getWindow().getAttributes();
            $this$onCreate_u24lambda_u240.screenBrightness = 1.0f;
            window.setAttributes($this$onCreate_u24lambda_u240);
        }
        PadView padView3 = this.pad;
        if (padView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView3 = null;
        }
        padView3.setOnMenu(new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.onCreate.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.showConfig();
            }
        });
        PadView padView4 = this.pad;
        if (padView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView4 = null;
        }
        padView4.setOnChange(new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.onCreate.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CtlState ctlState = ControllerActivity.this.st;
                PadView padView5 = ControllerActivity.this.pad;
                PadView padView6 = null;
                if (padView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView5 = null;
                }
                ctlState.setPadBits(padView5.getTouchBits());
                CtlState ctlState2 = ControllerActivity.this.st;
                PadView padView7 = ControllerActivity.this.pad;
                if (padView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView7 = null;
                }
                ctlState2.setPadX(padView7.getStickX());
                CtlState ctlState3 = ControllerActivity.this.st;
                PadView padView8 = ControllerActivity.this.pad;
                if (padView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                } else {
                    padView6 = padView8;
                }
                ctlState3.setPadY(padView6.getStickY());
            }
        });
        PadView padView5 = this.pad;
        if (padView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView5 = null;
        }
        padView5.setOnSelect(new Function1<String, Unit>() { // from class: com.stormvr.app.ControllerActivity.onCreate.4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                ControllerActivity.this.updateEditBar();
            }
        });
        View it = buildConfig();
        Ui.INSTANCE.polish(this, it);
        Unit unit = Unit.INSTANCE;
        this.cfgView = AppNav.INSTANCE.wrap(this, it, 3);
        this.padRoot = new FrameLayout(this);
        FrameLayout frameLayout2 = this.padRoot;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padRoot");
            frameLayout2 = null;
        }
        PadView padView6 = this.pad;
        if (padView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView6 = null;
        }
        frameLayout2.addView(padView6, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout $this$onCreate_u24lambda_u242 = new LinearLayout(this);
        $this$onCreate_u24lambda_u242.setOrientation(0);
        $this$onCreate_u24lambda_u242.setVisibility(8);
        this.dualRoot = $this$onCreate_u24lambda_u242;
        ControllerActivity controllerActivity2 = this;
        SharedPreferences sharedPreferences4 = this.prefs;
        if (sharedPreferences4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences4 = null;
        }
        final PadView $this$onCreate_u24lambda_u243 = new PadView(controllerActivity2, sharedPreferences4);
        $this$onCreate_u24lambda_u243.setLayout(0);
        $this$onCreate_u24lambda_u243.setOnMenu(new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity$onCreate$7$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.showConfig();
            }
        });
        $this$onCreate_u24lambda_u243.setOnChange(new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity$onCreate$7$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.stL.setPadBits($this$onCreate_u24lambda_u243.getTouchBits());
                ControllerActivity.this.stL.setPadX($this$onCreate_u24lambda_u243.getStickX());
                ControllerActivity.this.stL.setPadY($this$onCreate_u24lambda_u243.getStickY());
            }
        });
        this.padL = $this$onCreate_u24lambda_u243;
        ControllerActivity controllerActivity3 = this;
        SharedPreferences sharedPreferences5 = this.prefs;
        if (sharedPreferences5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences5 = null;
        }
        final PadView $this$onCreate_u24lambda_u244 = new PadView(controllerActivity3, sharedPreferences5);
        $this$onCreate_u24lambda_u244.setLayout(1);
        $this$onCreate_u24lambda_u244.setOnMenu(new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity$onCreate$8$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.showConfig();
            }
        });
        $this$onCreate_u24lambda_u244.setOnChange(new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity$onCreate$8$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.stR.setPadBits($this$onCreate_u24lambda_u244.getTouchBits());
                ControllerActivity.this.stR.setPadX($this$onCreate_u24lambda_u244.getStickX());
                ControllerActivity.this.stR.setPadY($this$onCreate_u24lambda_u244.getStickY());
            }
        });
        this.padR = $this$onCreate_u24lambda_u244;
        LinearLayout linearLayout = this.dualRoot;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dualRoot");
            linearLayout = null;
        }
        linearLayout.addView(this.padL, new LinearLayout.LayoutParams(0, -1, 1.0f));
        LinearLayout linearLayout2 = this.dualRoot;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dualRoot");
            linearLayout2 = null;
        }
        linearLayout2.addView(this.padR, new LinearLayout.LayoutParams(0, -1, 1.0f));
        FrameLayout frameLayout3 = this.padRoot;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padRoot");
            frameLayout3 = null;
        }
        LinearLayout linearLayout3 = this.dualRoot;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dualRoot");
            linearLayout3 = null;
        }
        frameLayout3.addView(linearLayout3, new FrameLayout.LayoutParams(-1, -1));
        this.editBar = buildEditBar();
        FrameLayout frameLayout4 = this.padRoot;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padRoot");
            frameLayout4 = null;
        }
        LinearLayout linearLayout4 = this.editBar;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editBar");
            linearLayout4 = null;
        }
        frameLayout4.addView(linearLayout4, new FrameLayout.LayoutParams(-1, -2, 80));
        FrameLayout frameLayout5 = this.padRoot;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padRoot");
            frameLayout5 = null;
        }
        frameLayout5.setVisibility(8);
        this.root = new FrameLayout(this);
        FrameLayout frameLayout6 = this.root;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout6 = null;
        }
        frameLayout6.setBackground(Ui.INSTANCE.screenBg());
        FrameLayout frameLayout7 = this.root;
        if (frameLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout7 = null;
        }
        View view = this.cfgView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cfgView");
            view = null;
        }
        frameLayout7.addView(view, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout8 = this.root;
        if (frameLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout8 = null;
        }
        FrameLayout frameLayout9 = this.padRoot;
        if (frameLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padRoot");
            frameLayout9 = null;
        }
        frameLayout8.addView(frameLayout9, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout10 = this.root;
        if (frameLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout = frameLayout10;
        }
        setContentView(frameLayout);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        PhoneOrientation phoneOrientation = this.ori;
        if (phoneOrientation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ori");
            phoneOrientation = null;
        }
        phoneOrientation.start();
        ArPose6 arPose6 = this.ar;
        if (arPose6 != null) {
            arPose6.resume();
        }
        this.ui.post(this.poll);
        Discovery.INSTANCE.setLocalState("controller");
        DevicesSection devicesSection = this.devices;
        if (devicesSection != null) {
            devicesSection.start();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.ui.removeCallbacks(this.poll);
        ArPose6 arPose6 = this.ar;
        if (arPose6 != null) {
            arPose6.pause();
        }
        DevicesSection devicesSection = this.devices;
        if (devicesSection != null) {
            devicesSection.stop();
        }
        Discovery.INSTANCE.setLocalState("idle");
    }

    private final List<String> currentDestinations() {
        EditText editText = this.etPc;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPc");
            editText = null;
        }
        Iterable $this$map$iv = KtDefaults.split((CharSequence) editText.getText().toString(), new char[]{',', ';', ' '}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> connectedIps() {
        return this.sender != null ? CollectionsKt.toSet(currentDestinations()) : SetsKt.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPeerAuthorized(Discovery.Peer p) {
        Iterable $this$filter$iv = currentDestinations();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (true ^ Intrinsics.areEqual(it, p.getIp())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List others = (List) destination$iv$iv;
        List list = p.isPc() ? CollectionsKt.plus((Collection) CollectionsKt.listOf(p.getIp()), (Iterable) CollectionsKt.take(others, 1)) : CollectionsKt.plus((Collection<? extends String>) CollectionsKt.take(others, 1), p.getIp());
        EditText editText = this.etPc;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPc");
            editText = null;
        }
        editText.setText(KtDefaults.joinToString(list, ", ", null, null, 0, null, null, 62, null));
        if (this.sender != null) {
            stopSending();
        }
        startSending();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        stopSending();
        ArPose6 arPose6 = this.ar;
        if (arPose6 != null) {
            arPose6.stop();
        }
        PhoneOrientation phoneOrientation = null;
        this.ar = null;
        PhoneOrientation phoneOrientation2 = this.ori;
        if (phoneOrientation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ori");
        } else {
            phoneOrientation = phoneOrientation2;
        }
        phoneOrientation.stop();
        super.onDestroy();
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    private final String destinationText() {
        SharedPreferences sharedPreferences = this.prefs;
        SharedPreferences sharedPreferences2 = null;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString("pc", "");
        if (string == null) {
            string = "";
        }
        SharedPreferences sharedPreferences3 = this.prefs;
        if (sharedPreferences3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            sharedPreferences2 = sharedPreferences3;
        }
        String string2 = sharedPreferences2.getString("hmd", "");
        Iterable $this$map$iv = KtDefaults.split((CharSequence) (string + "," + (string2 != null ? string2 : "")), new char[]{',', ';', ' '}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List saved = (List) destination$iv$iv2;
        String home = StringsKt.trim((CharSequence) new Prefs(this).getHost()).toString();
        String str = home;
        if (str.length() == 0) {
            String str2 = (String) CollectionsKt.firstOrNull(saved);
            if (str2 == null) {
                str2 = "192.168.100.108";
            }
            str = str2;
        }
        String first = str;
        List listListOf = CollectionsKt.listOf(first);
        List $this$filter$iv2 = saved;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            String it2 = (String) element$iv$iv2;
            if ((Intrinsics.areEqual(it2, first) || Intrinsics.areEqual(it2, home)) ? false : true) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return KtDefaults.joinToString(CollectionsKt.distinct(CollectionsKt.plus((Collection) listListOf, destination$iv$iv3)), ", ", null, null, 0, null, null, 62, null);
    }

    private final Button small(String t, final Function0<Unit> onClick) {
        Button $this$small_u24lambda_u2414 = new Button(this);
        $this$small_u24lambda_u2414.setText(t);
        $this$small_u24lambda_u2414.setAllCaps(false);
        $this$small_u24lambda_u2414.setTextSize(13.0f);
        $this$small_u24lambda_u2414.setTextColor(-1);
        $this$small_u24lambda_u2414.setStateListAnimator(null);
        $this$small_u24lambda_u2414.setBackground(Ui.INSTANCE.round(Ui.INSTANCE.getCARD2(), 12, this, Ui.INSTANCE.getACCENT()));
        $this$small_u24lambda_u2414.setPadding(dp(8), dp(8), dp(8), dp(8));
        LinearLayout.LayoutParams $this$small_u24lambda_u2414_u24lambda_u2412 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$small_u24lambda_u2414_u24lambda_u2412.setMargins(dp(3), dp(3), dp(3), dp(3));
        $this$small_u24lambda_u2414.setLayoutParams($this$small_u24lambda_u2414_u24lambda_u2412);
        $this$small_u24lambda_u2414.setOnClickListener(new View.OnClickListener() { // from class: com.stormvr.app.ControllerActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ControllerActivity.small$lambda$14$lambda$13(onClick, view);
            }
        });
        return $this$small_u24lambda_u2414;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void small$lambda$14$lambda$13(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    private final LinearLayout buildEditBar() {
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(1);
        bar.setVisibility(8);
        bar.setBackground(Ui.INSTANCE.round(Color.argb(235, 6, 12, 18), 18, this, Ui.INSTANCE.getACCENT()));
        bar.setPadding(dp(10), dp(8), dp(10), dp(10));
        TextView $this$buildEditBar_u24lambda_u2416 = new TextView(this);
        $this$buildEditBar_u24lambda_u2416.setTextSize(14.0f);
        $this$buildEditBar_u24lambda_u2416.setTextColor(-1);
        $this$buildEditBar_u24lambda_u2416.setPadding(dp(4), 0, 0, dp(4));
        this.tvSel = $this$buildEditBar_u24lambda_u2416;
        TextView textView = this.tvSel;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSel");
            textView = null;
        }
        bar.addView(textView);
        LinearLayout r1 = new LinearLayout(this);
        this.btnSelToggle = small("Ativo", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildEditBar.2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PadView padView = ControllerActivity.this.pad;
                if (padView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView = null;
                }
                padView.toggleSelected();
                ControllerActivity.this.updateEditBar();
            }
        });
        Button button2 = this.btnSelToggle;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSelToggle");
            button2 = null;
        }
        r1.addView(button2);
        r1.addView(small("Menor −", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildEditBar.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PadView padView = ControllerActivity.this.pad;
                if (padView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView = null;
                }
                padView.scaleSelected(0.9f);
            }
        }));
        r1.addView(small("Maior +", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildEditBar.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PadView padView = ControllerActivity.this.pad;
                if (padView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView = null;
                }
                padView.scaleSelected(1.1f);
            }
        }));
        bar.addView(r1);
        LinearLayout r2 = new LinearLayout(this);
        this.btnFloat = small("", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildEditBar.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PadView padView = ControllerActivity.this.pad;
                if (padView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView = null;
                }
                padView.toggleFloating();
                ControllerActivity.this.updateEditBar();
            }
        });
        Button button3 = this.btnFloat;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnFloat");
        } else {
            button = button3;
        }
        r2.addView(button);
        r2.addView(small("Restaurar", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildEditBar.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PadView padView = ControllerActivity.this.pad;
                if (padView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView = null;
                }
                padView.resetLayout();
                ControllerActivity.this.updateEditBar();
            }
        }));
        r2.addView(small("Concluir", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildEditBar.7
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.showConfig();
            }
        }));
        bar.addView(r2);
        return bar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateEditBar() {
        String nm;
        PadView padView = this.pad;
        PadView padView2 = null;
        if (padView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView = null;
        }
        String id = padView.getSelectedId();
        if (Intrinsics.areEqual(id, "stick")) {
            nm = "Analógico";
        } else {
            PadView padView3 = this.pad;
            if (padView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pad");
                padView3 = null;
            }
            PadView.Item item = padView3.item(id == null ? "" : id);
            nm = item != null ? item.getLabel() : null;
        }
        TextView textView = this.tvSel;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSel");
            textView = null;
        }
        textView.setText(nm == null ? "Toque num item para editar (arraste para mover)" : "Selecionado: " + nm);
        Button button = this.btnSelToggle;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSelToggle");
            button = null;
        }
        button.setVisibility(nm == null ? 4 : 0);
        Button button2 = this.btnSelToggle;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSelToggle");
            button2 = null;
        }
        PadView padView4 = this.pad;
        if (padView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView4 = null;
        }
        button2.setText(padView4.selectedEnabled() ? "Ativo ✓ (tocar desativa)" : "Desativado (tocar ativa)");
        Button button3 = this.btnFloat;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnFloat");
            button3 = null;
        }
        PadView padView5 = this.pad;
        if (padView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
        } else {
            padView2 = padView5;
        }
        button3.setText(padView2.getStickFloating() ? "Analógico: flutuante" : "Analógico: fixo");
    }

    private final View buildConfig() {
        TextView textView;
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(dp(16), dp(30), dp(16), dp(8));
        root.setBackground(Ui.INSTANCE.screenBg());
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(1);
        header.addView(Ui.INSTANCE.title(this, "🕹  Modo controle", "Este celular vira um controle e envia por Wi-Fi. Direita → porta 5555, esquerda → porta 5558."));
        LinearLayout pConn = Ui.INSTANCE.page(this);
        LinearLayout pBtn = Ui.INSTANCE.page(this);
        LinearLayout pGp = Ui.INSTANCE.page(this);
        LinearLayout pAx = Ui.INSTANCE.page(this);
        LinearLayout p6 = Ui.INSTANCE.page(this);
        LinearLayout pSp = Ui.INSTANCE.page(this);
        LinearLayout conn = Ui.INSTANCE.section(this, "📡", "Conexão", "Um único IP: o do PC (driver WaterVR) ou o do celular do headset (Sala VR).");
        conn.addView(Ui.label$default(Ui.INSTANCE, this, "IP de destino — vazio = não enviar. Para enviar a dois destinos, separe por vírgula (o 1º é o PC).", 0.0f, 0, 12, null));
        this.etPc = Ui.input$default(Ui.INSTANCE, this, "ex.: 192.168.100.108", destinationText(), false, 8, null);
        EditText editText = this.etPc;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPc");
            editText = null;
        }
        conn.addView(editText);
        pConn.addView(conn);
        DevicesSection it = new DevicesSection(this, new Function0<Set<String>>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.1
            @Override // kotlin.jvm.functions.Function0
            public final Set<String> invoke() {
                return ControllerActivity.this.connectedIps();
            }
        }, new Function1<Discovery.Peer, Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Discovery.Peer peer) {
                invoke2(peer);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Discovery.Peer p) {
                Intrinsics.checkNotNullParameter(p, "p");
                ControllerActivity.this.onPeerAuthorized(p);
            }
        });
        pConn.addView(it.getView());
        this.devices = it;
        this.btnHand = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SharedPreferences sharedPreferences = ControllerActivity.this.prefs;
                SharedPreferences sharedPreferences2 = null;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    sharedPreferences = null;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                SharedPreferences sharedPreferences3 = ControllerActivity.this.prefs;
                if (sharedPreferences3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                editorEdit.putBoolean("left", !sharedPreferences2.getBoolean("left", false)).apply();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        this.btnLayout = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PadView padView = ControllerActivity.this.pad;
                PadView padView2 = null;
                if (padView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView = null;
                }
                PadView padView3 = ControllerActivity.this.pad;
                if (padView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                    padView3 = null;
                }
                padView.setLayout(1 - padView3.getLayout());
                SharedPreferences sharedPreferences = ControllerActivity.this.prefs;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    sharedPreferences = null;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                PadView padView4 = ControllerActivity.this.pad;
                if (padView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pad");
                } else {
                    padView2 = padView4;
                }
                editorEdit.putInt("layout", padView2.getLayout()).apply();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        this.btnVolUp = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.6
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SharedPreferences sharedPreferences = ControllerActivity.this.prefs;
                SharedPreferences sharedPreferences2 = null;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    sharedPreferences = null;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                SharedPreferences sharedPreferences3 = ControllerActivity.this.prefs;
                if (sharedPreferences3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                editorEdit.putInt("volUp", (sharedPreferences2.getInt("volUp", 2) + 1) % ControllerActivity.this.names.length).apply();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        this.btnVolDown = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.7
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SharedPreferences sharedPreferences = ControllerActivity.this.prefs;
                SharedPreferences sharedPreferences2 = null;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    sharedPreferences = null;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                SharedPreferences sharedPreferences3 = ControllerActivity.this.prefs;
                if (sharedPreferences3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                editorEdit.putInt("volDown", (sharedPreferences2.getInt("volDown", 0) + 1) % ControllerActivity.this.names.length).apply();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        LinearLayout opts = Ui.INSTANCE.section(this, "🎚", "Mão, layout e volume", "Qual mão este controle representa e o que os botões de volume fazem.");
        opts.addView(Ui.label$default(Ui.INSTANCE, this, "Layout dos botões na tela", 0.0f, 0, 12, null));
        Button button = this.btnLayout;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnLayout");
            button = null;
        }
        opts.addView(button);
        opts.addView(Ui.label$default(Ui.INSTANCE, this, "Botões de volume (mapeáveis)", 0.0f, 0, 12, null));
        Button button2 = this.btnVolUp;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVolUp");
            button2 = null;
        }
        opts.addView(button2);
        Button button3 = this.btnVolDown;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVolDown");
            button3 = null;
        }
        opts.addView(button3);
        pBtn.addView(opts);
        this.btnTable = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.8
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SharedPreferences sharedPreferences = ControllerActivity.this.prefs;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    sharedPreferences = null;
                }
                sharedPreferences.edit().putBoolean("table", !ControllerActivity.this.tableOn()).apply();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        this.btnTableTop = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.9
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SharedPreferences sharedPreferences = ControllerActivity.this.prefs;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    sharedPreferences = null;
                }
                sharedPreferences.edit().putInt("tabletop", 1 - ControllerActivity.this.tableTop()).apply();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        this.btnTableHands = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.10
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SharedPreferences sharedPreferences = ControllerActivity.this.prefs;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("prefs");
                    sharedPreferences = null;
                }
                sharedPreferences.edit().putInt("tablehands", (ControllerActivity.this.tableHands() + 1) % 3).apply();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        LinearLayout tbl = Ui.INSTANCE.section(this, "🪑", "Modo mesa (celular deitado)", "Deixe o celular solto sobre a mesa, na horizontal, com as costas para baixo. A tela vira o controle (botões + analógico); a rotação do celular não é usada.");
        Button button4 = this.btnTable;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnTable");
            button4 = null;
        }
        tbl.addView(button4);
        Button button5 = this.btnTableTop;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnTableTop");
            button5 = null;
        }
        tbl.addView(button5);
        Button button6 = this.btnTableHands;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnTableHands");
            button6 = null;
        }
        tbl.addView(button6);
        tbl.addView(Ui.INSTANCE.label(this, "Com “Ambas”, a metade esquerda da tela é o controle esquerdo (porta 5558) e a direita é o direito (porta 5555), ao mesmo tempo. Toque em Abrir controle para ver.", 12.0f, Ui.INSTANCE.getMUTED()));
        pBtn.addView(tbl);
        LinearLayout edit = Ui.INSTANCE.section(this, "✏️", "Botões na tela", "Ative/desative, mova e redimensione cada botão; analógico fixo ou flutuante.");
        edit.addView(Ui.label$default(Ui.INSTANCE, this, "Botões na tela", 0.0f, 0, 12, null));
        edit.addView(Ui.INSTANCE.label(this, "Ative/desative cada botão e o analógico, mude posição e tamanho, e escolha analógico fixo ou flutuante (arrasta em qualquer lugar vazio da tela; o dedo fica preso ao analógico até soltar).", 12.0f, Ui.INSTANCE.getMUTED()));
        edit.addView(Ui.button$default(Ui.INSTANCE, this, "Editar botões e analógico", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.11
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.padOpened = true;
                ControllerActivity.this.showPad(true);
            }
        }, 4, null));
        pBtn.addView(edit);
        LinearLayout gp = Ui.INSTANCE.section(this, "🎮", "Gamepad", "Um mapeamento só: o que você mapear em “Mapear gamepad” vale no Moonlight, na Sala VR e aqui.");
        gp.addView(Ui.label$default(Ui.INSTANCE, this, "Gamepad ligado ao celular (USB, Bluetooth ou outro; Joy-Con e Pro Controller também)", 0.0f, 0, 12, null));
        this.tvPads = Ui.INSTANCE.label(this, "", 13.0f, -1);
        TextView textView2 = this.tvPads;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPads");
            textView2 = null;
        }
        gp.addView(textView2);
        gp.addView(Ui.INSTANCE.label(this, "Os botões do gamepad viram os botões do controle pelo mapeamento global (RT = Trigger, RB = Grip, LB = R2, A/B/X/Y, Start, L3). Só valem os botões que estiverem ativos na tela de edição.", 12.0f, Ui.INSTANCE.getMUTED()));
        this.btnStickSrc = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.12
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.cycleStickSource();
            }
        }, 4, null);
        Button button7 = this.btnStickSrc;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnStickSrc");
            button7 = null;
        }
        gp.addView(button7);
        gp.addView(Ui.INSTANCE.button(this, "Mapear gamepad e inverter analógicos (vale para tudo)", true, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.13
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.startActivity(new Intent(ControllerActivity.this, (Class<?>) GamepadMapActivity.class));
            }
        }));
        pGp.addView(gp);
        LinearLayout axc = Ui.INSTANCE.section(this, "🧭", "Eixos do celular", "Escolha qual eixo faz o quê e inverta cada um.");
        axc.addView(Ui.label$default(Ui.INSTANCE, this, "Eixos do celular-controle (escolha qual eixo faz o quê e inverta cada um)", 0.0f, 0, 12, null));
        for (int eixo = 0; eixo < 3; eixo++) {
            final int o = eixo;
            LinearLayout row = new LinearLayout(this);
            Button b1 = small("", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity$buildConfig$b1$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ControllerActivity.this.axSrc[o] = (ControllerActivity.this.axSrc[o] + 1) % 3;
                    ControllerActivity.this.saveAxes();
                    ControllerActivity.this.refreshLabels();
                }
            });
            Button b2 = small("", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity$buildConfig$b2$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ControllerActivity.this.axInv[o] = !ControllerActivity.this.axInv[o];
                    ControllerActivity.this.saveAxes();
                    ControllerActivity.this.refreshLabels();
                }
            });
            this.btnAx[o] = b1;
            this.btnAxInv[o] = b2;
            row.addView(b1);
            row.addView(b2);
            axc.addView(row);
        }
        axc.addView(Ui.button$default(Ui.INSTANCE, this, "Restaurar eixos", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.14
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                for (int i = 0; i < 3; i++) {
                    ControllerActivity.this.axSrc[i] = i;
                    ControllerActivity.this.axInv[i] = false;
                }
                ControllerActivity.this.saveAxes();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null));
        pAx.addView(axc);
        LinearLayout six = Ui.INSTANCE.section(this, "📍", "Posição (6DoF)", "ARCore (câmera deste celular) ou bolinhas lidas pelo celular do headset.");
        six.addView(Ui.label$default(Ui.INSTANCE, this, "Posição (6DoF) do celular-controle", 0.0f, 0, 12, null));
        this.btn6 = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.15
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.cyclePosMode();
            }
        }, 4, null);
        Button button8 = this.btn6;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btn6");
            button8 = null;
        }
        six.addView(button8);
        six.addView(Ui.INSTANCE.label(this, "ARCore: a câmera deste celular mede a posição (app na tela, câmera e luz). Bolinhas (prévia): este celular mostra bolinhas e o celular do HEADSET as lê. Em qualquer modo 6DoF o Arm Model é desligado só para este controle. Segure o celular na vertical, com o TOPO para a frente, e toque em Recentrar.", 12.0f, Ui.INSTANCE.getMUTED()));
        for (int eixo2 = 0; eixo2 < 3; eixo2++) {
            final int o2 = eixo2;
            LinearLayout row2 = new LinearLayout(this);
            Button b3 = small("", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity$buildConfig$b1$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ControllerActivity.this.st.getPSrc()[o2] = (ControllerActivity.this.st.getPSrc()[o2] + 1) % 3;
                    ControllerActivity.this.savePos6();
                    ControllerActivity.this.refreshLabels();
                }
            });
            Button b4 = small("", new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity$buildConfig$b2$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ControllerActivity.this.st.getPInv()[o2] = !ControllerActivity.this.st.getPInv()[o2];
                    ControllerActivity.this.savePos6();
                    ControllerActivity.this.refreshLabels();
                }
            });
            this.btnP6Ax[o2] = b3;
            row2.addView(b3);
            row2.addView(b4);
            six.addView(row2);
            this.posInvBtn[o2] = b4;
        }
        this.btnP6Scale = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.16
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                float k = ControllerActivity.this.st.getPScale();
                ControllerActivity.this.st.setPScale(k >= 2.9f ? 0.5f : 0.25f + k);
                ControllerActivity.this.savePos6();
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        Button button9 = this.btnP6Scale;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnP6Scale");
            button9 = null;
        }
        six.addView(button9);
        p6.addView(six);
        LinearLayout sp = Ui.INSTANCE.section(this, "✒️", "S Pen", "A S Pen vira um segundo controle ao ser removida do celular.");
        sp.addView(Ui.label$default(Ui.INSTANCE, this, "S Pen (Galaxy S Ultra)", 0.0f, 0, 12, null));
        this.btnSPen = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.17
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SPenBridge.INSTANCE.setEnabled(!SPenBridge.INSTANCE.getEnabled());
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        this.btnSPenHand = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.18
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SPenBridge.INSTANCE.setHandMode((SPenBridge.INSTANCE.getHandMode() + 1) % 3);
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        this.btnSPenGain = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.19
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                float g = SPenBridge.INSTANCE.getGain();
                SPenBridge.INSTANCE.setGain(g >= 3.9f ? 0.25f : 1.5f * g);
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        this.btnSPenMode = Ui.button$default(Ui.INSTANCE, this, "", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.20
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SPenBridge.INSTANCE.setButtonMode(1 - SPenBridge.INSTANCE.getButtonMode());
                ControllerActivity.this.refreshLabels();
            }
        }, 4, null);
        Button button10 = this.btnSPen;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSPen");
            button10 = null;
        }
        sp.addView(button10);
        Button button11 = this.btnSPenHand;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSPenHand");
            button11 = null;
        }
        sp.addView(button11);
        Button button12 = this.btnSPenGain;
        if (button12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSPenGain");
            button12 = null;
        }
        sp.addView(button12);
        Button button13 = this.btnSPenMode;
        if (button13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSPenMode");
            button13 = null;
        }
        sp.addView(button13);
        sp.addView(Ui.button$default(Ui.INSTANCE, this, "Recentrar S Pen", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.21
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SPenBridge.INSTANCE.recenter();
            }
        }, 4, null));
        sp.addView(Ui.INSTANCE.label(this, "Tire a S Pen do celular com o WaterVR aberto: ela vira um controle (mova no ar para os lados/cima/baixo; botão lateral = trigger). Vale na Sala VR e no SteamVR (3DoF/6DoF).", 12.0f, Ui.INSTANCE.getMUTED()));
        pSp.addView(SPenBridge.INSTANCE.sdkPresent() ? sp : Ui.INSTANCE.label(this, SPenBridge.MISSING, 13.0f, -1));
        refreshLabels();
        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(0);
        this.btnStart = Ui.INSTANCE.button(this, "▶ Iniciar transmissão", true, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.22
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (ControllerActivity.this.sender == null) {
                    ControllerActivity.this.startSending();
                } else {
                    ControllerActivity.this.stopSending();
                }
                ControllerActivity.this.refresh();
            }
        });
        this.btnOpen = Ui.button$default(Ui.INSTANCE, this, "Abrir controle", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.23
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ControllerActivity.this.padOpened = true;
                ControllerActivity.this.showPad(false);
            }
        }, 4, null);
        Button button14 = this.btnStart;
        if (button14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnStart");
            button14 = null;
        }
        actions.addView(button14, new LinearLayout.LayoutParams(0, -2, 1.0f));
        header.addView(actions);
        LinearLayout handRow = new LinearLayout(this);
        handRow.setOrientation(0);
        Button button15 = this.btnHand;
        if (button15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnHand");
            button15 = null;
        }
        LinearLayout.LayoutParams $this$buildConfig_u24lambda_u2422 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$buildConfig_u24lambda_u2422.rightMargin = dp(6);
        Unit unit = Unit.INSTANCE;
        handRow.addView(button15, $this$buildConfig_u24lambda_u2422);
        Button button16 = this.btnOpen;
        if (button16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnOpen");
            button16 = null;
        }
        LinearLayout.LayoutParams $this$buildConfig_u24lambda_u2423 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        $this$buildConfig_u24lambda_u2423.leftMargin = dp(6);
        Unit unit2 = Unit.INSTANCE;
        handRow.addView(button16, $this$buildConfig_u24lambda_u2423);
        header.addView(handRow);
        header.addView(Ui.button$default(Ui.INSTANCE, this, "🎯 Recentrar (apontar para a frente)", false, new Function0<Unit>() { // from class: com.stormvr.app.ControllerActivity.buildConfig.26
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PhoneOrientation phoneOrientation = ControllerActivity.this.ori;
                if (phoneOrientation == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ori");
                    phoneOrientation = null;
                }
                phoneOrientation.recenter();
                ArPose6 arPose6 = ControllerActivity.this.ar;
                if (arPose6 != null) {
                    arPose6.recenter();
                }
            }
        }, 4, null));
        this.tvStatus = Ui.INSTANCE.label(this, "", 13.0f, -1);
        TextView textView3 = this.tvStatus;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView = null;
        } else {
            textView = textView3;
        }
        header.addView(textView);
        root.addView(Ui.tabs$default(Ui.INSTANCE, this, CollectionsKt.listOf(new Pair[]{TuplesKt.to("📡 Conexão", pConn), TuplesKt.to("🔘 Botões", pBtn), TuplesKt.to("🎮 Gamepad", pGp), TuplesKt.to("🧭 Eixos", pAx), TuplesKt.to("📍 6DoF", p6), TuplesKt.to("✒️ S Pen", pSp)}), 0, header, 0, 16, null), new LinearLayout.LayoutParams(-1, 0, 1.0f));
        return root;
    }

    private final String mapText(String id) {
        int m = gpMap(id);
        if (m < 0) {
            return "(sem mapeamento)";
        }
        if (m < 10000) {
            String strKeyCodeToString = KeyEvent.keyCodeToString(m);
            Intrinsics.checkNotNullExpressionValue(strKeyCodeToString, "keyCodeToString(...)");
            String what = StringsKt.removePrefix(strKeyCodeToString, (CharSequence) "KEYCODE_");
            return what;
        }
        String what2 = "eixo " + MotionEvent.axisToString(m - 10000);
        return what2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshLabels() {
        Button button = this.btnTable;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnTable");
            button = null;
        }
        button.setText(tableOn() ? "Modo mesa: LIGADO" : "Modo mesa: desligado");
        Button button3 = this.btnTableTop;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnTableTop");
            button3 = null;
        }
        button3.setText("Topo do celular: " + (tableTop() == 0 ? "◀ ESQUERDA" : "DIREITA ▶") + "  (toque para trocar)");
        Button button4 = this.btnTableHands;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnTableHands");
            button4 = null;
        }
        button4.setText("Controla: " + new String[]{"mão DIREITA", "mão ESQUERDA", "AS DUAS mãos"}[tableHands()] + "  (toque para trocar)");
        Button button5 = this.btnHand;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnHand");
            button5 = null;
        }
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        button5.setText(sharedPreferences.getBoolean("left", false) ? "Mão ESQUERDA" : "Mão DIREITA");
        Button button6 = this.btnLayout;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnLayout");
            button6 = null;
        }
        PadView padView = this.pad;
        if (padView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView = null;
        }
        button6.setText(padView.getLayout() == 1 ? "Espelhado (canhoto)" : "Padrão (analógico à esquerda)");
        Button button7 = this.btnVolUp;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVolUp");
            button7 = null;
        }
        String[] strArr = this.names;
        SharedPreferences sharedPreferences2 = this.prefs;
        if (sharedPreferences2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences2 = null;
        }
        button7.setText("Volume + → " + strArr[sharedPreferences2.getInt("volUp", 2) % this.names.length]);
        Button button8 = this.btnVolDown;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVolDown");
            button8 = null;
        }
        String[] strArr2 = this.names;
        SharedPreferences sharedPreferences3 = this.prefs;
        if (sharedPreferences3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences3 = null;
        }
        button8.setText("Volume − → " + strArr2[sharedPreferences3.getInt("volDown", 0) % this.names.length]);
        Button button9 = this.btnStickSrc;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnStickSrc");
            button9 = null;
        }
        button9.setText("Analógico da tela ← " + this.stickNames[stickSource()] + " (toque para trocar)");
        Button button10 = this.btn6;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btn6");
            button10 = null;
        }
        button10.setText(!new Prefs(this).getDevPhone6dof() ? "Posição 6DoF: DESATIVADA (libere em Configurações › Desenvolvedor)" : "Posição: " + new String[]{"desligada (3DoF)", "ARCore (câmera deste celular)", "Bolinhas (lidas pelo celular do headset) — prévia"}[posMode()] + "  (toque para trocar)");
        for (int o = 0; o < 3; o++) {
            Button button11 = this.btnAx[o];
            if (button11 != null) {
                button11.setText(this.axNames[o] + " ← " + this.axNames[this.axSrc[o]]);
            }
            Button button12 = this.btnAxInv[o];
            if (button12 != null) {
                button12.setText(this.axInv[o] ? "Inverter: SIM" : "Inverter: não");
            }
            Button button13 = this.btnP6Ax[o];
            if (button13 != null) {
                button13.setText("Posição " + this.p6Names[o] + " ← " + this.p6Names[this.st.getPSrc()[o]]);
            }
            Button button14 = this.posInvBtn[o];
            if (button14 != null) {
                button14.setText(this.st.getPInv()[o] ? "Inverter: SIM" : "Inverter: não");
            }
        }
        Button button15 = this.btnP6Scale;
        if (button15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnP6Scale");
            button15 = null;
        }
        String str = String.format("Escala da posição: %.2fx (toque para mudar)", Arrays.copyOf(new Object[]{Float.valueOf(this.st.getPScale())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        button15.setText(str);
        Button button16 = this.btnSPen;
        if (button16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSPen");
            button16 = null;
        }
        button16.setText(SPenBridge.INSTANCE.getEnabled() ? "S Pen como controle: LIGADA" : "S Pen como controle: desligada");
        Button button17 = this.btnSPenHand;
        if (button17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSPenHand");
            button17 = null;
        }
        button17.setText("S Pen: mão " + new String[]{"AUTOMÁTICA (oposta à do celular)", "DIREITA", "ESQUERDA"}[SPenBridge.INSTANCE.getHandMode()] + " (toque para trocar)");
        Button button18 = this.btnSPenGain;
        if (button18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSPenGain");
            button18 = null;
        }
        String str2 = String.format("Sensibilidade da S Pen: %.2fx (toque para mudar)", Arrays.copyOf(new Object[]{Float.valueOf(SPenBridge.INSTANCE.getGain())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        button18.setText(str2);
        Button button19 = this.btnSPenMode;
        if (button19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSPenMode");
        } else {
            button2 = button19;
        }
        button2.setText(SPenBridge.INSTANCE.getButtonMode() == 0 ? "Botão lateral: trigger direto" : "Botão lateral: clique = trigger, segurar = só mirar");
    }

    private final void applyTableOrientation(boolean on) {
        int i;
        if (on) {
            i = tableTop() == 0 ? 0 : 8;
        } else {
            i = 1;
        }
        setRequestedOrientation(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showConfig() {
        applyTableOrientation(false);
        LinearLayout linearLayout = this.dualRoot;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dualRoot");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        PadView padView = this.pad;
        if (padView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView = null;
        }
        padView.setEditMode(false);
        LinearLayout linearLayout2 = this.editBar;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editBar");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        FrameLayout frameLayout = this.padRoot;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padRoot");
            frameLayout = null;
        }
        frameLayout.setVisibility(8);
        View view2 = this.cfgView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cfgView");
        } else {
            view = view2;
        }
        view.setVisibility(0);
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPad(boolean edit) {
        boolean table = tableOn() && !edit;
        applyTableOrientation(table);
        boolean dual = table && tableHands() == 2;
        LinearLayout linearLayout = this.dualRoot;
        PadView padView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dualRoot");
            linearLayout = null;
        }
        linearLayout.setVisibility(dual ? 0 : 8);
        PadView padView2 = this.pad;
        if (padView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView2 = null;
        }
        padView2.setVisibility(dual ? 8 : 0);
        if (dual) {
            PadView padView3 = this.padL;
            if (padView3 != null) {
                padView3.setInfo("Mesa · ESQUERDA");
            }
            PadView padView4 = this.padR;
            if (padView4 != null) {
                padView4.setInfo("Mesa · DIREITA");
            }
            PadView padView5 = this.padL;
            if (padView5 != null) {
                padView5.invalidate();
            }
            PadView padView6 = this.padR;
            if (padView6 != null) {
                padView6.invalidate();
            }
        }
        PadView padView7 = this.pad;
        if (padView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView7 = null;
        }
        padView7.setEditMode(edit);
        LinearLayout linearLayout2 = this.editBar;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editBar");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(edit ? 0 : 8);
        if (edit) {
            updateEditBar();
        }
        View view = this.cfgView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cfgView");
            view = null;
        }
        view.setVisibility(8);
        FrameLayout frameLayout = this.padRoot;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padRoot");
            frameLayout = null;
        }
        frameLayout.setVisibility(0);
        PadView padView8 = this.pad;
        if (padView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
        } else {
            padView = padView8;
        }
        padView.invalidate();
    }

    private final int posMode() {
        if (!new Prefs(this).getDevPhone6dof()) {
            return 0;
        }
        SharedPreferences sharedPreferences = this.prefs;
        SharedPreferences sharedPreferences2 = null;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        if (sharedPreferences.contains("pos_mode")) {
            SharedPreferences sharedPreferences3 = this.prefs;
            if (sharedPreferences3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                sharedPreferences2 = sharedPreferences3;
            }
            return RangesKt.coerceIn(sharedPreferences2.getInt("pos_mode", 0), 0, 2);
        }
        SharedPreferences sharedPreferences4 = this.prefs;
        if (sharedPreferences4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
        } else {
            sharedPreferences2 = sharedPreferences4;
        }
        return sharedPreferences2.getBoolean("sixdof", false) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cyclePosMode() {
        if (!new Prefs(this).getDevPhone6dof()) {
            Toast.makeText(this, "6DoF do controle está DESATIVADO. Libere em Configurações › Desenvolvedor (experimental).", 1).show();
            return;
        }
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("pos_mode", (posMode() + 1) % 3).apply();
        applyPosMode();
        refreshLabels();
    }

    private final void applyPosMode() {
        int m = posMode();
        PadView padView = this.pad;
        if (padView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView = null;
        }
        padView.setDots(m == 2);
        Window window = getWindow();
        WindowManager.LayoutParams $this$applyPosMode_u24lambda_u2424 = getWindow().getAttributes();
        $this$applyPosMode_u24lambda_u2424.screenBrightness = m == 2 ? 1.0f : -1.0f;
        window.setAttributes($this$applyPosMode_u24lambda_u2424);
        if (m != 1) {
            ArPose6 arPose6 = this.ar;
            if (arPose6 != null) {
                arPose6.stop();
            }
            this.ar = null;
        } else if (this.sender != null) {
            start6dof();
        }
        this.st.setHasPos(false);
    }

    private final void loadAxes() {
        PadView padView;
        int i = 0;
        while (true) {
            padView = null;
            SharedPreferences sharedPreferences = null;
            if (i >= 3) {
                break;
            }
            int[] iArr = this.axSrc;
            SharedPreferences sharedPreferences2 = this.prefs;
            if (sharedPreferences2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences2 = null;
            }
            iArr[i] = RangesKt.coerceIn(sharedPreferences2.getInt("axs" + i, i), 0, 2);
            boolean[] zArr = this.axInv;
            SharedPreferences sharedPreferences3 = this.prefs;
            if (sharedPreferences3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences3 = null;
            }
            zArr[i] = sharedPreferences3.getBoolean("axi" + i, false);
            int[] pSrc = this.st.getPSrc();
            SharedPreferences sharedPreferences4 = this.prefs;
            if (sharedPreferences4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences4 = null;
            }
            pSrc[i] = RangesKt.coerceIn(sharedPreferences4.getInt("p6s" + i, i), 0, 2);
            boolean[] pInv = this.st.getPInv();
            SharedPreferences sharedPreferences5 = this.prefs;
            if (sharedPreferences5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                sharedPreferences = sharedPreferences5;
            }
            pInv[i] = sharedPreferences.getBoolean("p6i" + i, false);
            i++;
        }
        CtlState ctlState = this.st;
        SharedPreferences sharedPreferences6 = this.prefs;
        if (sharedPreferences6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences6 = null;
        }
        ctlState.setPScale(RangesKt.coerceIn(sharedPreferences6.getFloat("p6scale", 1.0f), 0.25f, 3.0f));
        PadView padView2 = this.pad;
        if (padView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
        } else {
            padView = padView2;
        }
        padView.setDots(posMode() == 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveAxes() {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        SharedPreferences.Editor e = sharedPreferences.edit();
        for (int i = 0; i < 3; i++) {
            e.putInt("axs" + i, this.axSrc[i]);
            e.putBoolean("axi" + i, this.axInv[i]);
        }
        e.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void savePos6() {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        SharedPreferences.Editor e = sharedPreferences.edit();
        for (int i = 0; i < 3; i++) {
            e.putInt("p6s" + i, this.st.getPSrc()[i]);
            e.putBoolean("p6i" + i, this.st.getPInv()[i]);
        }
        e.putFloat("p6scale", this.st.getPScale());
        e.apply();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        FrameLayout frameLayout = this.padRoot;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("padRoot");
            frameLayout = null;
        }
        if (frameLayout.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            showConfig();
        }
    }

    private final void start6dof() {
        if (posMode() != 1 || this.ar != null) {
            return;
        }
        if (checkSelfPermission("android.permission.CAMERA") != 0) {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 71);
            return;
        }
        ControllerActivity controllerActivity = this;
        PhoneOrientation phoneOrientation = this.ori;
        FrameLayout frameLayout = null;
        if (phoneOrientation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ori");
            phoneOrientation = null;
        }
        ArPose6 a = new ArPose6(controllerActivity, phoneOrientation, this.st);
        FrameLayout frameLayout2 = this.root;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout = frameLayout2;
        }
        if (a.start(frameLayout)) {
            this.ar = a;
        } else {
            Toast.makeText(this, a.getStatus(), 1).show();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 71) {
            if (!(!(grantResults.length == 0)) || grantResults[0] != 0) {
                Toast.makeText(this, "Sem permissão de câmera o 6DoF não funciona.", 1).show();
            } else {
                start6dof();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startSending() {
        PhoneOrientation phoneOrientation;
        PhoneOrientation phoneOrientation2;
        PhoneOrientation phoneOrientation3;
        boolean table = tableOn();
        boolean leftHand = true;
        PadView padView = null;
        if (!table) {
            PhoneOrientation phoneOrientation4 = this.ori;
            if (phoneOrientation4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ori");
                phoneOrientation4 = null;
            }
            if (!phoneOrientation4.available()) {
                Toast.makeText(this, "Sem sensor de rotação neste aparelho.", 1).show();
                return;
            }
        }
        EditText editText = this.etPc;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPc");
            editText = null;
        }
        Iterable $this$map$iv = KtDefaults.split((CharSequence) editText.getText().toString(), new char[]{',', ';', ' '}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List dest = (List) destination$iv$iv2;
        if (dest.isEmpty()) {
            Toast.makeText(this, "Informe o IP de destino (PC ou celular do headset).", 0).show();
            return;
        }
        String pc = (String) dest.get(0);
        String str = (String) CollectionsKt.getOrNull(dest, 1);
        String hmd = str == null ? "" : str;
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString("pc", KtDefaults.joinToString(dest, ", ", null, null, 0, null, null, 62, null)).remove("hmd").apply();
        new Prefs(this).setHost(pc);
        Object systemService = getApplicationContext().getSystemService("wifi");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager wm = (WifiManager) systemService;
        int mode = Build.VERSION.SDK_INT >= 29 ? 4 : 3;
        WifiManager.WifiLock $this$startSending_u24lambda_u2427 = wm.createWifiLock(mode, "stormvr:ctl");
        $this$startSending_u24lambda_u2427.acquire();
        this.wifiLock = $this$startSending_u24lambda_u2427;
        if (table && tableHands() == 2) {
            PhoneOrientation phoneOrientation5 = this.ori;
            if (phoneOrientation5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ori");
                phoneOrientation2 = null;
            } else {
                phoneOrientation2 = phoneOrientation5;
            }
            ControllerSender sl = new ControllerSender(phoneOrientation2, this.stL, pc, hmd, true, 100, this.axSrc, this.axInv);
            sl.setFixedPose(true);
            PhoneOrientation phoneOrientation6 = this.ori;
            if (phoneOrientation6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ori");
                phoneOrientation3 = null;
            } else {
                phoneOrientation3 = phoneOrientation6;
            }
            ControllerSender it2 = new ControllerSender(phoneOrientation3, this.stR, pc, hmd, false, 100, this.axSrc, this.axInv);
            it2.setFixedPose(true);
            this.senderL = sl;
            this.sender = it2;
            sl.start();
            it2.start();
            KeepAliveService.INSTANCE.start(this, "Controle (mesa, duas mãos) enviando ao PC");
            PadView padView2 = this.pad;
            if (padView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pad");
            } else {
                padView = padView2;
            }
            padView.setInfo("Controle ativo (mesa · duas mãos)");
            Toast.makeText(this, "Transmissão iniciada (mesa · duas mãos). Toque em \"Abrir controle\".", 0).show();
            return;
        }
        if (!table) {
            SharedPreferences sharedPreferences2 = this.prefs;
            if (sharedPreferences2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences2 = null;
            }
            leftHand = sharedPreferences2.getBoolean("left", false);
        } else if (tableHands() != 1) {
            leftHand = false;
        }
        PhoneOrientation phoneOrientation7 = this.ori;
        if (phoneOrientation7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ori");
            phoneOrientation = null;
        } else {
            phoneOrientation = phoneOrientation7;
        }
        ControllerSender it3 = new ControllerSender(phoneOrientation, this.st, pc, hmd, leftHand, 100, this.axSrc, this.axInv);
        it3.setFixedPose(table);
        this.sender = it3;
        it3.start();
        KeepAliveService.INSTANCE.start(this, "Controle do celular enviando ao PC");
        PadView padView3 = this.pad;
        if (padView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
        } else {
            padView = padView3;
        }
        padView.setInfo("Controle ativo (" + (leftHand ? "esquerda" : "direita") + (table ? " · mesa" : "") + ")");
        if (!table) {
            start6dof();
        }
        Toast.makeText(this, "Transmissão iniciada. Toque em \"Abrir controle\".", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopSending() {
        ControllerSender controllerSender = this.sender;
        if (controllerSender != null) {
            controllerSender.shutdown();
        }
        this.sender = null;
        ControllerSender controllerSender2 = this.senderL;
        if (controllerSender2 != null) {
            controllerSender2.shutdown();
        }
        this.senderL = null;
        this.stL.setPadBits(0);
        this.stR.setPadBits(0);
        this.stL.setPadX(0.0f);
        this.stL.setPadY(0.0f);
        this.stR.setPadX(0.0f);
        this.stR.setPadY(0.0f);
        if (!BtForward.INSTANCE.getEnabled()) {
            KeepAliveService.INSTANCE.stop(this);
        }
        try {
            WifiManager.WifiLock wifiLock = this.wifiLock;
            if (wifiLock != null) {
                wifiLock.release();
            }
        } catch (Exception e) {
        }
        this.wifiLock = null;
        this.st.setVolBits(0);
        this.st.setGpBits(0);
        this.st.setPadBits(0);
        ArPose6 arPose6 = this.ar;
        if (arPose6 != null) {
            arPose6.stop();
        }
        this.ar = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    public final void refresh() {
        String str;
        String str2;
        String str3;
        String str4;
        String status;
        Button button = this.btnStart;
        PadView padView = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnStart");
            button = null;
        }
        button.setText(this.sender == null ? "▶ Iniciar transmissão" : "■ Parar transmissão");
        Button button2 = this.btnOpen;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnOpen");
            button2 = null;
        }
        button2.setText(this.padOpened ? "Voltar ao controle" : "Abrir controle");
        ControllerSender s = this.sender;
        TextView textView = this.tvStatus;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView = null;
        }
        if (s == null) {
            str = "○ Parado";
        } else {
            str = String.format("● Enviando %.0f pacotes/s (total %d)", Arrays.copyOf(new Object[]{Float.valueOf(s.getRateHz()), Long.valueOf(s.getSent())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        if (s == null) {
            str2 = "";
        } else {
            if (s.getLastError().length() > 0) {
                str2 = "\n⚠ " + s.getLastError();
            } else {
                str2 = "";
            }
        }
        if (posMode() == 1) {
            ArPose6 arPose6 = this.ar;
            if (arPose6 == null || (status = arPose6.getStatus()) == null) {
                status = "6DoF: ligado (inicia com a transmissão)";
            }
            str3 = "\n" + status;
        } else {
            str3 = posMode() == 2 ? "\n6DoF por bolinhas: bolinhas visíveis na tela do controle" : "";
        }
        textView.setText(str + str2 + str3 + (SPenBridge.INSTANCE.sdkPresent() ? "\n" + SPenBridge.INSTANCE.getStatus() : ""));
        TextView textView2 = this.tvPads;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPads");
            textView2 = null;
        }
        textView2.setText(gamepadList());
        PadView padView2 = this.pad;
        if (padView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView2 = null;
        }
        if (s != null) {
            String str5 = String.format("Controle ativo · %.0f pct/s", Arrays.copyOf(new Object[]{Float.valueOf(s.getRateHz())}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            str4 = str5 + (this.st.getHasPos() ? " · 6DoF" : "") + " · Voltar = configuração";
        } else {
            str4 = "Transmissão PARADA · Voltar = configuração";
        }
        padView2.setInfo(str4);
        PadView padView3 = this.pad;
        if (padView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
        } else {
            padView = padView3;
        }
        padView.postInvalidate();
    }

    private final String gamepadList() {
        ArrayList l = new ArrayList();
        int[] deviceIds = InputDevice.getDeviceIds();
        Intrinsics.checkNotNullExpressionValue(deviceIds, "getDeviceIds(...)");
        for (int id : deviceIds) {
            InputDevice d = InputDevice.getDevice(id);
            if (d != null) {
                int s = d.getSources();
                if ((s & 1025) == 1025 || (s & 16777232) == 16777232) {
                    l.add("🎮 " + d.getName());
                }
            }
        }
        return l.isEmpty() ? "Nenhum gamepad conectado" : KtDefaults.joinToString(l, "\n", null, null, 0, null, null, 62, null);
    }

    private final boolean isPadSource(int source) {
        return (source & 1025) == 1025 || (source & 16777232) == 16777232;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x0076 A[ORIG_RETURN, RETURN] */
    private final int defaultMap(String id) {
        switch (id) {
            case "trigger":
                return 105;
            case "a":
                return 96;
            case "b":
                return 97;
            case "x":
                return 99;
            case "y":
                return 100;
            case "l3":
                return 106;
            case "r2":
                return 103;
            case "grip":
                return 102;
            case "start":
                return 108;
            default:
                return -1;
        }
    }

    private final int gpMap(String id) {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        return sharedPreferences.getInt("gpmap_" + id, defaultMap(id));
    }

    private final int stickSource() {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        return RangesKt.coerceIn(sharedPreferences.getInt("gpstick", 0), 0, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cycleStickSource() {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("gpstick", (stickSource() + 1) % this.stickNames.length).apply();
        recomputeGamepad();
        refreshLabels();
    }

    private final void startLearn(String id) {
        String label;
        String str;
        this.learning = id;
        ControllerActivity controllerActivity = this;
        if (Intrinsics.areEqual(id, "stick")) {
            str = "Mexa o analógico do gamepad";
        } else {
            PadView padView = this.pad;
            if (padView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pad");
                padView = null;
            }
            PadView.Item item = padView.item(id);
            if (item == null || (label = item.getLabel()) == null) {
                label = id;
            }
            str = "Aperte o botão do gamepad para " + label;
        }
        Toast.makeText(controllerActivity, str, 0).show();
        refreshLabels();
    }

    private final boolean axisDown(int axis) {
        return (axis >= 0 && axis < this.axes.length) && Math.abs(this.axes[axis]) > 0.5f;
    }

    private final boolean mappedDown(int m) {
        if (m < 0) {
            return false;
        }
        if (m >= 10000) {
            return axisDown(m - 10000);
        }
        if (this.keysDown.contains(Integer.valueOf(m))) {
            return true;
        }
        if (m == 105) {
            return axisDown(18) || axisDown(22);
        }
        if (m == 104) {
            return axisDown(17) || axisDown(23);
        }
        return false;
    }

    private final void recomputeGamepad() {
        int mask = 0;
        PadView padView = this.pad;
        PadView padView2 = null;
        if (padView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
            padView = null;
        }
        for (PadView.Item i : padView.getItems()) {
            if (i.getEnabled()) {
                mask |= i.getBit();
            }
        }
        this.st.setGpBits(GamepadMap.INSTANCE.vrBits() & mask);
        float x = 0.0f;
        float y = 0.0f;
        PadView padView3 = this.pad;
        if (padView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pad");
        } else {
            padView2 = padView3;
        }
        if (padView2.getStickEnabled()) {
            switch (stickSource()) {
                case 0:
                    x = GamepadMap.INSTANCE.analog(GamepadMap.Fn.LSX);
                    y = -GamepadMap.INSTANCE.analog(GamepadMap.Fn.LSY);
                    break;
                case 1:
                    x = GamepadMap.INSTANCE.analog(GamepadMap.Fn.RSX);
                    y = -GamepadMap.INSTANCE.analog(GamepadMap.Fn.RSY);
                    break;
                case 2:
                    x = this.axes[15];
                    float y2 = -this.axes[16];
                    if (this.keysDown.contains(21)) {
                        x = -1.0f;
                    }
                    if (this.keysDown.contains(22)) {
                        x = 1.0f;
                    }
                    if (this.keysDown.contains(19)) {
                        y2 = 1.0f;
                    }
                    y = y2;
                    if (this.keysDown.contains(20)) {
                        y = -1.0f;
                    }
                    break;
            }
        }
        if (Math.abs(x) < 0.12f) {
            x = 0.0f;
        }
        if (Math.abs(y) < 0.12f) {
            y = 0.0f;
        }
        this.st.setGpX(RangesKt.coerceIn(x, -1.0f, 1.0f));
        this.st.setGpY(RangesKt.coerceIn(y, -1.0f, 1.0f));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent ev0) {
        Intrinsics.checkNotNullParameter(ev0, "ev0");
        if (isPadSource(ev0.getSource()) && ev0.getKeyCode() != 24 && ev0.getKeyCode() != 25) {
            KeyEvent ev = GamepadMap.INSTANCE.translate(ev0);
            if (ev == null) {
                return true;
            }
            boolean down = ev.getAction() == 0;
            if (down) {
                this.keysDown.add(Integer.valueOf(ev.getKeyCode()));
            } else if (ev.getAction() == 1) {
                this.keysDown.remove(Integer.valueOf(ev.getKeyCode()));
            }
            recomputeGamepad();
            return true;
        }
        boolean down2 = super.dispatchKeyEvent(ev0);
        return down2;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (isPadSource(ev.getSource()) && ev.getAction() == 2) {
            GamepadMap.INSTANCE.onMotion(ev);
            InputDevice dev = ev.getDevice();
            if (dev != null) {
                for (InputDevice.MotionRange r : dev.getMotionRanges()) {
                    int length = this.axes.length;
                    int axis = r.getAxis();
                    boolean z = false;
                    if (axis >= 0 && axis < length) {
                        z = true;
                    }
                    if (z) {
                        this.axes[r.getAxis()] = ev.getAxisValue(r.getAxis());
                    }
                }
            }
            recomputeGamepad();
            return true;
        }
        return super.dispatchGenericMotionEvent(ev);
    }

    private final int volBit(int keyCode) {
        String str;
        int i;
        SharedPreferences sharedPreferences = null;
        if (keyCode == 24) {
            SharedPreferences sharedPreferences2 = this.prefs;
            if (sharedPreferences2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                sharedPreferences = sharedPreferences2;
            }
            str = "volUp";
            i = 2;
        } else {
            SharedPreferences sharedPreferences3 = this.prefs;
            if (sharedPreferences3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                sharedPreferences = sharedPreferences3;
            }
            str = "volDown";
            i = 0;
        }
        int idx = sharedPreferences.getInt(str, i);
        return this.bitOf[idx % this.bitOf.length];
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        int b;
        if (this.sender != null && ((keyCode == 24 || keyCode == 25) && (b = volBit(keyCode)) != 0)) {
            Runnable it = this.volRelease.remove(Integer.valueOf(keyCode));
            if (it != null) {
                this.ui.removeCallbacks(it);
            }
            if ((event != null ? event.getRepeatCount() : 0) == 0) {
                this.volDownAt.put(Integer.valueOf(keyCode), Long.valueOf(SystemClock.uptimeMillis()));
            }
            this.st.setVolBits(this.st.getVolBits() | b);
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(final int keyCode, KeyEvent event) {
        switch (keyCode) {
            case 24:
            case 25:
                final int b = volBit(keyCode);
                if (b != 0) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    Long lRemove = this.volDownAt.remove(Integer.valueOf(keyCode));
                    if (lRemove == null) {
                        lRemove = 0L;
                    }
                    long held = jUptimeMillis - lRemove.longValue();
                    if (held < this.VOL_MIN_MS) {
                        Runnable r = new Runnable() { // from class: com.stormvr.app.ControllerActivity$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                ControllerActivity.onKeyUp$lambda$32(ControllerActivity.this, b, keyCode);
                            }
                        };
                        this.volRelease.put(Integer.valueOf(keyCode), r);
                        this.ui.postDelayed(r, this.VOL_MIN_MS - held);
                        return true;
                    }
                    this.st.setVolBits(this.st.getVolBits() & (~b));
                    return true;
                }
                break;
        }
        return super.onKeyUp(keyCode, event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onKeyUp$lambda$32(ControllerActivity this$0, int $b, int $keyCode) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.st.setVolBits(this$0.st.getVolBits() & (~$b));
        this$0.volRelease.remove(Integer.valueOf($keyCode));
    }
}
