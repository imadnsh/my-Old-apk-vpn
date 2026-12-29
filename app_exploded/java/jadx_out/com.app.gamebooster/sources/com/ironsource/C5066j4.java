package com.ironsource;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* renamed from: com.ironsource.j4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5066j4 {

    /* renamed from: a */
    public static final String f35300a = "NETWORK_TYPE_WIFI";

    /* renamed from: b */
    public static final String f35301b = "NETWORK_TYPE_VPN";

    /* renamed from: c */
    public static final String f35302c = "NETWORK_TYPE_ETHERNET";

    /* renamed from: d */
    public static final String f35303d = "NETWORK_TYPE_UNKNOWN";

    /* renamed from: e */
    public static final String f35304e = "notReachable";

    /* renamed from: f */
    public static final String f35305f = "PHONE_TYPE_NONE";

    /* renamed from: g */
    public static final String f35306g = "NETWORK_TYPE_GPRS";

    /* renamed from: h */
    public static final String f35307h = "NETWORK_TYPE_EDGE";

    /* renamed from: i */
    public static final String f35308i = "NETWORK_TYPE_UMTS";

    /* renamed from: j */
    public static final String f35309j = "NETWORK_TYPE_CDMA";

    /* renamed from: k */
    public static final String f35310k = "NETWORK_TYPE_EVDO_0";

    /* renamed from: l */
    public static final String f35311l = "NETWORK_TYPE_EVDO_A";

    /* renamed from: m */
    public static final String f35312m = "NETWORK_TYPE_1xRTT";

    /* renamed from: n */
    public static final String f35313n = "NETWORK_TYPE_HSDPA";

    /* renamed from: o */
    public static final String f35314o = "NETWORK_TYPE_HSUPA";

    /* renamed from: p */
    public static final String f35315p = "NETWORK_TYPE_HSPA";

    /* renamed from: q */
    public static final String f35316q = "NETWORK_TYPE_IDEN";

    /* renamed from: r */
    public static final String f35317r = "NETWORK_TYPE_EVDO_B";

    /* renamed from: s */
    public static final String f35318s = "NETWORK_TYPE_LTE";

    /* renamed from: t */
    public static final String f35319t = "NETWORK_TYPE_EHRPD";

    /* renamed from: u */
    public static final String f35320u = "NETWORK_TYPE_HSPAP";

    /* renamed from: v */
    public static final String f35321v = "NETWORK_TYPE_GSM";

    /* renamed from: w */
    public static final String f35322w = "NETWORK_TYPE_TD_SCDMA";

    /* renamed from: x */
    public static final String f35323x = "NETWORK_TYPE_IWLAN";

    /* renamed from: y */
    public static final String f35324y = "NETWORK_TYPE_LTE_CA";

    /* renamed from: z */
    public static final String f35325z = "NETWORK_TYPE_NR";

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static String m22082a(Network network, Context context) {
        if (context == null) {
            return "none";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (network != null && connectivityManager != null) {
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                return networkCapabilities == null ? m22086c(context) : networkCapabilities.hasTransport(1) ? C5047i4.f35225b : networkCapabilities.hasTransport(0) ? C5047i4.f35224a : m22086c(context);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
        return "none";
    }

    /* renamed from: b */
    public static String m22084b(Context context) {
        return m22082a(m22079a(context), context);
    }

    /* renamed from: c */
    private static String m22086c(Context context) {
        String m21992a = C5047i4.m21992a(context);
        return TextUtils.isEmpty(m21992a) ? "none" : m21992a;
    }

    /* renamed from: d */
    public static String m22087d(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            Network m22080a = m22080a(connectivityManager);
            if (m22080a == null) {
                return f35304e;
            }
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(m22080a);
                if (networkCapabilities == null) {
                    return f35303d;
                }
                if (networkCapabilities.hasTransport(1)) {
                    return f35300a;
                }
                if (networkCapabilities.hasTransport(0) && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                    return m22081a(activeNetworkInfo.getSubtype());
                }
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                IronLog.INTERNAL.error("Error getting network capabilities: " + th);
            }
        }
        return f35303d;
    }

    /* renamed from: e */
    public static boolean m22088e(Context context) {
        return m22085b(context, m22079a(context)).equals("vpn");
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    private static String m22085b(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (network != null && context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
                    if (networkCapabilities.hasTransport(1)) {
                        return C5047i4.f35225b;
                    }
                    if (networkCapabilities.hasTransport(0)) {
                        return C5047i4.f35230g;
                    }
                    if (networkCapabilities.hasTransport(4)) {
                        return "vpn";
                    }
                    if (networkCapabilities.hasTransport(3)) {
                        return C5047i4.f35228e;
                    }
                    if (networkCapabilities.hasTransport(5)) {
                        return C5047i4.f35231h;
                    }
                    if (networkCapabilities.hasTransport(6)) {
                        return C5047i4.f35232i;
                    }
                    if (networkCapabilities.hasTransport(2)) {
                        return C5047i4.f35227d;
                    }
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
        return "";
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static Network m22079a(Context context) {
        if (context == null) {
            return null;
        }
        return m22080a((ConnectivityManager) context.getSystemService("connectivity"));
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static JSONObject m22083a(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return IronSourceNetworkBridge.jsonObjectInit();
        }
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        if (network != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
                    jsonObjectInit.put("networkCapabilities", networkCapabilities.toString());
                    jsonObjectInit.put("downloadSpeed", networkCapabilities.getLinkDownstreamBandwidthKbps());
                    jsonObjectInit.put("uploadSpeed", networkCapabilities.getLinkUpstreamBandwidthKbps());
                    jsonObjectInit.put(C5126m4.j.f36070v, m22088e(context));
                    return jsonObjectInit;
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
        return jsonObjectInit;
    }

    /* renamed from: a */
    private static String m22081a(int i) {
        switch (i) {
            case 0:
                return f35305f;
            case 1:
                return f35306g;
            case 2:
                return f35307h;
            case 3:
                return f35308i;
            case 4:
                return f35309j;
            case 5:
                return f35310k;
            case 6:
                return f35311l;
            case 7:
                return f35312m;
            case 8:
                return f35313n;
            case 9:
                return f35314o;
            case 10:
                return f35315p;
            case 11:
                return f35316q;
            case 12:
                return f35317r;
            case 13:
                return f35318s;
            case 14:
                return f35319t;
            case 15:
                return f35320u;
            case 16:
                return f35321v;
            case 17:
                return f35322w;
            case 18:
                return f35323x;
            case 19:
                return f35324y;
            case 20:
                return f35325z;
            default:
                return f35303d;
        }
    }

    /* renamed from: a */
    private static Network m22080a(ConnectivityManager connectivityManager) {
        try {
            return connectivityManager.getActiveNetwork();
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            return null;
        }
    }
}
