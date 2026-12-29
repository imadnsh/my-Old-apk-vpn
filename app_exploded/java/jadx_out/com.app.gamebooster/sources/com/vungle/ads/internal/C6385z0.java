package com.vungle.ads.internal;

import com.vungle.ads.BaseFullscreenAd$play$2;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.presenter.AbstractC6208c;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.z0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6385z0 extends AbstractC6208c {

    /* renamed from: b */
    public final /* synthetic */ AbstractC5848a1 f42817b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6385z0(BaseFullscreenAd$play$2 baseFullscreenAd$play$2, AbstractC5848a1 abstractC5848a1) {
        super(baseFullscreenAd$play$2);
        this.f42817b = abstractC5848a1;
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdEnd(String str) {
        this.f42817b.m28392a(EnumC5949h.f41822f);
        this.f42400a.onAdEnd(str);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdImpression(String str) {
        this.f42817b.m28392a(EnumC5949h.f41821e);
        this.f42400a.onAdImpression(str);
    }

    @Override // com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onAdStart(String str) {
        this.f42817b.m28392a(EnumC5949h.f41820d);
        this.f42817b.f42623l.mo28076d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AbstractC5848a1 abstractC5848a1 = this.f42817b;
        C6256s1 c6256s1 = abstractC5848a1.f42623l;
        analyticsClient.m27573a(c6256s1, abstractC5848a1.f42624m, c6256s1.f41827b);
        this.f42400a.onAdStart(str);
    }

    @Override // com.vungle.ads.internal.presenter.AbstractC6208c, com.vungle.ads.internal.presenter.InterfaceC6206b
    public final void onFailure(VungleError vungleError) {
        AbstractC10379bz0.m10865q(vungleError, "error");
        this.f42817b.m28392a(EnumC5949h.f41823g);
        super.onFailure(vungleError);
    }
}
