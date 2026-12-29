package p000;

import android.view.View;
import androidx.compose.foundation.layout.AbstractC1783b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class FL0 implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f4165a;

    /* renamed from: b */
    public final /* synthetic */ Object f4166b;

    /* renamed from: c */
    public final /* synthetic */ Object f4167c;

    /* renamed from: d */
    public final /* synthetic */ Object f4168d;

    /* renamed from: e */
    public final /* synthetic */ Object f4169e;

    public /* synthetic */ FL0(InterfaceC11202h11 interfaceC11202h11, N30 n30, EnumC9153Jg1 enumC9153Jg1, Function1 function1) {
        this.f4165a = 2;
        this.f4167c = interfaceC11202h11;
        this.f4166b = n30;
        this.f4168d = enumC9153Jg1;
        this.f4169e = function1;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        InterfaceC11202h11 then;
        boolean z2;
        boolean z3;
        int i = this.f4165a;
        InterfaceC11202h11 interfaceC11202h11 = C10713e11.f43760a;
        Object obj4 = C1472WB.f16785a;
        Ti2 ti2 = Ti2.f14964a;
        Object obj5 = this.f4169e;
        Object obj6 = this.f4168d;
        Object obj7 = this.f4167c;
        Object obj8 = this.f4166b;
        switch (i) {
            case 0:
                SL0 sl0 = (SL0) obj8;
                InterfaceC11202h11 interfaceC11202h112 = (InterfaceC11202h11) obj7;
                Object obj9 = (GL0) obj6;
                V31 v31 = (V31) obj5;
                InterfaceC12724qL1 interfaceC12724qL1 = (InterfaceC12724qL1) obj;
                ((Integer) obj3).getClass();
                C6548fC c6548fC = (C6548fC) ((InterfaceC1537XB) obj2);
                Object m29325L = c6548fC.m29325L();
                if (m29325L == obj4) {
                    m29325L = new DL0(interfaceC12724qL1, new C1761ab(v31, 8));
                    c6548fC.m29358j0(m29325L);
                }
                DL0 dl0 = (DL0) m29325L;
                Object m29325L2 = c6548fC.m29325L();
                if (m29325L2 == obj4) {
                    m29325L2 = new Y12(new C11197gz2(dl0));
                    c6548fC.m29358j0(m29325L2);
                }
                Y12 y12 = (Y12) m29325L2;
                if (sl0 != null) {
                    c6548fC.m29337Y(1743490539);
                    c6548fC.m29337Y(887527095);
                    Object obj10 = AbstractC13294tr1.f58027a;
                    if (obj10 != null) {
                        c6548fC.m29337Y(1345554384);
                        z2 = false;
                        c6548fC.m29367p(false);
                    } else {
                        c6548fC.m29337Y(1345603457);
                        View view = (View) c6548fC.m29357j(AbstractC1010P8.f11361f);
                        boolean m29349f = c6548fC.m29349f(view);
                        Object m29325L3 = c6548fC.m29325L();
                        if (m29349f || m29325L3 == obj4) {
                            Object tag = view.getTag(2131362079);
                            Object obj11 = tag instanceof InterfaceC12968rr1 ? (InterfaceC12968rr1) tag : null;
                            if (obj11 == null) {
                                obj11 = new ViewOnAttachStateChangeListenerC0038Aa(view);
                                view.setTag(2131362079, obj11);
                            }
                            m29325L3 = obj11;
                            c6548fC.m29358j0(m29325L3);
                        }
                        obj10 = (InterfaceC12968rr1) m29325L3;
                        z2 = false;
                        c6548fC.m29367p(false);
                    }
                    Object obj12 = obj10;
                    c6548fC.m29367p(z2);
                    Object[] objArr = {sl0, dl0, y12, obj12};
                    boolean m29349f2 = c6548fC.m29349f(sl0) | c6548fC.m29353h(dl0) | c6548fC.m29353h(y12) | c6548fC.m29353h(obj12);
                    Object m29325L4 = c6548fC.m29325L();
                    if (m29349f2 || m29325L4 == obj4) {
                        Object c6748iG = new C6748iG(sl0, dl0, y12, obj12, 3);
                        c6548fC.m29358j0(c6748iG);
                        m29325L4 = c6748iG;
                    }
                    AbstractC9028Gz0.m2879f(objArr, (Function1) m29325L4, c6548fC);
                    z = false;
                } else {
                    z = false;
                    c6548fC.m29337Y(1737291469);
                }
                c6548fC.m29367p(z);
                int i2 = TL0.f14660a;
                if (sl0 != null && (then = interfaceC11202h112.then(new Ae2(sl0))) != null) {
                    interfaceC11202h112 = then;
                }
                boolean m29349f3 = c6548fC.m29349f(dl0) | c6548fC.m29349f(obj9);
                Object m29325L5 = c6548fC.m29325L();
                if (m29349f3 || m29325L5 == obj4) {
                    m29325L5 = new C6719hq(9, dl0, obj9);
                    c6548fC.m29358j0(m29325L5);
                }
                AbstractC10369bv2.m10784f(y12, interfaceC11202h112, (Function2) m29325L5, c6548fC, 8);
                return ti2;
            case 1:
                Function2 function2 = (Function2) obj8;
                C7793oF c7793oF = (C7793oF) obj7;
                InterfaceC9040He0 interfaceC9040He0 = (InterfaceC9040He0) obj6;
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) obj5;
                C7726nF c7726nF = (C7726nF) obj;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                int intValue = ((Integer) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= ((C6548fC) interfaceC1537XB).m29349f(c7726nF) ? 4 : 2;
                }
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                if (c6548fC2.m29327O(intValue & 1, (intValue & 19) != 18)) {
                    String str = (String) function2.invoke(c6548fC2, 0);
                    if (AbstractC13814x12.m35599K0(str)) {
                        AbstractC13634vw0.m35246c("Label must not be blank");
                    }
                    c7793oF.getClass();
                    H02.f5427b.mo4761k(str, Boolean.TRUE, c7726nF, interfaceC9040He0, interfaceC13254te0, c6548fC2, Integer.valueOf((intValue << 9) & 7168));
                } else {
                    c6548fC2.m29330R();
                }
                return ti2;
            case 2:
                InterfaceC11202h11 interfaceC11202h113 = (InterfaceC11202h11) obj7;
                N30 n30 = (N30) obj8;
                EnumC9153Jg1 enumC9153Jg1 = (EnumC9153Jg1) obj6;
                Function1 function1 = (Function1) obj5;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q((InterfaceC1107Qc) obj, "$this$AnimatedVisibility");
                InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(interfaceC11202h11, 1.0f);
                C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, C14046yV0.f61205p, interfaceC1537XB2, 48);
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                int hashCode = Long.hashCode(c6548fC3.f44763T);
                InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB2, m9425d);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC3.m29344c0();
                if (c6548fC3.f44762S) {
                    c6548fC3.m29359k(c1081qc);
                } else {
                    c6548fC3.m29364m0();
                }
                C90.m1074Z(interfaceC1537XB2, m8779a, C1276TB.f14537f);
                C90.m1074Z(interfaceC1537XB2, m29361l, C1276TB.f14536e);
                C90.m1064P(interfaceC1537XB2, Integer.valueOf(hashCode), C1276TB.f14538g);
                C90.m1070V(interfaceC1537XB2, C1276TB.f14539h);
                C90.m1074Z(interfaceC1537XB2, m34941E, C1276TB.f14535d);
                AbstractC12843r40.m33752d(interfaceC11202h113, n30, enumC9153Jg1, function1, interfaceC1537XB2, 0);
                c6548fC3.m29367p(true);
                return ti2;
            default:
                AX1 ax1 = (AX1) obj8;
                C10768eN0 c10768eN0 = (C10768eN0) obj7;
                B82 b82 = (B82) obj6;
                InterfaceC13578vd1 interfaceC13578vd1 = (InterfaceC13578vd1) obj5;
                InterfaceC11202h11 interfaceC11202h114 = (InterfaceC11202h11) obj;
                ((Integer) obj3).getClass();
                C6548fC c6548fC4 = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC4.m29337Y(-84507373);
                boolean booleanValue = ((Boolean) c6548fC4.m29357j(AbstractC1277TC.f14566w)).booleanValue();
                boolean m29351g = c6548fC4.m29351g(booleanValue);
                Object m29325L6 = c6548fC4.m29325L();
                if (m29351g || m29325L6 == obj4) {
                    m29325L6 = new C6423dI(booleanValue);
                    c6548fC4.m29358j0(m29325L6);
                }
                C6423dI c6423dI = (C6423dI) m29325L6;
                boolean z4 = ax1.f271a != 16;
                if (((Boolean) ((QM0) ((InterfaceC11668jt2) c6548fC4.m29357j(AbstractC1277TC.f14563t))).f12425a.getValue()).booleanValue() && c10768eN0.m29104b() && C13512v92.m35088c(b82.f883b) && z4) {
                    c6548fC4.m29337Y(-707487962);
                    C8380wd c8380wd = b82.f882a;
                    C13512v92 c13512v92 = new C13512v92(b82.f883b);
                    boolean m29353h = c6548fC4.m29353h(c6423dI);
                    Object m29325L7 = c6548fC4.m29325L();
                    if (m29353h || m29325L7 == obj4) {
                        m29325L7 = new G72(c6423dI, null);
                        c6548fC4.m29358j0(m29325L7);
                    }
                    AbstractC9028Gz0.m2884i(c8380wd, c13512v92, (Function2) m29325L7, c6548fC4);
                    boolean m29353h2 = c6548fC4.m29353h(c6423dI) | c6548fC4.m29353h(interfaceC13578vd1) | c6548fC4.m29349f(b82) | c6548fC4.m29353h(c10768eN0) | c6548fC4.m29349f(ax1);
                    Object m29325L8 = c6548fC4.m29325L();
                    if (m29353h2 || m29325L8 == obj4) {
                        Object c0678k9 = new C0678K9(c6423dI, interfaceC13578vd1, b82, c10768eN0, ax1);
                        c6548fC4.m29358j0(c0678k9);
                        m29325L8 = c0678k9;
                    }
                    interfaceC11202h11 = AbstractC13426uh0.m34976t(interfaceC11202h114, (Function1) m29325L8);
                    z3 = false;
                    c6548fC4.m29367p(false);
                } else {
                    z3 = false;
                    c6548fC4.m29337Y(-705473241);
                    c6548fC4.m29367p(false);
                }
                c6548fC4.m29367p(z3);
                return interfaceC11202h11;
        }
    }

    public /* synthetic */ FL0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f4165a = i;
        this.f4166b = obj;
        this.f4167c = obj2;
        this.f4168d = obj3;
        this.f4169e = obj4;
    }

    public /* synthetic */ FL0(Function2 function2, C7793oF c7793oF, InterfaceC9040He0 interfaceC9040He0, InterfaceC13254te0 interfaceC13254te0) {
        this.f4165a = 1;
        this.f4166b = function2;
        this.f4167c = c7793oF;
        this.f4168d = interfaceC9040He0;
        this.f4169e = interfaceC13254te0;
    }
}
