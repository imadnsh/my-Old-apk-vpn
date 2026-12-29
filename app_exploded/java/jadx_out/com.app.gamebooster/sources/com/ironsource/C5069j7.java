package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.j7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5069j7 implements InterfaceC5088k7 {

    /* renamed from: a */
    private final long f35329a;

    /* renamed from: b */
    private final EnumC5195n7 f35330b;

    public C5069j7(long j, EnumC5195n7 enumC5195n7) {
        AbstractC10379bz0.m10865q(enumC5195n7, "recoveryStrategy");
        this.f35329a = j;
        this.f35330b = enumC5195n7;
    }

    @Override // com.ironsource.InterfaceC5088k7
    /* renamed from: a */
    public long mo22096a() {
        return this.f35329a;
    }

    @Override // com.ironsource.InterfaceC5088k7
    /* renamed from: b */
    public EnumC5195n7 mo22097b() {
        return this.f35330b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5069j7(C5129m7 c5129m7) {
        this(c5129m7.mo22017a(), c5129m7.mo22018c());
        AbstractC10379bz0.m10865q(c5129m7, "feature");
    }
}
