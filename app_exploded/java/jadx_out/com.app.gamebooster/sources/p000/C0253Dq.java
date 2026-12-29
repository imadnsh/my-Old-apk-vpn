package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Dq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0253Dq extends P32 implements Function2 {

    /* renamed from: f */
    public int f2948f;

    /* renamed from: g */
    public final /* synthetic */ C0453Gq f2949g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC11715k91 f2950h;

    /* renamed from: i */
    public final /* synthetic */ C6539f3 f2951i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0253Dq(C0453Gq c0453Gq, AbstractC11715k91 abstractC11715k91, C6539f3 c6539f3, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2949g = c0453Gq;
        this.f2950h = abstractC11715k91;
        this.f2951i = c6539f3;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0253Dq(this.f2949g, this.f2950h, this.f2951i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0253Dq) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d2, code lost:
    
        if (r14 == p000.EnumC1281TG.f14601a) goto L41;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r13.f2948f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p000.AbstractC13426uh0.m34954S(r14)
            return r2
        Lf:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L17:
            p000.AbstractC13426uh0.m34954S(r14)
            Gq r14 = r13.f2949g
            QE r4 = r14.f5296a
            Cq r1 = new Cq
            k91 r5 = r13.f2950h
            f3 r6 = r13.f2951i
            r1.<init>(r14, r5, r6)
            r13.f2948f = r3
            r4.getClass()
            java.lang.Object r14 = r1.invoke()
            r5 = r14
            iE1 r5 = (p000.C11403iE1) r5
            if (r5 == 0) goto Ld5
            r8 = 0
            r10 = 3
            r6 = 0
            boolean r14 = p000.C1083QE.m5944s0(r4, r5, r6, r8, r10)
            if (r14 != 0) goto Ld5
            nu r14 = new nu
            yF r5 = p000.AbstractC10369bv2.m10803y(r13)
            r14.<init>(r3, r5)
            r14.m32863t()
            NE r5 = new NE
            r5.<init>(r1, r14)
            ty2 r6 = r4.f12340f
            java.lang.Object r7 = r6.f58126a
            X31 r7 = (p000.X31) r7
            java.lang.Object r1 = r1.invoke()
            iE1 r1 = (p000.C11403iE1) r1
            if (r1 != 0) goto L63
            r14.resumeWith(r2)
            goto Lcc
        L63:
            S r8 = new S
            r9 = 5
            r8.<init>(r9, r6, r5)
            r14.m32865v(r8)
            int r6 = r7.f17380c
            r8 = 0
            Bx0 r6 = p000.C10987fk0.m29598w0(r8, r6)
            int r9 = r6.f62137a
            int r6 = r6.f62138b
            if (r9 > r6) goto Lc0
        L79:
            java.lang.Object[] r10 = r7.f17378a
            r10 = r10[r6]
            NE r10 = (p000.C0885NE) r10
            Cq r10 = r10.f9989a
            java.lang.Object r10 = r10.invoke()
            iE1 r10 = (p000.C11403iE1) r10
            if (r10 != 0) goto L8a
            goto Lbb
        L8a:
            iE1 r11 = r1.m30270e(r10)
            boolean r12 = r11.equals(r1)
            if (r12 == 0) goto L99
            int r6 = r6 + r3
            r7.m8106a(r6, r5)
            goto Lc3
        L99:
            boolean r10 = r11.equals(r10)
            if (r10 != 0) goto Lbb
            java.util.concurrent.CancellationException r10 = new java.util.concurrent.CancellationException
            java.lang.String r11 = "bringIntoView call interrupted by a newer, non-overlapping call"
            r10.<init>(r11)
            int r11 = r7.f17380c
            int r11 = r11 - r3
            if (r11 > r6) goto Lbb
        Lab:
            java.lang.Object[] r12 = r7.f17378a
            r12 = r12[r6]
            NE r12 = (p000.C0885NE) r12
            nu r12 = r12.f9990b
            r12.mo30169j(r10)
            if (r11 == r6) goto Lbb
            int r11 = r11 + 1
            goto Lab
        Lbb:
            if (r6 == r9) goto Lc0
            int r6 = r6 + (-1)
            goto L79
        Lc0:
            r7.m8106a(r8, r5)
        Lc3:
            boolean r1 = r4.f12343i
            if (r1 != 0) goto Lcc
            r5 = 0
            r4.m5945t0(r5)
        Lcc:
            java.lang.Object r14 = r14.m32862s()
            TG r1 = p000.EnumC1281TG.f14601a
            if (r14 != r1) goto Ld5
            goto Ld6
        Ld5:
            r14 = r2
        Ld6:
            if (r14 != r0) goto Ld9
            return r0
        Ld9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0253Dq.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
