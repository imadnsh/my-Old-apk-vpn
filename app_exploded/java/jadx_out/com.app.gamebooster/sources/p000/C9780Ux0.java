package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Ux0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9780Ux0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f15885f;

    /* renamed from: g */
    public final /* synthetic */ XE1 f15886g;

    /* renamed from: h */
    public final /* synthetic */ XE1 f15887h;

    /* renamed from: i */
    public final /* synthetic */ C9888Wx0 f15888i;

    /* renamed from: j */
    public final /* synthetic */ long f15889j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9780Ux0(XE1 xe1, XE1 xe12, C9888Wx0 c9888Wx0, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15886g = xe1;
        this.f15887h = xe12;
        this.f15888i = c9888Wx0;
        this.f15889j = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9780Ux0(this.f15886g, this.f15887h, this.f15888i, this.f15889j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9780Ux0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0033, code lost:
    
        if (p000.AbstractC10188ap2.m10474c(r9) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005c, code lost:
    
        if (p000.FB1.m2152Y(r7, r9) == r1) goto L25;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            Wx0 r0 = r9.f15888i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r9.f15885f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1e
            if (r2 == r4) goto L1a
            if (r2 != r3) goto L12
            p000.AbstractC13426uh0.m34954S(r10)
            goto L5f
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1a:
            p000.AbstractC13426uh0.m34954S(r10)
            goto L36
        L1e:
            p000.AbstractC13426uh0.m34954S(r10)
            XE1 r10 = r9.f15886g
            long r5 = r10.f17533a
            XE1 r10 = r9.f15887h
            long r7 = r10.f17533a
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 < 0) goto L51
            r9.f15885f = r4
            java.lang.Object r10 = p000.AbstractC10188ap2.m10474c(r9)
            if (r10 != r1) goto L36
            goto L5e
        L36:
            long r1 = r9.f15889j
            mb r10 = r0.f17320b
            java.lang.Object r10 = r10.f52588c
            yQ r10 = (p000.C8500yQ) r10
            a9 r3 = new a9
            r4 = 1
            r3.<init>(r1, r4)
            r10.m36086e(r3)
            java.lang.Object r10 = r0.f17321c
            monitor-enter(r10)
            r0.f17323e = r1     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r10)
            goto L78
        L4e:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        L51:
            long r7 = r7 - r5
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r7 / r4
            r9.f15885f = r3
            java.lang.Object r10 = p000.FB1.m2152Y(r7, r9)
            if (r10 != r1) goto L5f
        L5e:
            return r1
        L5f:
            long r1 = java.lang.System.nanoTime()
            mb r10 = r0.f17320b
            java.lang.Object r10 = r10.f52588c
            yQ r10 = (p000.C8500yQ) r10
            a9 r3 = new a9
            r4 = 1
            r3.<init>(r1, r4)
            r10.m36086e(r3)
            java.lang.Object r10 = r0.f17321c
            monitor-enter(r10)
            r0.f17323e = r1     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r10)
        L78:
            Ti2 r10 = p000.Ti2.f14964a
            return r10
        L7b:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9780Ux0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
