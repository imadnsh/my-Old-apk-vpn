package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.gb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5016gb implements InterfaceC5092kb {

    /* renamed from: a */
    private final C4997fb f35112a;

    public C5016gb(C4997fb c4997fb) {
        AbstractC10379bz0.m10865q(c4997fb, C5126m4.f.f35843e);
        this.f35112a = c4997fb;
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: a */
    public void mo21824a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f35112a.m21722a("Received load success before load called");
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: b */
    public void mo21825b() {
        C4929c3 mo7957a = this.f35112a.m21727i().mo7957a(true);
        this.f35112a.m21719a(mo7957a);
        C4997fb c4997fb = this.f35112a;
        c4997fb.m21720a(new C5073jb(c4997fb, mo7957a));
        mo7957a.m24710a(this.f35112a.m21725g());
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: c */
    public void mo21827c() {
        C4929c3 m21729k = this.f35112a.m21729k();
        if (m21729k != null) {
            m21729k.m24711a(false);
        }
        this.f35112a.m21719a((C4929c3) null);
        C4997fb c4997fb = this.f35112a;
        c4997fb.m21720a(new C5035hb(c4997fb));
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: b */
    public void mo21826b(IronSourceError ironSourceError) {
        this.f35112a.m21722a("Received load failed before load called");
    }
}
