package com.limelight.nvstream.av.audio;

import com.limelight.nvstream.jni.MoonBridge;

/* JADX INFO: loaded from: classes5.dex */
public interface AudioRenderer {
    void cleanup();

    void playDecodedAudio(short[] sArr);

    int setup(MoonBridge.AudioConfiguration audioConfiguration, int i, int i2);

    void start();

    void stop();
}
