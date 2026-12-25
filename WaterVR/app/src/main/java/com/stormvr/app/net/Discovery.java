package com.stormvr.app.net;

import com.stormvr.app.util.KtDefaults;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import com.stormvr.app.Prefs;
import com.stormvr.app.vrroom.RadialController;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Discovery.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002klB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\bJ\u0016\u00105\u001a\u00020,2\u0006\u00104\u001a\u00020\b2\u0006\u00106\u001a\u00020\u000bJ\u0016\u00107\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\b2\u0006\u00108\u001a\u00020\u001dJ.\u00109\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bJ\u0016\u0010=\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\b2\u0006\u00106\u001a\u00020\u000bJ\u001a\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0@0?2\u0006\u00104\u001a\u00020\bJ\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u000bH\u0002J\u000e\u0010D\u001a\b\u0012\u0004\u0012\u00020E0?H\u0002J\u0010\u0010F\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000bH\u0002J\u000e\u0010H\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\u001dJ\u000e\u0010I\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\bJ\u0016\u0010J\u001a\u00020,2\u0006\u00104\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000bJ\u0016\u0010K\u001a\u00020,2\u0006\u00104\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000bJ\f\u0010L\u001a\b\u0012\u0004\u0012\u00020$0?J\u0010\u0010M\u001a\u00020\u001e2\u0006\u0010G\u001a\u000202H\u0002J\u000e\u0010N\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\bJ\u0006\u0010O\u001a\u00020\u000bJ\u000e\u0010P\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\bJ\u0006\u0010Q\u001a\u00020\u000bJ\b\u0010R\u001a\u00020\u001eH\u0002J8\u0010S\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000bH\u0002J\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001d0?J\b\u0010V\u001a\u00020\u001eH\u0002J\b\u0010W\u001a\u00020\u001eH\u0002J\u001c\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0@0Y2\u0006\u00104\u001a\u00020\bH\u0002J \u0010Z\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bH\u0002J\u0006\u0010[\u001a\u00020\u001eJ8\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001e0/2\u0006\u00104\u001a\u00020\b2\u0006\u0010]\u001a\u00020$2\u0006\u0010T\u001a\u00020\u000b2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001e0\u001cJ\u0016\u0010_\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000bJ@\u0010`\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020,H\u0002J\u0018\u0010d\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020B2\u0006\u00106\u001a\u00020\u000bH\u0002J\u0014\u0010f\u001a\u00020\u001e2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001e0/J\u0014\u0010h\u001a\u00020\u001e2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001e0/J$\u0010i\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\b2\u0012\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0@0?H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0018\u00010\u0019R\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020$0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001d0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010-\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0/0.j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0/`0X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lcom/stormvr/app/net/Discovery;", "", "()V", "PORT", "", "TTL_MS", "", "appCtx", "Landroid/content/Context;", "authResult", "Ljava/util/concurrent/ConcurrentHashMap;", "", "ipCache", "", "lastBlockedIp", "getLastBlockedIp", "()Ljava/lang/String;", "setLastBlockedIp", "(Ljava/lang/String;)V", "localState", "getLocalState", "setLocalState", "main", "Landroid/os/Handler;", "mcLock", "Landroid/net/wifi/WifiManager$MulticastLock;", "Landroid/net/wifi/WifiManager;", "onAuthRequest", "Lkotlin/Function1;", "Lcom/stormvr/app/net/Discovery$AuthRequest;", "", "getOnAuthRequest", "()Lkotlin/jvm/functions/Function1;", "setOnAuthRequest", "(Lkotlin/jvm/functions/Function1;)V", "peers", "Lcom/stormvr/app/net/Discovery$Peer;", "pending", "probeThread", "Ljava/lang/Thread;", "recvThread", "refs", "reqAt", "reqCache", "", "scanListeners", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "Lkotlin/collections/ArrayList;", "socket", "Ljava/net/DatagramSocket;", "acquire", "ctx", "allowsIp", "ip", "approve", "r", "authorize", "id", "name", "kind", "authorizeIp", "authorizedList", "", "", "base", "Lorg/json/JSONObject;", "t", "broadcastAddresses", "Ljava/net/InetAddress;", "clean", "s", "deny", "init", "isAuthorizedId", "knownPeer", "list", "loop", "myId", "myModel", "myName", "newCode", "notifyScan", "onAuth", "code", "pendingRequests", "probe", "prune", "readAuth", "", "refreshPeerIp", "release", "requestAuth", "peer", "cb", "revoke", "seen", "model", "state", "driver", "sendTo", "j", "startScan", "onChange", "stopScan", "writeAuth", "l", "AuthRequest", "Peer", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Discovery {
    public static final int PORT = 5561;
    private static final long TTL_MS = 7000;
    private static Context appCtx;
    private static volatile Set<String> ipCache;
    private static WifiManager.MulticastLock mcLock;
    private static volatile Function1<? super AuthRequest, Unit> onAuthRequest;
    private static Thread probeThread;
    private static Thread recvThread;
    private static int refs;
    private static volatile long reqAt;
    private static volatile DatagramSocket socket;
    public static final Discovery INSTANCE = new Discovery();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final ConcurrentHashMap<String, Peer> peers = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, AuthRequest> pending = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Integer> authResult = new ConcurrentHashMap<>();
    private static final ArrayList<Function0<Unit>> scanListeners = new ArrayList<>();
    private static volatile String localState = "idle";
    private static volatile String lastBlockedIp = "";
    private static volatile boolean reqCache = true;

    private Discovery() {
    }

    /* JADX INFO: compiled from: Discovery.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0013\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0016¨\u0006$"}, d2 = {"Lcom/stormvr/app/net/Discovery$Peer;", "", "id", "", "name", "model", "kind", "ip", "state", "driver", "", "lastSeen", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getDriver", "()Z", "setDriver", "(Z)V", "getId", "()Ljava/lang/String;", "getIp", "setIp", "(Ljava/lang/String;)V", "isPc", "getKind", "setKind", "getLastSeen", "()J", "setLastSeen", "(J)V", "getModel", "setModel", "getName", "setName", "getState", "setState", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Peer {
        private boolean driver;
        private final String id;
        private String ip;
        private String kind;
        private long lastSeen;
        private String model;
        private String name;
        private String state;

        public Peer(String id, String name, String model, String kind, String ip, String state, boolean driver, long lastSeen) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(ip, "ip");
            Intrinsics.checkNotNullParameter(state, "state");
            this.id = id;
            this.name = name;
            this.model = model;
            this.kind = kind;
            this.ip = ip;
            this.state = state;
            this.driver = driver;
            this.lastSeen = lastSeen;
        }

        public final String getId() {
            return this.id;
        }

        public final String getKind() {
            return this.kind;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getName() {
            return this.name;
        }

        public final void setKind(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.kind = str;
        }

        public final void setModel(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.model = str;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final boolean getDriver() {
            return this.driver;
        }

        public final String getIp() {
            return this.ip;
        }

        public final long getLastSeen() {
            return this.lastSeen;
        }

        public final String getState() {
            return this.state;
        }

        public final void setDriver(boolean z) {
            this.driver = z;
        }

        public final void setIp(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.ip = str;
        }

        public final void setLastSeen(long j) {
            this.lastSeen = j;
        }

        public final void setState(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.state = str;
        }

        public final boolean isPc() {
            return Intrinsics.areEqual(this.kind, "pc");
        }
    }

    /* JADX INFO: compiled from: Discovery.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/stormvr/app/net/Discovery$AuthRequest;", "", "id", "", "name", "kind", "ip", "code", "at", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getAt", "()J", "getCode", "()Ljava/lang/String;", "getId", "getIp", "getKind", "getName", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AuthRequest {
        private final long at;
        private final String code;
        private final String id;
        private final String ip;
        private final String kind;
        private final String name;

        public AuthRequest(String id, String name, String kind, String ip, String code, long at) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(ip, "ip");
            Intrinsics.checkNotNullParameter(code, "code");
            this.id = id;
            this.name = name;
            this.kind = kind;
            this.ip = ip;
            this.code = code;
            this.at = at;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getId() {
            return this.id;
        }

        public final String getIp() {
            return this.ip;
        }

        public final String getKind() {
            return this.kind;
        }

        public final String getName() {
            return this.name;
        }
    }

    public final String getLocalState() {
        return localState;
    }

    public final void setLocalState(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        localState = str;
    }

    public final String getLastBlockedIp() {
        return lastBlockedIp;
    }

    public final void setLastBlockedIp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        lastBlockedIp = str;
    }

    public final Function1<AuthRequest, Unit> getOnAuthRequest() {
        return (Function1) onAuthRequest;
    }

    public final void setOnAuthRequest(Function1<? super AuthRequest, Unit> function1) {
        onAuthRequest = function1;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        appCtx = ctx.getApplicationContext();
    }

    public final String myId(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String str = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf(new Prefs(ctx).getDeviceId())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String myName(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            String n = Settings.Global.getString(ctx.getContentResolver(), "device_name");
            String str = n;
            if (!(str == null || StringsKt.isBlank(str))) {
                Intrinsics.checkNotNull(n);
                return StringsKt.take(StringsKt.trim((CharSequence) n).toString(), 40);
            }
        } catch (Throwable th) {
        }
        String str2 = Build.MODEL;
        if (str2 == null) {
            str2 = "Android";
        }
        return StringsKt.take(str2, 40);
    }

    public final String myModel() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String str2 = Build.MODEL;
        return StringsKt.take(StringsKt.trim((CharSequence) (str + " " + (str2 != null ? str2 : ""))).toString(), 60);
    }

    public final synchronized void acquire(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        appCtx = ctx.getApplicationContext();
        refs++;
        if (refs > 1) {
            return;
        }
        try {
            Context context = appCtx;
            Intrinsics.checkNotNull(context);
            Object systemService = context.getSystemService("wifi");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            WifiManager wm = (WifiManager) systemService;
            WifiManager.MulticastLock $this$acquire_u24lambda_u240 = wm.createMulticastLock("stormvr:discovery");
            $this$acquire_u24lambda_u240.setReferenceCounted(false);
            $this$acquire_u24lambda_u240.acquire();
            mcLock = $this$acquire_u24lambda_u240;
        } catch (Throwable th) {
        }
        DatagramSocket bound = null;
        try {
            DatagramSocket $this$acquire_u24lambda_u241 = new DatagramSocket((SocketAddress) null);
            $this$acquire_u24lambda_u241.setReuseAddress(true);
            $this$acquire_u24lambda_u241.setBroadcast(true);
            $this$acquire_u24lambda_u241.setSoTimeout(1000);
            $this$acquire_u24lambda_u241.bind(new InetSocketAddress(PORT));
            bound = $this$acquire_u24lambda_u241;
        } catch (Throwable th2) {
        }
        final DatagramSocket s = bound;
        socket = s;
        if (s != null) {
            Thread it = new Thread(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Discovery.acquire$lambda$2(s);
                }
            }, "StormVR-Discovery");
            it.setDaemon(true);
            it.start();
            recvThread = it;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void acquire$lambda$2(DatagramSocket $s) {
        INSTANCE.loop($s);
    }

    public final synchronized void release() {
        if (refs > 0) {
            refs--;
            if (refs > 0) {
                return;
            }
        }
        try {
            DatagramSocket datagramSocket = socket;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
        } catch (Throwable th) {
        }
        socket = null;
        recvThread = null;
        try {
            WifiManager.MulticastLock multicastLock = mcLock;
            if (multicastLock != null) {
                multicastLock.release();
            }
        } catch (Throwable th2) {
        }
        mcLock = null;
        synchronized (scanListeners) {
            scanListeners.clear();
            Unit unit = Unit.INSTANCE;
        }
        probeThread = null;
    }

    public final void startScan(Function0<Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        synchronized (scanListeners) {
            scanListeners.add(onChange);
        }
        if (probeThread == null) {
            Thread it = new Thread(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    Discovery.startScan$lambda$6();
                }
            }, "StormVR-DiscoveryProbe");
            it.setDaemon(true);
            it.start();
            probeThread = it;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startScan$lambda$6() {
        while (!Thread.currentThread().isInterrupted() && socket != null) {
            INSTANCE.probe();
            try {
                Thread.sleep(RadialController.DWELL_MS);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public final void stopScan(Function0<Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        synchronized (scanListeners) {
            scanListeners.remove(onChange);
            if (scanListeners.isEmpty()) {
                Thread thread = probeThread;
                if (thread != null) {
                    thread.interrupt();
                }
                probeThread = null;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final List<Peer> list() {
        long now = System.currentTimeMillis();
        Iterable iterableValues = peers.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                return CollectionsKt.sortedWith((List) destination$iv$iv, ComparisonsKt.compareBy(new Function1<Peer, Comparable<?>>() { // from class: com.stormvr.app.net.Discovery.list.2
                    @Override // kotlin.jvm.functions.Function1
                    public final Comparable<?> invoke(Peer it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        return Boolean.valueOf(!it2.isPc());
                    }
                }, new Function1<Peer, Comparable<?>>() { // from class: com.stormvr.app.net.Discovery.list.3
                    @Override // kotlin.jvm.functions.Function1
                    public final Comparable<?> invoke(Peer it2) {
                        Intrinsics.checkNotNullParameter(it2, "it");
                        String lowerCase = it2.getName().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        return lowerCase;
                    }
                }));
            }
            Object element$iv$iv = it.next();
            Peer it2 = (Peer) element$iv$iv;
            if (now - it2.getLastSeen() <= TTL_MS) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
    }

    private final void notifyScan() {
        final ArrayList l;
        synchronized (scanListeners) {
            l = new ArrayList(scanListeners);
        }
        if (!l.isEmpty()) {
            main.post(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Discovery.notifyScan$lambda$11(l);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyScan$lambda$11(ArrayList l) {
        Intrinsics.checkNotNullParameter(l, "$l");
        Iterator it = l.iterator();
        while (it.hasNext()) {
            Function0 f = (Function0) it.next();
            f.invoke();
        }
    }

    private final void prune() {
        long now = System.currentTimeMillis();
        boolean changed = false;
        for (Map.Entry<String, Peer> entry : peers.entrySet()) {
            String k = entry.getKey();
            Peer p = entry.getValue();
            if (now - p.getLastSeen() > TTL_MS) {
                peers.remove(k);
                changed = true;
            }
        }
        if (changed) {
            notifyScan();
        }
    }

    private final List<InetAddress> broadcastAddresses() {
        ArrayList<InetAddress> out = new ArrayList<>();
        try {
            Iterator<NetworkInterface> it = CollectionsKt.iterator(NetworkInterface.getNetworkInterfaces());
            while (it.hasNext()) {
                NetworkInterface ni = it.next();
                if (ni.isUp() && !ni.isLoopback()) {
                    for (InterfaceAddress ia : ni.getInterfaceAddresses()) {
                        InetAddress b = ia.getBroadcast();
                        if (b != null) {
                            out.add(b);
                        }
                    }
                }
            }
        } catch (Throwable th) {
        }
        try {
            out.add(InetAddress.getByName("255.255.255.255"));
        } catch (Throwable th) {
        }
        return CollectionsKt.distinct(out);
    }

    private final JSONObject base(String t) throws JSONException {
        Context c = appCtx;
        if (c == null) {
            return new JSONObject();
        }
        JSONObject jSONObjectPut = new JSONObject().put("stormvr", 1).put("t", t).put("id", myId(c)).put("name", myName(c)).put("model", myModel()).put("kind", "phone").put("state", localState);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final void sendTo(JSONObject j, String ip) {
        DatagramSocket s = socket;
        if (s == null) {
            return;
        }
        String string = j.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] b = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(b, "getBytes(...)");
        try {
            s.send(new DatagramPacket(b, b.length, InetAddress.getByName(ip), PORT));
        } catch (Throwable th) {
        }
    }

    private final void probe() {
        DatagramSocket s = socket;
        if (s == null) {
            return;
        }
        byte[] b;
        try {
            b = base("probe").toString().getBytes(Charsets.UTF_8);
        } catch (org.json.JSONException verificada) {
            throw KtDefaults.sneaky(verificada);
        }
        for (InetAddress a : broadcastAddresses()) {
            try {
                s.send(new DatagramPacket(b, b.length, a, PORT));
            } catch (Throwable th) {
            }
        }
    }

    private final void loop(DatagramSocket s) {
        byte[] buf = new byte[1024];
        DatagramPacket pkt = new DatagramPacket(buf, buf.length);
        Context context = appCtx;
        if (context == null) {
            return;
        }
        Context ctx = context;
        String me = myId(ctx);
        while (!s.isClosed()) {
            try {
                pkt.setLength(buf.length);
                s.receive(pkt);
                InetAddress address = pkt.getAddress();
                String hostAddress = address != null ? address.getHostAddress() : null;
                if (hostAddress != null) {
                    String ip = hostAddress;
                    try {
                        JSONObject j = new JSONObject(new String(buf, 0, pkt.getLength(), Charsets.UTF_8));
                        if (j.optInt("stormvr") == 1) {
                            String strOptString = j.optString("id");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            String id = StringsKt.take(strOptString, 32);
                            if (!(id.length() == 0) && !Intrinsics.areEqual(id, me)) {
                                String strOptString2 = j.optString("name", "Dispositivo");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                String name = StringsKt.take(strOptString2, 40);
                                String kind = Intrinsics.areEqual(j.optString("kind"), "pc") ? "pc" : "phone";
                                String strOptString3 = j.optString("t");
                                if (strOptString3 != null) {
                                    switch (strOptString3.hashCode()) {
                                        case -1406328471:
                                            String me2 = me;
                                            Context ctx2 = ctx;
                                            DatagramPacket pkt2 = pkt;
                                            if (!strOptString3.equals("authno")) {
                                                pkt = pkt2;
                                                ctx = ctx2;
                                                me = me2;
                                            } else {
                                                authResult.put(id, 0);
                                                pkt = pkt2;
                                                ctx = ctx2;
                                                me = me2;
                                                continue;
                                            }
                                            break;
                                        case -1406328444:
                                            String me3 = me;
                                            Context ctx3 = ctx;
                                            DatagramPacket pkt3 = pkt;
                                            if (!strOptString3.equals("authok")) {
                                                pkt = pkt3;
                                                ctx = ctx3;
                                                me = me3;
                                            } else {
                                                authResult.put(id, 1);
                                                refreshPeerIp(ctx3, id, ip);
                                                pkt = pkt3;
                                                ctx = ctx3;
                                                me = me3;
                                                continue;
                                            }
                                            break;
                                        case 96737:
                                            String me4 = me;
                                            if (!strOptString3.equals("ann")) {
                                                me = me4;
                                            } else {
                                                String strOptString4 = j.optString("model");
                                                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                                String strTake = StringsKt.take(strOptString4, 60);
                                                String strOptString5 = j.optString("state");
                                                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                                                seen(id, name, strTake, kind, ip, strOptString5, j.optBoolean("driver", false));
                                                ctx = ctx;
                                                pkt = pkt;
                                                me = me4;
                                                continue;
                                            }
                                            break;
                                        case 3005864:
                                            if (!strOptString3.equals("auth")) {
                                                continue;
                                            } else {
                                                String strOptString6 = j.optString("code");
                                                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                                                onAuth(ctx, id, name, kind, ip, StringsKt.take(strOptString6, 8));
                                                ctx = ctx;
                                                me = me;
                                            }
                                            break;
                                        case 106940336:
                                            if (!strOptString3.equals("probe")) {
                                                continue;
                                            } else {
                                                String strOptString7 = j.optString("model");
                                                Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                                                String strOptString8 = j.optString("state");
                                                Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                                                seen(id, name, strOptString7, kind, ip, strOptString8, false);
                                                if (new Prefs(ctx).getDiscoverable()) {
                                                    sendTo(base("ann"), ip);
                                                }
                                            }
                                            break;
                                        case 1433295645:
                                            if (strOptString3.equals("authwait") && authResult.get(id) == null) {
                                                authResult.put(id, 2);
                                            }
                                            break;
                                    }
                                    pkt = pkt;
                                    ctx = ctx;
                                    me = me;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        pkt = pkt;
                        ctx = ctx;
                        me = me;
                    }
                }
            } catch (SocketTimeoutException e) {
                prune();
                pkt = pkt;
                ctx = ctx;
                me = me;
            } catch (Throwable th2) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009b  */
    private final void seen(String id, String name, String model, String kind, String ip, String state, boolean driver) {
        Peer p = peers.get(id);
        long now = System.currentTimeMillis();
        if (p == null) {
            peers.put(id, new Peer(id, name, model, kind, ip, state, driver, now));
            notifyScan();
        } else {
            boolean changed = !Intrinsics.areEqual(p.getIp(), ip) || !Intrinsics.areEqual(p.getState(), state) || !Intrinsics.areEqual(p.getName(), name) || p.getDriver() != driver || now - p.getLastSeen() > TTL_MS;
            p.setIp(ip);
            p.setState(state);
            p.setName(name);
            p.setModel(model);
            p.setDriver(driver);
            p.setLastSeen(now);
            if (changed) {
                notifyScan();
            }
        }
        Context context = appCtx;
        if (context == null) {
            return;
        }
        refreshPeerIp(context, id, ip);
    }

    private final void onAuth(Context ctx, String id, String name, String kind, String ip, String code) {
        try {
            if (isAuthorizedId(ctx, id)) {
                authorize(ctx, id, name, kind, ip);
                sendTo(base("authok"), ip);
                return;
            }
            if (!new Prefs(ctx).getRequireAuth()) {
                authorize(ctx, id, name, kind, ip);
                sendTo(base("authok"), ip);
                return;
            }
            AuthRequest old = pending.get(id);
            final AuthRequest req = (old == null || !Intrinsics.areEqual(old.getCode(), code)) ? new AuthRequest(id, name, kind, ip, code, System.currentTimeMillis()) : old;
            pending.put(id, req);
            sendTo(base("authwait"), ip);
            final Function1<? super AuthRequest, Unit> function1 = onAuthRequest;
            if (function1 == null || old != null) {
                return;
            }
            main.post(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    Discovery.onAuth$lambda$13(function1, req);
                }
            });
        } catch (JSONException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAuth$lambda$13(Function1 $cb, AuthRequest req) {
        Intrinsics.checkNotNullParameter(req, "$req");
        $cb.invoke(req);
    }

    public final List<AuthRequest> pendingRequests() {
        Iterable iterableValues = pending.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AuthRequest it = (AuthRequest) element$iv$iv;
            if (System.currentTimeMillis() - it.getAt() < 120000) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.stormvr.app.net.Discovery$pendingRequests$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                Discovery.AuthRequest it2 = (Discovery.AuthRequest) t;
                Discovery.AuthRequest it3 = (Discovery.AuthRequest) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getAt()), Long.valueOf(it3.getAt()));
            }
        });
    }

    public final void approve(Context ctx, final AuthRequest r) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(r, "r");
        pending.remove(r.getId());
        authorize(ctx, r.getId(), r.getName(), r.getKind(), r.getIp());
        new Thread(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Discovery.approve$lambda$16(r);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void approve$lambda$16(AuthRequest r) {
        try {
            Intrinsics.checkNotNullParameter(r, "$r");
            INSTANCE.sendTo(INSTANCE.base("authok"), r.getIp());
        } catch (JSONException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deny$lambda$17(AuthRequest r) {
        try {
            Intrinsics.checkNotNullParameter(r, "$r");
            INSTANCE.sendTo(INSTANCE.base("authno"), r.getIp());
        } catch (JSONException e) {
            throw KtDefaults.sneaky(e);
        }
    }

    public final void deny(final AuthRequest r) {
        Intrinsics.checkNotNullParameter(r, "r");
        pending.remove(r.getId());
        new Thread(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Discovery.deny$lambda$17(r);
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<String[]> readAuth(Context ctx) {
        Iterable $this$map$iv = KtDefaults.split((CharSequence) new Prefs(ctx).getAuthPeers(), new char[]{'\n'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(KtDefaults.split((CharSequence) item$iv$iv, new char[]{'|'}, false, 0, 6, (Object) null));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            List it = (List) element$iv$iv;
            if (it.size() >= 4 && (StringsKt.isBlank((CharSequence) it.get(0)) ^ true)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            List<String> it2 = (List<String>) item$iv$iv2;
            destination$iv$iv3.add(new String[]{it2.get(0), it2.get(1), it2.get(2), it2.get(3)});
        }
        return CollectionsKt.toMutableList(destination$iv$iv3);
    }

    private final void writeAuth(Context ctx, List<String[]> l) {
        new Prefs(ctx).setAuthPeers(KtDefaults.joinToString(l, "\n", null, null, 0, null, new Function1<String[], CharSequence>() { // from class: com.stormvr.app.net.Discovery.writeAuth.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(String[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return KtDefaults.joinToString(it, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
        }, 30, null));
        ipCache = null;
    }

    public final boolean isAuthorizedId(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$any$iv = readAuth(ctx);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String[] it = (String[]) element$iv;
            if (Intrinsics.areEqual(it[0], id)) {
                return true;
            }
        }
        return false;
    }

    public final List<String[]> authorizedList(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return readAuth(ctx);
    }

    private final String clean(String s) {
        return KtDefaults.replace(KtDefaults.replace(s, '|', ' ', false, 4, (Object) null), '\n', ' ', false, 4, (Object) null);
    }

    public final void authorize(Context ctx, final String id, String name, String kind, String ip) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(ip, "ip");
        List<String[]> auth = readAuth(ctx);
        CollectionsKt.removeAll((List) auth, (Function1) new Function1<String[], Boolean>() { // from class: com.stormvr.app.net.Discovery.authorize.1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it[0], id));
            }
        });
        auth.add(new String[]{id, clean(name), kind, ip});
        writeAuth(ctx, auth);
    }

    public final void revoke(Context ctx, final String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        List<String[]> auth = readAuth(ctx);
        CollectionsKt.removeAll((List) auth, (Function1) new Function1<String[], Boolean>() { // from class: com.stormvr.app.net.Discovery.revoke.1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String[] it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it[0], id));
            }
        });
        writeAuth(ctx, auth);
    }

    public final void authorizeIp(Context ctx, String ip) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(ip, "ip");
        authorize(ctx, "ip-" + ip, "IP " + ip, "phone", ip);
    }

    private final void refreshPeerIp(Context ctx, String id, String ip) {
        Object element$iv;
        String[] it;
        List<String[]> auth = readAuth(ctx);
        List<String[]> $this$firstOrNull$iv = auth;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (String[]) element$iv;
            }
        } while (!Intrinsics.areEqual(it[0], id));
        String[] e = (String[]) element$iv;
        if (e != null && !Intrinsics.areEqual(e[3], ip)) {
            e[3] = ip;
            writeAuth(ctx, auth);
        }
    }

    public final boolean allowsIp(Context ctx, String ip) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(ip, "ip");
        long now = SystemClock.elapsedRealtime();
        if (now - reqAt > 1000) {
            reqCache = new Prefs(ctx).getRequireAuth();
            reqAt = now;
        }
        if (!reqCache) {
            return true;
        }
        Set<String> set = ipCache;
        if (set == null) {
            Iterable $this$map$iv = readAuth(ctx);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String[] it = (String[]) item$iv$iv;
                destination$iv$iv.add(it[3]);
            }
            set = CollectionsKt.toSet((List) destination$iv$iv);
            ipCache = set;
        }
        if (set.contains(ip)) {
            return true;
        }
        lastBlockedIp = ip;
        return false;
    }

    public final String newCode() {
        String str = String.format("%04d", Arrays.copyOf(new Object[]{Integer.valueOf(new SecureRandom().nextInt(10000))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Function0<Unit> requestAuth(final Context ctx, final Peer peer, final String code, final Function1<? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(peer, "peer");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(cb, "cb");
        final AtomicBoolean cancelled = new AtomicBoolean(false);
        authResult.remove(peer.getId());
        Thread it = new Thread(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Discovery.requestAuth$lambda$27(cancelled, code, peer, ctx, cb);
                } catch (JSONException e) {
                    throw KtDefaults.sneaky(e);
                }
            }
        });
        it.setDaemon(true);
        it.start();
        return new Function0<Unit>() { // from class: com.stormvr.app.net.Discovery.requestAuth.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                cancelled.set(true);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAuth$lambda$27(final AtomicBoolean cancelled, String code, Peer peer, Context ctx, final Function1 cb) throws JSONException {
        Intrinsics.checkNotNullParameter(cancelled, "$cancelled");
        Intrinsics.checkNotNullParameter(code, "$code");
        Intrinsics.checkNotNullParameter(peer, "$peer");
        Intrinsics.checkNotNullParameter(ctx, "$ctx");
        Intrinsics.checkNotNullParameter(cb, "$cb");
        boolean told = false;
        final Ref.IntRef result = new Ref.IntRef();
        result.element = -1;
        for (int i = 0; i < 60; i++) {
            if (cancelled.get()) {
                return;
            }
            JSONObject j = INSTANCE.base("auth").put("code", code);
            Discovery discovery = INSTANCE;
            Intrinsics.checkNotNull(j);
            discovery.sendTo(j, peer.getIp());
            try {
                Thread.sleep(RadialController.LOST_CLOSE_MS);
                Integer r = authResult.get(peer.getId());
                if ((r != null && r.intValue() == 1) || (r != null && r.intValue() == 0)) {
                    result.element = r.intValue();
                    break;
                }
                if (r != null && r.intValue() == 2 && !told) {
                    told = true;
                    main.post(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            Discovery.requestAuth$lambda$27$lambda$25(cancelled, cb);
                        }
                    });
                }
            } catch (InterruptedException e) {
                return;
            }
        }
        int i2 = result.element;
        if (i2 == 1) {
            INSTANCE.authorize(ctx, peer.getId(), peer.getName(), peer.getKind(), peer.getIp());
        }
        main.post(new Runnable() { // from class: com.stormvr.app.net.Discovery$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                Discovery.requestAuth$lambda$27$lambda$26(cancelled, cb, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAuth$lambda$27$lambda$25(AtomicBoolean cancelled, Function1 cb) {
        Intrinsics.checkNotNullParameter(cancelled, "$cancelled");
        Intrinsics.checkNotNullParameter(cb, "$cb");
        if (cancelled.get()) {
            return;
        }
        cb.invoke(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAuth$lambda$27$lambda$26(AtomicBoolean cancelled, Function1 cb, Ref.IntRef result) {
        Intrinsics.checkNotNullParameter(cancelled, "$cancelled");
        Intrinsics.checkNotNullParameter(cb, "$cb");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (cancelled.get()) {
            return;
        }
        cb.invoke(Integer.valueOf(result.element));
    }

    public final boolean knownPeer(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        return isAuthorizedId(ctx, id);
    }
}
