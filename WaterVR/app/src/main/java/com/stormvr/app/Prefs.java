package com.stormvr.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.stormvr.app.vrroom.VrRoomActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Prefs.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\bF\n\u0002\u0010\t\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R$\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R$\u0010!\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R$\u0010$\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R$\u0010'\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R$\u0010.\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R$\u00101\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R$\u00104\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010\u0015\"\u0004\b6\u0010\u0017R$\u00107\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u0010\t\"\u0004\b9\u0010\u000bR$\u0010:\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010-\"\u0004\b<\u0010=R$\u0010>\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010\u0015\"\u0004\b@\u0010\u0017R$\u0010A\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010\t\"\u0004\bC\u0010\u000bR$\u0010D\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010-\"\u0004\bF\u0010=R$\u0010G\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010\u0015\"\u0004\bI\u0010\u0017R$\u0010J\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bK\u0010-\"\u0004\bL\u0010=R\u0016\u0010M\u001a\n O*\u0004\u0018\u00010N0NX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010P\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010-\"\u0004\bR\u0010=R$\u0010S\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bT\u0010-\"\u0004\bU\u0010=R$\u0010V\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u0010-\"\u0004\bX\u0010=R$\u0010Y\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u0010-\"\u0004\b[\u0010=R$\u0010\\\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b]\u0010\u0015\"\u0004\b^\u0010\u0017R$\u0010_\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010-\"\u0004\ba\u0010=R$\u0010b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bc\u0010\u0015\"\u0004\bd\u0010\u0017R$\u0010e\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bf\u0010\u0015\"\u0004\bg\u0010\u0017R$\u0010h\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010\u0015\"\u0004\bj\u0010\u0017R$\u0010k\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010\u0015\"\u0004\bm\u0010\u0017R$\u0010n\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010-\"\u0004\bp\u0010=R$\u0010q\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010\u0015\"\u0004\bs\u0010\u0017R$\u0010t\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bu\u0010-\"\u0004\bv\u0010=R$\u0010w\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010\u0015\"\u0004\by\u0010\u0017R$\u0010z\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010\u0015\"\u0004\b|\u0010\u0017R$\u0010}\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b~\u0010\u0015\"\u0004\b\u007f\u0010\u0017R'\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010\t\"\u0005\b\u0082\u0001\u0010\u000bR'\u0010\u0083\u0001\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u0010-\"\u0005\b\u0085\u0001\u0010=R'\u0010\u0086\u0001\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u0010-\"\u0005\b\u0088\u0001\u0010=R'\u0010\u0089\u0001\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008a\u0001\u0010\u0015\"\u0005\b\u008b\u0001\u0010\u0017R'\u0010\u008c\u0001\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008d\u0001\u0010\u0015\"\u0005\b\u008e\u0001\u0010\u0017R'\u0010\u008f\u0001\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020+8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0090\u0001\u0010-\"\u0005\b\u0091\u0001\u0010=R'\u0010\u0092\u0001\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0093\u0001\u0010\u0015\"\u0005\b\u0094\u0001\u0010\u0017R+\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0007\u0010\u0005\u001a\u00030\u0095\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R'\u0010\u009b\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009c\u0001\u0010\t\"\u0005\b\u009d\u0001\u0010\u000bR'\u0010\u009e\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009f\u0001\u0010\t\"\u0005\b \u0001\u0010\u000bR'\u0010¡\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¢\u0001\u0010\t\"\u0005\b£\u0001\u0010\u000bR'\u0010¤\u0001\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¥\u0001\u0010\u0015\"\u0005\b¦\u0001\u0010\u0017R'\u0010§\u0001\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¨\u0001\u0010\u0015\"\u0005\b©\u0001\u0010\u0017¨\u0006ª\u0001"}, d2 = {"Lcom/stormvr/app/Prefs;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "v", "", "authPeers", "getAuthPeers", "()Ljava/lang/String;", "setAuthPeers", "(Ljava/lang/String;)V", "", "baroGain", "getBaroGain", "()F", "setBaroGain", "(F)V", "", "baroOn", "getBaroOn", "()Z", "setBaroOn", "(Z)V", "btForward", "getBtForward", "setBtForward", "dev6dof", "getDev6dof", "setDev6dof", "devHands", "getDevHands", "setDevHands", "devHandsToSteam", "getDevHandsToSteam", "setDevHandsToSteam", "devPhone6dof", "getDevPhone6dof", "setDevPhone6dof", "devRadial", "getDevRadial", "setDevRadial", "deviceId", "", "getDeviceId", "()I", "discoverable", "getDiscoverable", "setDiscoverable", "extrasToSteam", "getExtrasToSteam", "setExtrasToSteam", "firstRunDone", "getFirstRunDone", "setFirstRunDone", "handCam", "getHandCam", "setHandCam", "handOrient", "getHandOrient", "setHandOrient", "(I)V", "handOutlineFlip", "getHandOutlineFlip", "setHandOutlineFlip", "host", "getHost", "setHost", "leanCm", "getLeanCm", "setLeanCm", "leanOn", "getLeanOn", "setLeanOn", "orientation", "getOrientation", "setOrientation", "p", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "padDefault", "getPadDefault", "setPadDefault", "port", "getPort", "setPort", "predictionMs", "getPredictionMs", "setPredictionMs", "rateHz", "getRateHz", "setRateHz", "requireAuth", "getRequireAuth", "setRequireAuth", "rootState", "getRootState", "setRootState", "saberAr", "getSaberAr", "setSaberAr", "saberGyro", "getSaberGyro", "setSaberGyro", "saberHands", "getSaberHands", "setSaberHands", "saberLookFixed", "getSaberLookFixed", "setSaberLookFixed", "saberStart", "getSaberStart", "setSaberStart", "saberTiltInvert", "getSaberTiltInvert", "setSaberTiltInvert", "saberTiltSens", "getSaberTiltSens", "setSaberTiltSens", "saberVrEnabled", "getSaberVrEnabled", "setSaberVrEnabled", "showFps", "getShowFps", "setShowFps", "sixDof", "getSixDof", "setSixDof", "skipVersion", "getSkipVersion", "setSkipVersion", "startNormalApp", "getStartNormalApp", "setStartNormalApp", "startVrApp", "getStartVrApp", "setStartVrApp", "steamVrAuto", "getSteamVrAuto", "setSteamVrAuto", "steamVrLaunch", "getSteamVrLaunch", "setSteamVrLaunch", "steamVrScreen", "getSteamVrScreen", "setSteamVrScreen", "steamVrTile", "getSteamVrTile", "setSteamVrTile", "", "updateCheckedAt", "getUpdateCheckedAt", "()J", "setUpdateCheckedAt", "(J)V", "updateInfo", "getUpdateInfo", "setUpdateInfo", "updateRepo", "getUpdateRepo", "setUpdateRepo", "versionOverride", "getVersionOverride", "setVersionOverride", "vrMuteSystem", "getVrMuteSystem", "setVrMuteSystem", "vrNotifs", "getVrNotifs", "setVrNotifs", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Prefs {
    private final SharedPreferences p;

    public Prefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = context.getSharedPreferences("stormvr", 0);
    }

    public final String getHost() {
        String string = this.p.getString("host", "");
        return string == null ? "" : string;
    }

    public final void setHost(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.p.edit().putString("host", v).apply();
    }

    public final int getPort() {
        return this.p.getInt("port", 5556);
    }

    public final void setPort(int v) {
        this.p.edit().putInt("port", v).apply();
    }

    public final int getRateHz() {
        return this.p.getInt("rate", 120);
    }

    public final void setRateHz(int v) {
        this.p.edit().putInt("rate", v).apply();
    }

    public final int getOrientation() {
        int it = this.p.getInt("orient", 0);
        if (it == 0) {
            return 1;
        }
        return RangesKt.coerceIn(it, 1, 2);
    }

    public final void setOrientation(int v) {
        this.p.edit().putInt("orient", v).apply();
    }

    public final boolean getSixDof() {
        return this.p.getBoolean("sixdof", false) && this.p.getBoolean("dev6dof", false);
    }

    public final void setSixDof(boolean v) {
        this.p.edit().putBoolean("sixdof", v).apply();
    }

    public final boolean getDev6dof() {
        return this.p.getBoolean("dev6dof", false);
    }

    public final void setDev6dof(boolean v) {
        this.p.edit().putBoolean("dev6dof", v).apply();
    }

    public final boolean getDevRadial() {
        return this.p.getBoolean("devradial", true);
    }

    public final void setDevRadial(boolean v) {
        this.p.edit().putBoolean("devradial", v).apply();
    }

    public final boolean getDevPhone6dof() {
        return this.p.getBoolean("devphone6dof", false);
    }

    public final void setDevPhone6dof(boolean v) {
        this.p.edit().putBoolean("devphone6dof", v).apply();
    }

    public final boolean getDevHands() {
        return this.p.getBoolean("devhands67", true);
    }

    public final void setDevHands(boolean v) {
        this.p.edit().putBoolean("devhands67", v).apply();
    }

    public final boolean getDevHandsToSteam() {
        return this.p.getBoolean("devhandssteam", false);
    }

    public final void setDevHandsToSteam(boolean v) {
        this.p.edit().putBoolean("devhandssteam", v).apply();
    }

    public final int getRootState() {
        return this.p.getInt("rootstate", 0);
    }

    public final void setRootState(int v) {
        this.p.edit().putInt("rootstate", v).apply();
    }

    public final int getSaberStart() {
        return RangesKt.coerceIn(this.p.getInt("saberstart", 0), 0, 2);
    }

    public final void setSaberStart(int v) {
        this.p.edit().putInt("saberstart", RangesKt.coerceIn(v, 0, 2)).apply();
    }

    public final int getHandOrient() {
        return RangesKt.coerceIn(this.p.getInt("handorient", 1), 0, 2);
    }

    public final void setHandOrient(int v) {
        this.p.edit().putInt("handorient", RangesKt.coerceIn(v, 0, 2)).apply();
    }

    public final boolean getHandOutlineFlip() {
        return this.p.getBoolean("handoutlineflip", false);
    }

    public final void setHandOutlineFlip(boolean v) {
        this.p.edit().putBoolean("handoutlineflip", v).apply();
    }

    public final boolean getSteamVrTile() {
        return this.p.getBoolean("steamvrtile", true);
    }

    public final void setSteamVrTile(boolean v) {
        this.p.edit().putBoolean("steamvrtile", v).apply();
    }

    public final boolean getSteamVrLaunch() {
        return this.p.getBoolean("steamvrlaunch", true);
    }

    public final void setSteamVrLaunch(boolean v) {
        this.p.edit().putBoolean("steamvrlaunch", v).apply();
    }

    public final boolean getSteamVrAuto() {
        return this.p.getBoolean("steamvrauto", false);
    }

    public final void setSteamVrAuto(boolean v) {
        this.p.edit().putBoolean("steamvrauto", v).apply();
    }

    public final int getSteamVrScreen() {
        return RangesKt.coerceIn(this.p.getInt("steamvrscreen", 0), 0, 2);
    }

    public final void setSteamVrScreen(int v) {
        this.p.edit().putInt("steamvrscreen", RangesKt.coerceIn(v, 0, 2)).apply();
    }

    public final boolean getShowFps() {
        return this.p.getBoolean("showfps", false);
    }

    public final void setShowFps(boolean v) {
        this.p.edit().putBoolean("showfps", v).apply();
    }

    public final boolean getSaberAr() {
        return this.p.getBoolean("saberar", false);
    }

    public final void setSaberAr(boolean v) {
        this.p.edit().putBoolean("saberar", v).apply();
    }

    public final boolean getSaberHands() {
        return this.p.getBoolean(VrRoomActivity.EXTRA_SABER, false);
    }

    public final void setSaberHands(boolean v) {
        this.p.edit().putBoolean(VrRoomActivity.EXTRA_SABER, v).apply();
    }

    public final int getPredictionMs() {
        return this.p.getInt("predms", 30);
    }

    public final void setPredictionMs(int v) {
        this.p.edit().putInt("predms", v).apply();
    }

    public final boolean getBtForward() {
        return this.p.getBoolean("btfwd", true);
    }

    public final void setBtForward(boolean v) {
        this.p.edit().putBoolean("btfwd", v).apply();
    }

    public final boolean getLeanOn() {
        return this.p.getBoolean("leanon", false);
    }

    public final void setLeanOn(boolean v) {
        this.p.edit().putBoolean("leanon", v).apply();
    }

    public final int getLeanCm() {
        return RangesKt.coerceIn(this.p.getInt("leancm", 20), 2, 60);
    }

    public final void setLeanCm(int v) {
        this.p.edit().putInt("leancm", RangesKt.coerceIn(v, 2, 60)).apply();
    }

    public final boolean getBaroOn() {
        return this.p.getBoolean("baroon", false);
    }

    public final void setBaroOn(boolean v) {
        this.p.edit().putBoolean("baroon", v).apply();
    }

    public final float getBaroGain() {
        return RangesKt.coerceIn(this.p.getFloat("barogain", 1.0f), 0.3f, 3.0f);
    }

    public final void setBaroGain(float v) {
        this.p.edit().putFloat("barogain", RangesKt.coerceIn(v, 0.3f, 3.0f)).apply();
    }

    public final boolean getExtrasToSteam() {
        return this.p.getBoolean("extrassteam", true);
    }

    public final void setExtrasToSteam(boolean v) {
        this.p.edit().putBoolean("extrassteam", v).apply();
    }

    public final boolean getSaberLookFixed() {
        return this.p.getBoolean("saberfixed", false);
    }

    public final void setSaberLookFixed(boolean v) {
        this.p.edit().putBoolean("saberfixed", v).apply();
    }

    public final int getStartNormalApp() {
        return RangesKt.coerceIn(this.p.getInt("startnormal", 0), 0, 5);
    }

    public final void setStartNormalApp(int v) {
        this.p.edit().putInt("startnormal", RangesKt.coerceIn(v, 0, 5)).apply();
    }

    public final int getStartVrApp() {
        return RangesKt.coerceIn(this.p.getInt("startvr", 0), 0, 5);
    }

    public final void setStartVrApp(int v) {
        this.p.edit().putInt("startvr", RangesKt.coerceIn(v, 0, 5)).apply();
    }

    public final boolean getFirstRunDone() {
        return this.p.getBoolean("firstrundone", false);
    }

    public final void setFirstRunDone(boolean v) {
        this.p.edit().putBoolean("firstrundone", v).apply();
    }

    public final String getUpdateRepo() {
        String string = this.p.getString("updaterepo", "");
        return string == null ? "" : string;
    }

    public final void setUpdateRepo(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.p.edit().putString("updaterepo", v).apply();
    }

    public final String getUpdateInfo() {
        String string = this.p.getString("updateinfo", "");
        return string == null ? "" : string;
    }

    public final void setUpdateInfo(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.p.edit().putString("updateinfo", v).apply();
    }

    public final String getVersionOverride() {
        String string = this.p.getString("verover", "");
        return string == null ? "" : string;
    }

    public final void setVersionOverride(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.p.edit().putString("verover", StringsKt.trim((CharSequence) v).toString()).apply();
    }

    public final boolean getVrNotifs() {
        return this.p.getBoolean("vrnotifs", true);
    }

    public final void setVrNotifs(boolean v) {
        this.p.edit().putBoolean("vrnotifs", v).apply();
    }

    public final boolean getVrMuteSystem() {
        return this.p.getBoolean("vrmutesys", false);
    }

    public final void setVrMuteSystem(boolean v) {
        this.p.edit().putBoolean("vrmutesys", v).apply();
    }

    public final long getUpdateCheckedAt() {
        return this.p.getLong("updatechecked", 0L);
    }

    public final void setUpdateCheckedAt(long v) {
        this.p.edit().putLong("updatechecked", v).apply();
    }

    public final String getSkipVersion() {
        String string = this.p.getString("skipversion", "");
        return string == null ? "" : string;
    }

    public final void setSkipVersion(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.p.edit().putString("skipversion", v).apply();
    }

    public final String getHandCam() {
        String string = this.p.getString("handcam", "");
        return string == null ? "" : string;
    }

    public final void setHandCam(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.p.edit().putString("handcam", v).apply();
    }

    public final boolean getDiscoverable() {
        return this.p.getBoolean("discoverable", true);
    }

    public final void setDiscoverable(boolean v) {
        this.p.edit().putBoolean("discoverable", v).apply();
    }

    public final boolean getRequireAuth() {
        return this.p.getBoolean("requireauth", false);
    }

    public final void setRequireAuth(boolean v) {
        this.p.edit().putBoolean("requireauth", v).apply();
    }

    public final String getAuthPeers() {
        String string = this.p.getString("authpeers", "");
        return string == null ? "" : string;
    }

    public final void setAuthPeers(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.p.edit().putString("authpeers", v).apply();
    }

    public final boolean getSaberTiltInvert() {
        return this.p.getBoolean("sabertiltinv", false);
    }

    public final void setSaberTiltInvert(boolean v) {
        this.p.edit().putBoolean("sabertiltinv", v).apply();
    }

    public final int getSaberTiltSens() {
        return RangesKt.coerceIn(this.p.getInt("sabertiltsens", 1), 0, 2);
    }

    public final void setSaberTiltSens(int v) {
        this.p.edit().putInt("sabertiltsens", RangesKt.coerceIn(v, 0, 2)).apply();
    }

    public final boolean getSaberGyro() {
        return this.p.getBoolean("sabergyro", true);
    }

    public final void setSaberGyro(boolean v) {
        this.p.edit().putBoolean("sabergyro", v).apply();
    }

    public final boolean getSaberVrEnabled() {
        return this.p.getBoolean("sabervr", false);
    }

    public final void setSaberVrEnabled(boolean v) {
        this.p.edit().putBoolean("sabervr", v).apply();
    }

    public final int getPadDefault() {
        return RangesKt.coerceIn(this.p.getInt("paddefault", 0), 0, 1);
    }

    public final void setPadDefault(int v) {
        this.p.edit().putInt("paddefault", v).apply();
    }

    public final int getDeviceId() {
        int id = this.p.getInt("deviceId", 0);
        if (id == 0) {
            id = (int) (System.nanoTime() ^ 1398035021);
            if (id == 0) {
                id = 1;
            }
            this.p.edit().putInt("deviceId", id).apply();
        }
        return id;
    }
}
