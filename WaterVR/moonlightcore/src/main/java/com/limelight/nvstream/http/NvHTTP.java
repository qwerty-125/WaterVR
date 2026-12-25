package com.limelight.nvstream.http;

import com.limelight.BuildConfig;
import com.limelight.LimeLog;
import com.limelight.nvstream.ConnectionContext;
import com.limelight.nvstream.jni.MoonBridge;
import com.limelight.utils.DeviceUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Stack;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.ConnectionPool;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
public class NvHTTP {
    private static final int DEFAULT_HTTPS_PORT = 47984;
    public static final int DEFAULT_HTTP_PORT = 47989;
    public static final int LONG_CONNECTION_TIMEOUT = 5000;
    public static final int READ_TIMEOUT = 7000;
    public static final int SHORT_CONNECTION_TIMEOUT = 3000;
    private HttpUrl baseUrlHttp;
    private X509TrustManager defaultTrustManager;
    private String deviceName = DeviceUtils.getModel();
    private OkHttpClient httpClientLongConnectNoReadTimeout;
    private OkHttpClient httpClientLongConnectTimeout;
    private OkHttpClient httpClientShortConnectTimeout;
    private int httpsPort;
    private X509KeyManager keyManager;
    private PairingManager pm;
    private X509Certificate serverCert;
    private X509TrustManager trustManager;
    private String uniqueId;
    private static boolean verbose = false;
    private static final char[] hexArray = "0123456789ABCDEF".toCharArray();

    void setServerCert(X509Certificate serverCert) {
        this.serverCert = serverCert;
    }

