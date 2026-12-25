package com.limelight.nvstream.jni;

import com.limelight.nvstream.NvConnectionListener;
import com.limelight.nvstream.av.audio.AudioRenderer;
import com.limelight.nvstream.av.video.VideoDecoderRenderer;

/* JADX INFO: loaded from: classes3.dex */
public class MoonBridge {
    public static final int BUFFER_TYPE_PICDATA = 0;
    public static final int BUFFER_TYPE_PPS = 2;
    public static final int BUFFER_TYPE_SPS = 1;
    public static final int BUFFER_TYPE_VPS = 3;
    public static final int CAPABILITY_DIRECT_SUBMIT = 1;
    public static final int CAPABILITY_REFERENCE_FRAME_INVALIDATION_AV1 = 64;
    public static final int CAPABILITY_REFERENCE_FRAME_INVALIDATION_AVC = 2;
    public static final int CAPABILITY_REFERENCE_FRAME_INVALIDATION_HEVC = 4;
    public static final int COLORSPACE_REC_2020 = 2;
    public static final int COLORSPACE_REC_601 = 0;
    public static final int COLORSPACE_REC_709 = 1;
    public static final int COLOR_RANGE_FULL = 1;
    public static final int COLOR_RANGE_LIMITED = 0;
    public static final int CONN_STATUS_OKAY = 0;
    public static final int CONN_STATUS_POOR = 1;
    public static final int DR_NEED_IDR = -1;
    public static final int DR_OK = 0;
    public static final int FRAME_TYPE_IDR = 1;
    public static final int FRAME_TYPE_PFRAME = 0;
    public static final byte LI_BATTERY_PERCENTAGE_UNKNOWN = -1;
    public static final byte LI_BATTERY_STATE_CHARGING = 3;
    public static final byte LI_BATTERY_STATE_DISCHARGING = 2;
    public static final byte LI_BATTERY_STATE_FULL = 5;
    public static final byte LI_BATTERY_STATE_NOT_CHARGING = 4;
    public static final byte LI_BATTERY_STATE_NOT_PRESENT = 1;
    public static final byte LI_BATTERY_STATE_UNKNOWN = 0;
    public static final short LI_CCAP_ACCEL = 16;
    public static final short LI_CCAP_ANALOG_TRIGGERS = 1;
    public static final short LI_CCAP_BATTERY_STATE = 64;
    public static final short LI_CCAP_GYRO = 32;
    public static final short LI_CCAP_RGB_LED = 128;
    public static final short LI_CCAP_RUMBLE = 2;
    public static final short LI_CCAP_TOUCHPAD = 8;
    public static final short LI_CCAP_TRIGGER_RUMBLE = 4;
    public static final byte LI_CTYPE_NINTENDO = 3;
    public static final byte LI_CTYPE_PS = 2;
    public static final byte LI_CTYPE_UNKNOWN = 0;
    public static final byte LI_CTYPE_XBOX = 1;
    public static final int LI_ERR_UNSUPPORTED = -5501;
    public static final byte LI_MOTION_TYPE_ACCEL = 1;
    public static final byte LI_MOTION_TYPE_GYRO = 2;
    public static final byte LI_PEN_BUTTON_PRIMARY = 1;
    public static final byte LI_PEN_BUTTON_SECONDARY = 2;
    public static final byte LI_PEN_BUTTON_TERTIARY = 4;
    public static final short LI_ROT_UNKNOWN = -1;
    public static final byte LI_TILT_UNKNOWN = -1;
    public static final byte LI_TOOL_TYPE_ERASER = 2;
    public static final byte LI_TOOL_TYPE_PEN = 1;
    public static final byte LI_TOOL_TYPE_UNKNOWN = 0;
    public static final byte LI_TOUCH_EVENT_BUTTON_ONLY = 5;
    public static final byte LI_TOUCH_EVENT_CANCEL = 4;
    public static final byte LI_TOUCH_EVENT_CANCEL_ALL = 7;
    public static final byte LI_TOUCH_EVENT_DOWN = 1;
    public static final byte LI_TOUCH_EVENT_HOVER = 0;
    public static final byte LI_TOUCH_EVENT_HOVER_LEAVE = 6;
    public static final byte LI_TOUCH_EVENT_MOVE = 3;
    public static final byte LI_TOUCH_EVENT_UP = 2;
    public static final int ML_ERROR_FRAME_CONVERSION = -104;
    public static final int ML_ERROR_GRACEFUL_TERMINATION = 0;
    public static final int ML_ERROR_NO_VIDEO_FRAME = -101;
    public static final int ML_ERROR_NO_VIDEO_TRAFFIC = -100;
    public static final int ML_ERROR_PROTECTED_CONTENT = -103;
    public static final int ML_ERROR_UNEXPECTED_EARLY_TERMINATION = -102;
    public static final int ML_PORT_FLAG_ALL = -1;
    public static final int ML_PORT_FLAG_TCP_47984 = 1;
    public static final int ML_PORT_FLAG_TCP_47989 = 2;
    public static final int ML_PORT_FLAG_TCP_48010 = 4;
    public static final int ML_PORT_FLAG_UDP_47998 = 256;
    public static final int ML_PORT_FLAG_UDP_47999 = 512;
    public static final int ML_PORT_FLAG_UDP_48000 = 1024;
    public static final int ML_PORT_FLAG_UDP_48010 = 2048;
    public static final int ML_PORT_INDEX_TCP_47984 = 0;
    public static final int ML_PORT_INDEX_TCP_47989 = 1;
    public static final int ML_PORT_INDEX_TCP_48010 = 2;
    public static final int ML_PORT_INDEX_UDP_47998 = 8;
    public static final int ML_PORT_INDEX_UDP_47999 = 9;
    public static final int ML_PORT_INDEX_UDP_48000 = 10;
    public static final int ML_PORT_INDEX_UDP_48010 = 11;
    public static final int ML_TEST_RESULT_INCONCLUSIVE = -1;
    public static final byte SS_KBE_FLAG_NON_NORMALIZED = 1;
    public static final int VIDEO_FORMAT_AV1_MAIN10 = 8192;
    public static final int VIDEO_FORMAT_AV1_MAIN8 = 4096;
    public static final int VIDEO_FORMAT_H264 = 1;
    public static final int VIDEO_FORMAT_H265 = 256;
    public static final int VIDEO_FORMAT_H265_MAIN10 = 512;
    public static final int VIDEO_FORMAT_MASK_10BIT = 8704;
    public static final int VIDEO_FORMAT_MASK_AV1 = 61440;
    public static final int VIDEO_FORMAT_MASK_H264 = 15;
    public static final int VIDEO_FORMAT_MASK_H265 = 3840;
    private static AudioRenderer audioRenderer;
    private static NvConnectionListener connectionListener;
    private static VideoDecoderRenderer videoRenderer;
    public static final AudioConfiguration AUDIO_CONFIGURATION_STEREO = new AudioConfiguration(2, 3);
    public static final AudioConfiguration AUDIO_CONFIGURATION_51_SURROUND = new AudioConfiguration(6, 63);
    public static final AudioConfiguration AUDIO_CONFIGURATION_71_SURROUND = new AudioConfiguration(8, 1599);

