package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: yW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8510yW extends P32 implements Function2 {

    /* renamed from: f */
    public int f61222f;

    /* renamed from: g */
    public /* synthetic */ Object f61223g;

    /* renamed from: h */
    public final /* synthetic */ C8575zW f61224h;

    /* renamed from: i */
    public final /* synthetic */ C1557XV f61225i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8510yW(C8575zW c8575zW, C1557XV c1557xv, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61224h = c8575zW;
        this.f61225i = c1557xv;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8510yW c8510yW = new C8510yW(this.f61224h, this.f61225i, interfaceC8489yF);
        c8510yW.f61223g = obj;
        return c8510yW;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8510yW) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f61222f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f61223g;
            C8575zW c8575zW = this.f61224h;
            InterfaceC9040He0 interfaceC9040He0 = c8575zW.f61858y;
            long m34752f = C13280tm2.m34752f(c8575zW.f61859z ? -1.0f : 1.0f, this.f61225i.f17706a);
            EnumC8937Fg1 enumC8937Fg1 = c8575zW.f61855v;
            C8241uW c8241uW = AbstractC8307vW.f59088a;
            Float f = new Float(enumC8937Fg1 == EnumC8937Fg1.f4454a ? C13280tm2.m34749c(m34752f) : C13280tm2.m34748b(m34752f));
            this.f61222f = 1;
            if (interfaceC9040He0.invoke(interfaceC1218SG, f, this) == enumC1281TG) {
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
