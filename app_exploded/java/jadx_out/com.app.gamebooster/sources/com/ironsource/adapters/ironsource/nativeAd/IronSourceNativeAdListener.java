package com.ironsource.adapters.ironsource.nativeAd;

import com.ironsource.C3636T8;
import com.ironsource.InterfaceC3672V8;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IronSourceNativeAdListener implements InterfaceC3672V8.a {
    private final IronSourceNativeAdViewBinder binder;
    private final NativeAdSmashListener smashListener;

    public IronSourceNativeAdListener(IronSourceNativeAdViewBinder ironSourceNativeAdViewBinder, NativeAdSmashListener nativeAdSmashListener) {
        AbstractC10379bz0.m10865q(ironSourceNativeAdViewBinder, "binder");
        AbstractC10379bz0.m10865q(nativeAdSmashListener, "smashListener");
        this.binder = ironSourceNativeAdViewBinder;
        this.smashListener = nativeAdSmashListener;
    }

    @Override // com.ironsource.InterfaceC3672V8.a
    public void onNativeAdClicked() {
        this.smashListener.onNativeAdClicked();
    }

    @Override // com.ironsource.InterfaceC3672V8.a
    public void onNativeAdLoadFailed(String str) {
        AbstractC10379bz0.m10865q(str, "reason");
        this.smashListener.onNativeAdLoadFailed(new IronSourceError(510, "Load failed - ".concat(str)));
    }

    @Override // com.ironsource.InterfaceC3672V8.a
    public void onNativeAdLoadSuccess(C3636T8 c3636t8) {
        AbstractC10379bz0.m10865q(c3636t8, "adData");
        this.smashListener.onNativeAdLoaded(new IronSourceNativeAdData(c3636t8), this.binder);
    }

    @Override // com.ironsource.InterfaceC3672V8.a
    public void onNativeAdShown() {
        this.smashListener.onNativeAdShown();
    }
}
