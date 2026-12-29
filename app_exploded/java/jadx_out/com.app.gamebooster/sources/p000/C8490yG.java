package p000;

import android.graphics.Color;
import android.os.Build;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.foundation.layout.FillElement;
import com.app.gamebooster.features.overlay.OverlayService;
import kotlin.jvm.functions.Function1;

/* renamed from: yG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8490yG implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f60988a;

    /* renamed from: b */
    public final /* synthetic */ Object f60989b;

    public /* synthetic */ C8490yG(C11537j41 c11537j41, C11374i41 c11374i41) {
        this.f60988a = 2;
        this.f60989b = c11537j41;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long m3999a;
        long m3999a2;
        int i = this.f60988a;
        boolean z = true;
        Z81 z81 = C1472WB.f16785a;
        Ti2 ti2 = Ti2.f14964a;
        Object obj4 = this.f60989b;
        switch (i) {
            case 0:
                C8558zG c8558zG = (C8558zG) obj4;
                int intValue = ((Integer) obj).intValue();
                int intValue2 = ((Integer) obj2).intValue();
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                if (!booleanValue) {
                    intValue = c8558zG.f61730h.mo237A(intValue);
                }
                if (!booleanValue) {
                    intValue2 = c8558zG.f61730h.mo237A(intValue2);
                }
                if (c8558zG.f61728f) {
                    long j = c8558zG.f61726d.f883b;
                    int i2 = C13512v92.f58876c;
                    if (intValue != ((int) (j >> 32)) || intValue2 != ((int) (4294967295L & j))) {
                        if (Math.min(intValue, intValue2) >= 0 && Math.max(intValue, intValue2) <= c8558zG.f61726d.f882a.f59823b.length()) {
                            if (booleanValue || intValue == intValue2) {
                                C12694q82 c12694q82 = c8558zG.f61731i;
                                c12694q82.m33497t(false);
                                c12694q82.m33494q(EnumC12453oj0.f54236a);
                            } else {
                                c8558zG.f61731i.m33485h(true);
                            }
                            c8558zG.f61727e.f44068v.invoke(new B82(c8558zG.f61726d.f882a, AbstractC10369bv2.m10785g(intValue, intValue2), (C13512v92) null));
                            return Boolean.valueOf(z);
                        }
                        C12694q82 c12694q822 = c8558zG.f61731i;
                        c12694q822.m33497t(false);
                        c12694q822.m33494q(EnumC12453oj0.f54236a);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 1:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q((C11904lK1) obj, "$this$Row");
                AbstractC8978Ga2.m2692e(String.valueOf(((Js2) obj4).m3919a()), null, new E92(AbstractC8016rJ.f56050a, new M92(AbstractC14007yB2.m36001E(32)), new C12267nc0(700), new I62(4), 104), 0, interfaceC1537XB, 0, 10);
                AbstractC0492HP.m3122d(new C0171Ca(2131231124), AbstractC13032sC2.m34167U(42), 0, null, interfaceC1537XB, 48, 24);
                return ti2;
            case 2:
                C11537j41 c11537j41 = (C11537j41) obj4;
                C11537j41.f49756h.set(c11537j41, null);
                c11537j41.m31421g(null);
                return ti2;
            case 3:
                C8352wB c8352wB = (C8352wB) obj4;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                AbstractC10379bz0.m10865q((C8706Ba0) obj, "$this$FlowRow");
                C6548fC c6548fC = (C6548fC) interfaceC1537XB2;
                if (c6548fC.m29327O(intValue3 & 1, (intValue3 & 17) != 16)) {
                    c8352wB.invoke(c6548fC, 6);
                } else {
                    c6548fC.m29330R();
                }
                return ti2;
            case 4:
                OverlayService overlayService = (OverlayService) obj4;
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                int i3 = OverlayService.f26618t;
                AbstractC10379bz0.m10865q((InterfaceC1107Qc) obj, "$this$AnimatedVisibility");
                int i4 = Build.VERSION.SDK_INT >= 31 ? 51 : 128;
                FillElement fillElement = AbstractC1783b.f20567c;
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB3;
                Object m29325L = c6548fC2.m29325L();
                if (m29325L == z81) {
                    m29325L = AbstractC8323vk.m35193d(c6548fC2);
                }
                InterfaceC13004s31 interfaceC13004s31 = (InterfaceC13004s31) m29325L;
                boolean m29353h = c6548fC2.m29353h(overlayService);
                Object m29325L2 = c6548fC2.m29325L();
                if (m29353h || m29325L2 == z81) {
                    m29325L2 = new C12781qj1(overlayService, true ? 1 : 0);
                    c6548fC2.m29358j0(m29325L2);
                }
                AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(AbstractC13019s81.m34114p(fillElement, interfaceC13004s31, null, false, null, (InterfaceC13254te0) m29325L2, 28), AbstractC14007yB2.m36028e(Color.argb(i4, 0, 0, 0)), AbstractC6490eM.f44028d), c6548fC2, 0);
                return ti2;
            case 5:
                ((C10612dQ1) obj4).m28821c();
                return ti2;
            case 6:
                C12694q82 c12694q823 = (C12694q82) obj4;
                InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) obj;
                ((Integer) obj3).getClass();
                C6548fC c6548fC3 = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC3.m29337Y(1980580247);
                InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC3.m29357j(AbstractC1277TC.f14551h);
                Object m29325L3 = c6548fC3.m29325L();
                Object obj5 = m29325L3;
                if (m29325L3 == z81) {
                    C9433Ol1 m31648I = AbstractC11621je0.m31648I(new C9024Gx0(0L));
                    c6548fC3.m29358j0(m31648I);
                    obj5 = m31648I;
                }
                V31 v31 = (V31) obj5;
                boolean m29353h2 = c6548fC3.m29353h(c12694q823);
                Object m29325L4 = c6548fC3.m29325L();
                Object obj6 = m29325L4;
                if (m29353h2 || m29325L4 == z81) {
                    C11547j72 c11547j72 = new C11547j72(2, c12694q823, v31);
                    c6548fC3.m29358j0(c11547j72);
                    obj6 = c11547j72;
                }
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) obj6;
                boolean m29349f = c6548fC3.m29349f(interfaceC2015cR);
                Object m29325L5 = c6548fC3.m29325L();
                Object obj7 = m29325L5;
                if (m29349f || m29325L5 == z81) {
                    C13183t82 c13183t82 = new C13183t82(interfaceC2015cR, v31, false ? 1 : 0);
                    c6548fC3.m29358j0(c13183t82);
                    obj7 = c13183t82;
                }
                C7687md c7687md = GP1.f4962a;
                InterfaceC11202h11 m34970m = AbstractC13426uh0.m34970m(interfaceC11202h11, new C7946qF(interfaceC13254te0, (Function1) obj7));
                c6548fC3.m29367p(false);
                return m34970m;
            case 7:
                F92 f92 = (F92) obj4;
                ((Integer) obj3).getClass();
                C6548fC c6548fC4 = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC4.m29337Y(1582736677);
                InterfaceC2015cR interfaceC2015cR2 = (InterfaceC2015cR) c6548fC4.m29357j(AbstractC1277TC.f14551h);
                InterfaceC9033Hb0 interfaceC9033Hb0 = (InterfaceC9033Hb0) c6548fC4.m29357j(AbstractC1277TC.f14554k);
                EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) c6548fC4.m29357j(AbstractC1277TC.f14557n);
                boolean m29349f2 = c6548fC4.m29349f(f92) | c6548fC4.m29345d(enumC10270bJ0.ordinal());
                Object m29325L6 = c6548fC4.m29325L();
                Object obj8 = m29325L6;
                if (m29349f2 || m29325L6 == z81) {
                    F92 m29885S = AbstractC11188gw2.m29885S(f92, enumC10270bJ0);
                    c6548fC4.m29358j0(m29885S);
                    obj8 = m29885S;
                }
                F92 f922 = (F92) obj8;
                boolean m29349f3 = c6548fC4.m29349f(interfaceC9033Hb0) | c6548fC4.m29349f(f922);
                Object m29325L7 = c6548fC4.m29325L();
                Object obj9 = m29325L7;
                if (m29349f3 || m29325L7 == z81) {
                    PX1 px1 = f922.f4060a;
                    AbstractC9087Ib0 abstractC9087Ib0 = px1.f11636f;
                    C12432oc0 c12432oc0 = px1.f11633c;
                    if (c12432oc0 == null) {
                        c12432oc0 = C12432oc0.f54095e;
                    }
                    C11289hc0 c11289hc0 = px1.f11634d;
                    int i5 = c11289hc0 != null ? c11289hc0.f46402a : 0;
                    C11452ic0 c11452ic0 = px1.f11635e;
                    InterfaceC12121mh2 m3835b = ((C9141Jb0) interfaceC9033Hb0).m3835b(abstractC9087Ib0, c12432oc0, i5, c11452ic0 != null ? c11452ic0.f47208a : 65535);
                    c6548fC4.m29358j0(m3835b);
                    obj9 = m3835b;
                }
                InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) obj9;
                Object m29325L8 = c6548fC4.m29325L();
                Object obj10 = m29325L8;
                if (m29325L8 == z81) {
                    Object value = interfaceC10548d02.getValue();
                    C14160z82 c14160z82 = new C14160z82();
                    c14160z82.f61651a = enumC10270bJ0;
                    c14160z82.f61652b = interfaceC2015cR2;
                    c14160z82.f61653c = interfaceC9033Hb0;
                    c14160z82.f61654d = f92;
                    c14160z82.f61655e = value;
                    m3999a2 = K72.m3999a(f92, interfaceC2015cR2, interfaceC9033Hb0, K72.f7671a, 1);
                    c14160z82.f61656f = m3999a2;
                    c6548fC4.m29358j0(c14160z82);
                    obj10 = c14160z82;
                }
                C14160z82 c14160z822 = (C14160z82) obj10;
                Object value2 = interfaceC10548d02.getValue();
                if (enumC10270bJ0 != c14160z822.f61651a || !AbstractC10379bz0.m10859k(interfaceC2015cR2, c14160z822.f61652b) || !AbstractC10379bz0.m10859k(interfaceC9033Hb0, c14160z822.f61653c) || !AbstractC10379bz0.m10859k(f922, c14160z822.f61654d) || !AbstractC10379bz0.m10859k(value2, c14160z822.f61655e)) {
                    c14160z822.f61651a = enumC10270bJ0;
                    c14160z822.f61652b = interfaceC2015cR2;
                    c14160z822.f61653c = interfaceC9033Hb0;
                    c14160z822.f61654d = f922;
                    c14160z822.f61655e = value2;
                    m3999a = K72.m3999a(f922, interfaceC2015cR2, interfaceC9033Hb0, K72.f7671a, 1);
                    c14160z822.f61656f = m3999a;
                }
                boolean m29353h3 = c6548fC4.m29353h(c14160z822);
                Object m29325L9 = c6548fC4.m29325L();
                Object obj11 = m29325L9;
                if (m29353h3 || m29325L9 == z81) {
                    C8490yG c8490yG = new C8490yG(c14160z822, 8);
                    c6548fC4.m29358j0(c8490yG);
                    obj11 = c8490yG;
                }
                InterfaceC11202h11 m1067S = C90.m1067S(C10713e11.f43760a, (InterfaceC9040He0) obj11);
                c6548fC4.m29367p(false);
                return m1067S;
            default:
                C7945qE c7945qE = (C7945qE) obj3;
                long j2 = ((C14160z82) obj4).f61656f;
                long j3 = c7945qE.f55405a;
                int m33515j = C7945qE.m33515j(j3);
                long j4 = c7945qE.f55405a;
                AbstractC10837eo1 mo936P = ((InterfaceC11440iX0) obj2).mo936P(C7945qE.m33506a(j3, C10987fk0.m29587r((int) (j2 >> 32), m33515j, C7945qE.m33513h(j4)), 0, C10987fk0.m29587r((int) (4294967295L & j2), C7945qE.m33514i(j4), C7945qE.m33512g(j4)), 0, 10));
                return ((InterfaceC12584pX0) obj).mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C8254ui(mo936P, 7));
        }
    }

    public /* synthetic */ C8490yG(Object obj, int i) {
        this.f60988a = i;
        this.f60989b = obj;
    }
}
