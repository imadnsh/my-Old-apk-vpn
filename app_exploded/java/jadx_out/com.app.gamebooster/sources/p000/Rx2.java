package p000;

import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;
import androidx.media3.common.C1848C;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adjust.sdk.Constants;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3335Cc;
import com.ironsource.C5047i4;
import com.ironsource.C5126m4;
import com.ironsource.C5290s7;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.speedchecker.android.sdk.Models.Probe.Ping;
import com.speedchecker.android.sdk.Models.UPnPDevice;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.Model.ServerInfo;
import com.speedchecker.android.sdk.Public.PacketLossTwamp;
import com.speedchecker.android.sdk.Public.PingResult;
import com.speedchecker.android.sdk.Public.Server;
import com.speedchecker.android.sdk.Workers.AkamaiWorker;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.imap.IMAPSClient;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Rx2 {

    /* renamed from: a */
    public static String f13543a = "";

    /* renamed from: b */
    public static Thread f13544b;

    /* renamed from: c */
    public static Thread f13545c;

    /* renamed from: d */
    public static C9645Sj1 f13546d;

    /* renamed from: e */
    public static boolean f13547e;

    /* renamed from: f */
    public static boolean f13548f;

    /* JADX WARN: Removed duplicated region for block: B:123:0x035d A[Catch: all -> 0x0324, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0324, blocks: (B:107:0x0300, B:110:0x0305, B:112:0x030b, B:114:0x032b, B:117:0x0330, B:119:0x0336, B:123:0x035d, B:126:0x0378, B:130:0x03ee, B:132:0x03f6, B:134:0x0401, B:138:0x041c), top: B:106:0x0300 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0378 A[Catch: all -> 0x0324, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0324, blocks: (B:107:0x0300, B:110:0x0305, B:112:0x030b, B:114:0x032b, B:117:0x0330, B:119:0x0336, B:123:0x035d, B:126:0x0378, B:130:0x03ee, B:132:0x03f6, B:134:0x0401, B:138:0x041c), top: B:106:0x0300 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x041c A[Catch: all -> 0x0324, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0324, blocks: (B:107:0x0300, B:110:0x0305, B:112:0x030b, B:114:0x032b, B:117:0x0330, B:119:0x0336, B:123:0x035d, B:126:0x0378, B:130:0x03ee, B:132:0x03f6, B:134:0x0401, B:138:0x041c), top: B:106:0x0300 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x043a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m6509A(android.content.Context r48, java.lang.String r49) {
        /*
            Method dump skipped, instructions count: 2085
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6509A(android.content.Context, java.lang.String):java.lang.String");
    }

    /* renamed from: B */
    public static String m6510B(String str) {
        long j;
        String str2 = "";
        boolean z = false;
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            String str3 = "";
            boolean z2 = false;
            for (int i = 0; i < split.length; i++) {
                try {
                    if (split[i].startsWith("ip=")) {
                        str3 = split[i].substring(3);
                    } else if (split[i].startsWith("timing=")) {
                        z2 = split[i].substring(7).equals("1");
                    }
                } catch (Exception e) {
                    e = e;
                    j = 0;
                }
            }
            if (str3.isEmpty()) {
                return "";
            }
            j = System.currentTimeMillis();
            try {
                str2 = InetAddress.getByName(str3).getCanonicalHostName();
                if (!z2) {
                    return str2;
                }
                return str2 + "|timing=" + (System.currentTimeMillis() - j);
            } catch (Exception e2) {
                e = e2;
                z = z2;
                if (z && j != 0) {
                    StringBuilder m4816w = AbstractC9327Mm1.m4816w(str2, "|timing=");
                    m4816w.append(System.currentTimeMillis() - j);
                    str2 = m4816w.toString();
                }
                StringBuilder m4816w2 = AbstractC9327Mm1.m4816w(str2, "|ERROR=");
                m4816w2.append(e.getMessage());
                String sb = m4816w2.toString();
                EDebug.m27041l(e, "ProbeCommands:GetIP2DN");
                return sb;
            }
        } catch (Exception e3) {
            e = e3;
            j = 0;
        }
    }

    /* renamed from: C */
    public static String m6511C(Context context) {
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b);
            if (wifiManager == null) {
                return "";
            }
            wifiManager.startScan();
            long currentTimeMillis = System.currentTimeMillis() + C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS;
            while (System.currentTimeMillis() < currentTimeMillis) {
                Sw2.m6848m(1000L);
                EDebug.m27038l("ProbeCommands::GetWifiScanResults:Scanning Wifi networks...");
            }
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (scanResults == null || scanResults.size() <= 0) {
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (ScanResult scanResult : scanResults) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("bssid", scanResult.BSSID);
                jSONObject2.put("ssid", scanResult.SSID);
                jSONObject2.put("capabilities", scanResult.capabilities);
                jSONObject2.put("frequency", scanResult.frequency);
                jSONObject2.put("level", scanResult.level);
                jSONObject2.put("timestamp", scanResult.timestamp);
                jSONObject2.put("centerfreq0", scanResult.centerFreq0);
                jSONObject2.put("centerfreq1", scanResult.centerFreq1);
                jSONObject2.put("channelwidth", scanResult.channelWidth);
                jSONObject2.put("operatorfriendlyname", scanResult.operatorFriendlyName.toString());
                jSONObject2.put("venuename", scanResult.venueName.toString());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("scanresults", jSONArray);
            return AbstractC12809qs2.m33709c(jSONObject.toString());
        } catch (Exception e) {
            String str = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "ProbeCommands:GetWifiScanResults");
            return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0097, code lost:
    
        if (r9 == false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ba A[Catch: Exception -> 0x00a6, TryCatch #2 {Exception -> 0x00a6, blocks: (B:39:0x0089, B:41:0x008f, B:43:0x0092, B:47:0x00b4, B:49:0x00ba, B:50:0x00c9, B:52:0x00de, B:54:0x009b, B:58:0x00aa, B:64:0x00e3), top: B:38:0x0089 }] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m6512D(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6512D(java.lang.String):java.lang.String");
    }

    /* renamed from: E */
    public static void m6513E() {
        Thread thread = f13544b;
        if (thread != null) {
            thread.interrupt();
        }
    }

    /* renamed from: F */
    public static String m6514F(String str) {
        String str2 = "";
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            String str3 = "";
            boolean z = false;
            int i = -1;
            boolean z2 = false;
            for (int i2 = 0; i2 < split.length; i2++) {
                if (split[i2].startsWith("host=")) {
                    str3 = split[i2].substring(5);
                } else if (split[i2].startsWith("port=")) {
                    i = Integer.parseInt(split[i2].substring(5));
                } else if (split[i2].startsWith("resolve=")) {
                    split[i2].substring(8).equals("1");
                } else if (split[i2].startsWith("ipv4only=")) {
                    z2 = split[i2].substring(9).equals("1");
                } else if (split[i2].startsWith("ipv6only=")) {
                    z = split[i2].substring(9).equals("1");
                }
            }
            if (i >= 0 && i <= 65535) {
                String m6535l = m6535l(str3, z2, z);
                if (!m6535l.isEmpty() && !m6535l.startsWith("|ERROR=")) {
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(m6535l, i);
                    Socket socket = new Socket();
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        socket.connect(inetSocketAddress, 5000);
                        str2 = "ip=" + m6535l + "|hostname=" + inetSocketAddress.getHostName() + "|connectTime=" + (System.currentTimeMillis() - currentTimeMillis);
                        return str2;
                    } finally {
                        socket.close();
                    }
                }
                return m6535l;
            }
            return "|ERROR:port=" + i;
        } catch (Exception e) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str2, "|ERROR=");
            m4816w.append(e.getMessage());
            String sb = m4816w.toString();
            EDebug.m27041l(e, "ProbeCommands:GetTCPConnectionTime");
            return sb;
        }
    }

    /* renamed from: G */
    public static synchronized C12863rA2 m6515G() {
        C12863rA2 c12863rA2;
        synchronized (Rx2.class) {
            try {
                C12863rA2[] c12863rA2Arr = {null};
                C9523Qc1 c9523Qc1 = new C9523Qc1(12);
                C11381i62 c11381i62 = new C11381i62(c12863rA2Arr);
                EDebug.m27038l("UserTrafficActivity::start()");
                new Thread(new K82(c9523Qc1, c11381i62)).start();
                long currentTimeMillis = System.currentTimeMillis() + 5000 + 2000;
                while (currentTimeMillis > System.currentTimeMillis() && c12863rA2Arr[0] == null) {
                    Sw2.m6848m(100L);
                }
                c12863rA2 = c12863rA2Arr[0];
            } catch (Throwable th) {
                throw th;
            }
        }
        return c12863rA2;
    }

    /* renamed from: H */
    public static void m6516H(Context context) {
        ((AudioManager) context.getSystemService("audio")).adjustStreamVolume(3, -100, 0);
    }

    /* renamed from: I */
    public static String m6517I(String str) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb = new StringBuilder();
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            String str2 = "";
            int i = 60000;
            int i2 = 20971520;
            int i3 = 5;
            String str3 = null;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = true;
            for (int i4 = 0; i4 < split.length; i4++) {
                if (split[i4].startsWith("url=")) {
                    str2 = split[i4].substring(4);
                } else if (split[i4].startsWith("timeout=")) {
                    i = Integer.parseInt(split[i4].substring(8));
                } else if (split[i4].startsWith("maxBytes=")) {
                    i2 = Integer.parseInt(split[i4].substring(9));
                } else if (split[i4].startsWith("userAgent=")) {
                    str3 = split[i4].substring(10);
                } else if (split[i4].startsWith("preload=")) {
                    split[i4].substring(8).equals("1");
                } else if (split[i4].startsWith("keepAlive=")) {
                    z = split[i4].substring(10).equals("1");
                } else if (split[i4].startsWith("resolveDNS=")) {
                    split[i4].substring(11).equals("1");
                } else if (split[i4].startsWith("returnHeaders=")) {
                    split[i4].substring(14).equals("1");
                } else if (split[i4].startsWith("useCache=")) {
                    z2 = split[i4].substring(8).equals("1");
                } else if (split[i4].startsWith("unsafeHeaders=")) {
                    split[i4].substring(14).equals("1");
                } else if (split[i4].startsWith("autoRedirect=")) {
                    z3 = split[i4].substring(13).equals("1");
                } else if (split[i4].startsWith("offset=")) {
                    Integer.parseInt(split[i4].substring(7));
                } else if (split[i4].startsWith("maxRedirects=")) {
                    i3 = Integer.parseInt(split[i4].substring(13));
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i5 = 0;
            int i6 = 0;
            while (true) {
                httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
                httpURLConnection.setRequestMethod(C3335Cc.f28222a);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
                httpURLConnection.setDefaultUseCaches(z2);
                httpURLConnection.setUseCaches(z2);
                httpURLConnection.setInstanceFollowRedirects(false);
                if (!z) {
                    httpURLConnection.setRequestProperty("Connection", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
                }
                if (str3 != null) {
                    httpURLConnection.setRequestProperty("User-Agent", str3);
                }
                i5 += AbstractC12809qs2.m33707a(httpURLConnection);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (z3) {
                    switch (responseCode) {
                        case MRAID_ERROR_VALUE:
                        case INVALID_IFA_STATUS_VALUE:
                        case 303:
                            i6++;
                            if (i6 > i3) {
                                break;
                            } else {
                                str2 = new URL(new URL(str2), URLDecoder.decode(httpURLConnection.getHeaderField("Location"), Constants.ENCODING)).toExternalForm();
                            }
                    }
                }
            }
            System.currentTimeMillis();
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C12658pw2(4));
                TrustManager[] trustManagerArr = {new C12984rw2(5)};
                SSLContext sSLContext = SSLContext.getInstance(IMAPSClient.DEFAULT_PROTOCOL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            }
            try {
                try {
                    int responseCode2 = httpURLConnection.getResponseCode();
                    sb.append("|code=" + responseCode2);
                    sb.append("|length=" + httpURLConnection.getContentLength());
                    BufferedInputStream bufferedInputStream = responseCode2 < 400 ? new BufferedInputStream(httpURLConnection.getInputStream()) : new BufferedInputStream(httpURLConnection.getErrorStream());
                    System.currentTimeMillis();
                    byte[] bArr = new byte[8192];
                    String str4 = "OK";
                    long j = currentTimeMillis;
                    long j2 = 0;
                    while (true) {
                        int read = bufferedInputStream.read(bArr);
                        if (read != -1) {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (j2 == 0) {
                                j = currentTimeMillis2;
                            }
                            long currentTimeMillis3 = System.currentTimeMillis();
                            BufferedInputStream bufferedInputStream2 = bufferedInputStream;
                            byte[] bArr2 = bArr;
                            j2 += read;
                            if (j2 >= i2) {
                                str4 = "maxbytes";
                                EDebug.m27039l("ProbeCommands:GetHTTPGETResponse:MAXBYTES: %d:%d", Long.valueOf(j2), Integer.valueOf(i2));
                            } else {
                                long j3 = currentTimeMillis3 - currentTimeMillis;
                                if (j3 >= i) {
                                    str4 = "timeout";
                                    EDebug.m27039l("ProbeCommands:GetHTTPGETResponse:TIMEOUT: %d:%d", Long.valueOf(j3), Integer.valueOf(i));
                                } else {
                                    bArr = bArr2;
                                    bufferedInputStream = bufferedInputStream2;
                                }
                            }
                        }
                    }
                    long currentTimeMillis4 = System.currentTimeMillis();
                    int m33710d = i5 + AbstractC12809qs2.m33710d(httpURLConnection);
                    sb.append("|read=" + j2 + "|time=" + (currentTimeMillis4 - currentTimeMillis) + "|firstByte=" + (j - currentTimeMillis) + "|headersBytes=" + m33710d + "|bandwidth=" + (m33710d + j2));
                    if (!str4.isEmpty()) {
                        sb.append("|status=" + str4);
                    }
                } catch (Exception e) {
                    sb.append("|ERROR=" + e.getMessage());
                    EDebug.m27041l(e, "ProbeCommands:GetHTTPGETResponse");
                }
                httpURLConnection.disconnect();
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (Exception e2) {
            sb.append("|ERROR=" + e2.getMessage());
            EDebug.m27041l(e2, "ProbeCommands:GetHTTPGETResponse");
        }
        return sb.toString();
    }

    /* renamed from: J */
    public static void m6518J(Context context) {
        ((AudioManager) context.getSystemService("audio")).adjustStreamVolume(3, 100, 0);
    }

    /* renamed from: K */
    public static String m6519K(Context context) {
        String str;
        String str2 = "";
        try {
            C10381bz2.m10882t().getClass();
            TelephonyManager m10886x = C10381bz2.m10886x(context);
            String m35952a = AbstractC13968xy2.m35952a(context, m10886x);
            String networkCountryIso = m10886x.getNetworkCountryIso();
            String networkOperator = m10886x.getNetworkOperator();
            String networkOperatorName = m10886x.getNetworkOperatorName();
            String networkSpecifier = m10886x.getNetworkSpecifier();
            switch (m10886x.getSimState()) {
                case 0:
                    str = "SIM_STATE_UNKNOWN";
                    break;
                case 1:
                    str = "SIM_STATE_ABSENT";
                    break;
                case 2:
                    str = "SIM_STATE_PIN_REQUIRED";
                    break;
                case 3:
                    str = "SIM_STATE_PUK_REQUIRED";
                    break;
                case 4:
                    str = "SIM_STATE_NETWORK_LOCKED";
                    break;
                case 5:
                    str = "SIM_STATE_READY";
                    break;
                case 6:
                    str = "SIM_STATE_NOT_READY";
                    break;
                case 7:
                    str = "SIM_STATE_PERM_DISABLED";
                    break;
                case 8:
                    str = "SIM_STATE_CARD_IO_ERROR";
                    break;
                case 9:
                    str = "SIM_STATE_CARD_RESTRICTED";
                    break;
                default:
                    str = "";
                    break;
            }
            String simCountryIso = m10886x.getSimCountryIso();
            String simOperator = m10886x.getSimOperator();
            String simOperatorName = m10886x.getSimOperatorName();
            if (m35952a != null && !m35952a.isEmpty()) {
                str2 = "|networkType=".concat(m35952a);
            }
            if (networkCountryIso != null && !networkCountryIso.isEmpty()) {
                str2 = str2 + "|networkCountryIso=" + networkCountryIso;
            }
            if (networkOperator != null && !networkOperator.isEmpty()) {
                str2 = str2 + "|networkOperator=" + networkOperator;
            }
            if (networkOperatorName != null && !networkOperatorName.isEmpty()) {
                str2 = str2 + "|networkOperatorName=" + networkOperatorName;
            }
            if (networkSpecifier != null && !networkSpecifier.isEmpty()) {
                str2 = str2 + "|networkSpecifier=" + networkSpecifier;
            }
            if (!str.isEmpty()) {
                str2 = str2 + "|simState=" + str;
            }
            if (simCountryIso != null && !simCountryIso.isEmpty()) {
                str2 = str2 + "|simCountryIso=" + simCountryIso;
            }
            if (simOperator != null && !simOperator.isEmpty()) {
                str2 = str2 + "|simOperator=" + simOperator;
            }
            if (simOperatorName == null || simOperatorName.isEmpty()) {
                return str2;
            }
            return str2 + "|simOperatorName=" + simOperatorName;
        } catch (Exception e) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str2, "|ERROR=");
            m4816w.append(e.getMessage());
            String sb = m4816w.toString();
            EDebug.m27040l(e);
            return sb;
        }
    }

    /* renamed from: L */
    public static String m6520L(String str) {
        HttpURLConnection httpURLConnection;
        String str2;
        boolean z;
        int m33707a;
        ByteArrayOutputStream byteArrayOutputStream;
        int i;
        StringBuilder sb = new StringBuilder();
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            String str3 = C3335Cc.f28222a;
            String str4 = "";
            int i2 = 1048576;
            boolean z2 = false;
            int i3 = 5;
            String str5 = null;
            boolean z3 = false;
            boolean z4 = true;
            int i4 = 0;
            boolean z5 = true;
            int i5 = 60000;
            String str6 = "";
            for (int i6 = 0; i6 < split.length; i6++) {
                if (split[i6].startsWith("url=")) {
                    str4 = split[i6].substring(4);
                } else if (split[i6].startsWith("method=HEAD")) {
                    str3 = "HEAD";
                } else if (split[i6].startsWith("headers=")) {
                    str6 = split[i6].substring(8);
                } else if (split[i6].startsWith("timeout=")) {
                    i5 = Integer.parseInt(split[i6].substring(8));
                } else if (split[i6].startsWith("maxBytes=")) {
                    i2 = Integer.parseInt(split[i6].substring(9));
                } else if (split[i6].startsWith("userAgent=")) {
                    str5 = split[i6].substring(10);
                } else if (split[i6].startsWith("preload=")) {
                    split[i6].substring(8).equals("1");
                } else if (split[i6].startsWith("keepAlive=")) {
                    z3 = split[i6].substring(10).equals("1");
                } else if (split[i6].startsWith("resolveDNS=")) {
                    split[i6].substring(11).equals("1");
                } else if (split[i6].startsWith("returnHeaders=")) {
                    z5 = split[i6].substring(14).equals("1");
                } else if (split[i6].startsWith("useCache=")) {
                    z2 = split[i6].substring(8).equals("1");
                } else if (split[i6].startsWith("unsafeHeaders=")) {
                    split[i6].substring(14).equals("1");
                } else if (split[i6].startsWith("autoRedirect=")) {
                    z4 = split[i6].substring(13).equals("1");
                } else if (split[i6].startsWith("offset=")) {
                    i4 = Integer.parseInt(split[i6].substring(7));
                } else if (split[i6].startsWith("maxRedirects=")) {
                    i3 = Integer.parseInt(split[i6].substring(13));
                }
            }
            StringBuilder sb2 = new StringBuilder();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            long currentTimeMillis = System.currentTimeMillis();
            int i7 = 0;
            int i8 = 0;
            while (true) {
                httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                httpURLConnection.setRequestMethod(str3);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.setConnectTimeout(i5);
                httpURLConnection.setReadTimeout(i5);
                httpURLConnection.setDefaultUseCaches(z2);
                httpURLConnection.setUseCaches(z2);
                httpURLConnection.setInstanceFollowRedirects(false);
                if (z3) {
                    str2 = str3;
                } else {
                    str2 = str3;
                    httpURLConnection.setRequestProperty("Connection", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
                }
                if (str5 != null) {
                    httpURLConnection.setRequestProperty("User-Agent", str5);
                }
                if (str6.isEmpty()) {
                    z = z2;
                } else {
                    z = z2;
                    String[] split2 = AbstractC12809qs2.m33711e(str6).split(Pattern.quote("\r\n"));
                    int length = split2.length;
                    int i9 = 0;
                    while (i9 < length) {
                        int i10 = i9;
                        int i11 = length;
                        String str7 = str6;
                        String[] split3 = split2[i10].split(Pattern.quote(":"), 2);
                        if (split3.length == 2) {
                            httpURLConnection.setRequestProperty(split3[0], split3[1]);
                        }
                        i9 = i10 + 1;
                        str6 = str7;
                        length = i11;
                    }
                }
                String str8 = str6;
                m33707a = i7 + AbstractC12809qs2.m33707a(httpURLConnection);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (z4) {
                    switch (responseCode) {
                        case MRAID_ERROR_VALUE:
                        case INVALID_IFA_STATUS_VALUE:
                        case 303:
                            int i12 = i8 + 1;
                            if (i12 > i3) {
                                break;
                            } else {
                                int i13 = i4;
                                ByteArrayOutputStream byteArrayOutputStream3 = byteArrayOutputStream2;
                                str4 = new URL(new URL(str4), URLDecoder.decode(httpURLConnection.getHeaderField("Location"), Constants.ENCODING)).toExternalForm();
                                i8 = i12;
                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                str3 = str2;
                                z2 = z;
                                str6 = str8;
                                i4 = i13;
                                i7 = m33707a;
                            }
                    }
                }
            }
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C12658pw2(5));
                TrustManager[] trustManagerArr = {new C12984rw2(6)};
                SSLContext sSLContext = SSLContext.getInstance(IMAPSClient.DEFAULT_PROTOCOL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            }
            try {
                try {
                    int responseCode2 = httpURLConnection.getResponseCode();
                    sb.append("|code=" + responseCode2);
                    sb.append("|length=" + httpURLConnection.getContentLength());
                    BufferedInputStream bufferedInputStream = responseCode2 < 400 ? new BufferedInputStream(httpURLConnection.getInputStream()) : new BufferedInputStream(httpURLConnection.getErrorStream());
                    System.currentTimeMillis();
                    byte[] bArr = new byte[8192];
                    String str9 = "OK";
                    long j = currentTimeMillis;
                    long j2 = 0;
                    while (true) {
                        int read = bufferedInputStream.read(bArr);
                        if (read != -1) {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (j2 == 0) {
                                j = currentTimeMillis2;
                            }
                            long currentTimeMillis3 = System.currentTimeMillis();
                            i = m33707a;
                            j2 += read;
                            int i14 = i4;
                            if (j2 >= i14) {
                                byteArrayOutputStream2.write(bArr, 0, read);
                            }
                            if (j2 >= i2) {
                                str9 = "maxbytes";
                                EDebug.m27039l("ProbeCommands:GetHTTPGETFullResponse:MAXBYTES: %d:%d", Long.valueOf(j2), Integer.valueOf(i2));
                                byteArrayOutputStream = byteArrayOutputStream2;
                            } else {
                                long j3 = currentTimeMillis3 - currentTimeMillis;
                                BufferedInputStream bufferedInputStream2 = bufferedInputStream;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                if (j3 >= i5) {
                                    str9 = "timeout";
                                    EDebug.m27039l("ProbeCommands:GetHTTPGETFullResponse:TIMEOUT: %d:%d", Long.valueOf(j3), Integer.valueOf(i5));
                                } else {
                                    bufferedInputStream = bufferedInputStream2;
                                    byteArrayOutputStream2 = byteArrayOutputStream;
                                    i4 = i14;
                                    m33707a = i;
                                }
                            }
                        } else {
                            byteArrayOutputStream = byteArrayOutputStream2;
                            i = m33707a;
                        }
                    }
                    long j4 = j2;
                    long currentTimeMillis4 = System.currentTimeMillis();
                    int m33710d = i + AbstractC12809qs2.m33710d(httpURLConnection);
                    sb.append("|read=" + j4 + "|time=" + (currentTimeMillis4 - currentTimeMillis) + "|firstByte=" + (j - currentTimeMillis) + "|headersBytes=" + m33710d + "|bandwidth=" + (m33710d + j4));
                    if (z5) {
                        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
                            Iterator<String> it = entry.getValue().iterator();
                            while (it.hasNext()) {
                                sb2.append(entry.getKey() + ": " + it.next() + "\r\n");
                            }
                        }
                        sb.append("|headers=" + AbstractC12809qs2.m33709c(sb2.toString()));
                    }
                    sb.append("|body=" + AbstractC12809qs2.m33708b(byteArrayOutputStream));
                    if (!str9.isEmpty()) {
                        sb.append("|status=" + str9);
                    }
                } catch (Exception e) {
                    sb.append("|ERROR=" + e.getMessage());
                    EDebug.m27041l(e, "ProbeCommands:GetHTTPGETFullResponse");
                }
                httpURLConnection.disconnect();
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (Exception e2) {
            sb.append("|ERROR=" + e2.getMessage());
            EDebug.m27041l(e2, "ProbeCommands:GetHTTPGETFullResponse");
        }
        return sb.toString();
    }

    /* renamed from: M */
    public static Integer m6521M(Context context) {
        try {
            if (Sw2.m6824I(context)) {
                return Integer.valueOf(((WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b)).getConnectionInfo().getLinkSpeed());
            }
            return null;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return null;
        }
    }

    /* renamed from: N */
    public static String m6522N(String str) {
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            HashSet hashSet = new HashSet();
            Pattern compile = Pattern.compile("(https?).+?\\.googlevideo\\.com", 2);
            for (int i = 2; i < split.length; i++) {
                Matcher matcher = compile.matcher(m6540q(split[1] + split[i], 1048576L));
                while (matcher.find()) {
                    String group = matcher.group();
                    if (group.lastIndexOf(C5614g.f40092e) != group.indexOf(C5614g.f40092e)) {
                        group = group.substring(group.lastIndexOf(C5614g.f40092e));
                    }
                    hashSet.add(group);
                }
            }
            return hashSet.toString();
        } catch (Exception e) {
            String str2 = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "ProbeCommands:GetHTTPGETGGCUrls");
            return str2;
        }
    }

    /* renamed from: O */
    public static String m6523O(String str) {
        HttpURLConnection httpURLConnection;
        String str2;
        String str3;
        int m33707a;
        HttpURLConnection httpURLConnection2;
        int i;
        String str4;
        StringBuilder sb = new StringBuilder();
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            String str5 = "application/json;charset=UTF-8";
            String str6 = "";
            int i2 = 1048576;
            int i3 = 5;
            String str7 = null;
            boolean z = false;
            int i4 = 0;
            boolean z2 = true;
            boolean z3 = false;
            int i5 = 0;
            boolean z4 = true;
            String str8 = "";
            int i6 = 60000;
            String str9 = str8;
            while (true) {
                String[] strArr = split;
                if (i4 >= split.length) {
                    break;
                }
                if (strArr[i4].startsWith("url=")) {
                    str6 = strArr[i4].substring(4);
                } else if (strArr[i4].startsWith("headers=")) {
                    str9 = strArr[i4].substring(8);
                } else if (strArr[i4].startsWith("contentType=")) {
                    str5 = strArr[i4].substring(12);
                } else if (strArr[i4].startsWith("postData=")) {
                    str8 = AbstractC12809qs2.m33711e(strArr[i4].substring(9));
                } else if (strArr[i4].startsWith("timeout=")) {
                    i6 = Integer.parseInt(strArr[i4].substring(8));
                } else if (strArr[i4].startsWith("maxBytes=")) {
                    i2 = Integer.parseInt(strArr[i4].substring(9));
                } else if (strArr[i4].startsWith("userAgent=")) {
                    str7 = strArr[i4].substring(10);
                } else {
                    if (strArr[i4].startsWith("preload=")) {
                        str4 = str6;
                        strArr[i4].substring(8).equals("1");
                    } else {
                        str4 = str6;
                        if (strArr[i4].startsWith("keepAlive=")) {
                            z3 = strArr[i4].substring(10).equals("1");
                        } else if (strArr[i4].startsWith("resolveDNS=")) {
                            strArr[i4].substring(11).equals("1");
                        } else if (strArr[i4].startsWith("returnHeaders=")) {
                            z4 = strArr[i4].substring(14).equals("1");
                        } else if (strArr[i4].startsWith("useCache=")) {
                            z = strArr[i4].substring(8).equals("1");
                        } else if (strArr[i4].startsWith("unsafeHeaders=")) {
                            strArr[i4].substring(14).equals("1");
                        } else if (strArr[i4].startsWith("autoRedirect=")) {
                            z2 = strArr[i4].substring(13).equals("1");
                        } else if (strArr[i4].startsWith("offset=")) {
                            i5 = Integer.parseInt(strArr[i4].substring(7));
                        } else if (strArr[i4].startsWith("maxRedirects=")) {
                            i3 = Integer.parseInt(strArr[i4].substring(13));
                        }
                    }
                    str6 = str4;
                }
                i4++;
                split = strArr;
            }
            String str10 = str6;
            StringBuilder sb2 = new StringBuilder();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            long currentTimeMillis = System.currentTimeMillis();
            String str11 = str9;
            String str12 = str10;
            int i7 = 0;
            int i8 = 0;
            while (true) {
                httpURLConnection = (HttpURLConnection) new URL(str12).openConnection();
                int i9 = i7;
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", str5);
                httpURLConnection.setFixedLengthStreamingMode(str8.length());
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setConnectTimeout(i6);
                httpURLConnection.setReadTimeout(i6);
                httpURLConnection.setDefaultUseCaches(z);
                httpURLConnection.setUseCaches(z);
                httpURLConnection.setInstanceFollowRedirects(false);
                if (z3) {
                    str2 = str5;
                } else {
                    str2 = str5;
                    httpURLConnection.setRequestProperty("Connection", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
                }
                if (str7 != null) {
                    httpURLConnection.setRequestProperty("User-Agent", str7);
                }
                if (str11 == null || str11.isEmpty()) {
                    str3 = str7;
                } else {
                    str3 = str7;
                    String[] split2 = AbstractC12809qs2.m33711e(str11).split(Pattern.quote("\r\n"));
                    int length = split2.length;
                    int i10 = 0;
                    while (i10 < length) {
                        int i11 = i10;
                        boolean z5 = z;
                        int i12 = length;
                        String[] split3 = split2[i11].split(Pattern.quote(":"), 2);
                        if (split3.length == 2) {
                            httpURLConnection.setRequestProperty(split3[0], split3[1]);
                        }
                        i10 = i11 + 1;
                        length = i12;
                        z = z5;
                    }
                }
                boolean z6 = z;
                m33707a = i9 + AbstractC12809qs2.m33707a(httpURLConnection);
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.writeBytes(str8);
                dataOutputStream.flush();
                dataOutputStream.close();
                int responseCode = httpURLConnection.getResponseCode();
                if (z2) {
                    switch (responseCode) {
                        case MRAID_ERROR_VALUE:
                        case INVALID_IFA_STATUS_VALUE:
                        case 303:
                            int i13 = i8 + 1;
                            if (i13 > i3) {
                                break;
                            } else {
                                int i14 = i5;
                                str12 = new URL(new URL(str12), URLDecoder.decode(httpURLConnection.getHeaderField("Location"), Constants.ENCODING)).toExternalForm();
                                i8 = i13;
                                i5 = i14;
                                str5 = str2;
                                str7 = str3;
                                z = z6;
                                i7 = m33707a;
                            }
                    }
                }
            }
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C12658pw2(3));
                TrustManager[] trustManagerArr = {new C12984rw2(4)};
                SSLContext sSLContext = SSLContext.getInstance(IMAPSClient.DEFAULT_PROTOCOL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            }
            try {
                int responseCode2 = httpURLConnection.getResponseCode();
                sb.append("|code=" + responseCode2);
                sb.append("|length=" + httpURLConnection.getContentLength());
                BufferedInputStream bufferedInputStream = responseCode2 < 400 ? new BufferedInputStream(httpURLConnection.getInputStream()) : new BufferedInputStream(httpURLConnection.getErrorStream());
                System.currentTimeMillis();
                byte[] bArr = new byte[8192];
                String str13 = "OK";
                long j = 0;
                long j2 = currentTimeMillis;
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read != -1) {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (j == 0) {
                            j2 = currentTimeMillis2;
                        }
                        long currentTimeMillis3 = System.currentTimeMillis();
                        i = m33707a;
                        j += read;
                        String str14 = str13;
                        int i15 = i5;
                        httpURLConnection2 = httpURLConnection;
                        if (j >= i15) {
                            try {
                                try {
                                    byteArrayOutputStream.write(bArr, 0, read);
                                } catch (Exception e) {
                                    e = e;
                                    sb.append("|ERROR=" + e.getMessage());
                                    EDebug.m27041l(e, "ProbeCommands:GetHTTPPOSTFullResponse");
                                    httpURLConnection2.disconnect();
                                    return sb.toString();
                                }
                            } catch (Throwable th) {
                                th = th;
                                httpURLConnection2.disconnect();
                                throw th;
                            }
                        }
                        if (j >= i2) {
                            str13 = "maxbytes";
                            EDebug.m27039l("ProbeCommands:GetHTTPPOSTFullResponse:MAXBYTES: %d:%d", Long.valueOf(j), Integer.valueOf(i2));
                        } else {
                            long j3 = currentTimeMillis3 - currentTimeMillis;
                            if (j3 >= i6) {
                                str13 = "timeout";
                                EDebug.m27039l("ProbeCommands:GetHTTPPOSTFullResponse:TIMEOUT: %d:%d", Long.valueOf(j3), Integer.valueOf(i6));
                            } else {
                                str13 = str14;
                                httpURLConnection = httpURLConnection2;
                                i5 = i15;
                                m33707a = i;
                            }
                        }
                    } else {
                        httpURLConnection2 = httpURLConnection;
                        i = m33707a;
                    }
                }
                long j4 = j;
                long currentTimeMillis4 = System.currentTimeMillis();
                int m33710d = i + AbstractC12809qs2.m33710d(httpURLConnection2);
                sb.append("|read=" + j4 + "|time=" + (currentTimeMillis4 - currentTimeMillis) + "|firstByte=" + (j2 - currentTimeMillis) + "|headersBytes=" + m33710d + "|bandwidth=" + (m33710d + j4));
                if (z4) {
                    for (Map.Entry<String, List<String>> entry : httpURLConnection2.getHeaderFields().entrySet()) {
                        Iterator<String> it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            sb2.append(entry.getKey() + ": " + it.next() + "\r\n");
                        }
                    }
                    sb.append("|headers=" + AbstractC12809qs2.m33709c(sb2.toString()));
                }
                sb.append("|body=" + AbstractC12809qs2.m33708b(byteArrayOutputStream));
                if (!str13.isEmpty()) {
                    sb.append("|status=" + str13);
                }
            } catch (Exception e2) {
                e = e2;
                httpURLConnection2 = httpURLConnection;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                httpURLConnection2.disconnect();
                throw th;
            }
            httpURLConnection2.disconnect();
        } catch (Exception e3) {
            sb.append("|ERROR=" + e3.getMessage());
            EDebug.m27041l(e3, "ProbeCommands:GetHTTPPOSTFullResponse");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m6524a() {
        try {
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
        } catch (Exception e) {
            String str = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "ProbeCommands:GetScreenSize");
            return str;
        }
    }

    /* renamed from: b */
    public static String m6525b(Context context) {
        String m6831P = Sw2.m6831P(context);
        return m6831P == null ? "" : m6831P;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0335 A[Catch: all -> 0x0342, Exception -> 0x0346, TryCatch #11 {Exception -> 0x0346, all -> 0x0342, blocks: (B:99:0x031e, B:100:0x0326, B:102:0x0335, B:107:0x034c, B:109:0x0350, B:111:0x0356, B:113:0x0363, B:117:0x036d, B:115:0x038c, B:119:0x038f, B:121:0x03a2, B:124:0x03c1, B:126:0x03c7, B:128:0x03cc, B:129:0x03d6, B:131:0x03e5, B:135:0x03e9, B:133:0x03fc, B:137:0x0404, B:139:0x040e, B:140:0x0424, B:142:0x044b, B:143:0x045d, B:145:0x0465, B:146:0x0477, B:148:0x047f, B:162:0x03ba, B:104:0x033c), top: B:98:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0363 A[Catch: all -> 0x0342, Exception -> 0x0346, TryCatch #11 {Exception -> 0x0346, all -> 0x0342, blocks: (B:99:0x031e, B:100:0x0326, B:102:0x0335, B:107:0x034c, B:109:0x0350, B:111:0x0356, B:113:0x0363, B:117:0x036d, B:115:0x038c, B:119:0x038f, B:121:0x03a2, B:124:0x03c1, B:126:0x03c7, B:128:0x03cc, B:129:0x03d6, B:131:0x03e5, B:135:0x03e9, B:133:0x03fc, B:137:0x0404, B:139:0x040e, B:140:0x0424, B:142:0x044b, B:143:0x045d, B:145:0x0465, B:146:0x0477, B:148:0x047f, B:162:0x03ba, B:104:0x033c), top: B:98:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x038f A[EDGE_INSN: B:118:0x038f->B:119:0x038f BREAK  A[LOOP:2: B:112:0x0361->B:115:0x038c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03a2 A[Catch: all -> 0x0342, Exception -> 0x0346, TryCatch #11 {Exception -> 0x0346, all -> 0x0342, blocks: (B:99:0x031e, B:100:0x0326, B:102:0x0335, B:107:0x034c, B:109:0x0350, B:111:0x0356, B:113:0x0363, B:117:0x036d, B:115:0x038c, B:119:0x038f, B:121:0x03a2, B:124:0x03c1, B:126:0x03c7, B:128:0x03cc, B:129:0x03d6, B:131:0x03e5, B:135:0x03e9, B:133:0x03fc, B:137:0x0404, B:139:0x040e, B:140:0x0424, B:142:0x044b, B:143:0x045d, B:145:0x0465, B:146:0x0477, B:148:0x047f, B:162:0x03ba, B:104:0x033c), top: B:98:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03cc A[Catch: all -> 0x0342, Exception -> 0x0346, TryCatch #11 {Exception -> 0x0346, all -> 0x0342, blocks: (B:99:0x031e, B:100:0x0326, B:102:0x0335, B:107:0x034c, B:109:0x0350, B:111:0x0356, B:113:0x0363, B:117:0x036d, B:115:0x038c, B:119:0x038f, B:121:0x03a2, B:124:0x03c1, B:126:0x03c7, B:128:0x03cc, B:129:0x03d6, B:131:0x03e5, B:135:0x03e9, B:133:0x03fc, B:137:0x0404, B:139:0x040e, B:140:0x0424, B:142:0x044b, B:143:0x045d, B:145:0x0465, B:146:0x0477, B:148:0x047f, B:162:0x03ba, B:104:0x033c), top: B:98:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x040e A[Catch: all -> 0x0342, Exception -> 0x0346, TryCatch #11 {Exception -> 0x0346, all -> 0x0342, blocks: (B:99:0x031e, B:100:0x0326, B:102:0x0335, B:107:0x034c, B:109:0x0350, B:111:0x0356, B:113:0x0363, B:117:0x036d, B:115:0x038c, B:119:0x038f, B:121:0x03a2, B:124:0x03c1, B:126:0x03c7, B:128:0x03cc, B:129:0x03d6, B:131:0x03e5, B:135:0x03e9, B:133:0x03fc, B:137:0x0404, B:139:0x040e, B:140:0x0424, B:142:0x044b, B:143:0x045d, B:145:0x0465, B:146:0x0477, B:148:0x047f, B:162:0x03ba, B:104:0x033c), top: B:98:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x044b A[Catch: all -> 0x0342, Exception -> 0x0346, TryCatch #11 {Exception -> 0x0346, all -> 0x0342, blocks: (B:99:0x031e, B:100:0x0326, B:102:0x0335, B:107:0x034c, B:109:0x0350, B:111:0x0356, B:113:0x0363, B:117:0x036d, B:115:0x038c, B:119:0x038f, B:121:0x03a2, B:124:0x03c1, B:126:0x03c7, B:128:0x03cc, B:129:0x03d6, B:131:0x03e5, B:135:0x03e9, B:133:0x03fc, B:137:0x0404, B:139:0x040e, B:140:0x0424, B:142:0x044b, B:143:0x045d, B:145:0x0465, B:146:0x0477, B:148:0x047f, B:162:0x03ba, B:104:0x033c), top: B:98:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0465 A[Catch: all -> 0x0342, Exception -> 0x0346, TryCatch #11 {Exception -> 0x0346, all -> 0x0342, blocks: (B:99:0x031e, B:100:0x0326, B:102:0x0335, B:107:0x034c, B:109:0x0350, B:111:0x0356, B:113:0x0363, B:117:0x036d, B:115:0x038c, B:119:0x038f, B:121:0x03a2, B:124:0x03c1, B:126:0x03c7, B:128:0x03cc, B:129:0x03d6, B:131:0x03e5, B:135:0x03e9, B:133:0x03fc, B:137:0x0404, B:139:0x040e, B:140:0x0424, B:142:0x044b, B:143:0x045d, B:145:0x0465, B:146:0x0477, B:148:0x047f, B:162:0x03ba, B:104:0x033c), top: B:98:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x047f A[Catch: all -> 0x0342, Exception -> 0x0346, TRY_LEAVE, TryCatch #11 {Exception -> 0x0346, all -> 0x0342, blocks: (B:99:0x031e, B:100:0x0326, B:102:0x0335, B:107:0x034c, B:109:0x0350, B:111:0x0356, B:113:0x0363, B:117:0x036d, B:115:0x038c, B:119:0x038f, B:121:0x03a2, B:124:0x03c1, B:126:0x03c7, B:128:0x03cc, B:129:0x03d6, B:131:0x03e5, B:135:0x03e9, B:133:0x03fc, B:137:0x0404, B:139:0x040e, B:140:0x0424, B:142:0x044b, B:143:0x045d, B:145:0x0465, B:146:0x0477, B:148:0x047f, B:162:0x03ba, B:104:0x033c), top: B:98:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04cd A[Catch: all -> 0x0086, TryCatch #3 {, blocks: (B:4:0x0007, B:10:0x007e, B:150:0x0490, B:151:0x0498, B:152:0x04c4, B:154:0x04cd, B:157:0x04e0, B:159:0x04e8, B:160:0x04fb, B:175:0x0512, B:176:0x0517, B:177:0x051d, B:170:0x04bb, B:171:0x04c0), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04e0 A[Catch: all -> 0x0086, TryCatch #3 {, blocks: (B:4:0x0007, B:10:0x007e, B:150:0x0490, B:151:0x0498, B:152:0x04c4, B:154:0x04cd, B:157:0x04e0, B:159:0x04e8, B:160:0x04fb, B:175:0x0512, B:176:0x0517, B:177:0x051d, B:170:0x04bb, B:171:0x04c0), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x034a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04bb A[Catch: all -> 0x0086, TRY_ENTER, TryCatch #3 {, blocks: (B:4:0x0007, B:10:0x007e, B:150:0x0490, B:151:0x0498, B:152:0x04c4, B:154:0x04cd, B:157:0x04e0, B:159:0x04e8, B:160:0x04fb, B:175:0x0512, B:176:0x0517, B:177:0x051d, B:170:0x04bb, B:171:0x04c0), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0512 A[Catch: all -> 0x0086, TRY_ENTER, TryCatch #3 {, blocks: (B:4:0x0007, B:10:0x007e, B:150:0x0490, B:151:0x0498, B:152:0x04c4, B:154:0x04cd, B:157:0x04e0, B:159:0x04e8, B:160:0x04fb, B:175:0x0512, B:176:0x0517, B:177:0x051d, B:170:0x04bb, B:171:0x04c0), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f3 A[Catch: all -> 0x0109, Exception -> 0x010b, TryCatch #2 {Exception -> 0x010b, blocks: (B:24:0x00f0, B:26:0x00f3, B:28:0x00ff, B:30:0x026a, B:31:0x010d, B:33:0x0117, B:35:0x0121, B:37:0x012e, B:39:0x013c, B:41:0x0146, B:43:0x0153, B:45:0x015d, B:47:0x016a, B:49:0x0176, B:51:0x0184, B:53:0x018e, B:55:0x019e, B:57:0x01a8, B:59:0x01b8, B:61:0x01c4, B:63:0x01d2, B:65:0x01dc, B:67:0x01ec, B:69:0x01f6, B:71:0x0205, B:73:0x020f, B:75:0x021c, B:77:0x0226, B:79:0x023b, B:81:0x0245, B:83:0x0254, B:85:0x025e, B:89:0x0270, B:96:0x0306, B:181:0x02f3), top: B:23:0x00f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ca A[Catch: all -> 0x0109, Exception -> 0x02f3, TryCatch #5 {all -> 0x0109, blocks: (B:24:0x00f0, B:26:0x00f3, B:28:0x00ff, B:30:0x026a, B:31:0x010d, B:33:0x0117, B:35:0x0121, B:37:0x012e, B:39:0x013c, B:41:0x0146, B:43:0x0153, B:45:0x015d, B:47:0x016a, B:49:0x0176, B:51:0x0184, B:53:0x018e, B:55:0x019e, B:57:0x01a8, B:59:0x01b8, B:61:0x01c4, B:63:0x01d2, B:65:0x01dc, B:67:0x01ec, B:69:0x01f6, B:71:0x0205, B:73:0x020f, B:75:0x021c, B:77:0x0226, B:79:0x023b, B:81:0x0245, B:83:0x0254, B:85:0x025e, B:89:0x0270, B:91:0x02ae, B:93:0x02ca, B:94:0x02df, B:96:0x0306, B:181:0x02f3), top: B:23:0x00f0 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String m6526c(android.content.Context r37, java.lang.String r38) {
        /*
            Method dump skipped, instructions count: 1312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6526c(android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0402, code lost:
    
        if (r11.pingValue < r8.pingValue) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03ea, code lost:
    
        if (r14 < r5.pingValue) goto L140;
     */
    /* JADX WARN: Removed duplicated region for block: B:213:0x060f A[Catch: Exception -> 0x039b, TRY_ENTER, TryCatch #10 {Exception -> 0x039b, blocks: (B:121:0x036b, B:143:0x03ce, B:144:0x03d5, B:146:0x03db, B:152:0x03ed, B:157:0x03fe, B:159:0x0405, B:163:0x0416, B:173:0x03e8, B:179:0x0434, B:181:0x043c, B:183:0x0444, B:184:0x044b, B:187:0x0481, B:189:0x0487, B:191:0x048d, B:192:0x04b8, B:195:0x04c2, B:197:0x04c8, B:199:0x04ce, B:200:0x04f9, B:202:0x05d0, B:207:0x05e5, B:209:0x05f4, B:213:0x060f, B:217:0x0647, B:219:0x064b, B:221:0x0651, B:222:0x0667, B:224:0x066b, B:226:0x0671, B:227:0x0687, B:229:0x068b, B:231:0x0691, B:232:0x06a7, B:234:0x06ab, B:236:0x06af, B:238:0x06b5, B:239:0x06cd, B:241:0x06d3, B:243:0x06d9, B:244:0x06f1, B:246:0x06f7, B:248:0x06fd, B:249:0x0715, B:253:0x0739, B:255:0x0749, B:257:0x074d, B:263:0x0765, B:264:0x0778, B:265:0x07a5, B:410:0x0604, B:412:0x05db, B:413:0x04e1, B:415:0x04e5, B:416:0x04a0, B:418:0x04a4), top: B:120:0x036b }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0647 A[Catch: Exception -> 0x039b, TryCatch #10 {Exception -> 0x039b, blocks: (B:121:0x036b, B:143:0x03ce, B:144:0x03d5, B:146:0x03db, B:152:0x03ed, B:157:0x03fe, B:159:0x0405, B:163:0x0416, B:173:0x03e8, B:179:0x0434, B:181:0x043c, B:183:0x0444, B:184:0x044b, B:187:0x0481, B:189:0x0487, B:191:0x048d, B:192:0x04b8, B:195:0x04c2, B:197:0x04c8, B:199:0x04ce, B:200:0x04f9, B:202:0x05d0, B:207:0x05e5, B:209:0x05f4, B:213:0x060f, B:217:0x0647, B:219:0x064b, B:221:0x0651, B:222:0x0667, B:224:0x066b, B:226:0x0671, B:227:0x0687, B:229:0x068b, B:231:0x0691, B:232:0x06a7, B:234:0x06ab, B:236:0x06af, B:238:0x06b5, B:239:0x06cd, B:241:0x06d3, B:243:0x06d9, B:244:0x06f1, B:246:0x06f7, B:248:0x06fd, B:249:0x0715, B:253:0x0739, B:255:0x0749, B:257:0x074d, B:263:0x0765, B:264:0x0778, B:265:0x07a5, B:410:0x0604, B:412:0x05db, B:413:0x04e1, B:415:0x04e5, B:416:0x04a0, B:418:0x04a4), top: B:120:0x036b }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0749 A[Catch: Exception -> 0x039b, TryCatch #10 {Exception -> 0x039b, blocks: (B:121:0x036b, B:143:0x03ce, B:144:0x03d5, B:146:0x03db, B:152:0x03ed, B:157:0x03fe, B:159:0x0405, B:163:0x0416, B:173:0x03e8, B:179:0x0434, B:181:0x043c, B:183:0x0444, B:184:0x044b, B:187:0x0481, B:189:0x0487, B:191:0x048d, B:192:0x04b8, B:195:0x04c2, B:197:0x04c8, B:199:0x04ce, B:200:0x04f9, B:202:0x05d0, B:207:0x05e5, B:209:0x05f4, B:213:0x060f, B:217:0x0647, B:219:0x064b, B:221:0x0651, B:222:0x0667, B:224:0x066b, B:226:0x0671, B:227:0x0687, B:229:0x068b, B:231:0x0691, B:232:0x06a7, B:234:0x06ab, B:236:0x06af, B:238:0x06b5, B:239:0x06cd, B:241:0x06d3, B:243:0x06d9, B:244:0x06f1, B:246:0x06f7, B:248:0x06fd, B:249:0x0715, B:253:0x0739, B:255:0x0749, B:257:0x074d, B:263:0x0765, B:264:0x0778, B:265:0x07a5, B:410:0x0604, B:412:0x05db, B:413:0x04e1, B:415:0x04e5, B:416:0x04a0, B:418:0x04a4), top: B:120:0x036b }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x07a5 A[Catch: Exception -> 0x039b, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x039b, blocks: (B:121:0x036b, B:143:0x03ce, B:144:0x03d5, B:146:0x03db, B:152:0x03ed, B:157:0x03fe, B:159:0x0405, B:163:0x0416, B:173:0x03e8, B:179:0x0434, B:181:0x043c, B:183:0x0444, B:184:0x044b, B:187:0x0481, B:189:0x0487, B:191:0x048d, B:192:0x04b8, B:195:0x04c2, B:197:0x04c8, B:199:0x04ce, B:200:0x04f9, B:202:0x05d0, B:207:0x05e5, B:209:0x05f4, B:213:0x060f, B:217:0x0647, B:219:0x064b, B:221:0x0651, B:222:0x0667, B:224:0x066b, B:226:0x0671, B:227:0x0687, B:229:0x068b, B:231:0x0691, B:232:0x06a7, B:234:0x06ab, B:236:0x06af, B:238:0x06b5, B:239:0x06cd, B:241:0x06d3, B:243:0x06d9, B:244:0x06f1, B:246:0x06f7, B:248:0x06fd, B:249:0x0715, B:253:0x0739, B:255:0x0749, B:257:0x074d, B:263:0x0765, B:264:0x0778, B:265:0x07a5, B:410:0x0604, B:412:0x05db, B:413:0x04e1, B:415:0x04e5, B:416:0x04a0, B:418:0x04a4), top: B:120:0x036b }] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x063b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m6527d(android.content.Context r51, java.lang.String r52, p000.C13639vx2 r53) {
        /*
            Method dump skipped, instructions count: 3135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6527d(android.content.Context, java.lang.String, vx2):java.lang.String");
    }

    /* renamed from: e */
    public static String m6528e(SparseIntArray sparseIntArray) {
        String str = "";
        if (sparseIntArray.size() > 0) {
            for (int i = 0; i < sparseIntArray.size(); i++) {
                int keyAt = sparseIntArray.keyAt(i);
                try {
                    str = str + keyAt + ":" + sparseIntArray.get(keyAt) + ";";
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
            }
        }
        return str;
    }

    /* renamed from: f */
    public static String m6529f(PingResult pingResult) {
        int i = (int) pingResult.min;
        String m4805l = AbstractC9327Mm1.m4805l(i, "|Ping=");
        if (i < 0 || i > 2000) {
            return AbstractC0804Lz.m4593j(AbstractC0804Lz.m4593j(m4805l, "|TestStatus=ERROR|ERROR=No Conn"), "|RETRY");
        }
        String str = m4805l + "|Ping=" + i;
        StringBuilder sb = new StringBuilder();
        Iterator<Float> it = pingResult.array.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(":");
        }
        if (sb.length() > 0) {
            str = str + "|PingSamples=" + ((Object) sb);
        }
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, "|Jitter=");
        m4816w.append(Sw2.m6838c(pingResult.array));
        return m4816w.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3 A[Catch: Exception -> 0x00b8, TRY_LEAVE, TryCatch #0 {Exception -> 0x00b8, blocks: (B:2:0x0000, B:4:0x0010, B:6:0x0013, B:8:0x001d, B:10:0x003b, B:11:0x0025, B:13:0x002f, B:17:0x003e, B:19:0x0044, B:21:0x004d, B:24:0x005c, B:27:0x006b, B:30:0x0078, B:32:0x00b3, B:42:0x007e, B:39:0x0098, B:43:0x0071, B:44:0x0062, B:45:0x0053), top: B:1:0x0000, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m6530g(java.lang.String r6) {
        /*
            java.lang.String r0 = "|"
            java.lang.String r0 = java.util.regex.Pattern.quote(r0)     // Catch: java.lang.Exception -> Lb8
            java.lang.String[] r6 = r6.split(r0)     // Catch: java.lang.Exception -> Lb8
            java.lang.String r0 = ""
            r1 = 1024(0x400, float:1.435E-42)
            r2 = 0
            r3 = r0
        L10:
            int r4 = r6.length     // Catch: java.lang.Exception -> Lb8
            if (r2 >= r4) goto L3e
            r4 = r6[r2]     // Catch: java.lang.Exception -> Lb8
            java.lang.String r5 = "url="
            boolean r4 = r4.startsWith(r5)     // Catch: java.lang.Exception -> Lb8
            if (r4 == 0) goto L25
            r3 = r6[r2]     // Catch: java.lang.Exception -> Lb8
            r4 = 4
            java.lang.String r3 = r3.substring(r4)     // Catch: java.lang.Exception -> Lb8
            goto L3b
        L25:
            r4 = r6[r2]     // Catch: java.lang.Exception -> Lb8
            java.lang.String r5 = "maxBytes="
            boolean r4 = r4.startsWith(r5)     // Catch: java.lang.Exception -> Lb8
            if (r4 == 0) goto L3b
            r1 = r6[r2]     // Catch: java.lang.Exception -> Lb8
            r4 = 9
            java.lang.String r1 = r1.substring(r4)     // Catch: java.lang.Exception -> Lb8
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Exception -> Lb8
        L3b:
            int r2 = r2 + 1
            goto L10
        L3e:
            boolean r6 = r3.isEmpty()     // Catch: java.lang.Exception -> Lb8
            if (r6 != 0) goto L4a
            long r4 = (long) r1     // Catch: java.lang.Exception -> Lb8
            java.lang.String r6 = m6540q(r3, r4)     // Catch: java.lang.Exception -> Lb8
            goto L4b
        L4a:
            r6 = r0
        L4b:
            if (r6 == 0) goto L53
            boolean r2 = r6.isEmpty()     // Catch: java.lang.Exception -> Lb8
            if (r2 == 0) goto L5a
        L53:
            java.lang.String r6 = "https://probeapilogger.speedcheckerapi.com/ip"
            long r2 = (long) r1     // Catch: java.lang.Exception -> Lb8
            java.lang.String r6 = m6540q(r6, r2)     // Catch: java.lang.Exception -> Lb8
        L5a:
            if (r6 == 0) goto L62
            boolean r2 = r6.isEmpty()     // Catch: java.lang.Exception -> Lb8
            if (r2 == 0) goto L69
        L62:
            java.lang.String r6 = "http://checkip.amazonaws.com"
            long r2 = (long) r1     // Catch: java.lang.Exception -> Lb8
            java.lang.String r6 = m6540q(r6, r2)     // Catch: java.lang.Exception -> Lb8
        L69:
            if (r6 == 0) goto L71
            boolean r2 = r6.isEmpty()     // Catch: java.lang.Exception -> Lb8
            if (r2 == 0) goto L78
        L71:
            java.lang.String r6 = "https://api.ipify.org"
            long r1 = (long) r1     // Catch: java.lang.Exception -> Lb8
            java.lang.String r6 = m6540q(r6, r1)     // Catch: java.lang.Exception -> Lb8
        L78:
            java.net.InetAddress r6 = java.net.InetAddress.getByName(r6)     // Catch: java.lang.SecurityException -> L7d java.net.UnknownHostException -> L97 java.lang.Exception -> Lb8
            goto Lb1
        L7d:
            r6 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb8
            r1.<init>()     // Catch: java.lang.Exception -> Lb8
            java.lang.String r2 = "@ ProbeCommands::GetPublicIP(): SecurityException IP -> "
            r1.append(r2)     // Catch: java.lang.Exception -> Lb8
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Exception -> Lb8
            r1.append(r6)     // Catch: java.lang.Exception -> Lb8
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> Lb8
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r6)     // Catch: java.lang.Exception -> Lb8
            goto Lb0
        L97:
            r6 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb8
            r1.<init>()     // Catch: java.lang.Exception -> Lb8
            java.lang.String r2 = "@ ProbeCommands::GetPublicIP(): UnknownHostException IP -> "
            r1.append(r2)     // Catch: java.lang.Exception -> Lb8
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Exception -> Lb8
            r1.append(r6)     // Catch: java.lang.Exception -> Lb8
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> Lb8
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r6)     // Catch: java.lang.Exception -> Lb8
        Lb0:
            r6 = 0
        Lb1:
            if (r6 == 0) goto Ld0
            java.lang.String r0 = r6.getHostAddress()     // Catch: java.lang.Exception -> Lb8
            goto Ld0
        Lb8:
            r6 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "|ERROR="
            r0.<init>(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ProbeCommands:GetPublicIP"
            com.speedchecker.android.sdk.Public.EDebug.m27041l(r6, r1)
        Ld0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6530g(java.lang.String):java.lang.String");
    }

    /* renamed from: h */
    public static String m6531h(String str, long j) {
        String str2;
        InetSocketAddress inetSocketAddress;
        Socket socket;
        int i;
        boolean z;
        String str3;
        int parseInt;
        String str4 = "";
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            int i2 = 128;
            int i3 = 80;
            int i4 = 3;
            int i5 = 15000;
            double d = 300.0d;
            int i6 = 56;
            boolean z2 = true;
            boolean z3 = false;
            int i7 = 1;
            int i8 = 5000;
            boolean z4 = true;
            boolean z5 = false;
            boolean z6 = false;
            String str5 = "";
            for (int i9 = 0; i9 < split.length; i9++) {
                if (split[i9].startsWith("host=")) {
                    str5 = split[i9].substring(5);
                } else if (split[i9].startsWith("count=")) {
                    int parseInt2 = Integer.parseInt(split[i9].substring(6));
                    i4 = parseInt2;
                    i5 = parseInt2 * i8;
                } else {
                    if (split[i9].startsWith("timeout=")) {
                        i8 = Integer.parseInt(split[i9].substring(8));
                        parseInt = i4 * i8;
                    } else if (split[i9].startsWith("deadline=")) {
                        parseInt = Integer.parseInt(split[i9].substring(9));
                    } else if (split[i9].startsWith("sleep=")) {
                        d = Double.parseDouble(split[i9].substring(6));
                    } else if (split[i9].startsWith("ttl=")) {
                        i2 = Integer.parseInt(split[i9].substring(4));
                    } else if (split[i9].startsWith("ttlStart=")) {
                        i7 = Integer.parseInt(split[i9].substring(9));
                    } else if (split[i9].startsWith("bufferSize=")) {
                        i6 = Integer.parseInt(split[i9].substring(11));
                    } else if (split[i9].startsWith("resolve=")) {
                        z4 = split[i9].substring(8).equals("1");
                    } else if (split[i9].startsWith("ipv4only=")) {
                        z2 = split[i9].substring(9).equals("1");
                        z3 = !z2;
                    } else if (split[i9].startsWith("ipv6only=")) {
                        z3 = split[i9].substring(9).equals("1");
                        z2 = !z3;
                    } else if (split[i9].startsWith("mtu=")) {
                        z5 = split[i9].substring(4).equals("1");
                    } else if (split[i9].startsWith("tcpPort=")) {
                        i3 = Integer.parseInt(split[i9].substring(8));
                        z6 = true;
                    }
                    i5 = parseInt;
                }
            }
            String m6535l = m6535l(str5, z2, z3);
            if (m6535l.isEmpty() || m6535l.startsWith("|ERROR=")) {
                return m6535l;
            }
            if (m6535l.equals(str5)) {
                str5 = InetAddress.getByName(m6535l).getCanonicalHostName();
            }
            String str6 = "ip=" + m6535l + "|hostname=" + str5;
            int i10 = 0;
            while (true) {
                if (i7 >= i2) {
                    str2 = m6535l;
                    break;
                }
                double d2 = d;
                try {
                    boolean z7 = z4;
                    String str7 = m6535l;
                    int i11 = i7;
                    int i12 = i6;
                    int i13 = i8;
                    Ping m6541r = m6541r(str7, InetAddress.getByName(m6535l), 1, i13, i8, d2, i11, i12, z7, z3);
                    str2 = str7;
                    i6 = i12;
                    int i14 = i10 + m6541r.Sent;
                    if (m6541r.ReplyAddress.isEmpty()) {
                        i8 = i13;
                        i = i2;
                        d = d2;
                        z = z3;
                        str6 = str6 + "|ip=#hostname=#mtu=#rttl=" + m6541r.RTTL + "#pings=" + m6541r.Times.toString().replace(C5126m4.j.f36037d, "").replace(C5126m4.j.f36039e, "").replace(", ", ",");
                        if (!m6541r.Error.isEmpty()) {
                            str6 = str6 + "|ERROR=" + m6541r.Error;
                        }
                    } else {
                        if (z5) {
                            String str8 = m6541r.ReplyAddress;
                            i = i2;
                            str3 = m6534k(str8, InetAddress.getByName(str8), i13, i13, z3);
                        } else {
                            i = i2;
                            str3 = "";
                        }
                        String str9 = m6541r.ReplyAddress;
                        i8 = i13;
                        d = d2;
                        z = z3;
                        Ping m6541r2 = m6541r(str9, InetAddress.getByName(str9), i4, i8, i5, d, i, i6, z7, z);
                        z7 = z7;
                        int i15 = i14 + m6541r2.Sent;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str6);
                        i14 = i15;
                        sb.append("|ip=");
                        sb.append(m6541r.ReplyAddress);
                        sb.append("#hostname=");
                        sb.append(m6541r.ReplyHostname);
                        sb.append("#mtu=");
                        sb.append(str3);
                        sb.append("#rttl=");
                        sb.append(m6541r2.RTTL);
                        sb.append("#pings=");
                        sb.append(m6541r2.Times.toString().replace(C5126m4.j.f36037d, "").replace(C5126m4.j.f36039e, "").replace(", ", ","));
                        str6 = sb.toString();
                    }
                    i10 = i14;
                    if (m6541r.Status.equals("OK") || m6541r.Result.isEmpty()) {
                        break;
                    }
                    i7 = i11 + 1;
                    m6535l = str2;
                    i2 = i;
                    z3 = z;
                    z4 = z7;
                } catch (Exception e) {
                    e = e;
                    str4 = str6;
                    StringBuilder m4816w = AbstractC9327Mm1.m4816w(str4, "|ERROR=");
                    m4816w.append(e.getMessage());
                    String sb2 = m4816w.toString();
                    EDebug.m27041l(e, "ProbeCommands:GetTraceRoute");
                    return sb2;
                }
            }
            str4 = str6 + "|bandwidth=" + ((i6 + 28) * i10 * 2);
            if (!z6) {
                return str4;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str4);
            sb3.append("|TCP=");
            sb3.append(str2);
            sb3.append("#");
            long j2 = -1;
            try {
                inetSocketAddress = new InetSocketAddress(str2, i3);
                socket = new Socket();
            } catch (Exception e2) {
                EDebug.m27041l(e2, "ProbeCommands:GetTCPConnectionTime");
            }
            try {
                long currentTimeMillis = System.currentTimeMillis();
                socket.connect(inetSocketAddress, 5000);
                j2 = System.currentTimeMillis();
                j2 -= currentTimeMillis;
                socket.close();
                sb3.append(Long.toString(j2));
                return sb3.toString();
            } catch (Throwable th) {
                socket.close();
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            StringBuilder m4816w2 = AbstractC9327Mm1.m4816w(str4, "|ERROR=");
            m4816w2.append(e.getMessage());
            String sb22 = m4816w2.toString();
            EDebug.m27041l(e, "ProbeCommands:GetTraceRoute");
            return sb22;
        }
    }

    /* renamed from: i */
    public static String m6532i(String str, C11254hL1 c11254hL1) {
        C12863rA2 m6515G;
        if (c11254hL1 == null && (m6515G = m6515G()) != null && m6515G.f55991a) {
            return "|RETRY|ERROR=DetectedActiveTraffic|RxSpeed=" + m6515G.f55992b + "|TxSpeed=" + m6515G.f55993c;
        }
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            String str2 = "159.223.21.76";
            int i = AbstractC12664py2.f55239a;
            long j = 10000;
            int i2 = 50001;
            int i3 = 50002;
            long j2 = 2000;
            int i4 = 3;
            long j3 = 10000;
            for (int i5 = 0; i5 < split.length; i5++) {
                if (split[i5].startsWith("serverIP=")) {
                    str2 = split[i5].substring(9);
                } else if (split[i5].startsWith("callAttemptCount=")) {
                    i4 = Integer.parseInt(split[i5].substring(17));
                } else if (split[i5].startsWith("callDuration=")) {
                    j2 = Long.parseLong(split[i5].substring(13));
                } else if (split[i5].startsWith("sipPort=")) {
                    i3 = Integer.parseInt(split[i5].substring(8));
                } else if (split[i5].startsWith("sipTimeout=")) {
                    j = Long.parseLong(split[i5].substring(11));
                } else if (split[i5].startsWith("payloadTypeValue=")) {
                    i = Integer.parseInt(split[i5].substring(17));
                } else if (split[i5].startsWith("rtpPort=")) {
                    i2 = Integer.parseInt(split[i5].substring(8));
                } else if (split[i5].startsWith("rtpTimeout=")) {
                    j3 = Long.parseLong(split[i5].substring(11));
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("server_address", str2);
            bundle.putString("count", i4 + "");
            bundle.putString("call_duration_ms", j2 + "");
            bundle.putString("port_sip", i3 + "");
            bundle.putString("sip_timeout_ms", j + "");
            bundle.putString("to", "sip:test2@speedchecker.com");
            bundle.putString(Constants.MessagePayloadKeys.FROM, "sip:test1@speedchecker.com;tag=9fxced76sl");
            bundle.putString("via", "SIP/2.0/UDP client.speedchecker.com:" + i3);
            bundle.putString("param_payload_type_value", i + "");
            bundle.putString("port_rtp", i2 + "");
            bundle.putString("rtp_timeout_ms", j3 + "");
            JSONObject jSONObject = new JSONObject(new C9696Ti0().m7080j(new Hw2(bundle).m3381a(c11254hL1 == null ? new C9695Th1() : c11254hL1)));
            jSONObject.put("taskServerIP", str2);
            jSONObject.put("taskSipPort", i3);
            jSONObject.put("taskRtpPort", i2);
            return "" + jSONObject.toString();
        } catch (Exception e) {
            EDebug.m27040l(e);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0271 A[RETURN] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m6533j(java.lang.String r24, java.lang.String r25, int r26, long r27, long r29, long r31, boolean r33) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6533j(java.lang.String, java.lang.String, int, long, long, long, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0 A[EDGE_INSN: B:44:0x00f0->B:45:0x00f0 BREAK  A[LOOP:1: B:19:0x00ba->B:37:0x00ba], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f9 A[Catch: Exception -> 0x00ed, TryCatch #0 {Exception -> 0x00ed, blocks: (B:20:0x00ba, B:45:0x00f0, B:47:0x00f9, B:48:0x0107, B:50:0x010d, B:53:0x011c, B:58:0x012e, B:42:0x00e9, B:24:0x00c4, B:29:0x00cc, B:32:0x00d4, B:35:0x00da), top: B:19:0x00ba, inners: #1 }] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m6534k(java.lang.String r8, java.net.InetAddress r9, int r10, int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6534k(java.lang.String, java.net.InetAddress, int, int, boolean):java.lang.String");
    }

    /* renamed from: l */
    public static String m6535l(String str, boolean z, boolean z2) {
        if (z && z2) {
            return "";
        }
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            if (allByName == null || allByName.length <= 0) {
                return "";
            }
            for (int i = 0; i < allByName.length; i++) {
                if ((!z && !z2) || ((z && allByName[i].getClass() == Inet4Address.class) || (z2 && allByName[i].getClass() == Inet6Address.class))) {
                    return allByName[i].getHostAddress();
                }
            }
            return "";
        } catch (Exception e) {
            String str2 = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "ProbeCommands:GetFirstHostIPAddress");
            return str2;
        }
    }

    /* renamed from: m */
    public static String m6536m(InetAddress inetAddress, int i, int i2) {
        try {
            Socket socket = new Socket();
            boolean z = true;
            socket.setTcpNoDelay(true);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddress, i);
            long currentTimeMillis = System.currentTimeMillis();
            try {
                socket.connect(inetSocketAddress, i2);
            } catch (SocketTimeoutException unused) {
                z = false;
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            boolean isConnected = socket.isConnected();
            socket.close();
            StringBuilder sb = new StringBuilder();
            sb.append(currentTimeMillis2 - currentTimeMillis);
            String str = "";
            sb.append(isConnected ? "" : "|CONNECTED=0");
            if (!z) {
                str = "|TIMEOUT=1";
            }
            sb.append(str);
            return sb.toString();
        } catch (Exception e) {
            EDebug.m27041l(e, "ProbeCommands:GetTCPPing");
            return C5290s7.f37254e + e.getMessage();
        }
    }

    /* renamed from: n */
    public static void m6537n(Context context, SparseIntArray sparseIntArray) {
        Thread thread = new Thread(new RunnableC12529p80(context, false, sparseIntArray, 29));
        f13544b = thread;
        thread.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017d, code lost:
    
        r0 = 0;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0182, code lost:
    
        if (r0 >= 10) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0184, code lost:
    
        r5 = r12[r0];
        r1 = r1 + r5.f8287d;
        r5.f8288e = java.lang.Boolean.TRUE;
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0193, code lost:
    
        if (r34 != 1) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0195, code lost:
    
        r0 = p000.Sw2.m6844i(r35, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a0, code lost:
    
        r3 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a7, code lost:
    
        if (r3 >= r0.size()) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a9, code lost:
    
        r8 = r8 + ((java.lang.Long) r0.get(r3)).longValue();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e3, code lost:
    
        return new java.lang.Double[]{java.lang.Double.valueOf((r8 / r0.size()) / r19), java.lang.Double.valueOf(java.lang.System.currentTimeMillis() - (r6 * 1.0d)), java.lang.Double.valueOf(r1 / 1024.0d), java.lang.Double.valueOf(r13)};
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x019c, code lost:
    
        r0 = p000.Sw2.m6822G(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00ba, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00bb, code lost:
    
        if (r1 >= r4) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00bd, code lost:
    
        r5[r1].f8288e = java.lang.Boolean.TRUE;
        r1 = r1 + 1;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Double[] m6538o(com.speedchecker.android.sdk.Public.Server r25, com.speedchecker.android.sdk.Public.Model.ServerInfo r26, java.util.ArrayList r27, java.util.ArrayList r28, int r29, boolean r30, int r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6538o(com.speedchecker.android.sdk.Public.Server, com.speedchecker.android.sdk.Public.Model.ServerInfo, java.util.ArrayList, java.util.ArrayList, int, boolean, int, int, int, int, int):java.lang.Double[]");
    }

    /* renamed from: p */
    public static Double[] m6539p(Server server, ServerInfo serverInfo, ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7) {
        String str;
        InterfaceC12824qx2[] interfaceC12824qx2Arr;
        double max;
        double d;
        long size;
        int i8;
        int i9 = i;
        ArrayList arrayList3 = new ArrayList();
        if (serverInfo != null) {
            str = serverInfo.upload;
        } else {
            Integer num = server.f41267Id;
            str = (num == null || num.intValue() != 0) ? server.Scheme + "://" + server.Domain + server.UploadFolderPath + "upload." + server.Script : server.CustomUploadURL;
        }
        InterfaceC12824qx2[] interfaceC12824qx2Arr2 = new InterfaceC12824qx2[10];
        boolean z2 = true;
        if (i5 == 0) {
            for (int i10 = 0; i10 < 10; i10++) {
                StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, "?getId=");
                m4816w.append(UUID.randomUUID().toString());
                interfaceC12824qx2Arr2[i10] = new Ry2(i10, m4816w.toString());
            }
        } else if (i5 == 1) {
            for (int i11 = 0; i11 < 10; i11++) {
                interfaceC12824qx2Arr2[i11] = new Az2(i11, server.Domain);
            }
        } else if (i5 == 2) {
            for (int i12 = 0; i12 < 10; i12++) {
                interfaceC12824qx2Arr2[i12] = new C11360hz2(i12, server.Domain);
            }
        }
        for (int i13 = 0; i13 < i9; i13++) {
            interfaceC12824qx2Arr2[i13].start();
        }
        boolean z3 = false;
        while (!z3) {
            z3 = true;
            for (int i14 = 0; i14 < i9; i14++) {
                z3 = z3 && interfaceC12824qx2Arr2[i14].mo411d();
            }
        }
        for (int i15 = 0; i15 < i9; i15++) {
            interfaceC12824qx2Arr2[i15].mo408a();
        }
        long currentTimeMillis = System.currentTimeMillis() + i3;
        boolean z4 = false;
        while (!z4) {
            int i16 = 0;
            while (true) {
                if (i16 >= i9) {
                    break;
                }
                if (interfaceC12824qx2Arr2[i16].mo407a() != 0) {
                    z4 = true;
                    break;
                }
                if (System.currentTimeMillis() > currentTimeMillis) {
                    for (int i17 = 0; i17 < 10; i17++) {
                        interfaceC12824qx2Arr2[i17].mo409b();
                    }
                    return null;
                }
                i16++;
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        long j = currentTimeMillis2;
        long j2 = 0;
        while (true) {
            try {
                Sw2.m6848m(i4);
                long currentTimeMillis3 = System.currentTimeMillis();
                boolean z5 = z2;
                long j3 = 0;
                for (int i18 = 0; i18 < i9; i18++) {
                    z5 = (z5 && interfaceC12824qx2Arr2[i18].mo410c()) ? z2 : false;
                    j3 += interfaceC12824qx2Arr2[i18].mo407a();
                }
                long j4 = currentTimeMillis3 - currentTimeMillis2;
                long j5 = (j3 * 8) / j4;
                interfaceC12824qx2Arr = interfaceC12824qx2Arr2;
                long j6 = i2;
                int i19 = (int) ((100 * j4) / j6);
                long j7 = j3 - j2;
                arrayList3.add(Long.valueOf((8 * j7) / (currentTimeMillis3 - j)));
                arrayList.add(Long.valueOf(j7));
                long j8 = 0;
                for (int i20 = 0; i20 < arrayList3.size(); i20++) {
                    j8 += ((Long) arrayList3.get(i20)).longValue();
                }
                max = Math.max(j5, j8 / arrayList3.size()) / 1000.0d;
                if (i19 < 40 || !z) {
                    d = 1000.0d;
                } else {
                    d = 1000.0d;
                    if (max / 90 > i9 && (i8 = i9 + 1) < 10) {
                        for (int i21 = 0; i21 < i8; i21++) {
                            if (interfaceC12824qx2Arr[i21].getState() == Thread.State.NEW) {
                                interfaceC12824qx2Arr[i21].start();
                                interfaceC12824qx2Arr[i21].mo408a();
                            }
                        }
                        i9 = i8;
                    }
                }
                Ry2.m6553b(Integer.valueOf(((int) max) * 16384));
                arrayList2.add(Integer.valueOf(i9));
                if (j4 >= j6) {
                    for (int i22 = 0; i22 < i9; i22++) {
                        interfaceC12824qx2Arr[i22].mo409b();
                    }
                }
                if (z5) {
                    break;
                }
                j = currentTimeMillis3;
                j2 = j3;
                interfaceC12824qx2Arr2 = interfaceC12824qx2Arr;
                z2 = true;
            } catch (Exception unused) {
                return null;
            }
        }
        long j9 = 0;
        for (int i23 = 0; i23 < 10; i23++) {
            j9 += interfaceC12824qx2Arr[i23].mo407a();
            interfaceC12824qx2Arr[i23].mo409b();
        }
        if (i6 != 1) {
            if (i5 == 2) {
                ArrayList m6822G = Sw2.m6822G(arrayList3);
                long j10 = 0;
                for (int i24 = 0; i24 < m6822G.size(); i24++) {
                    j10 += ((Long) m6822G.get(i24)).longValue();
                }
                size = j10 / m6822G.size();
            }
            return new Double[]{Double.valueOf(max), Double.valueOf(System.currentTimeMillis() - (currentTimeMillis2 * 1.0d)), Double.valueOf(j9 / 1024.0d), Double.valueOf(i9)};
        }
        ArrayList m6844i = Sw2.m6844i(i7, arrayList3);
        long j11 = 0;
        for (int i25 = 0; i25 < m6844i.size(); i25++) {
            j11 += ((Long) m6844i.get(i25)).longValue();
        }
        size = j11 / m6844i.size();
        max = size / d;
        return new Double[]{Double.valueOf(max), Double.valueOf(System.currentTimeMillis() - (currentTimeMillis2 * 1.0d)), Double.valueOf(j9 / 1024.0d), Double.valueOf(i9)};
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0088, code lost:
    
        com.speedchecker.android.sdk.Public.EDebug.m27039l("ProbeCommands:GetHTTPGETFullResponse:MAXBYTES: %d:%d", java.lang.Long.valueOf(r5), java.lang.Long.valueOf(r11));
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m6540q(java.lang.String r10, long r11) {
        /*
            java.lang.String r0 = "ProbeCommands:GetHTTPGETFullResponse"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.Exception -> L45
            r3.<init>(r10)     // Catch: java.lang.Exception -> L45
            java.net.URLConnection r10 = r3.openConnection()     // Catch: java.lang.Exception -> L45
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch: java.lang.Exception -> L45
            boolean r3 = r10 instanceof javax.net.ssl.HttpsURLConnection     // Catch: java.lang.Exception -> L45
            r4 = 1
            if (r3 == 0) goto L47
            r3 = r10
            javax.net.ssl.HttpsURLConnection r3 = (javax.net.ssl.HttpsURLConnection) r3     // Catch: java.lang.Exception -> L45
            pw2 r5 = new pw2     // Catch: java.lang.Exception -> L45
            r6 = 2
            r5.<init>(r6)     // Catch: java.lang.Exception -> L45
            r3.setHostnameVerifier(r5)     // Catch: java.lang.Exception -> L45
            rw2 r3 = new rw2     // Catch: java.lang.Exception -> L45
            r5 = 3
            r3.<init>(r5)     // Catch: java.lang.Exception -> L45
            javax.net.ssl.TrustManager[] r5 = new javax.net.ssl.TrustManager[r4]     // Catch: java.lang.Exception -> L45
            r5[r2] = r3     // Catch: java.lang.Exception -> L45
            java.lang.String r3 = "TLS"
            javax.net.ssl.SSLContext r3 = javax.net.ssl.SSLContext.getInstance(r3)     // Catch: java.lang.Exception -> L45
            java.security.SecureRandom r6 = new java.security.SecureRandom     // Catch: java.lang.Exception -> L45
            r6.<init>()     // Catch: java.lang.Exception -> L45
            r7 = 0
            r3.init(r7, r5, r6)     // Catch: java.lang.Exception -> L45
            javax.net.ssl.SSLSocketFactory r3 = r3.getSocketFactory()     // Catch: java.lang.Exception -> L45
            javax.net.ssl.HttpsURLConnection.setDefaultSSLSocketFactory(r3)     // Catch: java.lang.Exception -> L45
            goto L47
        L45:
            r10 = move-exception
            goto Laa
        L47:
            r10.setDoInput(r4)     // Catch: java.lang.Exception -> L45
            r10.setDoOutput(r2)     // Catch: java.lang.Exception -> L45
            r3 = 5000(0x1388, float:7.006E-42)
            r10.setConnectTimeout(r3)     // Catch: java.lang.Exception -> L45
            r10.setReadTimeout(r3)     // Catch: java.lang.Exception -> L45
            java.lang.String r3 = "GET"
            r10.setRequestMethod(r3)     // Catch: java.lang.Exception -> L45
            r10.setDefaultUseCaches(r2)     // Catch: java.lang.Exception -> L45
            r10.setUseCaches(r2)     // Catch: java.lang.Exception -> L45
            java.lang.String r3 = "Connection"
            java.lang.String r4 = "close"
            r10.setRequestProperty(r3, r4)     // Catch: java.lang.Exception -> L45
            java.io.InputStream r3 = r10.getInputStream()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            r4 = 8192(0x2000, float:1.14794E-41)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            r5 = 0
        L71:
            int r7 = r3.read(r4)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            r8 = -1
            if (r7 == r8) goto L9e
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            java.lang.String r9 = "UTF-8"
            r8.<init>(r4, r2, r7, r9)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            r1.append(r8)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            long r7 = (long) r7     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            long r5 = r5 + r7
            int r7 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r7 < 0) goto L71
            java.lang.String r3 = "ProbeCommands:GetHTTPGETFullResponse:MAXBYTES: %d:%d"
            java.lang.Long r4 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            java.lang.Long r5 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            com.speedchecker.android.sdk.Public.EDebug.m27039l(r3, r4)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> L9c
            goto L9e
        L9a:
            r3 = move-exception
            goto La6
        L9c:
            r3 = move-exception
            goto La2
        L9e:
            r10.disconnect()     // Catch: java.lang.Exception -> L45
            goto Lad
        La2:
            com.speedchecker.android.sdk.Public.EDebug.m27041l(r3, r0)     // Catch: java.lang.Throwable -> L9a
            goto L9e
        La6:
            r10.disconnect()     // Catch: java.lang.Exception -> L45
            throw r3     // Catch: java.lang.Exception -> L45
        Laa:
            com.speedchecker.android.sdk.Public.EDebug.m27041l(r10, r0)
        Lad:
            int r10 = r1.length()
            long r3 = (long) r10
            int r10 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r10 <= 0) goto Lbc
            int r10 = (int) r11
            java.lang.String r10 = r1.substring(r2, r10)
            return r10
        Lbc:
            java.lang.String r10 = r1.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6540q(java.lang.String, long):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0306 A[Catch: all -> 0x0179, TryCatch #3 {all -> 0x0179, blocks: (B:138:0x016c, B:38:0x0184, B:40:0x018c, B:41:0x01ad, B:43:0x01b3, B:45:0x01bb, B:47:0x01c2, B:61:0x01eb, B:64:0x01f8, B:66:0x0200, B:68:0x0207, B:69:0x022b, B:70:0x0214, B:72:0x0217, B:74:0x0221, B:75:0x0237, B:77:0x023f, B:79:0x0247, B:80:0x024f, B:82:0x0258, B:85:0x0266, B:87:0x0269, B:90:0x0272, B:92:0x0275, B:94:0x027f, B:95:0x0289, B:97:0x0291, B:98:0x0300, B:99:0x02bf, B:101:0x02d4, B:102:0x0306, B:104:0x0310, B:105:0x031a, B:107:0x031d, B:109:0x0327), top: B:137:0x016c }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0405 A[EDGE_INSN: B:145:0x0405->B:146:0x0405 BREAK  A[LOOP:1: B:29:0x0146->B:54:0x03e2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0419 A[Catch: all -> 0x0402, TryCatch #0 {all -> 0x0402, blocks: (B:5:0x0043, B:9:0x005e, B:54:0x03e2, B:57:0x03c1, B:146:0x0405, B:147:0x0413, B:149:0x0419, B:151:0x0425, B:153:0x042b, B:156:0x042e, B:158:0x0432, B:159:0x0434, B:162:0x0442, B:163:0x0464, B:165:0x046a, B:167:0x048c), top: B:4:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0432 A[Catch: all -> 0x0402, TryCatch #0 {all -> 0x0402, blocks: (B:5:0x0043, B:9:0x005e, B:54:0x03e2, B:57:0x03c1, B:146:0x0405, B:147:0x0413, B:149:0x0419, B:151:0x0425, B:153:0x042b, B:156:0x042e, B:158:0x0432, B:159:0x0434, B:162:0x0442, B:163:0x0464, B:165:0x046a, B:167:0x048c), top: B:4:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x046a A[Catch: all -> 0x0402, LOOP:4: B:163:0x0464->B:165:0x046a, LOOP_END, TryCatch #0 {all -> 0x0402, blocks: (B:5:0x0043, B:9:0x005e, B:54:0x03e2, B:57:0x03c1, B:146:0x0405, B:147:0x0413, B:149:0x0419, B:151:0x0425, B:153:0x042b, B:156:0x042e, B:158:0x0432, B:159:0x0434, B:162:0x0442, B:163:0x0464, B:165:0x046a, B:167:0x048c), top: B:4:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x048c A[EDGE_INSN: B:166:0x048c->B:167:0x048c BREAK  A[LOOP:4: B:163:0x0464->B:165:0x046a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018c A[Catch: all -> 0x0179, TryCatch #3 {all -> 0x0179, blocks: (B:138:0x016c, B:38:0x0184, B:40:0x018c, B:41:0x01ad, B:43:0x01b3, B:45:0x01bb, B:47:0x01c2, B:61:0x01eb, B:64:0x01f8, B:66:0x0200, B:68:0x0207, B:69:0x022b, B:70:0x0214, B:72:0x0217, B:74:0x0221, B:75:0x0237, B:77:0x023f, B:79:0x0247, B:80:0x024f, B:82:0x0258, B:85:0x0266, B:87:0x0269, B:90:0x0272, B:92:0x0275, B:94:0x027f, B:95:0x0289, B:97:0x0291, B:98:0x0300, B:99:0x02bf, B:101:0x02d4, B:102:0x0306, B:104:0x0310, B:105:0x031a, B:107:0x031d, B:109:0x0327), top: B:137:0x016c }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0258 A[Catch: all -> 0x0179, TRY_LEAVE, TryCatch #3 {all -> 0x0179, blocks: (B:138:0x016c, B:38:0x0184, B:40:0x018c, B:41:0x01ad, B:43:0x01b3, B:45:0x01bb, B:47:0x01c2, B:61:0x01eb, B:64:0x01f8, B:66:0x0200, B:68:0x0207, B:69:0x022b, B:70:0x0214, B:72:0x0217, B:74:0x0221, B:75:0x0237, B:77:0x023f, B:79:0x0247, B:80:0x024f, B:82:0x0258, B:85:0x0266, B:87:0x0269, B:90:0x0272, B:92:0x0275, B:94:0x027f, B:95:0x0289, B:97:0x0291, B:98:0x0300, B:99:0x02bf, B:101:0x02d4, B:102:0x0306, B:104:0x0310, B:105:0x031a, B:107:0x031d, B:109:0x0327), top: B:137:0x016c }] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.speedchecker.android.sdk.Models.Probe.Ping m6541r(java.lang.String r22, java.net.InetAddress r23, int r24, int r25, int r26, double r27, int r29, int r30, boolean r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 1210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6541r(java.lang.String, java.net.InetAddress, int, int, int, double, int, int, boolean, boolean):com.speedchecker.android.sdk.Models.Probe.Ping");
    }

    /* renamed from: s */
    public static String m6542s(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return "|ERROR=PermissionDenied-android.permission.ACCESS_NETWORK_STATE";
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return "";
            }
            return activeNetworkInfo.getTypeName() + C5626m.f40461ad + activeNetworkInfo.getSubtypeName() + C5626m.f40461ad + activeNetworkInfo.getState() + C5626m.f40461ad + activeNetworkInfo.getExtraInfo();
        } catch (Exception e) {
            String str = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "ProbeCommands:GetActiveNetworkInfo");
            return str;
        }
    }

    /* renamed from: t */
    public static String m6543t(Context context, String str) {
        String sb;
        C12371oA2 c12371oA2;
        if (!Sw2.m6824I(context)) {
            return "|ERROR=No connection";
        }
        C12863rA2 m6515G = m6515G();
        if (m6515G != null && m6515G.f55991a) {
            return "|RETRY|ERROR=DetectedActiveTraffic|RxSpeed=" + m6515G.f55992b + "|TxSpeed=" + m6515G.f55993c;
        }
        String[] split = str.split(Pattern.quote(C5626m.f40461ad));
        boolean z = false;
        for (int i = 0; i < split.length; i++) {
            if (split[i].startsWith("getAdditionalInfo=")) {
                z = split[i].substring(18).equals("1");
            }
        }
        try {
            c12371oA2 = new C12371oA2(context);
            c12371oA2.start();
            Thread.sleep(4000L);
            sb = c12371oA2.f53820f.isEmpty() ? "" : "|ERROR=" + c12371oA2.f53820f;
        } catch (Throwable th) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w("", "|ERROR=");
            m4816w.append(th.getMessage());
            sb = m4816w.toString();
            EDebug.m27040l(th);
        }
        if (c12371oA2.f53815a.isEmpty()) {
            return "|ERROR=Devices not found";
        }
        UPnPDevice m32951a = c12371oA2.m32951a(context);
        if (m32951a == null) {
            HashSet hashSet = c12371oA2.f53815a;
            if (hashSet != null && !hashSet.isEmpty()) {
                Iterator it = hashSet.iterator();
                if (it.hasNext()) {
                    m32951a = (UPnPDevice) it.next();
                }
            }
            m32951a = null;
        }
        if (m32951a != null) {
            sb = z ? sb + m32951a.toString() : ((((((sb + "|FriendlyName=" + m32951a.getFriendlyName()) + "|ModelName=" + m32951a.getModelName()) + "|ModelNumber=" + m32951a.getModelNumber()) + "|ModelURL=" + m32951a.getModelURL()) + "|ModelDescription=" + m32951a.getModelDescription()) + "|Manufacturer=" + m32951a.getManufacturer()) + "|ManufacturerURL=" + m32951a.getManufacturerURL();
        }
        return Sw2.m6842g(sb);
    }

    /* renamed from: u */
    public static String m6544u(String str) {
        String str2;
        String str3;
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            double d = 1000.0d;
            String str4 = null;
            String str5 = "";
            int i = 3;
            int i2 = 5000;
            int i3 = 25000;
            int i4 = 128;
            int i5 = 32;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (int i6 = 0; i6 < split.length; i6++) {
                if (split[i6].startsWith("host=")) {
                    str5 = split[i6].substring(5);
                }
                if (split[i6].startsWith("pingProtocol=")) {
                    str4 = split[i6].substring(13);
                } else if (split[i6].startsWith("count=")) {
                    i = Integer.parseInt(split[i6].substring(6));
                } else if (split[i6].startsWith("timeout=")) {
                    i2 = Integer.parseInt(split[i6].substring(8));
                } else if (split[i6].startsWith("sleep=")) {
                    d = Double.parseDouble(split[i6].substring(6));
                } else if (split[i6].startsWith("deadline=")) {
                    i3 = Integer.parseInt(split[i6].substring(9));
                } else if (split[i6].startsWith("ttl=")) {
                    i4 = Integer.parseInt(split[i6].substring(4));
                } else if (split[i6].startsWith("bufferSize=")) {
                    i5 = Integer.parseInt(split[i6].substring(11));
                } else if (split[i6].startsWith("resolve=")) {
                    z2 = split[i6].substring(8).equals("1");
                } else if (split[i6].startsWith("ipv4only=")) {
                    z3 = !split[i6].substring(9).equals("1");
                } else if (split[i6].startsWith("ipv6only=")) {
                    z3 = split[i6].substring(9).equals("1");
                } else if (split[i6].startsWith("verbose=")) {
                    z = split[i6].substring(8).equals("1");
                }
            }
            if ("TWAMP".equals(str4)) {
                PacketLossTwamp.runTest(str5, Integer.valueOf(i), 2112, Long.valueOf((long) d), 44);
                StringBuilder sb = new StringBuilder();
                PacketLossTwamp.Result result = PacketLossTwamp.lastResult;
                if (result == null) {
                    return "|TestStatus=ERROR|ERROR=No Conn";
                }
                Iterator<Long> it = result.pingSamples.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(":");
                }
                PacketLossTwamp.Result result2 = PacketLossTwamp.lastResult;
                int i7 = result2.jitter;
                int i8 = result2.ping;
                if (i7 > 2000) {
                    i7 = -1;
                }
                if (i8 > 2000) {
                    i8 = -1;
                }
                String str6 = "|Ping=" + i8 + "|Jitter=" + i7;
                if (sb.length() > 0) {
                    str6 = str6 + "|PingSamples=" + ((Object) sb);
                }
                return ((str6 + "|PacketDiscard=" + PacketLossTwamp.lastResult.packetDiscard) + "|PacketLoss=" + PacketLossTwamp.lastResult.packetLoss) + "|OutOfOrderCount=" + PacketLossTwamp.lastResult.outOfOrder;
            }
            if ("TCP".equals(str4)) {
                return m6529f(Rs2.m6483c(str5, Integer.valueOf(i), (long) d));
            }
            if ("HTTP".equals(str4)) {
                return m6529f(Rs2.m6486f(str5, Integer.valueOf(i), (long) d));
            }
            Ping m6541r = m6541r(str5, null, i, i2, i3, d, i4, i5, z2, z3);
            if (!m6541r.Error.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("|ERROR=");
                sb2.append(m6541r.Error);
                sb2.append(z ? "|text=" + AbstractC12809qs2.m33709c(m6541r.Result) : "");
                return sb2.toString();
            }
            String str7 = "ip=" + m6541r.Address + "|hostname=" + m6541r.Hostname + "|result=" + m6541r.Times.toString().replace(C5126m4.j.f36037d, "").replace(C5126m4.j.f36039e, "").replace(", ", ",");
            if (m6541r.Sent > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str7);
                Locale locale = Locale.US;
                int i9 = m6541r.Sent;
                int i10 = m6541r.Received;
                int i11 = m6541r.Sent - m6541r.Received;
                int i12 = m6541r.Sent;
                sb3.append("|packetStats=" + i9 + "," + i10 + "," + i11 + "," + (((i12 - m6541r.Received) * 100) / i12));
                str2 = sb3.toString();
            } else {
                str2 = str7 + "|packetStats=-,-,-,-";
            }
            String str8 = str2;
            if (m6541r.PingTimes.size() > 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str8);
                Locale locale2 = Locale.US;
                Double valueOf = Double.valueOf(m6541r.MinPing);
                Double valueOf2 = Double.valueOf(m6541r.AveragePing);
                Double valueOf3 = Double.valueOf(m6541r.MaxPing);
                Double valueOf4 = Double.valueOf(m6541r.StandardDeviation);
                double d2 = m6541r.MaxPing;
                sb4.append(String.format(locale2, "|rttStats=%.1f,%.1f,%.1f,%.1f,%d", valueOf, valueOf2, valueOf3, valueOf4, Integer.valueOf(d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? (int) (((d2 - m6541r.MinPing) * 100.0d) / d2) : 0)));
                str3 = sb4.toString();
            } else {
                str3 = str8 + "|rttStats=-,-,-,-,-";
            }
            String str9 = ((str3 + "|bandwidth=" + (m6541r.Sent * 2 * (i5 + 28))) + "|PacketDiscard=" + m6541r.packetDiscard) + "|OutOfOrderCount=" + m6541r.outOfOrderCount;
            if (!z) {
                return str9;
            }
            return str9 + "|text=" + AbstractC12809qs2.m33709c(m6541r.Result);
        } catch (Exception e) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w("", "|ERROR=");
            m4816w.append(e.getMessage());
            String sb5 = m4816w.toString();
            EDebug.m27041l(e, "ProbeCommands:GetPing");
            return sb5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m6545v() {
        /*
            java.lang.String r0 = "@ GetPOP() -> "
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.String r3 = "http://uk1.loadingtest.com/"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L36
            java.lang.String r3 = "HEAD"
            r2.setRequestMethod(r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.io.InputStream r3 = r2.getInputStream()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r3.close()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r3 = "CF-RAY"
            java.lang.String r3 = r2.getHeaderField(r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r4 = "-"
            java.lang.String[] r3 = r3.split(r4)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r4 = 1
            r0 = r3[r4]     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2.disconnect()
            return r0
        L2f:
            r0 = move-exception
            r1 = r2
            goto L51
        L32:
            r3 = move-exception
            goto L38
        L34:
            r0 = move-exception
            goto L51
        L36:
            r3 = move-exception
            r2 = r1
        L38:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r3.getMessage()     // Catch: java.lang.Throwable -> L2f
            r4.append(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L2f
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r0)     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L50
            r2.disconnect()
        L50:
            return r1
        L51:
            if (r1 == 0) goto L56
            r1.disconnect()
        L56:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rx2.m6545v():java.lang.String");
    }

    /* renamed from: w */
    public static String m6546w(Context context) {
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b);
            return wifiManager != null ? AbstractC12809qs2.m33709c(new C9696Ti0().m7080j(wifiManager.getDhcpInfo())) : "";
        } catch (Exception e) {
            String str = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "ProbeCommands:GetDHCPInfo");
            return str;
        }
    }

    /* renamed from: x */
    public static String m6547x(Context context, String str) {
        int i;
        String str2 = "";
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            String str3 = null;
            Integer num = null;
            Integer num2 = null;
            Integer num3 = null;
            Boolean bool = null;
            String str4 = null;
            Integer num4 = null;
            Integer num5 = null;
            Integer num6 = null;
            Integer num7 = null;
            int i2 = 0;
            boolean z = true;
            String str5 = null;
            while (i2 < split.length) {
                String[] strArr = split;
                if (split[i2].startsWith("host=")) {
                    str5 = strArr[i2].substring(5);
                } else if (strArr[i2].startsWith("protocol=")) {
                    str3 = strArr[i2].substring(9);
                } else if (strArr[i2].startsWith("sleep=")) {
                    num = Integer.valueOf(Integer.parseInt(strArr[i2].substring(6)));
                } else if (strArr[i2].startsWith("port=")) {
                    num3 = Integer.valueOf(Integer.parseInt(strArr[i2].substring(5)));
                } else if (strArr[i2].startsWith("testDuration=")) {
                    num2 = Integer.valueOf(Integer.parseInt(strArr[i2].substring(13)));
                } else {
                    if (strArr[i2].startsWith("routerPing=")) {
                        i = i2;
                        z = strArr[i].substring(11).equals("1");
                    } else {
                        i = i2;
                        if (strArr[i].startsWith("pingCount=")) {
                            num4 = Integer.valueOf(Integer.parseInt(strArr[i].substring(10)));
                        } else if (strArr[i].startsWith("pingTimeout=")) {
                            num5 = Integer.valueOf(Integer.parseInt(strArr[i].substring(12)));
                        } else if (strArr[i].startsWith("pingDeadline=")) {
                            num6 = Integer.valueOf(Integer.parseInt(strArr[i].substring(13)));
                        } else if (strArr[i].startsWith("pingSleep=")) {
                            num7 = Integer.valueOf(Integer.parseInt(strArr[i].substring(10)));
                        } else if (strArr[i].startsWith("tcpNoDelay=")) {
                            bool = Boolean.valueOf(strArr[i].substring(11).equals("1"));
                        } else if (strArr[i].startsWith("city=")) {
                            str4 = strArr[i].substring(5);
                        }
                    }
                    i2 = i + 1;
                    split = strArr;
                }
                i = i2;
                i2 = i + 1;
                split = strArr;
            }
            if (!str3.contentEquals("UDP") && !str3.contentEquals("TCP")) {
                str2 = "|ERROR=Wrong protocol -> " + str3;
            }
            C0688KJ c0688kj = new C0688KJ(1);
            c0688kj.f7847a.put("protocol", str3);
            if (str5 != null) {
                c0688kj.f7847a.put("host", str5);
            }
            if (num != null) {
                c0688kj.f7847a.put("sleep", num);
            }
            if (num2 != null) {
                c0688kj.f7847a.put("testDuration", num2);
            }
            if (num3 != null) {
                c0688kj.f7847a.put("port", num3);
            }
            if (bool != null) {
                c0688kj.f7847a.put("tcpNoDelay", bool);
            }
            if (str4 != null) {
                c0688kj.f7847a.put("city", str4);
            }
            c0688kj.f7847a.put("routerPing", Boolean.valueOf(z));
            if (num4 != null) {
                c0688kj.f7847a.put("pingCount", num4);
            }
            if (num5 != null) {
                c0688kj.f7847a.put("pingTimeout", num5);
            }
            if (num6 != null) {
                c0688kj.f7847a.put("pingDeadline", num6);
            }
            if (num7 != null) {
                c0688kj.f7847a.put("pingSleep", num7);
            }
            C7876pE c7876pE = new C7876pE(3, false, false, false, false, -1L, -1L, AbstractC8207tz.m34829y1(new LinkedHashSet()));
            C10647df1 c10647df1 = new C10647df1(AkamaiWorker.class);
            ((LinkedHashSet) c10647df1.f16772d).add("AKAMAI_WORKER");
            ((C12655pv2) c10647df1.f16771c).f55196j = c7876pE;
            C10810ef1 c10810ef1 = (C10810ef1) ((C10647df1) c10647df1.m7867h(c0688kj.m4099a())).m7862b();
            Zu2.m9092e(context).m9094c("AKAMAI_WORKER");
            Zu2.m9092e(context).m10458b("AKAMAI_WORKER", 1, c10810ef1);
            EDebug.m27038l("Akamai background job registered! Bundle -> " + c0688kj.toString());
            return str2 + "OK";
        } catch (Exception e) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str2, "|ERROR=");
            m4816w.append(e.getMessage());
            String sb = m4816w.toString();
            EDebug.m27040l(e);
            return sb;
        }
    }

    /* renamed from: y */
    public static String m6548y(String str) {
        String str2;
        String str3;
        String str4;
        long j;
        StringBuilder sb;
        long j2;
        long j3;
        String str5 = "|ERROR=";
        String str6 = "";
        try {
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            int i = 80;
            int i2 = 3;
            int i3 = 5000;
            int i4 = 1000;
            String str7 = "";
            boolean z = false;
            boolean z2 = false;
            for (int i5 = 0; i5 < split.length; i5++) {
                try {
                    if (split[i5].startsWith("host=")) {
                        str7 = split[i5].substring(5);
                    } else if (split[i5].startsWith("port=")) {
                        i = Integer.parseInt(split[i5].substring(5));
                    } else if (split[i5].startsWith("count=")) {
                        i2 = Integer.parseInt(split[i5].substring(6));
                    } else if (split[i5].startsWith("timeout=")) {
                        i3 = Integer.parseInt(split[i5].substring(8));
                    } else if (split[i5].startsWith("sleep=")) {
                        i4 = Integer.parseInt(split[i5].substring(6));
                    } else if (split[i5].startsWith("ttl=")) {
                        Integer.parseInt(split[i5].substring(4));
                    } else if (split[i5].startsWith("resolve=")) {
                        split[i5].substring(8).equals("1");
                    } else if (split[i5].startsWith("ipv4only=")) {
                        z = split[i5].substring(9).equals("1");
                        z2 = !z;
                    } else if (split[i5].startsWith("ipv6only=")) {
                        z2 = split[i5].substring(9).equals("1");
                        z = !z2;
                    }
                } catch (Exception e) {
                    e = e;
                    str2 = str5;
                    StringBuilder m4816w = AbstractC9327Mm1.m4816w(str6, str2);
                    m4816w.append(e.getMessage());
                    String sb2 = m4816w.toString();
                    EDebug.m27041l(e, "ProbeCommands:GetTCPPing");
                    return sb2;
                }
            }
            try {
                if (i < 0 || i > 65535) {
                    return "|ERROR:port=" + i;
                }
                String m6535l = m6535l(str7, z, z2);
                if (!m6535l.isEmpty() && !m6535l.startsWith("|ERROR=")) {
                    if (m6535l.equals(str7)) {
                        str7 = InetAddress.getByName(m6535l).getCanonicalHostName();
                    }
                    String str8 = "ip=" + m6535l + "|hostname=" + str7;
                    InetAddress byName = InetAddress.getByName(m6535l);
                    Vector vector = new Vector(i2);
                    String str9 = str8 + "|result=";
                    new Ping();
                    int i6 = 0;
                    int i7 = 0;
                    for (int i8 = 0; i8 < i2; i8++) {
                        i6++;
                        String m6536m = m6536m(byName, i, i3);
                        if (m6536m.contains("|CONNECTED") || m6536m.contains("|TIMEOUT") || m6536m.startsWith(C5290s7.f37254e)) {
                            str9 = str9 + m6536m;
                        } else {
                            i7++;
                            str9 = str9 + m6536m;
                            vector.add(Long.valueOf(Long.parseLong(m6536m)));
                        }
                        if (i8 < i2 - 1) {
                            str9 = str9 + ",";
                            Sw2.m6848m(i4);
                        }
                    }
                    if (i6 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str9);
                        Locale locale = Locale.US;
                        int i9 = i6 - i7;
                        sb3.append("|packetStats=" + i6 + "," + i7 + "," + i9 + "," + ((i9 * 100) / i6));
                        str3 = sb3.toString();
                    } else {
                        str3 = str9 + "|packetStats=-,-,-,-";
                    }
                    str6 = str3;
                    if (vector.size() > 0) {
                        long longValue = ((Long) vector.get(0)).longValue();
                        long longValue2 = ((Long) vector.get(0)).longValue();
                        Iterator it = vector.iterator();
                        long j4 = 0;
                        while (it.hasNext()) {
                            long longValue3 = ((Long) it.next()).longValue();
                            if (longValue3 < longValue) {
                                longValue = longValue3;
                            }
                            if (longValue3 > longValue2) {
                                longValue2 = longValue3;
                            }
                            j4 += longValue3;
                        }
                        double size = j4 / vector.size();
                        Iterator it2 = vector.iterator();
                        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        while (it2.hasNext()) {
                            Vector vector2 = vector;
                            Iterator it3 = it2;
                            str2 = str5;
                            try {
                                d += Math.pow(((Long) it2.next()).longValue() - size, 2.0d);
                                vector = vector2;
                                str5 = str2;
                                it2 = it3;
                            } catch (Exception e2) {
                                e = e2;
                                StringBuilder m4816w2 = AbstractC9327Mm1.m4816w(str6, str2);
                                m4816w2.append(e.getMessage());
                                String sb22 = m4816w2.toString();
                                EDebug.m27041l(e, "ProbeCommands:GetTCPPing");
                                return sb22;
                            }
                        }
                        str2 = str5;
                        try {
                            double sqrt = Math.sqrt(d / vector.size());
                            j = longValue2 != 0 ? ((longValue2 - longValue) * 100) / longValue2 : 0L;
                            sb = new StringBuilder();
                            sb.append(str6);
                            Locale locale2 = Locale.US;
                            j2 = (long) size;
                            j3 = (long) sqrt;
                        } catch (Exception e3) {
                            e = e3;
                            StringBuilder m4816w22 = AbstractC9327Mm1.m4816w(str6, str2);
                            m4816w22.append(e.getMessage());
                            String sb222 = m4816w22.toString();
                            EDebug.m27041l(e, "ProbeCommands:GetTCPPing");
                            return sb222;
                        }
                        try {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("|rttStats=");
                            sb4.append(longValue);
                            sb4.append(",");
                            sb4.append(j2);
                            sb4.append(",");
                            sb4.append(longValue2);
                            sb4.append(",");
                            sb4.append(j3);
                            sb4.append(",");
                            sb4.append(j);
                            sb.append(sb4.toString());
                            str4 = sb.toString();
                        } catch (Exception e4) {
                            e = e4;
                            str = str2;
                            str2 = str;
                            StringBuilder m4816w222 = AbstractC9327Mm1.m4816w(str6, str2);
                            m4816w222.append(e.getMessage());
                            String sb2222 = m4816w222.toString();
                            EDebug.m27041l(e, "ProbeCommands:GetTCPPing");
                            return sb2222;
                        }
                    } else {
                        str4 = str6 + "|rttStats=-,-,-,-,-";
                    }
                    return str4 + "|bandwidth=" + (i6 * 292);
                }
                return m6535l;
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Exception e6) {
            e = e6;
            str = str5;
        }
    }

    /* renamed from: z */
    public static String m6549z(Context context) {
        try {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b);
            if (wifiManager == null) {
                return "";
            }
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ssid", connectionInfo.getSSID());
            jSONObject.put("frequency", connectionInfo.getFrequency());
            JSONArray jSONArray = new JSONArray();
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (scanResults != null && scanResults.size() > 0) {
                Iterator<ScanResult> it = scanResults.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ScanResult next = it.next();
                    if (next.BSSID.equals(connectionInfo.getBSSID())) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("bssid", next.BSSID);
                        jSONObject2.put("capabilities", next.capabilities);
                        jSONObject2.put("frequency", next.frequency);
                        jSONObject2.put("level", next.level);
                        jSONObject2.put("centerfreq0", next.centerFreq0);
                        jSONObject2.put("centerfreq1", next.centerFreq1);
                        jSONObject2.put("channelwidth", next.channelWidth);
                        jSONObject2.put("venuename", next.venueName.toString());
                        jSONArray.put(jSONObject2);
                        break;
                    }
                }
            }
            jSONObject.put("scanresults", jSONArray);
            return AbstractC12809qs2.m33709c(jSONObject.toString());
        } catch (Exception e) {
            String str = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "ProbeCommands:GetWifiInfo");
            return str;
        }
    }
}
