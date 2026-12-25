package com.stormvr.app.moonlight;

import android.app.Activity;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.view.Surface;
import com.limelight.binding.audio.AndroidAudioRenderer;
import com.limelight.binding.crypto.AndroidCryptoProvider;
import com.limelight.binding.video.CrashListener;
import com.limelight.binding.video.MediaCodecDecoderRenderer;
import com.limelight.binding.video.MediaCodecHelper;
import com.limelight.binding.video.PerfOverlayListener;
import com.limelight.nvstream.NvConnection;
import com.limelight.nvstream.NvConnectionListener;
import com.limelight.nvstream.StreamConfiguration;
import com.limelight.nvstream.http.ComputerDetails;
import com.limelight.nvstream.http.NvApp;
import com.limelight.nvstream.http.NvHTTP;
import com.limelight.nvstream.jni.MoonBridge;
import com.limelight.preferences.PreferenceConfiguration;

/* JADX INFO: loaded from: classes12.dex */
public class MoonlightSession implements NvConnectionListener, PerfOverlayListener, CrashListener {
    private final Activity act;
    private AndroidAudioRenderer audio;
    private NvConnection conn;
    private MediaCodecDecoderRenderer decoder;
    private final Events ev;
    private WifiManager.WifiLock highPerfLock;
    private WifiManager.WifiLock lowLatLock;
    private volatile boolean stopped;
    private String lastMessage = "";
    private String host = "";
    private volatile boolean keepRun = false;

    public interface Events {
        void onEnded(int i, String str);

        void onStarted();

        void onStatus(String str);
    }

    public MoonlightSession(Activity act, Events ev) {
        this.act = act;
        this.ev = ev;
    }

    public void start(String host, NvApp app, MoonlightStore st, Surface surface) {
        this.host = host;
        MediaCodecHelper.initialize(this.act, "");
        MediaCodecHelper.initialize(this.act, "");
        PreferenceConfiguration prefs = PreferenceConfiguration.readPreferences(this.act);
        prefs.width = st.width();
        prefs.height = st.height();
        prefs.fps = st.fps();
        prefs.bitrate = st.effectiveBitrateKbps();
        prefs.enableHdr = false;
        prefs.enablePerfOverlay = false;
        acquireWifiLocks();
        float displayHz = displayRefreshHz();
        this.decoder = new MediaCodecDecoderRenderer(this.act, prefs, this, 0, false, false, false, "", this);
        this.decoder.setRenderTarget(surface);
        this.audio = new AndroidAudioRenderer(this.act, false);
        int formats = this.decoder.isHevcSupported() ? 1 | 256 : 1;
        if (this.decoder.isAv1Supported()) {
            formats |= 4096;
        }
        StreamConfiguration config = new StreamConfiguration.Builder().setResolution(st.width(), st.height()).setLaunchRefreshRate(st.fps()).setRefreshRate(st.fps()).setVirtualDisplay(false).setResolutionScaleFactor(100).setApp(app).setEnableUltraLowLatency(false).setBitrate(st.effectiveBitrateKbps()).setEnableSops(true).enableLocalAudioPlayback(st.localAudio()).setMaxPacketSize(1392).setRemoteConfiguration(2).setSupportedVideoFormats(formats).setAttachedGamepadMask(0).setClientRefreshRateX100((int) (100.0f * displayHz)).setAudioConfiguration(MoonBridge.AUDIO_CONFIGURATION_STEREO).setColorSpace(this.decoder.getPreferredColorSpace()).setColorRange(this.decoder.getPreferredColorRange()).setPersistGamepadsAfterDisconnect(true).build();
        this.conn = new NvConnection(this.act.getApplicationContext(), new ComputerDetails.AddressTuple(host, NvHTTP.DEFAULT_HTTP_PORT), 0, st.uniqueId(), config, new AndroidCryptoProvider(this.act), st.cert(host));
        this.conn.start(this.audio, this.decoder, this);
    }

