package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: rK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8017rK extends P32 implements Function2 {

    /* renamed from: f */
    public Object f56062f;

    /* renamed from: g */
    public int f56063g;

    /* renamed from: h */
    public /* synthetic */ boolean f56064h;

    /* renamed from: i */
    public final /* synthetic */ C0022AK f56065i;

    /* renamed from: j */
    public final /* synthetic */ int f56066j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8017rK(C0022AK c0022ak, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f56065i = c0022ak;
        this.f56066j = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8017rK c8017rK = new C8017rK(this.f56065i, this.f56066j, interfaceC8489yF);
        c8017rK.f56064h = ((Boolean) obj).booleanValue();
        return c8017rK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C8017rK) create(bool, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x002f, code lost:
    
        if (r7 == r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0055  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f56063g
            AK r2 = r6.f56065i
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            java.lang.Object r0 = r6.f56062f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L45
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            boolean r1 = r6.f56064h
            p000.AbstractC13426uh0.m34954S(r7)
            goto L32
        L22:
            p000.AbstractC13426uh0.m34954S(r7)
            boolean r1 = r6.f56064h
            r6.f56064h = r1
            r6.f56063g = r4
            java.lang.Object r7 = r2.m145i(r6)
            if (r7 != r0) goto L32
            goto L42
        L32:
            if (r1 == 0) goto L4c
            VU1 r1 = r2.m143g()
            r6.f56062f = r7
            r6.f56063g = r3
            java.lang.Integer r1 = r1.m7631a()
            if (r1 != r0) goto L43
        L42:
            return r0
        L43:
            r0 = r7
            r7 = r1
        L45:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto L51
        L4c:
            int r0 = r6.f56066j
            r5 = r0
            r0 = r7
            r7 = r5
        L51:
            tJ r1 = new tJ
            if (r0 == 0) goto L5a
            int r2 = r0.hashCode()
            goto L5b
        L5a:
            r2 = 0
        L5b:
            r1.<init>(r0, r2, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8017rK.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
