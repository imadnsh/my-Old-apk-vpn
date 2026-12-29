package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C9458Oy0;

/* renamed from: com.ironsource.L5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3490L5 implements InterfaceC3657Ub {

    /* renamed from: a */
    private final C9458Oy0 f28871a;

    /* renamed from: b */
    private final C3637T9 f28872b;

    /* renamed from: c */
    private final InterfaceC5450z1 f28873c;

    /* renamed from: d */
    private final IronSourceError f28874d;

    public C3490L5(C9458Oy0 c9458Oy0, C3637T9 c3637t9, InterfaceC5450z1 interfaceC5450z1, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c9458Oy0, "adRequest");
        AbstractC10379bz0.m10865q(c3637t9, "adLoadTaskListener");
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        this.f28871a = c9458Oy0;
        this.f28872b = c3637t9;
        this.f28873c = interfaceC5450z1;
        this.f28874d = ironSourceError;
    }

    /* renamed from: a */
    public final IronSourceError m18938a() {
        return this.f28874d;
    }

    @Override // com.ironsource.InterfaceC3657Ub
    public void start() {
        InterfaceC5450z1 interfaceC5450z1 = this.f28873c;
        C9458Oy0 c9458Oy0 = this.f28871a;
        C3418H5 c3418h5 = new C3418H5(interfaceC5450z1, c9458Oy0.f11286d, c9458Oy0.f11285c);
        c3418h5.m18524a();
        c3418h5.m18525a(this.f28874d);
        this.f28872b.mo19725a(this.f28874d);
    }
}
