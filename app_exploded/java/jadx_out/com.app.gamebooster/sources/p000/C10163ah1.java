package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ah1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10163ah1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f20244f;

    /* renamed from: g */
    public final /* synthetic */ C10326bh1 f20245g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10163ah1(C10326bh1 c10326bh1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f20245g = c10326bh1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10163ah1(this.f20245g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10163ah1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        if (p000.C10326bh1.m10691a(r3, r7) == r0) goto L19;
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
            int r1 = r7.f20244f
            Ti2 r2 = p000.Ti2.f14964a
            bh1 r3 = r7.f20245g
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L14
            p000.AbstractC13426uh0.m34954S(r8)
            return r2
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L2c
        L20:
            p000.AbstractC13426uh0.m34954S(r8)
            r7.f20244f = r5
            java.lang.Object r8 = p000.C10326bh1.m10691a(r3, r7)
            if (r8 != r0) goto L2c
            goto L4a
        L2c:
            co0 r8 = r3.f21935b
            r7.f20244f = r4
            oh1 r8 = (p000.C12448oh1) r8
            AP r1 = p000.AbstractC0624JU.f7176a
            IO r1 = p000.ExecutorC0554IO.f6345b
            eh1 r3 = new eh1
            r4 = 0
            java.lang.String r5 = "notification"
            java.lang.String r6 = "notification_id"
            r3.<init>(r5, r6, r8, r4)
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r1, r3, r7)
            if (r8 != r0) goto L47
            goto L48
        L47:
            r8 = r2
        L48:
            if (r8 != r0) goto L4b
        L4a:
            return r0
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10163ah1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
