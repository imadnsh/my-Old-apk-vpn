package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Vx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9834Vx0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16592f;

    /* renamed from: g */
    public final /* synthetic */ C9888Wx0 f16593g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9834Vx0(C9888Wx0 c9888Wx0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16593g = c9888Wx0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9834Vx0(this.f16593g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9834Vx0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16592f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f16593g.m8086a();
            C9888Wx0 c9888Wx0 = this.f16593g;
            this.f16592f = 1;
            C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(this));
            c7770nu.m32863t();
            synchronized (c9888Wx0.f17321c) {
                c9888Wx0.f17322d = 20;
                c9888Wx0.f17324f = c7770nu;
            }
            c7770nu.m32865v(new C8150t7(c9888Wx0, 27));
            if (c7770nu.m32862s() == enumC1281TG) {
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
