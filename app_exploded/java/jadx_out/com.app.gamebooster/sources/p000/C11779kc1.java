package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: kc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11779kc1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f51021f;

    /* renamed from: g */
    public final /* synthetic */ C11127gc1 f51022g;

    /* renamed from: h */
    public final /* synthetic */ int f51023h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11779kc1(C11127gc1 c11127gc1, int i, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f51022g = c11127gc1;
        this.f51023h = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11779kc1(this.f51022g, this.f51023h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C11779kc1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        if (((p000.C10638dc1) r7).m28839d(r2, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (r7 == r0) goto L17;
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
            int r1 = r6.f51021f
            int r2 = r6.f51023h
            gc1 r3 = r6.f51022g
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L14
            p000.AbstractC13426uh0.m34954S(r7)
            goto L45
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            p000.AbstractC13426uh0.m34954S(r7)
            goto L30
        L20:
            p000.AbstractC13426uh0.m34954S(r7)
            Pn0 r7 = r3.f45693e
            r6.f51021f = r5
            rb1 r7 = (p000.C12920rb1) r7
            java.lang.Object r7 = r7.m33847h(r2, r5, r6)
            if (r7 != r0) goto L30
            goto L44
        L30:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L45
            Sn0 r7 = r3.f45694f
            r6.f51021f = r4
            dc1 r7 = (p000.C10638dc1) r7
            java.lang.Object r7 = r7.m28839d(r2, r6)
            if (r7 != r0) goto L45
        L44:
            return r0
        L45:
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11779kc1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
