package com.ironsource;

import com.ironsource.C5376v1;
import com.ironsource.InterfaceC5284s1;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.J5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3454J5 implements InterfaceC3657Ub {

    /* renamed from: a */
    private final IronSourceError f28760a;

    /* renamed from: b */
    private final C5340t3 f28761b;

    /* renamed from: c */
    private final InterfaceC5450z1 f28762c;

    public C3454J5(IronSourceError ironSourceError, C5340t3 c5340t3, InterfaceC5450z1 interfaceC5450z1) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        AbstractC10379bz0.m10865q(c5340t3, "adLoadTaskListener");
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        this.f28760a = ironSourceError;
        this.f28761b = c5340t3;
        this.f28762c = interfaceC5450z1;
    }

    /* renamed from: a */
    public final IronSourceError m18693a() {
        return this.f28760a;
    }

    @Override // com.ironsource.InterfaceC3657Ub
    public void start() {
        InterfaceC5284s1.c.a aVar = InterfaceC5284s1.c.f37209a;
        aVar.m23630a().mo23605a(this.f28762c);
        aVar.m23631a(new C5376v1.j(this.f28760a.getErrorCode()), new C5376v1.k(this.f28760a.getErrorMessage()), new C5376v1.f(0L)).mo23605a(this.f28762c);
        this.f28761b.mo19725a(this.f28760a);
    }
}
