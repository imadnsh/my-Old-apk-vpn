package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;
import p000.Ti2;

@InterfaceC3460Jb
/* renamed from: com.ironsource.fb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4997fb implements InterfaceC3602Ra {

    /* renamed from: a */
    private final C5413x0 f35050a;

    /* renamed from: b */
    private final C5191n3 f35051b;

    /* renamed from: c */
    private final InterfaceC4967e3 f35052c;

    /* renamed from: d */
    private InterfaceC3620Sa f35053d;

    /* renamed from: e */
    private InterfaceC5092kb f35054e;

    /* renamed from: f */
    private C4929c3 f35055f;

    /* renamed from: g */
    private final InterfaceC3628T0 f35056g;

    /* renamed from: h */
    private final InterfaceC3413H0 f35057h;

    /* renamed from: i */
    private final InterfaceC4989f3 f35058i;

    /* renamed from: com.ironsource.fb$a */
    public static final class a implements InterfaceC4989f3 {
        public a() {
        }

        /* renamed from: a */
        public void m21732a() {
            InterfaceC3620Sa m21731m = C4997fb.this.m21731m();
            if (m21731m != null) {
                m21731m.onAdLeftApplication();
            }
        }

        /* renamed from: b */
        public void m21733b() {
            InterfaceC3620Sa m21731m = C4997fb.this.m21731m();
            if (m21731m != null) {
                m21731m.mo19397k();
            }
        }

        /* renamed from: c */
        public void m21734c() {
            InterfaceC3620Sa m21731m = C4997fb.this.m21731m();
            if (m21731m != null) {
                m21731m.mo19395i();
            }
        }

        @Override // com.ironsource.InterfaceC3592R0
        /* renamed from: e */
        public void mo19316e() {
            InterfaceC3620Sa m21731m = C4997fb.this.m21731m();
            if (m21731m != null) {
                m21731m.onAdClicked();
            }
        }

        @Override // com.ironsource.InterfaceC4989f3
        /* renamed from: g */
        public /* bridge */ /* synthetic */ Ti2 mo19393g() {
            m21732a();
            return Ti2.f14964a;
        }

        @Override // com.ironsource.InterfaceC4989f3
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Ti2 mo19394h() {
            m21734c();
            return Ti2.f14964a;
        }

        @Override // com.ironsource.InterfaceC4989f3
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Ti2 mo19396j() {
            m21733b();
            return Ti2.f14964a;
        }
    }

    /* renamed from: com.ironsource.fb$b */
    public static final class b implements InterfaceC3628T0 {
        public b() {
        }

        @Override // com.ironsource.InterfaceC3628T0
        /* renamed from: a */
        public void mo19652a(C3323C0 c3323c0) {
            AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
            C4997fb.this.m21730l().mo21824a(c3323c0);
        }

        @Override // com.ironsource.InterfaceC3628T0
        /* renamed from: b */
        public void mo19654b(IronSourceError ironSourceError) {
            C4997fb.this.m21730l().mo21826b(ironSourceError);
        }
    }

    /* renamed from: com.ironsource.fb$c */
    public static final class c implements InterfaceC3413H0 {
        public c() {
        }

        @Override // com.ironsource.InterfaceC3413H0
        /* renamed from: a */
        public void mo18500a(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            InterfaceC3620Sa m21731m = C4997fb.this.m21731m();
            if (m21731m != null) {
                m21731m.onAdDisplayed(c12400oN0);
            }
        }

        @Override // com.ironsource.InterfaceC3413H0
        /* renamed from: c */
        public void mo18501c(IronSourceError ironSourceError) {
            InterfaceC3620Sa m21731m = C4997fb.this.m21731m();
            if (m21731m != null) {
                m21731m.mo19391e(ironSourceError);
            }
        }
    }

    public C4997fb(C5413x0 c5413x0, C5191n3 c5191n3, InterfaceC4967e3 interfaceC4967e3) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5191n3, "bannerContainer");
        AbstractC10379bz0.m10865q(interfaceC4967e3, "bannerAdUnitFactory");
        this.f35050a = c5413x0;
        this.f35051b = c5191n3;
        this.f35052c = interfaceC4967e3;
        this.f35054e = new C5016gb(this);
        this.f35056g = new b();
        this.f35057h = new c();
        this.f35058i = new a();
    }

    /* renamed from: a */
    public final C5413x0 m21717a() {
        return this.f35050a;
    }

    /* renamed from: b */
    public final void m21723b(InterfaceC3620Sa interfaceC3620Sa) {
        this.f35053d = interfaceC3620Sa;
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: c */
    public void mo19490c() {
        this.f35054e.mo21827c();
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: d */
    public void mo19491d() {
    }

    /* renamed from: e */
    public final InterfaceC4989f3 m21724e() {
        return this.f35058i;
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: f */
    public void mo19492f() {
    }

    /* renamed from: g */
    public final InterfaceC3628T0 m21725g() {
        return this.f35056g;
    }

    /* renamed from: h */
    public final InterfaceC3413H0 m21726h() {
        return this.f35057h;
    }

    /* renamed from: i */
    public final InterfaceC4967e3 m21727i() {
        return this.f35052c;
    }

    /* renamed from: j */
    public final C5191n3 m21728j() {
        return this.f35051b;
    }

    /* renamed from: k */
    public final C4929c3 m21729k() {
        return this.f35055f;
    }

    /* renamed from: l */
    public final InterfaceC5092kb m21730l() {
        return this.f35054e;
    }

    /* renamed from: m */
    public final InterfaceC3620Sa m21731m() {
        return this.f35053d;
    }

    /* renamed from: a */
    public final void m21720a(InterfaceC5092kb interfaceC5092kb) {
        AbstractC10379bz0.m10865q(interfaceC5092kb, "<set-?>");
        this.f35054e = interfaceC5092kb;
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: b */
    public void mo19489b() {
        this.f35054e.mo21825b();
    }

    /* renamed from: a */
    public final void m21719a(C4929c3 c4929c3) {
        this.f35055f = c4929c3;
    }

    /* renamed from: a */
    public final void m21722a(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f35050a.m24638f().m19313h().m18476f("Banner Single Ad Unit Strategy - ".concat(str));
    }

    /* renamed from: a */
    public final void m21718a(C3323C0 c3323c0, C4929c3 c4929c3) {
        InterfaceC3620Sa interfaceC3620Sa;
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        AbstractC10379bz0.m10865q(c4929c3, "adUnit");
        c4929c3.m21289a(this.f35051b.getViewBinder(), this.f35057h);
        C12400oN0 m17872c = c3323c0.m17872c();
        if (m17872c == null || (interfaceC3620Sa = this.f35053d) == null) {
            return;
        }
        interfaceC3620Sa.onAdLoaded(m17872c);
    }

    /* renamed from: a */
    public final void m21721a(IronSourceError ironSourceError) {
        InterfaceC3620Sa interfaceC3620Sa = this.f35053d;
        if (interfaceC3620Sa != null) {
            interfaceC3620Sa.mo19387a(ironSourceError);
        }
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: a */
    public void mo19488a(InterfaceC3620Sa interfaceC3620Sa) {
        AbstractC10379bz0.m10865q(interfaceC3620Sa, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35053d = interfaceC3620Sa;
    }
}
