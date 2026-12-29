package p000;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function2;

/* renamed from: M9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0815M9 extends P32 implements Function2 {

    /* renamed from: f */
    public int f9192f;

    /* renamed from: g */
    public final /* synthetic */ C1078Q9 f9193g;

    /* renamed from: h */
    public final /* synthetic */ C9076Hw0 f9194h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0815M9(C1078Q9 c1078q9, C9076Hw0 c9076Hw0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9193g = c1078q9;
        this.f9194h = c9076Hw0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0815M9(this.f9193g, this.f9194h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0815M9) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f9192f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            SB0 sb0 = new SB0(13);
            this.f9192f = 1;
            if (IK1.m3480e0(get$context()).mo4880i(new C9100Ih0(sb0, 2), this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                throw new KotlinNothingValueException();
            }
            AbstractC13426uh0.m34954S(obj);
        }
        S31 m5924i = this.f9193g.m5924i();
        if (m5924i == null) {
            return Ti2.f14964a;
        }
        C0748L9 c0748l9 = new C0748L9(this.f9194h, 0);
        this.f9192f = 2;
        C12577pT1.m33234k((C12577pT1) m5924i, c0748l9, this);
        return enumC1281TG;
    }
}
