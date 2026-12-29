package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.p6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5232p6 implements InterfaceC3333Ca {

    /* renamed from: a */
    private final RunnableC5222of f36990a;

    /* renamed from: b */
    private long f36991b;

    public C5232p6(InterfaceC3294A7 interfaceC3294A7, RunnableC5222of runnableC5222of) {
        AbstractC10379bz0.m10865q(interfaceC3294A7, "applicationLifecycleService");
        AbstractC10379bz0.m10865q(runnableC5222of, "task");
        this.f36990a = runnableC5222of;
        interfaceC3294A7.mo18182a(this);
        m23398f();
    }

    /* renamed from: e */
    private final long m23397e() {
        return System.currentTimeMillis() - this.f36991b;
    }

    /* renamed from: f */
    private final void m23398f() {
        this.f36991b = System.currentTimeMillis();
    }

    @Override // com.ironsource.InterfaceC3333Ca
    /* renamed from: a */
    public void mo17917a() {
        this.f36990a.m23350a(Long.valueOf(m23397e()));
        this.f36990a.run();
    }

    @Override // com.ironsource.InterfaceC3333Ca
    /* renamed from: b */
    public void mo17918b() {
        m23398f();
    }

    @Override // com.ironsource.InterfaceC3333Ca
    /* renamed from: c */
    public void mo17919c() {
    }

    @Override // com.ironsource.InterfaceC3333Ca
    /* renamed from: d */
    public void mo17920d() {
    }
}
