package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZI1 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f19149f;

    /* renamed from: g */
    public /* synthetic */ Object f19150g;

    /* renamed from: h */
    public final /* synthetic */ Function1 f19151h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZI1(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f19151h = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        ZI1 zi1 = new ZI1(this.f19151h, interfaceC8489yF);
        zi1.f19150g = obj;
        return zi1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ZI1) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r6 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
    
        if (r6 == r0) goto L15;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r5.f19149f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p000.AbstractC13426uh0.m34954S(r6)
            goto L54
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            java.lang.Object r1 = r5.f19150g
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r6)
            goto L33
        L20:
            p000.AbstractC13426uh0.m34954S(r6)
            java.lang.Object r6 = r5.f19150g
            r1 = r6
            ql r1 = (p000.InterfaceC7978ql) r1
            r5.f19150g = r1
            r5.f19149f = r3
            java.lang.Object r6 = p000.AbstractC10379bz0.m10854f(r1, r5)
            if (r6 != r0) goto L33
            goto L53
        L33:
            Up1 r6 = (p000.C9765Up1) r6
            r6.m7423a()
            long r3 = r6.f15746c
            sd1 r6 = new sd1
            r6.<init>(r3)
            kotlin.jvm.functions.Function1 r3 = r5.f19151h
            r3.invoke(r6)
            r6 = 0
            r5.f19150g = r6
            r5.f19149f = r2
            uW r6 = p000.AbstractC10402c62.f22264a
            Np1 r6 = p000.EnumC9387Np1.f10456b
            java.lang.Object r6 = p000.AbstractC10402c62.m10991h(r1, r6, r5)
            if (r6 != r0) goto L54
        L53:
            return r0
        L54:
            Up1 r6 = (p000.C9765Up1) r6
            if (r6 == 0) goto L5b
            r6.m7423a()
        L5b:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZI1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
