package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZG0 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public Object[] f19119f;

    /* renamed from: g */
    public long[] f19120g;

    /* renamed from: h */
    public int f19121h;

    /* renamed from: i */
    public int f19122i;

    /* renamed from: j */
    public int f19123j;

    /* renamed from: k */
    public int f19124k;

    /* renamed from: l */
    public long f19125l;

    /* renamed from: m */
    public int f19126m;

    /* renamed from: n */
    public /* synthetic */ Object f19127n;

    /* renamed from: o */
    public final /* synthetic */ C12834r10 f19128o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZG0(C12834r10 c12834r10, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f19128o = c12834r10;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        ZG0 zg0 = new ZG0(this.f19128o, interfaceC8489yF);
        zg0.f19127n = obj;
        return zg0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ZG0) create((AbstractC12897rQ1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:14:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0051 -> B:6:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006b -> B:5:0x008a). Please report as a decompilation issue!!! */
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
            int r2 = r0.f19126m
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2c
            if (r2 != r5) goto L24
            int r2 = r0.f19124k
            int r6 = r0.f19123j
            long r7 = r0.f19125l
            int r9 = r0.f19122i
            int r10 = r0.f19121h
            long[] r11 = r0.f19120g
            java.lang.Object[] r12 = r0.f19119f
            java.lang.Object r13 = r0.f19127n
            rQ1 r13 = (p000.AbstractC12897rQ1) r13
            p000.AbstractC13426uh0.m34954S(r21)
            goto L8a
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2c:
            p000.AbstractC13426uh0.m34954S(r21)
            java.lang.Object r2 = r0.f19127n
            rQ1 r2 = (p000.AbstractC12897rQ1) r2
            r10 r6 = r0.f19128o
            O31 r6 = r6.f55906b
            java.lang.Object[] r7 = r6.f10619b
            long[] r6 = r6.f10618a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L98
            r9 = r3
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L93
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
        L62:
            if (r2 >= r6) goto L8d
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L8a
            int r3 = r9 << 3
            int r3 = r3 + r2
            r3 = r12[r3]
            r0.f19127n = r13
            r0.f19119f = r12
            r0.f19120g = r11
            r0.f19121h = r10
            r0.f19122i = r9
            r0.f19125l = r7
            r0.f19123j = r6
            r0.f19124k = r2
            r0.f19126m = r5
            r13.mo33531b(r0, r3)
            TG r2 = p000.EnumC1281TG.f14601a
            return r1
        L8a:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L62
        L8d:
            if (r6 != r4) goto L98
            r8 = r10
            r6 = r11
            r7 = r12
            r2 = r13
        L93:
            if (r9 == r8) goto L98
            int r9 = r9 + 1
            goto L41
        L98:
            Ti2 r1 = p000.Ti2.f14964a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZG0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
