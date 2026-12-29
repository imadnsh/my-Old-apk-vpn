package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MT0 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public C9765Up1 f9365f;

    /* renamed from: g */
    public int f9366g;

    /* renamed from: h */
    public /* synthetic */ Object f9367h;

    /* renamed from: i */
    public final /* synthetic */ B72 f9368i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MT0(B72 b72, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9368i = b72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        MT0 mt0 = new MT0(this.f9368i, interfaceC8489yF);
        mt0.f9367h = obj;
        return mt0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MT0) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        if (r13 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0038, code lost:
    
        if (r13 == r0) goto L16;
     */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004e -> B:6:0x0051). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.f9366g
            B72 r2 = r12.f9368i
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            Up1 r1 = r12.f9365f
            java.lang.Object r4 = r12.f9367h
            ql r4 = (p000.InterfaceC7978ql) r4
            p000.AbstractC13426uh0.m34954S(r13)
            goto L51
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            java.lang.Object r1 = r12.f9367h
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r13)
            goto L3b
        L28:
            p000.AbstractC13426uh0.m34954S(r13)
            java.lang.Object r13 = r12.f9367h
            r1 = r13
            ql r1 = (p000.InterfaceC7978ql) r1
            r12.f9367h = r1
            r12.f9366g = r4
            java.lang.Object r13 = p000.AbstractC10402c62.m10986c(r1, r12, r3)
            if (r13 != r0) goto L3b
            goto L50
        L3b:
            Up1 r13 = (p000.C9765Up1) r13
            long r4 = r13.f15746c
            r2.mo448b()
            r4 = r1
            r1 = r13
        L44:
            r12.f9367h = r4
            r12.f9365f = r1
            r12.f9366g = r3
            java.lang.Object r13 = p000.InterfaceC7978ql.m33680D(r4, r12)
            if (r13 != r0) goto L51
        L50:
            return r0
        L51:
            Lp1 r13 = (p000.C9279Lp1) r13
            java.lang.Object r13 = r13.f8964a
            r5 = r13
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r6 = 0
        L5d:
            if (r6 >= r5) goto L77
            java.lang.Object r7 = r13.get(r6)
            Up1 r7 = (p000.C9765Up1) r7
            long r8 = r7.f15744a
            long r10 = r1.f15744a
            boolean r8 = p000.Y51.m8438w(r8, r10)
            if (r8 == 0) goto L74
            boolean r7 = r7.f15747d
            if (r7 == 0) goto L74
            goto L44
        L74:
            int r6 = r6 + 1
            goto L5d
        L77:
            r2.mo449c()
            Ti2 r13 = p000.Ti2.f14964a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.MT0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
