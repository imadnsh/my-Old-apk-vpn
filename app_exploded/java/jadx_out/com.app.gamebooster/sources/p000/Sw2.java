package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import android.text.format.Formatter;
import android.util.SparseIntArray;
import com.adapty.internal.utils.HashingHelper;
import com.adjust.sdk.Constants;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5047i4;
import com.speedchecker.android.sdk.Models.Config.Command;
import com.speedchecker.android.sdk.Models.Passive.PCellInfo;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.imap.IMAPSClient;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Sw2 {
    /* renamed from: A */
    public static boolean m6816A(int i) {
        return i == 3 || i == 5 || i == 6 || i == 9 || i == 8 || i == 12 || i == 14 || i == 15 || i == 10 || i == 17;
    }

    /* renamed from: B */
    public static boolean m6817B(Context context) {
        try {
            if (AbstractC13802wx2.m35549a(context, null).getSettings().getSendingResults().wifiOnly.booleanValue()) {
                return m6824I(context);
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0022, code lost:
    
        if (r4.hasCapability(18) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (r4.isRoaming() != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m6818C(android.content.Context r4, android.telephony.TelephonyManager r5) {
        /*
            java.lang.String r0 = "connectivity"
            java.lang.Object r4 = r4.getSystemService(r0)
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L3c
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r2 < r3) goto L2b
            android.net.Network r2 = r4.getActiveNetwork()     // Catch: java.lang.Exception -> L26
            android.net.NetworkCapabilities r4 = r4.getNetworkCapabilities(r2)     // Catch: java.lang.Exception -> L26
            if (r4 == 0) goto L3c
            r2 = 18
            boolean r4 = r4.hasCapability(r2)     // Catch: java.lang.Exception -> L26
            if (r4 != 0) goto L3c
        L24:
            r4 = r0
            goto L3d
        L26:
            r4 = move-exception
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r4)
            goto L3c
        L2b:
            android.net.NetworkInfo r4 = r4.getActiveNetworkInfo()     // Catch: java.lang.Exception -> L38
            if (r4 == 0) goto L3c
            boolean r4 = r4.isRoaming()     // Catch: java.lang.Exception -> L38
            if (r4 == 0) goto L3c
            goto L24
        L38:
            r4 = move-exception
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r4)
        L3c:
            r4 = r1
        L3d:
            int r2 = p000.AbstractC10684dr2.f43665a
            r3 = 130(0x82, float:1.82E-43)
            if (r2 != r3) goto L44
            return r1
        L44:
            if (r5 == 0) goto L4e
            boolean r5 = r5.isNetworkRoaming()
            if (r5 == 0) goto L4e
            r5 = r0
            goto L4f
        L4e:
            r5 = r1
        L4f:
            if (r4 != 0) goto L55
            if (r5 == 0) goto L54
            goto L55
        L54:
            r0 = r1
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Sw2.m6818C(android.content.Context, android.telephony.TelephonyManager):boolean");
    }

    /* renamed from: D */
    public static boolean m6819D(Context context, String str) {
        try {
            Zu2 m9092e = Zu2.m9092e(context);
            Q02 q02 = new Q02(m9092e, str, 0);
            ((C10859ev2) m9092e.f19692d).f44476a.execute(q02);
            Iterator it = ((List) ((C12246nS1) q02.f49609b).get()).iterator();
            boolean z = false;
            while (it.hasNext()) {
                Vu2 vu2 = ((Wu2) it.next()).f17275b;
                Vu2 vu22 = Vu2.f16572b;
                boolean z2 = true;
                boolean z3 = vu2 == vu22;
                StringBuilder sb = new StringBuilder();
                sb.append("CommonUtils::isWorkRunning: ");
                sb.append(str);
                sb.append(" -> RUNNING = ");
                sb.append(vu2 == vu22);
                sb.append(" |  ENQUEUED = ");
                if (vu2 != Vu2.f16571a) {
                    z2 = false;
                }
                sb.append(z2);
                EDebug.m27038l(sb.toString());
                z = z3;
            }
            return z;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return false;
        }
    }

    /* renamed from: E */
    public static String m6820E(Context context, TelephonyManager telephonyManager) {
        NetworkInfo activeNetworkInfo;
        Integer valueOf;
        Integer m6829N;
        if (context == null || telephonyManager == null) {
            return "-";
        }
        if (m6824I(context)) {
            return "WIFI";
        }
        if (Build.VERSION.SDK_INT >= 29) {
            valueOf = m6827L(context, telephonyManager);
        } else {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return "-";
            }
            if (activeNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            valueOf = activeNetworkInfo.getType() == 0 ? Integer.valueOf(activeNetworkInfo.getSubtype()) : null;
            if (valueOf == null || valueOf.intValue() == 0) {
                valueOf = m6827L(context, telephonyManager);
            }
        }
        return valueOf == null ? "-" : ((valueOf.intValue() == 13 || valueOf.intValue() == 19) && (m6829N = m6829N(context, telephonyManager)) != null && (m6829N.intValue() == 100 || m6829N.intValue() == 101)) ? "5G" : m6855t(valueOf.intValue()) ? "2G" : m6816A(valueOf.intValue()) ? "3G" : m6823H(valueOf.intValue()) ? "4G" : m6828M(valueOf.intValue()) ? "5G" : valueOf.intValue() == 18 ? "IWLAN" : "?";
    }

    /* renamed from: F */
    public static String m6821F(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(HashingHelper.SHA_256).digest(str.getBytes(Charset.forName(Constants.ENCODING)));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            EDebug.m27040l(e);
            return null;
        }
    }

    /* renamed from: G */
    public static ArrayList m6822G(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        Collections.sort(arrayList2);
        int round = Math.round(arrayList2.size() / 6.6f);
        int size = arrayList2.size() / 20;
        if (round >= 1) {
            arrayList2.subList(0, round).clear();
        }
        if (size >= 1) {
            arrayList2.subList(arrayList2.size() - size, arrayList2.size()).clear();
        }
        return arrayList2;
    }

    /* renamed from: H */
    public static boolean m6823H(int i) {
        return i == 13 || i == 19;
    }

    /* renamed from: I */
    public static boolean m6824I(Context context) {
        boolean z;
        boolean z2;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                if (Build.VERSION.SDK_INT < 28) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null) {
                        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b);
                        if (wifiManager.isWifiEnabled()) {
                            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                            SupplicantState supplicantState = connectionInfo.getSupplicantState();
                            if (connectionInfo.getNetworkId() == -1) {
                                switch (AbstractC13473uw2.f58728a[supplicantState.ordinal()]) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                        z = true;
                                        break;
                                    default:
                                        z = false;
                                        break;
                                }
                                if (z) {
                                }
                            }
                            return true;
                        }
                    } else if (activeNetworkInfo.getType() == 1) {
                        return true;
                    }
                } else if (connectivityManager.getActiveNetwork() != null) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                        return true;
                    }
                } else {
                    WifiManager wifiManager2 = (WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b);
                    if (wifiManager2.isWifiEnabled()) {
                        WifiInfo connectionInfo2 = wifiManager2.getConnectionInfo();
                        SupplicantState supplicantState2 = connectionInfo2.getSupplicantState();
                        if (connectionInfo2.getNetworkId() == -1) {
                            switch (AbstractC13473uw2.f58728a[supplicantState2.ordinal()]) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    z2 = true;
                                    break;
                                default:
                                    z2 = false;
                                    break;
                            }
                            if (z2) {
                            }
                        }
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return false;
        }
    }

    /* renamed from: J */
    public static double m6825J(ArrayList arrayList) {
        if (arrayList != null) {
            try {
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    arrayList2.remove(0);
                    EDebug.m27038l("! calculatePercentDeviation::removed first sample");
                    if (!arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        Iterator it = arrayList2.iterator();
                        double d = 0.0d;
                        while (it.hasNext()) {
                            d += Double.parseDouble(it.next() + "");
                        }
                        double d2 = size;
                        double d3 = d / d2;
                        Iterator it2 = arrayList2.iterator();
                        double d4 = 0.0d;
                        while (it2.hasNext()) {
                            d4 += Math.abs(Double.parseDouble(it2.next() + "") - d3);
                        }
                        double d5 = ((d4 / d2) / d3) * 100.0d;
                        if (!Double.isInfinite(d5)) {
                            if (!Double.isNaN(d5)) {
                                return d5;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* renamed from: K */
    public static WifiInfo m6826K(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b);
        if (wifiManager != null) {
            return wifiManager.getConnectionInfo();
        }
        return null;
    }

    /* renamed from: L */
    public static Integer m6827L(Context context, TelephonyManager telephonyManager) {
        Integer m6829N;
        Integer[] numArr = {null};
        new Thread(new RunnableC12821qw2(telephonyManager, numArr, 1)).start();
        for (int i = 0; i < 30; i++) {
            try {
                Thread.sleep(100L);
                if (numArr[0] != null) {
                    break;
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
        Integer num = numArr[0];
        if (num != null && num.intValue() == Integer.MAX_VALUE) {
            numArr[0] = null;
        }
        Integer num2 = numArr[0];
        return (num2 == null || !(num2.intValue() == 13 || numArr[0].intValue() == 19) || (m6829N = m6829N(context, telephonyManager)) == null) ? numArr[0] : m6829N;
    }

    /* renamed from: M */
    public static boolean m6828M(int i) {
        return i == 20 || i == 100 || i == 101;
    }

    /* renamed from: N */
    public static Integer m6829N(Context context, TelephonyManager telephonyManager) {
        Looper looper;
        if (context == null || Build.VERSION.SDK_INT < 28) {
            return null;
        }
        Integer[] numArr = {null};
        Looper[] looperArr = {null};
        Thread thread = new Thread(new RunnableC8478y4(looperArr, telephonyManager, numArr, false, 9));
        thread.start();
        for (int i = 0; i < 200; i++) {
            try {
                try {
                    Thread.sleep(10L);
                    if (numArr[0] != null) {
                        break;
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                looper = looperArr[0];
            } catch (Throwable th) {
                try {
                    looperArr[0].quit();
                    thread.interrupt();
                    throw th;
                } catch (Exception unused3) {
                    throw th;
                }
            }
        }
        looper = looperArr[0];
        looper.quit();
        thread.interrupt();
        Integer num = numArr[0];
        if (num != null && num.intValue() == Integer.MAX_VALUE) {
            numArr[0] = null;
        }
        return numArr[0];
    }

    /* renamed from: O */
    public static String m6830O(int i) {
        return i == 1 ? "GPRS" : i == 2 ? "EDGE" : i == 4 ? "CDMA" : i == 7 ? "1xRTT" : i == 11 ? "IDEN" : i == 16 ? "GSM" : i == 3 ? "UMTS" : i == 5 ? "EVDO_0" : i == 6 ? "EVDO_A" : i == 9 ? "HSUPA" : i == 8 ? "HSDPA" : i == 12 ? "EVDO_B" : i == 14 ? "EHRPD" : i == 15 ? "HSPAP" : i == 10 ? "HSPA" : i == 17 ? "TD_SCDMA" : i == 13 ? "LTE" : i == 18 ? "IWLAN" : i == 19 ? "LTE_CA" : (i == 20 || i == 100 || i == 101) ? "NR" : AbstractC9327Mm1.m4805l(i, "UNKNOWN_");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.String] */
    /* renamed from: P */
    public static String m6831P(Context context) {
        String formatIpAddress;
        try {
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        if (!m6824I(context)) {
            return null;
        }
        try {
            formatIpAddress = Formatter.formatIpAddress(((WifiManager) context.getApplicationContext().getSystemService(C5047i4.f35225b)).getDhcpInfo().gateway);
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
        if (formatIpAddress != null && !formatIpAddress.isEmpty()) {
            Process exec = Runtime.getRuntime().exec("ip neigh");
            long currentTimeMillis = System.currentTimeMillis() + 2000;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null || System.currentTimeMillis() >= currentTimeMillis) {
                    break;
                }
                try {
                    if (readLine.contains(formatIpAddress)) {
                        Matcher matcher = Pattern.compile("([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})").matcher(readLine);
                        if (matcher.find()) {
                            context = matcher.group();
                            return context;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (Exception e3) {
                    EDebug.m27040l(e3);
                }
            }
            WifiInfo m6826K = m6826K(context);
            if (m6826K != null && m6826K.getBSSID() != null && !m6826K.getBSSID().isEmpty() && !m6826K.getBSSID().toUpperCase().contentEquals("02:00:00:00:00:00")) {
                return m6826K.getBSSID();
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Boolean m6832Q(android.content.Context r5) {
        /*
            r0 = 0
            android.content.IntentFilter r1 = new android.content.IntentFilter     // Catch: java.lang.Exception -> L22
            java.lang.String r2 = "android.intent.action.BATTERY_CHANGED"
            r1.<init>(r2)     // Catch: java.lang.Exception -> L22
            r2 = 2
            android.content.Intent r1 = r5.registerReceiver(r0, r1, r2)     // Catch: java.lang.Exception -> L22
            java.lang.String r3 = "status"
            r4 = -1
            int r1 = r1.getIntExtra(r3, r4)     // Catch: java.lang.Exception -> L22
            if (r1 == r2) goto L1c
            r2 = 5
            if (r1 != r2) goto L1a
            goto L1c
        L1a:
            r1 = 0
            goto L1d
        L1c:
            r1 = 1
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Exception -> L22
            goto L26
        L22:
            r1 = move-exception
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r1)
        L26:
            if (r0 != 0) goto L3d
            java.lang.String r1 = "batterymanager"
            java.lang.Object r5 = r5.getSystemService(r1)     // Catch: java.lang.Exception -> L39
            android.os.BatteryManager r5 = (android.os.BatteryManager) r5     // Catch: java.lang.Exception -> L39
            boolean r5 = r5.isCharging()     // Catch: java.lang.Exception -> L39
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Exception -> L39
            goto L3d
        L39:
            r5 = move-exception
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r5)
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Sw2.m6832Q(android.content.Context):java.lang.Boolean");
    }

    /* renamed from: R */
    public static String m6833R(int i) {
        return m6855t(i) ? "2G" : m6816A(i) ? "3G" : m6823H(i) ? "4G" : m6828M(i) ? "5G" : i == 18 ? "IWLAN" : AbstractC9327Mm1.m4805l(i, "UNKNOWN_");
    }

    /* renamed from: S */
    public static boolean m6834S(Context context) {
        return AbstractC13968xy2.m35961j(context).contentEquals("com.speedchecker.android.probeapitestapp");
    }

    /* renamed from: T */
    public static int m6835T(Context context) {
        return ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
    }

    /* renamed from: a */
    public static double m6836a(int i, double d) {
        String str = "#.";
        for (int i2 = 0; i2 < i; i2++) {
            try {
                str = str + "#";
            } catch (Exception e) {
                EDebug.m27040l(e);
                return d;
            }
        }
        return Double.parseDouble(new DecimalFormat(str, new DecimalFormatSymbols(Locale.US)).format(d));
    }

    /* renamed from: b */
    public static float m6837b(float f, int i) {
        String str = "#.";
        for (int i2 = 0; i2 < i; i2++) {
            try {
                str = str + "#";
            } catch (Exception e) {
                EDebug.m27040l(e);
                return f;
            }
        }
        return Float.parseFloat(new DecimalFormat(str, new DecimalFormatSymbols(Locale.US)).format(f));
    }

    /* renamed from: c */
    public static int m6838c(List list) {
        ArrayList arrayList = new ArrayList(list);
        int size = arrayList.size() / 20;
        if (arrayList.size() > 3 && size == 0) {
            size = 1;
        }
        for (int i = 0; i < size && !arrayList.isEmpty(); i++) {
            arrayList.remove((Float) Collections.max(arrayList));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        float f = -1.0f;
        while (it.hasNext()) {
            Float f2 = (Float) it.next();
            if (f != -1.0f) {
                arrayList2.add(Float.valueOf(Math.abs(f2.floatValue() - f)));
            }
            f = f2.floatValue();
        }
        Iterator it2 = arrayList2.iterator();
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        while (it2.hasNext()) {
            f3 += ((Float) it2.next()).floatValue();
        }
        if (arrayList2.isEmpty()) {
            return -1;
        }
        return (int) (f3 / arrayList2.size());
    }

    /* renamed from: d */
    public static Integer m6839d(TelephonyManager telephonyManager) {
        Integer[] numArr = {null};
        new Thread(new RunnableC12821qw2(telephonyManager, numArr, 0)).start();
        for (int i = 0; i < 30; i++) {
            try {
                Thread.sleep(100L);
                if (numArr[0] != null) {
                    break;
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
        return numArr[0];
    }

    /* renamed from: e */
    public static String m6840e(double d) {
        return String.format(Locale.US, "%.2f", Double.valueOf(d));
    }

    /* renamed from: f */
    public static String m6841f(PCellInfo pCellInfo, Context context, TelephonyManager telephonyManager) {
        int i;
        int i2 = 20;
        if (pCellInfo == null || pCellInfo.getType() == null) {
            if (telephonyManager == null) {
                return null;
            }
            try {
                i = telephonyManager.getNetworkType();
            } catch (Exception unused) {
                i = 0;
            }
            if (i != 0) {
                return null;
            }
            Integer m6827L = m6827L(context, telephonyManager);
            if (m6827L != null && (m6827L.intValue() == 100 || m6827L.intValue() == 101 || m6827L.intValue() == 20)) {
                m6827L = 20;
            }
            return m6833R(m6827L != null ? m6827L.intValue() : 0);
        }
        String type = pCellInfo.getType();
        if (type.contentEquals("Gsm")) {
            i2 = 1;
        } else if (type.contentEquals("Cdma")) {
            i2 = 4;
        } else if (type.contentEquals("Tdscdma")) {
            i2 = 17;
        } else if (type.contentEquals("Wcdma")) {
            i2 = 3;
        } else if (type.contentEquals("Lte")) {
            if (m6829N(context, telephonyManager) == null) {
                i2 = 13;
            }
        } else if (!type.contentEquals("Nr")) {
            i2 = 0;
        }
        return m6833R(i2);
    }

    /* renamed from: g */
    public static String m6842g(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < str.length(); i++) {
                        char charAt = str.charAt(i);
                        if (charAt < 128) {
                            sb.append(charAt);
                        } else {
                            if (charAt < 16) {
                                sb.append("\\u000");
                            } else if (charAt < 256) {
                                sb.append("\\u00");
                            } else if (charAt < 4096) {
                                sb.append("\\u0");
                            } else {
                                sb.append("\\u");
                            }
                            sb.append(Integer.toHexString(charAt));
                        }
                    }
                    return sb.toString();
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
        return "";
    }

    /* renamed from: h */
    public static String m6843h(String str, String str2) {
        int length = str == null ? 0 : str.length();
        if (length != 0 && !str2.isEmpty()) {
            int i = 0;
            while (i != length && str2.indexOf(str.charAt(i)) != -1) {
                i++;
            }
            str = str.substring(i);
        }
        int length2 = str == null ? 0 : str.length();
        if (length2 == 0 || str2.isEmpty()) {
            return str;
        }
        while (length2 != 0 && str2.indexOf(str.charAt(length2 - 1)) != -1) {
            length2--;
        }
        return str.substring(0, length2);
    }

    /* renamed from: i */
    public static ArrayList m6844i(int i, ArrayList arrayList) {
        C0473H9 c0473h9 = new C0473H9(17);
        c0473h9.f5504c = new ArrayList();
        c0473h9.f5505d = new ArrayList();
        c0473h9.f5503b = i;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Long l = (Long) arrayList.get(i2);
            ArrayList arrayList2 = (ArrayList) c0473h9.f5504c;
            if (arrayList2.size() >= c0473h9.f5503b) {
                ((ArrayList) c0473h9.f5505d).add(new ArrayList(arrayList2));
                arrayList2.clear();
            }
            arrayList2.add(l);
        }
        c0473h9.m2988e();
        ArrayList arrayList3 = (ArrayList) c0473h9.f5505d;
        Collections.sort(arrayList3, new C8579za(27));
        c0473h9.m2988e();
        int round = Math.round(arrayList3.size() / 6.6f);
        int size = arrayList3.size() / 20;
        if (round >= 1) {
            arrayList3.subList(0, round).clear();
        }
        if (size >= 1) {
            arrayList3.subList(arrayList3.size() - size, arrayList3.size()).clear();
        }
        c0473h9.m2988e();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = ((ArrayList) c0473h9.f5505d).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayList) it.next()).iterator();
            while (it2.hasNext()) {
                arrayList4.add((Long) it2.next());
            }
        }
        return arrayList4;
    }

    /* renamed from: j */
    public static JSONObject m6845j(SparseIntArray sparseIntArray) {
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < sparseIntArray.size(); i++) {
            int keyAt = sparseIntArray.keyAt(i);
            try {
                jSONObject.put(String.valueOf(keyAt), sparseIntArray.get(keyAt));
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
        return jSONObject;
    }

    /* renamed from: k */
    public static JSONObject m6846k(HashMap hashMap) {
        JSONObject jSONObject = new JSONObject();
        for (Object obj : hashMap.keySet()) {
            try {
                jSONObject.put(String.valueOf(obj), hashMap.get(obj));
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
        return jSONObject;
    }

    /* renamed from: l */
    public static JSONObject m6847l(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                return null;
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (jSONObject.get(next) instanceof String) {
                    jSONObject2.put(next, m6842g(jSONObject.getString(next)));
                } else {
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
            return jSONObject2;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return jSONObject;
        }
    }

    /* renamed from: m */
    public static void m6848m(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            EDebug.m27041l(e, "Sleep");
        }
    }

    /* renamed from: n */
    public static void m6849n(Context context, long j) {
        try {
            if (Build.MANUFACTURER.equalsIgnoreCase("huawei")) {
                ((PowerManager) context.getSystemService("power")).newWakeLock(1, "LocationManagerService").acquire(j);
            }
        } catch (Throwable th) {
            EDebug.m27040l(new Exception(th));
        }
    }

    /* renamed from: o */
    public static void m6850o(Context context, Bundle bundle) {
        Intent intent = new Intent("com.speedchecker.android.sdk.STATE");
        intent.putExtras(bundle);
        context.getApplicationContext().sendBroadcast(intent);
    }

    /* renamed from: p */
    public static void m6851p(Context context, JSONObject jSONObject) {
        String m1701i = Dz2.m1692h(context).m1701i("key_client_name", "");
        if (m1701i.isEmpty()) {
            return;
        }
        jSONObject.put("ClientName", m1701i);
    }

    /* renamed from: q */
    public static void m6852q(Context context, boolean z) {
        String str = z ? "com.speedchecker.android.sdk.ACTIVE_TEST_IS_WORKING_ACTION" : "com.speedchecker.android.sdk.ACTIVE_TEST_FINISHED_ACTION";
        Bundle bundle = new Bundle();
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            List<ResolveInfo> queryIntentServices = applicationContext.getPackageManager().queryIntentServices(new Intent("com.speedchecker.android.sdk.passive.START_SERVICE"), 128);
            ResolveInfo resolveInfo = null;
            if (!queryIntentServices.isEmpty()) {
                int i = 0;
                for (ResolveInfo resolveInfo2 : queryIntentServices) {
                    Bundle bundle2 = resolveInfo2.serviceInfo.metaData;
                    if (bundle2 != null && bundle2.containsKey("version") && resolveInfo2.serviceInfo.metaData.getInt("version") > i) {
                        i = resolveInfo2.serviceInfo.metaData.getInt("version");
                        resolveInfo = resolveInfo2;
                    }
                }
            }
            if (resolveInfo == null && !queryIntentServices.isEmpty()) {
                resolveInfo = queryIntentServices.get(0);
            }
            if (resolveInfo == null) {
                EDebug.m27038l("@ sendMessageToPMService(): FAILED");
                return;
            }
            Intent intent = new Intent(str);
            intent.setPackage(resolveInfo.serviceInfo.packageName);
            intent.putExtras(bundle);
            applicationContext.sendBroadcast(intent);
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* renamed from: r */
    public static void m6853r(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C12658pw2(1));
                TrustManager[] trustManagerArr = {new C12984rw2(2)};
                SSLContext sSLContext = SSLContext.getInstance(IMAPSClient.DEFAULT_PROTOCOL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* renamed from: s */
    public static boolean m6854s() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.isUp() && networkInterface.getInterfaceAddresses().size() != 0 && (networkInterface.getName().contains("tun0") || networkInterface.getName().contains("ppp0"))) {
                    return true;
                }
            }
            return false;
        } catch (SocketException e) {
            EDebug.m27040l(e);
            return false;
        }
    }

    /* renamed from: t */
    public static boolean m6855t(int i) {
        return i == 1 || i == 2 || i == 4 || i == 7 || i == 11 || i == 16;
    }

    /* renamed from: u */
    public static boolean m6856u(Context context, TelephonyManager telephonyManager) {
        ConnectivityManager connectivityManager;
        Integer m6827L;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasTransport(0) && (m6827L = m6827L(context, telephonyManager)) != null && m6855t(m6827L.intValue());
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && m6855t(activeNetworkInfo.getSubtype());
    }

    /* renamed from: v */
    public static boolean m6857v(String str, ArrayList arrayList) {
        try {
            String[] split = str.split(":");
            return m6858w(arrayList, Integer.valueOf(Integer.parseInt(split[0])), Integer.valueOf(Integer.parseInt(split[1])));
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public static boolean m6858w(ArrayList arrayList, Integer num, Integer num2) {
        boolean z = true;
        z = true;
        z = true;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Command.DateRangeString dateRangeString = (Command.DateRangeString) it.next();
                String[] split = dateRangeString.from.split(":");
                String[] split2 = dateRangeString.f41256to.split(":");
                int parseInt = Integer.parseInt(split[0]);
                Integer valueOf = Integer.valueOf(parseInt);
                int parseInt2 = Integer.parseInt(split[z ? 1 : 0]);
                Integer valueOf2 = Integer.valueOf(parseInt2);
                int parseInt3 = Integer.parseInt(split2[0]);
                Integer valueOf3 = Integer.valueOf(parseInt3);
                int parseInt4 = Integer.parseInt(split2[z ? 1 : 0]);
                Integer valueOf4 = Integer.valueOf(parseInt4);
                int i = (parseInt * 60) + parseInt2;
                int i2 = (parseInt3 * 60) + parseInt4;
                int intValue = num2.intValue() + (num.intValue() * 60);
                StringBuilder sb = new StringBuilder("ConfigJobHelper::prepareGridTest()::User time: ");
                sb.append(num);
                sb.append(":");
                sb.append(num2);
                Object[] objArr = z ? 1 : 0;
                sb.append(", Excluded range: ");
                sb.append(valueOf);
                sb.append(":");
                sb.append(valueOf2);
                sb.append(" to ");
                sb.append(valueOf3);
                sb.append(":");
                sb.append(valueOf4);
                EDebug.m27038l(sb.toString());
                if (parseInt3 < parseInt) {
                    if (intValue >= i || intValue < i2) {
                        EDebug.m27038l("ConfigJobHelper::prepareGridTest()::Command skipped by hour range");
                        return false;
                    }
                } else if (intValue >= i && intValue < i2) {
                    EDebug.m27038l("ConfigJobHelper::prepareGridTest()::Command skipped by hour range");
                    return false;
                }
                z = objArr == true ? 1 : 0;
            }
        }
        return z;
    }

    /* renamed from: x */
    public static int m6859x(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size() / 20;
        if (arrayList2.size() > 3 && size == 0) {
            size = 1;
        }
        for (int i = 0; i < size && !arrayList2.isEmpty(); i++) {
            arrayList2.remove((Long) Collections.max(arrayList2));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        float f = -1.0f;
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (f != -1.0f) {
                arrayList3.add(Float.valueOf(Math.abs(l.longValue() - f)));
            }
            f = l.longValue();
        }
        Iterator it2 = arrayList3.iterator();
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        while (it2.hasNext()) {
            f2 += ((Float) it2.next()).floatValue();
        }
        if (arrayList3.isEmpty()) {
            return -1;
        }
        return (int) (f2 / arrayList3.size());
    }

    /* renamed from: y */
    public static String m6860y() {
        String str = Build.VERSION.RELEASE;
        if (Build.ID.startsWith("HUAWEI")) {
            return "HarmonyOS";
        }
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, "-");
        m4816w.append(Build.VERSION.SECURITY_PATCH);
        return m4816w.toString();
    }

    /* renamed from: z */
    public static String m6861z(String str) {
        try {
            String bigInteger = new BigInteger(1, MessageDigest.getInstance(HashingHelper.MD5).digest((str + FirebaseApp.DEFAULT_APP_NAME).getBytes())).toString(16);
            while (bigInteger.length() < 32) {
                bigInteger = "0" + bigInteger;
            }
            return bigInteger;
        } catch (NoSuchAlgorithmException e) {
            EDebug.m27040l(e);
            return "";
        }
    }
}
