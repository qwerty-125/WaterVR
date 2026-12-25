package com.stormvr.app.vrroom;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StormNotificationListener.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/stormvr/app/vrroom/NoticeBus;", "", "()V", "lastAt", "", "lastKey", "", "listener", "Lkotlin/Function2;", "", "getListener", "()Lkotlin/jvm/functions/Function2;", "setListener", "(Lkotlin/jvm/functions/Function2;)V", "post", "title", "text", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NoticeBus {
    private static long lastAt;
    private static volatile Function2<? super String, ? super String, Unit> listener;
    public static final NoticeBus INSTANCE = new NoticeBus();
    private static String lastKey = "";

    private NoticeBus() {
    }

    public final Function2<String, String, Unit> getListener() {
        return (Function2) listener;
    }

    public final void setListener(Function2<? super String, ? super String, Unit> function2) {
        listener = function2;
    }

    public final synchronized void post(String title, String text) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        String key = title + "|" + text;
        long now = System.currentTimeMillis();
        if (!Intrinsics.areEqual(key, lastKey) || now - lastAt >= RadialController.HOLD_MS) {
            lastKey = key;
            lastAt = now;
            Function2<? super String, ? super String, Unit> function2 = listener;
            if (function2 != null) {
                function2.invoke(title, text);
            }
        }
    }
}
