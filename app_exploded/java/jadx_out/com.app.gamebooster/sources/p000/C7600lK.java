package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: lK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7600lK extends P32 implements Function2 {

    /* renamed from: f */
    public int f51466f;

    /* renamed from: g */
    public final /* synthetic */ C0022AK f51467g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7600lK(C0022AK c0022ak, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51467g = c0022ak;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C7600lK(this.f51467g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7600lK) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r7 == r0) goto L19;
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
            int r1 = r6.f51466f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 1
            AK r4 = r6.f51467g
            r5 = 2
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r5) goto L14
            p000.AbstractC13426uh0.m34954S(r7)
            return r2
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            p000.AbstractC13426uh0.m34954S(r7)
            goto L36
        L20:
            p000.AbstractC13426uh0.m34954S(r7)
            Ts r7 = r4.f163i
            r6.f51466f = r3
            java.lang.Object r7 = r7.f15039c
            QA r7 = (p000.C1079QA) r7
            java.lang.Object r7 = r7.m32633s(r6)
            if (r7 != r0) goto L32
            goto L33
        L32:
            r7 = r2
        L33:
            if (r7 != r0) goto L36
            goto L4f
        L36:
            VU1 r7 = r4.m143g()
            fK r7 = r7.f16288c
            r1 = -1
            y90 r7 = p000.C90.m1099m(r7, r1)
            L9 r1 = new L9
            r3 = 3
            r1.<init>(r4, r3)
            r6.f51466f = r5
            java.lang.Object r7 = r7.collect(r1, r6)
            if (r7 != r0) goto L50
        L4f:
            return r0
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7600lK.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
