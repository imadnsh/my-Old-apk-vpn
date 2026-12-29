package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X72 extends P32 implements Function2 {

    /* renamed from: f */
    public Object f17427f;

    /* renamed from: g */
    public int f17428g;

    /* renamed from: h */
    public final /* synthetic */ V31 f17429h;

    /* renamed from: i */
    public final /* synthetic */ long f17430i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13004s31 f17431j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X72(V31 v31, long j, InterfaceC13004s31 interfaceC13004s31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17429h = v31;
        this.f17430i = j;
        this.f17431j = interfaceC13004s31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new X72(this.f17429h, this.f17430i, this.f17431j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((X72) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
    
        if (((p000.C13167t31) r2).m34549a(r1, r8) == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f17428g
            s31 r2 = r8.f17431j
            r3 = 2
            r4 = 1
            V31 r5 = r8.f17429h
            if (r1 == 0) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            java.lang.Object r0 = r8.f17427f
            Fr1 r0 = (p000.C8959Fr1) r0
            p000.AbstractC13426uh0.m34954S(r9)
            goto L64
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            java.lang.Object r1 = r8.f17427f
            V31 r1 = (p000.V31) r1
            p000.AbstractC13426uh0.m34954S(r9)
            goto L49
        L28:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.Object r9 = r5.getValue()
            Fr1 r9 = (p000.C8959Fr1) r9
            if (r9 == 0) goto L4d
            Er1 r1 = new Er1
            r1.<init>(r9)
            if (r2 == 0) goto L48
            r8.f17427f = r5
            r8.f17428g = r4
            r9 = r2
            t31 r9 = (p000.C13167t31) r9
            java.lang.Object r9 = r9.m34549a(r1, r8)
            if (r9 != r0) goto L48
            goto L62
        L48:
            r1 = r5
        L49:
            r9 = 0
            r1.setValue(r9)
        L4d:
            Fr1 r9 = new Fr1
            long r6 = r8.f17430i
            r9.<init>(r6)
            if (r2 == 0) goto L65
            r8.f17427f = r9
            r8.f17428g = r3
            t31 r2 = (p000.C13167t31) r2
            java.lang.Object r1 = r2.m34549a(r9, r8)
            if (r1 != r0) goto L63
        L62:
            return r0
        L63:
            r0 = r9
        L64:
            r9 = r0
        L65:
            r5.setValue(r9)
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.X72.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
