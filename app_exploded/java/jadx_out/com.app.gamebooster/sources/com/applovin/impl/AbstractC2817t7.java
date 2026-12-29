package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Toast;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2771c;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3597R5;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.MA2;
import p000.Xz2;

/* renamed from: com.applovin.impl.t7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2817t7 {

    /* renamed from: a */
    private static final int[] f25999a = {60, 60, 24, 7, 4, 12};

    /* renamed from: b */
    private static final String[] f26000b = {" second", " minute", " hour", " day", " week", " month"};

    /* renamed from: c */
    private static final String[] f26001c = {"s", "m", "h", "d", "w", C5626m.f40443M};

    /* renamed from: d */
    private static final DecimalFormat f26002d = new DecimalFormat();

    /* renamed from: e */
    private static final Random f26003e = new Random();

    /* renamed from: f */
    private static Boolean f26004f;

    /* renamed from: g */
    private static Boolean f26005g;

    /* renamed from: h */
    private static String f26006h;

    /* renamed from: i */
    private static Boolean f26007i;

    /* renamed from: com.applovin.impl.t7$a */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareToIgnoreCase(str2);
        }
    }

    /* renamed from: com.applovin.impl.t7$b */
    public class b extends AbstractC2861y4 {

        /* renamed from: a */
        final /* synthetic */ String f26008a;

        public b(String str) {
            this.f26008a = str;
        }

        @Override // com.applovin.impl.AbstractC2861y4
        /* renamed from: a */
        public Map mo11708a() {
            return CollectionUtils.hashMap("name", "Utils:" + this.f26008a);
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(C5666h.f41162a, view, url);
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted(C5666h.f41162a, view, url);
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            BrandSafetyUtils.onWebViewReceivedError(C5666h.f41162a, view, errorCode, description, failingUrl);
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41162a, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // com.applovin.impl.AbstractC2861y4, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            boolean shouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41162a, view, url, shouldOverrideUrlLoading);
            return shouldOverrideUrlLoading;
        }
    }

    /* renamed from: a */
    public static double m15135a(long j) {
        return j / 1024.0d;
    }

    /* renamed from: b */
    public static float m15193b(float f) {
        return f * 1000.0f;
    }

    /* renamed from: d */
    public static double m15215d(long j) {
        return j / 1000.0d;
    }

    /* renamed from: e */
    public static long m15222e(String str) {
        if (!StringUtils.isValidString(str)) {
            return Long.MAX_VALUE;
        }
        try {
            return Color.parseColor(str);
        } catch (Throwable unused) {
            return Long.MAX_VALUE;
        }
    }

    /* renamed from: f */
    public static String m15228f(String str) {
        return (str == null || str.length() <= 4) ? "NOKEY" : str.substring(str.length() - 4);
    }

    /* renamed from: g */
    public static int m15230g(String str) {
        int i = 0;
        for (String str2 : str.replaceAll("-beta", ".").split("\\.")) {
            if (str2.length() > 2) {
                C2803p.m15046h("Utils", "Version number components cannot be longer than two digits -> ".concat(str));
                return i;
            }
            i = (i * 100) + Integer.parseInt(str2);
        }
        return !str.contains("-beta") ? (i * 100) + 99 : i;
    }

    /* renamed from: h */
    public static boolean m15232h() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        try {
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
        } catch (Throwable th) {
            C2803p.m15043c("Utils", "Exception thrown while getting memory state.", th);
        }
        int i = runningAppProcessInfo.importance;
        return i == 100 || i == 200;
    }

    /* renamed from: i */
    public static boolean m15235i() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: j */
    public static boolean m15236j() {
        return !m15187a("com.applovin.sdk.AppLovinSdk");
    }

    /* renamed from: k */
    public static boolean m15238k() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                String displayName = networkInterfaces.nextElement().getDisplayName();
                if (displayName.contains("tun") || displayName.contains("ppp") || displayName.contains("ipsec")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C2803p.m15043c("Utils", "Unable to check Network Interfaces", th);
            return false;
        }
    }

    /* renamed from: l */
    public static boolean m15240l() {
        Context m14609p = C2782l.m14609p();
        if (m14609p != null) {
            return C2856y.m15692a(m14609p).m15694a("applovin.sdk.verbose_logging");
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m15242m(Context context) {
        if (context == null) {
            context = C2782l.m14609p();
        }
        if (context != null) {
            return C2856y.m15692a(context).m15695a("applovin.sdk.verbose_logging", false);
        }
        return false;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41162a);
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public static int m15137a(int i, int i2) {
        return (i < 0 || i > 100) ? i2 : i;
    }

    /* renamed from: b */
    public static long m15194b(long j) {
        return j * 8;
    }

    /* renamed from: c */
    public static void m15212c() {
    }

    /* renamed from: d */
    public static int m15216d(int i) {
        return i * 1024;
    }

    /* renamed from: i */
    public static Boolean m15234i(Context context) {
        if (context == null) {
            return null;
        }
        Boolean bool = f26007i;
        if (bool != null) {
            return bool;
        }
        try {
            String m15693a = C2856y.m15692a(context).m15693a();
            String m15210c = m15210c(context);
            if (m15210c == null) {
                return null;
            }
            if (m15210c.equals(m15693a)) {
                Boolean bool2 = Boolean.TRUE;
                f26007i = bool2;
                return bool2;
            }
            if (TextUtils.isEmpty(m15693a) && m15210c.equals(context.getPackageName())) {
                Boolean bool3 = Boolean.TRUE;
                f26007i = bool3;
                return bool3;
            }
            Boolean bool4 = Boolean.FALSE;
            f26007i = bool4;
            return bool4;
        } catch (Throwable th) {
            C2803p.m15041b("Utils", "Unable to determine if the current process is the main process", th);
            return null;
        }
    }

    /* renamed from: j */
    public static boolean m15237j(Context context) {
        if (f26005g == null) {
            f26005g = Boolean.valueOf("com.applovin.apps.playables".equals(context.getPackageName()));
        }
        return f26005g.booleanValue();
    }

    /* renamed from: a */
    public static void m15165a() {
    }

    /* renamed from: b */
    public static void m15200b() {
    }

    /* renamed from: c */
    public static int m15207c(int i) {
        return m15137a(i, 95);
    }

    /* renamed from: d */
    public static int m15217d(Context context) {
        WindowManager m15226f = m15226f(context);
        if (m15226f == null) {
            return 0;
        }
        return m15226f.getDefaultDisplay().getRotation();
    }

    /* renamed from: e */
    public static String m15224e() {
        try {
            for (Field field : Build.VERSION_CODES.class.getFields()) {
                if (field.getInt(null) == Build.VERSION.SDK_INT) {
                    return field.getName();
                }
            }
            return "";
        } catch (Throwable th) {
            C2803p.m15043c("Utils", "Unable to get Android SDK codename", th);
            return "";
        }
    }

    /* renamed from: l */
    public static boolean m15241l(Context context) {
        if (context == null) {
            return false;
        }
        try {
            context.getResources();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m15183a(long j, long j2) {
        return (j & j2) != 0;
    }

    /* renamed from: b */
    public static void m15202b(String str, String str2) {
        if (str == null || str.length() <= m15216d(8)) {
            return;
        }
        C2803p.m15048j(str2, "Provided custom data parameter longer than supported (" + str.length() + " bytes, " + m15216d(8) + " maximum)");
    }

    /* renamed from: c */
    public static long m15208c(float f) {
        return m15140a(m15193b(f));
    }

    /* renamed from: f */
    public static WindowManager m15226f(Context context) {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        StrictMode.setVmPolicy(vmPolicy);
        return windowManager;
    }

    /* renamed from: a */
    public static String m15156a(Map map, boolean z) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            if (z) {
                TreeMap treeMap = new TreeMap(new a());
                treeMap.putAll(map);
                map = treeMap;
            }
            for (Map.Entry entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(C5126m4.j.f36035c);
                }
                Object value = entry.getValue();
                if (value instanceof String) {
                    String str = (String) value;
                    if (str.contains(C5126m4.j.f36035c)) {
                        value = str.replace(C5126m4.j.f36035c, "%26");
                    }
                }
                sb.append(entry.getKey());
                sb.append(C3597R5.f29677U);
                sb.append(value);
            }
            return sb.toString();
        }
        return "";
    }

    /* renamed from: c */
    public static double m15206c(long j) {
        return m15135a(m15194b(j));
    }

    /* renamed from: d */
    public static String m15218d() {
        try {
            return Build.VERSION.RELEASE + " (" + m15224e() + " - API " + Build.VERSION.SDK_INT + ")";
        } catch (Throwable th) {
            C2803p.m15043c("Utils", "Unable to get Android OS info", th);
            return "";
        }
    }

    /* renamed from: h */
    public static boolean m15233h(Context context) {
        if (f26004f == null) {
            f26004f = Boolean.valueOf("com.applovin.apps.dspdemo".equals(context.getPackageName()));
        }
        return f26004f.booleanValue();
    }

    /* renamed from: b */
    public static String m15199b(Class cls, String str) {
        try {
            Field m15157a = m15157a(cls, str);
            m15157a.setAccessible(true);
            return (String) m15157a.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m15214c(C2782l c2782l) {
        String str = c2782l.m14700p0().getExtraParameters().get("run_in_release_mode");
        return ((StringUtils.isValidString(str) && Boolean.parseBoolean(str)) || (C2782l.m14609p().getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    /* renamed from: d */
    public static byte[] m15221d(byte[] bArr) {
        if (bArr == null || bArr.length == 0 || !m15205b(bArr)) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = gZIPInputStream.read(bArr2);
            if (read > 0) {
                byteArrayOutputStream.write(bArr2, 0, read);
            } else {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* renamed from: e */
    public static boolean m15225e(C2782l c2782l) {
        if (((Boolean) c2782l.m14652a(C2548c5.f23703i2)).booleanValue()) {
            return c2782l.m14700p0().isMuted();
        }
        return ((Boolean) c2782l.m14652a(C2548c5.f23685g2)).booleanValue();
    }

    /* renamed from: f */
    public static C2782l m15227f() {
        C2782l c2782l = C2782l.f25691E0;
        if (c2782l != null) {
            return c2782l;
        }
        Context m14609p = C2782l.m14609p();
        if (m14609p == null) {
            return null;
        }
        return AppLovinSdk.getInstance(m14609p).m15979a();
    }

    /* renamed from: g */
    public static boolean m15231g(Context context) {
        return C2856y.m15692a(context).m15694a("applovin.sdk.is_test_environment");
    }

    /* renamed from: k */
    public static boolean m15239k(Context context) {
        String packageName = context.getPackageName();
        return "com.revolverolver.fliptrickster".equals(packageName) || "com.mindstormstudios.idlemakeover".equals(packageName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m15201b(AppLovinAd appLovinAd, C2782l c2782l) {
        if (appLovinAd instanceof AppLovinAdBase) {
            AppLovinAdBase appLovinAdBase = (AppLovinAdBase) appLovinAd;
            String m14692k0 = c2782l.m14692k0();
            String m14692k02 = appLovinAdBase.getSdk().m14692k0();
            if (m14692k0.equals(m14692k02)) {
                return;
            }
            String str = "Ad was loaded from sdk with key: " + m14692k02 + ", but is being rendered from sdk with key: " + m14692k0;
            C2803p.m15046h("AppLovinAd", str);
            m15175a(str, appLovinAdBase, "AppLovinAd", c2782l);
        }
    }

    /* renamed from: c */
    public static long m15209c(byte[] bArr) {
        return m15142a(bArr, 0);
    }

    /* renamed from: g */
    public static int m15229g() {
        int systemBars;
        int displayCutout;
        if (!AbstractC2710p0.m13656b()) {
            return 0;
        }
        systemBars = WindowInsets.Type.systemBars();
        displayCutout = WindowInsets.Type.displayCutout();
        return systemBars | displayCutout;
    }

    /* renamed from: c */
    public static String m15211c(String str) {
        return str.replace("ALPlayableAnalytics.trackEvent = ", "ALPlayableAnalytics.trackEvent = function (eventName) {const SDK_URL = 'applovin://com.applovin.sdk/playable_event';if (!Object.values(ALPlayableEvent).includes(eventName)) {var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=0&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();return;}var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=1&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();}; ALPlayableAnalytics.trackEvent_ignore = ");
    }

    /* renamed from: c */
    public static String m15210c(Context context) {
        int myPid;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        if (StringUtils.isValidString(f26006h)) {
            return f26006h;
        }
        try {
            myPid = Process.myPid();
            runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        } catch (Throwable th) {
            C2803p.m15041b("Utils", "Unable to determine process name", th);
        }
        if (runningAppProcesses == null) {
            C2803p.m15042c("Utils", "No running app processes. Unable to determine process name");
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (myPid == runningAppProcessInfo.pid) {
                String str = runningAppProcessInfo.processName;
                f26006h = str;
                return str;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static Context m15223e(Context context) {
        return m15241l(context) ? context : C2782l.m14609p();
    }

    /* renamed from: b */
    public static String m15198b(Context context) {
        Point m13652b = AbstractC2710p0.m13652b(context);
        int i = m13652b.x;
        int i2 = m13652b.y;
        int m15217d = m15217d(context);
        if ((i > i2 && (m15217d == 0 || m15217d == 2)) || (i2 > i && (m15217d == 1 || m15217d == 3))) {
            return m15148a(m15217d);
        }
        return m15197b(m15217d);
    }

    /* renamed from: d */
    public static String m15219d(String str) {
        return m15155a(str, str.split("\\.").length);
    }

    /* renamed from: d */
    public static boolean m15220d(C2782l c2782l) {
        String str = c2782l.m14700p0().getExtraParameters().get("user_agent_collection_enabled");
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return true;
    }

    /* renamed from: a */
    public static Map m15163a(Map map) {
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                hashMap.put((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return hashMap;
    }

    /* renamed from: b */
    private static String m15197b(int i) {
        if (i == 0) {
            return C5126m4.i.f35924G;
        }
        if (i == 1) {
            return "landscape_right";
        }
        if (i == 2) {
            return "portrait_upside_down";
        }
        if (i != 3) {
            return "unknown";
        }
        return "landscape_left";
    }

    /* renamed from: a */
    public static boolean m15189a(String str, List list) {
        return StringUtils.startsWithAtLeastOnePrefix(str, list);
    }

    /* renamed from: a */
    public static long m15141a(C2782l c2782l) {
        long longValue = ((Long) c2782l.m14652a(C2548c5.f23564R5)).longValue();
        long longValue2 = ((Long) c2782l.m14652a(C2548c5.f23572S5)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        return (longValue <= 0 || longValue2 <= 0) ? currentTimeMillis : (longValue - longValue2) + currentTimeMillis;
    }

    /* renamed from: a */
    public static void m15180a(String str, String str2, Map map) {
        if (map.containsKey(str)) {
            map.put(str2, map.get(str));
            map.remove(str);
        }
    }

    /* renamed from: b */
    private static long m15195b(String str) {
        if (str == null) {
            return 0L;
        }
        return new File(str).length();
    }

    /* renamed from: b */
    public static boolean m15205b(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    /* renamed from: b */
    public static boolean m15203b(C2782l c2782l) {
        try {
            JSONObject.wrap(JSONObject.NULL);
            return true;
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (!C2803p.m15039a()) {
                return false;
            }
            c2782l.m14635Q().m15055d("Utils", "Failed to wrap JSONObject with exception", th);
            return false;
        }
    }

    /* renamed from: a */
    private static long m15140a(float f) {
        return Math.round(f);
    }

    /* renamed from: b */
    public static boolean m15204b(List list) {
        Context m14609p = C2782l.m14609p();
        if (m14609p == null) {
            C2803p.m15046h("Utils", "Failed to check whether or not app is member of package names");
            return false;
        }
        return list.contains(m14609p.getPackageName());
    }

    /* renamed from: a */
    public static String m15150a(long j, boolean z) {
        String str;
        String[] strArr = z ? f26000b : f26001c;
        long currentTimeMillis = (System.currentTimeMillis() - j) / 1000;
        for (int i = 0; i < strArr.length; i++) {
            long j2 = f25999a[i];
            if (currentTimeMillis < j2) {
                if (currentTimeMillis <= 0) {
                    return z ? "just now" : "now";
                }
                String str2 = "";
                if (!z || currentTimeMillis <= 1) {
                    str = "";
                } else {
                    str = "s";
                }
                if (z) {
                    str2 = " ago";
                }
                return String.format("%d%s%s%s", Long.valueOf(currentTimeMillis), strArr[i], str, str2);
            }
            currentTimeMillis /= j2;
        }
        return z ? "just now" : "now";
    }

    /* renamed from: b */
    public static WebView m15196b(Context context, String str) {
        return m15145a(context, str, false);
    }

    /* renamed from: a */
    public static double m15136a(String str, double d) {
        try {
            return Double.parseDouble(str);
        } catch (Throwable th) {
            C2803p.m15043c("Utils", "Failed to parse double from String: " + str, th);
            return d;
        }
    }

    /* renamed from: a */
    public static String m15152a(Uri uri, String str, C2782l c2782l) {
        List m14674c = c2782l.m14674c(C2548c5.f23479H0);
        String lastPathSegment = uri.getLastPathSegment();
        if (m14674c.contains(lastPathSegment)) {
            return lastPathSegment;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String queryParameter = uri.getQueryParameter(it.next());
            if (StringUtils.isValidString(queryParameter)) {
                arrayList.add(queryParameter);
            }
        }
        arrayList.addAll(uri.getPathSegments());
        String encodeUriString = StringUtils.encodeUriString(TextUtils.join("_", arrayList));
        Integer num = (Integer) c2782l.m14652a(C2548c5.f23487I0);
        int length = StringUtils.emptyIfNull(str).length() + StringUtils.emptyIfNull(encodeUriString).length();
        if (length > num.intValue() && StringUtils.isValidString(encodeUriString)) {
            encodeUriString = encodeUriString.substring(length - num.intValue());
        }
        return (StringUtils.isValidString(encodeUriString) && StringUtils.isValidString(str)) ? AbstractC0804Lz.m4593j(str, encodeUriString) : encodeUriString;
    }

    /* renamed from: a */
    public static void m15177a(String str, MaxAdFormat maxAdFormat, JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject.has("no_fill_reason")) {
            Object object = JsonUtils.getObject(jSONObject, "no_fill_reason", new Object());
            StringBuilder m4597n = AbstractC0804Lz.m4597n("\n**************************************************\nNO FILL received:\n..ID: \"", str, "\"\n..FORMAT: \"");
            m4597n.append(maxAdFormat != null ? maxAdFormat.getLabel() : "None");
            m4597n.append("\"\n..SDK KEY: \"");
            m4597n.append(c2782l.m14692k0());
            m4597n.append("\"\n..PACKAGE NAME: \"");
            m4597n.append(C2782l.m14609p().getPackageName());
            m4597n.append("\"\n..Reason: ");
            m4597n.append(object);
            m4597n.append("\n**************************************************\n");
            String sb = m4597n.toString();
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("AppLovinSdk", sb);
            }
        }
    }

    /* renamed from: a */
    public static AppLovinAd m15147a(AppLovinAd appLovinAd, C2782l c2782l) {
        if (!(appLovinAd instanceof C2771c)) {
            return appLovinAd;
        }
        C2771c c2771c = (C2771c) appLovinAd;
        AppLovinAd dequeueAd = c2782l.m14693l().dequeueAd(c2771c.getAdZone());
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15050a("Utils", "Dequeued ad for dummy ad: " + dequeueAd);
        }
        if (dequeueAd != null) {
            c2771c.m14414a(dequeueAd);
            ((AppLovinAdImpl) dequeueAd).setDummyAd(c2771c);
            return dequeueAd;
        }
        return c2771c.m14416f();
    }

    /* renamed from: a */
    public static C2819u m15146a(JSONObject jSONObject, C2782l c2782l) {
        return C2819u.m15253a(AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", null)), AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", null)), JsonUtils.getString(jSONObject, BrandSafetyEvent.f40638f, null), true, JsonUtils.getBoolean(jSONObject, "is_direct_sold", Boolean.FALSE).booleanValue());
    }

    /* renamed from: a */
    public static Field m15157a(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Class superclass = cls.getSuperclass();
            if (superclass == null) {
                return null;
            }
            return m15157a(superclass, str);
        }
    }

    /* renamed from: a */
    public static List m15159a(JSONObject jSONObject, String str, String str2, C2782l c2782l) {
        return m15160a(jSONObject, str, null, str2, null, false, c2782l);
    }

    /* renamed from: a */
    public static List m15160a(JSONObject jSONObject, String str, Map map, String str2, Map map2, boolean z, C2782l c2782l) {
        if (map == null) {
            map = new HashMap(1);
        }
        Map map3 = map;
        map3.put("{CLCODE}", str);
        return m15161a(jSONObject, map3, str2, map2, z, c2782l);
    }

    /* renamed from: a */
    public static List m15161a(JSONObject jSONObject, Map map, String str, Map map2, boolean z, C2782l c2782l) {
        ArrayList arrayList = new ArrayList(jSONObject.length() + 1);
        if (StringUtils.isValidString(str)) {
            arrayList.add(new C2562e(str, null, map2, z));
        }
        if (jSONObject.length() > 0) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                try {
                    String next = keys.next();
                    if (!TextUtils.isEmpty(next)) {
                        String optString = jSONObject.optString(next);
                        String replace = StringUtils.replace(next, map);
                        if (AppLovinSdkUtils.isValidString(optString)) {
                            optString = StringUtils.replace(optString, map);
                        }
                        arrayList.add(new C2562e(replace, optString, map2, z));
                    }
                } catch (Throwable th) {
                    c2782l.m14635Q();
                    if (C2803p.m15039a()) {
                        c2782l.m14635Q().m15051a("Utils", "Failed to create and add postback url.", th);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m15169a(C2782l c2782l, String str) {
        String m14692k0 = c2782l.m14692k0();
        if (((Boolean) c2782l.m14652a(C2548c5.f23835x)).booleanValue()) {
            if (m14692k0 == null || m14692k0.length() != 86) {
                m15179a(TextUtils.isEmpty(m14692k0) ? "Empty SDK key" : "Invalid SDK key length", str, c2782l);
            }
        }
    }

    /* renamed from: a */
    private static void m15179a(String str, String str2, C2782l c2782l) {
        m15175a(str, (AppLovinAdBase) null, str2, c2782l);
    }

    /* renamed from: a */
    private static void m15175a(String str, AppLovinAdBase appLovinAdBase, String str2, C2782l c2782l) {
        StringBuilder sb = new StringBuilder("sdkKey=");
        sb.append(c2782l.m14692k0());
        if (appLovinAdBase != null) {
            sb.append(",adSdkKey=");
            sb.append(appLovinAdBase.getSdk().m14692k0());
        }
        HashMap hashMap = new HashMap();
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, sb.toString(), hashMap);
        CollectionUtils.putStringIfValid("error_message", str, hashMap);
        c2782l.m14617E().m12564a(C2595h2.f24298e1, str2, hashMap);
    }

    /* renamed from: a */
    public static Map m15164a(Map map, C2782l c2782l) {
        Map map2 = CollectionUtils.map(map);
        for (String str : map2.keySet()) {
            String str2 = (String) map2.get(str);
            if (str2 != null) {
                map2.put(str, StringUtils.encodeUriString(str2));
            }
        }
        return map2;
    }

    /* renamed from: a */
    public static String m15151a(Context context, String str, C2782l c2782l) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            if (queryIntentActivities.isEmpty()) {
                return null;
            }
            return queryIntentActivities.get(0).activityInfo.name;
        } catch (Throwable th) {
            c2782l.m14617E().m14054a(str, th);
            return null;
        }
    }

    /* renamed from: a */
    private static String m15148a(int i) {
        if (i == 0) {
            return "landscape_right";
        }
        if (i == 1) {
            return "portrait_upside_down";
        }
        if (i == 2) {
            return "landscape_left";
        }
        if (i != 3) {
            return "unknown";
        }
        return C5126m4.i.f35924G;
    }

    /* renamed from: a */
    public static boolean m15187a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m15190a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (m15187a((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m15172a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(1);
        thread.start();
    }

    /* renamed from: a */
    public static void m15171a(Closeable closeable, C2782l c2782l) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            if (c2782l != null) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("Utils", "Unable to close stream: " + closeable, th);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m15181a(HttpURLConnection httpURLConnection, C2782l c2782l) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            AppLovinNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
        } catch (Throwable th) {
            if (c2782l != null) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("Utils", "Unable to disconnect connection: " + httpURLConnection, th);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m15174a(String str, Context context) {
        AppLovinSdkUtils.runOnUiThread(new Xz2(context, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15167a(Context context, String str) {
        Toast makeText = Toast.makeText(context, str, 0);
        makeText.setMargin(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.1f);
        makeText.show();
    }

    /* renamed from: a */
    public static void m15176a(String str, MaxAd maxAd, Context context) {
        Toast.makeText(context, maxAd.getFormat().getLabel() + ": " + str, 1).show();
    }

    /* renamed from: a */
    public static boolean m15186a(AppLovinAdSize appLovinAdSize) {
        return appLovinAdSize == AppLovinAdSize.BANNER || appLovinAdSize == AppLovinAdSize.MREC || appLovinAdSize == AppLovinAdSize.LEADER;
    }

    /* renamed from: a */
    public static String m15154a(Object obj) {
        if (obj instanceof AbstractC2546c3) {
            return ((AbstractC2546c3) obj).m11934T();
        }
        if (AbstractC2501a4.m11540a(obj)) {
            return ((AbstractC2770b) obj).getMediationServeId();
        }
        return null;
    }

    /* renamed from: a */
    public static List m15162a(boolean z, AbstractC2770b abstractC2770b, C2782l c2782l, Context context) {
        if (abstractC2770b instanceof C2827u7) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = new ArrayList(abstractC2770b.m14383m().keySet()).iterator();
        while (it.hasNext()) {
            Uri parse = Uri.parse((String) it.next());
            if (m15184a(parse, c2782l, context)) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15053b("Utils", "Cached HTML asset missing: " + parse);
                }
                arrayList.add(parse);
            }
        }
        Uri mo14251n0 = abstractC2770b.mo14251n0();
        if (z && mo14251n0 != null && m15184a(mo14251n0, c2782l, context)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("Utils", "Cached video missing: " + mo14251n0);
            }
            arrayList.add(mo14251n0);
        }
        return arrayList;
    }

    /* renamed from: a */
    private static boolean m15184a(Uri uri, C2782l c2782l, Context context) {
        return !c2782l.m14624I().m14851c(uri.getLastPathSegment(), context) || (((Boolean) c2782l.m14652a(C2548c5.f23680f6)).booleanValue() && (m15195b(uri.getPath()) > 0L ? 1 : (m15195b(uri.getPath()) == 0L ? 0 : -1)) == 0);
    }

    /* renamed from: a */
    public static boolean m15191a(List list, AbstractC2770b abstractC2770b) {
        if (list.isEmpty()) {
            return false;
        }
        List m14332S = abstractC2770b.m14332S();
        Map m14383m = abstractC2770b.m14383m();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (m14332S.contains((String) m14383m.get(((Uri) it.next()).toString()))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m15170a(MaxError maxError, String str, Context context) {
        StringBuilder sb = new StringBuilder();
        if (maxError.getCode() == -5001) {
            for (MaxNetworkResponseInfo maxNetworkResponseInfo : maxError.getWaterfall().getNetworkResponses()) {
                MaxError error = maxNetworkResponseInfo.getError();
                String name = maxNetworkResponseInfo.getMediatedNetwork().getName();
                sb.append(AbstractC0804Lz.m4594k("\nFailed to load ", str, " from ", name, ":\n"));
                sb.append("\nMAX Error " + error.getCode() + ": " + error.getMessage() + IOUtils.LINE_SEPARATOR_UNIX);
                StringBuilder m4597n = AbstractC0804Lz.m4597n(IOUtils.LINE_SEPARATOR_UNIX, name, " Error ");
                m4597n.append(error.getMediatedNetworkErrorCode());
                m4597n.append(": ");
                m4597n.append(error.getMediatedNetworkErrorMessage());
                m4597n.append("\n\n");
                sb.append(m4597n.toString());
            }
        } else {
            StringBuilder m4597n2 = AbstractC0804Lz.m4597n("Failed to load ", str, " with error ");
            m4597n2.append(maxError.getCode());
            m4597n2.append(": ");
            m4597n2.append(maxError.getMessage());
            sb.append(m4597n2.toString());
        }
        m15178a("", sb.toString(), context);
    }

    /* renamed from: a */
    public static void m15178a(String str, String str2, Context context) {
        new AlertDialog.Builder(context).setTitle(str).setMessage(str2).setNegativeButton(R.string.ok, (DialogInterface.OnClickListener) null).create().show();
    }

    /* renamed from: a */
    public static boolean m15182a(double d) {
        if (d >= 100.0d) {
            return true;
        }
        return d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && ((double) f26003e.nextFloat()) < d / 100.0d;
    }

    /* renamed from: a */
    public static byte[] m15192a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static long m15142a(byte[] bArr, int i) {
        int i2 = i + 8;
        if (bArr.length < i2) {
            throw new IllegalArgumentException("byte array must be at least 8 bytes long");
        }
        long j = 0;
        while (i < i2) {
            j |= (bArr[i] & 255) << (i * 8);
            i++;
        }
        return j;
    }

    /* renamed from: a */
    public static int m15138a(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "always_finish_activities", 0);
    }

    /* renamed from: a */
    public static String m15155a(String str, int i) {
        String[] split = StringUtils.toDigitsOnlyVersionString(str).split("\\.");
        if (split.length == i) {
            return String.join(".", split);
        }
        if (split.length > i) {
            return String.join(".", new ArrayList(Arrays.asList(split)).subList(0, i));
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(split));
        arrayList.addAll(Collections.nCopies(i - arrayList.size(), "0"));
        return String.join(".", arrayList);
    }

    /* renamed from: a */
    public static int m15139a(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2)) {
            return 1;
        }
        String digitsOnlyVersionString = StringUtils.toDigitsOnlyVersionString(str);
        String digitsOnlyVersionString2 = StringUtils.toDigitsOnlyVersionString(str2);
        try {
            String[] split = digitsOnlyVersionString.split("\\.");
            String[] split2 = digitsOnlyVersionString2.split("\\.");
            int max = Math.max(split.length, split2.length);
            int i = 0;
            while (i < max) {
                String str3 = i < split.length ? split[i] : "0";
                String str4 = i < split2.length ? split2[i] : "0";
                int parseInt = Integer.parseInt(str3);
                int parseInt2 = Integer.parseInt(str4);
                if (parseInt < parseInt2) {
                    return -1;
                }
                if (parseInt > parseInt2) {
                    return 1;
                }
                i++;
            }
            return 0;
        } catch (Throwable th) {
            C2803p.m15043c("Utils", "Failed to process version string.", th);
            return 0;
        }
    }

    /* renamed from: a */
    public static WebView m15145a(Context context, String str, boolean z) {
        try {
            WebView webView = new WebView(context);
            if (!z) {
                return webView;
            }
            webView.setWebViewClient(new b(str));
            return webView;
        } catch (Throwable th) {
            C2803p.m15043c("Utils", "Failed to initialize WebView for " + str + ".", th);
            return null;
        }
    }

    /* renamed from: a */
    public static void m15168a(Uri uri, Activity activity, C2782l c2782l) {
        if (activity == null) {
            activity = c2782l.m14714w0();
        }
        Intent intent = new Intent(activity, (Class<?>) AppLovinWebViewActivity.class);
        intent.putExtra("sdk_key", c2782l.m14692k0());
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, uri.toString());
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
    }

    /* renamed from: a */
    public static String m15149a(int i, Context context, C2782l c2782l) {
        if (i == 0) {
            return "";
        }
        try {
            InputStream openRawResource = context.getResources().openRawResource(i);
            try {
                byte[] bArr = new byte[openRawResource.available()];
                openRawResource.read(bArr);
                return new String(bArr);
            } catch (IOException e) {
                if (c2782l != null) {
                    c2782l.m14635Q();
                    if (C2803p.m15039a()) {
                        c2782l.m14635Q().m15051a("Utils", "Opening raw resource file threw exception", e);
                    }
                }
                return "";
            } finally {
                m15171a(openRawResource, c2782l);
            }
        } catch (Throwable th) {
            if (c2782l != null) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("Utils", "Failed to retrieve resource " + i, th);
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m15185a(MaxAdFormat maxAdFormat, MaxAdFormat maxAdFormat2) {
        if (maxAdFormat == null || maxAdFormat2 == null) {
            return false;
        }
        if (maxAdFormat == maxAdFormat2) {
            return true;
        }
        if (maxAdFormat.isAdViewAd() && maxAdFormat2.isAdViewAd()) {
            return true;
        }
        return maxAdFormat.isFullscreenAd() && maxAdFormat2.isFullscreenAd();
    }

    /* renamed from: a */
    public static boolean m15188a(String str, C2782l c2782l) {
        if (str == null) {
            return false;
        }
        return StringUtils.containsAtLeastOneSubstring(str, c2782l.m14674c(C2548c5.f23800t0));
    }

    /* renamed from: a */
    public static ActivityManager.MemoryInfo m15143a(ActivityManager activityManager) {
        if (activityManager == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo;
        } catch (Throwable th) {
            C2803p.m15041b("Utils", "Unable to collect memory info.", th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m15153a(AppLovinSdkSettings appLovinSdkSettings) {
        String emptyIfNull = StringUtils.emptyIfNull(appLovinSdkSettings.getExtraParameters().get("applovin_unity_metadata"));
        if (TextUtils.isEmpty(emptyIfNull)) {
            return null;
        }
        Map<String, String> tryToStringMap = JsonUtils.tryToStringMap(JsonUtils.jsonObjectFromJsonString(emptyIfNull, new JSONObject()));
        if (CollectionUtils.isEmpty(tryToStringMap)) {
            return null;
        }
        return tryToStringMap.get("UnityVersion");
    }

    /* renamed from: a */
    public static void m15173a(String str, int i, int i2, C2748s1 c2748s1) {
        if (i > i2) {
            c2748s1.m12564a(C2595h2.f24304g1, str, CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, i + " Leaking Instances"));
        }
    }

    /* renamed from: a */
    public static void m15166a(float f, long j, C2782l c2782l) {
        Vibrator vibrator = (Vibrator) C2782l.m14609p().getSystemService("vibrator");
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        try {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15050a("Utils", "Vibrating with intensity: " + f + " for duration: " + j + "ms");
            }
            if (AbstractC2710p0.m13662d()) {
                vibrator.vibrate(VibrationEffect.createOneShot(j, Math.max(1, Math.min(255, (int) (255.0f * f)))));
            } else {
                vibrator.vibrate(j);
            }
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("Utils", "Failed to vibrate", th);
            }
            HashMap hashMap = new HashMap();
            hashMap.put("top_main_method", th.toString());
            StringBuilder sb = new StringBuilder("intensity=");
            sb.append(f);
            hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, MA2.m4661j(j, ", duration=", sb));
            c2782l.m14617E().m12564a(C2595h2.f24295d1, "hapticsVibrate", hashMap);
        }
    }

    /* renamed from: a */
    public static List m15158a(String str, List list, C2782l c2782l) {
        if (CollectionUtils.isEmpty(list)) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null || CollectionUtils.isEmpty(arrayList)) {
                        break;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (StringUtils.containsIgnoreCase(readLine, str2)) {
                            arrayList2.add(str2);
                            it.remove();
                        }
                    }
                } finally {
                }
            }
            bufferedReader.close();
            return arrayList2;
        } catch (Throwable th) {
            c2782l.m14617E().m14057b("Utils", "getStringsPresentInFileLines", th);
            return arrayList2;
        }
    }

    /* renamed from: a */
    public static PackageInfo m15144a(Context context, int i) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), i);
        } catch (Throwable unused) {
            return null;
        }
    }
}
