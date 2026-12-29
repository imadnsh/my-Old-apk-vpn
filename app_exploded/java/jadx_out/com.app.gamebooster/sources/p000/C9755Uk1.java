package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Uk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9755Uk1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f15696f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC9917Xk1 f15697g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9755Uk1(AbstractC9917Xk1 abstractC9917Xk1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15697g = abstractC9917Xk1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9755Uk1(this.f15697g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9755Uk1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f15696f;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f15696f = 1;
            Object mo2272b = this.f15697g.mo2272b(Z31.f18970a, new C14031yN1(2, null), this);
            if (mo2272b != enumC1281TG) {
                mo2272b = ti2;
            }
            if (mo2272b == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return ti2;
    }
}
