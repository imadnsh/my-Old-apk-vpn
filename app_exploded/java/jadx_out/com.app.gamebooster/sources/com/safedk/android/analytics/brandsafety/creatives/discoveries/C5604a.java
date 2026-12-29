package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.adjust.sdk.Constants;
import com.ironsource.C5126m4;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5618e;
import com.safedk.android.analytics.brandsafety.C5622i;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.InterfaceC5571a;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.C5612e;
import com.safedk.android.analytics.brandsafety.creatives.C5615h;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5604a extends AbstractC5606d {

    /* renamed from: V */
    private static final String f39461V = "pubid";

    /* renamed from: W */
    private static final String f39462W = "http";

    /* renamed from: X */
    private static final String f39463X = "intent";

    /* renamed from: Y */
    private static final String f39464Y = "market";

    /* renamed from: Z */
    private static final String f39465Z = "AdGroup+Creative+ID+0";

    /* renamed from: aA */
    private static final String f39466aA = "call_to_action";

    /* renamed from: aB */
    private static final String f39467aB = "rating";

    /* renamed from: aC */
    private static final String f39468aC = "type";

    /* renamed from: aD */
    private static final String f39469aD = "advertiser";

    /* renamed from: aE */
    private static final String f39470aE = "video";

    /* renamed from: aF */
    private static final String f39471aF = "vast_xml";

    /* renamed from: aG */
    private static final String f39472aG = "title:";

    /* renamed from: aH */
    private static final String f39473aH = "mainImg:";

    /* renamed from: aI */
    private static final String f39474aI = "icon:";

    /* renamed from: aJ */
    private static final String f39475aJ = "body:";

    /* renamed from: aK */
    private static final String f39476aK = "cta:";

    /* renamed from: aL */
    private static final String f39477aL = "star:";

    /* renamed from: aM */
    private static final String f39478aM = "advertiser:";

    /* renamed from: aN */
    private static final String f39479aN = "tpc.googlesyndication.com/gpa_images/simgad/";

    /* renamed from: aO */
    private static final int f39480aO = 3;

    /* renamed from: ac */
    private static final String f39487ac = "AppID";

    /* renamed from: ad */
    private static final String f39488ad = "java.util.LinkedHashMap";

    /* renamed from: ae */
    private static final String f39489ae = "ignore_this_destination";

    /* renamed from: af */
    private static final String f39490af = "question";

    /* renamed from: ag */
    private static final String f39491ag = "longform_questions";

    /* renamed from: ah */
    private static final String f39492ah = "com.google.android.gms.ads.admanager.AdManagerAdView";

    /* renamed from: ai */
    private static final String f39493ai = "com.google.android.gms.ads.internal.overlay.g";

    /* renamed from: aj */
    private static final String f39494aj = "com.google.android.gms.ads.nativead.NativeAdView";

    /* renamed from: ak */
    private static final String f39495ak = "\\{background-image:url\\(([^)]+?)\\)";

    /* renamed from: al */
    private static final String f39496al = "ad_json";

    /* renamed from: am */
    private static final String f39497am = "ads";

    /* renamed from: an */
    private static final String f39498an = "app_id";

    /* renamed from: ao */
    private static final String f39499ao = "headline";

    /* renamed from: ap */
    private static final String f39500ap = "image";

    /* renamed from: aq */
    private static final String f39501aq = "images";

    /* renamed from: ar */
    private static final String f39502ar = "thumbnails";

    /* renamed from: as */
    private static final String f39503as = "secondary_image";

    /* renamed from: at */
    private static final String f39504at = "app_icon";

    /* renamed from: au */
    private static final String f39505au = "tracking_urls_and_actions";

    /* renamed from: av */
    private static final String f39506av = "click_actions";

    /* renamed from: aw */
    private static final String f39507aw = "impression_tracking_urls";

    /* renamed from: ax */
    private static final String f39508ax = "url";

    /* renamed from: ay */
    private static final String f39509ay = "u2_final_url";

    /* renamed from: az */
    private static final String f39510az = "body";

    /* renamed from: b */
    public static final String f39511b = "appIcon:";

    /* renamed from: c */
    public static final String f39512c = "shortAppName:";

    /* renamed from: d */
    public static final String f39513d = "headline:";

    /* renamed from: e */
    public static final String f39514e = "description:";

    /* renamed from: f */
    public static final String f39515f = "image:";

    /* renamed from: g */
    public static final String f39516g = "ytId:";

    /* renamed from: h */
    public static final String f39517h = "/store";

    /* renamed from: i */
    public static final String f39518i = "/store/type2";

    /* renamed from: j */
    public static final String f39519j = "/brand";

    /* renamed from: k */
    public static final String f39520k = "destinationUrl";

    /* renamed from: l */
    private static final String f39521l = "AdMobDiscovery";

    /* renamed from: m */
    private static final String f39522m = "com.google.android.gms";

    /* renamed from: n */
    private static final String f39523n = "org.json.JSONObject";

    /* renamed from: o */
    private static final String f39524o = "ad_html";

    /* renamed from: p */
    private static final String f39525p = "clickUrl";

    /* renamed from: q */
    private static final String f39526q = "creativeId";

    /* renamed from: aa */
    private static final String f39485aa = "Backend+Query+ID";

    /* renamed from: ab */
    private static final String f39486ab = f39485aa.replace("+", "%2B");

    /* renamed from: aP */
    private static final HashSet<String> f39481aP = new HashSet<>(Arrays.asList("titleClk", "bodyClk", "ochBody", "ochTitle", "ochUrl", "urlClk"));

    /* renamed from: aQ */
    private static final HashSet<String> f39482aQ = new HashSet<>(Arrays.asList("btnClk", "ochButton"));

    /* renamed from: aR */
    private static final HashSet<String> f39483aR = new HashSet<>(Arrays.asList("imageClk", "ochImage", "ochAppIcon"));

    /* renamed from: aS */
    private static final String[] f39484aS = {"var url = 'https://googleads.g.doubleclick.net/dbm/ad?dbm_c=", "<div class=\"GoogleActiveViewInnerContainer\"", "src=\"https://googleads.g.doubleclick.net/xbbe/pixel?d", "googleInitIc(document.body"};

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.a$a */
    private class a {

        /* renamed from: a */
        public String f39530a;

        /* renamed from: b */
        public String f39531b;

        /* renamed from: c */
        public boolean f39532c;

        /* renamed from: d */
        public boolean f39533d = true;

        a(String str, String str2, boolean z) {
            this.f39530a = str;
            this.f39531b = str2;
            this.f39532c = z;
        }

        public String toString() {
            return "resource: " + this.f39531b + ", element prefix: " + this.f39530a + ", should report as element= " + this.f39533d;
        }
    }

    public C5604a() {
        super(C5666h.f41169h, f39521l);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_SCAN_OBJECT_USING_REFLECTION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.APP_OPEN_IMPRESSION_TRACKING_ENABLED, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_SCAN_INTERSTITIAL_VIEW_HIERARCHY_FOR_CI, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_INJECT_JS_TO_WEBVIEWS_FOR_TEXT_EXTRACTION, false);
        this.f39684E.m25997b(AdNetworkConfiguration.WEBVIEW_REPLACE_ON_AD_DISPLAY_FAIL, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.PRINT_WEB_VIEW_CONTENTS_ON_HTML_LOAD, false);
    }

    /* renamed from: a */
    private long m26023a(View view, List<Object> list, List<String> list2) {
        long currentTimeMillis = System.currentTimeMillis();
        m26031a(view, new ArrayList(), list, new HashSet(), list2);
        long currentTimeMillis2 = System.currentTimeMillis();
        Logger.printFullVerboseLog(f39521l, "generate info, travel time ", Long.valueOf(currentTimeMillis2 - currentTimeMillis));
        return currentTimeMillis2;
    }

    /* renamed from: a */
    private int m26022a(List<Object> list) {
        Iterator<Object> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Iterator<String> keys = ((JSONObject) it.next()).keys();
            while (keys.hasNext()) {
                if (keys.next().equals(f39525p)) {
                    i++;
                }
            }
        }
        Logger.m26788d(f39521l, "generate info - clickUrlsCounter=", Integer.valueOf(i));
        return i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25783a(ViewGroup viewGroup, List<WeakReference<View>> list) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (BrandSafetyUtils.m25423g(childAt.getClass().getName())) {
                list.add(new WeakReference<>(childAt));
            }
            if (childAt instanceof ViewGroup) {
                mo25783a((ViewGroup) childAt, list);
            }
        }
    }

    /* renamed from: a */
    private void m26035a(List<List<a>> list, List<List<String>> list2, List<String> list3, List<String> list4, List<C5615h.a> list5, List<List<String>> list6, String str) {
        JSONArray jSONArray;
        ArrayList arrayList;
        C5615h.a m26042a;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        List<List<String>> list7 = list2;
        try {
            Logger.m26788d(f39521l, "handle ad json object - started");
            JSONArray jSONArray5 = new JSONObject(str).getJSONArray("ads");
            list3.clear();
            int i = 0;
            while (i < jSONArray5.length()) {
                JSONObject jSONObject = jSONArray5.getJSONObject(i);
                ArrayList arrayList2 = new ArrayList();
                list.add(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                list7.add(arrayList3);
                String optString = jSONObject.optString(f39498an);
                if (!TextUtils.isEmpty(optString)) {
                    list4.add(optString);
                }
                String optString2 = jSONObject.optString(f39499ao);
                if (!TextUtils.isEmpty(optString2)) {
                    jSONArray = jSONArray5;
                    arrayList2.add(new a("title:", optString2, true));
                } else {
                    jSONArray = jSONArray5;
                }
                Logger.m26788d(f39521l, "handle ad json object - title: ", optString2);
                JSONObject optJSONObject = jSONObject.optJSONObject("image");
                if (optJSONObject != null) {
                    String optString3 = optJSONObject.optString("url");
                    if (!TextUtils.isEmpty(optString3)) {
                        arrayList2.add(new a("mainImg:", optString3, false));
                    }
                    Logger.m26788d(f39521l, "handle ad json object - mainImg: ", optString3);
                }
                JSONArray optJSONArray = jSONObject.optJSONArray(f39501aq);
                if (optJSONArray != null) {
                    int i2 = 0;
                    while (i2 < optJSONArray.length()) {
                        String optString4 = optJSONArray.getJSONObject(i2).optString("url");
                        if (TextUtils.isEmpty(optString4)) {
                            jSONArray4 = optJSONArray;
                        } else {
                            jSONArray4 = optJSONArray;
                            a aVar = new a("mainImg:", optString4, false);
                            aVar.f39533d = false;
                            arrayList2.add(aVar);
                        }
                        i2++;
                        optJSONArray = jSONArray4;
                    }
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray(f39502ar);
                if (optJSONArray2 != null) {
                    int i3 = 0;
                    while (i3 < optJSONArray2.length()) {
                        String optString5 = optJSONArray2.getJSONObject(i3).optString("url");
                        if (TextUtils.isEmpty(optString5)) {
                            jSONArray3 = optJSONArray2;
                        } else {
                            jSONArray3 = optJSONArray2;
                            a aVar2 = new a("mainImg:", optString5, false);
                            aVar2.f39533d = false;
                            arrayList2.add(aVar2);
                        }
                        i3++;
                        optJSONArray2 = jSONArray3;
                    }
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject(f39503as);
                if (optJSONObject2 == null) {
                    optJSONObject2 = jSONObject.optJSONObject(f39504at);
                }
                if (optJSONObject2 != null) {
                    String optString6 = optJSONObject2.optString("url");
                    if (!TextUtils.isEmpty(optString6)) {
                        arrayList2.add(new a("icon:", optString6, false));
                    }
                    Logger.m26788d(f39521l, "handle ad json object - icon: ", optString6);
                }
                JSONObject optJSONObject3 = jSONObject.optJSONObject(f39505au);
                if (optJSONObject3 != null) {
                    JSONArray optJSONArray3 = optJSONObject3.optJSONArray(f39506av);
                    if (optJSONArray3 != null) {
                        int i4 = 0;
                        while (i4 < optJSONArray3.length()) {
                            JSONObject jSONObject2 = optJSONArray3.getJSONObject(i4);
                            if (jSONObject2 == null) {
                                jSONArray2 = optJSONArray3;
                            } else {
                                String optString7 = jSONObject2.optString(f39509ay);
                                if (TextUtils.isEmpty(optString7)) {
                                    optString7 = jSONObject2.optString("url");
                                }
                                jSONArray2 = optJSONArray3;
                                if (jSONObject2.optInt("type") == 1) {
                                    list3.add(0, optString7);
                                } else {
                                    list3.add(optString7);
                                }
                            }
                            i4++;
                            optJSONArray3 = jSONArray2;
                        }
                        Logger.m26788d(f39521l, "handle ad json object - clickUrlList: ", list3);
                    }
                    JSONArray optJSONArray4 = optJSONObject3.optJSONArray(f39507aw);
                    if (optJSONArray4 != null) {
                        for (int i5 = 0; i5 < optJSONArray4.length(); i5++) {
                            arrayList3.add(optJSONArray4.getString(i5));
                        }
                    }
                }
                String optString8 = jSONObject.optString("body");
                if (!TextUtils.isEmpty(optString8)) {
                    arrayList2.add(new a("body:", optString8, true));
                }
                Logger.m26788d(f39521l, "handle ad json object - body: ", optString8);
                String optString9 = jSONObject.optString(f39466aA);
                if (!TextUtils.isEmpty(optString9)) {
                    arrayList2.add(new a("cta:", optString9, true));
                }
                Logger.m26788d(f39521l, "handle ad json object - cta: ", optString9);
                String optString10 = jSONObject.optString(f39467aB);
                if (!TextUtils.isEmpty(optString10)) {
                    arrayList2.add(new a("star:", optString10, true));
                }
                Logger.m26788d(f39521l, "handle ad json object - star: ", optString10);
                String optString11 = jSONObject.optString("advertiser");
                if (!TextUtils.isEmpty(optString11)) {
                    arrayList2.add(new a("advertiser:", optString11, true));
                }
                Logger.m26788d(f39521l, "handle ad json object - advertiser: ", optString11);
                JSONObject optJSONObject4 = jSONObject.optJSONObject("video");
                if (optJSONObject4 != null) {
                    String optString12 = optJSONObject4.optString(f39471aF);
                    if (!TextUtils.isEmpty(optString12) && (m26042a = m26042a(optString12, (List<String>) (arrayList = new ArrayList()))) != null) {
                        list5.add(m26042a);
                        list6.add(arrayList);
                    }
                }
                i++;
                jSONArray5 = jSONArray;
                list7 = list2;
            }
            Logger.m26788d(f39521l, "handle ad json object - appPackageNameList: ", list4);
            Logger.m26788d(f39521l, "handle ad json object - clickUrlList: ", list3);
            Logger.m26788d(f39521l, "handle ad json object - nativeAdElementsLists: ", list);
            Logger.m26788d(f39521l, "handle ad json object - nativeBannerDspResourcesLists: ", list2);
            Logger.m26788d(f39521l, "handle ad json object - vastAdInfoList: ", list5);
            Logger.m26788d(f39521l, "handle ad json object - vastAdUrisList: ", list6);
        } catch (Exception e) {
            Logger.m26788d(f39521l, "handle ad json object - encountered exception: ", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02bc A[Catch: Throwable -> 0x0a24, TryCatch #5 {Throwable -> 0x0a24, blocks: (B:14:0x018c, B:15:0x01ae, B:17:0x01b4, B:20:0x01d4, B:22:0x0220, B:26:0x0245, B:241:0x0256, B:65:0x099b, B:67:0x09a3, B:247:0x0293, B:28:0x02bc, B:134:0x02e2, B:136:0x031e, B:137:0x034a, B:139:0x0350, B:141:0x0367, B:143:0x038b, B:145:0x0392, B:154:0x04b8, B:156:0x04c8, B:157:0x04d4, B:159:0x04ee, B:162:0x0504, B:163:0x0525, B:165:0x052b, B:167:0x0531, B:168:0x054a, B:170:0x0550, B:172:0x0564, B:174:0x056a, B:176:0x0593, B:178:0x05ad, B:180:0x05e1, B:182:0x05e7, B:184:0x05fd, B:186:0x0603, B:187:0x060c, B:189:0x0612, B:191:0x0628, B:193:0x062e, B:196:0x0634, B:199:0x064d, B:200:0x0665, B:202:0x0670, B:204:0x0678, B:211:0x03ee, B:213:0x0425, B:214:0x048a, B:216:0x049b, B:219:0x0434, B:221:0x043a, B:222:0x044f, B:224:0x0455, B:226:0x045d, B:231:0x046d, B:239:0x047c, B:30:0x06a9, B:129:0x06c5, B:131:0x06e5, B:32:0x0713, B:35:0x071b, B:37:0x0721, B:38:0x07bf, B:40:0x07cc, B:45:0x0833, B:48:0x083d, B:52:0x0892, B:54:0x08b0, B:57:0x08d6, B:73:0x08e0, B:74:0x07dd, B:76:0x07e5, B:77:0x07eb, B:80:0x07fb, B:82:0x0801, B:86:0x0810, B:94:0x07ee, B:97:0x073c, B:102:0x0755, B:99:0x0795, B:105:0x0900, B:109:0x0917, B:112:0x0922, B:117:0x096a, B:122:0x0974, B:249:0x022d, B:259:0x0a62, B:264:0x0a78, B:268:0x0a85, B:270:0x0a8b, B:272:0x0a99, B:274:0x0a9f, B:283:0x0afb, B:285:0x0b01, B:289:0x0b39, B:294:0x0b51, B:298:0x0b67, B:301:0x0b75, B:305:0x0b8e, B:484:0x0aaa), top: B:13:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x083d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0892 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v99, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v68, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.lang.Object[]] */
    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> mo25781a(java.lang.ref.WeakReference<android.view.View> r127, java.lang.String r128, com.safedk.android.analytics.brandsafety.BrandSafetyUtils.AdType r129) {
        /*
            Method dump skipped, instructions count: 4121
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5604a.mo25781a(java.lang.ref.WeakReference, java.lang.String, com.safedk.android.analytics.brandsafety.BrandSafetyUtils$AdType):java.util.List");
    }

    /* renamed from: e */
    private static void m26039e(CreativeInfo creativeInfo) {
        Pattern m26873a = C5665g.m26873a("encrypted-tbn\\d*\\.gstatic.com/shopping\\?q");
        Iterator<String> it = creativeInfo.m26406r().iterator();
        int i = 0;
        while (it.hasNext()) {
            String next = it.next();
            if (C5672n.m27003d(m26873a, next) || next.contains(f39479aN)) {
                i++;
                if (i >= 3) {
                    Logger.m26788d(f39521l, "generate info, shopping collage creative detected");
                    creativeInfo.m26298C();
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m26032a(String str, List<String> list, List<String> list2) {
        Matcher matcher = C5665g.m26873a("<meta([^>]+)\\sindex=\\\\?\\\"(\\d)\\\\?\\\"\\sname=\\\\?\\\"video_fields\\\\?\\\">").matcher(str);
        boolean z = false;
        while (matcher.find()) {
            m26033a(matcher.group(1), list, list2, Integer.parseInt(matcher.group(2)));
            z = true;
        }
        if (!z) {
            m26033a(str, list, list2, 0);
        }
    }

    /* renamed from: a */
    private static void m26033a(String str, List<String> list, List<String> list2, int i) {
        String m27005e = C5672n.m27005e(C5615h.m26255j(), str);
        if (m27005e != null) {
            Logger.printFullVerboseLog(f39521l, "extractVastBlock adding vastBlock : ", m27005e);
            list.add(i, m27005e);
        }
        Pattern m26873a = C5665g.m26873a("\\/VAST(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)(?:[^,]+,){6}(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([^\\\"]{11})(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)");
        Pattern m26873a2 = C5665g.m26873a("\\/VAST(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos).+ytimg[^\"]+?\\/([^\\\"\\\\/]{11})\\/[^\"]+(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)");
        String m27005e2 = C5672n.m27005e(m26873a, str);
        if (m27005e2 == null) {
            m27005e2 = C5672n.m27005e(m26873a2, str);
        }
        if (m27005e2 != null) {
            Logger.printFullVerboseLog(f39521l, "extractVastBlock adding youtubeVideoId : ", m27005e2);
            list2.add(i, m27005e2);
        }
    }

    /* renamed from: a */
    public static String m26024a(int i, String str, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        String str2;
        String str3;
        List<Integer> m26984b = C5672n.m26984b(C5665g.m26873a("<div[^>]+\\sendcard[\\s>][^>]*>"), str);
        if (!m26984b.isEmpty()) {
            str2 = f39517h;
            str3 = C5669k.m26905a(str.substring(m26984b.get(0).intValue()), 0);
        } else {
            str2 = f39518i;
            str3 = str;
        }
        Object[] objArr = new Object[2];
        objArr[0] = "end card div is null? ";
        objArr[1] = Boolean.valueOf(str3 == null);
        Logger.m26788d(f39521l, objArr);
        Pattern m26873a = C5665g.m26873a("<(?:canvas|svg)\\sclass=\\\\?\\\"(\\S+?)\\send-frame");
        if (str3 != null) {
            List<Integer> m26984b2 = C5672n.m26984b(C5665g.m26873a("<div[^>]+podding-card[^>]*>"), str3);
            Logger.m26788d(f39521l, "poddingCardDivOffsetList: ", m26984b2);
            if (m26984b2.size() >= i) {
                for (int i2 = 0; i2 < i; i2++) {
                    String m26905a = C5669k.m26905a(str3, m26984b2.get(i2).intValue());
                    list2.add(C5672n.m26960a(C5665g.m26873a("short-app-name[^>]+truncated[^>]+>\\s*<span[^>]+>([^<]+)"), m26905a, 1));
                    list3.add(C5672n.m26960a(C5665g.m26873a("headline[^>]+>\\s*<span[^>]+>([^<]+)"), m26905a, 1));
                    list4.add(C5672n.m26960a(C5665g.m26873a("description[^>]+>\\s*<span[^>]+>([^<]+)"), m26905a, 1));
                    list.add(C5672n.m26960a(C5665g.m26873a(C5672n.m26960a(C5665g.m26873a("<(?:canvas|svg)\\sclass=\\\\?\\\"(\\S+?)\\sendcard-app-icon"), m26905a, 1) + f39495ak), str, 1));
                    list5.add(C5672n.m26960a(C5665g.m26873a(C5672n.m26960a(m26873a, m26905a, 1) + f39495ak), str, 1));
                }
                return str2;
            }
        }
        List<String> m26985b = C5672n.m26985b(m26873a, str, 1);
        Logger.m26788d(f39521l, "imageUrlClassList: ", m26985b);
        if (m26985b.size() >= i) {
            for (int i3 = 0; i3 < i; i3++) {
                list5.add(C5672n.m26960a(C5665g.m26873a(m26985b.get(i3) + f39495ak), str, 1));
            }
            Logger.m26788d(f39521l, "extract Multi Ad Additional Elements - found brand downstream struct");
            return f39519j;
        }
        return "";
    }

    /* renamed from: a */
    private void m26034a(List<C5615h.a> list, List<String> list2, List<String> list3, StringBuilder sb) {
        for (int i = 0; i < list.size(); i++) {
            C5615h.a aVar = list.get(i);
            list3.add(i, aVar.m26261b());
            if (aVar.m26261b() != null) {
                sb.append("dv&");
            }
            if (aVar.m26258a() != null) {
                if (i >= list2.size()) {
                    list2.add(i, aVar.m26258a());
                } else {
                    list2.set(i, aVar.m26258a());
                }
                sb.append("dc&");
            }
            sb.append("&c=" + aVar.m26258a() + C5126m4.j.f36035c);
        }
    }

    /* renamed from: O */
    private String m26010O(String str) {
        String group;
        Matcher matcher = C5665g.m26873a("https://www\\.youtube\\.com/watch\\?v(\\\\x3d)(.*?)(\\\\x26)").matcher(str);
        if (matcher.find() && (group = matcher.group(2)) != null && group.length() <= 20) {
            return group;
        }
        return null;
    }

    /* renamed from: h */
    private static Pattern m26040h() {
        return C5665g.m26873a("<(?!script|head|link|meta)([a-zA-Z0-9]+)(?:\\s*[^>]*)>([^=\\/\\{]+?)<\\/\\1>");
    }

    /* renamed from: a */
    private String m26027a(String str, List<String> list, String str2, StringBuilder sb, BrandSafetyUtils.AdType adType) {
        String replaceAll = str.replaceAll("<script\\b[^>]*>[\\s\\S]*?<\\/script\\b[^>]*>", "");
        Logger.printFullVerboseLog(f39521l, "generate info, sanitized html is: ", replaceAll);
        Matcher matcher = m26040h().matcher(replaceAll);
        while (matcher.find()) {
            if (matcher.groupCount() > 1) {
                String replaceAll2 = matcher.group(2).replace("<br>", " ").replaceAll("<[^>]*>", "");
                if (!TextUtils.isEmpty(replaceAll2)) {
                    Logger.m26788d(f39521l, "generate info, found ad text: ", replaceAll2, ", decoded: ", C5669k.m26926g(replaceAll2));
                    list.add(C5669k.m26926g(replaceAll2));
                }
            }
            if (adType != BrandSafetyUtils.AdType.INTERSTITIAL) {
                if (C5672n.m27003d(C5612e.m26214e(), str)) {
                    str2 = "image";
                    sb.append("image");
                    sb.append(C5126m4.j.f36035c);
                } else {
                    str2 = "text";
                    sb.append("text");
                    sb.append(C5126m4.j.f36035c);
                }
            }
        }
        return str2;
    }

    /* renamed from: a */
    private String m26026a(String str, List<String> list, String str2, StringBuilder sb) {
        Matcher matcher = C5665g.m26873a("survey_payload[\\'\\\"]\\s*:\\s*[\\'\\\"](.*?)[\\'\\\"]").matcher(str);
        if (matcher.find()) {
            try {
                try {
                    JSONArray jSONArray = new JSONObject(C5669k.m26926g(matcher.group(1))).getJSONArray(f39491ag);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getJSONObject(i).getString(f39490af);
                        Logger.m26788d(f39521l, "generate info, found ad survey text: ", string);
                        list.add(string);
                    }
                } catch (Throwable th) {
                    Logger.m26788d(f39521l, "generate info, error parsing ad survey text: ", th.getMessage());
                }
                return CreativeInfo.f40190s;
            } finally {
                sb.append(CreativeInfo.f40190s);
                sb.append(C5126m4.j.f36035c);
            }
        }
        return str2;
    }

    /* renamed from: b */
    private void m26037b(String str, List<String> list) {
        String replaceAll;
        Matcher matcher = m26040h().matcher(str.replaceAll("<script\\b[^>]*>[\\s\\S]*?<\\/script\\b[^>]*>", ""));
        while (matcher.find()) {
            if (matcher.groupCount() > 1 && (replaceAll = matcher.group(2).replace("<br>", " ").replaceAll("<[^>]*>", "")) != null && replaceAll.length() > 0) {
                Logger.m26788d(f39521l, "generate info, found ad text: ", replaceAll, ", decoded: ", C5669k.m26926g(replaceAll));
                list.add(C5669k.m26926g(replaceAll));
            }
        }
    }

    /* renamed from: P */
    private boolean m26011P(String str) {
        Logger.m26788d(f39521l, "isMraidAd started");
        for (String str2 : f39484aS) {
            if (!str.contains(str2)) {
                return false;
            }
            Logger.m26788d(f39521l, "isMraidAd ad html contains the string ", str2);
        }
        Logger.m26788d(f39521l, "isMraidAd ad is an mraid ad");
        return true;
    }

    /* renamed from: b */
    private CreativeInfo m26036b(String str, CreativeInfo creativeInfo) {
        if (BrandSafetyUtils.AdType.NATIVE != creativeInfo.m26312K()) {
            Logger.m26788d(f39521l, "handle scar-admob-video/banner ad started, click string: ", str, ", CI: ", creativeInfo);
            InterfaceC5571a m25114a = SafeDK.getInstance().m25114a(creativeInfo.m26312K());
            if (m25114a.mo25333f("com.unity3d.ads")) {
                AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j("com.unity3d.ads");
                if (m25939j != null) {
                    CreativeInfo mo25769a = m25939j.mo25769a((Object) str);
                    if (mo25769a != null) {
                        Logger.printFullVerboseLog(f39521l, Logger.FeatureTag.CI_MATCHING, "handle scar-admob-video/banner ad, found origin SDK: ", mo25769a.m26318Q(), ", actual SDK: ", creativeInfo.m26318Q());
                        mo25769a.mo26331a(creativeInfo);
                        return mo25769a;
                    }
                    Logger.m26788d(f39521l, "handle scar-admob-video/banner ad - no CI matched, actual SDK: ", creativeInfo.m26318Q());
                } else {
                    Logger.m26788d(f39521l, "handle scar-admob-video/banner ad - no UnityAdsDiscovery found");
                }
            } else if (!m25114a.mo25333f(C5666h.f41169h)) {
                Logger.m26788d(f39521l, "handle scar-admob-video/banner ad - no ad info found for package name: ", C5666h.f41169h);
            }
        }
        return creativeInfo;
    }

    /* renamed from: Q */
    private String m26012Q(String str) {
        List<String> m26985b = C5672n.m26985b(C5665g.m26874a("publisher-app-icon\\s?\\{(.*?)background(-image)?:.*?url\\(\"\\s*(?<url>.*?)\"\\s*\\)(.*?)\\}", 34), str, 3);
        if (m26985b != null) {
            Iterator<String> it = m26985b.iterator();
            if (it.hasNext()) {
                String next = it.next();
                Logger.m26788d(f39521l, "findPublisherAppIconUrl match  : ", next);
                return next;
            }
            return null;
        }
        return null;
    }

    /* renamed from: h */
    public String m26046h(String str, String str2) {
        if (!str.contains(str2)) {
            return str;
        }
        Iterator<MatchResult> it = C5672n.m26996c(C5665g.m26873a("<div|class=(?:\\\"|')" + str2 + "(?:\\\"|')|</div>"), str).iterator();
        MatchResult matchResult = null;
        MatchResult matchResult2 = null;
        boolean z = false;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MatchResult next = it.next();
            if (z) {
                if (next.group().equals("<div")) {
                    i++;
                } else if (next.group().equals("</div>")) {
                    i--;
                }
                if (i == 0) {
                    matchResult = next;
                    break;
                }
            }
            if (next.group().contains(str2)) {
                i++;
                matchResult2 = next;
                z = true;
            }
        }
        if (matchResult2 != null && matchResult != null) {
            String substring = str.substring((matchResult2.start() - "<div".length()) - 1, matchResult.end());
            Logger.m26788d(f39521l, "find app icon url  remove element by className removing this matched string : ", substring);
            return str.replace(substring, "");
        }
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    protected List<CreativeInfo> mo26044a(String str, String str2, Map<String, List<String>> map, C5605c.a aVar, byte[] bArr) throws JSONException {
        Logger.printFullVerboseLog(f39521l, "generate info impl - started. url: ", str, ", maxParams: ", aVar, ", buffer: ", str2);
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    protected String mo26043a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: B */
    protected boolean mo26041B(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: b */
    protected boolean mo26045b(String str, Bundle bundle) {
        return false;
    }

    /* renamed from: a */
    public C5615h.a m26042a(String str, List<String> list) {
        C5615h.a aVar;
        char c = 1;
        Logger.m26788d(f39521l, "getVastInfoRecursive started");
        C5615h.a m26244a = C5615h.m26244a(str, true, C5666h.f41169h);
        if (m26244a == null) {
            return null;
        }
        try {
            String m26264c = m26244a.m26264c();
            String m26267d = m26244a.m26267d();
            List<String> m26275i = m26244a.m26275i();
            List<String> m26282p = m26244a.m26282p();
            List<String> m26281o = m26244a.m26281o();
            List<String> m26283q = m26244a.m26283q();
            List<String> m26284r = m26244a.m26284r();
            Logger.m26788d(f39521l, "get vast info - saved ad ID: ", m26264c, ", ad system: ", m26267d, " and impression urls: ", m26275i);
            Logger.printFullVerboseLog(f39521l, "get vast info - ", m26244a);
            while (m26244a != null) {
                if (m26244a.m26270e() == null) {
                    break;
                }
                Object[] objArr = new Object[2];
                objArr[0] = "get vast info - fetching vast ad uri: ";
                objArr[c] = m26244a.m26270e();
                Logger.m26788d(f39521l, objArr);
                list.add(m26244a.m26270e());
                try {
                    String M = m26085M(m26244a.m26270e());
                    Logger.printFullVerboseLog(f39521l, "get vast info -  ad tag uri content=", M);
                    if (!TextUtils.isEmpty(M)) {
                        aVar = C5615h.m26244a(M, true, C5666h.f41169h);
                        try {
                            Logger.printFullVerboseLog(f39521l, "get vast info recursive: ", aVar);
                            m26244a = aVar;
                            c = 1;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            Logger.m26788d(f39521l, "Exception in get vast info recursive : ", th2.getMessage(), th2);
                            return aVar;
                        }
                    } else {
                        Logger.m26788d(f39521l, "get vast info -  ad tag uri content is empty");
                        break;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    aVar = m26244a;
                    Throwable th22 = th;
                    Logger.m26788d(f39521l, "Exception in get vast info recursive : ", th22.getMessage(), th22);
                    return aVar;
                }
            }
            if (m26244a == null) {
                return m26244a;
            }
            if (m26244a.m26264c().equals(m26264c)) {
                m26244a.m26259a(m26264c);
                Logger.m26788d(f39521l, "get vast info - saved adId from outer vast: ", m26264c);
            }
            if (m26244a.m26267d().equals(m26267d)) {
                m26244a.m26262b(m26267d);
                Logger.m26788d(f39521l, "get vast info - saved adSystem from outer vast: ", m26267d);
            }
            if (m26275i != null) {
                m26244a.m26260a(m26275i);
                Logger.m26788d(f39521l, "get vast info - saved impressionUrls from outer vast: ", m26275i);
            }
            if (m26282p != null) {
                m26244a.m26266c(m26282p);
                Logger.m26788d(f39521l, "get vast info - saved videoTrackingEventUrls from outer vast: ", m26282p);
            }
            if (m26281o != null) {
                m26244a.m26263b(m26281o);
                Logger.m26788d(f39521l, "get vast info - saved videoCompletedUrls from outer vast: ", m26281o);
            }
            if (m26283q != null) {
                m26244a.m26269d(m26283q);
                Logger.m26788d(f39521l, "get vast info - saved clickTrackingUrls from outer vast: ", m26283q);
            }
            if (m26284r == null) {
                return m26244a;
            }
            m26244a.m26271e(m26284r);
            Logger.m26788d(f39521l, "get vast info - saved companionClickTrackingUrls from outer vast: ", m26284r);
            return m26244a;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    private String m26025a(String str, int i) {
        int indexOf = str.indexOf(61);
        if (indexOf != -1) {
            int indexOf2 = str.indexOf(38, indexOf);
            if (indexOf2 == -1) {
                indexOf2 = str.length();
            }
            String substring = str.substring(indexOf + 1, indexOf2);
            Logger.m26788d(f39521l, "extract click url index: ", Integer.valueOf(i), ", landing page package id: ", substring);
            if (!substring.equals(substring.toLowerCase())) {
                Logger.m26788d(f39521l, "extract click url - found package name which contains upper cases: ", substring);
            }
            return substring;
        }
        return null;
    }

    /* renamed from: R */
    private List<String> m26013R(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List<String> m26208a = C5612e.m26208a(C5665g.m26874a("Landing\\+Page\\+([0-9])=(.*?)&", 2), str, 1, 2, false);
            Logger.m26788d(f39521l, "extractClickUrls values : ", m26208a, ", rawValue = ", str);
            for (int i = 0; i < m26208a.size(); i += 2) {
                int parseInt = Integer.parseInt(m26208a.get(i));
                String decode = URLDecoder.decode(m26208a.get(i + 1), Constants.ENCODING);
                Logger.m26788d(f39521l, "extract click url index: ", Integer.valueOf(parseInt), ", landing page: ", decode);
                String lowerCase = decode.toLowerCase();
                if (!lowerCase.startsWith("http") && !lowerCase.startsWith(f39464Y)) {
                    if (lowerCase.startsWith(f39463X)) {
                        arrayList.add(parseInt, decode);
                        Logger.m26788d(f39521l, "extractClickUrls: adding intent link with landing page: ", decode);
                        String m26025a = m26025a(decode, parseInt);
                        if (m26025a != null) {
                            arrayList.add(parseInt, C5622i.m26488a(m26025a));
                        }
                    }
                }
                arrayList.add(parseInt, decode);
            }
        } catch (UnsupportedEncodingException e) {
            Logger.m26790e(f39521l, e.getMessage());
        }
        return arrayList;
    }

    /* renamed from: S */
    private List<String> m26014S(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Logger.printFullVerboseLog(f39521l, "extract destination click url started rawValue = ", str);
            List<String> m26209a = C5612e.m26209a(C5665g.m26874a("destinationUrl: (?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)", 2), str, 1, false);
            Logger.m26788d(f39521l, "extract destination click url values : ", m26209a, ", rawValue = ", str);
            Iterator<String> it = m26209a.iterator();
            while (it.hasNext()) {
                String m26904a = C5669k.m26904a(it.next());
                Logger.m26788d(f39521l, "extract destination click url destination url : ", m26904a);
                if (m26904a.startsWith("http") || m26904a.startsWith(f39464Y) || m26904a.startsWith(f39463X)) {
                    arrayList.add(m26904a);
                    Logger.m26788d(f39521l, "extract destination click url : adding destination url : ", m26904a);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f39521l, "Exception in extract destination click url : ", th.getMessage(), th);
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m26028a(String str, boolean z) {
        List<String> m26208a;
        ArrayList arrayList = new ArrayList();
        if (z) {
            m26208a = C5612e.m26208a(C5665g.m26874a("AdGroup\\+Creative\\+ID\\+([0-9])=(.*?)(?:(?:%24|\\\\+x24|$)|(?:%26|\\\\+x26|&)|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))", 2), str, 1, 2, false);
        } else {
            m26208a = C5612e.m26208a(C5665g.m26874a("(?<!AdGroup\\+)Creative\\+ID\\+([0-9])=(.*?)(?:(?:%24|\\\\+x24|$)|(?:%26|\\\\+x26|&)|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))", 2), str, 1, 2, false);
        }
        for (int i = 0; i < m26208a.size(); i += 2) {
            int parseInt = Integer.parseInt(m26208a.get(i));
            String str2 = m26208a.get(i + 1);
            if (!arrayList.contains(str2)) {
                arrayList.add(parseInt, str2);
            }
        }
        return arrayList;
    }

    /* renamed from: C */
    public static List<String> m26008C(String str) {
        return C5672n.m26985b(C5665g.m26874a("Creatives=(.*?)(?:(?:%24|\\\\+x24|$)|(?:%26|\\\\+x26|&)|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))", 2), str, 1);
    }

    /* renamed from: D */
    public static List<String> m26009D(String str) {
        ArrayList arrayList = new ArrayList();
        List<String> m26208a = C5612e.m26208a(C5665g.m26874a("Clickstring\\+([0-9])=(.*?)(?:(?:%24|\\\\+x24|$)|(?:%26|\\\\+x26|&)|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))", 2), str, 1, 2, false);
        for (int i = 0; i < m26208a.size(); i += 2) {
            int parseInt = Integer.parseInt(m26208a.get(i));
            String str2 = m26208a.get(i + 1);
            if (!arrayList.contains(str2)) {
                arrayList.add(parseInt, str2);
            }
        }
        return arrayList;
    }

    /* renamed from: T */
    private int m26015T(String str) {
        Matcher matcher = C5665g.m26874a("Creative\\+ID\\+([0-9])", 2).matcher(str);
        int i = -1;
        while (matcher.find()) {
            i = Math.max(Integer.parseInt(matcher.group(1)), i);
        }
        if (i >= 0) {
            return i + 1;
        }
        return m26008C(str).size();
    }

    /* renamed from: a */
    private void m26031a(Object obj, List<String> list, List<Object> list2, Set<Object> set, final List<String> list3) {
        char c;
        ConcurrentModificationException concurrentModificationException;
        if (obj == null || set.contains(obj)) {
            return;
        }
        set.add(obj);
        Class<?> cls = obj.getClass();
        ArrayList<Field> arrayList = new ArrayList();
        do {
            arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
            cls = cls.getSuperclass();
        } while (cls.getName().startsWith("com.google.android.gms"));
        for (Field field : arrayList) {
            field.setAccessible(true);
            try {
                try {
                    final Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        if (!field.getType().getName().equals("interface")) {
                            try {
                                if (!obj2.getClass().getName().startsWith("com.google.android.gms")) {
                                    if (field.getType().getName().equals(f39523n)) {
                                        list.add(field.getName());
                                        list2.add(obj2);
                                        list.remove(list.size() - 1);
                                    } else if (obj2.getClass().getName().startsWith(C5672n.f41225f)) {
                                        String str = (String) obj2;
                                        if (str.startsWith(f39465Z)) {
                                            list.add(field.getName());
                                            Logger.m26788d(f39521l, "found prefetch click url in path: ", list, ", object: ", obj2);
                                            try {
                                                list2.add(new JSONObject("{ \"clickUrl\" : \"" + str + "\" }"));
                                            } catch (JSONException e) {
                                            }
                                            list.remove(list.size() - 1);
                                        }
                                        if (str.startsWith(f39487ac)) {
                                            list.add(field.getName());
                                            Logger.m26788d(f39521l, "found prefetch creative id in path: ", list, ", object: ", obj2);
                                            try {
                                                list2.add(new JSONObject("{ \"creativeId\" : \"" + str + "\" }"));
                                            } catch (JSONException e2) {
                                            }
                                            list.remove(list.size() - 1);
                                        }
                                    } else if (field.getType().getName().equals(f39488ad)) {
                                        list.add(field.getName());
                                        try {
                                            m26030a(obj2, list3);
                                        } catch (ConcurrentModificationException e3) {
                                            Logger.m26788d(f39521l, "Couldn't access LinkedHashMap field : ", e3.getMessage());
                                            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.discoveries.a.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    try {
                                                        C5604a.this.m26030a(obj2, (List<String>) list3);
                                                    } catch (Throwable th) {
                                                        Logger.m26788d(C5604a.f39521l, "Couldn't access LinkedHashMap field (again!) : ", th.getMessage());
                                                    }
                                                }
                                            }, 5L);
                                        }
                                        list.remove(list.size() - 1);
                                    }
                                }
                            } catch (ConcurrentModificationException e4) {
                                concurrentModificationException = e4;
                                c = 2;
                                Object[] objArr = new Object[3];
                                objArr[0] = "Error in extract ad info : ";
                                objArr[1] = concurrentModificationException.getMessage();
                                objArr[c] = concurrentModificationException;
                                Logger.m26790e(f39521l, objArr);
                            }
                        }
                        list.add(field.getName());
                        c = 2;
                        try {
                            m26031a(obj2, list, list2, set, list3);
                            list.remove(list.size() - 1);
                        } catch (ConcurrentModificationException e5) {
                            e = e5;
                            concurrentModificationException = e;
                            Object[] objArr2 = new Object[3];
                            objArr2[0] = "Error in extract ad info : ";
                            objArr2[1] = concurrentModificationException.getMessage();
                            objArr2[c] = concurrentModificationException;
                            Logger.m26790e(f39521l, objArr2);
                        }
                    }
                } catch (ConcurrentModificationException e6) {
                    e = e6;
                    c = 2;
                }
            } catch (IllegalAccessException e7) {
                Logger.m26790e(f39521l, e7.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26030a(Object obj, List<String> list) {
        String m26016U;
        Logger.m26788d(f39521l, "extractHashMapFieldResourceURLs started");
        for (Map.Entry entry : ((LinkedHashMap) obj).entrySet()) {
            if (entry != null && entry.getValue() != null && (m26016U = m26016U(entry.getValue().toString())) != null) {
                Logger.m26788d(f39521l, "extractHashMapFieldResourceURLs resource url: ", m26016U);
                list.add(m26016U);
            }
        }
    }

    /* renamed from: U */
    private String m26016U(String str) {
        int i;
        int indexOf;
        int indexOf2 = str.indexOf(34);
        if (indexOf2 > -1 && (indexOf = str.indexOf(34, (i = indexOf2 + 1))) > -1) {
            return str.substring(i, indexOf);
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public Set<String> mo25818c() {
        return new HashSet();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public AdNetworkDiscovery.WebViewResourceMatchingMethod mo25805b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public boolean mo25833e(View view) {
        if (!super.mo25833e(view) && !view.getClass().getName().equals(f39493ai) && !view.getClass().getName().equals(f39494aj)) {
            return false;
        }
        Logger.m26788d(f39521l, "is ad view: ", view.getClass().getName(), " is an instance of ", view.getClass().getName());
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public long mo25766a(CreativeInfo creativeInfo) {
        if (creativeInfo != null && creativeInfo.m26312K() == BrandSafetyUtils.AdType.INTERSTITIAL && creativeInfo.m26386h() != null && creativeInfo.m26386h().contains(CreativeInfo.f40147T)) {
            return SafeDK.getInstance().m25092D() / 2;
        }
        return super.mo25766a(creativeInfo);
    }

    /* renamed from: V */
    private String m26017V(String str) {
        Matcher matcher = C5665g.m26873a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)a .*?href(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)").matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: W */
    private List<String[]> m26018W(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = C5665g.m26874a("(<a[^>]*data-asoch-targets=['\"](ad[^'\"]+)['\"][^>]*>(.*?)</a>)", 32).matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group2 != null && group2.contains(",")) {
                group2 = group2.substring(group2.indexOf(44) + 1);
            }
            arrayList.add(new String[]{group2, matcher.group(3).replaceAll("<br\\s*/?>", " ").trim().replaceAll("<[^>]+>", "").trim(), group});
        }
        return arrayList;
    }

    /* renamed from: X */
    private boolean m26019X(String str) {
        Matcher matcher = C5665g.m26874a("<([a-zA-Z]+)(?:\\s+[^>]*)?\\sstyle\\s*=\\s*\"(?=.*(background-image\\s*:\\s*url\\([^\\)]+\\)\\s*;?)).*?\"[^>]*>", 32).matcher(str);
        while (matcher.find()) {
            if (C5665g.m26874a("(background-size\\s*:\\s*(cover|contain)\\s*;?)", 32).matcher(matcher.group()).find()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Y */
    private boolean m26020Y(String str) {
        return C5665g.m26873a("background\\s*:\\s*[a-z]+-gradient\\([^\\)]+\\)\\s*;?").matcher(str).find();
    }

    /* renamed from: Z */
    private boolean m26021Z(String str) {
        Matcher matcher = C5665g.m26874a("<svg[^>]*viewBox=['\"]\\s*\\d+\\s*\\d+\\s*(\\d+)\\s*(\\d+)\\s*['\"][^>]*>", 32).matcher(str);
        while (matcher.find()) {
            if (matcher.groupCount() >= 2) {
                try {
                    int parseInt = Integer.parseInt(matcher.group(1));
                    if (parseInt != Integer.parseInt(matcher.group(2)) || parseInt < 400) {
                        Logger.m26788d(f39521l, "Non-square or small square <svg> found:");
                        Logger.m26788d(f39521l, matcher.group(0));
                        return true;
                    }
                } catch (Throwable th) {
                    Logger.m26788d(f39521l, "exception when parsing integers from svg: ", th);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e4 A[Catch: Throwable -> 0x010f, TryCatch #0 {Throwable -> 0x010f, blocks: (B:3:0x0005, B:5:0x001a, B:6:0x0021, B:7:0x0049, B:9:0x0050, B:11:0x0065, B:12:0x0076, B:14:0x007f, B:16:0x008d, B:20:0x00ac, B:22:0x00b2, B:23:0x00bb, B:25:0x00e4, B:27:0x00ed, B:29:0x00f6, B:30:0x00fd), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ed A[Catch: Throwable -> 0x010f, TryCatch #0 {Throwable -> 0x010f, blocks: (B:3:0x0005, B:5:0x001a, B:6:0x0021, B:7:0x0049, B:9:0x0050, B:11:0x0065, B:12:0x0076, B:14:0x007f, B:16:0x008d, B:20:0x00ac, B:22:0x00b2, B:23:0x00bb, B:25:0x00e4, B:27:0x00ed, B:29:0x00f6, B:30:0x00fd), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f6 A[Catch: Throwable -> 0x010f, TryCatch #0 {Throwable -> 0x010f, blocks: (B:3:0x0005, B:5:0x001a, B:6:0x0021, B:7:0x0049, B:9:0x0050, B:11:0x0065, B:12:0x0076, B:14:0x007f, B:16:0x008d, B:20:0x00ac, B:22:0x00b2, B:23:0x00bb, B:25:0x00e4, B:27:0x00ed, B:29:0x00f6, B:30:0x00fd), top: B:2:0x0005 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m26038c(java.lang.String r18, com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo r19) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5604a.m26038c(java.lang.String, com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo):void");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25799a(C5618e c5618e, List<String> list, String str) {
        int lastIndexOf;
        List<String> x = c5618e.m25762x();
        String m25436o = BrandSafetyUtils.m25436o(str);
        if (x == null || x.isEmpty() || list == null || list.isEmpty() || list.size() <= (lastIndexOf = x.lastIndexOf(m25436o))) {
            return false;
        }
        for (int i = 0; i <= lastIndexOf; i++) {
            if (!x.get(i).equals(list.get(i))) {
                return false;
            }
        }
        for (int i2 = lastIndexOf + 2; i2 < x.size() && i2 < list.size(); i2++) {
            if (x.get(i2).equals(list.get(i2))) {
                return false;
            }
        }
        Logger.m26788d(f39521l, "detected view hierarchy change, stop taking screenshots and collecting resources");
        c5618e.m25726a(C5626m.f40437G, new C5626m.a[0]);
        c5618e.m25734b(true);
        if (c5618e.m25748j() != null) {
            c5618e.m25748j().m26344a(true);
        }
        return true;
    }
}
