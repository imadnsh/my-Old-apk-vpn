package p000;

import com.app.gamebooster.BridgeModule;
import com.app.gamebooster.SoftrouterService;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Eq2 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ Nq2 f3762f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Eq2(Nq2 nq2, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f3762f = nq2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new Eq2(this.f3762f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Eq2 eq2 = (Eq2) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        eq2.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        ((SoftrouterService) this.f3762f.f10469a).getClass();
        BridgeModule.sendEvent(AbstractC1676ZI.f19137b, "onConnectionLost");
        return Ti2.f14964a;
    }
}
