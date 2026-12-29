package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: zP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14197zP1 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f61818f;

    /* renamed from: g */
    public /* synthetic */ Object f61819g;

    /* renamed from: h */
    public final /* synthetic */ Function1 f61820h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14197zP1(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61820h = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C14197zP1 c14197zP1 = new C14197zP1(this.f61820h, interfaceC8489yF);
        c14197zP1.f61819g = obj;
        return c14197zP1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C14197zP1) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002f -> B:5:0x0032). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r5.f61818f
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r5.f61819g
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r6)
            goto L32
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            p000.AbstractC13426uh0.m34954S(r6)
            java.lang.Object r6 = r5.f61819g
            ql r6 = (p000.InterfaceC7978ql) r6
        L20:
            Np1 r1 = p000.EnumC9387Np1.f10455a
            r5.f61819g = r6
            r5.f61818f = r2
            X32 r6 = (p000.X32) r6
            java.lang.Object r1 = r6.m8119c(r1, r5)
            if (r1 != r0) goto L2f
            return r0
        L2f:
            r4 = r1
            r1 = r6
            r6 = r4
        L32:
            Lp1 r6 = (p000.C9279Lp1) r6
            boolean r6 = p000.AbstractC12602pe0.m33329D(r6)
            r6 = r6 ^ r2
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            kotlin.jvm.functions.Function1 r3 = r5.f61820h
            r3.invoke(r6)
            r6 = r1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14197zP1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
