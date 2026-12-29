package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ML0 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public C9765Up1 f9295f;

    /* renamed from: g */
    public C9765Up1 f9296g;

    /* renamed from: h */
    public int f9297h;

    /* renamed from: i */
    public /* synthetic */ Object f9298i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC9917Xk1 f9299j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ML0(AbstractC9917Xk1 abstractC9917Xk1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9299j = abstractC9917Xk1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        ML0 ml0 = new ML0(this.f9299j, interfaceC8489yF);
        ml0.f9298i = obj;
        return ml0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ML0) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        if (r13 == r0) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0079  */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0068 -> B:6:0x006b). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.f9297h
            Xk1 r2 = r12.f9299j
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L23
            if (r1 != r3) goto L1b
            Up1 r1 = r12.f9296g
            Up1 r5 = r12.f9295f
            java.lang.Object r6 = r12.f9298i
            ql r6 = (p000.InterfaceC7978ql) r6
            p000.AbstractC13426uh0.m34954S(r13)
            goto L6b
        L1b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L23:
            java.lang.Object r1 = r12.f9298i
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r13)
            goto L40
        L2b:
            p000.AbstractC13426uh0.m34954S(r13)
            java.lang.Object r13 = r12.f9298i
            r1 = r13
            ql r1 = (p000.InterfaceC7978ql) r1
            Np1 r13 = p000.EnumC9387Np1.f10455a
            r12.f9298i = r1
            r12.f9297h = r5
            java.lang.Object r13 = p000.AbstractC10402c62.m10985b(r1, r4, r13, r12)
            if (r13 != r0) goto L40
            goto L67
        L40:
            Up1 r13 = (p000.C9765Up1) r13
            Ol1 r5 = r2.f17951c
            sd1 r6 = new sd1
            r7 = 0
            r6.<init>(r7)
            r5.setValue(r6)
            r5 = 0
            r11 = r5
            r5 = r13
            r13 = r1
            r1 = r11
        L53:
            if (r1 != 0) goto L94
            Np1 r6 = p000.EnumC9387Np1.f10455a
            r12.f9298i = r13
            r12.f9295f = r5
            r12.f9296g = r1
            r12.f9297h = r3
            X32 r13 = (p000.X32) r13
            java.lang.Object r6 = r13.m8119c(r6, r12)
            if (r6 != r0) goto L68
        L67:
            return r0
        L68:
            r11 = r6
            r6 = r13
            r13 = r11
        L6b:
            Lp1 r13 = (p000.C9279Lp1) r13
            java.lang.Object r7 = r13.f8964a
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r9 = r4
        L77:
            if (r9 >= r8) goto L8a
            java.lang.Object r10 = r7.get(r9)
            Up1 r10 = (p000.C9765Up1) r10
            boolean r10 = p000.AbstractC12586pY0.m33280h(r10)
            if (r10 != 0) goto L87
        L85:
            r13 = r6
            goto L53
        L87:
            int r9 = r9 + 1
            goto L77
        L8a:
            java.lang.Object r13 = r13.f8964a
            java.lang.Object r13 = r13.get(r4)
            r1 = r13
            Up1 r1 = (p000.C9765Up1) r1
            goto L85
        L94:
            long r0 = r1.f15746c
            long r3 = r5.f15746c
            long r0 = p000.C13089sd1.m34281f(r0, r3)
            Ol1 r13 = r2.f17951c
            sd1 r2 = new sd1
            r2.<init>(r0)
            r13.setValue(r2)
            Ti2 r13 = p000.Ti2.f14964a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ML0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
