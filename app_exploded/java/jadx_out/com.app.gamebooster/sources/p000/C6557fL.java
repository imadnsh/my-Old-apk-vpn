package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: fL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6557fL extends P32 implements Function2 {

    /* renamed from: f */
    public int f44897f;

    /* renamed from: g */
    public final /* synthetic */ C13866xM0 f44898g;

    /* renamed from: h */
    public final /* synthetic */ int f44899h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6557fL(C13866xM0 c13866xM0, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44898g = c13866xM0;
        this.f44899h = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C6557fL(this.f44898g, this.f44899h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6557fL) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f44897f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13866xM0 c13866xM0 = this.f44898g;
            if (!c13866xM0.f60308i.mo2271a()) {
                int m4510h = c13866xM0.f60304e.f61775b.m4510h();
                int i2 = this.f44899h;
                if (m4510h != i2) {
                    this.f44897f = 1;
                    if (C13866xM0.m35741j(c13866xM0, i2, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                }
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
