package com.stormvr.app.vrroom;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThermalGovernor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0018\u0018\u0000 %2\u00020\u0001:\u0001%BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0002\u0010\rJ\u0006\u0010\u001f\u001a\u00020\nJ\b\u0010 \u001a\u00020\fH\u0002J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0002J\u0006\u0010#\u001a\u00020\fJ\u0006\u0010$\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/stormvr/app/vrroom/ThermalGovernor;", "", "ctx", "Landroid/content/Context;", "onLevel", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "level", "", "tempC", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "currentLevel", "getCurrentLevel", "()I", "listener", "Landroid/os/PowerManager$OnThermalStatusChangedListener;", "lowerSince", "", "pm", "Landroid/os/PowerManager;", "poll", "com/stormvr/app/vrroom/ThermalGovernor$poll$1", "Lcom/stormvr/app/vrroom/ThermalGovernor$poll$1;", "running", "", "statusLevel", "ui", "Landroid/os/Handler;", "batteryTempC", "evaluate", "map", "status", "start", "stop", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ThermalGovernor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context ctx;
    private int level;
    private PowerManager.OnThermalStatusChangedListener listener;
    private long lowerSince;
    private final Function2<Integer, Float, Unit> onLevel;
    private final PowerManager pm;
    private final Runnable poll;
    private volatile boolean running;
    private int statusLevel;
    /** O que pediu o nível atual: 0 nada, 1 superfície do aparelho, 2 previsão do Android, 3 bateria. */
    private volatile int cause;

    int getCause() {
        return this.cause;
    }
    private final Handler ui;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.stormvr.app.vrroom.ThermalGovernor$poll$1] */
    public ThermalGovernor(Context ctx, Function2<? super Integer, ? super Float, Unit> onLevel) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(onLevel, "onLevel");
        this.ctx = ctx;
        this.onLevel = (Function2) onLevel;
        this.ui = new Handler(Looper.getMainLooper());
        Object systemService = this.ctx.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.pm = (PowerManager) systemService;
        this.poll = new Runnable() { // from class: com.stormvr.app.vrroom.ThermalGovernor$poll$1
            @Override // java.lang.Runnable
            public void run() {
                if (ThermalGovernor.this.running) {
                    ThermalGovernor.this.evaluate();
                    ThermalGovernor.this.ui.postDelayed(this, 5000L);
                }
            }
        };
    }

    public final void start() {
        if (this.running) {
            return;
        }
        this.running = true;
        this.level = 0;
        this.lowerSince = 0L;
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                this.statusLevel = map(this.pm.getCurrentThermalStatus());
                PowerManager.OnThermalStatusChangedListener l = new PowerManager.OnThermalStatusChangedListener() { // from class: com.stormvr.app.vrroom.ThermalGovernor$$ExternalSyntheticLambda0
                    @Override // android.os.PowerManager.OnThermalStatusChangedListener
                    public final void onThermalStatusChanged(int i) {
                        ThermalGovernor.start$lambda$1(ThermalGovernor.this, i);
                    }
                };
                this.pm.addThermalStatusListener(l);
                this.listener = l;
            } catch (Throwable th) {
            }
        }
        this.ui.post(this.poll);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(final ThermalGovernor this$0, int st) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.statusLevel = this$0.map(st);
        this$0.ui.post(new Runnable() { // from class: com.stormvr.app.vrroom.ThermalGovernor$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ThermalGovernor.start$lambda$1$lambda$0(this$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1$lambda$0(ThermalGovernor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.running) {
            this$0.evaluate();
        }
    }

    public final void stop() {
        this.running = false;
        this.ui.removeCallbacks(this.poll);
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                PowerManager.OnThermalStatusChangedListener it = this.listener;
                if (it != null) {
                    this.pm.removeThermalStatusListener(it);
                }
            } catch (Throwable th) {
            }
        }
        this.listener = null;
    }

    /* JADX INFO: renamed from: getCurrentLevel, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    private final int map(int status) {
        switch (status) {
            case 0:
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            default:
                return 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void evaluate() {
        int i;
        int want = this.statusLevel;
        int why = want > 0 ? 1 : 0;
        int i2 = 1;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                float h = this.pm.getThermalHeadroom(10);
                if (!Float.isNaN(h)) {
                    if (h >= 1.0f) {
                        i = 2;
                    } else {
                        i = h >= 0.9f ? 1 : 0;
                    }
                    if (i > want) {
                        why = 2;
                    }
                    want = Math.max(want, i);
                }
            } catch (Throwable th) {
            }
        }
        float t = batteryTempC();
        if (t >= 46.0f) {
            i2 = 3;
        } else if (t >= 44.0f) {
            i2 = 2;
        } else if (t < 41.5f) {
            i2 = 0;
        }
        int want2 = Math.max(want, i2);
        if (i2 > want) {
            why = 3;
        }
        // Enquanto o nível não desce, vale o motivo que o elevou.
        if (want2 >= this.level) {
            this.cause = why;
        }
        long now = SystemClock.uptimeMillis();
        if (want2 <= this.level) {
            if (want2 >= this.level) {
                this.lowerSince = 0L;
                return;
            }
            if (this.lowerSince == 0) {
                this.lowerSince = now;
                return;
            } else {
                if (now - this.lowerSince >= 20000) {
                    this.level--;
                    this.lowerSince = 0L;
                    this.onLevel.invoke(Integer.valueOf(this.level), Float.valueOf(t));
                    return;
                }
                return;
            }
        }
        this.level = want2;
        this.lowerSince = 0L;
        this.onLevel.invoke(Integer.valueOf(this.level), Float.valueOf(t));
    }

    /** Metade dos 30 quadros da câmera: processa um sim, um não. */
    static final int LIGHT_HAND_FPS = 15;

    /** O modo sustentável age desde o morno; a proteção, só a partir do quente. */
    public static boolean limits(int level, boolean sustain, boolean guard) {
        return level > 0 && (sustain || (guard && level >= 2));
    }

    /** Pausa a câmera no nível máximo e só a devolve quando voltar ao morno. */
    public static boolean pausesCamera(int level, boolean guard, boolean pausedNow) {
        return guard && (level >= 3 || (pausedNow && level >= 2));
    }

    /** Teto de FPS das mãos para cada nível de calor; 0 = sem teto. */
    public static int handCap(int level) {
        switch (level) {
            case 0:
                return 0;
            case 1:
                return 30;
            case 2:
                return 20;
            default:
                return 15;
        }
    }

    /** Teto da resolução em % para cada nível de calor. */
    static int resCap(int level) {
        switch (level) {
            case 0:
                return 100;
            case 1:
                return 85;
            case 2:
                return 70;
            default:
                return 60;
        }
    }

    static int handFps(int wanted, int cap) {
        return cap > 0 ? Math.min(wanted, cap) : wanted;
    }

    public final float batteryTempC() {
        try {
            Intent i = this.ctx.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            return (i != null ? i.getIntExtra("temperature", 0) : 0) / 10.0f;
        } catch (Throwable th) {
            return 0.0f;
        }
    }

    /* JADX INFO: compiled from: ThermalGovernor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/stormvr/app/vrroom/ThermalGovernor$Companion;", "", "()V", "describe", "", "level", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String describe(int level) {
            switch (level) {
                case 0:
                    return "normal";
                case 1:
                    return "morno";
                case 2:
                    return "quente";
                default:
                    return "muito quente";
            }
        }
    }
}
