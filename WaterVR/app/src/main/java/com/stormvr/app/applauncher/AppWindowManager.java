package com.stormvr.app.applauncher;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppWindowManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0003J\u0006\u0010\u0018\u001a\u00020\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u0003H\u0002J\u000e\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0003J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0007H\u0002J\u0018\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001cJ\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0007H\u0002J\u001e\u0010$\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cJ\u0016\u0010(\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006,"}, d2 = {"Lcom/stormvr/app/applauncher/AppWindowManager;", "", "maxWindows", "", "(I)V", "list", "Ljava/util/ArrayList;", "Lcom/stormvr/app/applauncher/AppWindow;", "Lkotlin/collections/ArrayList;", "getMaxWindows", "()I", "nextId", "onChanged", "Lkotlin/Function0;", "", "getOnChanged", "()Lkotlin/jvm/functions/Function0;", "setOnChanged", "(Lkotlin/jvm/functions/Function0;)V", "all", "", "changed", "close", "id", "closeAll", "find", "findByPackage", "pkg", "", "firstFreeSlot", "focus", "focusInternal", "w", "openFor", "name", "place", "setState", "state", "Lcom/stormvr/app/applauncher/AppRunState;", "status", "setVisible", "visible", "", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppWindowManager {
    private static final float EYE_Z_M = 1.6f;
    private static final float RADIUS_M = 2.2f;
    private static final float SLOT_STEP_DEG = 38.0f;
    private final ArrayList<AppWindow> list;
    private final int maxWindows;
    private int nextId;
    private Function0<Unit> onChanged;

    public AppWindowManager() {
        this(0, 1, null);
    }

    public AppWindowManager(int maxWindows) {
        this.maxWindows = maxWindows;
        this.list = new ArrayList<>();
        this.nextId = 1;
    }

    public /* synthetic */ AppWindowManager(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 4 : i);
    }

    public final int getMaxWindows() {
        return this.maxWindows;
    }

    public final Function0<Unit> getOnChanged() {
        return this.onChanged;
    }

    public final void setOnChanged(Function0<Unit> function0) {
        this.onChanged = function0;
    }

    public final List<AppWindow> all() {
        return new ArrayList(this.list);
    }

    public final AppWindow find(int id) {
        Object element$iv;
        Iterable $this$firstOrNull$iv = this.list;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            AppWindow it2 = (AppWindow) element$iv;
            if (it2.getId() == id) {
                return (AppWindow) element$iv;
            }
        }
        element$iv = null;
        return (AppWindow) element$iv;
    }

    public final AppWindow findByPackage(String pkg) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Iterable $this$firstOrNull$iv = this.list;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            AppWindow it2 = (AppWindow) element$iv;
            if (Intrinsics.areEqual(it2.getPackageName(), pkg)) {
                return (AppWindow) element$iv;
            }
        }
        element$iv = null;
        return (AppWindow) element$iv;
    }

    public final AppWindow openFor(String pkg, String name) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(name, "name");
        AppWindow existing = findByPackage(pkg);
        if (existing != null) {
            existing.setState(AppRunState.CREATED);
            existing.setStatus("");
            focusInternal(existing);
            changed();
            return existing;
        }
        if (this.list.size() >= this.maxWindows) {
            return null;
        }
        int i = this.nextId;
        this.nextId = i + 1;
        AppWindow w = new AppWindow(i, pkg, name);
        w.setSlot$app_arcoreDebug(firstFreeSlot());
        place(w);
        this.list.add(w);
        focusInternal(w);
        changed();
        return w;
    }

    public final void focus(int id) {
        AppWindow w = find(id);
        if (w == null) {
            return;
        }
        focusInternal(w);
        changed();
    }

    public final void setVisible(int id, boolean visible) {
        AppWindow w = find(id);
        if (w == null) {
            return;
        }
        w.setVisible(visible);
        if (!visible) {
            w.setFocused(false);
        }
        changed();
    }

    public final void setState(int id, AppRunState state, String status) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(status, "status");
        AppWindow w = find(id);
        if (w == null) {
            return;
        }
        w.setState(state);
        w.setStatus(status);
        changed();
    }

    public final void close(int id) {
        AppWindow it;
        Object element$iv;
        AppWindow it2;
        AppWindow w = find(id);
        if (w == null) {
            return;
        }
        this.list.remove(w);
        w.setState(AppRunState.CLOSED);
        boolean z = false;
        w.setFocused(false);
        w.releaseSurface();
        Iterable $this$none$iv = this.list;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it3 = $this$none$iv.iterator();
            do {
                if (!it3.hasNext()) {
                    z = true;
                    break;
                } else {
                    Object element$iv2 = it3.next();
                    it = (AppWindow) element$iv2;
                }
            } while (!it.getFocused());
        } else {
            z = true;
        }
        if (z) {
            List $this$lastOrNull$iv = this.list;
            ListIterator<AppWindow> listIterator = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
            do {
                if (!listIterator.hasPrevious()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = listIterator.previous();
                    it2 = (AppWindow) element$iv;
                }
            } while (!it2.getVisible());
            AppWindow appWindow = (AppWindow) element$iv;
            if (appWindow != null) {
                appWindow.setFocused(true);
            }
        }
        changed();
    }

    public final void closeAll() {
        if (this.list.isEmpty()) {
            return;
        }
        for (AppWindow w : this.list) {
            w.setState(AppRunState.CLOSED);
            w.setFocused(false);
            w.releaseSurface();
        }
        this.list.clear();
        changed();
    }

    private final void focusInternal(AppWindow w) {
        for (AppWindow o : this.list) {
            o.setFocused(false);
        }
        w.setVisible(true);
        w.setFocused(true);
    }

    private final int firstFreeSlot() {
        int s = 0;
        while (true) {
            Iterable $this$any$iv = this.list;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    AppWindow it = (AppWindow) element$iv;
                    if (it.getSlot() == s) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                s++;
            } else {
                return s;
            }
        }
    }

    private final void place(AppWindow w) {
        int k = (w.getSlot() + 1) / 2;
        float sign = w.getSlot() % 2 == 1 ? 1.0f : -1.0f;
        double az = Math.toRadians(k * SLOT_STEP_DEG * sign);
        double d = 2.2f;
        w.setX((float) (Math.sin(az) * d));
        w.setY((float) (d * Math.cos(az)));
        w.setZ(EYE_Z_M);
        w.setYawDeg(k * SLOT_STEP_DEG * sign);
    }

    private final void changed() {
        Function0<Unit> function0 = this.onChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
