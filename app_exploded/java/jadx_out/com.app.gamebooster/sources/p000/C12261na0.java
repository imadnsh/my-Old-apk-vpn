package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: na0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12261na0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f53315f;

    /* renamed from: g */
    public final /* synthetic */ GT1 f53316g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC13999y90 f53317h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC1926b2 f53318i;

    /* renamed from: j */
    public final /* synthetic */ Object f53319j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C12261na0(GT1 gt1, InterfaceC13999y90 interfaceC13999y90, S31 s31, Object obj, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53316g = gt1;
        this.f53317h = interfaceC13999y90;
        this.f53318i = (AbstractC1926b2) s31;
        this.f53319j = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [S31, b2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12261na0(this.f53316g, this.f53317h, this.f53318i, this.f53319j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12261na0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (r5.collect(r7, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
    
        if (r5.collect(r7, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (p000.C90.m1052D(r9, r1, r8) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (p000.C90.m1106s(r9, r1, r8) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [A90, S31, b2] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f53315f
            r2 = 4
            r3 = 3
            r4 = 1
            y90 r5 = r8.f53317h
            r6 = 2
            b2 r7 = r8.f53318i
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r6) goto L1f
            if (r1 == r3) goto L23
            if (r1 != r2) goto L17
            goto L23
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L50
        L23:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L75
        L27:
            p000.AbstractC13426uh0.m34954S(r9)
            Qc1 r9 = p000.FT1.f4272a
            GT1 r1 = r8.f53316g
            if (r1 != r9) goto L39
            r8.f53315f = r4
            java.lang.Object r9 = r5.collect(r7, r8)
            if (r9 != r0) goto L75
            goto L74
        L39:
            td1 r9 = p000.FT1.f4273b
            r4 = 0
            if (r1 != r9) goto L59
            p22 r9 = r7.m10536h()
            la0 r1 = new la0
            r1.<init>(r6, r4)
            r8.f53315f = r6
            java.lang.Object r9 = p000.C90.m1052D(r9, r1, r8)
            if (r9 != r0) goto L50
            goto L74
        L50:
            r8.f53315f = r3
            java.lang.Object r9 = r5.collect(r7, r8)
            if (r9 != r0) goto L75
            goto L74
        L59:
            p22 r9 = r7.m10536h()
            y90 r9 = r1.mo2630a(r9)
            y90 r9 = p000.C90.m1108u(r9)
            ma0 r1 = new ma0
            java.lang.Object r3 = r8.f53319j
            r1.<init>(r5, r7, r3, r4)
            r8.f53315f = r2
            java.lang.Object r9 = p000.C90.m1106s(r9, r1, r8)
            if (r9 != r0) goto L75
        L74:
            return r0
        L75:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12261na0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
