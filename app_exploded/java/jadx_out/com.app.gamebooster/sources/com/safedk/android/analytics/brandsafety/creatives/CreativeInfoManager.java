package com.safedk.android.analytics.brandsafety.creatives;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.media3.common.C1848C;
import com.adjust.sdk.Constants;
import com.android.volley.Response;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.ads.MaxAdView;
import com.ironsource.C5126m4;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.AbstractC5572b;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.C5628o;
import com.safedk.android.analytics.brandsafety.C5629p;
import com.safedk.android.analytics.brandsafety.InterfaceC5571a;
import com.safedk.android.analytics.brandsafety.InterfaceC5635v;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.analytics.brandsafety.NativeFinder;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.C5652e;
import com.safedk.android.internal.C5653f;
import com.safedk.android.internal.C5654g;
import com.safedk.android.internal.SafeDKSource;
import com.safedk.android.internal.SafeDKSourceMBridge;
import com.safedk.android.internal.SafeDKSourceMintegral;
import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.AdNetworkDependency;
import com.safedk.android.utils.annotations.SDKDependancy;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.BufferedSource;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class CreativeInfoManager {

    /* renamed from: A */
    private static final String f39273A = "ADMOB_BIDDING";

    /* renamed from: B */
    private static final String f39274B = "ADMOB_NATIVE_NETWORK";

    /* renamed from: C */
    private static final String f39275C = "GOOGLE_AD_MANAGER_DIRECT_SOLD";

    /* renamed from: D */
    private static final String f39276D = "MINTEGRAL_NETWORK";

    /* renamed from: E */
    private static final String f39277E = "MINTEGRAL_BIDDING";

    /* renamed from: F */
    private static final String f39278F = "MINTEGRAL_NATIVE_BIDDING";

    /* renamed from: G */
    private static final String f39279G = "FYBER_NETWORK";

    /* renamed from: H */
    private static final String f39280H = "FYBER_BIDDING";

    /* renamed from: I */
    private static final String f39281I = "INNERACTIVE_BIDDING";

    /* renamed from: J */
    private static final String f39282J = "ADCOLONY_NETWORK";

    /* renamed from: K */
    private static final String f39283K = "ADCOLONY_BIDDING";

    /* renamed from: L */
    private static final String f39284L = "AMAZON_NETWORK";

    /* renamed from: M */
    private static final String f39285M = "AMAZON_BIDDING";

    /* renamed from: N */
    private static final String f39286N = "AMAZON_MARKETPLACE_NETWORK";

    /* renamed from: O */
    private static final String f39287O = "CHARTBOOST_NETWORK";

    /* renamed from: P */
    private static final String f39288P = "CHARTBOOST_BIDDING";

    /* renamed from: Q */
    private static final String f39289Q = "GOOGLE_AD_MANAGER_NETWORK";

    /* renamed from: R */
    private static final String f39290R = "GOOGLE_AD_MANAGER_BIDDING";

    /* renamed from: S */
    private static final String f39291S = "GOOGLE_AD_MANAGER_NATIVE_NETWORK";

    /* renamed from: T */
    private static final String f39292T = "INMOBI_NETWORK";

    /* renamed from: U */
    private static final String f39293U = "INMOBI_BIDDING";

    /* renamed from: V */
    private static final String f39294V = "INMOBI_NATIVE_BIDDING";

    /* renamed from: W */
    private static final String f39295W = "MAIO_NETWORK";

    /* renamed from: X */
    private static final String f39296X = "MAIO_BIDDING";

    /* renamed from: Y */
    private static final String f39297Y = "MYTARGET_NETWORK";

    /* renamed from: Z */
    private static final String f39298Z = "MYTARGET_BIDDING";

    /* renamed from: a */
    public static final String f39299a = "mime-type";

    /* renamed from: aA */
    private static final String f39300aA = "MOBILEFUSE_BIDDING";

    /* renamed from: aB */
    private static final String f39301aB = "PUBMATIC_BIDDING";

    /* renamed from: aE */
    private static boolean f39304aE = false;

    /* renamed from: aa */
    private static final String f39305aa = "NEND_NETWORK";

    /* renamed from: ab */
    private static final String f39306ab = "NEND_BIDDING";

    /* renamed from: ac */
    private static final String f39307ac = "OGURY_NETWORK";

    /* renamed from: ad */
    private static final String f39308ad = "OGURY_BIDDING";

    /* renamed from: ae */
    private static final String f39309ae = "OGURY_PRESAGE";

    /* renamed from: af */
    private static final String f39310af = "TIKTOK_NETWORK";

    /* renamed from: ag */
    private static final String f39311ag = "TIKTOK_BIDDING";

    /* renamed from: ah */
    private static final String f39312ah = "TIKTOK_NATIVE_BIDDING";

    /* renamed from: ai */
    private static final String f39313ai = "SMAATO_NETWORK";

    /* renamed from: aj */
    private static final String f39314aj = "SMAATO_BIDDING";

    /* renamed from: ak */
    private static final String f39315ak = "SNAP_NETWORK";

    /* renamed from: al */
    private static final String f39316al = "SNAP_BIDDING";

    /* renamed from: am */
    private static final String f39317am = "TAPJOY_NETWORK";

    /* renamed from: an */
    private static final String f39318an = "TAPJOY_BIDDING";

    /* renamed from: ao */
    private static final String f39319ao = "VERIZON_NETWORK";

    /* renamed from: ap */
    private static final String f39320ap = "VERIZON_BIDDING";

    /* renamed from: aq */
    private static final String f39321aq = "YANDEX_NETWORK";

    /* renamed from: ar */
    private static final String f39322ar = "YANDEX_BIDDING";

    /* renamed from: as */
    private static final String f39323as = "YANDEX_NATIVE_BIDDING";

    /* renamed from: at */
    private static final String f39324at = "LINE_NETWORK";

    /* renamed from: au */
    private static final String f39325au = "LINE_BIDDING";

    /* renamed from: av */
    private static final String f39326av = "VERVE_NETWORK";

    /* renamed from: aw */
    private static final String f39327aw = "VERVE_BIDDING";

    /* renamed from: ax */
    private static final String f39328ax = "BIDMACHINE_BIDDING";

    /* renamed from: ay */
    private static final String f39329ay = "MOLOCO_BIDDING";

    /* renamed from: az */
    private static final String f39330az = "MOLOCO_NATIVE_BIDDING";

    /* renamed from: b */
    public static final String f39331b = "encoding";

    /* renamed from: c */
    public static final String f39332c = "Content-Type";

    /* renamed from: e */
    public static final String f39334e = "APPLOVIN_NETWORK";

    /* renamed from: f */
    public static final String f39335f = "APPLOVIN_EXCHANGE";

    /* renamed from: g */
    public static final String f39336g = "APPLOVIN_DIRECTSOLD";

    /* renamed from: h */
    public static final String f39337h = "CUSTOM_NETWORK";

    /* renamed from: i */
    public static final String f39338i = "/mediate";

    /* renamed from: k */
    public static final String f39340k = "@!1:ad_fetch@!";

    /* renamed from: m */
    private static final String f39342m = "CreativeInfoManager";

    /* renamed from: n */
    private static final String f39343n = "timestamp";

    /* renamed from: o */
    private static final String f39344o = "urls";

    /* renamed from: s */
    private static final String f39348s = "IRONSOURCE_NETWORK";

    /* renamed from: t */
    private static final String f39349t = "IRONSOURCE_BIDDING";

    /* renamed from: u */
    private static final String f39350u = "VUNGLE_NETWORK";

    /* renamed from: v */
    private static final String f39351v = "VUNGLE_BIDDING";

    /* renamed from: w */
    private static final String f39352w = "VUNGLE_NATIVE_BIDDING";

    /* renamed from: x */
    private static final String f39353x = "UNITY_NETWORK";

    /* renamed from: y */
    private static final String f39354y = "UNITY_BIDDING";

    /* renamed from: z */
    private static final String f39355z = "ADMOB_NETWORK";

    /* renamed from: p */
    private static final List<String> f39345p = new ArrayList();
    private static TreeMap<String, AdNetworkDiscovery> adNetworkDiscoveries = new TreeMap<>();

    /* renamed from: q */
    private static final Map<String, String> f39346q = new HashMap();

    /* renamed from: r */
    private static final HashSet<String> f39347r = new HashSet<>();

    /* renamed from: d */
    public static final Set<String> f39333d = new LinkedHashSetWithItemLimit(10);

    /* renamed from: j */
    public static final List<String> f39339j = Arrays.asList("ms.applovin.com", "ms.applvn.com", "ms4.applovin.com", "ms4.applvn.com");

    /* renamed from: aC */
    private static final AtomicBoolean f39302aC = new AtomicBoolean(false);

    /* renamed from: aD */
    private static final ExecutorService f39303aD = Executors.newFixedThreadPool(2);

    /* renamed from: l */
    public static boolean f39341l = false;

    /* renamed from: a */
    public static HashSet<String> m25871a() {
        return f39347r;
    }

    /* renamed from: a */
    public static void m25882a(String str, WebView webView, String str2) {
        AdNetworkDiscovery m25939j = m25939j(str);
        if (m25939j != null && str2 != null && m25939j.mo25800a(str2)) {
            String m25366a = BrandSafetyUtils.m25366a((Object) webView);
            if (m25939j.mo25813b(str2)) {
                Logger.m26788d(f39342m, "handle mraid events : video begin for address = ", m25366a, ", sdk = ", str, ", url = ", str2);
                m25899a(str, m25366a, false, "mraid-event");
            } else if (m25939j.mo25821c(str2)) {
                Logger.m26788d(f39342m, "handle mraid events : video end for address = ", m25366a, ", sdk = ", str, ", url = ", str2);
                m25899a(str, m25366a, true, "mraid-event");
            } else if (m25939j.mo25828d(str2)) {
                Logger.m26787d(f39342m, Logger.FeatureTag.AD_CAPTURE, "handle mraid events : PP detection for address = ", m25366a, ", sdk = ", str);
                AbstractC5572b.m25678a(m25366a, C5626m.f40481q, new C5626m.a[0]);
                m25888a(str, m25366a);
            }
        }
    }

    /* renamed from: a */
    public static void m25888a(String str, String str2) {
        List<CreativeInfo> list;
        List<CreativeInfo> list2;
        if (SafeDK.getInstance() == null) {
            return;
        }
        if (SafeDK.getInstance().m25152z() != null) {
            list = SafeDK.getInstance().m25152z().mo25305a(str, str2);
        } else {
            list = null;
        }
        if (SafeDK.getInstance().m25089A() != null) {
            list2 = SafeDK.getInstance().m25089A().mo25305a(str, str2);
        } else {
            list2 = null;
        }
        List<CreativeInfo> a = SafeDK.getInstance().m25090B() != null ? SafeDK.getInstance().m25090B().mo25305a(str, str2) : null;
        if (list != null && !list.isEmpty()) {
            Logger.m26788d(f39342m, "request no sampling by address, calling interstitial method, : address = ", str2);
            m25913b(str, str2);
            return;
        }
        if (list2 != null && !list2.isEmpty()) {
            Logger.m26788d(f39342m, "request no sampling by address, calling banner method, : address = ", str2);
            m25884a(str, BrandSafetyUtils.AdType.BANNER, str2);
        } else if (a != null && !a.isEmpty()) {
            Logger.m26788d(f39342m, "request no sampling by address, calling MREC method, : address = ", str2);
            m25884a(str, BrandSafetyUtils.AdType.MREC, str2);
        } else {
            Logger.m26788d(f39342m, "request no sampling by address, WebView not found, : address = ", str2);
        }
    }

    /* renamed from: a */
    public static void m25879a(String str) {
        List<CreativeInfo> list;
        List<CreativeInfo> list2;
        List<CreativeInfo> list3;
        if (SafeDK.getInstance() == null) {
            return;
        }
        if (SafeDK.getInstance().m25152z() != null) {
            list = SafeDK.getInstance().m25152z().mo25322b(str);
        } else {
            list = null;
        }
        if (SafeDK.getInstance().m25089A() != null) {
            list2 = SafeDK.getInstance().m25089A().mo25322b(str);
        } else {
            list2 = null;
        }
        if (SafeDK.getInstance().m25090B() != null) {
            list3 = SafeDK.getInstance().m25090B().mo25322b(str);
        } else {
            list3 = null;
        }
        if (list != null && !list.isEmpty()) {
            Logger.m26788d(f39342m, "request no sampling by sdk , calling interstitial method");
            m25913b(str, (String) null);
            return;
        }
        if (list2 != null && !list2.isEmpty()) {
            Logger.m26788d(f39342m, "request no sampling by sdk, calling banner method");
            m25884a(str, BrandSafetyUtils.AdType.BANNER, (String) null);
        } else if (list3 != null && !list3.isEmpty()) {
            Logger.m26788d(f39342m, "request no sampling by sdk, calling MREC method");
            m25884a(str, BrandSafetyUtils.AdType.MREC, (String) null);
        } else {
            Logger.m26788d(f39342m, "request no sampling by sdk, View not found, : sdkPackageName = ", str);
        }
    }

    /* renamed from: a */
    public static void m25895a(String str, String str2, String str3, Map<String, List<String>> map, C5605c.a aVar) {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        Logger.m26788d(f39342m, "handle prefetch started, networkName=", str, ", url=", str2);
        String m25917c = m25917c(str);
        if (m25917c == null) {
            return;
        }
        if (!m25938i(str2) && !str2.equals("@!1:ad_fetch@!")) {
            return;
        }
        C5601b m25940k = m25940k(m25917c);
        if (m25940k != null) {
            if (m25940k.m25998b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN)) {
                m25915b(m25917c, str2, str3, null, map, aVar, null);
                return;
            }
            return;
        }
        Logger.m26788d(f39342m, "handle prefetch sdkPackage does not exist");
    }

    /* renamed from: a */
    public static void m25892a(String str, String str2, String str3) {
        AdNetworkDiscovery m25939j = m25939j(str);
        if (m25939j != null) {
            Logger.m26788d(f39342m, "onVideoKeyAndUrlPairCreated started, sdkPackageName = ", str, ", localFileCacheKey = ", str2, ", remoteUrl = ", str3);
            m25939j.mo25839g(str2, str3);
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager$a */
    private static class C5596a {

        /* renamed from: a */
        ArrayList<String> f39423a = new ArrayList<>();

        /* renamed from: b */
        long f39424b;

        private C5596a() {
        }
    }

    /* renamed from: b */
    public static synchronized void m25906b() {
        synchronized (CreativeInfoManager.class) {
            try {
            } catch (Throwable th) {
                Logger.m26790e(f39342m, "Error initializing CreativeInfoManager ", th);
            }
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
                if (!f39302aC.get()) {
                    Logger.m26788d(f39342m, "initCreativeInfoManager started");
                    m25918c();
                    CreativeInfoManagerInitializer.init(adNetworkDiscoveries);
                    Logger.m26788d(f39342m, "Number of adNetworkDiscoveries classes is ", Integer.valueOf(adNetworkDiscoveries.size()));
                    f39302aC.set(true);
                } else {
                    Logger.m26788d(f39342m, "initCreativeInfoManager already executed, skipping");
                }
            }
        }
    }

    private static void init() {
    }

    /* renamed from: c */
    public static void m25918c() {
        if (SafeDK.getInstance() == null || !SafeDK.getInstance().m25143p()) {
            return;
        }
        f39347r.add("APPLOVIN_NETWORK");
        f39347r.add("APPLOVIN_EXCHANGE");
        f39347r.add("APPLOVIN_DIRECTSOLD");
        f39347r.add(f39337h);
        f39346q.put("APPLOVIN_NETWORK", C5666h.f41162a);
        f39346q.put("APPLOVIN_EXCHANGE", C5666h.f41162a);
        f39346q.put("APPLOVIN_DIRECTSOLD", C5666h.f41162a);
        f39346q.put(f39348s, C5666h.f41167f);
        f39346q.put(f39349t, C5666h.f41167f);
        f39346q.put(f39350u, C5666h.f41165d);
        f39346q.put(f39351v, C5666h.f41165d);
        f39346q.put(f39352w, C5666h.f41165d);
        f39346q.put(f39353x, "com.unity3d.ads");
        f39346q.put(f39354y, "com.unity3d.ads");
        f39346q.put(f39355z, C5666h.f41169h);
        f39346q.put(f39273A, C5666h.f41169h);
        f39346q.put(f39274B, C5666h.f41169h);
        f39346q.put(f39275C, C5666h.f41169h);
        f39346q.put(f39276D, C5666h.f41176o);
        f39346q.put(f39277E, C5666h.f41176o);
        f39346q.put(f39278F, C5666h.f41176o);
        f39346q.put(f39279G, C5666h.f41177p);
        f39346q.put(f39280H, C5666h.f41177p);
        f39346q.put(f39281I, C5666h.f41177p);
        f39346q.put(f39282J, C5666h.f41163b);
        f39346q.put(f39283K, C5666h.f41163b);
        f39346q.put(f39287O, C5666h.f41164c);
        f39346q.put(f39288P, C5666h.f41164c);
        f39346q.put(f39289Q, C5666h.f41169h);
        f39346q.put(f39290R, C5666h.f41169h);
        f39346q.put(f39291S, C5666h.f41169h);
        f39346q.put(f39292T, C5666h.f41170i);
        f39346q.put(f39293U, C5666h.f41170i);
        f39346q.put(f39294V, C5666h.f41170i);
        f39346q.put(f39295W, C5666h.f41178q);
        f39346q.put(f39296X, C5666h.f41178q);
        f39346q.put(f39297Y, C5666h.f41179r);
        f39346q.put(f39298Z, C5666h.f41179r);
        f39346q.put(f39305aa, C5666h.f41180s);
        f39346q.put(f39306ab, C5666h.f41180s);
        f39346q.put(f39307ac, C5666h.f41181t);
        f39346q.put(f39308ad, C5666h.f41181t);
        f39346q.put(f39309ae, C5666h.f41181t);
        f39346q.put(f39310af, C5666h.f41182u);
        f39346q.put(f39311ag, C5666h.f41182u);
        f39346q.put(f39312ah, C5666h.f41182u);
        f39346q.put(f39313ai, C5666h.f41183v);
        f39346q.put(f39314aj, C5666h.f41183v);
        f39346q.put(f39315ak, C5666h.f41184w);
        f39346q.put(f39316al, C5666h.f41184w);
        f39346q.put(f39317am, C5666h.f41171j);
        f39346q.put(f39318an, C5666h.f41171j);
        f39346q.put(f39319ao, C5666h.f41185x);
        f39346q.put(f39320ap, C5666h.f41185x);
        f39346q.put(f39321aq, C5666h.f41186y);
        f39346q.put(f39322ar, C5666h.f41186y);
        f39346q.put(f39323as, C5666h.f41186y);
        f39346q.put(f39324at, C5666h.f41187z);
        f39346q.put(f39325au, C5666h.f41187z);
        f39346q.put(f39284L, C5666h.f41156A);
        f39346q.put(f39285M, C5666h.f41156A);
        f39346q.put(f39286N, C5666h.f41156A);
        f39346q.put(f39326av, C5666h.f41158C);
        f39346q.put(f39327aw, C5666h.f41158C);
        f39346q.put(f39328ax, C5666h.f41157B);
        f39346q.put(f39329ay, C5666h.f41159D);
        f39346q.put(f39330az, C5666h.f41159D);
        f39346q.put(f39300aA, C5666h.f41160E);
        f39346q.put(f39301aB, C5666h.f41161F);
    }

    /* renamed from: b */
    public static AdNetworkDiscovery.WebViewResourceMatchingMethod m25905b(String str) {
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery == null) {
            return null;
        }
        return adNetworkDiscovery.mo25805b();
    }

    /* renamed from: c */
    public static String m25917c(String str) {
        String str2 = f39346q.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return null;
    }

    /* renamed from: a */
    public static void m25900a(boolean z) {
        f39304aE = z;
        Logger.m26788d(f39342m, "setting active mode to ", Boolean.valueOf(z));
    }

    /* renamed from: a */
    private static WebResourceResponse m25862a(String str, WebView webView, String str2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Logger.m26788d(f39342m, "on webView response helper - sdk= ", str, ",   webview=", webView, ",   url= ", str2, ",   webResourceRequest= ", webResourceRequest, ",    response= ", webResourceResponse);
        if (Build.VERSION.SDK_INT >= 21 && TextUtils.isEmpty(str2) && webResourceRequest != null && webResourceRequest.getUrl() != null) {
            str2 = webResourceRequest.getUrl().toString();
            Logger.m26788d(f39342m, "on webView response helper - url updated to= ", str2);
        }
        if (!TextUtils.isEmpty(str2)) {
            Logger.m26788d(f39342m, "on webView response helper - calling follow webview response if needed, sdk= ", str, ",   url= ", str2);
            webResourceResponse = m25863a(str, webView, str2, webResourceResponse);
        }
        if (webResourceRequest != null) {
            m25881a(str, webView, webResourceRequest, str2);
        }
        AdNetworkDiscovery m25939j = m25939j(str);
        if (m25939j != null) {
            m25939j.mo25807b(webView, str2);
        }
        return webResourceResponse;
    }

    public static WebResourceResponse onWebViewResponse(String sdkPackageName, WebView webView, String url, WebResourceResponse response) {
        try {
            Logger.m26788d(f39342m, "on webView response ", sdkPackageName, ", webview ", webView, ", url ", url, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if (f39304aE && f39302aC.get()) {
                return m25862a(sdkPackageName, webView, url, (WebResourceRequest) null, response);
            }
            return response;
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "on webView response exception", th);
            return response;
        }
    }

    public static WebResourceResponse onWebViewResponseWithHeaders(String sdkPackageName, WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse response) {
        try {
            Logger.m26788d(f39342m, "on webView response with headers ", sdkPackageName, ", webview ", webView, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if (f39304aE && f39302aC.get()) {
                return m25862a(sdkPackageName, webView, (String) null, webResourceRequest, response);
            }
            return response;
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "on webView response with headers exception", th);
            return response;
        }
    }

    /* renamed from: a */
    public static void m25881a(String str, WebView webView, WebResourceRequest webResourceRequest, String str2) {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                Logger.m26788d(f39342m, "on webView response with headers impl - ", str, ", webview ", webView, ", url ", str2, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                if (webResourceRequest != null && webResourceRequest.getRequestHeaders() != null) {
                    if (!webResourceRequest.getRequestHeaders().isEmpty() && webResourceRequest.getRequestHeaders().containsKey(C5672n.f41222c)) {
                        m25883a(str, webView, str2, webResourceRequest.getRequestHeaders());
                        if (adNetworkDiscovery != null) {
                            AdNetworkDiscovery.WebViewResourceMatchingMethod mo25805b = adNetworkDiscovery.mo25805b();
                            boolean m25904a = m25904a(str, AdNetworkConfiguration.SHOULD_CALL_RESOURCE_LOADED_FROM_SHOULD_INTERCEPT_REQUEST, false);
                            if (mo25805b == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO || m25904a) {
                                adNetworkDiscovery.mo25779a(str2, str2, webView);
                            }
                        }
                    }
                } else {
                    Logger.m26788d(f39342m, "on webView response with headers impl - web resource request is null");
                }
                return;
            }
            Logger.m26788d(f39342m, "on webView response with headers impl - Android SDK version too low.");
        } catch (Throwable th) {
            try {
                new CrashReporter().caughtException(th);
                Logger.m26790e(f39342m, "on webView response with headers impl - exception: ", th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: a */
    private static void m25874a(WebResourceResponse webResourceResponse, Map<String, List<String>> map) {
        HashMap hashMap = new HashMap();
        for (String str : map.keySet()) {
            List<String> list = map.get(str);
            if (list != null && !list.isEmpty()) {
                hashMap.put(str, list.get(0));
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            webResourceResponse.setResponseHeaders(hashMap);
        }
    }

    /* renamed from: a */
    private static WebResourceResponse m25864a(String str, String str2, WebResourceResponse webResourceResponse, Bundle bundle) {
        WebResourceResponse webResourceResponse2;
        WebResourceResponse webResourceResponse3 = webResourceResponse;
        try {
            Logger.m26788d(f39342m, "Wrapping input stream started, sdkPackageName = ", str, ", url = ", str2);
            if (webResourceResponse3 == null) {
                URLConnection openConnection = new URL(str2).openConnection();
                webResourceResponse2 = new WebResourceResponse(bundle.getString(f39299a, "text/javascript"), bundle.getString(f39331b, Constants.ENCODING), new C5653f(str, str2, openConnection.getInputStream(), null, false));
                try {
                    m25874a(webResourceResponse2, openConnection.getHeaderFields());
                } catch (IOException e) {
                    e = e;
                    webResourceResponse3 = webResourceResponse2;
                    Logger.m26790e(f39342m, "Error wrapping input stream for URL: ", str2, e);
                    return webResourceResponse3;
                }
            } else {
                if (!(webResourceResponse.getData() instanceof C5653f)) {
                    webResourceResponse3.setData(new C5653f(str, str2, webResourceResponse.getData(), null, false));
                }
                webResourceResponse2 = webResourceResponse3;
            }
            Logger.m26788d(f39342m, "Wrapping input stream in response: ", webResourceResponse2, ", MIME type: ", webResourceResponse2.getMimeType(), ", Encoding: ", webResourceResponse2.getEncoding());
            return webResourceResponse2;
        } catch (IOException e2) {
            e = e2;
        }
    }

    /* renamed from: a */
    private static WebResourceResponse m25863a(String str, WebView webView, String str2, WebResourceResponse webResourceResponse) {
        Logger.m26788d(f39342m, "follow WebView response if needed started, sdkPackageName = ", str, ", webView = ", webView, ", URL = ", str2);
        try {
        } catch (Throwable th) {
            Logger.m26788d(f39342m, "following webView response failed: ", th.getMessage(), th);
        }
        if (f39304aE && f39302aC.get()) {
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
            Bundle bundle = new Bundle();
            if (adNetworkDiscovery != null && adNetworkDiscovery.mo25801a(str2, bundle)) {
                Logger.m26788d(f39342m, "follow webview response if needed for ", str, ", url ", str2);
                webResourceResponse = m25864a(str, str2, webResourceResponse, bundle);
            }
            return webResourceResponse;
        }
        Logger.m26788d(f39342m, "follow WebView response if needed SafeDK not initialized");
        return webResourceResponse;
    }

    /* renamed from: a */
    public static InputStream m25868a(String str, String str2, InputStream inputStream, Map<String, List<String>> map) {
        boolean z;
        try {
            Logger.m26788d(f39342m, "followInputStreamIfNeeded started for url ", str2);
            if (f39304aE && f39302aC.get()) {
                if (m25904a(str, AdNetworkConfiguration.USE_INPUT_STREAM_EVENT_AS_RESOURCE_LOADED_INDICATION, false)) {
                    onResourceLoaded(str, null, str2);
                }
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                Bundle bundle = new Bundle();
                if (map.containsKey("Content-Type")) {
                    bundle.putStringArrayList("Content-Type", new ArrayList<>(map.get("Content-Type")));
                }
                boolean z2 = adNetworkDiscovery != null && adNetworkDiscovery.mo25801a(str2, bundle);
                if (z2) {
                    Object[] objArr = new Object[2];
                    objArr[0] = "should follow input stream? ";
                    objArr[1] = adNetworkDiscovery != null ? Boolean.valueOf(z2) : "null";
                    Logger.m26788d(f39342m, objArr);
                }
                if (adNetworkDiscovery != null && z2) {
                    boolean mo25843j = adNetworkDiscovery.mo25843j(str2);
                    boolean m25904a = m25904a(str, AdNetworkConfiguration.ENFORCE_CLOSE_INPUT_STREAM_VAST_IN_VAST, false);
                    boolean m25904a2 = m25904a(str, AdNetworkConfiguration.ENFORCE_CLOSE_INPUT_STREAM, false);
                    Logger.m26788d(f39342m, "following input stream for url ", str2, ", enforce close value for sdk ", str, " is ", Boolean.valueOf(m25904a2), ", enforce close VIV value for sdk = ", Boolean.valueOf(m25904a));
                    if (!m25904a2 && (!m25904a || !mo25843j)) {
                        z = false;
                        return new C5653f(str, str2, inputStream, map, z);
                    }
                    z = true;
                    return new C5653f(str, str2, inputStream, map, z);
                }
                return inputStream;
            }
            Logger.m26788d(f39342m, "should follow input stream SafeDK not initialized");
            return inputStream;
        } catch (Throwable th) {
            try {
                Logger.m26790e(f39342m, "Exception following input stream : ", th.getMessage(), th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
            return inputStream;
        }
    }

    @SDKDependancy(packageName = "okio")
    /* renamed from: a */
    public static BufferedSource m25872a(String str, String str2, BufferedSource bufferedSource, int i) {
        try {
            if (f39304aE && f39302aC.get()) {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.mo25801a(str2, (Bundle) null)) {
                    Logger.m26788d(f39342m, "following source stream for url ", str2);
                    return SafeDKSource.create(bufferedSource, i);
                }
                return bufferedSource;
            }
            Logger.m26788d(f39342m, "following source stream SafeDK not initialized");
            return bufferedSource;
        } catch (Throwable th) {
            Logger.m26790e(f39342m, th.getMessage(), th);
            new CrashReporter().caughtException(th);
            return bufferedSource;
        }
    }

    @AdNetworkDependency(className = "com.mintegral.msdk.thrid.okio.BufferedSource")
    /* renamed from: a */
    public static com.mintegral.msdk.thrid.okio.BufferedSource m25866a(String str, String str2, com.mintegral.msdk.thrid.okio.BufferedSource bufferedSource, int i) {
        try {
            if (f39304aE && f39302aC.get()) {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.mo25801a(str2, (Bundle) null)) {
                    Logger.m26788d(f39342m, "following source stream for url ", str2);
                    return SafeDKSourceMintegral.create(bufferedSource, i);
                }
                return bufferedSource;
            }
            Logger.m26788d(f39342m, "following source stream SafeDK not initialized");
            return bufferedSource;
        } catch (Throwable th) {
            Logger.m26790e(f39342m, th.getMessage(), th);
            new CrashReporter().caughtException(th);
            return bufferedSource;
        }
    }

    @AdNetworkDependency(className = "com.mbridge.msdk.thrid.okio.BufferedSource")
    /* renamed from: a */
    public static com.mbridge.msdk.thrid.okio.BufferedSource m25865a(String str, String str2, com.mbridge.msdk.thrid.okio.BufferedSource bufferedSource, int i) {
        try {
            if (f39304aE && f39302aC.get()) {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.mo25801a(str2, (Bundle) null)) {
                    Logger.m26788d(f39342m, "following source stream for url ", str2);
                    return SafeDKSourceMBridge.create(bufferedSource, i);
                }
                return bufferedSource;
            }
            Logger.m26788d(f39342m, "following source stream SafeDK not initialized");
            return bufferedSource;
        } catch (Throwable th) {
            Logger.m26790e(f39342m, th.getMessage(), th);
            new CrashReporter().caughtException(th);
            return bufferedSource;
        }
    }

    /* renamed from: a */
    public static OutputStream m25869a(String str, String str2, OutputStream outputStream) {
        try {
            if (f39304aE && f39302aC.get()) {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.mo25840g(str2)) {
                    Logger.m26788d(f39342m, "following output stream for url ", str2);
                    return new C5654g(str, str2, outputStream);
                }
                return outputStream;
            }
            Logger.m26788d(f39342m, "following output stream SafeDK not initialized");
            return outputStream;
        } catch (Throwable th) {
            try {
                Logger.m26790e(f39342m, th.getMessage(), th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
            return outputStream;
        }
    }

    /* renamed from: a */
    public static FileOutputStream m25867a(String str, String str2, FileOutputStream fileOutputStream) {
        try {
            if (f39304aE && f39302aC.get()) {
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.mo25840g(str2)) {
                    Logger.m26788d(f39342m, "follow output file stream if needed sdk = ", str, ", path = ", str2, ", stream ", fileOutputStream);
                    return new C5652e(str, str2, fileOutputStream);
                }
                return fileOutputStream;
            }
            Logger.m26788d(f39342m, "following output stream for file SafeDK not initialized");
            return fileOutputStream;
        } catch (Throwable th) {
            try {
                Logger.m26790e(f39342m, th.getMessage(), th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
            return fileOutputStream;
        }
    }

    /* renamed from: d */
    public static boolean m25929d(String str) {
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery == null) {
            return false;
        }
        return adNetworkDiscovery.mo25796a();
    }

    public static void viewOnMeasure(String sdkPackageName, View view, int width, int height) {
        try {
            AdNetworkDiscovery m25939j = m25939j(sdkPackageName);
            if (m25939j != null) {
                m25939j.mo25782a(view, width, height);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "view on measure exception", th);
        }
    }

    public static void onResourceLoaded(final String sdkPackageName, final WebView webView, final String resource) {
        try {
            if ((!f39304aE || !f39302aC.get()) && !f39341l) {
                return;
            }
            if (f39341l) {
                m25920c(sdkPackageName, webView, resource);
            } else {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CreativeInfoManager.m25920c(sdkPackageName, webView, resource);
                    }
                });
            }
        } catch (Throwable th) {
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
            Logger.m26790e(f39342m, th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m25920c(String str, WebView webView, String str2) {
        String str3;
        try {
            if (f39341l || (f39304aE && f39302aC.get())) {
                String m27027z = C5672n.m27027z(str2);
                if (webView != null) {
                    str3 = BrandSafetyUtils.m25366a((Object) webView);
                    C5609l.m26143a(str, str3, str2);
                } else {
                    str3 = null;
                }
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
                if (adNetworkDiscovery != null && adNetworkDiscovery.mo25814b(m27027z, str3)) {
                    adNetworkDiscovery.mo25779a(m27027z, m27027z, webView);
                }
                m25883a(str, webView, m27027z, (Map<String, String>) null);
            }
        } catch (Throwable th) {
            new CrashReporter().caughtException(th);
            Logger.m26788d(f39342m, "resource loaded failed", th);
        }
    }

    public static void onMaxAdViewCreated(MaxAdView maxAdView, MaxAdFormat adFormat, String adUnitId) {
        try {
            Logger.m26788d(f39342m, "Max ad view created: ", maxAdView, " ad format: ", adFormat, " ad unit id: ", adUnitId);
            if (maxAdView != null && adFormat != null) {
                if (adFormat == MaxAdFormat.BANNER || adFormat == MaxAdFormat.LEADER || adFormat == MaxAdFormat.MREC) {
                    BannerFinder.m25266a(adUnitId, maxAdView, adFormat == MaxAdFormat.MREC ? BrandSafetyUtils.AdType.MREC : BrandSafetyUtils.AdType.BANNER);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "Max ad view created exception", th);
        }
    }

    /* renamed from: a */
    public static void m25875a(MaxAdView maxAdView) {
        if (maxAdView != null) {
            String m27005e = C5672n.m27005e(C5665g.m26874a("adUnitId='(.*?)'", 2), maxAdView.toString());
            if (m27005e != null) {
                Logger.m26788d(f39342m, "Max ad view destroyed: ", maxAdView, " ad unit id: ", m27005e, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                BannerFinder.m25283a(m27005e, maxAdView);
            } else {
                Logger.m26788d(f39342m, "Max ad view destroyed: ", maxAdView);
                BannerFinder.m25242a(maxAdView);
            }
        }
    }

    public static void onMaxNativeAdViewRendered(Object maxRenderNativeAdTask) {
        Object obj;
        try {
            if (maxRenderNativeAdTask.getClass().getName().equals("com.applovin.reactnative.AppLovinMAXNativeAdView$RenderNativeAdTask")) {
                Logger.m26788d(f39342m, "on max native ad view rendered, native ad task: ", maxRenderNativeAdTask);
                for (Field field : maxRenderNativeAdTask.getClass().getDeclaredFields()) {
                    field.setAccessible(true);
                    try {
                        Object obj2 = field.get(maxRenderNativeAdTask);
                        if (obj2.getClass().getName().equals("com.applovin.reactnative.AppLovinMAXNativeAdView")) {
                            Logger.m26788d(f39342m, "on max native ad view rendered, native ad view: ", field.get(maxRenderNativeAdTask));
                            for (Field field2 : obj2.getClass().getDeclaredFields()) {
                                field2.setAccessible(true);
                                try {
                                    obj = field2.get(obj2);
                                } catch (IllegalAccessException e) {
                                    Logger.m26788d(f39342m, "on max native ad view rendered, failed to get max ad from: ", obj2, e);
                                }
                                if (!(obj instanceof MaxAd)) {
                                    continue;
                                } else {
                                    MaxAd maxAd = (MaxAd) obj;
                                    Logger.m26788d(f39342m, "on max native ad view rendered, max ad: ", maxAd);
                                    onMaxNativeAdLoaded((ViewGroup) obj2, maxAd);
                                    return;
                                }
                            }
                        } else {
                            continue;
                        }
                    } catch (IllegalAccessException e2) {
                        Logger.m26788d(f39342m, "on max native ad view rendered, failed to get native ad view from: ", maxRenderNativeAdTask, e2);
                    }
                }
                return;
            }
            Logger.m26788d(f39342m, "on max native ad view rendered, wrong type: ", maxRenderNativeAdTask);
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "on max native ad view rendered exception", th);
        }
    }

    public static void onMaxNativeAdLoaded(final ViewGroup maxAdView, final MaxAd ad) {
        try {
            if (C5672n.m26997c()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.12
                    @Override // java.lang.Runnable
                    public void run() {
                        CreativeInfoManager.m25907b(maxAdView, ad);
                    }
                });
            } else {
                m25907b(maxAdView, ad);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "Max native ad loaded exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m25907b(ViewGroup viewGroup, MaxAd maxAd) {
        if (f39304aE && f39302aC.get() && maxAd != null) {
            String adUnitId = maxAd.getAdUnitId();
            Bundle m26052a = C5605c.m26052a(maxAd);
            if (m26052a != null) {
                String string = m26052a.getString("eventId");
                String string2 = m26052a.getString("sdk");
                String string3 = m26052a.getString("bidResponse");
                Logger.m26788d(f39342m, "Max native ad loaded: ", viewGroup, " ad unit id: ", adUnitId, ", network: ", maxAd.getNetworkName(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                NativeFinder m25091C = SafeDK.getInstance().m25091C();
                if (m25091C != null && viewGroup != null) {
                    m25091C.m25655a(string, string2, viewGroup);
                }
                m25912b(string2, string3, viewGroup);
            }
        }
    }

    public static void onMaxNativeAdCreated(ViewGroup maxAdView) {
        NativeFinder m25091C;
        try {
            if (f39304aE && f39302aC.get()) {
                Logger.m26788d(f39342m, "Max native ad created: ", maxAdView);
                if (maxAdView != null && (m25091C = SafeDK.getInstance().m25091C()) != null) {
                    m25091C.m25656b(maxAdView);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "Max native ad created exception", th);
        }
    }

    /* renamed from: a */
    private static void m25883a(String str, WebView webView, String str2, Map<String, String> map) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (f39304aE && f39302aC.get() && str != null && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null) {
            Logger.m26788d(f39342m, "handle resource attachment if necessary started sdk=", str, ", webview= ", webView, ", resource=", str2, ", headers=", map, ", matching method for ", str, " is ", adNetworkDiscovery.mo25805b().name());
            if (adNetworkDiscovery.mo25850q(str2)) {
                Logger.m26788d(f39342m, "handle resource attachment if necessary. should stop collecting resources.  sdk=", str, ", webview= ", webView, ", resource=", str2);
                SafeDK.getInstance().m25152z().m25609s(str);
            } else if (webView != null) {
                C5614g.m26225a(str, webView, str2, map);
            }
        }
    }

    /* renamed from: a */
    public static void m25894a(String str, String str2, String str3, Map<String, List<String>> map) {
        m25898a(str, str2, str3, null, map, null);
    }

    /* renamed from: a */
    public static void m25898a(final String str, final String str2, String str3, final byte[] bArr, final Map<String, List<String>> map, final String str4) {
        final String str5;
        try {
            if ((!f39304aE || !f39302aC.get()) && !f39341l) {
                return;
            }
            Logger.m26788d(f39342m, "ad fetched package: ", str, " url: ", str2, " , content size=", Integer.valueOf(str3.length()));
            if (m25904a(str, AdNetworkConfiguration.SHOULD_USE_EARLY_VAST_AD_TAG_URI_PARSING, false)) {
                str5 = str3;
                C5615h.m26252a(str5, m25932e(str), str);
            } else {
                str5 = str3;
            }
            if (f39341l) {
                Logger.m26788d(f39342m, "ad fetched executor service started ", str, " url: ", str2);
                m25915b(str, str2, str5, bArr, map, null, str4);
            } else {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.16
                    @Override // java.lang.Runnable
                    public void run() {
                        CreativeInfoManager.m25915b(str, str2, str5, bArr, map, null, str4);
                    }
                });
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: e */
    public static String[] m25932e(String str) {
        String m25870a = m25870a(str, AdNetworkConfiguration.VAST_URL_QUERY_PARAMS_TO_IGNORE, (String) null);
        if (TextUtils.isEmpty(m25870a)) {
            return null;
        }
        return m25870a.split(",");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m25915b(String str, String str2, String str3, byte[] bArr, Map<String, List<String>> map, C5605c.a aVar, String str4) {
        try {
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
            if (adNetworkDiscovery != null) {
                Logger.m26788d(f39342m, "ad fetched Impl sdk: ", str, " url: ", str2, " , content size=", Integer.valueOf(str3.length()));
                long nanoTime = System.nanoTime();
                List<CreativeInfo> mo25780a = adNetworkDiscovery.mo25780a(str2, str3, bArr, map, aVar);
                int size = mo25780a != null ? mo25780a.size() : 0;
                if (size > 0) {
                    Logger.m26788d(f39342m, "ad network discovery generate info sdk ", str, " took ", Long.valueOf((System.nanoTime() - nanoTime) / C1848C.MICROS_PER_SECOND), " ms, number of CIs: ", Integer.valueOf(size));
                    for (CreativeInfo creativeInfo : mo25780a) {
                        if (creativeInfo.m26311J()) {
                            Logger.m26788d(f39342m, "ci is empty");
                        } else if (str4 != null) {
                            creativeInfo.m26413u("isci=(" + str4 + ")");
                        }
                    }
                }
                return;
            }
            Logger.m26788d(f39342m, "no discovery object found for SDK ", str);
        } catch (Throwable th) {
            try {
                new CrashReporter().caughtException(th);
                Logger.m26790e(f39342m, "Exception in ad fetch: ", th.getMessage(), th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: a */
    public static void m25889a(final String str, final String str2, final WebView webView, final String str3) {
        try {
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str3);
            if (adNetworkDiscovery != null) {
                adNetworkDiscovery.mo25784a(webView);
            }
            if (f39304aE && f39302aC.get()) {
                if (str2 == null) {
                    Logger.m26788d(f39342m, "data loaded to webView is null for package: ", str3, " and webview: ", webView);
                    return;
                } else {
                    Logger.m26788d(f39342m, "data loaded to webView ", webView, ", package: ", str3, ", baseUrl: ", str);
                    f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.17
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                AdNetworkDiscovery adNetworkDiscovery2 = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str3);
                                if (adNetworkDiscovery2 != null) {
                                    adNetworkDiscovery2.mo25811b(str, str2, webView);
                                }
                            } catch (Throwable th) {
                                new CrashReporter().caughtException(th);
                                Logger.m26788d(CreativeInfoManager.f39342m, "Exception in data loaded to webView : ", th);
                            }
                        }
                    });
                    return;
                }
            }
            Logger.m26788d(f39342m, "data loaded to webView SafeDK not initialized for package: ", str3, " and webview: ", webView);
        } catch (Throwable th) {
            try {
                Logger.m26788d(f39342m, "Exception in data loaded to webView : ", th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: b */
    public static void m25914b(final String str, final String str2, final String str3) {
        try {
            if (f39304aE && f39302aC.get()) {
                Logger.m26788d(f39342m, "File output stream completed ", str, " , ", str2);
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.18
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                if (adNetworkDiscovery.mo25822d().m25998b(AdNetworkConfiguration.FILE_WRITE_AS_NETWORK_READ)) {
                                    CreativeInfoManager.m25915b(str, str2, str3, null, null, null, null);
                                } else {
                                    adNetworkDiscovery.mo25826d(str2, str3);
                                }
                            } else {
                                Logger.m26788d(CreativeInfoManager.f39342m, "no discovery object for SDK ", str);
                            }
                        } catch (Throwable th) {
                            new CrashReporter().caughtException(th);
                            Logger.m26790e(CreativeInfoManager.f39342m, th.getMessage(), th);
                        }
                    }
                });
                return;
            }
            Logger.m26788d(f39342m, "File output stream completed SafeDK not initialized");
        } catch (Throwable th) {
            try {
                Logger.m26790e(f39342m, th.getMessage(), th);
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: a */
    public static void m25896a(final String str, final String str2, final String str3, final byte[] bArr) {
        try {
            if (f39304aE && f39302aC.get()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.19
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                String mo25774a = adNetworkDiscovery.mo25774a(str2, str3, bArr);
                                if (mo25774a != null) {
                                    for (CreativeInfo creativeInfo : adNetworkDiscovery.mo25853t(mo25774a)) {
                                        if (creativeInfo.m26312K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.m26312K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.m26312K() == BrandSafetyUtils.AdType.MREC) {
                                            CreativeInfoManager.m25901a(creativeInfo, CreativeInfo.f40184m);
                                            Logger.m26788d(CreativeInfoManager.f39342m, "set CI in ad finder: ", creativeInfo);
                                        }
                                    }
                                }
                                return;
                            }
                            Logger.m26788d(CreativeInfoManager.f39342m, "no discovery object for SDK ", str);
                        } catch (Throwable th) {
                            new CrashReporter().caughtException(th);
                            Logger.m26790e(CreativeInfoManager.f39342m, th.getMessage(), th);
                        }
                    }
                });
                return;
            }
            Logger.m26788d(f39342m, "handling output stream SafeDK not initialized");
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "Exception handling output stream : ", th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: a */
    public static void m25891a(final String str, final String str2, final BrandSafetyEvent.AdFormatType adFormatType, final Object obj) {
        try {
            if (f39304aE && f39302aC.get()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.20
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Logger.m26788d(CreativeInfoManager.f39342m, "handling shown ad by api, sdk: ", str, ", message: ", str2, ", ad format type: ", adFormatType, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                adNetworkDiscovery.mo25793a(str2, str2, adFormatType, obj);
                            }
                        } catch (Throwable th) {
                            new CrashReporter().caughtException(th);
                            Logger.m26788d(CreativeInfoManager.f39342m, "handling shown ad by api failed", th);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.m26788d(f39342m, "Exception handling shown ad by api :", th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m25901a(CreativeInfo creativeInfo, String str) {
        return m25903a(creativeInfo, str, (String) null, (String) null);
    }

    /* renamed from: a */
    public static boolean m25902a(CreativeInfo creativeInfo, String str, String str2) {
        return m25903a(creativeInfo, str, str2, (String) null);
    }

    /* renamed from: a */
    public static boolean m25903a(CreativeInfo creativeInfo, String str, String str2, String str3) {
        boolean mo25318a;
        if (!f39304aE || !f39302aC.get()) {
            return false;
        }
        if (creativeInfo.m26325X() != null) {
            Logger.printFullVerboseLog(f39342m, "setting creative in ad finder - ci already have matching method. ci: ", creativeInfo);
            return false;
        }
        Logger.m26788d(f39342m, "setting creative in ad finder, ci id =", creativeInfo.m26313L(), ", ad type: ", creativeInfo.m26312K());
        InterfaceC5571a m25114a = SafeDK.getInstance().m25114a(creativeInfo.m26312K());
        if (m25114a != null) {
            if (m25904a(creativeInfo.m26318Q(), AdNetworkConfiguration.SHOULD_REPORT_AD_ID_ON_CI_CREATION, true)) {
                mo25318a = m25114a.mo25318a(new C5629p(creativeInfo, str, str2, str3));
            } else {
                mo25318a = m25114a.mo25318a(new C5629p(creativeInfo, str, str2));
            }
            Logger.m26788d(f39342m, "setting creative in ad finder updating ci ", Boolean.valueOf(mo25318a), ", matching method=", str, "_", str2, ", ad id=", creativeInfo.m26313L(), ", ad type=", creativeInfo.m26312K());
            return mo25318a;
        }
        Logger.m26788d(f39342m, "setting creative in ad finder - cannot update ad finder");
        return false;
    }

    /* renamed from: b */
    public static void m25913b(String str, String str2) {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        Logger.m26788d(f39342m, "request to stop take screenshots from current interstitial impression, package: ", str, ", address: ", str2);
        InterstitialFinder m25152z = SafeDK.getInstance().m25152z();
        if (m25152z == null) {
            Logger.m26788d(f39342m, "interstitial finder is null, exiting");
        } else {
            m25152z.m25593a(str, str2, false);
        }
    }

    /* renamed from: a */
    public static void m25884a(String str, BrandSafetyUtils.AdType adType, String str2) {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        Logger.m26788d(f39342m, "request to stop take screenshots from current ", adType.name(), " impression received");
        BannerFinder bannerFinder = (BannerFinder) SafeDK.getInstance().m25114a(adType);
        if (bannerFinder == null) {
            Logger.m26788d(f39342m, adType.name(), " finder is null, exiting");
        } else if (str2 != null) {
            bannerFinder.m25342p(str2);
        } else {
            bannerFinder.m25343q(str);
        }
    }

    /* renamed from: a */
    public static void m25887a(final String str, final Object obj, final Object obj2) {
        try {
            if (f39304aE && f39302aC.get()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.21
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Logger.m26788d(CreativeInfoManager.f39342m, "Media player set data source event received ", obj, ", video file ", obj2);
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                adNetworkDiscovery.mo25810b(obj, obj2);
                            } else {
                                Logger.m26788d(CreativeInfoManager.f39342m, "no discovery object found for SDK ", str);
                            }
                        } catch (Throwable th) {
                            try {
                                new CrashReporter().caughtException(th);
                                Logger.m26790e(CreativeInfoManager.f39342m, th.getMessage());
                            } catch (Throwable th2) {
                            }
                        }
                    }
                });
                return;
            }
            Logger.m26788d(f39342m, "Media player set data source event SafeDK not initialized");
        } catch (Throwable th) {
            Logger.m26790e(f39342m, th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: a */
    public static void m25886a(final String str, final Object obj) {
        try {
            if (f39304aE && f39302aC.get()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.22
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Logger.m26788d(CreativeInfoManager.f39342m, "media player start event ", obj);
                            AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                            if (adNetworkDiscovery != null) {
                                String mo25816c = adNetworkDiscovery.mo25816c(obj);
                                if (mo25816c != null) {
                                    for (CreativeInfo creativeInfo : adNetworkDiscovery.mo25853t(mo25816c)) {
                                        creativeInfo.m26335a(obj);
                                        Logger.m26788d(CreativeInfoManager.f39342m, "calling set creative in ad finder after media player start called. video url: ", creativeInfo.m26307H());
                                        CreativeInfoManager.m25901a(creativeInfo, CreativeInfo.f40182k);
                                    }
                                }
                                return;
                            }
                            Logger.m26788d(CreativeInfoManager.f39342m, "no discovery object found for SDK ", str);
                        } catch (Throwable th) {
                            try {
                                new CrashReporter().caughtException(th);
                                Logger.m26788d(CreativeInfoManager.f39342m, "Media player start event error ", th);
                            } catch (Throwable th2) {
                            }
                        }
                    }
                });
                return;
            }
            Logger.m26788d(f39342m, "media player start SafeDK not initialized");
        } catch (Throwable th) {
            Logger.m26788d(f39342m, "Media player start event error ", th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* renamed from: b */
    public static void m25912b(final String str, final Object obj, final Object obj2) {
        try {
            if (f39304aE && f39302aC.get()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.m26788d(CreativeInfoManager.f39342m, "Ad Object ready Executor started ", str, " ad instance: ", obj, ", matching object: ", obj2, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                        CreativeInfoManager.m25928d(str, obj, obj2);
                    }
                });
                return;
            }
            Logger.m26788d(f39342m, "Ad Object ready SafeDK not initialized");
        } catch (Throwable th) {
            Logger.m26790e(f39342m, th.getMessage(), th);
            try {
                new CrashReporter().caughtException(th);
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m25928d(String str, Object obj, Object obj2) {
        try {
            Logger.m26788d(f39342m, "ad object ready impl ", obj);
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
            if (adNetworkDiscovery != null) {
                adNetworkDiscovery.mo25825d(obj, obj2);
            } else {
                Logger.m26788d(f39342m, "ad object ready impl no discovery object for SDK ", str);
            }
        } catch (Throwable th) {
            new CrashReporter().caughtException(th);
            Logger.m26788d(f39342m, "ad object ready impl error ", th);
        }
    }

    /* renamed from: f */
    public static void m25934f(String str) {
        SafeDK safeDK = SafeDK.getInstance();
        if (safeDK != null && safeDK.m25152z() != null) {
            safeDK.m25152z().m25603m(str);
        }
    }

    /* renamed from: g */
    public static void m25936g(String str) {
        SafeDK safeDK = SafeDK.getInstance();
        if (safeDK != null && safeDK.m25152z() != null) {
            safeDK.m25152z().m25604n(str);
        }
    }

    /* renamed from: h */
    public static void m25937h(String str) {
        SafeDK safeDK = SafeDK.getInstance();
        if (safeDK != null && safeDK.m25152z() != null) {
            safeDK.m25152z().m25605o(str);
        }
    }

    public static void onVideoCompleted(String sdkPackageName, Object source, String originatedBy) {
        if (source == null) {
            onVideoCompleted(sdkPackageName, originatedBy);
        } else {
            m25899a(sdkPackageName, BrandSafetyUtils.m25366a(source), true, originatedBy);
        }
    }

    public static void onVideoStart(String sdkPackageName, Object source, String originatedBy) {
        try {
            AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(sdkPackageName);
            if (adNetworkDiscovery != null) {
                adNetworkDiscovery.mo25830e(source);
            }
            m25899a(sdkPackageName, BrandSafetyUtils.m25366a(source), false, originatedBy);
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "video start exception", th);
        }
    }

    public static void onVideoCompleted(final String sdkPackageName, final String originatedBy) {
        if (C5672n.m26997c()) {
            f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.3
                @Override // java.lang.Runnable
                public void run() {
                    CreativeInfoManager.m25935f(sdkPackageName, originatedBy);
                }
            });
        } else {
            m25935f(sdkPackageName, originatedBy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m25935f(String str, String str2) {
        try {
            if (f39304aE && f39302aC.get()) {
                Logger.m26788d(f39342m, "video completed event sdk=", str, ", originated by= ", str2);
                SafeDK safeDK = SafeDK.getInstance();
                if (safeDK != null && safeDK.m25152z() != null) {
                    safeDK.m25152z().m25600f(str, str2);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "video completed exception", th);
        }
    }

    /* renamed from: a */
    public static void m25899a(final String str, final String str2, final boolean z, final String str3) {
        try {
            if (C5672n.m26997c()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.4
                    @Override // java.lang.Runnable
                    public void run() {
                        CreativeInfoManager.m25924c(str, str2, z, str3);
                    }
                });
            } else {
                m25924c(str, str2, z, str3);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "video completed exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m25924c(String str, String str2, boolean z, String str3) {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        Object[] objArr = new Object[8];
        objArr[0] = "video ";
        objArr[1] = z ? "completed" : C5126m4.i.f35966g0;
        objArr[2] = " event sdk=";
        objArr[3] = str;
        objArr[4] = ", view address=";
        objArr[5] = str2;
        objArr[6] = ", originated by= ";
        objArr[7] = str3;
        Logger.m26788d(f39342m, objArr);
        SafeDK safeDK = SafeDK.getInstance();
        if (safeDK != null) {
            for (InterfaceC5571a interfaceC5571a : Arrays.asList(safeDK.m25152z(), safeDK.m25090B())) {
                if (interfaceC5571a != null && interfaceC5571a.mo25321a(str, str2, z, str3)) {
                    return;
                }
            }
        }
        if (!z) {
            Logger.m26788d(f39342m, "video started event added to videoStartViewList, sdk=", str, ", view address=", str2);
            f39333d.add(str2);
        }
    }

    public static void onViewClicked(final String sdkPackageName, final View view) {
        try {
            if (view == null) {
                Logger.m26788d(f39342m, "View clicked event sdk=", sdkPackageName, ", view=null, exiting.");
                return;
            }
            Logger.m26788d(f39342m, "View clicked event sdk=", sdkPackageName, ", view id = ", Integer.toString(view.getId(), 16));
            if (C5672n.m26997c()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.5
                    @Override // java.lang.Runnable
                    public void run() {
                        CreativeInfoManager.m25919c(sdkPackageName, view);
                    }
                });
            } else {
                m25924c(sdkPackageName, BrandSafetyUtils.m25366a(view), true, "view-click");
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "View clicked event exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m25919c(String str, View view) {
        try {
            if (view == null) {
                Logger.m26788d(f39342m, "View clicked event sdk=", str, ", view=null, exiting.");
                return;
            }
            Logger.m26788d(f39342m, "View clicked event sdk=", str, ", view id = ", Integer.toString(view.getId(), 16), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if (f39304aE && f39302aC.get()) {
                AdNetworkDiscovery m25939j = m25939j(str);
                if (m25939j != null) {
                    m25939j.mo25819c(view);
                } else {
                    Logger.m26788d(f39342m, "clicked from unsupported SDK: ", str);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "View clicked event exception", th);
        }
    }

    public static boolean onViewTouched(final String sdkPackageName, final View view, MotionEvent motionEvent) {
        try {
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "View touched event exception", th);
        }
        if (view == null) {
            Logger.m26788d(f39342m, "View touched event sdk=", sdkPackageName, ", view=null, exiting.");
            return false;
        }
        if (f39304aE && f39302aC.get()) {
            int action = motionEvent.getAction();
            Logger.m26788d(f39342m, "View touched event sdk=", sdkPackageName, ", view id = ", Integer.toString(view.getId(), 16), ", motion event=", motionEvent.toString());
            if (action != 0 && action != 11) {
                Logger.m26788d(f39342m, "View touched event sdk=", sdkPackageName, ", motion event=", Integer.valueOf(action), ". exiting.");
                return false;
            }
            if (C5672n.m26997c()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.6
                    @Override // java.lang.Runnable
                    public void run() {
                        CreativeInfoManager.m25927d(sdkPackageName, view);
                    }
                });
            } else {
                m25927d(sdkPackageName, view);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m25927d(String str, View view) {
        try {
            Logger.m26788d(f39342m, "onViewTouchedImpl started, sdkPackageName = ", str, ", view = ", view);
            AdNetworkDiscovery m25939j = m25939j(str);
            if (m25939j != null) {
                m25939j.mo25824d(view);
            } else {
                Logger.m26788d(f39342m, "View touched event clicked from unsupported SDK: ", str);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "View touched event exception", th);
        }
    }

    /* renamed from: i */
    public static boolean m25938i(String str) {
        if (C5672n.m26974a(str, f39339j) && str.contains(f39338i)) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static synchronized void m25893a(final String str, final String str2, final String str3, final String str4, final String str5) {
        synchronized (CreativeInfoManager.class) {
            try {
            } catch (Throwable th) {
                Logger.m26790e(f39342m, th.getMessage(), th);
                try {
                    new CrashReporter().caughtException(th);
                } catch (Throwable th2) {
                }
            }
            if (f39304aE && f39302aC.get()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.7
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.m26788d(CreativeInfoManager.f39342m, "updating creative info details from Max, sdk=", str, ", placement id=", str2, ", creative id=", str3, ", ad format=", str5);
                        AdNetworkDiscovery adNetworkDiscovery = (AdNetworkDiscovery) CreativeInfoManager.adNetworkDiscoveries.get(str);
                        if (adNetworkDiscovery != null) {
                            adNetworkDiscovery.mo25794a(str2, str3, str4, str5);
                        } else {
                            Logger.m26788d(CreativeInfoManager.f39342m, "no discovery object for SDK ", str);
                        }
                    }
                });
                return;
            }
            Logger.m26788d(f39342m, "updating creative info details SafeDK not initialized");
        }
    }

    /* renamed from: j */
    public static AdNetworkDiscovery m25939j(String str) {
        if (!f39304aE || !f39302aC.get() || str == null) {
            return null;
        }
        return adNetworkDiscoveries.get(str);
    }

    /* renamed from: k */
    public static C5601b m25940k(String str) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (f39304aE && f39302aC.get() && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null) {
            return adNetworkDiscovery.mo25822d();
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m25904a(String str, AdNetworkConfiguration adNetworkConfiguration, boolean z) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (!f39304aE || !f39302aC.get()) {
            return z;
        }
        if (str != null && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null && adNetworkDiscovery.mo25822d() != null && adNetworkDiscovery.mo25822d().m25994a(adNetworkConfiguration)) {
            return adNetworkDiscovery.mo25822d().m25998b(adNetworkConfiguration);
        }
        return z;
    }

    /* renamed from: a */
    public static long m25861a(String str, AdNetworkConfiguration adNetworkConfiguration, long j) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (!f39304aE || !f39302aC.get()) {
            return j;
        }
        if (str != null && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null && adNetworkDiscovery.mo25822d() != null && adNetworkDiscovery.mo25822d().m25994a(adNetworkConfiguration)) {
            return adNetworkDiscovery.mo25822d().m26001e(adNetworkConfiguration);
        }
        return j;
    }

    /* renamed from: a */
    public static String m25870a(String str, AdNetworkConfiguration adNetworkConfiguration, String str2) {
        if (!f39304aE || !f39302aC.get()) {
            return str2;
        }
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery != null && adNetworkDiscovery.mo25822d() != null && adNetworkDiscovery.mo25822d().m25994a(adNetworkConfiguration)) {
            return adNetworkDiscovery.mo25822d().m25999c(adNetworkConfiguration);
        }
        return str2;
    }

    /* renamed from: a */
    public static float m25860a(String str, AdNetworkConfiguration adNetworkConfiguration, float f) {
        AdNetworkDiscovery adNetworkDiscovery;
        if (!f39304aE || !f39302aC.get()) {
            return f;
        }
        if (str != null && (adNetworkDiscovery = adNetworkDiscoveries.get(str)) != null && adNetworkDiscovery.mo25822d() != null && adNetworkDiscovery.mo25822d().m25994a(adNetworkConfiguration)) {
            return adNetworkDiscovery.mo25822d().m26000d(adNetworkConfiguration);
        }
        return f;
    }

    /* renamed from: a */
    public static void m25876a(AdNetworkConfiguration adNetworkConfiguration, float f) {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        for (AdNetworkDiscovery adNetworkDiscovery : adNetworkDiscoveries.values()) {
            if (adNetworkDiscovery.mo25822d() != null) {
                adNetworkDiscovery.mo25822d().m25992a(adNetworkConfiguration, f);
                Logger.m26788d(f39342m, "Config bundle for sdk ", adNetworkDiscovery, " updated config item ", adNetworkDiscovery.mo25835f(), " to ", Float.valueOf(f));
            }
        }
    }

    /* renamed from: a */
    public static void m25877a(AdNetworkConfiguration adNetworkConfiguration, long j) {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        for (AdNetworkDiscovery adNetworkDiscovery : adNetworkDiscoveries.values()) {
            if (adNetworkDiscovery.mo25822d() != null) {
                adNetworkDiscovery.mo25822d().m25993a(adNetworkConfiguration, j);
                Logger.m26788d(f39342m, "Config bundle for sdk ", adNetworkDiscovery, " updated config item ", adNetworkDiscovery.mo25835f(), " to ", Long.valueOf(j));
            }
        }
    }

    /* renamed from: d */
    public static void m25926d() {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        for (AdNetworkDiscovery adNetworkDiscovery : adNetworkDiscoveries.values()) {
            if (adNetworkDiscovery.mo25822d() != null) {
                Logger.m26788d(f39342m, "Config item SDK ", adNetworkDiscovery.mo25835f(), " min image uniformity threshold is ", Float.valueOf(adNetworkDiscovery.mo25822d().m26000d(AdNetworkConfiguration.SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE)));
            }
        }
    }

    public static void onHandleInvocation(String packageName, Object target, String data) {
        try {
            if (f39304aE && f39302aC.get()) {
                Logger.printFullVerboseLog(f39342m, "handle invocation packageName = ", packageName, ", interface name: ", target, ", data is: ", data);
                AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(packageName);
                if (adNetworkDiscovery == null) {
                    Logger.m26788d(f39342m, "handle invocation: couldn't find discovery for package: ", packageName);
                } else {
                    adNetworkDiscovery.mo25803a(data, target);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "handle invocation exception", th);
        }
    }

    public static void onWebviewInterfaceConstruction(final String packageName, final Object bridge) {
        try {
            if (C5672n.m26997c()) {
                f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.8
                    @Override // java.lang.Runnable
                    public void run() {
                        CreativeInfoManager.m25921c(packageName, bridge);
                    }
                });
            } else {
                m25921c(packageName, bridge);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "onWebviewInterfaceConstructionImpl exception", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m25921c(String str, Object obj) {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        String m25366a = BrandSafetyUtils.m25366a(obj);
        Logger.printFullVerboseLog(f39342m, "onWebviewInterfaceConstruction: packageName is: ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", bridge address is: ", m25366a);
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery == null) {
            Logger.m26788d(f39342m, "onWebviewInterfaceConstruction: couldn't find discovery for package: ", str);
        } else {
            adNetworkDiscovery.mo25857x(m25366a);
        }
    }

    /* renamed from: e */
    public static Set<String> m25930e() {
        return adNetworkDiscoveries.keySet();
    }

    /* renamed from: l */
    public static boolean m25941l(String str) {
        SafeDK safeDK;
        return (!f39304aE || !f39302aC.get() || (safeDK = SafeDK.getInstance()) == null || safeDK.m25152z() == null || safeDK.m25152z().f38965I.m25616a(str, false) == null) ? false : true;
    }

    /* renamed from: m */
    public static boolean m25942m(String str) {
        SafeDK safeDK;
        return (!f39304aE || !f39302aC.get() || (safeDK = SafeDK.getInstance()) == null || safeDK.m25152z() == null || safeDK.m25152z().f38965I.m25624e(str) == null) ? false : true;
    }

    /* renamed from: n */
    public static boolean m25943n(String str) {
        SafeDK safeDK;
        if (!f39304aE || !f39302aC.get() || (safeDK = SafeDK.getInstance()) == null || safeDK.m25089A() == null) {
            return false;
        }
        return safeDK.m25089A().m25344s(str);
    }

    /* renamed from: a */
    public static void m25890a(String str, String str2, BrandSafetyUtils.AdType adType, String str3) {
        if (!f39304aE || !f39302aC.get()) {
            return;
        }
        SafeDK safeDK = SafeDK.getInstance();
        if (safeDK != null && safeDK.m25114a(adType) != null) {
            Logger.m26788d(f39342m, "sendMessageToAdInfo: sending message: ", str2, " to address: ", str);
            safeDK.m25114a(adType).mo25596c(str, str2, str3);
        } else {
            Logger.m26788d(f39342m, "sendMessageToAdInfo: NOT sending message: ", str2, " to address: ", str, "because ad finder not available");
        }
    }

    public static void onReceiveMessageFromExternal(final String sdkPackage, final Object object, final String data) {
        f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(sdkPackage);
                    if (m25939j != null) {
                        m25939j.mo25792a(object, data);
                    }
                } catch (Throwable th) {
                    Logger.m26790e(CreativeInfoManager.f39342m, "onReceiveMessageFromExternal exception", th);
                }
            }
        });
    }

    public static void onBindView(final String packageName, final Object controller, final View videoView) {
        f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m26788d(CreativeInfoManager.f39342m, "on bind view - controller: ", controller, " (", BrandSafetyUtils.m25366a(controller), "), video view: ", videoView, " (", BrandSafetyUtils.m25366a(videoView), ")");
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(packageName);
                    if (m25939j != null) {
                        CreativeInfoManager.m25878a(m25939j, m25939j.mo25815c(controller, videoView), videoView);
                    }
                } catch (Throwable th) {
                    Logger.m26790e(CreativeInfoManager.f39342m, "on bind view exception", th);
                }
            }
        });
    }

    /* renamed from: c */
    public static void m25923c(final String str, final String str2) {
        f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
                    if (m25939j != null && str2 != null) {
                        m25939j.mo25831e(str2);
                    }
                } catch (Throwable th) {
                    Logger.m26790e(CreativeInfoManager.f39342m, "on json object detected exception", th);
                }
            }
        });
    }

    /* renamed from: d */
    public static String m25925d(String str, String str2) {
        AdNetworkDiscovery m25939j = m25939j(str);
        if (m25939j != null) {
            return m25939j.mo25836f(str2);
        }
        return null;
    }

    public static void onFeedbackPopup(String sdkPackageName) {
        C5628o m25608r;
        try {
            Logger.m26788d(f39342m, "on feedback popup started, sdkPackageName: ", sdkPackageName);
            InterstitialFinder m25152z = SafeDK.getInstance().m25152z();
            if (m25152z != null && (m25608r = m25152z.m25608r(sdkPackageName)) != null && m25608r.m25747i() != null) {
                Logger.m26787d(f39342m, Logger.FeatureTag.AD_CAPTURE, "on feedback popup : PP detection for sdk = ", sdkPackageName);
                m25608r.m25747i().m26509a(C5626m.f40481q, new C5626m.a[0]);
                m25152z.m25590a(m25608r, false);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "on feedback popup exception", th);
        }
    }

    public static void onInitVFPData(String sdkPackageName, Object view) {
        try {
            Logger.m26788d(f39342m, "on init VFP data, sdkPackageName: ", sdkPackageName, " and view: ", view);
            m25899a(sdkPackageName, BrandSafetyUtils.m25366a(view), false, "video-view");
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "on init VFP data exception", th);
        }
    }

    public static void onAdReadyToPlay(final String sdkPackageName, final Object vastPlayer, final Object videoPlayerView) {
        f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String m25366a = BrandSafetyUtils.m25366a(vastPlayer);
                    String m25366a2 = BrandSafetyUtils.m25366a(videoPlayerView);
                    Logger.m26788d(CreativeInfoManager.f39342m, "on ad ready to play - vast player is: ", vastPlayer, " and address is: ", m25366a);
                    Logger.m26788d(CreativeInfoManager.f39342m, "on ad ready to play - video player view is: ", videoPlayerView, " and address is: ", m25366a2);
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(sdkPackageName);
                    if (m25939j != null) {
                        m25939j.mo25815c(vastPlayer, videoPlayerView);
                    }
                } catch (Throwable th) {
                    Logger.m26790e(CreativeInfoManager.f39342m, "on ad ready to play exception", th);
                }
            }
        });
    }

    public static void onAdStarted(final String sdkPackageName, final Object vastPlayer) {
        f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m26788d(CreativeInfoManager.f39342m, "on ad start - vast player is: ", vastPlayer, " and address is: ", BrandSafetyUtils.m25366a(vastPlayer));
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(sdkPackageName);
                    if (m25939j != null) {
                        CreativeInfoManager.m25878a(m25939j, m25939j.mo25823d(vastPlayer), (Object) null);
                    }
                } catch (Throwable th) {
                    Logger.m26790e(CreativeInfoManager.f39342m, "on ad start exception", th);
                }
            }
        });
    }

    public static void onVolleyStringRequestCtor(String sdkPackageName, String url, Response.Listener responseListener) {
        try {
            String m25366a = BrandSafetyUtils.m25366a(responseListener);
            Logger.m26788d(f39342m, "on volley string request ctor started with sdk: ", sdkPackageName, " url is: ", url, " and response listener: ", responseListener, " and address: ", m25366a);
            AdNetworkDiscovery m25939j = m25939j(sdkPackageName);
            if (m25939j != null) {
                m25939j.mo25837f(m25366a, url);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39342m, "on volley string request ctor exception", th);
        }
    }

    public static void onVolleyGetResponse(final String sdkPackageName, final Response.Listener responseListener, final Object responseObj) {
        f39303aD.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.15
            @Override // java.lang.Runnable
            public void run() {
                String m25366a;
                String mo25858y;
                try {
                    Logger.m26788d(CreativeInfoManager.f39342m, "on volley get response started with sdk: ", sdkPackageName, " instance is: ", responseListener, " and response object: ", responseObj);
                    if ((responseObj instanceof String) && C5615h.m26253b((String) responseObj)) {
                        Logger.printFullVerboseLog(CreativeInfoManager.f39342m, "on volley get response - object is a vast string");
                        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(sdkPackageName);
                        if (m25939j != null && (mo25858y = m25939j.mo25858y((m25366a = BrandSafetyUtils.m25366a(responseListener)))) != null) {
                            Logger.m26788d(CreativeInfoManager.f39342m, "on volley get response - for listener address: ", m25366a, " found url: ", mo25858y);
                            m25939j.mo25780a(mo25858y, (String) responseObj, null, null, null);
                        }
                    }
                } catch (Throwable th) {
                    Logger.m26790e(CreativeInfoManager.f39342m, "on volley get response exception", th);
                }
            }
        });
    }

    public static void onCronetClientGetResponse(String sdkPackageName, Object urlResponseInfo, byte[] byteStream) {
        Logger.m26788d(f39342m, "on cronet client get response - sdk: ", sdkPackageName, ", response info: ", urlResponseInfo);
        try {
            String str = (String) urlResponseInfo.getClass().getMethod("getUrl", new Class[0]).invoke(urlResponseInfo, new Object[0]);
            AdNetworkDiscovery m25939j = m25939j(sdkPackageName);
            if (byteStream != null && m25939j != null && m25939j.mo25801a(str, (Bundle) null)) {
                m25939j.mo25780a(str, new String(byteStream), byteStream, null, null);
            }
        } catch (Exception e) {
            Logger.m26788d(f39342m, "on cronet client get response - failed to get url or data: ", e);
        }
    }

    /* renamed from: a */
    public static void m25878a(AdNetworkDiscovery adNetworkDiscovery, CreativeInfo creativeInfo, Object obj) {
        if (creativeInfo == null) {
            return;
        }
        List<CreativeInfo> list = null;
        if (creativeInfo.m26359an()) {
            list = adNetworkDiscovery.mo25855v(creativeInfo.m26313L());
        }
        if (list == null) {
            list = new ArrayList<>();
            list.add(creativeInfo);
        }
        for (CreativeInfo creativeInfo2 : list) {
            if (obj != null) {
                creativeInfo2.m26335a(obj);
            }
            m25901a(creativeInfo2, CreativeInfo.f40185n);
        }
    }

    /* renamed from: a */
    public static void m25885a(String str, InterfaceC5635v interfaceC5635v) {
        Logger.m26788d(f39342m, "registerSafeDKSavePrefetchEventListener started , sdk = ", str);
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery != null) {
            adNetworkDiscovery.mo25788a(interfaceC5635v);
            Logger.m26788d(f39342m, "save prefetch event listener registered fpr Ad network discovery class ", str, ", discovery = ", adNetworkDiscovery.mo25835f());
        } else {
            Logger.m26788d(f39342m, "save prefetch event listener cannot be registered, Ad network discovery class not found for ", str);
        }
    }

    /* renamed from: b */
    public static void m25910b(String str, InterfaceC5635v interfaceC5635v) {
        Logger.m26788d(f39342m, "registerSafeDKRewriteEventListener started , sdk = ", str);
        AdNetworkDiscovery adNetworkDiscovery = adNetworkDiscoveries.get(str);
        if (adNetworkDiscovery != null) {
            adNetworkDiscovery.mo25809b(interfaceC5635v);
            Logger.m26788d(f39342m, "rewrite event listener registered for Ad network discovery class ", str, ", discovery = ", adNetworkDiscovery.mo25835f());
        } else {
            Logger.m26788d(f39342m, "rewrite event listener cannot be registered, Ad network discovery class not found for ", str);
        }
    }
}
