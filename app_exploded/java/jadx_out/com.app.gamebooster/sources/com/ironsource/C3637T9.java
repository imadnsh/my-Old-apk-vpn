package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C9188Jy0;
import p000.InterfaceC9404Ny0;
import p000.QI1;

/* renamed from: com.ironsource.T9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3637T9 implements InterfaceC3645U<C9188Jy0> {

    /* renamed from: a */
    private final InterfaceC5447yg f29910a;

    /* renamed from: b */
    private final InterfaceC9404Ny0 f29911b;

    public C3637T9(InterfaceC5447yg interfaceC5447yg, InterfaceC9404Ny0 interfaceC9404Ny0) {
        AbstractC10379bz0.m10865q(interfaceC5447yg, "threadManager");
        AbstractC10379bz0.m10865q(interfaceC9404Ny0, "publisherListener");
        this.f29910a = interfaceC5447yg;
        this.f29911b = interfaceC9404Ny0;
    }

    @Override // com.ironsource.InterfaceC3645U
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19726a(C9188Jy0 c9188Jy0) {
        AbstractC10379bz0.m10865q(c9188Jy0, "adObject");
        this.f29910a.mo21886a(new QI1(13, c9188Jy0, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19721a(C9188Jy0 c9188Jy0, C3637T9 c3637t9) {
        IronLog.CALLBACK.info("InterstitialAdLoaderListener.onInterstitialAdLoaded adInfo: " + c9188Jy0.f7536a.m19334b());
        c3637t9.f29911b.onInterstitialAdLoaded(c9188Jy0);
    }

    @Override // com.ironsource.InterfaceC3645U
    /* renamed from: a */
    public void mo19725a(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        this.f29910a.mo21886a(new QI1(14, ironSourceError, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19722a(IronSourceError ironSourceError, C3637T9 c3637t9) {
        IronLog.CALLBACK.info("InterstitialAdLoaderListener.onInterstitialAdLoadFailed error: " + ironSourceError);
        c3637t9.f29911b.onInterstitialAdLoadFailed(ironSourceError);
    }
}
