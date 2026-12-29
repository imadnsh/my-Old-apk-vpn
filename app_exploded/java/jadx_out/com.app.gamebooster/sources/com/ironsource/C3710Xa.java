package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Xa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3710Xa implements InterfaceC4975eb {

    /* renamed from: a */
    private final C3674Va f30190a;

    public C3710Xa(C3674Va c3674Va) {
        AbstractC10379bz0.m10865q(c3674Va, C5126m4.f.f35843e);
        this.f30190a = c3674Va;
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: a */
    public void mo19652a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f30190a.m19944a("Received load success on a destroyed ad");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: b */
    public void mo20077b() {
        this.f30190a.m19944a("Loading a destroyed ad");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: c */
    public void mo20078c() {
        this.f30190a.m19944a("Destroying a destroyed ad");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: d */
    public void mo20079d() {
        this.f30190a.m19944a("Pausing auto refresh on a destroyed ad");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: f */
    public void mo20080f() {
        this.f30190a.m19944a("Resuming auto refresh on a destroyed ad");
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: b */
    public void mo19654b(IronSourceError ironSourceError) {
        this.f30190a.m19944a("Received load failed on a destroyed ad");
    }
}
