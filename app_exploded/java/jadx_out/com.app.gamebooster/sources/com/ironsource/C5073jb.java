package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.jb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5073jb implements InterfaceC5092kb {

    /* renamed from: a */
    private final C4997fb f35336a;

    /* renamed from: b */
    private final C4929c3 f35337b;

    public C5073jb(C4997fb c4997fb, C4929c3 c4929c3) {
        AbstractC10379bz0.m10865q(c4997fb, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c4929c3, "adUnit");
        this.f35336a = c4997fb;
        this.f35337b = c4929c3;
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: a */
    public void mo21824a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f35336a.m21718a(c3323c0, this.f35337b);
        C4997fb c4997fb = this.f35336a;
        c4997fb.m21720a(new C5054ib(c4997fb, this.f35337b));
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: b */
    public void mo21825b() {
        this.f35336a.m21722a("Loading an ad while loading");
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: c */
    public void mo21827c() {
        this.f35337b.m24711a(true);
        this.f35336a.m21719a((C4929c3) null);
        C4997fb c4997fb = this.f35336a;
        c4997fb.m21720a(new C5035hb(c4997fb));
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: b */
    public void mo21826b(IronSourceError ironSourceError) {
        this.f35336a.m21721a(ironSourceError);
        this.f35337b.m24711a(false);
        this.f35336a.m21719a((C4929c3) null);
        C4997fb c4997fb = this.f35336a;
        c4997fb.m21720a(new C5035hb(c4997fb));
    }
}
