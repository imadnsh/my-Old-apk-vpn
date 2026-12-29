package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: m82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12039m82 extends P32 implements Function2 {

    /* renamed from: f */
    public int f52145f;

    /* renamed from: g */
    public final /* synthetic */ C9385No1 f52146g;

    /* renamed from: h */
    public final /* synthetic */ String f52147h;

    /* renamed from: i */
    public final /* synthetic */ long f52148i;

    /* renamed from: j */
    public final /* synthetic */ C13512v92 f52149j;

    /* renamed from: k */
    public final /* synthetic */ C12694q82 f52150k;

    /* renamed from: l */
    public final /* synthetic */ InterfaceC13578vd1 f52151l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12039m82(C9385No1 c9385No1, String str, long j, C13512v92 c13512v92, C12694q82 c12694q82, InterfaceC13578vd1 interfaceC13578vd1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f52146g = c9385No1;
        this.f52147h = str;
        this.f52148i = j;
        this.f52149j = c13512v92;
        this.f52150k = c12694q82;
        this.f52151l = interfaceC13578vd1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12039m82(this.f52146g, this.f52147h, this.f52148i, this.f52149j, this.f52150k, this.f52151l, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12039m82) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046 A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f52145f
            java.lang.String r7 = r8.f52147h
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p000.AbstractC13426uh0.m34954S(r9)
            goto L47
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L17:
            p000.AbstractC13426uh0.m34954S(r9)
            r8.f52145f = r2
            No1 r6 = r8.f52146g
            r6.getClass()
            int r9 = r7.length()
            r1 = 0
            if (r9 != 0) goto L29
            goto L31
        L29:
            long r3 = r8.f52148i
            boolean r9 = p000.C13512v92.m35088c(r3)
            if (r9 == 0) goto L33
        L31:
            r9 = r1
            goto L44
        L33:
            Mo1 r2 = new Mo1
            r5 = 0
            r2.<init>(r3, r5, r6, r7)
            HG r9 = r6.f10440a
            Ko1 r3 = new Ko1
            r3.<init>(r6, r2, r1)
            java.lang.Object r9 = p000.AbstractC13263th0.m34711c0(r9, r3, r8)
        L44:
            if (r9 != r0) goto L47
            return r0
        L47:
            v92 r9 = (p000.C13512v92) r9
            Ti2 r0 = p000.Ti2.f14964a
            if (r9 == 0) goto L9b
            long r1 = r9.f58877a
            r9 = 32
            long r3 = r1 >> r9
            int r9 = (int) r3
            vd1 r3 = r8.f52151l
            int r9 = r3.mo237A(r9)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r1 = (int) r1
            int r1 = r3.mo237A(r1)
            long r1 = p000.AbstractC10369bv2.m10785g(r9, r1)
            v92 r9 = r8.f52149j
            boolean r9 = p000.C13512v92.m35086a(r1, r9)
            if (r9 != 0) goto L9b
            q82 r9 = r8.f52150k
            B82 r4 = r9.m33491n()
            wd r4 = r4.f882a
            java.lang.String r4 = r4.f59823b
            boolean r4 = p000.AbstractC10379bz0.m10859k(r4, r7)
            if (r4 == 0) goto L9b
            vd1 r4 = r9.f55336b
            if (r3 != r4) goto L9b
            kotlin.jvm.functions.Function1 r3 = r9.f55337c
            B82 r4 = r9.m33491n()
            wd r4 = r4.f882a
            B82 r4 = p000.C12694q82.m33481e(r4, r1)
            r3.invoke(r4)
            v92 r3 = new v92
            r3.<init>(r1)
            r9.f55357w = r3
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12039m82.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
