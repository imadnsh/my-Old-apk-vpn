package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C4939cd;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.AbstractC5572b;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5573c;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.C5628o;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.MintegralCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5662d;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.vungle.ads.internal.task.C6282f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5609l {

    /* renamed from: A */
    private static final String f39802A = "ext_data";

    /* renamed from: B */
    private static final String f39803B = "par_dspid";

    /* renamed from: C */
    private static final String f39804C = "slot_id";

    /* renamed from: D */
    private static final String f39805D = "{";

    /* renamed from: E */
    private static final String f39806E = "}";

    /* renamed from: F */
    private static final String f39807F = "ad_type";

    /* renamed from: G */
    private static final String f39808G = "execute_c_config";

    /* renamed from: H */
    private static final String f39809H = "execute_e_config";

    /* renamed from: I */
    private static final String f39810I = "e_output";

    /* renamed from: J */
    private static final String f39811J = "loadArray";

    /* renamed from: K */
    private static final String f39812K = "other";

    /* renamed from: L */
    private static final String f39813L = "lrid";

    /* renamed from: M */
    private static final String f39814M = "l_cfg";

    /* renamed from: N */
    private static final String f39815N = "creative_info";

    /* renamed from: O */
    private static final String f39816O = "creative_id";

    /* renamed from: P */
    private static final String f39817P = "c_cfg";

    /* renamed from: Q */
    private static final String f39818Q = "clickThrough";

    /* renamed from: R */
    private static final String f39819R = "c_t";

    /* renamed from: S */
    private static final String f39820S = "tracking";

    /* renamed from: T */
    private static final String f39821T = "i_tracking";

    /* renamed from: U */
    private static final String f39822U = "imp_url";

    /* renamed from: V */
    private static final String f39823V = "e_tracking";

    /* renamed from: W */
    private static final String f39824W = "impression_links";

    /* renamed from: X */
    private static final int f39825X = -1;

    /* renamed from: Y */
    private static final String f39826Y = "mof_template_url";

    /* renamed from: a */
    public static final String f39828a = "status";

    /* renamed from: aA */
    private static final String f39829aA = "icon_url";

    /* renamed from: aB */
    private static final String f39830aB = "desc";

    /* renamed from: aC */
    private static final String f39831aC = "ctatext";

    /* renamed from: ab */
    private static final String f39834ab = "choose_from_two";

    /* renamed from: ac */
    private static final String f39835ac = "multi_ad_mintegral_dsp";

    /* renamed from: ad */
    private static final String f39836ad = "rks";

    /* renamed from: ae */
    private static final String f39837ae = "a";

    /* renamed from: af */
    private static final String f39838af = "b";

    /* renamed from: ag */
    private static final String f39839ag = "c";

    /* renamed from: ah */
    private static final String f39840ah = "aks";

    /* renamed from: ai */
    private static final String f39841ai = "k";

    /* renamed from: aj */
    private static final String f39842aj = "q";

    /* renamed from: ak */
    private static final String f39843ak = "r";

    /* renamed from: al */
    private static final String f39844al = "al";

    /* renamed from: am */
    private static final String f39845am = "csp";

    /* renamed from: an */
    private static final String f39846an = "mp";

    /* renamed from: ao */
    private static final String f39847ao = "drp";

    /* renamed from: ap */
    private static final String f39848ap = "ap";

    /* renamed from: aq */
    private static final String f39849aq = "srp";

    /* renamed from: ar */
    private static final String f39850ar = "sdkId";

    /* renamed from: as */
    private static final String f39851as = "webviewAddress";

    /* renamed from: at */
    private static final String f39852at = "direction";

    /* renamed from: au */
    private static final String f39853au = "recommendation-images";

    /* renamed from: av */
    private static final String f39854av = "recommendations";

    /* renamed from: aw */
    private static final String f39855aw = "url";

    /* renamed from: ax */
    private static final String f39856ax = "responseText";

    /* renamed from: ay */
    private static final String f39857ay = "image_url";

    /* renamed from: az */
    private static final String f39858az = "title";

    /* renamed from: b */
    public static final int f39859b = 1;

    /* renamed from: c */
    public static final String f39860c = "data";

    /* renamed from: d */
    public static final String f39861d = "ads";

    /* renamed from: e */
    public static final int f39862e = 287;

    /* renamed from: f */
    public static final int f39863f = 94;

    /* renamed from: g */
    public static final int f39864g = 296;

    /* renamed from: h */
    public static final int f39865h = 42;

    /* renamed from: i */
    public static final int f39866i = 295;

    /* renamed from: n */
    private static final String f39871n = "MintegralDiscoveryHelper";

    /* renamed from: o */
    private static final String f39872o = "id";

    /* renamed from: p */
    private static final String f39873p = "video_url";

    /* renamed from: q */
    private static final String f39874q = "image_url";

    /* renamed from: r */
    private static final String f39875r = "end_screen_url";

    /* renamed from: s */
    private static final String f39876s = "unit_id";

    /* renamed from: t */
    private static final String f39877t = "package_name";

    /* renamed from: u */
    private static final String f39878u = "click_url";

    /* renamed from: v */
    private static final String f39879v = "cam_html";

    /* renamed from: w */
    private static final String f39880w = "ad_tracking";

    /* renamed from: x */
    private static final String f39881x = "impression";

    /* renamed from: y */
    private static final String f39882y = "impression_url";

    /* renamed from: z */
    private static final String f39883z = "adv_id";

    /* renamed from: Z */
    private static final String[] f39827Z = {"mbridge_same_choice_one_layout", "bigTplChoseFromTwo"};

    /* renamed from: aa */
    private static final String[] f39833aa = {"mbridge_order_layout_list", "big-template-501"};

    /* renamed from: j */
    public static final String f39867j = ".rayjump.com/openapi/moreoffer";

    /* renamed from: k */
    public static final String f39868k = "mtgglobals.com/openapi/moreoffer";

    /* renamed from: l */
    public static final String f39869l = ".rayjump.com//openapi/moreoffer";

    /* renamed from: m */
    public static final List<String> f39870m = Arrays.asList(f39867j, f39868k, f39869l);

    /* renamed from: aD */
    private static final Map<String, String> f39832aD = new HashMap();

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.l$b */
    public static class b {

        /* renamed from: a */
        public String f39893a;

        /* renamed from: b */
        public HashSet<String> f39894b = new HashSet<>();
    }

    static {
        f39832aD.put("+", "X");
        f39832aD.put("/", "u");
        f39832aD.put("0", "i");
        f39832aD.put("1", "6");
        f39832aD.put(CommonGetHeaderBiddingToken.HB_TOKEN_VERSION, "1");
        f39832aD.put("3", f39841ai);
        f39832aD.put("4", "e");
        f39832aD.put("5", "V");
        f39832aD.put("6", C6282f.f42590e);
        f39832aD.put(C4939cd.f34759e, RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        f39832aD.put("8", "r");
        f39832aD.put("9", "4");
        f39832aD.put("A", "z");
        f39832aD.put("B", "y");
        f39832aD.put("C", "/");
        f39832aD.put("D", "Y");
        f39832aD.put("E", "o");
        f39832aD.put("F", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
        f39832aD.put(RequestConfiguration.MAX_AD_CONTENT_RATING_G, "O");
        f39832aD.put("H", "Z");
        f39832aD.put("I", "8");
        f39832aD.put("J", "d");
        f39832aD.put("K", "9");
        f39832aD.put("L", f39837ae);
        f39832aD.put("M", "w");
        f39832aD.put("N", "Q");
        f39832aD.put("O", C4939cd.f34759e);
        f39832aD.put("P", "5");
        f39832aD.put("Q", "l");
        f39832aD.put("R", "I");
        f39832aD.put("S", "B");
        f39832aD.put(RequestConfiguration.MAX_AD_CONTENT_RATING_T, "0");
        f39832aD.put("U", "j");
        f39832aD.put("V", "U");
        f39832aD.put("W", "L");
        f39832aD.put("X", "v");
        f39832aD.put("Y", "b");
        f39832aD.put("Z", "S");
        f39832aD.put(f39837ae, "D");
        f39832aD.put("b", "3");
        f39832aD.put(f39839ag, "F");
        f39832aD.put("d", "H");
        f39832aD.put("e", "x");
        f39832aD.put(C6282f.f42590e, "N");
        f39832aD.put("g", "n");
        f39832aD.put("h", f39839ag);
        f39832aD.put("i", "M");
        f39832aD.put("j", "E");
        f39832aD.put(f39841ai, "W");
        f39832aD.put("l", "g");
        f39832aD.put("m", "+");
        f39832aD.put("n", RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        f39832aD.put("o", "C");
        f39832aD.put("p", "K");
        f39832aD.put(f39842aj, f39842aj);
        f39832aD.put("r", "m");
        f39832aD.put("s", "s");
        f39832aD.put("t", "h");
        f39832aD.put("u", "p");
        f39832aD.put("v", "A");
        f39832aD.put("w", "t");
        f39832aD.put("x", "R");
        f39832aD.put("y", "P");
        f39832aD.put("z", "J");
        f39832aD.put("=", "=");
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.l$a */
    public static class a {

        /* renamed from: a */
        public String f39884a;

        /* renamed from: b */
        public String f39885b;

        /* renamed from: c */
        public String f39886c;

        /* renamed from: d */
        public String f39887d;

        /* renamed from: e */
        public String f39888e;

        /* renamed from: f */
        public String f39889f;

        /* renamed from: g */
        public String f39890g;

        /* renamed from: h */
        public String f39891h;

        /* renamed from: i */
        public String f39892i;

        public String toString() {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            StringBuilder sb = new StringBuilder();
            if (this.f39884a != null) {
                str = this.f39884a + " ";
            } else {
                str = "";
            }
            sb.append(str);
            if (this.f39885b != null) {
                str2 = this.f39885b + " ";
            } else {
                str2 = "";
            }
            sb.append(str2);
            if (this.f39886c != null) {
                str3 = this.f39886c + " ";
            } else {
                str3 = "";
            }
            sb.append(str3);
            if (this.f39887d != null) {
                str4 = this.f39887d + " ";
            } else {
                str4 = "";
            }
            sb.append(str4);
            if (this.f39888e != null) {
                str5 = this.f39888e + " ";
            } else {
                str5 = "";
            }
            sb.append(str5);
            if (this.f39889f != null) {
                str6 = this.f39889f + " ";
            } else {
                str6 = "";
            }
            sb.append(str6);
            if (this.f39890g != null) {
                str7 = this.f39890g + " ";
            } else {
                str7 = "";
            }
            sb.append(str7);
            if (this.f39891h != null) {
                str8 = this.f39891h + " ";
            } else {
                str8 = "";
            }
            sb.append(str8);
            if (this.f39892i != null) {
                str9 = this.f39892i + " ";
            } else {
                str9 = "";
            }
            sb.append(str9);
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static void m26143a(String str, String str2, String str3) {
        if (!str.equals(C5666h.f41176o) && m26155b(str3)) {
            Logger.m26788d(f39871n, "add multiple ads downstream struct started, sdkPackageName= ", str, ", webViewAddress= ", str2, ", url= ", str3);
            BannerFinder m25089A = SafeDK.getInstance().m25089A();
            if (m25089A != null) {
                List<CreativeInfo> mo25305a = m25089A.mo25305a(str, str2);
                if (mo25305a != null && !mo25305a.isEmpty()) {
                    Logger.m26788d(f39871n, "add multiple ads downstream struct - found CIs by webView= ", mo25305a);
                    for (CreativeInfo creativeInfo : mo25305a) {
                        synchronized (creativeInfo) {
                            if (creativeInfo.m26359an()) {
                                Logger.m26788d(f39871n, "add multiple ads downstream struct - CI is already multi, not adding ", CreativeInfo.f40152aH, " to CI= ", creativeInfo.m26346aa());
                            } else if (creativeInfo.m26386h() != null && creativeInfo.m26386h().contains(CreativeInfo.f40152aH)) {
                                Logger.m26788d(f39871n, "add multiple ads downstream struct - already added ", CreativeInfo.f40152aH, " to CI= ", creativeInfo.m26346aa());
                            } else {
                                Logger.m26788d(f39871n, "add multiple ads downstream struct - adding ", CreativeInfo.f40152aH, " to CI= ", creativeInfo.m26346aa());
                                creativeInfo.m26336a(CreativeInfo.f40152aH, "");
                            }
                        }
                    }
                    return;
                }
                Logger.m26788d(f39871n, "add multiple ads downstream struct - CI list is null or empty. sdkPackageName = ", str, ", webViewAddress = ", str2);
            }
        }
    }

    /* renamed from: a */
    public static boolean m26146a(String str) {
        return str != null && str.contains(".rayjump.com") && str.contains("openapi/ad");
    }

    /* renamed from: b */
    public static boolean m26155b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = f39870m.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static void m26153b(String str, String str2, String str3) {
        C5628o m25608r;
        CreativeInfo j;
        if (m26146a(str2)) {
            Logger.m26788d(f39871n, "handle DSP recommendations prefetch, URL:", str2);
            InterstitialFinder m25152z = SafeDK.getInstance().m25152z();
            if (m25152z != null && (m25608r = m25152z.m25608r(str)) != null && (j = m25608r.m25748j()) != null) {
                Logger.m26788d(f39871n, "handle DSP recommendations prefetch, CI: ", j.m26346aa());
                m26139a(j, str2, str3);
            }
        }
    }

    /* renamed from: a */
    private static void m26139a(CreativeInfo creativeInfo, String str, String str2) {
        JSONObject optJSONObject;
        Logger.m26788d(f39871n, "handle dsp recommendations prefetch - started, url= ", str);
        Logger.m26788d(f39871n, "handle dsp recommendations prefetch - bufferValue= ", str2);
        if (creativeInfo != null && str != null && str2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.getInt("status") == 1 && (optJSONObject = jSONObject.optJSONObject("data")) != null && m26148a(optJSONObject)) {
                    Logger.m26788d(f39871n, "handle dsp recommendations prefetch - buffer is recommendations prefetch, calling handleRecommendationsPrefetch");
                    m26130a(creativeInfo, optJSONObject);
                }
            } catch (JSONException e) {
                Logger.m26788d(f39871n, "handle dsp recommendations prefetch - not a valid JSON string, exception: ", e);
            } catch (Throwable th) {
                Logger.m26788d(f39871n, "handle dsp recommendations prefetch - encountered exception: ", th);
            }
        }
    }

    /* renamed from: a */
    public static CreativeInfo m26130a(CreativeInfo creativeInfo, JSONObject jSONObject) {
        Logger.m26788d(f39871n, "handle recommendations prefetch - started");
        if (creativeInfo.m26318Q().equals(C5666h.f41176o)) {
            creativeInfo = m26149b(creativeInfo);
        }
        ArrayList<b> m26151b = m26151b(jSONObject);
        Iterator<b> it = m26151b.iterator();
        while (it.hasNext()) {
            b next = it.next();
            creativeInfo.m26338a(next.f39893a, next.f39894b);
            Logger.printFullVerboseLog(f39871n, "handle recommendations prefetch - added recommendation= ", next.f39893a, ", resource list= ", next.f39894b);
        }
        creativeInfo.m26374d();
        creativeInfo.m26413u("added_recs (" + C5672n.m27004e() + "):" + m26151b.size());
        return creativeInfo;
    }

    /* renamed from: b */
    public static CreativeInfo m26150b(CreativeInfo creativeInfo, JSONObject jSONObject) {
        Logger.m26788d(f39871n, "handle inter second prefetch - started");
        if (creativeInfo.m26318Q().equals(C5666h.f41176o)) {
            creativeInfo = m26149b(creativeInfo);
        }
        Iterator<b> it = m26151b(jSONObject).iterator();
        while (it.hasNext()) {
            b next = it.next();
            creativeInfo.m26338a(next.f39893a, new HashSet());
            Logger.printFullVerboseLog(f39871n, "handle inter second prefetch - added recommendation= ", next.f39893a);
        }
        creativeInfo.m26374d();
        String m26386h = creativeInfo.m26386h() != null ? creativeInfo.m26386h() : "";
        if (!m26386h.contains(CreativeInfo.f40152aH)) {
            creativeInfo.m26378e(m26386h + CreativeInfo.f40152aH);
        }
        return creativeInfo;
    }

    /* renamed from: c */
    public static void m26157c(String str) {
        Logger.m26788d(f39871n, "handle dsp complementary prefetch - started. message= ", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            Logger.m26788d(f39871n, "handle dsp complementary prefetch - jsonObject= ", jSONObject);
            String optString = jSONObject.optString("sdkId");
            Logger.m26788d(f39871n, "handle dsp complementary prefetch - sdk= ", optString);
            String optString2 = jSONObject.optString(f39851as);
            Logger.m26788d(f39871n, "handle dsp complementary prefetch - webViewAddress= ", optString2);
            if (!TextUtils.isEmpty(optString) && !optString.equals(C5666h.f41176o) && !TextUtils.isEmpty(optString2)) {
                String string = jSONObject.getString(f39852at);
                Logger.m26788d(f39871n, "handle dsp complementary prefetch - direction= ", string);
                if (!TextUtils.isEmpty(string) && string.equals(f39853au)) {
                    Logger.m26788d(f39871n, "handle dsp complementary prefetch - full screen recommendations");
                    m26144a(jSONObject, optString, optString2);
                } else {
                    Logger.m26788d(f39871n, "handle dsp complementary prefetch - banner complementary");
                    m26154b(jSONObject, optString, optString2);
                }
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "handle dsp complementary prefetch - message is not a valid JSON. exception= ", e);
        } catch (Exception e2) {
            Logger.m26788d(f39871n, "handle dsp complementary prefetch - encountered exception= ", e2);
        }
    }

    /* renamed from: a */
    public static void m26137a(CreativeInfo creativeInfo) {
        String m26386h = creativeInfo.m26386h();
        if (m26386h != null) {
            creativeInfo.m26378e(m26386h.replace(CreativeInfo.f40152aH, ""));
        }
    }

    /* renamed from: a */
    private static void m26144a(JSONObject jSONObject, String str, String str2) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray(f39854av);
            Logger.m26788d(f39871n, "handle dsp fullScreen recommendations - jsonArray= ", optJSONArray);
            if (optJSONArray != null) {
                List<CreativeInfo> m26135a = m26135a(str, str2);
                Logger.m26788d(f39871n, "handle dsp fullScreen recommendations - found CIs= ", m26135a);
                for (CreativeInfo creativeInfo : m26135a) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String str3 = (String) optJSONArray.get(i);
                        Logger.m26788d(f39871n, "handle dsp fullScreen recommendations - removing image from webView resources: ", str3);
                        creativeInfo.m26306G(str3);
                    }
                }
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "handle dsp fullScreen recommendations - exception= ", e);
        }
    }

    /* renamed from: b */
    private static void m26154b(JSONObject jSONObject, String str, String str2) {
        try {
            String optString = jSONObject.optString("url");
            Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - url is dsp complementary url= ", optString);
            if (m26155b(optString)) {
                String optString2 = jSONObject.optString(f39856ax);
                if (!TextUtils.isEmpty(optString2)) {
                    JSONObject jSONObject2 = new JSONObject(optString2);
                    Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - responsePrefetch= ", jSONObject2);
                    JSONObject optJSONObject = jSONObject2.optJSONObject("data");
                    Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - adsData= ", optJSONObject);
                    if (optJSONObject != null) {
                        for (CreativeInfo creativeInfo : m26135a(str, str2)) {
                            if (m26158c(optJSONObject)) {
                                Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - ads data is recommendation, calling handleRecommendationsPrefetch");
                                creativeInfo = m26130a(creativeInfo, optJSONObject);
                            } else {
                                Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - ads data is second (multi) ad, calling handleSecondMultiAd");
                                m26156c(creativeInfo, optJSONObject);
                            }
                            m26137a(creativeInfo);
                        }
                    }
                } else {
                    Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - adsData field is null or empty, returning. adsDataString= ", optString2);
                }
                return;
            }
            Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - sdk field is empty or is Mintegral sdk, returning. sdk= ", str);
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - message is not a valid JSON. exception= ", e);
        } catch (Exception e2) {
            Logger.m26788d(f39871n, "handle dsp banner complementary prefetch - encountered exception= ", e2);
        }
    }

    /* renamed from: c */
    public static void m26156c(CreativeInfo creativeInfo, JSONObject jSONObject) {
        Logger.m26788d(f39871n, "handle second multi ad - started, firstCI= ", creativeInfo);
        List<CreativeInfo> m26136a = m26136a(jSONObject, creativeInfo, creativeInfo.f40208Q, (C5605c.a) null);
        if (!m26136a.isEmpty()) {
            Logger.m26788d(f39871n, "handle second multi ad - CIs generated= ", m26136a);
            creativeInfo.m26340a(C5626m.f40466b, new C5626m.a[0]);
            creativeInfo.m26360ao();
            m26137a(creativeInfo);
            StringBuilder sb = new StringBuilder();
            sb.append(creativeInfo.m26386h() != null ? creativeInfo.m26386h() : "");
            sb.append(creativeInfo.m26318Q().equals(C5666h.f41176o) ? CreativeInfo.f40153aI : f39835ac);
            String str = sb.toString() + CreativeInfo.f40151aG + (m26136a.size() + 1);
            creativeInfo.m26378e(str);
            Logger.m26788d(f39871n, "handle second multi ad - updating downstream struct of first CI to= ", str);
            SafeDK.getInstance().m25089A().m25311a(creativeInfo);
            for (CreativeInfo creativeInfo2 : m26136a) {
                creativeInfo2.m26387h(creativeInfo.m26398n());
                creativeInfo2.m26360ao();
                creativeInfo2.m26378e(creativeInfo.m26386h());
                creativeInfo2.m26391j(creativeInfo.m26303F());
                if (creativeInfo.m26325X() != null) {
                    creativeInfo2.m26364b(creativeInfo.m26356ak(), creativeInfo.m26355aj());
                    Logger.printFullVerboseLog(f39871n, "handle second multi ad - finished updating second CI, calling setCreativeInAdFinder. second CI= ", creativeInfo2);
                    CreativeInfoManager.m25903a(creativeInfo2, creativeInfo.m26325X(), creativeInfo.m26326Y(), creativeInfo.m26324W());
                } else {
                    Logger.m26788d(f39871n, "handle second multi ad - not matched yet, adding CI to multi ad list");
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(creativeInfo.m26318Q());
                    if (m25939j != null) {
                        m25939j.mo25786a(creativeInfo, creativeInfo.m26313L());
                        m25939j.mo25786a(creativeInfo2, creativeInfo.m26313L());
                    }
                }
            }
            return;
        }
        Logger.m26788d(f39871n, "handle second multi ad - could not generate second CI");
    }

    /* renamed from: a */
    public static List<CreativeInfo> m26136a(JSONObject jSONObject, CreativeInfo creativeInfo, String str, C5605c.a aVar) {
        BrandSafetyEvent.AdFormatType valueOf;
        BrandSafetyUtils.AdType m26312K;
        char c = 1;
        char c2 = 0;
        Logger.m26788d(f39871n, "generate CI - started");
        ArrayList arrayList = new ArrayList();
        Map<String, String> m26170i = m26170i(jSONObject);
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("ads");
            Logger.m26788d(f39871n, "generate CI - ads size= ", Integer.valueOf(jSONArray.length()));
            int i = 0;
            while (i < jSONArray.length()) {
                Object[] objArr = new Object[2];
                objArr[c2] = "generate CI - Looping over ad index= ";
                objArr[c] = Integer.valueOf(i);
                Logger.m26788d(f39871n, objArr);
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                JSONObject optJSONObject = jSONObject2.optJSONObject(f39840ah);
                Map<String, String> m26168g = m26168g(optJSONObject);
                String optString = jSONObject2.optString(f39882y, null);
                Object[] objArr2 = new Object[2];
                objArr2[c2] = "generate CI - impression url template: ";
                objArr2[1] = optString;
                Logger.m26788d(f39871n, objArr2);
                a m26129a = m26129a(optJSONObject, optString, m26170i, m26168g);
                String m26131a = m26131a(m26129a);
                if (m26131a != null) {
                    Object[] objArr3 = new Object[2];
                    objArr3[c2] = "generate CI - adId= ";
                    objArr3[1] = m26131a;
                    Logger.m26788d(f39871n, objArr3);
                    if (creativeInfo == null) {
                        Pair<BrandSafetyEvent.AdFormatType, BrandSafetyUtils.AdType> m26165f = m26165f(jSONObject);
                        BrandSafetyEvent.AdFormatType adFormatType = (BrandSafetyEvent.AdFormatType) m26165f.first;
                        m26312K = (BrandSafetyUtils.AdType) m26165f.second;
                        valueOf = adFormatType;
                    } else {
                        valueOf = BrandSafetyEvent.AdFormatType.valueOf(creativeInfo.m26309I());
                        m26312K = creativeInfo.m26312K();
                    }
                    Object[] objArr4 = new Object[4];
                    objArr4[c2] = "generate CI - adFormat= ";
                    objArr4[1] = valueOf;
                    objArr4[2] = " BrandSafety adType= ";
                    objArr4[3] = m26312K;
                    Logger.m26788d(f39871n, objArr4);
                    String string = jSONObject2.getString("id");
                    String m26133a = m26133a(jSONObject2, m26170i, m26168g);
                    String m26166f = m26166f(jSONObject2.getString("video_url"));
                    String string2 = jSONObject2.getString(C5573c.f39130h);
                    MintegralCreativeInfo mintegralCreativeInfo = new MintegralCreativeInfo(m26131a, m26312K, string, m26133a, m26166f, string2, valueOf, C5669k.m26921d(jSONObject.getString(f39875r), f39876s), str, m26134a(jSONObject, jSONArray, m26312K), false, jSONObject2.getString("package_name"));
                    Logger.m26788d(f39871n, "generate CI - creativeInfo created= ", mintegralCreativeInfo);
                    mintegralCreativeInfo.m26432a(m26129a.f39884a);
                    Logger.m26788d(f39871n, "generate CI - setting creativeInfo k field= ", m26129a.f39884a);
                    if (m26312K == BrandSafetyUtils.AdType.NATIVE && aVar != null) {
                        Logger.m26788d(f39871n, "generate CI - creativeInfo is native, updating its elements");
                        m26141a(mintegralCreativeInfo, jSONObject2, aVar.f39643b == BrandSafetyEvent.AdFormatType.NATIVE);
                    }
                    if (creativeInfo != null) {
                        Logger.m26788d(f39871n, "generate CI - Mintegral dsp, updating sdk to: ", creativeInfo.m26318Q());
                        mintegralCreativeInfo.m26409s(creativeInfo.m26318Q());
                        mintegralCreativeInfo.m26399n(C5666h.f41176o);
                    }
                    m26140a(mintegralCreativeInfo, jSONObject2, string2);
                    arrayList.add(mintegralCreativeInfo);
                    m26138a(mintegralCreativeInfo, m26312K, jSONObject, jSONArray);
                    m26142a(mintegralCreativeInfo, jSONObject, i);
                    m26161d(mintegralCreativeInfo, jSONObject2);
                    m26162e(mintegralCreativeInfo, jSONObject2);
                    if (jSONObject2.has(f39883z) && jSONObject2.getInt(f39883z) == 0) {
                        mintegralCreativeInfo.m26378e(mintegralCreativeInfo.m26386h() + "/adv_id_0");
                        Logger.m26788d(f39871n, "downstream struct added programmatic indicator");
                    }
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[c2] = "generate CI - adId is null, skipping this ad";
                    Logger.m26788d(f39871n, objArr5);
                }
                i++;
                c = 1;
                c2 = 0;
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "generate CI - could not extract ads array, exception= ", e);
        }
        return arrayList;
    }

    /* renamed from: d */
    private static void m26161d(CreativeInfo creativeInfo, JSONObject jSONObject) {
        try {
            if (jSONObject.has(f39880w)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(f39880w);
                if (jSONObject2.has("impression")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("impression");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        creativeInfo.m26418x(jSONArray.getString(i));
                    }
                }
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "add impression tracking URLs - could not extract impression urls, exception= ", e);
        }
    }

    /* renamed from: e */
    private static void m26162e(CreativeInfo creativeInfo, JSONObject jSONObject) {
        try {
            String str = "";
            if (jSONObject.has(f39802A)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(f39802A);
                if (jSONObject2.has(f39803B)) {
                    str = "|par_dspid=" + jSONObject2.getInt(f39803B);
                }
                if (jSONObject2.has(f39804C)) {
                    str = str + "|slot_id=" + jSONObject2.getInt(f39804C);
                }
            }
            if (!TextUtils.isEmpty(str)) {
                creativeInfo.m26413u(str);
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "parsing exception= ", e.getMessage());
        }
    }

    /* renamed from: b */
    private static CreativeInfo m26149b(CreativeInfo creativeInfo) {
        CreativeInfo j;
        C5628o m25608r = SafeDK.getInstance().m25152z().m25608r(creativeInfo.m26318Q());
        if (m25608r == null || (j = m25608r.m25748j()) == null || creativeInfo == j || !creativeInfo.m26313L().equals(j.m26313L())) {
            return creativeInfo;
        }
        Logger.m26788d(f39871n, "get current displaying Ci - found currently displayed instance= ", creativeInfo.m26346aa());
        return j;
    }

    /* renamed from: a */
    public static boolean m26148a(JSONObject jSONObject) {
        boolean z = m26159d(jSONObject) == 295;
        Logger.m26788d(f39871n, "is complementary prefetch - returning= ", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: b */
    public static ArrayList<b> m26151b(JSONObject jSONObject) {
        ArrayList<b> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("ads");
            Logger.m26788d(f39871n, "generate recommendations - number of recommendations= ", Integer.valueOf(jSONArray.length()));
            for (int i = 0; i < jSONArray.length(); i++) {
                b bVar = new b();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                bVar.f39893a = jSONObject2.getString("package_name");
                bVar.f39894b.addAll(C5672n.m27007f(jSONObject2.toString().replace("\\/", "/")));
                Logger.m26788d(f39871n, "generate recommendations - generating recommendation num ", Integer.valueOf(i), ". packageName= ", bVar.f39893a, ", resources= ", bVar.f39894b);
                arrayList.add(bVar);
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "generate recommendations - exception while generating recommendations. exception= ", e);
        }
        return arrayList;
    }

    /* renamed from: c */
    public static boolean m26158c(JSONObject jSONObject) {
        boolean z;
        if (jSONObject != null) {
            try {
                z = jSONObject.getJSONArray("ads").length() > 2;
            } catch (JSONException e) {
            }
            Logger.m26788d(f39871n, "is recommendations prefetch - returning= ", Boolean.valueOf(z));
            return z;
        }
        z = false;
        Logger.m26788d(f39871n, "is recommendations prefetch - returning= ", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: a */
    private static List<CreativeInfo> m26135a(String str, String str2) {
        List<CreativeInfo> mo25305a;
        for (AbstractC5572b abstractC5572b : SafeDK.getInstance().m25151y()) {
            if (abstractC5572b != null && (mo25305a = abstractC5572b.mo25305a(str, str2)) != null && !mo25305a.isEmpty()) {
                return mo25305a;
            }
        }
        return new ArrayList();
    }

    /* renamed from: a */
    private static void m26142a(MintegralCreativeInfo mintegralCreativeInfo, JSONObject jSONObject, int i) {
        ArrayList<b> m26151b;
        if (m26163e(jSONObject.optString(f39826Y, null)) && (m26151b = m26151b(jSONObject)) != null && m26151b.size() == 2) {
            b bVar = m26151b.get(1 - i);
            mintegralCreativeInfo.m26434b(bVar.f39893a, bVar.f39894b);
            Logger.m26788d(f39871n, "add choose ad recommendations - updating creative info recommendations: ", bVar);
        }
    }

    /* renamed from: a */
    private static void m26138a(CreativeInfo creativeInfo, BrandSafetyUtils.AdType adType, JSONObject jSONObject, JSONArray jSONArray) {
        if (adType.equals(BrandSafetyUtils.AdType.INTERSTITIAL) && jSONArray.length() > 1) {
            String optString = jSONObject.optString(f39826Y);
            if (!TextUtils.isEmpty(optString)) {
                Logger.m26788d(f39871n, "set mof template url - adding mofTemplateYrl to debug info= ", optString);
                creativeInfo.m26413u("mofTemplateUrl:" + optString);
            }
        }
    }

    /* renamed from: a */
    private static void m26140a(CreativeInfo creativeInfo, JSONObject jSONObject, String str) {
        Logger.m26788d(f39871n, "extract and classify urls - started");
        ArrayList<String> m27007f = C5672n.m27007f(jSONObject.toString().replace("\\/", "/"));
        m27007f.remove(AbstractC5606d.m26066I(str));
        Logger.m26788d(f39871n, "extract and classify urls - prefetchResourcesList= ", m27007f);
        creativeInfo.mo26366b((List<String>) m27007f);
    }

    /* renamed from: a */
    private static String m26133a(JSONObject jSONObject, Map<String, String> map, Map<String, String> map2) {
        Logger.m26788d(f39871n, "get click url - started");
        String str = null;
        try {
            String string = jSONObject.getString("click_url");
            try {
                Logger.m26788d(f39871n, "get click url - click url from ad object= ", string);
                if (string.isEmpty() && jSONObject.has(f39879v)) {
                    String m26065F = AbstractC5606d.m26065F(jSONObject.getString(f39879v));
                    str = m26065F != null ? m26065F : string;
                    Logger.m26788d(f39871n, "get click url - click url from dsp ad= ", str);
                } else {
                    str = string;
                }
                if (str.contains(f39805D) && str.contains(f39806E)) {
                    String m26132a = m26132a(map, str);
                    try {
                        str = m26132a(map2, m26132a);
                        Logger.m26788d(f39871n, "get click url - click url after replacing place holders= ", str);
                    } catch (JSONException e) {
                        str = m26132a;
                        e = e;
                        Logger.m26788d(f39871n, "get click url - exception while extracting click url. exception= ", e);
                        return str;
                    }
                }
            } catch (JSONException e2) {
                e = e2;
                str = string;
            }
        } catch (JSONException e3) {
            e = e3;
        }
        return str;
    }

    /* renamed from: a */
    private static String m26134a(JSONObject jSONObject, JSONArray jSONArray, BrandSafetyUtils.AdType adType) {
        Logger.m26788d(f39871n, "generate downstream struct - started");
        String str = "";
        String optString = jSONObject.optString(f39826Y, null);
        if (m26163e(optString)) {
            str = "" + f39834ab;
            Logger.m26788d(f39871n, "generate downstream struct - downstream struct added: ", f39834ab);
        }
        if (m26147a(optString, jSONArray, adType)) {
            str = str + CreativeInfo.f40152aH;
            Logger.m26788d(f39871n, "generate downstream struct - downstream struct added: ", CreativeInfo.f40152aH);
        }
        Logger.m26788d(f39871n, "generate downstream struct - final downstream struct: ", str);
        return str;
    }

    /* renamed from: e */
    private static boolean m26163e(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : f39827Z) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m26147a(String str, JSONArray jSONArray, BrandSafetyUtils.AdType adType) {
        if (adType != null && adType.equals(BrandSafetyUtils.AdType.INTERSTITIAL) && jSONArray.length() > 1 && !TextUtils.isEmpty(str)) {
            for (String str2 : f39833aa) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    private static Pair<BrandSafetyEvent.AdFormatType, BrandSafetyUtils.AdType> m26165f(JSONObject jSONObject) {
        BrandSafetyUtils.AdType adType;
        Logger.m26788d(f39871n, "generate brandSafety ad type and format - started");
        int m26159d = m26159d(jSONObject);
        BrandSafetyEvent.AdFormatType adFormatType = null;
        if (m26159d == 287) {
            adFormatType = BrandSafetyEvent.AdFormatType.INTER;
            adType = BrandSafetyUtils.AdType.INTERSTITIAL;
        } else {
            adType = null;
        }
        if (m26159d == 94) {
            adFormatType = BrandSafetyEvent.AdFormatType.REWARD;
            adType = BrandSafetyUtils.AdType.INTERSTITIAL;
        }
        if (m26159d == 296) {
            adFormatType = BrandSafetyEvent.AdFormatType.BANNER;
            adType = BrandSafetyUtils.AdType.BANNER;
        }
        if (m26159d == 42) {
            adFormatType = BrandSafetyEvent.AdFormatType.NATIVE;
            adType = BrandSafetyUtils.AdType.NATIVE;
        }
        return new Pair<>(adFormatType, adType);
    }

    /* renamed from: f */
    private static String m26166f(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 1;
            stringBuffer.append(f39832aD.get(str.substring(i, i2)));
            i = i2;
        }
        return new String(Base64.decode(stringBuffer.toString(), 0));
    }

    /* renamed from: a */
    public static String m26131a(a aVar) {
        int i;
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(aVar.f39884a)) {
            i = 0;
        } else {
            sb.append(aVar.f39884a);
            i = 1;
        }
        sb.append(C5626m.f40461ad);
        if (!TextUtils.isEmpty(aVar.f39886c)) {
            sb.append(aVar.f39886c);
            i++;
        }
        sb.append(C5626m.f40461ad);
        if (!TextUtils.isEmpty(aVar.f39885b)) {
            sb.append(aVar.f39885b);
            i++;
        }
        sb.append(C5626m.f40461ad);
        if (!TextUtils.isEmpty(aVar.f39887d)) {
            sb.append(aVar.f39887d);
            i++;
        }
        sb.append(C5626m.f40461ad);
        if (!TextUtils.isEmpty(aVar.f39888e)) {
            sb.append(aVar.f39888e);
            i++;
        }
        sb.append(C5626m.f40461ad);
        if (!TextUtils.isEmpty(aVar.f39889f)) {
            sb.append(aVar.f39889f);
            i++;
        }
        sb.append(C5626m.f40461ad);
        if (!TextUtils.isEmpty(aVar.f39890g)) {
            sb.append(aVar.f39890g);
            i++;
        }
        sb.append(C5626m.f40461ad);
        if (!TextUtils.isEmpty(aVar.f39891h)) {
            sb.append(aVar.f39891h);
            i++;
        }
        sb.append(C5626m.f40461ad);
        if (!TextUtils.isEmpty(aVar.f39892i)) {
            sb.append(aVar.f39892i);
            i++;
        }
        if (i < 2) {
            Logger.m26788d(f39871n, "generate ad id AKS - not enough params to generate a valid ID: ", sb);
            return null;
        }
        Logger.m26788d(f39871n, "generate ad id AKS - generated ad id = ", sb);
        return sb.toString();
    }

    /* renamed from: a */
    private static a m26129a(JSONObject jSONObject, String str, Map<String, String> map, Map<String, String> map2) {
        a aVar;
        if (jSONObject != null) {
            aVar = new a();
            aVar.f39884a = jSONObject.optString(f39841ai);
            aVar.f39886c = jSONObject.optString(f39842aj);
            aVar.f39885b = jSONObject.optString("r");
            aVar.f39887d = jSONObject.optString(f39844al);
            aVar.f39888e = jSONObject.optString(f39845am);
            aVar.f39889f = jSONObject.optString(f39846an);
            aVar.f39890g = jSONObject.optString(f39847ao);
            aVar.f39891h = jSONObject.optString("ap");
            aVar.f39892i = jSONObject.optString(f39849aq);
        } else {
            aVar = null;
        }
        if (aVar == null || m26131a(aVar) == null) {
            if (str != null && str.contains(f39805D) && str.contains(f39806E)) {
                str = m26132a(map2, m26132a(map, str));
            }
            return m26160d(str);
        }
        return aVar;
    }

    /* renamed from: g */
    private static Map<String, String> m26168g(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            try {
                if (jSONObject.has(f39841ai)) {
                    hashMap.put(f39841ai, jSONObject.getString(f39841ai));
                }
                if (jSONObject.has(f39842aj)) {
                    hashMap.put(f39842aj, jSONObject.getString(f39842aj));
                }
                if (jSONObject.has("r")) {
                    hashMap.put("r", jSONObject.getString("r"));
                }
                if (jSONObject.has(f39844al)) {
                    hashMap.put(f39844al, jSONObject.getString(f39844al));
                }
                if (jSONObject.has(f39845am)) {
                    hashMap.put(f39845am, jSONObject.getString(f39845am));
                }
                if (jSONObject.has(f39846an)) {
                    hashMap.put(f39846an, jSONObject.getString(f39846an));
                }
                if (jSONObject.has(f39847ao)) {
                    hashMap.put(f39847ao, jSONObject.getString(f39847ao));
                }
                if (jSONObject.has("ap")) {
                    hashMap.put("ap", jSONObject.getString("ap"));
                }
                if (jSONObject.has(f39849aq)) {
                    hashMap.put(f39849aq, jSONObject.getString(f39849aq));
                }
            } catch (JSONException e) {
                Logger.m26788d(f39871n, "generate ad level place holders map - exception while generating adLevelPlaceHoldersMap. exception= ", e);
            }
        }
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    private static Map<String, String> m26169h(JSONObject jSONObject) {
        Map hashMap = new HashMap();
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("other");
            if (optJSONObject != null && optJSONObject.has(f39836ad)) {
                Object obj = optJSONObject.get(f39836ad);
                if (obj instanceof JSONObject) {
                    hashMap = C5662d.m26835a((JSONObject) obj);
                }
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject(f39814M);
            if (optJSONObject2 != null) {
                if (optJSONObject2.has(f39837ae)) {
                    hashMap.put(f39837ae, optJSONObject2.getString(f39837ae));
                }
                if (optJSONObject2.has("b")) {
                    hashMap.put("b", optJSONObject2.getString("b"));
                }
                if (optJSONObject2.has(f39839ag)) {
                    hashMap.put(f39839ag, optJSONObject2.getString(f39839ag));
                }
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "generate new format prefetch level place holders map - exception= ", e);
        }
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    private static Map<String, String> m26170i(JSONObject jSONObject) {
        Map hashMap = new HashMap();
        try {
            if (jSONObject.has(f39836ad)) {
                Map m26835a = C5662d.m26835a(jSONObject.getJSONObject(f39836ad));
                try {
                    if (jSONObject.has(f39837ae)) {
                        m26835a.put(f39837ae, jSONObject.getString(f39837ae));
                    }
                    if (jSONObject.has("b")) {
                        m26835a.put("b", jSONObject.getString("b"));
                    }
                    if (jSONObject.has(f39839ag)) {
                        m26835a.put(f39839ag, jSONObject.getString(f39839ag));
                    }
                    return m26835a;
                } catch (JSONException e) {
                    e = e;
                    hashMap = m26835a;
                    Logger.m26788d(f39871n, "generate prefetch level place holders map - exception while generating prefetchLevelPlaceHoldersMap. exception= ", e);
                    return hashMap;
                }
            }
            return hashMap;
        } catch (JSONException e2) {
            e = e2;
        }
    }

    /* renamed from: d */
    public static a m26160d(String str) {
        try {
            a aVar = new a();
            Map<String, String> m26910a = C5669k.m26910a(str, false);
            aVar.f39884a = m26910a.get(f39841ai);
            aVar.f39886c = m26910a.get(f39842aj);
            aVar.f39885b = m26910a.get("r");
            aVar.f39887d = m26910a.get(f39844al);
            aVar.f39888e = m26910a.get(f39845am);
            aVar.f39889f = m26910a.get(f39846an);
            aVar.f39890g = m26910a.get(f39847ao);
            aVar.f39891h = m26910a.get("ap");
            aVar.f39892i = m26910a.get(f39849aq);
            Logger.m26788d(f39871n, "generate AKS from impression url - generated AKS data= ", aVar);
            return aVar;
        } catch (Throwable th) {
            Logger.m26788d(f39871n, "generate AKS from impression url - exception while generating AKS from url ", str, ",  exception= ", th.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    public static int m26159d(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt(f39807F, -1);
        }
        return -1;
    }

    /* renamed from: a */
    private static String m26132a(Map<String, String> map, String str) {
        for (String str2 : map.keySet()) {
            str = str.replace(f39805D + str2 + f39806E, map.get(str2));
        }
        return str;
    }

    /* renamed from: a */
    private static void m26141a(CreativeInfo creativeInfo, JSONObject jSONObject, boolean z) {
        String optString = jSONObject.optString(C5573c.f39130h);
        if (z) {
            creativeInfo.m26406r().remove(optString);
            creativeInfo.m26295A(CreativeInfo.f40156aL + optString);
        } else {
            creativeInfo.m26420y(optString);
        }
        Logger.m26788d(f39871n, "update native prefetch elements - adding main image element= ", optString);
        String optString2 = jSONObject.optString("title");
        if (z) {
            creativeInfo.m26295A(CreativeInfo.f40155aK + optString2);
        } else {
            creativeInfo.m26422z(optString2);
        }
        Logger.m26788d(f39871n, "update native prefetch elements - adding title element= ", optString2);
        String optString3 = jSONObject.optString(f39829aA);
        if (z) {
            creativeInfo.m26295A(CreativeInfo.f40157aM + optString3);
        } else {
            creativeInfo.m26420y(optString3);
        }
        Logger.m26788d(f39871n, "update native prefetch elements - adding icon url element= ", optString3);
        String optString4 = jSONObject.optString(f39830aB);
        if (z) {
            creativeInfo.m26295A(CreativeInfo.f40158aN + optString4);
        } else {
            creativeInfo.m26422z(optString4);
        }
        Logger.m26788d(f39871n, "update native prefetch elements - adding body element= ", optString4);
        String optString5 = jSONObject.optString(f39831aC);
        if (z) {
            creativeInfo.m26295A(CreativeInfo.f40159aO + optString5);
        } else {
            creativeInfo.m26422z(optString5);
        }
        Logger.m26788d(f39871n, "update native prefetch elements - adding cta element= ", optString5);
        if (!z) {
            creativeInfo.m26381f("/native");
        }
    }

    /* renamed from: e */
    public static boolean m26164e(JSONObject jSONObject) {
        int m26159d = m26159d(jSONObject);
        boolean z = m26159d == 287 || m26159d == 94 || m26159d == 296 || m26159d == 295;
        Logger.m26788d(f39871n, "is supported ad type - returning= ", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: b */
    public static List<CreativeInfo> m26152b(JSONObject jSONObject, CreativeInfo creativeInfo, String str, C5605c.a aVar) {
        StringBuilder sb;
        ArrayList arrayList;
        Iterator it;
        JSONArray jSONArray;
        BrandSafetyEvent.AdFormatType valueOf;
        BrandSafetyUtils.AdType m26312K;
        Map<String, String> map;
        JSONObject jSONObject2;
        char c = 1;
        char c2 = 0;
        Logger.m26788d(f39871n, "generate CI from new prefetch - started");
        ArrayList arrayList2 = new ArrayList();
        int i = 2;
        try {
            sb = new StringBuilder("root");
            arrayList = new ArrayList();
            for (String str2 : new String[]{f39810I, f39809H, f39808G}) {
                if (jSONObject.has(str2)) {
                    Object obj = jSONObject.get(str2);
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject3 = (JSONObject) obj;
                        if (jSONObject3.length() > 0) {
                            sb.append(">");
                            sb.append(str2);
                            m26145a(jSONObject3, sb, arrayList);
                            if (!arrayList.isEmpty()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                sb = new StringBuilder("root");
                m26145a(jSONObject, sb, arrayList);
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "generate CI from new prefetch - exception= ", e);
        }
        if (arrayList.isEmpty()) {
            Logger.m26788d(f39871n, "generate CI from new prefetch - no ads root object");
            return arrayList2;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            JSONObject jSONObject4 = (JSONObject) it2.next();
            JSONObject optJSONObject = jSONObject4.optJSONObject("other");
            if (optJSONObject != null && m26164e(optJSONObject)) {
                JSONArray jSONArray2 = jSONObject4.getJSONArray("ads");
                jSONObject4.optString(f39813L);
                Map<String, String> m26169h = m26169h(jSONObject4);
                Object[] objArr = new Object[i];
                objArr[c2] = "generate CI from new prefetch - ads size= ";
                objArr[c] = Integer.valueOf(jSONArray2.length());
                Logger.m26788d(f39871n, objArr);
                int i2 = 0;
                while (i2 < jSONArray2.length()) {
                    Object[] objArr2 = new Object[i];
                    objArr2[c2] = "generate CI from new prefetch - looping over ad index= ";
                    objArr2[c] = Integer.valueOf(i2);
                    Logger.m26788d(f39871n, objArr2);
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i2);
                    JSONObject optJSONObject2 = jSONObject5.optJSONObject(f39815N);
                    if (optJSONObject2 == null) {
                        Object[] objArr3 = new Object[3];
                        objArr3[c2] = "generate CI from new prefetch - no creative_info object at index= ";
                        objArr3[c] = Integer.valueOf(i2);
                        objArr3[i] = ", skipping";
                        Logger.m26788d(f39871n, objArr3);
                        it = it2;
                        map = m26169h;
                        jSONObject2 = optJSONObject;
                        jSONArray = jSONArray2;
                    } else {
                        JSONObject optJSONObject3 = jSONObject5.optJSONObject(f39840ah);
                        Map<String, String> m26168g = m26168g(optJSONObject3);
                        List<String> m26171j = m26171j(jSONObject5);
                        it = it2;
                        jSONArray = jSONArray2;
                        Logger.m26788d(f39871n, "generate CI from new prefetch - impression url templates: ", m26171j);
                        Iterator<String> it3 = m26171j.iterator();
                        String str3 = null;
                        a aVar2 = null;
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            aVar2 = m26129a(optJSONObject3, it3.next(), m26169h, m26168g);
                            str3 = m26131a(aVar2);
                            if (str3 != null) {
                                Logger.m26788d(f39871n, "generate CI from new prefetch - adId: ", str3);
                                break;
                            }
                            Logger.m26788d(f39871n, "generate CI from new prefetch - adId is null, skipping this ad");
                            it3 = it3;
                            m26168g = m26168g;
                        }
                        String str4 = str3;
                        if (creativeInfo == null) {
                            Pair<BrandSafetyEvent.AdFormatType, BrandSafetyUtils.AdType> m26165f = m26165f(optJSONObject);
                            BrandSafetyEvent.AdFormatType adFormatType = (BrandSafetyEvent.AdFormatType) m26165f.first;
                            m26312K = (BrandSafetyUtils.AdType) m26165f.second;
                            valueOf = adFormatType;
                        } else {
                            valueOf = BrandSafetyEvent.AdFormatType.valueOf(creativeInfo.m26309I());
                            m26312K = creativeInfo.m26312K();
                        }
                        Logger.m26788d(f39871n, "generate CI from new prefetch - adFormat= ", valueOf, " BrandSafety adType= ", m26312K);
                        String optString = optJSONObject2.optString("creative_id");
                        String optString2 = optJSONObject2.optString(C5573c.f39130h);
                        MintegralCreativeInfo mintegralCreativeInfo = new MintegralCreativeInfo(str4, m26312K, optString, m26172k(jSONObject5), m26166f(optJSONObject2.getString("video_url")), optString2, valueOf, null, str, "", false, jSONObject5.getString("package_name"));
                        map = m26169h;
                        StringBuilder sb2 = new StringBuilder();
                        jSONObject2 = optJSONObject;
                        sb2.append("generate CI from new prefetch - path: ");
                        sb2.append((Object) sb);
                        sb2.append(", created CI: ");
                        Logger.m26788d(f39871n, sb2.toString(), mintegralCreativeInfo);
                        mintegralCreativeInfo.m26413u("NFP|adsPath=" + ((Object) sb));
                        if (aVar2 != null) {
                            mintegralCreativeInfo.m26432a(aVar2.f39884a);
                            Logger.m26788d(f39871n, "generate CI from new prefetch - setting creativeInfo k field= ", aVar2.f39884a);
                        }
                        if (m26312K == BrandSafetyUtils.AdType.NATIVE && aVar != null) {
                            Logger.m26788d(f39871n, "generate CI from new prefetch - creativeInfo is native, updating its elements");
                            m26141a(mintegralCreativeInfo, optJSONObject2, aVar.f39643b == BrandSafetyEvent.AdFormatType.NATIVE);
                        }
                        if (creativeInfo != null) {
                            Logger.m26788d(f39871n, "generate CI from new prefetch - Mintegral dsp, updating sdk to: ", creativeInfo.m26318Q());
                            mintegralCreativeInfo.m26409s(creativeInfo.m26318Q());
                            mintegralCreativeInfo.m26399n(C5666h.f41176o);
                        }
                        m26140a(mintegralCreativeInfo, jSONObject5, optString2);
                        m26167f(mintegralCreativeInfo, jSONObject5);
                        arrayList2.add(mintegralCreativeInfo);
                    }
                    i2++;
                    it2 = it;
                    jSONArray2 = jSONArray;
                    m26169h = map;
                    optJSONObject = jSONObject2;
                    c = 1;
                    i = 2;
                    c2 = 0;
                }
                c = 1;
                i = 2;
                c2 = 0;
            }
            Logger.m26788d(f39871n, "generate CI from new prefetch - invalid ad type= ", Integer.valueOf(m26159d(optJSONObject)));
            return arrayList2;
        }
        return arrayList2;
    }

    /* renamed from: a */
    private static void m26145a(JSONObject jSONObject, StringBuilder sb, List<JSONObject> list) throws JSONException {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = jSONObject.optJSONObject(next);
            if (optJSONObject != null) {
                if (optJSONObject.has("ads")) {
                    sb.append(">");
                    sb.append(next);
                    sb.append(">");
                    sb.append("ads");
                    list.add(optJSONObject);
                    return;
                }
                if (optJSONObject.has(f39811J)) {
                    JSONArray jSONArray = optJSONObject.getJSONArray(f39811J);
                    Logger.m26788d(f39871n, "generate CI from new prefetch - load array size: ", Integer.valueOf(jSONArray.length()));
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        Logger.m26788d(f39871n, "generate CI from new prefetch - load array ", Integer.valueOf(i), " object detected: ", jSONObject2);
                        if (jSONObject2.has("ads")) {
                            sb.append(">");
                            sb.append(next);
                            sb.append(">");
                            sb.append(f39811J);
                            sb.append(">");
                            sb.append(i);
                            sb.append(">");
                            sb.append("ads");
                            list.add(jSONObject2);
                        }
                    }
                    return;
                }
            }
        }
    }

    /* renamed from: j */
    private static List<String> m26171j(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject optJSONObject2 = jSONObject.optJSONObject(f39820S);
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject(f39821T)) != null && (optJSONArray = optJSONObject.optJSONArray(f39822U)) != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(optJSONArray.getString(i));
                }
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "extract new format impression urls - exception= ", e);
        }
        return arrayList;
    }

    /* renamed from: k */
    private static String m26172k(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = jSONObject.optJSONObject(f39817P);
        if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject(f39818Q)) != null) {
            return optJSONObject.optString(f39819R);
        }
        return null;
    }

    /* renamed from: f */
    private static void m26167f(CreativeInfo creativeInfo, JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        try {
            JSONObject optJSONObject2 = jSONObject.optJSONObject(f39820S);
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject(f39823V)) != null && (optJSONArray = optJSONObject.optJSONArray(f39824W)) != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    creativeInfo.m26418x(optJSONArray.getString(i));
                }
            }
        } catch (JSONException e) {
            Logger.m26788d(f39871n, "add new format impression tracking URLs - exception= ", e);
        }
    }
}
