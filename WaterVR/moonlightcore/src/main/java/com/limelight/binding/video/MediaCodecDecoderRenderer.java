package com.limelight.binding.video;

import android.app.Activity;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.util.Range;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.limelight.BuildConfig;
import com.limelight.LimeLog;
import com.limelight.R;
import com.limelight.nvstream.av.video.VideoDecoderRenderer;
import com.limelight.nvstream.jni.MoonBridge;
import com.limelight.preferences.PreferenceConfiguration;
import com.limelight.utils.Stereo3DRenderer;
import com.limelight.utils.TrafficStatsHelper;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.jcodec.codecs.h264.H264Utils;
import org.jcodec.codecs.h264.io.model.SeqParameterSet;
import org.jcodec.codecs.h264.io.model.VUIParameters;

/* JADX INFO: loaded from: classes2.dex */
public class MediaCodecDecoderRenderer extends VideoDecoderRenderer implements Choreographer.FrameCallback {
    private static final int CR_FLAG_ALL = 7;
    private static final int CR_FLAG_CHOREOGRAPHER = 4;
    private static final int CR_FLAG_INPUT_THREAD = 1;
    private static final int CR_FLAG_RENDER_THREAD = 2;
    private static final int CR_MAX_TRIES = 10;
    private static final int CR_RECOVERY_TYPE_FLUSH = 1;
    private static final int CR_RECOVERY_TYPE_NONE = 0;
    private static final int CR_RECOVERY_TYPE_RESET = 3;
    private static final int CR_RECOVERY_TYPE_RESTART = 2;
    private static final int EXCEPTION_REPORT_DELAY_MS = 3000;
    private static final boolean FRAME_RENDER_TIME_ONLY = false;
    private static final int OUTPUT_BUFFER_QUEUE_LIMIT = 2;
    private static final boolean USE_FRAME_RENDER_TIME = false;
    private Activity activity;
    private boolean adaptivePlayback;
    private MediaCodecInfo av1Decoder;
    private Handler choreographerHandler;
    private HandlerThread choreographerHandlerThread;
    private MediaFormat configuredFormat;
    private int consecutiveCrashCount;
    private boolean constrainedHighProfile;
    private Context context;
    private CrashListener crashListener;
    private byte[] currentHdrMetadata;
    private boolean directSubmit;
    private boolean fusedIdrFrame;
    private String glRenderer;
    private MediaCodecInfo hevcDecoder;
    private RendererException initialException;
    private long initialExceptionTimestamp;
    private int initialHeight;
    private int initialWidth;
    private MediaFormat inputFormat;
    private boolean invertResolution;
    private boolean isExynos4;
    private int lastFrameNumber;
    private long lastNetDataNum;
    private long lastRenderedFrameTimeNanos;
    private long lastTimestampUs;
    private ByteBuffer[] legacyInputBuffers;
    private boolean needsBaselineSpsHack;
    private boolean needsSpsBitstreamFixup;
    private ByteBuffer nextInputBuffer;
    private int numFramesIn;
    private int numFramesOut;
    private int numPpsIn;
    private int numSpsIn;
    private int numVpsIn;
    private byte optimalSlicesPerFrame;
    private MediaFormat outputFormat;
    private PerfOverlayListener perfListener;
    private PreferenceConfiguration prefs;
    private boolean refFrameInvalidationActive;
    private boolean refFrameInvalidationAv1;
    private boolean refFrameInvalidationAvc;
    private boolean refFrameInvalidationHevc;
    private int refreshRate;
    private Surface renderTarget;
    private Thread rendererThread;
    private boolean reportedCrash;
    private SeqParameterSet savedSps;
    private volatile boolean stopping;
    private boolean submittedCsd;
    private MediaCodec videoDecoder;
    private int videoFormat;
    private boolean preferLowerDelays = false;
    private volatile long framesReceivedCounter = 0;
    private volatile boolean forceTightThresholds = false;
    private final LongSparseArray<Long> enqueueNsByPtsUs = new LongSparseArray<>();
    private volatile int preferLowerDelaysTimeoutUs = 2000;
    private final ArrayList<byte[]> vpsBuffers = new ArrayList<>();
    private final ArrayList<byte[]> spsBuffers = new ArrayList<>();
    private final ArrayList<byte[]> ppsBuffers = new ArrayList<>();
    private int nextInputBufferIndex = -1;
    private boolean foreground = true;
    private AtomicInteger codecRecoveryType = new AtomicInteger(0);
    private final Object codecRecoveryMonitor = new Object();
    private int codecRecoveryThreadQuiescedFlags = 0;
    private int codecRecoveryAttempts = 0;
    private float minDecodeTime = Float.MAX_VALUE;
    private String minDecodeTimeFullLog = "";
    private LinkedBlockingQueue<Integer> outputBufferQueue = new LinkedBlockingQueue<>();
    private int targetFps = 0;
    private VideoStats activeWindowVideoStats = new VideoStats();
    private VideoStats lastWindowVideoStats = new VideoStats();
    private VideoStats globalVideoStats = new VideoStats();
    private MediaCodecInfo avcDecoder = findAvcDecoder();

    public long getFramesReceivedCounter() {
        return this.framesReceivedCounter;
    }

    public void setForceTightThresholds(boolean v) {
        this.forceTightThresholds = v;
    }

