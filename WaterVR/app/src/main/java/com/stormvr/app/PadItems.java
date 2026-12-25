package com.stormvr.app;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: ControllerActivity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/stormvr/app/PadItems;", "", "()V", "ids", "", "", "getIds", "()Ljava/util/List;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PadItems {
    public static final PadItems INSTANCE = new PadItems();
    private static final List<String> ids = CollectionsKt.listOf(new String[]{"trigger", "grip", "r2", "a", "b", "x", "y", "start", "l3"});

    private PadItems() {
    }

    public final List<String> getIds() {
        return ids;
    }
}
