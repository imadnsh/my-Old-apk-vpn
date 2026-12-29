package com.speedchecker.android.sdk.Public.Model;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5047i4;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p000.C10381bz2;
import p000.JQ1;
import p000.Sw2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Location {
    public static final int WIFI_TYPE_ID = 17;

    @JQ1("Accuracy")
    public Double Accuracy;

    @JQ1("AvailableNetworks")
    public List<NetworkData> AvailableNetworks;

    @JQ1("LanguageCode")
    public String LanguageCode;

    @JQ1("Latitude")
    public Double Latitude;

    @JQ1("Longitude")
    public Double Longitude;

    @JQ1(AndroidInitializeBoldSDK.MSG_NETWORK)
    public NetworkData Network;

    public Location(Context context) {
        NetworkInfo activeNetworkInfo;
        this.LanguageCode = Locale.getDefault().getLanguage();
        WifiInfo m6826K = Sw2.m6826K(context);
        this.AvailableNetworks = GetAllWifiNetworkData(m6826K.getBSSID(), context);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            this.Network = GetMobileNetworkData(context);
        } else if (type != 1) {
            this.Network = null;
        } else {
            this.Network = GetConnectedWifiNetworkData(m6826K, this.AvailableNetworks);
        }
    }

    private List<NetworkData> GetAllWifiNetworkData(String str, Context context) {
        List<ScanResult> scanResults;
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b);
            if (wifiManager == null || (scanResults = wifiManager.getScanResults()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (ScanResult scanResult : scanResults) {
                NetworkData networkData = new NetworkData(scanResult.BSSID.equals(str));
                networkData.ConnectionTypeID = 17;
                networkData.Frequency = Integer.valueOf(scanResult.frequency);
                networkData.Capabilities = scanResult.capabilities;
                networkData.SignalStrength = Integer.valueOf(scanResult.level);
                networkData.SSID = scanResult.SSID;
                networkData.BSSID = scanResult.BSSID;
                arrayList.add(networkData);
            }
            return arrayList;
        } catch (SecurityException e) {
            EDebug.m27041l(e, "GetAllWifiNetworkData");
            return null;
        }
    }

    private NetworkData GetConnectedWifiNetworkData(WifiInfo wifiInfo, List<NetworkData> list) {
        if (wifiInfo == null) {
            return null;
        }
        if (list != null && list.size() != 0) {
            for (NetworkData networkData : list) {
                if (networkData.BSSID.equals(wifiInfo.getBSSID())) {
                    return networkData;
                }
            }
            return null;
        }
        NetworkData networkData2 = new NetworkData(true);
        networkData2.ConnectionTypeID = 17;
        networkData2.Capabilities = "";
        networkData2.SignalStrength = Integer.valueOf(wifiInfo.getRssi());
        networkData2.SSID = wifiInfo.getSSID();
        networkData2.BSSID = wifiInfo.getBSSID();
        networkData2.Frequency = Integer.valueOf(wifiInfo.getFrequency());
        return networkData2;
    }

    private NetworkData GetMobileNetworkData(Context context) {
        C10381bz2.m10882t().getClass();
        TelephonyManager m10876A = C10381bz2.m10876A(context);
        if (m10876A == null) {
            return null;
        }
        NetworkData networkData = new NetworkData(true);
        try {
            try {
                networkData.ConnectionTypeID = Integer.valueOf(m10876A.getNetworkType() + 1);
            } catch (Exception unused) {
                networkData.ConnectionTypeID = Sw2.m6827L(context, m10876A);
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        networkData.ProviderName = m10876A.getNetworkOperatorName();
        return networkData;
    }

    public Location(Context context, double d, double d2, Float f) {
        NetworkInfo activeNetworkInfo;
        if (d != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || f.floatValue() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.Latitude = Double.valueOf(d);
            this.Longitude = Double.valueOf(d2);
            this.Accuracy = Double.valueOf(f.floatValue());
        }
        this.LanguageCode = Locale.getDefault().getLanguage();
        WifiInfo m6826K = Sw2.m6826K(context);
        this.AvailableNetworks = GetAllWifiNetworkData(m6826K.getBSSID(), context);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            this.Network = GetMobileNetworkData(context);
        } else if (type != 1) {
            this.Network = null;
        } else {
            this.Network = GetConnectedWifiNetworkData(m6826K, this.AvailableNetworks);
        }
    }
}
