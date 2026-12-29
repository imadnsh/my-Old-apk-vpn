package p000;

import androidx.compose.material.ripple.RippleNode;
import kotlin.jvm.functions.Function2;

/* renamed from: lJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11902lJ1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f51463f;

    /* renamed from: g */
    public /* synthetic */ Object f51464g;

    /* renamed from: h */
    public final /* synthetic */ RippleNode f51465h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11902lJ1(RippleNode rippleNode, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51465h = rippleNode;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11902lJ1 c11902lJ1 = new C11902lJ1(this.f51465h, interfaceC8489yF);
        c11902lJ1.f51464g = obj;
        return c11902lJ1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11902lJ1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f51463f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f51464g;
        RippleNode rippleNode = this.f51465h;
        C12577pT1 c12577pT1 = ((C13167t31) rippleNode.f20600a).f57524a;
        Q90 q90 = new Q90(8, rippleNode, interfaceC1218SG);
        this.f51463f = 1;
        c12577pT1.collect(q90, this);
        return enumC1281TG;
    }
}
