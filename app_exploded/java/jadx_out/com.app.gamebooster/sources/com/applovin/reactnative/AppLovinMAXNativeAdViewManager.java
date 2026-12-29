package com.applovin.reactnative;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.Map;
import p000.C7720n9;
import p000.InterfaceC0110Bg;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = AppLovinMAXNativeAdViewManagerImpl.NAME)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AppLovinMAXNativeAdViewManager extends ViewGroupManager<AppLovinMAXNativeAdView> implements InterfaceC0110Bg {
    private final Un2 mDelegate = new C7720n9(this, 5);

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AppLovinMAXNativeAdViewManagerImpl.getExportedCustomDirectEventTypeConstants();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return AppLovinMAXNativeAdViewManagerImpl.NAME;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public AppLovinMAXNativeAdView createViewInstance(S92 s92) {
        return AppLovinMAXNativeAdViewManagerImpl.createViewInstance(s92);
    }

    @Override // p000.InterfaceC0110Bg
    public void destroyAd(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        AppLovinMAXNativeAdViewManagerImpl.destroy(appLovinMAXNativeAdView);
    }

    @Override // p000.InterfaceC0110Bg
    public void loadAd(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        AppLovinMAXNativeAdViewManagerImpl.loadAd(appLovinMAXNativeAdView);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        super.onAfterUpdateTransaction((AppLovinMAXNativeAdViewManager) appLovinMAXNativeAdView);
        AppLovinMAXNativeAdViewManagerImpl.onSetProps(appLovinMAXNativeAdView);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        AppLovinMAXNativeAdViewManagerImpl.destroy(appLovinMAXNativeAdView);
        super.onDropViewInstance((AppLovinMAXNativeAdViewManager) appLovinMAXNativeAdView);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(AppLovinMAXNativeAdView appLovinMAXNativeAdView, String str, ReadableArray readableArray) {
        super.receiveCommand((AppLovinMAXNativeAdViewManager) appLovinMAXNativeAdView, str, readableArray);
        AppLovinMAXNativeAdViewManagerImpl.receiveCommand(appLovinMAXNativeAdView, str, readableArray);
    }

    @Override // p000.InterfaceC0110Bg
    public void renderNativeAd(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
        AppLovinMAXNativeAdViewManagerImpl.renderNativeAd(appLovinMAXNativeAdView);
    }

    @Override // p000.InterfaceC0110Bg
    public void setAdUnitId(AppLovinMAXNativeAdView appLovinMAXNativeAdView, String str) {
        AppLovinMAXNativeAdViewManagerImpl.setAdUnitId(appLovinMAXNativeAdView, str);
    }

    @Override // p000.InterfaceC0110Bg
    public void setBoolLocalExtraParameters(AppLovinMAXNativeAdView appLovinMAXNativeAdView, ReadableArray readableArray) {
        AppLovinMAXNativeAdViewManagerImpl.setLocalExtraParameters(appLovinMAXNativeAdView, readableArray);
    }

    @Override // p000.InterfaceC0110Bg
    public void setCustomData(AppLovinMAXNativeAdView appLovinMAXNativeAdView, String str) {
        AppLovinMAXNativeAdViewManagerImpl.setCustomData(appLovinMAXNativeAdView, str);
    }

    @Override // p000.InterfaceC0110Bg
    public void setExtraParameters(AppLovinMAXNativeAdView appLovinMAXNativeAdView, ReadableArray readableArray) {
        AppLovinMAXNativeAdViewManagerImpl.setExtraParameters(appLovinMAXNativeAdView, readableArray);
    }

    @Override // p000.InterfaceC0110Bg
    public void setPlacement(AppLovinMAXNativeAdView appLovinMAXNativeAdView, String str) {
        AppLovinMAXNativeAdViewManagerImpl.setPlacement(appLovinMAXNativeAdView, str);
    }

    @Override // p000.InterfaceC0110Bg
    public void setStrLocalExtraParameters(AppLovinMAXNativeAdView appLovinMAXNativeAdView, ReadableArray readableArray) {
        AppLovinMAXNativeAdViewManagerImpl.setLocalExtraParameters(appLovinMAXNativeAdView, readableArray);
    }

    @Override // p000.InterfaceC0110Bg
    public void updateAssetView(AppLovinMAXNativeAdView appLovinMAXNativeAdView, double d, String str) {
        AppLovinMAXNativeAdViewManagerImpl.updateAssetView(appLovinMAXNativeAdView, (int) Math.round(d), str);
    }
}
