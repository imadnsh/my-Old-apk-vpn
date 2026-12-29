package com.speedchecker.android.sdk.Public.Model;

import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class NetworkData {

    @JQ1("BSSID")
    public String BSSID;

    @JQ1("Capabilities")
    public String Capabilities;

    @JQ1("ConnectionTypeID")
    public Integer ConnectionTypeID;

    @JQ1("Frequency")
    public Integer Frequency;

    @JQ1("IsUserConnected")
    public boolean IsUserConnected;

    @JQ1("ProviderName")
    public String ProviderName;

    @JQ1("SSID")
    public String SSID;

    @JQ1("SignalStrength")
    public Integer SignalStrength;

    public NetworkData(boolean z) {
        this.IsUserConnected = z;
    }
}
