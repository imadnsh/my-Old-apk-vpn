package p000;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: CJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0153CJ extends P32 implements Function2 {

    /* renamed from: f */
    public int f1779f;

    /* renamed from: g */
    public /* synthetic */ Object f1780g;

    /* renamed from: h */
    public final /* synthetic */ List f1781h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0153CJ(List list, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f1781h = list;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0153CJ c0153cj = new C0153CJ(this.f1781h, interfaceC8489yF);
        c0153cj.f1780g = obj;
        return c0153cj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0153CJ) create((C1480WJ) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f1779f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1480WJ c1480wj = (C1480WJ) this.f1780g;
            this.f1779f = 1;
            if (AbstractC9028Gz0.m2896u(this.f1781h, c1480wj, this) == enumC1281TG) {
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
