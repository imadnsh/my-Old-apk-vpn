package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: W */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1460W extends P32 implements Function2 {

    /* renamed from: f */
    public C8959Fr1 f16607f;

    /* renamed from: g */
    public int f16608g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC7442j0 f16609h;

    /* renamed from: i */
    public final /* synthetic */ long f16610i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13004s31 f16611j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1460W(AbstractC7442j0 abstractC7442j0, long j, InterfaceC13004s31 interfaceC13004s31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16609h = abstractC7442j0;
        this.f16610i = j;
        this.f16611j = interfaceC13004s31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1460W(this.f16609h, this.f16610i, this.f16611j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1460W) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0031, code lost:
    
        if (p000.FB1.m2152Y(r5, r7) == r0) goto L17;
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
            int r1 = r7.f16608g
            j0 r2 = r7.f16609h
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            Fr1 r0 = r7.f16607f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4b
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L34
        L20:
            p000.AbstractC13426uh0.m34954S(r8)
            boolean r8 = r2.m31401w0()
            if (r8 == 0) goto L34
            long r5 = p000.AbstractC0932Nx.f10545a
            r7.f16608g = r4
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r7)
            if (r8 != r0) goto L34
            goto L49
        L34:
            Fr1 r8 = new Fr1
            long r4 = r7.f16610i
            r8.<init>(r4)
            r7.f16607f = r8
            r7.f16608g = r3
            s31 r1 = r7.f16611j
            t31 r1 = (p000.C13167t31) r1
            java.lang.Object r1 = r1.m34549a(r8, r7)
            if (r1 != r0) goto L4a
        L49:
            return r0
        L4a:
            r0 = r8
        L4b:
            r2.f49694n = r0
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1460W.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
