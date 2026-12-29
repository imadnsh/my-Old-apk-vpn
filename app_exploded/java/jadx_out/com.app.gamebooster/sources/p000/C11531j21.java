package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: j21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11531j21 extends P32 implements Function2 {

    /* renamed from: f */
    public int f49720f;

    /* renamed from: g */
    public /* synthetic */ Object f49721g;

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11531j21 c11531j21 = new C11531j21(2, interfaceC8489yF);
        c11531j21.f49721g = obj;
        return c11531j21;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11531j21) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC1218SG interfaceC1218SG;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f49720f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            interfaceC1218SG = (InterfaceC1218SG) this.f49721g;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1218SG = (InterfaceC1218SG) this.f49721g;
            AbstractC13426uh0.m34954S(obj);
        }
        while (AbstractC13426uh0.m34939C(interfaceC1218SG.getCoroutineContext())) {
            SB0 sb0 = new SB0(13);
            this.f49721g = interfaceC1218SG;
            this.f49720f = 1;
            if (IK1.m3480e0(get$context()).mo4880i(sb0, this) == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return Ti2.f14964a;
    }
}
