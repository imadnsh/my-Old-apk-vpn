package p000;

/* renamed from: pl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12623pl0 extends AbstractC11039g11 implements InterfaceC9927Xp1 {

    /* renamed from: a */
    public InterfaceC13004s31 f55051a;

    /* renamed from: b */
    public C11479il0 f55052b;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m33401r0(p000.C12623pl0 r4, p000.AbstractC0017AF r5) {
        /*
            boolean r0 = r5 instanceof p000.C11968ll0
            if (r0 == 0) goto L13
            r0 = r5
            ll0 r0 = (p000.C11968ll0) r0
            int r1 = r0.f51783i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51783i = r1
            goto L18
        L13:
            ll0 r0 = new ll0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f51781g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f51783i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            il0 r0 = r0.f51780f
            p000.AbstractC13426uh0.m34954S(r5)
            goto L4d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p000.AbstractC13426uh0.m34954S(r5)
            il0 r5 = r4.f55052b
            if (r5 != 0) goto L4f
            il0 r5 = new il0
            r5.<init>()
            s31 r2 = r4.f55051a
            r0.f51780f = r5
            r0.f51783i = r3
            t31 r2 = (p000.C13167t31) r2
            java.lang.Object r0 = r2.m34549a(r5, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r5
        L4d:
            r4.f55052b = r0
        L4f:
            Ti2 r4 = p000.Ti2.f14964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12623pl0.m33401r0(pl0, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m33402s0(p000.C12623pl0 r4, p000.AbstractC0017AF r5) {
        /*
            boolean r0 = r5 instanceof p000.C12131ml0
            if (r0 == 0) goto L13
            r0 = r5
            ml0 r0 = (p000.C12131ml0) r0
            int r1 = r0.f52689h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52689h = r1
            goto L18
        L13:
            ml0 r0 = new ml0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f52687f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f52689h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L48
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            il0 r5 = r4.f55052b
            if (r5 == 0) goto L4b
            jl0 r2 = new jl0
            r2.<init>(r5)
            s31 r5 = r4.f55051a
            r0.f52689h = r3
            t31 r5 = (p000.C13167t31) r5
            java.lang.Object r5 = r5.m34549a(r2, r0)
            if (r5 != r1) goto L48
            return r1
        L48:
            r5 = 0
            r4.f55052b = r5
        L4b:
            Ti2 r4 = p000.Ti2.f14964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12623pl0.m33402s0(pl0, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: V */
    public final void mo4502V() {
        m33403t0();
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: m */
    public final void mo4505m(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1, long j) {
        if (enumC9387Np1 == EnumC9387Np1.f10456b) {
            int i = c9279Lp1.f8969f;
            if (i == 4) {
                AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C12294nl0(this, null), 3);
            } else if (i == 5) {
                AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C12460ol0(this, null), 3);
            }
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        m33403t0();
    }

    /* renamed from: t0 */
    public final void m33403t0() {
        C11479il0 c11479il0 = this.f55052b;
        if (c11479il0 != null) {
            ((C13167t31) this.f55051a).m34550b(new C11642jl0(c11479il0));
            this.f55052b = null;
        }
    }
}
