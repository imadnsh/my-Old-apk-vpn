package com.speedchecker.android.sdk.Public;

import android.content.Context;
import android.net.wifi.WifiInfo;
import p000.Sw2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SCWifiInfo {
    private String bssid;
    private int frequency;
    private int linkSpeed;
    private int rssi;
    private String ssid;

    public static SCWifiInfo create(Context context) {
        if (!Sw2.m6824I(context)) {
            return null;
        }
        SCWifiInfo sCWifiInfo = new SCWifiInfo();
        sCWifiInfo.bssid = Sw2.m6831P(context);
        WifiInfo m6826K = Sw2.m6826K(context);
        if (m6826K == null) {
            return sCWifiInfo;
        }
        sCWifiInfo.rssi = m6826K.getRssi();
        sCWifiInfo.ssid = m6826K.getSSID();
        sCWifiInfo.linkSpeed = m6826K.getLinkSpeed();
        sCWifiInfo.frequency = m6826K.getFrequency();
        return sCWifiInfo;
    }

    public String getBssid() {
        return this.bssid;
    }

    public int getFrequency() {
        return this.frequency;
    }

    public int getLinkSpeed() {
        return this.linkSpeed;
    }

    public int getRssi() {
        return this.rssi;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setBssid(String str) {
        this.bssid = str;
    }

    public void setFrequency(int i) {
        this.frequency = i;
    }

    public void setLinkSpeed(int i) {
        this.linkSpeed = i;
    }

    public void setRssi(int i) {
        this.rssi = i;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
