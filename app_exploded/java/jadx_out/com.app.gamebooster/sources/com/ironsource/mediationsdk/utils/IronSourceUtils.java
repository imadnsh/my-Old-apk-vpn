package com.ironsource.mediationsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.adapty.internal.utils.HashingHelper;
import com.ironsource.C3292A5;
import com.ironsource.C3327C4;
import com.ironsource.C3332C9;
import com.ironsource.C3742Z6;
import com.ironsource.C4936ca;
import com.ironsource.C4957dc;
import com.ironsource.C5047i4;
import com.ironsource.C5072ja;
import com.ironsource.C5133mb;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.logger.C5171c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC8323vk;
import p000.EnumC12072mN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class IronSourceUtils {

    /* renamed from: A */
    private static int f36627A = 1;

    /* renamed from: B */
    private static AtomicBoolean f36628B = new AtomicBoolean(false);

    /* renamed from: C */
    private static String f36629C = null;

    /* renamed from: D */
    private static Boolean f36630D = null;

    /* renamed from: E */
    private static IronSourceUtils f36631E = new IronSourceUtils();

    /* renamed from: a */
    private static final String f36632a = "default_is_events_formatter_type";

    /* renamed from: b */
    private static final String f36633b = "default_is_events_url";

    /* renamed from: c */
    private static final String f36634c = "default_is_non_connectivity_events";

    /* renamed from: d */
    private static final String f36635d = "default_is_opt_in_events";

    /* renamed from: e */
    private static final String f36636e = "default_is_opt_out_events";

    /* renamed from: f */
    private static final String f36637f = "default_is_trigger_events";

    /* renamed from: g */
    private static final String f36638g = "default_rv_events_formatter_type";

    /* renamed from: h */
    private static final String f36639h = "default_rv_events_url";

    /* renamed from: i */
    private static final String f36640i = "default_rv_non_connectivity_events";

    /* renamed from: j */
    private static final String f36641j = "default_rv_opt_in_events";

    /* renamed from: k */
    private static final String f36642k = "default_rv_opt_out_events";

    /* renamed from: l */
    private static final String f36643l = "default_rv_trigger_events";

    /* renamed from: m */
    private static final String f36644m = "default_pxl_events_url";

    /* renamed from: n */
    private static final String f36645n = "default_pxl_trigger_events";

    /* renamed from: o */
    private static final String f36646o = "default_app_opt_in_events";

    /* renamed from: p */
    private static final String f36647p = "default_app_opt_out_events";

    /* renamed from: q */
    private static final String f36648q = "default_app_events_url";

    /* renamed from: r */
    private static final String f36649r = "default_app_trigger_events";

    /* renamed from: s */
    private static final String f36650s = "default_app_events_formatter_type";

    /* renamed from: t */
    private static final String f36651t = "default_app_non_connectivity_events";

    /* renamed from: u */
    private static final String f36652u = "general_properties";

    /* renamed from: v */
    private static final String f36653v = "last_response";

    /* renamed from: w */
    private static final String f36654w = "firstSessionTimestamp";

    /* renamed from: x */
    private static final String f36655x = "providerPriority";

    /* renamed from: y */
    private static final String f36656y = "9.8.0";

    /* renamed from: z */
    private static final String f36657z = "Mediation_Shared_Preferences";

    /* renamed from: a */
    public static String m23024a(long j, String str) {
        return m23072h(j + C5176p.m22887g().m22928h() + str);
    }

    /* renamed from: b */
    public static IronSourceUtils m23037b() {
        return f36631E;
    }

    /* renamed from: c */
    private static String m23051c(String str) {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE.equals(str) ? f36632a : (IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE.equals(str) || IronSourceConstants.PIXEL_EVENT_TYPE.equals(str)) ? f36638g : IronSourceConstants.APP_EVENT_TYPE.equals(str) ? f36650s : "";
    }

    /* renamed from: d */
    private static String m23057d(String str) {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE.equals(str) ? f36634c : IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE.equals(str) ? f36640i : IronSourceConstants.APP_EVENT_TYPE.equals(str) ? f36651t : "";
    }

    /* renamed from: e */
    private static String m23063e(String str) {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE.equals(str) ? f36635d : IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE.equals(str) ? f36641j : IronSourceConstants.APP_EVENT_TYPE.equals(str) ? f36646o : "";
    }

    /* renamed from: f */
    private static String m23067f(String str) {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE.equals(str) ? f36636e : IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE.equals(str) ? f36642k : IronSourceConstants.APP_EVENT_TYPE.equals(str) ? f36647p : "";
    }

    /* renamed from: g */
    public static boolean m23071g() {
        return f36627A == 1;
    }

    private static Map<EnumC12072mN0, Map<String, JSONObject>> getAdUnitIds() {
        HashMap hashMap = new HashMap();
        try {
            C5133mb mo18648a = C4957dc.m21521o0().mo20257f().mo18648a();
            if (mo18648a != null) {
                for (EnumC12072mN0 enumC12072mN0 : EnumC12072mN0.values()) {
                    HashMap hashMap2 = new HashMap();
                    hashMap.put(enumC12072mN0, hashMap2);
                    for (String str : mo18648a.m22422a(enumC12072mN0)) {
                        if (!str.equals("external")) {
                            hashMap2.put(str, IronSourceNetworkBridge.jsonObjectInit());
                        }
                    }
                }
            }
            return hashMap;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("failed to get ad unit ids - exception = " + e);
            return hashMap;
        }
    }

    @Deprecated
    public static String getSDKVersion() {
        return "9.8.0";
    }

    /* renamed from: h */
    public static String m23072h(String str) {
        try {
            return String.format("%064x", new BigInteger(1, MessageDigest.getInstance(HashingHelper.SHA_256).digest(str.getBytes())));
        } catch (NoSuchAlgorithmException e) {
            C3327C4.m17884d().m17887a(e);
            if (str == null) {
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getSHA256(input:null)", e);
                return "";
            }
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, AbstractC8323vk.m35203n("getSHA256(input:", str, ")"), e);
            return "";
        }
    }

    /* renamed from: i */
    public static synchronized void m23073i(String str) {
        synchronized (IronSourceUtils.class) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "automation_log:" + Long.toString(System.currentTimeMillis()) + " text: " + str, 0);
        }
    }

    private static void setSerr(int i) {
        f36627A = i;
    }

    /* renamed from: b */
    private static String m23040b(String str) {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE.equals(str) ? f36633b : IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE.equals(str) ? f36639h : IronSourceConstants.PIXEL_EVENT_TYPE.equals(str) ? f36644m : IronSourceConstants.APP_EVENT_TYPE.equals(str) ? f36648q : "";
    }

    /* renamed from: g */
    private static String m23070g(String str) {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE.equals(str) ? f36637f : IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE.equals(str) ? f36643l : IronSourceConstants.PIXEL_EVENT_TYPE.equals(str) ? f36645n : IronSourceConstants.APP_EVENT_TYPE.equals(str) ? f36649r : "";
    }

    /* renamed from: a */
    public static String m23025a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return "none";
            }
            if (networkCapabilities.hasTransport(1)) {
                return C5047i4.f35225b;
            }
            return networkCapabilities.hasTransport(0) ? C5047i4.f35230g : "none";
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.NATIVE.error("failed to connection type - exception = " + e);
            return "none";
        }
    }

    /* renamed from: c */
    public static synchronized void m23052c(Context context, String str, int[] iArr) {
        String str2;
        synchronized (IronSourceUtils.class) {
            try {
                try {
                    SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
                    if (iArr != null) {
                        StringBuilder sb = new StringBuilder();
                        for (int i : iArr) {
                            sb.append(i);
                            sb.append(",");
                        }
                        str2 = sb.toString();
                    } else {
                        str2 = null;
                    }
                    edit.putString(m23067f(str), str2);
                    edit.apply();
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:saveDefaultOptOutEvents(eventType: " + str + ", optOutEvents:" + iArr + ")", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public static synchronized void m23059d(Context context, String str, int[] iArr) {
        String str2;
        synchronized (IronSourceUtils.class) {
            try {
                try {
                    SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
                    if (iArr != null) {
                        StringBuilder sb = new StringBuilder();
                        for (int i : iArr) {
                            sb.append(i);
                            sb.append(",");
                        }
                        str2 = sb.toString();
                    } else {
                        str2 = null;
                    }
                    edit.putString(m23070g(str), str2);
                    edit.apply();
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:saveDefaultTriggerEvents(eventType: " + str + ", triggerEvents:" + iArr + ")", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public static synchronized void m23065e(Context context, String str, String str2) {
        synchronized (IronSourceUtils.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
                edit.putString(m23040b(str), str2);
                edit.apply();
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:saveDefaultEventsURL(eventType: " + str + ", eventsUrl:" + str2 + ")", e);
            }
        }
    }

    /* renamed from: f */
    public static boolean m23069f(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.NATIVE.error("failed to check if network is connected - exception = " + e);
            return false;
        }
    }

    /* renamed from: b */
    public static synchronized void m23047b(Context context, String str, int[] iArr) {
        String str2;
        synchronized (IronSourceUtils.class) {
            try {
                try {
                    SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
                    if (iArr != null) {
                        StringBuilder sb = new StringBuilder();
                        for (int i : iArr) {
                            sb.append(i);
                            sb.append(",");
                        }
                        str2 = sb.toString();
                    } else {
                        str2 = null;
                    }
                    edit.putString(m23063e(str), str2);
                    edit.apply();
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:saveDefaultOptInEvents(eventType: " + str + ", optInEvents:" + iArr + ")", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static void m23033a(Runnable runnable, String str) {
        Thread thread = new Thread(runnable, str);
        thread.setUncaughtExceptionHandler(new C5171c());
        thread.start();
    }

    /* renamed from: f */
    public static void m23068f(Context context, String str, String str2) {
        SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
        edit.putString(str, str2);
        edit.apply();
    }

    /* renamed from: a */
    public static synchronized void m23032a(Context context, String str, int[] iArr) {
        String str2;
        synchronized (IronSourceUtils.class) {
            try {
                try {
                    SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
                    if (iArr != null) {
                        StringBuilder sb = new StringBuilder();
                        for (int i : iArr) {
                            sb.append(i);
                            sb.append(",");
                        }
                        str2 = sb.toString();
                    } else {
                        str2 = null;
                    }
                    edit.putString(m23057d(str), str2);
                    edit.apply();
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:saveDefaultNonConnectivityEvents(eventType: " + str + ", nonConnectivityEvents:" + iArr + ")", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public static synchronized void m23064e(Context context, String str) {
        synchronized (IronSourceUtils.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
                try {
                    String m21309e = C4936ca.m21309e(C3292A5.m17585b().m17587c(), str);
                    if (!TextUtils.isEmpty(m21309e)) {
                        edit.putString(f36653v, m21309e);
                    } else {
                        IronLog.INTERNAL.verbose("saveLastResponse: empty encrypted value, skipping cache write");
                    }
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error("saveLastResponse: encryption failed, skipping cache write", e);
                }
                edit.apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public static String m23066f() {
        String m20343a = C3742Z6.m20342a().m20343a("userId");
        if (TextUtils.isEmpty(m20343a)) {
            return null;
        }
        return m20343a;
    }

    /* renamed from: c */
    public static synchronized int[] m23054c(Context context, String str) {
        int[] iArr;
        synchronized (IronSourceUtils.class) {
            iArr = null;
            try {
                try {
                    String string = context.getSharedPreferences("Mediation_Shared_Preferences", 0).getString(m23067f(str), null);
                    if (!TextUtils.isEmpty(string)) {
                        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
                        ArrayList arrayList = new ArrayList();
                        while (stringTokenizer.hasMoreTokens()) {
                            arrayList.add(Integer.valueOf(Integer.parseInt(stringTokenizer.nextToken())));
                        }
                        int size = arrayList.size();
                        iArr = new int[size];
                        for (int i = 0; i < size; i++) {
                            iArr[i] = ((Integer) arrayList.get(i)).intValue();
                        }
                    }
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:getDefaultOptOutEvents(eventType: " + str + ")", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iArr;
    }

    /* renamed from: d */
    public static synchronized void m23058d(Context context, String str, String str2) {
        synchronized (IronSourceUtils.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
                edit.putString(m23051c(str), str2);
                edit.apply();
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:saveDefaultEventsFormatterType(eventType: " + str + ", formatterType:" + str2 + ")", e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m23039b(Context context, String str, String str2) {
        synchronized (IronSourceUtils.class) {
            try {
                str2 = context.getSharedPreferences("Mediation_Shared_Preferences", 0).getString(m23040b(str), str2);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:getDefaultEventsURL(eventType: " + str + ", defaultEventsURL:" + str2 + ")", e);
            }
        }
        return str2;
    }

    /* renamed from: e */
    public static String m23062e(Context context) {
        String string = context.getSharedPreferences("Mediation_Shared_Preferences", 0).getString(f36653v, "");
        if (string != null && !string.isEmpty()) {
            try {
                String m21304b = C4936ca.m21304b(C3292A5.m17585b().m17587c(), string);
                if (m21304b != null) {
                    if (!m21304b.isEmpty()) {
                        return m21304b;
                    }
                }
            } catch (Exception unused) {
            }
            try {
                IronSourceNetworkBridge.jsonObjectInit(string);
                return string;
            } catch (JSONException unused2) {
            }
        }
        return "";
    }

    /* renamed from: a */
    public static synchronized String m23026a(Context context, String str, String str2) {
        synchronized (IronSourceUtils.class) {
            try {
                str2 = context.getSharedPreferences("Mediation_Shared_Preferences", 0).getString(m23051c(str), str2);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:getDefaultEventsFormatterType(eventType: " + str + ", defaultFormatterType:" + str2 + ")", e);
            }
        }
        return str2;
    }

    /* renamed from: d */
    public static synchronized int[] m23060d(Context context, String str) {
        int[] iArr;
        synchronized (IronSourceUtils.class) {
            iArr = null;
            try {
                try {
                    String string = context.getSharedPreferences("Mediation_Shared_Preferences", 0).getString(m23070g(str), null);
                    if (!TextUtils.isEmpty(string)) {
                        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
                        ArrayList arrayList = new ArrayList();
                        while (stringTokenizer.hasMoreTokens()) {
                            arrayList.add(Integer.valueOf(Integer.parseInt(stringTokenizer.nextToken())));
                        }
                        int size = arrayList.size();
                        iArr = new int[size];
                        for (int i = 0; i < size; i++) {
                            iArr[i] = ((Integer) arrayList.get(i)).intValue();
                        }
                    }
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:getDefaultTriggerEvents(eventType: " + str + ")", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iArr;
    }

    /* renamed from: b */
    public static synchronized int[] m23048b(Context context, String str) {
        int[] iArr;
        synchronized (IronSourceUtils.class) {
            iArr = null;
            try {
                try {
                    String string = context.getSharedPreferences("Mediation_Shared_Preferences", 0).getString(m23063e(str), null);
                    if (!TextUtils.isEmpty(string)) {
                        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
                        ArrayList arrayList = new ArrayList();
                        while (stringTokenizer.hasMoreTokens()) {
                            arrayList.add(Integer.valueOf(Integer.parseInt(stringTokenizer.nextToken())));
                        }
                        int size = arrayList.size();
                        iArr = new int[size];
                        for (int i = 0; i < size; i++) {
                            iArr[i] = ((Integer) arrayList.get(i)).intValue();
                        }
                    }
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:getDefaultOptInEvents(eventType: " + str + ")", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iArr;
    }

    /* renamed from: e */
    public static long m23061e() {
        return System.currentTimeMillis();
    }

    /* renamed from: c */
    public static String m23050c(Context context, String str, String str2) {
        return context.getSharedPreferences("Mediation_Shared_Preferences", 0).getString(str, str2);
    }

    /* renamed from: a */
    public static synchronized int[] m23036a(Context context, String str) {
        int[] iArr;
        synchronized (IronSourceUtils.class) {
            iArr = null;
            try {
                try {
                    String string = context.getSharedPreferences("Mediation_Shared_Preferences", 0).getString(m23057d(str), null);
                    if (!TextUtils.isEmpty(string)) {
                        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
                        ArrayList arrayList = new ArrayList();
                        while (stringTokenizer.hasMoreTokens()) {
                            arrayList.add(Integer.valueOf(Integer.parseInt(stringTokenizer.nextToken())));
                        }
                        int size = arrayList.size();
                        iArr = new int[size];
                        for (int i = 0; i < size; i++) {
                            iArr[i] = ((Integer) arrayList.get(i)).intValue();
                        }
                    }
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "IronSourceUtils:getDefaultNonConnectivityEvents(eventType: " + str + ")", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iArr;
    }

    /* renamed from: c */
    public static boolean m23053c(Context context) {
        if (f36630D == null) {
            f36630D = Boolean.valueOf(!C3332C9.m17910a(context));
        }
        return f36630D.booleanValue();
    }

    /* renamed from: c */
    public static String m23049c() {
        return C3742Z6.m20342a().m20343a("userId");
    }

    /* renamed from: b */
    public static JSONObject m23043b(boolean z) {
        return m23031a(z, false, 1);
    }

    /* renamed from: d */
    public static synchronized String m23056d() {
        String str;
        synchronized (IronSourceUtils.class) {
            try {
                if (f36628B.compareAndSet(false, true)) {
                    f36629C = UUID.randomUUID().toString();
                }
                str = f36629C;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: b */
    public static void m23046b(Context context, String str, boolean z) {
        SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
        edit.putBoolean(str, z);
        edit.apply();
    }

    /* renamed from: d */
    public static C5072ja m23055d(Context context) {
        String str;
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        if (context == null) {
            return null;
        }
        String mo22416b = C5176p.m22887g().mo22416b(context);
        if (TextUtils.isEmpty(mo22416b)) {
            mo22416b = mo20255a.mo19127a(context);
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 0);
            str = IronSourceConstants.TYPE_UUID;
        } else {
            str = IronSourceConstants.TYPE_GAID;
        }
        return new C5072ja(mo22416b, str);
    }

    /* renamed from: b */
    public static void m23044b(Context context, String str, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
        edit.putInt(str, i);
        edit.apply();
    }

    /* renamed from: a */
    public static JSONObject m23030a(boolean z) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
            if (!z) {
                return jsonObjectInit;
            }
            jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, "dynamic");
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            return jsonObjectInit;
        }
    }

    /* renamed from: b */
    public static void m23045b(Context context, String str, long j) {
        SharedPreferences.Editor edit = context.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
        edit.putLong(str, j);
        edit.apply();
    }

    /* renamed from: a */
    public static JSONObject m23028a(String str, List<String> list, List<String> list2) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (int i2 = 0; i < list.size() && i2 < list2.size(); i2++) {
                String str2 = list.get(i);
                String str3 = list2.get(i2);
                if (!TextUtils.isEmpty(str3) && !str2.equals(str3)) {
                    str2 = str2 + ";" + str3;
                }
                arrayList.add(str2);
                i++;
            }
            jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, str + ";" + TextUtils.join(",", arrayList));
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            return jsonObjectInit;
        }
    }

    /* renamed from: b */
    public static JSONObject m23042b(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (jSONObject == null && jSONObject2 == null) {
                return IronSourceNetworkBridge.jsonObjectInit();
            }
            if (jSONObject == null) {
                return jSONObject2;
            }
            if (jSONObject2 == null) {
                return jSONObject;
            }
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObject2.get(next));
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jSONObject;
        }
    }

    /* renamed from: b */
    public static Map<String, String> m23041b(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        try {
            if (jSONObject != JSONObject.NULL) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!jSONObject.get(next).toString().isEmpty()) {
                        hashMap.put(next, jSONObject.get(next).toString());
                    }
                }
            }
            return hashMap;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return hashMap;
        }
    }

    /* renamed from: a */
    public static JSONObject m23031a(boolean z, boolean z2, int i) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
            if (z) {
                jsonObjectInit.put(IronSourceConstants.EVENTS_DEMAND_ONLY, 1);
            }
            if (z2 && i != -1) {
                jsonObjectInit.put(IronSourceConstants.EVENTS_PROGRAMMATIC, i);
            }
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            return jsonObjectInit;
        }
    }

    /* renamed from: a */
    public static boolean m23034a(Context context, String str, boolean z) {
        return context.getSharedPreferences("Mediation_Shared_Preferences", 0).getBoolean(str, z);
    }

    /* renamed from: a */
    public static int m23021a(Context context, String str, int i) {
        return context.getSharedPreferences("Mediation_Shared_Preferences", 0).getInt(str, i);
    }

    /* renamed from: b */
    public static String m23038b(Context context) {
        if (C4957dc.m21521o0().mo20255a().mo19131b(context)) {
            return "Tablet";
        }
        return "Phone";
    }

    /* renamed from: a */
    public static long m23022a(Context context, String str, long j) {
        return context.getSharedPreferences("Mediation_Shared_Preferences", 0).getLong(str, j);
    }

    /* renamed from: a */
    public static JSONObject m23029a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(jSONObject.toString());
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject2.get(next);
            if ((obj instanceof JSONObject) && jsonObjectInit.optJSONObject(next) != null) {
                jsonObjectInit.put(next, m23029a(jsonObjectInit.getJSONObject(next), (JSONObject) obj));
            } else {
                jsonObjectInit.put(next, obj);
            }
        }
        return jsonObjectInit;
    }

    /* renamed from: a */
    public static List<Pair<String, String>> m23027a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            if (jSONObject != JSONObject.NULL) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!jSONObject.get(next).toString().isEmpty()) {
                        arrayList.add(new Pair(next, jSONObject.get(next).toString()));
                    }
                }
            }
            return arrayList;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return arrayList;
        }
    }

    /* renamed from: a */
    public static boolean m23035a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static String m23023a() {
        try {
            return new Throwable().getStackTrace()[1].getMethodName();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }
}
