package p000;

/* renamed from: uD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8222uD extends C7496jr {

    /* renamed from: k */
    public final EnumC6392cr f58297k;

    public C8222uD(int i, EnumC6392cr enumC6392cr) {
        super(i);
        this.f58297k = enumC6392cr;
        if (enumC6392cr != EnumC6392cr.f42842a) {
            if (i < 1) {
                throw new IllegalArgumentException(GD0.m2526h(i, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + IF1.f6249a.mo3768b(C7496jr.class).mo8168i() + " instead").toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b6, code lost:
    
        return r8;
     */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m34858L(java.lang.Object r16, boolean r17) {
        /*
            r15 = this;
            cr r1 = r15.f58297k
            cr r2 = p000.EnumC6392cr.f42844c
            Ti2 r8 = p000.Ti2.f14964a
            if (r1 != r2) goto L17
            java.lang.Object r1 = super.mo30060l(r16)
            boolean r2 = r1 instanceof p000.C0864Mv
            if (r2 == 0) goto L16
            boolean r2 = r1 instanceof p000.C0800Lv
            if (r2 == 0) goto L15
            goto L16
        L15:
            return r8
        L16:
            return r1
        L17:
            pV r6 = p000.AbstractC7635lr.f51878d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = p000.C7496jr.f50409f
            java.lang.Object r1 = r1.get(r15)
            Ov r1 = (p000.C0996Ov) r1
        L21:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = p000.C7496jr.f50405b
            long r2 = r2.getAndIncrement(r15)
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r2
            r7 = 0
            boolean r7 = r15.m31808w(r2, r7)
            int r9 = p000.AbstractC7635lr.f51876b
            long r10 = (long) r9
            long r2 = r4 / r10
            long r12 = r4 % r10
            int r12 = (int) r12
            long r13 = r1.f22495c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L53
            Ov r2 = p000.C7496jr.m31783a(r15, r2, r1)
            if (r2 != 0) goto L52
            if (r7 == 0) goto L21
            java.lang.Throwable r1 = r15.m31806t()
            Lv r2 = new Lv
            r2.<init>(r1)
            return r2
        L52:
            r1 = r2
        L53:
            r0 = r15
            r3 = r16
            r2 = r12
            int r12 = p000.C7496jr.m31785f(r0, r1, r2, r3, r4, r6, r7)
            if (r12 == 0) goto Lb7
            r3 = 1
            if (r12 == r3) goto Lb6
            r3 = 2
            if (r12 == r3) goto L90
            r2 = 3
            if (r12 == r2) goto L88
            r2 = 4
            if (r12 == r2) goto L71
            r2 = 5
            if (r12 == r2) goto L6d
            goto L21
        L6d:
            r1.m29399b()
            goto L21
        L71:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = p000.C7496jr.f50406c
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L7e
            r1.m29399b()
        L7e:
            java.lang.Throwable r1 = r15.m31806t()
            Lv r2 = new Lv
            r2.<init>(r1)
            return r2
        L88:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "unexpected"
            r1.<init>(r2)
            throw r1
        L90:
            if (r7 == 0) goto L9f
            r1.m11037i()
            java.lang.Throwable r1 = r15.m31806t()
            Lv r2 = new Lv
            r2.<init>(r1)
            return r2
        L9f:
            boolean r3 = r6 instanceof p000.Rq2
            if (r3 == 0) goto La6
            Rq2 r6 = (p000.Rq2) r6
            goto La7
        La6:
            r6 = 0
        La7:
            if (r6 == 0) goto Lae
            int r12 = r2 + r9
            r6.mo6479b(r1, r12)
        Lae:
            long r3 = r1.f22495c
            long r3 = r3 * r10
            long r1 = (long) r2
            long r3 = r3 + r1
            r15.m31801o(r3)
        Lb6:
            return r8
        Lb7:
            r1.m29399b()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8222uD.m34858L(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // p000.C7496jr, p000.InterfaceC11264hQ1
    /* renamed from: b */
    public final Object mo30058b(InterfaceC8489yF interfaceC8489yF, Object obj) {
        if (m34858L(obj, true) instanceof C0800Lv) {
            throw m31806t();
        }
        return Ti2.f14964a;
    }

    @Override // p000.C7496jr, p000.InterfaceC11264hQ1
    /* renamed from: l */
    public final Object mo30060l(Object obj) {
        return m34858L(obj, false);
    }

    @Override // p000.C7496jr
    /* renamed from: z */
    public final boolean mo31811z() {
        return this.f58297k == EnumC6392cr.f42843b;
    }
}
