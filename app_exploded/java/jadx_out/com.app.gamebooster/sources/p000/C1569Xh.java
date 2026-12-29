package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: Xh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1569Xh implements Set {

    /* renamed from: a */
    public final /* synthetic */ C1969bi f17884a;

    public C1569Xh(C1969bi c1969bi) {
        this.f17884a = c1969bi;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f17884a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f17884a.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f17884a.m10697l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        C1969bi c1969bi = this.f17884a;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            if (c1969bi.f22544c == set.size()) {
                return c1969bi.m10697l(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C1969bi c1969bi = this.f17884a;
        int i = 0;
        for (int i2 = c1969bi.f22544c - 1; i2 >= 0; i2--) {
            Object m11054f = c1969bi.m11054f(i2);
            i += m11054f == null ? 0 : m11054f.hashCode();
        }
        return i;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f17884a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1505Wh(this.f17884a, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C1969bi c1969bi = this.f17884a;
        int m11052d = c1969bi.m11052d(obj);
        if (m11052d < 0) {
            return false;
        }
        c1969bi.mo7767h(m11052d);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f17884a.m10698m(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f17884a.m10699n(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f17884a.f22544c;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C1969bi c1969bi = this.f17884a;
        int i = c1969bi.f22544c;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c1969bi.m11054f(i2);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1969bi c1969bi = this.f17884a;
        int i = c1969bi.f22544c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c1969bi.m11054f(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
