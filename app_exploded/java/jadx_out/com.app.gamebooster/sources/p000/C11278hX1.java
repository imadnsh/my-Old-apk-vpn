package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: hX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11278hX1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f46339f;

    /* renamed from: g */
    public /* synthetic */ Object f46340g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC0481HG f46341h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC13999y90 f46342i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11278hX1(InterfaceC0481HG interfaceC0481HG, InterfaceC13999y90 interfaceC13999y90, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46341h = interfaceC0481HG;
        this.f46342i = interfaceC13999y90;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11278hX1 c11278hX1 = new C11278hX1(this.f46341h, this.f46342i, interfaceC8489yF);
        c11278hX1.f46340g = obj;
        return c11278hX1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11278hX1) create((C13297ts1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r5.collect(r1, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r4, r1, r6) == r0) goto L17;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f46339f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L15:
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4a
        L19:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r6.f46340g
            ts1 r7 = (p000.C13297ts1) r7
            p00 r1 = p000.C12505p00.f54523a
            HG r4 = r6.f46341h
            boolean r1 = p000.AbstractC10379bz0.m10859k(r4, r1)
            y90 r5 = r6.f46342i
            if (r1 == 0) goto L3b
            fX1 r1 = new fX1
            r2 = 0
            r1.<init>(r7, r2)
            r6.f46339f = r3
            java.lang.Object r7 = r5.collect(r1, r6)
            if (r7 != r0) goto L4a
            goto L49
        L3b:
            gX1 r1 = new gX1
            r3 = 0
            r1.<init>(r5, r7, r3)
            r6.f46339f = r2
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r4, r1, r6)
            if (r7 != r0) goto L4a
        L49:
            return r0
        L4a:
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11278hX1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
