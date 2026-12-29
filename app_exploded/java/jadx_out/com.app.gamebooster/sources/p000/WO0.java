package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WO0 extends AbstractC0465H1 implements RandomAccess, Serializable {

    /* renamed from: a */
    public Object[] f16926a;

    /* renamed from: b */
    public final int f16927b;

    /* renamed from: c */
    public int f16928c;

    /* renamed from: d */
    public final WO0 f16929d;

    /* renamed from: e */
    public final XO0 f16930e;

    public WO0(Object[] objArr, int i, int i2, WO0 wo0, XO0 xo0) {
        int i3;
        AbstractC10379bz0.m10865q(objArr, "backing");
        AbstractC10379bz0.m10865q(xo0, "root");
        this.f16926a = objArr;
        this.f16927b = i;
        this.f16928c = i2;
        this.f16929d = wo0;
        this.f16930e = xo0;
        i3 = ((AbstractList) xo0).modCount;
        ((AbstractList) this).modCount = i3;
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: a */
    public final int mo1984a() {
        m7928l();
        return this.f16928c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m7929m();
        m7928l();
        m7927j(this.f16927b + this.f16928c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        m7929m();
        m7928l();
        int size = collection.size();
        m7926f(this.f16927b + this.f16928c, collection, size);
        return size > 0;
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: b */
    public final Object mo1985b(int i) {
        m7929m();
        m7928l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f16928c;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        return m7930n(this.f16927b + i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m7929m();
        m7928l();
        m7931o(this.f16927b, this.f16928c);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m7928l();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f16926a;
            int i = this.f16928c;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (AbstractC10379bz0.m10859k(objArr[this.f16927b + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m7926f(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        XO0 xo0 = this.f16930e;
        WO0 wo0 = this.f16929d;
        if (wo0 != null) {
            wo0.m7926f(i, collection, i2);
        } else {
            XO0 xo02 = XO0.f17634d;
            xo0.m8203f(i, collection, i2);
        }
        this.f16926a = xo0.f17635a;
        this.f16928c += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m7928l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f16928c;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        return this.f16926a[this.f16927b + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m7928l();
        Object[] objArr = this.f16926a;
        int i = this.f16928c;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[this.f16927b + i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m7928l();
        for (int i = 0; i < this.f16928c; i++) {
            if (AbstractC10379bz0.m10859k(this.f16926a[this.f16927b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m7928l();
        return this.f16928c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public final void m7927j(int i, Object obj) {
        ((AbstractList) this).modCount++;
        XO0 xo0 = this.f16930e;
        WO0 wo0 = this.f16929d;
        if (wo0 != null) {
            wo0.m7927j(i, obj);
        } else {
            XO0 xo02 = XO0.f17634d;
            xo0.m8204j(i, obj);
        }
        this.f16926a = xo0.f17635a;
        this.f16928c++;
    }

    /* renamed from: l */
    public final void m7928l() {
        int i;
        i = ((AbstractList) this.f16930e).modCount;
        if (i != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m7928l();
        for (int i = this.f16928c - 1; i >= 0; i--) {
            if (AbstractC10379bz0.m10859k(this.f16926a[this.f16927b + i], obj)) {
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
    public final void m7929m() {
        if (this.f16930e.f17637c) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: n */
    public final Object m7930n(int i) {
        Object m8207n;
        ((AbstractList) this).modCount++;
        WO0 wo0 = this.f16929d;
        if (wo0 != null) {
            m8207n = wo0.m7930n(i);
        } else {
            XO0 xo0 = XO0.f17634d;
            m8207n = this.f16930e.m8207n(i);
        }
        this.f16928c--;
        return m8207n;
    }

    /* renamed from: o */
    public final void m7931o(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        WO0 wo0 = this.f16929d;
        if (wo0 != null) {
            wo0.m7931o(i, i2);
        } else {
            XO0 xo0 = XO0.f17634d;
            this.f16930e.m8208o(i, i2);
        }
        this.f16928c -= i2;
    }

    /* renamed from: q */
    public final int m7932q(int i, int i2, Collection collection, boolean z) {
        int m8209q;
        WO0 wo0 = this.f16929d;
        if (wo0 != null) {
            m8209q = wo0.m7932q(i, i2, collection, z);
        } else {
            XO0 xo0 = XO0.f17634d;
            m8209q = this.f16930e.m8209q(i, i2, collection, z);
        }
        if (m8209q > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f16928c -= m8209q;
        return m8209q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m7929m();
        m7928l();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            mo1985b(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        m7929m();
        m7928l();
        return m7932q(this.f16927b, this.f16928c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        m7929m();
        m7928l();
        return m7932q(this.f16927b, this.f16928c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m7929m();
        m7928l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f16928c;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        Object[] objArr = this.f16926a;
        int i3 = this.f16927b + i;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i3 = this.f16928c;
        c6667h1.getClass();
        C6667h1.m29976d(i, i2, i3);
        return new WO0(this.f16926a, this.f16927b + i, i2 - i, this, this.f16930e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        m7928l();
        int length = objArr.length;
        int i = this.f16928c;
        int i2 = this.f16927b;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f16926a, i2, i + i2, objArr.getClass());
            AbstractC10379bz0.m10864p(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        AbstractC7626li.m32291j0(this.f16926a, 0, objArr, i2, i + i2);
        int i3 = this.f16928c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m7928l();
        return AbstractC12937rh0.m33916j(this.f16926a, this.f16927b, this.f16928c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        m7928l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f16928c;
        c6667h1.getClass();
        C6667h1.m29975c(i, i2);
        return new C11476ik0(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m7929m();
        m7928l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f16928c;
        c6667h1.getClass();
        C6667h1.m29975c(i, i2);
        m7927j(this.f16927b + i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        m7929m();
        m7928l();
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f16928c;
        c6667h1.getClass();
        C6667h1.m29975c(i, i2);
        int size = collection.size();
        m7926f(this.f16927b + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m7928l();
        Object[] objArr = this.f16926a;
        int i = this.f16928c;
        int i2 = this.f16927b;
        return AbstractC7626li.m32296o0(objArr, i2, i + i2);
    }
}
