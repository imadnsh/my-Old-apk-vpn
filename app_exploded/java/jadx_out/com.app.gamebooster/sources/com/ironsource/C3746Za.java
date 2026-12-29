package com.ironsource;

import com.ironsource.AbstractC5397w3;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Za */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3746Za implements InterfaceC4975eb {

    /* renamed from: a */
    private final C3674Va f30338a;

    /* renamed from: b */
    private final C4929c3 f30339b;

    /* renamed from: c */
    private boolean f30340c;

    public C3746Za(C3674Va c3674Va, C4929c3 c4929c3, boolean z) {
        AbstractC10379bz0.m10865q(c3674Va, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        this.f30338a = c3674Va;
        this.f30339b = c4929c3;
        this.f30340c = z;
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: a */
    public void mo19652a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f30338a.m19936a(c3323c0, this.f30339b, (C4929c3) null, new AbstractC5397w3.a(AbstractC5397w3.b.C8647b.f38123a), this.f30340c, (Long) null);
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: b */
    public void mo20077b() {
        this.f30338a.m19944a("Loading an ad while loading");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: c */
    public void mo20078c() {
        this.f30339b.m24711a(true);
        C3674Va c3674Va = this.f30338a;
        c3674Va.m19941a((InterfaceC4975eb) new C3710Xa(c3674Va));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: d */
    public void mo20079d() {
        this.f30340c = true;
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: f */
    public void mo20080f() {
        this.f30340c = false;
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: b */
    public void mo19654b(IronSourceError ironSourceError) {
        this.f30338a.m19943a(ironSourceError, this.f30339b, (AbstractC5397w3) new AbstractC5397w3.a(AbstractC5397w3.b.a.f38122a), false, this.f30340c, (Long) null);
    }
}
