package com.vungle.ads.internal.platform;

import android.content.Context;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.ironsource.C5047i4;
import com.ironsource.C5266r2;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import p000.AbstractC10379bz0;
import p000.AbstractC13386uQ1;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC7626li;
import p000.C11411iI1;

/* renamed from: com.vungle.ads.internal.platform.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6201e {
    /* renamed from: a */
    public static boolean m28217a() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = Build.FINGERPRINT;
        String str7 = "";
        if (str6 != null) {
            str = str6.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } else {
            str = "";
        }
        String str8 = Build.MODEL;
        if (str8 != null) {
            str2 = str8.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(str2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } else {
            str2 = "";
        }
        String str9 = Build.PRODUCT;
        if (str9 != null) {
            str3 = str9.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(str3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } else {
            str3 = "";
        }
        String str10 = Build.BRAND;
        if (str10 != null) {
            str4 = str10.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(str4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } else {
            str4 = "";
        }
        String str11 = Build.MANUFACTURER;
        if (str11 != null) {
            str5 = str11.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(str5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } else {
            str5 = "";
        }
        String str12 = Build.BOARD;
        if (str12 != null) {
            str7 = str12.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(str7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        }
        String[] strArr = Build.SUPPORTED_ABIS;
        AbstractC10379bz0.m10864p(strArr, "SUPPORTED_ABIS");
        String lowerCase = AbstractC7626li.m32268F0(strArr, null, null, null, null, 63).toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return AbstractC13814x12.m35631y0(str, "generic", false) || AbstractC13814x12.m35631y0(str, "emulator", false) || AbstractC13814x12.m35631y0(str2, "google_sdk", false) || AbstractC13814x12.m35631y0(str2, "emulator", false) || AbstractC13814x12.m35631y0(str3, "sdk", false) || AbstractC13814x12.m35631y0(str3, "vbox", false) || AbstractC13814x12.m35631y0(str4, "generic", false) || AbstractC13814x12.m35631y0(str5, "genymotion", false) || AbstractC13814x12.m35631y0(str7, "nox", false) || AbstractC13814x12.m35631y0(lowerCase, "x86", false);
    }

    /* renamed from: b */
    public static String m28219b(Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "context");
        if (Build.VERSION.SDK_INT < 28) {
            return "n/a";
        }
        try {
            m34972o = Settings.Global.getString(context.getContentResolver(), "private_dns_mode");
            if (m34972o == null) {
                m34972o = "opportunistic";
            }
            if (m34972o.equals("hostname")) {
                String string = Settings.Global.getString(context.getContentResolver(), "private_dns_specifier");
                if (string == null) {
                    string = "";
                }
                m34972o = "hostname(" + string + ')';
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = "unknown";
        }
        return (String) m34972o;
    }

    /* renamed from: c */
    public static int m28220c(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        Object systemService = context.getSystemService("sensor");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        return ((SensorManager) systemService).getSensorList(-1).size();
    }

    /* renamed from: d */
    public static boolean m28221d(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return Settings.canDrawOverlays(context);
    }

    /* renamed from: e */
    public static boolean m28222e(Context context) {
        Object m34972o;
        boolean m28218a;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                m28218a = false;
            } else {
                LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
                m28218a = m28218a(linkProperties != null ? linkProperties.getHttpProxy() : null);
            }
            m34972o = Boolean.valueOf(m28218a);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object obj = Boolean.FALSE;
        if (m34972o instanceof C11411iI1) {
            m34972o = obj;
        }
        return ((Boolean) m34972o).booleanValue();
    }

    /* renamed from: f */
    public static boolean m28223f(Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network[] allNetworks = connectivityManager.getAllNetworks();
            AbstractC10379bz0.m10864p(allNetworks, "cm.allNetworks");
            int length = allNetworks.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i < length) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(allNetworks[i]);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            m34972o = Boolean.valueOf(z);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object obj = Boolean.FALSE;
        if (m34972o instanceof C11411iI1) {
            m34972o = obj;
        }
        return ((Boolean) m34972o).booleanValue();
    }

    /* renamed from: a */
    public static boolean m28218a(ProxyInfo proxyInfo) {
        if (proxyInfo == null) {
            return false;
        }
        String host = proxyInfo.getHost();
        return (host != null && host.length() > 0 && proxyInfo.getPort() > 0) || (proxyInfo.getPacFileUrl() != null && !AbstractC10379bz0.m10859k(proxyInfo.getPacFileUrl(), Uri.EMPTY));
    }

    /* renamed from: a */
    public static String m28215a(Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                m34972o = "none";
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    m34972o = "unknown";
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (networkCapabilities.hasTransport(1)) {
                        sb.append(C5047i4.f35225b);
                    } else if (networkCapabilities.hasTransport(0)) {
                        sb.append(C5047i4.f35230g);
                    } else if (networkCapabilities.hasTransport(3)) {
                        sb.append(C5047i4.f35228e);
                    } else {
                        sb.append(C5266r2.f37146d);
                    }
                    if (networkCapabilities.hasTransport(4)) {
                        sb.append("+vpn");
                    }
                    if (connectivityManager.isActiveNetworkMetered()) {
                        sb.append("+metered");
                    }
                    m34972o = sb.toString();
                    AbstractC10379bz0.m10864p(m34972o, "StringBuilder().apply(builderAction).toString()");
                }
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return (String) (m34972o instanceof C11411iI1 ? "unknown" : m34972o);
    }

    /* renamed from: a */
    public static String m28216a(Throwable th) {
        boolean z;
        if (th == null) {
            return "none";
        }
        Iterator it = AbstractC13386uQ1.m34896m0(th, C6200d.f42379a).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((Throwable) it.next()) instanceof CertificateException) {
                z = true;
                break;
            }
        }
        boolean z2 = th instanceof SSLHandshakeException;
        if (z2 && z) {
            return "SSL_CERT_ERROR";
        }
        if (z2) {
            return "SSL_HANDSHAKE";
        }
        if (th instanceof SSLPeerUnverifiedException) {
            return "SSL_PEER_UNVERIFIED";
        }
        if (th instanceof SSLException) {
            return "SSL_ERROR";
        }
        if (th instanceof UnknownHostException) {
            return "DNS_FAILURE";
        }
        if (th instanceof ConnectException) {
            return "CONNECT_FAILURE";
        }
        if (th instanceof SocketTimeoutException) {
            return "TIMEOUT";
        }
        if (th instanceof SocketException) {
            SocketException socketException = (SocketException) th;
            String message = socketException.getMessage();
            if (message != null && AbstractC13814x12.m35631y0(message, "reset", true)) {
                return "CONNECTION_RESET";
            }
            String message2 = socketException.getMessage();
            if (message2 != null && AbstractC13814x12.m35631y0(message2, "abort", true)) {
                return "CONNECTION_ABORT";
            }
            String message3 = socketException.getMessage();
            return (message3 == null || !AbstractC13814x12.m35631y0(message3, "closed", true)) ? "SOCKET_ERROR" : "CONNECTION_CLOSED";
        }
        return th.getClass().getSimpleName();
    }
}
