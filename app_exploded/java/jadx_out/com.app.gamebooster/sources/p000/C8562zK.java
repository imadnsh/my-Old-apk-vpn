package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: zK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8562zK extends P32 implements Function2 {

    /* renamed from: f */
    public WE1 f61767f;

    /* renamed from: g */
    public int f61768g;

    /* renamed from: h */
    public /* synthetic */ Object f61769h;

    /* renamed from: i */
    public final /* synthetic */ WE1 f61770i;

    /* renamed from: j */
    public final /* synthetic */ C0022AK f61771j;

    /* renamed from: k */
    public final /* synthetic */ Object f61772k;

    /* renamed from: l */
    public final /* synthetic */ boolean f61773l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8562zK(WE1 we1, C0022AK c0022ak, Object obj, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61770i = we1;
        this.f61771j = c0022ak;
        this.f61772k = obj;
        this.f61773l = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8562zK c8562zK = new C8562zK(this.f61770i, this.f61771j, this.f61772k, this.f61773l, interfaceC8489yF);
        c8562zK.f61769h = obj;
        return c8562zK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8562zK) create((E70) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r6.m1783b(r2, r7) == r0) goto L16;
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
            int r1 = r7.f61768g
            java.lang.Object r2 = r7.f61772k
            AK r3 = r7.f61771j
            WE1 r4 = r7.f61770i
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            p000.AbstractC13426uh0.m34954S(r8)
            goto L65
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            WE1 r1 = r7.f61767f
            java.lang.Object r6 = r7.f61769h
            E70 r6 = (p000.E70) r6
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4f
        L28:
            p000.AbstractC13426uh0.m34954S(r8)
            java.lang.Object r8 = r7.f61769h
            E70 r8 = (p000.E70) r8
            VU1 r1 = r3.m143g()
            r7.f61769h = r8
            r7.f61767f = r4
            r7.f61768g = r6
            Q71 r1 = r1.f16287b
            java.lang.Object r1 = r1.f12243a
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r1 = r1.incrementAndGet()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r1)
            if (r6 != r0) goto L4b
            goto L64
        L4b:
            r1 = r6
            r6 = r8
            r8 = r1
            r1 = r4
        L4f:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r1.f16818a = r8
            r8 = 0
            r7.f61769h = r8
            r7.f61767f = r8
            r7.f61768g = r5
            java.lang.Object r8 = r6.m1783b(r2, r7)
            if (r8 != r0) goto L65
        L64:
            return r0
        L65:
            boolean r8 = r7.f61773l
            if (r8 == 0) goto L7d
            Q71 r8 = r3.f162h
            tJ r0 = new tJ
            if (r2 == 0) goto L74
            int r1 = r2.hashCode()
            goto L75
        L74:
            r1 = 0
        L75:
            int r3 = r4.f16818a
            r0.<init>(r2, r1, r3)
            r8.m5889K(r0)
        L7d:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8562zK.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
