package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZT1 {

    /* renamed from: a */
    public final boolean f19284a;

    /* renamed from: b */
    public final boolean f19285b;

    /* renamed from: c */
    public final Object f19286c;

    /* renamed from: d */
    public final Object f19287d;

    /* renamed from: e */
    public final Object f19288e;

    public ZT1(InterfaceC8037rd interfaceC8037rd, boolean z, C1320Ts c1320Ts, EnumC0846Md enumC0846Md, boolean z2) {
        AbstractC10379bz0.m10865q(c1320Ts, "containerContext");
        this.f19286c = interfaceC8037rd;
        this.f19284a = z;
        this.f19287d = c1320Ts;
        this.f19288e = enumC0846Md;
        this.f19285b = z2;
    }

    /* renamed from: a */
    public static void m8967a(Object obj, ArrayList arrayList, C0463H c0463h) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) c0463h.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m8967a(it.next(), arrayList, c0463h);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* renamed from: b */
    public static C14063yc1 m8968b(Eg2 eg2) {
        Iterable iterable;
        EnumC13901xc1 enumC13901xc1;
        AbstractC10379bz0.m10865q(eg2, "<this>");
        if (!(eg2 instanceof C12560pL0)) {
            return null;
        }
        List upperBounds = eg2.getUpperBounds();
        AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
        List<InterfaceC13858xI0> list = upperBounds;
        boolean z = list instanceof Collection;
        if (z && list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!AbstractC10075a61.m9164a0((InterfaceC13858xI0) it.next())) {
                if (!z || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (m8970d((InterfaceC13858xI0) it2.next()) != null) {
                            iterable = upperBounds;
                            break;
                        }
                    }
                }
                if (z && list.isEmpty()) {
                    return null;
                }
                for (InterfaceC13858xI0 interfaceC13858xI0 : list) {
                    AbstractC10379bz0.m10865q(interfaceC13858xI0, "<this>");
                    if (AbstractC11188gw2.m29920x((AbstractC13206tI0) interfaceC13858xI0) != null) {
                        iterable = new ArrayList();
                        for (InterfaceC13858xI0 interfaceC13858xI02 : list) {
                            AbstractC10379bz0.m10865q(interfaceC13858xI02, "<this>");
                            AbstractC13206tI0 m29920x = AbstractC11188gw2.m29920x((AbstractC13206tI0) interfaceC13858xI02);
                            if (m29920x != null) {
                                iterable.add(m29920x);
                            }
                        }
                        Iterable iterable2 = iterable;
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            Iterator it3 = iterable2.iterator();
                            while (it3.hasNext()) {
                                if (!AbstractC10075a61.m9176g0((InterfaceC13858xI0) it3.next())) {
                                    enumC13901xc1 = EnumC13901xc1.f60469c;
                                    break;
                                }
                            }
                        }
                        enumC13901xc1 = EnumC13901xc1.f60468b;
                        return new C14063yc1(enumC13901xc1, iterable != upperBounds);
                    }
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: c */
    public static C9630Sc0 m8969c(KU1 ku1) {
        T10 t10 = Ug2.f15641a;
        InterfaceC8602zx mo1043c = ku1.mo362r0().mo1043c();
        InterfaceC6464dx interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
        if (interfaceC6464dx != null) {
            return AbstractC0420GR.m2605g(interfaceC6464dx);
        }
        return null;
    }

    /* renamed from: d */
    public static EnumC13901xc1 m8970d(InterfaceC13858xI0 interfaceC13858xI0) {
        KU1 m9195q;
        KU1 m9195q2;
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "<this>");
        W80 m9193p = AbstractC10075a61.m9193p(interfaceC13858xI0);
        if (m9193p == null || (m9195q = AbstractC10075a61.m9196q0(m9193p)) == null) {
            m9195q = AbstractC10075a61.m9195q(interfaceC13858xI0);
            AbstractC10379bz0.m10862n(m9195q);
        }
        if (AbstractC10075a61.m9172e0(m9195q)) {
            return EnumC13901xc1.f60468b;
        }
        W80 m9193p2 = AbstractC10075a61.m9193p(interfaceC13858xI0);
        if (m9193p2 == null || (m9195q2 = AbstractC10075a61.m9143I0(m9193p2)) == null) {
            m9195q2 = AbstractC10075a61.m9195q(interfaceC13858xI0);
            AbstractC10379bz0.m10862n(m9195q2);
        }
        if (AbstractC10075a61.m9172e0(m9195q2)) {
            return null;
        }
        return EnumC13901xc1.f60469c;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: e */
    public ArrayList m8971e(InterfaceC13858xI0 interfaceC13858xI0) {
        C1320Ts c1320Ts = (C1320Ts) this.f19287d;
        SA0 sa0 = (SA0) c1320Ts.f15040d.getValue();
        C0976Od c0976Od = ((C13024sA0) c1320Ts.f15038b).f56772q;
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "<this>");
        C6470e2 c6470e2 = new C6470e2(interfaceC13858xI0, c0976Od.m5294b(sa0, ((AbstractC13206tI0) interfaceC13858xI0).getAnnotations()), null);
        C0463H c0463h = new C0463H(this, 3);
        ArrayList arrayList = new ArrayList(1);
        m8967a(c6470e2, arrayList, c0463h);
        return arrayList;
    }

    public ZT1(Context context, String str, CK0 ck0, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(ck0, "callback");
        this.f19286c = context;
        this.f19287d = str;
        this.f19288e = ck0;
        this.f19284a = z;
        this.f19285b = z2;
    }
}
