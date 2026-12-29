package p000;

import androidx.compose.p003ui.platform.ComposeView;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: n0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7711n0 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f52856i;

    /* renamed from: j */
    public final /* synthetic */ Object f52857j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7711n0(Object obj, int i) {
        super(2);
        this.f52856i = i;
        this.f52857j = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52856i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    ((AbstractC7777o0) this.f52857j).Content(c6548fC, 0);
                } else {
                    c6548fC.m29330R();
                }
                break;
            case 1:
                ((ViewOnAttachStateChangeListenerC1210S8) this.f52857j).m6657i(((Number) obj).intValue(), (QP1) obj2);
                break;
            case 2:
                EnumC10549d10 enumC10549d10 = (EnumC10549d10) obj;
                EnumC10549d10 enumC10549d102 = (EnumC10549d10) obj2;
                EnumC10549d10 enumC10549d103 = EnumC10549d10.f42981c;
                break;
            case 3:
                long j = ((C13089sd1) obj2).f57104a;
                C0803Ly c0803Ly = (C0803Ly) this.f52857j;
                AbstractC13263th0.m34687G(c0803Ly.getCoroutineScope(), null, null, new C0390Fy(c0803Ly, j, null), 3);
                AbstractC13573vb2.m35169r(c0803Ly.f9052c, c0803Ly.f9055f, c0803Ly.f9056g, IK1.m3494s0(c0803Ly).f20688z.mo1656f0(AbstractC13573vb2.f59188f), c0803Ly.f9057h);
                break;
            case 4:
                ((Number) obj2).intValue();
                ((ComposeView) this.f52857j).Content((InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            case 5:
                InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) obj;
                InterfaceC11202h11 interfaceC11202h112 = (InterfaceC10876f11) obj2;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) this.f52857j;
                if (interfaceC11202h112 instanceof C1403VB) {
                    InterfaceC9040He0 interfaceC9040He0 = ((C1403VB) interfaceC11202h112).f16118a;
                    Cg2.m1340p(3, interfaceC9040He0);
                    interfaceC11202h112 = AbstractC13426uh0.m34940D(interfaceC1537XB2, (InterfaceC11202h11) interfaceC9040He0.invoke(C10713e11.f43760a, interfaceC1537XB2, 0));
                }
                break;
            case 6:
                ((Number) obj2).intValue();
                ((C8507yT) this.f52857j).Content((InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            case 7:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                int intValue2 = ((Number) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB3;
                if (c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    List list = (List) this.f52857j;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        Function2 function2 = (Function2) list.get(i);
                        int hashCode = Long.hashCode(c6548fC2.f44763T);
                        InterfaceC1340UB.f15274S8.getClass();
                        C1073Q4 c1073q4 = C1276TB.f14534c;
                        c6548fC2.m29344c0();
                        if (c6548fC2.f44762S) {
                            c6548fC2.m29359k(c1073q4);
                        } else {
                            c6548fC2.m29364m0();
                        }
                        C90.m1064P(c6548fC2, Integer.valueOf(hashCode), C1276TB.f14538g);
                        function2.invoke(c6548fC2, 0);
                        c6548fC2.m29367p(true);
                    }
                } else {
                    c6548fC2.m29330R();
                }
                break;
            case 8:
                ((Number) obj2).intValue();
                ((C13943xq1) this.f52857j).Content((InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC10379bz0.m10850d((InterfaceC10978fh0) this.f52857j, (InterfaceC1537XB) obj, 1);
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7711n0(Object obj, int i, int i2) {
        super(2);
        this.f52856i = i2;
        this.f52857j = obj;
    }
}
