package com.applovin.reactnative;

import com.facebook.react.bridge.ReadableArray;
import java.util.Map;
import p000.AbstractC10369bv2;
import p000.C0990Op;
import p000.S92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
class AppLovinMAXAdViewManagerImpl {
    public static final String NAME = "AppLovinMAXAdView";

    public static AppLovinMAXAdView createViewInstance(S92 s92) {
        return new AppLovinMAXAdView(s92);
    }

    public static void destroy(AppLovinMAXAdView appLovinMAXAdView) {
        appLovinMAXAdView.destroy();
    }

    public static Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        C0990Op c0990Op = new C0990Op(5);
        c0990Op.m5405t(AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_LOADED_EVENT), AppLovinMAXAdEvents.ON_AD_LOADED_EVENT);
        c0990Op.m5405t(AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_LOAD_FAILED_EVENT), AppLovinMAXAdEvents.ON_AD_LOAD_FAILED_EVENT);
        c0990Op.m5405t(AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_DISPLAY_FAILED_EVENT), AppLovinMAXAdEvents.ON_AD_DISPLAY_FAILED_EVENT);
        c0990Op.m5405t(AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_CLICKED_EVENT), AppLovinMAXAdEvents.ON_AD_CLICKED_EVENT);
        c0990Op.m5405t(AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_EXPANDED_EVENT), AppLovinMAXAdEvents.ON_AD_EXPANDED_EVENT);
        c0990Op.m5405t(AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_COLLAPSED_EVENT), AppLovinMAXAdEvents.ON_AD_COLLAPSED_EVENT);
        c0990Op.m5405t(AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_REVENUE_PAID_EVENT), AppLovinMAXAdEvents.ON_AD_REVENUE_PAID_EVENT);
        return c0990Op.m5387a();
    }

    public static void loadAd(AppLovinMAXAdView appLovinMAXAdView) {
        appLovinMAXAdView.loadAd();
    }

    public static void onAfterUpdateTransaction(AppLovinMAXAdView appLovinMAXAdView) {
        appLovinMAXAdView.onSetProps();
    }

    public static void onDropViewInstance(AppLovinMAXAdView appLovinMAXAdView) {
        appLovinMAXAdView.destroy();
    }

    public static void receiveCommand(AppLovinMAXAdView appLovinMAXAdView, String str, ReadableArray readableArray) {
        if (str.equals("loadAd")) {
            loadAd(appLovinMAXAdView);
        } else if (str.equals("destroyAd")) {
            destroy(appLovinMAXAdView);
        }
    }

    public static void setAdFormat(AppLovinMAXAdView appLovinMAXAdView, String str) {
        appLovinMAXAdView.setAdFormat(str);
    }

    public static void setAdUnitId(AppLovinMAXAdView appLovinMAXAdView, String str) {
        appLovinMAXAdView.setAdUnitId(str);
    }

    public static void setAdViewId(AppLovinMAXAdView appLovinMAXAdView, int i) {
        appLovinMAXAdView.setAdViewId(i);
    }

    public static void setAdaptiveBannerEnabled(AppLovinMAXAdView appLovinMAXAdView, boolean z) {
        appLovinMAXAdView.setAdaptiveBannerEnabled(z);
    }

    public static void setAutoRefresh(AppLovinMAXAdView appLovinMAXAdView, boolean z) {
        appLovinMAXAdView.setAutoRefreshEnabled(z);
    }

    public static void setCustomData(AppLovinMAXAdView appLovinMAXAdView, String str) {
        appLovinMAXAdView.setCustomData(str);
    }

    public static void setExtraParameters(AppLovinMAXAdView appLovinMAXAdView, ReadableArray readableArray) {
        appLovinMAXAdView.setExtraParameters(readableArray);
    }

    public static void setLoadOnMount(AppLovinMAXAdView appLovinMAXAdView, boolean z) {
        appLovinMAXAdView.setLoadOnMount(z);
    }

    public static void setLocalExtraParameters(AppLovinMAXAdView appLovinMAXAdView, ReadableArray readableArray) {
        appLovinMAXAdView.setLocalExtraParameters(readableArray);
    }

    public static void setPlacement(AppLovinMAXAdView appLovinMAXAdView, String str) {
        appLovinMAXAdView.setPlacement(str);
    }
}
