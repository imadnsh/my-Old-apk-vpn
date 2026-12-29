package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5266r2;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: tz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8207tz extends AbstractC8539yz {
    /* renamed from: A1 */
    public static ArrayList m34782A1(Iterable iterable, Iterable iterable2) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        AbstractC10379bz0.m10865q(iterable2, C5266r2.f37146d);
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC8272uz.m35021t0(iterable, 10), AbstractC8272uz.m35021t0(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* renamed from: E0 */
    public static final int m34783E0(int i, List list) {
        if (i >= 0 && i <= Uv2.m7475H(list)) {
            return Uv2.m7475H(list) - i;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Element index ", " must be in range [");
        m4814u.append(new C8754Bx0(0, Uv2.m7475H(list), 1));
        m4814u.append("].");
        throw new IndexOutOfBoundsException(m4814u.toString());
    }

    /* renamed from: F0 */
    public static final int m34784F0(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Position index ", " must be in range [");
        m4814u.append(new C8754Bx0(0, list.size(), 1));
        m4814u.append("].");
        throw new IndexOutOfBoundsException(m4814u.toString());
    }

    /* renamed from: G0 */
    public static C12745qW0 m34785G0(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        return new C12745qW0(list);
    }

    /* renamed from: H0 */
    public static HI1 m34786H0(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        return new HI1(list);
    }

    /* renamed from: I0 */
    public static C7826oi m34787I0(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        return new C7826oi(iterable, 1);
    }

    /* renamed from: J0 */
    public static double m34788J0(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        Iterator it = list.iterator();
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int i = 0;
        while (it.hasNext()) {
            d += ((Number) it.next()).doubleValue();
            i++;
            if (i < 0) {
                Uv2.m7521o0();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    /* renamed from: K0 */
    public static double m34789K0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int i = 0;
        while (it.hasNext()) {
            d += ((Number) it.next()).floatValue();
            i++;
            if (i < 0) {
                Uv2.m7521o0();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    /* renamed from: L0 */
    public static boolean m34790L0(Iterable iterable, Object obj) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : m34799U0(iterable, obj) >= 0;
    }

    /* renamed from: M0 */
    public static List m34791M0(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        return m34825u1(m34828x1(iterable));
    }

    /* renamed from: N0 */
    public static List m34792N0(Iterable iterable) {
        ArrayList arrayList;
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - 1;
            if (size <= 0) {
                return C12994s00.f56619a;
            }
            if (size == 1) {
                return Uv2.m7483R(m34803Y0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    for (int i = 1; i < size2; i++) {
                        arrayList.add(list.get(i));
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(1);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (Object obj : iterable) {
            if (i2 >= 1) {
                arrayList.add(obj);
            } else {
                i2++;
            }
        }
        return Uv2.m7490Y(arrayList);
    }

    /* renamed from: O0 */
    public static List m34793O0(int i, List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Requested element count ", " is less than zero.").toString());
        }
        List list2 = list;
        int size = list.size() - i;
        if (size < 0) {
            size = 0;
        }
        return m34820p1(list2, size);
    }

    /* renamed from: P0 */
    public static Object m34794P0(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof List) {
            return m34795Q0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* renamed from: Q0 */
    public static Object m34795Q0(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* renamed from: R0 */
    public static Object m34796R0(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* renamed from: S0 */
    public static Object m34797S0(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: T0 */
    public static Object m34798T0(int i, List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    /* renamed from: U0 */
    public static int m34799U0(Iterable iterable, Object obj) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            if (AbstractC10379bz0.m10859k(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: V0 */
    public static final void m34800V0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        AbstractC10379bz0.m10865q(appendable, "buffer");
        AbstractC10379bz0.m10865q(charSequence, "separator");
        AbstractC10379bz0.m10865q(charSequence2, "prefix");
        AbstractC10379bz0.m10865q(charSequence3, "postfix");
        appendable.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                appendable.append(charSequence);
            }
            AbstractC13032sC2.m34184h(appendable, obj, function1);
        }
        appendable.append(charSequence3);
    }

    /* renamed from: W0 */
    public static /* synthetic */ void m34801W0(Iterable iterable, StringBuilder sb, String str, String str2, String str3, Function1 function1, int i) {
        if ((i & 2) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 4) != 0 ? "" : str2;
        String str6 = (i & 8) != 0 ? "" : str3;
        if ((i & 64) != 0) {
            function1 = null;
        }
        m34800V0(iterable, sb, str4, str5, str6, "...", function1);
    }

    /* renamed from: X0 */
    public static String m34802X0(Iterable iterable, String str, String str2, String str3, Function1 function1, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            function1 = null;
        }
        AbstractC10379bz0.m10865q(iterable, "<this>");
        AbstractC10379bz0.m10865q(str5, "prefix");
        StringBuilder sb = new StringBuilder();
        m34800V0(iterable, sb, str4, str5, str6, "...", function1);
        return sb.toString();
    }

    /* renamed from: Y0 */
    public static Object m34803Y0(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof List) {
            return m34804Z0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* renamed from: Z0 */
    public static Object m34804Z0(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(Uv2.m7475H(list));
    }

    /* renamed from: a1 */
    public static Object m34805a1(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return AbstractC8323vk.m35197h(1, list);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* renamed from: b1 */
    public static Object m34806b1(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return AbstractC8323vk.m35197h(1, list);
    }

    /* renamed from: c1 */
    public static ArrayList m34807c1(Iterable iterable, Object obj) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
        boolean z = false;
        for (Object obj2 : iterable) {
            boolean z2 = true;
            if (!z && AbstractC10379bz0.m10859k(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* renamed from: d1 */
    public static ArrayList m34808d1(Iterable iterable, Iterable iterable2) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m34810f1(iterable2, (Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        AbstractC8539yz.m36252x0(iterable, arrayList);
        AbstractC8539yz.m36252x0(iterable2, arrayList);
        return arrayList;
    }

    /* renamed from: e1 */
    public static ArrayList m34809e1(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return m34811g1((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        AbstractC8539yz.m36252x0(iterable, arrayList);
        arrayList.add(obj);
        return arrayList;
    }

    /* renamed from: f1 */
    public static ArrayList m34810f1(Iterable iterable, Collection collection) {
        AbstractC10379bz0.m10865q(collection, "<this>");
        AbstractC10379bz0.m10865q(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC8539yz.m36252x0(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* renamed from: g1 */
    public static ArrayList m34811g1(Collection collection, Object obj) {
        AbstractC10379bz0.m10865q(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* renamed from: h1 */
    public static List m34812h1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m34825u1(iterable);
        }
        List m34827w1 = m34827w1(iterable);
        Collections.reverse(m34827w1);
        return m34827w1;
    }

    /* renamed from: i1 */
    public static Object m34813i1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof List) {
            return m34814j1((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* renamed from: j1 */
    public static Object m34814j1(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* renamed from: k1 */
    public static Object m34815k1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    /* renamed from: l1 */
    public static Object m34816l1(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* renamed from: m1 */
    public static List m34817m1(List list, C8754Bx0 c8754Bx0) {
        AbstractC10379bz0.m10865q(list, "<this>");
        AbstractC10379bz0.m10865q(c8754Bx0, "indices");
        return c8754Bx0.isEmpty() ? C12994s00.f56619a : m34825u1(list.subList(c8754Bx0.f62137a, c8754Bx0.f62138b + 1));
    }

    /* renamed from: n1 */
    public static List m34818n1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List m34827w1 = m34827w1(iterable);
            AbstractC8471xz.m35963v0(m34827w1);
            return m34827w1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m34825u1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        AbstractC10379bz0.m10865q(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return AbstractC7626li.m32282a0(array);
    }

    /* renamed from: o1 */
    public static List m34819o1(Comparator comparator, Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        AbstractC10379bz0.m10865q(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List m34827w1 = m34827w1(iterable);
            AbstractC8471xz.m35964w0(m34827w1, comparator);
            return m34827w1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m34825u1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        AbstractC7626li.m32273K0(array, comparator);
        return AbstractC7626li.m32282a0(array);
    }

    /* renamed from: p1 */
    public static List m34820p1(Iterable iterable, int i) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Requested element count ", " is less than zero.").toString());
        }
        if (i == 0) {
            return C12994s00.f56619a;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return m34825u1(iterable);
            }
            if (i == 1) {
                return Uv2.m7483R(m34794P0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return Uv2.m7490Y(arrayList);
    }

    /* renamed from: q1 */
    public static List m34821q1(int i, List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Requested element count ", " is less than zero.").toString());
        }
        if (i == 0) {
            return C12994s00.f56619a;
        }
        int size = list.size();
        if (i >= size) {
            return m34825u1(list);
        }
        if (i == 1) {
            return Uv2.m7483R(m34804Z0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* renamed from: r1 */
    public static final void m34822r1(Iterable iterable, AbstractCollection abstractCollection) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* renamed from: s1 */
    public static float[] m34823s1(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        float[] fArr = new float[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = ((Number) it.next()).floatValue();
            i++;
        }
        return fArr;
    }

    /* renamed from: t1 */
    public static int[] m34824t1(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    /* renamed from: u1 */
    public static List m34825u1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return Uv2.m7490Y(m34827w1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C12994s00.f56619a;
        }
        if (size != 1) {
            return m34826v1(collection);
        }
        return Uv2.m7483R(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* renamed from: v1 */
    public static ArrayList m34826v1(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "<this>");
        return new ArrayList(collection);
    }

    /* renamed from: w1 */
    public static final List m34827w1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m34826v1((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m34822r1(iterable, arrayList);
        return arrayList;
    }

    /* renamed from: x1 */
    public static Set m34828x1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m34822r1(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: y1 */
    public static Set m34829y1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return AbstractC13019s81.m34095f0(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC11112gW0.m29786e0(collection.size()));
                m34822r1(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m34822r1(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : AbstractC13019s81.m34095f0(linkedHashSet2.iterator().next());
            }
        }
        return C13972y00.f60869a;
    }

    /* renamed from: z1 */
    public static C7755ni m34830z1(Iterable iterable) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        return new C7755ni(new C1399V7(iterable, 25), 1);
    }
}
