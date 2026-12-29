package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: Zh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1702Zh implements Collection {

    /* renamed from: a */
    public final /* synthetic */ C1969bi f19502a;

    public C1702Zh(C1969bi c1969bi) {
        this.f19502a = c1969bi;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f19502a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19502a.m11049a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f19502a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1505Wh(this.f19502a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C1969bi c1969bi = this.f19502a;
        int m11049a = c1969bi.m11049a(obj);
        if (m11049a < 0) {
            return false;
        }
        c1969bi.mo7767h(m11049a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C1969bi c1969bi = this.f19502a;
        int i = c1969bi.f22544c;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(c1969bi.m11055j(i2))) {
                c1969bi.mo7767h(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1969bi c1969bi = this.f19502a;
        int i = c1969bi.f22544c;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(c1969bi.m11055j(i2))) {
                c1969bi.mo7767h(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f19502a.f22544c;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C1969bi c1969bi = this.f19502a;
        int i = c1969bi.f22544c;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c1969bi.m11055j(i2);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1969bi c1969bi = this.f19502a;
        int i = c1969bi.f22544c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c1969bi.m11055j(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
