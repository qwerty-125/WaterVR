package com.stormvr.app.moonlight;

import com.stormvr.app.util.KtDefaults;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PcDiscovery.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\b\u0010\u0012\u001a\u00020\u0007H\u0002J\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/stormvr/app/moonlight/PcDiscovery;", "", "ctx", "Landroid/content/Context;", "onFound", "Lkotlin/Function2;", "", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "listener", "Landroid/net/nsd/NsdManager$DiscoveryListener;", "nsd", "Landroid/net/nsd/NsdManager;", "queue", "Ljava/util/ArrayDeque;", "Landroid/net/nsd/NsdServiceInfo;", "resolving", "", "next", "start", "stop", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PcDiscovery {
    private final Context ctx;
    private NsdManager.DiscoveryListener listener;
    private final NsdManager nsd;
    private final Function2<String, String, Unit> onFound;
    private final ArrayDeque<NsdServiceInfo> queue;
    private boolean resolving;

    /* JADX WARN: Multi-variable type inference failed */
    public PcDiscovery(Context ctx, Function2<? super String, ? super String, Unit> onFound) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(onFound, "onFound");
        this.ctx = ctx;
        this.onFound = (Function2) onFound;
        Object systemService = this.ctx.getSystemService("servicediscovery");
        this.nsd = systemService instanceof NsdManager ? (NsdManager) systemService : null;
        this.queue = new ArrayDeque<>();
    }

    public final void start() {
        NsdManager m = this.nsd;
        if (m != null && this.listener == null) {
            NsdManager.DiscoveryListener discoveryListener = new NsdManager.DiscoveryListener() { // from class: com.stormvr.app.moonlight.PcDiscovery$start$l$1
                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onDiscoveryStarted(String t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onServiceFound(NsdServiceInfo i) {
                    Intrinsics.checkNotNullParameter(i, "i");
                    ArrayDeque arrayDeque = PcDiscovery.this.queue;
                    PcDiscovery pcDiscovery = PcDiscovery.this;
                    synchronized (arrayDeque) {
                        pcDiscovery.queue.add(i);
                    }
                    PcDiscovery.this.next();
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onServiceLost(NsdServiceInfo i) {
                    Intrinsics.checkNotNullParameter(i, "i");
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onDiscoveryStopped(String t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onStartDiscoveryFailed(String t, int e) {
                    Intrinsics.checkNotNullParameter(t, "t");
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onStopDiscoveryFailed(String t, int e) {
                    Intrinsics.checkNotNullParameter(t, "t");
                }
            };
            this.listener = discoveryListener;
            try {
                m.discoverServices("_nvstream._tcp.", 1, discoveryListener);
            } catch (Throwable th) {
                this.listener = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void next() {
        NsdManager m = this.nsd;
        if (m == null) {
            return;
        }
        Object i = null;
        synchronized (this.queue) {
            if (!this.resolving && (i = this.queue.poll()) != null) {
                this.resolving = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        NsdServiceInfo info = (NsdServiceInfo) i;
        if (info == null) {
            return;
        }
        try {
            m.resolveService(info, new NsdManager.ResolveListener() { // from class: com.stormvr.app.moonlight.PcDiscovery.next.2
                @Override // android.net.nsd.NsdManager.ResolveListener
                public void onResolveFailed(NsdServiceInfo s, int e) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    ArrayDeque arrayDeque = PcDiscovery.this.queue;
                    PcDiscovery pcDiscovery = PcDiscovery.this;
                    synchronized (arrayDeque) {
                        pcDiscovery.resolving = false;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    PcDiscovery.this.next();
                }

                @Override // android.net.nsd.NsdManager.ResolveListener
                public void onServiceResolved(NsdServiceInfo s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    InetAddress host = s.getHost();
                    String ip = host != null ? host.getHostAddress() : null;
                    if (ip != null && !KtDefaults.contains((CharSequence) ip, (CharSequence) ":", false, 2, (Object) null)) {
                        Function2 function2 = PcDiscovery.this.onFound;
                        String serviceName = s.getServiceName();
                        if (serviceName == null) {
                            serviceName = ip;
                        }
                        function2.invoke(ip, serviceName);
                    }
                    ArrayDeque arrayDeque = PcDiscovery.this.queue;
                    PcDiscovery pcDiscovery = PcDiscovery.this;
                    synchronized (arrayDeque) {
                        pcDiscovery.resolving = false;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    PcDiscovery.this.next();
                }
            });
        } catch (Throwable th) {
            synchronized (this.queue) {
                this.resolving = false;
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final void stop() {
        NsdManager m = this.nsd;
        NsdManager.DiscoveryListener l = this.listener;
        this.listener = null;
        if (m == null || l == null) {
            return;
        }
        try {
            m.stopServiceDiscovery(l);
        } catch (Throwable th) {
        }
    }
}