    public static native String findExternalAddressIP4(String str, int i);

    public static native long getEstimatedRttInfo();

    public static native String getLaunchUrlQueryParameters();

    public static native int getPendingAudioDuration();

    public static native int getPendingVideoFrames();

    public static native int getPortFlagsFromStage(int i);

    public static native int getPortFlagsFromTerminationErrorCode(int i);

    public static native String getStageName(int i);

    public static native boolean guessControllerHasPaddles(int i, int i2);

    public static native boolean guessControllerHasShareButton(int i, int i2);

    public static native byte guessControllerType(int i, int i2);

    public static native void init();

    public static native void interruptConnection();

    public static native void requestIdrFrame();

    public static native int sendControllerArrivalEvent(byte b, short s, byte b2, int i, short s2);

    public static native int sendControllerBatteryEvent(byte b, byte b2, byte b3);

    public static native int sendControllerMotionEvent(byte b, byte b2, float f, float f2, float f3);

    public static native int sendControllerTouchEvent(byte b, byte b2, int i, float f, float f2, float f3);

    public static native void sendEmptyPayload();

    public static native void sendExecServerCmd(int i);

    public static native void sendKeyboardInput(short s, byte b, byte b2, byte b3);

    public static native void sendMouseButton(byte b, byte b2);

    public static native void sendMouseHighResHScroll(short s);

    public static native void sendMouseHighResScroll(short s);

    public static native void sendMouseMove(short s, short s2);

    public static native void sendMouseMoveAsMousePosition(short s, short s2, short s3, short s4);

    public static native void sendMousePosition(short s, short s2, short s3, short s4);

    public static native void sendMultiControllerInput(short s, short s2, int i, byte b, byte b2, short s3, short s4, short s5, short s6);

    public static native int sendPenEvent(byte b, byte b2, byte b3, float f, float f2, float f3, float f4, float f5, short s, byte b4);

    public static native int sendTouchEvent(byte b, int i, float f, float f2, float f3, float f4, float f5, short s);

    public static native void sendUtf8Text(String str);

    public static native int startConnection(String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, byte[] bArr, byte[] bArr2, int i11, int i12, int i13);

    public static native void stopConnection();

    public static native String stringifyPortFlags(int i, String str);

    public static native int testClientConnectivity(String str, int i, int i2);

    static {
        System.loadLibrary("moonlight-core");
        init();
    }

    public static int CAPABILITY_SLICES_PER_FRAME(byte slices) {
        return slices << 24;
    }

    public static class AudioConfiguration {
        public final int channelCount;
        public final int channelMask;

        public AudioConfiguration(int channelCount, int channelMask) {
            this.channelCount = channelCount;
            this.channelMask = channelMask;
        }

        private AudioConfiguration(int audioConfiguration) {
            if ((audioConfiguration & 255) != 202) {
                throw new IllegalArgumentException("Audio configuration has invalid magic byte!");
            }
            this.channelCount = (audioConfiguration >> 8) & 255;
            this.channelMask = (audioConfiguration >> 16) & 65535;
        }

