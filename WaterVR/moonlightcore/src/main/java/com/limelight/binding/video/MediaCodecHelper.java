package com.limelight.binding.video;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import com.limelight.LimeLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class MediaCodecHelper {
    public static final boolean SHOULD_BYPASS_SOFTWARE_BLOCK;
    private static final List<String> amlogicDecoderPrefixes;
    private static final List<String> baselineProfileHackPrefixes;
    private static final List<String> blacklistedAdaptivePlaybackPrefixes;
    private static final List<String> blacklistedDecoderPrefixes;
    private static final List<String> constrainedHighProfilePrefixes;
    private static final List<String> directSubmitPrefixes;
    private static final List<String> exynosDecoderPrefixes;
    private static boolean initialized;
    private static boolean isAdreno620;
    private static boolean isLowEndSnapdragon;
    private static final List<String> kirinDecoderPrefixes;
    private static final List<String> knownVendorLowLatencyOptions;
    private static final List<String> mtkDecoderPrefixes;
    private static final List<String> preferredDecoders;
    private static final List<String> qualcommDecoderPrefixes;
    private static final List<String> refFrameInvalidationAvcPrefixes;
    private static final List<String> refFrameInvalidationHevcPrefixes;
    private static final List<String> spsFixupBitstreamFixupDecoderPrefixes;
    private static final List<String> tegraDecoderPrefixes;
    private static final List<String> useFourSlicesPrefixes;
    private static final List<String> whitelistedHevcDecoders;

    static {
        SHOULD_BYPASS_SOFTWARE_BLOCK = Build.HARDWARE.equals("ranchu") || Build.HARDWARE.equals("cheets") || Build.BRAND.equals("Android-x86");
        isLowEndSnapdragon = false;
        isAdreno620 = false;
        initialized = false;
        directSubmitPrefixes = new LinkedList();
        directSubmitPrefixes.add("omx.qcom");
        directSubmitPrefixes.add("omx.sec");
        directSubmitPrefixes.add("omx.exynos");
        directSubmitPrefixes.add("omx.intel");
        directSubmitPrefixes.add("omx.brcm");
        directSubmitPrefixes.add("omx.TI");
        directSubmitPrefixes.add("omx.arc");
        directSubmitPrefixes.add("omx.nvidia");
        directSubmitPrefixes.add("c2.");
        refFrameInvalidationAvcPrefixes = new LinkedList();
        refFrameInvalidationHevcPrefixes = new LinkedList();
        refFrameInvalidationHevcPrefixes.add("omx.exynos");
        refFrameInvalidationHevcPrefixes.add("c2.exynos");
        preferredDecoders = new LinkedList();
        blacklistedDecoderPrefixes = new LinkedList();
        if (!SHOULD_BYPASS_SOFTWARE_BLOCK) {
            blacklistedDecoderPrefixes.add("omx.google");
            blacklistedDecoderPrefixes.add("AVCDecoder");
            if (Build.VERSION.SDK_INT < 29) {
                blacklistedDecoderPrefixes.add("OMX.ffmpeg");
            }
        }
        blacklistedDecoderPrefixes.add("OMX.qcom.video.decoder.hevcswvdec");
        blacklistedDecoderPrefixes.add("OMX.SEC.hevc.sw.dec");
        spsFixupBitstreamFixupDecoderPrefixes = new LinkedList();
        spsFixupBitstreamFixupDecoderPrefixes.add("omx.nvidia");
        spsFixupBitstreamFixupDecoderPrefixes.add("omx.qcom");
        spsFixupBitstreamFixupDecoderPrefixes.add("omx.brcm");
        baselineProfileHackPrefixes = new LinkedList();
        baselineProfileHackPrefixes.add("omx.intel");
        blacklistedAdaptivePlaybackPrefixes = new LinkedList();
        blacklistedAdaptivePlaybackPrefixes.add("omx.intel");
        blacklistedAdaptivePlaybackPrefixes.add("omx.mtk");
        constrainedHighProfilePrefixes = new LinkedList();
        constrainedHighProfilePrefixes.add("omx.intel");
        whitelistedHevcDecoders = new LinkedList();
        if (Build.HARDWARE.equals("ranchu")) {
            whitelistedHevcDecoders.add("omx.google");
        }
        whitelistedHevcDecoders.add("omx.exynos");
        if (!Build.DEVICE.equalsIgnoreCase("shieldtablet") && !Build.DEVICE.equalsIgnoreCase("mocha")) {
            whitelistedHevcDecoders.add("omx.nvidia");
        }
        if (Build.DEVICE.startsWith("BRAVIA_")) {
            whitelistedHevcDecoders.add("omx.mtk");
        }
        if (Build.VERSION.SDK_INT >= 28 && !Build.DEVICE.equalsIgnoreCase("sabrina")) {
            whitelistedHevcDecoders.add("omx.amlogic");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            whitelistedHevcDecoders.add("omx.realtek");
        }
        whitelistedHevcDecoders.add("c2.");
        useFourSlicesPrefixes = new LinkedList();
        useFourSlicesPrefixes.add("omx.google");
        useFourSlicesPrefixes.add("AVCDecoder");
        useFourSlicesPrefixes.add("omx.ffmpeg");
        useFourSlicesPrefixes.add("c2.android");
        knownVendorLowLatencyOptions = new LinkedList();
        knownVendorLowLatencyOptions.add("vendor.qti-ext-dec-low-latency.enable");
        knownVendorLowLatencyOptions.add("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req");
        knownVendorLowLatencyOptions.add("vendor.rtc-ext-dec-low-latency.enable");
        knownVendorLowLatencyOptions.add("vendor.low-latency.enable");
        qualcommDecoderPrefixes = new LinkedList();
        qualcommDecoderPrefixes.add("omx.qcom");
        qualcommDecoderPrefixes.add("c2.qti");
        qualcommDecoderPrefixes.add("c2.qcom");
        tegraDecoderPrefixes = new LinkedList();
        tegraDecoderPrefixes.add("omx.nvidia");
        tegraDecoderPrefixes.add("c2.nvidia");
        mtkDecoderPrefixes = new LinkedList();
        mtkDecoderPrefixes.add("omx.mtk");
        mtkDecoderPrefixes.add("c2.mtk");
        kirinDecoderPrefixes = new LinkedList();
        kirinDecoderPrefixes.add("omx.hisi");
        kirinDecoderPrefixes.add("c2.hisi");
        exynosDecoderPrefixes = new LinkedList();
        exynosDecoderPrefixes.add("omx.exynos");
        exynosDecoderPrefixes.add("c2.exynos");
        amlogicDecoderPrefixes = new LinkedList();
        amlogicDecoderPrefixes.add("omx.amlogic");
        amlogicDecoderPrefixes.add("c2.amlogic");
    }

    public static boolean isNvidiaDecoder(String decoderName) {
        return isDecoderInList(tegraDecoderPrefixes, decoderName);
    }

    public static boolean isQualcommDecoder(String decoderName) {
        return isDecoderInList(qualcommDecoderPrefixes, decoderName);
    }

    private static boolean isPowerVR(String glRenderer) {
        return glRenderer.toLowerCase().contains("powervr");
    }

    private static String getAdrenoVersionString(String glRenderer) {
        String glRenderer2 = glRenderer.toLowerCase().trim();
        if (!glRenderer2.contains("adreno")) {
            return null;
        }
        Pattern modelNumberPattern = Pattern.compile("(.*)([0-9]{3})(.*)");
        Matcher matcher = modelNumberPattern.matcher(glRenderer2);
        if (!matcher.matches()) {
            return null;
        }
        String modelNumber = matcher.group(2);
        LimeLog.info("Found Adreno GPU: " + modelNumber);
        return modelNumber;
    }

    private static boolean isLowEndSnapdragonRenderer(String glRenderer) {
        String modelNumber = getAdrenoVersionString(glRenderer);
        if (modelNumber == null || modelNumber.charAt(1) != '0') {
            return false;
        }
        return true;
    }

    private static int getAdrenoRendererModelNumber(String glRenderer) {
        String modelNumber = getAdrenoVersionString(glRenderer);
        if (modelNumber == null) {
            return -1;
        }
        return Integer.parseInt(modelNumber);
    }

    private static boolean isGLES31SnapdragonRenderer(String glRenderer) {
        return getAdrenoRendererModelNumber(glRenderer) >= 400;
    }

    public static void initialize(Context context, String glRenderer) {
        if (initialized) {
            return;
        }
        if (context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv") || Build.MANUFACTURER.equalsIgnoreCase("Amazon")) {
            whitelistedHevcDecoders.add("omx.mtk");
            refFrameInvalidationHevcPrefixes.add("omx.mtk");
            refFrameInvalidationHevcPrefixes.add("c2.mtk");
            whitelistedHevcDecoders.add("omx.amlogic");
            refFrameInvalidationHevcPrefixes.add("omx.amlogic");
            refFrameInvalidationHevcPrefixes.add("c2.amlogic");
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ConfigurationInfo configInfo = activityManager.getDeviceConfigurationInfo();
        if (configInfo.reqGlEsVersion != 0) {
            LimeLog.info("OpenGL ES version: " + configInfo.reqGlEsVersion);
            isLowEndSnapdragon = isLowEndSnapdragonRenderer(glRenderer);
            isAdreno620 = getAdrenoRendererModelNumber(glRenderer) == 620;
            if (configInfo.reqGlEsVersion >= 196608) {
                LimeLog.info("Added omx.nvidia/c2.nvidia to reference frame invalidation support list");
                refFrameInvalidationAvcPrefixes.add("omx.nvidia");
                if (!Build.DEVICE.equalsIgnoreCase("dragon") && Build.VERSION.SDK_INT >= 30) {
                    refFrameInvalidationHevcPrefixes.add("omx.nvidia");
                }
                refFrameInvalidationAvcPrefixes.add("c2.nvidia");
                refFrameInvalidationHevcPrefixes.add("c2.nvidia");
                LimeLog.info("Added omx.qcom/c2.qti to reference frame invalidation support list");
                refFrameInvalidationAvcPrefixes.add("omx.qcom");
                refFrameInvalidationHevcPrefixes.add("omx.qcom");
                refFrameInvalidationAvcPrefixes.add("c2.qti");
                refFrameInvalidationHevcPrefixes.add("c2.qti");
                refFrameInvalidationAvcPrefixes.add("c2.mtk");
                refFrameInvalidationHevcPrefixes.add("c2.mtk");
                refFrameInvalidationAvcPrefixes.add("omx.mtk");
                refFrameInvalidationHevcPrefixes.add("omx.mtk");
                refFrameInvalidationHevcPrefixes.add("c2.qcom");
            }
            if (isGLES31SnapdragonRenderer(glRenderer)) {
                LimeLog.info("Added omx.qcom/c2.qti to HEVC decoders based on GLES 3.1+ support");
                whitelistedHevcDecoders.add("omx.qcom");
                whitelistedHevcDecoders.add("c2.qti");
            } else {
                blacklistedDecoderPrefixes.add("OMX.qcom.video.decoder.hevc");
                useFourSlicesPrefixes.add("omx.qcom");
            }
            if (isPowerVR(glRenderer)) {
                LimeLog.info("Added omx.mtk to HEVC decoders based on PowerVR GPU");
                whitelistedHevcDecoders.add("omx.mtk");
                if (glRenderer.contains("GX6")) {
                    LimeLog.info("Added omx.mtk/c2.mtk to RFI list for HEVC");
                    refFrameInvalidationHevcPrefixes.add("omx.mtk");
                    refFrameInvalidationHevcPrefixes.add("c2.mtk");
                }
            }
        }
        initialized = true;
    }

    private static boolean isDecoderInList(List<String> decoderList, String decoderName) {
        if (!initialized) {
            throw new IllegalStateException("MediaCodecHelper must be initialized before use");
        }
        for (String badPrefix : decoderList) {
            if (decoderName.length() >= badPrefix.length()) {
                String prefix = decoderName.substring(0, badPrefix.length());
                if (prefix.equalsIgnoreCase(badPrefix)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean decoderSupportsAndroidRLowLatency(MediaCodecInfo decoderInfo, String mimeType) {
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                if (decoderInfo.getCapabilitiesForType(mimeType).isFeatureSupported("low-latency")) {
                    LimeLog.info("Low latency decoding mode supported (FEATURE_LowLatency)");
                    return true;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    private static boolean decoderSupportsKnownVendorLowLatencyOption(String decoderName) {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        MediaCodec testCodec = null;
        try {
            testCodec = MediaCodec.createByCodecName(decoderName);
            for (String supportedOption : testCodec.getSupportedVendorParameters()) {
                for (String knownLowLatencyOption : knownVendorLowLatencyOptions) {
                    if (supportedOption.equalsIgnoreCase(knownLowLatencyOption)) {
                        LimeLog.info(decoderName + " supports known low latency option: " + supportedOption);
                        return true;
                    }
                }
            }
            if (testCodec == null) {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (testCodec == null) {
                return false;
            }
        } finally {
            if (testCodec != null) {
                testCodec.release();
            }
        }
        return false;
    }

    private static boolean decoderSupportsMaxOperatingRate(String decoderName) {
        return (isDecoderInList(qualcommDecoderPrefixes, decoderName) || isDecoderInList(refFrameInvalidationHevcPrefixes, decoderName) || isDecoderInList(refFrameInvalidationAvcPrefixes, decoderName)) && !isAdreno620;
    }

    public static boolean setDecoderLowLatencyOptions(MediaFormat videoFormat, MediaCodecInfo decoderInfo, boolean ultraLowLatency, int tryNumber) {
        boolean setNewOption = false;
        if (isNvidiaDecoder(decoderInfo.getName())) {
            safeSet(videoFormat, "media.low-latency.enable", 1);
            safeSet(videoFormat, "vendor.low-latency.enable", 1);
            safeSet(videoFormat, "disable-output-reorder", 1);
            safeSet(videoFormat, "vendor.nvidia.disable-output-reorder", 1);
            setNewOption = true;
        }
        if (tryNumber < 1) {
            videoFormat.setInteger("low-latency", 1);
            setNewOption = true;
            if (!ultraLowLatency && decoderSupportsAndroidRLowLatency(decoderInfo, videoFormat.getString("mime"))) {
                return true;
            }
        }
        if (tryNumber < 2) {
            Build.MANUFACTURER.equalsIgnoreCase("xiaomi");
            videoFormat.setInteger("vdec-lowlatency", 1);
            setNewOption = true;
        }
        if (tryNumber < 3) {
            if (decoderSupportsMaxOperatingRate(decoderInfo.getName())) {
                videoFormat.setInteger("operating-rate", 32767);
                setNewOption = true;
            } else {
                videoFormat.setInteger("priority", 0);
                setNewOption = true;
            }
        }
        if (isDecoderInList(qualcommDecoderPrefixes, decoderInfo.getName())) {
            if (tryNumber < 4) {
                boolean __isOmxQcom = decoderInfo.getName() != null && decoderInfo.getName().toLowerCase(Locale.US).startsWith("omx.qcom");
                safeSet(videoFormat, "vendor.qti-ext-dec-picture-order.enable", __isOmxQcom ? 0 : 1);
                setNewOption = true;
            }
            if (tryNumber < 5) {
                videoFormat.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
                videoFormat.setInteger("vendor.qti-ext-output-sw-fence-enable.value", 1);
                videoFormat.setInteger("vendor.qti-ext-output-fence.enable", 1);
                videoFormat.setInteger("vendor.qti-ext-output-fence.fence_type", 1);
                return true;
            }
            return setNewOption;
        }
        if (isDecoderInList(mtkDecoderPrefixes, decoderInfo.getName())) {
            if (tryNumber < 4) {
                safeSet(videoFormat, "vdec-lowlatency", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.cpu.boost.mode", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.cpu.boost.mode.value", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.dvfs.mode", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.dvfs.level", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.low-latency.mode", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.ultra-low-latency", 0);
                safeSet(videoFormat, "vendor.mtk.vdec.disable-idle", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.preload.frame.count", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.buffer.fetch.timeout.ms", 4);
                safeSet(videoFormat, "vendor.mtk.vdec.bq.guard.interval.time", 4);
                safeSet(videoFormat, "vendor.mtk.vdec.input.max.queue.depth", 3);
                safeSet(videoFormat, "vendor.mtk.vdec.output.max.queue.depth", 3);
                safeSet(videoFormat, "vendor.mtk.vdec.vsync.adjust.enable", 0);
                safeSet(videoFormat, "vendor.mtk.vdec.nvop.skip", 1);
                safeSet(videoFormat, "vendor.mtk.vdec.skip.mode", 0);
                safeSet(videoFormat, "vendor.mtk.vdec.drop.nonref.frame", 0);
                safeSet(videoFormat, "vendor.mtk.vdec.frame-drop.policy", 0);
                safeSet(videoFormat, "operating-rate", 32767);
                safeSet(videoFormat, "priority", 0);
            }
            return true;
        }
        if (isDecoderInList(kirinDecoderPrefixes, decoderInfo.getName())) {
            if (tryNumber < 4) {
                videoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
                videoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
                return true;
            }
            return setNewOption;
        }
        if (isDecoderInList(exynosDecoderPrefixes, decoderInfo.getName())) {
            if (tryNumber < 4) {
                videoFormat.setInteger("vendor.rtc-ext-dec-low-latency.enable", 1);
                return true;
            }
            return setNewOption;
        }
        if (isDecoderInList(amlogicDecoderPrefixes, decoderInfo.getName()) && tryNumber < 4) {
            videoFormat.setInteger("vendor.low-latency.enable", 1);
            return true;
        }
        return setNewOption;
    }

    public static boolean decoderSupportsFusedIdrFrame(MediaCodecInfo decoderInfo, String mimeType) {
        try {
            if (decoderInfo.getCapabilitiesForType(mimeType).isFeatureSupported("adaptive-playback")) {
                LimeLog.info("Decoder supports fused IDR frames (FEATURE_AdaptivePlayback)");
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean decoderSupportsAdaptivePlayback(MediaCodecInfo decoderInfo, String mimeType) {
        if (isDecoderInList(blacklistedAdaptivePlaybackPrefixes, decoderInfo.getName())) {
            LimeLog.info("Decoder blacklisted for adaptive playback");
            return false;
        }
        try {
            if (decoderInfo.getCapabilitiesForType(mimeType).isFeatureSupported("adaptive-playback")) {
                LimeLog.info("Adaptive playback supported (FEATURE_AdaptivePlayback)");
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean decoderNeedsConstrainedHighProfile(String decoderName) {
        return isDecoderInList(constrainedHighProfilePrefixes, decoderName);
    }

    public static boolean decoderCanDirectSubmit(String decoderName) {
        return isDecoderInList(directSubmitPrefixes, decoderName) && !isExynos4Device();
    }

    public static boolean decoderNeedsSpsBitstreamRestrictions(String decoderName) {
        return isDecoderInList(spsFixupBitstreamFixupDecoderPrefixes, decoderName);
    }

    public static boolean decoderNeedsBaselineSpsHack(String decoderName) {
        return isDecoderInList(baselineProfileHackPrefixes, decoderName);
    }

    public static byte getDecoderOptimalSlicesPerFrame(String decoderName) {
        if (isDecoderInList(useFourSlicesPrefixes, decoderName)) {
            return (byte) 4;
        }
        return (byte) 1;
    }

    public static boolean decoderSupportsRefFrameInvalidationAvc(String decoderName, int videoHeight) {
        if ((videoHeight > 720 && isLowEndSnapdragon) || Build.DEVICE.equals("b3") || Build.DEVICE.equals("b5")) {
            return false;
        }
        return isDecoderInList(refFrameInvalidationAvcPrefixes, decoderName);
    }

    public static boolean decoderSupportsRefFrameInvalidationHevc(MediaCodecInfo decoderInfo) {
        if (decoderSupportsAndroidRLowLatency(decoderInfo, "video/hevc") || decoderSupportsKnownVendorLowLatencyOption(decoderInfo.getName())) {
            LimeLog.info("Enabling HEVC RFI based on low latency option support");
            return true;
        }
        return isDecoderInList(refFrameInvalidationHevcPrefixes, decoderInfo.getName());
    }

    public static boolean decoderSupportsRefFrameInvalidationAv1(MediaCodecInfo decoderInfo) {
        if (decoderSupportsAndroidRLowLatency(decoderInfo, "video/av01") || decoderSupportsKnownVendorLowLatencyOption(decoderInfo.getName())) {
            LimeLog.info("Enabling AV1 RFI based on low latency option support");
            return true;
        }
        return false;
    }

    public static boolean decoderIsWhitelistedForHevc(MediaCodecInfo decoderInfo) {
        if (decoderInfo.getName().contains("sw")) {
            LimeLog.info("Disallowing HEVC on software decoder: " + decoderInfo.getName());
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && (!decoderInfo.isHardwareAccelerated() || decoderInfo.isSoftwareOnly())) {
            LimeLog.info("Disallowing HEVC on software decoder: " + decoderInfo.getName());
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            LimeLog.info("Media performance class: " + Build.VERSION.MEDIA_PERFORMANCE_CLASS);
            if (Build.VERSION.MEDIA_PERFORMANCE_CLASS >= 31) {
                LimeLog.info("Allowing HEVC based on media performance class");
                return true;
            }
        }
        if (decoderSupportsAndroidRLowLatency(decoderInfo, "video/hevc")) {
            LimeLog.info("Allowing HEVC based on FEATURE_LowLatency support");
            return true;
        }
        return isDecoderInList(whitelistedHevcDecoders, decoderInfo.getName());
    }

    public static boolean isDecoderWhitelistedForAv1(MediaCodecInfo decoderInfo) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        if (decoderInfo.getName().contains("sw")) {
            LimeLog.info("Disallowing AV1 on software decoder: " + decoderInfo.getName());
            return false;
        }
        if (!decoderInfo.isHardwareAccelerated() || decoderInfo.isSoftwareOnly()) {
            LimeLog.info("Disallowing AV1 on software decoder: " + decoderInfo.getName());
            return false;
        }
        return true;
    }

    private static LinkedList<MediaCodecInfo> getMediaCodecList() {
        LinkedList<MediaCodecInfo> infoList = new LinkedList<>();
        MediaCodecList mcl = new MediaCodecList(0);
        Collections.addAll(infoList, mcl.getCodecInfos());
        return infoList;
    }

    public static String dumpDecoders() throws Exception {
        String str = "";
        for (MediaCodecInfo codecInfo : getMediaCodecList()) {
            if (!codecInfo.isEncoder()) {
                str = str + "Decoder: " + codecInfo.getName() + "\n";
                for (String type : codecInfo.getSupportedTypes()) {
                    str = str + "\t" + type + "\n";
                    MediaCodecInfo.CodecCapabilities caps = codecInfo.getCapabilitiesForType(type);
                    for (MediaCodecInfo.CodecProfileLevel profile : caps.profileLevels) {
                        str = str + "\t\t" + profile.profile + " " + profile.level + "\n";
                    }
                }
            }
        }
        return str;
    }

    private static MediaCodecInfo findPreferredDecoder() {
        if (!initialized) {
            throw new IllegalStateException("MediaCodecHelper must be initialized before use");
        }
        for (String preferredDecoder : preferredDecoders) {
            for (MediaCodecInfo codecInfo : getMediaCodecList()) {
                if (!codecInfo.isEncoder() && preferredDecoder.equalsIgnoreCase(codecInfo.getName())) {
                    LimeLog.info("Preferred decoder choice is " + codecInfo.getName());
                    return codecInfo;
                }
            }
        }
        return null;
    }

    private static boolean isCodecBlacklisted(MediaCodecInfo codecInfo) {
        if (Build.VERSION.SDK_INT >= 29 && !SHOULD_BYPASS_SOFTWARE_BLOCK && codecInfo.isSoftwareOnly()) {
            LimeLog.info("Skipping software-only decoder: " + codecInfo.getName());
            return true;
        }
        if (isDecoderInList(blacklistedDecoderPrefixes, codecInfo.getName())) {
            LimeLog.info("Skipping blacklisted decoder: " + codecInfo.getName());
            return true;
        }
        return false;
    }

    public static MediaCodecInfo findFirstDecoder(String mimeType) {
        for (MediaCodecInfo codecInfo : getMediaCodecList()) {
            if (!codecInfo.isEncoder() && (Build.VERSION.SDK_INT < 29 || !codecInfo.isAlias())) {
                for (String mime : codecInfo.getSupportedTypes()) {
                    if (mime.equalsIgnoreCase(mimeType) && !isCodecBlacklisted(codecInfo)) {
                        LimeLog.info("First decoder choice is " + codecInfo.getName());
                        return codecInfo;
                    }
                }
            }
        }
        return null;
    }

    public static MediaCodecInfo findProbableSafeDecoder(String mimeType, int requiredProfile) {
        MediaCodecInfo info = findPreferredDecoder();
        if (info != null) {
            return info;
        }
        try {
            return findKnownSafeDecoder(mimeType, requiredProfile);
        } catch (Exception e) {
            return findFirstDecoder(mimeType);
        }
    }

    private static MediaCodecInfo findKnownSafeDecoder(String mimeType, int requiredProfile) throws Exception {
        for (int i = 0; i < 2; i++) {
            for (MediaCodecInfo codecInfo : getMediaCodecList()) {
                if (!codecInfo.isEncoder() && (Build.VERSION.SDK_INT < 29 || !codecInfo.isAlias())) {
                    for (String mime : codecInfo.getSupportedTypes()) {
                        if (mime.equalsIgnoreCase(mimeType)) {
                            LimeLog.info("Examining decoder capabilities of " + codecInfo.getName() + " (round " + (i + 1) + ")");
                            if (isCodecBlacklisted(codecInfo)) {
                                continue;
                            } else {
                                MediaCodecInfo.CodecCapabilities caps = codecInfo.getCapabilitiesForType(mime);
                                if (i != 0 || decoderSupportsAndroidRLowLatency(codecInfo, mime)) {
                                    if (requiredProfile != -1) {
                                        for (MediaCodecInfo.CodecProfileLevel profile : caps.profileLevels) {
                                            if (profile.profile == requiredProfile) {
                                                LimeLog.info("Decoder " + codecInfo.getName() + " supports required profile");
                                                return codecInfo;
                                            }
                                        }
                                        LimeLog.info("Decoder " + codecInfo.getName() + " does NOT support required profile");
                                    } else {
                                        return codecInfo;
                                    }
                                } else {
                                    LimeLog.info("Skipping decoder that lacks FEATURE_LowLatency for round 1");
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String readCpuinfo() throws Exception {
        StringBuilder cpuInfo = new StringBuilder();
        BufferedReader br = new BufferedReader(new FileReader(new File("/proc/cpuinfo")));
        while (true) {
            try {
                int ch = br.read();
                if (ch != -1) {
                    cpuInfo.append((char) ch);
                } else {
                    String string = cpuInfo.toString();
                    br.close();
                    return string;
                }
            } catch (Throwable th) {
                try {
                    br.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private static boolean stringContainsIgnoreCase(String string, String substring) {
        return string.toLowerCase(Locale.ENGLISH).contains(substring.toLowerCase(Locale.ENGLISH));
    }

    public static boolean isExynos4Device() {
        try {
            String cpuInfo = readCpuinfo();
            if (stringContainsIgnoreCase(cpuInfo, "SMDK4")) {
                LimeLog.info("Found SMDK4 in /proc/cpuinfo");
                return true;
            }
            if (stringContainsIgnoreCase(cpuInfo, "Exynos 4")) {
                LimeLog.info("Found Exynos 4 in /proc/cpuinfo");
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
            try {
                File systemDir = new File("/sys/devices/system");
                File[] files = systemDir.listFiles();
                if (files != null) {
                    for (File f : files) {
                        if (stringContainsIgnoreCase(f.getName(), "exynos4")) {
                            LimeLog.info("Found exynos4 in /sys/devices/system");
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
    }

    private static void safeSet(MediaFormat format, String key, int value) {
        try {
            format.setInteger(key, value);
        } catch (Throwable th) {
        }
    }

    private static void safeSet(MediaFormat format, String key, boolean value) {
        try {
            format.setInteger(key, value ? 1 : 0);
        } catch (Throwable th) {
        }
    }

    private static void safeSet(MediaFormat format, String key, long value) {
        try {
            format.setLong(key, value);
        } catch (Throwable th) {
        }
    }

    private static void safeSet(MediaFormat format, String key, String value) {
        try {
            format.setString(key, value);
        } catch (Throwable th) {
        }
    }

    public static void applyExtraVendorOptions(MediaFormat videoFormat, String decoderName) {
        if (videoFormat == null || decoderName == null) {
            return;
        }
        if (isNvidiaDecoder(decoderName)) {
            safeSet(videoFormat, "media.low-latency.enable", 1);
            safeSet(videoFormat, "vendor.low-latency.enable", 1);
            safeSet(videoFormat, "disable-output-reorder", 1);
            safeSet(videoFormat, "vendor.nvidia.disable-output-reorder", 1);
        }
        if (isQualcommDecoder(decoderName)) {
            safeSet(videoFormat, "vendor.qti-ext-dec-low-latency.enable", 1);
            safeSet(videoFormat, "vendor.qti-ext-dec-picture-order.enable", 0);
            safeSet(videoFormat, "vendor.qti-ext-dec-frame-drop.enable", 1);
        }
        if (decoderName != null && decoderName.toLowerCase(Locale.US).startsWith("omx.qcom")) {
            safeSet(videoFormat, "vendor.qti-ext-dec-low-latency.enable", 1);
            safeSet(videoFormat, "vendor.qti-ext-dec-picture-order.enable", 0);
            safeSet(videoFormat, "vendor.qti-ext-dec-frame-drop.enable", 1);
            safeSet(videoFormat, "vendor.qti-ext-dec-dpb-output-delay.enable", 0);
            safeSet(videoFormat, "vendor.qti-ext-dec-picture-type.enable", 0);
            try {
                videoFormat.setInteger("operating-rate", 32767);
            } catch (Throwable th) {
            }
            try {
                videoFormat.setInteger("priority", 0);
            } catch (Throwable th2) {
            }
        }
    }
}
