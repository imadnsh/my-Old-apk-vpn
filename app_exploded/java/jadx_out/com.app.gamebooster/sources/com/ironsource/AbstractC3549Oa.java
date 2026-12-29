package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Oa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC3549Oa {

    /* renamed from: a */
    private final C5413x0 f29512a;

    /* renamed from: b */
    private String f29513b;

    /* renamed from: c */
    private boolean f29514c;

    public AbstractC3549Oa(C5413x0 c5413x0) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        this.f29512a = c5413x0;
        this.f29513b = "";
    }

    /* renamed from: a */
    public final C5413x0 m19239a() {
        return this.f29512a;
    }

    /* renamed from: b */
    public final String m19244b() {
        return this.f29513b;
    }

    /* renamed from: c */
    public final boolean m19246c() {
        return this.f29514c;
    }

    @InterfaceC3460Jb
    /* renamed from: d */
    public abstract boolean mo19247d();

    /* renamed from: a */
    public final void m19242a(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f29513b = str;
    }

    /* renamed from: b */
    public final void m19245b(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "callback");
        this.f29512a.m18883b(runnable);
    }

    /* renamed from: a */
    public final void m19243a(boolean z) {
        this.f29514c = z;
    }

    /* renamed from: a */
    public final void m19241a(@InterfaceC3460Jb Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        this.f29512a.m18872a(runnable);
    }

    /* renamed from: a */
    public final void m19240a(C5005g0 c5005g0) {
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        this.f29512a.m24638f().m19305a(new C3467K0(this.f29512a, c5005g0, null, 4, null));
    }
}
