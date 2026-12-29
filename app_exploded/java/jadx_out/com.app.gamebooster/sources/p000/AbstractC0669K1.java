package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: K1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0669K1 extends AbstractC7581l1 implements List, Collection, InterfaceC13687wE0 {
    /* renamed from: a */
    public abstract AbstractC0669K1 mo1611a(int i, Object obj);

    /* renamed from: b */
    public abstract AbstractC0669K1 mo1612b(Object obj);

    @Override // p000.AbstractC7580l0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p000.AbstractC7580l0, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public AbstractC0669K1 mo3945d(Collection collection) {
        C8897En1 mo1613f = mo1613f();
        mo1613f.addAll(collection);
        return mo1613f.m1986d();
    }

    /* renamed from: f */
    public abstract C8897En1 mo1613f();

    @Override // p000.AbstractC7581l1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public abstract AbstractC0669K1 mo1614j(C0594J1 c0594j1);

    /* renamed from: l */
    public abstract AbstractC0669K1 mo1615l(int i);

    @Override // p000.AbstractC7581l1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* renamed from: m */
    public abstract AbstractC0669K1 mo1616m(int i, Object obj);

    @Override // p000.AbstractC7581l1, java.util.List
    public final List subList(int i, int i2) {
        return new C12152ms0(this, i, i2);
    }
}
