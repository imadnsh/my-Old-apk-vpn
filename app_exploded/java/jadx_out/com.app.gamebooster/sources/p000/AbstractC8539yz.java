package p000;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;

/* renamed from: yz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8539yz extends AbstractC8471xz {
    /* renamed from: A0 */
    public static void m36248A0(List list, Function1 function1) {
        int m7475H;
        AbstractC10379bz0.m10865q(list, "<this>");
        AbstractC10379bz0.m10865q(function1, "predicate");
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof InterfaceC13687wE0) && !(list instanceof InterfaceC14012yE0)) {
                Cg2.m1339o0(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            try {
                m36254z0(list, function1, true);
                return;
            } catch (ClassCastException e) {
                AbstractC10379bz0.m10840W(e, Cg2.class.getName());
                throw e;
            }
        }
        int m7475H2 = Uv2.m7475H(list);
        int i = 0;
        if (m7475H2 >= 0) {
            int i2 = 0;
            while (true) {
                Object obj = list.get(i);
                if (!((Boolean) function1.invoke(obj)).booleanValue()) {
                    if (i2 != i) {
                        list.set(i2, obj);
                    }
                    i2++;
                }
                if (i == m7475H2) {
                    break;
                } else {
                    i++;
                }
            }
            i = i2;
        }
        if (i >= list.size() || i > (m7475H = Uv2.m7475H(list))) {
            return;
        }
        while (true) {
            list.remove(m7475H);
            if (m7475H == i) {
                return;
            } else {
                m7475H--;
            }
        }
    }

    /* renamed from: B0 */
    public static Object m36249B0(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    /* renamed from: C0 */
    public static Object m36250C0(ArrayList arrayList) {
        AbstractC10379bz0.m10865q(arrayList, "<this>");
        if (arrayList.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return arrayList.remove(Uv2.m7475H(arrayList));
    }

    /* renamed from: D0 */
    public static Object m36251D0(AbstractList abstractList) {
        if (abstractList.isEmpty()) {
            return null;
        }
        return abstractList.remove(Uv2.m7475H(abstractList));
    }

    /* renamed from: x0 */
    public static void m36252x0(Iterable iterable, Collection collection) {
        AbstractC10379bz0.m10865q(collection, "<this>");
        AbstractC10379bz0.m10865q(iterable, "elements");
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    /* renamed from: y0 */
    public static void m36253y0(Collection collection, Object[] objArr) {
        AbstractC10379bz0.m10865q(collection, "<this>");
        AbstractC10379bz0.m10865q(objArr, "elements");
        collection.addAll(AbstractC7626li.m32282a0(objArr));
    }

    /* renamed from: z0 */
    public static final boolean m36254z0(Iterable iterable, Function1 function1, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }
}
