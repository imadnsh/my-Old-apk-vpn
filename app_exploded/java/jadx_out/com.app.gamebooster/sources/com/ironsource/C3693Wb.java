package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Wb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3693Wb implements InterfaceC5030h6<C3675Vb> {

    /* renamed from: a */
    private final String f30137a;

    /* renamed from: b */
    private final InterfaceC3749Zd f30138b;

    /* renamed from: c */
    private final InterfaceC5123m1 f30139c;

    /* renamed from: d */
    private final boolean f30140d;

    public C3693Wb(String str, InterfaceC3749Zd interfaceC3749Zd, InterfaceC5123m1 interfaceC5123m1, boolean z) {
        AbstractC10379bz0.m10865q(str, "adm");
        AbstractC10379bz0.m10865q(interfaceC3749Zd, "providerName");
        AbstractC10379bz0.m10865q(interfaceC5123m1, "adapterConfigs");
        this.f30137a = str;
        this.f30138b = interfaceC3749Zd;
        this.f30139c = interfaceC5123m1;
        this.f30140d = z;
    }

    @Override // com.ironsource.InterfaceC5030h6
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3675Vb mo20081a() throws C3517Me, Exception {
        InterfaceC3422H9 mo17583a = this.f30139c.mo17583a(this.f30138b);
        new C3627T(this.f30137a, mo17583a, this.f30140d).mo19366a();
        if (mo17583a != null) {
            return new C3675Vb(mo17583a.mo20450f(), mo17583a.mo20449e(), mo17583a.mo20446b(), mo17583a.mo20448d(), false, 16, null);
        }
        return null;
    }
}
