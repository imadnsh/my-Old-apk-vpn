package p000;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* renamed from: gi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6646gi implements Collection, Set, InterfaceC14012yE0, OE0 {

    /* renamed from: a */
    public int[] f45770a = AbstractC1609YI.f18460i;

    /* renamed from: b */
    public Object[] f45771b = AbstractC1609YI.f18462k;

    /* renamed from: c */
    public int f45772c;

    public C6646gi(int i) {
        if (i > 0) {
            U51.m7252k(this, i);
        }
    }

    /* renamed from: a */
    public final Object m29811a(int i) {
        int i2 = this.f45772c;
        Object[] objArr = this.f45771b;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.f45770a;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                AbstractC7626li.m32288g0(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.f45771b;
                AbstractC7626li.m32291j0(objArr2, i, objArr2, i4, i2);
            }
            this.f45771b[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.f45770a = iArr2;
            this.f45771b = new Object[i5];
            if (i > 0) {
                AbstractC7626li.m32292k0(0, i, 6, iArr, iArr2);
                AbstractC7626li.m32294m0(objArr, 0, this.f45771b, i, 6);
            }
            if (i < i3) {
                int i6 = i + 1;
                AbstractC7626li.m32288g0(i, i6, i2, iArr, this.f45770a);
                AbstractC7626li.m32291j0(objArr, i, this.f45771b, i6, i2);
            }
        }
        if (i2 != this.f45772c) {
            throw new ConcurrentModificationException();
        }
        this.f45772c = i3;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int m7262u;
        int i2 = this.f45772c;
        if (obj == null) {
            m7262u = U51.m7262u(this, null, 0);
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            m7262u = U51.m7262u(this, obj, hashCode);
        }
        if (m7262u >= 0) {
            return false;
        }
        int i3 = ~m7262u;
        int[] iArr = this.f45770a;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.f45771b;
            int[] iArr2 = new int[i4];
            this.f45770a = iArr2;
            this.f45771b = new Object[i4];
            if (i2 != this.f45772c) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                AbstractC7626li.m32292k0(0, iArr.length, 6, iArr, iArr2);
                AbstractC7626li.m32294m0(objArr, 0, this.f45771b, objArr.length, 6);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.f45770a;
            int i5 = i3 + 1;
            AbstractC7626li.m32288g0(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.f45771b;
            AbstractC7626li.m32291j0(objArr2, i5, objArr2, i3, i2);
        }
        int i6 = this.f45772c;
        if (i2 == i6) {
            int[] iArr4 = this.f45770a;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.f45771b[i3] = obj;
                this.f45772c = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        int size = collection.size() + this.f45772c;
        int i = this.f45772c;
        int[] iArr = this.f45770a;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.f45771b;
            int[] iArr2 = new int[size];
            this.f45770a = iArr2;
            this.f45771b = new Object[size];
            if (i > 0) {
                AbstractC7626li.m32292k0(0, i, 6, iArr, iArr2);
                AbstractC7626li.m32294m0(objArr, 0, this.f45771b, this.f45772c, 6);
            }
        }
        if (this.f45772c != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f45772c != 0) {
            this.f45770a = AbstractC1609YI.f18460i;
            this.f45771b = AbstractC1609YI.f18462k;
            this.f45772c = 0;
        }
        if (this.f45772c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? U51.m7262u(this, null, 0) : U51.m7262u(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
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
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f45772c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.f45772c;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.f45771b[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f45770a;
        int i = this.f45772c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f45772c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1505Wh(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int m7262u = obj == null ? U51.m7262u(this, null, 0) : U51.m7262u(this, obj, obj.hashCode());
        if (m7262u < 0) {
            return false;
        }
        m29811a(m7262u);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        boolean z = false;
        for (int i = this.f45772c - 1; -1 < i; i--) {
            if (!AbstractC8207tz.m34790L0(collection, this.f45771b[i])) {
                m29811a(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f45772c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC7626li.m32296o0(this.f45771b, 0, this.f45772c);
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.f45772c * 14);
        sb.append('{');
        int i = this.f45772c;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.f45771b[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        int i = this.f45772c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        AbstractC7626li.m32291j0(this.f45771b, 0, objArr, 0, this.f45772c);
        return objArr;
    }
}
