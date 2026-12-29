package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DW1 extends P32 implements Function2 {

    /* renamed from: f */
    public VE1 f2710f;

    /* renamed from: g */
    public int f2711g;

    /* renamed from: h */
    public final /* synthetic */ GW1 f2712h;

    /* renamed from: i */
    public final /* synthetic */ float f2713i;

    /* renamed from: j */
    public final /* synthetic */ Function1 f2714j;

    /* renamed from: k */
    public final /* synthetic */ FN1 f2715k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DW1(GW1 gw1, float f, Function1 function1, FN1 fn1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2712h = gw1;
        this.f2713i = f;
        this.f2714j = function1;
        this.f2715k = fn1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new DW1(this.f2712h, this.f2713i, this.f2714j, this.f2715k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DW1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        if (r1 == r7) goto L22;
     */
    /* JADX WARN: Type inference failed for: r4v1, types: [CW1] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            GW1 r0 = r12.f2712h
            LW1 r6 = r0.f5046a
            TG r7 = p000.EnumC1281TG.f14601a
            int r1 = r12.f2711g
            r8 = 0
            r9 = 2
            r2 = 1
            kotlin.jvm.functions.Function1 r10 = r12.f2714j
            if (r1 == 0) goto L27
            if (r1 == r2) goto L1f
            if (r1 != r9) goto L17
            p000.AbstractC13426uh0.m34954S(r13)
            return r13
        L17:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1f:
            VE1 r1 = r12.f2710f
            p000.AbstractC13426uh0.m34954S(r13)
            r11 = r1
            r1 = r13
            goto L74
        L27:
            p000.AbstractC13426uh0.m34954S(r13)
            kM r1 = r0.f5047b
            r90 r1 = r1.f50784a
            float r3 = r12.f2713i
            float r1 = r1.mo1247k(r8, r3)
            float r1 = r6.mo4414b(r3, r1)
            boolean r4 = java.lang.Float.isNaN(r1)
            if (r4 == 0) goto L43
            java.lang.String r4 = "calculateApproachOffset returned NaN. Please use a valid value."
            p000.AbstractC13634vw0.m35246c(r4)
        L43:
            VE1 r11 = new VE1
            r11.<init>()
            float r1 = java.lang.Math.abs(r1)
            float r3 = java.lang.Math.signum(r3)
            float r3 = r3 * r1
            r11.f16160a = r3
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r3)
            r10.invoke(r1)
            float r1 = r11.f16160a
            CW1 r4 = new CW1
            r3 = 0
            r4.<init>()
            r12.f2710f = r11
            r12.f2711g = r2
            r2 = r1
            FN1 r1 = r12.f2715k
            float r3 = r12.f2713i
            r5 = r12
            java.lang.Object r1 = p000.GW1.m2651a(r0, r1, r2, r3, r4, r5)
            if (r1 != r7) goto L74
            goto Lb0
        L74:
            jd r1 = (p000.C7482jd) r1
            java.lang.Object r2 = r1.m31637b()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = r6.mo4413a(r2)
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 == 0) goto L8f
            java.lang.String r3 = "calculateSnapOffset returned NaN. Please use a valid value."
            p000.AbstractC13634vw0.m35246c(r3)
        L8f:
            r11.f16160a = r2
            r3 = 30
            jd r3 = p000.LV1.m4397o(r1, r8, r8, r3)
            MY1 r4 = r0.f5048c
            CW1 r0 = new CW1
            r1 = 1
            r0.<init>()
            r1 = 0
            r12.f2710f = r1
            r12.f2711g = r9
            r1 = r0
            FN1 r0 = r12.f2715k
            r5 = r1
            r1 = r2
            r6 = r12
            java.lang.Object r0 = p000.KW1.m4142b(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto Lb1
        Lb0:
            return r7
        Lb1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.DW1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
