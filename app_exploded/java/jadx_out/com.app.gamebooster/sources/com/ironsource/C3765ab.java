package com.ironsource;

import com.ironsource.AbstractC5397w3;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.ab */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3765ab implements InterfaceC4975eb {

    /* renamed from: a */
    private final C3674Va f30450a;

    /* renamed from: b */
    private final C4929c3 f30451b;

    public C3765ab(C3674Va c3674Va, C4929c3 c4929c3) {
        AbstractC10379bz0.m10865q(c3674Va, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        this.f30450a = c3674Va;
        this.f30451b = c4929c3;
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: a */
    public void mo19652a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f30450a.m19944a("Received load success while paused");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: b */
    public void mo20077b() {
        this.f30450a.m19944a("Loading a loaded ad");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: c */
    public void mo20078c() {
        this.f30451b.m24711a(true);
        C3674Va c3674Va = this.f30450a;
        c3674Va.m19941a((InterfaceC4975eb) new C3710Xa(c3674Va));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: d */
    public void mo20079d() {
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: f */
    public void mo20080f() {
        C3674Va.m19929a(this.f30450a, this.f30451b, (AbstractC5397w3) new AbstractC5397w3.a(AbstractC5397w3.b.c.f38124a), false, 4, (Object) null);
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: b */
    public void mo19654b(IronSourceError ironSourceError) {
        this.f30450a.m19944a("Received load failed while paused");
    }
}
