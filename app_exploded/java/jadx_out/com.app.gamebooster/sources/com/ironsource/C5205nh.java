package com.ironsource;

import com.ironsource.AbstractC5086k5;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.nh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5205nh implements InterfaceC5243ph {

    /* renamed from: a */
    private final InterfaceC5060ih f36793a;

    /* renamed from: b */
    private int f36794b;

    public C5205nh(InterfaceC5060ih interfaceC5060ih) {
        AbstractC10379bz0.m10865q(interfaceC5060ih, "waterfallOperations");
        this.f36793a = interfaceC5060ih;
    }

    @Override // com.ironsource.InterfaceC5243ph
    /* renamed from: a */
    public void mo23080a(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, "it");
        this.f36794b++;
        this.f36793a.mo20307a(abstractC3286A);
    }

    @Override // com.ironsource.InterfaceC5243ph
    /* renamed from: b */
    public EnumC5000fe mo23081b() {
        return this.f36794b >= 2 ? EnumC5000fe.f35069d : !this.f36793a.mo20311a() ? EnumC5000fe.f35068c : EnumC5000fe.f35067b;
    }

    @Override // com.ironsource.InterfaceC5243ph
    /* renamed from: c */
    public AbstractC3286A mo23082c() {
        return this.f36793a.mo20306a(this.f36794b);
    }

    @Override // com.ironsource.InterfaceC5243ph
    /* renamed from: a */
    public void mo23079a() {
        this.f36793a.mo20310a(AbstractC5086k5.c.f35377b);
    }
}
