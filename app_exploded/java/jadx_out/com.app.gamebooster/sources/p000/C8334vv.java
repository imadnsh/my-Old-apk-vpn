package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: vv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8334vv extends P32 implements Function2 {

    /* renamed from: f */
    public int f59403f;

    /* renamed from: g */
    public /* synthetic */ Object f59404g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC8398wv f59405h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8334vv(AbstractC8398wv abstractC8398wv, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59405h = abstractC8398wv;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8334vv c8334vv = new C8334vv(this.f59405h, interfaceC8489yF);
        c8334vv.f59404g = obj;
        return c8334vv;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8334vv) create((InterfaceC14273zs1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59403f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC14273zs1 interfaceC14273zs1 = (InterfaceC14273zs1) this.f59404g;
            this.f59403f = 1;
            if (this.f59405h.mo927e(interfaceC14273zs1, this) == enumC1281TG) {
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
