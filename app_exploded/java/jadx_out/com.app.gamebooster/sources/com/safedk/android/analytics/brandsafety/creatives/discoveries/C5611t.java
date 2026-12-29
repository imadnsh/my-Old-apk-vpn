package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.VungleCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5661c;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import java.io.File;
import java.lang.ref.WeakReference;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5611t extends AbstractC5606d {

    /* renamed from: V */
    private static final String f39988V = "campaign";

    /* renamed from: W */
    private static final String f39989W = "creative_id";

    /* renamed from: X */
    private static final String f39990X = "callToActionDest";

    /* renamed from: Y */
    private static final String f39991Y = "callToActionUrl";

    /* renamed from: Z */
    private static final String f39992Z = "info";

    /* renamed from: aA */
    private static final String f39993aA = "clickUrl";

    /* renamed from: aB */
    private static final String f39994aB = "ad_market_id";

    /* renamed from: aC */
    private static final String f39995aC = "APP_STORE_ID";

    /* renamed from: aD */
    private static final String f39996aD = "CTA_BUTTON_URL";

    /* renamed from: aE */
    private static final String f39997aE = "EC_CTA_URL";

    /* renamed from: aF */
    private static final String f39998aF = "https://privacy.vungle.com/";

    /* renamed from: aG */
    private static final String f39999aG = "vungle.com";

    /* renamed from: aH */
    private static final String f40000aH = "adunit";

    /* renamed from: aI */
    private static final String f40001aI = "AD_SOURCE";

    /* renamed from: aJ */
    private static final String f40002aJ = "ADVERTISER_DOMAIN";

    /* renamed from: aK */
    private static final String f40003aK = "ads";

    /* renamed from: aL */
    private static final String f40004aL = "APP_NAME";

    /* renamed from: aM */
    private static final String f40005aM = "APP_DESCRIPTION";

    /* renamed from: aN */
    private static final String f40006aN = "CTA_BUTTON_TEXT";

    /* renamed from: aO */
    private static final String f40007aO = "MAIN_IMAGE";

    /* renamed from: aP */
    private static final String f40008aP = "APP_ICON";

    /* renamed from: aQ */
    private static final String f40009aQ = "vungle_playable";

    /* renamed from: aR */
    private static final String f40010aR = "MAIN_STREAM";

    /* renamed from: aS */
    private static final String f40011aS = "STREAM_CHUNK_0";

    /* renamed from: aT */
    private static final String f40012aT = "STREAM_CHUNK_1";

    /* renamed from: aU */
    private static final String f40013aU = "V_";

    /* renamed from: aV */
    private static final String f40014aV = "AD_EXPERIENCE";

    /* renamed from: aW */
    private static final String f40015aW = "components";

    /* renamed from: aX */
    private static final String f40016aX = "v_";

    /* renamed from: aY */
    private static final String f40017aY = "events";

    /* renamed from: aZ */
    private static final String f40018aZ = "html";

    /* renamed from: aa */
    private static final String f40019aa = "impression auctioned but unsold";

    /* renamed from: ab */
    private static final String f40020ab = "request is rejected by filter";

    /* renamed from: ac */
    private static final String f40021ac = "url";

    /* renamed from: ad */
    private static final String f40022ad = "ORIGINAL_VIDEO_URL";

    /* renamed from: ae */
    private static final String f40023ae = "showCloseIncentivized";

    /* renamed from: af */
    private static final int f40024af = 9999;

    /* renamed from: ag */
    private static final String f40025ag = "placement_reference_id";

    /* renamed from: ah */
    private static final String f40026ah = "cacheable_replacements";

    /* renamed from: ai */
    private static final String f40027ai = "MAIN_VIDEO";

    /* renamed from: aj */
    private static final String f40028aj = "postBundle";

    /* renamed from: ak */
    private static final String f40029ak = "templateURL";

    /* renamed from: al */
    private static final String f40030al = "template_type";

    /* renamed from: am */
    private static final String f40031am = "expiry";

    /* renamed from: an */
    private static final String f40032an = "adType";

    /* renamed from: ao */
    private static final String f40033ao = "ad_type";

    /* renamed from: ap */
    private static final String f40034ap = "banner";

    /* renamed from: aq */
    private static final String f40035aq = "mrec";

    /* renamed from: ar */
    private static final String f40036ar = "native";

    /* renamed from: as */
    private static final String f40037as = "fullscreen";

    /* renamed from: at */
    private static final String f40038at = "placements";

    /* renamed from: au */
    private static final String f40039au = "reference_id";

    /* renamed from: av */
    private static final String f40040av = "is_incentivized";

    /* renamed from: aw */
    private static final String f40041aw = "tpat";

    /* renamed from: ax */
    private static final String f40042ax = "templateSettings";

    /* renamed from: ay */
    private static final String f40043ay = "template_settings";

    /* renamed from: az */
    private static final String f40044az = "normal_replacements";

    /* renamed from: b */
    public static final String f40045b = "MAIN_VIDEO.mp4";

    /* renamed from: ba */
    private static final String f40046ba = "cta";

    /* renamed from: bb */
    private static final String f40047bb = "originalUrl";

    /* renamed from: bc */
    private static PersistentConcurrentHashMap<String, VungleCreativeInfo> f40048bc = null;

    /* renamed from: bd */
    private static PersistentConcurrentHashMap<Integer, VungleCreativeInfo> f40049bd = null;

    /* renamed from: be */
    private static PersistentConcurrentHashMap<String, VungleCreativeInfo> f40050be = null;

    /* renamed from: bf */
    private static PersistentConcurrentHashMap<String, Boolean> f40051bf = null;

    /* renamed from: bg */
    private static final Map<String, WeakReference<Object>> f40052bg = new HashMap();

    /* renamed from: bh */
    private static final long f40053bh = 259200000;

    /* renamed from: c */
    public static final String f40054c = "ad_markup";

    /* renamed from: d */
    public static final String f40055d = "error_code";

    /* renamed from: e */
    public static final String f40056e = "com.vungle.warren.BuildConfig";

    /* renamed from: f */
    public static final String f40057f = "VERSION_NAME";

    /* renamed from: g */
    public static final String f40058g = "ADM_HTML";

    /* renamed from: h */
    public static final String f40059h = "EC_HTML";

    /* renamed from: i */
    public static final String f40060i = "adx.ads.vungle.com/api/v";

    /* renamed from: j */
    public static final String f40061j = "api.vungle.com/api/v";

    /* renamed from: k */
    public static final String f40062k = "adx-stage.ads.vungle.com/api/v";

    /* renamed from: l */
    public static final String f40063l = "api.vungle.com/config";

    /* renamed from: m */
    public static final String f40064m = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{console.log(\"log Vungle privacy policy sdkId : \"+sdkId+\",address = \"+address+\", msg : \"+message);if(typeof window.webkit.messageHandlers.safedkDebug.postMessage===\"function\"){window.webkit.messageHandlers.safedkDebug.postMessage(\"Vungle-Liftoff detect privacy ,address \"+address+\", message : \"+message)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkDebug object missing\")}}catch(error){console.log(\"log : \"+error)}};log(\"script started sdkId = \"+sdkId+\", address = \"+address);var dialogboxElement=null;var addPrivacyObservers=function(){try{log(\"addPrivacyObservers started, trying with DIALOGBOX\");dialogboxElement=document.getElementById(\"DIALOGBOX\");if(!dialogboxElement){log(\"addPrivacyObservers trying again with privacy-dialog\");dialogboxElement=document.getElementById(\"privacy-dialog\")}if(!dialogboxElement){log(\"addPrivacyObservers trying again with privacy-popup\");dialogboxElement=document.getElementById(\"privacy-popup\")}log(\"addPrivacyObservers privacy-popup : \"+dialogboxElement);if(!dialogboxElement){log(\"addPrivacyObservers trying again with privacy-page\");dialogboxElement=document.getElementById(\"privacy-page\")}log(\"privacy-popup : \"+dialogboxElement);if(!dialogboxElement){log(\"addPrivacyObservers trying again with privacy-popup by class \");var elements=document.querySelectorAll(\"div#privacy-popup\");if(elements&&elements.length>0){log(\"found by class : \"+JSON.stringify(elements[0]));dialogboxElement=elements[0]}}log(\"dialogboxElement = \"+dialogboxElement);try{log(\"dialogboxElement (json) = \"+JSON.stringify(dialogboxElement))}catch(error){log(\"dialogboxElement error \"+error)}if(dialogboxElement&&dialogboxElement.hasAttribute(\"id\")){log(\"dialogboxElement.id ? \"+dialogboxElement.id)}if(dialogboxElement&&dialogboxElement.hasAttribute(\"aria-hidden\")){log(\"dialogboxElement.aria-hidden ? \"+dialogboxElement.getAttribute(\"aria-hidden\"))}if(dialogboxElement&&(dialogboxElement.style&&dialogboxElement.style.visibility||dialogboxElement.hasAttribute(\"id\")&&dialogboxElement.id==\"privacy-popup\")){log(\"addPrivacyObservers found element \"+JSON.stringify(dialogboxElement));var element_style_visibility=dialogboxElement.style&&dialogboxElement.style.visibility||dialogboxElement&&dialogboxElement.hasAttribute(\"id\")&&dialogboxElement.id==\"privacy-popup\"&&dialogboxElement.classList.contains(\"ytoTpW_show\");if(element_style_visibility){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}log(\"addPrivacyObservers element is visible\")}else{log(\"addPrivacyObservers element is not visible\");{dialogboxElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":log(\"addPrivacyObservers Attribute name \"+mutation.attributeName+\" changed to \"+getComputedStyle(mutation.target).visibility+\" (was \"+mutation.oldValue+\")\");if(getComputedStyle(mutation.target).visibility==\"visible\"||mutation.target.classList.contains(\"ytoTpW_show\")){log(\"privacy dialog is visible \");if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true};observer.observe(dialogboxElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}}}}}else{var privacyPageElement=document.getElementById(\"privacy-page\");if(privacyPageElement){var privacyPageParentElement=privacyPageElement.parentElement;if(privacyPageParentElement){var computedStyle=getComputedStyle(privacyPageParentElement);if(computedStyle){var displayState=computedStyle.display;if(displayState!=\"none\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}else{{privacyPageParentElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":if(mutation.target.style.display!=\"none\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true,childList:true,subtree:true};observer.observe(privacyPageParentElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp object missing\")}}}}}}}}}catch(error){log(\"caught exception with error = \"+error+\", stack : \"+error.stack);if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}}return dialogboxElement};var addAdClosureObservers=function(){try{log(\"addAdClosureObservers trying with incentivized-dialog\");var dialogboxElement=document.getElementById(\"incentivized-dialog\");if(dialogboxElement&&dialogboxElement.style&&dialogboxElement.style.visibility){log(\"addAdClosureObservers found element : \"+dialogboxElement);var element_style_visibility=dialogboxElement.style.visibility;if(element_style_visibility==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp object missing\")}log(\"addAdClosureObservers element is visible\")}else{log(\"addAdClosureObservers element is not visible\");if(dialogboxElement.safedkPrivacyDialogObserver!=true){dialogboxElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":if(getComputedStyle(mutation.target).visibility==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}log(\"addAdClosureObservers Attribute name \"+mutation.attributeName+\" changed to \"+getComputedStyle(mutation.target).visibility+\" (was \"+mutation.oldValue+\")\");break}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"style\"]};observer.observe(dialogboxElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}log(\"addAdClosureObservers Error : \"+\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}}}}}catch(error){log(\"caught exception with error = \"+error);if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}}};var monitorNotifications=function(){try{var divIds=[\"ad-notification-modal\",\"gdpr-notification-view\"];for(var divId of divIds){var element=document.getElementById(divId);if(element){var className=element.className;if(element.className.endsWith(\"show\")){log(\"element.className = \"+element.className);if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}else{if(element.safedkVisibilityObserver!=true){element.safedkVisibilityObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){if(mutation.type==\"attributes\"){if(mutation.target.className.endsWith(\"show\")){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"class\"]};observer.observe(element,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}}}}}}catch(error){log(\"caught exception with error = \"+error);if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}};var counter=0;setTimeout(()=>{if(!dialogboxElement&&counter<4){counter++;log(\"calling addPrivacyObservers() \"+counter);addPrivacyObservers()}},500);try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){for(const mutation of mutations){if(mutation.type===\"childList\"){}else if(mutation.type===\"attributes\"){log(mutation.attributeName+\" attribute was modified to \"+mutation.target.getAttribute(mutation.attributeName))}}mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];log(\"node iteration \"+i+\" : \"+JSON.stringify(node));if(node&&node.nodeName!=\"#text\"){addPrivacyObservers();addAdClosureObservers();monitorNotifications()}}})});var config={attributes:true,childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}})();\n";

    /* renamed from: n */
    public static final String f40065n = "mraid://";

    /* renamed from: o */
    public static final String f40066o = "url";

    /* renamed from: p */
    private static final String f40067p = "VungleDiscovery";

    /* renamed from: q */
    private static final String f40068q = "id";

    public C5611t() {
        super(C5666h.f41165d, f40067p);
        try {
            f40048bc = new PersistentConcurrentHashMap<>("VungleDiscoverycreativeToIdMap");
            Logger.m26788d(f40067p, "CI to ID map loaded, key set: ", f40048bc.keySet());
            f40049bd = new PersistentConcurrentHashMap<>("VungleDiscoverymediaPlayerIdToCreativeInfo");
            Logger.m26788d(f40067p, "media player to CI loaded, key set: ", f40049bd.keySet());
            f40050be = new PersistentConcurrentHashMap<>("VungleDiscoveryadToIdMap");
            Logger.m26788d(f40067p, "ad to ID map loaded, key set: ", f40050be.keySet());
            f40051bf = new PersistentConcurrentHashMap<>("VungleDiscoveryplacementData");
            Logger.m26788d(f40067p, "placement data loaded, key set: ", f40051bf.keySet());
        } catch (InvalidParameterException e) {
            Logger.m26790e(f40067p, "Error initializing ", f40067p, ", caching will not be available", e);
        }
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.f39684E.m25996b(AdNetworkConfiguration.JS_PRIVACY_BUTTON_CLICK_DETECTION_SCRIPT, f40064m);
        this.f39684E.m25993a(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_MAX_AGE, f40053bh);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.f39684E.m25997b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_DELAY_BANNER_VIEWS_SCANNER, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_NATIVE_BANNERS_USING_BANNER_KEY, true);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    protected List<CreativeInfo> mo26044a(String str, String str2, Map<String, List<String>> map, C5605c.a aVar, byte[] bArr) throws JSONException {
        JSONObject jSONObject;
        Object[] objArr = new Object[6];
        objArr[0] = "generate info started, url: ";
        objArr[1] = str;
        objArr[2] = ", buffer size: ";
        objArr[3] = str2 == null ? "0" : Integer.valueOf(str2.length());
        objArr[4] = ", maxParams: ";
        objArr[5] = aVar;
        Logger.m26788d(f40067p, objArr);
        List<CreativeInfo> list = null;
        try {
            jSONObject = new JSONObject(str2);
        } catch (Throwable th) {
            th = th;
            Logger.m26788d(f40067p, "Exception parsing prefetch : ", th.getMessage(), th);
            return list;
        }
        if (str.contains(f40063l)) {
            m26193C(str2);
            return null;
        }
        if (CreativeInfoManager.m25938i(str) || str.equals("@!1:ad_fetch@!")) {
            Logger.m26788d(f40067p, "Url is a mediation url");
            if (jSONObject.has(f40000aH)) {
                Logger.m26788d(f40067p, "content contains an AdUnit field");
                String m26830a = C5661c.m26830a(Base64.decode(jSONObject.getString(f40000aH), 0));
                Logger.printFullVerboseLog(f40067p, "decodedAdUnitContent = ", m26830a);
                if (C5672n.m27015n(m26830a)) {
                    jSONObject = new JSONObject(m26830a);
                    Logger.m26788d(f40067p, "decodedAdUnitContent new JSONObject created");
                }
            }
        }
        boolean z = aVar != null && aVar.f39643b == BrandSafetyEvent.AdFormatType.NATIVE;
        if (jSONObject.has("id")) {
            list = m26197a(jSONObject, (String) null, z, aVar);
        } else if (jSONObject.has("ads")) {
            JSONArray jSONArray = jSONObject.getJSONArray("ads");
            List<CreativeInfo> list2 = null;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(f40054c);
                    String string = jSONObject2.getString(f40025ag);
                    if (m26204c(jSONObject2)) {
                        list2 = m26197a(jSONObject3, string, z, aVar);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    list = list2;
                    Logger.m26788d(f40067p, "Exception parsing prefetch : ", th.getMessage(), th);
                    return list;
                }
            }
            list = list2;
        }
        if (list != null) {
            for (CreativeInfo creativeInfo : list) {
                if (z) {
                    creativeInfo.m26387h(aVar.f39642a);
                }
                synchronized (f40048bc) {
                    if (!f40048bc.contains(creativeInfo.m26315N())) {
                        f40048bc.put(creativeInfo.m26315N(), (VungleCreativeInfo) creativeInfo);
                        Logger.m26788d(f40067p, "ci to ID map key added ", creativeInfo.m26315N(), ", key set: ", f40048bc.keySet());
                    }
                }
            }
        }
        return list;
    }

    /* renamed from: C */
    private void m26193C(String str) throws JSONException {
        Logger.printFullVerboseLog(f40067p, "process placements started, buffer = ", str);
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("placements")) {
            JSONArray jSONArray = jSONObject.getJSONArray("placements");
            for (int i = 0; i < jSONArray.length() - 1; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2.has(f40039au) && jSONObject2.has(f40040av)) {
                    f40051bf.put(jSONObject2.getString(f40039au), Boolean.valueOf(jSONObject2.getBoolean(f40040av)));
                    Logger.m26788d(f40067p, "process placements added ", jSONObject2.getString(f40039au), " : ", Boolean.valueOf(jSONObject2.getBoolean(f40040av)));
                } else {
                    Logger.m26788d(f40067p, "process placements placement does not contains ref_id/is_incentivized data : ", jSONObject2);
                }
            }
            return;
        }
        Logger.m26788d(f40067p, "process placements no placements array");
    }

    /* renamed from: d */
    private void m26205d(CreativeInfo creativeInfo, String str) {
        try {
            Matcher matcher = C5665g.m26873a("externalHtmlURL:\\s*\"([^\"]+)\"").matcher(str);
            if (matcher.find() && matcher.groupCount() > 0) {
                String trim = matcher.group(1).trim();
                Logger.m26788d(f40067p, "found vungle endcard url: ", trim);
                creativeInfo.m26308H(trim);
            }
        } catch (Throwable th) {
            Logger.m26788d(f40067p, "extract vungle endcard url - exception occurred: ", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public CreativeInfo mo25806b(Object obj) {
        Logger.m26788d(f40067p, "match info - started. ad instance= ", obj);
        if (obj instanceof String) {
            String str = (String) obj;
            Logger.m26788d(f40067p, "match info - started. ad id found= ", str);
            if (!TextUtils.isEmpty(str)) {
                VungleCreativeInfo vungleCreativeInfo = f40050be.get(str);
                Logger.m26788d(f40067p, "match info - FOUND by ad id= ", obj, ",    ci= ", vungleCreativeInfo);
                return vungleCreativeInfo;
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: n */
    public boolean mo25847n(String str) {
        VungleCreativeInfo vungleCreativeInfo = f40050be.get(str);
        WeakReference<Object> remove = f40052bg.remove(str);
        if (vungleCreativeInfo != null && vungleCreativeInfo.m26312K() == BrandSafetyUtils.AdType.NATIVE && remove != null) {
            Logger.m26787d(f40067p, Logger.FeatureTag.CI_MATCHING, "try reverse matching - value= ", str, ",   matching ref= ", remove, ",    ci= ", vungleCreativeInfo.m26346aa());
            CreativeInfoManager.m25912b(C5666h.f41165d, str, remove.get());
        }
        return false;
    }

    /* renamed from: a */
    private String m26196a(JSONObject jSONObject) {
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        try {
            if (jSONObject.has(f40000aH)) {
                String m26830a = C5661c.m26830a(Base64.decode(jSONObject.getString(f40000aH), 0));
                if (C5672n.m27015n(m26830a) && (optJSONArray = new JSONObject(m26830a).optJSONArray("ads")) != null && optJSONArray.length() > 0 && (optJSONObject = optJSONArray.getJSONObject(0).optJSONObject(f40054c)) != null) {
                    String optString = optJSONObject.optString("id");
                    Logger.m26788d(f40067p, "get ad id from prefetch - ad id found= ", optString);
                    return optString;
                }
            }
        } catch (JSONException e) {
            Logger.m26788d(f40067p, "get ad id from prefetch - exception: ", e);
        }
        Logger.m26788d(f40067p, "get ad id from prefetch - could not find ad id");
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25791a(Object obj, Object obj2) {
        Logger.m26788d(f40067p, "save matching object for reverse matching - matching object= ", obj2);
        if (obj instanceof String) {
            String str = (String) obj;
            if (C5672n.m27015n(str)) {
                try {
                    String m26196a = m26196a(new JSONObject(str));
                    if (!TextUtils.isEmpty(m26196a) && obj2 != null) {
                        f40052bg.put(m26196a, new WeakReference<>(obj2));
                        Logger.m26787d(f40067p, Logger.FeatureTag.CI_MATCHING, "save matching object for reverse matching - saving ad id= ", m26196a, ",     matching object= ", obj2);
                    }
                } catch (JSONException e) {
                    Logger.m26788d(f40067p, "match info - exception: ", e);
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public String mo25817c(String str, String str2) {
        String m26194D = m26194D(str2);
        if (m26194D == null) {
            m26194D = m26194D(str);
        }
        if (m26194D != null) {
            Logger.m26787d(f40067p, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource returned ad ID: ", m26194D);
            return m26194D;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: i */
    public int mo25842i(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public void mo25810b(Object obj, Object obj2) {
        try {
            Logger.m26788d(f40067p, "handle media player set data source call, media player: ", obj, ", video file: ", obj2);
            Uri uri = (Uri) obj2;
            Logger.m26788d(f40067p, "handle media player set data source call, uri: ", uri.toString());
            VungleCreativeInfo m26195a = m26195a(new File(uri.getPath()));
            if (m26195a != null && !f40049bd.containsKey(Integer.valueOf(System.identityHashCode(obj)))) {
                Logger.m26788d(f40067p, "handle media player set data source call, adding CI to map");
                synchronized (f40049bd) {
                    f40049bd.put(Integer.valueOf(System.identityHashCode(obj)), m26195a);
                }
            }
        } catch (Exception e) {
            Logger.m26790e(f40067p, "exception when trying to add mediaPlayer id and VungleCreativeInfo ", e.getMessage());
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public String mo25816c(Object obj) {
        VungleCreativeInfo remove;
        VungleCreativeInfo remove2;
        try {
            Logger.m26788d(f40067p, "get CI after media player start call, media player: ", obj);
            synchronized (f40049bd) {
                remove = f40049bd.remove(Integer.valueOf(System.identityHashCode(obj)));
            }
            if (remove != null) {
                synchronized (f40048bc) {
                    remove2 = f40048bc.remove(remove.m26315N());
                }
                if (remove2 == null) {
                    Logger.m26788d(f40067p, "Cannot find ", remove.m26315N(), " in creative to ID map");
                } else {
                    Logger.m26788d(f40067p, "creative to ID map key '", remove.m26315N(), "'removed, key set: ", f40048bc.keySet());
                }
                Logger.m26788d(f40067p, "get CI after media player start call - returning ", remove.m26313L(), " as ad ID");
                return remove.m26313L();
            }
            Logger.m26788d(f40067p, "get CI after media player start call - cannot find creative in media player ID to CI map");
            return null;
        } catch (Exception e) {
            Logger.m26790e(f40067p, "exception when trying to remove from media player ID to CI map", e.getMessage());
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: a */
    protected String mo26043a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: B */
    protected boolean mo26041B(String str) {
        Logger.m26788d(f40067p, "should follow get url: ", str);
        if (str.toLowerCase().endsWith(f40045b.toLowerCase())) {
            Logger.m26788d(f40067p, "should follow get url - returning true for url: ", str);
            return true;
        }
        if (str.equals(f39998aF)) {
            Logger.m26788d(f40067p, "Vungle privacy policy url invoked");
            CreativeInfoManager.m25913b(C5666h.f41165d, (String) null);
        }
        String m26194D = m26194D(str);
        if (m26194D != null && m26194D.length() > 0) {
            if (f40050be.containsKey(m26194D)) {
                Logger.m26788d(f40067p, "ad to ID map contains creative ID: ", m26194D, ", returning true");
                return true;
            }
            Logger.m26788d(f40067p, "ad to ID map does not contain creative ID: ", m26194D, " , key set : ", f40050be.keySet());
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: b */
    protected boolean mo26045b(String str, Bundle bundle) {
        boolean z = str.contains(f40060i) || str.contains(f40061j) || str.contains(f40062k) || str.contains(f40063l);
        if (z) {
            Logger.m26788d(f40067p, "should follow input stream, url: ", str);
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x05f9 A[Catch: Throwable -> 0x018d, TRY_ENTER, TryCatch #14 {Throwable -> 0x018d, blocks: (B:29:0x00c4, B:31:0x00cc, B:32:0x00d4, B:34:0x00dc, B:36:0x00e8, B:38:0x00f0, B:40:0x00f8, B:41:0x0134, B:43:0x014d, B:48:0x0185, B:51:0x019a, B:65:0x01b4, B:71:0x01c5, B:73:0x01cd, B:76:0x01d7, B:85:0x0200, B:88:0x0225, B:97:0x025f, B:100:0x0242, B:104:0x0277, B:106:0x027f, B:110:0x0293, B:112:0x029b, B:115:0x02a4, B:121:0x02f0, B:124:0x0350, B:126:0x03b4, B:128:0x03bc, B:130:0x03c8, B:132:0x03d0, B:136:0x0403, B:138:0x040b, B:142:0x0436, B:144:0x043e, B:145:0x0468, B:147:0x0470, B:148:0x049a, B:150:0x04a2, B:157:0x04fc, B:161:0x050b, B:175:0x0540, B:177:0x0548, B:181:0x0578, B:183:0x0580, B:185:0x058e, B:186:0x0593, B:189:0x05f9, B:190:0x05fd, B:192:0x0603, B:194:0x0611, B:196:0x0619, B:203:0x0640, B:214:0x065b, B:216:0x0663, B:359:0x0591, B:360:0x05b0, B:363:0x05bd, B:365:0x05cf, B:367:0x05d2, B:370:0x05dd, B:373:0x05ea, B:376:0x054d, B:378:0x0555, B:380:0x055a, B:382:0x0562, B:384:0x0567, B:386:0x056f, B:398:0x0380, B:401:0x0394, B:406:0x031a, B:408:0x0322, B:414:0x02b2, B:418:0x02c9, B:428:0x010d, B:430:0x0117, B:432:0x0123, B:91:0x022b, B:93:0x0236), top: B:28:0x00c4, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x065b A[Catch: Throwable -> 0x018d, TRY_ENTER, TryCatch #14 {Throwable -> 0x018d, blocks: (B:29:0x00c4, B:31:0x00cc, B:32:0x00d4, B:34:0x00dc, B:36:0x00e8, B:38:0x00f0, B:40:0x00f8, B:41:0x0134, B:43:0x014d, B:48:0x0185, B:51:0x019a, B:65:0x01b4, B:71:0x01c5, B:73:0x01cd, B:76:0x01d7, B:85:0x0200, B:88:0x0225, B:97:0x025f, B:100:0x0242, B:104:0x0277, B:106:0x027f, B:110:0x0293, B:112:0x029b, B:115:0x02a4, B:121:0x02f0, B:124:0x0350, B:126:0x03b4, B:128:0x03bc, B:130:0x03c8, B:132:0x03d0, B:136:0x0403, B:138:0x040b, B:142:0x0436, B:144:0x043e, B:145:0x0468, B:147:0x0470, B:148:0x049a, B:150:0x04a2, B:157:0x04fc, B:161:0x050b, B:175:0x0540, B:177:0x0548, B:181:0x0578, B:183:0x0580, B:185:0x058e, B:186:0x0593, B:189:0x05f9, B:190:0x05fd, B:192:0x0603, B:194:0x0611, B:196:0x0619, B:203:0x0640, B:214:0x065b, B:216:0x0663, B:359:0x0591, B:360:0x05b0, B:363:0x05bd, B:365:0x05cf, B:367:0x05d2, B:370:0x05dd, B:373:0x05ea, B:376:0x054d, B:378:0x0555, B:380:0x055a, B:382:0x0562, B:384:0x0567, B:386:0x056f, B:398:0x0380, B:401:0x0394, B:406:0x031a, B:408:0x0322, B:414:0x02b2, B:418:0x02c9, B:428:0x010d, B:430:0x0117, B:432:0x0123, B:91:0x022b, B:93:0x0236), top: B:28:0x00c4, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0695 A[Catch: Throwable -> 0x069c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Throwable -> 0x069c, blocks: (B:221:0x0695, B:223:0x06b5, B:225:0x06bd, B:229:0x06ef, B:241:0x0756, B:245:0x076a, B:247:0x0772, B:249:0x077c, B:260:0x07cb, B:261:0x07ff, B:270:0x080a, B:273:0x080f, B:276:0x0820, B:280:0x084c, B:281:0x0854, B:283:0x085a, B:290:0x0866, B:350:0x06aa, B:263:0x0800, B:264:0x0805), top: B:219:0x0693, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06b5 A[Catch: Throwable -> 0x069c, TryCatch #4 {Throwable -> 0x069c, blocks: (B:221:0x0695, B:223:0x06b5, B:225:0x06bd, B:229:0x06ef, B:241:0x0756, B:245:0x076a, B:247:0x0772, B:249:0x077c, B:260:0x07cb, B:261:0x07ff, B:270:0x080a, B:273:0x080f, B:276:0x0820, B:280:0x084c, B:281:0x0854, B:283:0x085a, B:290:0x0866, B:350:0x06aa, B:263:0x0800, B:264:0x0805), top: B:219:0x0693, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06ef A[Catch: Throwable -> 0x069c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Throwable -> 0x069c, blocks: (B:221:0x0695, B:223:0x06b5, B:225:0x06bd, B:229:0x06ef, B:241:0x0756, B:245:0x076a, B:247:0x0772, B:249:0x077c, B:260:0x07cb, B:261:0x07ff, B:270:0x080a, B:273:0x080f, B:276:0x0820, B:280:0x084c, B:281:0x0854, B:283:0x085a, B:290:0x0866, B:350:0x06aa, B:263:0x0800, B:264:0x0805), top: B:219:0x0693, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0772 A[Catch: Throwable -> 0x069c, TryCatch #4 {Throwable -> 0x069c, blocks: (B:221:0x0695, B:223:0x06b5, B:225:0x06bd, B:229:0x06ef, B:241:0x0756, B:245:0x076a, B:247:0x0772, B:249:0x077c, B:260:0x07cb, B:261:0x07ff, B:270:0x080a, B:273:0x080f, B:276:0x0820, B:280:0x084c, B:281:0x0854, B:283:0x085a, B:290:0x0866, B:350:0x06aa, B:263:0x0800, B:264:0x0805), top: B:219:0x0693, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x077c A[Catch: Throwable -> 0x069c, TRY_LEAVE, TryCatch #4 {Throwable -> 0x069c, blocks: (B:221:0x0695, B:223:0x06b5, B:225:0x06bd, B:229:0x06ef, B:241:0x0756, B:245:0x076a, B:247:0x0772, B:249:0x077c, B:260:0x07cb, B:261:0x07ff, B:270:0x080a, B:273:0x080f, B:276:0x0820, B:280:0x084c, B:281:0x0854, B:283:0x085a, B:290:0x0866, B:350:0x06aa, B:263:0x0800, B:264:0x0805), top: B:219:0x0693, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x07b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06a2 A[Catch: Throwable -> 0x0933, TRY_ENTER, TRY_LEAVE, TryCatch #17 {Throwable -> 0x0933, blocks: (B:218:0x068d, B:227:0x06d2, B:230:0x06f6, B:235:0x06ff, B:238:0x0729, B:250:0x079c, B:251:0x07b6, B:255:0x07bd, B:278:0x0846, B:342:0x0763, B:348:0x06a2, B:357:0x0686), top: B:356:0x0686 }] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014d A[Catch: Throwable -> 0x018d, TRY_LEAVE, TryCatch #14 {Throwable -> 0x018d, blocks: (B:29:0x00c4, B:31:0x00cc, B:32:0x00d4, B:34:0x00dc, B:36:0x00e8, B:38:0x00f0, B:40:0x00f8, B:41:0x0134, B:43:0x014d, B:48:0x0185, B:51:0x019a, B:65:0x01b4, B:71:0x01c5, B:73:0x01cd, B:76:0x01d7, B:85:0x0200, B:88:0x0225, B:97:0x025f, B:100:0x0242, B:104:0x0277, B:106:0x027f, B:110:0x0293, B:112:0x029b, B:115:0x02a4, B:121:0x02f0, B:124:0x0350, B:126:0x03b4, B:128:0x03bc, B:130:0x03c8, B:132:0x03d0, B:136:0x0403, B:138:0x040b, B:142:0x0436, B:144:0x043e, B:145:0x0468, B:147:0x0470, B:148:0x049a, B:150:0x04a2, B:157:0x04fc, B:161:0x050b, B:175:0x0540, B:177:0x0548, B:181:0x0578, B:183:0x0580, B:185:0x058e, B:186:0x0593, B:189:0x05f9, B:190:0x05fd, B:192:0x0603, B:194:0x0611, B:196:0x0619, B:203:0x0640, B:214:0x065b, B:216:0x0663, B:359:0x0591, B:360:0x05b0, B:363:0x05bd, B:365:0x05cf, B:367:0x05d2, B:370:0x05dd, B:373:0x05ea, B:376:0x054d, B:378:0x0555, B:380:0x055a, B:382:0x0562, B:384:0x0567, B:386:0x056f, B:398:0x0380, B:401:0x0394, B:406:0x031a, B:408:0x0322, B:414:0x02b2, B:418:0x02c9, B:428:0x010d, B:430:0x0117, B:432:0x0123, B:91:0x022b, B:93:0x0236), top: B:28:0x00c4, inners: #8 }] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v141 */
    /* JADX WARN: Type inference failed for: r12v147 */
    /* JADX WARN: Type inference failed for: r12v150 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v86 */
    /* JADX WARN: Type inference failed for: r13v87 */
    /* JADX WARN: Type inference failed for: r16v4, types: [java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo>] */
    /* JADX WARN: Type inference failed for: r16v71 */
    /* JADX WARN: Type inference failed for: r16v72 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> m26197a(org.json.JSONObject r47, java.lang.String r48, boolean r49, com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c.a r50) {
        /*
            Method dump skipped, instructions count: 2400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5611t.m26197a(org.json.JSONObject, java.lang.String, boolean, com.safedk.android.analytics.brandsafety.creatives.discoveries.c$a):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0154 A[Catch: Throwable -> 0x01c2, TryCatch #0 {Throwable -> 0x01c2, blocks: (B:3:0x000c, B:5:0x0014, B:7:0x003b, B:8:0x0045, B:10:0x004b, B:13:0x0059, B:16:0x0069, B:19:0x0070, B:21:0x009b, B:22:0x00b6, B:24:0x00be, B:25:0x00d9, B:27:0x00e1, B:29:0x00ed, B:31:0x00f5, B:32:0x010c, B:34:0x0114, B:36:0x0120, B:37:0x0144, B:39:0x0154, B:40:0x0176, B:42:0x017e, B:44:0x018b, B:46:0x0191, B:47:0x0199, B:49:0x019f, B:51:0x01ab, B:56:0x01bc), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017e A[Catch: Throwable -> 0x01c2, TryCatch #0 {Throwable -> 0x01c2, blocks: (B:3:0x000c, B:5:0x0014, B:7:0x003b, B:8:0x0045, B:10:0x004b, B:13:0x0059, B:16:0x0069, B:19:0x0070, B:21:0x009b, B:22:0x00b6, B:24:0x00be, B:25:0x00d9, B:27:0x00e1, B:29:0x00ed, B:31:0x00f5, B:32:0x010c, B:34:0x0114, B:36:0x0120, B:37:0x0144, B:39:0x0154, B:40:0x0176, B:42:0x017e, B:44:0x018b, B:46:0x0191, B:47:0x0199, B:49:0x019f, B:51:0x01ab, B:56:0x01bc), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019f A[Catch: Throwable -> 0x01c2, TryCatch #0 {Throwable -> 0x01c2, blocks: (B:3:0x000c, B:5:0x0014, B:7:0x003b, B:8:0x0045, B:10:0x004b, B:13:0x0059, B:16:0x0069, B:19:0x0070, B:21:0x009b, B:22:0x00b6, B:24:0x00be, B:25:0x00d9, B:27:0x00e1, B:29:0x00ed, B:31:0x00f5, B:32:0x010c, B:34:0x0114, B:36:0x0120, B:37:0x0144, B:39:0x0154, B:40:0x0176, B:42:0x017e, B:44:0x018b, B:46:0x0191, B:47:0x0199, B:49:0x019f, B:51:0x01ab, B:56:0x01bc), top: B:2:0x000c }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map<java.lang.String, com.safedk.android.analytics.brandsafety.creatives.infos.VungleCreativeInfo> m26198a(org.json.JSONObject r29, java.lang.String r30, com.safedk.android.analytics.brandsafety.BrandSafetyUtils.AdType r31, java.lang.String r32, java.lang.String r33, com.safedk.android.analytics.events.BrandSafetyEvent.AdFormatType r34, long r35, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.C5611t.m26198a(org.json.JSONObject, java.lang.String, com.safedk.android.analytics.brandsafety.BrandSafetyUtils$AdType, java.lang.String, java.lang.String, com.safedk.android.analytics.events.BrandSafetyEvent$AdFormatType, long, java.lang.String):java.util.Map");
    }

    /* renamed from: a */
    private void m26201a(VungleCreativeInfo vungleCreativeInfo, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (vungleCreativeInfo.m26402p() == null && jSONObject.has(f39990X)) {
            m26202a(jSONObject.getString(f39990X), vungleCreativeInfo, f39990X);
        }
        if (vungleCreativeInfo.m26402p() == null && jSONObject.has(f39991Y)) {
            m26202a(jSONObject.getString(f39991Y), vungleCreativeInfo, f39991Y);
        }
        if (vungleCreativeInfo.m26402p() == null && jSONObject.has(f39994aB)) {
            vungleCreativeInfo.m26405q(jSONObject.getString(f39994aB));
        }
        if (vungleCreativeInfo.m26402p() == null && jSONObject2 != null && jSONObject2.has(f39995aC)) {
            m26202a(jSONObject2.getString(f39995aC), vungleCreativeInfo, f39995aC);
        }
        if (vungleCreativeInfo.m26402p() == null && jSONObject2 != null && jSONObject2.has(f39996aD)) {
            m26202a(jSONObject2.getString(f39996aD), vungleCreativeInfo, f39996aD);
        }
        if (vungleCreativeInfo.m26402p() == null && jSONObject2 != null && jSONObject2.has(f39997aE)) {
            m26202a(jSONObject2.getString(f39997aE), vungleCreativeInfo, f39997aE);
        }
        if (vungleCreativeInfo.m26402p() == null && jSONObject3 != null && jSONObject3.has(f39993aA)) {
            Object obj = jSONObject3.get(f39993aA);
            if (obj instanceof String) {
                m26202a(jSONObject3.getString(f39993aA), vungleCreativeInfo, f39993aA);
                return;
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = jSONObject3.getJSONArray(f39993aA);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (vungleCreativeInfo.m26402p() == null) {
                        m26202a(jSONArray.getString(i), vungleCreativeInfo, "clickUrl_" + i);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m26200a(VungleCreativeInfo vungleCreativeInfo, String str, Map<String, String> map) throws JSONException {
        m26202a(str, vungleCreativeInfo, f39993aA);
        if (map != null) {
            for (String str2 : map.keySet()) {
                if (str2.startsWith(f39993aA)) {
                    m26202a(map.get(str2), vungleCreativeInfo, str2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m26199a(CreativeInfo creativeInfo, JSONObject jSONObject, boolean z) {
        JSONObject optJSONObject = jSONObject.optJSONObject(f40042ax);
        if (optJSONObject == null) {
            optJSONObject = jSONObject.optJSONObject(f40043ay);
        }
        if (optJSONObject != null) {
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(f40044az);
            if (optJSONObject2 != null) {
                String optString = optJSONObject2.optString(f40004aL);
                if (!TextUtils.isEmpty(optString)) {
                    if (z) {
                        creativeInfo.m26295A(CreativeInfo.f40155aK + optString);
                    } else {
                        creativeInfo.m26422z(optString);
                    }
                }
                String optString2 = optJSONObject2.optString(f40005aM);
                if (!TextUtils.isEmpty(optString2)) {
                    if (z) {
                        creativeInfo.m26295A(CreativeInfo.f40158aN + optString2);
                    } else {
                        creativeInfo.m26422z(optString2);
                    }
                }
                String optString3 = optJSONObject2.optString(f40006aN);
                if (!TextUtils.isEmpty(optString3)) {
                    if (z) {
                        creativeInfo.m26295A(CreativeInfo.f40159aO + optString3);
                    } else {
                        creativeInfo.m26422z(optString3);
                    }
                }
            }
            JSONObject optJSONObject3 = optJSONObject.optJSONObject(f40026ah);
            if (optJSONObject3 != null) {
                JSONObject optJSONObject4 = optJSONObject3.optJSONObject(f40007aO);
                if (optJSONObject4 != null) {
                    String optString4 = optJSONObject4.optString("url");
                    if (!TextUtils.isEmpty(optString4)) {
                        if (z) {
                            creativeInfo.m26295A(CreativeInfo.f40156aL + optString4);
                        } else {
                            creativeInfo.m26420y(optString4);
                        }
                    }
                }
                JSONObject optJSONObject5 = optJSONObject3.optJSONObject(f40008aP);
                if (optJSONObject5 != null) {
                    String optString5 = optJSONObject5.optString("url");
                    if (!TextUtils.isEmpty(optString5)) {
                        if (!z) {
                            creativeInfo.m26420y(optString5);
                            return;
                        }
                        creativeInfo.m26295A(CreativeInfo.f40157aM + optString5);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m26202a(String str, VungleCreativeInfo vungleCreativeInfo, String str2) {
        if (str != null) {
            str = C5672n.m27016o(str);
        }
        if (str != null) {
            vungleCreativeInfo.m26405q(str);
            Logger.m26788d(f40067p, "app package name will be updated from ", str2, " to ", str);
        }
    }

    /* renamed from: b */
    private Map<String, String> m26203b(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        try {
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (jSONObject.get(next) instanceof JSONArray) {
                        JSONArray jSONArray = jSONObject.getJSONArray(next);
                        Logger.m26788d(f40067p, "iterating over key '", next, "' , content: ", jSONArray.toString());
                        if (jSONArray.length() > 0) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                if (!hashMap.values().contains(jSONArray.getString(i))) {
                                    hashMap.put(next + "_" + i, jSONArray.getString(i));
                                    Logger.m26788d(f40067p, "collecting additional url: ", jSONArray.getString(i));
                                } else {
                                    Logger.m26788d(f40067p, "url already in map. skipping: ", jSONArray.getString(i));
                                }
                            }
                        }
                    } else {
                        Logger.m26788d(f40067p, "key '", next, "' is not a JSONArray, skipping");
                    }
                }
            } else {
                Logger.m26788d(f40067p, "tpat key does not exist, exiting");
            }
        } catch (JSONException e) {
            Logger.m26790e(f40067p, "Error collecting urls under tpat key", e);
        }
        return hashMap;
    }

    /* renamed from: a */
    private VungleCreativeInfo m26195a(File file) {
        if (file == null) {
            Logger.m26788d(f40067p, "get ad ID by video file - file is null");
            return null;
        }
        String m26194D = m26194D(file.getAbsolutePath());
        Logger.m26788d(f40067p, "get ad ID by video file - creative to ID map iteration, looking for '", m26194D, "', key set: ", f40048bc.keySet().toString());
        if (f40048bc != null && m26194D != null) {
            synchronized (f40048bc) {
                VungleCreativeInfo remove = f40048bc.remove(m26194D);
                if (remove != null) {
                    Logger.m26787d(f40067p, Logger.FeatureTag.CI_MATCHING, "get ad ID by video file - CI MATCH! creative found: ", m26194D);
                    return remove;
                }
                Iterator<String> it = f40048bc.keySet().iterator();
                while (it.hasNext()) {
                    VungleCreativeInfo vungleCreativeInfo = f40048bc.get(it.next());
                    if (vungleCreativeInfo.m26315N().equals(m26194D)) {
                        Logger.m26787d(f40067p, Logger.FeatureTag.CI_MATCHING, "get ad ID by video file - CI MATCH! creative found: ", m26194D);
                        return vungleCreativeInfo;
                    }
                }
            }
        }
        Logger.m26788d(f40067p, "get ad ID by video file - creative not found");
        return null;
    }

    /* renamed from: D */
    private String m26194D(String str) {
        if (str != null && str.split("/").length > 1) {
            String str2 = str.split("/")[str.split("/").length - 2];
            Logger.m26788d(f40067p, "ad ID to be searched: ", str2);
            return str2;
        }
        Logger.m26788d(f40067p, "file path is not according to the expected pattern: ", str, ", cannot extract CreativeId");
        return null;
    }

    /* renamed from: c */
    private boolean m26204c(JSONObject jSONObject) throws JSONException {
        return !((JSONObject) jSONObject.get(f40054c)).has(f40030al) ? true : true;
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

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d
    /* renamed from: i */
    public void mo26063i() {
        super.mo26063i();
        C5663e.m26853a(f40048bc, "VungleDiscovery:creativeToIdMap");
        C5663e.m26853a(f40049bd, "VungleDiscovery:mediaPlayerIdToCreativeInfo");
        C5663e.m26853a(f40050be, "VungleDiscovery:adToIdMap");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: l */
    public RedirectDetails.RedirectType mo25845l(String str) {
        if (str != null && str.startsWith(f40065n)) {
            if (str.contains("open")) {
                return RedirectDetails.RedirectType.REDIRECT;
            }
            return null;
        }
        return RedirectDetails.RedirectType.REDIRECT;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: m */
    public String mo25846m(String str) {
        if (str != null && str.contains(f40065n)) {
            return C5669k.m26921d(str, "url");
        }
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: w */
    public String mo25856w(String str) {
        try {
            if (str.startsWith("window.vungle.mraidBridge.notifyReadyEvent")) {
                String m26906a = C5669k.m26906a(str, "\"SESSION_ID\":\"", "\"");
                Logger.m26788d(f40067p, "get ad id from evaluate JS - session ID: ", m26906a);
                return m26906a;
            }
            return null;
        } catch (Throwable th) {
            Logger.m26788d(f40067p, "get ad id from evaluate JS exception", th);
            return null;
        }
    }
}
