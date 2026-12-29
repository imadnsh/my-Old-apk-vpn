package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: X */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1525X extends P32 implements Function2 {

    /* renamed from: f */
    public boolean f17347f;

    /* renamed from: g */
    public int f17348g;

    /* renamed from: h */
    public /* synthetic */ Object f17349h;

    /* renamed from: i */
    public final /* synthetic */ C8851Dr1 f17350i;

    /* renamed from: j */
    public final /* synthetic */ long f17351j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC13004s31 f17352k;

    /* renamed from: l */
    public final /* synthetic */ AbstractC7442j0 f17353l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1525X(C8851Dr1 c8851Dr1, long j, InterfaceC13004s31 interfaceC13004s31, AbstractC7442j0 abstractC7442j0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17350i = c8851Dr1;
        this.f17351j = j;
        this.f17352k = interfaceC13004s31;
        this.f17353l = abstractC7442j0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1525X c1525x = new C1525X(this.f17350i, this.f17351j, this.f17352k, this.f17353l, interfaceC8489yF);
        c1525x.f17349h = obj;
        return c1525x;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1525X) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a6, code lost:
    
        if (((p000.C13167t31) r14).m34549a(r2, r16) != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c4, code lost:
    
        if (((p000.C13167t31) r14).m34549a(r3, r16) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0062, code lost:
    
        if (r3 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f17348g
            j0 r4 = r0.f17353l
            r9 = 5
            r10 = 4
            r11 = 3
            r12 = 2
            r13 = 1
            s31 r14 = r0.f17352k
            r15 = 0
            if (r2 == 0) goto L43
            if (r2 == r13) goto L39
            if (r2 == r12) goto L33
            if (r2 == r11) goto L2a
            if (r2 == r10) goto L25
            if (r2 != r9) goto L1d
            goto L25
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            p000.AbstractC13426uh0.m34954S(r17)
            goto Lc7
        L2a:
            java.lang.Object r2 = r0.f17349h
            Gr1 r2 = (p000.C9013Gr1) r2
            p000.AbstractC13426uh0.m34954S(r17)
            goto L9c
        L33:
            boolean r2 = r0.f17347f
            p000.AbstractC13426uh0.m34954S(r17)
            goto L7f
        L39:
            java.lang.Object r2 = r0.f17349h
            ZA0 r2 = (p000.ZA0) r2
            p000.AbstractC13426uh0.m34954S(r17)
            r3 = r17
            goto L65
        L43:
            p000.AbstractC13426uh0.m34954S(r17)
            java.lang.Object r2 = r0.f17349h
            SG r2 = (p000.InterfaceC1218SG) r2
            W r3 = new W
            s31 r7 = r0.f17352k
            r8 = 0
            long r5 = r0.f17351j
            r3.<init>(r4, r5, r7, r8)
            zZ1 r2 = p000.AbstractC13263th0.m34687G(r2, r15, r15, r3, r11)
            r0.f17349h = r2
            r0.f17348g = r13
            Dr1 r3 = r0.f17350i
            java.lang.Object r3 = r3.m1659j(r0)
            if (r3 != r1) goto L65
            goto Lc6
        L65:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            boolean r5 = r2.isActive()
            if (r5 == 0) goto La9
            r0.f17349h = r15
            r0.f17347f = r3
            r0.f17348g = r12
            java.lang.Object r2 = p000.AbstractC13426uh0.m34968k(r2, r0)
            if (r2 != r1) goto L7e
            goto Lc6
        L7e:
            r2 = r3
        L7f:
            if (r2 == 0) goto Lc7
            Fr1 r2 = new Fr1
            long r5 = r0.f17351j
            r2.<init>(r5)
            Gr1 r3 = new Gr1
            r3.<init>(r2)
            r0.f17349h = r3
            r0.f17348g = r11
            r5 = r14
            t31 r5 = (p000.C13167t31) r5
            java.lang.Object r2 = r5.m34549a(r2, r0)
            if (r2 != r1) goto L9b
            goto Lc6
        L9b:
            r2 = r3
        L9c:
            r0.f17349h = r15
            r0.f17348g = r10
            t31 r14 = (p000.C13167t31) r14
            java.lang.Object r2 = r14.m34549a(r2, r0)
            if (r2 != r1) goto Lc7
            goto Lc6
        La9:
            Fr1 r2 = r4.f49694n
            if (r2 == 0) goto Lc7
            if (r3 == 0) goto Lb5
            Gr1 r3 = new Gr1
            r3.<init>(r2)
            goto Lba
        Lb5:
            Er1 r3 = new Er1
            r3.<init>(r2)
        Lba:
            r0.f17349h = r15
            r0.f17348g = r9
            t31 r14 = (p000.C13167t31) r14
            java.lang.Object r2 = r14.m34549a(r3, r0)
            if (r2 != r1) goto Lc7
        Lc6:
            return r1
        Lc7:
            r4.f49694n = r15
            Ti2 r1 = p000.Ti2.f14964a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1525X.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
