package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: q10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12671q10 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public C12834r10 f55254f;

    /* renamed from: g */
    public long[] f55255g;

    /* renamed from: h */
    public int f55256h;

    /* renamed from: i */
    public int f55257i;

    /* renamed from: j */
    public int f55258j;

    /* renamed from: k */
    public int f55259k;

    /* renamed from: l */
    public long f55260l;

    /* renamed from: m */
    public int f55261m;

    /* renamed from: n */
    public /* synthetic */ Object f55262n;

    /* renamed from: o */
    public final /* synthetic */ C12834r10 f55263o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12671q10(C12834r10 c12834r10, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f55263o = c12834r10;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C12671q10 c12671q10 = new C12671q10(this.f55263o, interfaceC8489yF);
        c12671q10.f55262n = obj;
        return c12671q10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12671q10) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004e -> B:14:0x00a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0050 -> B:6:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006b -> B:5:0x0097). Please report as a decompilation issue!!! */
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
            int r2 = r0.f55261m
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2d
            if (r2 != r5) goto L25
            int r2 = r0.f55259k
            int r6 = r0.f55258j
            long r7 = r0.f55260l
            int r9 = r0.f55257i
            int r10 = r0.f55256h
            long[] r11 = r0.f55255g
            r10 r12 = r0.f55254f
            java.lang.Object r13 = r0.f55262n
            rQ1 r13 = (p000.AbstractC12897rQ1) r13
            p000.AbstractC13426uh0.m34954S(r21)
            goto L97
        L25:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2d:
            p000.AbstractC13426uh0.m34954S(r21)
            java.lang.Object r2 = r0.f55262n
            rQ1 r2 = (p000.AbstractC12897rQ1) r2
            r10 r6 = r0.f55263o
            O31 r7 = r6.f55906b
            long[] r7 = r7.f10618a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La5
            r9 = r3
        L40:
            r10 = r7[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto La0
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r12
            r12 = r6
            r6 = r13
            r13 = r2
            r2 = r3
            r18 = r10
            r11 = r7
            r10 = r8
            r7 = r18
        L62:
            if (r2 >= r6) goto L9a
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L97
            int r3 = r9 << 3
            int r3 = r3 + r2
            JV0 r4 = new JV0
            O31 r14 = r12.f55906b
            java.lang.Object[] r15 = r14.f10619b
            r15 = r15[r3]
            java.lang.Object[] r14 = r14.f10620c
            r3 = r14[r3]
            r4.<init>(r5, r15, r3)
            r0.f55262n = r13
            r0.f55254f = r12
            r0.f55255g = r11
            r0.f55256h = r10
            r0.f55257i = r9
            r0.f55260l = r7
            r0.f55258j = r6
            r0.f55259k = r2
            r0.f55261m = r5
            r13.mo33531b(r0, r4)
            TG r2 = p000.EnumC1281TG.f14601a
            return r1
        L97:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L62
        L9a:
            if (r6 != r4) goto La5
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r13
        La0:
            if (r9 == r8) goto La5
            int r9 = r9 + 1
            goto L40
        La5:
            Ti2 r1 = p000.Ti2.f14964a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12671q10.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
