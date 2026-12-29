package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.FA2;
import p000.KI1;
import p000.OI1;

/* renamed from: com.ironsource.ue */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5370ue implements InterfaceC3645U<KI1> {

    /* renamed from: a */
    private final InterfaceC5447yg f38005a;

    /* renamed from: b */
    private final OI1 f38006b;

    public C5370ue(InterfaceC5447yg interfaceC5447yg, OI1 oi1) {
        AbstractC10379bz0.m10865q(interfaceC5447yg, "threadManager");
        AbstractC10379bz0.m10865q(oi1, "publisherListener");
        this.f38005a = interfaceC5447yg;
        this.f38006b = oi1;
    }

    @Override // com.ironsource.InterfaceC3645U
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19726a(KI1 ki1) {
        AbstractC10379bz0.m10865q(ki1, "adObject");
        this.f38005a.mo21886a(new FA2(19, ki1, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24412a(KI1 ki1, C5370ue c5370ue) {
        IronLog.CALLBACK.info("RewardedAdLoaderListener.onRewardedAdLoaded adInfo: " + ki1.f7844a.m23486b());
        c5370ue.f38006b.onRewardedAdLoaded(ki1);
    }

    @Override // com.ironsource.InterfaceC3645U
    /* renamed from: a */
    public void mo19725a(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        IronLog.CALLBACK.info("RewardedAdLoaderListener.onRewardedAdLoadFailed error: " + ironSourceError);
        this.f38005a.mo21886a(new FA2(18, this, ironSourceError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24413a(C5370ue c5370ue, IronSourceError ironSourceError) {
        c5370ue.f38006b.onRewardedAdLoadFailed(ironSourceError);
    }
}