    private void startKeepAlive() {
        if (this.keepRun) {
            return;
        }
        this.keepRun = true;
        new Thread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightSession$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightSession.this.lambda$startKeepAlive$0();
            }
        }, "StormVR-VideoKeepAlive").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startKeepAlive$0() {
        long last = this.decoder != null ? this.decoder.getFramesReceivedCounter() : 0L;
        long lastChange = System.currentTimeMillis();
        long lastReq = 0;
        while (this.keepRun) {
            try {
                Thread.sleep(250L);
                if (this.decoder != null) {
                    long now = System.currentTimeMillis();
                    long cur = this.decoder.getFramesReceivedCounter();
                    if (cur != last) {
                        last = cur;
                        lastChange = now;
                    } else if (now - lastChange >= 1000 && now - lastReq >= 1000) {
                        lastReq = now;
                        MoonBridge.requestIdrFrame();
                    }
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    private void acquireWifiLocks() {
        try {
            WifiManager wm = (WifiManager) this.act.getApplicationContext().getSystemService("wifi");
            if (wm == null) {
                return;
            }
            if (this.highPerfLock == null) {
                this.highPerfLock = wm.createWifiLock(3, "StormVR Moonlight HighPerf");
                this.highPerfLock.setReferenceCounted(false);
            }
            if (!this.highPerfLock.isHeld()) {
                this.highPerfLock.acquire();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.lowLatLock == null) {
                    this.lowLatLock = wm.createWifiLock(4, "StormVR Moonlight LowLatency");
                    this.lowLatLock.setReferenceCounted(false);
                }
                if (!this.lowLatLock.isHeld()) {
                    this.lowLatLock.acquire();
                }
            }
        } catch (Throwable th) {
        }
    }

    private void releaseWifiLocks() {
        try {
            if (this.highPerfLock != null && this.highPerfLock.isHeld()) {
                this.highPerfLock.release();
            }
        } catch (Throwable th) {
        }
        try {
            if (this.lowLatLock == null || !this.lowLatLock.isHeld()) {
                return;
            }
            this.lowLatLock.release();
        } catch (Throwable th2) {
        }
    }

    private float displayRefreshHz() {
        try {
            float hz = this.act.getWindowManager().getDefaultDisplay().getRefreshRate();
            if (hz < 30.0f || hz > 240.0f) {
                return 60.0f;
            }
            return hz;
        } catch (Throwable th) {
            return 60.0f;
        }
    }

    public void stop() {
        releaseWifiLocks();
        this.keepRun = false;
        this.stopped = true;
        com.stormvr.app.PadRumble.stop(this.act);
        if (this.conn != null) {
            this.conn.stop();
            this.conn = null;
        }
    }

    public NvConnection connection() {
        return this.conn;
    }

    public void endSession(final MoonlightStore st, final Runnable done) {
        final String h = this.host;
        stop();
        new Thread(new Runnable() { // from class: com.stormvr.app.moonlight.MoonlightSession$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MoonlightSession.this.lambda$endSession$1(h, st, done);
            }
        }, "StormVR-MoonQuit").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$endSession$1(String h, MoonlightStore st, Runnable done) {
        try {
            new NvHTTP(new ComputerDetails.AddressTuple(h, NvHTTP.DEFAULT_HTTP_PORT), 0, st.uniqueId(), st.cert(h), new AndroidCryptoProvider(this.act)).quitApp();
        } catch (Throwable th) {
        }
        if (done != null) {
            this.act.runOnUiThread(done);
        }
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void stageStarting(String stage) {
        this.ev.onStatus("Iniciando: " + stage);
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void stageComplete(String stage) {
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public boolean stageFailed(String stage, int portFlags, int errorCode) {
        this.ev.onStatus("Falha em " + stage + " (código " + errorCode + ")");
        return false;
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void connectionStarted() {
        startKeepAlive();
        this.ev.onStarted();
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void connectionTerminated(int errorCode) {
        if (this.stopped) {
            return;
        }
        com.stormvr.app.PadRumble.stop(this.act);
        this.ev.onEnded(errorCode, this.lastMessage);
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void connectionStatusUpdate(int connectionStatus) {
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void displayMessage(String message) {
        this.lastMessage = message == null ? "" : message;
        this.ev.onStatus(this.lastMessage);
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void displayTransientMessage(String message) {
        this.ev.onStatus(message);
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void rumble(short controllerNumber, short lowFreqMotor, short highFreqMotor) {
        // O app só envia o controle 0.
        if (controllerNumber == 0 && !this.stopped) {
            com.stormvr.app.PadRumble.play(this.act, com.stormvr.app.GamepadMap.INSTANCE.getRumble(), lowFreqMotor, highFreqMotor, 0L);
        }
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void rumbleTriggers(short controllerNumber, short leftTrigger, short rightTrigger) {
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void setHdrMode(boolean enabled, byte[] hdrMetadata) {
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void setMotionEventState(short controllerNumber, byte motionType, short reportRateHz) {
    }

    @Override // com.limelight.nvstream.NvConnectionListener
    public void setControllerLED(short controllerNumber, byte r, byte g, byte b) {
    }

    @Override // com.limelight.binding.video.PerfOverlayListener
    public void onPerfUpdate(String text) {
    }

    @Override // com.limelight.binding.video.CrashListener
    public void notifyCrash(Exception e) {
        this.ev.onStatus("Falha no decodificador: " + e.getMessage());
    }
}
