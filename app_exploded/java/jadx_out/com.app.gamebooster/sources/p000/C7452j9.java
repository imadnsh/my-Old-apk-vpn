package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: j9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7452j9 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f49826i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC11202h11 f49827j;

    /* renamed from: k */
    public final /* synthetic */ Function2 f49828k;

    /* renamed from: l */
    public final /* synthetic */ int f49829l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7452j9(InterfaceC11202h11 interfaceC11202h11, Function2 function2, int i, int i2) {
        super(2);
        this.f49826i = i2;
        this.f49827j = interfaceC11202h11;
        this.f49828k = function2;
        this.f49829l = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f49826i;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                U51.m7248g(this.f49827j, this.f49828k, interfaceC1537XB, Cg2.m1345r0(this.f49829l | 1));
                break;
            default:
                AbstractC10369bv2.m10783e(this.f49827j, this.f49828k, interfaceC1537XB, Cg2.m1345r0(this.f49829l | 1));
                break;
        }
        return Ti2.f14964a;
    }
}
