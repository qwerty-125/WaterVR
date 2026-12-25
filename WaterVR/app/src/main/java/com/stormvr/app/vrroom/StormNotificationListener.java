package com.stormvr.app.vrroom;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StormNotificationListener.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/stormvr/app/vrroom/StormNotificationListener;", "Landroid/service/notification/NotificationListenerService;", "()V", "onNotificationPosted", "", "sbn", "Landroid/service/notification/StatusBarNotification;", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StormNotificationListener extends NotificationListenerService {
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification sbn) {
        Notification n;
        Bundle e;
        String app;
        StringBuilder sbAppend;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (NoticeBus.INSTANCE.getListener() == null || Intrinsics.areEqual(sbn.getPackageName(), getPackageName()) || (n = sbn.getNotification()) == null || (n.flags & 512) != 0 || sbn.isOngoing() || (e = n.extras) == null) {
            return;
        }
        CharSequence charSequence = e.getCharSequence("android.title");
        String title = charSequence != null ? charSequence.toString() : null;
        if (title == null) {
            title = "";
        }
        CharSequence charSequence2 = e.getCharSequence("android.bigText");
        if (charSequence2 == null) {
            charSequence2 = e.getCharSequence("android.text");
        }
        String string = charSequence2 != null ? charSequence2.toString() : null;
        String text = string != null ? string : "";
        if (title.length() == 0) {
            if (text.length() == 0) {
                return;
            }
        }
        try {
            app = getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(sbn.getPackageName(), 0)).toString();
        } catch (Throwable th) {
            app = sbn.getPackageName();
        }
        NoticeBus noticeBus = NoticeBus.INSTANCE;
        Intrinsics.checkNotNull(app);
        if (title.length() > 0) {
            if (text.length() > 0) {
                sbAppend = new StringBuilder().append(title).append(": ");
            } else {
                sbAppend = new StringBuilder().append(title);
            }
        } else {
            sbAppend = new StringBuilder().append(title);
        }
        noticeBus.post(app, sbAppend.append(text).toString());
    }
}
