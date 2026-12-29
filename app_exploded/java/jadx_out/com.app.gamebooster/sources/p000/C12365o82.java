package p000;

/* renamed from: o82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12365o82 implements B72 {

    /* renamed from: b */
    public C13512v92 f53779b;

    /* renamed from: d */
    public final /* synthetic */ C12694q82 f53781d;

    /* renamed from: a */
    public boolean f53778a = true;

    /* renamed from: c */
    public C12732qP1 f53780c = Z81.f19042k;

    public C12365o82(C12694q82 c12694q82) {
        this.f53781d = c12694q82;
    }

    @Override // p000.B72
    /* renamed from: a */
    public final void mo447a(long j, C12732qP1 c12732qP1) {
        long j2;
        C10901f92 m29106d;
        C10901f92 m29106d2;
        C12694q82 c12694q82 = this.f53781d;
        C9433Ol1 c9433Ol1 = c12694q82.f55352r;
        if (c12694q82.m33488k() && ((EnumC11473ij0) c9433Ol1.getValue()) == null) {
            c9433Ol1.setValue(EnumC11473ij0.f47279c);
            c12694q82.f55354t = -1;
            this.f53778a = true;
            this.f53780c = c12732qP1;
            c12694q82.m33492o();
            C10768eN0 c10768eN0 = c12694q82.f55338d;
            if (c10768eN0 == null || (m29106d2 = c10768eN0.m29106d()) == null || !m29106d2.m29310c(j)) {
                j2 = j;
                C10768eN0 c10768eN02 = c12694q82.f55338d;
                if (c10768eN02 != null && (m29106d = c10768eN02.m29106d()) != null) {
                    int mo237A = c12694q82.f55336b.mo237A(m29106d.m29309b(j2, true));
                    B82 m33481e = C12694q82.m33481e(c12694q82.m33491n().f882a, AbstractC10369bv2.m10785g(mo237A, mo237A));
                    c12694q82.m33485h(false);
                    InterfaceC13432uj0 interfaceC13432uj0 = c12694q82.f55345k;
                    if (interfaceC13432uj0 != null) {
                        interfaceC13432uj0.mo6663a(9);
                    }
                    c12694q82.f55337c.invoke(m33481e);
                    c12694q82.f55357w = new C13512v92(m33481e.f883b);
                }
                this.f53778a = false;
            } else {
                if (c12694q82.m33491n().f882a.f59823b.length() == 0) {
                    return;
                }
                c12694q82.m33485h(false);
                long m33480c = C12694q82.m33480c(c12694q82, B82.m452a(c12694q82.m33491n(), null, C13512v92.f58875b, 5), j, true, false, this.f53780c, true);
                j2 = j;
                c12694q82.f55350p = new C13512v92(m33480c);
                this.f53779b = new C13512v92(m33480c);
            }
            c12694q82.m33494q(EnumC12453oj0.f54236a);
            c12694q82.f55349o = j2;
            c12694q82.f55353s.setValue(new C13089sd1(j2));
            c12694q82.f55351q = 0L;
        }
    }

    @Override // p000.B72
    /* renamed from: b */
    public final void mo448b() {
    }

    @Override // p000.B72
    /* renamed from: c */
    public final void mo449c() {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8  */
    @Override // p000.B72
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo450d(long r9) {
        /*
            r8 = this;
            q82 r0 = r8.f53781d
            boolean r1 = r0.m33488k()
            if (r1 == 0) goto Ldd
            B82 r1 = r0.m33491n()
            wd r1 = r1.f882a
            java.lang.String r1 = r1.f59823b
            int r1 = r1.length()
            if (r1 != 0) goto L18
            goto Ldd
        L18:
            long r1 = r0.f55351q
            long r9 = p000.C13089sd1.m34282g(r1, r9)
            r0.f55351q = r9
            eN0 r9 = r0.f55338d
            r10 = 0
            if (r9 == 0) goto Lda
            f92 r9 = r9.m29106d()
            if (r9 == 0) goto Lda
            long r1 = r0.f55349o
            long r3 = r0.f55351q
            long r1 = p000.C13089sd1.m34282g(r1, r3)
            sd1 r3 = new sd1
            r3.<init>(r1)
            Ol1 r1 = r0.f55353s
            r1.setValue(r3)
            v92 r1 = r0.f55350p
            if (r1 != 0) goto L8e
            sd1 r1 = r0.m33486i()
            p000.AbstractC10379bz0.m10862n(r1)
            long r1 = r1.f57104a
            boolean r1 = r9.m29310c(r1)
            if (r1 != 0) goto L8e
            vd1 r1 = r0.f55336b
            long r2 = r0.f55349o
            r4 = 1
            int r2 = r9.m29309b(r2, r4)
            int r1 = r1.mo237A(r2)
            vd1 r2 = r0.f55336b
            sd1 r3 = r0.m33486i()
            p000.AbstractC10379bz0.m10862n(r3)
            long r5 = r3.f57104a
            int r9 = r9.m29309b(r5, r4)
            int r9 = r2.mo237A(r9)
            if (r1 != r9) goto L76
            qP1 r9 = p000.Z81.f19042k
        L74:
            r6 = r9
            goto L79
        L76:
            qP1 r9 = p000.Z81.f19043l
            goto L74
        L79:
            B82 r1 = r0.m33491n()
            sd1 r9 = r0.m33486i()
            p000.AbstractC10379bz0.m10862n(r9)
            long r2 = r9.f57104a
            r5 = 0
            r7 = 1
            r4 = 0
            long r1 = p000.C12694q82.m33480c(r0, r1, r2, r4, r5, r6, r7)
            goto Lc9
        L8e:
            v92 r1 = r0.f55350p
            if (r1 == 0) goto L99
            long r1 = r1.f58877a
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            goto L9f
        L99:
            long r1 = r0.f55349o
            int r1 = r9.m29309b(r1, r10)
        L9f:
            sd1 r2 = r0.m33486i()
            p000.AbstractC10379bz0.m10862n(r2)
            long r2 = r2.f57104a
            int r9 = r9.m29309b(r2, r10)
            v92 r2 = r0.f55350p
            if (r2 != 0) goto Lb3
            if (r1 != r9) goto Lb3
            goto Ldd
        Lb3:
            B82 r1 = r0.m33491n()
            sd1 r9 = r0.m33486i()
            p000.AbstractC10379bz0.m10862n(r9)
            long r2 = r9.f57104a
            qP1 r6 = r8.f53780c
            r7 = 1
            r4 = 0
            r5 = 0
            long r1 = p000.C12694q82.m33480c(r0, r1, r2, r4, r5, r6, r7)
        Lc9:
            v92 r9 = new v92
            r9.<init>(r1)
            r8.f53779b = r9
            v92 r9 = r0.f55350p
            boolean r9 = p000.C13512v92.m35086a(r1, r9)
            if (r9 != 0) goto Lda
            r8.f53778a = r10
        Lda:
            r0.m33497t(r10)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12365o82.mo450d(long):void");
    }

    /* renamed from: e */
    public final void m32945e() {
        C12694q82 c12694q82 = this.f53781d;
        c12694q82.f55352r.setValue(null);
        c12694q82.f55353s.setValue(null);
        this.f53780c = Z81.f19042k;
        c12694q82.m33497t(true);
        C13512v92 c13512v92 = this.f53779b;
        boolean m35088c = C13512v92.m35088c(c13512v92 != null ? c13512v92.f58877a : c12694q82.m33491n().f883b);
        c12694q82.m33494q(m35088c ? EnumC12453oj0.f54238c : EnumC12453oj0.f54237b);
        C10768eN0 c10768eN0 = c12694q82.f55338d;
        if (c10768eN0 != null) {
            c10768eN0.f44059m.setValue(Boolean.valueOf(!m35088c && AbstractC10075a61.m9184k0(c12694q82, true)));
        }
        C10768eN0 c10768eN02 = c12694q82.f55338d;
        if (c10768eN02 != null) {
            c10768eN02.f44060n.setValue(Boolean.valueOf(!m35088c && AbstractC10075a61.m9184k0(c12694q82, false)));
        }
        C10768eN0 c10768eN03 = c12694q82.f55338d;
        if (c10768eN03 != null) {
            c10768eN03.f44061o.setValue(Boolean.valueOf(m35088c && AbstractC10075a61.m9184k0(c12694q82, true)));
        }
        if (this.f53778a) {
            C12694q82.m33479b(c12694q82, c12694q82.f55350p);
        }
        c12694q82.f55350p = null;
    }

    @Override // p000.B72
    public final void onCancel() {
        m32945e();
    }

    @Override // p000.B72
    public final void onStop() {
        m32945e();
    }
}
