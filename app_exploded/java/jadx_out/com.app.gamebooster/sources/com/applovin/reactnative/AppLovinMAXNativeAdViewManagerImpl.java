package com.applovin.reactnative;

import com.facebook.react.bridge.ReadableArray;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC10369bv2;
import p000.S92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AppLovinMAXNativeAdViewManagerImpl {
    private static final int COMMAND_LOAD_AD = 1;
    public static final String NAME = "AppLovinMAXNativeAdView";

    public static AppLovinMAXNativeAdView createViewInstance(S92 s92) {
        return new AppLovinMAXNativeAdView(s92);
    }

    public static void destroy(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        appLovinMAXNativeAdView.destroy();
    }

    public static Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put(AppLovinMAXAdEvents.ON_AD_LOADED_EVENT, AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_LOADED_EVENT));
        hashMap.put(AppLovinMAXAdEvents.ON_AD_LOAD_FAILED_EVENT, AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_LOAD_FAILED_EVENT));
        hashMap.put(AppLovinMAXAdEvents.ON_AD_CLICKED_EVENT, AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_CLICKED_EVENT));
        hashMap.put(AppLovinMAXAdEvents.ON_AD_REVENUE_PAID_EVENT, AbstractC10369bv2.m10765B("registrationName", AppLovinMAXAdEvents.ON_AD_REVENUE_PAID_EVENT));
        return hashMap;
    }

    public static void loadAd(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        appLovinMAXNativeAdView.loadAd();
    }

    public static void onSetProps(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        appLovinMAXNativeAdView.onSetProps();
    }

    public static void receiveCommand(AppLovinMAXNativeAdView appLovinMAXNativeAdView, String str, ReadableArray readableArray) {
        if (str.equals("loadAd")) {
            loadAd(appLovinMAXNativeAdView);
            return;
        }
        if (str.equals("updateAssetView")) {
            updateAssetView(appLovinMAXNativeAdView, readableArray.getInt(0), readableArray.getString(1));
        } else if (str.equals("renderNativeAd")) {
            renderNativeAd(appLovinMAXNativeAdView);
        } else if (str.equals("destroyAd")) {
            destroy(appLovinMAXNativeAdView);
        }
    }

    public static void renderNativeAd(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        appLovinMAXNativeAdView.renderNativeAd();
    }

    public static void setAdUnitId(AppLovinMAXNativeAdView appLovinMAXNativeAdView, String str) {
        appLovinMAXNativeAdView.setAdUnitId(str);
    }

    public static void setCustomData(AppLovinMAXNativeAdView appLovinMAXNativeAdView, String str) {
        appLovinMAXNativeAdView.setCustomData(str);
    }

    public static void setExtraParameters(AppLovinMAXNativeAdView appLovinMAXNativeAdView, ReadableArray readableArray) {
        appLovinMAXNativeAdView.setExtraParameters(readableArray);
    }

    public static void setLocalExtraParameters(AppLovinMAXNativeAdView appLovinMAXNativeAdView, ReadableArray readableArray) {
        appLovinMAXNativeAdView.setLocalExtraParameters(readableArray);
    }

    public static void setPlacement(AppLovinMAXNativeAdView appLovinMAXNativeAdView, String str) {
        appLovinMAXNativeAdView.setPlacement(str);
    }

    public static void updateAssetView(AppLovinMAXNativeAdView appLovinMAXNativeAdView, int i, String str) {
        appLovinMAXNativeAdView.updateAssetView(i, str);
    }
}
