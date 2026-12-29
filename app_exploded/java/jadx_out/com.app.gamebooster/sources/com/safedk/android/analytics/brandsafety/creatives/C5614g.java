package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.AbstractC5572b;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5573c;
import com.safedk.android.analytics.brandsafety.C5625l;
import com.safedk.android.analytics.brandsafety.InterfaceC5571a;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.infos.AdMobCreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.C5649b;
import com.safedk.android.utils.C5659a;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5614g {

    /* renamed from: a */
    public static final String f40088a = "ResourceUrlFilter";

    /* renamed from: b */
    public static final String f40089b = "attribution.urls";

    /* renamed from: c */
    public static final String f40090c = "general_exclusion_list";

    /* renamed from: d */
    public static final String f40091d = "general_inclusion_list";

    /* renamed from: e */
    public static final String f40092e = "http";

    /* renamed from: i */
    private static final float f40096i = 1.1f;

    /* renamed from: j */
    private static final float f40097j = 1.3f;

    /* renamed from: k */
    private static final String f40098k = "BannerView";

    /* renamed from: l */
    private static final float f40099l = 6.0f;

    /* renamed from: m */
    private static final float f40100m = 8.0f;

    /* renamed from: o */
    private static final int f40102o = 10;

    /* renamed from: h */
    private static final ConcurrentHashMap<String, String[]> f40095h = m26239b();

    /* renamed from: n */
    private static final LinkedHashSet<String> f40101n = new LinkedHashSet<>();

    /* renamed from: f */
    public static int f40093f = 691155085;

    /* renamed from: g */
    public static int f40094g = 2105362402;

    /* renamed from: p */
    private static final ConcurrentHashMap<String, a> f40103p = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static ConcurrentHashMap<String, String[]> m26223a() {
        return f40095h;
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.g$a */
    private static class a {

        /* renamed from: a */
        SimpleConcurrentHashSet<String> f40104a = new SimpleConcurrentHashSet<>();

        /* renamed from: b */
        SimpleConcurrentHashSet<String> f40105b = new SimpleConcurrentHashSet<>();

        a() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            synchronized (this.f40105b) {
                sb.append("networkResources=");
                sb.append(this.f40105b != null ? this.f40105b.toString() : "null");
            }
            synchronized (this.f40104a) {
                sb.append(", webpageResources=");
                sb.append(this.f40104a != null ? this.f40104a.toString() : "null");
            }
            return sb.toString();
        }
    }

    /* renamed from: b */
    private static ConcurrentHashMap<String, String[]> m26239b() {
        ConcurrentHashMap<String, String[]> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put(C5666h.f41162a, new String[]{".applovin.com", ".applvn.com", ".appl.vn", ".axon.ai"});
        concurrentHashMap.put(C5666h.f41167f, new String[]{".supersonicads.com", ".supersonic.com", "streamrail.com", "streamrail.net", "simharif.com", "atom-data.io", "supersonicads-a.akamaihd.net", ".ssacdn.com", ".isprog.com", "unity3d.com", "ironsrc.mobi"});
        concurrentHashMap.put(C5666h.f41165d, new String[]{".vungle.com", ".liftoff.com", ".liftoff.io", ".chinaliftoff.io", "liftoff-creatives.io"});
        concurrentHashMap.put("com.unity3d.ads", new String[]{".unity3d.com"});
        concurrentHashMap.put(C5666h.f41166e, new String[]{".facebook.com"});
        concurrentHashMap.put(C5666h.f41169h, new String[]{".doubleclick.net", ".google.com", ".googlesyndication.com", ".googleadservices.com", ".googleapis.com", ".youtube.com", ".googleusercontent.com", ".gstatic.com", ".googlevideo.com"});
        concurrentHashMap.put(C5666h.f41176o, new String[]{"rayjump.com", "mobvista.com", "mintegral.com", "mindworks-creative.com", "mtgglobals.com"});
        concurrentHashMap.put(C5666h.f41163b, new String[]{"adcolony.com", "adccache.cn", "adtilt.com", "admarvel.com"});
        concurrentHashMap.put(f40089b, new String[]{"play.google.com", ".appsflyer.com", ".adjust.com", ".singular.net", ".tenjin.io", ".kochava.com", ".tune.com", ".partytrack.it", ".tapstream.com", ".apsalar.com", ".adj.st", ".singular.com", ".sng.link", ".tenjin.com", ".doubleverify.com", ".onelink.me", ".moatads.com", ".moatpixel.com", ".adsafeprotected.com"});
        concurrentHashMap.put(C5666h.f41177p, new String[]{".inner-active.mobi", ".inner-active.com", "w3.org"});
        concurrentHashMap.put(C5666h.f41170i, new String[]{"inmobicdn.net", "inmobi.com"});
        concurrentHashMap.put(C5666h.f41182u, new String[]{"pangle.io", "byteoversea.com", "tiktokcdn.com", "ipstatp.com", "pglstatp.com", "snssdk.com", "pangolin-sdk-toutiao.com", "toutiao.com", "ibytedtos.com", "tiktokpangle-cdn-us.com"});
        concurrentHashMap.put(C5666h.f41187z, new String[]{"fivecdm.io", "fivecdm.com", "line.me"});
        concurrentHashMap.put(C5666h.f41183v, new String[]{"smaato.net"});
        concurrentHashMap.put(C5666h.f41159D, new String[]{"moloco.com"});
        concurrentHashMap.put(C5666h.f41157B, new String[]{"bidmachine.io", "bm-ads.io", "lazybumblebee.com"});
        concurrentHashMap.put(C5666h.f41158C, new String[]{"pubnative.net"});
        concurrentHashMap.put(C5666h.f41160E, new String[]{"mobilefuse.com"});
        concurrentHashMap.put(C5666h.f41164c, new String[]{"chartboost.com"});
        concurrentHashMap.put(C5666h.f41161F, new String[]{"pubmatic.com"});
        concurrentHashMap.put(C5666h.f41156A, new String[]{"amazon-adsystem.com", "media-amazon.com"});
        concurrentHashMap.put(C5666h.f41186y, new String[]{"yandex.net", "yandex.ru", "yandexadexchange.net"});
        concurrentHashMap.put(f40090c, new String[]{"outcome-cdn.supersonicads.com/", "click-haproxy.supersonicads.com/", "supersonicads.com/pixel", "supersonicads.com/endcardclick", "supersonicads.com/videoimpression", "supersonicads.com/isendcardclick", "supersonicads.com/isvideoimpression", "k.isprog.com", "events.isprog.com", ".simharif.com", "csi.gstatic.com/csi", "googleads.g.doubleclick.net/pagead/conversion", ".applovin.com/imp", ".applovin.com/click", ".applovin.com/interact", C5605c.f39629i, ".applvn.com/imp", ".applvn.com/click", ".applvn.com/interact", ".applvn.com/redirect", "event.inner-active.mobi", "events.inner-active.mobi"});
        concurrentHashMap.put(f40091d, new String[]{"gstatic.com", "googleusercontent.com", "tpc.googlesyndication.com", "/simgad/", "pglstatp.com", "ipstatp.com", "pglstatp-toutiao.com", "pstatp.com", "googleadsserving.cn", "ggpht.com", "ibyteimg.com"});
        return concurrentHashMap;
    }

    /* renamed from: a */
    public static boolean m26238a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (!m26236a(SdksMapping.getMainSdkPackage(str2), str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m26236a(String str, String str2) {
        boolean z;
        String[] strArr;
        int i = 0;
        if (!str2.startsWith(f40092e)) {
            return false;
        }
        String m26918c = C5669k.m26918c(str2);
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
        if (!TextUtils.isEmpty(mainSdkPackage) && (strArr = f40095h.get(mainSdkPackage)) != null) {
            for (String str3 : strArr) {
                if (m26918c.contains(str3)) {
                    Logger.m26788d(f40088a, "isDspUrlTracking filtering out ", str2);
                    z = true;
                    break;
                }
            }
        }
        z = false;
        String[] strArr2 = f40095h.get(f40089b);
        if (strArr2 != null) {
            int length = strArr2.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (!m26918c.contains(strArr2[i])) {
                    i++;
                } else {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    /* renamed from: a */
    private static void m26230a(String str, String str2, String str3, Map<String, String> map, List<C5625l> list, boolean z) {
        char c = 2;
        if (z || m26237a(str, str3, map)) {
            String m27026y = C5672n.m27026y(str3);
            for (C5625l c5625l : list) {
                if (c5625l != null) {
                    if (c5625l.m26523j() != null && c5625l.m26523j().m26397m()) {
                        Logger.FeatureTag featureTag = Logger.FeatureTag.NW_RESOURCES;
                        Object[] objArr = new Object[10];
                        objArr[0] = "add resource to impression if needed, skip resource for ";
                        objArr[1] = str2;
                        objArr[c] = ", type: ";
                        objArr[3] = c5625l.f40415j;
                        objArr[4] = ", package: ";
                        objArr[5] = str;
                        objArr[6] = ", impression id: ";
                        objArr[7] = c5625l.m26524k();
                        objArr[8] = ", resource: ";
                        objArr[9] = m27026y;
                        Logger.m26787d(f40088a, featureTag, objArr);
                    } else {
                        c5625l.m26513b(m27026y);
                        Logger.m26787d(f40088a, Logger.FeatureTag.NW_RESOURCES, "add resource to impression if needed, added resource for ", str2, ", type: ", c5625l.f40415j, ", package: ", str, ", impression id: ", c5625l.m26524k(), ", resource: ", m27026y);
                    }
                }
                c = 2;
            }
            return;
        }
        if (m26236a(str, str3)) {
            Logger.m26788d(f40088a, "add resource to impression if needed, WebView resource discarded (should not be added to dsp domains). resource = ", str3);
        }
    }

    /* renamed from: a */
    private static a m26222a(String str) {
        a aVar;
        synchronized (f40103p) {
            aVar = f40103p.get(str);
            if (aVar == null) {
                aVar = new a();
                f40103p.put(str, aVar);
            }
        }
        return aVar;
    }

    /* renamed from: b */
    private static boolean m26241b(String str, String str2) {
        for (AbstractC5572b abstractC5572b : SafeDK.getInstance().m25151y()) {
            if (abstractC5572b != null) {
                List<CreativeInfo> mo25305a = abstractC5572b.mo25305a(str, str2);
                if (C5672n.m26978a((Collection<?>) mo25305a)) {
                    continue;
                } else {
                    Iterator<CreativeInfo> it = mo25305a.iterator();
                    while (it.hasNext()) {
                        if (it.next().m26397m()) {
                            Logger.m26787d(f40088a, Logger.FeatureTag.RESOURCES, "should stop collecting resource for CI returned true with webViewAddress ", str2, " is set to not collect resources");
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m26231a(String str, String str2, String str3, Map<String, String> map, boolean z) {
        if (z || m26237a(str, str3, map)) {
            a m26222a = m26222a(str2);
            String m27026y = C5672n.m27026y(str3);
            if (!m26241b(str, str2)) {
                Logger.m26787d(f40088a, Logger.FeatureTag.NW_RESOURCES, "add resource to collection, added resource for ", str2, ", package: ", str, ", resource: ", m27026y);
                synchronized (m26222a.f40105b) {
                    m26222a.f40105b.m26810a((SimpleConcurrentHashSet<String>) m27026y);
                }
                return;
            }
            Logger.m26787d(f40088a, Logger.FeatureTag.NW_RESOURCES, "did not add resource to collection, webViewAddress = ", str2, ", ci stopCollectingResources is true  for at least one CI , resource = ", m27026y);
            return;
        }
        if (m26236a(str, str3)) {
            Logger.m26788d(f40088a, "add resource to collection, WebView resource discarded (should not be added to dsp domains). resource = ", str3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: Throwable -> 0x00e3, TryCatch #1 {Throwable -> 0x00e3, blocks: (B:3:0x0004, B:4:0x000d, B:6:0x0013, B:8:0x001b, B:13:0x0029, B:19:0x0031, B:22:0x0039, B:24:0x0043, B:25:0x0045, B:35:0x007e, B:36:0x007f, B:37:0x0081, B:46:0x00ba, B:48:0x00bd, B:50:0x00c3, B:52:0x00cb, B:54:0x00d1, B:55:0x00d7, B:64:0x00e1, B:39:0x0082, B:40:0x00b6, B:27:0x0046, B:28:0x007a, B:57:0x00d8, B:58:0x00dd), top: B:2:0x0004, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m26228a(java.lang.String r11, com.safedk.android.analytics.brandsafety.C5625l r12, java.lang.ref.WeakReference<android.webkit.WebView> r13, java.util.List<java.lang.String> r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.C5614g.m26228a(java.lang.String, com.safedk.android.analytics.brandsafety.l, java.lang.ref.WeakReference, java.util.List, boolean):void");
    }

    /* renamed from: a */
    private static void m26226a(String str, WebView webView, String str2, Map<String, String> map, InterfaceC5571a interfaceC5571a) {
        boolean m26237a;
        try {
            m26237a = m26237a(str, str2, map);
        } catch (Throwable th) {
            Logger.m26790e(f40088a, "Exception: ", th.getMessage(), th);
        }
        if (m26237a && m26237a) {
            String m25366a = BrandSafetyUtils.m25366a((Object) webView);
            Logger.m26787d(f40088a, Logger.FeatureTag.NW_RESOURCES, "add resource to collection started, current resource: ", str2, " for ", m25366a, " is resource: ", Boolean.valueOf(m26237a));
            String m27026y = C5672n.m27026y(str2);
            if (!m26241b(str, m25366a)) {
                C5573c c5573c = null;
                if (interfaceC5571a != null) {
                    c5573c = interfaceC5571a.mo25328c(m25366a);
                }
                if (c5573c != null) {
                    C5625l m25747i = c5573c.m25747i();
                    if (m25747i != null) {
                        if (m25747i.f40427v) {
                            Logger.m26787d(f40088a, Logger.FeatureTag.NW_RESOURCES, "add expanded resource to collection, added resource ", m27026y, " into ", m25366a);
                            synchronized (m25747i.f40422q) {
                                m25747i.f40422q.m26810a((SimpleConcurrentHashSet<String>) m27026y);
                            }
                        } else {
                            synchronized (m25747i.f40420o) {
                                m25747i.f40420o.m26810a((SimpleConcurrentHashSet<String>) m27026y);
                            }
                        }
                    }
                    return;
                }
                a m26222a = m26222a(m25366a);
                synchronized (m26222a.f40105b) {
                    m26222a.f40105b.m26810a((SimpleConcurrentHashSet<String>) m27026y);
                }
                return;
                Logger.m26790e(f40088a, "Exception: ", th.getMessage(), th);
            }
        }
    }

    /* renamed from: a */
    private static void m26227a(String str, C5625l c5625l, WeakReference<WebView> weakReference, List<String> list) {
        if (c5625l != null) {
            try {
                synchronized (c5625l.f40423r) {
                    c5625l.f40423r.m26811a(list);
                    Logger.m26787d(f40088a, Logger.FeatureTag.JS_RESOURCES, "adding ", Integer.valueOf(list.size()), " hidden webpage resources, type: ", c5625l.f40415j, ", package: ", str, ", impression id: ", c5625l.m26524k());
                }
            } catch (Throwable th) {
                Logger.m26790e(f40088a, "Exception: ", th.getMessage(), th);
            }
        }
    }

    /* renamed from: a */
    public static void m26234a(List<WeakReference<WebView>> list, C5573c c5573c) {
        String m25366a;
        a m26222a;
        List<C5625l> m25745g;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (WeakReference<WebView> weakReference : list) {
                        if (C5672n.m26976a((Reference<?>) weakReference) && (m25366a = BrandSafetyUtils.m25366a((Object) weakReference.get())) != null && (m26222a = m26222a(m25366a)) != null) {
                            if (CreativeInfoManager.m25904a(c5573c.m25735c(), AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false)) {
                                m25745g = new ArrayList<>();
                                m25745g.add(c5573c.m25747i());
                            } else {
                                m25745g = c5573c.m25745g();
                            }
                            f40103p.remove(m25366a);
                            SimpleConcurrentHashSet<String> simpleConcurrentHashSet = m26222a.f40105b;
                            SimpleConcurrentHashSet<String> simpleConcurrentHashSet2 = m26222a.f40104a;
                            for (C5625l c5625l : m25745g) {
                                if (c5625l != null) {
                                    Logger.m26788d(f40088a, "propagateWebviewResourcesToImpression, webview: ", m25366a, ", view address: ", c5625l.m26512b());
                                    if (simpleConcurrentHashSet != null && !simpleConcurrentHashSet.isEmpty()) {
                                        Logger.FeatureTag featureTag = Logger.FeatureTag.NW_RESOURCES;
                                        Object[] objArr = new Object[2];
                                        objArr[0] = "propagate network resources, shouldStopCollectingResources=";
                                        objArr[1] = c5625l.m26523j() != null ? Boolean.valueOf(c5625l.m26523j().m26397m()) : null;
                                        Logger.m26787d(f40088a, featureTag, objArr);
                                        if (c5625l.m26523j() != null && c5625l.m26523j().m26397m()) {
                                            Logger.m26787d(f40088a, Logger.FeatureTag.NW_RESOURCES, "propagate network resources, skip ", Integer.valueOf(simpleConcurrentHashSet.size()), " resources for ", m25366a, ", type: ", c5625l.f40415j, ", package: ", c5573c.m25735c(), ", impression id: ", c5625l.m26524k());
                                        } else {
                                            Logger.m26787d(f40088a, Logger.FeatureTag.NW_RESOURCES, "propagate network resources, adding ", Integer.valueOf(simpleConcurrentHashSet.size()), " resources to collection for ", m25366a, ", type: ", c5625l.f40415j, ", package: ", c5573c.m25735c(), ", impression id: ", c5625l.m26524k());
                                            synchronized (c5625l.f40420o) {
                                                c5625l.f40420o.putAll(simpleConcurrentHashSet);
                                            }
                                        }
                                    }
                                    if (simpleConcurrentHashSet2 != null && !simpleConcurrentHashSet2.isEmpty()) {
                                        if (c5625l.m26523j() != null && c5625l.m26523j().m26397m()) {
                                            Logger.m26787d(f40088a, Logger.FeatureTag.JS_RESOURCES, "propagate webpage resources, skip ", Integer.valueOf(simpleConcurrentHashSet2.size()), " resources for ", m25366a, ", type: ", c5625l.f40415j, ", package: ", c5573c.m25735c(), ", impression id: ", c5625l.m26524k());
                                        } else {
                                            Logger.m26787d(f40088a, Logger.FeatureTag.JS_RESOURCES, "propagate webpage resources, adding ", Integer.valueOf(simpleConcurrentHashSet2.size()), " resources to collection for ", m25366a, ", type: ", c5625l.f40415j, ", package: ", c5573c.m25735c(), ", impression id: ", c5625l.m26524k());
                                            synchronized (c5625l.f40419n) {
                                                c5625l.f40419n.putAll(simpleConcurrentHashSet2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.m26788d(f40088a, "caught exception: ", th);
            }
        }
    }

    /* renamed from: a */
    public static void m26233a(List<WeakReference<WebView>> list) {
        String m25366a;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (WeakReference<WebView> weakReference : list) {
                        if (weakReference.get() != null && (m25366a = BrandSafetyUtils.m25366a((Object) weakReference.get())) != null) {
                            f40103p.remove(m25366a);
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.m26788d(f40088a, "caught exception: ", th);
            }
        }
    }

    /* renamed from: a */
    public static void m26232a(String str, String str2, WeakReference<WebView> weakReference, String str3, List<String> list, boolean z, Boolean bool, Boolean bool2, List<String> list2) {
        String mainSdkPackage;
        boolean z2;
        List<C5625l> m25745g;
        boolean z3;
        boolean z4;
        if (SafeDK.getInstance() == null || !SafeDK.m25065ab() || (mainSdkPackage = SdksMapping.getMainSdkPackage(str)) == null) {
            return;
        }
        C5573c c5573c = null;
        if (!TextUtils.isEmpty(str3)) {
            c5573c = BrandSafetyUtils.m25430k(str3);
        }
        char c = 2;
        int i = 1;
        char c2 = 0;
        if (c5573c == null) {
            Logger.m26788d(f40088a, "no info object found by event id: ", str3);
            c5573c = BrandSafetyUtils.m25432l(str2);
            z2 = true;
        } else {
            z2 = false;
        }
        if (c5573c != null) {
            String m25761w = c5573c.m25761w();
            if (CreativeInfoManager.m25904a(str, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false)) {
                m25745g = new ArrayList<>();
                m25745g.add(c5573c.m25747i());
            } else {
                m25745g = c5573c.m25745g();
            }
            for (C5625l c5625l : m25745g) {
                if (c5625l != null) {
                    Object[] objArr = new Object[4];
                    objArr[c2] = "handleResourcesCollected, webview: ";
                    objArr[i] = str2;
                    objArr[c] = ", view address: ";
                    objArr[3] = c5625l.m26512b();
                    Logger.m26788d(f40088a, objArr);
                    if (z2) {
                        c5625l.f40428w = i;
                    }
                    if (m25761w != null && m25761w.equals(str3)) {
                        if (bool != null) {
                            if (c5625l.f40418m == null) {
                                z4 = bool.booleanValue();
                            } else {
                                z4 = c5625l.f40418m.booleanValue() || bool.booleanValue();
                            }
                            c5625l.f40418m = Boolean.valueOf(z4);
                        }
                        if (bool2 != null) {
                            if (c5625l.f40429x == null) {
                                z3 = bool2.booleanValue();
                            } else {
                                z3 = c5625l.f40429x.booleanValue() || bool2.booleanValue();
                            }
                            c5625l.f40429x = Boolean.valueOf(z3);
                        }
                        if (c5625l.m26523j() != null && c5625l.m26523j().m26397m()) {
                            Logger.FeatureTag featureTag = Logger.FeatureTag.NW_RESOURCES;
                            Object[] objArr2 = new Object[10];
                            objArr2[c2] = "handle resources collected, skip resource for ";
                            objArr2[1] = str2;
                            objArr2[2] = ", type: ";
                            objArr2[3] = c5625l.f40415j;
                            objArr2[4] = ", package: ";
                            objArr2[5] = mainSdkPackage;
                            objArr2[6] = ", impression id: ";
                            objArr2[7] = c5625l.m26524k();
                            objArr2[8] = ", resources: ";
                            objArr2[9] = Boolean.valueOf(z);
                            Logger.printFullVerboseLog(f40088a, featureTag, objArr2);
                        } else {
                            if (list != null) {
                                m26228a(mainSdkPackage, c5625l, weakReference, list, z);
                            }
                            if (list2 != null) {
                                m26227a(mainSdkPackage, c5625l, weakReference, list2);
                            }
                        }
                    } else {
                        Logger.m26788d(f40088a, "event ids don't match. current = ", m25761w, " js: ", str3);
                        c5625l.f40428w += 2;
                    }
                    c = 2;
                    i = 1;
                    c2 = 0;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x017d, code lost:
    
        if (r22.startsWith("text:") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0183, code lost:
    
        if (com.safedk.android.utils.C5659a.m26813a(r4) != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0185, code lost:
    
        com.safedk.android.utils.Logger.m26788d(com.safedk.android.analytics.brandsafety.creatives.C5614g.f40088a, "handle resource url, sdk ", r4, " does not support banner monitoring, skipping text resources");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0196, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0197, code lost:
    
        r5 = com.safedk.android.analytics.brandsafety.AbstractC5572b.m25668a(r4, r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x019b, code lost:
    
        if (r8 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01a1, code lost:
    
        if (r8.isEmpty() != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01a3, code lost:
    
        r0 = com.safedk.android.internal.C5649b.getInstance().isInterstitialActivity(r21.getContext());
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01b5, code lost:
    
        if (r22.startsWith("text:") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01b9, code lost:
    
        if (r14 == com.safedk.android.analytics.brandsafety.BrandSafetyUtils.AdType.INTERSTITIAL) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01bd, code lost:
    
        if (r5 != com.safedk.android.analytics.brandsafety.BrandSafetyUtils.AdType.INTERSTITIAL) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01bf, code lost:
    
        com.safedk.android.utils.Logger.m26788d(com.safedk.android.analytics.brandsafety.creatives.C5614g.f40088a, "handle resource url, skipping text resource for interstitial ", r4, " on webview ", r1, ", resource ", r22, ", interstitial activity = ", java.lang.Boolean.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01e7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01e8, code lost:
    
        m26230a(r4, r1, r22, r23, r8, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ef, code lost:
    
        m26231a(r4, r1, r22, r23, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01f2, code lost:
    
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m26225a(java.lang.String r20, android.webkit.WebView r21, java.lang.String r22, java.util.Map<java.lang.String, java.lang.String> r23) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.C5614g.m26225a(java.lang.String, android.webkit.WebView, java.lang.String, java.util.Map):void");
    }

    /* renamed from: b */
    public static void m26240b(List<String> list) {
        a remove;
        if (list != null) {
            synchronized (list) {
                for (String str : list) {
                    if (str != null && (remove = f40103p.remove(str)) != null) {
                        Logger.m26788d(f40088a, "clearing for ", str, " succeeded, ", Integer.valueOf(remove.f40104a.size()), " webpageResources removed, ", Integer.valueOf(remove.f40105b.size()), " networkResourcess removed");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m26229a(String str, String str2, C5625l c5625l) {
        AdNetworkDiscovery m25939j;
        if (str2 != null && c5625l != null && (m25939j = CreativeInfoManager.m25939j(str)) != null) {
            m25939j.mo25851r(str2).add(str2);
        }
    }

    /* renamed from: a */
    public static void m26224a(String str, WebView webView, String str2, String str3, Map<String, String> map) {
        if (webView == null) {
            return;
        }
        String m25366a = BrandSafetyUtils.m25366a((Object) webView);
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
        boolean m25904a = CreativeInfoManager.m25904a(mainSdkPackage, AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, false);
        Logger.m26788d(f40088a, "handle resource url ", mainSdkPackage, " on webview ", m25366a, ", context: ", webView.getContext(), " resource: ", str2, " size: ", Integer.valueOf(webView.getWidth()), ",", Integer.valueOf(webView.getHeight()), ", webView id: ", Integer.toHexString(webView.getId()), ", headers: ", map, ", supportsMrecMonitoring = ", Boolean.valueOf(m25904a), ", webview = ", webView, ", getMaxAdViewFromChildView : ", C5672n.m26993c(webView), ", isMrecWebView = ", Boolean.valueOf(C5672n.m26972a(webView)));
        if (!m25904a && (C5672n.m26987b(webView.getWidth(), webView.getHeight()) || C5672n.m26972a(webView))) {
            Logger.m26788d(f40088a, "handle resource url - ignoring url ", str2, ",  supportsMrecMonitoring = ", Boolean.valueOf(m25904a), ", webview = ", webView, ", isMrecWebView =  ", Boolean.valueOf(C5672n.m26972a(webView)), " , isMrecRatio = ", Boolean.valueOf(C5672n.m26987b(webView.getWidth(), webView.getHeight())));
            m26240b(Arrays.asList(m25366a));
            return;
        }
        if (map != null) {
            Logger.m26788d(f40088a, "handle resource url - headers: ", map);
        }
        boolean isInterstitialActivity = C5649b.getInstance().isInterstitialActivity(webView.getContext());
        BrandSafetyUtils.AdType m25668a = AbstractC5572b.m25668a(mainSdkPackage, webView);
        Logger.m26788d(f40088a, "handle resource url - interstitial activity: ", Boolean.valueOf(isInterstitialActivity), " adType: ", m25668a);
        if (!isInterstitialActivity && (m25668a == BrandSafetyUtils.AdType.MREC || m25668a == BrandSafetyUtils.AdType.BANNER)) {
            if (!C5659a.m26813a(mainSdkPackage)) {
                Logger.m26788d(f40088a, "Sdk ", mainSdkPackage, " does not support banner monitoring, skipping");
                return;
            }
            if ("com.unity3d.ads".equals(mainSdkPackage) && webView.getContext().toString().contains("UnityPlayerActivity")) {
                return;
            }
            if (C5666h.f41177p.equals(mainSdkPackage)) {
                AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(mainSdkPackage);
                if (m25939j != null && m25939j.mo25838g().containsKey(Integer.valueOf(webView.getId()))) {
                    return;
                }
            } else {
                Logger.m26788d(f40088a, m25366a, " will be added to Webview address list");
                f40101n.add(m25366a);
            }
            boolean m26235a = m26235a(webView);
            Logger.m26788d(f40088a, "webview context: ", webView.getContext(), " size: ", Integer.valueOf(webView.getWidth()), ",", Integer.valueOf(webView.getHeight()), ", interstitial: ", Boolean.valueOf(m26235a));
            if (!m26235a) {
                Logger.m26788d(f40088a, "handle resource url - no interstitial, skipping");
                return;
            }
        }
        if (m26237a(mainSdkPackage, str2, map)) {
            InterfaceC5571a interfaceC5571a = null;
            if (m25668a != null) {
                interfaceC5571a = SafeDK.getInstance().m25114a(m25668a);
            }
            m26226a(mainSdkPackage, webView, str2, map, interfaceC5571a);
        }
    }

    /* renamed from: a */
    public static boolean m26237a(String str, String str2, Map<String, String> map) {
        return C5672n.m26975a(str2, map) || m26242c(str, str2);
    }

    /* renamed from: c */
    private static boolean m26242c(String str, String str2) {
        if (!SdksMapping.getMainSdkPackage(str).equals("com.unity3d.ads")) {
            return false;
        }
        boolean m26287a = AdMobCreativeInfo.m26287a(str2);
        if (m26287a) {
            Logger.m26788d(f40088a, "admob known domain url = ", str2);
        }
        return m26287a;
    }

    /* renamed from: a */
    public static boolean m26235a(WebView webView) {
        try {
            float width = webView.getWidth();
            float height = webView.getHeight();
            if (height > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float f = width / height;
                Logger.m26788d(f40088a, "interstitial webView proportions : ", Float.valueOf(f));
                return (((f > f40096i ? 1 : (f == f40096i ? 0 : -1)) >= 0 && (f > f40097j ? 1 : (f == f40097j ? 0 : -1)) <= 0) || ((f > f40099l ? 1 : (f == f40099l ? 0 : -1)) >= 0 && (f > 8.0f ? 1 : (f == 8.0f ? 0 : -1)) <= 0)) ? false : true;
            }
        } catch (Throwable th) {
            Logger.m26788d(f40088a, "Exception in interstitial webView proportions : ", th.getMessage(), th);
        }
        return true;
    }
}
