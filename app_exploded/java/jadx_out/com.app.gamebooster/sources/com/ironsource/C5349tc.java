package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.tc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5349tc extends AbstractC3610S0 {

    /* renamed from: a */
    private final InternalNativeAdListener f37921a;

    public C5349tc(InternalNativeAdListener internalNativeAdListener) {
        AbstractC10379bz0.m10865q(internalNativeAdListener, "mNativeAdListener");
        this.f37921a = internalNativeAdListener;
    }

    @Override // com.ironsource.AbstractC3610S0
    /* renamed from: a */
    public void mo19510a(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        AbstractC10379bz0.m10865q(adapterNativeAdData, "adapterNativeAdData");
        AbstractC10379bz0.m10865q(adapterNativeAdViewBinder, "nativeAdViewBinder");
        this.f37921a.onNativeAdLoaded(adInfo, adapterNativeAdData, adapterNativeAdViewBinder);
    }

    @Override // com.ironsource.AbstractC3610S0
    /* renamed from: d */
    public void mo19519d(AdInfo adInfo) {
        this.f37921a.onNativeAdImpression(adInfo);
    }

    @Override // com.ironsource.AbstractC3610S0
    /* renamed from: a */
    public void mo19512a(IronSourceError ironSourceError) {
        this.f37921a.onNativeAdLoadFailed(ironSourceError);
    }

    @Override // com.ironsource.AbstractC3610S0
    /* renamed from: a */
    public void mo19509a(C3336Cd c3336Cd, AdInfo adInfo) {
        AbstractC10379bz0.m10865q(c3336Cd, "placement");
        this.f37921a.onNativeAdClicked(adInfo);
    }
}
