package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.banner.BannerAdView;
import p000.AbstractC10379bz0;
import p000.FA2;
import p000.InterfaceC1640Yl;

/* renamed from: com.ironsource.t3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5340t3 implements InterfaceC3645U<BannerAdView> {

    /* renamed from: a */
    private final InterfaceC5447yg f37870a;

    /* renamed from: b */
    private final InterfaceC1640Yl f37871b;

    public C5340t3(InterfaceC5447yg interfaceC5447yg, InterfaceC1640Yl interfaceC1640Yl) {
        AbstractC10379bz0.m10865q(interfaceC5447yg, "threadManager");
        AbstractC10379bz0.m10865q(interfaceC1640Yl, "publisherListener");
        this.f37870a = interfaceC5447yg;
        this.f37871b = interfaceC1640Yl;
    }

    @Override // com.ironsource.InterfaceC3645U
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19726a(BannerAdView bannerAdView) {
        AbstractC10379bz0.m10865q(bannerAdView, "adObject");
        this.f37870a.mo21886a(new FA2(16, bannerAdView, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24231a(BannerAdView bannerAdView, C5340t3 c5340t3) {
        IronLog.CALLBACK.info("BannerAdLoaderListener.onBannerAdLoaded adInfo: " + bannerAdView.getAdInfo());
        c5340t3.f37871b.onBannerAdLoaded(bannerAdView);
    }

    @Override // com.ironsource.InterfaceC3645U
    /* renamed from: a */
    public void mo19725a(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        this.f37870a.mo21886a(new FA2(15, ironSourceError, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24230a(IronSourceError ironSourceError, C5340t3 c5340t3) {
        IronLog.CALLBACK.info("BannerAdLoaderListener.onBannerAdLoadFailed error: " + ironSourceError);
        c5340t3.f37871b.onBannerAdLoadFailed(ironSourceError);
    }
}
