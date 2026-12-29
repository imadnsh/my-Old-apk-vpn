package p000;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: Rh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1181Rh extends AbstractC0465H1 {

    /* renamed from: d */
    public static final Object[] f13287d = new Object[0];

    /* renamed from: a */
    public int f13288a;

    /* renamed from: b */
    public Object[] f13289b;

    /* renamed from: c */
    public int f13290c;

    public C1181Rh() {
        this.f13289b = f13287d;
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: a */
    public final int mo1984a() {
        return this.f13290c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        m6467r();
        m6460f(collection.size() + mo1984a());
        m6459d(m6466q(mo1984a() + this.f13288a), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m6467r();
        m6460f(this.f13290c + 1);
        int i = this.f13288a;
        if (i == 0) {
            Object[] objArr = this.f13289b;
            AbstractC10379bz0.m10865q(objArr, "<this>");
            i = objArr.length;
        }
        int i2 = i - 1;
        this.f13288a = i2;
        this.f13289b[i2] = obj;
        this.f13290c++;
    }

    public final void addLast(Object obj) {
        m6467r();
        m6460f(mo1984a() + 1);
        this.f13289b[m6466q(mo1984a() + this.f13288a)] = obj;
        this.f13290c = mo1984a() + 1;
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: b */
    public final Object mo1985b(int i) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f13290c;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        if (i == Uv2.m7475H(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        m6467r();
        int m6466q = m6466q(this.f13288a + i);
        Object[] objArr = this.f13289b;
        Object obj = objArr[m6466q];
        if (i < (this.f13290c >> 1)) {
            int i3 = this.f13288a;
            if (m6466q >= i3) {
                AbstractC7626li.m32291j0(objArr, i3 + 1, objArr, i3, m6466q);
            } else {
                AbstractC7626li.m32291j0(objArr, 1, objArr, 0, m6466q);
                Object[] objArr2 = this.f13289b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.f13288a;
                AbstractC7626li.m32291j0(objArr2, i4 + 1, objArr2, i4, objArr2.length - 1);
            }
            Object[] objArr3 = this.f13289b;
            int i5 = this.f13288a;
            objArr3[i5] = null;
            this.f13288a = m6462l(i5);
        } else {
            int m6466q2 = m6466q(Uv2.m7475H(this) + this.f13288a);
            if (m6466q <= m6466q2) {
                Object[] objArr4 = this.f13289b;
                AbstractC7626li.m32291j0(objArr4, m6466q, objArr4, m6466q + 1, m6466q2 + 1);
            } else {
                Object[] objArr5 = this.f13289b;
                AbstractC7626li.m32291j0(objArr5, m6466q, objArr5, m6466q + 1, objArr5.length);
                Object[] objArr6 = this.f13289b;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC7626li.m32291j0(objArr6, 0, objArr6, 1, m6466q2 + 1);
            }
            this.f13289b[m6466q2] = null;
        }
        this.f13290c--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m6467r();
            m6465o(this.f13288a, m6466q(mo1984a() + this.f13288a));
        }
        this.f13288a = 0;
        this.f13290c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final void m6459d(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f13289b.length;
        while (i < length && it.hasNext()) {
            this.f13289b[i] = it.next();
            i++;
        }
        int i2 = this.f13288a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f13289b[i3] = it.next();
        }
        this.f13290c = collection.size() + this.f13290c;
    }

    /* renamed from: f */
    public final void m6460f(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f13289b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f13287d) {
            if (i < 10) {
                i = 10;
            }
            this.f13289b = new Object[i];
            return;
        }
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int length = objArr.length;
        c6667h1.getClass();
        Object[] objArr2 = new Object[C6667h1.m29977e(length, i)];
        Object[] objArr3 = this.f13289b;
        AbstractC7626li.m32291j0(objArr3, 0, objArr2, this.f13288a, objArr3.length);
        Object[] objArr4 = this.f13289b;
        int length2 = objArr4.length;
        int i2 = this.f13288a;
        AbstractC7626li.m32291j0(objArr4, length2 - i2, objArr2, 0, i2);
        this.f13288a = 0;
        this.f13289b = objArr2;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f13289b[this.f13288a];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f13290c;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        return this.f13289b[m6466q(this.f13288a + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int m6466q = m6466q(mo1984a() + this.f13288a);
        int i2 = this.f13288a;
        if (i2 < m6466q) {
            while (i2 < m6466q) {
                if (AbstractC10379bz0.m10859k(obj, this.f13289b[i2])) {
                    i = this.f13288a;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 < m6466q) {
            return -1;
        }
        int length = this.f13289b.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < m6466q; i3++) {
                    if (AbstractC10379bz0.m10859k(obj, this.f13289b[i3])) {
                        i2 = i3 + this.f13289b.length;
                        i = this.f13288a;
                    }
                }
                return -1;
            }
            if (AbstractC10379bz0.m10859k(obj, this.f13289b[i2])) {
                i = this.f13288a;
                break;
            }
            i2++;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo1984a() == 0;
    }

    /* renamed from: j */
    public final Object m6461j() {
        if (isEmpty()) {
            return null;
        }
        return this.f13289b[this.f13288a];
    }

    /* renamed from: l */
    public final int m6462l(int i) {
        AbstractC10379bz0.m10865q(this.f13289b, "<this>");
        if (i == r0.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f13289b[m6466q(Uv2.m7475H(this) + this.f13288a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int m6466q = m6466q(this.f13290c + this.f13288a);
        int i2 = this.f13288a;
        if (i2 < m6466q) {
            length = m6466q - 1;
            if (i2 <= length) {
                while (!AbstractC10379bz0.m10859k(obj, this.f13289b[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.f13288a;
                return length - i;
            }
            return -1;
        }
        if (i2 > m6466q) {
            int i3 = m6466q - 1;
            while (true) {
                if (-1 >= i3) {
                    Object[] objArr = this.f13289b;
                    AbstractC10379bz0.m10865q(objArr, "<this>");
                    length = objArr.length - 1;
                    int i4 = this.f13288a;
                    if (i4 <= length) {
                        while (!AbstractC10379bz0.m10859k(obj, this.f13289b[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i = this.f13288a;
                    }
                } else {
                    if (AbstractC10379bz0.m10859k(obj, this.f13289b[i3])) {
                        length = i3 + this.f13289b.length;
                        i = this.f13288a;
                        break;
                    }
                    i3--;
                }
            }
        }
        return -1;
    }

    /* renamed from: m */
    public final Object m6463m() {
        if (isEmpty()) {
            return null;
        }
        return this.f13289b[m6466q(Uv2.m7475H(this) + this.f13288a)];
    }

    /* renamed from: n */
    public final int m6464n(int i) {
        return i < 0 ? i + this.f13289b.length : i;
    }

    /* renamed from: o */
    public final void m6465o(int i, int i2) {
        if (i < i2) {
            AbstractC7626li.m32298q0(i, i2, null, this.f13289b);
            return;
        }
        Object[] objArr = this.f13289b;
        AbstractC7626li.m32298q0(i, objArr.length, null, objArr);
        AbstractC7626li.m32298q0(0, i2, null, this.f13289b);
    }

    /* renamed from: q */
    public final int m6466q(int i) {
        Object[] objArr = this.f13289b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    /* renamed from: r */
    public final void m6467r() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        mo1985b(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int m6466q;
        AbstractC10379bz0.m10865q(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f13289b.length != 0) {
            int m6466q2 = m6466q(mo1984a() + this.f13288a);
            int i = this.f13288a;
            if (i < m6466q2) {
                m6466q = i;
                while (i < m6466q2) {
                    Object obj = this.f13289b[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.f13289b[m6466q] = obj;
                        m6466q++;
                    }
                    i++;
                }
                AbstractC7626li.m32298q0(m6466q, m6466q2, null, this.f13289b);
            } else {
                int length = this.f13289b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.f13289b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f13289b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                m6466q = m6466q(i2);
                for (int i3 = 0; i3 < m6466q2; i3++) {
                    Object[] objArr2 = this.f13289b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.f13289b[m6466q] = obj3;
                        m6466q = m6462l(m6466q);
                    }
                }
                z = z2;
            }
            if (z) {
                m6467r();
                this.f13290c = m6464n(m6466q - this.f13288a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m6467r();
        Object[] objArr = this.f13289b;
        int i = this.f13288a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f13288a = m6462l(i);
        this.f13290c = mo1984a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m6467r();
        int m6466q = m6466q(Uv2.m7475H(this) + this.f13288a);
        Object[] objArr = this.f13289b;
        Object obj = objArr[m6466q];
        objArr[m6466q] = null;
        this.f13290c = mo1984a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i3 = this.f13290c;
        c6667h1.getClass();
        C6667h1.m29976d(i, i2, i3);
        int i4 = i2 - i;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.f13290c) {
            clear();
            return;
        }
        if (i4 == 1) {
            mo1985b(i);
            return;
        }
        m6467r();
        if (i < this.f13290c - i2) {
            int m6466q = m6466q(this.f13288a + (i - 1));
            int m6466q2 = m6466q(this.f13288a + (i2 - 1));
            while (i > 0) {
                int i5 = m6466q + 1;
                int min = Math.min(i, Math.min(i5, m6466q2 + 1));
                Object[] objArr = this.f13289b;
                int i6 = m6466q2 - min;
                int i7 = m6466q - min;
                AbstractC7626li.m32291j0(objArr, i6 + 1, objArr, i7 + 1, i5);
                m6466q = m6464n(i7);
                m6466q2 = m6464n(i6);
                i -= min;
            }
            int m6466q3 = m6466q(this.f13288a + i4);
            m6465o(this.f13288a, m6466q3);
            this.f13288a = m6466q3;
        } else {
            int m6466q4 = m6466q(this.f13288a + i2);
            int m6466q5 = m6466q(this.f13288a + i);
            int i8 = this.f13290c;
            while (true) {
                i8 -= i2;
                if (i8 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f13289b;
                i2 = Math.min(i8, Math.min(objArr2.length - m6466q4, objArr2.length - m6466q5));
                Object[] objArr3 = this.f13289b;
                int i9 = m6466q4 + i2;
                AbstractC7626li.m32291j0(objArr3, m6466q5, objArr3, m6466q4, i9);
                m6466q4 = m6466q(i9);
                m6466q5 = m6466q(m6466q5 + i2);
            }
            int m6466q6 = m6466q(this.f13290c + this.f13288a);
            m6465o(m6464n(m6466q6 - i4), m6466q6);
        }
        this.f13290c -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int m6466q;
        AbstractC10379bz0.m10865q(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f13289b.length != 0) {
            int m6466q2 = m6466q(mo1984a() + this.f13288a);
            int i = this.f13288a;
            if (i < m6466q2) {
                m6466q = i;
                while (i < m6466q2) {
                    Object obj = this.f13289b[i];
                    if (collection.contains(obj)) {
                        this.f13289b[m6466q] = obj;
                        m6466q++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                AbstractC7626li.m32298q0(m6466q, m6466q2, null, this.f13289b);
            } else {
                int length = this.f13289b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.f13289b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.f13289b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                m6466q = m6466q(i2);
                for (int i3 = 0; i3 < m6466q2; i3++) {
                    Object[] objArr2 = this.f13289b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.f13289b[m6466q] = obj3;
                        m6466q = m6462l(m6466q);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                m6467r();
                this.f13290c = m6464n(m6466q - this.f13288a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f13290c;
        c6667h1.getClass();
        C6667h1.m29974b(i, i2);
        int m6466q = m6466q(this.f13288a + i);
        Object[] objArr = this.f13289b;
        Object obj2 = objArr[m6466q];
        objArr[m6466q] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo1984a()]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i3 = this.f13290c;
        c6667h1.getClass();
        C6667h1.m29975c(i, i3);
        if (i == this.f13290c) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        m6467r();
        m6460f(this.f13290c + 1);
        int m6466q = m6466q(this.f13288a + i);
        int i4 = this.f13290c;
        if (i < ((i4 + 1) >> 1)) {
            if (m6466q == 0) {
                Object[] objArr = this.f13289b;
                AbstractC10379bz0.m10865q(objArr, "<this>");
                m6466q = objArr.length;
            }
            int i5 = m6466q - 1;
            int i6 = this.f13288a;
            if (i6 == 0) {
                Object[] objArr2 = this.f13289b;
                AbstractC10379bz0.m10865q(objArr2, "<this>");
                i2 = objArr2.length - 1;
            } else {
                i2 = i6 - 1;
            }
            int i7 = this.f13288a;
            if (i5 >= i7) {
                Object[] objArr3 = this.f13289b;
                objArr3[i2] = objArr3[i7];
                AbstractC7626li.m32291j0(objArr3, i7, objArr3, i7 + 1, i5 + 1);
            } else {
                Object[] objArr4 = this.f13289b;
                AbstractC7626li.m32291j0(objArr4, i7 - 1, objArr4, i7, objArr4.length);
                Object[] objArr5 = this.f13289b;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC7626li.m32291j0(objArr5, 0, objArr5, 1, i5 + 1);
            }
            this.f13289b[i5] = obj;
            this.f13288a = i2;
        } else {
            int m6466q2 = m6466q(i4 + this.f13288a);
            if (m6466q < m6466q2) {
                Object[] objArr6 = this.f13289b;
                AbstractC7626li.m32291j0(objArr6, m6466q + 1, objArr6, m6466q, m6466q2);
            } else {
                Object[] objArr7 = this.f13289b;
                AbstractC7626li.m32291j0(objArr7, 1, objArr7, 0, m6466q2);
                Object[] objArr8 = this.f13289b;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC7626li.m32291j0(objArr8, m6466q + 1, objArr8, m6466q, objArr8.length - 1);
            }
            this.f13289b[m6466q] = obj;
        }
        this.f13290c++;
    }

    public C1181Rh(int i) {
        this.f13289b = new Object[6];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        int length = objArr.length;
        int i = this.f13290c;
        if (length < i) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int m6466q = m6466q(this.f13290c + this.f13288a);
        int i2 = this.f13288a;
        if (i2 < m6466q) {
            AbstractC7626li.m32294m0(this.f13289b, i2, objArr, m6466q, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f13289b;
            AbstractC7626li.m32291j0(objArr2, 0, objArr, this.f13288a, objArr2.length);
            Object[] objArr3 = this.f13289b;
            AbstractC7626li.m32291j0(objArr3, objArr3.length - this.f13288a, objArr, 0, m6466q);
        }
        int i3 = this.f13290c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public C1181Rh(List list) {
        Object[] array = list.toArray(new Object[0]);
        this.f13289b = array;
        this.f13290c = array.length;
        if (array.length == 0) {
            this.f13289b = f13287d;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int i2 = this.f13290c;
        c6667h1.getClass();
        C6667h1.m29975c(i, i2);
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.f13290c) {
            return addAll(collection);
        }
        m6467r();
        m6460f(collection.size() + this.f13290c);
        int m6466q = m6466q(this.f13290c + this.f13288a);
        int m6466q2 = m6466q(this.f13288a + i);
        int size = collection.size();
        if (i < ((this.f13290c + 1) >> 1)) {
            int i3 = this.f13288a;
            int i4 = i3 - size;
            if (m6466q2 < i3) {
                Object[] objArr = this.f13289b;
                AbstractC7626li.m32291j0(objArr, i4, objArr, i3, objArr.length);
                if (size >= m6466q2) {
                    Object[] objArr2 = this.f13289b;
                    AbstractC7626li.m32291j0(objArr2, objArr2.length - size, objArr2, 0, m6466q2);
                } else {
                    Object[] objArr3 = this.f13289b;
                    AbstractC7626li.m32291j0(objArr3, objArr3.length - size, objArr3, 0, size);
                    Object[] objArr4 = this.f13289b;
                    AbstractC7626li.m32291j0(objArr4, 0, objArr4, size, m6466q2);
                }
            } else if (i4 >= 0) {
                Object[] objArr5 = this.f13289b;
                AbstractC7626li.m32291j0(objArr5, i4, objArr5, i3, m6466q2);
            } else {
                Object[] objArr6 = this.f13289b;
                i4 += objArr6.length;
                int i5 = m6466q2 - i3;
                int length = objArr6.length - i4;
                if (length >= i5) {
                    AbstractC7626li.m32291j0(objArr6, i4, objArr6, i3, m6466q2);
                } else {
                    AbstractC7626li.m32291j0(objArr6, i4, objArr6, i3, i3 + length);
                    Object[] objArr7 = this.f13289b;
                    AbstractC7626li.m32291j0(objArr7, 0, objArr7, this.f13288a + length, m6466q2);
                }
            }
            this.f13288a = i4;
            m6459d(m6464n(m6466q2 - size), collection);
            return true;
        }
        int i6 = m6466q2 + size;
        if (m6466q2 < m6466q) {
            int i7 = size + m6466q;
            Object[] objArr8 = this.f13289b;
            if (i7 <= objArr8.length) {
                AbstractC7626li.m32291j0(objArr8, i6, objArr8, m6466q2, m6466q);
            } else if (i6 >= objArr8.length) {
                AbstractC7626li.m32291j0(objArr8, i6 - objArr8.length, objArr8, m6466q2, m6466q);
            } else {
                int length2 = m6466q - (i7 - objArr8.length);
                AbstractC7626li.m32291j0(objArr8, 0, objArr8, length2, m6466q);
                Object[] objArr9 = this.f13289b;
                AbstractC7626li.m32291j0(objArr9, i6, objArr9, m6466q2, length2);
            }
        } else {
            Object[] objArr10 = this.f13289b;
            AbstractC7626li.m32291j0(objArr10, size, objArr10, 0, m6466q);
            Object[] objArr11 = this.f13289b;
            if (i6 >= objArr11.length) {
                AbstractC7626li.m32291j0(objArr11, i6 - objArr11.length, objArr11, m6466q2, objArr11.length);
            } else {
                AbstractC7626li.m32291j0(objArr11, 0, objArr11, objArr11.length - size, objArr11.length);
                Object[] objArr12 = this.f13289b;
                AbstractC7626li.m32291j0(objArr12, i6, objArr12, m6466q2, objArr12.length - size);
            }
        }
        m6459d(m6466q2, collection);
        return true;
    }
}
