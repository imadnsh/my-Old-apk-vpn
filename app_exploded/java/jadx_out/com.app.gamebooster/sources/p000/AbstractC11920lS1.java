package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: lS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11920lS1 extends AbstractC13019s81 {
    /* renamed from: r0 */
    public static LinkedHashSet m32218r0(Set set, Serializable serializable) {
        AbstractC10379bz0.m10865q(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC11112gW0.m29786e0(set.size()));
        boolean z = false;
        for (Object obj : set) {
            boolean z2 = true;
            if (!z && AbstractC10379bz0.m10859k(obj, serializable)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    /* renamed from: s0 */
    public static Set m32219s0(Set set, Iterable iterable) {
        AbstractC10379bz0.m10865q(set, "<this>");
        if (!(iterable instanceof Collection)) {
            iterable = AbstractC8207tz.m34825u1(iterable);
        }
        Collection<?> collection = (Collection) iterable;
        if (collection.isEmpty()) {
            return AbstractC8207tz.m34829y1(set);
        }
        if (!(collection instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collection);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collection).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    /* renamed from: t0 */
    public static LinkedHashSet m32220t0(Set set, Iterable iterable) {
        AbstractC10379bz0.m10865q(set, "<this>");
        AbstractC10379bz0.m10865q(iterable, "elements");
        Integer valueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC11112gW0.m29786e0(valueOf != null ? set.size() + valueOf.intValue() : set.size() * 2));
        linkedHashSet.addAll(set);
        AbstractC8539yz.m36252x0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: u0 */
    public static LinkedHashSet m32221u0(Set set, Object obj) {
        AbstractC10379bz0.m10865q(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC11112gW0.m29786e0(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
