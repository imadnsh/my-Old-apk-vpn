package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1656Z extends P32 implements Function2 {

    /* renamed from: f */
    public C9013Gr1 f18951f;

    /* renamed from: g */
    public int f18952g;

    /* renamed from: h */
    public final /* synthetic */ ZA0 f18953h;

    /* renamed from: i */
    public final /* synthetic */ long f18954i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13004s31 f18955j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1656Z(ZA0 za0, long j, InterfaceC13004s31 interfaceC13004s31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f18953h = za0;
        this.f18954i = j;
        this.f18955j = interfaceC13004s31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1656Z(this.f18953h, this.f18954i, this.f18955j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1656Z) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        if (((p000.C13167t31) r2).m34549a(r1, r7) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (((p000.C13167t31) r2).m34549a(r8, r7) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        if (r7.f18953h.mo8850C(r7) == r0) goto L20;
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
            int r1 = r7.f18952g
            s31 r2 = r7.f18955j
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L27
            if (r1 == r5) goto L23
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5d
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            Gr1 r1 = r7.f18951f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4f
        L23:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L35
        L27:
            p000.AbstractC13426uh0.m34954S(r8)
            r7.f18952g = r5
            ZA0 r8 = r7.f18953h
            java.lang.Object r8 = r8.mo8850C(r7)
            if (r8 != r0) goto L35
            goto L5c
        L35:
            Fr1 r8 = new Fr1
            long r5 = r7.f18954i
            r8.<init>(r5)
            Gr1 r1 = new Gr1
            r1.<init>(r8)
            r7.f18951f = r1
            r7.f18952g = r4
            r4 = r2
            t31 r4 = (p000.C13167t31) r4
            java.lang.Object r8 = r4.m34549a(r8, r7)
            if (r8 != r0) goto L4f
            goto L5c
        L4f:
            r8 = 0
            r7.f18951f = r8
            r7.f18952g = r3
            t31 r2 = (p000.C13167t31) r2
            java.lang.Object r8 = r2.m34549a(r1, r7)
            if (r8 != r0) goto L5d
        L5c:
            return r0
        L5d:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1656Z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
