package com.limelight.nvstream.http;

import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ComputerDetails {
    public AddressTuple activeAddress;
    public int externalPort;
    public int httpsPort;
    public AddressTuple ipv6Address;
    public AddressTuple localAddress;
    public String macAddress;
    public AddressTuple manualAddress;
    public String name;
    public boolean nvidiaServer;
    public PairingManager.PairState pairState;
    public int permission;
    public String rawAppList;
    public AddressTuple remoteAddress;
    public int runningGameId;
    public String runningGameUUID;
    public X509Certificate serverCert;
    public List<String> serverCommands;
    public State state;
    public String uuid;
    public boolean vDisplayDriverReady;
    public boolean vDisplaySupported;

    public enum State {
        ONLINE,
        OFFLINE,
        UNKNOWN
    }

    public static class AddressTuple {
        public String address;
        public int port;

        public AddressTuple(String address, int port) {
            if (address == null) {
                throw new IllegalArgumentException("Address cannot be null");
            }
            if (port <= 0) {
                throw new IllegalArgumentException("Invalid port");
            }
            if (address.startsWith("[") && address.endsWith("]")) {
                address = address.substring(1, address.length() - 1);
            }
            this.address = address;
            this.port = port;
        }

        public int hashCode() {
            return Objects.hash(this.address, Integer.valueOf(this.port));
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof AddressTuple)) {
                return false;
            }
            AddressTuple that = (AddressTuple) obj;
            return this.address.equals(that.address) && this.port == that.port;
        }

        public String toString() {
            if (this.address.contains(":")) {
                return "[" + this.address + "]:" + this.port;
            }
            return this.address + ":" + this.port;
        }
    }

    public ComputerDetails() {
        this.permission = -1;
        this.vDisplaySupported = false;
        this.vDisplayDriverReady = false;
        this.state = State.UNKNOWN;
    }

    public ComputerDetails(ComputerDetails details) {
        this.permission = -1;
        this.vDisplaySupported = false;
        this.vDisplayDriverReady = false;
        update(details);
    }

    public int guessExternalPort() {
        if (this.externalPort != 0) {
            return this.externalPort;
        }
        if (this.remoteAddress != null) {
            return this.remoteAddress.port;
        }
        if (this.activeAddress != null) {
            return this.activeAddress.port;
        }
        if (this.ipv6Address != null) {
            return this.ipv6Address.port;
        }
        if (this.localAddress != null) {
            return this.localAddress.port;
        }
        return NvHTTP.DEFAULT_HTTP_PORT;
    }

    public void update(ComputerDetails details) {
        this.state = details.state;
        this.name = details.name;
        this.uuid = details.uuid;
        this.permission = details.permission;
        if (details.activeAddress != null) {
            this.activeAddress = details.activeAddress;
        }
        if (details.localAddress != null && !details.localAddress.address.startsWith("127.")) {
            this.localAddress = details.localAddress;
        }
        if (details.remoteAddress != null) {
            this.remoteAddress = details.remoteAddress;
        } else if (this.remoteAddress != null && details.externalPort != 0) {
            this.remoteAddress.port = details.externalPort;
        }
        if (details.manualAddress != null) {
            this.manualAddress = details.manualAddress;
        }
        if (details.ipv6Address != null) {
            this.ipv6Address = details.ipv6Address;
        }
        if (details.macAddress != null && !details.macAddress.equals("00:00:00:00:00:00")) {
            this.macAddress = details.macAddress;
        }
        if (details.serverCert != null) {
            this.serverCert = details.serverCert;
        }
        this.externalPort = details.externalPort;
        this.httpsPort = details.httpsPort;
        this.pairState = details.pairState;
        this.runningGameId = details.runningGameId;
        this.runningGameUUID = details.runningGameUUID;
        this.nvidiaServer = details.nvidiaServer;
        this.rawAppList = details.rawAppList;
        this.vDisplayDriverReady = details.vDisplayDriverReady;
        this.vDisplaySupported = details.vDisplaySupported;
        this.serverCommands = details.serverCommands;
    }

    public String toString() {
        String permissionsStr;
        if (this.permission < 0) {
            permissionsStr = "N/A\n";
        } else {
            permissionsStr = "0x" + Integer.toHexString(this.permission) + "\n - Controller Input: " + ((this.permission & 256) != 0) + "\n - Touch Input: " + ((this.permission & 512) != 0) + "\n - Pen Input: " + ((this.permission & 1024) != 0) + "\n - Mouse Input: " + ((this.permission & 2048) != 0) + "\n - Keyboard Input: " + ((this.permission & 4096) != 0) + "\n\n - Server Command: " + ((this.permission & 1048576) != 0) + "\n\n - List Apps: " + ((this.permission & 16777216) != 0) + "\n - View Streams: " + ((this.permission & 50331648) != 0) + "\n - Launch Apps: " + ((this.permission & 117440512) != 0) + "\n";
        }
        return "Name: " + this.name + "\nState: " + this.state + "\nActive Address: " + this.activeAddress + "\nUUID: " + this.uuid + "\n\nPermissions: " + permissionsStr + "\nLocal Address: " + this.localAddress + "\nRemote Address: " + this.remoteAddress + "\nIPv6 Address: " + this.ipv6Address + "\nManual Address: " + this.manualAddress + "\nMAC Address: " + this.macAddress + "\nPair State: " + this.pairState + "\nRunning Game ID: " + this.runningGameId + "\nRunning Game UUID: " + this.runningGameUUID + "\nHTTPS Port: " + this.httpsPort + "\n";
    }
}
