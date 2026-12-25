package com.limelight.binding.audio;

import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.limelight.LimeLog;
import com.limelight.nvstream.av.audio.AudioRenderer;
import com.limelight.nvstream.jni.MoonBridge;

/* JADX INFO: loaded from: classes7.dex */
public class AndroidAudioRenderer implements AudioRenderer {
    private final Context context;
    private final boolean enableAudioFx;
    private AudioTrack track;

    public AndroidAudioRenderer(Context context, boolean enableAudioFx) {
        this.context = context;
        this.enableAudioFx = enableAudioFx;
    }

    private AudioTrack createAudioTrack(int channelConfig, int sampleRate, int bufferSize, boolean lowLatency) {
        AudioAttributes.Builder attributesBuilder = new AudioAttributes.Builder().setUsage(14);
        AudioFormat format = new AudioFormat.Builder().setEncoding(2).setSampleRate(sampleRate).setChannelMask(channelConfig).build();
        AudioTrack.Builder trackBuilder = new AudioTrack.Builder().setAudioFormat(format).setAudioAttributes(attributesBuilder.build()).setTransferMode(1).setBufferSizeInBytes(bufferSize);
        if (lowLatency) {
            trackBuilder.setPerformanceMode(1);
        }
        return trackBuilder.build();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[RETURN] */
    @Override // com.limelight.nvstream.av.audio.AudioRenderer
    public int setup(MoonBridge.AudioConfiguration audioConfiguration, int sampleRate, int samplesPerFrame) {
        int channelConfig;
        boolean lowLatency;
        int bufferSize;
        switch (audioConfiguration.channelCount) {
            case 2:
                channelConfig = 12;
                break;
            case 3:
            case 5:
            case 7:
            default:
                LimeLog.severe("Decoder returned unhandled channel count");
                return -1;
            case 4:
                channelConfig = 204;
                break;
            case 6:
                channelConfig = 252;
                break;
            case 8:
                channelConfig = 6396;
                break;
        }
        LimeLog.info("Audio channel config: " + String.format("0x%X", Integer.valueOf(channelConfig)));
        int bytesPerFrame = audioConfiguration.channelCount * samplesPerFrame * 2;
        for (int i = 0; i < 4; i++) {
            switch (i) {
                case 0:
                case 1:
                    lowLatency = true;
                    break;
                case 2:
                case 3:
                    lowLatency = false;
                    break;
                default:
                    throw new IllegalStateException();
            }
            switch (i) {
                case 0:
                case 2:
                    bufferSize = bytesPerFrame * 2;
                    break;
                case 1:
                case 3:
                    int bufferSize2 = Math.max(AudioTrack.getMinBufferSize(sampleRate, channelConfig, 2), bytesPerFrame * 2);
                    bufferSize = (((bytesPerFrame - 1) + bufferSize2) / bytesPerFrame) * bytesPerFrame;
                    break;
                default:
                    throw new IllegalStateException();
            }
            if ((AudioTrack.getNativeOutputSampleRate(3) == sampleRate || !lowLatency) && (!this.enableAudioFx || !lowLatency)) {
                try {
                    this.track = createAudioTrack(channelConfig, sampleRate, bufferSize, lowLatency);
                    this.track.play();
                    LimeLog.info("Audio track configuration: " + bufferSize + " " + lowLatency);
                    if (this.track == null) {
                        return -2;
                    }
                    return 0;
                } catch (Exception e) {
                    e.printStackTrace();
                    try {
                        if (this.track != null) {
                            this.track.release();
                            this.track = null;
                        }
                    } catch (Exception e2) {
                    }
                }
            }
        }
        if (this.track == null) {
            return -2;
        }
        return 0;
    }

    @Override // com.limelight.nvstream.av.audio.AudioRenderer
    public void playDecodedAudio(short[] audioData) {
        if (MoonBridge.getPendingAudioDuration() < 40) {
            this.track.write(audioData, 0, audioData.length);
        } else {
            LimeLog.info("Too much pending audio data: " + MoonBridge.getPendingAudioDuration() + " ms");
        }
    }

    @Override // com.limelight.nvstream.av.audio.AudioRenderer
    public void start() {
        if (this.enableAudioFx) {
            Intent i = new Intent("android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION");
            i.putExtra("android.media.extra.AUDIO_SESSION", this.track.getAudioSessionId());
            i.putExtra("android.media.extra.PACKAGE_NAME", this.context.getPackageName());
            i.putExtra("android.media.extra.CONTENT_TYPE", 2);
            this.context.sendBroadcast(i);
        }
    }

    @Override // com.limelight.nvstream.av.audio.AudioRenderer
    public void stop() {
        if (this.enableAudioFx) {
            Intent i = new Intent("android.media.action.CLOSE_AUDIO_EFFECT_CONTROL_SESSION");
            i.putExtra("android.media.extra.AUDIO_SESSION", this.track.getAudioSessionId());
            i.putExtra("android.media.extra.PACKAGE_NAME", this.context.getPackageName());
            this.context.sendBroadcast(i);
        }
    }

    @Override // com.limelight.nvstream.av.audio.AudioRenderer
    public void cleanup() {
        this.track.pause();
        this.track.flush();
        this.track.release();
    }
}
