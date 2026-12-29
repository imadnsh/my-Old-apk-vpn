package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.hb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5035hb implements InterfaceC5092kb {

    /* renamed from: a */
    private final C4997fb f35182a;

    public C5035hb(C4997fb c4997fb) {
        AbstractC10379bz0.m10865q(c4997fb, C5126m4.f.f35843e);
        this.f35182a = c4997fb;
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: a */
    public void mo21824a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f35182a.m21722a("Received load success on a destroyed ad");
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: b */
    public void mo21825b() {
        this.f35182a.m21722a("Loading a destroyed ad");
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: c */
    public void mo21827c() {
        this.f35182a.m21722a("Destroying a destroyed ad");
    }

    @Override // com.ironsource.InterfaceC5092kb
    /* renamed from: b */
    public void mo21826b(IronSourceError ironSourceError) {
        this.f35182a.m21722a("Received load failed on a destroyed ad");
    }
}
