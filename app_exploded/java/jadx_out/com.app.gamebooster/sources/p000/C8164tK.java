package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: tK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8164tK extends P32 implements Function2 {

    /* renamed from: f */
    public int f57655f;

    /* renamed from: g */
    public final /* synthetic */ C0022AK f57656g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8164tK(C0022AK c0022ak, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f57656g = c0022ak;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8164tK(this.f57656g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8164tK) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r7 == r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0038, code lost:
    
        if (r0.m144h(r6) == r2) goto L22;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            AK r0 = r6.f57656g
            Q71 r1 = r0.f162h
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r6.f57655f
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L22
            if (r3 == r5) goto L1c
            if (r3 != r4) goto L14
            p000.AbstractC13426uh0.m34954S(r7)
            goto L45
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L20
            goto L3b
        L20:
            r7 = move-exception
            goto L48
        L22:
            p000.AbstractC13426uh0.m34954S(r7)
            b02 r7 = r1.m5907v()
            boolean r7 = r7 instanceof p000.V70
            if (r7 == 0) goto L32
            b02 r7 = r1.m5907v()
            return r7
        L32:
            r6.f57655f = r5     // Catch: java.lang.Throwable -> L20
            java.lang.Object r7 = r0.m144h(r6)     // Catch: java.lang.Throwable -> L20
            if (r7 != r2) goto L3b
            goto L44
        L3b:
            r6.f57655f = r4
            r7 = 0
            java.lang.Object r7 = p000.C0022AK.m140e(r0, r7, r6)
            if (r7 != r2) goto L45
        L44:
            return r2
        L45:
            b02 r7 = (p000.AbstractC10221b02) r7
            return r7
        L48:
            dD1 r0 = new dD1
            r1 = -1
            r0.<init>(r7, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8164tK.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
