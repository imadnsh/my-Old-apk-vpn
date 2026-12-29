package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.webkit.WebView;
import com.adjust.sdk.Constants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.C5602c;
import com.safedk.android.analytics.brandsafety.creatives.C5612e;
import com.safedk.android.analytics.brandsafety.creatives.C5616i;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.ProtobufMessageParser;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.UnityAdsCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.C5649b;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5610r extends AbstractC5606d {

    /* renamed from: V */
    private static final String f39895V = "campaign";

    /* renamed from: W */
    private static final String f39896W = "scar-admob";

    /* renamed from: X */
    private static final String f39897X = "programmatic/mraid";

    /* renamed from: Y */
    private static final String f39898Y = "programmatic/mraid-url";

    /* renamed from: Z */
    private static final String f39899Z = "programmatic/vast";

    /* renamed from: aA */
    private static final String f39900aA = "datapts";

    /* renamed from: aB */
    private static final String f39901aB = "hbMeta";

    /* renamed from: aC */
    private static final String f39902aC = "pbDiagnosticEvent";

    /* renamed from: aD */
    private static final String f39903aD = "pbCampaignData";

    /* renamed from: aE */
    private static final String f39904aE = "pbFileCached";

    /* renamed from: aF */
    private static final String f39905aF = "pbHbMeta";

    /* renamed from: aG */
    private static final String f39906aG = "trailerPortraitStreaming";

    /* renamed from: aH */
    private static final String f39907aH = "trailerStreaming";

    /* renamed from: aI */
    private static final String f39908aI = "width";

    /* renamed from: aJ */
    private static final String f39909aJ = "height";

    /* renamed from: aM */
    private static final String f39912aM = "/events/v2/";

    /* renamed from: aN */
    private static final String f39913aN = "/v1/events/";

    /* renamed from: aO */
    private static final String f39914aO = "unity3d.com/brands";

    /* renamed from: aP */
    private static final String f39915aP = "unity3d.com/operative";

    /* renamed from: aQ */
    private static final String f39916aQ = "unity3d.com/impression";

    /* renamed from: aR */
    private static final String f39917aR = "com.unity3d.ads";

    /* renamed from: aS */
    private static final String f39918aS = "{\"1\":[\"adData\",\"string\"]}";

    /* renamed from: aT */
    private static final String f39919aT = "{\"1\":{\"4\":{\"1\":[\"adData\",\"string\"]}}}";

    /* renamed from: aU */
    private static final String f39920aU = "{\"1\":[\"contentId\",\"string\"]}";

    /* renamed from: aV */
    private static final String f39921aV = "JS";

    /* renamed from: aW */
    private static final String f39922aW = "IC";

    /* renamed from: aX */
    private static final String f39923aX = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{if(typeof window.webkit.messageHandlers.safedkDebug.postMessage===\"function\"){window.webkit.messageHandlers.safedkDebug.postMessage(message)}else{console.log(\"SafeDKWebApInterface safedkDebug object missing\")}}catch(error){}};var printError=function(error){try{if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface safedkNoSamplingExc object missing\")}}catch(error){}};var addPrivacyWindowObserver=function(){try{var privacyElement=document.getElementById(\"privacy\");var protobufPrivacyElement=null;if(!privacyElement){privacyElement=document.getElementById(\"privacy-settings\");if(!privacyElement){var protobufPrivacyScreens=document.querySelectorAll(\"[aria-label='privacy:screen']\");if(protobufPrivacyScreens&&protobufPrivacyScreens.length>0){log(\"requestNoSampling protobufPrivacyScreens found\");protobufPrivacyElement=protobufPrivacyScreens[0]}else{privacyElement=document.querySelector('button[aria-label=\"Privacy\"]')}}}if(privacyElement){if(privacyElement.style&&privacyElement.style.visibility){var element_style_visibility=privacyElement.style.visibility;if(element_style_visibility==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){log(\"requestNoSampling addPrivacyWindowObserver\");window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}else{if(privacyElement.safedkPrivacyDialogObserver!=true){privacyElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){try{mutations.forEach(function(mutation){try{switch(mutation.type){case\"attributes\":if(getComputedStyle(mutation.target).visibility==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){log(\"requestNoSampling addPrivacyWindowObserver MutationObserver\");window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}break}}catch(error){printError(error)}})}catch(error){printError(error)}});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"style\"]};observer.observe(privacyElement,config)}catch(error){printError(error)}}}}}else if(protobufPrivacyElement){if(protobufPrivacyElement.hasAttribute(\"open\")){log(\"requestNoSampling protobufPrivacyElement opened\");if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){log(\"requestNoSampling addPrivacyWindowObserver protobuf\");window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}else{log(\"requestNoSampling protobufPrivacyElement hidden\");if(protobufPrivacyElement.safedkPrivacyDialogObserver!=true){protobufPrivacyElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){try{mutations.forEach(function(mutation){try{switch(mutation.type){case\"attributes\":if(mutation.target.hasAttribute(\"open\")){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){log(\"requestNoSampling addPrivacyWindowObserver MutationObserver protobuf\");window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}break}}catch(error){printError(error)}})}catch(error){printError(error)}});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"open\"]};observer.observe(protobufPrivacyElement,config)}catch(error){printError(error)}}}}}catch(error){printError(error)}};var processVideoButtons=function(){try{var buttons=document.getElementsByTagName(\"BUTTON\");var closeVideoButton=null;var resumeVideoButton=null;if(buttons&&buttons.length>0){for(let i=0;i<buttons.length;i++){let buttonText=buttons[i].textContent;if(buttonText===\"CLOSE VIDEO\"){closeVideoButton=buttons[i]}else if(buttonText===\"RESUME VIDEO\"){resumeVideoButton=buttons[i]}if(closeVideoButton&&resumeVideoButton)break}}if(closeVideoButton&&resumeVideoButton&&closeVideoButton.parentElement===resumeVideoButton.parentElement){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){log(\"requestNoSampling processVideoButtons\");window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}}catch(error){printError(error)}};var addCloseThisAdObserver=function(){try{var closeAdDialogElement=null;var rewardedDefaultViewElement=document.getElementById(\"rewarded-default-view\");if(rewardedDefaultViewElement){var rewardedSpeedBumpCollection=rewardedDefaultViewElement.getElementsByClassName(\"rewarded-speed-bump\");if(rewardedSpeedBumpCollection&&rewardedSpeedBumpCollection.length==1){closeAdDialogElement=rewardedSpeedBumpCollection[0]}}else{closeAdDialogElement=document.getElementById(\"dialog_wrapper\")}if(closeAdDialogElement){var closeAdDialogElementStyle=getComputedStyle(closeAdDialogElement);if(closeAdDialogElementStyle&&closeAdDialogElementStyle.visibility==\"visible\"&&closeAdDialogElementStyle.opacity>0){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){log(\"requestNoSampling addCloseThisAdObserver\");window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}else{if(closeAdDialogElement.safedkCloseThisAdDialogObserver!=true){closeAdDialogElement.safedkCloseThisAdDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":if(mutation.target.className==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){log(\"requestNoSampling addCloseThisAdObserver MutationObserver\");window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"class\"]};observer.observe(closeAdDialogElement,config)}catch(error){printError(error)}}}}}catch(error){printError(error)}};var detectAgeVerificationPage=function(){try{if(document.getElementById(\"age-gate\")){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}else{}}catch(error){printError(error)}};addPrivacyWindowObserver();addCloseThisAdObserver();detectAgeVerificationPage();processVideoButtons();try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];if(node&&node.nodeName!=\"#text\"){addPrivacyWindowObserver();detectAgeVerificationPage();processVideoButtons()}}if(mutation.type===\"attributes\"){addPrivacyWindowObserver();detectAgeVerificationPage();processVideoButtons()}addCloseThisAdObserver()})});var config={childList:true,subtree:true,attributes:true};observer.observe(document,config)}catch(error){printError(error)}})();\n";

    /* renamed from: aZ */
    private static final int f39924aZ = 30;

    /* renamed from: aa */
    private static final String f39925aa = "programmatic/vast-vpaid";

    /* renamed from: ab */
    private static final String f39926ab = "programmatic/banner-html";

    /* renamed from: ac */
    private static final String f39927ac = "protobuf";

    /* renamed from: ad */
    private static final String f39928ad = "placements";

    /* renamed from: ae */
    private static final String f39929ae = "placementsV2";

    /* renamed from: af */
    private static final String f39930af = "mediaId";

    /* renamed from: ag */
    private static final String f39931ag = "placementMeta";

    /* renamed from: ah */
    private static final String f39932ah = "rs";

    /* renamed from: ai */
    private static final String f39933ai = "id";

    /* renamed from: aj */
    private static final String f39934aj = "allowSkip";

    /* renamed from: ak */
    private static final String f39935ak = "auctionId";

    /* renamed from: al */
    private static final String f39936al = "creativeId";

    /* renamed from: am */
    private static final String f39937am = "bundleId";

    /* renamed from: an */
    private static final String f39938an = "placementId";

    /* renamed from: ao */
    private static final String f39939ao = "unityCreativeId";

    /* renamed from: ap */
    private static final String f39940ap = "endScreenUrl";

    /* renamed from: aq */
    private static final String f39941aq = "data";

    /* renamed from: ar */
    private static final String f39942ar = "tracking";

    /* renamed from: as */
    private static final String f39943as = "trackingTemplates";

    /* renamed from: at */
    private static final String f39944at = "buyerID";

    /* renamed from: au */
    private static final String f39945au = "dspId";

    /* renamed from: av */
    private static final String f39946av = "advertiserDomain";

    /* renamed from: aw */
    private static final String f39947aw = "events";

    /* renamed from: ay */
    private static final String f39949ay = "urlIndices";

    /* renamed from: az */
    private static final String f39950az = "params";

    /* renamed from: b */
    public static final String f39951b = "admob-video";

    /* renamed from: bk */
    private static String f39962bk = null;

    /* renamed from: bl */
    private static WeakReference<WebView> f39963bl = null;

    /* renamed from: c */
    public static final String f39966c = "admob-display";

    /* renamed from: d */
    public static final String f39967d = "admob-banner";

    /* renamed from: e */
    public static final String f39968e = "com.unity3d.services.core.webview.bridge.WebViewBridgeInterface";

    /* renamed from: f */
    public static final String f39969f = "com.unity3d.ads.adplayer.model.WebViewBridgeInterface";

    /* renamed from: g */
    private static final String f39970g = "UnityAdsDiscovery";

    /* renamed from: h */
    private static final String f39971h = "media";

    /* renamed from: i */
    private static final String f39972i = "content";

    /* renamed from: j */
    private static final String f39973j = "appStoreId";

    /* renamed from: k */
    private static final String f39974k = "clickUrl";

    /* renamed from: l */
    private static final String f39975l = "appDownloadUrl";

    /* renamed from: m */
    private static final String f39976m = "contentType";

    /* renamed from: n */
    private static final String f39977n = "portraitCreativeId";

    /* renamed from: o */
    private static final String f39978o = "trailerDownloadable";

    /* renamed from: p */
    private static final String f39979p = "trailerPortraitDownloadable";

    /* renamed from: q */
    private static final String f39980q = "mraidUrl";

    /* renamed from: aY */
    private final ConcurrentHashMap<String, Boolean> f39981aY;

    /* renamed from: ax */
    private static final String[] f39948ax = {"start", "impression"};

    /* renamed from: aK */
    private static final String f39910aK = "gateway.unityads.unity3d.com/v";

    /* renamed from: aL */
    private static final Set<String> f39911aL = new HashSet(Arrays.asList("auction.unityads.unity3d.com/v", "auction.unityads.unity.cn/v", "auction-load.unityads.unity3d.com/v", "auction-load.unityads.unity.cn/v", "auction-banner.unityads.unity3d.com/v", "auction-load-tpsc.unityads.unity3d.com/v", f39910aK));

    /* renamed from: ba */
    private static final ConcurrentHashMap<String, CreativeInfo> f39952ba = new ConcurrentHashMap<>();

    /* renamed from: bb */
    private static final ConcurrentHashMap<String, CreativeInfo> f39953bb = new LimitedConcurrentHashMap(30);

    /* renamed from: bc */
    private static final ConcurrentHashMap<String, CreativeInfo> f39954bc = new ConcurrentHashMap<>();

    /* renamed from: bd */
    private static final ConcurrentHashMap<String, CreativeInfo> f39955bd = new ConcurrentHashMap<>();

    /* renamed from: be */
    private static final ConcurrentHashMap<String, CreativeInfo> f39956be = new ConcurrentHashMap<>();

    /* renamed from: bf */
    private static final ConcurrentHashMap<String, CreativeInfo> f39957bf = new ConcurrentHashMap<>();

    /* renamed from: bg */
    private static final ConcurrentHashMap<String, a> f39958bg = new LimitedConcurrentHashMap(30);

    /* renamed from: bh */
    private static final ConcurrentHashMap<String, String> f39959bh = new LimitedConcurrentHashMap(30);

    /* renamed from: bi */
    private static final ConcurrentHashMap<String, WeakReference<WebView>> f39960bi = new LimitedConcurrentHashMap(30);

    /* renamed from: bj */
    private static final SimpleConcurrentHashSet<String> f39961bj = new SimpleConcurrentHashSet<>();

    /* renamed from: bm */
    private static String f39964bm = null;

    /* renamed from: bn */
    private static final Set<String> f39965bn = new HashSet();

    public C5610r() {
        super("com.unity3d.ads", f39970g);
        this.f39981aY = new ConcurrentHashMap<>();
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.f39684E.m25996b(AdNetworkConfiguration.JS_PRIVACY_BUTTON_CLICK_DETECTION_SCRIPT, f39923aX);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_BIDDING_INTERSTITIAL_IMPRESSION_MATCHING_BY_MAX, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_INJECT_JS_TO_WEBVIEWS_NOT_YET_ATTACHED_TO_ACTIVITY, true);
        this.f39684E.m25997b(AdNetworkConfiguration.DONT_REPORT_WEBVIEW_RESOURCE_LIST_IF_NO_CI, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_DECODE_AD_TAG_TWICE, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_MRECS, true);
        this.f39684E.m25997b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_DIFFERENT_ADS_IN_CROSS_ORIGIN_IFRAMES, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.CLEAR_FULLSCREEN_PENDING_CANDIDATES_ON_DID_FAIL_DISPLAY, true);
        this.f39684E.m25997b(AdNetworkConfiguration.STORE_DECODED_QUESTION_MARK_IN_VIV_URL_LIST, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_CHECK_ACTIVITY_CLICK_FOR_REDIRECTS, true);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    protected List<CreativeInfo> mo26044a(String str, String str2, Map<String, List<String>> map, C5605c.a aVar, byte[] bArr) throws JSONException {
        String str3;
        IllegalArgumentException illegalArgumentException;
        boolean z;
        String str4;
        byte[] decode;
        String str5;
        boolean z2;
        String str6;
        Iterator<String> it;
        JSONObject jSONObject;
        ArrayList arrayList;
        String str7;
        String str8;
        char c;
        char c2;
        char c3;
        IllegalArgumentException illegalArgumentException2;
        Throwable th;
        String next;
        JSONObject jSONObject2;
        String optString;
        String optString2;
        JSONObject jSONObject3;
        String m26188b;
        int i;
        JSONArray jSONArray;
        Object[] objArr = new Object[6];
        char c4 = 0;
        objArr[0] = "generate info started, url: ";
        char c5 = 1;
        objArr[1] = str;
        int i2 = 2;
        objArr[2] = ", content size: ";
        objArr[3] = str2 == null ? "null" : Integer.valueOf(str2.length());
        objArr[4] = ", headers: ";
        objArr[5] = map;
        Logger.m26788d(f39970g, objArr);
        String str9 = null;
        if (C5672n.m27022u(str)) {
            Logger.m26788d(f39970g, "generate info - bufferValue is binary for url ", str, ", skipping");
            return null;
        }
        if (C5672n.m27015n(str2)) {
            str6 = str2;
            z2 = false;
        } else {
            try {
                str3 = new String(Base64.decode(str2, 0));
            } catch (IllegalArgumentException e) {
                Logger.m26788d(f39970g, "generate info - failed to decode Base64 buffer: ", e.getMessage());
                str3 = str2;
            }
            if (str3 == null || !C5672n.m27015n(str3)) {
                str3 = C5672n.m27027z(str3);
            }
            if (str3 != null && !C5672n.m27015n(str3)) {
                try {
                    str3 = new String(Base64.decode(str3, 0));
                } catch (IllegalArgumentException e2) {
                    Logger.m26788d(f39970g, "generate info - failed to decode Base64 buffer (decoded): ", e2.getMessage());
                }
            }
            if (str3 == null || !C5672n.m27015n(str3)) {
                try {
                    if (str.contains(f39910aK)) {
                        str4 = f39919aT;
                        decode = bArr;
                    } else {
                        str4 = f39918aS;
                        decode = Base64.decode(str2, 0);
                    }
                    JSONObject m25947a = ProtobufMessageParser.m25947a(decode, str4);
                    if (m25947a.has("adData")) {
                        Logger.printFullVerboseLog(f39970g, "generate info - protobuf: ", m25947a);
                        try {
                            str5 = m25947a.getString("adData");
                            z = true;
                        } catch (IllegalArgumentException e3) {
                            illegalArgumentException = e3;
                            z = true;
                            Logger.m26788d(f39970g, "generate info - failed to decode protobuf buffer: ", illegalArgumentException.getMessage());
                            if (str3 != null) {
                            }
                            Logger.m26788d(f39970g, "generate info - not a valid JSON string, skipping");
                            return null;
                        }
                    } else {
                        str5 = str3;
                        z = false;
                    }
                    str3 = str5;
                } catch (IllegalArgumentException e4) {
                    illegalArgumentException = e4;
                    z = false;
                }
            } else {
                z = false;
            }
            if (str3 != null || !C5672n.m27015n(str3)) {
                Logger.m26788d(f39970g, "generate info - not a valid JSON string, skipping");
                return null;
            }
            Logger.printFullVerboseLog(f39970g, "generate info - Base64 decoded json : ", str3);
            z2 = z;
            str6 = str3;
        }
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject4 = new JSONObject(str6);
        JSONObject optJSONObject = jSONObject4.optJSONObject("media");
        if (optJSONObject == null) {
            Logger.m26788d(f39970g, "generate info - can't find media block");
            return null;
        }
        JSONObject optJSONObject2 = jSONObject4.optJSONObject("placements");
        if (optJSONObject2 == null) {
            optJSONObject2 = jSONObject4.optJSONObject(f39929ae);
        }
        JSONObject jSONObject5 = optJSONObject2;
        if (jSONObject5 == null) {
            Logger.m26788d(f39970g, "generate info - can't find placements block");
            return null;
        }
        ArrayList<String> m26181a = m26181a(jSONObject4);
        Iterator<String> keys = jSONObject5.keys();
        Logger.m26788d(f39970g, "generate info - placements: ", jSONObject5);
        while (keys.hasNext()) {
            try {
                try {
                    try {
                        next = keys.next();
                        jSONObject2 = jSONObject5.getJSONObject(next);
                        optString = jSONObject2.optString(f39901aB, str9);
                        optString2 = jSONObject2.optString(f39932ah, str9);
                    } catch (IllegalArgumentException e5) {
                        e = e5;
                        it = keys;
                        jSONObject = jSONObject5;
                        arrayList = arrayList2;
                        str7 = str6;
                        str8 = str9;
                        c2 = 2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    it = keys;
                    jSONObject = jSONObject5;
                    arrayList = arrayList2;
                    str7 = str6;
                    str8 = str9;
                    c2 = 2;
                }
            } catch (IllegalArgumentException e6) {
                it = keys;
                jSONObject = jSONObject5;
                arrayList = arrayList2;
                str7 = str6;
                str8 = str9;
                c = 3;
                c2 = 2;
                c3 = 1;
                illegalArgumentException2 = e6;
            }
            try {
                Object[] objArr2 = new Object[i2];
                objArr2[c4] = "generate info - rs: ";
                objArr2[c5] = optString2;
                Logger.m26788d(f39970g, objArr2);
                JSONArray optJSONArray = jSONObject2.optJSONArray(f39942ar);
                if (optJSONArray != null) {
                    int i3 = 0;
                    m26188b = null;
                    jSONObject3 = null;
                    while (i3 < optJSONArray.length()) {
                        try {
                            JSONObject optJSONObject3 = optJSONArray.optJSONObject(i3);
                            m26188b = m26188b(optJSONObject3);
                            i3++;
                            jSONObject3 = optJSONObject3;
                        } catch (IllegalArgumentException e7) {
                            illegalArgumentException2 = e7;
                            it = keys;
                            jSONObject = jSONObject5;
                            arrayList = arrayList2;
                            str7 = str6;
                            c = 3;
                            c2 = 2;
                            str8 = null;
                            c3 = 1;
                            Object[] objArr3 = new Object[5];
                            objArr3[0] = "generate info - error decoding url: ";
                            objArr3[c3] = str7;
                            objArr3[c2] = ", error: ";
                            objArr3[c] = illegalArgumentException2.getMessage();
                            objArr3[4] = illegalArgumentException2;
                            Logger.m26788d(f39970g, objArr3);
                            str9 = str8;
                            keys = it;
                            jSONObject5 = jSONObject;
                            arrayList2 = arrayList;
                            str6 = str7;
                            i2 = 2;
                            c5 = 1;
                            c4 = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            it = keys;
                            jSONObject = jSONObject5;
                            arrayList = arrayList2;
                            str7 = str6;
                            c2 = 2;
                            str8 = null;
                            c3 = 1;
                            Object[] objArr4 = new Object[3];
                            objArr4[0] = "generate info - error parsing ";
                            objArr4[c3] = th.getMessage();
                            objArr4[c2] = th;
                            Logger.m26788d(f39970g, objArr4);
                            str9 = str8;
                            keys = it;
                            jSONObject5 = jSONObject;
                            arrayList2 = arrayList;
                            str6 = str7;
                            i2 = 2;
                            c5 = 1;
                            c4 = 0;
                        }
                    }
                } else {
                    JSONObject optJSONObject4 = jSONObject2.optJSONObject(f39942ar);
                    jSONObject3 = optJSONObject4;
                    m26188b = m26188b(optJSONObject4);
                }
                Object[] objArr5 = new Object[i2];
                objArr5[c4] = "generate info - processing start/import tracking events, datapts: ";
                objArr5[c5] = m26188b;
                Logger.m26788d(f39970g, objArr5);
                if (jSONObject2.has(f39930af)) {
                    BrandSafetyEvent.AdFormatType adFormatType = aVar != null ? aVar.f39643b : null;
                    if (jSONObject2.get(f39930af).getClass().getName().equals(String.class.getName())) {
                        String string = jSONObject2.getString(f39930af);
                        Object[] objArr6 = new Object[i2];
                        objArr6[c4] = "generate info - media ID (single value): ";
                        objArr6[c5] = string;
                        Logger.m26788d(f39970g, objArr6);
                        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(optString2)) {
                            it = keys;
                            jSONObject = jSONObject5;
                            arrayList = arrayList2;
                            str7 = str6;
                            str8 = null;
                        } else {
                            it = keys;
                            jSONObject = jSONObject5;
                            arrayList = arrayList2;
                            str7 = str6;
                            str8 = null;
                            c2 = 2;
                            c3 = 1;
                            try {
                                m26187a(arrayList2, optJSONObject, next, string, optString2, m26188b, optString, adFormatType, jSONObject3, m26181a, z2);
                            } catch (IllegalArgumentException e8) {
                                e = e8;
                                illegalArgumentException2 = e;
                                c = 3;
                                Object[] objArr32 = new Object[5];
                                objArr32[0] = "generate info - error decoding url: ";
                                objArr32[c3] = str7;
                                objArr32[c2] = ", error: ";
                                objArr32[c] = illegalArgumentException2.getMessage();
                                objArr32[4] = illegalArgumentException2;
                                Logger.m26788d(f39970g, objArr32);
                                str9 = str8;
                                keys = it;
                                jSONObject5 = jSONObject;
                                arrayList2 = arrayList;
                                str6 = str7;
                                i2 = 2;
                                c5 = 1;
                                c4 = 0;
                            } catch (Throwable th4) {
                                th = th4;
                                th = th;
                                Object[] objArr42 = new Object[3];
                                objArr42[0] = "generate info - error parsing ";
                                objArr42[c3] = th.getMessage();
                                objArr42[c2] = th;
                                Logger.m26788d(f39970g, objArr42);
                                str9 = str8;
                                keys = it;
                                jSONObject5 = jSONObject;
                                arrayList2 = arrayList;
                                str6 = str7;
                                i2 = 2;
                                c5 = 1;
                                c4 = 0;
                            }
                        }
                    } else {
                        it = keys;
                        jSONObject = jSONObject5;
                        arrayList = arrayList2;
                        str7 = str6;
                        str8 = null;
                        JSONArray optJSONArray2 = jSONObject2.optJSONArray(f39930af);
                        Logger.m26788d(f39970g, "generate info - media ID (array): ", optJSONArray2);
                        if (optJSONArray2 != null) {
                            int i4 = 0;
                            while (i4 < optJSONArray2.length()) {
                                String string2 = optJSONArray2.getString(i4);
                                Logger.m26788d(f39970g, "generate info - processing media ID: ", string2);
                                if (TextUtils.isEmpty(string2)) {
                                    i = i4;
                                    jSONArray = optJSONArray2;
                                } else {
                                    i = i4;
                                    jSONArray = optJSONArray2;
                                    m26187a(arrayList, optJSONObject, next, string2, optString2, m26188b, optString, adFormatType, jSONObject3, m26181a, z2);
                                }
                                i4 = i + 1;
                                optJSONArray2 = jSONArray;
                            }
                        }
                    }
                } else {
                    it = keys;
                    jSONObject = jSONObject5;
                    arrayList = arrayList2;
                    str7 = str6;
                    str8 = null;
                }
            } catch (IllegalArgumentException e9) {
                e = e9;
                it = keys;
                jSONObject = jSONObject5;
                arrayList = arrayList2;
                str7 = str6;
                c2 = 2;
                str8 = null;
                c3 = 1;
                illegalArgumentException2 = e;
                c = 3;
                Object[] objArr322 = new Object[5];
                objArr322[0] = "generate info - error decoding url: ";
                objArr322[c3] = str7;
                objArr322[c2] = ", error: ";
                objArr322[c] = illegalArgumentException2.getMessage();
                objArr322[4] = illegalArgumentException2;
                Logger.m26788d(f39970g, objArr322);
                str9 = str8;
                keys = it;
                jSONObject5 = jSONObject;
                arrayList2 = arrayList;
                str6 = str7;
                i2 = 2;
                c5 = 1;
                c4 = 0;
            } catch (Throwable th5) {
                th = th5;
                it = keys;
                jSONObject = jSONObject5;
                arrayList = arrayList2;
                str7 = str6;
                c2 = 2;
                str8 = null;
                c3 = 1;
                th = th;
                Object[] objArr422 = new Object[3];
                objArr422[0] = "generate info - error parsing ";
                objArr422[c3] = th.getMessage();
                objArr422[c2] = th;
                Logger.m26788d(f39970g, objArr422);
                str9 = str8;
                keys = it;
                jSONObject5 = jSONObject;
                arrayList2 = arrayList;
                str6 = str7;
                i2 = 2;
                c5 = 1;
                c4 = 0;
            }
            str9 = str8;
            keys = it;
            jSONObject5 = jSONObject;
            arrayList2 = arrayList;
            str6 = str7;
            i2 = 2;
            c5 = 1;
            c4 = 0;
        }
        return arrayList2;
    }

    /* renamed from: a */
    private ArrayList<String> m26181a(JSONObject jSONObject) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (jSONObject == null) {
            Logger.m26788d(f39970g, "unity - extract tracking templates - json root is null");
            return arrayList;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray(f39943as);
        if (optJSONArray == null) {
            Logger.m26788d(f39970g, "unity - extract tracking templates - tracking templates are null");
            return arrayList;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            try {
                arrayList.add(optJSONArray.getString(i));
            } catch (JSONException e) {
                Logger.m26788d(f39970g, "unity - extract tracking templates - exception occurred: with message\n", e);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private String m26188b(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        if (jSONObject == null) {
            Logger.m26788d(f39970g, "unity - extractDataPts - tracking is null");
            return null;
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("events");
        if (optJSONObject2 == null) {
            Logger.m26788d(f39970g, "unity - extractDataPts - events is null");
            return null;
        }
        for (String str : f39948ax) {
            JSONObject optJSONObject3 = optJSONObject2.optJSONObject(str);
            if (optJSONObject3 != null && (optJSONObject = optJSONObject3.optJSONObject("params")) != null && (optString = optJSONObject.optString(f39900aA, null)) != null) {
                return optString;
            }
        }
        Logger.m26788d(f39970g, "unity - extractDataPts - did not find datapts");
        return null;
    }

    /* renamed from: a */
    private ArrayList<Integer> m26182a(JSONObject jSONObject, String str) {
        HashSet hashSet = new HashSet();
        if (jSONObject == null) {
            Logger.m26788d(f39970g, "unity - extract tracking template indices - tracking is null for media id: ", str);
            return new ArrayList<>();
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("events");
        if (optJSONObject == null) {
            Logger.m26788d(f39970g, "unity - extract tracking template indices - events are null for media id: ", str);
            return new ArrayList<>();
        }
        try {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (optJSONObject.get(next) instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) optJSONObject.get(next);
                    if (jSONObject2.has(f39949ay)) {
                        JSONArray optJSONArray = jSONObject2.optJSONArray(f39949ay);
                        for (int i = 0; optJSONArray != null && i < optJSONArray.length(); i++) {
                            hashSet.add(Integer.valueOf(optJSONArray.getInt(i)));
                        }
                    }
                }
            }
            return new ArrayList<>(hashSet);
        } catch (JSONException e) {
            Logger.m26788d(f39970g, "unity - extract tracking template indices - exception occurred for media: ", str, " with message\n", e);
            return new ArrayList<>(hashSet);
        }
    }

    /* renamed from: a */
    private ArrayList<String> m26180a(ArrayList<String> arrayList, ArrayList<Integer> arrayList2) {
        ArrayList<String> arrayList3 = new ArrayList<>();
        Iterator<Integer> it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(arrayList.get(it.next().intValue()));
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0323  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m26187a(java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> r24, org.json.JSONObject r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, com.safedk.android.analytics.events.BrandSafetyEvent.AdFormatType r31, org.json.JSONObject r32, java.util.ArrayList<java.lang.String> r33, boolean r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5610r.m26187a(java.util.List, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.safedk.android.analytics.events.BrandSafetyEvent$AdFormatType, org.json.JSONObject, java.util.ArrayList, boolean):void");
    }

    /* renamed from: a */
    private void m26184a(List<CreativeInfo> list, String str, int i, JSONObject jSONObject, ArrayList<String> arrayList) {
        if (list.size() == 0) {
            return;
        }
        ArrayList<Integer> m26182a = m26182a(jSONObject, str);
        Logger.m26788d(f39970g, "generate info - for media id: ", str, " url indices are: ", m26182a);
        ArrayList<String> m26180a = m26180a(arrayList, m26182a);
        String str2 = null;
        String str3 = null;
        String str4 = null;
        for (int i2 = i; i2 < list.size(); i2++) {
            CreativeInfo creativeInfo = list.get(i2);
            creativeInfo.mo26366b((List<String>) m26180a);
            if (str3 == null) {
                str3 = creativeInfo.m26317P();
            }
            if (str4 == null) {
                str4 = creativeInfo.mo26400o();
            }
        }
        if (str3 == null || str4 == null) {
            Iterator<String> it = m26180a.iterator();
            while (it.hasNext()) {
                Map<String, String> m26910a = C5669k.m26910a(C5669k.m26926g(it.next()), false);
                if (m26910a != null) {
                    for (String str5 : m26910a.keySet()) {
                        if (str3 != null && str4 != null) {
                            break;
                        }
                        if (str5.equals(f39945au) && str3 == null) {
                            str3 = m26910a.get(str5);
                        }
                        if (str5.equals(f39946av) && str4 == null) {
                            str4 = m26910a.get(str5);
                        }
                        if (str5.equals(f39944at) && str2 == null) {
                            str2 = m26910a.get(str5);
                        }
                    }
                    if (str3 != null && str4 != null) {
                        break;
                    }
                }
            }
        }
        if (str3 == null) {
            str3 = str2;
        }
        for (int i3 = i; i3 < list.size(); i3++) {
            CreativeInfo creativeInfo2 = list.get(i3);
            if (str3 != null) {
                creativeInfo2.m26396m(str3);
            }
            if (str4 != null) {
                creativeInfo2.m26389i(str4);
            }
        }
        Logger.m26788d(f39970g, "generate info - for media id: ", str, " dsps are: ", list.get(list.size() - 1).m26404q());
    }

    /* renamed from: a */
    private UnityAdsCreativeInfo m26179a(String str, String str2, String str3, BrandSafetyEvent.AdFormatType adFormatType, String str4, String str5, String str6) {
        String F;
        UnityAdsCreativeInfo unityAdsCreativeInfo = new UnityAdsCreativeInfo(str3, str2, null, null, null, str4, null, adFormatType, str, this.f39687I, null, str6, null);
        String m26926g = C5669k.m26926g(str5);
        Matcher matcher = C5612e.m26211b().matcher(m26926g);
        boolean find = matcher.find();
        if (find) {
            m26926g = m26926g.substring(matcher.start(), matcher.end());
        }
        Logger.m26788d(f39970g, "generate info - get html and is matched? ", Boolean.valueOf(find));
        Logger.m26788d(f39970g, "generate info - ad content added for ad id: ", str3);
        f39959bh.put(str3, m26926g.replaceAll("\\s+", ""));
        synchronized (f39957bf) {
            f39957bf.put(str3, unityAdsCreativeInfo);
        }
        unityAdsCreativeInfo.mo26366b((List<String>) C5672n.m27007f(m26926g));
        if (unityAdsCreativeInfo.m26314M() == null && (F = m26065F(m26926g)) != null) {
            unityAdsCreativeInfo.m26339a(F, true);
        }
        return unityAdsCreativeInfo;
    }

    /* renamed from: a */
    private void m26186a(List<CreativeInfo> list, String str, String str2, String str3, BrandSafetyEvent.AdFormatType adFormatType, String str4, String str5, String str6) {
        UnityAdsCreativeInfo unityAdsCreativeInfo = new UnityAdsCreativeInfo(str3, str2, null, null, null, str4, null, adFormatType, str, this.f39687I, null, str6, null);
        if (m26087a((CreativeInfo) unityAdsCreativeInfo, (String) null, str5, true) != null) {
            list.add(unityAdsCreativeInfo);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    protected String mo26043a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    /* renamed from: a */
    private void m26185a(List<CreativeInfo> list, String str, String str2, BrandSafetyEvent.AdFormatType adFormatType, String str3, String str4, String str5, String str6, String str7) throws JSONException {
        String str8;
        String str9;
        String optString;
        UnityAdsCreativeInfo unityAdsCreativeInfo;
        String str10;
        JSONObject jSONObject = new JSONObject(str4);
        Logger.m26788d(f39970g, "parse comet campaign prefetch - ad info: ", jSONObject);
        String optString2 = jSONObject.optString("id");
        String optString3 = jSONObject.optString(f39973j);
        String optString4 = jSONObject.has(f39975l) ? jSONObject.optString(f39975l) : jSONObject.getString(f39974k);
        if (jSONObject.has("creativeId")) {
            str8 = jSONObject.getString("creativeId");
        } else {
            Logger.m26788d(f39970g, "parse comet campaign prefetch - cannot find value for key '", "creativeId", "'");
            str8 = null;
        }
        String optString5 = jSONObject.optString(f39980q, "");
        String optString6 = jSONObject.optString(f39940ap, "");
        String str11 = TextUtils.isEmpty(optString6) ? optString5 : optString6;
        if (!TextUtils.isEmpty(optString5)) {
            Logger.m26788d(f39970g, "parse comet campaign prefetch - playable ad creative ID: ", str8, ", playable url: ", optString5, ", click url: ", optString4);
            str9 = str11;
            UnityAdsCreativeInfo unityAdsCreativeInfo2 = new UnityAdsCreativeInfo(str2, str8, optString4, null, optString5, str3, null, adFormatType, str, this.f39687I, str5, str6, str9);
            unityAdsCreativeInfo2.mo26366b(Arrays.asList(optString5));
            unityAdsCreativeInfo = unityAdsCreativeInfo2;
            str10 = null;
            optString = null;
        } else {
            str9 = str11;
            optString = jSONObject.optString(f39979p, "");
            String optString7 = jSONObject.optString(f39978o, "");
            String optString8 = jSONObject.optString(f39906aG, "");
            Logger.m26788d(f39970g, "parse comet campaign prefetch - streaming portrait video url: ", optString8);
            Logger.m26788d(f39970g, "parse comet campaign prefetch - streaming video url: ", jSONObject.optString(f39907aH, null));
            Logger.m26788d(f39970g, "parse comet campaign prefetch - generate info video url: ", optString7, ", portrait video url:", optString);
            String optString9 = jSONObject.optString(f39977n, null);
            Logger.m26788d(f39970g, "parse comet campaign prefetch - creative ID: ", str8, " click URL: ", optString4, " video URL: ", optString7);
            unityAdsCreativeInfo = r15;
            UnityAdsCreativeInfo unityAdsCreativeInfo3 = new UnityAdsCreativeInfo(str2, str8, optString4, optString7, null, str3, null, adFormatType, str, this.f39687I, str5, str6, str9);
            unityAdsCreativeInfo.m26455c(optString9, optString);
            if (!TextUtils.isEmpty(optString)) {
                unityAdsCreativeInfo.mo26366b(Arrays.asList(optString));
            }
            unityAdsCreativeInfo.m26448a(optString8);
            str10 = optString7;
        }
        if (optString3 != null) {
            unityAdsCreativeInfo.m26405q(optString3);
        }
        if (!TextUtils.isEmpty(optString2)) {
            Logger.m26788d(f39970g, "parse comet campaign prefetch - add mapping for content ID: ", optString2);
            f39956be.put(optString2, unityAdsCreativeInfo);
        }
        if (!TextUtils.isEmpty(str10)) {
            Logger.m26788d(f39970g, "parse comet campaign prefetch - add mapping for video URL: ", str10);
        }
        if (!TextUtils.isEmpty(optString)) {
            Logger.m26788d(f39970g, "parse comet campaign prefetch - add mapping for portrait video URL: ", optString);
        }
        String str12 = str9;
        if (!TextUtils.isEmpty(str12)) {
            Logger.m26788d(f39970g, "parse comet campaign prefetch - add mapping for end-card URL: ", str12);
        }
        unityAdsCreativeInfo.mo26366b((List<String>) C5672n.m27007f(str4.replace("\\/", "/")));
        if (unityAdsCreativeInfo.m26406r() != null) {
            Iterator<String> it = unityAdsCreativeInfo.m26406r().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next != null && next.length() > 0) {
                    unityAdsCreativeInfo.m26296B(C5669k.m26935p(next));
                }
            }
        }
        list.add(unityAdsCreativeInfo);
        if (str7 == null) {
            Logger.m26788d(f39970g, "parse comet campaign prefetch - no datapts found in prefetch, ad id is: ", str2);
        }
    }

    /* renamed from: a */
    private UnityAdsCreativeInfo m26178a(C5602c c5602c, String str, String str2, BrandSafetyEvent.AdFormatType adFormatType, String str3, String str4) {
        UnityAdsCreativeInfo unityAdsCreativeInfo;
        String F;
        C5602c.a mo26005a = c5602c.mo26005a();
        UnityAdsCreativeInfo unityAdsCreativeInfo2 = new UnityAdsCreativeInfo(str2, mo26005a.f39453a, mo26005a.f39454b, null, null, str3, mo26005a.f39455c, adFormatType, str, this.f39687I, null, str4, null);
        if (!TextUtils.isEmpty(mo26005a.f39456d)) {
            unityAdsCreativeInfo2.m26328a(mo26005a.f39456d.hashCode());
        }
        ArrayList<String> m27007f = C5672n.m27007f(mo26005a.f39456d);
        Logger.m26788d(f39970g, "parse mraid prefetch - prefetch resources list: ", m27007f);
        unityAdsCreativeInfo2.mo26366b((List<String>) m27007f);
        Iterator<String> it = m27007f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (C5672n.m27020s(next) && unityAdsCreativeInfo2.m26307H() == null) {
                unityAdsCreativeInfo2.m26403p(next);
                Logger.m26788d(f39970g, "parse mraid prefetch - video url set to ", next);
                break;
            }
        }
        if (unityAdsCreativeInfo2.m26307H() == null && mo26005a.f39457e != null && mo26005a.f39457e.length() > 0) {
            unityAdsCreativeInfo2.m26403p(mo26005a.f39457e);
            Logger.m26788d(f39970g, "parse mraid prefetch - video url set to ", mo26005a.f39457e);
        }
        if (unityAdsCreativeInfo2.m26314M() == null && (F = m26065F(mo26005a.f39456d)) != null) {
            unityAdsCreativeInfo2.m26339a(F, true);
        }
        if (unityAdsCreativeInfo2.m26402p() == null) {
            unityAdsCreativeInfo = unityAdsCreativeInfo2;
            String G = m26082G(mo26005a.f39456d);
            if (G != null) {
                unityAdsCreativeInfo.m26405q(G);
            }
        } else {
            unityAdsCreativeInfo = unityAdsCreativeInfo2;
        }
        Logger.m26788d(f39970g, "parse mraid prefetch - CI: ", unityAdsCreativeInfo);
        return unityAdsCreativeInfo;
    }

    /* renamed from: b */
    private void m26189b(List<CreativeInfo> list, String str, String str2, String str3, BrandSafetyEvent.AdFormatType adFormatType, String str4, String str5, String str6) {
        boolean z;
        ArrayList<String> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        String str7;
        String str8;
        UnityAdsCreativeInfo unityAdsCreativeInfo;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        C5610r c5610r = this;
        String str9 = str5;
        Logger.m26788d(f39970g, "parsing admob video prefetch - ad ID: ", str3);
        String m26926g = C5669k.m26926g(str5);
        List<String> m26985b = C5672n.m26985b(C5665g.m26874a("destination_url(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;):[\\s]*(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)", 2), m26926g, 1);
        int size = (m26985b == null || m26985b.size() <= 0) ? 1 : m26985b.size();
        if (m26985b.size() > 1) {
            Logger.m26788d(f39970g, "parsing admob video prefetch - identified multi ad, ad count: ", Integer.valueOf(m26985b.size()));
            z = true;
        } else {
            z = false;
        }
        List<String> m26191h = c5610r.m26191h(m26926g, str9);
        if (m26191h.isEmpty() && !TextUtils.isEmpty(str2)) {
            m26191h.add(str2);
        }
        List<String> m26009D = C5604a.m26009D(str5);
        String m27005e = C5672n.m27005e(C5665g.m26874a("video_id(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;):[\\s]*(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)", 2), str9);
        ArrayList arrayList11 = null;
        if (!TextUtils.isEmpty(m27005e)) {
            arrayList11.add("element:ytId:" + m27005e);
        }
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        C5604a.m26032a(m26926g, arrayList12, arrayList13);
        if (z) {
            arrayList = null;
        } else {
            Iterator it = arrayList12.iterator();
            while (it.hasNext()) {
                str9 = str9.replace((String) it.next(), "");
            }
            arrayList = C5672n.m27007f(str9);
        }
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        if (z) {
            arrayList2 = arrayList16;
            arrayList3 = arrayList15;
            arrayList4 = arrayList13;
            arrayList5 = arrayList12;
            arrayList6 = arrayList14;
            str7 = m27005e;
            str8 = str4 + C5604a.m26024a(size, m26926g, arrayList14, arrayList3, arrayList2, arrayList17, arrayList18) + CreativeInfo.f40151aG + size + CreativeInfo.f40153aI;
        } else {
            arrayList2 = arrayList16;
            arrayList3 = arrayList15;
            arrayList4 = arrayList13;
            arrayList5 = arrayList12;
            arrayList6 = arrayList14;
            str7 = m27005e;
            str8 = str4;
        }
        Logger.m26788d(f39970g, "parsing admob video prefetch - admob creative ID: ", m26191h, ", click URLs: ", m26985b, ", video id: ", str7, ", ad Id: ", str3);
        int i = 0;
        while (i < size) {
            ArrayList<String> arrayList19 = arrayList;
            List<String> list2 = m26009D;
            List<String> list3 = m26191h;
            int i2 = i;
            int i3 = size;
            List<String> list4 = m26985b;
            ArrayList arrayList20 = arrayList18;
            ArrayList arrayList21 = arrayList17;
            UnityAdsCreativeInfo unityAdsCreativeInfo2 = new UnityAdsCreativeInfo(str3, m26191h.size() > i ? m26191h.get(i) : null, m26985b.size() == 0 ? null : m26985b.get(i), null, null, str8, null, adFormatType, str, c5610r.f39687I, null, str6, null);
            if (list4.size() > 1) {
                Logger.m26788d(f39970g, "parsing admob video prefetch - add click urls to debugInfo: ", list4);
                unityAdsCreativeInfo = unityAdsCreativeInfo2;
                unityAdsCreativeInfo.m26413u("clickUrls=" + list4);
            } else {
                unityAdsCreativeInfo = unityAdsCreativeInfo2;
            }
            m26009D = list2;
            if (i2 < m26009D.size()) {
                unityAdsCreativeInfo.m26446J(m26009D.get(i2));
                synchronized (f39952ba) {
                    f39952ba.put(m26009D.get(i2), unityAdsCreativeInfo);
                }
                Logger.m26788d(f39970g, "parsing admob video prefetch - admob click string: ", m26009D.get(i2));
            } else {
                Logger.m26788d(f39970g, "parsing admob video prefetch - click string is empty");
            }
            ArrayList arrayList22 = arrayList5;
            if (i2 < arrayList22.size()) {
                String str10 = (String) arrayList22.get(i2);
                if (str10 != null) {
                    Logger.m26788d(f39970g, "parsing admob video prefetch - calling vast ad parser on ad content: ", str10);
                    c5610r = this;
                    c5610r.m26087a((CreativeInfo) unityAdsCreativeInfo, (String) null, str10, true);
                    if (TextUtils.isEmpty(unityAdsCreativeInfo.m26315N())) {
                        unityAdsCreativeInfo.m26392k(unityAdsCreativeInfo.m26316O());
                    }
                } else {
                    c5610r = this;
                    Logger.m26788d(f39970g, "parsing admob video prefetch - ad content is not vast ");
                }
            } else {
                c5610r = this;
            }
            if (z) {
                unityAdsCreativeInfo.m26360ao();
                arrayList9 = arrayList6;
                if (i2 < arrayList9.size() && arrayList9.get(i2) != null) {
                    unityAdsCreativeInfo.m26295A(C5604a.f39511b + ((String) arrayList9.get(i2)));
                }
                arrayList8 = arrayList3;
                if (i2 < arrayList8.size() && arrayList8.get(i2) != null) {
                    unityAdsCreativeInfo.m26295A(C5604a.f39512c + ((String) arrayList8.get(i2)));
                }
                arrayList7 = arrayList2;
                if (i2 < arrayList7.size() && arrayList7.get(i2) != null) {
                    unityAdsCreativeInfo.m26295A(C5604a.f39513d + ((String) arrayList7.get(i2)));
                }
                arrayList10 = arrayList21;
                if (i2 < arrayList10.size() && arrayList10.get(i2) != null) {
                    unityAdsCreativeInfo.m26295A(C5604a.f39514e + ((String) arrayList10.get(i2)));
                }
                arrayList18 = arrayList20;
                if (i2 < arrayList18.size() && arrayList18.get(i2) != null) {
                    unityAdsCreativeInfo.m26295A(C5604a.f39515f + ((String) arrayList18.get(i2)));
                }
            } else {
                arrayList7 = arrayList2;
                arrayList8 = arrayList3;
                arrayList9 = arrayList6;
                arrayList18 = arrayList20;
                arrayList10 = arrayList21;
            }
            ArrayList arrayList23 = arrayList4;
            if (i2 < arrayList23.size() && arrayList23.get(i2) != null) {
                unityAdsCreativeInfo.m26295A(C5604a.f39516g + ((String) arrayList23.get(i2)));
            }
            unityAdsCreativeInfo.mo26366b((List<String>) arrayList19);
            list.add(unityAdsCreativeInfo);
            arrayList4 = arrayList23;
            arrayList5 = arrayList22;
            arrayList6 = arrayList9;
            arrayList3 = arrayList8;
            arrayList2 = arrayList7;
            arrayList17 = arrayList10;
            m26191h = list3;
            size = i3;
            m26985b = list4;
            i = i2 + 1;
            arrayList = arrayList19;
        }
    }

    /* renamed from: h */
    private List<String> m26191h(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        String m27005e = C5672n.m27005e(C5665g.m26874a("creative_id(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;):[\\s]*(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)", 2), str);
        if (!TextUtils.isEmpty(m27005e)) {
            arrayList.add(m27005e);
            return arrayList;
        }
        return C5604a.m26028a(str2, true);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public CreativeInfo mo25806b(Object obj) {
        CreativeInfo remove;
        if (!(obj instanceof String)) {
            Logger.m26788d(f39970g, "match info, adInstance is not a String");
            return null;
        }
        String str = (String) obj;
        Logger.m26788d(f39970g, "match info, string: ", str);
        synchronized (f39952ba) {
            remove = f39952ba.remove(str);
        }
        if (remove != null) {
            Logger.m26788d(f39970g, "match info, click url is: ", remove.m26314M());
            synchronized (f39953bb) {
                f39953bb.put(str, remove);
            }
        } else {
            remove = f39953bb.get(str);
            if (remove != null) {
                Logger.m26788d(f39970g, "match info, multi match to already matched ci, click url is: ", remove.m26314M());
                remove.m26413u("mmci|" + str);
            }
        }
        return remove;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: b */
    protected boolean mo26045b(String str, Bundle bundle) {
        boolean m26173C = m26173C(str);
        if (m26173C) {
            Logger.m26788d(f39970g, "should follow input stream started, url: ", str);
        }
        return m26173C;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: g */
    public boolean mo25840g(String str) {
        return m26173C(str) || m26174D(str);
    }

    /* renamed from: C */
    private boolean m26173C(String str) {
        Iterator<String> it = f39911aL.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    private boolean m26174D(String str) {
        return str.toLowerCase().contains(f39912aM) || str.toLowerCase().contains(f39913aN) || str.toLowerCase().contains(f39914aO) || str.toLowerCase().contains(f39915aP) || str.toLowerCase().contains(f39916aQ);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: B */
    protected boolean mo26041B(String str) {
        Logger.m26788d(f39970g, "should follow get url started, url: ", str);
        return C5672n.m27010i(str) && this.f39686G.contains(C5672n.m27011j(str));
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

    /* renamed from: O */
    private String m26175O(String str) {
        for (String str2 : f39959bh.keySet()) {
            String str3 = f39959bh.get(str2);
            if (str3 != null && str != null) {
                Logger.printFullVerboseLog(f39970g, "find inner ad content, prefetch content: ", str3);
                Logger.printFullVerboseLog(f39970g, "find inner ad content, webview resource value: ", str);
                if (str.contains(str3)) {
                    f39959bh.get(str2);
                    return str2;
                }
            }
        }
        Logger.m26788d(f39970g, "find inner ad content, did not find any adId for the webview - ad id to prefetch map keys: ", f39959bh.keySet());
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25773a(String str, String str2, WeakReference<WebView> weakReference) {
        if (str == null) {
            return null;
        }
        Logger.m26788d(f39970g, "get ad id from resource started, webview: ", weakReference, ", value size: ", Integer.valueOf(str.length()));
        String m26175O = m26175O(C5669k.m26926g(str).replaceAll("\\s+", ""));
        if (m26175O == null) {
            return null;
        }
        Logger.m26787d(f39970g, Logger.FeatureTag.CI_MATCHING, "get ad id from resource, matching found via inner prefetch, adId=", m26175O);
        if (C5672n.m26976a((Reference<?>) weakReference)) {
            f39960bi.put(m26175O, weakReference);
        } else {
            Logger.m26788d(f39970g, "get ad id from resource - webview is null, not storing ad ID in adIdToWebviewRef");
        }
        return m26175O;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public long mo25766a(CreativeInfo creativeInfo) {
        AdNetworkDiscovery m25939j;
        if (creativeInfo != null && creativeInfo.m26386h() != null && ((creativeInfo.m26386h().contains(f39951b) || creativeInfo.m26386h().contains(f39966c) || creativeInfo.m26386h().contains(f39967d) || creativeInfo.m26386h().contains(f39896W)) && (m25939j = CreativeInfoManager.m25939j(C5666h.f41169h)) != null)) {
            return m25939j.mo25766a(creativeInfo);
        }
        return super.mo25766a(creativeInfo);
    }

    /* renamed from: a */
    public HashSet<String> m26192a(String str, String str2, String str3, int i, int i2, HashMap<String, String> hashMap) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            Matcher matcher = C5665g.m26873a(str3).matcher(str);
            while (matcher.find()) {
                if (matcher.groupCount() >= i && !TextUtils.isEmpty(matcher.group(i))) {
                    String group = matcher.group(i);
                    hashSet.add(group);
                    if (matcher.groupCount() > i2 && !TextUtils.isEmpty(matcher.group(i2))) {
                        hashMap.put(group, matcher.group(i2));
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m26788d(f39970g, "getPatternFromData: exception occurred with message: ", th.getMessage());
        }
        return hashSet;
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.r$a */
    private class a {

        /* renamed from: a */
        String f39982a;

        /* renamed from: b */
        String f39983b;

        /* renamed from: c */
        String f39984c;

        /* renamed from: d */
        CreativeInfo f39985d;

        /* renamed from: e */
        String f39986e;

        private a(String str, String str2, String str3, CreativeInfo creativeInfo, String str4) {
            this.f39982a = str;
            this.f39983b = str2;
            this.f39984c = str3;
            this.f39985d = creativeInfo;
            this.f39986e = str4;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25803a(String str, Object obj) {
        Pair pair;
        Iterator<String> it;
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        String str6;
        CreativeInfo creativeInfo;
        char c = 1;
        if (!str.startsWith("[[\"com.unity3d.services.core.api.") && !str.startsWith("[[\"com.unity3d.services.ads.api.")) {
            Logger.m26788d(f39970g, "handle invocation, data starts with ", str.substring(0, 25));
            return false;
        }
        String m25366a = BrandSafetyUtils.m25366a(obj);
        String str7 = "NA";
        WebView K = m26084K(m25366a);
        if (K == null) {
            K = m26177Q(m25366a);
            if (K != null) {
                Logger.m26788d(f39970g, "handle invocation, found webview using interface construction");
                str7 = f39922aW;
            }
        } else {
            str7 = f39921aV;
        }
        String str8 = str7;
        WebView webView = K;
        String m25366a2 = BrandSafetyUtils.m25366a((Object) webView);
        boolean m26190f = m26190f(obj);
        Object[] objArr = new Object[6];
        objArr[0] = "handle invocation, interface type: ";
        objArr[1] = m26190f ? f39927ac : "legacy";
        objArr[2] = ", interface: ";
        objArr[3] = m25366a;
        objArr[4] = ", webview: ";
        objArr[5] = m25366a2;
        Logger.m26788d(f39970g, objArr);
        HashMap hashMap = new HashMap();
        if (m26190f) {
            hashMap.put(f39902aC, new Pair("sendDiagnosticEvent\"\\,\\[\"(.*?)\"", 1));
            hashMap.put(f39903aD, new Pair("updateCampaignState.*\"data\":\"(.*?)\"", 1));
            hashMap.put(f39905aF, new Pair("\"get\".*[\\?&\"]hbMeta=(.*?)[\"&\\s]", 1));
            pair = new Pair("sendDiagnosticEvent\".*\"type\":\"openUrlAttempt\"", "openUrl\"\\,\\[\"(.*?)\"");
        } else {
            hashMap.put(f39900aA, new Pair("sending (.*?) (start|impression) event to (.*?)[\\?&\"]data=(.*?)[\"&\\s]", 4));
            hashMap.put(f39901aB, new Pair("sending (.*?) (start|impression|resume) event to (.*?)[\\?&\"]hbMeta=(.*?)[\"&\\s]", 4));
            pair = null;
        }
        if (pair != null && m25366a2 != null) {
            if (C5665g.m26873a((String) pair.first).matcher(str).find()) {
                Logger.m26788d(f39970g, "handle invocation, redirect attempt for: ", m25366a2);
                f39961bj.m26810a((SimpleConcurrentHashSet<String>) m25366a2);
            }
            Matcher matcher = C5665g.m26873a((String) pair.second).matcher(str);
            if (matcher.find() && f39961bj.remove(m25366a2).booleanValue()) {
                String group = matcher.group(1);
                Logger.m26788d(f39970g, "handle invocation, redirect attempt for: ", m25366a2, ", url: ", group);
                BrandSafetyUtils.m25377a("com.unity3d.ads", webView, group, RedirectDetails.RedirectType.REDIRECT, "openUrlAttempt");
            }
        }
        for (String str9 : hashMap.keySet()) {
            Pair pair2 = (Pair) hashMap.get(str9);
            HashMap<String, String> hashMap2 = new HashMap<>();
            HashMap hashMap3 = hashMap;
            int i = 4;
            String str10 = str9;
            boolean z2 = m26190f;
            String str11 = m25366a2;
            Iterator<String> it2 = m26192a(str, str9, (String) pair2.first, ((Integer) pair2.second).intValue(), 2, hashMap2).iterator();
            CreativeInfo creativeInfo2 = null;
            while (it2.hasNext()) {
                String next = it2.next();
                HashMap<String, String> hashMap4 = hashMap2;
                String str12 = hashMap4.get(next);
                Object[] objArr2 = new Object[i];
                objArr2[0] = "handle invocation, dataEvent=";
                objArr2[c] = str12;
                objArr2[2] = ", dataFound=";
                objArr2[3] = next;
                Logger.m26788d(f39970g, objArr2);
                if (TextUtils.isEmpty(next)) {
                    it = it2;
                    str2 = str10;
                    z = z2;
                    str3 = str11;
                } else {
                    String str13 = str10;
                    if (!str13.equals(f39900aA)) {
                        if (str13.equals(f39901aB) || str13.equals(f39905aF)) {
                            it = it2;
                            str4 = str11;
                            try {
                                str5 = URLDecoder.decode(next, Constants.ENCODING);
                            } catch (Throwable th) {
                                Logger.m26788d(f39970g, "handle invocation, decoding exception, ", th.getMessage());
                                str5 = next;
                            }
                            str6 = str5;
                            creativeInfo = f39955bd.get(str5);
                        } else {
                            if (str13.equals(f39902aC)) {
                                if ("ad_viewer_campaign_start".equals(next)) {
                                    Object[] objArr3 = new Object[2];
                                    objArr3[0] = "handle invocation, protobuf campaign started: ";
                                    str4 = str11;
                                    objArr3[c] = str4;
                                    Logger.m26788d(f39970g, objArr3);
                                    synchronized (f39965bn) {
                                        f39965bn.add(str4);
                                    }
                                } else {
                                    str4 = str11;
                                }
                                if ("ad_viewer_campaign_finish".equals(next)) {
                                    Logger.m26788d(f39970g, "handle invocation, protobuf campaign finished: ", str4);
                                    synchronized (f39965bn) {
                                        f39965bn.remove(str4);
                                    }
                                }
                            } else {
                                str4 = str11;
                                if (str13.equals(f39903aD) && f39965bn.contains(str4)) {
                                    String optString = ProtobufMessageParser.m25947a(Base64.decode(next, 0), f39920aU).optString("contentId");
                                    if (!TextUtils.isEmpty(optString)) {
                                        it = it2;
                                        Logger.m26788d(f39970g, "handle invocation, try to match with content ID: ", optString);
                                        Iterator<String> it3 = f39956be.keySet().iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                break;
                                            }
                                            String next2 = it3.next();
                                            Iterator<String> it4 = it3;
                                            CreativeInfo creativeInfo3 = creativeInfo2;
                                            Logger.m26788d(f39970g, "handle invocation, try to match to cid: ", next2);
                                            if (next2 == null || !next2.endsWith(optString)) {
                                                it3 = it4;
                                                creativeInfo2 = creativeInfo3;
                                            } else {
                                                creativeInfo2 = f39956be.get(next2);
                                                break;
                                            }
                                        }
                                        if (creativeInfo2 != null) {
                                            creativeInfo2.m26413u("pbcid=" + optString);
                                        }
                                        creativeInfo = creativeInfo2;
                                        str6 = next;
                                    }
                                }
                            }
                            it = it2;
                            str6 = next;
                            creativeInfo = creativeInfo2;
                        }
                    } else {
                        it = it2;
                        creativeInfo = f39954bc.get(next);
                        str6 = next;
                        str4 = str11;
                    }
                    if (creativeInfo != null) {
                        String str14 = str4;
                        a aVar = new a(str13, str6, str12, creativeInfo, str);
                        Logger.m26788d(f39970g, "handle invocation, interface address: ", m25366a, ", webview: ", webView);
                        if (webView != null) {
                            Logger.m26787d(f39970g, Logger.FeatureTag.CI_MATCHING, "handle invocation, match found by ", str13, ", webview: ", str14, ", ad id: ", creativeInfo.m26313L(), " with event: ", str12);
                            if (!C5649b.getInstance().isInBackground()) {
                                m26183a(webView, aVar, z2, str8);
                                return true;
                            }
                            Logger.m26787d(f39970g, Logger.FeatureTag.CI_MATCHING, "handle invocation, application is in background, no match will be made");
                            return false;
                        }
                        Logger.m26787d(f39970g, Logger.FeatureTag.CI_MATCHING, "handle invocation, no webview mapping found, adding to pending ");
                        f39958bg.put(m25366a, aVar);
                        return false;
                    }
                    str3 = str4;
                    str2 = str13;
                    z = z2;
                    Logger.m26788d(f39970g, "handle invocation, no CI found in map, patternName: ", str2, ", data: ", str6);
                    creativeInfo2 = creativeInfo;
                }
                z2 = z;
                hashMap2 = hashMap4;
                str11 = str3;
                str10 = str2;
                it2 = it;
                i = 4;
                c = 1;
            }
            m26190f = z2;
            m25366a2 = str11;
            hashMap = hashMap3;
            c = 1;
        }
        Logger.m26788d(f39970g, "handle invocation, did not find relevant data, interface: ", m25366a, ", webview: ", m25366a2);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x01a8, code lost:
    
        if (r3.m26324W().contains("IO=" + r23) == false) goto L74;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m26183a(android.webkit.WebView r20, com.safedk.android.analytics.brandsafety.creatives.discoveries.C5610r.a r21, boolean r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5610r.m26183a(android.webkit.WebView, com.safedk.android.analytics.brandsafety.creatives.discoveries.r$a, boolean, java.lang.String):void");
    }

    /* renamed from: f */
    private boolean m26190f(Object obj) {
        return !obj.getClass().getName().equals(f39968e);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25785a(WebView webView, Object obj) {
        String m25366a = BrandSafetyUtils.m25366a(obj);
        boolean m26190f = m26190f(obj);
        this.f39696R.put(m25366a, new WeakReference<>(webView));
        Logger.m26788d(f39970g, "map webview: ", webView, " to interface: ", obj);
        a remove = f39958bg.remove(m25366a);
        if (remove != null) {
            Logger.m26787d(f39970g, Logger.FeatureTag.CI_MATCHING, "handle invocation, match found by ", remove.f39982a, ", webview: ", BrandSafetyUtils.m25366a((Object) webView), ", ad id: ", remove.f39985d.m26313L(), " with event: ", remove.f39984c);
            if (!C5649b.getInstance().isInBackground()) {
                m26183a(webView, remove, m26190f, f39921aV);
            } else {
                Logger.m26787d(f39970g, Logger.FeatureTag.CI_MATCHING, "handle invocation, application is in background, no match will be made");
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: i */
    public void mo26063i() {
        Logger.m26788d(f39970g, "clear old CIs started");
        super.mo26063i();
        C5663e.m26853a(f39954bc, "UnityAdsDiscovery:dataptsToCreativeInfo");
        C5663e.m26853a(f39955bd, "UnityAdsDiscovery:hbMetaToCreativeInfo");
        C5663e.m26853a(f39956be, "UnityAdsDiscovery:contentIdToCreativeInfo");
        C5663e.m26853a(f39952ba, "UnityAdsDiscovery:scarAdmobKeyToCreativeInfo");
        C5663e.m26853a(f39957bf, "UnityAdsDiscovery:contentToCreativeInfo");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: b */
    public boolean mo26100b(C5616i c5616i) {
        if (super.mo26100b(c5616i)) {
            return true;
        }
        C5616i c5616i2 = new C5616i(C5672n.m26939A(c5616i.toString()));
        if (super.mo26100b(c5616i2)) {
            Logger.m26788d(f39970g, "VastAdTagUri - is vast in vast is true after decoding the url received from network call: ", c5616i2);
            return true;
        }
        if (c5616i.toString().contains("%3A")) {
            c5616i = new C5616i(c5616i.toString().replace("%3A", ":"));
        }
        return super.mo26100b(c5616i);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: n */
    public boolean mo25847n(String str) {
        return m26097a(str, "com.unity3d.ads", f39960bi, f39957bf, AbstractC5606d.f39676s);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: o */
    public void mo25848o(String str) {
        String remove = f39959bh.remove(str);
        Logger.m26788d(f39970g, "clean resources started with ad id: ", str, ", and source is: ", remove);
        if (remove != null) {
            f39960bi.remove(remove);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: x */
    public void mo25857x(String str) {
        Logger.m26788d(f39970g, "handle webview interface invoke, interface address: ", str);
        if (str != null) {
            f39962bk = str;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25784a(WebView webView) {
        if (webView instanceof com.unity3d.services.core.webview.WebView) {
            f39963bl = new WeakReference<>(webView);
            Logger.m26788d(f39970g, "store webview on data loaded, adding webview: ", webView);
        } else {
            Logger.m26788d(f39970g, "store webview on data loaded, skipping non inter webView: ", webView);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public CreativeInfo mo25768a(SimpleConcurrentHashSet<String> simpleConcurrentHashSet) {
        CreativeInfo creativeInfo = null;
        if (simpleConcurrentHashSet == null || simpleConcurrentHashSet.isEmpty()) {
            return null;
        }
        for (String str : simpleConcurrentHashSet.keySet()) {
            if (C5672n.m27025x(str) && (creativeInfo = m26176P(str)) != null) {
                break;
            }
        }
        return creativeInfo;
    }

    /* renamed from: P */
    private CreativeInfo m26176P(String str) {
        ArrayList<CreativeInfo> arrayList;
        Logger.m26788d(f39970g, "try matching by loaded resource, check for url: ", str);
        String substring = str.substring(str.lastIndexOf(47) + 1);
        int lastIndexOf = substring.lastIndexOf(46);
        if (lastIndexOf != -1) {
            substring = substring.substring(0, lastIndexOf);
        }
        if (substring.length() < 64) {
            return null;
        }
        String substring2 = substring.substring(substring.length() - 64);
        synchronized (this.f39688J) {
            arrayList = new ArrayList(this.f39688J.values());
        }
        for (CreativeInfo creativeInfo : arrayList) {
            HashSet<String> m26408s = creativeInfo.m26408s();
            if (m26408s != null && !m26408s.isEmpty() && m26408s.contains(substring2)) {
                Logger.m26787d(f39970g, Logger.FeatureTag.CI_MATCHING, "try matching by loaded resource, ci matched with webpage url: ", str);
                return creativeInfo;
            }
        }
        return null;
    }

    /* renamed from: Q */
    private WebView m26177Q(String str) {
        if (str == null || !str.equals(f39962bk)) {
            Logger.m26788d(f39970g, "get webview, mismatch with last bridge address: ", f39962bk, " vs ", str);
            return null;
        }
        if (C5672n.m26976a((Reference<?>) f39963bl)) {
            return f39963bl.get();
        }
        return null;
    }
}
