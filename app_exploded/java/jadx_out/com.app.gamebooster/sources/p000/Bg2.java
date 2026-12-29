package p000;

import com.ironsource.C5266r2;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Bg2 {

    /* renamed from: a */
    public static final Bg2 f1210a = new Bg2();

    /* renamed from: a */
    public static ArrayList m712a(AbstractCollection abstractCollection, Function2 function2) {
        ArrayList arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            KU1 ku1 = (KU1) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    KU1 ku12 = (KU1) it2.next();
                    if (ku12 != ku1) {
                        AbstractC10379bz0.m10862n(ku12);
                        AbstractC10379bz0.m10862n(ku1);
                        if (((Boolean) function2.invoke(ku12, ku1)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [dg2] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [dg2, ej, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v18, types: [KU1] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [KU1, java.lang.Object, tI0] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: b */
    public final KU1 m713b(ArrayList arrayList) {
        KU1 ku1;
        KU1 m3389f;
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            KU1 ku12 = (KU1) it.next();
            if (ku12.mo362r0() instanceof C9080Hy0) {
                Collection mo1042b = ku12.mo362r0().mo1042b();
                AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
                Collection<AbstractC13206tI0> collection = mo1042b;
                ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(collection, 10));
                for (AbstractC13206tI0 abstractC13206tI0 : collection) {
                    AbstractC10379bz0.m10862n(abstractC13206tI0);
                    KU1 m36025c0 = AbstractC14007yB2.m36025c0(abstractC13206tI0);
                    if (ku12.mo363t0()) {
                        m36025c0 = m36025c0.mo365w0(true);
                    }
                    arrayList3.add(m36025c0);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(ku12);
            }
        }
        Ag2 ag2 = Ag2.f438a;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ag2 = ag2.mo268a((AbstractC11967lk2) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            KU1 ku13 = (KU1) it3.next();
            if (ag2 == Ag2.f441d) {
                if (ku13 instanceof B81) {
                    B81 b81 = (B81) ku13;
                    AbstractC10379bz0.m10865q(b81, "<this>");
                    ku13 = new B81(b81.f875b, b81.f876c, b81.f877d, b81.f878e, b81.f879f, true);
                }
                AbstractC10379bz0.m10865q(ku13, "<this>");
                KU1 m6955n = TA1.m6955n(ku13, false);
                ku13 = (m6955n == null && (m6955n = U51.m7266y(ku13)) == null) ? ku13.mo365w0(false) : m6955n;
            }
            linkedHashSet.add(ku13);
        }
        ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((KU1) it4.next()).mo361o0());
        }
        Iterator it5 = arrayList4.iterator();
        if (!it5.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it5.next();
        while (true) {
            ku1 = null;
            if (!it5.hasNext()) {
                break;
            }
            C10651dg2 c10651dg2 = (C10651dg2) it5.next();
            next = (C10651dg2) next;
            next.getClass();
            C11250hJ1 c11250hJ1 = C10651dg2.f43522b;
            AbstractC10379bz0.m10865q(c10651dg2, C5266r2.f37146d);
            if (!next.isEmpty() || !c10651dg2.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection values = ((ConcurrentHashMap) c11250hJ1.f46215a).values();
                AbstractC10379bz0.m10864p(values, "<get-values>(...)");
                Iterator it6 = values.iterator();
                while (it6.hasNext()) {
                    int intValue = ((Number) it6.next()).intValue();
                    C1565Xd c1565Xd = (C1565Xd) next.f44338a.get(intValue);
                    C1565Xd c1565Xd2 = (C1565Xd) c10651dg2.f44338a.get(intValue);
                    if (c1565Xd != null) {
                        if (!AbstractC10379bz0.m10859k(c1565Xd2, c1565Xd)) {
                            c1565Xd = null;
                        }
                        c1565Xd2 = c1565Xd;
                    } else if (c1565Xd2 == null || !AbstractC10379bz0.m10859k(c1565Xd, c1565Xd2)) {
                        c1565Xd2 = null;
                    }
                    AbstractC10369bv2.m10786h(arrayList5, c1565Xd2);
                }
                next = C11250hJ1.m30025c(arrayList5);
            }
        }
        C10651dg2 c10651dg22 = (C10651dg2) next;
        if (linkedHashSet.size() == 1) {
            m3389f = (KU1) AbstractC8207tz.m34813i1(linkedHashSet);
        } else {
            ArrayList m712a = m712a(linkedHashSet, new C0443Gg(2, this, Bg2.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0, 5));
            m712a.isEmpty();
            EnumC9186Jx0[] enumC9186Jx0Arr = EnumC9186Jx0.f7531a;
            if (!m712a.isEmpty()) {
                Iterator it7 = m712a.iterator();
                if (!it7.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                KU1 next2 = it7.next();
                while (it7.hasNext()) {
                    KU1 ku14 = (KU1) it7.next();
                    next2 = next2;
                    if (next2 != 0 && ku14 != null) {
                        InterfaceC11466ig2 mo362r0 = next2.mo362r0();
                        InterfaceC11466ig2 mo362r02 = ku14.mo362r0();
                        boolean z = mo362r0 instanceof C9240Kx0;
                        if (z && (mo362r02 instanceof C9240Kx0)) {
                            Set set = ((C9240Kx0) mo362r0).f8297a;
                            Set set2 = ((C9240Kx0) mo362r02).f8297a;
                            AbstractC10379bz0.m10865q(set, "<this>");
                            AbstractC10379bz0.m10865q(set2, C5266r2.f37146d);
                            Set m34828x1 = AbstractC8207tz.m34828x1(set);
                            AbstractC8539yz.m36252x0(set2, m34828x1);
                            C9240Kx0 c9240Kx0 = new C9240Kx0(m34828x1);
                            C10651dg2.f43522b.getClass();
                            C10651dg2 c10651dg23 = C10651dg2.f43523c;
                            AbstractC10379bz0.m10865q(c10651dg23, "attributes");
                            next2 = AbstractC11621je0.m31657R(X10.m8099a(R10.f12854c, true, "unknown integer literal type"), c10651dg23, c9240Kx0, C12994s00.f56619a, false);
                        } else if (z) {
                            if (!((C9240Kx0) mo362r0).f8297a.contains(ku14)) {
                                ku14 = null;
                            }
                            next2 = ku14;
                        } else if ((mo362r02 instanceof C9240Kx0) && ((C9240Kx0) mo362r02).f8297a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                ku1 = next2;
            }
            if (ku1 != null) {
                m3389f = ku1;
            } else {
                K81.f7695b.getClass();
                ArrayList m712a2 = m712a(m712a, new C0443Gg(2, J81.f6851b, L81.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0, 6));
                m712a2.isEmpty();
                m3389f = m712a2.size() < 2 ? (KU1) AbstractC8207tz.m34813i1(m712a2) : new C9080Hy0(linkedHashSet).m3389f();
            }
        }
        return m3389f.mo1476y0(c10651dg22);
    }
}
