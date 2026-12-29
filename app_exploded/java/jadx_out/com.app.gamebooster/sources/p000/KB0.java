package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class KB0 extends FB1 {

    /* renamed from: f */
    public final AbstractC1989c1 f7728f;

    /* renamed from: g */
    public final C14084yj1 f7729g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KB0(AbstractC1989c1 abstractC1989c1, AbstractC13190tB0 abstractC13190tB0) {
        super(5);
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        this.f7728f = abstractC1989c1;
        this.f7729g = abstractC13190tB0.f57602b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[Catch: IllegalArgumentException -> 0x002e, TryCatch #0 {IllegalArgumentException -> 0x002e, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x001d, B:10:0x0027, B:13:0x002a, B:14:0x002d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[Catch: IllegalArgumentException -> 0x002e, TryCatch #0 {IllegalArgumentException -> 0x002e, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x001d, B:10:0x0027, B:13:0x002a, B:14:0x002d), top: B:2:0x0007 }] */
    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte mo2181E() {
        /*
            r5 = this;
            c1 r0 = r5.f7728f
            java.lang.String r1 = r0.m10914l()
            r2 = 0
            java.lang.String r3 = "<this>"
            p000.AbstractC10379bz0.m10865q(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L2e
            fi2 r3 = p000.AbstractC1676ZI.m8919S(r1)     // Catch: java.lang.IllegalArgumentException -> L2e
            if (r3 == 0) goto L24
            int r3 = r3.f45133a     // Catch: java.lang.IllegalArgumentException -> L2e
            r4 = 255(0xff, float:3.57E-43)
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L2e
            if (r4 <= 0) goto L1d
            goto L24
        L1d:
            byte r3 = (byte) r3     // Catch: java.lang.IllegalArgumentException -> L2e
            vh2 r4 = new vh2     // Catch: java.lang.IllegalArgumentException -> L2e
            r4.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L2e
            goto L25
        L24:
            r4 = r2
        L25:
            if (r4 == 0) goto L2a
            byte r0 = r4.f59283a     // Catch: java.lang.IllegalArgumentException -> L2e
            return r0
        L2a:
            p000.E12.m1728o0(r1)     // Catch: java.lang.IllegalArgumentException -> L2e
            throw r2     // Catch: java.lang.IllegalArgumentException -> L2e
        L2e:
            java.lang.String r3 = "Failed to parse type 'UByte' for input '"
            r4 = 39
            java.lang.String r1 = p000.AbstractC9327Mm1.m4803j(r4, r3, r1)
            r3 = 0
            r4 = 6
            p000.AbstractC1989c1.m10894q(r0, r1, r3, r2, r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.KB0.mo2181E():byte");
    }

    @Override // p000.InterfaceC0415GM, p000.InterfaceC7519kC
    /* renamed from: a */
    public final C14084yj1 mo2562a() {
        return this.f7729g;
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: j */
    public final int mo2195j() {
        AbstractC1989c1 abstractC1989c1 = this.f7728f;
        String m10914l = abstractC1989c1.m10914l();
        try {
            AbstractC10379bz0.m10865q(m10914l, "<this>");
            C10983fi2 m8919S = AbstractC1676ZI.m8919S(m10914l);
            if (m8919S != null) {
                return m8919S.f45133a;
            }
            E12.m1728o0(m10914l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC1989c1.m10894q(abstractC1989c1, AbstractC9327Mm1.m4803j('\'', "Failed to parse type 'UInt' for input '", m10914l), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: m */
    public final long mo2198m() {
        AbstractC1989c1 abstractC1989c1 = this.f7728f;
        String m10914l = abstractC1989c1.m10914l();
        try {
            AbstractC10379bz0.m10865q(m10914l, "<this>");
            C11798ki2 m8920T = AbstractC1676ZI.m8920T(m10914l);
            if (m8920T != null) {
                return m8920T.f51079a;
            }
            E12.m1728o0(m10914l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC1989c1.m10894q(abstractC1989c1, AbstractC9327Mm1.m4803j('\'', "Failed to parse type 'ULong' for input '", m10914l), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[Catch: IllegalArgumentException -> 0x002f, TryCatch #0 {IllegalArgumentException -> 0x002f, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x001e, B:10:0x0028, B:13:0x002b, B:14:0x002e), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: IllegalArgumentException -> 0x002f, TryCatch #0 {IllegalArgumentException -> 0x002f, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x001e, B:10:0x0028, B:13:0x002b, B:14:0x002e), top: B:2:0x0007 }] */
    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final short mo2200p() {
        /*
            r5 = this;
            c1 r0 = r5.f7728f
            java.lang.String r1 = r0.m10914l()
            r2 = 0
            java.lang.String r3 = "<this>"
            p000.AbstractC10379bz0.m10865q(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L2f
            fi2 r3 = p000.AbstractC1676ZI.m8919S(r1)     // Catch: java.lang.IllegalArgumentException -> L2f
            if (r3 == 0) goto L25
            int r3 = r3.f45133a     // Catch: java.lang.IllegalArgumentException -> L2f
            r4 = 65535(0xffff, float:9.1834E-41)
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L2f
            if (r4 <= 0) goto L1e
            goto L25
        L1e:
            short r3 = (short) r3     // Catch: java.lang.IllegalArgumentException -> L2f
            qi2 r4 = new qi2     // Catch: java.lang.IllegalArgumentException -> L2f
            r4.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L2f
            goto L26
        L25:
            r4 = r2
        L26:
            if (r4 == 0) goto L2b
            short r0 = r4.f55725a     // Catch: java.lang.IllegalArgumentException -> L2f
            return r0
        L2b:
            p000.E12.m1728o0(r1)     // Catch: java.lang.IllegalArgumentException -> L2f
            throw r2     // Catch: java.lang.IllegalArgumentException -> L2f
        L2f:
            java.lang.String r3 = "Failed to parse type 'UShort' for input '"
            r4 = 39
            java.lang.String r1 = p000.AbstractC9327Mm1.m4803j(r4, r3, r1)
            r3 = 0
            r4 = 6
            p000.AbstractC1989c1.m10894q(r0, r1, r3, r2, r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.KB0.mo2200p():short");
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: x */
    public final int mo4084x(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        throw new IllegalStateException("unsupported");
    }
}
