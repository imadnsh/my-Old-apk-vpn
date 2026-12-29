package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: es2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10850es2 extends P32 implements Function1 {

    /* renamed from: f */
    public int f44441f;

    /* renamed from: g */
    public final /* synthetic */ String f44442g;

    /* renamed from: h */
    public final /* synthetic */ Vr2 f44443h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10850es2(String str, Vr2 vr2, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f44442g = str;
        this.f44443h = vr2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10850es2(this.f44442g, this.f44443h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10850es2) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r6.m7763j(null, r5) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        if (r6.m7763j(r1, r5) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        if (p000.Vr2.m7755b(r6, r5) == r0) goto L28;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r5.f44441f
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 == r4) goto L18
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            goto L18
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            p000.AbstractC13426uh0.m34954S(r6)
            goto L62
        L1c:
            p000.AbstractC13426uh0.m34954S(r6)
            java.lang.String r6 = r5.f44442g
            if (r6 != 0) goto L31
            Vr2 r6 = r5.f44443h
            r5.f44441f = r4
            int r1 = p000.Vr2.f16518r
            r1 = 0
            java.lang.Object r6 = r6.m7763j(r1, r5)
            if (r6 != r0) goto L62
            goto L61
        L31:
            Vr2 r1 = r5.f44443h
            java.lang.String r1 = r1.f16528j
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L57
            Vr2 r6 = r5.f44443h
            boolean r6 = r6.f16534p
            if (r6 != 0) goto L62
            Vr2 r6 = r5.f44443h
            st0 r6 = r6.f16527i
            if (r6 == 0) goto L4a
            r6.m34460h()
        L4a:
            Vr2 r6 = r5.f44443h
            java.lang.Integer r1 = r6.f16529k
            r5.f44441f = r3
            java.lang.Object r6 = r6.m7763j(r1, r5)
            if (r6 != r0) goto L62
            goto L61
        L57:
            Vr2 r6 = r5.f44443h
            r5.f44441f = r2
            java.lang.Object r6 = p000.Vr2.m7755b(r6, r5)
            if (r6 != r0) goto L62
        L61:
            return r0
        L62:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10850es2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
