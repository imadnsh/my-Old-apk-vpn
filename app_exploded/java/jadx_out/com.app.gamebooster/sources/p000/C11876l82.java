package p000;

/* renamed from: l82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11876l82 implements B72 {

    /* renamed from: a */
    public final /* synthetic */ C12694q82 f51381a;

    /* renamed from: b */
    public final /* synthetic */ boolean f51382b;

    public C11876l82(C12694q82 c12694q82, boolean z) {
        this.f51381a = c12694q82;
        this.f51382b = z;
    }

    @Override // p000.B72
    /* renamed from: a */
    public final void mo447a(long j, C12732qP1 c12732qP1) {
    }

    @Override // p000.B72
    /* renamed from: b */
    public final void mo448b() {
        C10901f92 m29106d;
        boolean z = this.f51382b;
        EnumC11473ij0 enumC11473ij0 = z ? EnumC11473ij0.f47278b : EnumC11473ij0.f47279c;
        C12694q82 c12694q82 = this.f51381a;
        c12694q82.f55352r.setValue(enumC11473ij0);
        long m1179a = CP1.m1179a(c12694q82.m33489l(z));
        C10768eN0 c10768eN0 = c12694q82.f55338d;
        if (c10768eN0 == null || (m29106d = c10768eN0.m29106d()) == null) {
            return;
        }
        long m29312e = m29106d.m29312e(m1179a);
        c12694q82.f55349o = m29312e;
        c12694q82.f55353s.setValue(new C13089sd1(m29312e));
        c12694q82.f55351q = 0L;
        c12694q82.f55354t = -1;
        C10768eN0 c10768eN02 = c12694q82.f55338d;
        if (c10768eN02 != null) {
            c10768eN02.f44063q.setValue(Boolean.TRUE);
        }
        c12694q82.m33497t(false);
    }

    @Override // p000.B72
    /* renamed from: c */
    public final void mo449c() {
        C12694q82 c12694q82 = this.f51381a;
        c12694q82.f55352r.setValue(null);
        c12694q82.f55353s.setValue(null);
        c12694q82.m33497t(true);
    }

    @Override // p000.B72
    /* renamed from: d */
    public final void mo450d(long j) {
        C12694q82 c12694q82 = this.f51381a;
        long m34282g = C13089sd1.m34282g(c12694q82.f55351q, j);
        c12694q82.f55351q = m34282g;
        c12694q82.f55353s.setValue(new C13089sd1(C13089sd1.m34282g(c12694q82.f55349o, m34282g)));
        B82 m33491n = c12694q82.m33491n();
        C13089sd1 m33486i = c12694q82.m33486i();
        AbstractC10379bz0.m10862n(m33486i);
        C12694q82.m33480c(c12694q82, m33491n, m33486i.f57104a, false, this.f51382b, Z81.f19045n, true);
        c12694q82.m33497t(false);
    }

    @Override // p000.B72
    public final void onCancel() {
    }

    @Override // p000.B72
    public final void onStop() {
        C12694q82 c12694q82 = this.f51381a;
        c12694q82.f55352r.setValue(null);
        c12694q82.f55353s.setValue(null);
        c12694q82.m33497t(true);
    }
}
