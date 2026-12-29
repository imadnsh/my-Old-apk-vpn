package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Ol2 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public Object[] f11119f;

    /* renamed from: g */
    public long[] f11120g;

    /* renamed from: h */
    public int f11121h;

    /* renamed from: i */
    public int f11122i;

    /* renamed from: j */
    public int f11123j;

    /* renamed from: k */
    public int f11124k;

    /* renamed from: l */
    public long f11125l;

    /* renamed from: m */
    public int f11126m;

    /* renamed from: n */
    public /* synthetic */ Object f11127n;

    /* renamed from: o */
    public final /* synthetic */ C10064a22 f11128o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ol2(C10064a22 c10064a22, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f11128o = c10064a22;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Ol2 ol2 = new Ol2(this.f11128o, interfaceC8489yF);
        ol2.f11127n = obj;
        return ol2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Ol2) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0051 -> B:14:0x0095). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0053 -> B:6:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006d -> B:5:0x008c). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f11126m
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2c
            if (r2 != r5) goto L24
            int r2 = r0.f11124k
            int r6 = r0.f11123j
            long r7 = r0.f11125l
            int r9 = r0.f11122i
            int r10 = r0.f11121h
            long[] r11 = r0.f11120g
            java.lang.Object[] r12 = r0.f11119f
            java.lang.Object r13 = r0.f11127n
            rQ1 r13 = (p000.AbstractC12897rQ1) r13
            p000.AbstractC13426uh0.m34954S(r21)
            goto L8c
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2c:
            p000.AbstractC13426uh0.m34954S(r21)
            java.lang.Object r2 = r0.f11127n
            rQ1 r2 = (p000.AbstractC12897rQ1) r2
            a22 r6 = r0.f11128o
            java.lang.Object r6 = r6.f19781b
            O31 r6 = (p000.O31) r6
            java.lang.Object[] r7 = r6.f10620c
            long[] r6 = r6.f10618a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L9a
            r9 = r3
        L43:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L95
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = r3
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L64:
            if (r2 >= r6) goto L8f
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L8c
            int r3 = r9 << 3
            int r3 = r3 + r2
            r3 = r12[r3]
            r0.f11127n = r13
            r0.f11119f = r12
            r0.f11120g = r11
            r0.f11121h = r10
            r0.f11122i = r9
            r0.f11125l = r7
            r0.f11123j = r6
            r0.f11124k = r2
            r0.f11126m = r5
            r13.mo33531b(r0, r3)
            TG r2 = p000.EnumC1281TG.f14601a
            return r1
        L8c:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L64
        L8f:
            if (r6 != r4) goto L9a
            r8 = r10
            r6 = r11
            r7 = r12
            r2 = r13
        L95:
            if (r9 == r8) goto L9a
            int r9 = r9 + 1
            goto L43
        L9a:
            Ti2 r1 = p000.Ti2.f14964a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Ol2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
