package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q31 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public C9852Wf0 f12175f;

    /* renamed from: g */
    public R31 f12176g;

    /* renamed from: h */
    public long[] f12177h;

    /* renamed from: i */
    public int f12178i;

    /* renamed from: j */
    public int f12179j;

    /* renamed from: k */
    public int f12180k;

    /* renamed from: l */
    public int f12181l;

    /* renamed from: m */
    public long f12182m;

    /* renamed from: n */
    public int f12183n;

    /* renamed from: o */
    public /* synthetic */ Object f12184o;

    /* renamed from: p */
    public final /* synthetic */ R31 f12185p;

    /* renamed from: q */
    public final /* synthetic */ C9852Wf0 f12186q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q31(R31 r31, C9852Wf0 c9852Wf0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12185p = r31;
        this.f12186q = c9852Wf0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Q31 q31 = new Q31(this.f12185p, this.f12186q, interfaceC8489yF);
        q31.f12184o = obj;
        return q31;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Q31) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:14:0x00a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0054 -> B:6:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0070 -> B:5:0x0097). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f12183n
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2f
            if (r2 != r5) goto L27
            int r2 = r0.f12181l
            int r6 = r0.f12180k
            long r7 = r0.f12182m
            int r9 = r0.f12179j
            int r10 = r0.f12178i
            long[] r11 = r0.f12177h
            R31 r12 = r0.f12176g
            Wf0 r13 = r0.f12175f
            java.lang.Object r14 = r0.f12184o
            rQ1 r14 = (p000.AbstractC12897rQ1) r14
            p000.AbstractC13426uh0.m34954S(r22)
            goto L97
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            p000.AbstractC13426uh0.m34954S(r22)
            java.lang.Object r2 = r0.f12184o
            rQ1 r2 = (p000.AbstractC12897rQ1) r2
            R31 r6 = r0.f12185p
            P31 r7 = r6.f12877b
            long[] r7 = r7.f11323a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La7
            Wf0 r9 = r0.f12186q
            r10 = r3
        L44:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto La2
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = r3
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L67:
            if (r2 >= r6) goto L9a
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.32E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L97
            int r3 = r9 << 3
            int r3 = r3 + r2
            r13.f17093b = r3
            P31 r4 = r12.f12877b
            java.lang.Object[] r4 = r4.f11324b
            r3 = r4[r3]
            r0.f12184o = r14
            r0.f12175f = r13
            r0.f12176g = r12
            r0.f12177h = r11
            r0.f12178i = r10
            r0.f12179j = r9
            r0.f12182m = r7
            r0.f12180k = r6
            r0.f12181l = r2
            r0.f12183n = r5
            r14.mo33531b(r0, r3)
            TG r2 = p000.EnumC1281TG.f14601a
            return r1
        L97:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L67
        L9a:
            if (r6 != r4) goto La7
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        La2:
            if (r10 == r8) goto La7
            int r10 = r10 + 1
            goto L44
        La7:
            Ti2 r1 = p000.Ti2.f14964a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Q31.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
