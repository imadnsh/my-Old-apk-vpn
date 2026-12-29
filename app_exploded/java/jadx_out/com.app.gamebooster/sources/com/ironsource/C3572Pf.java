package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Pf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3572Pf extends AbstractC5079jh {

    /* renamed from: d */
    private final InterfaceC5277rd f29597d;

    /* renamed from: e */
    private final C4962dh f29598e;

    /* renamed from: f */
    private final AbstractC3394G f29599f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3572Pf(C4908b1 c4908b1, InterfaceC5277rd interfaceC5277rd, C4962dh c4962dh, AbstractC3394G abstractC3394G) {
        super(c4908b1, interfaceC5277rd);
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(interfaceC5277rd, "outcomeReporter");
        AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
        AbstractC10379bz0.m10865q(abstractC3394G, "adInstanceLoadStrategy");
        this.f29597d = interfaceC5277rd;
        this.f29598e = c4962dh;
        this.f29599f = abstractC3394G;
    }

    @Override // com.ironsource.AbstractC5079jh
    /* renamed from: a */
    public void mo19363a(AbstractC3286A abstractC3286A) {
        AbstractC3286A m18403a;
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        if (this.f29599f.m18389a(abstractC3286A)) {
            this.f29597d.mo23585a(this.f29598e.m21551b(), abstractC3286A);
        } else {
            if (!this.f29599f.m18388a() || (m18403a = this.f29599f.m18391c().m18403a()) == null) {
                return;
            }
            this.f29597d.mo23585a(this.f29598e.m21551b(), m18403a);
        }
    }

    @Override // com.ironsource.AbstractC5079jh
    /* renamed from: b */
    public void mo19364b(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
    }

    @Override // com.ironsource.AbstractC5079jh
    /* renamed from: c */
    public void mo19365c(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, "instanceToShow");
        this.f29597d.mo23585a(this.f29598e.m21551b(), abstractC3286A);
    }

    @Override // com.ironsource.AbstractC5079jh
    /* renamed from: a */
    public void mo19362a() {
        AbstractC3286A m18403a = this.f29599f.m18391c().m18403a();
        if (m18403a != null) {
            this.f29597d.mo23585a(this.f29598e.m21551b(), m18403a);
        }
    }
}
