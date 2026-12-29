package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: nG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12222nG1 extends AbstractC14110ys0 {

    /* renamed from: h */
    public static final C12222nG1 f53087h;

    /* renamed from: g */
    public final transient AbstractC12315ns0 f53088g;

    static {
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        f53087h = new C12222nG1(C11081gG1.f45491e, X61.f17411b);
    }

    public C12222nG1(AbstractC12315ns0 abstractC12315ns0, Comparator comparator) {
        super(comparator);
        this.f53088g = abstractC12315ns0;
    }

    @Override // p000.AbstractC13622vs0, p000.AbstractC11011fs0
    /* renamed from: a */
    public final AbstractC12315ns0 mo29645a() {
        return this.f53088g;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: b */
    public final int mo29646b(int i, Object[] objArr) {
        return this.f53088g.mo29646b(i, objArr);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int m32667v = m32667v(obj, true);
        AbstractC12315ns0 abstractC12315ns0 = this.f53088g;
        if (m32667v == abstractC12315ns0.size()) {
            return null;
        }
        return abstractC12315ns0.get(m32667v);
    }

    @Override // p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f53088g, obj, this.f61460d) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof InterfaceC10719e31) {
            collection = ((InterfaceC10719e31) collection).elementSet();
        }
        Comparator comparator = this.f61460d;
        if (!AbstractC13263th0.m34684D(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        AbstractC13434uj2 it = iterator();
        Iterator it2 = collection.iterator();
        C11663js0 c11663js0 = (C11663js0) it;
        if (!c11663js0.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = c11663js0.next();
        while (true) {
            try {
                int compare = comparator.compare(next2, next);
                if (compare < 0) {
                    if (!c11663js0.hasNext()) {
                        return false;
                    }
                    next2 = c11663js0.next();
                } else if (compare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (compare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: d */
    public final Object[] mo29647d() {
        return this.f53088g.mo29647d();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f53088g.mo32085x().listIterator(0);
    }

    @Override // p000.AbstractC13622vs0, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f53088g.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f61460d;
        if (!AbstractC13263th0.m34684D(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            AbstractC13434uj2 it2 = iterator();
            do {
                C11663js0 c11663js0 = (C11663js0) it2;
                if (!c11663js0.hasNext()) {
                    return true;
                }
                next = c11663js0.next();
                next2 = it.next();
                if (next2 == null) {
                    return false;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: f */
    public final int mo29648f() {
        return this.f53088g.mo29648f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f53088g.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int m32666u = m32666u(obj, true) - 1;
        if (m32666u == -1) {
            return null;
        }
        return this.f53088g.get(m32666u);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int m32667v = m32667v(obj, false);
        AbstractC12315ns0 abstractC12315ns0 = this.f53088g;
        if (m32667v == abstractC12315ns0.size()) {
            return null;
        }
        return abstractC12315ns0.get(m32667v);
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: j */
    public final int mo29649j() {
        return this.f53088g.mo29649j();
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return this.f53088g.mo29650k();
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: l */
    public final AbstractC13434uj2 iterator() {
        return this.f53088g.listIterator(0);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f53088g.get(r0.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int m32666u = m32666u(obj, false) - 1;
        if (m32666u == -1) {
            return null;
        }
        return this.f53088g.get(m32666u);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f53088g.size();
    }

    /* renamed from: t */
    public final C12222nG1 m32665t(int i, int i2) {
        AbstractC12315ns0 abstractC12315ns0 = this.f53088g;
        if (i == 0 && i2 == abstractC12315ns0.size()) {
            return this;
        }
        Comparator comparator = this.f61460d;
        return i < i2 ? new C12222nG1(abstractC12315ns0.subList(i, i2), comparator) : AbstractC14110ys0.m36222r(comparator);
    }

    /* renamed from: u */
    public final int m32666u(Object obj, boolean z) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.f53088g, obj, this.f61460d);
        return binarySearch >= 0 ? z ? binarySearch + 1 : binarySearch : ~binarySearch;
    }

    /* renamed from: v */
    public final int m32667v(Object obj, boolean z) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.f53088g, obj, this.f61460d);
        return binarySearch >= 0 ? z ? binarySearch : binarySearch + 1 : ~binarySearch;
    }
}
