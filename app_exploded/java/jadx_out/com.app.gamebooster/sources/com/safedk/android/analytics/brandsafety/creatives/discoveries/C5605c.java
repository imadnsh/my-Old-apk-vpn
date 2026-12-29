package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import com.adapty.internal.utils.HashingHelper;
import com.applovin.adview.AppLovinAdView;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinAdSize;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.C5612e;
import com.safedk.android.analytics.brandsafety.creatives.C5615h;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.AppLovinCreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5605c extends AbstractC5606d {

    /* renamed from: V */
    private static final String f39535V = "AppLovinDiscovery";

    /* renamed from: W */
    private static final String f39536W = "json_v3!";

    /* renamed from: X */
    private static final String f39537X = "ad_size";

    /* renamed from: Y */
    private static final String f39538Y = "ad_format";

    /* renamed from: Z */
    private static final String f39539Z = "REWARD";

    /* renamed from: aA */
    private static final String f39540aA = "HOSTED_HTML_UNIVERSAL";

    /* renamed from: aB */
    private static final String f39541aB = "res1.applovin.com";

    /* renamed from: aC */
    private static final String f39542aC = "/collage";

    /* renamed from: aE */
    private static final String f39544aE = "server_parameters";

    /* renamed from: aF */
    private static final String f39545aF = "ortb_response";

    /* renamed from: aG */
    private static final String f39546aG = "version";

    /* renamed from: aH */
    private static final String f39547aH = "value";

    /* renamed from: aI */
    private static final String f39548aI = "native";

    /* renamed from: aJ */
    private static final String f39549aJ = "link";

    /* renamed from: aK */
    private static final String f39550aK = "assets";

    /* renamed from: aL */
    private static final String f39551aL = "title";

    /* renamed from: aM */
    private static final String f39552aM = "text";

    /* renamed from: aN */
    private static final String f39553aN = "img";

    /* renamed from: aO */
    private static final String f39554aO = "id";

    /* renamed from: aP */
    private static final String f39555aP = "type";

    /* renamed from: aQ */
    private static final String f39556aQ = "url";

    /* renamed from: aR */
    private static final String f39557aR = "w";

    /* renamed from: aS */
    private static final String f39558aS = "h";

    /* renamed from: aT */
    private static final String f39559aT = "video";

    /* renamed from: aU */
    private static final String f39560aU = "vasttag";

    /* renamed from: aV */
    private static final String f39561aV = "data";

    /* renamed from: aW */
    private static final String f39562aW = "fallback";

    /* renamed from: aX */
    private static final String f39563aX = "clicktrackers";

    /* renamed from: aY */
    private static final String f39564aY = "imptrackers";

    /* renamed from: aZ */
    private static final String f39565aZ = "eventtrackers";

    /* renamed from: aa */
    private static final String f39566aa = "ad_type";

    /* renamed from: ab */
    private static final String f39567ab = "REGULAR";

    /* renamed from: ac */
    private static final String f39568ac = "VIDEOA";

    /* renamed from: ad */
    private static final String f39569ad = "zone_id";

    /* renamed from: ae */
    private static final String f39570ae = "event_id";

    /* renamed from: af */
    private static final String f39571af = "clcodes";

    /* renamed from: ag */
    private static final String f39572ag = "dsp_name";

    /* renamed from: ah */
    private static final String f39573ah = "is_js_tag_ad";

    /* renamed from: ai */
    private static final String f39574ai = "html";

    /* renamed from: aj */
    private static final String f39575aj = "html_template";

    /* renamed from: ak */
    private static final String f39576ak = "status";

    /* renamed from: al */
    private static final String f39577al = "ads";

    /* renamed from: am */
    private static final String f39578am = "click_url";

    /* renamed from: an */
    private static final String f39579an = "&listing=";

    /* renamed from: ao */
    private static final String f39580ao = "video";

    /* renamed from: ap */
    private static final String f39581ap = "ad_id";

    /* renamed from: aq */
    private static final String f39582aq = "clcode";

    /* renamed from: ar */
    private static final String f39583ar = "bid_response";

    /* renamed from: as */
    private static final String f39584as = "creative_id";

    /* renamed from: at */
    private static final String f39585at = "adomain";

    /* renamed from: au */
    private static final String f39586au = "third_party_ad_placement_id";

    /* renamed from: av */
    private static final String f39587av = "xml";

    /* renamed from: aw */
    private static final String f39588aw = "stream_url";

    /* renamed from: ax */
    private static final String f39589ax = "network_name";

    /* renamed from: ay */
    private static final String f39590ay = "HOSTED_HTML_UNIVERSAL_VIDEO";

    /* renamed from: az */
    private static final String f39591az = "HOSTED_HTML_UNIVERSAL_REWARD";

    /* renamed from: b */
    public static final String f39592b = "video";

    /* renamed from: bA */
    private static final String f39593bA = "endcard";

    /* renamed from: bB */
    private static final String f39594bB = "productCatalog";

    /* renamed from: bC */
    private static final String f39595bC = "productCatalogBannerImageUrl";

    /* renamed from: bD */
    private static final String f39596bD = "imageUrl";

    /* renamed from: bG */
    private static MessageDigest f39599bG = null;

    /* renamed from: ba */
    private static final String f39600ba = "click_tracking_urls";

    /* renamed from: bb */
    private static final String f39601bb = "manual";

    /* renamed from: bc */
    private static final String f39602bc = "ad_info";

    /* renamed from: bd */
    private static final String f39603bd = "ad_unit_id";

    /* renamed from: be */
    private static final String f39604be = "name";

    /* renamed from: bf */
    private static final int f39605bf = 200;

    /* renamed from: bh */
    private static final String f39607bh = "event_type=skip";

    /* renamed from: bi */
    private static final String f39608bi = "exchange=APPLOVIN";

    /* renamed from: bj */
    private static String f39609bj = null;

    /* renamed from: bk */
    private static final int f39610bk = 15;

    /* renamed from: bq */
    private static final String f39613bq = "&current_retry_attempt=";

    /* renamed from: br */
    private static final String f39614br = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{if(typeof window.SafeDKWebAppInterface.logMessage===\"function\"){window.SafeDKWebAppInterface.logMessage(message)}else{console.log(\"SafeDKWebApInterface log object missing\")}}catch(error){}};var isElementOnTop=function(element){var rect=element.getBoundingClientRect();var x=rect.left+rect.width/2;var y=rect.top+rect.height/2;var topElement=document.elementFromPoint(x,y);var result=element===topElement||element.contains(topElement);log(\"is element on top: \"+result);return result};var addObservers=function(){try{var isContainerExpanded=false;var privacyElements=[];var isContainerExpanded=false;var elementBigAd=document.getElementById(\"al_bigAdInfo\");if(elementBigAd){privacyElements.push(elementBigAd)}var elementOutput=document.getElementById(\"al_optout_container_expanded\");if(elementOutput){privacyElements.push(elementOutput);isContainerExpanded=true}var backgroundElements=document.querySelectorAll('div[class^=\"_background_\"]');if(backgroundElements.length>0){for(var i=0;i<backgroundElements.length;i++){privacyElements.push(backgroundElements[i])}}for(var j=0;j<privacyElements.length;j++){var privacyElement=privacyElements[j];if(privacyElement&&privacyElement.style){var displayState=privacyElement.style.display;var visibility=getComputedStyle(privacyElement).visibility;var isVisible=visibility==\"visible\";if(isContainerExpanded&&isVisible){isVisible=privacyElement.offsetWidth!=0&&privacyElement.offsetHeight!=0}var privacyElementText=privacyElement.textContent.trim();var isInstallText=privacyElementText!=null&&privacyElementText.toLowerCase().includes(\"install\");var isSingleWord=privacyElementText.trim().split(/\\s+/).length===1;if((!isSingleWord||!isInstallText)&&(displayState!=\"none\"&&displayState!=\"\"||isVisible)){if(typeof window.SafeDKWebAppInterface.requestNoSampling===\"function\"){window.SafeDKWebAppInterface.requestNoSampling(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}else{if(privacyElement.safedkPrivacyDialogObserver!=true){privacyElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":var isVisible=getComputedStyle(mutation.target).visibility==\"visible\";if(mutation.target.id==\"al_optout_container_expanded\"){isVisible=mutation.target.offsetWidth!=0&&mutation.target.offsetHeight!=0}var composedStyle=getComputedStyle(mutation.target).display;var privacyElementText=privacyElement.textContent.trim();var isInstallText=privacyElementText!=null&&privacyElementText.toLowerCase().includes(\"install\");var isSingleWord=privacyElementText.trim().split(/\\s+/).length===1;if((!isSingleWord||!isInstallText)&&(isVisible||composedStyle==\"block\"||composedStyle!=\"none\"&&displayState!=\"\")){if(typeof window.SafeDKWebAppInterface.requestNoSampling===\"function\"){window.SafeDKWebAppInterface.requestNoSampling(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"style\",\"class\"]};observer.observe(privacyElement,config)}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}}}}}}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}};addObservers();try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];if(node&&node.nodeName!=\"#text\"){addObservers()}}})});var config={childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}})();\n";

    /* renamed from: bs */
    private static final String f39615bs = "{PLACEMENT}";

    /* renamed from: bt */
    private static final String f39616bt = "(\\/)([A-Za-z0-9]{8}_)([^'\"\\?]*?['\"\\?])";

    /* renamed from: bu */
    private static final String f39617bu = "(ad[-_A-Za-z_\\/]+[0-9]*[_\\/])(index\\.js)";

    /* renamed from: bv */
    private static final String f39618bv = "(?:file|http[s]?):\\/{2,3}.*?([^\\/'\\\"\\?]*)(['\\\"\\?])";

    /* renamed from: bw */
    private static final String f39619bw = "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}";

    /* renamed from: bx */
    private static final String f39620bx = "(<head>\\s*)(<script.*?</script>)";

    /* renamed from: by */
    private static final String f39621by = "open";

    /* renamed from: bz */
    private static final String f39622bz = "redirectUrl";

    /* renamed from: c */
    public static final String f39623c = "playable";

    /* renamed from: d */
    public static final String f39624d = "metaData";

    /* renamed from: e */
    public static final String f39625e = "creativeSetId";

    /* renamed from: f */
    public static final String f39626f = "ah_parameters";

    /* renamed from: g */
    public static final String f39627g = "ad.package_name";

    /* renamed from: h */
    public static final String f39628h = "template";

    /* renamed from: i */
    public static final String f39629i = ".applovin.com/redirect";

    /* renamed from: j */
    public static final String f39630j = "n";

    /* renamed from: k */
    public static final String f39631k = "applovin://com.applovin.sdk/adservice/expand_ad";

    /* renamed from: l */
    public static final String f39632l = "SSP_MRAID";

    /* renamed from: n */
    public static final String f39634n = "APPLOVIN_EXCHANGE";

    /* renamed from: o */
    public static final String f39635o = "APPLOVIN_NETWORK";

    /* renamed from: p */
    public static final String f39636p = "APPLOVIN_DIRECTSOLD";

    /* renamed from: bn */
    private final ConcurrentHashMap<String, CreativeInfo> f39638bn;

    /* renamed from: bo */
    private final Map<String, a> f39639bo;

    /* renamed from: bp */
    private final LimitedConcurrentHashMap<String, String> f39640bp;

    /* renamed from: aD */
    private static final String[] f39543aD = {"jpeg", "jpg", "png", "gif", "raw"};

    /* renamed from: m */
    public static final String[] f39633m = {"applovin://com.applovin.sdk/webview_event", "applovin://com.applovin.sdk/save_template_state"};

    /* renamed from: bl */
    private static final LimitedConcurrentHashMap<String, WeakReference<WebView>> f39611bl = new LimitedConcurrentHashMap<>(15);

    /* renamed from: bm */
    private static final LimitedConcurrentHashMap<String, String> f39612bm = new LimitedConcurrentHashMap<>(15);

    /* renamed from: bE */
    private static final List<String> f39597bE = Arrays.asList("a.applovin.com/4.0/ad", "a.applvn.com/4.0/ad", "a4.applovin.com/4.0/ad", "a4.applvn.com/4.0/ad");

    /* renamed from: bF */
    private static boolean f39598bF = false;

    /* renamed from: bg */
    private static final String f39606bg = "BANNER_NATIVE";

    /* renamed from: q */
    public static List<String> f39637q = Arrays.asList("BANNER_GRAPHIC_BLANK_UNIFIED", "BANNER_STOREKIT", f39606bg, "BANNER_STOREASSETS");

    static {
        try {
            f39599bG = MessageDigest.getInstance(HashingHelper.SHA_256);
        } catch (Throwable th) {
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.c$b */
    private static class b {

        /* renamed from: a */
        private static final int f39649a = 1;

        /* renamed from: b */
        private static final int f39650b = 2;

        /* renamed from: c */
        private static final int f39651c = 3;

        /* renamed from: d */
        private static final int f39652d = 4;

        /* renamed from: e */
        private static final int f39653e = 5;

        /* renamed from: f */
        private static final int f39654f = 6;

        /* renamed from: g */
        private static final int f39655g = 7;

        /* renamed from: h */
        private static final int f39656h = 8;

        /* renamed from: i */
        private static final int f39657i = 1;

        /* renamed from: j */
        private static final int f39658j = 3;

        /* renamed from: k */
        private static final int f39659k = 1;

        /* renamed from: l */
        private static final int f39660l = 2;

        /* renamed from: m */
        private static final int f39661m = 12;

        /* renamed from: n */
        private static final int f39662n = -1;

        private b() {
        }
    }

    /* renamed from: h */
    public static void m26061h() {
        f39598bF = true;
    }

    public C5605c() {
        super(C5666h.f41162a, f39535V);
        this.f39638bn = new ConcurrentHashMap<>();
        this.f39639bo = new HashMap();
        this.f39640bp = new LimitedConcurrentHashMap<>(15);
        f39609bj = C5672n.m26950a();
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_MRECS, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_BANNERS, true);
        this.f39684E.m25996b(AdNetworkConfiguration.JS_PRIVACY_BUTTON_CLICK_DETECTION_SCRIPT, f39614br);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION_BY_MAX_EVENT, true);
        this.f39684E.m25997b(AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID, true);
        this.f39684E.m25996b(AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID_MAX_NETWORK_NAMES, "APPLOVIN_EXCHANGE");
        this.f39684E.m25996b(AdNetworkConfiguration.DONT_USE_PLACEMENT_ID_IN_BANNER_AD_INFO_KEY, "APPLOVIN_NETWORK_&_APPLOVIN_DIRECTSOLD");
        this.f39684E.m25993a(AdNetworkConfiguration.FULL_SCREEN_CI_MAX_AGE, 4800000L);
        this.f39684E.m25993a(AdNetworkConfiguration.BANNER_CI_MAX_AGE, 4800000L);
        AsyncTask.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.discoveries.c.1
            @Override // java.lang.Runnable
            public void run() {
                C5615h.m26244a("<vast><ad id=\"stam\"></ad></vast>", false, "");
            }
        });
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public List<CreativeInfo> mo25780a(String str, String str2, byte[] bArr, Map<String, List<String>> map, a aVar) {
        int indexOf = str.indexOf(f39613bq);
        if (indexOf > -1) {
            str = str.substring(0, indexOf);
        }
        return super.mo25780a(str, str2, bArr, map, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x047d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014a A[Catch: Throwable -> 0x0028, TryCatch #7 {Throwable -> 0x0028, blocks: (B:6:0x0022, B:11:0x003d, B:24:0x0079, B:26:0x007d, B:28:0x0085, B:30:0x008b, B:31:0x0090, B:37:0x009e, B:34:0x00bc, B:33:0x00b7, B:40:0x00a9, B:45:0x00e3, B:47:0x00fe, B:50:0x0107, B:52:0x010f, B:53:0x0129, B:55:0x014a, B:56:0x0153, B:60:0x0215, B:63:0x024a, B:68:0x0335, B:70:0x033d, B:77:0x03a8, B:80:0x03b1, B:82:0x03b9, B:136:0x0281, B:140:0x028d, B:142:0x029b, B:145:0x02aa, B:147:0x02b8, B:148:0x02bd, B:150:0x02cb, B:151:0x02d0, B:153:0x02de, B:154:0x02e3, B:156:0x02f1, B:157:0x02f6, B:159:0x0304, B:160:0x0309, B:166:0x0114, B:168:0x011c, B:169:0x0121, B:170:0x0125, B:173:0x0165, B:175:0x0180, B:178:0x0189, B:180:0x0191, B:182:0x01d6, B:184:0x0196, B:186:0x019e, B:187:0x01a3, B:189:0x01ab, B:190:0x01b0, B:192:0x01b8, B:193:0x01bd, B:195:0x01c5, B:197:0x01cd), top: B:4:0x0020, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0403  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> mo26044a(java.lang.String r26, java.lang.String r27, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r28, com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c.a r29, byte[] r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c.mo26044a(java.lang.String, java.lang.String, java.util.Map, com.safedk.android.analytics.brandsafety.creatives.discoveries.c$a, byte[]):java.util.List");
    }

    /* renamed from: e */
    private void m26059e(CreativeInfo creativeInfo) {
        int i;
        HashSet<String> m26406r = creativeInfo.m26406r();
        if (m26406r != null) {
            Iterator<String> it = m26406r.iterator();
            i = 0;
            while (it.hasNext()) {
                String next = it.next();
                if (next.contains(f39541aB)) {
                    int i2 = i;
                    for (String str : f39543aD) {
                        if (next.endsWith(str)) {
                            i2++;
                        }
                    }
                    i = i2;
                }
            }
        } else {
            i = 0;
        }
        Logger.m26788d(f39535V, "set e-commerce collage ad - counter= ", Integer.valueOf(i));
        if (i >= 3) {
            creativeInfo.m26370c(true);
            creativeInfo.m26381f(f39542aC);
        }
    }

    /* renamed from: a */
    private String m26055a(JSONObject jSONObject, String str, String str2, String str3) {
        String str4;
        Throwable th;
        if (str2 != null && str2.startsWith(f39632l)) {
            Logger.m26788d(f39535V, "extract clickUrl - SSP Mraid - not extracting click url from prefetch");
            return null;
        }
        String optString = jSONObject.optString("click_url", null);
        if (optString != null && optString.startsWith(f39579an)) {
            Logger.m26788d(f39535V, "extract clickUrl - clickUrl extraction from json is invalid, will be set to null. clickUrl= ", optString);
            optString = null;
        }
        if (optString == null && !TextUtils.isEmpty(str)) {
            optString = m26065F(str);
            if (optString == null) {
                optString = m26071a(C5665g.m26873a("(market:[^'\"]+)['\"]"), str);
            }
            if (optString == null) {
                optString = m26071a(C5665g.m26873a("clickUrl: '([^']+)'"), str);
            }
            if (optString == null && (optString = m26071a(C5665g.m26874a("\"URL over\"[ ]href=\"(.*?)\"", 2), str)) != null && optString.startsWith("javascript:")) {
                optString = m26060h(optString, str);
            }
            if (optString == null && str3 != null && f39637q.contains(str3.trim().split(" ")[0])) {
                optString = m26071a(C5612e.m26215f(), str);
                Logger.m26788d(f39535V, "extract clickUrl - clickUrl ad, ", str3, " = ", optString);
            }
        }
        if (optString == null && !TextUtils.isEmpty(str)) {
            Logger.m26788d(f39535V, "extract clickUrl - click_url attempting extracting Mraid click url on html ", str);
            Matcher matcher = C5665g.m26874a("trackingUrl = (\\'|\\\\\\\"|\\\")(.*?)(\\'|\\\\\\\"|\\\")(;| \\+)", 2).matcher(str);
            if (matcher.find() && matcher.group(2) != null) {
                try {
                    str4 = matcher.group(2).replace("\\/", "/");
                    try {
                        Logger.m26788d(f39535V, "extract clickUrl - click_url extracting via Mraid click url regex : ", str4);
                    } catch (Throwable th2) {
                        th = th2;
                        Logger.m26788d(f39535V, "Exception extracting Mraid click url : ", th.getMessage(), th);
                        Logger.m26788d(f39535V, "extract clickUrl - downstream struct: ", str2, " click url is: ", str4);
                        return str4;
                    }
                } catch (Throwable th3) {
                    str4 = optString;
                    th = th3;
                }
                Logger.m26788d(f39535V, "extract clickUrl - downstream struct: ", str2, " click url is: ", str4);
                return str4;
            }
        }
        str4 = optString;
        Logger.m26788d(f39535V, "extract clickUrl - downstream struct: ", str2, " click url is: ", str4);
        return str4;
    }

    /* renamed from: C */
    public static Pattern m26047C(String str) {
        return C5665g.m26874a("function\\s+" + str + ".*?\\{.*?targetUrl\\s*=\\s*\\\\?\\\"(.*?)\\\\?\\\"", 32);
    }

    /* renamed from: h */
    private String m26060h(String str, String str2) {
        String str3;
        Throwable th;
        Logger.m26788d(f39535V, "resolve click url started with click url: ", str);
        String substring = str.substring("javascript:".length());
        if (substring.endsWith(";")) {
            substring = substring.substring(0, substring.length() - 1);
        }
        if (substring.endsWith("()")) {
            substring = substring.substring(0, substring.length() - 2);
        }
        Matcher matcher = m26047C(substring).matcher(str2);
        if (matcher.find() && matcher.group(1) != null) {
            try {
                str3 = matcher.group(1);
                try {
                    Logger.m26788d(f39535V, "resolve click url - click_url extracting via target url regex : ", str3);
                    return str3;
                } catch (Throwable th2) {
                    th = th2;
                    Logger.m26788d(f39535V, "Exception extracting resolve click url: ", th.getMessage(), th);
                    return str3;
                }
            } catch (Throwable th3) {
                str3 = str;
                th = th3;
            }
        } else {
            return str;
        }
    }

    /* renamed from: b */
    private void m26058b(String str, CreativeInfo creativeInfo) {
        try {
            Matcher matcher = C5665g.m26873a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)script\\s+type=\"application/json\"\\s+id=\"ad-context\"(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)(.*?)(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)/script").matcher(str);
            if (matcher.find() && matcher.groupCount() > 0) {
                String trim = matcher.group(1).trim();
                Logger.m26788d(f39535V, trim);
                JSONObject jSONObject = new JSONObject(trim);
                if (jSONObject.has(f39621by)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(f39621by);
                    if (jSONObject2.has(f39622bz)) {
                        String string = jSONObject2.getString(f39622bz);
                        Logger.m26788d(f39535V, "extract applovin catalog data - found redirect url: ", string);
                        if (TextUtils.isEmpty(creativeInfo.m26314M())) {
                            creativeInfo.m26339a(string, true);
                        }
                    }
                }
                if (jSONObject.has(f39593bA)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(f39593bA);
                    if (jSONObject3.has(f39594bB)) {
                        JSONArray jSONArray = jSONObject3.getJSONArray(f39594bB);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            String string2 = jSONArray.getJSONObject(i).getString(f39596bD);
                            Logger.m26788d(f39535V, "extract applovin catalog data - found image url: ", string2);
                            creativeInfo.m26420y(string2);
                        }
                    }
                    if (jSONObject3.has(f39595bC)) {
                        String string3 = jSONObject3.getString(f39595bC);
                        Logger.m26788d(f39535V, "extract applovin catalog data - found product catalog: ", string3);
                        creativeInfo.m26420y(string3);
                    }
                }
            }
        } catch (Exception e) {
            Logger.m26788d(f39535V, "extract applovin catalog data - exception occurred: ", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* renamed from: a */
    private CreativeInfo m26054a(String str, BrandSafetyUtils.AdType adType, BrandSafetyEvent.AdFormatType adFormatType, String str2, String str3, String str4, JSONObject jSONObject, String str5) throws JSONException {
        String str6;
        String str7;
        String str8;
        String str9;
        boolean z;
        boolean z2;
        int i;
        ?? r9;
        int i2;
        String optString = jSONObject.optString("html");
        ArrayList<String> arrayList = null;
        if (adType == BrandSafetyUtils.AdType.BANNER || adType == BrandSafetyUtils.AdType.MREC) {
            String m26048D = m26048D(optString);
            String a2 = m26071a(C5612e.m26217h(), optString);
            Logger.printFullVerboseLog(f39535V, "parse ad, prefetch bannerType = ", a2, ", html hash = ", m26048D, ", content = ", optString);
            str6 = m26048D;
            str7 = a2;
        } else {
            str6 = null;
            str7 = null;
        }
        if (TextUtils.isEmpty(optString)) {
            optString = jSONObject.optString(f39575aj);
        }
        String str10 = optString;
        jSONObject.optString(f39588aw);
        String optString2 = jSONObject.optString("video");
        if (optString2.isEmpty()) {
            optString2 = m26071a(C5612e.m26216g(), str10);
        }
        String a3 = m26071a(C5665g.m26873a("<script .*id=\"ad-context\">(.*?)</script>"), str10);
        if (a3 == null || !C5669k.m26933n(a3)) {
            str8 = optString2;
            str9 = null;
            z = false;
        } else {
            JSONObject jSONObject2 = new JSONObject(a3);
            JSONObject optJSONObject = jSONObject2.optJSONObject("video");
            if (optJSONObject != null && TextUtils.isEmpty(optString2)) {
                optString2 = optJSONObject.optString("url");
            }
            boolean has = jSONObject2.has("playable");
            if (jSONObject2.has(f39624d) && jSONObject2.getJSONObject(f39624d).has(f39625e)) {
                str9 = jSONObject2.getJSONObject(f39624d).getString(f39625e);
            } else {
                str9 = null;
            }
            Logger.m26788d(f39535V, "parse ad, new template, video: ", optString2, ", is playable? ", Boolean.valueOf(has), ", creativeId: ", str9);
            str8 = optString2;
            z = has;
        }
        String a4 = m26071a(C5612e.m26217h(), str10);
        if (a4 != null) {
            a4 = a4.trim() + "/";
        } else if (z) {
            a4 = "playable/";
        }
        String str11 = a4;
        String m26055a = m26055a(jSONObject, str10, str11, str7);
        String G = m26082G(str10);
        if (TextUtils.isEmpty(G)) {
            G = m26062a(jSONObject);
        }
        String str12 = G;
        String optString3 = str9 == null ? jSONObject.optString("ad_id") : str9;
        if (jSONObject.has("network_name") && jSONObject.getString("network_name").equals(CreativeInfoManager.f39337h) && jSONObject.has(f39573ah)) {
            boolean optBoolean = jSONObject.optBoolean(f39573ah);
            Logger.m26788d(f39535V, "parse ad, field ", f39573ah, " value is ", Boolean.valueOf(optBoolean));
            z2 = optBoolean;
        } else {
            z2 = false;
        }
        String str13 = str6;
        String str14 = str8;
        String str15 = str7;
        AppLovinCreativeInfo appLovinCreativeInfo = new AppLovinCreativeInfo(adType, str, optString3, m26055a, str14, adFormatType, str2, f39609bj, str11, str4, str3, str12, z, z2);
        m26058b(str10, (CreativeInfo) appLovinCreativeInfo);
        if (this.f39640bp.containsKey(str5)) {
            String remove = this.f39640bp.remove(str5);
            i = 4;
            r9 = 1;
            i2 = 2;
            Logger.m26788d(f39535V, "parse ad - found ad unit id: ", remove, ", urlToAdUnitId contains the key url: ", str5);
            appLovinCreativeInfo.m26383g(remove);
        } else {
            i = 4;
            r9 = 1;
            i2 = 2;
            Logger.printFullVerboseLog(f39535V, "parse ad - urlToAdUnitId contains the key url: ", str5, " the keys are: ", this.f39640bp.keySet());
        }
        Object[] objArr = new Object[i];
        objArr[0] = "parse ad, adding CI id: ";
        objArr[r9] = str;
        objArr[i2] = ", CI: ";
        objArr[3] = appLovinCreativeInfo;
        Logger.m26788d(f39535V, objArr);
        if (adType.equals(BrandSafetyUtils.AdType.BANNER) || adType.equals(BrandSafetyUtils.AdType.MREC)) {
            String str16 = str2 + "_" + str3 + "_" + C5666h.f41162a;
            synchronized (this.f39638bn) {
                this.f39638bn.put(str16, appLovinCreativeInfo);
                if (str13 != null) {
                    f39612bm.put(str, str13);
                    this.f39638bn.put(str13, appLovinCreativeInfo);
                }
            }
        }
        String optString4 = jSONObject.optString(f39587av);
        if (!TextUtils.isEmpty(optString4)) {
            m26087a(appLovinCreativeInfo, str5, optString4, (boolean) r9);
        }
        appLovinCreativeInfo.mo26366b((List<String>) C5672n.m27007f(str10));
        if (!TextUtils.isEmpty(str10)) {
            appLovinCreativeInfo.m26328a(str.hashCode());
        }
        if (C5672n.m26974a(str5, f39597bE) || (str15 != null && str15.contains(f39606bg))) {
            arrayList = m26049O(str10);
        }
        ArrayList<String> arrayList2 = arrayList;
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator<String> it = arrayList2.iterator();
            while (it.hasNext()) {
                String next = it.next();
                Object[] objArr2 = new Object[i2];
                objArr2[0] = "parse ad, json object text ";
                objArr2[r9] = next;
                Logger.m26788d(f39535V, objArr2);
                appLovinCreativeInfo.m26422z(next);
            }
        }
        return appLovinCreativeInfo;
    }

    /* renamed from: b */
    private String m26057b(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("zone_id")) {
            String string = jSONObject.getString("zone_id");
            Logger.m26788d(f39535V, "generate info - found placement id in zone id - ", string);
            return string;
        }
        return "";
    }

    /* renamed from: a */
    private CreativeInfo m26053a(String str, BrandSafetyUtils.AdType adType, BrandSafetyEvent.AdFormatType adFormatType, String str2, String str3, String str4, JSONObject jSONObject) throws JSONException {
        String str5;
        char c;
        String optString = jSONObject.optString("ad_id");
        JSONObject jSONObject2 = jSONObject.getJSONObject(f39545aF);
        String optString2 = jSONObject2.optString("version");
        JSONObject jSONObject3 = jSONObject2.getJSONObject("value");
        char c2 = 0;
        Logger.m26788d(f39535V, "parse native ad, rendering native ad for oRTB version: ", optString2);
        JSONObject optJSONObject = jSONObject3.optJSONObject("native");
        if (optJSONObject == null) {
            Logger.m26788d(f39535V, "parse native ad, no native object, continue...");
        } else {
            jSONObject3 = optJSONObject;
        }
        JSONObject optJSONObject2 = jSONObject3.optJSONObject(f39549aJ);
        JSONArray jSONArray = jSONObject3.getJSONArray("assets");
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject4 = optJSONObject2;
        int i = 0;
        String str6 = null;
        while (i < jSONArray.length()) {
            JSONObject jSONObject5 = jSONArray.getJSONObject(i);
            if (jSONObject5.has("title")) {
                JSONObject optJSONObject3 = jSONObject5.optJSONObject("title");
                if (optJSONObject3 != null) {
                    String optString3 = optJSONObject3.optString("text");
                    if (!optString3.isEmpty()) {
                        arrayList.add(CreativeInfo.f40155aK + optString3);
                        Object[] objArr = new Object[2];
                        objArr[c2] = "parse native ad, processed title: ";
                        objArr[1] = optString3;
                        Logger.m26788d(f39535V, objArr);
                    }
                }
            } else if (jSONObject5.has(f39549aJ)) {
                jSONObject4 = jSONObject5.optJSONObject(f39549aJ);
            } else if (jSONObject5.has("img")) {
                int optInt = jSONObject5.optInt("id", -1);
                JSONObject optJSONObject4 = jSONObject5.optJSONObject("img");
                if (optJSONObject4 != null) {
                    int optInt2 = optJSONObject4.optInt("type", -1);
                    String optString4 = optJSONObject4.optString("url");
                    if (!optString4.isEmpty()) {
                        if (3 == optInt || optInt2 == 1) {
                            arrayList.add(CreativeInfo.f40157aM + optString4);
                            Logger.m26788d(f39535V, "parse native ad, processed icon URL: ", optString4);
                        } else if (2 == optInt || optInt2 == 3) {
                            arrayList.add(CreativeInfo.f40156aL + optString4);
                            Logger.m26788d(f39535V, "parse native ad, processed main image URL: ", optString4);
                        } else {
                            Logger.m26788d(f39535V, "parse native ad, unrecognized image: ", jSONObject5);
                            int optInt3 = optJSONObject4.optInt(f39557aR, -1);
                            int optInt4 = optJSONObject4.optInt(f39558aS, -1);
                            if (optInt3 > 0 && optInt4 > 0) {
                                ArrayList arrayList2 = arrayList;
                                if (optInt3 / optInt4 > 1.0d) {
                                    Logger.m26788d(f39535V, "parse native ad, inferring main image from ", Integer.valueOf(optInt3), "x", Integer.valueOf(optInt4), ", processed main image URL: ", optString4);
                                    arrayList = arrayList2;
                                    arrayList.add(CreativeInfo.f40156aL + optString4);
                                } else {
                                    arrayList = arrayList2;
                                    Logger.m26788d(f39535V, "parse native ad, inferring icon image from ", Integer.valueOf(optInt3), "x", Integer.valueOf(optInt4), ", processed icon URL: ", optString4);
                                    arrayList.add(CreativeInfo.f40157aM + optString4);
                                }
                            } else {
                                Logger.m26788d(f39535V, "parse native ad, skipping...");
                            }
                        }
                    }
                }
            } else if (jSONObject5.has("video")) {
                JSONObject optJSONObject5 = jSONObject5.optJSONObject("video");
                if (optJSONObject5 != null) {
                    str6 = optJSONObject5.optString(f39560aU);
                    Logger.m26788d(f39535V, "parse native ad, processed VAST video: ", str6);
                }
            } else if (jSONObject5.has("data")) {
                int optInt5 = jSONObject5.optInt("id", -1);
                JSONObject optJSONObject6 = jSONObject5.optJSONObject("data");
                if (optJSONObject6 != null) {
                    int optInt6 = optJSONObject6.optInt("type", -1);
                    String optString5 = optJSONObject6.optString("value");
                    if (!optString5.isEmpty()) {
                        if (optInt5 == 8 || optInt6 == 1) {
                            arrayList.add(CreativeInfo.f40161aQ + optString5);
                            Logger.m26788d(f39535V, "parse native ad, processed advertiser: ", optString5);
                        } else if (optInt5 == 4 || optInt6 == 2) {
                            arrayList.add(CreativeInfo.f40158aN + optString5);
                            Logger.m26788d(f39535V, "parse native ad, processed body: ", optString5);
                        } else if (optInt5 == 5 || optInt6 == 12) {
                            arrayList.add(CreativeInfo.f40159aO + optString5);
                            Logger.m26788d(f39535V, "parse native ad, processed cta: ", optString5);
                        } else if (optInt5 == 6 || optInt6 == -1) {
                            arrayList.add(CreativeInfo.f40160aP + optString5);
                            Logger.m26788d(f39535V, "parse native ad, processed star rating: ", optString5);
                        } else {
                            Logger.m26788d(f39535V, "parse native ad, skipping unsupported data: ", jSONObject5);
                        }
                    }
                }
            } else {
                Logger.m26788d(f39535V, "parse native ad, unsupported asset object: ", jSONObject5);
            }
            i++;
            c2 = 0;
        }
        ArrayList arrayList3 = new ArrayList();
        if (jSONObject4 != null) {
            String optString6 = jSONObject4.optString("url");
            Logger.m26788d(f39535V, "parse native ad, processed click destination URL: ", optString6);
            Logger.m26788d(f39535V, "parse native ad, processed click destination backup URL: ", jSONObject4.optString(f39562aW));
            JSONArray optJSONArray = jSONObject4.optJSONArray(f39563aX);
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    arrayList3.add(optJSONArray.optString(i2));
                }
                Logger.m26788d(f39535V, "parse native ad, processed click trackers: ", arrayList3);
            }
            str5 = optString6;
        } else {
            str5 = null;
        }
        JSONArray optJSONArray2 = jSONObject3.optJSONArray(f39564aY);
        if (optJSONArray2 != null) {
            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                arrayList3.add(optJSONArray2.optString(i3));
            }
            Logger.m26788d(f39535V, "parse native ad, processed imp trackers: ", arrayList3);
        }
        JSONArray optJSONArray3 = jSONObject3.optJSONArray(f39565aZ);
        if (optJSONArray3 != null) {
            for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                if (optJSONArray3.get(i4) instanceof JSONObject) {
                    JSONObject jSONObject6 = optJSONArray3.getJSONObject(i4);
                    if (jSONObject6.has("url")) {
                        arrayList3.add(jSONObject6.getString("url"));
                    }
                } else {
                    arrayList3.add(optJSONArray3.getString(i4));
                }
            }
            Logger.m26788d(f39535V, "parse native ad, processed event trackers: ", arrayList3);
        }
        if (jSONObject.has(f39600ba)) {
            arrayList3.add(jSONObject.getString(f39600ba));
            Logger.m26788d(f39535V, "parse native ad, processed click tracking URLs: ", arrayList3);
        }
        String str7 = str6;
        AppLovinCreativeInfo appLovinCreativeInfo = new AppLovinCreativeInfo(adType, str, optString, str5, null, adFormatType, str2, f39609bj, null, str3, str4, null, false, false);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            appLovinCreativeInfo.m26295A((String) it.next());
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            appLovinCreativeInfo.m26418x((String) it2.next());
        }
        if (TextUtils.isEmpty(str7)) {
            c = 0;
        } else {
            c = 0;
            m26087a((CreativeInfo) appLovinCreativeInfo, (String) null, str7, false);
            appLovinCreativeInfo.m26378e(CreativeInfo.f40189r);
        }
        Object[] objArr2 = new Object[6];
        objArr2[c] = "parse native ad, new CI detected, ad ID: ";
        objArr2[1] = appLovinCreativeInfo.m26313L();
        objArr2[2] = ", event ID: ";
        objArr2[3] = appLovinCreativeInfo.m26398n();
        objArr2[4] = ", CI: ";
        objArr2[5] = appLovinCreativeInfo;
        Logger.m26788d(f39535V, objArr2);
        return appLovinCreativeInfo;
    }

    /* renamed from: D */
    private String m26048D(String str) {
        return C5672n.m26961a(f39599bG.digest(C5672n.m26957a(str, C5665g.m26874a("(src\\s*=\\s*['\\\"].*?\\/)([A-Za-z0-9]{8}_)(.*?['\\\"\\?])|(url\\(.*?\\/)([A-Za-z0-9]{8}_)(.*?[)\\?])", 2), 2, "").replace(f39615bs, "").replaceAll(f39616bt, "$1$3").replaceAll(f39617bu, "$2").replaceAll(f39618bv, "$1$2").replaceAll(f39619bw, "").replaceAll(f39620bx, "$1").getBytes(Charset.defaultCharset())));
    }

    /* renamed from: O */
    private ArrayList<String> m26049O(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        String a2 = m26071a(C5665g.m26873a("<span class=\"banner-title\">(.*?)</span>"), str);
        String a3 = m26071a(C5665g.m26873a("<span class=\"banner-description\">(.*?)</span>"), str);
        Logger.m26788d(f39535V, "found ad text: title=", a2, ", description=", a3);
        arrayList.add(a2);
        arrayList.add(a3);
        return arrayList;
    }

    /* renamed from: a */
    private void m26056a(String str, Map<String, List<String>> map, JSONArray jSONArray, a aVar) throws JSONException {
        String str2;
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String optString = jSONObject.optString("name");
            String optString2 = jSONObject.optString(f39583ar, null);
            String optString3 = jSONObject.optString("creative_id", null);
            String optString4 = jSONObject.optString("third_party_ad_placement_id");
            String optString5 = jSONObject.optString(f39585at, null);
            JSONObject optJSONObject = jSONObject.optJSONObject(f39544aE);
            if (optJSONObject == null) {
                str2 = f39601bb;
            } else {
                String optString6 = optJSONObject.optString(f39628h);
                if (TextUtils.isEmpty(optString6)) {
                    optString6 = f39601bb;
                }
                str2 = optString6;
            }
            Logger.m26788d(f39535V, "parse Max prefetch response started url=", str, " ,max params = ", aVar.toString());
            a aVar2 = new a(aVar.f39642a, aVar.f39643b, optString4, optString3, optString5, str2);
            if (CreativeInfoManager.m25871a().contains(optString)) {
                String m26050P = m26050P(optString2);
                if (m26050P != null) {
                    Logger.m26788d(f39535V, "parse Max prefetch response ", optString, " ", aVar2.f39643b, " base64 bid response is ", optString2);
                    CreativeInfoManager.m25895a(optString, str, m26050P, map, aVar2);
                } else {
                    Logger.m26788d(f39535V, "parse Max prefetch response ", optString, " bidder ", aVar2.f39643b, ", bid response is clcode ", optString2);
                    this.f39639bo.put(optString2, aVar2);
                }
            } else if (optString2 != null) {
                if (CreativeInfoManager.m25904a(CreativeInfoManager.m25917c(optString), AdNetworkConfiguration.SHOULD_DECODE_BASE64_PREFECT_RECEIVED_BY_APPLOVIN, false)) {
                    try {
                        optString2 = new String(Base64.decode(optString2, 0));
                    } catch (Throwable th) {
                        Logger.m26788d(f39535V, "Exception decoding payload : ", th.getMessage(), th);
                    }
                }
                Logger.m26788d(f39535V, "parse Max prefetch response ", optString, " ", aVar2.f39643b, " bid response is ", optString2);
                CreativeInfoManager.m25895a(optString, str, optString2, map, aVar2);
            } else {
                Logger.m26788d(f39535V, "parse Max prefetch response ", optString, " ", aVar2.f39643b, " bid response empty.");
            }
        }
    }

    /* renamed from: P */
    private static String m26050P(String str) {
        if (str != null) {
            String[] split = str.split("!");
            if (split.length == 2) {
                return new String(Base64.decode(split[1], 0));
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    protected String mo26043a(String str, CreativeInfo creativeInfo) {
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: B */
    protected boolean mo26041B(String str) {
        Logger.m26788d(f39535V, "should follow get url: ", str);
        return str.contains("4.0/ad");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean mo26045b(java.lang.String r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r7 = "&current_retry_attempt="
            int r7 = r6.indexOf(r7)
            r0 = 1
            r1 = 0
            r2 = -1
            if (r7 <= r2) goto L25
            java.lang.String r6 = r6.substring(r1, r7)
            java.lang.String r6 = m26067J(r6)
            java.util.concurrent.ConcurrentHashMap<com.safedk.android.analytics.brandsafety.creatives.i, com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> r7 = r5.f39685F
            com.safedk.android.analytics.brandsafety.creatives.i r2 = new com.safedk.android.analytics.brandsafety.creatives.i
            r2.<init>(r6)
            boolean r7 = r7.containsKey(r2)
            if (r7 == 0) goto L25
        L22:
            r7 = r6
            r6 = 1
            goto L27
        L25:
            r7 = r6
            r6 = 0
        L27:
            if (r6 != 0) goto L3a
            java.lang.String r6 = "4.0/ad"
            boolean r6 = r7.contains(r6)
            if (r6 != 0) goto L3a
            boolean r6 = com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.m25938i(r7)
            if (r6 == 0) goto L38
            goto L3a
        L38:
            r6 = 0
            goto L3c
        L3a:
            r6 = 1
        L3c:
            if (r6 == 0) goto L4c
            java.lang.String r2 = "AppLovinDiscovery"
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "should follow input stream: "
            r3[r1] = r4
            r3[r0] = r7
            com.safedk.android.utils.Logger.m26788d(r2, r3)
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c.mo26045b(java.lang.String, android.os.Bundle):boolean");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public String mo25817c(String str, String str2) {
        return mo25773a(str, str2, (WeakReference<WebView>) null);
    }

    /* renamed from: Q */
    private String m26051Q(String str) {
        Logger.m26788d(f39535V, "get ad ID from resource: url is an html doc");
        Matcher matcher = C5665g.m26873a("window.al_clcode\\s*=\\s*'(.*?)'").matcher(str);
        if (matcher.find() && matcher.groupCount() >= 1) {
            String group = matcher.group(1);
            Logger.m26787d(f39535V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: found ad id using applovin window clcode pattern in html, adId = ", group);
            return group;
        }
        Matcher matcher2 = C5665g.m26873a("\"clcode\"\\s*:\\s*\"(.*?)\"").matcher(str);
        if (matcher2.find() && matcher2.groupCount() >= 1) {
            String group2 = matcher2.group(1);
            Logger.m26787d(f39535V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: found ad id using applovin json clcode pattern in html, adId = ", group2);
            return group2;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25773a(String str, String str2, WeakReference<WebView> weakReference) {
        String m26051Q;
        Logger.printFullVerboseLog(f39535V, "get ad ID from resource started, url: ", str2, ", value: ", str);
        if (str2 != null) {
            try {
                if (C5669k.m26930k(str2)) {
                    String m26051Q2 = m26051Q(str2);
                    if (m26051Q2 != null) {
                        return m26051Q2;
                    }
                } else {
                    String[] split = str2.split("clcode=");
                    if (split.length > 1) {
                        String[] split2 = split[1].split("\"|\\&|&");
                        if (split2.length > 0) {
                            String str3 = split2[0];
                            Logger.m26787d(f39535V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: CI MATCH, adId = ", str3);
                            return str3;
                        }
                    } else {
                        Logger.m26788d(f39535V, "get ad ID from resource: cant split string by clcode, url: ", str2);
                    }
                }
            } catch (Exception e) {
                Logger.m26788d(f39535V, "get ad ID from resource: cant extract ad id from: ", str2, e);
            }
        }
        if (str != null && !str.equals(str2) && C5669k.m26930k(str) && (m26051Q = m26051Q(str)) != null) {
            return m26051Q;
        }
        if (C5669k.m26930k(str)) {
            String m26048D = m26048D(str);
            Logger.m26788d(f39535V, "get ad ID from resource: the banner hash is: ", m26048D);
            if (f39611bl.containsKey(m26048D)) {
                Logger.m26788d(f39535V, "get ad ID from resource: bannerHtmlHash already in sourceToWebviewRef map - bannerHtmlHash=", m26048D);
            }
            if (C5672n.m26976a((Reference<?>) weakReference)) {
                f39611bl.put(m26048D, weakReference);
            } else {
                Logger.m26788d(f39535V, "get ad id from resource - webview is null, not storing bannerHtmlHash in sourceToWebviewRef");
            }
            if (this.f39638bn.containsKey(m26048D)) {
                CreativeInfo creativeInfo = this.f39638bn.get(m26048D);
                if (creativeInfo != null) {
                    String m26313L = creativeInfo.m26313L();
                    Logger.m26787d(f39535V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: CI MATCH! : id = ", m26313L, ", ci : ", creativeInfo.m26346aa());
                    if (f39612bm.containsKey(m26313L)) {
                        Logger.m26788d(f39535V, "get ad ID from resource: ad id already in adIdToSource map - adId=", m26313L);
                    }
                    f39612bm.put(m26313L, m26048D);
                    return m26313L;
                }
                Logger.m26788d(f39535V, "get ad ID from resource: failed to mach by html hash. will try to extract ad id...");
                String a2 = m26071a(C5665g.m26873a("\\\"clcode\\\":\\\"(\\S*?)\\\""), str);
                if (a2 != null) {
                    Logger.m26787d(f39535V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: CI MATCH! : id = ", a2);
                    return a2;
                }
                Logger.m26788d(f39535V, "get ad ID from resource: NO MATCH, can't extract clcode from html");
                return null;
            }
            Logger.m26788d(f39535V, "get ad ID from resource: NO MATCH, putting the banner hash into the sourceToWebviewRef");
            return null;
        }
        Logger.m26788d(f39535V, "get ad ID from resource: NO MATCH, putting the value into sourceToWebviewRef");
        if (C5672n.m26976a((Reference<?>) weakReference)) {
            f39611bl.put(str, weakReference);
            return null;
        }
        Logger.m26788d(f39535V, "get ad id from resource - webview is null, not storing value in sourceToWebviewRef");
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: i */
    public int mo25842i(String str) {
        String mo25817c = mo25817c(str, str);
        if (mo25817c == null) {
            return 0;
        }
        Logger.m26788d(f39535V, String.format("ad id %s, hash code: %s, from webview html: %s, ", mo25817c, Integer.valueOf(mo25817c.hashCode()), str));
        return mo25817c.hashCode();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public AdNetworkDiscovery.WebViewResourceMatchingMethod mo25805b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public Set<String> mo25818c() {
        return new HashSet();
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.c$a */
    public class a {

        /* renamed from: a */
        public String f39642a;

        /* renamed from: b */
        public BrandSafetyEvent.AdFormatType f39643b;

        /* renamed from: c */
        public String f39644c;

        /* renamed from: d */
        public String f39645d;

        /* renamed from: e */
        public String f39646e;

        /* renamed from: f */
        public String f39647f;

        public a(String str, BrandSafetyEvent.AdFormatType adFormatType, String str2, String str3, String str4, String str5) {
            this.f39642a = str;
            this.f39643b = adFormatType;
            this.f39644c = str2;
            this.f39645d = str3;
            this.f39646e = str4;
            this.f39647f = str5;
        }

        public a(C5605c c5605c, String str, BrandSafetyEvent.AdFormatType adFormatType, String str2) {
            this(str, adFormatType, str2, null, null, null);
        }

        public a(C5605c c5605c, String str, BrandSafetyEvent.AdFormatType adFormatType) {
            this(str, adFormatType, null, null, null, null);
        }

        public a(String str) {
            this.f39642a = str;
        }

        public String toString() {
            return "{eventId=" + this.f39642a + ", adFormat=" + this.f39643b + ", placementId=" + this.f39644c + ", creativeId=" + this.f39645d + ", adDomain=" + this.f39646e + '}';
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public CreativeInfo mo25806b(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (this.f39638bn.containsKey(str)) {
                Logger.m26788d(f39535V, "match info started, complex key = ", str, " , banner CIs key set = ", this.f39638bn.keySet());
                CreativeInfo creativeInfo = this.f39638bn.get(str);
                if (creativeInfo == null) {
                    return creativeInfo;
                }
                Logger.m26788d(f39535V, "match info found, banner CI: ", creativeInfo.m26346aa());
                return creativeInfo;
            }
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: i */
    public void mo26063i() {
        super.mo26063i();
        C5663e.m26853a(this.f39638bn, "AppLovinDiscovery:bannerCreativeInfos");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25797a(View view) {
        return m26103g(view);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public boolean mo25812b(View view) {
        return m26104h(view);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: l */
    public RedirectDetails.RedirectType mo25845l(String str) {
        if (str != null) {
            if (str.contains(f39629i)) {
                return RedirectDetails.RedirectType.REDIRECT;
            }
            if (str.contains(f39631k)) {
                return RedirectDetails.RedirectType.EXPAND;
            }
            for (String str2 : f39633m) {
                if (str.startsWith(str2)) {
                    return null;
                }
            }
        }
        return RedirectDetails.RedirectType.REDIRECT;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: m */
    public String mo25846m(String str) {
        if (str != null) {
            if (str.contains(f39629i)) {
                return C5669k.m26921d(str, "n");
            }
            if (str.contains(f39631k)) {
                return null;
            }
        }
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: f */
    public BrandSafetyUtils.AdType mo25834f(View view) {
        if (view instanceof AppLovinAdView) {
            AppLovinAdSize size = ((AppLovinAdView) view).getSize();
            if (size.equals(AppLovinAdSize.BANNER) || size.equals(AppLovinAdSize.LEADER)) {
                return BrandSafetyUtils.AdType.BANNER;
            }
            if (size.equals(AppLovinAdSize.MREC)) {
                return BrandSafetyUtils.AdType.MREC;
            }
            if (size.equals(AppLovinAdSize.INTERSTITIAL)) {
                return BrandSafetyUtils.AdType.INTERSTITIAL;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* renamed from: a */
    public static Bundle m26052a(MaxAd maxAd) {
        Class<?> cls = maxAd.getClass();
        ArrayList<Field> arrayList = new ArrayList();
        do {
            arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
            cls = cls.getSuperclass();
            if (cls == null) {
                break;
            }
        } while (cls.getName().startsWith(C5666h.f41162a));
        String str = null;
        String str2 = null;
        String str3 = null;
        for (Field field : arrayList) {
            field.setAccessible(true);
            try {
                Object obj = field.get(maxAd);
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    if (jSONObject.has("event_id")) {
                        str = jSONObject.getString("event_id");
                    }
                    if (jSONObject.has(f39583ar)) {
                        String m25917c = CreativeInfoManager.m25917c(jSONObject.getString("name"));
                        try {
                            str3 = jSONObject.getString(f39583ar);
                            str2 = m25917c;
                        } catch (IllegalAccessException e) {
                            e = e;
                            str2 = m25917c;
                            Logger.m26790e(f39535V, "extract data from Max ad exception: ", e.getMessage(), e);
                        } catch (Throwable th) {
                            th = th;
                            str2 = m25917c;
                            Logger.m26790e(f39535V, "extract data from Max ad exception: ", th.getMessage(), th);
                        }
                    } else if (jSONObject.has("name")) {
                        String optString = jSONObject.optString("name");
                        if (!TextUtils.isEmpty(optString)) {
                            String m25917c2 = CreativeInfoManager.m25917c(optString);
                            if (CreativeInfoManager.m25904a(m25917c2, AdNetworkConfiguration.SHOULD_SCAN_OBJECT_USING_REFLECTION, false)) {
                                str3 = "";
                                str2 = m25917c2;
                            }
                        }
                    }
                }
                if (str != null && str2 != null && str3 != null) {
                    Logger.m26788d(f39535V, "extract data from Max ad, event ID: ", str, ", sdk: ", str2, ", bid response: ", str3);
                    Bundle bundle = new Bundle();
                    bundle.putString("eventId", str);
                    bundle.putString("sdk", str2);
                    bundle.putString("bidResponse", str3);
                    return bundle;
                }
            } catch (IllegalAccessException e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return null;
    }

    /* renamed from: a */
    protected String m26062a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getJSONObject(f39626f).getString(f39627g);
        } catch (JSONException e) {
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: g */
    public boolean mo25840g(String str) {
        Iterator<String> it = CreativeInfoManager.f39339j.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25774a(String str, String str2, byte[] bArr) {
        if (!mo25840g(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            if (C5669k.m26933n(str2)) {
                JSONObject jSONObject = new JSONObject(str2);
                Logger.printFullVerboseLog(f39535V, "handle on request sent - parsing json. url: ", str, ", content: ", str2);
                if (jSONObject.has(f39602bc)) {
                    Logger.m26788d(f39535V, "handle on request sent - applovin request json has ad info");
                    JSONObject jSONObject2 = jSONObject.getJSONObject(f39602bc);
                    if (jSONObject2.has(f39603bd)) {
                        String string = jSONObject2.getString(f39603bd);
                        Logger.m26788d(f39535V, "handle on request sent - found ad unit id ", string, " inside the request");
                        this.f39640bp.put(str, string);
                        return null;
                    }
                }
            } else {
                Logger.m26788d(f39535V, "handle on request sent - content is not json. content = ", str2);
            }
        } catch (Throwable th) {
            Logger.printFullVerboseLog(f39535V, "handle on request sent - exception occurred: ", th.getMessage());
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: n */
    public boolean mo25847n(String str) {
        if (!f39612bm.containsKey(str)) {
            Logger.m26788d(f39535V, "try reverse matching with ad id - ad id ", str, " is not in the ad id to source keys: ", f39612bm.keySet());
            return false;
        }
        return m26097a(f39612bm.get(str), C5666h.f41162a, f39611bl, this.f39638bn, AbstractC5606d.f39676s);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: o */
    public void mo25848o(String str) {
        String remove = f39612bm.remove(str);
        Logger.m26788d(f39535V, "clean resources started with ad id: ", str, ", and source is: ", remove);
        if (remove != null) {
            f39611bl.remove(remove);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public void mo25831e(String str) {
        try {
            Logger.m26788d(f39535V, "on json object detected started ", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if (str.contains("\"ads\"")) {
                CreativeInfoManager.m25894a(this.f39699U, "@!1:ad_fetch@!", str, (Map<String, List<String>>) null);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39535V, "Exception in json object detected", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public void mo25807b(WebView webView, String str) {
        if (!TextUtils.isEmpty(str) && str.contains(f39608bi) && str.contains(f39607bh)) {
            Logger.m26788d(f39535V, "handle webview response - webview= ", webView, ", calling setOnEndcardDisplayed");
            CreativeInfoManager.m25899a(this.f39699U, BrandSafetyUtils.m25366a((Object) webView), true, "url");
            CreativeInfoManager.m25934f(this.f39699U);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: h */
    public String mo25841h(String str) {
        return m26050P(str);
    }
}