    public void setPreferLowerDelaysTimeoutUs(int us) {
        this.preferLowerDelaysTimeoutUs = Math.max(0, us);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseWithPolicy(int bufferIndex, long frameTimeNanos) {
        try {
            long now = System.nanoTime();
            boolean immediate = this.preferLowerDelays && frameTimeNanos <= 300000 + now;
            if (immediate) {
                this.videoDecoder.releaseOutputBuffer(bufferIndex, true);
            } else {
                this.videoDecoder.releaseOutputBuffer(bufferIndex, frameTimeNanos);
            }
        } catch (Throwable th) {
            try {
                this.videoDecoder.releaseOutputBuffer(bufferIndex, true);
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getOutputDequeueTimeoutUs() {
        return this.preferLowerDelays ? Math.max(250, this.preferLowerDelaysTimeoutUs) : this.preferLowerDelaysTimeoutUs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDecodeLatencyStats(long presentationTimeUs) {
        Long enqNs = this.enqueueNsByPtsUs.get(presentationTimeUs);
        if (enqNs != null) {
            this.enqueueNsByPtsUs.delete(presentationTimeUs);
            long decMs = (System.nanoTime() - enqNs.longValue()) / 1000000;
            if (decMs >= 0 && decMs < 1000) {
                this.activeWindowVideoStats.decoderTimeMs += decMs;
                this.activeWindowVideoStats.totalTimeMs += decMs;
            }
        }
    }

    public void setPreferLowerDelays(boolean v) {
        this.preferLowerDelays = v;
    }

    private MediaCodecInfo findAvcDecoder() {
        MediaCodecInfo decoder = MediaCodecHelper.findProbableSafeDecoder("video/avc", 8);
        if (decoder == null) {
            return MediaCodecHelper.findFirstDecoder("video/avc");
        }
        return decoder;
    }

    private boolean decoderCanMeetPerformancePoint(MediaCodecInfo.VideoCapabilities caps, PreferenceConfiguration prefs) {
        if (Build.VERSION.SDK_INT >= 29) {
            MediaCodecInfo.VideoCapabilities.PerformancePoint targetPerfPoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(this.initialWidth, this.initialHeight, Math.round(prefs.fps));
            List<MediaCodecInfo.VideoCapabilities.PerformancePoint> perfPoints = caps.getSupportedPerformancePoints();
            if (perfPoints != null) {
                for (MediaCodecInfo.VideoCapabilities.PerformancePoint perfPoint : perfPoints) {
                    if (perfPoint.covers(targetPerfPoint)) {
                        return true;
                    }
                }
                return false;
            }
        }
        try {
            Range<Double> fpsRange = caps.getAchievableFrameRatesFor(this.initialWidth, this.initialHeight);
            if (fpsRange != null) {
                return ((double) prefs.fps) <= ((Double) fpsRange.getUpper()).doubleValue();
            }
            return caps.areSizeAndRateSupported(this.initialWidth, this.initialHeight, prefs.fps);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private boolean decoderCanMeetPerformancePointWithHevcAndNotAvc(MediaCodecInfo hevcDecoderInfo, MediaCodecInfo avcDecoderInfo, PreferenceConfiguration prefs) {
        MediaCodecInfo.VideoCapabilities avcCaps = avcDecoderInfo.getCapabilitiesForType("video/avc").getVideoCapabilities();
        MediaCodecInfo.VideoCapabilities hevcCaps = hevcDecoderInfo.getCapabilitiesForType("video/hevc").getVideoCapabilities();
        return !decoderCanMeetPerformancePoint(avcCaps, prefs) && decoderCanMeetPerformancePoint(hevcCaps, prefs);
    }

    private boolean decoderCanMeetPerformancePointWithAv1AndNotHevc(MediaCodecInfo av1DecoderInfo, MediaCodecInfo hevcDecoderInfo, PreferenceConfiguration prefs) {
        MediaCodecInfo.VideoCapabilities av1Caps = av1DecoderInfo.getCapabilitiesForType("video/av01").getVideoCapabilities();
        MediaCodecInfo.VideoCapabilities hevcCaps = hevcDecoderInfo.getCapabilitiesForType("video/hevc").getVideoCapabilities();
        return !decoderCanMeetPerformancePoint(hevcCaps, prefs) && decoderCanMeetPerformancePoint(av1Caps, prefs);
    }

    private boolean decoderCanMeetPerformancePointWithAv1AndNotAvc(MediaCodecInfo av1DecoderInfo, MediaCodecInfo avcDecoderInfo, PreferenceConfiguration prefs) {
        MediaCodecInfo.VideoCapabilities avcCaps = avcDecoderInfo.getCapabilitiesForType("video/avc").getVideoCapabilities();
        MediaCodecInfo.VideoCapabilities av1Caps = av1DecoderInfo.getCapabilitiesForType("video/av01").getVideoCapabilities();
        return !decoderCanMeetPerformancePoint(avcCaps, prefs) && decoderCanMeetPerformancePoint(av1Caps, prefs);
    }

    private MediaCodecInfo findHevcDecoder(PreferenceConfiguration prefs, boolean meteredNetwork, boolean requestedHdr) {
        if (prefs.videoFormat == PreferenceConfiguration.FormatOption.FORCE_H264) {
            return null;
        }
        MediaCodecInfo hevcDecoderInfo = MediaCodecHelper.findProbableSafeDecoder("video/hevc", -1);
        if (hevcDecoderInfo != null && !MediaCodecHelper.decoderIsWhitelistedForHevc(hevcDecoderInfo)) {
            LimeLog.info("Found HEVC decoder, but it's not whitelisted - " + hevcDecoderInfo.getName());
            if (prefs.videoFormat == PreferenceConfiguration.FormatOption.FORCE_HEVC) {
                LimeLog.info("Forcing HEVC enabled despite non-whitelisted decoder");
            } else if (requestedHdr) {
                LimeLog.info("Forcing HEVC enabled for HDR streaming");
            } else if (this.initialWidth > 4096 || this.initialHeight > 4096) {
                LimeLog.info("Forcing HEVC enabled for over 4K streaming");
            } else {
                if (this.avcDecoder == null || !decoderCanMeetPerformancePointWithHevcAndNotAvc(hevcDecoderInfo, this.avcDecoder, prefs)) {
                    return null;
                }
                LimeLog.info("Using non-whitelisted HEVC decoder to meet performance point");
            }
        }
        return hevcDecoderInfo;
    }

    private MediaCodecInfo findAv1Decoder(PreferenceConfiguration prefs) {
        if (prefs.videoFormat != PreferenceConfiguration.FormatOption.FORCE_AV1) {
            return null;
        }
        MediaCodecInfo decoderInfo = MediaCodecHelper.findProbableSafeDecoder("video/av01", -1);
        if (decoderInfo != null && !MediaCodecHelper.isDecoderWhitelistedForAv1(decoderInfo)) {
            LimeLog.info("Found AV1 decoder, but it's not whitelisted - " + decoderInfo.getName());
            if (prefs.videoFormat == PreferenceConfiguration.FormatOption.FORCE_AV1) {
                LimeLog.info("Forcing AV1 enabled despite non-whitelisted decoder");
            } else if (this.hevcDecoder != null && decoderCanMeetPerformancePointWithAv1AndNotHevc(decoderInfo, this.hevcDecoder, prefs)) {
                LimeLog.info("Using non-whitelisted AV1 decoder to meet performance point");
            } else {
                if (this.hevcDecoder != null || !decoderCanMeetPerformancePointWithAv1AndNotAvc(decoderInfo, this.avcDecoder, prefs)) {
                    return null;
                }
                LimeLog.info("Using non-whitelisted AV1 decoder to meet performance point");
            }
        }
        return decoderInfo;
    }

    public void setRenderTarget(Surface renderTarget) {
        this.renderTarget = renderTarget;
    }

    public MediaCodecDecoderRenderer(Activity activity, PreferenceConfiguration prefs, CrashListener crashListener, int consecutiveCrashCount, boolean meteredData, boolean requestedHdr, boolean invertResolution, String glRenderer, PerfOverlayListener perfListener) {
        this.context = activity;
        this.activity = activity;
        this.prefs = prefs;
        this.crashListener = crashListener;
        this.consecutiveCrashCount = consecutiveCrashCount;
        this.glRenderer = glRenderer;
        this.perfListener = perfListener;
        this.invertResolution = invertResolution;
        if (this.avcDecoder != null) {
            LimeLog.info("Selected AVC decoder: " + this.avcDecoder.getName());
        } else {
            LimeLog.warning("No AVC decoder found");
        }
        this.hevcDecoder = findHevcDecoder(prefs, meteredData, requestedHdr);
        if (this.hevcDecoder != null) {
            LimeLog.info("Selected HEVC decoder: " + this.hevcDecoder.getName());
        } else {
            LimeLog.info("No HEVC decoder found");
        }
        this.av1Decoder = findAv1Decoder(prefs);
        if (this.av1Decoder != null) {
            LimeLog.info("Selected AV1 decoder: " + this.av1Decoder.getName());
        } else {
            LimeLog.info("No AV1 decoder found");
        }
        int avcOptimalSlicesPerFrame = 0;
        int hevcOptimalSlicesPerFrame = 0;
        if (this.avcDecoder != null) {
            this.directSubmit = MediaCodecHelper.decoderCanDirectSubmit(this.avcDecoder.getName());
            this.refFrameInvalidationAvc = MediaCodecHelper.decoderSupportsRefFrameInvalidationAvc(this.avcDecoder.getName(), this.initialHeight);
            avcOptimalSlicesPerFrame = MediaCodecHelper.getDecoderOptimalSlicesPerFrame(this.avcDecoder.getName());
            if (this.directSubmit) {
                LimeLog.info("Decoder " + this.avcDecoder.getName() + " will use direct submit");
            }
            if (this.refFrameInvalidationAvc) {
                LimeLog.info("Decoder " + this.avcDecoder.getName() + " will use reference frame invalidation for AVC");
            }
            LimeLog.info("Decoder " + this.avcDecoder.getName() + " wants " + avcOptimalSlicesPerFrame + " slices per frame");
        }
        if (this.hevcDecoder != null) {
            this.refFrameInvalidationHevc = MediaCodecHelper.decoderSupportsRefFrameInvalidationHevc(this.hevcDecoder);
            hevcOptimalSlicesPerFrame = MediaCodecHelper.getDecoderOptimalSlicesPerFrame(this.hevcDecoder.getName());
            if (this.refFrameInvalidationHevc) {
                LimeLog.info("Decoder " + this.hevcDecoder.getName() + " will use reference frame invalidation for HEVC");
            }
            LimeLog.info("Decoder " + this.hevcDecoder.getName() + " wants " + hevcOptimalSlicesPerFrame + " slices per frame");
        }
        if (this.av1Decoder != null) {
            this.refFrameInvalidationAv1 = MediaCodecHelper.decoderSupportsRefFrameInvalidationAv1(this.av1Decoder);
            if (this.refFrameInvalidationAv1) {
                LimeLog.info("Decoder " + this.av1Decoder.getName() + " will use reference frame invalidation for AV1");
            }
        }
        this.optimalSlicesPerFrame = (byte) Math.max(avcOptimalSlicesPerFrame, hevcOptimalSlicesPerFrame);
        LimeLog.info("Requesting " + ((int) this.optimalSlicesPerFrame) + " slices per frame");
        if (consecutiveCrashCount % 2 == 1) {
            this.refFrameInvalidationHevc = false;
            this.refFrameInvalidationAvc = false;
            LimeLog.warning("Disabling RFI due to previous crash");
        }
    }

    public boolean isHevcSupported() {
        return this.hevcDecoder != null;
    }

    public boolean isAvcSupported() {
        return this.avcDecoder != null;
    }

    public boolean isHevcMain10Hdr10Supported() {
        if (this.hevcDecoder == null) {
            return false;
        }
        for (MediaCodecInfo.CodecProfileLevel profileLevel : this.hevcDecoder.getCapabilitiesForType("video/hevc").profileLevels) {
            if (profileLevel.profile == 4096) {
                LimeLog.info("HEVC decoder " + this.hevcDecoder.getName() + " supports HEVC Main10 HDR10");
                return true;
            }
        }
        return false;
    }

    public boolean isAv1Supported() {
        return this.av1Decoder != null;
    }

    public boolean isAv1Main10Supported() {
        if (this.av1Decoder == null) {
            return false;
        }
        for (MediaCodecInfo.CodecProfileLevel profileLevel : this.av1Decoder.getCapabilitiesForType("video/av01").profileLevels) {
            if (profileLevel.profile == 4096) {
                LimeLog.info("AV1 decoder " + this.av1Decoder.getName() + " supports AV1 Main 10 HDR10");
                return true;
            }
        }
        return false;
    }

    public int getPreferredColorSpace() {
        return 1;
    }

    public int getPreferredColorRange() {
        if (this.prefs.fullRange) {
            return 1;
        }
        return 0;
    }

    public void notifyVideoForeground() {
        this.foreground = true;
    }

    public void notifyVideoBackground() {
        this.foreground = false;
    }

    public int getActiveVideoFormat() {
        return this.videoFormat;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private MediaFormat createBaseMediaFormat(String mimeType) {
        MediaFormat videoFormat = MediaFormat.createVideoFormat(mimeType, this.initialWidth, this.initialHeight);
        videoFormat.setInteger("frame-rate", this.refreshRate);
        if (this.adaptivePlayback) {
            videoFormat.setInteger("max-width", this.initialWidth);
            videoFormat.setInteger("max-height", this.initialHeight);
        }
        videoFormat.setInteger("color-range", getPreferredColorRange() == 1 ? 1 : 2);
        if ((getActiveVideoFormat() & MoonBridge.VIDEO_FORMAT_MASK_10BIT) == 0) {
            videoFormat.setInteger("color-transfer", 3);
            switch (getPreferredColorSpace()) {
                case 0:
                    videoFormat.setInteger("color-standard", 4);
                    break;
                case 1:
                    videoFormat.setInteger("color-standard", 1);
                    break;
                case 2:
                    videoFormat.setInteger("color-standard", 6);
                    break;
            }
        }
        return videoFormat;
    }

    private void configureAndStartDecoder(MediaFormat format) {
        if (this.currentHdrMetadata != null) {
            ByteBuffer hdrStaticInfo = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
            ByteBuffer hdrMetadata = ByteBuffer.wrap(this.currentHdrMetadata).order(ByteOrder.LITTLE_ENDIAN);
            hdrStaticInfo.put((byte) 0);
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.putShort(hdrMetadata.getShort());
            hdrStaticInfo.rewind();
            format.setByteBuffer("hdr-static-info", hdrStaticInfo);
        } else if (Build.VERSION.SDK_INT >= 29) {
            format.removeKey("hdr-static-info");
        }
        LimeLog.info("Configuring with format: " + format);
        this.videoDecoder.configure(format, this.renderTarget, (MediaCrypto) null, 0);
        try {
            applySurfaceFrameRate(this.renderTarget, this.targetFps);
        } catch (Throwable th) {
        }
        try {
            MediaCodecInfo __info = this.videoDecoder.getCodecInfo();
            String __name = __info != null ? __info.getName() : "<unknown>";
            LimeLog.info("Decoder name: " + __name);
        } catch (Throwable th2) {
            LimeLog.info("Decoder name: <unavailable>");
        }
        this.configuredFormat = format;
        this.submittedCsd = false;
        this.vpsBuffers.clear();
        this.spsBuffers.clear();
        this.ppsBuffers.clear();
        this.inputFormat = this.videoDecoder.getInputFormat();
        LimeLog.info("Input format: " + this.inputFormat);
        this.videoDecoder.setVideoScalingMode(1);
        this.videoDecoder.start();
        try {
            MediaFormat __inF = this.videoDecoder.getInputFormat();
            MediaFormat __outF = this.videoDecoder.getOutputFormat();
            LimeLog.info("Decoder input format: " + (__inF != null ? __inF.toString() : "<null>"));
            LimeLog.info("Decoder output format: " + (__outF != null ? __outF.toString() : "<null>"));
        } catch (Throwable th3) {
            LimeLog.info("Decoder formats unavailable after start");
        }
    }

    private boolean tryConfigureDecoder(MediaCodecInfo selectedDecoderInfo, MediaFormat format, boolean throwOnCodecError) {
        boolean configured = false;
        try {
            this.videoDecoder = MediaCodec.createByCodecName(selectedDecoderInfo.getName());
            configureAndStartDecoder(format);
            LimeLog.info("Using codec " + selectedDecoderInfo.getName() + " for hardware decoding " + format.getString("mime"));
            configured = true;
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            if (throwOnCodecError) {
                throw e;
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            if (throwOnCodecError) {
                throw e;
            }
        } catch (IOException e) {
            e.printStackTrace();
            if (throwOnCodecError) {
                throw new RuntimeException(e);
            }
        } finally {
            if (!configured && this.videoDecoder != null) {
                this.videoDecoder.release();
                this.videoDecoder = null;
            }
        }
        return configured;
    }

    public int initializeDecoder(boolean throwOnCodecError) {
        String mimeType;
        MediaCodecInfo selectedDecoderInfo;
        if ((this.videoFormat & 15) != 0) {
            mimeType = "video/avc";
            selectedDecoderInfo = this.avcDecoder;
            if (this.avcDecoder == null) {
                LimeLog.severe("No available AVC decoder!");
                return -1;
            }
            if (this.initialWidth > 4096 || this.initialHeight > 4096) {
                LimeLog.severe("> 4K streaming only supported on HEVC");
                return -1;
            }
            this.needsSpsBitstreamFixup = MediaCodecHelper.decoderNeedsSpsBitstreamRestrictions(selectedDecoderInfo.getName());
            this.needsBaselineSpsHack = MediaCodecHelper.decoderNeedsBaselineSpsHack(selectedDecoderInfo.getName());
            this.constrainedHighProfile = MediaCodecHelper.decoderNeedsConstrainedHighProfile(selectedDecoderInfo.getName());
            this.isExynos4 = MediaCodecHelper.isExynos4Device();
            if (this.needsSpsBitstreamFixup) {
                LimeLog.info("Decoder " + selectedDecoderInfo.getName() + " needs SPS bitstream restrictions fixup");
            }
            if (this.needsBaselineSpsHack) {
                LimeLog.info("Decoder " + selectedDecoderInfo.getName() + " needs baseline SPS hack");
            }
            if (this.constrainedHighProfile) {
                LimeLog.info("Decoder " + selectedDecoderInfo.getName() + " needs constrained high profile");
            }
            if (this.isExynos4) {
                LimeLog.info("Decoder " + selectedDecoderInfo.getName() + " is on Exynos 4");
            }
            this.refFrameInvalidationActive = this.refFrameInvalidationAvc;
        } else if ((this.videoFormat & MoonBridge.VIDEO_FORMAT_MASK_H265) != 0) {
            mimeType = "video/hevc";
            MediaCodecInfo selectedDecoderInfo2 = this.hevcDecoder;
            if (this.hevcDecoder == null) {
                LimeLog.severe("No available HEVC decoder!");
                return -2;
            }
            this.refFrameInvalidationActive = this.refFrameInvalidationHevc;
            selectedDecoderInfo = selectedDecoderInfo2;
        } else if ((this.videoFormat & MoonBridge.VIDEO_FORMAT_MASK_AV1) != 0) {
            mimeType = "video/av01";
            MediaCodecInfo selectedDecoderInfo3 = this.av1Decoder;
            if (this.av1Decoder == null) {
                LimeLog.severe("No available AV1 decoder!");
                return -2;
            }
            this.refFrameInvalidationActive = this.refFrameInvalidationAv1;
            selectedDecoderInfo = selectedDecoderInfo3;
        } else {
            LimeLog.severe("Unknown format");
            return -3;
        }
        this.adaptivePlayback = MediaCodecHelper.decoderSupportsAdaptivePlayback(selectedDecoderInfo, mimeType);
        this.fusedIdrFrame = MediaCodecHelper.decoderSupportsFusedIdrFrame(selectedDecoderInfo, mimeType);
        int tryNumber = 0;
        while (true) {
            LimeLog.info("Decoder configuration try: " + tryNumber);
            MediaFormat mediaFormat = createBaseMediaFormat(mimeType);
            boolean newFormat = MediaCodecHelper.setDecoderLowLatencyOptions(mediaFormat, selectedDecoderInfo, this.prefs.enableUltraLowLatency, tryNumber);
            if (tryConfigureDecoder(selectedDecoderInfo, mediaFormat, !newFormat && throwOnCodecError)) {
                return 0;
            }
            if (newFormat) {
                tryNumber++;
            } else {
                return -5;
            }
        }
    }

    @Override // com.limelight.nvstream.av.video.VideoDecoderRenderer
    public int setup(int format, int width, int height, int redrawRate) {
        this.targetFps = redrawRate > 0 ? redrawRate : 60;
        this.initialWidth = this.invertResolution ? height : width;
        this.initialHeight = this.invertResolution ? width : height;
        this.videoFormat = format;
        this.refreshRate = redrawRate;
        return initializeDecoder(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doCodecRecoveryIfRequired(int quiescenceFlag) {
        if (this.codecRecoveryType.get() == 0) {
            return false;
        }
        synchronized (this.codecRecoveryMonitor) {
            if (this.choreographerHandlerThread == null) {
                this.codecRecoveryThreadQuiescedFlags |= 4;
            }
            this.codecRecoveryThreadQuiescedFlags |= quiescenceFlag;
            if (this.codecRecoveryThreadQuiescedFlags == 7) {
                this.nextInputBuffer = null;
                this.nextInputBufferIndex = -1;
                this.outputBufferQueue.clear();
                if (this.codecRecoveryType.get() == 1) {
                    LimeLog.warning("Flushing decoder");
                    try {
                        this.videoDecoder.flush();
                        this.codecRecoveryType.set(0);
                    } catch (IllegalStateException e) {
                        e.printStackTrace();
                        this.codecRecoveryType.set(2);
                    }
                }
                if (this.codecRecoveryType.get() != 0) {
                    this.codecRecoveryAttempts++;
                    LimeLog.info("Codec recovery attempt: " + this.codecRecoveryAttempts);
                }
                if (this.codecRecoveryType.get() == 2) {
                    LimeLog.warning("Trying to restart decoder after CodecException");
                    try {
                        this.videoDecoder.stop();
                        configureAndStartDecoder(this.configuredFormat);
                        this.codecRecoveryType.set(0);
                    } catch (IllegalArgumentException e2) {
                        e2.printStackTrace();
                        this.stopping = true;
                        this.codecRecoveryType.set(0);
                    } catch (IllegalStateException e3) {
                        e3.printStackTrace();
                        this.codecRecoveryType.set(3);
                    }
                }
                if (this.codecRecoveryType.get() == 3) {
                    LimeLog.warning("Trying to reset decoder after CodecException");
                    try {
                        this.videoDecoder.reset();
                        configureAndStartDecoder(this.configuredFormat);
                        this.codecRecoveryType.set(0);
                    } catch (IllegalArgumentException e4) {
                        e4.printStackTrace();
                        this.stopping = true;
                        this.codecRecoveryType.set(0);
                    } catch (IllegalStateException e5) {
                        e5.printStackTrace();
                    }
                }
                if (this.codecRecoveryType.get() == 3) {
                    LimeLog.warning("Trying to recreate decoder after CodecException");
                    this.videoDecoder.release();
                    try {
                        int err = initializeDecoder(true);
                        if (err != 0) {
                            throw new IllegalStateException("Decoder reset failed: " + err);
                        }
                        this.codecRecoveryType.set(0);
                    } catch (IllegalArgumentException e6) {
                        e6.printStackTrace();
                        this.stopping = true;
                        this.codecRecoveryType.set(0);
                    } catch (IllegalStateException e7) {
                        if (!this.reportedCrash) {
                            this.reportedCrash = true;
                            this.crashListener.notifyCrash(e7);
                        }
                        throw new RendererException(this, e7);
                    }
                }
                this.codecRecoveryThreadQuiescedFlags = 0;
                this.codecRecoveryMonitor.notifyAll();
            } else {
                try {
                    while (this.codecRecoveryType.get() != 0) {
                        LimeLog.info("Waiting to quiesce decoder threads: " + this.codecRecoveryThreadQuiescedFlags);
                        this.codecRecoveryMonitor.wait(1000L);
                    }
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                    Thread.currentThread().interrupt();
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleDecoderException(IllegalStateException e) {
        if (this.stopping) {
            return false;
        }
        if (e instanceof MediaCodec.CodecException) {
            MediaCodec.CodecException codecExc = (MediaCodec.CodecException) e;
            if (codecExc.isTransient()) {
                LimeLog.warning(codecExc.getDiagnosticInfo());
                return true;
            }
            LimeLog.severe(codecExc.getDiagnosticInfo());
            if (this.codecRecoveryAttempts < 10) {
                if (codecExc.isRecoverable()) {
                    if (this.codecRecoveryType.compareAndSet(0, 2)) {
                        LimeLog.info("Decoder requires restart for recoverable CodecException");
                        e.printStackTrace();
                    } else if (this.codecRecoveryType.compareAndSet(1, 2)) {
                        LimeLog.info("Decoder flush promoted to restart for recoverable CodecException");
                        e.printStackTrace();
                    } else if (this.codecRecoveryType.get() != 3 && this.codecRecoveryType.get() != 2) {
                        throw new IllegalStateException("Unexpected codec recovery type: " + this.codecRecoveryType.get());
                    }
                } else if (!codecExc.isRecoverable()) {
                    if (this.codecRecoveryType.compareAndSet(0, 3)) {
                        LimeLog.info("Decoder requires reset for non-recoverable CodecException");
                        e.printStackTrace();
                    } else if (this.codecRecoveryType.compareAndSet(1, 3)) {
                        LimeLog.info("Decoder flush promoted to reset for non-recoverable CodecException");
                        e.printStackTrace();
                    } else if (this.codecRecoveryType.compareAndSet(2, 3)) {
                        LimeLog.info("Decoder restart promoted to reset for non-recoverable CodecException");
                        e.printStackTrace();
                    } else if (this.codecRecoveryType.get() != 3) {
                        throw new IllegalStateException("Unexpected codec recovery type: " + this.codecRecoveryType.get());
                    }
                }
                return false;
            }
        } else if (this.codecRecoveryAttempts < 10) {
            if (this.codecRecoveryType.compareAndSet(0, 3)) {
                LimeLog.info("Decoder requires reset for IllegalStateException");
                e.printStackTrace();
            } else if (this.codecRecoveryType.compareAndSet(1, 3)) {
                LimeLog.info("Decoder flush promoted to reset for IllegalStateException");
                e.printStackTrace();
            } else if (this.codecRecoveryType.compareAndSet(2, 3)) {
                LimeLog.info("Decoder restart promoted to reset for IllegalStateException");
                e.printStackTrace();
            } else if (this.codecRecoveryType.get() != 3) {
                throw new IllegalStateException("Unexpected codec recovery type: " + this.codecRecoveryType.get());
            }
            return false;
        }
        if (this.codecRecoveryType.get() == 0) {
            if (this.initialException == null) {
                this.initialException = new RendererException(this, e);
                this.initialExceptionTimestamp = SystemClock.uptimeMillis();
            } else if (SystemClock.uptimeMillis() - this.initialExceptionTimestamp >= 3000) {
                if (!this.reportedCrash) {
                    this.reportedCrash = true;
                    this.crashListener.notifyCrash(this.initialException);
                }
                throw this.initialException;
            }
        }
        return false;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long frameTimeNanos) {
        Integer nextOutputBuffer;
        if (this.stopping) {
            return;
        }
        long frameTimeNanos2 = frameTimeNanos - this.activity.getWindowManager().getDefaultDisplay().getAppVsyncOffsetNanos();
        long actualFrameTimeDeltaNs = frameTimeNanos2 - this.lastRenderedFrameTimeNanos;
        long expectedFrameTimeDeltaNs = 800000000 / this.refreshRate;
        if (actualFrameTimeDeltaNs >= expectedFrameTimeDeltaNs && (nextOutputBuffer = this.outputBufferQueue.poll()) != null) {
            try {
                if (this.preferLowerDelays) {
                    releaseWithPolicy(nextOutputBuffer.intValue(), System.nanoTime());
                } else {
                    this.videoDecoder.releaseOutputBuffer(nextOutputBuffer.intValue(), frameTimeNanos2);
                }
                this.lastRenderedFrameTimeNanos = frameTimeNanos2;
                this.activeWindowVideoStats.totalFramesRendered++;
            } catch (IllegalStateException e) {
                try {
                    this.videoDecoder.releaseOutputBuffer(nextOutputBuffer.intValue(), false);
                } catch (IllegalStateException e2) {
                    e2.printStackTrace();
                    handleDecoderException(e2);
                }
            }
        }
        doCodecRecoveryIfRequired(4);
        Choreographer.getInstance().postFrameCallback(this);
    }

    private void startChoreographerThread() {
        if (this.prefs.framePacing != 1) {
            return;
        }
        this.choreographerHandlerThread = new HandlerThread("Video - Choreographer", -8);
        this.choreographerHandlerThread.start();
        this.choreographerHandler = new Handler(this.choreographerHandlerThread.getLooper());
        this.choreographerHandler.post(new Runnable() { // from class: com.limelight.binding.video.MediaCodecDecoderRenderer.2
            @Override // java.lang.Runnable
            public void run() {
                Choreographer.getInstance().postFrameCallback(MediaCodecDecoderRenderer.this);
            }
        });
    }

    private void startRendererThread() {
        this.rendererThread = new Thread() { // from class: com.limelight.binding.video.MediaCodecDecoderRenderer.3
            @Override
            public void run() {
                Process.setThreadPriority(-8);
                float displayHz = 60.0f;
                try {
                    if (MediaCodecDecoderRenderer.this.context != null) {
                        Display d = ((WindowManager) MediaCodecDecoderRenderer.this.context.getSystemService("window")).getDefaultDisplay();
                        if (d != null) {
                            displayHz = d.getRefreshRate();
                        }
                    }
                } catch (Throwable ignored) {
                }
                if (displayHz <= 0.0f) {
                    displayHz = 60.0f;
                }
                long vsyncPeriodNs = (long) (1.0E9f / displayHz);
                int tfps = MediaCodecDecoderRenderer.this.targetFps > 0 ? MediaCodecDecoderRenderer.this.targetFps : 60;
                long streamPeriodNs = 1000000000 / ((long) Math.max(1, tfps));
                long periodNs = MediaCodecDecoderRenderer.this.preferLowerDelays ? vsyncPeriodNs : Math.max(vsyncPeriodNs, streamPeriodNs);
                double avgOutputAgeNs = periodNs * 0.7d;
                double ewmaJitterNs = periodNs * 0.1d;
                long lastPresentNs = 0;
                long lastDropNs = 0;
                int recentDrops = 0;
                int lateStreak = 0;
                int tryAgainStreak = 0;
                try {
                    MediaCodecDecoderRenderer.this.videoDecoder.getName();
                } catch (Throwable ignored) {
                }
                MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
                long lastOutputNs = System.nanoTime();
                while (!MediaCodecDecoderRenderer.this.stopping) {
                    if (!MediaCodecDecoderRenderer.this.preferLowerDelays) {
                        // Esvazia o que já estiver pronto e mostra só o quadro mais recente.
                        try {
                            MediaCodec.BufferInfo readyInfo = new MediaCodec.BufferInfo();
                            int ready = MediaCodecDecoderRenderer.this.videoDecoder.dequeueOutputBuffer(readyInfo, 0L);
                            int newest = -1;
                            long newestPtsUs = -1;
                            while (ready >= 0) {
                                if (newest >= 0) {
                                    try {
                                        MediaCodecDecoderRenderer.this.videoDecoder.releaseOutputBuffer(newest, false);
                                    } catch (Throwable ignored) {
                                    }
                                }
                                newest = ready;
                                newestPtsUs = readyInfo.presentationTimeUs;
                                ready = MediaCodecDecoderRenderer.this.videoDecoder.dequeueOutputBuffer(readyInfo, 0L);
                            }
                            if (newest >= 0) {
                                long readyNs = System.nanoTime();
                                MediaCodecDecoderRenderer.this.releaseWithPolicy(newest, System.nanoTime());
                                if (newestPtsUs >= 0) {
                                    avgOutputAgeNs += (((double) (readyNs - (1000 * newestPtsUs))) - avgOutputAgeNs) * 0.25d;
                                    try {
                                        MediaCodecDecoderRenderer.this.updateDecodeLatencyStats(newestPtsUs);
                                    } catch (Throwable ignored) {
                                    }
                                }
                                continue;
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                    try {
                        int outIndex = MediaCodecDecoderRenderer.this.videoDecoder.dequeueOutputBuffer(info, MediaCodecDecoderRenderer.this.getOutputDequeueTimeoutUs());
                        if (outIndex == -1) {
                            tryAgainStreak++;
                            outIndex = MediaCodecDecoderRenderer.this.videoDecoder.dequeueOutputBuffer(info, tryAgainStreak <= 2 ? 250 : 500);
                        } else {
                            tryAgainStreak = 0;
                        }
                        if (outIndex >= 0) {
                            long presentationTimeUs = info.presentationTimeUs;
                            int lastIndex = outIndex;
                            boolean statsUpdated = false;
                            boolean frameDropped = false;
                            MediaCodecDecoderRenderer.this.numFramesOut++;
                            if (MediaCodecDecoderRenderer.this.prefs.framePacing != 1) {
                                int nextIndex;
                                while ((nextIndex = MediaCodecDecoderRenderer.this.videoDecoder.dequeueOutputBuffer(info, MediaCodecDecoderRenderer.this.getOutputDequeueTimeoutUs())) >= 0) {
                                    MediaCodecDecoderRenderer.this.videoDecoder.releaseOutputBuffer(lastIndex, false);
                                    frameDropped = true;
                                    MediaCodecDecoderRenderer.this.numFramesOut++;
                                    lastIndex = nextIndex;
                                    presentationTimeUs = info.presentationTimeUs;
                                }
                                if (MediaCodecDecoderRenderer.this.prefs.framePacing == 3 || MediaCodecDecoderRenderer.this.prefs.framePacing == 2) {
                                    // Suavidade: tolerância maior antes de descartar um quadro atrasado.
                                    long nowNs = System.nanoTime();
                                    long frameAgeNs = nowNs - (1000 * presentationTimeUs);
                                    double pressure = Math.min(1.0d, (ewmaJitterNs / vsyncPeriodNs) + (((double) recentDrops) * 0.1d));
                                    double factorSmooth = 1.2d - ((1.0d - pressure) * 0.15d);
                                    long dropThresholdNs = (long) (periodNs * Math.max(1.05d, Math.min(1.2d, factorSmooth)));
                                    if (frameAgeNs >= dropThresholdNs) {
                                        if (MediaCodecDecoderRenderer.this.preferLowerDelays) {
                                            MediaCodecDecoderRenderer.this.releaseWithPolicy(lastIndex, System.nanoTime());
                                        } else {
                                            MediaCodecDecoderRenderer.this.videoDecoder.releaseOutputBuffer(lastIndex, false);
                                        }
                                        lastDropNs = nowNs;
                                        recentDrops = Math.min(10, recentDrops + 1);
                                        continue;
                                    }
                                    if (MediaCodecDecoderRenderer.this.preferLowerDelays) {
                                        MediaCodecDecoderRenderer.this.releaseWithPolicy(lastIndex, System.nanoTime());
                                    } else {
                                        MediaCodecDecoderRenderer.this.videoDecoder.releaseOutputBuffer(lastIndex, nowNs);
                                    }
                                    lastPresentNs = nowNs;
                                } else {
                                    long nowNs = System.nanoTime();
                                    long frameAgeNs = nowNs - (1000 * presentationTimeUs);
                                    double backPressure = Math.min(1.0d, ((double) tryAgainStreak) / 6.0d);
                                    double streamHz = Math.max(1.0d, tfps);
                                    double mismatch = Math.abs((1.0E9d / streamHz) - (1.0E9d / Math.max(1.0d, displayHz))) / vsyncPeriodNs;
                                    double factorLatency = ((((ewmaJitterNs / vsyncPeriodNs) * 0.5d) + (0.3d * backPressure) + (0.2d * Math.min(2.0d, mismatch))) * 0.13d) + 1.02d;
                                    long dropThresholdNs = (long) (periodNs * Math.max(1.0d, Math.min(1.15d, factorLatency)));
                                    long sinceLastPresent = lastPresentNs == 0 ? Long.MAX_VALUE : nowNs - lastPresentNs;
                                    boolean dropCooldownOk = nowNs - lastDropNs >= periodNs / 2;
                                    boolean isLate = frameAgeNs > dropThresholdNs;
                                    lateStreak = isLate ? lateStreak + 1 : 0;
                                    if (lateStreak >= 1 && sinceLastPresent < ((long) (periodNs * 0.5d)) && dropCooldownOk) {
                                        if (MediaCodecDecoderRenderer.this.preferLowerDelays) {
                                            MediaCodecDecoderRenderer.this.releaseWithPolicy(lastIndex, System.nanoTime());
                                        } else {
                                            MediaCodecDecoderRenderer.this.videoDecoder.releaseOutputBuffer(lastIndex, false);
                                        }
                                        lastDropNs = nowNs;
                                        recentDrops = Math.min(10, recentDrops + 1);
                                        continue;
                                    }
                                    if (MediaCodecDecoderRenderer.this.preferLowerDelays) {
                                        MediaCodecDecoderRenderer.this.releaseWithPolicy(lastIndex, System.nanoTime());
                                    } else {
                                        MediaCodecDecoderRenderer.this.videoDecoder.releaseOutputBuffer(lastIndex, nowNs);
                                    }
                                    lastPresentNs = nowNs;
                                }
                                recentDrops = Math.max(0, recentDrops - 1);
                                MediaCodecDecoderRenderer.this.updateDecodeLatencyStats(presentationTimeUs);
                                statsUpdated = true;
                                MediaCodecDecoderRenderer.this.activeWindowVideoStats.totalFramesRendered++;
                            } else {
                                if (MediaCodecDecoderRenderer.this.outputBufferQueue.size() == 2) {
                                    try {
                                        MediaCodecDecoderRenderer.this.videoDecoder.releaseOutputBuffer(((Integer) MediaCodecDecoderRenderer.this.outputBufferQueue.take()).intValue(), false);
                                        frameDropped = true;
                                    } catch (InterruptedException e) {
                                        return;
                                    }
                                }
                                MediaCodecDecoderRenderer.this.outputBufferQueue.add(Integer.valueOf(lastIndex));
                            }
                            if (!statsUpdated && !frameDropped) {
                                MediaCodecDecoderRenderer.this.updateDecodeLatencyStats(presentationTimeUs);
                            }
                        } else if (outIndex == -2) {
                            LimeLog.info("Output format changed");
                            MediaCodecDecoderRenderer.this.outputFormat = MediaCodecDecoderRenderer.this.videoDecoder.getOutputFormat();
                            LimeLog.info("New output format: " + MediaCodecDecoderRenderer.this.outputFormat);
                        }
                    } catch (IllegalStateException e) {
                        MediaCodecDecoderRenderer.this.handleDecoderException(e);
                    } finally {
                        MediaCodecDecoderRenderer.this.doCodecRecoveryIfRequired(2);
                    }
                }
                try {
                    if (System.nanoTime() - lastOutputNs > 1200000000) {
                        LimeLog.warning("Decoder watchdog: no output >1.2s, flushing codec to recover...");
                        try {
                            MediaCodecDecoderRenderer.this.videoDecoder.flush();
                        } catch (Throwable ignored) {
                        }
                        try {
                            Bundle poke = new Bundle();
                            poke.putInt("priority", 0);
                            MediaCodecDecoderRenderer.this.videoDecoder.setParameters(poke);
                        } catch (Throwable ignored) {
                        }
                    }
                } catch (Throwable ignored) {
                }
            }
        };
        this.rendererThread.setName("Video - Renderer (MediaCodec)");
        this.rendererThread.setPriority(7);
        this.rendererThread.start();
    }

    private boolean fetchNextInputBuffer() {
        if (this.nextInputBuffer != null) {
            return true;
        }
        long startTime = SystemClock.uptimeMillis();
        boolean codecRecovered;
        try {
            while (this.nextInputBufferIndex < 0 && !this.stopping) {
                this.nextInputBufferIndex = this.videoDecoder.dequeueInputBuffer(10000L);
            }
            if (this.nextInputBufferIndex >= 0) {
                this.nextInputBuffer = this.videoDecoder.getInputBuffer(this.nextInputBufferIndex);
                if (this.nextInputBuffer == null) {
                    this.nextInputBufferIndex = -1;
                }
            }
        } catch (IllegalStateException e) {
            handleDecoderException(e);
            return false;
        } finally {
            codecRecovered = doCodecRecoveryIfRequired(1);
        }
        if (codecRecovered) {
            return false;
        }
        int deltaMs = (int) (SystemClock.uptimeMillis() - startTime);
        if (deltaMs >= 20) {
            LimeLog.warning("Dequeue input buffer ran long: " + deltaMs + " ms");
        }
        if (this.nextInputBuffer != null) {
            return true;
        }
        if (deltaMs < 5000 || this.initialException != null) {
            return false;
        }
        DecoderHungException decoderHungException = new DecoderHungException(deltaMs);
        if (!this.reportedCrash) {
            this.reportedCrash = true;
            this.crashListener.notifyCrash(decoderHungException);
        }
        throw new RendererException(this, decoderHungException);
    }

    @Override // com.limelight.nvstream.av.video.VideoDecoderRenderer
    public void start() {
        startRendererThread();
        startChoreographerThread();
    }

    public void prepareForStop() {
        this.stopping = true;
        if (this.rendererThread != null) {
            this.rendererThread.interrupt();
        }
        synchronized (this.codecRecoveryMonitor) {
            this.codecRecoveryType.set(0);
            this.codecRecoveryMonitor.notifyAll();
        }
        if (this.choreographerHandler != null) {
            this.choreographerHandler.post(new Runnable() { // from class: com.limelight.binding.video.MediaCodecDecoderRenderer.4
                @Override // java.lang.Runnable
                public void run() {
                    MediaCodecDecoderRenderer.this.choreographerHandlerThread.quit();
                    Choreographer.getInstance().removeFrameCallback(MediaCodecDecoderRenderer.this);
                }
            });
        }
    }

    @Override // com.limelight.nvstream.av.video.VideoDecoderRenderer
    public void stop() {
        prepareForStop();
        if (this.choreographerHandlerThread != null) {
            try {
                this.choreographerHandlerThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
                Thread.currentThread().interrupt();
            }
        }
        try {
            this.rendererThread.join();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.limelight.nvstream.av.video.VideoDecoderRenderer
    public void cleanup() {
        this.videoDecoder.release();
    }

    @Override // com.limelight.nvstream.av.video.VideoDecoderRenderer
    public void setHdrMode(boolean enabled, byte[] hdrMetadata) {
        if (this.currentHdrMetadata != null && (!enabled || hdrMetadata == null)) {
            this.currentHdrMetadata = null;
        } else if (enabled && hdrMetadata != null && !Arrays.equals(this.currentHdrMetadata, hdrMetadata)) {
            this.currentHdrMetadata = hdrMetadata;
        } else {
            return;
        }
        this.codecRecoveryAttempts = 0;
        if (!this.codecRecoveryType.compareAndSet(0, 2)) {
            this.codecRecoveryType.compareAndSet(1, 2);
        }
    }

    private boolean queueNextInputBuffer(long timestampUs, int codecFlags) {
        boolean codecRecovered;
        try {
            this.videoDecoder.queueInputBuffer(this.nextInputBufferIndex, 0, this.nextInputBuffer.position(), timestampUs, codecFlags);
            try {
                this.enqueueNsByPtsUs.put(timestampUs, Long.valueOf(System.nanoTime()));
            } catch (Throwable ignored) {
            }
            this.nextInputBufferIndex = -1;
            this.nextInputBuffer = null;
        } catch (IllegalStateException e) {
            if (handleDecoderException(e)) {
                this.nextInputBuffer.clear();
            } else {
                this.nextInputBufferIndex = -1;
                this.nextInputBuffer = null;
            }
            return false;
        } finally {
            codecRecovered = doCodecRecoveryIfRequired(1);
        }
        return !codecRecovered && fetchNextInputBuffer();
    }

    private void doProfileSpecificSpsPatching(SeqParameterSet sps) {
        if (sps.profileIdc == 100 && this.constrainedHighProfile) {
            LimeLog.info("Setting constraint set flags for constrained high profile");
            sps.constraintSet4Flag = true;
            sps.constraintSet5Flag = true;
        } else {
            sps.constraintSet4Flag = false;
            sps.constraintSet5Flag = false;
        }
    }

    @Override // com.limelight.nvstream.av.video.VideoDecoderRenderer
    public int submitDecodeUnit(byte[] decodeUnitData, int decodeUnitLength, int decodeUnitType, int frameNumber, int frameType, char frameHostProcessingLatency, long receiveTimeMs, long enqueueTimeMs) {
        byte[] bArr;
        int i;
        String decoder;
        VideoStatsFps fps;
        StringBuilder sb;
        if (this.stopping) {
            return 0;
        }
        if (this.lastFrameNumber == 0) {
            this.activeWindowVideoStats.measurementStartTimestamp = SystemClock.uptimeMillis();
        } else if (frameNumber != this.lastFrameNumber && frameNumber != this.lastFrameNumber + 1) {
            this.activeWindowVideoStats.framesLost += (frameNumber - this.lastFrameNumber) - 1;
            this.activeWindowVideoStats.totalFrames += (frameNumber - this.lastFrameNumber) - 1;
            this.activeWindowVideoStats.frameLossEvents++;
        }
        if (this.lastFrameNumber != frameNumber && frameType == 1) {
            this.vpsBuffers.clear();
            this.spsBuffers.clear();
            this.ppsBuffers.clear();
        }
        this.lastFrameNumber = frameNumber;
        if (SystemClock.uptimeMillis() >= this.activeWindowVideoStats.measurementStartTimestamp + 1000) {
            if (this.prefs.enablePerfOverlay || this.prefs.enablePerfLogging) {
                VideoStats lastTwo = new VideoStats();
                lastTwo.add(this.lastWindowVideoStats);
                lastTwo.add(this.activeWindowVideoStats);
                VideoStatsFps fps2 = lastTwo.getFps();
                if ((this.videoFormat & 15) != 0) {
                    decoder = this.avcDecoder.getName();
                } else if ((this.videoFormat & MoonBridge.VIDEO_FORMAT_MASK_H265) != 0) {
                    decoder = this.hevcDecoder.getName();
                } else if ((this.videoFormat & MoonBridge.VIDEO_FORMAT_MASK_AV1) != 0) {
                    decoder = this.av1Decoder.getName();
                } else {
                    decoder = "(unknown)";
                }
                float decodeTimeMs = (float) lastTwo.decoderTimeMs / lastTwo.totalFramesReceived;
                long rttInfo = MoonBridge.getEstimatedRttInfo();
                StringBuilder sb2 = new StringBuilder();
                if (this.prefs.enablePerfOverlayLite) {
                    if (TrafficStatsHelper.getPackageRxBytes(Process.myUid()) == -1) {
                        sb = sb2;
                    } else {
                        long netData = TrafficStatsHelper.getPackageRxBytes(Process.myUid()) + TrafficStatsHelper.getPackageTxBytes(Process.myUid());
                        if (this.lastNetDataNum != 0) {
                            sb = sb2;
                            sb.append(this.context.getString(R.string.perf_overlay_lite_bandwidth) + ": ");
                            float realtimeNetData = (netData - this.lastNetDataNum) / 1024.0f;
                            if (realtimeNetData >= 1000.0f) {
                                sb.append(String.format("%.2f", Float.valueOf(realtimeNetData / 1024.0f)) + "M/s\t ");
                            } else {
                                sb.append(String.format("%.2f", Float.valueOf(realtimeNetData)) + "K/s\t ");
                            }
                        } else {
                            sb = sb2;
                        }
                        this.lastNetDataNum = netData;
                    }
                    sb.append(this.context.getString(R.string.perf_overlay_lite_network_decoding_delay) + ": ");
                    sb.append(this.context.getString(R.string.perf_overlay_lite_net, Integer.valueOf((int) (rttInfo >> 32))));
                    sb.append(" / ");
                    sb.append(this.context.getString(R.string.perf_overlay_lite_dectime, Float.valueOf(decodeTimeMs)));
                    sb.append("\t");
                    sb.append(this.context.getString(R.string.perf_overlay_lite_packet_loss) + ": ");
                    sb.append(this.context.getString(R.string.perf_overlay_lite_netdrops, Float.valueOf(((float) lastTwo.framesLost / lastTwo.totalFrames) * 100.0f)));
                    sb.append("\t FPS：");
                    fps = fps2;
                    sb.append(this.context.getString(R.string.perf_overlay_lite_fps, Float.valueOf(fps.totalFps)));
                    if (Stereo3DRenderer.isActive.booleanValue()) {
                        sb.append(" ");
                        sb.append(this.context.getString(R.string.perf_overlay_ai_fps));
                        sb.append(" ");
                        sb.append(Stereo3DRenderer.threeDFps);
                        sb.append(" ");
                        sb.append(this.context.getString(R.string.perf_overlay_ai_delegate));
                        sb.append(" ");
                        sb.append(Stereo3DRenderer.renderer);
                        sb.append(" ");
                        sb.append(this.context.getString(R.string.perf_overlay_drawdelay, Float.valueOf(Stereo3DRenderer.drawDelay)));
                    }
                } else {
                    fps = fps2;
                    sb = sb2;
                    if (Stereo3DRenderer.isActive.booleanValue()) {
                        sb.append(this.context.getString(R.string.perf_overlay_streamdetails, this.initialWidth + "x" + this.initialHeight, Float.valueOf(fps.totalFps)));
                        sb.append('\n');
                        sb.append(" ");
                        sb.append(this.context.getString(R.string.perf_overlay_ai_fps));
                        sb.append(" ");
                        sb.append(Stereo3DRenderer.threeDFps);
                        sb.append(" ");
                        sb.append(this.context.getString(R.string.perf_overlay_ai_delegate));
                        sb.append(" ");
                        sb.append(Stereo3DRenderer.renderer);
                        sb.append(" ");
                        sb.append(this.context.getString(R.string.perf_overlay_drawdelay, Float.valueOf(Stereo3DRenderer.drawDelay)));
                    } else {
                        sb.append(this.context.getString(R.string.perf_overlay_streamdetails, this.initialWidth + "x" + this.initialHeight, Float.valueOf(fps.totalFps)));
                    }
                    sb.append('\n');
                    sb.append(this.context.getString(R.string.perf_overlay_decoder, decoder)).append('\n');
                    sb.append(this.context.getString(R.string.perf_overlay_incomingfps, Float.valueOf(fps.receivedFps))).append('\n');
                    sb.append(this.context.getString(R.string.perf_overlay_renderingfps, Float.valueOf(fps.renderedFps))).append('\n');
                    sb.append(this.context.getString(R.string.perf_overlay_netdrops, Float.valueOf(((float) lastTwo.framesLost / lastTwo.totalFrames) * 100.0f))).append('\n');
                    if (TrafficStatsHelper.getPackageRxBytes(Process.myUid()) != -1) {
                        long netData2 = TrafficStatsHelper.getPackageRxBytes(Process.myUid()) + TrafficStatsHelper.getPackageTxBytes(Process.myUid());
                        if (this.lastNetDataNum != 0) {
                            sb.append(this.context.getString(R.string.perf_overlay_lite_bandwidth) + ": ");
                            float realtimeNetData2 = (netData2 - this.lastNetDataNum) / 1024.0f;
                            if (realtimeNetData2 >= 1000.0f) {
                                sb.append(String.format("%.2f", Float.valueOf(realtimeNetData2 / 1024.0f)) + "M/s\n");
                            } else {
                                sb.append(String.format("%.2f", Float.valueOf(realtimeNetData2)) + "K/s\n");
                            }
                        }
                        this.lastNetDataNum = netData2;
                    }
                    sb.append(this.context.getString(R.string.perf_overlay_netlatency, Integer.valueOf((int) (rttInfo >> 32)), Integer.valueOf((int) rttInfo))).append('\n');
                    if (lastTwo.framesWithHostProcessingLatency > 0) {
                        sb.append(this.context.getString(R.string.perf_overlay_hostprocessinglatency, Float.valueOf(lastTwo.minHostProcessingLatency / 10.0f), Float.valueOf(lastTwo.maxHostProcessingLatency / 10.0f), Float.valueOf((lastTwo.totalHostProcessingLatency / 10.0f) / lastTwo.framesWithHostProcessingLatency))).append('\n');
                    }
                    sb.append(this.context.getString(R.string.perf_overlay_dectime, Float.valueOf(decodeTimeMs)));
                }
                String fullLog = sb.toString();
                if (this.prefs.enablePerfOverlay) {
                    this.perfListener.onPerfUpdate(fullLog);
                }
                Boolean targetFpsMatched = Boolean.valueOf(((int) fps.totalFps) == ((int) this.prefs.fps));
                if (this.minDecodeTime > decodeTimeMs && targetFpsMatched.booleanValue()) {
                    this.minDecodeTime = decodeTimeMs;
                    this.minDecodeTimeFullLog = fullLog;
                }
            }
            this.globalVideoStats.add(this.activeWindowVideoStats);
            this.lastWindowVideoStats.copy(this.activeWindowVideoStats);
            this.activeWindowVideoStats.clear();
            this.activeWindowVideoStats.measurementStartTimestamp = SystemClock.uptimeMillis();
        }
        boolean csdSubmittedForThisFrame = false;
        if (frameType == 1) {
            if (decodeUnitType == 1 && (this.videoFormat & 15) != 0) {
                this.numSpsIn++;
                ByteBuffer spsBuf = ByteBuffer.wrap(decodeUnitData);
                int startSeqLen = decodeUnitData[2] != 1 ? 4 : 3;
                spsBuf.position(startSeqLen + 1);
                SeqParameterSet sps = H264Utils.readSPS(spsBuf);
                if (!this.refFrameInvalidationActive) {
                    if (this.initialWidth <= 720 && this.initialHeight <= 480 && this.refreshRate <= 60) {
                        LimeLog.info("Patching level_idc to 31");
                        sps.levelIdc = 31;
                    } else if (this.initialWidth <= 1280 && this.initialHeight <= 720 && this.refreshRate <= 60) {
                        LimeLog.info("Patching level_idc to 32");
                        sps.levelIdc = 32;
                    } else if (this.initialWidth <= 1920 && this.initialHeight <= 1080 && this.refreshRate <= 60) {
                        LimeLog.info("Patching level_idc to 42");
                        sps.levelIdc = 42;
                    }
                }
                if (!this.refFrameInvalidationActive) {
                    LimeLog.info("Patching num_ref_frames in SPS");
                    sps.numRefFrames = 1;
                }
                if (!this.needsSpsBitstreamFixup) {
                    boolean z = this.isExynos4;
                }
                if (sps.vuiParams == null) {
                    LimeLog.info("Adding VUI parameters");
                    sps.vuiParams = new VUIParameters();
                }
                if (sps.vuiParams.bitstreamRestriction == null) {
                    LimeLog.info("Adding bitstream restrictions");
                    sps.vuiParams.bitstreamRestriction = new VUIParameters.BitstreamRestriction();
                    sps.vuiParams.bitstreamRestriction.motionVectorsOverPicBoundariesFlag = true;
                    sps.vuiParams.bitstreamRestriction.maxBytesPerPicDenom = 2;
                    sps.vuiParams.bitstreamRestriction.maxBitsPerMbDenom = 1;
                    sps.vuiParams.bitstreamRestriction.log2MaxMvLengthHorizontal = 16;
                    sps.vuiParams.bitstreamRestriction.log2MaxMvLengthVertical = 16;
                    sps.vuiParams.bitstreamRestriction.numReorderFrames = 0;
                } else {
                    LimeLog.info("Patching bitstream restrictions");
                }
                sps.vuiParams.bitstreamRestriction.maxDecFrameBuffering = sps.numRefFrames;
                if (this.needsBaselineSpsHack) {
                    LimeLog.info("Hacking SPS to baseline");
                    sps.profileIdc = 66;
                    this.savedSps = sps;
                }
                doProfileSpecificSpsPatching(sps);
                ByteBuffer escapedNalu = H264Utils.writeSPS(sps, decodeUnitLength);
                byte[] naluBuffer = new byte[startSeqLen + 1 + escapedNalu.limit()];
                System.arraycopy(decodeUnitData, 0, naluBuffer, 0, startSeqLen + 1);
                escapedNalu.get(naluBuffer, startSeqLen + 1, escapedNalu.limit());
                this.spsBuffers.add(naluBuffer);
                return 0;
            }
            bArr = decodeUnitData;
            i = decodeUnitLength;
            if (decodeUnitType == 3) {
                this.numVpsIn++;
                byte[] naluBuffer2 = new byte[i];
                System.arraycopy(bArr, 0, naluBuffer2, 0, i);
                this.vpsBuffers.add(naluBuffer2);
                return 0;
            }
            if (decodeUnitType == 1) {
                this.numSpsIn++;
                byte[] naluBuffer3 = new byte[i];
                System.arraycopy(bArr, 0, naluBuffer3, 0, i);
                this.spsBuffers.add(naluBuffer3);
                return 0;
            }
            if (decodeUnitType == 2) {
                this.numPpsIn++;
                byte[] naluBuffer4 = new byte[i];
                System.arraycopy(bArr, 0, naluBuffer4, 0, i);
                this.ppsBuffers.add(naluBuffer4);
                return 0;
            }
            if ((this.videoFormat & 3855) != 0 && (!this.submittedCsd || !this.fusedIdrFrame)) {
                if (!fetchNextInputBuffer()) {
                    return -1;
                }
                for (byte[] vpsBuffer : this.vpsBuffers) {
                    this.nextInputBuffer.put(vpsBuffer);
                }
                for (byte[] spsBuffer : this.spsBuffers) {
                    this.nextInputBuffer.put(spsBuffer);
                }
                for (byte[] ppsBuffer : this.ppsBuffers) {
                    this.nextInputBuffer.put(ppsBuffer);
                }
                if (!queueNextInputBuffer(0L, 2)) {
                    return -1;
                }
                csdSubmittedForThisFrame = true;
                this.submittedCsd = true;
                if (this.needsBaselineSpsHack) {
                    this.needsBaselineSpsHack = false;
                    if (!replaySps()) {
                        return -1;
                    }
                    LimeLog.info("SPS replay complete");
                }
            }
        } else {
            bArr = decodeUnitData;
            i = decodeUnitLength;
        }
        if (frameHostProcessingLatency != 0) {
            if (this.activeWindowVideoStats.minHostProcessingLatency != 0) {
                this.activeWindowVideoStats.minHostProcessingLatency = (char) Math.min((int) this.activeWindowVideoStats.minHostProcessingLatency, (int) frameHostProcessingLatency);
            } else {
                this.activeWindowVideoStats.minHostProcessingLatency = frameHostProcessingLatency;
            }
            this.activeWindowVideoStats.framesWithHostProcessingLatency++;
        }
        this.activeWindowVideoStats.maxHostProcessingLatency = (char) Math.max((int) this.activeWindowVideoStats.maxHostProcessingLatency, (int) frameHostProcessingLatency);
        this.activeWindowVideoStats.totalHostProcessingLatency += frameHostProcessingLatency;
        this.activeWindowVideoStats.totalFramesReceived++;
        this.activeWindowVideoStats.totalFrames++;
        this.framesReceivedCounter++;
        this.activeWindowVideoStats.totalTimeMs += enqueueTimeMs - receiveTimeMs;
        if (!fetchNextInputBuffer()) {
            return -1;
        }
        int codecFlags = 0;
        if (frameType == 1) {
            codecFlags = 0 | 1;
            if (this.fusedIdrFrame && !csdSubmittedForThisFrame) {
                for (byte[] vpsBuffer2 : this.vpsBuffers) {
                    this.nextInputBuffer.put(vpsBuffer2);
                }
                for (byte[] spsBuffer2 : this.spsBuffers) {
                    this.nextInputBuffer.put(spsBuffer2);
                }
                for (byte[] ppsBuffer2 : this.ppsBuffers) {
                    this.nextInputBuffer.put(ppsBuffer2);
                }
            }
        }
        long timestampUs = 1000 * enqueueTimeMs;
        if (timestampUs <= this.lastTimestampUs) {
            timestampUs = this.lastTimestampUs + 1;
        }
        this.lastTimestampUs = timestampUs;
        this.numFramesIn++;
        if (i > this.nextInputBuffer.limit() - this.nextInputBuffer.position()) {
            IllegalArgumentException exception = new IllegalArgumentException("Decode unit length " + i + " too large for input buffer " + this.nextInputBuffer.limit());
            if (!this.reportedCrash) {
                this.reportedCrash = true;
                this.crashListener.notifyCrash(exception);
            }
            throw new RendererException(this, exception);
        }
        this.nextInputBuffer.put(bArr, 0, i);
        return !queueNextInputBuffer(timestampUs, codecFlags) ? -1 : 0;
    }

    private boolean replaySps() {
        if (!fetchNextInputBuffer()) {
            return false;
        }
        this.nextInputBuffer.put(new byte[]{0, 0, 0, 1, 103});
        this.savedSps.profileIdc = 100;
        doProfileSpecificSpsPatching(this.savedSps);
        ByteBuffer escapedNalu = H264Utils.writeSPS(this.savedSps, 128);
        this.nextInputBuffer.put(escapedNalu);
        this.savedSps = null;
        return queueNextInputBuffer(0L, 2);
    }

    @Override // com.limelight.nvstream.av.video.VideoDecoderRenderer
    public int getCapabilities() {
        int capabilities = 0 | MoonBridge.CAPABILITY_SLICES_PER_FRAME(this.optimalSlicesPerFrame);
        if (this.refFrameInvalidationAvc) {
            capabilities |= 2;
        }
        if (this.refFrameInvalidationHevc) {
            capabilities |= 4;
        }
        if (this.refFrameInvalidationAv1) {
            capabilities |= 64;
        }
        if (this.directSubmit) {
            return capabilities | 1;
        }
        return capabilities;
    }

    public int getAverageEndToEndLatency() {
        if (this.globalVideoStats.totalFramesReceived == 0) {
            return 0;
        }
        return (int) (this.globalVideoStats.totalTimeMs / ((long) this.globalVideoStats.totalFramesReceived));
    }

    public int getAverageDecoderLatency() {
        if (this.globalVideoStats.totalFramesReceived == 0) {
            return 0;
        }
        return (int) (this.globalVideoStats.decoderTimeMs / ((long) this.globalVideoStats.totalFramesReceived));
    }

    public Boolean performanceWasTracked() {
        return Boolean.valueOf(this.minDecodeTime < Float.MAX_VALUE);
    }

    public String getMinDecoderLatency() {
        return String.format("%1$.2f", Float.valueOf(this.minDecodeTime));
    }

    public String getMinDecoderLatencyFullLog() {
        return this.minDecodeTimeFullLog;
    }

    static class DecoderHungException extends RuntimeException {
        private int hangTimeMs;

        DecoderHungException(int hangTimeMs) {
            this.hangTimeMs = hangTimeMs;
        }

        @Override // java.lang.Throwable
        public String toString() {
            String str = "Hang time: " + this.hangTimeMs + " ms" + RendererException.DELIMITER;
            return str + super.toString();
        }
    }

    static class RendererException extends RuntimeException {
        protected static final String DELIMITER;
        private static final long serialVersionUID = 8985937536997012406L;
        private String text;

        static {
            DELIMITER = " | ";
        }

        RendererException(MediaCodecDecoderRenderer renderer, Exception e) {
            this.text = generateText(renderer, e);
        }

        @Override // java.lang.Throwable
        public String toString() {
            return this.text;
        }

        private String generateText(MediaCodecDecoderRenderer renderer, Exception originalException) {
            String str;
            if (renderer.numVpsIn == 0 && renderer.numSpsIn == 0 && renderer.numPpsIn == 0) {
                str = "PreSPSError";
            } else if (renderer.numSpsIn > 0 && renderer.numPpsIn == 0) {
                str = "PrePPSError";
            } else if (renderer.numPpsIn > 0 && renderer.numFramesIn == 0) {
                str = "PreIFrameError";
            } else if (renderer.numFramesIn > 0 && renderer.outputFormat == null) {
                str = "PreOutputConfigError";
            } else if (renderer.outputFormat != null && renderer.numFramesOut == 0) {
                str = "PreOutputError";
            } else if (renderer.numFramesOut <= renderer.refreshRate * 30) {
                str = "EarlyOutputError";
            } else {
                str = "ErrorWhileStreaming";
            }
            String str2 = (((str + "Format: " + String.format("%x", Integer.valueOf(renderer.videoFormat)) + DELIMITER) + "AVC Decoder: " + (renderer.avcDecoder != null ? renderer.avcDecoder.getName() : "(none)") + DELIMITER) + "HEVC Decoder: " + (renderer.hevcDecoder != null ? renderer.hevcDecoder.getName() : "(none)") + DELIMITER) + "AV1 Decoder: " + (renderer.av1Decoder != null ? renderer.av1Decoder.getName() : "(none)") + DELIMITER;
            if (renderer.avcDecoder != null) {
                Range<Integer> avcWidthRange = renderer.avcDecoder.getCapabilitiesForType("video/avc").getVideoCapabilities().getSupportedWidths();
                String str3 = str2 + "AVC supported width range: " + avcWidthRange + DELIMITER;
                try {
                    Range<Double> avcFpsRange = renderer.avcDecoder.getCapabilitiesForType("video/avc").getVideoCapabilities().getAchievableFrameRatesFor(renderer.initialWidth, renderer.initialHeight);
                    str2 = str3 + "AVC achievable FPS range: " + avcFpsRange + DELIMITER;
                } catch (IllegalArgumentException e) {
                    str2 = str3 + "AVC achievable FPS range: UNSUPPORTED!" + DELIMITER;
                }
            }
            if (renderer.hevcDecoder != null) {
                Range<Integer> hevcWidthRange = renderer.hevcDecoder.getCapabilitiesForType("video/hevc").getVideoCapabilities().getSupportedWidths();
                String str4 = str2 + "HEVC supported width range: " + hevcWidthRange + DELIMITER;
                try {
                    Range<Double> hevcFpsRange = renderer.hevcDecoder.getCapabilitiesForType("video/hevc").getVideoCapabilities().getAchievableFrameRatesFor(renderer.initialWidth, renderer.initialHeight);
                    str2 = str4 + "HEVC achievable FPS range: " + hevcFpsRange + DELIMITER;
                } catch (IllegalArgumentException e2) {
                    str2 = str4 + "HEVC achievable FPS range: UNSUPPORTED!" + DELIMITER;
                }
            }
            if (renderer.av1Decoder != null) {
                Range<Integer> av1WidthRange = renderer.av1Decoder.getCapabilitiesForType("video/av01").getVideoCapabilities().getSupportedWidths();
                String str5 = str2 + "AV1 supported width range: " + av1WidthRange + DELIMITER;
                try {
                    Range<Double> av1FpsRange = renderer.av1Decoder.getCapabilitiesForType("video/av01").getVideoCapabilities().getAchievableFrameRatesFor(renderer.initialWidth, renderer.initialHeight);
                    str2 = str5 + "AV1 achievable FPS range: " + av1FpsRange + DELIMITER;
                } catch (IllegalArgumentException e3) {
                    str2 = str5 + "AV1 achievable FPS range: UNSUPPORTED!" + DELIMITER;
                }
            }
            String str6 = ((((str2 + "Configured format: " + renderer.configuredFormat + DELIMITER) + "Input format: " + renderer.inputFormat + DELIMITER) + "Output format: " + renderer.outputFormat + DELIMITER) + "Adaptive playback: " + renderer.adaptivePlayback + DELIMITER) + "GL Renderer: " + renderer.glRenderer + DELIMITER;
            if (Build.VERSION.SDK_INT >= 31) {
                str6 = (str6 + "SOC: " + Build.SOC_MANUFACTURER + " - " + Build.SOC_MODEL + DELIMITER) + "Performance class: " + Build.VERSION.MEDIA_PERFORMANCE_CLASS + DELIMITER;
            }
            String str7 = ((((((((((((((str6 + "Consecutive crashes: " + renderer.consecutiveCrashCount + DELIMITER) + "RFI active: " + renderer.refFrameInvalidationActive + DELIMITER) + "Using modern SPS patching: true" + DELIMITER) + "Fused IDR frames: " + renderer.fusedIdrFrame + DELIMITER) + "Video dimensions: " + renderer.initialWidth + "x" + renderer.initialHeight + DELIMITER) + "FPS target: " + renderer.refreshRate + DELIMITER) + "Bitrate: " + renderer.prefs.bitrate + " Kbps" + DELIMITER) + "CSD stats: " + renderer.numVpsIn + ", " + renderer.numSpsIn + ", " + renderer.numPpsIn + DELIMITER) + "Frames in-out: " + renderer.numFramesIn + ", " + renderer.numFramesOut + DELIMITER) + "Total frames received: " + renderer.globalVideoStats.totalFramesReceived + DELIMITER) + "Total frames rendered: " + renderer.globalVideoStats.totalFramesRendered + DELIMITER) + "Frame losses: " + renderer.globalVideoStats.framesLost + " in " + renderer.globalVideoStats.frameLossEvents + " loss events" + DELIMITER) + "Average end-to-end client latency: " + renderer.getAverageEndToEndLatency() + "ms" + DELIMITER) + "Average hardware decoder latency: " + renderer.getAverageDecoderLatency() + "ms" + DELIMITER) + "Frame pacing mode: " + renderer.prefs.framePacing + DELIMITER;
            if (originalException instanceof MediaCodec.CodecException) {
                MediaCodec.CodecException ce = (MediaCodec.CodecException) originalException;
                str7 = (((str7 + "Diagnostic Info: " + ce.getDiagnosticInfo() + DELIMITER) + "Recoverable: " + ce.isRecoverable() + DELIMITER) + "Transient: " + ce.isTransient() + DELIMITER) + "Codec Error Code: " + ce.getErrorCode() + DELIMITER;
            }
            return str7 + originalException.toString();
        }
    }

    private void applySurfaceFrameRate(Surface surface, int targetFps) {
        if (surface == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                surface.setFrameRate(targetFps, 0);
                LimeLog.info("Applied Surface frame rate: " + targetFps + " Hz");
            }
        } catch (Throwable th) {
        }
    }

    private boolean isMTKDecoderName(String name) {
        if (name == null) {
            return false;
        }
        String n = name.toLowerCase();
        return n.startsWith("c2.mtk") || n.startsWith("omx.mtk");
    }
}
