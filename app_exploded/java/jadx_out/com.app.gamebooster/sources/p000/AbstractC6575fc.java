package p000;

import androidx.media3.common.C1848C;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: fc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6575fc {

    /* renamed from: a */
    public static final long f45069a;

    /* renamed from: b */
    public static final /* synthetic */ int f45070b = 0;

    static {
        long j = Integer.MIN_VALUE;
        f45069a = (j & 4294967295L) | (j << 32);
    }

    /* renamed from: a */
    public static final void m29489a(C10645de2 c10645de2, InterfaceC11202h11 interfaceC11202h11, Function1 function1, Function1 function12, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC;
        Function1 function13;
        C11930lX1 c11930lX1;
        C7969qc c7969qc;
        C11930lX1 c11930lX12;
        Vd2 vd2;
        boolean z;
        C10645de2 c10645de22 = c10645de2;
        Function1 function14 = function1;
        C0250Dn c0250Dn = C14046yV0.f61191b;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(511725103);
        int i2 = (i & 6) == 0 ? (c6548fC2.m29349f(c10645de22) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= c6548fC2.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC2.m29353h(function14) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC2.m29349f(c0250Dn) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC2.m29353h(function12) ? 16384 : 8192;
        }
        C8352wB c8352wB2 = c8352wB;
        if ((196608 & i) == 0) {
            i2 |= c6548fC2.m29353h(c8352wB2) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c6548fC2.m29327O(i2 & 1, (74899 & i2) != 74898)) {
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object m29325L = c6548fC2.m29325L();
            Object obj = C1472WB.f16785a;
            if (z2 || m29325L == obj) {
                m29325L = new C7969qc(c10645de22);
                c6548fC2.m29358j0(m29325L);
            }
            C7969qc c7969qc2 = (C7969qc) m29325L;
            boolean z3 = i3 == 4;
            Object m29325L2 = c6548fC2.m29325L();
            Object obj2 = m29325L2;
            if (z3 || m29325L2 == obj) {
                Object[] objArr = {c10645de22.m28847c()};
                C11930lX1 c11930lX13 = new C11930lX1();
                c11930lX13.addAll(AbstractC7626li.m32278P0(objArr));
                c6548fC2.m29358j0(c11930lX13);
                obj2 = c11930lX13;
            }
            C11930lX1 c11930lX14 = (C11930lX1) obj2;
            boolean z4 = i3 == 4;
            Object m29325L3 = c6548fC2.m29325L();
            if (z4 || m29325L3 == obj) {
                long[] jArr = XL1.f17624a;
                m29325L3 = new O31();
                c6548fC2.m29358j0(m29325L3);
            }
            O31 o31 = (O31) m29325L3;
            Object m28847c = c10645de22.m28847c();
            C9433Ol1 c9433Ol1 = c10645de22.f43504d;
            if (!c11930lX14.contains(m28847c)) {
                c11930lX14.clear();
                c11930lX14.add(c10645de22.m28847c());
            }
            if (AbstractC10379bz0.m10859k(c10645de22.m28847c(), c9433Ol1.getValue())) {
                if (c11930lX14.size() != 1 || !AbstractC10379bz0.m10859k(c11930lX14.get(0), c10645de22.m28847c())) {
                    c11930lX14.clear();
                    c11930lX14.add(c10645de22.m28847c());
                }
                if (o31.f10622e != 1 || o31.m5131c(c10645de22.m28847c())) {
                    o31.m5129a();
                }
                c7969qc2.getClass();
            }
            if (!AbstractC10379bz0.m10859k(c10645de22.m28847c(), c9433Ol1.getValue()) && !c11930lX14.contains(c9433Ol1.getValue())) {
                ListIterator listIterator = c11930lX14.listIterator();
                int i4 = 0;
                while (true) {
                    C11476ik0 c11476ik0 = (C11476ik0) listIterator;
                    if (!c11476ik0.hasNext()) {
                        i4 = -1;
                        break;
                    } else if (AbstractC10379bz0.m10859k(function12.invoke(c11476ik0.next()), function12.invoke(c9433Ol1.getValue()))) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 == -1) {
                    c11930lX14.add(c9433Ol1.getValue());
                } else {
                    c11930lX14.set(i4, c9433Ol1.getValue());
                }
            }
            if (o31.m5131c(c9433Ol1.getValue()) && o31.m5131c(c10645de22.m28847c())) {
                c6548fC2.m29337Y(1925931827);
                c6548fC2.m29367p(false);
                function13 = function14;
                c11930lX1 = c11930lX14;
                c7969qc = c7969qc2;
            } else {
                c6548fC2.m29337Y(1966410449);
                o31.m5129a();
                int size = c11930lX14.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = c11930lX14.get(i5);
                    C7969qc c7969qc3 = c7969qc2;
                    C8352wB c8352wB3 = c8352wB2;
                    C11930lX1 c11930lX15 = c11930lX14;
                    o31.m5141m(obj3, FB1.m2174x0(-23915175, new C6443dc(c10645de22, obj3, function14, c7969qc3, c11930lX15, c8352wB3), c6548fC2));
                    i5++;
                    c10645de22 = c10645de2;
                    function14 = function14;
                    c7969qc2 = c7969qc3;
                    c11930lX14 = c11930lX15;
                    c8352wB2 = c8352wB;
                }
                function13 = function14;
                c11930lX1 = c11930lX14;
                c7969qc = c7969qc2;
                c6548fC2.m29367p(false);
            }
            boolean m29349f = c6548fC2.m29349f(c10645de2.m28850f()) | c6548fC2.m29349f(c7969qc);
            Object m29325L4 = c6548fC2.m29325L();
            if (m29349f || m29325L4 == obj) {
                m29325L4 = (C6551fF) function13.invoke(c7969qc);
                c6548fC2.m29358j0(m29325L4);
            }
            C6551fF c6551fF = (C6551fF) m29325L4;
            C10645de2 c10645de23 = c7969qc.f55689a;
            boolean m29349f2 = c6548fC2.m29349f(c7969qc);
            Object m29325L5 = c6548fC2.m29325L();
            if (m29349f2 || m29325L5 == obj) {
                m29325L5 = AbstractC11621je0.m31648I(Boolean.FALSE);
                c6548fC2.m29358j0(m29325L5);
            }
            V31 v31 = (V31) m29325L5;
            V31 m31653N = AbstractC11621je0.m31653N(c6551fF.f44841d, c6548fC2);
            if (AbstractC10379bz0.m10859k(c10645de23.m28847c(), c10645de23.f43504d.getValue())) {
                v31.setValue(Boolean.FALSE);
            } else if (m31653N.getValue() != null) {
                v31.setValue(Boolean.TRUE);
            }
            boolean booleanValue = ((Boolean) v31.getValue()).booleanValue();
            InterfaceC11202h11 interfaceC11202h112 = C10713e11.f43760a;
            if (booleanValue) {
                c6548fC2.m29337Y(1353077497);
                c11930lX12 = c11930lX1;
                c6548fC = c6548fC2;
                vd2 = AbstractC10971fe2.m29498b(c7969qc.f55689a, AbstractC13100sh0.f57146i, null, c6548fC, 0, 2);
                boolean m29349f3 = c6548fC.m29349f(vd2);
                Object m29325L6 = c6548fC.m29325L();
                if (m29349f3 || m29325L6 == obj) {
                    m29325L6 = R81.m6243t(interfaceC11202h112);
                    c6548fC.m29358j0(m29325L6);
                }
                interfaceC11202h112 = (InterfaceC11202h11) m29325L6;
                c6548fC.m29367p(false);
            } else {
                c6548fC = c6548fC2;
                c11930lX12 = c11930lX1;
                c6548fC.m29337Y(1353343539);
                c6548fC.m29367p(false);
                vd2 = null;
            }
            InterfaceC11202h11 then = interfaceC11202h11.then(interfaceC11202h112.then(new C7686mc(vd2, m31653N, c7969qc)));
            Object m29325L7 = c6548fC.m29325L();
            if (m29325L7 == obj) {
                m29325L7 = new C6705hc(c7969qc);
                c6548fC.m29358j0(m29325L7);
            }
            C6705hc c6705hc = (C6705hc) m29325L7;
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, then);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, c6705hc, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c6548fC.m29337Y(-860173498);
            int size2 = c11930lX12.size();
            for (int i6 = 0; i6 < size2; i6++) {
                Object obj4 = c11930lX12.get(i6);
                c6548fC.m29334V(-2026002954, function12.invoke(obj4));
                Function2 function2 = (Function2) o31.m5135g(obj4);
                if (function2 == null) {
                    c6548fC.m29337Y(1618454323);
                    z = false;
                } else {
                    z = false;
                    c6548fC.m29337Y(-2026001778);
                    function2.invoke(c6548fC, 0);
                }
                c6548fC.m29367p(z);
                c6548fC.m29367p(z);
            }
            c6548fC.m29367p(false);
            c6548fC.m29367p(true);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6508ec(c10645de2, interfaceC11202h11, function1, function12, c8352wB, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29490b(java.lang.Object r16, p000.InterfaceC11202h11 r17, kotlin.jvm.functions.Function1 r18, p000.InterfaceC7869p7 r19, java.lang.String r20, kotlin.jvm.functions.Function1 r21, p000.C8352wB r22, p000.InterfaceC1537XB r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6575fc.m29490b(java.lang.Object, h11, kotlin.jvm.functions.Function1, p7, java.lang.String, kotlin.jvm.functions.Function1, wB, XB, int, int):void");
    }
}
