package com.stormvr.app.vrroom;

import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VrUi.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/stormvr/app/vrroom/Key;", "", "type", "", "lower", "", "upper", "weight", "", "vk", "(ILjava/lang/String;Ljava/lang/String;FI)V", "getLower", "()Ljava/lang/String;", "r", "Landroid/graphics/RectF;", "getR", "()Landroid/graphics/RectF;", "getType", "()I", "getUpper", "getVk", "getWeight", "()F", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Key {
    private final String lower;
    private final RectF r;
    private final int type;
    private final String upper;
    private final int vk;
    private final float weight;

    public Key(int type, String lower, String upper, float weight, int vk) {
        Intrinsics.checkNotNullParameter(lower, "lower");
        Intrinsics.checkNotNullParameter(upper, "upper");
        this.type = type;
        this.lower = lower;
        this.upper = upper;
        this.weight = weight;
        this.vk = vk;
        this.r = new RectF();
    }

    public /* synthetic */ Key(int i, String str, String str2, float f, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i3 & 4) != 0 ? str : str2, (i3 & 8) != 0 ? 1.0f : f, (i3 & 16) != 0 ? 0 : i2);
    }

    public final String getLower() {
        return this.lower;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUpper() {
        return this.upper;
    }

    public final int getVk() {
        return this.vk;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final RectF getR() {
        return this.r;
    }
}
