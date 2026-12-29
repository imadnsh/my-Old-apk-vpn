package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.ib */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5054ib implements InterfaceC5092kb {

    /* renamed from: a */
    private final C4997fb f35288a;

    /* renamed from: b */
    private final C4929c3 f35289b;

    public C5054ib(C4997fb c4997fb, C4929c3 c4929c3) {
        AbstractC10379bz0.m10865q(c4997fb, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c4929c3, "adUnit");
        this.f35288a = c4997fb;
        this.f35289b = c4929c3;
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: a */
    public void mo21824a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f35288a.m21722a("Ad unit is already loaded");
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: b */
    public void mo21825b() {
        this.f35288a.m21722a("Loading a loaded ad");
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: c */
    public void mo21827c() {
        this.f35289b.m24711a(true);
        this.f35288a.m21719a((C4929c3) null);
        C4997fb c4997fb = this.f35288a;
        c4997fb.m21720a(new C5035hb(c4997fb));
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: b */
    public void mo21826b(IronSourceError ironSourceError) {
        this.f35288a.m21722a("Ad unit is already loaded");
    }
}
