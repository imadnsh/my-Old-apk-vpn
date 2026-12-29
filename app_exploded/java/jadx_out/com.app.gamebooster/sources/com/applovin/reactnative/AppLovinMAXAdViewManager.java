package com.applovin.reactnative;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.SimpleViewManager;
import java.util.Map;
import p000.C7720n9;
import p000.InterfaceC13840xA1;
import p000.InterfaceC8252ug;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = AppLovinMAXAdViewManagerImpl.NAME)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
class AppLovinMAXAdViewManager extends SimpleViewManager<AppLovinMAXAdView> implements InterfaceC8252ug {
    private final Un2 mDelegate = new C7720n9(this, 4);

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AppLovinMAXAdViewManagerImpl.getExportedCustomDirectEventTypeConstants();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return AppLovinMAXAdViewManagerImpl.NAME;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public AppLovinMAXAdView createViewInstance(S92 s92) {
        return AppLovinMAXAdViewManagerImpl.createViewInstance(s92);
    }

    @Override // p000.InterfaceC8252ug
    public void destroy(AppLovinMAXAdView appLovinMAXAdView) {
        AppLovinMAXAdViewManagerImpl.destroy(appLovinMAXAdView);
    }

    @Override // p000.InterfaceC8252ug
    public void loadAd(AppLovinMAXAdView appLovinMAXAdView) {
        AppLovinMAXAdViewManagerImpl.loadAd(appLovinMAXAdView);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(AppLovinMAXAdView appLovinMAXAdView) {
        super.onAfterUpdateTransaction((AppLovinMAXAdViewManager) appLovinMAXAdView);
        AppLovinMAXAdViewManagerImpl.onAfterUpdateTransaction(appLovinMAXAdView);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(AppLovinMAXAdView appLovinMAXAdView) {
        AppLovinMAXAdViewManagerImpl.onDropViewInstance(appLovinMAXAdView);
        super.onDropViewInstance((AppLovinMAXAdViewManager) appLovinMAXAdView);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(AppLovinMAXAdView appLovinMAXAdView, String str, ReadableArray readableArray) {
        super.receiveCommand((AppLovinMAXAdViewManager) appLovinMAXAdView, str, readableArray);
        AppLovinMAXAdViewManagerImpl.receiveCommand(appLovinMAXAdView, str, readableArray);
    }

    @Override // p000.InterfaceC8252ug
    public void setAdFormat(AppLovinMAXAdView appLovinMAXAdView, String str) {
        AppLovinMAXAdViewManagerImpl.setAdFormat(appLovinMAXAdView, str);
    }

    @Override // p000.InterfaceC8252ug
    public void setAdUnitId(AppLovinMAXAdView appLovinMAXAdView, String str) {
        AppLovinMAXAdViewManagerImpl.setAdUnitId(appLovinMAXAdView, str);
    }

    @Override // p000.InterfaceC8252ug
    public void setAdViewId(AppLovinMAXAdView appLovinMAXAdView, double d) {
        AppLovinMAXAdViewManagerImpl.setAdViewId(appLovinMAXAdView, (int) Math.round(d));
    }

    @Override // p000.InterfaceC8252ug
    public void setAdaptiveBannerEnabled(AppLovinMAXAdView appLovinMAXAdView, boolean z) {
        AppLovinMAXAdViewManagerImpl.setAdaptiveBannerEnabled(appLovinMAXAdView, z);
    }

    @Override // p000.InterfaceC8252ug
    public void setAutoRefresh(AppLovinMAXAdView appLovinMAXAdView, boolean z) {
        AppLovinMAXAdViewManagerImpl.setAutoRefresh(appLovinMAXAdView, z);
    }

    @Override // p000.InterfaceC8252ug
    public void setBoolLocalExtraParameters(AppLovinMAXAdView appLovinMAXAdView, ReadableArray readableArray) {
        AppLovinMAXAdViewManagerImpl.setLocalExtraParameters(appLovinMAXAdView, readableArray);
    }

    @Override // p000.InterfaceC8252ug
    public void setCustomData(AppLovinMAXAdView appLovinMAXAdView, String str) {
        AppLovinMAXAdViewManagerImpl.setCustomData(appLovinMAXAdView, str);
    }

    @Override // p000.InterfaceC8252ug
    public void setExtraParameters(AppLovinMAXAdView appLovinMAXAdView, ReadableArray readableArray) {
        AppLovinMAXAdViewManagerImpl.setExtraParameters(appLovinMAXAdView, readableArray);
    }

    @Override // p000.InterfaceC8252ug
    public void setLoadOnMount(AppLovinMAXAdView appLovinMAXAdView, boolean z) {
        AppLovinMAXAdViewManagerImpl.setLoadOnMount(appLovinMAXAdView, z);
    }

    @Override // p000.InterfaceC8252ug
    public void setPlacement(AppLovinMAXAdView appLovinMAXAdView, String str) {
        AppLovinMAXAdViewManagerImpl.setPlacement(appLovinMAXAdView, str);
    }

    @Override // p000.InterfaceC8252ug
    public void setStrLocalExtraParameters(AppLovinMAXAdView appLovinMAXAdView, ReadableArray readableArray) {
        AppLovinMAXAdViewManagerImpl.setLocalExtraParameters(appLovinMAXAdView, readableArray);
    }
}
