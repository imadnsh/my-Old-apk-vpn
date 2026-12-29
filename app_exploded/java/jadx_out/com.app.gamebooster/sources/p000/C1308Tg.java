package p000;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.functions.Function2;

/* renamed from: Tg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1308Tg extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f14897i = 0;

    /* renamed from: j */
    public final /* synthetic */ Context f14898j;

    /* renamed from: k */
    public final /* synthetic */ C1437Vg f14899k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1308Tg(C1437Vg c1437Vg, Context context) {
        super(2);
        this.f14899k = c1437Vg;
        this.f14898j = context;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14897i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue() & 3;
                Ti2 ti2 = Ti2.f14964a;
                if (intValue == 2) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        return ti2;
                    }
                }
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                c6548fC2.m29338Z(1881995740);
                Object m29325L = c6548fC2.m29325L();
                Z81 z81 = C1472WB.f16785a;
                if (m29325L == z81) {
                    m29325L = AbstractC11621je0.m31648I(new C0625JV(0L));
                    c6548fC2.m29358j0(m29325L);
                }
                V31 v31 = (V31) m29325L;
                c6548fC2.m29367p(false);
                Boolean bool = Boolean.FALSE;
                c6548fC2.m29338Z(1881999935);
                C1437Vg c1437Vg = this.f14899k;
                boolean m29349f = c6548fC2.m29349f(c1437Vg);
                Context context = this.f14898j;
                boolean m29349f2 = m29349f | c6548fC2.m29349f(context) | c6548fC2.m29349f(v31);
                Object m29325L2 = c6548fC2.m29325L();
                Ti2 ti22 = null;
                if (m29349f2 || m29325L2 == z81) {
                    m29325L2 = new C1244Sg(c1437Vg, context, v31, null);
                    c6548fC2.m29358j0(m29325L2);
                }
                c6548fC2.m29367p(false);
                if (((Boolean) AbstractC11621je0.m31650K(c6548fC2, bool, (Function2) m29325L2).getValue()).booleanValue()) {
                    c6548fC2.m29338Z(-1786326291);
                    c6548fC2.m29338Z(1882039614);
                    Object m29325L3 = c6548fC2.m29325L();
                    if (m29325L3 == z81) {
                        m29325L3 = new C8467xv(new C1701Zg(c1437Vg.f16418e, null, c1437Vg.f16417d, context), C12505p00.f54523a, -2, EnumC6392cr.f42842a);
                        c6548fC2.m29358j0(m29325L3);
                    }
                    c6548fC2.m29367p(false);
                    Function2 function2 = (Function2) AbstractC11621je0.m31686m((InterfaceC13999y90) m29325L3, null, null, c6548fC2, 48, 2).getValue();
                    c6548fC2.m29338Z(1882043230);
                    if (function2 != null) {
                        AbstractC11188gw2.m29892b(0, ((C0625JV) v31.getValue()).f7193a, c6548fC2, c1437Vg.f16420g, function2);
                        ti22 = ti2;
                    }
                    c6548fC2.m29367p(false);
                    if (ti22 == null) {
                        AbstractC0677K8.m4028h(c6548fC2, 0);
                    }
                    c6548fC2.m29367p(false);
                } else {
                    c6548fC2.m29338Z(-1786102688);
                    AbstractC0677K8.m4028h(c6548fC2, 0);
                    c6548fC2.m29367p(false);
                }
                c6548fC2.m29338Z(1882053955);
                boolean m29349f3 = c6548fC2.m29349f(c1437Vg);
                Object m29325L4 = c6548fC2.m29325L();
                if (m29349f3 || m29325L4 == z81) {
                    m29325L4 = new C7684ma(c1437Vg, 3);
                    c6548fC2.m29358j0(m29325L4);
                }
                c6548fC2.m29367p(false);
                AbstractC9028Gz0.m2891p((InterfaceC13254te0) m29325L4, c6548fC2);
                return ti2;
            default:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC3.m29314A()) {
                        c6548fC3.m29330R();
                        return Ti2.f14964a;
                    }
                }
                D02 d02 = AbstractC1149RC.f12941b;
                Context context2 = this.f14898j;
                C11021fv1 mo1432a = d02.mo1432a(context2);
                D02 d022 = AbstractC1149RC.f12943d;
                C1437Vg c1437Vg2 = this.f14899k;
                C11021fv1 mo1432a2 = d022.mo1432a(c1437Vg2.f16418e);
                C1602YC c1602yc = AbstractC1214SC.f13735a;
                Bundle bundle = (Bundle) c1437Vg2.f16423j.getValue();
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                AbstractC9028Gz0.m2873c(new C11021fv1[]{mo1432a, mo1432a2, c1602yc.mo1432a(bundle), AbstractC1149RC.f12942c.mo1432a(c1437Vg2.f16422i.getValue())}, FB1.m2147S(interfaceC1537XB2, 1688971311, new C1308Tg(c1437Vg2, context2)), interfaceC1537XB2, 48);
                return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1308Tg(Context context, C1437Vg c1437Vg) {
        super(2);
        this.f14898j = context;
        this.f14899k = c1437Vg;
    }
}
