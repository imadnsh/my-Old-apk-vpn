package p000;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: iS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C11431iS1 extends AbstractCollection implements Set {

    /* renamed from: a */
    public final Set f47120a;

    /* renamed from: b */
    public final InterfaceC9551Qq1 f47121b;

    public C11431iS1(Set set, InterfaceC9551Qq1 interfaceC9551Qq1) {
        this.f47120a = set;
        this.f47121b = interfaceC9551Qq1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Cg2.m1348t(this.f47121b.apply(obj));
        return this.f47120a.add(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Cg2.m1348t(this.f47121b.apply(it.next()));
        }
        return this.f47120a.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Set set = this.f47120a;
        boolean z = set instanceof RandomAccess;
        InterfaceC9551Qq1 interfaceC9551Qq1 = this.f47121b;
        if (!z || !(set instanceof List)) {
            Iterator it = set.iterator();
            interfaceC9551Qq1.getClass();
            while (it.hasNext()) {
                if (interfaceC9551Qq1.apply(it.next())) {
                    it.remove();
                }
            }
            return;
        }
        List list = (List) set;
        interfaceC9551Qq1.getClass();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj = list.get(i2);
            if (!interfaceC9551Qq1.apply(obj)) {
                if (i2 > i) {
                    try {
                        list.set(i, obj);
                    } catch (IllegalArgumentException unused) {
                        AbstractC13032sC2.m34168V(list, interfaceC9551Qq1, i, i2);
                        return;
                    } catch (UnsupportedOperationException unused2) {
                        AbstractC13032sC2.m34168V(list, interfaceC9551Qq1, i, i2);
                        return;
                    }
                }
                i++;
            }
        }
        list.subList(i, list.size()).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean z;
        Set set = this.f47120a;
        set.getClass();
        try {
            z = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            z = false;
        }
        if (z) {
            return this.f47121b.apply(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return AbstractC10075a61.m9136F(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC10075a61.m9155S(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        Iterator it = this.f47120a.iterator();
        InterfaceC9551Qq1 interfaceC9551Qq1 = this.f47121b;
        Cg2.m1354z(interfaceC9551Qq1, "predicate");
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (interfaceC9551Qq1.apply(it.next())) {
                break;
            }
            i++;
        }
        return true ^ (i != -1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Iterator it = this.f47120a.iterator();
        it.getClass();
        InterfaceC9551Qq1 interfaceC9551Qq1 = this.f47121b;
        interfaceC9551Qq1.getClass();
        return new C14293zz0(it, interfaceC9551Qq1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return contains(obj) && this.f47120a.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = this.f47120a.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f47121b.apply(next) && collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        Iterator it = this.f47120a.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f47121b.apply(next) && !collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f47120a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.f47121b.apply(it.next())) {
                i++;
            }
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            C14293zz0 c14293zz0 = (C14293zz0) it;
            if (!c14293zz0.hasNext()) {
                return arrayList.toArray();
            }
            arrayList.add(c14293zz0.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            C14293zz0 c14293zz0 = (C14293zz0) it;
            if (c14293zz0.hasNext()) {
                arrayList.add(c14293zz0.next());
            } else {
                return arrayList.toArray(objArr);
            }
        }
    }
}
