package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5047i4;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: dv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10696dv2 {
    /* renamed from: a */
    public static Integer m28943a(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b);
        C11707k62 c11707k62 = new C11707k62(7);
        context.registerReceiver(c11707k62, new IntentFilter("android.net.wifi.SCAN_RESULTS"), 2);
        wifiManager.startScan();
        Sw2.m6848m(1000L);
        try {
            context.unregisterReceiver(c11707k62);
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        HashMap hashMap = new HashMap();
        try {
            for (ScanResult scanResult : wifiManager.getScanResults()) {
                hashMap.put(scanResult.BSSID, scanResult);
            }
            String m8421d = Y51.m8421d(wifiManager.getConnectionInfo().getBSSID());
            if (!hashMap.containsKey(m8421d)) {
                return null;
            }
            ScanResult scanResult2 = (ScanResult) hashMap.get(m8421d);
            hashMap.remove(m8421d);
            return Integer.valueOf(Y51.m8420c(scanResult2));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m28944b(Context context, JSONObject jSONObject) {
        int wifiStandard;
        if (Sw2.m6824I(context)) {
            try {
                WifiInfo m6826K = Sw2.m6826K(context);
                if (m6826K != null) {
                    jSONObject.put("WifiRSSI", m6826K.getRssi() + "");
                    if (Build.VERSION.SDK_INT >= 30) {
                        wifiStandard = m6826K.getWifiStandard();
                        jSONObject.put("WifiStandard", wifiStandard);
                    }
                    jSONObject.put("WifiLinkSpeed", m6826K.getLinkSpeed());
                    jSONObject.put("BSSID", Rx2.m6525b(context));
                    jSONObject.put("SSID", Sw2.m6842g(Y51.m8421d(m6826K.getSSID())));
                    int frequency = m6826K.getFrequency();
                    jSONObject.put("WifiFrequency", frequency);
                    String str = null;
                    Integer valueOf = (frequency < 2412 || frequency > 2484) ? (frequency < 5180 || frequency > 5825) ? null : Integer.valueOf((frequency - 5000) / 5) : Integer.valueOf((frequency - 2407) / 5);
                    if (valueOf != null) {
                        jSONObject.put("WifiChannelNr", valueOf);
                    }
                    String valueOf2 = String.valueOf(frequency);
                    if (valueOf2.startsWith(CommonGetHeaderBiddingToken.HB_TOKEN_VERSION)) {
                        str = "2.4GHz";
                    } else if (valueOf2.startsWith("36")) {
                        str = "3.6GHz";
                    } else if (valueOf2.startsWith("5")) {
                        str = "5GHz";
                    } else if (valueOf2.startsWith("6")) {
                        str = "6GHz";
                    }
                    if (str != null) {
                        jSONObject.put("WifiBand", str);
                    }
                    Integer m28943a = m28943a(context);
                    if (m28943a != null) {
                        jSONObject.put("WifiBW", m28943a);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static final void m28945c(ReactApplicationContext reactApplicationContext, C11197gz2 c11197gz2, Promise promise, WritableMap writableMap, String str, String str2, boolean z) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC6490eM.m29045N(reactApplicationContext).execute(new RunnableC8383wg(c11197gz2, z, promise, str, str2, writableMap));
    }
}
