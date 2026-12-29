package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5573c;
import com.safedk.android.analytics.brandsafety.C5617d;
import com.safedk.android.analytics.brandsafety.C5618e;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.InterfaceC5635v;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.C5601b;
import com.safedk.android.analytics.brandsafety.creatives.C5613f;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.C5615h;
import com.safedk.android.analytics.brandsafety.creatives.C5616i;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.C5659a;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URL;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC5606d implements AdNetworkDiscovery {

    /* renamed from: A */
    public static final String f39663A = "@!1:ad_fetch@!";

    /* renamed from: B */
    public static final String f39664B = "<title>Unity Ads WebView</title>";

    /* renamed from: C */
    public static final long f39665C = 1200000;

    /* renamed from: D */
    public static final long f39666D = 600000;

    /* renamed from: H */
    protected static final String f39667H = "extra_url";

    /* renamed from: b */
    private static final String f39668b = "BaseDiscovery";

    /* renamed from: c */
    private static final String f39669c = "Liftoff.init";

    /* renamed from: d */
    private static final String f39670d = "LiftoffOuterEnv.init";

    /* renamed from: e */
    private static final String f39671e = "privacyButtonClick";

    /* renamed from: j */
    private static final int f39673j = 30;

    /* renamed from: r */
    public static final String f39675r = "com.applovin.mediation.nativeAds.MaxNativeAdView";

    /* renamed from: s */
    public static final String f39676s = "onDataLoadedToWebView";

    /* renamed from: t */
    public static final String f39677t = "onResourceLoaded";

    /* renamed from: u */
    public static final String f39678u = "https://";

    /* renamed from: v */
    public static final String f39679v = "http://";

    /* renamed from: w */
    protected static final String f39680w = "mraid://tpat?event";

    /* renamed from: x */
    protected static final String f39681x = "checkpoint.0";

    /* renamed from: y */
    protected static final String f39682y = "checkpoint.100";

    /* renamed from: z */
    protected static final String f39683z = "video.close";

    /* renamed from: E */
    protected C5601b f39684E;

    /* renamed from: F */
    protected ConcurrentHashMap<C5616i, CreativeInfo> f39685F;

    /* renamed from: G */
    protected Set<String> f39686G;

    /* renamed from: I */
    protected String f39687I;

    /* renamed from: J */
    protected Map<String, CreativeInfo> f39688J;

    /* renamed from: K */
    protected Map<String, List<CreativeInfo>> f39689K;

    /* renamed from: L */
    protected Map<Integer, CreativeInfo> f39690L;

    /* renamed from: M */
    protected Map<String, CreativeInfo> f39691M;

    /* renamed from: N */
    protected Map<String, String> f39692N;

    /* renamed from: O */
    protected final ScheduledExecutorService f39693O;

    /* renamed from: P */
    protected final Map<C5616i, ScheduledFuture<?>> f39694P;

    /* renamed from: Q */
    protected final Map<C5617d, WeakReference<View>> f39695Q;

    /* renamed from: R */
    protected final Map<String, WeakReference<WebView>> f39696R;

    /* renamed from: S */
    protected final Map<Integer, CreativeInfo> f39697S;

    /* renamed from: T */
    protected Set<String> f39698T;

    /* renamed from: U */
    protected String f39699U;

    /* renamed from: g */
    private final Map<String, Set<String>> f39700g;

    /* renamed from: h */
    private InterfaceC5635v f39701h;

    /* renamed from: i */
    private InterfaceC5635v f39702i;

    /* renamed from: l */
    private String f39703l;

    /* renamed from: f */
    private static final Map<String, ArrayList<String>> f39672f = new HashMap();

    /* renamed from: k */
    private static final Map<String, WeakReference<WebView>> f39674k = new LimitedConcurrentHashMap(30);

    /* renamed from: B */
    protected abstract boolean mo26041B(String str);

    /* renamed from: a */
    protected abstract String mo26043a(String str, CreativeInfo creativeInfo);

    /* renamed from: a */
    protected abstract List<CreativeInfo> mo26044a(String str, String str2, Map<String, List<String>> map, C5605c.a aVar, byte[] bArr) throws JSONException;

    /* renamed from: b */
    protected abstract boolean mo26045b(String str, Bundle bundle);

    /* renamed from: h */
    private void m26080h() {
        this.f39684E = new C5601b();
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_DECODE_EXTRACTED_EXPRESSIONS_FROM_VAST, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_UPDATE_CREATIVE_INFO_FROM_VAST, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_GZIP_CONTENT, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, false);
        this.f39684E.m25992a(AdNetworkConfiguration.BITMAP_SCAN_TOP_MARGIN_PERCENT, 0.15f);
        this.f39684E.m25992a(AdNetworkConfiguration.BITMAP_SCAN_RIGHT_MARGIN_PERCENT, 0.15f);
        this.f39684E.m25992a(AdNetworkConfiguration.BITMAP_SCAN_LEFT_MARGIN_PERCENT, 0.15f);
        this.f39684E.m25992a(AdNetworkConfiguration.BITMAP_SCAN_BOTTOM_MARGIN_PERCENT, 0.15f);
        this.f39684E.m25997b(AdNetworkConfiguration.BITMAP_SCAN_SHOULD_CHECK_FOR_GREYSCALE, false);
        this.f39684E.m25997b(AdNetworkConfiguration.ENFORCE_CLOSE_INPUT_STREAM_VAST_IN_VAST, false);
        this.f39684E.m25997b(AdNetworkConfiguration.ENFORCE_CLOSE_INPUT_STREAM, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_MRECS, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_BANNERS, false);
        this.f39684E.m25997b(AdNetworkConfiguration.AVOID_CLEANING_PENDING_CI_LIST_ON_AD_END, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_BIDDING_INTERSTITIAL_IMPRESSION_MATCHING_BY_MAX, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_EXTRACT_AD_ID_FROM_BANNER_WEB_VIEW, false);
        this.f39684E.m25997b(AdNetworkConfiguration.AD_ID_EXTRACTED_FROM_BANNER_WEB_VIEW_IS_MAX_CREATIVE_ID, false);
        this.f39684E.m25997b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION, false);
        this.f39684E.m25997b(AdNetworkConfiguration.USE_INPUT_STREAM_EVENT_AS_RESOURCE_LOADED_INDICATION, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SDK_USES_PLACEMENT_ID_ARRAY, false);
        this.f39684E.m25997b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE, false);
        this.f39684E.m25997b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_BANNER_MULTIPLE_WEBVIEWS, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false);
        this.f39684E.m25996b(AdNetworkConfiguration.SDK_CUSTOM_VIEW_TYPE_NAME, (String) null);
        this.f39684E.m25992a(AdNetworkConfiguration.SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE, SafeDK.getInstance().m25096H());
        Logger.m26788d(this.f39703l, "SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE setting set for ", this.f39703l, ", value = ", Float.valueOf(SafeDK.getInstance().m25096H()));
        this.f39684E.m25997b(AdNetworkConfiguration.AD_NETWORK_INTERNAL_BROWSER_OPENS_IN_SAME_ACTIVITY, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_SCAN_OBJECT_USING_REFLECTION, false);
        this.f39684E.m25996b(AdNetworkConfiguration.AD_NETWORK_TO_IGNORE, (String) null);
        this.f39684E.m25993a(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_MAX_AGE, 1200000L);
        this.f39684E.m25997b(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_EXPIRATION, true);
        this.f39684E.m25993a(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_THRESHOLD, SafeDK.getInstance().m25108U());
        this.f39684E.m25997b(AdNetworkConfiguration.APP_OPEN_IMPRESSION_TRACKING_ENABLED, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_SCAN_INTERSTITIAL_VIEW_HIERARCHY_FOR_CI, false);
        this.f39684E.m25997b(AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_USE_EARLY_VAST_AD_TAG_URI_PARSING, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION_BY_MAX_EVENT, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_REPORT_AD_ID_ON_CI_CREATION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_INJECT_JS_TO_WEBVIEWS_NOT_YET_ATTACHED_TO_ACTIVITY, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_NATIVE_BANNERS_USING_BANNER_KEY, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_EXTRACT_TEXT_FROM_NATIVE_BANNERS, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_EXTRACT_TEXT_FROM_NATIVE_BANNERS, false);
        this.f39684E.m25993a(AdNetworkConfiguration.NUMBER_OF_VIEWS_REMOVED_IN_FULL_SCREEN_AD_THAT_INDICATES_EOV, 0L);
        this.f39684E.m25997b(AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID, false);
        this.f39684E.m25996b(AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID_MAX_NETWORK_NAMES, (String) null);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_IGNORE_BANNER_MULTI_AD_DID_CLICK_EVENT, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SET_AD_FORMAT_FROM_APPLOVIN_BUNDLE, false);
        this.f39684E.m25993a(AdNetworkConfiguration.FULL_SCREEN_CI_MAX_AGE, 1200000L);
        this.f39684E.m25993a(AdNetworkConfiguration.BANNER_CI_MAX_AGE, f39666D);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_INJECT_JS_TO_WEBVIEWS_FOR_TEXT_EXTRACTION, true);
        this.f39684E.m25996b(AdNetworkConfiguration.DONT_USE_PLACEMENT_ID_IN_BANNER_AD_INFO_KEY, "");
        this.f39684E.m25997b(AdNetworkConfiguration.DONT_REPORT_WEBVIEW_RESOURCE_LIST_IF_NO_CI, false);
        this.f39684E.m25997b(AdNetworkConfiguration.WEBVIEW_REPLACE_ON_AD_DISPLAY_FAIL, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_DECODE_AD_TAG_TWICE, false);
        this.f39684E.m25997b(AdNetworkConfiguration.DO_NOT_ADD_CI_TO_FINDER_PENDING_CI_LIST, false);
        this.f39684E.m25997b(AdNetworkConfiguration.NOTIFY_DISCOVERY_CLASS_ABOUT_FULL_SCREEN_MATCHING, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_DECODE_URLS_IN_CLICK_URL_RESOLUTION, true);
        this.f39684E.m25997b(AdNetworkConfiguration.AVOID_MATCHING_CI_FROM_BANNER_WEB_VIEW_BEFORE_SCANNING, false);
        this.f39684E.m25997b(AdNetworkConfiguration.MATCH_ON_BANNER_WEBVIEW_DETECTION, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_DELAY_BANNER_VIEWS_SCANNER, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_ALLOW_CI_MATCHING_WITH_INCOMPATIBLE_EVENT_IDS, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_ALLOW_REFLECTION_ON_OS_CLASSES, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_GET_HTML_TEXT_TRAVERSE_IFRAMES, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_BANNERS, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_DIFFERENT_ADS_IN_CROSS_ORIGIN_IFRAMES, false);
        this.f39684E.m25997b(AdNetworkConfiguration.CLEAR_FULLSCREEN_PENDING_CANDIDATES_ON_DID_FAIL_DISPLAY, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORTS_MEDIA_PLAYER_RELEASE_EOV, false);
        this.f39684E.m25997b(AdNetworkConfiguration.STORE_DECODED_QUESTION_MARK_IN_VIV_URL_LIST, false);
        this.f39684E.m25993a(AdNetworkConfiguration.MREC_SCREENSHOT_TAKING_DELAY, 0L);
        this.f39684E.m25996b(AdNetworkConfiguration.VAST_URL_QUERY_PARAMS_TO_IGNORE, (String) null);
        this.f39684E.m25997b(AdNetworkConfiguration.DOWNLOAD_INNER_VAST_URL_IF_NOT_LOADED, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_CAPTURE_SURFACE_VIEW_WHEN_USING_PIXELCOPY, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_CALL_RESOURCE_LOADED_FROM_SHOULD_INTERCEPT_REQUEST, false);
        this.f39684E.m25997b(AdNetworkConfiguration.PRINT_WEB_VIEW_CONTENTS_ON_HTML_LOAD, true);
        this.f39684E.m25997b(AdNetworkConfiguration.SUPPORT_WEBVIEW_COMMENT_EXTRACTION, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_ADD_BYTE_ARRAY_AS_PARAM_ON_AD_FETCHED, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_DECODE_BASE64_PREFECT_RECEIVED_BY_APPLOVIN, false);
        this.f39684E.m25997b(AdNetworkConfiguration.INJECT_SCRIPTS_IF_URL_IS_NULL, false);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_REPORT_VAST_ID_AS_CREATIVE_ID, false);
        this.f39684E.m25997b(AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false);
        this.f39684E.m25996b(AdNetworkConfiguration.FULLSCREEN_NEXT_BUTTON_TAG, (String) null);
        this.f39684E.m25996b(AdNetworkConfiguration.FULL_SCREEN_MULTI_VIEW_TAG_AD_SPECIFIC, (String) null);
        this.f39684E.m25997b(AdNetworkConfiguration.SHOULD_CHECK_ACTIVITY_CLICK_FOR_REDIRECTS, false);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public void mo25808b(CreativeInfo creativeInfo) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25801a(String str, Bundle bundle) {
        String m26939A = C5672n.m26939A(str);
        m26081E(str);
        boolean z = mo26100b(new C5616i(m26939A)) || mo26100b(new C5616i(str));
        boolean z2 = z || C5609l.m26146a(str) || mo26045b(str, bundle);
        if (z2) {
            Logger.m26788d(this.f39703l, "should follow input stream ? ", Boolean.valueOf(z2), ", vast? ", Boolean.valueOf(z), ", url=", str);
        }
        return z2;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: g */
    public boolean mo25840g(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public boolean mo25814b(String str, String str2) {
        m26081E(str);
        boolean contains = this.f39686G.contains(str);
        boolean z = contains || mo26041B(str);
        Logger.m26788d(this.f39703l, "should follow get url? ", Boolean.valueOf(z), ", vast media? ", Boolean.valueOf(contains), " url=", str, " webviewAddress=", str2);
        return z;
    }

    /* renamed from: E */
    protected void m26081E(String str) {
        Set<String> m26098b = m26098b(str, mo25818c());
        if (m26098b != null && m26098b.size() > 0) {
            str = m26090a(str, m26098b);
            Logger.m26788d(this.f39703l, "trigger video completed event - event url without query params=", str);
        }
        if (this.f39698T.remove(str)) {
            Logger.m26788d(this.f39703l, "Video completed event sdk=", this.f39699U, ", source ", str);
            SafeDK safeDK = SafeDK.getInstance();
            if (safeDK != null && safeDK.m25152z() != null) {
                safeDK.m25152z().m25600f(this.f39699U, "url-event");
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25788a(InterfaceC5635v interfaceC5635v) {
        this.f39701h = interfaceC5635v;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public void mo25809b(InterfaceC5635v interfaceC5635v) {
        this.f39702i = interfaceC5635v;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public List<CreativeInfo> mo25780a(String str, String str2, byte[] bArr, Map<String, List<String>> map, C5605c.a aVar) {
        if (str2 != null) {
            try {
                if (str2.length() != 0) {
                    CreativeInfo m26064C = m26064C(str);
                    if (m26064C == null) {
                        String m26067J = m26067J(str);
                        Logger.printFullVerboseLog(this.f39703l, "decoded URL: ", m26067J);
                        CreativeInfo m26064C2 = m26064C(m26067J);
                        if (m26064C2 == null) {
                            String replace = m26067J.replace("(%20|+)", " ");
                            if (!replace.equals(m26067J)) {
                                Logger.m26788d(this.f39703l, "decoded URL with spaces: ", replace);
                                m26064C = m26064C(replace);
                            }
                        }
                        m26064C = m26064C2;
                    }
                    if (m26064C != null) {
                        m26087a(m26064C, str, str2, true);
                        Logger.m26788d(this.f39703l, "vast processing was done in base.");
                        m26064C.m26388h(false);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(m26064C);
                        mo25820c(m26064C);
                        return arrayList;
                    }
                    C5609l.m26153b(this.f39699U, str, str2);
                    List<CreativeInfo> mo26044a = mo26044a(str, str2, map, aVar, bArr);
                    if ((mo26044a == null || mo26044a.isEmpty()) && C5615h.m26253b(str2)) {
                        this.f39692N.put(str, str2);
                        this.f39692N.put(m26067J(str), str2);
                    }
                    if (mo26044a != null && !mo26044a.isEmpty()) {
                        for (CreativeInfo creativeInfo : mo26044a) {
                            Logger.m26787d(this.f39703l, Logger.FeatureTag.PREFETCH, "ci saved id=", creativeInfo.m26313L(), ", is multi ad? ", Boolean.valueOf(creativeInfo.m26359an()), ", video url=", creativeInfo.m26307H());
                            if (mo25827d(creativeInfo)) {
                                mo25847n(creativeInfo.m26313L());
                            }
                            if (this.f39701h != null) {
                                Logger.m26788d(this.f39703l, "Calling event listener onPrefetchReceived for ", this.f39699U);
                                this.f39701h.m26561a(this.f39699U, str2, creativeInfo.m26398n() != null ? creativeInfo.m26398n() : creativeInfo.m26313L());
                            }
                            m26091a(aVar, str2, creativeInfo);
                        }
                        mo26063i();
                    }
                    return mo26044a;
                }
            } catch (Throwable th) {
                Logger.m26788d(this.f39703l, "generate info error parsing. msg: ", th.getMessage(), th);
                return null;
            }
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: f */
    public String mo25836f(String str) {
        if (this.f39702i != null && mo25765A(str)) {
            Logger.m26788d(this.f39703l, "Calling event listener shouldOverridePrefetch for ", this.f39699U);
            return this.f39702i.m26560a(this.f39699U);
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: A */
    public boolean mo25765A(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public void mo25820c(CreativeInfo creativeInfo) {
        HashSet<String> m26412u = creativeInfo.m26412u();
        Logger.printFullVerboseLog(this.f39703l, "handle previously saved vast ad tag uri - ci VastAdTagUri list= ", m26412u);
        if (m26412u != null) {
            int size = m26412u.size();
            Iterator<String> it = m26412u.iterator();
            while (it.hasNext()) {
                String next = it.next();
                String remove = this.f39692N.remove(next);
                if (remove == null) {
                    remove = this.f39692N.remove(m26067J(next));
                }
                Logger.m26788d(this.f39703l, "handle previously saved vast ad tag uri - vastAdTagUriValue found?=", remove);
                if (remove != null) {
                    Logger.m26788d(this.f39703l, "handle previously saved vast ad tag uri - vastAdTagUriValue found, updating vast ci");
                    m26087a(creativeInfo, next, remove, true);
                }
            }
            if (size < m26412u.size()) {
                mo25820c(creativeInfo);
            }
        }
    }

    /* renamed from: C */
    private CreativeInfo m26064C(String str) {
        CreativeInfo remove;
        C5616i m26076c = m26076c(new C5616i(str));
        if (this.f39685F.containsKey(m26076c)) {
            Logger.m26788d(this.f39703l, "vasts redirect url found: ", str);
            synchronized (this.f39685F) {
                remove = this.f39685F.remove(m26076c);
            }
            m26092a(m26076c);
            ScheduledFuture<?> remove2 = this.f39694P.remove(m26076c);
            if (remove2 == null) {
                return remove;
            }
            Logger.m26788d(this.f39703l, "canceling vast ad url timer. url: ", m26076c);
            remove2.cancel(true);
            return remove;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public List<CreativeInfo> mo25781a(WeakReference<View> weakReference, String str, BrandSafetyUtils.AdType adType) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public CreativeInfo mo25769a(Object obj) {
        CreativeInfo m26086N;
        if ((obj instanceof String) && (m26086N = m26086N((String) obj)) != null) {
            return m26086N;
        }
        return mo25806b(obj);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public CreativeInfo mo25806b(Object obj) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25773a(String str, String str2, WeakReference<WebView> weakReference) {
        return mo25817c(str, str2);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public String mo25817c(String str, String str2) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25791a(Object obj, Object obj2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public Pair<String, List<String>> mo25767a(Set<String> set) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: i */
    public int mo25842i(String str) {
        return 0;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: d */
    public void mo25826d(String str, String str2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25790a(FileInputStream fileInputStream, String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25796a() {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public void mo25810b(Object obj, Object obj2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public String mo25816c(Object obj) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25789a(FileInputStream fileInputStream, FileDescriptor fileDescriptor) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25774a(String str, String str2, byte[] bArr) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public void mo25819c(View view) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: d */
    public void mo25824d(View view) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public AdNetworkDiscovery.WebViewResourceMatchingMethod mo25805b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public boolean mo25833e(View view) {
        if (!BannerFinder.m25292c(view)) {
            return false;
        }
        Logger.m26788d(this.f39703l, "is ad view: ", view.getClass().getName(), " is an instance of a Max native ad view", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        return true;
    }

    /* renamed from: F */
    public static String m26065F(String str) {
        String str2;
        Throwable th;
        String str3 = null;
        try {
            if (str.contains(f39669c)) {
                str2 = m26071a(C5665g.m26873a("pinpoint_url\\\":\\\"([^\\\"]+)\""), str);
                if (str2 == null) {
                    try {
                        str3 = m26071a(C5665g.m26873a("click_config\\\":\\{\\\"clickthrough_url\\\":\\{\\\"url\\\":\\\"([^\\\"]+)\\\""), str);
                    } catch (Throwable th2) {
                        th = th2;
                        Logger.m26788d(f39668b, "Exception while getting click_url from dsp ad : ", th.getMessage(), th);
                        if (str2 != null) {
                        }
                        str2 = m26071a(C5665g.m26873a("OMG\\s+=\\s+.+\"clickUrl\".+?\"(.+?)\""), str);
                        return C5672n.m27027z(str2);
                    }
                } else {
                    str3 = str2;
                }
            }
            if (str.contains(f39670d)) {
                str2 = m26071a(C5665g.m26873a("\\{\\\"clickURLs\\\":\\{\\\"clickthroughURL\\\":\\{\\\"url\\\":\\\"([^\\\"]+)\\\""), str);
                if (str2 != null) {
                    Logger.m26788d(f39668b, f39670d, " url found : ", str2);
                }
                str3 = str2;
            }
            str2 = C5672n.m27027z(str3);
        } catch (Throwable th3) {
            str2 = str3;
            th = th3;
        }
        if (str2 != null || str2.isEmpty()) {
            str2 = m26071a(C5665g.m26873a("OMG\\s+=\\s+.+\"clickUrl\".+?\"(.+?)\""), str);
        }
        return C5672n.m27027z(str2);
    }

    /* renamed from: G */
    protected String m26082G(String str) {
        if (str.contains(f39669c)) {
            String m26071a = m26071a(C5665g.m26873a("bidBundle\\\":\\\"([^\\\"]+)\\\""), str);
            Logger.m26788d(this.f39703l, "packageName updated : ", m26071a);
            return m26071a;
        }
        return null;
    }

    /* renamed from: a */
    protected static String m26071a(Pattern pattern, String str) {
        try {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find() && matcher.groupCount() > 0) {
                Logger.m26788d(f39668b, "extract substring via pattern found pattern=", pattern, " , value = ", matcher.group(1));
                return matcher.group(1);
            }
            return null;
        } catch (Throwable th) {
            Logger.m26788d(f39668b, "Exception while extracting with regex : ", th.getMessage(), ", pattern : ", pattern, th);
            return null;
        }
    }

    /* renamed from: a */
    protected boolean m26095a(CreativeInfo creativeInfo, C5615h.a aVar, String str) {
        return m26096a(creativeInfo, aVar, str, (String) null);
    }

    /* renamed from: a */
    protected boolean m26096a(final CreativeInfo creativeInfo, final C5615h.a aVar, String str, String str2) {
        if (aVar == null || creativeInfo == null) {
            return false;
        }
        Logger.printFullVerboseLog(this.f39703l, "updating vast, url : ", str, ", CI: ", creativeInfo.m26346aa(), ", vast ad info: ", aVar);
        if (str2 == null) {
            creativeInfo.m26340a(C5626m.f40432B, new C5626m.a[0]);
        } else {
            creativeInfo.m26340a(C5626m.f40432B, new C5626m.a("typ", str2));
        }
        creativeInfo.m26310I(aVar.m26286t());
        boolean z = !creativeInfo.m26423z();
        creativeInfo.m26367b(true);
        if (z) {
            String m26264c = aVar.m26264c();
            if (m26264c != null) {
                creativeInfo.m26395l(m26264c);
                if (this.f39684E.m25998b(AdNetworkConfiguration.SHOULD_REPORT_VAST_ID_AS_CREATIVE_ID)) {
                    creativeInfo.m26392k(m26264c);
                }
            }
            String m26267d = aVar.m26267d();
            if (m26267d != null) {
                creativeInfo.m26401o(m26267d);
            }
            List<String> m26275i = aVar.m26275i();
            if (m26275i != null) {
                for (String str3 : m26275i) {
                    if (C5614g.m26236a(creativeInfo.m26318Q(), str3)) {
                        Logger.m26788d(this.f39703l, "adding impression url to dsp domains : ", str3);
                        creativeInfo.m26418x(str3);
                    }
                }
            } else {
                Logger.m26788d(this.f39703l, "impression list is empty");
            }
            List<String> m26282p = aVar.m26282p();
            if (m26282p != null) {
                for (String str4 : m26282p) {
                    if (C5614g.m26236a(creativeInfo.m26318Q(), str4)) {
                        Logger.m26788d(this.f39703l, "adding video tracking event url to dsp domains : ", str4);
                        creativeInfo.m26418x(str4);
                    }
                    m26101c(creativeInfo, str4);
                }
            } else {
                Logger.m26788d(this.f39703l, "No video tracking events");
            }
            List<String> m26283q = aVar.m26283q();
            if (m26283q != null) {
                for (String str5 : m26283q) {
                    if (C5614g.m26236a(creativeInfo.m26318Q(), str5)) {
                        Logger.m26788d(this.f39703l, "adding click tracking url to dsp domains : ", str5);
                        creativeInfo.m26418x(str5);
                    }
                }
            } else {
                Logger.m26788d(this.f39703l, "no click tracking urls");
            }
            List<String> m26284r = aVar.m26284r();
            if (m26284r != null) {
                for (String str6 : m26284r) {
                    if (C5614g.m26236a(creativeInfo.m26318Q(), str6)) {
                        Logger.m26788d(this.f39703l, "adding companion click tracking url to dsp domains : ", str6);
                        creativeInfo.m26418x(str6);
                    }
                }
            } else {
                Logger.m26788d(this.f39703l, "no companion click tracking urls");
            }
        }
        String m26270e = aVar.m26270e();
        if (m26270e != null) {
            String replace = m26270e.replace("+", "%2B");
            String m26939A = C5672n.m26939A(m26270e);
            String m26939A2 = C5672n.m26939A(replace);
            Logger.printFullVerboseLog(this.f39703l, "following vast uri: ", m26939A);
            Logger.printFullVerboseLog(this.f39703l, "following vast uri (replaced plus): ", m26939A2);
            C5613f c5613f = new C5613f(m26270e);
            final C5613f c5613f2 = new C5613f(m26939A);
            C5613f c5613f3 = new C5613f(m26939A2);
            synchronized (this.f39685F) {
                this.f39685F.put(c5613f, creativeInfo);
                this.f39685F.put(c5613f2, creativeInfo);
                this.f39685F.put(c5613f3, creativeInfo);
            }
            C5615h.f40106p.remove(c5613f);
            C5615h.f40106p.remove(c5613f2);
            C5615h.f40106p.remove(c5613f3);
            m26094a(str, (C5616i) c5613f);
            m26094a(str, (C5616i) c5613f2);
            m26094a(str, (C5616i) c5613f3);
            Logger.m26788d(this.f39703l, "adding vast ad url to list. url: ", c5613f2, ", ci: ", creativeInfo.m26346aa());
            creativeInfo.m26299C(m26270e);
            if (!z && this.f39684E.m25998b(AdNetworkConfiguration.DOWNLOAD_INNER_VAST_URL_IF_NOT_LOADED)) {
                Logger.m26788d(this.f39703l, "adding vast ad url timer. url: ", c5613f2);
                this.f39694P.put(c5613f2, this.f39693O.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.discoveries.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.m26788d(AbstractC5606d.this.f39703l, "timeout of vast ad url timer. url: ", c5613f2);
                        String m26270e2 = aVar.m26270e();
                        String m26085M = AbstractC5606d.this.m26085M(m26270e2);
                        Logger.printFullVerboseLog(AbstractC5606d.this.f39703l, "get vast info - ad tag uri content: ", m26085M);
                        if (!TextUtils.isEmpty(m26085M)) {
                            AbstractC5606d.this.m26096a(creativeInfo, C5615h.m26244a(m26085M, true, AbstractC5606d.this.f39699U), m26270e2, "manual");
                        }
                    }
                }, 5L, TimeUnit.SECONDS));
            }
        } else {
            String m26258a = aVar.m26258a();
            String m26261b = aVar.m26261b();
            if (m26258a != null) {
                creativeInfo.m26339a(m26258a, true);
                Logger.m26788d(this.f39703l, "will update click url: ", m26258a);
            } else {
                Logger.m26788d(this.f39703l, "click url is empty");
            }
            if (m26261b != null && !aVar.m26285s()) {
                creativeInfo.m26403p(m26261b);
                Logger.m26788d(this.f39703l, "will update video url : ", m26261b);
                if (C5672n.m27010i(m26261b)) {
                    String m27011j = C5672n.m27011j(m26261b);
                    Logger.m26788d(this.f39703l, "google video added : ", m27011j);
                    this.f39686G.add(m27011j);
                } else {
                    Logger.m26788d(this.f39703l, "video added : ", m26261b);
                    mo26043a(m26261b, creativeInfo);
                    this.f39686G.add(m26261b);
                }
            } else {
                Logger.m26788d(this.f39703l, "video url is empty");
            }
            List<String> m26276j = aVar.m26276j();
            Logger.m26788d(this.f39703l, "vast prefetchResourceUrls : ", m26276j);
            if (m26276j != null) {
                for (String str7 : m26276j) {
                    Logger.m26788d(this.f39703l, "vast prefetchResourceUrls item : ", m26276j);
                    String mo26043a = mo26043a(str7, creativeInfo);
                    if (mo26043a != null) {
                        Logger.m26788d(this.f39703l, "will add follow url : ", mo26043a);
                        this.f39686G.add(mo26043a);
                    }
                }
                creativeInfo.mo26366b(m26276j);
            } else {
                Logger.m26788d(this.f39703l, "no prefetch resource urls");
            }
            List<String> m26277k = aVar.m26277k();
            creativeInfo.m26369c(m26277k);
            Logger.m26788d(this.f39703l, "added static resource : ", m26277k);
            List<String> m26278l = aVar.m26278l();
            creativeInfo.m26369c(m26278l);
            Logger.m26788d(this.f39703l, "added script resource : ", m26278l);
            List<String> m26279m = aVar.m26279m();
            creativeInfo.m26369c(m26279m);
            Logger.m26788d(this.f39703l, "added html resource : ", m26279m);
            m26093a(creativeInfo, aVar.m26280n());
            if (aVar.m26285s()) {
                creativeInfo.m26350ae();
                Logger.m26788d(this.f39703l, "set params ", aVar.m26272f());
                creativeInfo.mo26304F(aVar.m26272f());
            }
            List<String> m26282p2 = aVar.m26282p();
            if (m26282p2 != null) {
                Iterator<String> it = m26282p2.iterator();
                while (it.hasNext()) {
                    m26101c(creativeInfo, it.next());
                }
            }
            List<String> m26274h = aVar.m26274h();
            if (m26274h != null) {
                Logger.m26788d(this.f39703l, "vast media list contains ", m26274h.toString());
                for (String str8 : m26274h) {
                    Logger.m26788d(this.f39703l, "vast media list item : ", str8);
                    String mo26043a2 = mo26043a(str8, creativeInfo);
                    if (mo26043a2 != null) {
                        Logger.m26788d(this.f39703l, "will add followUrl : ", mo26043a2);
                        this.f39686G.add(mo26043a2);
                    }
                }
                creativeInfo.m26369c(m26274h);
            } else {
                Logger.m26788d(this.f39703l, "no prefetch resource urls");
            }
            Logger.printFullVerboseLog(this.f39703l, "updated vast CI = ", creativeInfo.m26346aa());
        }
        return true;
    }

    /* renamed from: a */
    protected void m26094a(String str, C5616i c5616i) {
    }

    /* renamed from: a */
    protected void m26092a(C5616i c5616i) {
    }

    /* renamed from: a */
    protected String m26090a(String str, Set<String> set) {
        if (set != null && set.size() > 0) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                str = C5669k.m26925f(str, it.next());
            }
        }
        return str;
    }

    /* renamed from: h */
    private static String m26079h(String str, String str2) {
        return str.replaceAll("([?&;]+)(" + str2 + "=.*?)(&|$|;)", "$1");
    }

    /* renamed from: b */
    protected Set<String> m26098b(String str, Set<String> set) {
        if (set == null || set.size() == 0) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        Map<String, String> m26910a = C5669k.m26910a(str, false);
        if (m26910a != null) {
            for (Map.Entry<String, String> entry : m26910a.entrySet()) {
                if (set.contains(entry.getValue())) {
                    Logger.m26788d(this.f39703l, "identified macro : ", entry.getValue());
                    hashSet.add(entry.getKey());
                }
            }
        }
        if (hashSet.size() > 0) {
            Logger.m26788d(this.f39703l, "query params to ignore are ", hashSet);
        }
        return hashSet;
    }

    /* renamed from: a */
    protected C5615h.a m26087a(CreativeInfo creativeInfo, String str, String str2, boolean z) {
        boolean m25998b;
        C5601b m25940k = CreativeInfoManager.m25940k(creativeInfo.m26318Q());
        if (!CreativeInfoManager.f39341l) {
            m25998b = m25940k.m25998b(AdNetworkConfiguration.SHOULD_DECODE_EXTRACTED_EXPRESSIONS_FROM_VAST);
        } else {
            m25998b = true;
        }
        Logger.m26788d(this.f39703l, "sdk ", creativeInfo.m26318Q(), " config item SHOULD_DECODE_EXTRACTED_EXPRESSIONS_FROM_VAST is ", Boolean.valueOf(m25998b));
        C5615h.a m26244a = C5615h.m26244a(str2, m25998b, creativeInfo.m26318Q());
        m26095a(creativeInfo, m26244a, str);
        return m26244a;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public Set<String> mo25818c() {
        return C5659a.f41132b;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: d */
    public C5601b mo25822d() {
        return this.f39684E;
    }

    protected AbstractC5606d(String str, String str2) {
        this.f39685F = null;
        this.f39686G = new HashSet();
        this.f39692N = new HashMap();
        this.f39700g = new HashMap();
        this.f39693O = Executors.newScheduledThreadPool(1);
        this.f39694P = new HashMap();
        this.f39695Q = new HashMap();
        this.f39701h = null;
        this.f39702i = null;
        this.f39696R = new LimitedConcurrentHashMap(30);
        this.f39697S = new LimitedConcurrentHashMap(30);
        this.f39698T = new HashSet();
        this.f39699U = str;
        String sdkVersionByPackage = SdksMapping.getSdkVersionByPackage(str);
        Logger.m26788d(this.f39703l, "package version updated, package : ", str, ", version : ", sdkVersionByPackage);
        this.f39687I = sdkVersionByPackage;
        this.f39703l = str2;
        try {
            boolean contains = SafeDK.getInstance().m25109V().contains(str);
            Logger.m26788d(this.f39703l, "Discovery ctor started, packageName : ", str, ", Require data persistence = ", Boolean.valueOf(contains));
            if (contains) {
                this.f39685F = new PersistentConcurrentHashMap(this.f39703l + "_vastAdTagUriUrlsToFollow");
                Logger.m26788d(this.f39703l, "vast ad tag uri to follow loaded, key set=", this.f39685F.keySet());
                this.f39688J = new PersistentConcurrentHashMap(this.f39703l + "_adIdToCreatives");
                Logger.m26788d(this.f39703l, "ad id to creatives loaded, key set=", this.f39688J.keySet());
                this.f39689K = new PersistentConcurrentHashMap(this.f39703l + "_multiAdCreatives");
                Logger.m26788d(this.f39703l, "multi ad creatives loaded, key set=", this.f39689K.keySet());
                this.f39690L = new PersistentConcurrentHashMap(this.f39703l + "_contentHashCodeToCreatives");
                Logger.m26788d(this.f39703l, "content hash code to creatives loaded, key set=", this.f39690L.keySet());
                this.f39691M = new PersistentConcurrentHashMap(this.f39703l + "_webviewAddressToCreatives");
                Logger.m26788d(this.f39703l, "webview address to creatives loaded, key set=", this.f39691M.keySet());
            } else {
                this.f39685F = new ConcurrentHashMap<>();
                Logger.m26788d(this.f39703l, "vast ad tag uri to follow loaded (no persistence)");
                this.f39688J = new ConcurrentHashMap();
                Logger.m26788d(this.f39703l, "ad id to creatives loaded (no persistence)");
                this.f39689K = new ConcurrentHashMap();
                Logger.m26788d(this.f39703l, "multi ad creatives loaded (no persistence)");
                this.f39690L = new ConcurrentHashMap();
                Logger.m26788d(this.f39703l, "content hash code to creatives loaded (no persistence)");
                this.f39691M = new ConcurrentHashMap();
                Logger.m26788d(this.f39703l, "webview address to creatives loaded (no persistence)");
            }
        } catch (InvalidParameterException e) {
            Logger.m26790e(this.f39703l, "error initializing caching will not be available", e);
        }
        m26080h();
    }

    private AbstractC5606d() {
        this.f39685F = null;
        this.f39686G = new HashSet();
        this.f39692N = new HashMap();
        this.f39700g = new HashMap();
        this.f39693O = Executors.newScheduledThreadPool(1);
        this.f39694P = new HashMap();
        this.f39695Q = new HashMap();
        this.f39701h = null;
        this.f39702i = null;
        this.f39696R = new LimitedConcurrentHashMap(30);
        this.f39697S = new LimitedConcurrentHashMap(30);
        this.f39698T = new HashSet();
    }

    /* renamed from: H */
    protected boolean m26083H(String str) {
        String lowerCase = str.toLowerCase();
        return lowerCase.endsWith(".mp4") || lowerCase.endsWith(".webm") || lowerCase.endsWith(BrandSafetyUtils.f38767a) || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".webp");
    }

    /* renamed from: I */
    public static String m26066I(String str) {
        return C5669k.m26926g(C5672n.m27027z(str));
    }

    /* renamed from: J */
    public static String m26067J(String str) {
        return C5669k.m26926g(C5672n.m26939A(str));
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25794a(String str, String str2, String str3, String str4) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: j */
    public boolean mo25843j(String str) {
        if (mo26100b(new C5616i(str))) {
            return true;
        }
        return mo26100b(new C5616i(m26067J(str)));
    }

    /* renamed from: b */
    public boolean mo26100b(C5616i c5616i) {
        C5616i m26076c = m26076c(c5616i);
        boolean z = this.f39685F.containsKey(m26076c) || C5615h.f40106p.contains(m26076c);
        if (z) {
            Logger.m26788d(this.f39703l, "is VIV Url result is true for url ", m26076c);
        }
        return z;
    }

    /* renamed from: c */
    private C5616i m26076c(C5616i c5616i) {
        String[] m25932e = CreativeInfoManager.m25932e(this.f39699U);
        if (m25932e != null && m25932e.length > 0) {
            String m26908a = C5669k.m26908a(c5616i.toString(), m25932e);
            if (!m26908a.equals(c5616i.toString())) {
                Logger.printFullVerboseLog(this.f39703l, "removeVastAdTagUriQueryParamsIfNecessary , query params removed (", Arrays.toString(m25932e), ") in url ", c5616i.toString());
                return new C5616i(m26908a);
            }
        }
        return c5616i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public List<String> mo25829e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f39667H);
        return arrayList;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25770a(Bundle bundle) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: k */
    public boolean mo25844k(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25771a(View view, BrandSafetyUtils.AdType adType) {
        String str = null;
        if (mo25833e(view)) {
            String name = view.getClass().getName();
            Logger.m26788d(this.f39703l, "get ad ID from view started, ad view: ", view);
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList<String> arrayList = f39672f.get(name);
            if (arrayList != null) {
                Logger.m26788d(this.f39703l, "get ad ID from view, found previous traversal path of ", name, ": ", arrayList);
                str = m26069a(adType, arrayList, view);
            }
            if (str == null) {
                HashSet hashSet = new HashSet();
                ArrayList<String> arrayList2 = new ArrayList<>();
                String m26089a = m26089a(adType, view, arrayList2, hashSet);
                if (m26089a != null) {
                    f39672f.put(name, arrayList2);
                    Logger.printFullVerboseLog(this.f39703l, "get ad ID from view, saving traversal path of ", name, " for later use: ", arrayList2);
                }
                str = m26089a;
            }
            Logger.m26788d(this.f39703l, "get ad ID from view - travel time ", Long.valueOf(System.currentTimeMillis() - currentTimeMillis), " ms");
        }
        if (str != null) {
            Logger.m26787d(this.f39703l, Logger.FeatureTag.CI_MATCHING, "get ad ID from view - ad ID: ", str);
        }
        return str;
    }

    /* renamed from: j */
    protected List<String> m26105j() {
        return null;
    }

    /* renamed from: a */
    protected String m26089a(BrandSafetyUtils.AdType adType, Object obj, List<String> list, Set<Object> set) {
        List<String> m26105j = m26105j();
        if (m26105j == null || m26105j.size() == 0 || obj == null || set.contains(obj)) {
            return null;
        }
        set.add(obj);
        Class<?> cls = obj.getClass();
        ArrayList<Field> arrayList = new ArrayList();
        boolean m25904a = CreativeInfoManager.m25904a(this.f39699U, AdNetworkConfiguration.SHOULD_ALLOW_REFLECTION_ON_OS_CLASSES, false);
        while (true) {
            arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
            cls = cls.getSuperclass();
            if (cls == null || (!m26073a(cls.getName(), m26105j) && !m25904a)) {
                break;
            }
        }
        for (Field field : arrayList) {
            field.setAccessible(true);
            try {
                Object obj2 = field.get(obj);
                if (obj2 == null) {
                    continue;
                } else if (m26073a(obj2.getClass().getName(), m26105j)) {
                    list.add(field.getName());
                    String m26089a = m26089a(adType, obj2, list, set);
                    if (m26089a == null) {
                        list.remove(list.size() - 1);
                    } else {
                        return m26089a;
                    }
                } else {
                    String m26088a = m26088a(adType, obj2, field.getName());
                    if (m26088a != null) {
                        Logger.m26788d(this.f39703l, "extract ad info (base), adId =  ", m26088a);
                        list.add(field.getName());
                        return m26088a;
                    }
                    continue;
                }
            } catch (Throwable th) {
                Logger.m26788d(this.f39703l, "Exception in extract ad info : ", th.getClass().getName(), ", ", th.getMessage());
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean m26073a(String str, List<String> list) {
        if (list != null && list.size() > 0) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        com.safedk.android.utils.Logger.m26788d(r10.f39703l, "extract ad info using saved traversal path, field not found");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
    
        return null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m26069a(com.safedk.android.analytics.brandsafety.BrandSafetyUtils.AdType r11, java.util.ArrayList<java.lang.String> r12, java.lang.Object r13) {
        /*
            r10 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            r3 = 0
            java.lang.String r4 = r10.f39699U     // Catch: java.lang.Throwable -> L89
            com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration r5 = com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration.SHOULD_ALLOW_REFLECTION_ON_OS_CLASSES     // Catch: java.lang.Throwable -> L89
            boolean r4 = com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.m25904a(r4, r5, r2)     // Catch: java.lang.Throwable -> L89
            java.util.List r5 = r10.m26105j()     // Catch: java.lang.Throwable -> L89
            if (r5 == 0) goto L88
            int r6 = r5.size()     // Catch: java.lang.Throwable -> L89
            if (r6 == 0) goto L88
            if (r12 == 0) goto L88
            if (r13 != 0) goto L1e
            goto L88
        L1e:
            java.lang.String r6 = r10.f39703l     // Catch: java.lang.Throwable -> L89
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L89
            java.lang.String r8 = "extract ad info using saved traversal path: "
            r7[r2] = r8     // Catch: java.lang.Throwable -> L89
            r7[r1] = r12     // Catch: java.lang.Throwable -> L89
            com.safedk.android.utils.Logger.m26788d(r6, r7)     // Catch: java.lang.Throwable -> L89
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> L89
            r6 = r3
        L31:
            boolean r7 = r12.hasNext()     // Catch: java.lang.Throwable -> L89
            if (r7 == 0) goto L7a
            java.lang.Object r6 = r12.next()     // Catch: java.lang.Throwable -> L89
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L89
            if (r13 != 0) goto L40
            return r3
        L40:
            java.lang.Class r7 = r13.getClass()     // Catch: java.lang.Throwable -> L89
            r8 = r3
        L46:
            java.lang.reflect.Field r9 = r7.getDeclaredField(r6)     // Catch: java.lang.NoSuchFieldException -> L4d java.lang.Throwable -> L89
            r8 = r9
            goto L52
        L4d:
            r9 = move-exception
            java.lang.Class r7 = r7.getSuperclass()     // Catch: java.lang.Throwable -> L89
        L52:
            if (r8 != 0) goto L62
            if (r7 == 0) goto L62
            java.lang.String r9 = r7.getName()     // Catch: java.lang.Throwable -> L89
            boolean r9 = r10.m26073a(r9, r5)     // Catch: java.lang.Throwable -> L89
            if (r9 != 0) goto L46
            if (r4 != 0) goto L46
        L62:
            if (r8 != 0) goto L70
            java.lang.String r11 = r10.f39703l     // Catch: java.lang.Throwable -> L89
            java.lang.Object[] r12 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L89
            java.lang.String r13 = "extract ad info using saved traversal path, field not found"
            r12[r2] = r13     // Catch: java.lang.Throwable -> L89
            com.safedk.android.utils.Logger.m26788d(r11, r12)     // Catch: java.lang.Throwable -> L89
            return r3
        L70:
            r8.setAccessible(r1)     // Catch: java.lang.Throwable -> L89
            java.lang.Object r13 = r8.get(r13)     // Catch: java.lang.Throwable -> L89
            r6 = r8
            goto L31
        L7a:
            if (r13 == 0) goto L87
            if (r6 == 0) goto L87
            java.lang.String r12 = r6.getName()     // Catch: java.lang.Throwable -> L89
            java.lang.String r11 = r10.m26088a(r11, r13, r12)     // Catch: java.lang.Throwable -> L89
            return r11
        L87:
            goto L9e
        L88:
            return r3
        L89:
            r11 = move-exception
            java.lang.String r12 = r10.f39703l
            r13 = 3
            java.lang.Object[] r13 = new java.lang.Object[r13]
            java.lang.String r4 = "extract ad info exception: "
            r13[r2] = r4
            java.lang.String r2 = r11.getMessage()
            r13[r1] = r2
            r13[r0] = r11
            com.safedk.android.utils.Logger.m26790e(r12, r13)
        L9e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d.m26069a(com.safedk.android.analytics.brandsafety.BrandSafetyUtils$AdType, java.util.ArrayList, java.lang.Object):java.lang.String");
    }

    /* renamed from: a */
    protected String m26088a(BrandSafetyUtils.AdType adType, Object obj, String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: f */
    public String mo25835f() {
        return this.f39703l;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public WeakReference<WebView> mo25776a(List<WeakReference<WebView>> list, String str) {
        if (list != null && list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    /* renamed from: i */
    public void mo26063i() {
        Logger.m26788d(this.f39703l, "base clear old CIs started");
        C5663e.m26853a(this.f39685F, this.f39703l + ":vastAdTagUriUrlsToFollow");
        C5663e.m26853a(this.f39688J, this.f39703l + ":adIdToCreatives");
        C5663e.m26853a(this.f39689K, this.f39703l + ":multiAdCreatives");
        C5663e.m26853a(this.f39690L, this.f39703l + ":contentHashCodeToCreatives");
        C5663e.m26853a(this.f39691M, this.f39703l + ":webviewAddressToCreatives");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25797a(View view) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public boolean mo25812b(View view) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25804a(String str, String str2) {
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25800a(String str) {
        return str.startsWith(f39680w);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public boolean mo25813b(String str) {
        return str.endsWith(f39681x);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public boolean mo25821c(String str) {
        return str.endsWith(f39682y) || str.endsWith(f39683z);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: d */
    public boolean mo25828d(String str) {
        return str.endsWith(f39671e);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: l */
    public RedirectDetails.RedirectType mo25845l(String str) {
        return RedirectDetails.RedirectType.REDIRECT;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: m */
    public String mo25846m(String str) {
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public void mo25831e(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25799a(C5618e c5618e, List<String> list, String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: f */
    public BrandSafetyUtils.AdType mo25834f(View view) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public long mo25766a(CreativeInfo creativeInfo) {
        return SafeDK.getInstance().m25092D();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25803a(String str, Object obj) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: n */
    public boolean mo25847n(String str) {
        return false;
    }

    /* renamed from: a */
    public boolean m26097a(String str, String str2, Map<String, WeakReference<WebView>> map, Map<String, CreativeInfo> map2, String str3) {
        try {
            Logger.printFullVerboseLog(this.f39703l, "try reverse matching: source: ", str);
        } catch (Throwable th) {
            Logger.printFullVerboseLog(this.f39703l, "try reverse matching encountered exception: ", th);
        }
        if (str != null && map.containsKey(str)) {
            WeakReference<WebView> weakReference = map.get(str);
            if (!C5672n.m26976a((Reference<?>) weakReference)) {
                Logger.m26788d(this.f39703l, "try reverse matching: webViewRef is null or points to null - webviewRef: ", weakReference);
                return false;
            }
            WebView webView = weakReference.get();
            if (map2.containsKey(str)) {
                CreativeInfo creativeInfo = map2.get(str);
                if (creativeInfo != null) {
                    String m26313L = creativeInfo.m26313L();
                    if ((str3.equals(f39676s) && m26102c(webView, m26313L)) || (str3.equals(f39677t) && !mo25778a(webView, m26313L).isEmpty())) {
                        Logger.m26787d(this.f39703l, Logger.FeatureTag.CI_MATCHING, "try reverse matching: found a match using reverse! adId=", m26313L);
                        return true;
                    }
                }
            } else {
                Logger.m26788d(this.f39703l, "try reverse matching: keyToCIsMap does not contain source");
            }
            return false;
        }
        Logger.m26788d(this.f39703l, "try reverse matching: source is null or not in sourceToWebviewRef");
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: o */
    public void mo25848o(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: p */
    public void mo25849p(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25783a(ViewGroup viewGroup, List<WeakReference<View>> list) {
    }

    /* renamed from: g */
    public boolean m26103g(View view) {
        if (view == null || !view.getClass().getName().contains("exoplayer")) {
            return false;
        }
        Logger.m26788d(this.f39703l, "native video player identified, view: ", view);
        return true;
    }

    /* renamed from: h */
    public boolean m26104h(View view) {
        if (view.getClass().getName().contains("exoplayer")) {
            return false;
        }
        if (!(view instanceof ViewGroup)) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean z = true;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            z = z && m26104h(viewGroup.getChildAt(i));
        }
        return z;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25785a(WebView webView, Object obj) {
    }

    /* renamed from: K */
    protected WebView m26084K(String str) {
        WeakReference<WebView> weakReference = this.f39696R.get(str);
        if (weakReference == null && (weakReference = m26068L(str)) != null && weakReference.get() != null) {
            this.f39696R.put(str, weakReference);
        }
        if (weakReference != null && weakReference.get() == null) {
            this.f39696R.remove(str);
        }
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: b */
    public static void m26074b(WebView webView, Object obj) {
        f39674k.put(BrandSafetyUtils.m25366a(obj), new WeakReference<>(webView));
    }

    /* renamed from: L */
    public static WeakReference<WebView> m26068L(String str) {
        return f39674k.remove(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25792a(Object obj, String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public WeakReference<View> mo25775a(C5617d c5617d) {
        return this.f39695Q.get(c5617d);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25787a(C5617d c5617d, List<WeakReference<View>> list) {
        for (WeakReference<View> weakReference : list) {
            if (weakReference != null && weakReference.get() != null && (weakReference.get() instanceof MaxNativeAdView)) {
                Logger.m26788d(this.f39703l, "save screenshot view - saving view= ", weakReference.get(), ", with key= ", c5617d);
                this.f39695Q.put(c5617d, new WeakReference<>(weakReference.get()));
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25782a(View view, int i, int i2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: c */
    public CreativeInfo mo25815c(Object obj, Object obj2) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: q */
    public boolean mo25850q(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public void mo25832e(String str, String str2) {
        Set<String> set = this.f39700g.get(str);
        if (set == null) {
            set = new HashSet<>();
            this.f39700g.put(str, set);
        }
        set.add(str2);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public List<CreativeInfo> mo25778a(WebView webView, String str) {
        String m25366a = BrandSafetyUtils.m25366a((Object) webView);
        List<CreativeInfo> mo25853t = mo25853t(str);
        Logger.m26788d(this.f39703l, "adIdFoundOnResource - ad id: ", str, " ci: ", mo25853t);
        if (this.f39684E.m25998b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_BANNER_MULTIPLE_WEBVIEWS)) {
            mo25832e(str, m25366a);
        }
        if (mo25853t.isEmpty()) {
            Logger.m26788d(this.f39703l, "adIdFoundOnResource - ci list is empty, exiting");
            return mo25853t;
        }
        for (CreativeInfo creativeInfo : mo25853t) {
            Logger.printFullVerboseLog(this.f39703l, "Ad identified, ci : ", creativeInfo.m26346aa());
            BrandSafetyUtils.AdType m26312K = creativeInfo.m26312K();
            creativeInfo.m26335a((Object) webView);
            if (m26312K == BrandSafetyUtils.AdType.INTERSTITIAL || m26312K == BrandSafetyUtils.AdType.BANNER || m26312K == BrandSafetyUtils.AdType.MREC) {
                Logger.printFullVerboseLog(this.f39703l, "Ad identified, setting creative in ad finder, adType=", m26312K, ", click url=", creativeInfo.m26314M());
                CreativeInfoManager.m25901a(creativeInfo, CreativeInfo.f40183l);
                creativeInfo.m26368b(this.f39690L);
            } else if (m25366a != null) {
                Logger.m26788d(this.f39703l, "Linking ad id ", str, " to web view ", m25366a);
                synchronized (this.f39691M) {
                    this.f39691M.put(m25366a, creativeInfo);
                }
            } else {
                continue;
            }
        }
        mo25848o(str);
        return mo25853t;
    }

    /* renamed from: c */
    protected boolean m26102c(WebView webView, String str) {
        String m25366a = BrandSafetyUtils.m25366a((Object) webView);
        List<CreativeInfo> mo25853t = mo25853t(str);
        Logger.m26787d(this.f39703l, Logger.FeatureTag.CI_MATCHING, "ad ID found on data loaded - ad id: ", str, " ci: ", mo25853t);
        if (mo25853t.isEmpty()) {
            Logger.m26788d(this.f39703l, "ad ID found on data loaded - ci list is empty, exiting");
            return false;
        }
        for (CreativeInfo creativeInfo : mo25853t) {
            if (creativeInfo.m26312K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.m26312K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.m26312K() == BrandSafetyUtils.AdType.MREC) {
                creativeInfo.m26368b(this.f39690L);
                creativeInfo.m26335a((Object) webView);
                CreativeInfoManager.m25901a(creativeInfo, CreativeInfo.f40183l);
                if (creativeInfo.m26312K() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                    SafeDKWebAppInterface.m26662a(m25366a);
                }
            }
        }
        mo25848o(str);
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25802a(String str, C5618e c5618e) {
        if (c5618e.m25762x() != null) {
            Iterator<String> it = this.f39700g.keySet().iterator();
            while (it.hasNext()) {
                Set<String> set = this.f39700g.get(it.next());
                if (set != null && set.contains(str)) {
                    Iterator<String> it2 = c5618e.m25762x().iterator();
                    while (it2.hasNext()) {
                        if (set.contains(it2.next())) {
                            Logger.m26788d(this.f39703l, "should verify matching multiple webViews: found multiple webview addresses for one banner. webViewAddresses: ", set, ", views hierarchy: ", c5618e.m25762x());
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: r */
    public Set<String> mo25851r(String str) {
        if (str != null) {
            Iterator<String> it = this.f39700g.keySet().iterator();
            while (it.hasNext()) {
                Set<String> set = this.f39700g.get(it.next());
                if (set != null && set.contains(str)) {
                    Logger.m26788d(this.f39703l, "getAllWebViewsForBanner: found multiple webviews. webviewAddress= ", str, ", addresses= ", set);
                    return set;
                }
            }
        }
        return new HashSet();
    }

    /* renamed from: e */
    private void m26078e(CreativeInfo creativeInfo) {
        mo25786a(creativeInfo, creativeInfo.m26313L());
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25786a(CreativeInfo creativeInfo, String str) {
        List<CreativeInfo> list = this.f39689K.get(str);
        if (list == null) {
            list = new ArrayList<>();
            synchronized (this.f39689K) {
                this.f39689K.put(str, list);
            }
        }
        Logger.m26788d(this.f39703l, "storing creative info to multi ad CI list: ", creativeInfo.m26346aa());
        synchronized (list) {
            list.add(creativeInfo);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: d */
    public boolean mo25827d(CreativeInfo creativeInfo) {
        if (creativeInfo == null || creativeInfo.m26313L() == null) {
            Logger.m26788d(this.f39703l, "store Creative Info creative info is null or CIs ID is null, cannot store it.");
            return false;
        }
        synchronized (this.f39688J) {
            if (creativeInfo.m26359an()) {
                m26078e(creativeInfo);
                if (this.f39688J.containsKey(creativeInfo.m26313L())) {
                    return false;
                }
            }
            if (this.f39688J.containsKey(creativeInfo.m26313L())) {
                Logger.printFullVerboseLog(this.f39703l, "store creative info, ad key exists : ", creativeInfo.m26313L());
            }
            this.f39688J.put(creativeInfo.m26313L(), creativeInfo);
            Logger.printFullVerboseLog(this.f39703l, "store creative info, CI stored, ID: ", creativeInfo.m26313L());
            if (!creativeInfo.m26345a(this.f39690L)) {
                Logger.m26788d(this.f39703l, "store creative info, creative info content hashcode is null, cannot store it.");
            } else {
                Logger.m26788d(this.f39703l, "store creative info, storing creative info with hashcode: ", Integer.valueOf(creativeInfo.m26320S()), ", CI: ", creativeInfo.m26346aa());
            }
            return true;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: t */
    public List<CreativeInfo> mo25853t(String str) {
        CreativeInfo creativeInfo;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f39688J) {
            Logger.printFullVerboseLog(this.f39703l, "get CIs by ad id keys : ", this.f39688J.keySet());
            creativeInfo = this.f39688J.get(str);
        }
        if (creativeInfo != null) {
            if (this.f39684E.m25998b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE)) {
                Logger.m26788d(this.f39703l, "get CIs by ad id, reset expiration time as network support prefetch reuse. ci id = ", creativeInfo.m26313L());
                creativeInfo.m26349ad();
            } else {
                Logger.m26788d(this.f39703l, "get CIs by ad id retrieved ci for ", str, ", ci : ", creativeInfo.m26346aa());
            }
            Logger.m26788d(this.f39703l, "get CIs by ad id, ci: ", creativeInfo.m26346aa(), ", is multiple ad: ", Boolean.valueOf(creativeInfo.m26359an()));
            List<CreativeInfo> mo25854u = mo25854u(str);
            if (mo25854u == null || mo25854u.isEmpty()) {
                arrayList.add(creativeInfo);
            } else {
                arrayList.addAll(mo25854u);
                Iterator<CreativeInfo> it = mo25854u.iterator();
                while (it.hasNext()) {
                    it.next().m26360ao();
                }
            }
        }
        Logger.m26788d(this.f39703l, "get CIs by ad id, number of CIs: ", Integer.valueOf(arrayList.size()), ", ad id: ", str);
        return arrayList;
    }

    /* renamed from: b */
    protected void m26099b(CreativeInfo creativeInfo, String str) {
        Iterator<CreativeInfo> it = mo25853t(creativeInfo.m26313L()).iterator();
        while (it.hasNext()) {
            it.next().m26411t(str);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: u */
    public List<CreativeInfo> mo25854u(String str) {
        return this.f39689K.get(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public List<CreativeInfo> mo25777a(int i) {
        CreativeInfo remove;
        List<CreativeInfo> remove2;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f39690L) {
            remove = this.f39690L.remove(Integer.valueOf(i));
        }
        if (remove != null) {
            arrayList.add(remove);
            if (remove.m26359an()) {
                synchronized (this.f39689K) {
                    remove2 = this.f39689K.remove(remove.m26313L());
                }
                if (remove2 != null) {
                    arrayList.addAll(remove2);
                }
            }
        }
        Logger.m26788d(this.f39703l, "get CIs by hash code, number of CIs: ", Integer.valueOf(arrayList.size()), ", hash code: ", Integer.valueOf(i));
        return arrayList;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: v */
    public List<CreativeInfo> mo25855v(String str) {
        List<CreativeInfo> remove;
        if (str == null) {
            return null;
        }
        synchronized (this.f39689K) {
            remove = this.f39689K.remove(str);
        }
        return remove;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public List<CreativeInfo> mo25779a(String str, String str2, WebView webView) {
        String mo25773a = mo25773a(str, str2, new WeakReference<>(webView));
        if (mo25773a != null) {
            return mo25778a(webView, mo25773a);
        }
        return new ArrayList();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25793a(String str, String str2, BrandSafetyEvent.AdFormatType adFormatType, Object obj) {
        String mo25817c = mo25817c(str2, str2);
        if (mo25817c != null) {
            Logger.printFullVerboseLog(this.f39703l, "handling shown ad by api, format: ", adFormatType, ", ad id: ", mo25817c);
            if (adFormatType == BrandSafetyEvent.AdFormatType.INTER || adFormatType == BrandSafetyEvent.AdFormatType.NATIVE) {
                for (CreativeInfo creativeInfo : mo25853t(mo25817c)) {
                    creativeInfo.m26335a(obj);
                    CreativeInfoManager.m25901a(creativeInfo, CreativeInfo.f40184m);
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: d */
    public void mo25825d(Object obj, Object obj2) {
        CreativeInfo mo25769a = mo25769a(obj);
        boolean z = true;
        if (mo25769a == null) {
            Logger.m26788d(this.f39703l, "ad object ready impl, no CI returned.");
            mo25791a(obj, obj2);
            return;
        }
        Logger.m26787d(this.f39703l, Logger.FeatureTag.CI_MATCHING, "ad object ready impl, calling set creative in ad finder with ", mo25769a);
        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(this.f39699U);
        if (m25939j != null) {
            CreativeInfoManager.m25878a(m25939j, mo25769a, obj2);
        }
        if (BrandSafetyUtils.AdType.NATIVE.equals(mo25769a.m26312K()) && obj2 == null) {
            z = false;
        }
        if (z) {
            mo25852s(mo25769a.m26313L());
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public String mo25772a(WebView webView, String str, String str2) {
        return str2;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public void mo25811b(String str, String str2, WebView webView) {
        String m26932m = C5669k.m26932m(str2);
        Logger.m26788d(this.f39703l, "data loaded to webView: ", webView, ", package: ", this.f39699U);
        String mo25773a = mo25773a(m26932m, str, new WeakReference<>(webView));
        Logger.m26788d(this.f39703l, "data loaded to webView ad id ", mo25773a);
        String m25366a = BrandSafetyUtils.m25366a((Object) webView);
        if (mo25773a != null) {
            m26102c(webView, mo25773a);
            return;
        }
        int mo25842i = mo25842i(str2);
        Logger.m26788d(this.f39703l, "Trying to match by hashcode: ", Integer.valueOf(mo25842i));
        List<CreativeInfo> mo25777a = mo25777a(mo25842i);
        if (!mo25777a.isEmpty()) {
            Logger.m26787d(this.f39703l, Logger.FeatureTag.CI_MATCHING, "match found by hashcode: ", Integer.valueOf(mo25842i));
        }
        for (CreativeInfo creativeInfo : mo25777a) {
            Iterator<String> it = C5672n.m27009h(str2).iterator();
            while (it.hasNext()) {
                C5614g.m26225a(creativeInfo.m26318Q(), webView, it.next(), (Map<String, String>) null);
            }
            creativeInfo.m26335a((Object) webView);
            if (!this.f39684E.m25998b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE)) {
                synchronized (this.f39688J) {
                    this.f39688J.remove(creativeInfo.m26313L());
                }
            }
            if (creativeInfo.m26312K() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                SafeDKWebAppInterface.m26662a(m25366a);
            }
            if (TextUtils.isEmpty(m25366a)) {
                Logger.m26788d(this.f39703l, "webView address is empty - can't link creative info to webview");
            }
            Logger.m26788d(this.f39703l, "linking ", Integer.valueOf(creativeInfo.m26320S()), " to web view ", m25366a);
            synchronized (this.f39691M) {
                this.f39691M.put(m25366a, creativeInfo);
            }
            if (creativeInfo.m26312K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.m26312K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.m26312K() == BrandSafetyUtils.AdType.MREC) {
                CreativeInfoManager.m25903a(creativeInfo, CreativeInfo.f40181j, (String) null, String.valueOf(creativeInfo.m26320S()));
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: s */
    public void mo25852s(String str) {
        CreativeInfo remove;
        Logger.m26788d(this.f39703l, "remove CIs by ad id, started, ci id = ", str);
        if (str == null) {
            return;
        }
        synchronized (this.f39688J) {
            if (this.f39684E.m25998b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE)) {
                remove = this.f39688J.get(str);
                if (remove != null) {
                    Logger.m26788d(this.f39703l, "remove CIs by ad id, reset expiration time as network support prefetch reuse. ci id = ", remove.m26313L(), ", ad type = ", remove.m26312K());
                    List<CreativeInfo> list = this.f39689K.get(str);
                    if (list == null || list.isEmpty()) {
                        list = new ArrayList<>();
                        list.add(remove);
                    }
                    for (CreativeInfo creativeInfo : list) {
                        creativeInfo.m26349ad();
                        creativeInfo.m26344a(false);
                        creativeInfo.m26333a((Boolean) false);
                    }
                }
            } else {
                remove = this.f39688J.remove(str);
                if (remove != null) {
                    Logger.m26788d(this.f39703l, "remove CIs by ad id, ci removed. ci id = ", remove.m26313L(), ", ad type = ", remove.m26312K());
                } else {
                    Logger.m26788d(this.f39703l, "remove CIs by ad id, ci not found, id = ", str);
                }
                this.f39689K.remove(str);
            }
        }
        if (remove != null) {
            remove.m26368b(this.f39690L);
            remove.m26373c(this.f39691M);
        }
    }

    /* renamed from: a */
    protected static boolean m26072a(String str, CreativeInfo creativeInfo, Map<Integer, Set<CreativeInfo>> map) {
        Iterator<Map.Entry<Integer, Set<CreativeInfo>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Set<CreativeInfo>> next = it.next();
            if (next.getValue() != null && next.getValue().contains(creativeInfo)) {
                Logger.m26788d(str, "is matched by media player - removing ci id= ", creativeInfo.m26313L(), ",   video url= ", next.getKey());
                it.remove();
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    protected void m26101c(CreativeInfo creativeInfo, String str) {
    }

    /* renamed from: a */
    protected void m26093a(CreativeInfo creativeInfo, List<String> list) {
    }

    /* renamed from: b */
    protected static void m26075b(String str, CreativeInfo creativeInfo, Map<String, CreativeInfo> map) {
        Iterator<Map.Entry<String, CreativeInfo>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, CreativeInfo> next = it.next();
            if (next.getValue() == creativeInfo) {
                Logger.m26788d(str, "remove ci from collection - key to remove: ", next.getKey(), ",    ci to remove: ", creativeInfo.m26346aa());
                it.remove();
            }
        }
    }

    /* renamed from: c */
    protected static void m26077c(String str, CreativeInfo creativeInfo, Map<?, Set<CreativeInfo>> map) {
        Iterator<Map.Entry<?, Set<CreativeInfo>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<?, Set<CreativeInfo>> next = it.next();
            if (next.getValue() != null && next.getValue().contains(creativeInfo)) {
                Logger.m26788d(str, "remove ci from collection set - key to remove: ", next.getKey(), ",    ci to remove: ", creativeInfo.m26346aa());
                it.remove();
            }
        }
    }

    /* renamed from: M */
    protected String m26085M(String str) {
        InputStream openStream;
        StringBuffer stringBuffer = new StringBuffer();
        InputStream inputStream = null;
        try {
            Logger.m26788d(this.f39703l, "downloadUrl fetching ", str);
            openStream = new URL(str).openStream();
        } catch (Throwable th) {
            th = th;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openStream));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                stringBuffer.append(readLine);
            }
            openStream.close();
        } catch (Throwable th2) {
            inputStream = openStream;
            th = th2;
            try {
                Logger.m26788d(this.f39703l, "Exception in downloadUrl : ", th.getMessage(), th);
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th3) {
                Logger.m26788d(this.f39703l, "Exception in downloadUrl inner : ", th.getMessage(), th);
            }
            return stringBuffer.toString();
        }
        return stringBuffer.toString();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public boolean mo25798a(C5573c c5573c) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: b */
    public void mo25807b(WebView webView, String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: g */
    public HashMap<Integer, String> mo25838g() {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: w */
    public String mo25856w(String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: x */
    public void mo25857x(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25784a(WebView webView) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: d */
    public CreativeInfo mo25823d(Object obj) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: f */
    public void mo25837f(String str, String str2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: y */
    public String mo25858y(String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: g */
    public void mo25839g(String str, String str2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public CreativeInfo mo25768a(SimpleConcurrentHashSet<String> simpleConcurrentHashSet) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: z */
    public void mo25859z(String str) {
        try {
            C5609l.m26157c(str);
        } catch (Exception e) {
            Logger.m26788d(this.f39703l, "interceptXmlHttpRequest - encountered exception= ", e);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: e */
    public void mo25830e(Object obj) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: a */
    public void mo25795a(WeakReference<WebView> weakReference, String str) {
    }

    /* renamed from: a */
    protected void m26091a(C5605c.a aVar, String str, CreativeInfo creativeInfo) {
        BrandSafetyEvent.AdFormatType adFormatType = aVar != null ? aVar.f39643b : null;
        if (adFormatType == null && creativeInfo != null) {
            adFormatType = BrandSafetyUtils.m25360a(creativeInfo.m26312K());
        }
        if (adFormatType != BrandSafetyEvent.AdFormatType.NATIVE) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.m26788d(this.f39703l, "save native prefetch hash code to ci map - prefetch is empty, discarding ci= ", creativeInfo.m26346aa());
            return;
        }
        int hashCode = str.hashCode();
        if (!TextUtils.isEmpty(str)) {
            Logger.m26788d(this.f39703l, "save native prefetch hash code to ci map - hash code= ", Integer.valueOf(hashCode), ",      ci= ", creativeInfo.m26346aa());
            this.f39697S.put(Integer.valueOf(hashCode), creativeInfo);
        }
    }

    /* renamed from: N */
    protected CreativeInfo m26086N(String str) {
        String mo25841h = mo25841h(str);
        if (TextUtils.isEmpty(mo25841h)) {
            Logger.m26788d(this.f39703l, "get native ci from prefetch hash code - buffer is empty, return null");
            return null;
        }
        int hashCode = mo25841h.hashCode();
        CreativeInfo creativeInfo = this.f39697S.get(Integer.valueOf(hashCode));
        String str2 = this.f39703l;
        Object[] objArr = new Object[4];
        objArr[0] = "get native ci from prefetch hash code - hash code= ";
        objArr[1] = Integer.valueOf(hashCode);
        objArr[2] = ",    ci found= ";
        objArr[3] = creativeInfo != null ? creativeInfo.m26346aa() : null;
        Logger.m26788d(str2, objArr);
        return creativeInfo;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /* renamed from: h */
    public String mo25841h(String str) {
        return str;
    }
}
