package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.pe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5240pe implements InterfaceC3422H9 {

    /* renamed from: a */
    private final C5082k1 f37022a;

    /* renamed from: b */
    private final C5445ye f37023b;

    public C5240pe(C5082k1 c5082k1, C5445ye c5445ye) {
        AbstractC10379bz0.m10865q(c5082k1, "adapterConfig");
        AbstractC10379bz0.m10865q(c5445ye, "adFormatConfigurations");
        this.f37022a = c5082k1;
        this.f37023b = c5445ye;
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: a */
    public boolean mo20445a() {
        return true;
    }

    @Override // com.ironsource.InterfaceC5355u
    /* renamed from: b */
    public long mo20446b() {
        return this.f37023b.m24853i();
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: c */
    public String mo20447c() {
        String m22143f = this.f37022a.m22143f();
        AbstractC10379bz0.m10864p(m22143f, "getProviderName(...)");
        return m22143f;
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: d */
    public boolean mo20448d() {
        return !this.f37022a.m22147j();
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: e */
    public String mo20449e() {
        String m22138a = this.f37022a.m22138a();
        AbstractC10379bz0.m10864p(m22138a, "getAdSourceNameForEvents(...)");
        return m22138a;
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: f */
    public EnumC3458J9 mo20450f() {
        return EnumC3458J9.f28763b.m18707a(this.f37022a.m22141d());
    }
}
