package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: t72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13180t72 extends P32 implements Function2 {

    /* renamed from: f */
    public Throwable f57568f;

    /* renamed from: g */
    public int f57569g;

    /* renamed from: h */
    public final /* synthetic */ C13343u72 f57570h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC12199n72 f57571i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13180t72(C13343u72 c13343u72, InterfaceC12199n72 interfaceC12199n72, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f57570h = c13343u72;
        this.f57571i = interfaceC12199n72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13180t72(this.f57570h, this.f57571i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13180t72) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        if (r9.mo8640a(r7, r8) == r0) goto L36;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f57569g
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            u72 r7 = r8.f57570h
            if (r1 == 0) goto L32
            if (r1 == r6) goto L2e
            if (r1 == r5) goto L28
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            java.lang.Throwable r0 = r8.f57568f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L69
        L24:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L59
        L28:
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L2c
            goto L4d
        L2c:
            r9 = move-exception
            goto L5a
        L2e:
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L2c
            goto L42
        L32:
            p000.AbstractC13426uh0.m34954S(r9)
            g82 r9 = r7.f58207d     // Catch: java.lang.Throwable -> L2c
            if (r9 == 0) goto L42
            r8.f57569g = r6     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L2c
            if (r9 != r0) goto L42
            goto L67
        L42:
            n72 r9 = r8.f57571i     // Catch: java.lang.Throwable -> L2c
            r8.f57569g = r5     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r9 = r9.mo8640a(r7, r8)     // Catch: java.lang.Throwable -> L2c
            if (r9 != r0) goto L4d
            goto L67
        L4d:
            h82 r9 = r7.f58208e
            if (r9 == 0) goto L59
            r8.f57569g = r4
            r9.invoke(r8)
            if (r2 != r0) goto L59
            goto L67
        L59:
            return r2
        L5a:
            h82 r1 = r7.f58208e
            if (r1 == 0) goto L6a
            r8.f57568f = r9
            r8.f57569g = r3
            r1.invoke(r8)
            if (r2 != r0) goto L68
        L67:
            return r0
        L68:
            r0 = r9
        L69:
            r9 = r0
        L6a:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13180t72.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