    private static X509TrustManager getDefaultTrustManager() {
        try {
            TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            tmf.init((KeyStore) null);
            for (TrustManager tm : tmf.getTrustManagers()) {
                if (tm instanceof X509TrustManager) {
                    return (X509TrustManager) tm;
                }
            }
            throw new IllegalStateException("No X509 trust manager found");
        } catch (KeyStoreException e) {
            throw new RuntimeException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void initializeHttpState(final LimelightCryptoProvider cryptoProvider) {
        this.keyManager = new X509KeyManager() { // from class: com.limelight.nvstream.http.NvHTTP.1
            @Override // javax.net.ssl.X509KeyManager
            public String chooseClientAlias(String[] keyTypes, Principal[] issuers, Socket socket) {
                return "Limelight-RSA";
            }

            @Override // javax.net.ssl.X509KeyManager
            public String chooseServerAlias(String keyType, Principal[] issuers, Socket socket) {
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public X509Certificate[] getCertificateChain(String alias) {
                return new X509Certificate[]{cryptoProvider.getClientCertificate()};
            }

            @Override // javax.net.ssl.X509KeyManager
            public String[] getClientAliases(String keyType, Principal[] issuers) {
                return null;
            }

            @Override // javax.net.ssl.X509KeyManager
            public PrivateKey getPrivateKey(String alias) {
                return cryptoProvider.getClientPrivateKey();
            }

            @Override // javax.net.ssl.X509KeyManager
            public String[] getServerAliases(String keyType, Principal[] issuers) {
                return null;
            }
        };
        this.defaultTrustManager = getDefaultTrustManager();
        this.trustManager = new X509TrustManager() { // from class: com.limelight.nvstream.http.NvHTTP.2
            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] certs, String authType) {
                throw new IllegalStateException("Should never be called");
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] certs, String authType) throws CertificateException {
                try {
                    NvHTTP.this.defaultTrustManager.checkServerTrusted(certs, authType);
                } catch (CertificateException e) {
                    if (certs.length == 1 && NvHTTP.this.serverCert != null) {
                        if (!certs[0].equals(NvHTTP.this.serverCert)) {
                            throw new CertificateException("Certificate mismatch");
                        }
                        return;
                    }
                    throw e;
                }
            }
        };
        HostnameVerifier hv = new HostnameVerifier() { // from class: com.limelight.nvstream.http.NvHTTP.3
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String hostname, SSLSession session) {
                try {
                    Certificate[] certificates = session.getPeerCertificates();
                    if (certificates.length == 1 && certificates[0].equals(NvHTTP.this.serverCert)) {
                        return true;
                    }
                } catch (SSLPeerUnverifiedException e) {
                    e.printStackTrace();
                }
                return HttpsURLConnection.getDefaultHostnameVerifier().verify(hostname, session);
            }
        };
        this.httpClientLongConnectTimeout = new OkHttpClient.Builder().connectionPool(new ConnectionPool(0, 1L, TimeUnit.MILLISECONDS)).hostnameVerifier(hv).readTimeout(7000L, TimeUnit.MILLISECONDS).connectTimeout(5000L, TimeUnit.MILLISECONDS).proxy(Proxy.NO_PROXY).build();
        this.httpClientShortConnectTimeout = this.httpClientLongConnectTimeout.newBuilder().connectTimeout(3000L, TimeUnit.MILLISECONDS).build();
        this.httpClientLongConnectNoReadTimeout = this.httpClientLongConnectTimeout.newBuilder().readTimeout(0L, TimeUnit.MILLISECONDS).build();
    }

    public HttpUrl getHttpsUrl(boolean likelyOnline) throws IOException {
        if (this.httpsPort == 0) {
            this.httpsPort = getHttpsPort(openHttpConnectionToString(likelyOnline ? this.httpClientLongConnectTimeout : this.httpClientShortConnectTimeout, this.baseUrlHttp, "serverinfo"));
        }
        return new HttpUrl.Builder().scheme("https").host(this.baseUrlHttp.host()).port(this.httpsPort).build();
    }

    public NvHTTP(ComputerDetails.AddressTuple address, int httpsPort, String uniqueId, X509Certificate serverCert, LimelightCryptoProvider cryptoProvider) throws IOException {
        this.uniqueId = uniqueId;
        this.serverCert = serverCert;
        initializeHttpState(cryptoProvider);
        this.httpsPort = httpsPort;
        try {
            String addressString = address.address;
            if (addressString.contains(":") && addressString.contains(".")) {
                InetAddress addr = InetAddress.getByName(addressString);
                if (addr instanceof Inet4Address) {
                    addressString = ((Inet4Address) addr).getHostAddress();
                }
            }
            this.baseUrlHttp = new HttpUrl.Builder().scheme("http").host(addressString).port(address.port).build();
            this.pm = new PairingManager(this, cryptoProvider);
        } catch (IllegalArgumentException e) {
            throw new IOException(e);
        }
    }

    static String getXmlString(Reader r, String tagname, boolean throwIfMissing) throws XmlPullParserException, IOException {
        XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
        factory.setNamespaceAware(true);
        XmlPullParser xpp = factory.newPullParser();
        xpp.setInput(r);
        Stack<String> currentTag = new Stack<>();
        for (int eventType = xpp.getEventType(); eventType != 1; eventType = xpp.next()) {
            switch (eventType) {
                case 2:
                    if (xpp.getName().equals("root")) {
                        verifyResponseStatus(xpp);
                    }
                    currentTag.push(xpp.getName());
                    break;
                case 3:
                    currentTag.pop();
                    break;
                case 4:
                    if (currentTag.peek().equals(tagname)) {
                        return xpp.getText();
                    }
                    break;
            }
        }
        if (throwIfMissing) {
            throw new XmlPullParserException("Missing mandatory field in host response: " + tagname);
        }
        return null;
    }

    static String getXmlString(String str, String tagname, boolean throwIfMissing) throws XmlPullParserException, IOException {
        return getXmlString(new StringReader(str), tagname, throwIfMissing);
    }

    static List<String> getXmlArray(Reader r, String tagname, boolean throwIfMissing) throws XmlPullParserException, IOException {
        XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
        factory.setNamespaceAware(true);
        XmlPullParser xpp = factory.newPullParser();
        xpp.setInput(r);
        Stack<String> currentTag = new Stack<>();
        List<String> array = new ArrayList<>();
        for (int eventType = xpp.getEventType(); eventType != 1; eventType = xpp.next()) {
            switch (eventType) {
                case 2:
                    currentTag.push(xpp.getName());
                    break;
                case 3:
                    currentTag.pop();
                    break;
                case 4:
                    if (currentTag.peek().equals(tagname)) {
                        array.add(xpp.getText());
                    }
                    break;
            }
        }
        if (throwIfMissing && array.isEmpty()) {
            throw new XmlPullParserException("Missing mandatory field in host response: " + tagname);
        }
        return array;
    }

    static List<String> getXmlArray(String str, String tagname, boolean throwIfMissing) throws XmlPullParserException, IOException {
        return getXmlArray(new StringReader(str), tagname, throwIfMissing);
    }

    private static void verifyResponseStatus(XmlPullParser xpp) throws HostHttpResponseException {
        int statusCode = (int) Long.parseLong(xpp.getAttributeValue("", "status_code"));
        if (statusCode != 200) {
            String statusMsg = xpp.getAttributeValue("", "status_message");
            if (statusCode == -1 && "Invalid".equals(statusMsg)) {
                statusCode = 418;
                statusMsg = "Missing audio capture device. Reinstall GeForce Experience.";
            }
            throw new HostHttpResponseException(statusCode, statusMsg);
        }
    }

    public String getServerInfo(boolean likelyOnline) throws XmlPullParserException, IOException {
        OkHttpClient client = likelyOnline ? this.httpClientLongConnectTimeout : this.httpClientShortConnectTimeout;
        if (this.serverCert != null) {
            try {
                try {
                    String resp = openHttpConnectionToString(client, getHttpsUrl(likelyOnline), "serverinfo");
                    getServerVersion(resp);
                    return resp;
                } catch (SSLHandshakeException e) {
                    if (e.getCause() instanceof CertificateException) {
                        throw new HostHttpResponseException(401, "Server certificate mismatch");
                    }
                    throw e;
                }
            } catch (HostHttpResponseException e2) {
                if (e2.getErrorCode() == 401) {
                    return openHttpConnectionToString(client, this.baseUrlHttp, "serverinfo");
                }
                throw e2;
            }
        }
        return openHttpConnectionToString(client, this.baseUrlHttp, "serverinfo");
    }

    private static ComputerDetails.AddressTuple makeTuple(String address, int port) {
        if (address == null) {
            return null;
        }
        return new ComputerDetails.AddressTuple(address, port);
    }

    public ComputerDetails getComputerDetails(String serverInfo) throws XmlPullParserException, IOException {
        ComputerDetails details = new ComputerDetails();
        details.name = getXmlString(serverInfo, "hostname", false);
        if (details.name == null || details.name.isEmpty()) {
            details.name = "UNKNOWN";
        }
        details.uuid = getXmlString(serverInfo, "uniqueid", true);
        String permStr = getXmlString(serverInfo, "Permission", false);
        if (permStr != null) {
            try {
                details.permission = Integer.parseInt(permStr);
            } catch (Exception e) {
                details.permission = -1;
            }
        }
        details.httpsPort = getHttpsPort(serverInfo);
        details.macAddress = getXmlString(serverInfo, "mac", false);
        details.localAddress = makeTuple(getXmlString(serverInfo, "LocalIP", false), this.baseUrlHttp.port());
        details.externalPort = getExternalPort(serverInfo);
        details.remoteAddress = makeTuple(getXmlString(serverInfo, "ExternalIP", false), details.externalPort);
        details.vDisplaySupported = getServerSupportsVDisplay(serverInfo);
        if (details.vDisplaySupported) {
            details.vDisplayDriverReady = getServerVDisplayDriverReady(serverInfo);
        }
        details.serverCommands = getServerCmds(serverInfo);
        details.pairState = getPairState(serverInfo);
        details.runningGameId = getCurrentGame(serverInfo);
        details.runningGameUUID = getCurrentGameUUID(serverInfo);
        details.nvidiaServer = getXmlString(serverInfo, "state", true).contains("MJOLNIR");
        details.state = ComputerDetails.State.ONLINE;
        return details;
    }

    public String getCurrentGameUUID(String serverInfo) throws XmlPullParserException, IOException {
        return getXmlString(serverInfo, "currentgameuuid", false);
    }

    public ComputerDetails getComputerDetails(boolean likelyOnline) throws XmlPullParserException, IOException {
        return getComputerDetails(getServerInfo(likelyOnline));
    }

    private OkHttpClient performAndroidTlsHack(OkHttpClient client) {
        try {
            SSLContext sc = SSLContext.getInstance("TLS");
            sc.init(new KeyManager[]{this.keyManager}, new TrustManager[]{this.trustManager}, new SecureRandom());
            return client.newBuilder().sslSocketFactory(sc.getSocketFactory(), this.trustManager).build();
        } catch (KeyManagementException | NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private HttpUrl getCompleteUrl(HttpUrl baseUrl, String path, String query) {
        return baseUrl.newBuilder().addPathSegments(path).query(query).addQueryParameter("devicename", this.deviceName).addQueryParameter("uniqueid", this.uniqueId).addQueryParameter("uuid", UUID.randomUUID().toString()).build();
    }

    private ResponseBody openHttpConnection(OkHttpClient client, HttpUrl baseUrl, String path, String query, RequestBody requestBody) throws IOException {
        HttpUrl completeUrl = getCompleteUrl(baseUrl, path, query);
        Request.Builder _builder = new Request.Builder().url(completeUrl);
        Request request = requestBody == null ? _builder.get().build() : _builder.post(requestBody).build();
        Response response = performAndroidTlsHack(client).newCall(request).execute();
        ResponseBody body = response.body();
        if (response.isSuccessful()) {
            return body;
        }
        if (body != null) {
            body.close();
        }
        if (response.code() == 404) {
            throw new FileNotFoundException(completeUrl.toString());
        }
        throw new HostHttpResponseException(response.code(), response.message());
    }

    private String openHttpConnectionToString(OkHttpClient client, HttpUrl baseUrl, String path) throws IOException {
        return openHttpConnectionToString(client, baseUrl, path, null, null);
    }

    private String openHttpConnectionToString(OkHttpClient client, HttpUrl baseUrl, String path, String query) throws IOException {
        return openHttpConnectionToString(client, baseUrl, path, query, null);
    }

    private String openHttpConnectionToString(OkHttpClient client, HttpUrl baseUrl, String path, String query, RequestBody requestBody) throws IOException {
        try {
            ResponseBody resp = openHttpConnection(client, baseUrl, path, query, requestBody);
            String respString = resp.string();
            resp.close();
            if (verbose && !path.equals("serverinfo")) {
                LimeLog.info(getCompleteUrl(baseUrl, path, query) + " -> " + respString);
            }
            return respString;
        } catch (IOException e) {
            if (verbose && !path.equals("serverinfo")) {
                LimeLog.warning(getCompleteUrl(baseUrl, path, query) + " -> " + e.getMessage());
                e.printStackTrace();
            }
            throw e;
        }
    }

    public String getServerVersion(String serverInfo) throws XmlPullParserException, IOException {
        return getXmlString(serverInfo, "appversion", true);
    }

    public boolean getServerSupportsVDisplay(String serverInfo) throws XmlPullParserException, IOException {
        String supportVdisplay = getXmlString(serverInfo, "VirtualDisplayCapable", false);
        if (supportVdisplay == null) {
            return false;
        }
        return supportVdisplay.equals("true");
    }

    public boolean getServerVDisplayDriverReady(String serverInfo) throws XmlPullParserException, IOException {
        String driverReady = getXmlString(serverInfo, "VirtualDisplayDriverReady", false);
        if (driverReady == null) {
            return false;
        }
        return driverReady.equals("true");
    }

    public List<String> getServerCmds(String serverInfo) throws XmlPullParserException, IOException {
        return getXmlArray(serverInfo, "ServerCommand", false);
    }

    public PairingManager.PairState getPairState() throws XmlPullParserException, IOException {
        return getPairState(getServerInfo(true));
    }

    public PairingManager.PairState getPairState(String serverInfo) throws XmlPullParserException, IOException {
        return getXmlString(serverInfo, "PairStatus", true).equals("1") ? PairingManager.PairState.PAIRED : PairingManager.PairState.NOT_PAIRED;
    }

    public long getMaxLumaPixelsH264(String serverInfo) throws XmlPullParserException, IOException {
        String str = getXmlString(serverInfo, "MaxLumaPixelsH264", false);
        if (str != null) {
            return Long.parseLong(str);
        }
        return 0L;
    }

    public long getMaxLumaPixelsHEVC(String serverInfo) throws XmlPullParserException, IOException {
        String str = getXmlString(serverInfo, "MaxLumaPixelsHEVC", false);
        if (str != null) {
            return Long.parseLong(str);
        }
        return 0L;
    }

    public long getServerCodecModeSupport(String serverInfo) throws XmlPullParserException, IOException {
        String str = getXmlString(serverInfo, "ServerCodecModeSupport", false);
        if (str != null) {
            return Long.parseLong(str);
        }
        return 0L;
    }

    public String getGpuType(String serverInfo) throws XmlPullParserException, IOException {
        return getXmlString(serverInfo, "gputype", false);
    }

    public String getGfeVersion(String serverInfo) throws XmlPullParserException, IOException {
        return getXmlString(serverInfo, "GfeVersion", false);
    }

    public boolean supports4K(String serverInfo) throws XmlPullParserException, IOException {
        String gfeVersionStr = getXmlString(serverInfo, "GfeVersion", false);
        return (gfeVersionStr == null || gfeVersionStr.startsWith("2.")) ? false : true;
    }

    public int getCurrentGame(String serverInfo) throws XmlPullParserException, IOException {
        if (getXmlString(serverInfo, "state", true).endsWith("_SERVER_BUSY")) {
            return Integer.parseInt(getXmlString(serverInfo, "currentgame", true));
        }
        return 0;
    }

    public int getHttpsPort(String serverInfo) {
        try {
            return Integer.parseInt(getXmlString(serverInfo, "HttpsPort", true));
        } catch (IOException e) {
            e.printStackTrace();
            return DEFAULT_HTTPS_PORT;
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
            return DEFAULT_HTTPS_PORT;
        }
    }

    public int getExternalPort(String serverInfo) {
        try {
            return Integer.parseInt(getXmlString(serverInfo, "ExternalPort", true));
        } catch (IOException e) {
            e.printStackTrace();
            return this.baseUrlHttp.port();
        } catch (XmlPullParserException e2) {
            return this.baseUrlHttp.port();
        }
    }

    public NvApp getAppById(int appId) throws XmlPullParserException, IOException {
        LinkedList<NvApp> appList = getAppList();
        for (NvApp appFromList : appList) {
            if (appFromList.getAppId() == appId) {
                return appFromList;
            }
        }
        return null;
    }

    public NvApp getAppByName(String appName) throws XmlPullParserException, IOException {
        LinkedList<NvApp> appList = getAppList();
        for (NvApp appFromList : appList) {
            if (appFromList.getAppName().equalsIgnoreCase(appName)) {
                return appFromList;
            }
        }
        return null;
    }

    public PairingManager getPairingManager() {
        return this.pm;
    }

    public static LinkedList<NvApp> getAppListByReader(Reader r) throws XmlPullParserException, IOException {
        XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
        factory.setNamespaceAware(true);
        XmlPullParser xpp = factory.newPullParser();
        xpp.setInput(r);
        LinkedList<NvApp> appList = new LinkedList<>();
        Stack<String> currentTag = new Stack<>();
        boolean rootTerminated = false;
        for (int eventType = xpp.getEventType(); eventType != 1; eventType = xpp.next()) {
            switch (eventType) {
                case 2:
                    if (xpp.getName().equals("root")) {
                        verifyResponseStatus(xpp);
                    }
                    currentTag.push(xpp.getName());
                    if (xpp.getName().equals("App")) {
                        appList.addLast(new NvApp());
                    }
                    break;
                case 3:
                    currentTag.pop();
                    if (xpp.getName().equals("root")) {
                        rootTerminated = true;
                    }
                    break;
                case 4:
                    NvApp app = appList.getLast();
                    if (currentTag.peek().equals("AppTitle")) {
                        app.setAppName(xpp.getText());
                    } else if (currentTag.peek().equals("UUID")) {
                        app.setAppUUID(xpp.getText());
                    } else if (currentTag.peek().equals("IDX")) {
                        app.setAppIndex(Integer.parseInt(xpp.getText()));
                    } else if (currentTag.peek().equals("ID")) {
                        app.setAppId(xpp.getText());
                    } else if (currentTag.peek().equals("IsHdrSupported")) {
                        app.setHdrSupported(xpp.getText().equals("1"));
                    }
                    break;
            }
        }
        if (!rootTerminated) {
            throw new XmlPullParserException("Malformed XML: Root tag was not terminated");
        }
        ListIterator<NvApp> i = appList.listIterator();
        while (i.hasNext()) {
            NvApp app2 = i.next();
            if (!app2.isInitialized()) {
                LimeLog.warning("GFE returned incomplete app: " + app2.getAppId() + " " + app2.getAppName());
                i.remove();
            }
        }
        return appList;
    }

    public String getAppListRaw() throws IOException {
        return openHttpConnectionToString(this.httpClientLongConnectTimeout, getHttpsUrl(true), "applist");
    }

    public LinkedList<NvApp> getAppList() throws XmlPullParserException, IOException {
        if (verbose) {
            return getAppListByReader(new StringReader(getAppListRaw()));
        }
        ResponseBody resp = openHttpConnection(this.httpClientLongConnectTimeout, getHttpsUrl(true), "applist", null, null);
        try {
            LinkedList<NvApp> appListByReader = getAppListByReader(new InputStreamReader(resp.byteStream()));
            if (resp != null) {
                resp.close();
            }
            return appListByReader;
        } catch (Throwable th) {
            if (resp != null) {
                try {
                    resp.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    String executePairingCommand(String additionalArguments, boolean enableReadTimeout) throws IOException {
        return openHttpConnectionToString(enableReadTimeout ? this.httpClientLongConnectTimeout : this.httpClientLongConnectNoReadTimeout, this.baseUrlHttp, "pair", "updateState=1&" + additionalArguments);
    }

    String executePairingChallenge() throws IOException {
        return openHttpConnectionToString(this.httpClientLongConnectTimeout, getHttpsUrl(true), "pair", "updateState=1&phrase=pairchallenge");
    }

    public void unpair() throws IOException {
        openHttpConnectionToString(this.httpClientLongConnectTimeout, this.baseUrlHttp, "unpair");
    }

    public InputStream getBoxArt(NvApp app) throws IOException {
        ResponseBody resp = openHttpConnection(this.httpClientLongConnectTimeout, getHttpsUrl(true), "appasset", "appid=" + app.getAppId() + "&AssetType=2&AssetIdx=0", null);
        return resp.byteStream();
    }

    public int getServerMajorVersion(String serverInfo) throws XmlPullParserException, IOException {
        return getServerAppVersionQuad(serverInfo)[0];
    }

    public int[] getServerAppVersionQuad(String serverInfo) throws XmlPullParserException, IOException {
        String serverVersion = getServerVersion(serverInfo);
        if (serverVersion == null) {
            throw new IllegalArgumentException("Missing server version field");
        }
        String[] serverVersionSplit = serverVersion.split("\\.");
        if (serverVersionSplit.length != 4) {
            throw new IllegalArgumentException("Malformed server version field: " + serverVersion);
        }
        int[] ret = new int[serverVersionSplit.length];
        for (int i = 0; i < ret.length; i++) {
            ret[i] = Integer.parseInt(serverVersionSplit[i]);
        }
        return ret;
    }

    private static String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 255;
            hexChars[j * 2] = hexArray[v >>> 4];
            hexChars[(j * 2) + 1] = hexArray[v & 15];
        }
        return new String(hexChars);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.StringBuilder] */
    public boolean launchApp(ConnectionContext connectionContext, String str, String str2, int i, boolean z) throws XmlPullParserException, IOException {
        float launchRefreshRate = (!connectionContext.isNvidiaServerSoftware || connectionContext.streamConfig.getLaunchRefreshRate() <= 60) ? connectionContext.streamConfig.getLaunchRefreshRate() : 0.0f;
        int i2 = (int) launchRefreshRate;
        if (i2 != launchRefreshRate) {
            i2 = (int) (1000.0f * launchRefreshRate);
        }
        boolean sops = connectionContext.streamConfig.getSops();
        Object r6 = sops;
        if (connectionContext.isNvidiaServerSoftware) {
            r6 = sops;
            if (connectionContext.negotiatedWidth * connectionContext.negotiatedHeight > 921600) {
                r6 = sops;
                if (connectionContext.negotiatedWidth * connectionContext.negotiatedHeight != 2073600) {
                    r6 = sops;
                    if (connectionContext.negotiatedWidth * connectionContext.negotiatedHeight != 8294400) {
                        LimeLog.info("Disabling SOPS due to non-standard resolution: " + connectionContext.negotiatedWidth + "x" + connectionContext.negotiatedHeight);
                        r6 = 0;
                    }
                }
            }
        }
        String strOpenHttpConnectionToString = openHttpConnectionToString(this.httpClientLongConnectNoReadTimeout, getHttpsUrl(true), str, "appid=" + i + (str2 == null ? "" : "&appuuid=" + str2) + "&mode=" + connectionContext.negotiatedWidth + "x" + connectionContext.negotiatedHeight + "x" + i2 + "&scaleFactor=" + connectionContext.streamConfig.getResolutionScaleFactor() + "&additionalStates=1&sops=" + r6 + "&rikey=" + bytesToHex(connectionContext.riKey.getEncoded()) + "&rikeyid=" + connectionContext.riKeyId + (z ? "&hdrMode=1&clientHdrCapVersion=0&clientHdrCapSupportedFlagsInUint32=0&clientHdrCapMetaDataId=NV_STATIC_METADATA_TYPE_1&clientHdrCapDisplayData=0x0x0x0x0x0x0x0x0x0x0" : "") + "&virtualDisplay=" + (connectionContext.streamConfig.getVirtualDisplay() ? 1 : 0) + "&localAudioPlayMode=" + (connectionContext.streamConfig.getPlayLocalAudio() ? 1 : 0) + "&surroundAudioInfo=" + connectionContext.streamConfig.getAudioConfiguration().getSurroundAudioInfo() + "&remoteControllersBitmap=" + connectionContext.streamConfig.getAttachedGamepadMask() + "&gcmap=" + connectionContext.streamConfig.getAttachedGamepadMask() + "&gcpersist=" + (connectionContext.streamConfig.getPersistGamepadsAfterDisconnect() ? 1 : 0) + MoonBridge.getLaunchUrlQueryParameters());
        if ((!str.equals("launch") || getXmlString(strOpenHttpConnectionToString, "gamesession", true).equals("0")) && (!str.equals("resume") || getXmlString(strOpenHttpConnectionToString, "resume", true).equals("0"))) {
            return false;
        }
        connectionContext.rtspSessionUrl = getXmlString(strOpenHttpConnectionToString, "sessionUrl0", false);
        return true;
    }

    public boolean quitApp() throws XmlPullParserException, IOException {
        String xmlStr = openHttpConnectionToString(this.httpClientLongConnectNoReadTimeout, getHttpsUrl(true), "cancel");
        if (getXmlString(xmlStr, "cancel", true).equals("0")) {
            return false;
        }
        if (getCurrentGame(getServerInfo(true)) == 0) {
            return true;
        }
        throw new HostHttpResponseException(599, "");
    }

    public String getClipboard() throws IOException {
        return openHttpConnectionToString(this.httpClientLongConnectTimeout, getHttpsUrl(true), "actions/clipboard", "type=text");
    }

    public Boolean sendClipboard(String content) throws IOException {
        String resp = openHttpConnectionToString(this.httpClientLongConnectTimeout, getHttpsUrl(true), "actions/clipboard", "type=text", RequestBody.create(content, MediaType.parse("text/plain")));
        if (resp.isEmpty()) {
            return true;
        }
        return false;
    }
}
