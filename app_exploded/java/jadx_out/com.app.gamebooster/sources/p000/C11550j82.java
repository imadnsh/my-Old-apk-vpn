package p000;

/* renamed from: j82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11550j82 implements B72 {

    /* renamed from: a */
    public final /* synthetic */ C12694q82 f49825a;

    public C11550j82(C12694q82 c12694q82) {
        this.f49825a = c12694q82;
    }

    @Override // p000.B72
    /* renamed from: a */
    public final void mo447a(long j, C12732qP1 c12732qP1) {
        C10901f92 m29106d;
        C12694q82 c12694q82 = this.f49825a;
        long m1179a = CP1.m1179a(c12694q82.m33489l(true));
        C10768eN0 c10768eN0 = c12694q82.f55338d;
        if (c10768eN0 == null || (m29106d = c10768eN0.m29106d()) == null) {
            return;
        }
        long m29312e = m29106d.m29312e(m1179a);
        c12694q82.f55349o = m29312e;
        c12694q82.f55353s.setValue(new C13089sd1(m29312e));
        c12694q82.f55351q = 0L;
        c12694q82.f55352r.setValue(EnumC11473ij0.f47277a);
        c12694q82.m33497t(false);
    }

    @Override // p000.B72
    /* renamed from: b */
    public final void mo448b() {
    }

    @Override // p000.B72
    /* renamed from: c */
    public final void mo449c() {
        C12694q82 c12694q82 = this.f49825a;
        c12694q82.f55352r.setValue(null);
        c12694q82.f55353s.setValue(null);
    }

    @Override // p000.B72
    /* renamed from: d */
    public final void mo450d(long j) {
        C10901f92 m29106d;
        InterfaceC13432uj0 interfaceC13432uj0;
        C12694q82 c12694q82 = this.f49825a;
        c12694q82.f55351q = C13089sd1.m34282g(c12694q82.f55351q, j);
        C10768eN0 c10768eN0 = c12694q82.f55338d;
        if (c10768eN0 == null || (m29106d = c10768eN0.m29106d()) == null) {
            return;
        }
        c12694q82.f55353s.setValue(new C13089sd1(C13089sd1.m34282g(c12694q82.f55349o, c12694q82.f55351q)));
        InterfaceC13578vd1 interfaceC13578vd1 = c12694q82.f55336b;
        C13089sd1 m33486i = c12694q82.m33486i();
        AbstractC10379bz0.m10862n(m33486i);
        int mo237A = interfaceC13578vd1.mo237A(m29106d.m29309b(m33486i.f57104a, true));
        long m10785g = AbstractC10369bv2.m10785g(mo237A, mo237A);
        if (C13512v92.m35087b(m10785g, c12694q82.m33491n().f883b)) {
            return;
        }
        C10768eN0 c10768eN02 = c12694q82.f55338d;
        if ((c10768eN02 == null || ((Boolean) c10768eN02.f44063q.getValue()).booleanValue()) && (interfaceC13432uj0 = c12694q82.f55345k) != null) {
            interfaceC13432uj0.mo6663a(9);
        }
        c12694q82.f55337c.invoke(C12694q82.m33481e(c12694q82.m33491n().f882a, m10785g));
        c12694q82.f55357w = new C13512v92(m10785g);
    }

    @Override // p000.B72
    public final void onCancel() {
    }

    @Override // p000.B72
    public final void onStop() {
        C12694q82 c12694q82 = this.f49825a;
        c12694q82.f55352r.setValue(null);
        c12694q82.f55353s.setValue(null);
    }
}
