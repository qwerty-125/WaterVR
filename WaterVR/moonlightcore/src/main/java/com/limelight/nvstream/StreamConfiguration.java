package com.limelight.nvstream;

import com.limelight.nvstream.http.NvApp;
import com.limelight.nvstream.jni.MoonBridge;

/* JADX INFO: loaded from: classes3.dex */
public class StreamConfiguration {
    public static final int INVALID_APP_ID = 0;
    public static final int STREAM_CFG_AUTO = 2;
    public static final int STREAM_CFG_LOCAL = 0;
    public static final int STREAM_CFG_REMOTE = 1;
    private NvApp app;
    private int attachedGamepadMask;
    private MoonBridge.AudioConfiguration audioConfiguration;
    private int bitrate;
    private int clientRefreshRateX100;
    private int colorRange;
    private int colorSpace;
    private boolean enableAdaptiveResolution;
    private boolean enableUltraLowLatency;
    private int encryptionFlags;
    private int height;
    private float launchRefreshRate;
    private int maxPacketSize;
    private boolean persistGamepadsAfterDisconnect;
    private boolean playLocalAudio;
    private float refreshRate;
    private int remote;
    private int resolutionScaleFactor;
    private boolean sops;
    private int supportedVideoFormats;
    private boolean virtualDisplay;
    private int width;

    public static class Builder {
        private StreamConfiguration config = new StreamConfiguration();

        public Builder setApp(NvApp app) {
            this.config.app = app;
            return this;
        }

        public Builder setRemoteConfiguration(int remote) {
            this.config.remote = remote;
            return this;
        }

        public Builder setResolution(int width, int height) {
            this.config.width = width;
            this.config.height = height;
            return this;
        }

        public Builder setRefreshRate(float refreshRate) {
            this.config.refreshRate = refreshRate;
            return this;
        }

        public Builder setLaunchRefreshRate(float refreshRate) {
            this.config.launchRefreshRate = refreshRate;
            return this;
        }

        public Builder setVirtualDisplay(boolean enable) {
            this.config.virtualDisplay = enable;
            return this;
        }

        public Builder setResolutionScaleFactor(int scaleFactor) {
            this.config.resolutionScaleFactor = scaleFactor;
            return this;
        }

        public Builder setBitrate(int bitrate) {
            this.config.bitrate = bitrate;
            return this;
        }

        public Builder setEnableSops(boolean enable) {
            this.config.sops = enable;
            return this;
        }

        public Builder enableAdaptiveResolution(boolean enable) {
            this.config.enableAdaptiveResolution = enable;
            return this;
        }

        public Builder enableLocalAudioPlayback(boolean enable) {
            this.config.playLocalAudio = enable;
            return this;
        }

        public Builder setMaxPacketSize(int maxPacketSize) {
            this.config.maxPacketSize = maxPacketSize;
            return this;
        }

        public Builder setAttachedGamepadMask(int attachedGamepadMask) {
            this.config.attachedGamepadMask = attachedGamepadMask;
            return this;
        }

        public Builder setAttachedGamepadMaskByCount(int gamepadCount) {
            this.config.attachedGamepadMask = 0;
            for (int i = 0; i < 4; i++) {
                if (gamepadCount > i) {
                    this.config.attachedGamepadMask |= 1 << i;
                }
            }
            return this;
        }

        public Builder setPersistGamepadsAfterDisconnect(boolean value) {
            this.config.persistGamepadsAfterDisconnect = value;
            return this;
        }

        public Builder setClientRefreshRateX100(int refreshRateX100) {
            this.config.clientRefreshRateX100 = refreshRateX100;
            return this;
        }

        public Builder setAudioConfiguration(MoonBridge.AudioConfiguration audioConfig) {
            this.config.audioConfiguration = audioConfig;
            return this;
        }

        public Builder setSupportedVideoFormats(int supportedVideoFormats) {
            this.config.supportedVideoFormats = supportedVideoFormats;
            return this;
        }

        public Builder setColorRange(int colorRange) {
            this.config.colorRange = colorRange;
            return this;
        }

        public Builder setColorSpace(int colorSpace) {
            this.config.colorSpace = colorSpace;
            return this;
        }

        public Builder setEnableUltraLowLatency(boolean enable) {
            this.config.enableUltraLowLatency = enable;
            return this;
        }

        public StreamConfiguration build() {
            return this.config;
        }
    }

    private StreamConfiguration() {
        this.app = new NvApp("Steam");
        this.width = 1280;
        this.height = 720;
        this.refreshRate = 60.0f;
        this.launchRefreshRate = 60.0f;
        this.virtualDisplay = false;
        this.resolutionScaleFactor = 100;
        this.bitrate = 10000;
        this.maxPacketSize = 1024;
        this.remote = 2;
        this.sops = true;
        this.enableAdaptiveResolution = false;
        this.audioConfiguration = MoonBridge.AUDIO_CONFIGURATION_STEREO;
        this.supportedVideoFormats = 1;
        this.attachedGamepadMask = 0;
        this.enableUltraLowLatency = false;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int getRefreshRate() {
        if (this.refreshRate == ((int) this.refreshRate)) {
            return (int) this.refreshRate;
        }
        return (int) (this.refreshRate * 1000.0f);
    }

    public int getLaunchRefreshRate() {
        if (this.launchRefreshRate == ((int) this.launchRefreshRate)) {
            return (int) this.launchRefreshRate;
        }
        return (int) (this.launchRefreshRate * 1000.0f);
    }

    public boolean getVirtualDisplay() {
        return this.virtualDisplay;
    }

    public int getResolutionScaleFactor() {
        return this.resolutionScaleFactor;
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public int getMaxPacketSize() {
        return this.maxPacketSize;
    }

    public NvApp getApp() {
        return this.app;
    }

    public boolean getSops() {
        return this.sops;
    }

    public boolean getAdaptiveResolutionEnabled() {
        return this.enableAdaptiveResolution;
    }

    public boolean getPlayLocalAudio() {
        return this.playLocalAudio;
    }

    public int getRemote() {
        return this.remote;
    }

    public MoonBridge.AudioConfiguration getAudioConfiguration() {
        return this.audioConfiguration;
    }

    public int getSupportedVideoFormats() {
        return this.supportedVideoFormats;
    }

    public int getAttachedGamepadMask() {
        return this.attachedGamepadMask;
    }

    public boolean getPersistGamepadsAfterDisconnect() {
        return this.persistGamepadsAfterDisconnect;
    }

    public int getClientRefreshRateX100() {
        return this.clientRefreshRateX100;
    }

    public int getColorRange() {
        return this.colorRange;
    }

    public int getColorSpace() {
        return this.colorSpace;
    }

    public boolean getEnableUltraLowLatency() {
        return this.enableUltraLowLatency;
    }
}
