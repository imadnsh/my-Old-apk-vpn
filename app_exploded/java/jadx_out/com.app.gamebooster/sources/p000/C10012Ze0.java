package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: Ze0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10012Ze0 extends AU1 {
    public C10012Ze0(InterfaceC7602lM interfaceC7602lM, C10012Ze0 c10012Ze0, int i, boolean z) {
        super(interfaceC7602lM, c10012Ze0, W81.f16751c, AbstractC13587vg1.f59254g, i, IX1.f6443j9);
        this.f18724n = true;
        this.f18732v = z;
        this.f18733w = false;
    }

    @Override // p000.AU1, p000.AbstractC9958Ye0
    /* renamed from: J0 */
    public final AbstractC9958Ye0 mo186J0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "newOwner");
        AbstractC8432xM.m35732r(i, "kind");
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "annotations");
        return new C10012Ze0(interfaceC7602lM, (C10012Ze0) interfaceC9850We0, i, this.f18732v);
    }

    @Override // p000.AbstractC9958Ye0
    /* renamed from: K0 */
    public final AbstractC9958Ye0 mo8660K0(C9904Xe0 c9904Xe0) {
        C12352o41 c12352o41;
        C10012Ze0 c10012Ze0 = (C10012Ze0) super.mo8660K0(c9904Xe0);
        if (c10012Ze0 == null) {
            return null;
        }
        List mo1413z = c10012Ze0.mo1413z();
        AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
        List list = mo1413z;
        if ((list instanceof Collection) && list.isEmpty()) {
            return c10012Ze0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC13206tI0 type = ((Ml2) it.next()).getType();
            AbstractC10379bz0.m10864p(type, "getType(...)");
            if (AbstractC8978Ga2.m2670C(type) != null) {
                List mo1413z2 = c10012Ze0.mo1413z();
                AbstractC10379bz0.m10864p(mo1413z2, "getValueParameters(...)");
                List list2 = mo1413z2;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    AbstractC13206tI0 type2 = ((Ml2) it2.next()).getType();
                    AbstractC10379bz0.m10864p(type2, "getType(...)");
                    arrayList.add(AbstractC8978Ga2.m2670C(type2));
                }
                int size = c10012Ze0.mo1413z().size() - arrayList.size();
                boolean z = true;
                if (size == 0) {
                    List mo1413z3 = c10012Ze0.mo1413z();
                    AbstractC10379bz0.m10864p(mo1413z3, "getValueParameters(...)");
                    ArrayList m34782A1 = AbstractC8207tz.m34782A1(arrayList, mo1413z3);
                    if (m34782A1.isEmpty()) {
                        return c10012Ze0;
                    }
                    Iterator it3 = m34782A1.iterator();
                    while (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        if (!AbstractC10379bz0.m10859k((C12352o41) pair.f51157a, ((Ml2) pair.f51158b).getName())) {
                        }
                    }
                    return c10012Ze0;
                }
                List mo1413z4 = c10012Ze0.mo1413z();
                AbstractC10379bz0.m10864p(mo1413z4, "getValueParameters(...)");
                List<Ml2> list3 = mo1413z4;
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
                for (Ml2 ml2 : list3) {
                    C12352o41 name = ml2.getName();
                    AbstractC10379bz0.m10864p(name, "getName(...)");
                    int i = ml2.f9615g;
                    int i2 = i - size;
                    if (i2 >= 0 && (c12352o41 = (C12352o41) arrayList.get(i2)) != null) {
                        name = c12352o41;
                    }
                    arrayList2.add(ml2.mo4512H0(c10012Ze0, name, i));
                }
                C9904Xe0 m8661N0 = c10012Ze0.m8661N0(Qg2.f12593b);
                if (!arrayList.isEmpty()) {
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        if (((C12352o41) it4.next()) == null) {
                            break;
                        }
                    }
                }
                z = false;
                m8661N0.f17826v = Boolean.valueOf(z);
                m8661N0.f17811g = arrayList2;
                m8661N0.f17809e = c10012Ze0.mo191a();
                AbstractC9958Ye0 mo8660K0 = super.mo8660K0(m8661N0);
                AbstractC10379bz0.m10862n(mo8660K0);
                return mo8660K0;
            }
        }
        return c10012Ze0;
    }

    @Override // p000.AbstractC9958Ye0, p000.QY0
    public final boolean isExternal() {
        return false;
    }

    @Override // p000.AbstractC9958Ye0, p000.InterfaceC9850We0
    public final boolean isInline() {
        return false;
    }

    @Override // p000.AbstractC9958Ye0, p000.InterfaceC9850We0
    /* renamed from: u */
    public final boolean mo5627u() {
        return false;
    }
}
