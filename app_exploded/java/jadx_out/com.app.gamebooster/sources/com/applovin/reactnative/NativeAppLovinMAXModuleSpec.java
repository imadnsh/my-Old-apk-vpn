package com.applovin.reactnative;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Map;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeAppLovinMAXModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "AppLovinMAX";

    public NativeAppLovinMAXModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addListener(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addSegment(double d, ReadableArray readableArray, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void createBanner(String str, String str2, boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void createBannerWithOffsets(String str, String str2, double d, double d2, boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void createMRec(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void destroyBanner(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void destroyMRec(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void destroyNativeUIComponentAdView(double d, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getAdaptiveBannerHeightForWidth(double d, Promise promise);

    @Override // com.facebook.react.bridge.BaseJavaModule
    @InterfaceC7539kV
    public final Map<String, Object> getConstants() {
        return getTypedExportedConstants();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AppLovinMAX";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getSegments(Promise promise);

    public abstract Map<String, Object> getTypedExportedConstants();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void hasSupportedCmp(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void hasUserConsent(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void hideBanner(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void hideMRec(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initialize(String str, String str2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isAppOpenAdReady(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isDoNotSell(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isInitialized(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isInterstitialReady(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isMuted(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isRewardedAdReady(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isTablet(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void loadAppOpenAd(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void loadInterstitial(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void loadRewardedAd(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void preloadNativeUIComponentAdView(String str, String str2, boolean z, String str3, String str4, ReadableMap readableMap, ReadableMap readableMap2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeListeners(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAppOpenAdExtraParameter(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAppOpenAdLocalExtraParameter(String str, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setBannerBackgroundColor(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setBannerCustomData(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setBannerExtraParameter(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setBannerLocalExtraParameter(String str, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setBannerPlacement(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setBannerWidth(String str, double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setConsentFlowDebugUserGeography(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setCreativeDebuggerEnabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setDoNotSell(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setExtraParameter(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setHasUserConsent(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setInitializationAdUnitIds(ReadableArray readableArray);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setInterstitialExtraParameter(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setInterstitialLocalExtraParameter(String str, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setMRecCustomData(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setMRecExtraParameter(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setMRecLocalExtraParameter(String str, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setMRecPlacement(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setMuted(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setPrivacyPolicyUrl(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setRewardedAdExtraParameter(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setRewardedAdLocalExtraParameter(String str, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setTermsAndPrivacyPolicyFlowEnabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setTermsOfServiceUrl(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setTestDeviceAdvertisingIds(ReadableArray readableArray);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setUserId(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setVerboseLogging(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showAppOpenAd(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showBanner(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showCmpForExistingUser(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showInterstitial(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showMRec(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showMediationDebugger();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showRewardedAd(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void startBannerAutoRefresh(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void startMRecAutoRefresh(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void stopBannerAutoRefresh(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void stopMRecAutoRefresh(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void updateBannerOffsets(String str, double d, double d2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void updateBannerPosition(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void updateMRecPosition(String str, String str2);
}
