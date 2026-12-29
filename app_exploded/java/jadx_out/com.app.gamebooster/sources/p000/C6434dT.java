package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: dT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6434dT extends P32 implements Function1 {

    /* renamed from: f */
    public int f43381f;

    /* renamed from: g */
    public final /* synthetic */ C6566fT f43382g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6434dT(C6566fT c6566fT, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f43382g = c6566fT;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C6434dT(this.f43382g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C6434dT) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f43381f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC9760Un0 interfaceC9760Un0 = this.f43382g.f44984d;
            this.f43381f = 1;
            if (interfaceC9760Un0.mo958f(true, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
