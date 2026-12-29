package com.applovin.reactnative;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxAdViewConfiguration;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCode;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.MaxSegment;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.reactnative.AppLovinMAXModuleImpl;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C5021gg;
import com.ironsource.C5126m4;
import com.ironsource.C5216o9;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.special.SpecialsBridge;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.AbstractC0804Lz;
import p000.AbstractC10552d20;
import p000.AbstractC8323vk;
import p000.C1930b6;
import p000.C8585zg;
import p000.GD0;
import p000.LV1;
import p000.RunnableC0042Ae;
import p000.RunnableC6535f;
import p000.RunnableC8319vg;
import p000.RunnableC8383wg;
import p000.RunnableC8452xg;
import p000.RunnableC8520yg;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppLovinMAXModuleImpl implements LifecycleEventListener, MaxAdListener, MaxAdViewAdListener, MaxRewardedAdListener, MaxAdRevenueListener {
    private static final Map<String, String> ALCompatibleNativeSdkVersions;
    private static final String BOTTOM_CENTER = "bottom_center";
    private static final String BOTTOM_LEFT = "bottom_left";
    private static final String BOTTOM_RIGHT = "bottom_right";
    private static final String CENTERED = "centered";
    private static final String CENTER_LEFT = "center_left";
    private static final String CENTER_RIGHT = "center_right";
    private static final Point DEFAULT_AD_VIEW_OFFSET = new Point(0, 0);
    public static final String NAME = "AppLovinMAX";
    private static final String PLUGIN_VERSION = "9.6.0";
    private static final String SDK_TAG = "AppLovinSdk";
    private static final String TAG = "AppLovinMAXModule";
    private static final String TOP_CENTER = "top_center";
    private static final String TOP_LEFT = "top_left";
    private static final String TOP_RIGHT = "top_right";
    private static final String USER_GEOGRAPHY_GDPR = "G";
    private static final String USER_GEOGRAPHY_OTHER = "O";
    private static final String USER_GEOGRAPHY_UNKNOWN = "U";
    private static Activity currentActivity;
    public static AppLovinMAXModuleImpl instance;
    private List<String> initializationAdUnitIdsToSet;
    private boolean isPluginInitialized;
    private boolean isSdkInitialized;
    private int lastRotation;
    private final ReactApplicationContext reactContext;
    private final AppLovinSdk sdk;
    private AppLovinSdkConfiguration sdkConfiguration;
    private List<String> testDeviceAdvertisingIdsToSet;
    private WindowManager windowManager;
    private final MaxSegmentCollection.Builder segmentCollectionBuilder = MaxSegmentCollection.builder();
    private final Map<String, MaxInterstitialAd> interstitials = new HashMap(2);
    private final Map<String, MaxRewardedAd> rewardedAds = new HashMap(2);
    private final Map<String, MaxAppOpenAd> appOpenAds = new HashMap(2);
    private final Map<String, MaxAdView> adViews = new HashMap(2);
    private final Map<String, MaxAdFormat> adViewAdFormats = new HashMap(2);
    private final Map<String, String> adViewPositions = new HashMap(2);
    private final Map<String, Point> adViewOffsets = new HashMap(2);
    private final Map<String, Integer> adViewWidths = new HashMap(2);
    private final List<String> adUnitIdsToShowAfterCreate = new ArrayList(2);
    private final Set<String> disabledAdaptiveBannerAdUnitIds = new HashSet(2);

    public class OnViewEvent extends AbstractC10552d20 {
        private final String eventName;
        private final WritableMap payload;

        public OnViewEvent(int i, int i2, String str, WritableMap writableMap) {
            super(i, i2);
            this.eventName = str;
            this.payload = writableMap;
        }

        @Override // p000.AbstractC10552d20
        public WritableMap getEventData() {
            return this.payload;
        }

        @Override // p000.AbstractC10552d20
        public String getEventName() {
            return this.eventName;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        ALCompatibleNativeSdkVersions = hashMap;
        hashMap.put("9.6.0", "13.6.3");
        hashMap.put("9.5.1", "13.6.1");
        hashMap.put("9.5.0", "13.6.0");
        hashMap.put("9.4.2", "13.5.1");
        hashMap.put("9.4.2", "13.5.1");
        hashMap.put("9.4.2", "13.5.1");
        hashMap.put("9.4.1", "13.5.1");
        hashMap.put("9.4.0", "13.5.0");
        hashMap.put("9.3.1", "13.4.0");
        hashMap.put("9.3.0", "13.4.0");
        hashMap.put("9.2.1", "13.3.1");
        hashMap.put("9.2.0", "13.3.0");
        hashMap.put("9.1.0", "13.2.0");
        hashMap.put("9.0.0", "13.0.1");
        hashMap.put("8.2.0", "13.0.1");
        hashMap.put("8.1.1", "13.0.1");
        hashMap.put("8.1.0", "13.0.1");
        hashMap.put("8.0.5", "13.0.1");
        hashMap.put("8.0.4", "13.0.0");
        hashMap.put("8.0.3", "13.0.0");
        hashMap.put("8.0.2", "13.0.0");
        hashMap.put("8.0.1", "13.0.0");
        hashMap.put(com.android.billingclient.BuildConfig.VERSION_NAME, "13.0.0");
    }

    public AppLovinMAXModuleImpl(ReactApplicationContext reactApplicationContext) {
        this.reactContext = reactApplicationContext;
        String str = ALCompatibleNativeSdkVersions.get("9.6.0");
        String str2 = AppLovinSdk.VERSION;
        if (!isInclusiveVersion(str2, str, null)) {
            throw new RuntimeException(AbstractC8323vk.m35203n("Incompatible native SDK version ", str2, " found for plugin 9.6.0"));
        }
        instance = this;
        currentActivity = reactApplicationContext.getCurrentActivity();
        this.sdk = AppLovinSdk.getInstance(reactApplicationContext);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private void createAdView(String str, MaxAdFormat maxAdFormat, String str2, Point point, boolean z) {
        this.reactContext.runOnUiQueueThread(new RunnableC8383wg(this, maxAdFormat, str, str2, point, z, 0));
    }

    private WritableMap createAdWaterfallInfo(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        WritableMap createMap = Arguments.createMap();
        if (maxAdWaterfallInfo == null) {
            return createMap;
        }
        createMap.putString("name", maxAdWaterfallInfo.getName());
        createMap.putString("testName", maxAdWaterfallInfo.getTestName());
        WritableArray createArray = Arguments.createArray();
        Iterator<MaxNetworkResponseInfo> it = maxAdWaterfallInfo.getNetworkResponses().iterator();
        while (it.hasNext()) {
            createArray.pushMap(createNetworkResponseInfo(it.next()));
        }
        createMap.putArray("networkResponses", createArray);
        createMap.putDouble("latencyMillis", maxAdWaterfallInfo.getLatencyMillis());
        return createMap;
    }

    private WritableMap createNetworkResponseInfo(MaxNetworkResponseInfo maxNetworkResponseInfo) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("adLoadState", maxNetworkResponseInfo.getAdLoadState().ordinal());
        MaxMediatedNetworkInfo mediatedNetwork = maxNetworkResponseInfo.getMediatedNetwork();
        if (mediatedNetwork != null) {
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("name", mediatedNetwork.getName());
            createMap2.putString("adapterClassName", mediatedNetwork.getAdapterClassName());
            createMap2.putString(C5021gg.f35124b, mediatedNetwork.getAdapterVersion());
            createMap2.putString("sdkVersion", mediatedNetwork.getSdkVersion());
            createMap.putMap("mediatedNetwork", createMap2);
        }
        Bundle credentials = maxNetworkResponseInfo.getCredentials();
        WritableMap createMap3 = Arguments.createMap();
        for (String str : credentials.keySet()) {
            Object obj = credentials.get(str);
            if (obj instanceof String) {
                createMap3.putString(str, (String) obj);
            }
        }
        createMap.putMap("credentials", createMap3);
        MaxError error = maxNetworkResponseInfo.getError();
        if (error != null) {
            WritableMap createMap4 = Arguments.createMap();
            createMap4.putString("message", error.getMessage());
            createMap4.putString("adLoadFailureInfo", error.getAdLoadFailureInfo());
            createMap4.putInt(BackendInternalErrorDeserializer.CODE, error.getCode());
            createMap.putMap("error", createMap4);
        }
        createMap.putDouble("latencyMillis", maxNetworkResponseInfo.getLatencyMillis());
        return createMap;
    }

    private void destroyAdView(String str, MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new RunnableC8452xg(4, maxAdFormat, this, str));
    }

    private WritableMap getAdUnitInfo(String str) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("adUnitId", str);
        return createMap;
    }

    private static AppLovinSdkConfiguration.ConsentFlowUserGeography getAppLovinConsentFlowUserGeography(String str) {
        return "G".equalsIgnoreCase(str) ? AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR : USER_GEOGRAPHY_OTHER.equalsIgnoreCase(str) ? AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER : AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
    }

    private MaxAdFormat getDeviceSpecificBannerAdViewAdFormat() {
        return getDeviceSpecificBannerAdViewAdFormat(this.reactContext);
    }

    private WritableMap getInitializationMessage() {
        WritableMap createMap = Arguments.createMap();
        AppLovinSdkConfiguration appLovinSdkConfiguration = this.sdkConfiguration;
        if (appLovinSdkConfiguration != null) {
            createMap.putString(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, appLovinSdkConfiguration.getCountryCode());
            createMap.putString("consentFlowUserGeography", getRawAppLovinConsentFlowUserGeography(this.sdkConfiguration.getConsentFlowUserGeography()));
            createMap.putBoolean("isTestModeEnabled", this.sdkConfiguration.isTestModeEnabled());
        }
        return createMap;
    }

    public static AppLovinMAXModuleImpl getInstance() {
        return instance;
    }

    private String getLocalExtraParameterKeyForAmazonResult(Object obj) {
        return "DTBAdResponse".equalsIgnoreCase(obj.getClass().getSimpleName()) ? "amazon_ad_response" : "amazon_ad_error";
    }

    private static Point getOffsetPixels(float f, float f2, Context context) {
        return new Point(AppLovinSdkUtils.dpToPx(context, (int) f), AppLovinSdkUtils.dpToPx(context, (int) f2));
    }

    private static String getRawAppLovinConsentFlowUserGeography(AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography) {
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR == consentFlowUserGeography ? "G" : AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER == consentFlowUserGeography ? USER_GEOGRAPHY_OTHER : USER_GEOGRAPHY_UNKNOWN;
    }

    private void hideAdView(String str, MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new RunnableC8452xg(0, maxAdFormat, this, str));
    }

    private boolean isInclusiveVersion(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        int versionCode = toVersionCode(str);
        if (TextUtils.isEmpty(str2) || versionCode >= toVersionCode(str2)) {
            return TextUtils.isEmpty(str3) || versionCode <= toVersionCode(str3);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createAdView$4(MaxAdFormat maxAdFormat, String str, String str2, Point point, boolean z) {
        m15939d("Creating " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\", position: \"" + str2 + "\", and offset: " + point);
        MaxAdView retrieveAdView = retrieveAdView(str, maxAdFormat, str2, point, z);
        if (retrieveAdView == null) {
            m15941e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        retrieveAdView.setVisibility(8);
        if (retrieveAdView.getParent() == null) {
            maybeAttachToCurrentActivity(retrieveAdView);
            this.adViewAdFormats.put(str, maxAdFormat);
            positionAdView(str, maxAdFormat);
        }
        retrieveAdView.loadAd();
        if (this.adUnitIdsToShowAfterCreate.contains(str)) {
            showAdView(str, maxAdFormat);
            this.adUnitIdsToShowAfterCreate.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$destroyAdView$11(MaxAdFormat maxAdFormat, String str) {
        m15939d("Destroying " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        MaxAdView retrieveAdView = retrieveAdView(str, maxAdFormat);
        if (retrieveAdView == null) {
            m15941e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        ViewParent parent = retrieveAdView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(retrieveAdView);
        }
        retrieveAdView.setListener(null);
        retrieveAdView.setRevenueListener(null);
        SpecialsBridge.maxAdViewDestroy(retrieveAdView);
        this.adViews.remove(str);
        this.adViewAdFormats.remove(str);
        this.adViewPositions.remove(str);
        this.adViewOffsets.remove(str);
        this.adViewWidths.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideAdView$10(MaxAdFormat maxAdFormat, String str) {
        m15939d("Hiding " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        this.adUnitIdsToShowAfterCreate.remove(str);
        MaxAdView retrieveAdView = retrieveAdView(str, maxAdFormat);
        if (retrieveAdView != null) {
            retrieveAdView.setVisibility(8);
            retrieveAdView.stopAutoRefresh();
        } else {
            m15941e(maxAdFormat.getLabel() + " does not exist");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initialize$0(Promise promise, AppLovinSdkConfiguration appLovinSdkConfiguration) {
        m15939d("SDK initialized");
        this.sdkConfiguration = appLovinSdkConfiguration;
        this.isSdkInitialized = true;
        WindowManager windowManager = (WindowManager) this.reactContext.getSystemService("window");
        this.windowManager = windowManager;
        this.lastRotation = windowManager.getDefaultDisplay().getRotation();
        new OrientationEventListener(this.reactContext) { // from class: com.applovin.reactnative.AppLovinMAXModuleImpl.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                int rotation = AppLovinMAXModuleImpl.this.windowManager.getDefaultDisplay().getRotation();
                if (rotation != AppLovinMAXModuleImpl.this.lastRotation) {
                    AppLovinMAXModuleImpl.this.lastRotation = rotation;
                    for (Map.Entry entry : AppLovinMAXModuleImpl.this.adViewAdFormats.entrySet()) {
                        AppLovinMAXModuleImpl.this.positionAdView((String) entry.getKey(), (MaxAdFormat) entry.getValue());
                    }
                }
            }
        }.enable();
        promise.resolve(getInitializationMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preloadNativeUIComponentAdView$2(String str, MaxAdFormat maxAdFormat, boolean z, String str2, String str3, Map map, Map map2, Promise promise) {
        AppLovinMAXAdView.preloadNativeUIComponentAdView(str, maxAdFormat, z, str2, str3, map, map2, promise, this.reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewBackgroundColor$12(MaxAdFormat maxAdFormat, String str, String str2) {
        m15939d("Setting " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\" to color: " + str2);
        MaxAdView retrieveAdView = retrieveAdView(str, maxAdFormat);
        if (retrieveAdView != null) {
            retrieveAdView.setBackgroundColor(Color.parseColor(str2));
            return;
        }
        m15941e(maxAdFormat.getLabel() + " does not exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewCustomData$6(String str, MaxAdFormat maxAdFormat, String str2) {
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Setting custom data \"", str, "\" for ");
        m4597n.append(maxAdFormat.getLabel());
        m4597n.append(" with ad unit id \"");
        m4597n.append(str2);
        m4597n.append("\"");
        m15939d(m4597n.toString());
        MaxAdView retrieveAdView = retrieveAdView(str2, maxAdFormat, "", DEFAULT_AD_VIEW_OFFSET, true);
        if (retrieveAdView != null) {
            retrieveAdView.setCustomData(str);
            return;
        }
        m15941e(maxAdFormat.getLabel() + " does not exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewExtraParameters$13(MaxAdFormat maxAdFormat, String str, String str2, String str3) {
        m15939d("Setting " + maxAdFormat.getLabel() + " extra with key: \"" + str + "\" value: " + str2);
        MaxAdView retrieveAdView = retrieveAdView(str3, maxAdFormat);
        if (retrieveAdView == null) {
            m15941e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        retrieveAdView.setExtraParameter(str, str2);
        if ("force_banner".equalsIgnoreCase(str) && MaxAdFormat.MREC != maxAdFormat) {
            MaxAdFormat deviceSpecificBannerAdViewAdFormat = Boolean.parseBoolean(str2) ? MaxAdFormat.BANNER : getDeviceSpecificBannerAdViewAdFormat();
            this.adViewAdFormats.put(str3, deviceSpecificBannerAdViewAdFormat);
            positionAdView(str3, deviceSpecificBannerAdViewAdFormat);
        } else if ("adaptive_banner".equalsIgnoreCase(str)) {
            m15941e("Setting adaptive banners via extra parameters is deprecated and will be removed in a future plugin version. Please use the BannerAd.createAd(adUnitId: string, position: AdViewPosition, xOffset: number, yOffset: number, isAdaptive: boolean) API to properly configure adaptive banners.");
            if (Boolean.parseBoolean(str2)) {
                this.disabledAdaptiveBannerAdUnitIds.remove(str3);
            } else {
                this.disabledAdaptiveBannerAdUnitIds.add(str3);
            }
            positionAdView(str3, maxAdFormat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewLocalExtraParameters$14(MaxAdFormat maxAdFormat, String str, Object obj, String str2) {
        m15939d("Setting " + maxAdFormat.getLabel() + " local extra with key: \"" + str + "\" value: " + obj);
        MaxAdView retrieveAdView = retrieveAdView(str2, maxAdFormat);
        if (retrieveAdView != null) {
            retrieveAdView.setLocalExtraParameter(str, obj);
            return;
        }
        m15941e(maxAdFormat.getLabel() + " does not exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewPlacement$5(String str, MaxAdFormat maxAdFormat, String str2) {
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Setting placement \"", str, "\" for ");
        m4597n.append(maxAdFormat.getLabel());
        m4597n.append(" with ad unit id \"");
        m4597n.append(str2);
        m4597n.append("\"");
        m15939d(m4597n.toString());
        MaxAdView retrieveAdView = retrieveAdView(str2, maxAdFormat, "", DEFAULT_AD_VIEW_OFFSET, true);
        if (retrieveAdView != null) {
            retrieveAdView.setPlacement(str);
            return;
        }
        m15941e(maxAdFormat.getLabel() + " does not exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdViewWidth$7(int i, MaxAdFormat maxAdFormat, String str) {
        m15939d("Setting width " + i + " for \"" + maxAdFormat + "\" with ad unit identifier \"" + str + "\"");
        int width = maxAdFormat.getSize().getWidth();
        if (i < width) {
            StringBuilder m2533o = GD0.m2533o(i, "The provided width: ", width, "dp is smaller than the minimum required width: ", "dp for ad format: ");
            m2533o.append(maxAdFormat);
            m2533o.append(". Please set the width higher than the minimum required.");
            m15941e(m2533o.toString());
        }
        this.adViewWidths.put(str, Integer.valueOf(i));
        positionAdView(str, maxAdFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAdView$9(MaxAdFormat maxAdFormat, String str) {
        m15939d("Showing " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        MaxAdView retrieveAdView = retrieveAdView(str, maxAdFormat);
        if (retrieveAdView != null) {
            maybeAttachToCurrentActivity(retrieveAdView);
            retrieveAdView.setVisibility(0);
            retrieveAdView.startAutoRefresh();
        } else {
            m15941e(maxAdFormat.getLabel() + " does not exist for ad unit id " + str);
            this.adUnitIdsToShowAfterCreate.add(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showCmpForExistingUser$1(Promise promise, AppLovinCmpError appLovinCmpError) {
        if (appLovinCmpError == null) {
            promise.resolve(null);
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putInt(BackendInternalErrorDeserializer.CODE, appLovinCmpError.getCode().getValue());
        createMap.putString("message", appLovinCmpError.getMessage());
        createMap.putInt("cmpCode", appLovinCmpError.getCmpCode());
        createMap.putString("cmpMessage", appLovinCmpError.getCmpMessage());
        promise.resolve(createMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAutoRefresh$15(MaxAdFormat maxAdFormat, String str) {
        m15939d("Starting auto refresh " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        MaxAdView retrieveAdView = retrieveAdView(str, maxAdFormat);
        if (retrieveAdView != null) {
            retrieveAdView.startAutoRefresh();
            return;
        }
        m15941e(maxAdFormat.getLabel() + " does not exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopAutoRefresh$16(MaxAdFormat maxAdFormat, String str) {
        m15939d("Stopping auto refresh " + maxAdFormat.getLabel() + " with ad unit id \"" + str + "\"");
        MaxAdView retrieveAdView = retrieveAdView(str, maxAdFormat);
        if (retrieveAdView != null) {
            retrieveAdView.stopAutoRefresh();
            return;
        }
        m15941e(maxAdFormat.getLabel() + " does not exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAdViewPosition$8(MaxAdFormat maxAdFormat, String str, String str2, Point point) {
        m15939d("Updating " + maxAdFormat.getLabel() + " position to \"" + str + "\" for ad unit id \"" + str2 + "\"");
        if (retrieveAdView(str2, maxAdFormat) != null) {
            this.adViewPositions.put(str2, str);
            this.adViewOffsets.put(str2, point);
            positionAdView(str2, maxAdFormat);
        } else {
            m15941e(maxAdFormat.getLabel() + " does not exist");
        }
    }

    private void logInvalidAdFormat(MaxAdFormat maxAdFormat) {
        logStackTrace(new IllegalStateException("invalid ad format: " + maxAdFormat));
    }

    private void logStackTrace(Exception exc) {
        m15941e(Log.getStackTraceString(exc));
    }

    public static void logUninitializedAccessError(String str) {
        logUninitializedAccessError(str, null);
    }

    private void maybeAttachToCurrentActivity(MaxAdView maxAdView) {
        Activity maybeGetCurrentActivity;
        if (maxAdView.getParent() != null || (maybeGetCurrentActivity = maybeGetCurrentActivity()) == null) {
            return;
        }
        RelativeLayout relativeLayout = new RelativeLayout(this.reactContext);
        relativeLayout.addView(maxAdView);
        maybeGetCurrentActivity.addContentView(relativeLayout, new LinearLayout.LayoutParams(-1, -1));
    }

    private Activity maybeGetCurrentActivity() {
        if (this.reactContext.hasCurrentActivity()) {
            currentActivity = this.reactContext.getCurrentActivity();
        }
        return currentActivity;
    }

    private void positionAdView(MaxAd maxAd) {
        positionAdView(maxAd.getAdUnitId(), maxAd.getFormat());
    }

    private MaxAdView retrieveAdView(String str, MaxAdFormat maxAdFormat) {
        return retrieveAdView(str, maxAdFormat, null, DEFAULT_AD_VIEW_OFFSET, true);
    }

    private MaxAppOpenAd retrieveAppOpenAd(String str) {
        MaxAppOpenAd maxAppOpenAd = this.appOpenAds.get(str);
        if (maxAppOpenAd != null) {
            return maxAppOpenAd;
        }
        MaxAppOpenAd maxAppOpenAd2 = new MaxAppOpenAd(str, this.sdk);
        maxAppOpenAd2.setListener(this);
        maxAppOpenAd2.setRevenueListener(this);
        this.appOpenAds.put(str, maxAppOpenAd2);
        return maxAppOpenAd2;
    }

    private MaxInterstitialAd retrieveInterstitial(String str, String str2) {
        Activity maybeGetCurrentActivity = maybeGetCurrentActivity();
        if (maybeGetCurrentActivity == null) {
            m15941e("Unable to get current Activity, returning null interstitial for " + str2 + "()");
            return null;
        }
        MaxInterstitialAd maxInterstitialAd = this.interstitials.get(str);
        if (maxInterstitialAd != null) {
            return maxInterstitialAd;
        }
        MaxInterstitialAd maxInterstitialAd2 = new MaxInterstitialAd(str, this.sdk, maybeGetCurrentActivity);
        maxInterstitialAd2.setListener(this);
        maxInterstitialAd2.setRevenueListener(this);
        this.interstitials.put(str, maxInterstitialAd2);
        return maxInterstitialAd2;
    }

    private MaxRewardedAd retrieveRewardedAd(String str, String str2) {
        Activity maybeGetCurrentActivity = maybeGetCurrentActivity();
        if (maybeGetCurrentActivity == null) {
            m15941e("Unable to get current Activity, returning null rewarded ad for " + str2 + "()");
            return null;
        }
        MaxRewardedAd maxRewardedAd = this.rewardedAds.get(str);
        if (maxRewardedAd != null) {
            return maxRewardedAd;
        }
        MaxRewardedAd maxRewardedAd2 = MaxRewardedAd.getInstance(str, this.sdk, maybeGetCurrentActivity);
        maxRewardedAd2.setListener(this);
        maxRewardedAd2.setRevenueListener(this);
        this.rewardedAds.put(str, maxRewardedAd2);
        return maxRewardedAd2;
    }

    private void sendReactNativeEventForAdLoadFailed(String str, String str2, MaxError maxError) {
        sendReactNativeEvent(str, getAdLoadFailedInfo(str2, maxError));
    }

    private void setAdViewBackgroundColor(String str, MaxAdFormat maxAdFormat, String str2) {
        this.reactContext.runOnUiQueueThread(new RunnableC8520yg(maxAdFormat, this, str, str2));
    }

    private void setAdViewCustomData(String str, MaxAdFormat maxAdFormat, String str2) {
        this.reactContext.runOnUiQueueThread(new RunnableC8520yg(this, str2, maxAdFormat, str, 0));
    }

    private void setAdViewExtraParameters(String str, MaxAdFormat maxAdFormat, String str2, String str3) {
        this.reactContext.runOnUiQueueThread(new RunnableC8319vg(this, maxAdFormat, str2, str3, str, 0));
    }

    private void setAdViewLocalExtraParameters(String str, MaxAdFormat maxAdFormat, String str2, Object obj) {
        this.reactContext.runOnUiQueueThread(new RunnableC8319vg(this, maxAdFormat, str2, obj, str));
    }

    private void setAdViewPlacement(String str, MaxAdFormat maxAdFormat, String str2) {
        this.reactContext.runOnUiQueueThread(new RunnableC8520yg(this, str2, maxAdFormat, str, 1));
    }

    private void setAdViewWidth(String str, int i, MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new RunnableC6535f(i, maxAdFormat, this, str));
    }

    private void setAmazonResult(Object obj, String str, MaxAdFormat maxAdFormat) {
        if (this.sdk == null) {
            logUninitializedAccessError("Failed to set Amazon result - SDK not initialized: " + str);
            return;
        }
        if (obj == null) {
            m15941e("Failed to set Amazon result - null value");
            return;
        }
        String localExtraParameterKeyForAmazonResult = getLocalExtraParameterKeyForAmazonResult(obj);
        if (maxAdFormat == MaxAdFormat.INTERSTITIAL) {
            MaxInterstitialAd retrieveInterstitial = retrieveInterstitial(str, "setAmazonResult");
            if (retrieveInterstitial == null) {
                m15941e("Failed to set Amazon result - unable to find interstitial");
                return;
            } else {
                retrieveInterstitial.setLocalExtraParameter(localExtraParameterKeyForAmazonResult, obj);
                return;
            }
        }
        if (maxAdFormat == MaxAdFormat.REWARDED) {
            MaxRewardedAd retrieveRewardedAd = retrieveRewardedAd(str, "setAmazonResult");
            if (retrieveRewardedAd == null) {
                m15941e("Failed to set Amazon result - unable to find rewarded ad");
                return;
            } else {
                retrieveRewardedAd.setLocalExtraParameter(localExtraParameterKeyForAmazonResult, obj);
                return;
            }
        }
        MaxAdView appLovinMAXAdView = AppLovinMAXAdView.getInstance(str);
        if (appLovinMAXAdView == null) {
            appLovinMAXAdView = retrieveAdView(str, maxAdFormat);
        }
        if (appLovinMAXAdView != null) {
            appLovinMAXAdView.setLocalExtraParameter(localExtraParameterKeyForAmazonResult, obj);
            return;
        }
        m15941e("Failed to set Amazon result - unable to find " + maxAdFormat);
    }

    private void showAdView(String str, MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new RunnableC8452xg(3, maxAdFormat, this, str));
    }

    private void startAutoRefresh(String str, MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new RunnableC8452xg(2, maxAdFormat, this, str));
    }

    private void stopAutoRefresh(String str, MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new RunnableC8452xg(1, maxAdFormat, this, str));
    }

    private static int toVersionCode(String str) {
        int i = 0;
        for (String str2 : str.split("\\.")) {
            if (str2.length() > 2) {
                m15959w("Version number components cannot be longer than two digits -> ".concat(str));
                return i;
            }
            i = (i * 100) + Integer.parseInt(str2);
        }
        return i;
    }

    private void updateAdViewPosition(String str, String str2, Point point, MaxAdFormat maxAdFormat) {
        this.reactContext.runOnUiQueueThread(new RunnableC8319vg(this, maxAdFormat, str2, str, point, 1));
    }

    /* renamed from: w */
    public static void m15959w(String str) {
        AbstractC6925S.m30769z(SDK_TAG, "[AppLovinMAXModule] " + str);
    }

    public void addSegment(int i, ReadableArray readableArray, Promise promise) {
        if (this.isPluginInitialized) {
            promise.reject(new IllegalStateException("A segment must be added before calling 'AppLovinMAX.initialize(...);'"));
            return;
        }
        ArrayList arrayList = new ArrayList(readableArray.size());
        Iterator<Object> it = readableArray.toArrayList().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!(next instanceof Number)) {
                break;
            } else {
                arrayList.add(Integer.valueOf(((Number) next).intValue()));
            }
        }
        if (readableArray.size() != arrayList.size()) {
            promise.reject(new IllegalStateException(GD0.m2526h(i, "Value for key ", " is not an array of integers.")));
        } else {
            this.segmentCollectionBuilder.addSegment(new MaxSegment(i, arrayList));
            promise.resolve(null);
        }
    }

    public void createBanner(String str, String str2, boolean z) {
        if (this.sdk == null) {
            logUninitializedAccessError("createBanner");
        } else {
            createAdView(str, getDeviceSpecificBannerAdViewAdFormat(), str2, DEFAULT_AD_VIEW_OFFSET, z);
        }
    }

    public void createBannerWithOffsets(String str, String str2, float f, float f2, boolean z) {
        if (this.sdk == null) {
            logUninitializedAccessError("createBannerWithOffsets");
        } else {
            createAdView(str, getDeviceSpecificBannerAdViewAdFormat(), str2, getOffsetPixels(f, f2, this.reactContext), z);
        }
    }

    public void createMRec(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("createMRec");
        } else {
            createAdView(str, MaxAdFormat.MREC, str2, DEFAULT_AD_VIEW_OFFSET, false);
        }
    }

    public void destroyBanner(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError(C5126m4.h.f35873S);
        } else {
            destroyAdView(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void destroyMRec(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("destroyMRec");
        } else {
            destroyAdView(str, MaxAdFormat.MREC);
        }
    }

    public void destroyNativeUIComponentAdView(int i, Promise promise) {
        this.reactContext.runOnUiQueueThread(new RunnableC0042Ae(i, promise, 1));
    }

    public WritableMap getAdDisplayFailedInfo(MaxAd maxAd, MaxError maxError) {
        WritableMap adInfo = getAdInfo(maxAd);
        adInfo.putInt(BackendInternalErrorDeserializer.CODE, maxError.getCode());
        adInfo.putString("message", maxError.getMessage());
        adInfo.putInt("mediatedNetworkErrorCode", maxError.getMediatedNetworkErrorCode());
        adInfo.putString("mediatedNetworkErrorMessage", maxError.getMediatedNetworkErrorMessage());
        return adInfo;
    }

    public WritableMap getAdInfo(MaxAd maxAd) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("adUnitId", maxAd.getAdUnitId());
        createMap.putString(C5216o9.f36907f, maxAd.getFormat().getLabel());
        createMap.putString("networkName", maxAd.getNetworkName());
        createMap.putString("networkPlacement", maxAd.getNetworkPlacement());
        createMap.putString(C5216o9.f36920s, AppLovinSdkUtils.isValidString(maxAd.getCreativeId()) ? maxAd.getCreativeId() : "");
        createMap.putString("placement", AppLovinSdkUtils.isValidString(maxAd.getPlacement()) ? maxAd.getPlacement() : "");
        createMap.putDouble("revenue", maxAd.getRevenue());
        createMap.putString("revenuePrecision", maxAd.getRevenuePrecision());
        createMap.putMap(C5142d.f36190h, createAdWaterfallInfo(maxAd.getWaterfall()));
        createMap.putDouble("latencyMillis", maxAd.getRequestLatencyMillis());
        createMap.putString("dspName", AppLovinSdkUtils.isValidString(maxAd.getDspName()) ? maxAd.getDspName() : "");
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putInt("width", maxAd.getSize().getWidth());
        createMap2.putInt("height", maxAd.getSize().getHeight());
        createMap.putMap("size", createMap2);
        return createMap;
    }

    public WritableMap getAdLoadFailedInfo(String str, MaxError maxError) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("adUnitId", str);
        if (maxError == null) {
            createMap.putInt(BackendInternalErrorDeserializer.CODE, -1);
            return createMap;
        }
        createMap.putInt(BackendInternalErrorDeserializer.CODE, maxError.getCode());
        createMap.putString("message", maxError.getMessage());
        createMap.putInt("mediatedNetworkErrorCode", maxError.getMediatedNetworkErrorCode());
        createMap.putString("mediatedNetworkErrorMessage", maxError.getMediatedNetworkErrorMessage());
        createMap.putString("adLoadFailureInfo", maxError.getAdLoadFailureInfo());
        createMap.putMap(C5142d.f36190h, createAdWaterfallInfo(maxError.getWaterfall()));
        return createMap;
    }

    public void getAdaptiveBannerHeightForWidth(float f, Promise promise) {
        promise.resolve(Integer.valueOf(getDeviceSpecificBannerAdViewAdFormat().getAdaptiveSize((int) f, this.reactContext).getHeight()));
    }

    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("ON_MREC_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_LOADED_EVENT);
        hashMap.put("ON_MREC_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_LOAD_FAILED_EVENT);
        hashMap.put("ON_MREC_AD_CLICKED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_CLICKED_EVENT);
        hashMap.put("ON_MREC_AD_COLLAPSED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_COLLAPSED_EVENT);
        hashMap.put("ON_MREC_AD_EXPANDED_EVENT", AppLovinMAXAdEvents.ON_MREC_AD_EXPANDED_EVENT);
        hashMap.put("ON_MREC_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_MREC_AD_REVENUE_PAID);
        hashMap.put("ON_BANNER_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_LOADED_EVENT);
        hashMap.put("ON_BANNER_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_LOAD_FAILED_EVENT);
        hashMap.put("ON_BANNER_AD_CLICKED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_CLICKED_EVENT);
        hashMap.put("ON_BANNER_AD_COLLAPSED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_COLLAPSED_EVENT);
        hashMap.put("ON_BANNER_AD_EXPANDED_EVENT", AppLovinMAXAdEvents.ON_BANNER_AD_EXPANDED_EVENT);
        hashMap.put("ON_BANNER_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_BANNER_AD_REVENUE_PAID);
        hashMap.put("ON_INTERSTITIAL_LOADED_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_LOADED_EVENT);
        hashMap.put("ON_INTERSTITIAL_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_LOAD_FAILED_EVENT);
        hashMap.put("ON_INTERSTITIAL_CLICKED_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_CLICKED_EVENT);
        hashMap.put("ON_INTERSTITIAL_DISPLAYED_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_DISPLAYED_EVENT);
        hashMap.put("ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT);
        hashMap.put("ON_INTERSTITIAL_HIDDEN_EVENT", AppLovinMAXAdEvents.ON_INTERSTITIAL_HIDDEN_EVENT);
        hashMap.put("ON_INTERSTITIAL_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_REVENUE_PAID);
        hashMap.put("ON_REWARDED_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_LOADED_EVENT);
        hashMap.put("ON_REWARDED_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_LOAD_FAILED_EVENT);
        hashMap.put("ON_REWARDED_AD_CLICKED_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_CLICKED_EVENT);
        hashMap.put("ON_REWARDED_AD_DISPLAYED_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_DISPLAYED_EVENT);
        hashMap.put("ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT);
        hashMap.put("ON_REWARDED_AD_HIDDEN_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_HIDDEN_EVENT);
        hashMap.put("ON_REWARDED_AD_RECEIVED_REWARD_EVENT", AppLovinMAXAdEvents.ON_REWARDED_AD_RECEIVED_REWARD_EVENT);
        hashMap.put("ON_REWARDED_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_REWARDED_AD_REVENUE_PAID);
        hashMap.put("ON_APPOPEN_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_LOADED_EVENT);
        hashMap.put("ON_APPOPEN_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_LOAD_FAILED_EVENT);
        hashMap.put("ON_APPOPEN_AD_CLICKED_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_CLICKED_EVENT);
        hashMap.put("ON_APPOPEN_AD_DISPLAYED_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_DISPLAYED_EVENT);
        hashMap.put("ON_APPOPEN_AD_FAILED_TO_DISPLAY_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_FAILED_TO_DISPLAY_EVENT);
        hashMap.put("ON_APPOPEN_AD_HIDDEN_EVENT", AppLovinMAXAdEvents.ON_APPOPEN_AD_HIDDEN_EVENT);
        hashMap.put("ON_APPOPEN_AD_REVENUE_PAID", AppLovinMAXAdEvents.ON_APPOPEN_AD_REVENUE_PAID);
        hashMap.put("ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOADED_EVENT", AppLovinMAXAdEvents.ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOADED_EVENT);
        hashMap.put("ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOAD_FAILED_EVENT", AppLovinMAXAdEvents.ON_NATIVE_UI_COMPONENT_ADVIEW_AD_LOAD_FAILED_EVENT);
        hashMap.put("MAX_ERROR_CODE_UNSPECIFIED", -1);
        hashMap.put("MAX_ERROR_CODE_NO_FILL", 204);
        hashMap.put("MAX_ERROR_CODE_AD_LOAD_FAILED", -5001);
        hashMap.put("MAX_ERROR_CODE_AD_DISPLAY_FAILED", Integer.valueOf(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED));
        hashMap.put("MAX_ERROR_CODE_NETWORK_ERROR", -1000);
        hashMap.put("MAX_ERROR_CODE_NETWORK_TIMEOUT", -1001);
        hashMap.put("MAX_ERROR_CODE_NO_NETWORK", -1009);
        hashMap.put("MAX_ERROR_CODE_FULLSCREEN_AD_ALREADY_SHOWING", -23);
        hashMap.put("MAX_ERROR_CODE_FULLSCREEN_AD_NOT_READY", -24);
        hashMap.put("MAX_ERROR_CODE_DONT_KEEP_ACTIVITIES_ENABLED", -5602);
        hashMap.put("MAX_ERROR_CODE_INVALID_AD_UNIT_ID", Integer.valueOf(MaxErrorCode.INVALID_AD_UNIT_ID));
        hashMap.put("MAX_ERROR_CODE_FULLSCREEN_AD_INVALID_VIEW_CONTROLLER", -25);
        return hashMap;
    }

    public AppLovinSdk getSdk() {
        return this.sdk;
    }

    public void getSegments(Promise promise) {
        if (!this.isSdkInitialized) {
            promise.reject(new IllegalStateException("Segments cannot be retrieved before calling 'AppLovinMAX.initialize(...).'"));
            return;
        }
        List<MaxSegment> segments = this.sdk.getSegmentCollection().getSegments();
        if (segments.isEmpty()) {
            promise.resolve(null);
            return;
        }
        Bundle bundle = new Bundle();
        for (MaxSegment maxSegment : segments) {
            bundle.putIntegerArrayList(String.valueOf(maxSegment.getKey()), (ArrayList) maxSegment.getValues());
        }
        promise.resolve(Arguments.fromBundle(bundle));
    }

    public void hasSupportedCmp(Promise promise) {
        if (this.isPluginInitialized) {
            promise.resolve(Boolean.valueOf(this.sdk.getCmpService().hasSupportedCmp()));
        } else {
            logUninitializedAccessError("showCmpForExistingUser", promise);
        }
    }

    public void hasUserConsent(Promise promise) {
        promise.resolve(Boolean.valueOf(AppLovinPrivacySettings.hasUserConsent(this.reactContext)));
    }

    public void hideBanner(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("hideBanner");
        } else {
            hideAdView(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void hideMRec(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("hideMRec");
        } else {
            hideAdView(str, MaxAdFormat.MREC);
        }
    }

    public void initialize(String str, String str2, Promise promise) {
        if (this.isPluginInitialized) {
            promise.resolve(getInitializationMessage());
            return;
        }
        this.isPluginInitialized = true;
        m15939d("Initializing AppLovin MAX React Native v" + str + "...");
        if (TextUtils.isEmpty(str2)) {
            promise.reject(new IllegalStateException("Unable to initialize AppLovin SDK - no SDK key provided!"));
            return;
        }
        AppLovinSdkInitializationConfiguration.Builder builder = AppLovinSdkInitializationConfiguration.builder(str2, this.reactContext);
        builder.setPluginVersion("React-Native-" + str);
        builder.setMediationProvider(AppLovinMediationProvider.MAX);
        builder.setSegmentCollection(this.segmentCollectionBuilder.build());
        List<String> list = this.initializationAdUnitIdsToSet;
        if (list != null) {
            builder.setAdUnitIds(list);
            this.initializationAdUnitIdsToSet = null;
        }
        List<String> list2 = this.testDeviceAdvertisingIdsToSet;
        if (list2 != null) {
            builder.setTestDeviceAdvertisingIds(list2);
            this.testDeviceAdvertisingIdsToSet = null;
        }
        this.sdk.initialize(builder.build(), new C8585zg(0, this, promise));
    }

    public void isAppOpenAdReady(String str, Promise promise) {
        if (this.sdk != null) {
            promise.resolve(Boolean.valueOf(retrieveAppOpenAd(str).isReady()));
        } else {
            logUninitializedAccessError("isAppOpenAdReady");
            promise.resolve(Boolean.FALSE);
        }
    }

    public void isDoNotSell(Promise promise) {
        promise.resolve(Boolean.valueOf(AppLovinPrivacySettings.isDoNotSell(this.reactContext)));
    }

    public void isInitialized(Promise promise) {
        promise.resolve(Boolean.valueOf(this.isPluginInitialized && this.isSdkInitialized));
    }

    public void isInterstitialReady(String str, Promise promise) {
        if (this.sdk == null) {
            logUninitializedAccessError("isInterstitialReady");
            promise.resolve(Boolean.FALSE);
            return;
        }
        MaxInterstitialAd retrieveInterstitial = retrieveInterstitial(str, "isInterstitialReady");
        if (retrieveInterstitial == null) {
            promise.resolve(Boolean.FALSE);
        } else {
            promise.resolve(Boolean.valueOf(retrieveInterstitial.isReady()));
        }
    }

    public void isMuted(Promise promise) {
        promise.resolve(Boolean.valueOf(this.sdk.getSettings().isMuted()));
    }

    public void isRewardedAdReady(String str, Promise promise) {
        if (this.sdk == null) {
            logUninitializedAccessError("isRewardedAdReady");
            promise.resolve(Boolean.FALSE);
            return;
        }
        MaxRewardedAd retrieveRewardedAd = retrieveRewardedAd(str, "isRewardedAdReady");
        if (retrieveRewardedAd == null) {
            promise.resolve(Boolean.FALSE);
        } else {
            promise.resolve(Boolean.valueOf(retrieveRewardedAd.isReady()));
        }
    }

    public void isTablet(Promise promise) {
        Context maybeGetCurrentActivity = maybeGetCurrentActivity();
        if (maybeGetCurrentActivity == null) {
            maybeGetCurrentActivity = this.reactContext;
        }
        promise.resolve(Boolean.valueOf(AppLovinSdkUtils.isTablet(maybeGetCurrentActivity)));
    }

    public void loadAppOpenAd(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("loadAppOpenAd");
        } else {
            retrieveAppOpenAd(str).loadAd();
        }
    }

    public void loadInterstitial(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError(C5126m4.h.f35859E);
            return;
        }
        MaxInterstitialAd retrieveInterstitial = retrieveInterstitial(str, C5126m4.h.f35859E);
        if (retrieveInterstitial == null) {
            sendReactNativeEventForAdLoadFailed(AppLovinMAXAdEvents.ON_INTERSTITIAL_LOAD_FAILED_EVENT, str, null);
        } else {
            retrieveInterstitial.loadAd();
        }
    }

    public void loadRewardedAd(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("loadRewardedAd");
            return;
        }
        MaxRewardedAd retrieveRewardedAd = retrieveRewardedAd(str, "loadRewardedAd");
        if (retrieveRewardedAd == null) {
            sendReactNativeEventForAdLoadFailed(AppLovinMAXAdEvents.ON_REWARDED_AD_LOAD_FAILED_EVENT, str, null);
        } else {
            retrieveRewardedAd.loadAd();
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd maxAd) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (MaxAdFormat.BANNER == format || MaxAdFormat.LEADER == format) {
            str = AppLovinMAXAdEvents.ON_BANNER_AD_CLICKED_EVENT;
        } else if (MaxAdFormat.MREC == format) {
            str = AppLovinMAXAdEvents.ON_MREC_AD_CLICKED_EVENT;
        } else if (MaxAdFormat.INTERSTITIAL == format) {
            str = AppLovinMAXAdEvents.ON_INTERSTITIAL_CLICKED_EVENT;
        } else if (MaxAdFormat.REWARDED == format) {
            str = AppLovinMAXAdEvents.ON_REWARDED_AD_CLICKED_EVENT;
        } else {
            if (MaxAdFormat.APP_OPEN != format) {
                logInvalidAdFormat(format);
                return;
            }
            str = AppLovinMAXAdEvents.ON_APPOPEN_AD_CLICKED_EVENT;
        }
        sendReactNativeEvent(str, getAdInfo(maxAd));
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(MaxAd maxAd) {
        MaxAdFormat format = maxAd.getFormat();
        if (format.isAdViewAd()) {
            sendReactNativeEvent(MaxAdFormat.MREC == format ? AppLovinMAXAdEvents.ON_MREC_AD_COLLAPSED_EVENT : AppLovinMAXAdEvents.ON_BANNER_AD_COLLAPSED_EVENT, getAdInfo(maxAd));
        } else {
            logInvalidAdFormat(format);
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        MaxAdFormat format = maxAd.getFormat();
        MaxAdFormat maxAdFormat = MaxAdFormat.INTERSTITIAL;
        if (format == maxAdFormat || format == MaxAdFormat.REWARDED || format == MaxAdFormat.APP_OPEN) {
            sendReactNativeEvent(maxAdFormat == format ? AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT : MaxAdFormat.REWARDED == format ? AppLovinMAXAdEvents.ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT : AppLovinMAXAdEvents.ON_APPOPEN_AD_FAILED_TO_DISPLAY_EVENT, getAdDisplayFailedInfo(maxAd, maxError));
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd maxAd) {
        MaxAdFormat format = maxAd.getFormat();
        MaxAdFormat maxAdFormat = MaxAdFormat.INTERSTITIAL;
        if (format == maxAdFormat || format == MaxAdFormat.REWARDED || format == MaxAdFormat.APP_OPEN) {
            sendReactNativeEvent(maxAdFormat == format ? AppLovinMAXAdEvents.ON_INTERSTITIAL_DISPLAYED_EVENT : MaxAdFormat.REWARDED == format ? AppLovinMAXAdEvents.ON_REWARDED_AD_DISPLAYED_EVENT : AppLovinMAXAdEvents.ON_APPOPEN_AD_DISPLAYED_EVENT, getAdInfo(maxAd));
        }
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(MaxAd maxAd) {
        MaxAdFormat format = maxAd.getFormat();
        if (format.isAdViewAd()) {
            sendReactNativeEvent(MaxAdFormat.MREC == format ? AppLovinMAXAdEvents.ON_MREC_AD_EXPANDED_EVENT : AppLovinMAXAdEvents.ON_BANNER_AD_EXPANDED_EVENT, getAdInfo(maxAd));
        } else {
            logInvalidAdFormat(format);
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd maxAd) {
        MaxAdFormat format = maxAd.getFormat();
        MaxAdFormat maxAdFormat = MaxAdFormat.INTERSTITIAL;
        if (format == maxAdFormat || format == MaxAdFormat.REWARDED || format == MaxAdFormat.APP_OPEN) {
            sendReactNativeEvent(maxAdFormat == format ? AppLovinMAXAdEvents.ON_INTERSTITIAL_HIDDEN_EVENT : MaxAdFormat.REWARDED == format ? AppLovinMAXAdEvents.ON_REWARDED_AD_HIDDEN_EVENT : AppLovinMAXAdEvents.ON_APPOPEN_AD_HIDDEN_EVENT, getAdInfo(maxAd));
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String str, MaxError maxError) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            logStackTrace(new IllegalArgumentException("adUnitId cannot be null"));
            return;
        }
        if (this.adViews.containsKey(str)) {
            str2 = MaxAdFormat.MREC == this.adViewAdFormats.get(str) ? AppLovinMAXAdEvents.ON_MREC_AD_LOAD_FAILED_EVENT : AppLovinMAXAdEvents.ON_BANNER_AD_LOAD_FAILED_EVENT;
        } else if (this.interstitials.containsKey(str)) {
            str2 = AppLovinMAXAdEvents.ON_INTERSTITIAL_LOAD_FAILED_EVENT;
        } else if (this.rewardedAds.containsKey(str)) {
            str2 = AppLovinMAXAdEvents.ON_REWARDED_AD_LOAD_FAILED_EVENT;
        } else {
            if (!this.appOpenAds.containsKey(str)) {
                logStackTrace(new IllegalStateException(AbstractC8323vk.m35202m("invalid adUnitId: ", str)));
                return;
            }
            str2 = AppLovinMAXAdEvents.ON_APPOPEN_AD_LOAD_FAILED_EVENT;
        }
        sendReactNativeEventForAdLoadFailed(str2, str, maxError);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd maxAd) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (format.isAdViewAd()) {
            str = MaxAdFormat.MREC == format ? AppLovinMAXAdEvents.ON_MREC_AD_LOADED_EVENT : AppLovinMAXAdEvents.ON_BANNER_AD_LOADED_EVENT;
            if (AppLovinSdkUtils.isValidString(this.adViewPositions.get(maxAd.getAdUnitId()))) {
                positionAdView(maxAd);
            }
            MaxAdView retrieveAdView = retrieveAdView(maxAd.getAdUnitId(), format);
            if (retrieveAdView != null && retrieveAdView.getVisibility() != 0) {
                retrieveAdView.stopAutoRefresh();
            }
        } else if (MaxAdFormat.INTERSTITIAL == format) {
            str = AppLovinMAXAdEvents.ON_INTERSTITIAL_LOADED_EVENT;
        } else if (MaxAdFormat.REWARDED == format) {
            str = AppLovinMAXAdEvents.ON_REWARDED_AD_LOADED_EVENT;
        } else {
            if (MaxAdFormat.APP_OPEN != format) {
                logInvalidAdFormat(format);
                return;
            }
            str = AppLovinMAXAdEvents.ON_APPOPEN_AD_LOADED_EVENT;
        }
        sendReactNativeEvent(str, getAdInfo(maxAd));
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        String str;
        MaxAdFormat format = maxAd.getFormat();
        if (MaxAdFormat.BANNER == format || MaxAdFormat.LEADER == format) {
            str = AppLovinMAXAdEvents.ON_BANNER_AD_REVENUE_PAID;
        } else if (MaxAdFormat.MREC == format) {
            str = AppLovinMAXAdEvents.ON_MREC_AD_REVENUE_PAID;
        } else if (MaxAdFormat.INTERSTITIAL == format) {
            str = AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_REVENUE_PAID;
        } else if (MaxAdFormat.REWARDED == format) {
            str = AppLovinMAXAdEvents.ON_REWARDED_AD_REVENUE_PAID;
        } else {
            if (MaxAdFormat.APP_OPEN != format) {
                logInvalidAdFormat(format);
                return;
            }
            str = AppLovinMAXAdEvents.ON_APPOPEN_AD_REVENUE_PAID;
        }
        sendReactNativeEvent(str, getAdInfo(maxAd));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        Iterator it = new ArrayList(this.adViews.values()).iterator();
        while (it.hasNext()) {
            MaxAdView maxAdView = (MaxAdView) it.next();
            destroyAdView(maxAdView.getAdUnitId(), maxAdView.getAdFormat());
        }
        Iterator<MaxInterstitialAd> it2 = this.interstitials.values().iterator();
        while (it2.hasNext()) {
            it2.next().destroy();
        }
        this.interstitials.clear();
        Iterator<MaxRewardedAd> it3 = this.rewardedAds.values().iterator();
        while (it3.hasNext()) {
            it3.next().destroy();
        }
        this.rewardedAds.clear();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        MaxAdFormat format = maxAd.getFormat();
        if (format != MaxAdFormat.REWARDED) {
            logInvalidAdFormat(format);
            return;
        }
        String label = maxReward.getLabel();
        int amount = maxReward.getAmount();
        WritableMap adInfo = getAdInfo(maxAd);
        adInfo.putString("rewardLabel", label);
        adInfo.putInt(IronSourceConstants.EVENTS_REWARD_AMOUNT, amount);
        sendReactNativeEvent(AppLovinMAXAdEvents.ON_REWARDED_AD_RECEIVED_REWARD_EVENT, adInfo);
    }

    public void preloadNativeUIComponentAdView(final String str, String str2, final boolean z, final String str3, final String str4, ReadableMap readableMap, ReadableMap readableMap2, final Promise promise) {
        MaxAdFormat maxAdFormat;
        if ("BANNER".equalsIgnoreCase(str2)) {
            maxAdFormat = getDeviceSpecificBannerAdViewAdFormat();
        } else {
            if (!BrandSafetyUtils.f38781o.equalsIgnoreCase(str2)) {
                promise.reject(new IllegalStateException(AbstractC8323vk.m35202m("invalid ad format: ", str2)));
                return;
            }
            maxAdFormat = MaxAdFormat.MREC;
        }
        final MaxAdFormat maxAdFormat2 = maxAdFormat;
        final HashMap<String, Object> hashMap = readableMap != null ? readableMap.toHashMap() : null;
        final HashMap<String, Object> hashMap2 = readableMap2 != null ? readableMap2.toHashMap() : null;
        this.reactContext.runOnUiQueueThread(new Runnable() { // from class: Ag
            @Override // java.lang.Runnable
            public final void run() {
                AppLovinMAXModuleImpl.this.lambda$preloadNativeUIComponentAdView$2(str, maxAdFormat2, z, str3, str4, hashMap, hashMap2, promise);
            }
        });
    }

    public void sendReactNativeEvent(String str, WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
    }

    public void sendReactNativeViewEvent(int i, int i2, String str, WritableMap writableMap) {
        EventDispatcher m4412z = LV1.m4412z(this.reactContext, i2);
        if (m4412z != null) {
            m4412z.mo85g(new OnViewEvent(i, i2, str, writableMap));
        }
    }

    public void setAmazonBannerResult(Object obj, String str) {
        setAmazonResult(obj, str, MaxAdFormat.BANNER);
    }

    public void setAmazonInterstitialResult(Object obj, String str) {
        setAmazonResult(obj, str, MaxAdFormat.INTERSTITIAL);
    }

    public void setAmazonMRecResult(Object obj, String str) {
        setAmazonResult(obj, str, MaxAdFormat.MREC);
    }

    public void setAmazonRewardedResult(Object obj, String str) {
        setAmazonResult(obj, str, MaxAdFormat.REWARDED);
    }

    public void setAppOpenAdExtraParameter(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("setAppOpenAdExtraParameter");
        } else {
            retrieveAppOpenAd(str).setExtraParameter(str2, str3);
        }
    }

    public void setAppOpenAdLocalExtraParameter(String str, ReadableMap readableMap) {
        MaxAppOpenAd retrieveAppOpenAd = retrieveAppOpenAd(str);
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        retrieveAppOpenAd.setLocalExtraParameter(next.getKey(), next.getValue());
    }

    public void setBannerBackgroundColor(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerBackgroundColor");
        } else {
            setAdViewBackgroundColor(str, getDeviceSpecificBannerAdViewAdFormat(), str2);
        }
    }

    public void setBannerCustomData(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerCustomData");
        } else {
            setAdViewCustomData(str, getDeviceSpecificBannerAdViewAdFormat(), str2);
        }
    }

    public void setBannerExtraParameter(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerExtraParameter");
        } else {
            setAdViewExtraParameters(str, getDeviceSpecificBannerAdViewAdFormat(), str2, str3);
        }
    }

    public void setBannerLocalExtraParameter(String str, ReadableMap readableMap) {
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        setAdViewLocalExtraParameters(str, getDeviceSpecificBannerAdViewAdFormat(), next.getKey(), next.getValue());
    }

    public void setBannerPlacement(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerPlacement");
        } else {
            setAdViewPlacement(str, getDeviceSpecificBannerAdViewAdFormat(), str2);
        }
    }

    public void setBannerWidth(String str, int i) {
        if (this.sdk == null) {
            logUninitializedAccessError("setBannerWidth");
        } else {
            setAdViewWidth(str, i, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void setConsentFlowDebugUserGeography(String str) {
        this.sdk.getSettings().getTermsAndPrivacyPolicyFlowSettings().setDebugUserGeography(getAppLovinConsentFlowUserGeography(str));
    }

    public void setCreativeDebuggerEnabled(boolean z) {
        this.sdk.getSettings().setCreativeDebuggerEnabled(z);
    }

    public void setDoNotSell(boolean z) {
        AppLovinPrivacySettings.setDoNotSell(z, this.reactContext);
    }

    public void setExtraParameter(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.sdk.getSettings().setExtraParameter(str, str2);
            return;
        }
        m15941e("ERROR: Failed to set extra parameter for null or empty key: " + str);
    }

    public void setHasUserConsent(boolean z) {
        AppLovinPrivacySettings.setHasUserConsent(z, this.reactContext);
    }

    public void setInitializationAdUnitIds(ReadableArray readableArray) {
        this.initializationAdUnitIdsToSet = new ArrayList(readableArray.size());
        Iterator<Object> it = readableArray.toArrayList().iterator();
        while (it.hasNext()) {
            this.initializationAdUnitIdsToSet.add((String) it.next());
        }
    }

    public void setInterstitialExtraParameter(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("setInterstitialExtraParameter");
            return;
        }
        MaxInterstitialAd retrieveInterstitial = retrieveInterstitial(str, "setInterstitialExtraParameter");
        if (retrieveInterstitial == null) {
            return;
        }
        retrieveInterstitial.setExtraParameter(str2, str3);
    }

    public void setInterstitialLocalExtraParameter(String str, ReadableMap readableMap) {
        if (this.sdk == null) {
            logUninitializedAccessError("setInterstitialLocalExtraParameter");
            return;
        }
        MaxInterstitialAd retrieveInterstitial = retrieveInterstitial(str, "setInterstitialLocalExtraParameter");
        if (retrieveInterstitial == null) {
            return;
        }
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        retrieveInterstitial.setLocalExtraParameter(next.getKey(), next.getValue());
    }

    public void setMRecCustomData(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setMRecCustomData");
        } else {
            setAdViewCustomData(str, MaxAdFormat.MREC, str2);
        }
    }

    public void setMRecExtraParameter(String str, String str2, String str3) {
        setAdViewExtraParameters(str, MaxAdFormat.MREC, str2, str3);
    }

    public void setMRecLocalExtraParameter(String str, ReadableMap readableMap) {
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        setAdViewLocalExtraParameters(str, MaxAdFormat.MREC, next.getKey(), next.getValue());
    }

    public void setMRecPlacement(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("setMRecPlacement");
        } else {
            setAdViewPlacement(str, MaxAdFormat.MREC, str2);
        }
    }

    public void setMuted(boolean z) {
        this.sdk.getSettings().setMuted(z);
    }

    public void setPrivacyPolicyUrl(String str) {
        this.sdk.getSettings().getTermsAndPrivacyPolicyFlowSettings().setPrivacyPolicyUri(Uri.parse(str));
    }

    public void setRewardedAdExtraParameter(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("setRewardedAdExtraParameter");
            return;
        }
        MaxRewardedAd retrieveRewardedAd = retrieveRewardedAd(str, "setRewardedAdExtraParameter");
        if (retrieveRewardedAd == null) {
            return;
        }
        retrieveRewardedAd.setExtraParameter(str2, str3);
    }

    public void setRewardedAdLocalExtraParameter(String str, ReadableMap readableMap) {
        if (this.sdk == null) {
            logUninitializedAccessError("setRewardedAdLocalExtraParameter");
            return;
        }
        MaxRewardedAd retrieveRewardedAd = retrieveRewardedAd(str, "setRewardedAdLocalExtraParameter");
        if (retrieveRewardedAd == null) {
            return;
        }
        Map.Entry<String, Object> next = readableMap.getEntryIterator().next();
        retrieveRewardedAd.setLocalExtraParameter(next.getKey(), next.getValue());
    }

    public void setTermsAndPrivacyPolicyFlowEnabled(boolean z) {
        this.sdk.getSettings().getTermsAndPrivacyPolicyFlowSettings().setEnabled(z);
    }

    public void setTermsOfServiceUrl(String str) {
        this.sdk.getSettings().getTermsAndPrivacyPolicyFlowSettings().setTermsOfServiceUri(Uri.parse(str));
    }

    public void setTestDeviceAdvertisingIds(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList(readableArray.size());
        Iterator<Object> it = readableArray.toArrayList().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        this.testDeviceAdvertisingIdsToSet = arrayList;
    }

    public void setUserId(String str) {
        this.sdk.getSettings().setUserIdentifier(str);
    }

    public void setVerboseLogging(boolean z) {
        this.sdk.getSettings().setVerboseLogging(z);
    }

    public void showAppOpenAd(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("showAppOpenAd");
        } else {
            retrieveAppOpenAd(str).showAd(str2, str3);
        }
    }

    public void showBanner(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("showBanner");
        } else {
            showAdView(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void showCmpForExistingUser(Promise promise) {
        if (!this.isPluginInitialized) {
            logUninitializedAccessError("showCmpForExistingUser", promise);
            return;
        }
        Activity maybeGetCurrentActivity = maybeGetCurrentActivity();
        if (maybeGetCurrentActivity == null) {
            promise.reject(new IllegalStateException("ERROR: Failed to execute showCmpForExistingUser() - unable to get current Activity."));
        } else {
            this.sdk.getCmpService().showCmpForExistingUser(maybeGetCurrentActivity, new C1930b6(1, promise));
        }
    }

    public void showInterstitial(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError(C5126m4.h.f35862H);
            return;
        }
        MaxInterstitialAd retrieveInterstitial = retrieveInterstitial(str, C5126m4.h.f35862H);
        if (retrieveInterstitial == null) {
            sendReactNativeEvent(AppLovinMAXAdEvents.ON_INTERSTITIAL_AD_FAILED_TO_DISPLAY_EVENT, getAdUnitInfo(str));
        } else {
            retrieveInterstitial.showAd(str2, str3);
        }
    }

    public void showMRec(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("showMRec");
        } else {
            showAdView(str, MaxAdFormat.MREC);
        }
    }

    public void showMediationDebugger() {
        if (this.isSdkInitialized) {
            this.sdk.showMediationDebugger();
        } else {
            logUninitializedAccessError("showMediationDebugger");
        }
    }

    public void showRewardedAd(String str, String str2, String str3) {
        if (this.sdk == null) {
            logUninitializedAccessError("showRewardedAd");
            return;
        }
        MaxRewardedAd retrieveRewardedAd = retrieveRewardedAd(str, "showRewardedAd");
        if (retrieveRewardedAd == null) {
            sendReactNativeEvent(AppLovinMAXAdEvents.ON_REWARDED_AD_FAILED_TO_DISPLAY_EVENT, getAdUnitInfo(str));
        } else {
            retrieveRewardedAd.showAd(str2, str3);
        }
    }

    public void startBannerAutoRefresh(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("startBannerAutoRefresh");
        } else {
            startAutoRefresh(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void startMRecAutoRefresh(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("startMRecAutoRefresh");
        } else {
            startAutoRefresh(str, MaxAdFormat.MREC);
        }
    }

    public void stopBannerAutoRefresh(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("stopBannerAutoRefresh");
        } else {
            stopAutoRefresh(str, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void stopMRecAutoRefresh(String str) {
        if (this.sdk == null) {
            logUninitializedAccessError("stopMRecAutoRefresh");
        } else {
            stopAutoRefresh(str, MaxAdFormat.MREC);
        }
    }

    public void trackEvent(String str, ReadableMap readableMap) {
        HashMap hashMap = new HashMap();
        if (readableMap != null) {
            HashMap<String, Object> hashMap2 = readableMap.toHashMap();
            for (String str2 : hashMap2.keySet()) {
                hashMap.put(str2, String.valueOf(hashMap2.get(str2)));
            }
        }
        this.sdk.getEventService().trackEvent(str, hashMap);
    }

    public void updateBannerOffsets(String str, float f, float f2) {
        if (this.sdk == null) {
            logUninitializedAccessError("updateBannerOffsets");
        } else {
            updateAdViewPosition(str, this.adViewPositions.get(str), getOffsetPixels(f, f2, this.reactContext), getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void updateBannerPosition(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("updateBannerPosition");
        } else {
            updateAdViewPosition(str, str2, DEFAULT_AD_VIEW_OFFSET, getDeviceSpecificBannerAdViewAdFormat());
        }
    }

    public void updateMRecPosition(String str, String str2) {
        if (this.sdk == null) {
            logUninitializedAccessError("updateMRecPosition");
        } else {
            updateAdViewPosition(str, str2, DEFAULT_AD_VIEW_OFFSET, MaxAdFormat.MREC);
        }
    }

    /* renamed from: d */
    public static void m15939d(String str) {
        Log.d(SDK_TAG, "[AppLovinMAXModule] " + str);
    }

    /* renamed from: e */
    public static void m15941e(String str) {
        AbstractC6925S.m30751h(SDK_TAG, "[AppLovinMAXModule] " + str);
    }

    public static MaxAdFormat getDeviceSpecificBannerAdViewAdFormat(Context context) {
        return AppLovinSdkUtils.isTablet(context) ? MaxAdFormat.LEADER : MaxAdFormat.BANNER;
    }

    public static void logUninitializedAccessError(String str, Promise promise) {
        String m35203n = AbstractC8323vk.m35203n("ERROR: Failed to execute ", str, "() - please ensure the AppLovin MAX React Native module has been initialized by calling 'AppLovinMAX.initialize(...);'!");
        if (promise == null) {
            m15941e(m35203n);
        } else {
            promise.reject(new IllegalStateException(m35203n));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void positionAdView(String str, MaxAdFormat maxAdFormat) {
        int i;
        MaxAdView retrieveAdView = retrieveAdView(str, maxAdFormat);
        if (retrieveAdView == null) {
            m15941e(maxAdFormat.getLabel() + " does not exist");
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) retrieveAdView.getParent();
        if (relativeLayout == null) {
            m15941e(maxAdFormat.getLabel() + "'s parent does not exist");
            return;
        }
        Rect rect = new Rect();
        relativeLayout.getWindowVisibleDisplayFrame(rect);
        String str2 = this.adViewPositions.get(str);
        Point point = this.adViewOffsets.get(str);
        boolean contains = this.disabledAdaptiveBannerAdUnitIds.contains(str);
        boolean containsKey = this.adViewWidths.containsKey(str);
        int intValue = containsKey ? this.adViewWidths.get(str).intValue() : (TOP_CENTER.equalsIgnoreCase(str2) || BOTTOM_CENTER.equalsIgnoreCase(str2)) ? AppLovinSdkUtils.pxToDp(this.reactContext, rect.width()) : maxAdFormat.getSize().getWidth();
        int height = ((maxAdFormat == MaxAdFormat.BANNER || maxAdFormat == MaxAdFormat.LEADER) && !contains) ? maxAdFormat.getAdaptiveSize(intValue, this.reactContext).getHeight() : maxAdFormat.getSize().getHeight();
        int dpToPx = AppLovinSdkUtils.dpToPx(this.reactContext, intValue);
        int dpToPx2 = AppLovinSdkUtils.dpToPx(this.reactContext, height);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) retrieveAdView.getLayoutParams();
        layoutParams.height = dpToPx2;
        retrieveAdView.setLayoutParams(layoutParams);
        retrieveAdView.setRotation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        retrieveAdView.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        int i2 = 0;
        layoutParams.setMargins(0, 0, 0, 0);
        if (CENTERED.equalsIgnoreCase(str2)) {
            if (MaxAdFormat.MREC == maxAdFormat || containsKey) {
                layoutParams.width = dpToPx;
            } else {
                layoutParams.width = -1;
            }
            i = 17;
        } else {
            if (str2.contains("top")) {
                i2 = 48;
            } else if (str2.contains("bottom")) {
                i2 = 80;
            }
            if (str2.contains("center")) {
                i2 |= 1;
                if (MaxAdFormat.MREC == maxAdFormat || containsKey) {
                    layoutParams.width = dpToPx;
                } else {
                    layoutParams.width = -1;
                }
            } else {
                layoutParams.width = dpToPx;
                if (str2.contains("left")) {
                    i = i2 | 3;
                } else if (str2.contains("right")) {
                    i = i2 | 5;
                }
            }
            i = i2;
        }
        relativeLayout.setGravity(i);
        int i3 = point.x;
        int i4 = point.y;
        relativeLayout.setPadding(i3, i4, i3, i4);
    }

    private MaxAdView retrieveAdView(String str, MaxAdFormat maxAdFormat, String str2, Point point, boolean z) {
        MaxAdView maxAdView = this.adViews.get(str);
        if (maxAdView != null || str2 == null || point == null) {
            return maxAdView;
        }
        MaxAdViewConfiguration.Builder builder = MaxAdViewConfiguration.builder();
        if (maxAdFormat.isBannerOrLeaderAd()) {
            if (z) {
                builder.setAdaptiveType(MaxAdViewConfiguration.AdaptiveType.ANCHORED);
            } else {
                builder.setAdaptiveType(MaxAdViewConfiguration.AdaptiveType.NONE);
                this.disabledAdaptiveBannerAdUnitIds.add(str);
            }
        }
        MaxAdView maxAdView2 = new MaxAdView(str, maxAdFormat, builder.build());
        maxAdView2.setListener(this);
        maxAdView2.setRevenueListener(this);
        maxAdView2.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
        this.adViews.put(str, maxAdView2);
        this.adViewPositions.put(str, str2);
        this.adViewOffsets.put(str, point);
        return maxAdView2;
    }
}
