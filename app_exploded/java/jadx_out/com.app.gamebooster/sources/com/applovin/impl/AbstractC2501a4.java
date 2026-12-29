package com.applovin.impl;

import android.content.Context;
import android.text.TextUtils;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.AdSize;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.BuildConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.a4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC2501a4 {

    /* renamed from: a */
    private static final TreeMap f23172a;

    /* renamed from: b */
    private static final Map f23173b;

    /* renamed from: c */
    private static final List f23174c;

    /* renamed from: d */
    private static JSONArray f23175d;

    /* renamed from: e */
    private static final Map f23176e = new HashMap();

    /* renamed from: f */
    private static final Object f23177f = new Object();

    /* renamed from: g */
    private static final Map f23178g = Collections.synchronizedMap(new HashMap(1));

    static {
        TreeMap treeMap = new TreeMap();
        f23172a = treeMap;
        treeMap.put("com.applovin.mediation.adapters.AdjoeAdsMediationAdapter", "adjoe Ads");
        treeMap.put("com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter", "Amazon Publisher Services");
        treeMap.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", "AppLovin");
        treeMap.put("com.applovin.mediation.adapters.BidMachineMediationAdapter", "BidMachine");
        treeMap.put("com.applovin.mediation.adapters.BigoAdsMediationAdapter", "Bigo Ads");
        treeMap.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "Pangle");
        treeMap.put("com.applovin.mediation.adapters.ChartboostMediationAdapter", "Chartboost");
        treeMap.put("com.applovin.mediation.adapters.CSJMediationAdapter", "CSJ");
        treeMap.put("com.applovin.mediation.adapters.DataseatMediationAdapter", "Dataseat");
        treeMap.put("com.applovin.mediation.adapters.FacebookMediationAdapter", "Facebook");
        treeMap.put("com.applovin.mediation.adapters.GoogleMediationAdapter", "AdMob");
        treeMap.put("com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", "Google Ad Manager");
        treeMap.put("com.applovin.mediation.adapters.HyprMXMediationAdapter", "HyprMX");
        treeMap.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "InMobi");
        treeMap.put("com.applovin.mediation.adapters.InneractiveMediationAdapter", "Fyber");
        treeMap.put("com.applovin.mediation.adapters.IronSourceMediationAdapter", "ironSource");
        treeMap.put("com.applovin.mediation.adapters.LineMediationAdapter", "LINE");
        treeMap.put("com.applovin.mediation.adapters.MaioMediationAdapter", "Maio");
        treeMap.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "Mintegral");
        treeMap.put("com.applovin.mediation.adapters.MobileFuseMediationAdapter", "MobileFuse");
        treeMap.put("com.applovin.mediation.adapters.MolocoMediationAdapter", "Moloco");
        treeMap.put("com.applovin.mediation.adapters.MyTargetMediationAdapter", "myTarget");
        treeMap.put("com.applovin.mediation.adapters.OguryMediationAdapter", "Ogury");
        treeMap.put("com.applovin.mediation.adapters.OguryPresageMediationAdapter", "Ogury Presage");
        treeMap.put("com.applovin.mediation.adapters.PangleMediationAdapter", "Pangle");
        treeMap.put("com.applovin.mediation.adapters.PubMaticMediationAdapter", "PubMatic");
        treeMap.put("com.applovin.mediation.adapters.SayGamesMediationAdapter", "SayGames");
        treeMap.put("com.applovin.mediation.adapters.SmaatoMediationAdapter", "Smaato");
        treeMap.put("com.applovin.mediation.adapters.TencentMediationAdapter", "Tencent");
        treeMap.put("com.applovin.mediation.adapters.UnityAdsMediationAdapter", "Unity Ads");
        treeMap.put("com.applovin.mediation.adapters.VerveMediationAdapter", "Verve");
        treeMap.put("com.applovin.mediation.adapters.VungleMediationAdapter", BuildConfig.OMSDK_PARTNER_NAME);
        treeMap.put("com.applovin.mediation.adapters.YandexMediationAdapter", "Yandex");
        treeMap.put("com.applovin.mediation.adapters.AdColonyMediationAdapter", "AdColony");
        treeMap.put("com.applovin.mediation.adapters.AmazonMediationAdapter", "Amazon");
        treeMap.put("com.applovin.mediation.adapters.AmazonPublisherServicesMediationAdapter", "Amazon Publisher Services");
        treeMap.put("com.applovin.mediation.adapters.CriteoMediationAdapter", "Criteo");
        treeMap.put("com.applovin.mediation.adapters.NendMediationAdapter", "Nend");
        treeMap.put("com.applovin.mediation.adapters.SnapMediationAdapter", "Snap");
        treeMap.put("com.applovin.mediation.adapters.TapjoyMediationAdapter", "Tapjoy");
        treeMap.put("com.applovin.mediation.adapters.VerizonAdsMediationAdapter", "Verizon");
        treeMap.put("com.applovin.mediation.adapters.YahooMediationAdapter", "Yahoo");
        treeMap.put("com.applovin.mediation.ALYsoNetworkMediationAdapter", "YSO Network");
        treeMap.put("com.applovin.mediation.adapters.YsoNetworkMediationAdapter", "YSO Network");
        f23174c = new ArrayList(treeMap.keySet());
        HashMap hashMap = new HashMap();
        f23173b = hashMap;
        hashMap.put("com.applovin.mediation.adapters.BidMachineMediationAdapter", "3.0.1.1");
        hashMap.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "6.5.0.8.1");
        hashMap.put("com.applovin.mediation.adapters.ChartboostMediationAdapter", "9.7.0.3");
        hashMap.put("com.applovin.mediation.adapters.FacebookMediationAdapter", "6.17.0.1");
        hashMap.put("com.applovin.mediation.adapters.GoogleMediationAdapter", "23.3.0.1");
        hashMap.put("com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter", "23.3.0.1");
        hashMap.put("com.applovin.mediation.adapters.HyprMXMediationAdapter", "6.4.2.1");
        hashMap.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "10.7.7.1");
        hashMap.put("com.applovin.mediation.adapters.InneractiveMediationAdapter", "8.3.6.1");
        hashMap.put("com.applovin.mediation.adapters.IronSourceMediationAdapter", "8.3.0.0.2");
        hashMap.put("com.applovin.mediation.adapters.LineMediationAdapter", "2024.8.27.1");
        hashMap.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "16.8.51.1");
        hashMap.put("com.applovin.mediation.adapters.MobileFuseMediationAdapter", "1.7.6.1");
        hashMap.put("com.applovin.mediation.adapters.MolocoMediationAdapter", "3.1.0.1");
        hashMap.put("com.applovin.mediation.adapters.MyTargetMediationAdapter", "5.22.1.1");
        hashMap.put("com.applovin.mediation.adapters.PubMaticMediationAdapter", "3.9.0.2");
        hashMap.put("com.applovin.mediation.adapters.SmaatoMediationAdapter", "22.7.0.1");
        hashMap.put("com.applovin.mediation.adapters.UnityAdsMediationAdapter", "4.12.2.1");
        hashMap.put("com.applovin.mediation.adapters.VerveMediationAdapter", "3.0.4.1");
        hashMap.put("com.applovin.mediation.adapters.VungleMediationAdapter", "7.4.1.1");
        hashMap.put("com.applovin.mediation.adapters.YandexMediationAdapter", "7.4.0.1");
    }

    /* renamed from: a */
    public static List m11537a(C2782l c2782l) {
        HashSet hashSet;
        ArrayList arrayList = new ArrayList(c2782l.m14674c(AbstractC2833v3.f26212y7));
        if (!((Boolean) c2782l.m14652a(AbstractC2833v3.f26214z7)).booleanValue()) {
            return arrayList;
        }
        synchronized (f23177f) {
            hashSet = new HashSet(f23176e.keySet());
        }
        arrayList.retainAll(hashSet);
        return arrayList;
    }

    /* renamed from: b */
    public static JSONArray m11543b(C2782l c2782l) {
        synchronized (f23177f) {
            try {
                if (f23175d != null) {
                    m11548d(c2782l);
                    return f23175d;
                }
                f23175d = new JSONArray();
                for (String str : f23174c) {
                    MaxAdapter m11533a = m11533a(str, c2782l);
                    if (m11533a != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("name", f23172a.get(str));
                            jSONObject.put("class", str);
                            jSONObject.put("sdk_version", m11536a(m11533a));
                            jSONObject.put("version", m11533a.getAdapterVersion());
                            jSONObject.put("is_supported", m11539a(m11533a, str));
                        } catch (Throwable unused) {
                        }
                        f23175d.put(jSONObject);
                        f23176e.put(str, new MaxMediatedNetworkInfoImpl(jSONObject));
                    }
                }
                return f23175d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    private static void m11547c(JSONObject jSONObject, String str, C2782l c2782l) {
        synchronized (f23177f) {
            try {
                if (StringUtils.isValidString(JsonUtils.getString(jSONObject, "sdk_version", ""))) {
                    return;
                }
                MaxAdapter m11533a = m11533a(str, c2782l);
                if (m11533a == null) {
                    return;
                }
                String m11536a = m11536a(m11533a);
                if (TextUtils.isEmpty(m11536a)) {
                    return;
                }
                JsonUtils.putString(jSONObject, "sdk_version", m11536a);
                f23176e.put(str, new MaxMediatedNetworkInfoImpl(jSONObject));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    private static void m11548d(C2782l c2782l) {
        synchronized (f23177f) {
            for (int i = 0; i < f23175d.length(); i++) {
                try {
                    JSONObject jSONObject = JsonUtils.getJSONObject(f23175d, i, (JSONObject) null);
                    String string = JsonUtils.getString(jSONObject, "class", "");
                    m11544b(jSONObject, string, c2782l);
                    m11547c(jSONObject, string, c2782l);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: e */
    public static void m11549e(C2782l c2782l) {
        JSONArray m11543b = m11543b(c2782l);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < m11543b.length(); i++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(m11543b, i, (JSONObject) null);
            if (!JsonUtils.getBoolean(jSONObject, "is_supported", Boolean.TRUE).booleanValue()) {
                arrayList.add(JsonUtils.getString(jSONObject, "name", "unknown") + " (" + JsonUtils.getString(jSONObject, "version", "unknown") + ")");
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String join = StringUtils.join(", ", arrayList);
        String m35202m = AbstractC8323vk.m35202m("Please update to the latest adapter versions. Incompatible adapter(s) found: ", join);
        if (AbstractC2817t7.m15214c(c2782l)) {
            throw new IllegalArgumentException(m35202m);
        }
        C2803p.m15046h("MediationUtils", m35202m);
        HashMap hashMap = new HashMap();
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, join, hashMap);
        c2782l.m14617E().m12568d(C2595h2.f24298e1, hashMap);
    }

    /* renamed from: a */
    public static String m11536a(MaxAdapter maxAdapter) {
        try {
            return StringUtils.emptyIfNull(maxAdapter.getSdkVersion());
        } catch (Throwable th) {
            C2803p.m15043c("MediationUtils", "Failed to retrieve SDK version for adapter: " + maxAdapter, th);
            return "";
        }
    }

    /* renamed from: a */
    public static MaxMediatedNetworkInfo m11532a(String str) {
        MaxMediatedNetworkInfo maxMediatedNetworkInfo;
        synchronized (f23177f) {
            maxMediatedNetworkInfo = (MaxMediatedNetworkInfo) f23176e.get(str);
        }
        if (maxMediatedNetworkInfo != null) {
            return maxMediatedNetworkInfo;
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "class", str);
        return new MaxMediatedNetworkInfoImpl(jSONObject);
    }

    /* renamed from: c */
    public static Map m11546c(C2782l c2782l) {
        HashMap hashMap = new HashMap(4);
        String emptyIfNull = StringUtils.emptyIfNull(c2782l.m14718y0().m14133e());
        if (!((Boolean) c2782l.m14652a(C2548c5.f23546P3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        hashMap.put("{PLACEMENT}", "");
        hashMap.put("{CUSTOM_DATA}", "");
        hashMap.put("{CREATIVE_ID}", "");
        return hashMap;
    }

    /* renamed from: a */
    public static boolean m11539a(MaxAdapter maxAdapter, String str) {
        String str2 = (String) f23173b.get(str);
        return TextUtils.isEmpty(str2) || AbstractC2817t7.m15139a(maxAdapter.getAdapterVersion(), str2) >= 0;
    }

    /* renamed from: b */
    private static void m11544b(JSONObject jSONObject, String str, C2782l c2782l) {
        synchronized (f23177f) {
            try {
                Integer m13361a = c2782l.m14642U().m13361a(str);
                if (m13361a == null) {
                    return;
                }
                JsonUtils.putInt(jSONObject, "initialization_status", m13361a.intValue());
                f23176e.put(str, new MaxMediatedNetworkInfoImpl(jSONObject));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static MaxAdapter m11533a(String str, C2782l c2782l) {
        Class<?> cls;
        if (TextUtils.isEmpty(str)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("AppLovinSdk", "Failed to create adapter instance. No class name provided");
            }
            return null;
        }
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("AppLovinSdk", "Failed to load: " + str, th);
            }
        }
        if (MaxAdapter.class.isAssignableFrom(cls)) {
            return (MaxAdapter) cls.getConstructor(AppLovinSdk.class).newInstance(c2782l.m14611A0());
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15053b("AppLovinSdk", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m11545b(Object obj) {
        return (obj instanceof AbstractC2546c3) && "APPLOVIN".equals(((AbstractC2546c3) obj).m13587k());
    }

    /* renamed from: b */
    public static AppLovinSdkUtils.Size m11542b(int i, MaxAdFormat maxAdFormat, Context context) {
        try {
            int i2 = AdSize.FULL_WIDTH;
            Method method = AdSize.class.getMethod("getCurrentOrientationAnchoredAdaptiveBannerAdSize", Context.class, Integer.TYPE);
            Method method2 = AdSize.class.getMethod("getWidth", null);
            Method method3 = AdSize.class.getMethod("getHeight", null);
            Object invoke = method.invoke(null, context, Integer.valueOf(i));
            AppLovinSdkUtils.Size size = new AppLovinSdkUtils.Size(((Integer) method2.invoke(invoke, null)).intValue(), ((Integer) method3.invoke(invoke, null)).intValue());
            f23178g.put(Integer.valueOf(i), size);
            return size;
        } catch (Throwable unused) {
            return maxAdFormat.getSize();
        }
    }

    /* renamed from: a */
    public static boolean m11540a(Object obj) {
        return (obj instanceof AbstractC2770b) && StringUtils.isValidString(((AbstractC2770b) obj).getMediationServeId());
    }

    /* renamed from: a */
    public static AppLovinSdkUtils.Size m11535a(int i, MaxAdFormat maxAdFormat, Context context) {
        if (i < 0) {
            i = AppLovinSdkUtils.pxToDp(context, AbstractC2710p0.m13645a(context).x);
        }
        Map map = f23178g;
        if (map.containsKey(Integer.valueOf(i))) {
            return (AppLovinSdkUtils.Size) map.get(Integer.valueOf(i));
        }
        if (Boolean.TRUE.equals((Boolean) C2578f5.m12269a(C2568e5.f23996J, Boolean.FALSE, context))) {
            return m11534a(i, context);
        }
        return m11542b(i, maxAdFormat, context);
    }

    /* renamed from: a */
    public static AppLovinSdkUtils.Size m11534a(int i, Context context) {
        int round;
        if (i >= 600) {
            round = Math.round(i / 8.088889f);
        } else if (i > 450) {
            round = Math.round(i / 7.8f);
        } else {
            round = Math.round(i / 6.4f);
        }
        AppLovinSdkUtils.Size size = new AppLovinSdkUtils.Size(i, Math.max(50, Math.min(round, Math.min(90, Math.round(AppLovinSdkUtils.pxToDp(context, AbstractC2710p0.m13652b(context).y) * 0.15f)))));
        f23178g.put(Integer.valueOf(i), size);
        return size;
    }

    /* renamed from: a */
    public static boolean m11541a(JSONObject jSONObject, String str, C2782l c2782l) {
        if (!JsonUtils.containsJSONObjectContainingInt(jSONObject.optJSONArray("no_fill_reason"), IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES, BackendInternalErrorDeserializer.CODE)) {
            return false;
        }
        String m35202m = AbstractC8323vk.m35202m("invalid_or_disabled_ad_unit_id", str);
        c2782l.m14617E().m12565a(C2595h2.f24298e1, "invalid_or_disabled_ad_unit_id", CollectionUtils.hashMap("ad_unit_id", str), m35202m);
        return true;
    }

    /* renamed from: a */
    public static Map m11538a(AbstractC2546c3 abstractC2546c3, C2782l c2782l) {
        HashMap hashMap = new HashMap(4);
        String emptyIfNull = StringUtils.emptyIfNull(c2782l.m14718y0().m14133e());
        if (!((Boolean) c2782l.m14652a(C2548c5.f23546P3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        hashMap.put("{PLACEMENT}", StringUtils.emptyIfNull(abstractC2546c3.getPlacement()));
        hashMap.put("{CUSTOM_DATA}", StringUtils.emptyIfNull(abstractC2546c3.m13580e()));
        hashMap.put("{CREATIVE_ID}", StringUtils.emptyIfNull(abstractC2546c3.getCreativeId()));
        return hashMap;
    }
}
