package com.stormvr.app.applauncher;

import android.content.ComponentName;
import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppEntry.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/stormvr/app/applauncher/AppEntry;", "", "packageName", "", "label", "component", "Landroid/content/ComponentName;", "isSystem", "", "icon", "Landroid/graphics/Bitmap;", "hasOwnIcon", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/ComponentName;ZLandroid/graphics/Bitmap;Z)V", "getComponent", "()Landroid/content/ComponentName;", "getHasOwnIcon", "()Z", "getIcon", "()Landroid/graphics/Bitmap;", "getLabel", "()Ljava/lang/String;", "getPackageName", "equals", "other", "hashCode", "", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppEntry {
    private final ComponentName component;
    private final boolean hasOwnIcon;
    private final Bitmap icon;
    private final boolean isSystem;
    private final String label;
    private final String packageName;

    public AppEntry(String packageName, String label, ComponentName component, boolean isSystem, Bitmap icon, boolean hasOwnIcon) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.packageName = packageName;
        this.label = label;
        this.component = component;
        this.isSystem = isSystem;
        this.icon = icon;
        this.hasOwnIcon = hasOwnIcon;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ComponentName getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: isSystem, reason: from getter */
    public final boolean getIsSystem() {
        return this.isSystem;
    }

    public final Bitmap getIcon() {
        return this.icon;
    }

    public final boolean getHasOwnIcon() {
        return this.hasOwnIcon;
    }

    public boolean equals(Object other) {
        return (other instanceof AppEntry) && Intrinsics.areEqual(((AppEntry) other).packageName, this.packageName);
    }

    public int hashCode() {
        return this.packageName.hashCode();
    }
}
