package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y52 extends P32 implements Function2 {

    /* renamed from: f */
    public int f18245f;

    /* renamed from: g */
    public /* synthetic */ Object f18246g;

    /* renamed from: h */
    public final /* synthetic */ ZA0 f18247h;

    /* renamed from: i */
    public final /* synthetic */ P32 f18248i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Y52(ZA0 za0, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f18247h = za0;
        this.f18248i = (P32) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Y52 y52 = new Y52(this.f18247h, this.f18248i, interfaceC8489yF);
        y52.f18246g = obj;
        return y52;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Y52) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r4.f18248i.invoke(r1, r4) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r4.f18247h.mo8850C(r4) == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r5v5, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r4.f18245f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p000.AbstractC13426uh0.m34954S(r5)
            goto L43
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            java.lang.Object r1 = r4.f18246g
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r5)
            goto L35
        L20:
            p000.AbstractC13426uh0.m34954S(r5)
            java.lang.Object r5 = r4.f18246g
            r1 = r5
            SG r1 = (p000.InterfaceC1218SG) r1
            r4.f18246g = r1
            r4.f18245f = r3
            ZA0 r5 = r4.f18247h
            java.lang.Object r5 = r5.mo8850C(r4)
            if (r5 != r0) goto L35
            goto L42
        L35:
            r5 = 0
            r4.f18246g = r5
            r4.f18245f = r2
            P32 r5 = r4.f18248i
            java.lang.Object r5 = r5.invoke(r1, r4)
            if (r5 != r0) goto L43
        L42:
            return r0
        L43:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Y52.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
