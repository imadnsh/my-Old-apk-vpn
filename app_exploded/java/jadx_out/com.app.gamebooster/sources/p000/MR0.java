package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MR0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f9354f;

    /* renamed from: g */
    public final /* synthetic */ LR0 f9355g;

    /* renamed from: h */
    public final /* synthetic */ C11430iS0 f9356h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MR0(LR0 lr0, C11430iS0 c11430iS0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9355g = lr0;
        this.f9356h = c11430iS0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new MR0(this.f9355g, this.f9356h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MR0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (((p000.C12245nS0) r7).mo30126a(r6.f9356h, r6) == r0) goto L16;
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
            int r1 = r6.f9354f
            Ti2 r2 = p000.Ti2.f14964a
            LR0 r3 = r6.f9355g
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L14
            p000.AbstractC13426uh0.m34954S(r7)
            return r2
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            p000.AbstractC13426uh0.m34954S(r7)
            goto L32
        L20:
            p000.AbstractC13426uh0.m34954S(r7)
            in0 r7 = r3.f8685a
            r6.f9354f = r5
            nS0 r7 = (p000.C12245nS0) r7
            iS0 r1 = r6.f9356h
            java.lang.Object r7 = r7.mo30126a(r1, r6)
            if (r7 != r0) goto L32
            goto L38
        L32:
            in0 r7 = r3.f8685a
            r6.f9354f = r4
            if (r2 != r0) goto L39
        L38:
            return r0
        L39:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.MR0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
