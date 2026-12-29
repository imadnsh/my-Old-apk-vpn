package com.ironsource;

import com.ironsource.mediationsdk.C5164h;
import com.ironsource.mediationsdk.ISBannerSize;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.j3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5065j3 extends C3287A0 {

    /* renamed from: b */
    private final ISBannerSize f35299b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5065j3(C5005g0 c5005g0, ISBannerSize iSBannerSize) {
        super(c5005g0);
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        this.f35299b = iSBannerSize;
    }

    @Override // com.ironsource.C3287A0, com.ironsource.InterfaceC3307B2
    /* renamed from: a */
    public void mo17566a(C5164h c5164h) {
        AbstractC10379bz0.m10865q(c5164h, "auctionRequestParams");
        super.mo17566a(c5164h);
        c5164h.m22735a(this.f35299b);
    }
}
