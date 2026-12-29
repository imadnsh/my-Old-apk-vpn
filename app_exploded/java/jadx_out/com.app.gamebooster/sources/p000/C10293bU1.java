package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: bU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10293bU1 extends P32 implements Function2 {

    /* renamed from: f */
    public C8430xK f21813f;

    /* renamed from: g */
    public int f21814g;

    /* renamed from: h */
    public final /* synthetic */ RQ1 f21815h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10293bU1(RQ1 rq1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f21815h = rq1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10293bU1(this.f21815h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10293bU1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
    
        if (r1.invoke(r7, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004d, code lost:
    
        if (r7 != r0) goto L15;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0059 -> B:6:0x005c). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f21814g
            r2 = 2
            r3 = 1
            RQ1 r4 = r6.f21815h
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p000.AbstractC13426uh0.m34954S(r7)
            goto L5c
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            xK r1 = r6.f21813f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L50
        L20:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r4.f13112d
            Q71 r7 = (p000.Q71) r7
            java.lang.Object r7 = r7.f12243a
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.get()
            if (r7 <= 0) goto L6d
        L31:
            java.lang.Object r7 = r4.f13109a
            SG r7 = (p000.InterfaceC1218SG) r7
            HG r7 = r7.getCoroutineContext()
            p000.AbstractC13426uh0.m34977v(r7)
            java.lang.Object r7 = r4.f13110b
            r1 = r7
            xK r1 = (p000.C8430xK) r1
            java.lang.Object r7 = r4.f13111c
            jr r7 = (p000.C7496jr) r7
            r6.f21813f = r1
            r6.f21814g = r3
            java.lang.Object r7 = r7.mo129d(r6)
            if (r7 != r0) goto L50
            goto L5b
        L50:
            r5 = 0
            r6.f21813f = r5
            r6.f21814g = r2
            java.lang.Object r7 = r1.invoke(r7, r6)
            if (r7 != r0) goto L5c
        L5b:
            return r0
        L5c:
            java.lang.Object r7 = r4.f13112d
            Q71 r7 = (p000.Q71) r7
            java.lang.Object r7 = r7.f12243a
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.decrementAndGet()
            if (r7 != 0) goto L31
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        L6d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10293bU1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
