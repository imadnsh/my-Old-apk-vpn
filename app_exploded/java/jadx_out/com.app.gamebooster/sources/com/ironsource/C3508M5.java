package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.PI1;

/* renamed from: com.ironsource.M5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3508M5 implements InterfaceC3657Ub {

    /* renamed from: a */
    private final PI1 f28969a;

    /* renamed from: b */
    private final C5370ue f28970b;

    /* renamed from: c */
    private final InterfaceC5450z1 f28971c;

    /* renamed from: d */
    private final IronSourceError f28972d;

    public C3508M5(PI1 pi1, C5370ue c5370ue, InterfaceC5450z1 interfaceC5450z1, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(pi1, "adRequest");
        AbstractC10379bz0.m10865q(c5370ue, "adLoadTaskListener");
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        this.f28969a = pi1;
        this.f28970b = c5370ue;
        this.f28971c = interfaceC5450z1;
        this.f28972d = ironSourceError;
    }

    /* renamed from: a */
    public final IronSourceError m19022a() {
        return this.f28972d;
    }

    @Override // com.ironsource.InterfaceC3657Ub
    public void start() {
        InterfaceC5450z1 interfaceC5450z1 = this.f28971c;
        PI1 pi1 = this.f28969a;
        C3418H5 c3418h5 = new C3418H5(interfaceC5450z1, pi1.f11471d, pi1.f11470c);
        c3418h5.m18524a();
        c3418h5.m18525a(this.f28972d);
        this.f28970b.mo19725a(this.f28972d);
    }
}
