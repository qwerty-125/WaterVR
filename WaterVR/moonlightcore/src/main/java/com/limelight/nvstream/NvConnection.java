package com.limelight.nvstream;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.IpPrefix;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.RouteInfo;
import android.os.Build;
import com.limelight.LimeLog;
import com.limelight.nvstream.av.audio.AudioRenderer;
import com.limelight.nvstream.av.video.VideoDecoderRenderer;
import com.limelight.nvstream.http.ComputerDetails;
import com.limelight.nvstream.http.HostHttpResponseException;
import com.limelight.nvstream.http.LimelightCryptoProvider;
import com.limelight.nvstream.http.NvApp;
import com.limelight.nvstream.http.NvHTTP;
import com.limelight.nvstream.http.PairingManager;
import com.limelight.nvstream.jni.MoonBridge;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public class NvConnection {
    private static Semaphore connectionAllowed = new Semaphore(1);
    private final Context appContext;
    private ConnectionContext context = new ConnectionContext();
    private LimelightCryptoProvider cryptoProvider;
    private final boolean isMonkey;
    private String uniqueId;

    public NvConnection(Context appContext, ComputerDetails.AddressTuple host, int httpsPort, String uniqueId, StreamConfiguration config, LimelightCryptoProvider cryptoProvider, X509Certificate serverCert) {
        this.appContext = appContext;
        this.cryptoProvider = cryptoProvider;
        this.uniqueId = uniqueId;
        this.context.serverAddress = host;
        this.context.httpsPort = httpsPort;
        this.context.streamConfig = config;
        this.context.serverCert = serverCert;
        this.context.riKey = generateRiAesKey();
        this.context.riKeyId = generateRiKeyId();
        this.isMonkey = ActivityManager.isUserAMonkey();
    }

    private static SecretKey generateRiAesKey() {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(128);
            return keyGen.generateKey();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private static int generateRiKeyId() {
        return new SecureRandom().nextInt();
    }

    public void stop() {
        MoonBridge.interruptConnection();
        synchronized (MoonBridge.class) {
            MoonBridge.stopConnection();
            MoonBridge.cleanupBridge();
        }
        connectionAllowed.release();
    }

    private InetAddress resolveServerAddress() throws IOException {
        InetAddress[] addrs = InetAddress.getAllByName(this.context.serverAddress.address);
        for (InetAddress addr : addrs) {
            try {
                Socket s = new Socket();
                try {
                    s.setSoLinger(true, 0);
                    s.connect(new InetSocketAddress(addr, this.context.serverAddress.port), 1000);
                    s.close();
                    return addr;
                } catch (Throwable th) {
                    try {
                        s.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (addrs.length > 0) {
            return addrs[0];
        }
        throw new IOException("No addresses found for " + this.context.serverAddress);
    }

    private int detectServerConnectionType() {
        IpPrefix nat64Prefix;
        ConnectivityManager connMgr = (ConnectivityManager) this.appContext.getSystemService("connectivity");
        Network activeNetwork = connMgr.getActiveNetwork();
        if (activeNetwork != null) {
            NetworkCapabilities netCaps = connMgr.getNetworkCapabilities(activeNetwork);
            if (netCaps != null && (netCaps.hasTransport(4) || !netCaps.hasCapability(15) || netCaps.hasTransport(0))) {
                return 1;
            }
            LinkProperties linkProperties = connMgr.getLinkProperties(activeNetwork);
            if (linkProperties != null) {
                InetAddress serverAddress;
                try {
                    serverAddress = resolveServerAddress();
                } catch (IOException e) {
                    e.printStackTrace();
                    return 2;
                }
                if (Build.VERSION.SDK_INT >= 30 && (nat64Prefix = linkProperties.getNat64Prefix()) != null && nat64Prefix.contains(serverAddress)) {
                    return 1;
                }
                for (RouteInfo route : linkProperties.getRoutes()) {
                    if (Build.VERSION.SDK_INT < 33 || route.getType() == 1) {
                        if (!route.matches(serverAddress)) {
                            continue;
                        } else if (Build.VERSION.SDK_INT >= 29) {
                            if (!route.hasGateway()) {
                                return 0;
                            }
                        } else {
                            InetAddress gateway = route.getGateway();
                            if (gateway == null || gateway.isAnyLocalAddress()) {
                                return 0;
                            }
                        }
                    }
                }
            }
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean startApp() throws XmlPullParserException, IOException {
        NvHTTP h = new NvHTTP(this.context.serverAddress, this.context.httpsPort, this.uniqueId, this.context.serverCert, this.cryptoProvider);
        String serverInfo = h.getServerInfo(true);
        this.context.serverAppVersion = h.getServerVersion(serverInfo);
        if (this.context.serverAppVersion == null) {
            this.context.connListener.displayMessage("Server version malformed");
            return false;
        }
        ComputerDetails details = h.getComputerDetails(serverInfo);
        this.context.isNvidiaServerSoftware = details.nvidiaServer;
        this.context.serverGfeVersion = h.getGfeVersion(serverInfo);
        if (h.getPairState(serverInfo) != PairingManager.PairState.PAIRED) {
            this.context.connListener.displayMessage("Device not paired with computer");
            return false;
        }
        this.context.serverCodecModeSupport = (int) h.getServerCodecModeSupport(serverInfo);
        this.context.negotiatedHdr = (this.context.streamConfig.getSupportedVideoFormats() & MoonBridge.VIDEO_FORMAT_MASK_10BIT) != 0;
        if ((this.context.serverCodecModeSupport & 131584) == 0 && this.context.negotiatedHdr) {
            this.context.connListener.displayTransientMessage("Your PC GPU does not support streaming HDR. The stream will be SDR.");
            this.context.negotiatedHdr = false;
        }
        if ((this.context.streamConfig.getWidth() > 4096 || this.context.streamConfig.getHeight() > 4096) && (h.getServerCodecModeSupport(serverInfo) & 512) == 0 && this.context.isNvidiaServerSoftware) {
            this.context.connListener.displayMessage("Your host PC does not support streaming at resolutions above 4K.");
            return false;
        }
        if ((this.context.streamConfig.getWidth() > 4096 || this.context.streamConfig.getHeight() > 4096) && (this.context.streamConfig.getSupportedVideoFormats() & (-16)) == 0) {
            this.context.connListener.displayMessage("Your streaming device must support HEVC or AV1 to stream at resolutions above 4K.");
            return false;
        }
        if (this.context.streamConfig.getHeight() >= 2160 && !h.supports4K(serverInfo)) {
            this.context.connListener.displayTransientMessage("You must update GeForce Experience to stream in 4K. The stream will be 1080p.");
            this.context.negotiatedWidth = 1920;
            this.context.negotiatedHeight = 1080;
        } else {
            this.context.negotiatedWidth = this.context.streamConfig.getWidth();
            this.context.negotiatedHeight = this.context.streamConfig.getHeight();
        }
        if (this.context.streamConfig.getRemote() == 2) {
            this.context.negotiatedRemoteStreaming = detectServerConnectionType();
            this.context.negotiatedPacketSize = this.context.negotiatedRemoteStreaming == 1 ? 1024 : this.context.streamConfig.getMaxPacketSize();
        } else {
            this.context.negotiatedRemoteStreaming = this.context.streamConfig.getRemote();
            this.context.negotiatedPacketSize = this.context.streamConfig.getMaxPacketSize();
        }
        NvApp app = this.context.streamConfig.getApp();
        if (!this.context.streamConfig.getApp().isInitialized()) {
            LimeLog.info("Using deprecated app lookup method - Please specify an app ID in your StreamConfiguration instead");
            app = h.getAppByName(this.context.streamConfig.getApp().getAppName());
            if (app == null) {
                this.context.connListener.displayMessage("The app " + this.context.streamConfig.getApp().getAppName() + " is not in GFE app list");
                return false;
            }
        }
        if (h.getCurrentGame(serverInfo) != 0 || (h.getCurrentGameUUID(serverInfo) != null && !h.getCurrentGameUUID(serverInfo).isEmpty())) {
            try {
                if (h.getCurrentGame(serverInfo) != app.getAppId() && !Objects.equals(h.getCurrentGameUUID(serverInfo), app.getAppUUID())) {
                    if (Objects.equals(NvApp.REMOTE_INPUT_UUID, app.getAppUUID())) {
                        return launchNotRunningApp(h, this.context);
                    }
                    return quitAndLaunch(h, this.context);
                }
                if (!h.launchApp(this.context, "resume", app.getAppUUID(), app.getAppId(), this.context.negotiatedHdr)) {
                    this.context.connListener.displayMessage("Failed to resume existing session");
                    return false;
                }
                LimeLog.info("Resumed existing game session");
                return true;
            } catch (HostHttpResponseException e) {
                if (e.getErrorCode() == 470) {
                    this.context.connListener.displayMessage("This session wasn't started by this device, so it cannot be resumed. End streaming on the original device or the PC itself and try again. (Error code: " + e.getErrorCode() + ")");
                    return false;
                }
                if (e.getErrorCode() == 525) {
                    this.context.connListener.displayMessage("The application is minimized. Resume it on the PC manually or quit the session and start streaming again.");
                    return false;
                }
                throw e;
            }
        }
        return launchNotRunningApp(h, this.context);
    }

    protected boolean quitAndLaunch(NvHTTP h, ConnectionContext context) throws XmlPullParserException, IOException {
        try {
            if (!h.quitApp()) {
                context.connListener.displayMessage("Failed to quit previous session! You must quit it manually");
                return false;
            }
            return launchNotRunningApp(h, context);
        } catch (HostHttpResponseException e) {
            if (e.getErrorCode() == 599) {
                context.connListener.displayMessage("This session wasn't started by this device, so it cannot be quit. End streaming on the original device or the PC itself. (Error code: " + e.getErrorCode() + ")");
                return false;
            }
            throw e;
        }
    }

    private boolean launchNotRunningApp(NvHTTP h, ConnectionContext context) throws XmlPullParserException, IOException {
        if (!h.launchApp(context, "launch", context.streamConfig.getApp().getAppUUID(), context.streamConfig.getApp().getAppId(), context.negotiatedHdr)) {
            context.connListener.displayMessage("Failed to launch application");
            return false;
        }
        LimeLog.info("Launched new game session");
        return true;
    }

    public void start(final AudioRenderer audioRenderer, final VideoDecoderRenderer videoDecoderRenderer, final NvConnectionListener connectionListener) {
        new Thread(new Runnable() { // from class: com.limelight.nvstream.NvConnection.1
            /* JADX WARN: Code duplicated, block: B:17:0x007f  */
            /* JADX WARN: Code duplicated, block: B:18:0x0081  */
            /* JADX WARN: Code duplicated, block: B:76:0x0089 A[SYNTHETIC] */
            @Override // java.lang.Runnable
            public void run() {
                NvConnection.this.context.connListener = connectionListener;
                NvConnection.this.context.videoCapabilities = videoDecoderRenderer.getCapabilities();
                String appName = NvConnection.this.context.streamConfig.getApp().getAppName();
                NvConnection.this.context.connListener.stageStarting(appName);
                int tryCount = 0;
                do {
                    boolean retry = false;
                    try {
                        if (!NvConnection.this.startApp()) {
                            boolean retry2 = NvConnection.this.context.connListener.stageFailed(appName, 0, 0);
                            if (retry2) {
                                retry = retry2;
                            } else {
                                return;
                            }
                        }
                        NvConnection.this.context.connListener.stageComplete(appName);
                    } catch (HostHttpResponseException e) {
                        e.printStackTrace();
                        NvConnection.this.context.connListener.displayMessage(e.getMessage());
                        retry = NvConnection.this.context.connListener.stageFailed(appName, 0, e.getErrorCode());
                        if (!retry) {
                            return;
                        }
                    } catch (IOException | XmlPullParserException e) {
                        e.printStackTrace();
                        NvConnection.this.context.connListener.displayMessage(e.getMessage());
                        retry = NvConnection.this.context.connListener.stageFailed(appName, 3, tryCount < 2 ? 0 : -408);
                        if (!retry) {
                            return;
                        }
                    }
                    if (!retry) {
                        break;
                    }
                    tryCount++;
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e4) {
                        throw new RuntimeException(e4);
                    }
                } while (tryCount < 5);
                if (tryCount >= 5) {
                    NvConnection.this.context.connListener.stageFailed(appName, 0, -408);
                    return;
                }
                ByteBuffer ib = ByteBuffer.allocate(16);
                ib.putInt(NvConnection.this.context.riKeyId);
                try {
                    NvConnection.connectionAllowed.acquire();
                    synchronized (MoonBridge.class) {
                        MoonBridge.setupBridge(videoDecoderRenderer, audioRenderer, connectionListener);
                        int ret = MoonBridge.startConnection(NvConnection.this.context.serverAddress.address, NvConnection.this.context.serverAppVersion, NvConnection.this.context.serverGfeVersion, NvConnection.this.context.rtspSessionUrl, NvConnection.this.context.serverCodecModeSupport, NvConnection.this.context.negotiatedWidth, NvConnection.this.context.negotiatedHeight, NvConnection.this.context.streamConfig.getRefreshRate(), NvConnection.this.context.streamConfig.getBitrate(), NvConnection.this.context.negotiatedPacketSize, NvConnection.this.context.negotiatedRemoteStreaming, NvConnection.this.context.streamConfig.getAudioConfiguration().toInt(), NvConnection.this.context.streamConfig.getSupportedVideoFormats(), NvConnection.this.context.streamConfig.getClientRefreshRateX100(), NvConnection.this.context.riKey.getEncoded(), ib.array(), NvConnection.this.context.videoCapabilities, NvConnection.this.context.streamConfig.getColorSpace(), NvConnection.this.context.streamConfig.getColorRange());
                        if (ret != 0) {
                            NvConnection.connectionAllowed.release();
                        }
                    }
                } catch (InterruptedException e5) {
                    NvConnection.this.context.connListener.displayMessage(e5.getMessage());
                    NvConnection.this.context.connListener.stageFailed(appName, 0, 0);
                }
            }
        }).start();
    }

    public void sendExecServerCmd(int cmdId) {
        if (!this.isMonkey) {
            MoonBridge.sendExecServerCmd(cmdId);
        }
    }

    public void sendMouseMove(short deltaX, short deltaY) {
        if (!this.isMonkey) {
            MoonBridge.sendMouseMove(deltaX, deltaY);
        }
    }

    public void sendMousePosition(short x, short y, short referenceWidth, short referenceHeight) {
        if (!this.isMonkey) {
            MoonBridge.sendMousePosition(x, y, referenceWidth, referenceHeight);
        }
    }

    public void sendMouseMoveAsMousePosition(short deltaX, short deltaY, short referenceWidth, short referenceHeight) {
        if (!this.isMonkey) {
            MoonBridge.sendMouseMoveAsMousePosition(deltaX, deltaY, referenceWidth, referenceHeight);
        }
    }

    public void sendMouseButtonDown(byte mouseButton) {
        if (!this.isMonkey) {
            MoonBridge.sendMouseButton((byte) 7, mouseButton);
        }
    }

    public void sendMouseButtonUp(byte mouseButton) {
        if (!this.isMonkey) {
            MoonBridge.sendMouseButton((byte) 8, mouseButton);
        }
    }

    public void sendControllerInput(short controllerNumber, short activeGamepadMask, int buttonFlags, byte leftTrigger, byte rightTrigger, short leftStickX, short leftStickY, short rightStickX, short rightStickY) {
        if (!this.isMonkey) {
            MoonBridge.sendMultiControllerInput(controllerNumber, activeGamepadMask, buttonFlags, leftTrigger, rightTrigger, leftStickX, leftStickY, rightStickX, rightStickY);
        }
    }

    public void sendKeyboardInput(short keyMap, byte keyDirection, byte modifier, byte flags) {
        if (!this.isMonkey) {
            MoonBridge.sendKeyboardInput(keyMap, keyDirection, modifier, flags);
        }
    }

    public void sendMouseScroll(byte scrollClicks) {
        if (!this.isMonkey) {
            MoonBridge.sendMouseHighResScroll((short) (scrollClicks * 120));
        }
    }

    public void sendMouseHScroll(byte scrollClicks) {
        if (!this.isMonkey) {
            MoonBridge.sendMouseHighResHScroll((short) (scrollClicks * 120));
        }
    }

    public void sendMouseHighResScroll(short scrollAmount) {
        if (!this.isMonkey) {
            MoonBridge.sendMouseHighResScroll(scrollAmount);
        }
    }

    public void sendMouseHighResHScroll(short scrollAmount) {
        if (!this.isMonkey) {
            MoonBridge.sendMouseHighResHScroll(scrollAmount);
        }
    }

    public int sendTouchEvent(byte eventType, int pointerId, float x, float y, float pressureOrDistance, float contactAreaMajor, float contactAreaMinor, short rotation) {
        if (!this.isMonkey) {
            return MoonBridge.sendTouchEvent(eventType, pointerId, x, y, pressureOrDistance, contactAreaMajor, contactAreaMinor, rotation);
        }
        return MoonBridge.LI_ERR_UNSUPPORTED;
    }

    public int sendPenEvent(byte eventType, byte toolType, byte penButtons, float x, float y, float pressureOrDistance, float contactAreaMajor, float contactAreaMinor, short rotation, byte tilt) {
        if (!this.isMonkey) {
            return MoonBridge.sendPenEvent(eventType, toolType, penButtons, x, y, pressureOrDistance, contactAreaMajor, contactAreaMinor, rotation, tilt);
        }
        return MoonBridge.LI_ERR_UNSUPPORTED;
    }

    public int sendControllerArrivalEvent(byte controllerNumber, short activeGamepadMask, byte type, int supportedButtonFlags, short capabilities) {
        return MoonBridge.sendControllerArrivalEvent(controllerNumber, activeGamepadMask, type, supportedButtonFlags, capabilities);
    }

    public int sendControllerTouchEvent(byte controllerNumber, byte eventType, int pointerId, float x, float y, float pressure) {
        if (!this.isMonkey) {
            return MoonBridge.sendControllerTouchEvent(controllerNumber, eventType, pointerId, x, y, pressure);
        }
        return MoonBridge.LI_ERR_UNSUPPORTED;
    }

    public int sendControllerMotionEvent(byte controllerNumber, byte motionType, float x, float y, float z) {
        if (!this.isMonkey) {
            return MoonBridge.sendControllerMotionEvent(controllerNumber, motionType, x, y, z);
        }
        return MoonBridge.LI_ERR_UNSUPPORTED;
    }

    public void sendControllerBatteryEvent(byte controllerNumber, byte batteryState, byte batteryPercentage) {
        MoonBridge.sendControllerBatteryEvent(controllerNumber, batteryState, batteryPercentage);
    }

    public void sendUtf8Text(String text) {
        if (!this.isMonkey) {
            MoonBridge.sendUtf8Text(text);
        }
    }

    public static String findExternalAddressForMdns(String stunHostname, int stunPort) {
        return MoonBridge.findExternalAddressIP4(stunHostname, stunPort);
    }
}