        public int getSurroundAudioInfo() {
            return (this.channelMask << 16) | this.channelCount;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof AudioConfiguration)) {
                return false;
            }
            AudioConfiguration that = (AudioConfiguration) obj;
            return toInt() == that.toInt();
        }

        public int hashCode() {
            return toInt();
        }

        public int toInt() {
            return (this.channelMask << 16) | (this.channelCount << 8) | 202;
        }
    }

    public static int bridgeDrSetup(int videoFormat, int width, int height, int redrawRate) {
        if (videoRenderer != null) {
            return videoRenderer.setup(videoFormat, width, height, redrawRate);
        }
        return -1;
    }

    public static void bridgeDrStart() {
        if (videoRenderer != null) {
            videoRenderer.start();
        }
    }

    public static void bridgeDrStop() {
        if (videoRenderer != null) {
            videoRenderer.stop();
        }
    }

    public static void bridgeDrCleanup() {
        if (videoRenderer != null) {
            videoRenderer.cleanup();
        }
    }

    public static int bridgeDrSubmitDecodeUnit(byte[] decodeUnitData, int decodeUnitLength, int decodeUnitType, int frameNumber, int frameType, char frameHostProcessingLatency, long receiveTimeMs, long enqueueTimeMs) {
        if (videoRenderer != null) {
            return videoRenderer.submitDecodeUnit(decodeUnitData, decodeUnitLength, decodeUnitType, frameNumber, frameType, frameHostProcessingLatency, receiveTimeMs, enqueueTimeMs);
        }
        return 0;
    }

    public static int bridgeArInit(int audioConfiguration, int sampleRate, int samplesPerFrame) {
        if (audioRenderer != null) {
            return audioRenderer.setup(new AudioConfiguration(audioConfiguration), sampleRate, samplesPerFrame);
        }
        return -1;
    }

    public static void bridgeArStart() {
        if (audioRenderer != null) {
            audioRenderer.start();
        }
    }

    public static void bridgeArStop() {
        if (audioRenderer != null) {
            audioRenderer.stop();
        }
    }

    public static void bridgeArCleanup() {
        if (audioRenderer != null) {
            audioRenderer.cleanup();
        }
    }

    public static void bridgeArPlaySample(short[] pcmData) {
        if (audioRenderer != null) {
            audioRenderer.playDecodedAudio(pcmData);
        }
    }

    public static void bridgeClStageStarting(int stage) {
        if (connectionListener != null) {
            connectionListener.stageStarting(getStageName(stage));
        }
    }

    public static void bridgeClStageComplete(int stage) {
        if (connectionListener != null) {
            connectionListener.stageComplete(getStageName(stage));
        }
    }

    public static void bridgeClStageFailed(int stage, int errorCode) {
        if (connectionListener != null) {
            connectionListener.stageFailed(getStageName(stage), getPortFlagsFromStage(stage), errorCode);
        }
    }

    public static void bridgeClConnectionStarted() {
        if (connectionListener != null) {
            connectionListener.connectionStarted();
        }
    }

    public static void bridgeClConnectionTerminated(int errorCode) {
        if (connectionListener != null) {
            connectionListener.connectionTerminated(errorCode);
        }
    }

    public static void bridgeClRumble(short controllerNumber, short lowFreqMotor, short highFreqMotor) {
        if (connectionListener != null) {
            connectionListener.rumble(controllerNumber, lowFreqMotor, highFreqMotor);
        }
    }

    public static void bridgeClConnectionStatusUpdate(int connectionStatus) {
        if (connectionListener != null) {
            connectionListener.connectionStatusUpdate(connectionStatus);
        }
    }

    public static void bridgeClSetHdrMode(boolean enabled, byte[] hdrMetadata) {
        if (connectionListener != null) {
            connectionListener.setHdrMode(enabled, hdrMetadata);
        }
    }

    public static void bridgeClRumbleTriggers(short controllerNumber, short leftTrigger, short rightTrigger) {
        if (connectionListener != null) {
            connectionListener.rumbleTriggers(controllerNumber, leftTrigger, rightTrigger);
        }
    }

    public static void bridgeClSetMotionEventState(short controllerNumber, byte eventType, short sampleRateHz) {
        if (connectionListener != null) {
            connectionListener.setMotionEventState(controllerNumber, eventType, sampleRateHz);
        }
    }

    public static void bridgeClSetControllerLED(short controllerNumber, byte r, byte g, byte b) {
        if (connectionListener != null) {
            connectionListener.setControllerLED(controllerNumber, r, g, b);
        }
    }

    public static void setupBridge(VideoDecoderRenderer videoRenderer2, AudioRenderer audioRenderer2, NvConnectionListener connectionListener2) {
        videoRenderer = videoRenderer2;
        audioRenderer = audioRenderer2;
        connectionListener = connectionListener2;
    }

    public static void cleanupBridge() {
        videoRenderer = null;
        audioRenderer = null;
        connectionListener = null;
    }
}
