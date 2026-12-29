package com.ironsource;

import com.ironsource.C5376v1;
import com.ironsource.InterfaceC5284s1;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.H5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3418H5 {

    /* renamed from: a */
    private final InterfaceC5450z1 f28580a;

    public C3418H5(InterfaceC5450z1 interfaceC5450z1, String str, InterfaceC3749Zd interfaceC3749Zd) {
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(str, "adRequestAdId");
        AbstractC10379bz0.m10865q(interfaceC3749Zd, "adRequestProviderName");
        this.f28580a = interfaceC5450z1;
        interfaceC5450z1.mo23530a(new C5376v1.s(interfaceC3749Zd.value()), new C5376v1.b(str));
    }

    /* renamed from: a */
    public final void m18524a() {
        InterfaceC5284s1.c.f37209a.m23630a().mo23605a(this.f28580a);
    }

    /* renamed from: a */
    public final void m18525a(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        InterfaceC5284s1.c.f37209a.m23631a(new C5376v1.j(ironSourceError.getErrorCode()), new C5376v1.k(ironSourceError.getErrorMessage()), new C5376v1.f(0L)).mo23605a(this.f28580a);
    }
}
