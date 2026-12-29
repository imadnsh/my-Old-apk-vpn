package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.applovin.impl.AbstractC2621j8;
import com.applovin.impl.AbstractC2714p4;
import com.applovin.impl.AbstractC2734q7;
import com.applovin.impl.AbstractC2745r8;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2562e;
import com.applovin.impl.C2594h1;
import com.applovin.impl.C2641l8;
import com.applovin.impl.C2648m5;
import com.applovin.impl.C2694n4;
import com.applovin.impl.C2827u7;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2801e;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.C0243Dg;
import p000.C1058Ps;
import p000.C1155RI;
import p000.C7647m;
import p000.InterfaceC9418Oe0;
import p000.RunnableC7512k5;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AppLovinNativeAdImpl extends AppLovinAdBase implements AppLovinNativeAd, View.OnClickListener, AppLovinTouchToClickListener.OnClickListener {
    private static final String AD_RESPONSE_TYPE_APPLOVIN = "applovin";
    private static final String AD_RESPONSE_TYPE_ORTB = "ortb";
    private static final String AD_RESPONSE_TYPE_UNDEFINED = "undefined";
    private static final String DEFAULT_APPLOVIN_PRIVACY_URL = "https://www.applovin.com/privacy/";
    private static final float MINIMUM_STARS_TO_RENDER = 3.0f;
    private static final String TAG = "AppLovinNativeAd";
    private static final int VIEWABLE_MRC100_PERCENTAGE = 100;
    private static final int VIEWABLE_MRC50_PERCENTAGE = 50;
    private static final int VIEWABLE_MRC_REQUIRED_SECONDS = 1;
    private static final int VIEWABLE_VIDEO_MRC_REQUIRED_SECONDS = 2;
    private final C2694n4 adEventTracker;
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final Uri clickDestinationBackupUri;
    private final Uri clickDestinationUri;
    private final List<C2801e> clickTrackingRequests;
    private final List<String> clickTrackingUrls;
    private C1155RI customTabsSession;
    private AppLovinNativeAdEventListener eventListener;
    private Uri iconUri;
    private final List<C2801e> impressionRequests;
    private final AtomicBoolean impressionTracked;
    private final List<String> jsTrackers;
    private float mainImageAspectRatio;
    private Uri mainImageUri;
    private AppLovinMediaView mediaView;
    private ViewGroup nativeAdView;
    private final ViewOnAttachStateChangeListenerC2786b onAttachStateChangeHandler;
    private AppLovinOptionsView optionsView;
    private Uri privacyDestinationUri;
    private Uri privacyIconUri;
    private final List<View> registeredViews;
    private final Double starRating;
    private final String tag;
    private final String title;
    private final C2827u7 vastAd;
    private View videoView;
    private final C2787c viewableMRC100Callback;
    private C2641l8 viewableMRC100Tracker;
    private final C2787c viewableMRC50Callback;
    private C2641l8 viewableMRC50Tracker;
    private C2787c viewableVideoMRC50Callback;
    private C2641l8 viewableVideoMRC50Tracker;

    public static class Builder {
        private final JSONObject adObject;
        private String advertiser;
        private String body;
        private String callToAction;
        private Uri clickDestinationBackupUri;
        private Uri clickDestinationUri;
        private List<C2801e> clickTrackingRequests;
        private List<String> clickTrackingUrls;
        private final JSONObject fullResponse;
        private Uri iconUri;
        private List<C2801e> impressionRequests;
        private List<String> jsTrackers;
        private float mainImageAspectRatio;
        private Uri mainImageUri;
        private Uri privacyDestinationUri;
        private Uri privacyIconUri;
        private final C2782l sdk;
        private Double starRating;
        private String title;
        private C2827u7 vastAd;
        private List<C2801e> viewableMRC100Requests;
        private List<C2801e> viewableMRC50Requests;
        private List<C2801e> viewableVideo50Requests;

        public Builder(JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
            this.adObject = jSONObject;
            this.fullResponse = jSONObject2;
            this.sdk = c2782l;
        }

        public AppLovinNativeAdImpl build() {
            return new AppLovinNativeAdImpl(this);
        }

        public Builder setAdvertiser(String str) {
            this.advertiser = str;
            return this;
        }

        public Builder setBody(String str) {
            this.body = str;
            return this;
        }

        public Builder setCallToAction(String str) {
            this.callToAction = str;
            return this;
        }

        public Builder setClickDestinationBackupUri(Uri uri) {
            this.clickDestinationBackupUri = uri;
            return this;
        }

        public Builder setClickDestinationUri(Uri uri) {
            this.clickDestinationUri = uri;
            return this;
        }

        public Builder setClickTrackingRequests(List<C2801e> list) {
            this.clickTrackingRequests = list;
            return this;
        }

        public Builder setClickTrackingUrls(List<String> list) {
            this.clickTrackingUrls = list;
            return this;
        }

        public Builder setIconUri(Uri uri) {
            this.iconUri = uri;
            return this;
        }

        public Builder setImpressionRequests(List<C2801e> list) {
            this.impressionRequests = list;
            return this;
        }

        public Builder setJsTrackers(List<String> list) {
            this.jsTrackers = list;
            return this;
        }

        public Builder setMainImageUri(Uri uri) {
            this.mainImageUri = uri;
            return this;
        }

        public Builder setPrivacyDestinationUri(Uri uri) {
            this.privacyDestinationUri = uri;
            return this;
        }

        public Builder setPrivacyIconUri(Uri uri) {
            this.privacyIconUri = uri;
            return this;
        }

        public Builder setStarRating(Double d) {
            this.starRating = d;
            return this;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder setVastAd(C2827u7 c2827u7) {
            this.vastAd = c2827u7;
            return this;
        }

        public Builder setViewableMRC100Requests(List<C2801e> list) {
            this.viewableMRC100Requests = list;
            return this;
        }

        public Builder setViewableMRC50Requests(List<C2801e> list) {
            this.viewableMRC50Requests = list;
            return this;
        }

        public Builder setViewableVideo50Requests(List<C2801e> list) {
            this.viewableVideo50Requests = list;
            return this;
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl$b */
    public static class ViewOnAttachStateChangeListenerC2786b implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        private final AppLovinNativeAdImpl f25811a;

        public ViewOnAttachStateChangeListenerC2786b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.f25811a = appLovinNativeAdImpl;
        }

        /* renamed from: a */
        public boolean m14869a(Object obj) {
            return obj instanceof ViewOnAttachStateChangeListenerC2786b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ViewOnAttachStateChangeListenerC2786b)) {
                return false;
            }
            ViewOnAttachStateChangeListenerC2786b viewOnAttachStateChangeListenerC2786b = (ViewOnAttachStateChangeListenerC2786b) obj;
            if (!viewOnAttachStateChangeListenerC2786b.m14869a(this)) {
                return false;
            }
            AppLovinNativeAdImpl m14868a = m14868a();
            AppLovinNativeAdImpl m14868a2 = viewOnAttachStateChangeListenerC2786b.m14868a();
            return m14868a != null ? m14868a.equals(m14868a2) : m14868a2 == null;
        }

        public int hashCode() {
            AppLovinNativeAdImpl m14868a = m14868a();
            return (m14868a == null ? 43 : m14868a.hashCode()) + 59;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f25811a.maybeHandleOnAttachedToWindow(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        public String toString() {
            return "AppLovinNativeAdImpl.OnAttachStateChangeHandler(ad=" + m14868a() + ")";
        }

        /* renamed from: a */
        public AppLovinNativeAdImpl m14868a() {
            return this.f25811a;
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl$c */
    public class C2787c implements C2641l8.a {

        /* renamed from: a */
        private final List f25812a;

        public C2787c(List list) {
            this.f25812a = list;
        }

        /* renamed from: a */
        public boolean m14871a(Object obj) {
            return obj instanceof C2787c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C2787c)) {
                return false;
            }
            C2787c c2787c = (C2787c) obj;
            if (!c2787c.m14871a(this)) {
                return false;
            }
            List m14870a = m14870a();
            List m14870a2 = c2787c.m14870a();
            return m14870a != null ? m14870a.equals(m14870a2) : m14870a2 == null;
        }

        public int hashCode() {
            List m14870a = m14870a();
            return (m14870a == null ? 43 : m14870a.hashCode()) + 59;
        }

        @Override // com.applovin.impl.C2641l8.a
        public void onLogVisibilityImpression() {
            Iterator it = this.f25812a.iterator();
            while (it.hasNext()) {
                ((AppLovinAdBase) AppLovinNativeAdImpl.this).sdk.m14688i0().dispatchPostbackRequest((C2801e) it.next(), null);
            }
        }

        public String toString() {
            return "AppLovinNativeAdImpl.VisibilityCallback(requests=" + m14870a() + ")";
        }

        /* renamed from: a */
        public List m14870a() {
            return this.f25812a;
        }
    }

    private List<C2562e> getDirectClickTrackingPostbacks() {
        List<C2562e> m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C0243Dg(this, 2));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("click_tracking_urls", new JSONObject()), getClCode(), getStringFromAdObject("click_tracking_url", null), this.sdk);
        }
        return m15159a;
    }

    private boolean isDspAd() {
        return AD_RESPONSE_TYPE_ORTB.equalsIgnoreCase(getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map lambda$getCustomTabsHeaders$2(C2648m5 c2648m5) {
        try {
            return JsonUtils.toStringMap(c2648m5.m13023a("custom_tabs_http_headers", new JSONObject()));
        } catch (JSONException e) {
            this.sdk.m14635Q();
            if (C2803p.m15039a()) {
                this.sdk.m14635Q().m15051a(TAG, "Failed to retrieve http headers for Custom Tabs", e);
            }
            return new HashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getCustomTabsNavigationAbortedPostbacks$6(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_navigation_aborted_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getCustomTabsNavigationFailedPostbacks$5(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_navigation_failed_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getCustomTabsNavigationFinishedPostbacks$4(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_navigation_finished_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getCustomTabsNavigationStartedPostbacks$3(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_navigation_started_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ C2594h1 lambda$getCustomTabsSettings$1(C2648m5 c2648m5) {
        JSONObject m13023a = c2648m5.m13023a("custom_tabs_settings", (JSONObject) null);
        if (m13023a != null) {
            return new C2594h1(m13023a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getCustomTabsTabHiddenPostbacks$8(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_tab_hidden_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getCustomTabsTabShownPostbacks$7(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_tab_shown_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getDirectClickTrackingPostbacks$9(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "click_tracking_urls"), getClCode(), c2648m5.m13019a("click_tracking_url", (String) null), this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$10(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            try {
                URL url = new URL(JsonUtils.getString(jSONObject, "url", null));
                String string = JsonUtils.getString(jSONObject, "vendor_key", null);
                String string2 = JsonUtils.getString(jSONObject, "parameters", null);
                if (StringUtils.isValidString(string) && StringUtils.isValidString(string2)) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                }
            } catch (Throwable th) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15051a(this.tag, "Failed to parse OMID verification script resource", th);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$11(InterfaceC9418Oe0 interfaceC9418Oe0, C2648m5 c2648m5) {
        return (List) interfaceC9418Oe0.apply(c2648m5.m13021a("omid_verification_script_resources", (JSONArray) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unregisterViewsForInteraction$0() {
        for (View view : this.registeredViews) {
            view.setOnTouchListener(null);
            view.setOnClickListener(null);
        }
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15050a(this.tag, "Unregistered views: " + this.registeredViews);
        }
        this.registeredViews.clear();
        C2641l8 c2641l8 = this.viewableMRC50Tracker;
        if (c2641l8 != null) {
            c2641l8.m12954b();
        }
        C2641l8 c2641l82 = this.viewableMRC100Tracker;
        if (c2641l82 != null) {
            c2641l82.m12954b();
        }
        C2641l8 c2641l83 = this.viewableVideoMRC50Tracker;
        if (c2641l83 != null) {
            c2641l83.m12954b();
        }
        ViewGroup viewGroup = this.nativeAdView;
        if (viewGroup != null) {
            viewGroup.removeOnAttachStateChangeListener(this.onAttachStateChangeHandler);
            this.nativeAdView = null;
        }
        AppLovinMediaView appLovinMediaView = this.mediaView;
        if (appLovinMediaView != null) {
            appLovinMediaView.destroy();
        }
        AppLovinOptionsView appLovinOptionsView = this.optionsView;
        if (appLovinOptionsView != null) {
            appLovinOptionsView.destroy();
        }
    }

    private void launchUri(Uri uri, Uri uri2, Context context) {
        if (isCustomTabsEnabled() && this.sdk.m14610A().m12336a(uri, this, this.sdk.m14714w0())) {
            this.sdk.m14635Q();
            if (C2803p.m15039a()) {
                this.sdk.m14635Q().m15050a(this.tag, "Opening URL in Custom Tab: " + uri);
                return;
            }
            return;
        }
        if (isCustomTabsEnabled() && uri2 != null && this.sdk.m14610A().m12336a(uri2, this, this.sdk.m14714w0())) {
            this.sdk.m14635Q();
            if (C2803p.m15039a()) {
                this.sdk.m14635Q().m15050a(this.tag, "Opening backup URL in Custom Tab: " + uri2);
                return;
            }
            return;
        }
        if (AbstractC2734q7.m13870a(uri, context, this.sdk)) {
            this.sdk.m14635Q();
            if (C2803p.m15039a()) {
                this.sdk.m14635Q().m15050a(this.tag, "Opening URL: " + uri);
                return;
            }
            return;
        }
        if (uri2 == null || !AbstractC2734q7.m13870a(uri2, context, this.sdk)) {
            return;
        }
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15050a(this.tag, "Opening backup URL: " + uri2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandleOnAttachedToWindow(View view) {
        if (this.impressionTracked.compareAndSet(false, true)) {
            C2641l8 c2641l8 = new C2641l8(this.nativeAdView, this.sdk, this.viewableMRC50Callback);
            this.viewableMRC50Tracker = c2641l8;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c2641l8.m12952a(0, 50.0f, 50.0f, timeUnit.toMillis(1L), this.nativeAdView);
            C2641l8 c2641l82 = new C2641l8(this.nativeAdView, this.sdk, this.viewableMRC100Callback);
            this.viewableMRC100Tracker = c2641l82;
            c2641l82.m12952a(0, 100.0f, 100.0f, timeUnit.toMillis(1L), this.nativeAdView);
            C2827u7 c2827u7 = this.vastAd;
            if (c2827u7 != null && c2827u7.hasVideoUrl()) {
                C2641l8 c2641l83 = new C2641l8(this.nativeAdView, this.sdk, this.viewableVideoMRC50Callback);
                this.viewableVideoMRC50Tracker = c2641l83;
                c2641l83.m12952a(0, 50.0f, 50.0f, timeUnit.toMillis(2L), this.videoView);
            }
            List<String> list = this.jsTrackers;
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    this.sdk.m14720z0().m13898b(it.next());
                }
            }
            Iterator<C2801e> it2 = this.impressionRequests.iterator();
            while (it2.hasNext()) {
                this.sdk.m14688i0().dispatchPostbackRequest(it2.next(), null);
            }
            this.adEventTracker.m12813a(view);
            this.adEventTracker.m12821g();
        }
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void destroy() {
        unregisterViewsForInteraction();
        this.eventListener = null;
        this.adEventTracker.m12820f();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getAdIdNumber() {
        return getLongFromAdObject(CreativeInfo.f40174c, -1L);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getAdvertiser() {
        return this.advertiser;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getBody() {
        return this.body;
    }

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getCallToAction() {
        return this.callToAction;
    }

    public Bundle getCustomTabsHeaders() {
        Map hashMap;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            hashMap = (Map) c2648m5.m13018a(new C0243Dg(this, 5));
        } else {
            try {
                hashMap = JsonUtils.toStringMap(getJsonObjectFromAdObject("custom_tabs_http_headers", new JSONObject()));
            } catch (JSONException e) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15051a(TAG, "Failed to retrieve http headers for Custom Tabs", e);
                }
                hashMap = new HashMap();
            }
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : hashMap.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (getBooleanFromAdObject("custom_tabs_should_use_webview_ua", Boolean.FALSE)) {
            bundle.putString("User-Agent", AbstractC2745r8.m14008a());
        }
        return bundle;
    }

    public List<C2562e> getCustomTabsNavigationAbortedPostbacks() {
        List<C2562e> m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C0243Dg(this, 0));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List<C2562e> getCustomTabsNavigationFailedPostbacks() {
        List<C2562e> m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C0243Dg(this, 4));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List<C2562e> getCustomTabsNavigationFinishedPostbacks() {
        List<C2562e> m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C0243Dg(this, 3));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List<C2562e> getCustomTabsNavigationStartedPostbacks() {
        List<C2562e> m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C0243Dg(this, 8));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public C1155RI getCustomTabsSession() {
        return this.customTabsSession;
    }

    public C2594h1 getCustomTabsSettings() {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (C2594h1) c2648m5.m13018a(new C1058Ps(7));
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("custom_tabs_settings", null);
        if (jsonObjectFromAdObject != null) {
            return new C2594h1(jsonObjectFromAdObject);
        }
        return null;
    }

    public List<C2562e> getCustomTabsTabHiddenPostbacks() {
        List<C2562e> m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C0243Dg(this, 7));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List<C2562e> getCustomTabsTabShownPostbacks() {
        List<C2562e> m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C0243Dg(this, 6));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List<String> getCustomTabsWarmupUrls() {
        return getStringListFromAdObject("custom_tabs_warmup_urls", Collections.EMPTY_LIST);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public Uri getIconUri() {
        return this.iconUri;
    }

    public float getMainImageAspectRatio() {
        return this.mainImageAspectRatio;
    }

    public Uri getMainImageUri() {
        return this.mainImageUri;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public AppLovinMediaView getMediaView() {
        return this.mediaView;
    }

    public String getMediationServeId() {
        return getStringFromFullResponse("event_id", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        List<VerificationScriptResource> lambda$getOpenMeasurementVerificationScriptResources$10;
        if (this.sdk.m14684g0().m13606e()) {
            return Collections.singletonList(VerificationScriptResource.createVerificationScriptResourceWithParameters(AbstractC2714p4.m13700c(), AbstractC2714p4.m13699b(), AbstractC2714p4.m13697a()));
        }
        C0243Dg c0243Dg = new C0243Dg(this, 1);
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C7647m(c0243Dg, 4));
        }
        synchronized (this.adObjectLock) {
            lambda$getOpenMeasurementVerificationScriptResources$10 = lambda$getOpenMeasurementVerificationScriptResources$10(getJsonArrayFromAdObject("omid_verification_script_resources", null));
        }
        return lambda$getOpenMeasurementVerificationScriptResources$10;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public AppLovinOptionsView getOptionsView() {
        return this.optionsView;
    }

    public Uri getPrivacyDestinationUri() {
        return this.privacyDestinationUri;
    }

    public Uri getPrivacyIconUri() {
        return this.privacyIconUri;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public Double getStarRating() {
        return this.starRating;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return getStringFromAdObject("type", "undefined");
    }

    public C2827u7 getVastAd() {
        return this.vastAd;
    }

    public void handleNativeAdClick(Uri uri, Uri uri2, Context context) {
        if (this.clickTrackingRequests.size() > 0) {
            Iterator<C2801e> it = this.clickTrackingRequests.iterator();
            while (it.hasNext()) {
                this.sdk.m14688i0().dispatchPostbackRequest(it.next(), null);
            }
        } else {
            Iterator<String> it2 = this.clickTrackingUrls.iterator();
            while (it2.hasNext()) {
                this.sdk.m14688i0().dispatchPostbackAsync(it2.next(), null);
            }
        }
        AbstractC2850x2.m15583b(this.eventListener, this);
        launchUri(uri, uri2, context);
    }

    public boolean isCustomTabsClientWarmupEnabled() {
        return getBooleanFromAdObject("custom_tabs_client_warmup_enabled", Boolean.FALSE);
    }

    public boolean isCustomTabsEnabled() {
        return getBooleanFromAdObject("custom_tabs_enabled", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public boolean isOpenMeasurementEnabled() {
        if (this.sdk.m14684g0().m13606e()) {
            return true;
        }
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15050a(this.tag, "Handle view clicked");
        }
        this.sdk.m14693l().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        if (((Boolean) this.sdk.m14652a(C2548c5.f23826w)).booleanValue()) {
            context = AbstractC2621j8.m12757b(this.nativeAdView, this.sdk);
            if (context == null) {
                context = view.getContext();
            }
        } else {
            context = view.getContext();
        }
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, context);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void registerViewsForInteraction(List<View> list, ViewGroup viewGroup) {
        this.nativeAdView = viewGroup;
        if (viewGroup.isAttachedToWindow()) {
            maybeHandleOnAttachedToWindow(this.nativeAdView);
        } else {
            this.nativeAdView.addOnAttachStateChangeListener(this.onAttachStateChangeHandler);
        }
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15050a(this.tag, "Registered ad view for impressions: " + this.nativeAdView);
        }
        if (this.clickDestinationUri == null && this.clickDestinationBackupUri == null) {
            this.sdk.m14635Q();
            if (C2803p.m15039a()) {
                this.sdk.m14635Q().m15050a(this.tag, "Skipping click registration - no click URLs provided");
                return;
            }
            return;
        }
        for (View view : list) {
            if (view.hasOnClickListeners()) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15057k(this.tag, "View has an onClickListener already - " + view);
                }
            }
            if (!view.isClickable()) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15057k(this.tag, "View is not clickable - " + view);
                }
            }
            if (!view.isEnabled()) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15053b(this.tag, "View is not enabled - " + view);
                }
            }
            if (view instanceof Button) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15050a(this.tag, "Registering click for button: " + view);
                }
            } else {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15050a(this.tag, "Registering click for view: " + view);
                }
            }
            if (((Boolean) this.sdk.m14652a(C2548c5.f23529N2)).booleanValue()) {
                view.setOnTouchListener(new AppLovinTouchToClickListener(this.sdk, C2548c5.f23683g0, viewGroup.getContext(), this));
            } else {
                view.setOnClickListener(this);
            }
            this.registeredViews.add(view);
        }
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15050a(this.tag, "Registered views: " + this.registeredViews);
        }
    }

    public void setEventListener(AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        this.eventListener = appLovinNativeAdEventListener;
    }

    public void setIconUri(Uri uri) {
        this.iconUri = uri;
    }

    public void setMainImageAspectRatio(float f) {
        this.mainImageAspectRatio = f;
    }

    public void setMainImageUri(Uri uri) {
        this.mainImageUri = uri;
    }

    public void setPrivacyIconUri(Uri uri) {
        this.privacyIconUri = uri;
    }

    public void setUpNativeAdViewComponents() {
        C2827u7 c2827u7 = this.vastAd;
        if (c2827u7 == null || !c2827u7.hasVideoUrl()) {
            this.mediaView = new AppLovinMediaView(this, this.sdk, C2782l.m14609p());
        } else {
            try {
                this.mediaView = new AppLovinVastMediaView(this, this.sdk, C2782l.m14609p());
            } catch (Throwable th) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15055d(this.tag, "Failed to create MediaPlayer VAST media view. Falling back to static image for media view.", th);
                }
                this.sdk.m14617E().m14049a(TAG, "createMediaPlayerVASTMediaView", th);
                this.mediaView = new AppLovinMediaView(this, this.sdk, C2782l.m14609p());
            }
        }
        if (this.privacyDestinationUri != null) {
            this.optionsView = new AppLovinOptionsView(this, this.sdk, C2782l.m14609p());
            return;
        }
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15050a(this.tag, "Privacy icon will not render because no native ad privacy URL is provided.");
        }
    }

    public void setVideoView(View view) {
        this.videoView = view;
    }

    public boolean shouldCustomTabsTrackEvents() {
        return getBooleanFromAdObject("custom_tabs_should_track_events", Boolean.FALSE);
    }

    public String toString() {
        return "AppLovinNativeAd{adIdNumber=" + getAdIdNumber() + " - " + getTitle() + "}";
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void unregisterViewsForInteraction() {
        AppLovinSdkUtils.runOnUiThread(new RunnableC7512k5(this, 9));
    }

    private AppLovinNativeAdImpl(Builder builder) {
        super(builder.adObject, builder.fullResponse, builder.sdk);
        this.impressionTracked = new AtomicBoolean();
        this.registeredViews = new ArrayList();
        this.onAttachStateChangeHandler = new ViewOnAttachStateChangeListenerC2786b(this);
        this.adEventTracker = new C2694n4(this);
        this.title = builder.title;
        this.advertiser = builder.advertiser;
        this.body = builder.body;
        this.callToAction = builder.callToAction;
        this.iconUri = builder.iconUri;
        this.mainImageUri = builder.mainImageUri;
        this.mainImageAspectRatio = builder.mainImageAspectRatio;
        this.privacyIconUri = builder.privacyIconUri;
        C2827u7 c2827u7 = builder.vastAd;
        this.vastAd = c2827u7;
        this.clickDestinationUri = builder.clickDestinationUri;
        this.clickDestinationBackupUri = builder.clickDestinationBackupUri;
        this.clickTrackingUrls = builder.clickTrackingUrls;
        this.jsTrackers = builder.jsTrackers;
        this.clickTrackingRequests = builder.clickTrackingRequests;
        this.impressionRequests = builder.impressionRequests;
        Double d = builder.starRating;
        this.starRating = (d == null || d.doubleValue() < 3.0d) ? null : d;
        if (builder.privacyDestinationUri != null) {
            this.privacyDestinationUri = builder.privacyDestinationUri;
        } else if (!isDspAd() || getSdk().m14710u0().m12941c()) {
            this.privacyDestinationUri = Uri.parse(DEFAULT_APPLOVIN_PRIVACY_URL);
        }
        this.viewableMRC50Callback = new C2787c(builder.viewableMRC50Requests);
        this.viewableMRC100Callback = new C2787c(builder.viewableMRC100Requests);
        if (isCustomTabsEnabled()) {
            this.customTabsSession = this.sdk.m14610A().m12333a(this);
            this.sdk.m14610A().m12337b(getCustomTabsWarmupUrls(), this.customTabsSession);
        }
        if (c2827u7 != null && c2827u7.hasVideoUrl()) {
            this.viewableVideoMRC50Callback = new C2787c(builder.viewableVideo50Requests);
        }
        this.tag = "AppLovinNativeAd:" + getAdIdNumber();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public C2694n4 getAdEventTracker() {
        return this.adEventTracker;
    }

    @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
    public void onClick(View view, MotionEvent motionEvent) {
        Context context;
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15050a(this.tag, "Handle view clicked");
        }
        this.sdk.m14693l().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        if (((Boolean) this.sdk.m14652a(C2548c5.f23826w)).booleanValue()) {
            context = AbstractC2621j8.m12757b(this.nativeAdView, this.sdk);
            if (context == null) {
                context = view.getContext();
            }
        } else {
            context = view.getContext();
        }
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, context);
    }
}
