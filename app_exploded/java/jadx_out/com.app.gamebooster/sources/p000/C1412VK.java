package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: VK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1412VK extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f16202i;

    /* renamed from: j */
    public final /* synthetic */ Object f16203j;

    /* renamed from: k */
    public final /* synthetic */ int f16204k;

    /* renamed from: l */
    public final /* synthetic */ Object f16205l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1412VK(C1546XK c1546xk, int i, InterfaceC11202h11 interfaceC11202h11, int i2) {
        super(2);
        this.f16202i = 0;
        this.f16205l = c1546xk;
        this.f16204k = i;
        this.f16203j = interfaceC11202h11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f16202i;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                ((C1546XK) this.f16205l).m8192b((InterfaceC11202h11) this.f16203j, interfaceC1537XB, this.f16204k, Cg2.m1345r0(433));
                break;
            case 1:
                AbstractC0892NL.m4936e((InterfaceC11202h11) this.f16203j, this.f16204k, (Function1) this.f16205l, interfaceC1537XB, Cg2.m1345r0(7));
                break;
            case 2:
                AbstractC0892NL.m4940i((C1285TK) this.f16205l, (AbstractC6657gt) this.f16203j, interfaceC1537XB, Cg2.m1345r0(this.f16204k | 1));
                break;
            default:
                V82.m7583a((F92) this.f16205l, (C8352wB) this.f16203j, interfaceC1537XB, Cg2.m1345r0(this.f16204k | 1));
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1412VK(InterfaceC11202h11 interfaceC11202h11, int i, Function1 function1, int i2) {
        super(2);
        this.f16202i = 1;
        this.f16203j = interfaceC11202h11;
        this.f16204k = i;
        this.f16205l = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1412VK(Object obj, Object obj2, int i, int i2) {
        super(2);
        this.f16202i = i2;
        this.f16205l = obj;
        this.f16203j = obj2;
        this.f16204k = i;
    }
}
