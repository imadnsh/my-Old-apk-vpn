package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: b0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1924b0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f21609f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13004s31 f21610g;

    /* renamed from: h */
    public final /* synthetic */ C8959Fr1 f21611h;

    /* renamed from: i */
    public final /* synthetic */ boolean f21612i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC7442j0 f21613j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1924b0(InterfaceC13004s31 interfaceC13004s31, C8959Fr1 c8959Fr1, boolean z, AbstractC7442j0 abstractC7442j0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f21610g = interfaceC13004s31;
        this.f21611h = c8959Fr1;
        this.f21612i = z;
        this.f21613j = abstractC7442j0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1924b0(this.f21610g, this.f21611h, this.f21612i, this.f21613j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1924b0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (((p000.C13167t31) r7.f21610g).m34549a(r4, r7) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0029, code lost:
    
        if (p000.FB1.m2152Y(r5, r7) == r0) goto L15;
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
            int r1 = r7.f21609f
            r2 = 2
            r3 = 1
            Fr1 r4 = r7.f21611h
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p000.AbstractC13426uh0.m34954S(r8)
            goto L39
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L2c
        L1e:
            p000.AbstractC13426uh0.m34954S(r8)
            long r5 = p000.AbstractC0932Nx.f10545a
            r7.f21609f = r3
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r7)
            if (r8 != r0) goto L2c
            goto L38
        L2c:
            r7.f21609f = r2
            s31 r8 = r7.f21610g
            t31 r8 = (p000.C13167t31) r8
            java.lang.Object r8 = r8.m34549a(r4, r7)
            if (r8 != r0) goto L39
        L38:
            return r0
        L39:
            boolean r8 = r7.f21612i
            j0 r0 = r7.f21613j
            if (r8 == 0) goto L42
            r0.f49698r = r4
            goto L44
        L42:
            r0.f49694n = r4
        L44:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1924b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
