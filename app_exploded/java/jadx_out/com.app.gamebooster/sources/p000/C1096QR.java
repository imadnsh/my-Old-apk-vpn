package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;

/* renamed from: QR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1096QR implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f12467a;

    /* renamed from: b */
    public final C1553XR f12468b;

    public /* synthetic */ C1096QR(C1553XR c1553xr, int i) {
        this.f12467a = i;
        this.f12468b = c1553xr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.util.ArrayList] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Object obj;
        C0621JR c0621jr;
        Object obj2;
        Al2 al2;
        InterfaceC10108aJ1 interfaceC10108aJ1;
        ?? r3;
        int i = this.f12467a;
        C1553XR c1553xr = this.f12468b;
        switch (i) {
            case 0:
                C1553XR c1553xr2 = this.f12468b;
                EnumC7707mx enumC7707mx = c1553xr2.f17658k;
                if (!enumC7707mx.m32557a()) {
                    List list = c1553xr2.f17652e.f15815p;
                    AbstractC10379bz0.m10864p(list, "getConstructorList(...)");
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (!T80.f14478n.mo5911d(((C9935Xt1) obj).f18066d).booleanValue()) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    C9935Xt1 c9935Xt1 = (C9935Xt1) obj;
                    if (c9935Xt1 != null) {
                        return ((VY0) c1553xr2.f17659l.f995i).m7668d(c9935Xt1, true);
                    }
                    return null;
                }
                C8171tR c8171tR = new C8171tR(c1553xr2, null, W81.f16751c, true, 1, IX1.f6443j9);
                List list2 = Collections.EMPTY_LIST;
                int i2 = AbstractC0420GR.f4973a;
                if (enumC7707mx == EnumC7707mx.f52835c || enumC7707mx.m32557a()) {
                    c0621jr = AbstractC0696KR.f7906a;
                    if (c0621jr == null) {
                        AbstractC0420GR.m2599a(49);
                        throw null;
                    }
                } else if (AbstractC0420GR.m2614p(c1553xr2)) {
                    c0621jr = AbstractC0696KR.f7906a;
                    if (c0621jr == null) {
                        AbstractC0420GR.m2599a(51);
                        throw null;
                    }
                } else if (AbstractC0420GR.m2609k(c1553xr2)) {
                    c0621jr = AbstractC0696KR.f7915j;
                    if (c0621jr == null) {
                        AbstractC0420GR.m2599a(52);
                        throw null;
                    }
                } else {
                    c0621jr = AbstractC0696KR.f7910e;
                    if (c0621jr == null) {
                        AbstractC0420GR.m2599a(53);
                        throw null;
                    }
                }
                c8171tR.m8772V0(list2, c0621jr);
                c8171tR.f18718h = c1553xr2.mo2810h();
                return c8171tR;
            case 1:
                BL0 bl0 = c1553xr.f17659l;
                List list3 = c1553xr.f17652e.f15815p;
                AbstractC10379bz0.m10864p(list3, "getConstructorList(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list3) {
                    if (T80.f14478n.mo5911d(((C9935Xt1) obj3).f18066d).booleanValue()) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C9935Xt1 c9935Xt12 = (C9935Xt1) it2.next();
                    VY0 vy0 = (VY0) bl0.f995i;
                    AbstractC10379bz0.m10862n(c9935Xt12);
                    arrayList2.add(vy0.m7668d(c9935Xt12, false));
                }
                return AbstractC8207tz.m34810f1(((InterfaceC7654m6) ((C0834MR) bl0.f987a).f9347n).mo6970j(c1553xr), AbstractC8207tz.m34810f1(Uv2.m7485T(c1553xr.mo4962v()), arrayList2));
            case 2:
                C9773Ut1 c9773Ut1 = c1553xr.f17652e;
                if ((c9773Ut1.f15802c & 4) == 4) {
                    InterfaceC8602zx mo388e = c1553xr.m8211l0().mo388e(AbstractC10369bv2.m10801w((InterfaceC12681q41) c1553xr.f17659l.f988b, c9773Ut1.f15805f), T81.f14497g);
                    if (mo388e instanceof InterfaceC6464dx) {
                        return (InterfaceC6464dx) mo388e;
                    }
                }
                return null;
            case 3:
                N01 n01 = c1553xr.f17656i;
                N01 n012 = N01.f9826c;
                if (n01 == n012) {
                    List<Integer> list4 = c1553xr.f17652e.f15820u;
                    AbstractC10379bz0.m10862n(list4);
                    if (!list4.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Integer num : list4) {
                            BL0 bl02 = c1553xr.f17659l;
                            C0834MR c0834mr = (C0834MR) bl02.f987a;
                            InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) bl02.f988b;
                            AbstractC10379bz0.m10862n(num);
                            InterfaceC6464dx m4728i = c0834mr.m4728i(AbstractC10369bv2.m10799u(interfaceC12681q41, num.intValue()));
                            if (m4728i != null) {
                                arrayList3.add(m4728i);
                            }
                        }
                        return arrayList3;
                    }
                    if (n01 == n012) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        InterfaceC7602lM interfaceC7602lM = c1553xr.f17664q;
                        if (interfaceC7602lM instanceof InterfaceC9753Uj1) {
                            AbstractC13019s81.m34120u(c1553xr, linkedHashSet, ((InterfaceC9753Uj1) interfaceC7602lM).mo7405y(), false);
                        }
                        AbstractC13019s81.m34120u(c1553xr, linkedHashSet, c1553xr.mo4949M(), true);
                        return AbstractC8207tz.m34819o1(new C12101mb0(10), linkedHashSet);
                    }
                }
                return C12994s00.f56619a;
            case 4:
                C1553XR c1553xr3 = this.f12468b;
                if (c1553xr3.isInline() || c1553xr3.mo4959l()) {
                    C9773Ut1 c9773Ut12 = c1553xr3.f17652e;
                    BL0 bl03 = c1553xr3.f17659l;
                    InterfaceC12681q41 interfaceC12681q412 = (InterfaceC12681q41) bl03.f988b;
                    QU1 qu1 = (QU1) bl03.f990d;
                    C1488WR c1488wr = new C1488WR(1, (C12936rg2) bl03.f994h, C12936rg2.class, "simpleType", "simpleType(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;Z)Lorg/jetbrains/kotlin/types/SimpleType;", 0, 0);
                    obj2 = null;
                    C1391V c1391v = new C1391V(1, c1553xr3, C1553XR.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0, 3);
                    AbstractC10379bz0.m10865q(c9773Ut12, "<this>");
                    AbstractC10379bz0.m10865q(interfaceC12681q412, "nameResolver");
                    if (c9773Ut12.f15825z.size() > 0) {
                        List list5 = c9773Ut12.f15825z;
                        AbstractC10379bz0.m10864p(list5, "getMultiFieldValueClassUnderlyingNameList(...)");
                        List<Integer> list6 = list5;
                        ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(list6, 10));
                        for (Integer num2 : list6) {
                            AbstractC10379bz0.m10862n(num2);
                            arrayList4.add(AbstractC10369bv2.m10801w(interfaceC12681q412, num2.intValue()));
                        }
                        Pair pair = new Pair(Integer.valueOf(c9773Ut12.f15792C.size()), Integer.valueOf(c9773Ut12.f15791B.size()));
                        if (pair.equals(new Pair(Integer.valueOf(arrayList4.size()), 0))) {
                            List list7 = c9773Ut12.f15792C;
                            AbstractC10379bz0.m10864p(list7, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
                            List<Integer> list8 = list7;
                            r3 = new ArrayList(AbstractC8272uz.m35021t0(list8, 10));
                            for (Integer num3 : list8) {
                                AbstractC10379bz0.m10862n(num3);
                                r3.add(qu1.m6044d(num3.intValue()));
                            }
                        } else {
                            if (!pair.equals(new Pair(0, Integer.valueOf(arrayList4.size())))) {
                                throw new IllegalStateException(("class " + AbstractC10369bv2.m10801w(interfaceC12681q412, c9773Ut12.f15804e) + " has illegal multi-field value class representation").toString());
                            }
                            r3 = c9773Ut12.f15791B;
                        }
                        List list9 = (List) r3;
                        ArrayList arrayList5 = new ArrayList(AbstractC8272uz.m35021t0(list9, 10));
                        Iterator it3 = list9.iterator();
                        while (it3.hasNext()) {
                            arrayList5.add(c1488wr.invoke(it3.next()));
                        }
                        al2 = new I21(AbstractC8207tz.m34782A1(arrayList4, arrayList5));
                    } else if ((c9773Ut12.f15802c & 8) == 8) {
                        C12352o41 m10801w = AbstractC10369bv2.m10801w(interfaceC12681q412, c9773Ut12.f15822w);
                        C8803Cu1 m33327B = AbstractC12602pe0.m33327B(c9773Ut12, qu1);
                        if ((m33327B == null || (interfaceC10108aJ1 = (InterfaceC10108aJ1) c1488wr.invoke(m33327B)) == null) && (interfaceC10108aJ1 = (InterfaceC10108aJ1) c1391v.invoke(m10801w)) == null) {
                            throw new IllegalStateException(("cannot determine underlying type for value class " + AbstractC10369bv2.m10801w(interfaceC12681q412, c9773Ut12.f15804e) + " with property " + m10801w).toString());
                        }
                        al2 = new C13797ww0(m10801w, interfaceC10108aJ1);
                    } else {
                        al2 = null;
                    }
                    if (al2 != null) {
                        return al2;
                    }
                    if (!c1553xr3.f17653f.m6476a(1, 5, 1)) {
                        C1652Yw mo4962v = c1553xr3.mo4962v();
                        if (mo4962v == null) {
                            throw new IllegalStateException(("Inline class has no primary constructor: " + c1553xr3).toString());
                        }
                        List mo1413z = mo4962v.mo1413z();
                        AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                        C12352o41 name = ((Ml2) AbstractC8207tz.m34795Q0(mo1413z)).getName();
                        AbstractC10379bz0.m10864p(name, "getName(...)");
                        KU1 m8212o0 = c1553xr3.m8212o0(name);
                        if (m8212o0 != null) {
                            return new C13797ww0(name, m8212o0);
                        }
                        throw new IllegalStateException(("Value class has no underlying property: " + c1553xr3).toString());
                    }
                } else {
                    obj2 = null;
                }
                return obj2;
            case 5:
                return AbstractC8207tz.m34825u1(((InterfaceC0107Bd) ((C0834MR) c1553xr.f17659l.f987a).f9338e).mo4455p(c1553xr.f17668u));
            default:
                return AbstractC8978Ga2.m2714r(c1553xr);
        }
    }
}
