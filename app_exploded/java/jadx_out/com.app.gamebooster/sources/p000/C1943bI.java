package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: bI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1943bI extends P32 implements Function2 {

    /* renamed from: f */
    public int f21733f;

    /* renamed from: g */
    public final /* synthetic */ ZA0 f21734g;

    /* renamed from: h */
    public final /* synthetic */ C6423dI f21735h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1943bI(ZA0 za0, C6423dI c6423dI, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f21734g = za0;
        this.f21735h = c6423dI;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1943bI(this.f21734g, this.f21735h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C1943bI) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        if (p000.FB1.m2152Y(500, r11) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0045, code lost:
    
        if (p000.AbstractC13426uh0.m34968k(r12, r11) == r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:9:0x006e). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r11.f21733f
            r2 = 0
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            dI r10 = r11.f21735h
            if (r1 == 0) goto L38
            if (r1 == r9) goto L34
            if (r1 == r8) goto L2b
            if (r1 == r7) goto L27
            if (r1 != r6) goto L1f
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L1d
            goto L6e
        L1d:
            r12 = move-exception
            goto L74
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L27:
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L1d
            goto L60
        L2b:
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L1d
            kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1d
            r12.<init>()     // Catch: java.lang.Throwable -> L1d
            throw r12     // Catch: java.lang.Throwable -> L1d
        L34:
            p000.AbstractC13426uh0.m34954S(r12)
            goto L48
        L38:
            p000.AbstractC13426uh0.m34954S(r12)
            ZA0 r12 = r11.f21734g
            if (r12 == 0) goto L48
            r11.f21733f = r9
            java.lang.Object r12 = p000.AbstractC13426uh0.m34968k(r12, r11)
            if (r12 != r0) goto L48
            goto L6d
        L48:
            Kl1 r12 = r10.f43302c     // Catch: java.lang.Throwable -> L1d
            r12.m4182i(r5)     // Catch: java.lang.Throwable -> L1d
            boolean r12 = r10.f43300a     // Catch: java.lang.Throwable -> L1d
            if (r12 != 0) goto L57
            r11.f21733f = r8     // Catch: java.lang.Throwable -> L1d
            p000.FB1.m2143O(r11)     // Catch: java.lang.Throwable -> L1d
            return r0
        L57:
            r11.f21733f = r7     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r12 = p000.FB1.m2152Y(r3, r11)     // Catch: java.lang.Throwable -> L1d
            if (r12 != r0) goto L60
            goto L6d
        L60:
            Kl1 r12 = r10.f43302c     // Catch: java.lang.Throwable -> L1d
            r12.m4182i(r2)     // Catch: java.lang.Throwable -> L1d
            r11.f21733f = r6     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r12 = p000.FB1.m2152Y(r3, r11)     // Catch: java.lang.Throwable -> L1d
            if (r12 != r0) goto L6e
        L6d:
            return r0
        L6e:
            Kl1 r12 = r10.f43302c     // Catch: java.lang.Throwable -> L1d
            r12.m4182i(r5)     // Catch: java.lang.Throwable -> L1d
            goto L57
        L74:
            Kl1 r0 = r10.f43302c
            r0.m4182i(r2)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1943bI.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
