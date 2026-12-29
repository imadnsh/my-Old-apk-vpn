package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NL0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10076f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9981Yp1 f10077g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC9917Xk1 f10078h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL0(InterfaceC9981Yp1 interfaceC9981Yp1, AbstractC9917Xk1 abstractC9917Xk1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10077g = interfaceC9981Yp1;
        this.f10078h = abstractC9917Xk1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new NL0(this.f10077g, this.f10078h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NL0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f10076f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            ML0 ml0 = new ML0(this.f10078h, null);
            this.f10076f = 1;
            if (U51.m7255n(this.f10077g, ml0, this) == enumC1281TG) {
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
