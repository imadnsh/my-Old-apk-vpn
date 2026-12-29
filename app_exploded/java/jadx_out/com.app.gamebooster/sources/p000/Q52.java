package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q52 extends P32 implements Function2 {

    /* renamed from: f */
    public int f12233f;

    /* renamed from: g */
    public final /* synthetic */ ZA0 f12234g;

    /* renamed from: h */
    public final /* synthetic */ C8851Dr1 f12235h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q52(ZA0 za0, C8851Dr1 c8851Dr1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12234g = za0;
        this.f12235h = c8851Dr1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Q52(this.f12234g, this.f12235h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Q52) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r4.f12235h.m1655f(r4) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if (r4.f12234g.mo8850C(r4) == r0) goto L15;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r4.f12233f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p000.AbstractC13426uh0.m34954S(r5)
            goto L35
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            p000.AbstractC13426uh0.m34954S(r5)
            goto L2a
        L1c:
            p000.AbstractC13426uh0.m34954S(r5)
            r4.f12233f = r3
            ZA0 r5 = r4.f12234g
            java.lang.Object r5 = r5.mo8850C(r4)
            if (r5 != r0) goto L2a
            goto L34
        L2a:
            r4.f12233f = r2
            Dr1 r5 = r4.f12235h
            java.lang.Object r5 = r5.m1655f(r4)
            if (r5 != r0) goto L35
        L34:
            return r0
        L35:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Q52.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
