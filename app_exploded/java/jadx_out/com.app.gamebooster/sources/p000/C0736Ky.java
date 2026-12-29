package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Ky */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0736Ky extends P32 implements Function2 {

    /* renamed from: f */
    public int f8299f;

    /* renamed from: g */
    public final /* synthetic */ C0335F7 f8300g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0736Ky(C0335F7 c0335f7, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8300g = c0335f7;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0736Ky(this.f8300g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0736Ky) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        if (r8 == r0) goto L25;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f8299f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p000.AbstractC13426uh0.m34954S(r8)
            return r2
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            p000.AbstractC13426uh0.m34954S(r8)
            r7.f8299f = r3
            F7 r8 = r7.f8300g
            xb2 r1 = r8.f3993a
            int r4 = r1.mo2094c()
            if (r4 != 0) goto L43
            Mb r4 = r8.f3996d
            Ol1 r4 = r4.f9414e
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r4 = p000.C0335F7.m2091k(r4)
            float r5 = r8.f3994b
            float r5 = p000.C0335F7.m2091k(r5)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L43
            goto L65
        L43:
            int r4 = r1.mo2094c()
            if (r4 != r3) goto L67
            Mb r3 = r8.f3996d
            Ol1 r3 = r3.f9414e
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = p000.C0335F7.m2091k(r3)
            float r4 = r8.f3995c
            float r4 = p000.C0335F7.m2091k(r4)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L67
        L65:
            r8 = r2
            goto L92
        L67:
            int r1 = r1.mo2094c()
            if (r1 != 0) goto L74
            float r1 = r8.f3994b
            float r1 = r8.m2101j(r1)
            goto L7a
        L74:
            float r1 = r8.f3995c
            float r1 = r8.m2101j(r1)
        L7a:
            g41 r3 = r8.f3997e
            Z31 r4 = p000.Z31.f18972c
            C7 r5 = new C7
            r6 = 0
            r5.<init>(r8, r1, r6)
            r3.getClass()
            d41 r8 = new d41
            r8.<init>(r4, r3, r5, r6)
            java.lang.Object r8 = p000.AbstractC1676ZI.m8934m(r8, r7)
            if (r8 != r0) goto L65
        L92:
            if (r8 != r0) goto L95
            return r0
        L95:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0736Ky.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
