package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XO0 extends AbstractC0465H1 implements RandomAccess, Serializable {

    /* renamed from: d */
    public static final XO0 f17634d;

    /* renamed from: a */
    public Object[] f17635a;

    /* renamed from: b */
    public int f17636b;

    /* renamed from: c */
    public boolean f17637c;

    static {
        XO0 xo0 = new XO0(0);
        xo0.f17637c = true;
        f17634d = xo0;
    }

    public XO0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f17635a = new Object[i];
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: a */
    public final int mo1984a() {
        return this.f17636b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m8205l();
        int i = this.f17636b;
        ((AbstractList) this).modCount++;
        m8206m(i, 1);
        this.f17635a[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        m8205l();
        int size = collection.size();
        m8203f(this.f17636b, collection, size);
        return size > 0;
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: b */
    public final Object mo1985b(int i) {
        m8205l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f17636b;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        return m8207n(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m8205l();
        m8208o(0, this.f17636b);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f17635a;
            int i = this.f17636b;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (AbstractC10379bz0.m10859k(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m8203f(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        m8206m(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.f17635a[i + i3] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f17636b;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        return this.f17635a[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f17635a;
        int i = this.f17636b;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.f17636b; i++) {
            if (AbstractC10379bz0.m10859k(this.f17635a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f17636b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public final void m8204j(int i, Object obj) {
        ((AbstractList) this).modCount++;
        m8206m(i, 1);
        this.f17635a[i] = obj;
    }

    /* renamed from: l */
    public final void m8205l() {
        if (this.f17637c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.f17636b - 1; i >= 0; i--) {
            if (AbstractC10379bz0.m10859k(this.f17635a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* renamed from: m */
    public final void m8206m(int i, int i2) {
        int i3 = this.f17636b + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f17635a;
        if (i3 > objArr.length) {
            C6667h1 c6667h1 = AbstractC7581l1.Companion;
            int length = objArr.length;
            c6667h1.getClass();
            int m29977e = C6667h1.m29977e(length, i3);
            Object[] objArr2 = this.f17635a;
            AbstractC10379bz0.m10865q(objArr2, "<this>");
            Object[] copyOf = Arrays.copyOf(objArr2, m29977e);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f17635a = copyOf;
        }
        Object[] objArr3 = this.f17635a;
        AbstractC7626li.m32291j0(objArr3, i + i2, objArr3, i, this.f17636b);
        this.f17636b += i2;
    }

    /* renamed from: n */
    public final Object m8207n(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f17635a;
        Object obj = objArr[i];
        AbstractC7626li.m32291j0(objArr, i, objArr, i + 1, this.f17636b);
        Object[] objArr2 = this.f17635a;
        int i2 = this.f17636b - 1;
        AbstractC10379bz0.m10865q(objArr2, "<this>");
        objArr2[i2] = null;
        this.f17636b--;
        return obj;
    }

    /* renamed from: o */
    public final void m8208o(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f17635a;
        AbstractC7626li.m32291j0(objArr, i, objArr, i + i2, this.f17636b);
        Object[] objArr2 = this.f17635a;
        int i3 = this.f17636b;
        AbstractC12937rh0.m33905N(objArr2, i3 - i2, i3);
        this.f17636b -= i2;
    }

    /* renamed from: q */
    public final int m8209q(int i, int i2, Collection collection, boolean z) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.f17635a[i5]) == z) {
                Object[] objArr = this.f17635a;
                i3++;
                objArr[i4 + i] = objArr[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        Object[] objArr2 = this.f17635a;
        AbstractC7626li.m32291j0(objArr2, i + i4, objArr2, i2 + i, this.f17636b);
        Object[] objArr3 = this.f17635a;
        int i7 = this.f17636b;
        AbstractC12937rh0.m33905N(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f17636b -= i6;
        return i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m8205l();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            mo1985b(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        m8205l();
        return m8209q(0, this.f17636b, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        m8205l();
        return m8209q(0, this.f17636b, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m8205l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f17636b;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        Object[] objArr = this.f17635a;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i3 = this.f17636b;
        c6667h1.getClass();
        C6667h1.m29976d(i, i2, i3);
        return new WO0(this.f17635a, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        int length = objArr.length;
        int i = this.f17636b;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f17635a, 0, i, objArr.getClass());
            AbstractC10379bz0.m10864p(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        AbstractC7626li.m32291j0(this.f17635a, 0, objArr, 0, i);
        int i2 = this.f17636b;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC12937rh0.m33916j(this.f17635a, 0, this.f17636b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f17636b;
        c6667h1.getClass();
        C6667h1.m29975c(i, i2);
        return new C11476ik0(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        m8205l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f17636b;
        c6667h1.getClass();
        C6667h1.m29975c(i, i2);
        int size = collection.size();
        m8203f(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m8205l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f17636b;
        c6667h1.getClass();
        C6667h1.m29975c(i, i2);
        ((AbstractList) this).modCount++;
        m8206m(i, 1);
        this.f17635a[i] = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return AbstractC7626li.m32296o0(this.f17635a, 0, this.f17636b);
    }
}
