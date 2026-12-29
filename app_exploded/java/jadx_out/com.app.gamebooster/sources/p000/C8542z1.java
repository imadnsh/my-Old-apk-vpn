package p000;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: z1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8542z1 extends AbstractCollection implements List {

    /* renamed from: a */
    public final Object f61591a;

    /* renamed from: b */
    public Collection f61592b;

    /* renamed from: c */
    public final C8542z1 f61593c;

    /* renamed from: d */
    public final Collection f61594d;

    /* renamed from: e */
    public final /* synthetic */ C10229b31 f61595e;

    /* renamed from: f */
    public final /* synthetic */ C10229b31 f61596f;

    public C8542z1(C10229b31 c10229b31, Object obj, List list, C8542z1 c8542z1) {
        this.f61596f = c10229b31;
        this.f61595e = c10229b31;
        this.f61591a = obj;
        this.f61592b = list;
        this.f61593c = c8542z1;
        this.f61594d = c8542z1 == null ? null : c8542z1.f61592b;
    }

    /* renamed from: a */
    public final void m36265a() {
        C8542z1 c8542z1 = this.f61593c;
        if (c8542z1 != null) {
            c8542z1.m36265a();
        } else {
            this.f61595e.f21640d.put(this.f61591a, this.f61592b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m36266b();
        boolean isEmpty = this.f61592b.isEmpty();
        boolean add = this.f61592b.add(obj);
        if (add) {
            this.f61595e.f21641e++;
            if (isEmpty) {
                m36265a();
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f61592b.addAll(collection);
        if (addAll) {
            this.f61595e.f21641e += this.f61592b.size() - size;
            if (size == 0) {
                m36265a();
            }
        }
        return addAll;
    }

    /* renamed from: b */
    public final void m36266b() {
        Collection collection;
        C8542z1 c8542z1 = this.f61593c;
        if (c8542z1 != null) {
            c8542z1.m36266b();
            if (c8542z1.f61592b != this.f61594d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f61592b.isEmpty() || (collection = (Collection) this.f61595e.f21640d.get(this.f61591a)) == null) {
                return;
            }
            this.f61592b = collection;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f61592b.clear();
        this.f61595e.f21641e -= size;
        m36267d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        m36266b();
        return this.f61592b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        m36266b();
        return this.f61592b.containsAll(collection);
    }

    /* renamed from: d */
    public final void m36267d() {
        C8542z1 c8542z1 = this.f61593c;
        if (c8542z1 != null) {
            c8542z1.m36267d();
        } else if (this.f61592b.isEmpty()) {
            this.f61595e.f21640d.remove(this.f61591a);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        m36266b();
        return this.f61592b.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        m36266b();
        return ((List) this.f61592b).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        m36266b();
        return this.f61592b.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m36266b();
        return ((List) this.f61592b).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        m36266b();
        return new C7932q1(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m36266b();
        return ((List) this.f61592b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        m36266b();
        return new C8474y1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m36266b();
        boolean remove = this.f61592b.remove(obj);
        if (remove) {
            C10229b31 c10229b31 = this.f61595e;
            c10229b31.f21641e--;
            m36267d();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f61592b.removeAll(collection);
        if (removeAll) {
            this.f61595e.f21641e += this.f61592b.size() - size;
            m36267d();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f61592b.retainAll(collection);
        if (retainAll) {
            this.f61595e.f21641e += this.f61592b.size() - size;
            m36267d();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        m36266b();
        return ((List) this.f61592b).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        m36266b();
        return this.f61592b.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        m36266b();
        List subList = ((List) this.f61592b).subList(i, i2);
        C8542z1 c8542z1 = this.f61593c;
        if (c8542z1 == null) {
            c8542z1 = this;
        }
        boolean z = subList instanceof RandomAccess;
        C10229b31 c10229b31 = this.f61596f;
        Object obj = this.f61591a;
        return z ? new C8275v1(c10229b31, obj, subList, c8542z1) : new C8542z1(c10229b31, obj, subList, c8542z1);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m36266b();
        return this.f61592b.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        m36266b();
        return new C8474y1(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        m36266b();
        Object remove = ((List) this.f61592b).remove(i);
        C10229b31 c10229b31 = this.f61596f;
        c10229b31.f21641e--;
        m36267d();
        return remove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        m36266b();
        boolean isEmpty = this.f61592b.isEmpty();
        ((List) this.f61592b).add(i, obj);
        this.f61596f.f21641e++;
        if (isEmpty) {
            m36265a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f61592b).addAll(i, collection);
        if (addAll) {
            this.f61596f.f21641e += this.f61592b.size() - size;
            if (size == 0) {
                m36265a();
            }
        }
        return addAll;
    }
}
