package com.limelight.binding.video;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
class VideoStats {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    long decoderTimeMs;
    int frameLossEvents;
    int framesLost;
    int framesWithHostProcessingLatency;
    char maxHostProcessingLatency;
    long measurementStartTimestamp;
    char minHostProcessingLatency;
    int totalFrames;
    int totalFramesReceived;
    int totalFramesRendered;
    int totalHostProcessingLatency;
    long totalTimeMs;

    VideoStats() {
    }

    void add(VideoStats other) {
        this.decoderTimeMs += other.decoderTimeMs;
        this.totalTimeMs += other.totalTimeMs;
        this.totalFrames += other.totalFrames;
        this.totalFramesReceived += other.totalFramesReceived;
        this.totalFramesRendered += other.totalFramesRendered;
        this.frameLossEvents += other.frameLossEvents;
        this.framesLost += other.framesLost;
        if (this.minHostProcessingLatency == 0) {
            this.minHostProcessingLatency = other.minHostProcessingLatency;
        } else {
            this.minHostProcessingLatency = (char) Math.min((int) this.minHostProcessingLatency, (int) other.minHostProcessingLatency);
        }
        this.maxHostProcessingLatency = (char) Math.max((int) this.maxHostProcessingLatency, (int) other.maxHostProcessingLatency);
        this.totalHostProcessingLatency += other.totalHostProcessingLatency;
        this.framesWithHostProcessingLatency += other.framesWithHostProcessingLatency;
        if (this.measurementStartTimestamp == 0) {
            this.measurementStartTimestamp = other.measurementStartTimestamp;
        }
        if (other.measurementStartTimestamp < this.measurementStartTimestamp) {
            throw new AssertionError();
        }
    }

    void copy(VideoStats other) {
        this.decoderTimeMs = other.decoderTimeMs;
        this.totalTimeMs = other.totalTimeMs;
        this.totalFrames = other.totalFrames;
        this.totalFramesReceived = other.totalFramesReceived;
        this.totalFramesRendered = other.totalFramesRendered;
        this.frameLossEvents = other.frameLossEvents;
        this.framesLost = other.framesLost;
        this.minHostProcessingLatency = other.minHostProcessingLatency;
        this.maxHostProcessingLatency = other.maxHostProcessingLatency;
        this.totalHostProcessingLatency = other.totalHostProcessingLatency;
        this.framesWithHostProcessingLatency = other.framesWithHostProcessingLatency;
        this.measurementStartTimestamp = other.measurementStartTimestamp;
    }

    void clear() {
        this.decoderTimeMs = 0L;
        this.totalTimeMs = 0L;
        this.totalFrames = 0;
        this.totalFramesReceived = 0;
        this.totalFramesRendered = 0;
        this.frameLossEvents = 0;
        this.framesLost = 0;
        this.minHostProcessingLatency = (char) 0;
        this.maxHostProcessingLatency = (char) 0;
        this.totalHostProcessingLatency = 0;
        this.framesWithHostProcessingLatency = 0;
        this.measurementStartTimestamp = 0L;
    }

    VideoStatsFps getFps() {
        float elapsed = (SystemClock.uptimeMillis() - this.measurementStartTimestamp) / 1000.0f;
        VideoStatsFps fps = new VideoStatsFps();
        if (elapsed > 0.0f) {
            fps.totalFps = this.totalFrames / elapsed;
            fps.receivedFps = this.totalFramesReceived / elapsed;
            fps.renderedFps = this.totalFramesRendered / elapsed;
        }
        return fps;
    }
}
