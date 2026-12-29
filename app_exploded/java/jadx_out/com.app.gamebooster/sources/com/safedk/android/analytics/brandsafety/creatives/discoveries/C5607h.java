package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.adjust.sdk.Constants;
import com.ironsource.C3597R5;
import com.ironsource.C5126m4;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.AbstractC5572b;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5607h extends AbstractC5606d {

    /* renamed from: V */
    public static final String f39708V = "data";

    /* renamed from: W */
    public static final String f39709W = "eventname";

    /* renamed from: X */
    public static final String f39710X = "requestid";

    /* renamed from: Y */
    public static final String f39711Y = "bannerid";

    /* renamed from: Z */
    public static final String f39712Z = "auctionid";

    /* renamed from: aA */
    private static final String f39713aA = "dspName";

    /* renamed from: aB */
    private static final String f39714aB = "requestID";

    /* renamed from: aC */
    private static final String f39715aC = "callbacks";

    /* renamed from: aD */
    private static final String f39716aD = "layoutData";

    /* renamed from: aE */
    private static final String f39717aE = "impressions";

    /* renamed from: aF */
    private static final String f39718aF = "url";

    /* renamed from: aG */
    private static final String f39719aG = "clickTags";

    /* renamed from: aH */
    private static final String f39720aH = "clickURL";

    /* renamed from: aI */
    private static final String f39721aI = "videoData";

    /* renamed from: aJ */
    private static final String f39722aJ = "videoSource";

    /* renamed from: aK */
    private static final String f39723aK = "videoformat_mp4";

    /* renamed from: aL */
    private static final String f39724aL = "html";

    /* renamed from: aM */
    private static final String f39725aM = "htmlURL";

    /* renamed from: aN */
    private static final String f39726aN = "vast";

    /* renamed from: aO */
    private static final String f39727aO = "mraid";

    /* renamed from: aP */
    private static final String f39728aP = "customEndCard";

    /* renamed from: aQ */
    private static final String f39729aQ = "rv-gateway";

    /* renamed from: aR */
    private static final String f39730aR = "gw-rv";

    /* renamed from: aS */
    private static final String f39731aS = "_SupersonicAds";

    /* renamed from: aT */
    private static final String f39732aT = "_IronSource_";

    /* renamed from: aW */
    private static final String f39735aW = "external_url";

    /* renamed from: aX */
    private static final String f39736aX = "IRONSOURCE_NETWORK";

    /* renamed from: aY */
    private static final String f39737aY = "adMarkup";

    /* renamed from: aZ */
    private static final String f39738aZ = "sid";

    /* renamed from: aa */
    public static final String f39739aa = "producttype";

    /* renamed from: ab */
    public static final String f39740ab = "adsizelabel";

    /* renamed from: ac */
    public static final String f39741ac = "campaigntype";

    /* renamed from: ad */
    public static final String f39742ad = "adId";

    /* renamed from: ae */
    public static final String f39743ae = "adLoaded";

    /* renamed from: af */
    public static final String f39744af = "storePromoOpened";

    /* renamed from: ag */
    public static final String f39745ag = "frameDisplayed";

    /* renamed from: ah */
    public static final String f39746ah = "adClosed";

    /* renamed from: ai */
    public static final String f39747ai = "loadAdSuccess";

    /* renamed from: aj */
    public static final String f39748aj = "showAd";

    /* renamed from: ak */
    public static final String f39749ak = "showAdSuccess";

    /* renamed from: al */
    public static final String f39750al = "videoCompleted";

    /* renamed from: am */
    public static final String f39751am = "videoStarted";

    /* renamed from: an */
    public static final String f39752an = "bannerID";

    /* renamed from: ao */
    public static final int f39753ao = 200;

    /* renamed from: ap */
    private static final String f39754ap = "IronSourceDiscovery";

    /* renamed from: aq */
    private static final String f39755aq = "crid";

    /* renamed from: ar */
    private static final String f39756ar = "type";

    /* renamed from: as */
    private static final String f39757as = "appData";

    /* renamed from: at */
    private static final String f39758at = "appId";

    /* renamed from: au */
    private static final String f39759au = "bid";

    /* renamed from: av */
    private static final String f39760av = "id";

    /* renamed from: aw */
    private static final String f39761aw = "auction";

    /* renamed from: ax */
    private static final String f39762ax = "seatbid";

    /* renamed from: ay */
    private static final String f39763ay = "cid";

    /* renamed from: az */
    private static final String f39764az = "ext";

    /* renamed from: b */
    public static final String f39765b = "Interstitial";

    /* renamed from: ba */
    private static final String f39766ba = "adViewId";

    /* renamed from: bb */
    private static final int f39767bb = 20;

    /* renamed from: bd */
    private static final int f39769bd = 10;

    /* renamed from: bi */
    private static final int f39773bi = 20;

    /* renamed from: br */
    private static final String f39782br = "jQuery";

    /* renamed from: c */
    public static final String f39783c = "Banner";

    /* renamed from: d */
    public static final String f39784d = "MEDIUM_RECTANGLE";

    /* renamed from: e */
    public static final String f39785e = "instanceID";

    /* renamed from: f */
    public static final String f39786f = "iid";

    /* renamed from: g */
    public static final String f39787g = "gateway.supersonicads.com/gateway/sdk/request";

    /* renamed from: h */
    public static final String f39788h = "iads.unity3d.com/gateway/sdk/request";

    /* renamed from: i */
    public static final String f39789i = "gw-ext.mediation.unity3d.com/auction";

    /* renamed from: j */
    public static final String f39790j = "init.supersonicads.com";

    /* renamed from: k */
    public static final String f39791k = "logs.supersonic.com";

    /* renamed from: l */
    public static final String f39792l = "logs.ironsrc.mobi";

    /* renamed from: m */
    public static final String f39793m = "unity3d.com/logs";

    /* renamed from: n */
    public static final String f39794n = "unity3d.com/d";

    /* renamed from: o */
    public static final String f39795o = "iads.unity3d.com";

    /* renamed from: p */
    public static final String f39796p = "isprog.com/d";

    /* renamed from: q */
    public static final String f39797q = "data=";

    /* renamed from: bh */
    private final HashSet<String> f39798bh;

    /* renamed from: aU */
    private static final List<String> f39733aU = Collections.synchronizedList(new ArrayList());

    /* renamed from: aV */
    private static final Set<String> f39734aV = new HashSet();

    /* renamed from: bc */
    private static final LimitedConcurrentHashMap<String, String> f39768bc = new LimitedConcurrentHashMap<>(20);

    /* renamed from: be */
    private static final LimitedConcurrentHashMap<String, Long> f39770be = new LimitedConcurrentHashMap<>(10);

    /* renamed from: bf */
    private static final LimitedConcurrentHashMap<String, Long> f39771bf = new LimitedConcurrentHashMap<>(10);

    /* renamed from: bg */
    private static final LimitedConcurrentHashMap<String, List<String>> f39772bg = new LimitedConcurrentHashMap<>(10);

    /* renamed from: bj */
    private static final LimitedConcurrentHashMap<String, WeakReference<WebView>> f39774bj = new LimitedConcurrentHashMap<>(20);

    /* renamed from: bk */
    private static final LimitedConcurrentHashMap<String, String> f39775bk = new LimitedConcurrentHashMap<>(20);

    /* renamed from: bl */
    private static final LimitedConcurrentHashMap<String, CreativeInfo> f39776bl = new LimitedConcurrentHashMap<>(20);

    /* renamed from: bm */
    private static final Map<String, C5605c.a> f39777bm = new LimitedConcurrentHashMap(20);

    /* renamed from: bn */
    private static final Map<String, BrandSafetyUtils.AdType> f39778bn = new LimitedConcurrentHashMap(20);

    /* renamed from: bo */
    private static final LimitedConcurrentHashMap<String, BrandSafetyUtils.AdType> f39779bo = new LimitedConcurrentHashMap<>(20);

    /* renamed from: bp */
    private static final LimitedConcurrentHashMap<String, String> f39780bp = new LimitedConcurrentHashMap<>(20);

    /* renamed from: bq */
    private static final Map<Integer, Long> f39781bq = new LimitedConcurrentHashMap(20);

    public C5607h() {
        super(C5666h.f41167f, f39754ap);
        this.f39798bh = new HashSet<>();
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_GZIP_CONTENT, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.f39684E.m25996b(AdNetworkConfiguration.DONT_USE_PLACEMENT_ID_IN_BANNER_AD_INFO_KEY, f39736aX);
        this.f39684E.m25997b(AdNetworkConfiguration.MATCH_ON_BANNER_WEBVIEW_DETECTION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_GET_HTML_TEXT_TRAVERSE_IFRAMES, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_DIFFERENT_ADS_IN_CROSS_ORIGIN_IFRAMES, true);
        this.f39684E.m25996b(AdNetworkConfiguration.VAST_URL_QUERY_PARAMS_TO_IGNORE, "_vast,blkntf");
    }

    /* renamed from: a */
    private String m26111a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            return str + "/" + str3;
        }
        StringBuilder sb = new StringBuilder();
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("/");
        sb.append(str3);
        return sb.toString();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: b */
    protected boolean mo26045b(String str, Bundle bundle) {
        return str.contains(f39787g) || str.contains(f39788h);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: B */
    protected boolean mo26041B(String str) {
        return f39733aU.remove(str) || str.contains(f39791k) || str.contains(f39792l) || str.contains(f39731aS) || str.contains(f39732aT) || str.contains(f39794n) || str.contains(f39795o) || str.contains(f39796p) || str.contains("&adViewId=") || str.contains(f39793m);
    }

    /* renamed from: b */
    public static boolean m26120b(int i) {
        Long l;
        long currentTimeMillis = System.currentTimeMillis();
        if (f39781bq.get(Integer.valueOf(i)) != null && (l = f39781bq.get(Integer.valueOf(i))) != null && currentTimeMillis - l.longValue() < 200) {
            Logger.m26788d(f39754ap, "check if prefetch should be parsed - same prefetch that was seen earlier");
            return false;
        }
        f39781bq.put(Integer.valueOf(i), Long.valueOf(currentTimeMillis));
        return true;
    }

    /* renamed from: C */
    public static String m26106C(String str) {
        if (!C5672n.m27013l(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("adMarkup")) {
                return URLDecoder.decode(jSONObject.getString("adMarkup"), Constants.ENCODING);
            }
            return null;
        } catch (Throwable th) {
            Logger.m26788d(f39754ap, "Exception decoding prefetch: \n", th.getMessage(), " encoded prefetch is: \n", str);
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:48|(10:49|50|51|52|53|54|55|56|(2:58|59)|(2:67|68))|(28:70|71|72|(1:74)|75|76|(1:180)(2:80|81)|82|83|84|85|86|87|88|89|90|91|(3:153|154|(5:156|157|158|159|(2:161|162))(1:166))(2:93|94)|95|(1:151)|99|(1:101)|(1:103)|104|105|106|(5:108|(5:110|111|112|(1:116)|117)(4:123|(1:127)|128|(3:130|(1:132)|133))|118|119|120)(5:134|(3:136|379|141)|118|119|120)|66)|189|75|76|(1:78)|180|82|83|84|85|86|87|88|89|90|91|(0)(0)|95|(1:97)|151|99|(0)|(0)|104|105|106|(0)(0)|66|46) */
    /* JADX WARN: Can't wrap try/catch for region: R(40:48|49|50|51|52|53|54|55|56|(2:58|59)|(2:67|68)|(28:70|71|72|(1:74)|75|76|(1:180)(2:80|81)|82|83|84|85|86|87|88|89|90|91|(3:153|154|(5:156|157|158|159|(2:161|162))(1:166))(2:93|94)|95|(1:151)|99|(1:101)|(1:103)|104|105|106|(5:108|(5:110|111|112|(1:116)|117)(4:123|(1:127)|128|(3:130|(1:132)|133))|118|119|120)(5:134|(3:136|379|141)|118|119|120)|66)|189|75|76|(1:78)|180|82|83|84|85|86|87|88|89|90|91|(0)(0)|95|(1:97)|151|99|(0)|(0)|104|105|106|(0)(0)|66|46) */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03bc, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03be, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03bf, code lost:
    
        r36 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03c4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03c5, code lost:
    
        r36 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03ca, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03cb, code lost:
    
        r36 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03d2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03d3, code lost:
    
        r36 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x030b A[Catch: Throwable -> 0x02b0, TRY_ENTER, TryCatch #11 {Throwable -> 0x02b0, blocks: (B:159:0x027b, B:161:0x0299, B:97:0x02f5, B:101:0x030b, B:103:0x0310), top: B:158:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0310 A[Catch: Throwable -> 0x02b0, TRY_LEAVE, TryCatch #11 {Throwable -> 0x02b0, blocks: (B:159:0x027b, B:161:0x0299, B:97:0x02f5, B:101:0x030b, B:103:0x0310), top: B:158:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x031b A[Catch: Throwable -> 0x03bc, TRY_LEAVE, TryCatch #2 {Throwable -> 0x03bc, blocks: (B:95:0x02cf, B:99:0x0304, B:106:0x0315, B:108:0x031b, B:151:0x02fd, B:94:0x02bf), top: B:105:0x0315 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x036d A[Catch: Throwable -> 0x03ba, TryCatch #0 {Throwable -> 0x03ba, blocks: (B:112:0x0331, B:114:0x033a, B:116:0x0340, B:117:0x0343, B:118:0x038a, B:123:0x034b, B:125:0x0353, B:127:0x0359, B:128:0x035d, B:130:0x0363, B:132:0x0369, B:134:0x036d, B:136:0x0377, B:137:0x0379, B:146:0x0389, B:139:0x037a, B:140:0x0384), top: B:111:0x0331, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x026a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02bd  */
    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> mo26044a(java.lang.String r39, java.lang.String r40, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r41, com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c.a r42, byte[] r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h.mo26044a(java.lang.String, java.lang.String, java.util.Map, com.safedk.android.analytics.brandsafety.creatives.discoveries.c$a, byte[]):java.util.List");
    }

    /* renamed from: a */
    private static String m26113a(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(f39713aA)) {
            return jSONObject.getString(f39713aA);
        }
        if (jSONObject.has(f39757as) && jSONObject.getJSONObject(f39757as).has(f39713aA)) {
            return jSONObject.getString(f39713aA);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        r8 = r5.getString("url");
        r4 = m26123h(com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h.f39785e, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r4 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        com.safedk.android.utils.Logger.m26788d(com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h.f39754ap, "instance ID: ", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        r1 = m26123h(com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h.f39786f, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0049, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        com.safedk.android.utils.Logger.m26788d(com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h.f39754ap, "exception occurred while extracting placement id:\n", r8);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m26117b(org.json.JSONObject r8) {
        /*
            r7 = this;
            java.lang.String r0 = "impressions"
            boolean r0 = r8.has(r0)
            r1 = 0
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L17
            java.lang.String r8 = "IronSourceDiscovery"
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r3 = "extract placement Id - no impressions, can't parse"
            r0[r2] = r3
            com.safedk.android.utils.Logger.m26788d(r8, r0)
            return r1
        L17:
            r0 = 2
            java.lang.String r4 = "impressions"
            org.json.JSONArray r8 = r8.getJSONArray(r4)     // Catch: org.json.JSONException -> L5e
            r4 = 0
        L20:
            int r5 = r8.length()     // Catch: org.json.JSONException -> L5e
            if (r4 >= r5) goto L5d
            org.json.JSONObject r5 = r8.getJSONObject(r4)     // Catch: org.json.JSONException -> L5e
            java.lang.String r6 = "url"
            boolean r6 = r5.has(r6)     // Catch: org.json.JSONException -> L5e
            if (r6 == 0) goto L5a
            java.lang.String r8 = "url"
            java.lang.String r8 = r5.getString(r8)     // Catch: org.json.JSONException -> L5e
            java.lang.String r4 = "instanceID"
            java.lang.String r4 = r7.m26123h(r4, r8)     // Catch: org.json.JSONException -> L5e
            if (r4 != 0) goto L4b
            java.lang.String r1 = "iid"
            java.lang.String r8 = r7.m26123h(r1, r8)     // Catch: org.json.JSONException -> L48
            r1 = r8
            goto L4c
        L48:
            r8 = move-exception
            r1 = r4
            goto L5f
        L4b:
            r1 = r4
        L4c:
            java.lang.String r8 = "IronSourceDiscovery"
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: org.json.JSONException -> L5e
            java.lang.String r5 = "instance ID: "
            r4[r2] = r5     // Catch: org.json.JSONException -> L5e
            r4[r3] = r1     // Catch: org.json.JSONException -> L5e
            com.safedk.android.utils.Logger.m26788d(r8, r4)     // Catch: org.json.JSONException -> L5e
            goto L5d
        L5a:
            int r4 = r4 + 1
            goto L20
        L5d:
            goto L6c
        L5e:
            r8 = move-exception
        L5f:
            java.lang.String r4 = "IronSourceDiscovery"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r5 = "exception occurred while extracting placement id:\n"
            r0[r2] = r5
            r0[r3] = r8
            com.safedk.android.utils.Logger.m26788d(r4, r0)
        L6c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h.m26117b(org.json.JSONObject):java.lang.String");
    }

    /* renamed from: h */
    private String m26123h(String str, String str2) {
        int indexOf = str2.indexOf(str + C3597R5.f29677U);
        if (indexOf == -1) {
            return null;
        }
        int indexOf2 = str2.indexOf(C5126m4.j.f36035c, indexOf);
        if (indexOf2 == -1) {
            indexOf2 = str2.length();
        }
        return str2.substring(indexOf + str.length() + 1, indexOf2);
    }

    /* renamed from: c */
    private String m26121c(JSONObject jSONObject) throws JSONException {
        JSONObject optJSONObject = jSONObject.optJSONObject(f39757as);
        if (optJSONObject != null) {
            return optJSONObject.optString("appId");
        }
        return null;
    }

    /* renamed from: d */
    private String m26122d(JSONObject jSONObject) throws JSONException {
        JSONObject optJSONObject = jSONObject.optJSONObject(f39719aG);
        if (optJSONObject == null || !optJSONObject.has(f39720aH)) {
            return null;
        }
        return optJSONObject.getString(f39720aH);
    }

    /* renamed from: a */
    private C5608i m26110a(String str, WeakReference<WebView> weakReference) {
        if (str.contains(f39791k) || str.contains(f39792l) || str.contains(f39793m)) {
            String[] split = str.split(f39797q);
            if (split.length == 2) {
                String str2 = new String(Base64.decode(split[1], 0));
                Logger.m26794v(f39754ap, "message is ", str2);
                try {
                    JSONObject jSONObject = new JSONObject(str2).getJSONObject("data");
                    String string = jSONObject.getString(f39709W);
                    String m25366a = C5672n.m26976a((Reference<?>) weakReference) ? BrandSafetyUtils.m25366a((Object) weakReference.get()) : null;
                    String m26111a = m26111a(jSONObject.optString(f39710X), jSONObject.optString(f39712Z), jSONObject.optString(f39711Y));
                    Logger.m26788d(f39754ap, "event: ", string, " and webview is: ", m25366a, " ad id: ", m26111a);
                    String optString = jSONObject.optString(f39740ab);
                    String optString2 = jSONObject.optString("producttype");
                    if (this.f39688J.get(m26111a) != null) {
                        Logger.m26788d(f39754ap, "get ad id from resource - ad type: ", optString2, ", ad size: ", optString);
                        m26115a(this.f39688J.get(m26111a), optString2, optString);
                    }
                    C5608i c5608i = new C5608i(string, m26111a);
                    String optString3 = jSONObject.optString(f39741ac);
                    if (!optString3.isEmpty()) {
                        c5608i.m26127a(f39741ac, optString3);
                    }
                    return c5608i;
                } catch (JSONException e) {
                    Logger.m26788d(f39754ap, "error in json parse: ", e);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m26118b(String str, String str2, WeakReference<WebView> weakReference) {
        if (C5672n.m26976a((Reference<?>) weakReference)) {
            String m25366a = BrandSafetyUtils.m25366a((Object) weakReference.get());
            f39768bc.put(str2, m25366a);
            Logger.m26788d(f39754ap, str, "adding ad id: ", str2, " with webview address: ", m25366a);
            return;
        }
        Logger.m26788d(f39754ap, str, "webView's ref not alive, not adding ad id: ", str2, " to adIdToWebviewAddressMap");
    }

    /* renamed from: a */
    private void m26116a(LimitedConcurrentHashMap<String, String> limitedConcurrentHashMap, String str) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : limitedConcurrentHashMap.keySet()) {
            if (str.equals(limitedConcurrentHashMap.get(str2))) {
                sb.append(str2);
                sb.append(", ");
                limitedConcurrentHashMap.remove(str2);
            }
        }
        if (sb.length() > 0) {
            Logger.printFullVerboseLog(f39754ap, "a cwv occurred with webview address: ", str, " and adIds: [", sb, C5126m4.j.f36039e);
        } else {
            Logger.m26788d(f39754ap, "possibly cwv but with no ad ids");
        }
    }

    /* renamed from: a */
    private void m26114a(C5608i c5608i, WeakReference<WebView> weakReference) {
        char c = 2;
        char c2 = 1;
        if (c5608i != null && c5608i.m26125a() != null && f39744af.equals(c5608i.m26125a())) {
            Logger.m26788d(f39754ap, f39744af, " received for ad id - ", c5608i.m26128b());
            CreativeInfoManager.onVideoCompleted(C5666h.f41167f, "IronSourceDiscoveryLogMessageMap");
        }
        if (c5608i != null && c5608i.m26125a() != null && c5608i.m26128b() != null && f39745ag.equals(c5608i.m26125a())) {
            if (this.f39798bh.contains(c5608i.m26128b())) {
                Logger.m26788d(f39754ap, "second ", f39745ag, " event received for ad id - ", c5608i.m26128b());
            } else {
                this.f39798bh.add(c5608i.m26128b());
            }
        }
        if (c5608i != null && c5608i.m26125a() != null && c5608i.m26128b() != null && f39746ah.equals(c5608i.m26125a())) {
            this.f39798bh.remove(c5608i.m26128b());
        }
        if (Arrays.asList(f39747ai, f39743ae).contains(c5608i.m26125a())) {
            m26118b("extract adId from IronSource log message - ", c5608i.m26128b(), weakReference);
        }
        if (f39749ak.equals(c5608i.m26125a()) || f39748aj.equals(c5608i.m26125a())) {
            f39768bc.remove(c5608i.m26128b());
            Logger.m26788d(f39754ap, "extract adId from IronSource log message - ", "received show ad message for ad id - ", c5608i.m26128b());
        }
        long currentTimeMillis = System.currentTimeMillis();
        for (String str : f39770be.keySet()) {
            if (f39770be.get(str) != null) {
                long longValue = f39770be.get(str).longValue();
                Object[] objArr = new Object[5];
                objArr[0] = "extract adId from IronSource log message - ";
                objArr[c2] = "handling webview address: ";
                objArr[c] = str;
                objArr[3] = " and unseen period: ";
                long j = currentTimeMillis - longValue;
                objArr[4] = Long.valueOf(j);
                Logger.m26788d(f39754ap, objArr);
                if (j > TimeUnit.SECONDS.toMillis(60L) || f39771bf.containsKey(str)) {
                    f39771bf.put(str, 0L);
                    String str2 = "cwv_issue=" + str;
                    m26116a(f39768bc, str);
                    if (!CreativeInfoManager.m25941l(str)) {
                        Logger.m26788d(f39754ap, "extract adId from IronSource log message - ", "inter info does NOT exist for webview ", str);
                    } else {
                        Logger.m26788d(f39754ap, "extract adId from IronSource log message - ", "inter info exists for webview ", str);
                    }
                }
            }
            c = 2;
            c2 = 1;
        }
        if (C5672n.m26976a((Reference<?>) weakReference)) {
            String m25366a = BrandSafetyUtils.m25366a((Object) weakReference.get());
            f39770be.put(m25366a, Long.valueOf(System.currentTimeMillis()));
            Logger.m26788d(f39754ap, "extract adId from IronSource log message - ", "adding webview: ", m25366a, " to map");
        } else {
            Logger.m26788d(f39754ap, "extract adId from IronSource log message - ", "webview is not alive, not adding");
        }
        for (String str3 : f39772bg.keySet()) {
            if (str3 != null && CreativeInfoManager.m25941l(str3)) {
                Logger.m26788d(f39754ap, "extract adId from IronSource log message - ", "iterating addressToMessages: inter info exists for webview ", str3);
                Iterator<String> it = f39772bg.get(str3).iterator();
                while (it.hasNext()) {
                    CreativeInfoManager.m25890a(str3, it.next(), BrandSafetyUtils.AdType.INTERSTITIAL, AbstractC5572b.f39099y);
                }
                f39772bg.remove(str3);
            } else {
                Logger.m26788d(f39754ap, "extract adId from IronSource log message - ", "iterating addressToMessages: inter info does NOT exist for webview ", str3);
            }
        }
    }

    /* renamed from: D */
    private static String m26107D(String str) {
        if (str != null && str.contains(".")) {
            try {
                String[] split = str.split("\\.");
                if (split.length > 2) {
                    String str2 = split[2];
                    if (str2.endsWith("_0")) {
                        return str2.substring(0, str2.length() - 2);
                    }
                    return str2;
                }
                return str;
            } catch (Throwable th) {
                Logger.m26788d(f39754ap, "exception when trying to extract ad id from adViewId: ", th.getMessage());
                return null;
            }
        }
        return str;
    }

    /* renamed from: O */
    private String m26108O(String str) {
        String m26913b = C5669k.m26913b(str);
        if (m26913b != null && !m26913b.contains("unity3d")) {
            Logger.m26788d(f39754ap, "extract Ad Id From IronSource Resource - received url with different domain, not extracting the ad id from it");
            return null;
        }
        Map<String, String> m26910a = C5669k.m26910a(str, false);
        if (m26910a == null) {
            return null;
        }
        String str2 = m26910a.get("sid");
        if (str2 == null && m26910a.containsKey("adViewId")) {
            str2 = m26107D(m26910a.get("adViewId"));
        }
        if (str2 == null && m26910a.containsKey(f39752an)) {
            str2 = m26910a.get(f39752an);
            Logger.m26788d(f39754ap, "extract Ad Id From IronSource Resource - found value in banner id! value: ", str2);
        }
        if (str2 != null) {
            Logger.m26788d(f39754ap, "extract Ad Id From IronSource Resource - value: ", str2);
            String m26109P = m26109P(str2);
            if (m26109P != null) {
                return m26109P;
            }
            Logger.m26788d(f39754ap, "extract Ad Id From IronSource Resource - did not find ad id, storing value: /", str2, " ad ids are: ", f39781bq);
        }
        Logger.m26788d(f39754ap, "extract Ad Id From IronSource Resource - did not find ad id");
        return null;
    }

    /* renamed from: P */
    private String m26109P(String str) {
        for (String str2 : f39734aV) {
            if (!str2.endsWith("/" + str)) {
                if (str2.startsWith(str + "/")) {
                }
            }
            return str2;
        }
        return null;
    }

    /* renamed from: a */
    private String m26112a(String str, List<String> list, WeakReference<WebView> weakReference) {
        C5608i m26110a = m26110a(str, weakReference);
        if (m26110a != null) {
            if (m26110a.m26128b() != null) {
                try {
                    m26114a(m26110a, weakReference);
                } catch (Throwable th) {
                    Logger.m26790e(f39754ap, "IS log message - error occurred while calling handle webview change: ", th.getMessage());
                }
                if (list.contains(m26110a.m26125a())) {
                    return m26110a.m26128b();
                }
            }
            String m26126a = m26110a.m26126a(f39741ac);
            if (m26126a != null && (m26126a.equals("PL") || m26126a.equals("MR"))) {
                Logger.m26788d(f39754ap, "IS log message - skipping message of campaignType = ", m26126a);
                return null;
            }
            String m25366a = BrandSafetyUtils.m25366a((Object) weakReference.get());
            String m26125a = m26110a.m26125a();
            if (m26125a != null && m26125a.equals(f39750al)) {
                Logger.m26788d(f39754ap, "IS log message - video completed");
                CreativeInfoManager.m25899a(C5666h.f41167f, m25366a, true, "log-event");
            }
            if (m26125a != null && m26125a.equals(f39751am)) {
                Logger.m26788d(f39754ap, "IS log message - video started");
                CreativeInfoManager.m25899a(C5666h.f41167f, m25366a, false, "log-event");
            }
        }
        return null;
    }

    /* renamed from: i */
    private boolean m26124i(String str, String str2) {
        if (str.contains("data=eyJ")) {
            return false;
        }
        if (f39778bn.containsKey(str2)) {
            BrandSafetyUtils.AdType adType = f39778bn.get(str2);
            return adType == BrandSafetyUtils.AdType.BANNER || adType == BrandSafetyUtils.AdType.MREC;
        }
        Map<String, String> m26910a = C5669k.m26910a(str, false);
        Logger.m26788d(f39754ap, "is banner message, url: ", str, " map: ", m26910a);
        if (m26910a != null) {
            for (String str3 : m26910a.values()) {
                if (str3 != null && str3.equalsIgnoreCase("Banner")) {
                    Logger.m26788d(f39754ap, "is banner message, added webview address: ", str2, " to map");
                    f39778bn.put(str2, BrandSafetyUtils.AdType.BANNER);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m26115a(CreativeInfo creativeInfo, String str, String str2) {
        Logger.m26788d(f39754ap, "update CI Ad Format - product type: ", str, ", ad size: ", str2);
        if (creativeInfo == null) {
            Logger.m26788d(f39754ap, "update CI Ad Format - ci is null, cannot update ad format");
            return;
        }
        if ("Banner".equals(str)) {
            boolean equals = "MEDIUM_RECTANGLE".equals(str2);
            creativeInfo.m26332a(equals ? BrandSafetyEvent.AdFormatType.MREC : BrandSafetyEvent.AdFormatType.BANNER);
            creativeInfo.m26330a(equals ? BrandSafetyUtils.AdType.MREC : BrandSafetyUtils.AdType.BANNER);
            Logger.m26788d(f39754ap, "update CI Ad Format - setting to banner format, now ci ad format is: ", creativeInfo.m26309I(), " and type: ", creativeInfo.m26312K());
            return;
        }
        creativeInfo.m26332a("Interstitial".equals(str) ? BrandSafetyEvent.AdFormatType.INTER : BrandSafetyEvent.AdFormatType.REWARD);
        creativeInfo.m26330a(BrandSafetyUtils.AdType.INTERSTITIAL);
        Logger.m26788d(f39754ap, "update CI Ad Format - setting to fullscreen format, now ci ad format is: ", creativeInfo.m26309I(), " and type: ", creativeInfo.m26312K());
    }

    /* renamed from: b */
    private void m26119b(String str, WeakReference<WebView> weakReference) {
        if (!C5672n.m26976a((Reference<?>) weakReference) || TextUtils.isEmpty(str) || !str.contains("?")) {
            return;
        }
        String m26913b = C5669k.m26913b(str);
        Map<String, String> m26910a = C5669k.m26910a(str, false);
        Logger.m26788d(f39754ap, "extract auction id started with domain: ", m26913b, " map is: ", m26910a);
        if (m26910a != null) {
            String str2 = m26910a.get(m26910a.containsKey("sid") ? "sid" : "s");
            if (str2 != null) {
                Logger.m26788d(f39754ap, "extract auction id - found auction id: ", str2);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25773a(String str, String str2, WeakReference<WebView> weakReference) {
        String str3;
        CreativeInfo creativeInfo;
        String m25366a = C5672n.m26976a((Reference<?>) weakReference) ? BrandSafetyUtils.m25366a((Object) weakReference.get()) : null;
        boolean m26124i = m26124i(str, m25366a);
        BrandSafetyUtils.AdType m25668a = weakReference.get().getWidth() > 0 ? AbstractC5572b.m25668a(C5666h.f41167f, weakReference.get()) : null;
        if (m25668a != null) {
            f39778bn.put(m25366a, m25668a);
        }
        if (C5672n.m26976a((Reference<?>) weakReference)) {
            Logger.m26788d(f39754ap, "get ad id from resource - is banner: ", Boolean.valueOf(m26124i), " width: ", Integer.valueOf(weakReference.get().getWidth()), " height: ", Integer.valueOf(weakReference.get().getHeight()), " ad type: ", m25668a, " webview address: ", m25366a);
            if (m25668a == BrandSafetyUtils.AdType.BANNER || m25668a == BrandSafetyUtils.AdType.MREC) {
                m26119b(str, weakReference);
            }
            BannerFinder bannerFinder = SafeDK.getInstance() != null ? (BannerFinder) SafeDK.getInstance().m25114a(m25668a) : null;
            if ((m25668a != BrandSafetyUtils.AdType.BANNER && m25668a != BrandSafetyUtils.AdType.MREC) || (!m26124i && (bannerFinder == null || !bannerFinder.m25339m(m25366a)))) {
                str3 = m26112a(str, Arrays.asList(f39748aj, f39749ak), weakReference);
                if (str3 != null) {
                    Logger.m26788d(f39754ap, "get ad id from resource - found ad id by interstitial log message - ad id: ", str3);
                } else if (m25668a == BrandSafetyUtils.AdType.INTERSTITIAL && (str3 = m26108O(str)) != null) {
                    Logger.m26788d(f39754ap, "get ad id from resource - found ad id by interstitial URL resource - ad id: ", str3);
                }
            } else {
                str3 = m26108O(str);
            }
        } else {
            str3 = null;
        }
        if (str3 != null) {
            if (f39734aV.contains(str3) && this.f39688J.get(str3) != null && ((m25668a == BrandSafetyUtils.AdType.BANNER || m25668a == BrandSafetyUtils.AdType.MREC) && (creativeInfo = this.f39688J.get(str3)) != null)) {
                if (creativeInfo.m26386h() != null && creativeInfo.m26386h().contains("mraid")) {
                    creativeInfo.m26321T();
                }
                creativeInfo.m26330a(m25668a);
                creativeInfo.m26332a(BrandSafetyUtils.m25360a(m25668a));
                Logger.m26788d(f39754ap, "get ad id from resource - updated ad format: ", creativeInfo.m26309I(), " and type: ", creativeInfo.m26312K());
            }
            if (m25668a != null) {
                f39779bo.put(str3, m25668a);
            }
            if (str2 != null) {
                f39775bk.put(str3, str2);
            }
            Logger.m26788d(f39754ap, "get ad id from resource - added ad id: ", str3, " to adIdToSource map");
        } else {
            Logger.m26788d(f39754ap, "get ad id from resource - ad id is null");
        }
        if (str2 != null && C5672n.m26976a((Reference<?>) weakReference)) {
            f39774bj.put(str2, weakReference);
            Logger.m26788d(f39754ap, "get ad id from resource - webview is alive, adding source: ", str2);
        } else {
            Logger.m26788d(f39754ap, "get ad id from resource - webview is not alive or source is null, not adding to map, source=", str2);
        }
        if (str3 != null && f39734aV.remove(str3)) {
            Logger.m26787d(f39754ap, Logger.FeatureTag.CI_MATCHING, "get ad id from resource - found ad id - ", str3);
            return str3;
        }
        Logger.m26788d(f39754ap, "get ad id from resource - match not found for ", str3);
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    protected String mo26043a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public AdNetworkDiscovery.WebViewResourceMatchingMethod mo25805b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25804a(String str, String str2) {
        if (str == null || !str.equals(str2)) {
            return true;
        }
        Logger.m26788d(f39754ap, "screenshot validity failed for hash: ", str);
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public Set<String> mo25818c() {
        return new HashSet();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public List<String> mo25829e() {
        List<String> mo25829e = super.mo25829e();
        mo25829e.add(f39735aW);
        return mo25829e;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: n */
    public boolean mo25847n(String str) {
        if (str == null) {
            return false;
        }
        if (str.endsWith("/") || str.startsWith("/")) {
            for (String str2 : f39775bk.keySet()) {
                if (str2.startsWith(str) || str2.endsWith(str)) {
                    Logger.m26788d(f39754ap, "tryReverseMatching - extended ad id from: ", str, " to: ", str2);
                    str = str2;
                    break;
                }
            }
        }
        if (!f39775bk.containsKey(str)) {
            Logger.m26788d(f39754ap, "tryReverseMatching with ad id - ad id ", str, " is not in the adIdToSource keys: ", f39775bk.keySet());
            return false;
        }
        if (!this.f39688J.containsKey(str)) {
            Logger.m26788d(f39754ap, "tryReverseMatching with ad id - ad id ", str, " is not in the adIdToCI keys: ", this.f39688J.keySet());
            return false;
        }
        CreativeInfo creativeInfo = this.f39688J.get(str);
        BrandSafetyUtils.AdType adType = f39779bo.get(str);
        if (creativeInfo != null && (adType == BrandSafetyUtils.AdType.BANNER || adType == BrandSafetyUtils.AdType.MREC)) {
            creativeInfo.m26330a(f39779bo.get(str));
        }
        String str3 = f39775bk.get(str);
        synchronized (f39776bl) {
            f39776bl.put(str3, creativeInfo);
        }
        return m26097a(str3, C5666h.f41167f, f39774bj, f39776bl, AbstractC5606d.f39677t);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: o */
    public void mo25848o(String str) {
        String remove = f39775bk.remove(str);
        Logger.m26788d(f39754ap, "clean resources started with ad id: ", str, ", and source is: ", remove);
        if (remove != null) {
            f39774bj.remove(remove);
            synchronized (f39776bl) {
                f39776bl.remove(remove);
            }
        }
        f39779bo.remove(str);
        synchronized (this.f39688J) {
            this.f39688J.remove(str);
        }
        f39734aV.remove(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public CreativeInfo mo25806b(Object obj) {
        Logger.m26788d(f39754ap, "match ci started for ironsource banner: with object: ", obj);
        try {
            if (obj instanceof HashSet) {
                Iterator it = ((HashSet) obj).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof String) {
                        Logger.m26788d(f39754ap, "match ci resource is: ", next);
                        String m26108O = m26108O((String) next);
                        if (m26108O != null && this.f39688J.containsKey(m26108O)) {
                            if (f39774bj.containsKey(next)) {
                                WeakReference<WebView> weakReference = f39774bj.get(next);
                                if (C5672n.m26976a((Reference<?>) weakReference)) {
                                    Logger.m26788d(f39754ap, "match ci - added webview address: ", BrandSafetyUtils.m25366a((Object) weakReference.get()), " to webview to ad id map with ad id: ", m26108O);
                                }
                            }
                            Logger.m26787d(f39754ap, Logger.FeatureTag.CI_MATCHING, "match ci, resource: ", next, ", ad ID: ", m26108O);
                            return this.f39688J.get(m26108O);
                        }
                    }
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            Logger.m26788d(f39754ap, "error while matching info: ", th.getMessage());
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: i */
    public void mo26063i() {
        super.mo26063i();
        C5663e.m26853a(f39776bl, "IronSourceDiscovery:sourceToCI");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25785a(WebView webView, Object obj) {
        String m25366a = BrandSafetyUtils.m25366a((Object) webView);
        this.f39696R.put(BrandSafetyUtils.m25366a(obj), new WeakReference<>(webView));
        Logger.m26788d(f39754ap, "add webview to object on interface: ", m25366a, " object ", obj);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25792a(Object obj, String str) {
        if (str == null || !str.startsWith("{\"id\":") || !str.contains("openUrl")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("arguments")) {
                Logger.m26788d(f39754ap, "find webview from open url message - there is no arguments key for json: ", str);
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("arguments");
            if (!jSONObject2.has("url")) {
                Logger.m26788d(f39754ap, "find webview from open url message - there is no url key for json: ", str);
                return;
            }
            Logger.m26788d(f39754ap, "find webview from open url message started with json: ", jSONObject);
            if (jSONObject2.has("type") && jSONObject2.getString("type").equals("openUrl")) {
                String m26926g = C5669k.m26926g(jSONObject2.getString("url"));
                Logger.m26788d(f39754ap, "find webview from open url message - redirect message: ", str, ", url: ", m26926g);
                WebView K = m26084K(BrandSafetyUtils.m25366a(obj));
                Logger.m26788d(f39754ap, "find webview from open url message - webview address: ", BrandSafetyUtils.m25366a((Object) K), " object: ", obj, " ad type: ", AbstractC5572b.m25668a(C5666h.f41167f, K), " ad view id: ", jSONObject.optString("adViewId"));
                BrandSafetyUtils.onMraidOpen(C5666h.f41167f, null, m26926g, K, "mraid.open");
                return;
            }
            Object[] objArr = new Object[2];
            objArr[0] = "find webview from open url message - there is no type or it's not equal to openUrl: ";
            objArr[1] = jSONObject2.has("type") ? jSONObject2.getString("type") : null;
            Logger.m26788d(f39754ap, objArr);
        } catch (Throwable th) {
            Logger.m26788d(f39754ap, "find webview from open url message - exception occurred: ", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public void mo25831e(String str) {
        try {
            if (str.startsWith("{\"adMarkup\"") && m26120b(str.hashCode())) {
                CreativeInfoManager.m25894a(this.f39699U, "@!1:ad_fetch@!", m26106C(str), (Map<String, List<String>>) null);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39754ap, "Exception in json object detected", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: w */
    public String mo25856w(String str) {
        try {
        } catch (Throwable th) {
            Logger.m26788d(f39754ap, "Exception occurred - ", th.getMessage(), th);
        }
        if (str.contains("loadInterstitial?parameters=")) {
            String m26906a = C5669k.m26906a(str, "\"instanceId\":\"", "\"");
            String m26906a2 = C5669k.m26906a(str, "%22crid%22%3A%22", "%22");
            String m26906a3 = C5669k.m26906a(str, "auction%22%3A%7B%22id%22%3A%22", "%22%7D%2C%22");
            String m26906a4 = C5669k.m26906a(str, "requestID%22%3A%22", "%22");
            String m26111a = m26111a(m26906a4, m26906a3, m26906a2);
            Logger.m26788d(f39754ap, "evaluate JS - load interstitial - instance id: ", m26906a, ", creative id: ", m26906a2, ", auction id: ", m26906a3, ", request id: ", m26906a4, ", ad id: ", m26111a);
            if (m26906a != null && m26906a2 != null && (m26906a3 != null || m26906a4 != null)) {
                if (f39780bp.containsKey(m26906a)) {
                    Logger.m26788d(f39754ap, "evaluate JS - load interstitial - found instance Id that already exists in map: ", m26906a);
                }
                f39780bp.put(m26906a, m26111a);
            }
            return null;
        }
        if (str.contains("showInterstitial?parameters=")) {
            String m26906a5 = C5669k.m26906a(str, "\"instanceId\":\"", "\"");
            if (m26906a5 != null && f39780bp.containsKey(m26906a5)) {
                String remove = f39780bp.remove(m26906a5);
                Logger.m26788d(f39754ap, "evaluate JS - show interstitial - found ad id: ", remove);
                return remove;
            }
            Logger.m26788d(f39754ap, "evaluate JS - show interstitial - did not find ad id, for instance: ", m26906a5, " keys are: ", f39780bp.keySet());
        }
        return null;
    }
}
