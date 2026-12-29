package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: com.applovin.impl.r4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2741r4 implements Set, RandomAccess {

    /* renamed from: a */
    private final ArrayList f25381a = new ArrayList();

    /* renamed from: b */
    private final HashSet f25382b = new HashSet();

    @Override // java.util.Set, java.util.Collection
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(Comparable comparable) {
        if (contains(comparable)) {
            return false;
        }
        if (isEmpty() || comparable.compareTo(m13976a()) > 0) {
            this.f25381a.add(comparable);
        } else {
            this.f25381a.add(m13980b(comparable), comparable);
        }
        return this.f25382b.add(comparable);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (add((Comparable) it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* renamed from: b */
    public Comparable m13981b(int i) {
        Comparable comparable = (Comparable) this.f25381a.remove(i);
        this.f25382b.remove(comparable);
        return comparable;
    }

    /* renamed from: c */
    public int m13982c(Comparable comparable) {
        int binarySearch = Collections.binarySearch(this.f25381a, comparable);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        Comparable m13977a = m13977a(binarySearch);
        while (binarySearch < size() && m13977a == m13977a(binarySearch)) {
            binarySearch++;
        }
        return binarySearch;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f25381a.clear();
        this.f25382b.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f25382b.contains(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f25382b.containsAll(collection);
    }

    /* renamed from: d */
    public int m13983d(Comparable comparable) {
        if (comparable == null || !contains(comparable)) {
            return -1;
        }
        return m13980b(comparable);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f25381a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f25381a.iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        int m13983d = m13983d((Comparable) obj);
        if (m13983d == -1) {
            return false;
        }
        this.f25381a.remove(m13983d);
        return this.f25382b.remove(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        boolean z = false;
        for (int size = size() - 1; size >= 0; size--) {
            Comparable comparable = (Comparable) this.f25381a.get(size);
            if (!collection.contains(comparable)) {
                this.f25381a.remove(size);
                this.f25382b.remove(comparable);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.f25381a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return this.f25381a.toArray();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f25381a.toArray(objArr);
    }

    /* renamed from: b */
    public int m13980b(Comparable comparable) {
        int binarySearch = Collections.binarySearch(this.f25381a, comparable);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        Comparable m13977a = m13977a(binarySearch);
        while (binarySearch >= 0 && m13977a == m13977a(binarySearch)) {
            binarySearch--;
        }
        return binarySearch + 1;
    }

    /* renamed from: a */
    public Comparable m13977a(int i) {
        return (Comparable) this.f25381a.get(i);
    }

    /* renamed from: a */
    public void m13978a(int i, Comparable comparable) {
        this.f25382b.remove((Comparable) this.f25381a.get(i));
        this.f25381a.set(i, comparable);
        this.f25382b.add(comparable);
    }

    /* renamed from: a */
    public Comparable m13976a() {
        return (Comparable) this.f25381a.get(size() - 1);
    }
}
