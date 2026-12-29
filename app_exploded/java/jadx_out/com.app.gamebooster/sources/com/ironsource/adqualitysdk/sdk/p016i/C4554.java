package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵒ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4554 implements InterfaceC4151 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4456 f33433;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4750 f33434;

    /* renamed from: ﾒ */
    public final /* synthetic */ AbstractC4347 f33435;

    public C4554(C4456 c4456, AbstractC4347 abstractC4347, InterfaceC4750 interfaceC4750) {
        this.f33433 = c4456;
        this.f33435 = abstractC4347;
        this.f33434 = interfaceC4750;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4151
    /* renamed from: ﾒ */
    public final void mo20686() {
        C4535 c4535 = this.f33433.f32869.f32858.f33489;
        synchronized (c4535) {
            c4535.f33282.remove(this);
        }
        this.f33433.f32869.m20807(this.f33435, this.f33434);
    }
}
