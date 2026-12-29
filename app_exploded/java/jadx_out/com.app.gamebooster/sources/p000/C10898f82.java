package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: f82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10898f82 extends P32 implements Function2 {

    /* renamed from: f */
    public int f44668f;

    /* renamed from: g */
    public final /* synthetic */ C12694q82 f44669g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10898f82(C12694q82 c12694q82, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44669g = c12694q82;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10898f82 c10898f82 = new C10898f82(this.f44669g, interfaceC8489yF);
        long j = ((C13089sd1) obj).f57104a;
        return c10898f82;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = ((C13089sd1) obj).f57104a;
        return new C10898f82(this.f44669g, (InterfaceC8489yF) obj2).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0029, code lost:
    
        if (r5.m33496s(r12) == r0) goto L29;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.f44668f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 2
            r4 = 1
            q82 r5 = r12.f44669g
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            p000.AbstractC13426uh0.m34954S(r13)
            return r2
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1c:
            p000.AbstractC13426uh0.m34954S(r13)
            goto L2c
        L20:
            p000.AbstractC13426uh0.m34954S(r13)
            r12.f44668f = r4
            java.lang.Object r13 = r5.m33496s(r12)
            if (r13 != r0) goto L2c
            goto L6a
        L2c:
            kotlin.Pair r13 = p000.C12694q82.m33478a(r5)
            if (r13 == 0) goto L6b
            java.lang.Object r1 = r13.f51157a
            r11 = r1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r13 = r13.f51158b
            v92 r13 = (p000.C13512v92) r13
            long r7 = r13.f58877a
            No1 r10 = r5.f55344j
            if (r10 == 0) goto L6b
            r12.f44668f = r3
            int r13 = r11.length()
            if (r13 != 0) goto L4a
            goto L50
        L4a:
            boolean r13 = p000.C13512v92.m35088c(r7)
            if (r13 == 0) goto L52
        L50:
            r13 = r2
            goto L64
        L52:
            Ho1 r6 = new Ho1
            r9 = 0
            r6.<init>(r7, r9, r10, r11)
            HG r13 = r10.f10440a
            Ko1 r1 = new Ko1
            r3 = 0
            r1.<init>(r10, r6, r3)
            java.lang.Object r13 = p000.AbstractC13263th0.m34711c0(r13, r1, r12)
        L64:
            if (r13 != r0) goto L67
            goto L68
        L67:
            r13 = r2
        L68:
            if (r13 != r0) goto L6b
        L6a:
            return r0
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10898f82.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
