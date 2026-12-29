package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: q9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7940q9 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f55361f;

    /* renamed from: g */
    public /* synthetic */ Object f55362g;

    /* renamed from: h */
    public final /* synthetic */ C8083s9 f55363h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7940q9(C8083s9 c8083s9, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f55363h = c8083s9;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C7940q9 c7940q9 = new C7940q9(this.f55363h, interfaceC8489yF);
        c7940q9.f55362g = obj;
        return c7940q9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7940q9) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004b, code lost:
    
        if (r12 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0036, code lost:
    
        if (r12 == r0) goto L16;
     */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x004b -> B:6:0x004e). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r11.f55361f
            r2 = 2
            s9 r3 = r11.f55363h
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r1 = r11.f55362g
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r12)
            goto L4e
        L16:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1e:
            java.lang.Object r1 = r11.f55362g
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r12)
            goto L39
        L26:
            p000.AbstractC13426uh0.m34954S(r12)
            java.lang.Object r12 = r11.f55362g
            r1 = r12
            ql r1 = (p000.InterfaceC7978ql) r1
            r11.f55362g = r1
            r11.f55361f = r4
            java.lang.Object r12 = p000.AbstractC10402c62.m10986c(r1, r11, r2)
            if (r12 != r0) goto L39
            goto L4d
        L39:
            Up1 r12 = (p000.C9765Up1) r12
            long r4 = r12.f15744a
            r3.f56735h = r4
            long r4 = r12.f15746c
            r3.f56729b = r4
        L43:
            r11.f55362g = r1
            r11.f55361f = r2
            java.lang.Object r12 = p000.InterfaceC7978ql.m33680D(r1, r11)
            if (r12 != r0) goto L4e
        L4d:
            return r0
        L4e:
            Lp1 r12 = (p000.C9279Lp1) r12
            java.lang.Object r12 = r12.f8964a
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r12.size()
            r4.<init>(r5)
            r5 = r12
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r6 = 0
            r7 = r6
        L64:
            if (r7 >= r5) goto L77
            java.lang.Object r8 = r12.get(r7)
            r9 = r8
            Up1 r9 = (p000.C9765Up1) r9
            boolean r9 = r9.f15747d
            if (r9 == 0) goto L74
            r4.add(r8)
        L74:
            int r7 = r7 + 1
            goto L64
        L77:
            int r12 = r4.size()
        L7b:
            if (r6 >= r12) goto L92
            java.lang.Object r5 = r4.get(r6)
            r7 = r5
            Up1 r7 = (p000.C9765Up1) r7
            long r7 = r7.f15744a
            long r9 = r3.f56735h
            boolean r7 = p000.Y51.m8438w(r7, r9)
            if (r7 == 0) goto L8f
            goto L93
        L8f:
            int r6 = r6 + 1
            goto L7b
        L92:
            r5 = 0
        L93:
            Up1 r5 = (p000.C9765Up1) r5
            if (r5 != 0) goto L9e
            java.lang.Object r12 = p000.AbstractC8207tz.m34797S0(r4)
            r5 = r12
            Up1 r5 = (p000.C9765Up1) r5
        L9e:
            if (r5 == 0) goto La8
            long r6 = r5.f15744a
            r3.f56735h = r6
            long r5 = r5.f15746c
            r3.f56729b = r5
        La8:
            boolean r12 = r4.isEmpty()
            if (r12 == 0) goto L43
            r0 = -1
            r3.f56735h = r0
            Ti2 r12 = p000.Ti2.f14964a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7940q9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
