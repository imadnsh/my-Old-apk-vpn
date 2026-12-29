package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class R31 implements OE0, Set, InterfaceC13687wE0 {

    /* renamed from: a */
    public final P31 f12876a;

    /* renamed from: b */
    public final P31 f12877b;

    public R31(P31 p31) {
        this.f12876a = p31;
        this.f12877b = p31;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f12877b.m5519a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        P31 p31 = this.f12877b;
        int i = p31.f11326d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            p31.m5529k(it.next());
        }
        return i != p31.f11326d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f12877b.m5520b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f12876a.m5521c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f12876a.m5521c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || R31.class != obj.getClass()) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f12876a, ((R31) obj).f12876a);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.f12876a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f12876a.m5525g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C9852Wf0(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f12877b.m5530l(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        P31 p31 = this.f12877b;
        p31.getClass();
        int i = p31.f11326d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            p31.m5527i(it.next());
        }
        return i != p31.f11326d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        boolean z;
        AbstractC10379bz0.m10865q(collection, "elements");
        P31 p31 = this.f12877b;
        p31.getClass();
        Object[] objArr = p31.f11324b;
        int i = p31.f11326d;
        long[] jArr = p31.f11323a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!AbstractC8207tz.m34790L0(collection, objArr[i5])) {
                                p31.m5531m(i5);
                            }
                        }
                        j >>= 8;
                    }
                    z = false;
                    if (i3 != 8) {
                        break;
                    }
                } else {
                    z = false;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        } else {
            z = false;
        }
        if (i != p31.f11326d) {
            return true;
        }
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f12876a.f11326d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return R81.m6222T(this);
    }

    public final String toString() {
        return this.f12876a.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        return R81.m6223U(this, objArr);
    }
}
