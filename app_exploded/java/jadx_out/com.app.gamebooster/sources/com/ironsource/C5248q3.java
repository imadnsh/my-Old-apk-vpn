package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.q3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5248q3 implements InterfaceC3422H9 {

    /* renamed from: a */
    private final C5082k1 f37063a;

    /* renamed from: b */
    private final C5103l3 f37064b;

    public C5248q3(C5082k1 c5082k1, C5103l3 c5103l3) {
        AbstractC10379bz0.m10865q(c5082k1, "adapterConfig");
        AbstractC10379bz0.m10865q(c5103l3, "adFormatConfigurations");
        this.f37063a = c5082k1;
        this.f37064b = c5103l3;
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: a */
    public boolean mo20445a() {
        return true;
    }

    @Override // com.ironsource.InterfaceC5355u
    /* renamed from: b */
    public long mo20446b() {
        return this.f37064b.m22227b();
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: c */
    public String mo20447c() {
        String m22143f = this.f37063a.m22143f();
        AbstractC10379bz0.m10864p(m22143f, "getProviderName(...)");
        return m22143f;
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: d */
    public boolean mo20448d() {
        return !this.f37063a.m22147j();
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: e */
    public String mo20449e() {
        String m22138a = this.f37063a.m22138a();
        AbstractC10379bz0.m10864p(m22138a, "getAdSourceNameForEvents(...)");
        return m22138a;
    }

    @Override // com.ironsource.InterfaceC5101l1
    /* renamed from: f */
    public EnumC3458J9 mo20450f() {
        return EnumC3458J9.f28763b.m18707a(this.f37063a.m22141d());
    }
}
