package com.adjust.sdk.sig;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p000.GD0;

/* renamed from: com.adjust.sdk.sig.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2384e extends AbstractList implements List, InterfaceC2446q1 {

    /* renamed from: d */
    public static final Object[] f22975d = new Object[0];

    /* renamed from: a */
    public int f22976a;

    /* renamed from: b */
    public Object[] f22977b = f22975d;

    /* renamed from: c */
    public int f22978c;

    /* renamed from: a */
    public final void m11397a(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f22977b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f22975d) {
            if (i < 10) {
                i = 10;
            }
            this.f22977b = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        int i3 = this.f22976a;
        System.arraycopy(objArr, i3, objArr2, 0, objArr.length - i3);
        Object[] objArr3 = this.f22977b;
        int length2 = objArr3.length;
        int i4 = this.f22976a;
        System.arraycopy(objArr3, 0, objArr2, length2 - i4, i4);
        this.f22976a = 0;
        this.f22977b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.f22978c;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        m11397a(i2 + 1);
        int m11400c = m11400c(this.f22976a + i);
        int i3 = this.f22978c;
        int i4 = (i3 + 1) >> 1;
        int i5 = this.f22976a;
        if (i < i4) {
            int length = m11400c == 0 ? this.f22977b.length - 1 : m11400c - 1;
            int length2 = i5 == 0 ? this.f22977b.length - 1 : i5 - 1;
            Object[] objArr = this.f22977b;
            if (length >= i5) {
                objArr[length2] = objArr[i5];
                int i6 = i5 + 1;
                System.arraycopy(objArr, i6, objArr, i5, (length + 1) - i6);
            } else {
                System.arraycopy(objArr, i5, objArr, i5 - 1, objArr.length - i5);
                Object[] objArr2 = this.f22977b;
                objArr2[objArr2.length - 1] = objArr2[0];
                System.arraycopy(objArr2, 1, objArr2, 0, length);
            }
            this.f22977b[length] = obj;
            this.f22976a = length2;
        } else {
            int m11400c2 = m11400c(i5 + i3);
            Object[] objArr3 = this.f22977b;
            if (m11400c < m11400c2) {
                System.arraycopy(objArr3, m11400c, objArr3, m11400c + 1, m11400c2 - m11400c);
            } else {
                System.arraycopy(objArr3, 0, objArr3, 1, m11400c2);
                Object[] objArr4 = this.f22977b;
                objArr4[0] = objArr4[objArr4.length - 1];
                System.arraycopy(objArr4, m11400c, objArr4, m11400c + 1, (objArr4.length - 1) - m11400c);
            }
            this.f22977b[m11400c] = obj;
        }
        this.f22978c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        int i2 = this.f22978c;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        int i3 = this.f22978c;
        if (i == i3) {
            return addAll(collection);
        }
        ((AbstractList) this).modCount++;
        m11397a(collection.size() + i3);
        int m11400c = m11400c(this.f22976a + this.f22978c);
        int m11400c2 = m11400c(this.f22976a + i);
        int size = collection.size();
        if (i < ((this.f22978c + 1) >> 1)) {
            int i4 = this.f22976a;
            int i5 = i4 - size;
            if (m11400c2 >= i4) {
                Object[] objArr = this.f22977b;
                if (i5 >= 0) {
                    System.arraycopy(objArr, i4, objArr, i5, m11400c2 - i4);
                } else {
                    i5 += objArr.length;
                    int i6 = m11400c2 - i4;
                    int length = objArr.length - i5;
                    if (length >= i6) {
                        System.arraycopy(objArr, i4, objArr, i5, i6);
                    } else {
                        System.arraycopy(objArr, i4, objArr, i5, (i4 + length) - i4);
                        Object[] objArr2 = this.f22977b;
                        int i7 = this.f22976a + length;
                        System.arraycopy(objArr2, i7, objArr2, 0, m11400c2 - i7);
                    }
                }
            } else {
                Object[] objArr3 = this.f22977b;
                System.arraycopy(objArr3, i4, objArr3, i5, objArr3.length - i4);
                Object[] objArr4 = this.f22977b;
                if (size >= m11400c2) {
                    System.arraycopy(objArr4, 0, objArr4, objArr4.length - size, m11400c2);
                } else {
                    System.arraycopy(objArr4, 0, objArr4, objArr4.length - size, size);
                    Object[] objArr5 = this.f22977b;
                    System.arraycopy(objArr5, size, objArr5, 0, m11400c2 - size);
                }
            }
            this.f22976a = i5;
            m11398a(m11399b(m11400c2 - size), collection);
        } else {
            int i8 = m11400c2 + size;
            Object[] objArr6 = this.f22977b;
            if (m11400c2 < m11400c) {
                int i9 = size + m11400c;
                if (i9 <= objArr6.length) {
                    System.arraycopy(objArr6, m11400c2, objArr6, i8, m11400c - m11400c2);
                } else if (i8 >= objArr6.length) {
                    System.arraycopy(objArr6, m11400c2, objArr6, i8 - objArr6.length, m11400c - m11400c2);
                } else {
                    int length2 = m11400c - (i9 - objArr6.length);
                    System.arraycopy(objArr6, length2, objArr6, 0, m11400c - length2);
                    Object[] objArr7 = this.f22977b;
                    System.arraycopy(objArr7, m11400c2, objArr7, i8, length2 - m11400c2);
                }
            } else {
                System.arraycopy(objArr6, 0, objArr6, size, m11400c);
                Object[] objArr8 = this.f22977b;
                if (i8 >= objArr8.length) {
                    System.arraycopy(objArr8, m11400c2, objArr8, i8 - objArr8.length, objArr8.length - m11400c2);
                } else {
                    int length3 = objArr8.length - size;
                    System.arraycopy(objArr8, length3, objArr8, 0, objArr8.length - length3);
                    Object[] objArr9 = this.f22977b;
                    System.arraycopy(objArr9, m11400c2, objArr9, i8, (objArr9.length - size) - m11400c2);
                }
            }
            m11398a(m11400c2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        ((AbstractList) this).modCount++;
        m11397a(this.f22978c + 1);
        int i = this.f22976a;
        if (i == 0) {
            i = this.f22977b.length;
        }
        int i2 = i - 1;
        this.f22976a = i2;
        this.f22977b[i2] = obj;
        this.f22978c++;
    }

    public final void addLast(Object obj) {
        ((AbstractList) this).modCount++;
        m11397a(this.f22978c + 1);
        this.f22977b[m11400c(this.f22976a + this.f22978c)] = obj;
        this.f22978c++;
    }

    /* renamed from: b */
    public final int m11399b(int i) {
        return i < 0 ? i + this.f22977b.length : i;
    }

    /* renamed from: c */
    public final int m11400c(int i) {
        Object[] objArr = this.f22977b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            ((AbstractList) this).modCount++;
            int m11400c = m11400c(this.f22976a + this.f22978c);
            int i = this.f22976a;
            Object[] objArr = this.f22977b;
            if (i < m11400c) {
                Arrays.fill(objArr, i, m11400c, (Object) null);
            } else {
                Arrays.fill(objArr, i, objArr.length, (Object) null);
                Arrays.fill(this.f22977b, 0, m11400c, (Object) null);
            }
        }
        this.f22976a = 0;
        this.f22978c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final Object m11401d(int i) {
        int i2 = this.f22978c;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
        if (i == i2 - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        ((AbstractList) this).modCount++;
        int m11400c = m11400c(this.f22976a + i);
        Object[] objArr = this.f22977b;
        Object obj = objArr[m11400c];
        int i3 = this.f22978c;
        int i4 = i3 >> 1;
        int i5 = this.f22976a;
        if (i < i4) {
            if (m11400c >= i5) {
                System.arraycopy(objArr, i5, objArr, i5 + 1, m11400c - i5);
            } else {
                System.arraycopy(objArr, 0, objArr, 1, m11400c);
                Object[] objArr2 = this.f22977b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i6 = this.f22976a;
                System.arraycopy(objArr2, i6, objArr2, i6 + 1, (objArr2.length - 1) - i6);
            }
            Object[] objArr3 = this.f22977b;
            int i7 = this.f22976a;
            objArr3[i7] = null;
            this.f22976a = i7 != objArr3.length - 1 ? i7 + 1 : 0;
        } else {
            int m11400c2 = m11400c((i3 - 1) + i5);
            Object[] objArr4 = this.f22977b;
            if (m11400c <= m11400c2) {
                int i8 = m11400c + 1;
                System.arraycopy(objArr4, i8, objArr4, m11400c, (m11400c2 + 1) - i8);
            } else {
                int i9 = m11400c + 1;
                System.arraycopy(objArr4, i9, objArr4, m11400c, objArr4.length - i9);
                Object[] objArr5 = this.f22977b;
                objArr5[objArr5.length - 1] = objArr5[0];
                System.arraycopy(objArr5, 1, objArr5, 0, m11400c2);
            }
            this.f22977b[m11400c2] = null;
        }
        this.f22978c--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.f22978c;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
        return this.f22977b[m11400c(this.f22976a + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int m11400c = m11400c(this.f22976a + this.f22978c);
        int i2 = this.f22976a;
        if (i2 < m11400c) {
            while (i2 < m11400c) {
                if (AbstractC2396g1.m11406a(obj, this.f22977b[i2])) {
                    i = this.f22976a;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 < m11400c) {
            return -1;
        }
        int length = this.f22977b.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < m11400c; i3++) {
                    if (AbstractC2396g1.m11406a(obj, this.f22977b[i3])) {
                        i2 = i3 + this.f22977b.length;
                        i = this.f22976a;
                    }
                }
                return -1;
            }
            if (AbstractC2396g1.m11406a(obj, this.f22977b[i2])) {
                i = this.f22976a;
                break;
            }
            i2++;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f22978c == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int m11400c = m11400c(this.f22976a + this.f22978c);
        int i2 = this.f22976a;
        if (i2 < m11400c) {
            length = m11400c - 1;
            if (i2 <= length) {
                while (!AbstractC2396g1.m11406a(obj, this.f22977b[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.f22976a;
                return length - i;
            }
            return -1;
        }
        if (i2 > m11400c) {
            while (true) {
                m11400c--;
                Object[] objArr = this.f22977b;
                if (-1 >= m11400c) {
                    length = objArr.length - 1;
                    int i3 = this.f22976a;
                    if (i3 <= length) {
                        while (!AbstractC2396g1.m11406a(obj, this.f22977b[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.f22976a;
                    }
                } else if (AbstractC2396g1.m11406a(obj, objArr[m11400c])) {
                    length = m11400c + this.f22977b.length;
                    i = this.f22976a;
                    break;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return m11401d(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int m11400c;
        Object[] objArr;
        boolean z = false;
        if (!isEmpty() && this.f22977b.length != 0) {
            int m11400c2 = m11400c(this.f22976a + this.f22978c);
            int i = this.f22976a;
            if (i < m11400c2) {
                m11400c = i;
                while (true) {
                    objArr = this.f22977b;
                    if (i >= m11400c2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.f22977b[m11400c] = obj;
                        m11400c++;
                    }
                    i++;
                }
                Arrays.fill(objArr, m11400c, m11400c2, (Object) null);
            } else {
                int length = this.f22977b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.f22977b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f22977b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                m11400c = m11400c(i2);
                for (int i3 = 0; i3 < m11400c2; i3++) {
                    Object[] objArr3 = this.f22977b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        Object[] objArr4 = this.f22977b;
                        objArr4[m11400c] = obj3;
                        m11400c = m11400c == objArr4.length - 1 ? 0 : m11400c + 1;
                    }
                }
                z = z2;
            }
            if (z) {
                ((AbstractList) this).modCount++;
                this.f22978c = m11399b(m11400c - this.f22976a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f22977b;
        int i = this.f22976a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f22976a = i == objArr.length + (-1) ? 0 : i + 1;
        this.f22978c--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        ((AbstractList) this).modCount++;
        int m11400c = m11400c((size() - 1) + this.f22976a);
        Object[] objArr = this.f22977b;
        Object obj = objArr[m11400c];
        objArr[m11400c] = null;
        this.f22978c--;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        int i3 = this.f22978c;
        if (i < 0 || i2 > i3) {
            StringBuilder m2533o = GD0.m2533o(i, "fromIndex: ", i2, ", toIndex: ", ", size: ");
            m2533o.append(i3);
            throw new IndexOutOfBoundsException(m2533o.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "fromIndex: ", i2, " > toIndex: "));
        }
        int i4 = i2 - i;
        if (i4 == 0) {
            return;
        }
        if (i4 == i3) {
            clear();
            return;
        }
        if (i4 == 1) {
            m11401d(i);
            return;
        }
        ((AbstractList) this).modCount++;
        int i5 = i3 - i2;
        int i6 = this.f22976a;
        if (i < i5) {
            int m11400c = m11400c((i - 1) + i6);
            int m11400c2 = m11400c(this.f22976a + (i2 - 1));
            while (i > 0) {
                int i7 = m11400c + 1;
                int min = Math.min(i, Math.min(i7, m11400c2 + 1));
                Object[] objArr = this.f22977b;
                int i8 = m11400c2 - min;
                int i9 = m11400c - min;
                int i10 = i9 + 1;
                System.arraycopy(objArr, i10, objArr, i8 + 1, i7 - i10);
                m11400c = m11399b(i9);
                m11400c2 = m11399b(i8);
                i -= min;
            }
            int m11400c3 = m11400c(this.f22976a + i4);
            int i11 = this.f22976a;
            Object[] objArr2 = this.f22977b;
            if (i11 < m11400c3) {
                Arrays.fill(objArr2, i11, m11400c3, (Object) null);
            } else {
                Arrays.fill(objArr2, i11, objArr2.length, (Object) null);
                Arrays.fill(this.f22977b, 0, m11400c3, (Object) null);
            }
            this.f22976a = m11400c3;
        } else {
            int m11400c4 = m11400c(i6 + i2);
            int m11400c5 = m11400c(this.f22976a + i);
            int i12 = this.f22978c;
            while (true) {
                i12 -= i2;
                if (i12 <= 0) {
                    break;
                }
                Object[] objArr3 = this.f22977b;
                i2 = Math.min(i12, Math.min(objArr3.length - m11400c4, objArr3.length - m11400c5));
                Object[] objArr4 = this.f22977b;
                int i13 = m11400c4 + i2;
                System.arraycopy(objArr4, m11400c4, objArr4, m11400c5, i13 - m11400c4);
                m11400c4 = m11400c(i13);
                m11400c5 = m11400c(m11400c5 + i2);
            }
            int m11400c6 = m11400c(this.f22976a + this.f22978c);
            int m11399b = m11399b(m11400c6 - i4);
            Object[] objArr5 = this.f22977b;
            if (m11399b < m11400c6) {
                Arrays.fill(objArr5, m11399b, m11400c6, (Object) null);
            } else {
                Arrays.fill(objArr5, m11399b, objArr5.length, (Object) null);
                Arrays.fill(this.f22977b, 0, m11400c6, (Object) null);
            }
        }
        this.f22978c -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int m11400c;
        Object[] objArr;
        boolean z = false;
        if (!isEmpty() && this.f22977b.length != 0) {
            int m11400c2 = m11400c(this.f22976a + this.f22978c);
            int i = this.f22976a;
            if (i < m11400c2) {
                m11400c = i;
                while (true) {
                    objArr = this.f22977b;
                    if (i >= m11400c2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.f22977b[m11400c] = obj;
                        m11400c++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(objArr, m11400c, m11400c2, (Object) null);
            } else {
                int length = this.f22977b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.f22977b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.f22977b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                m11400c = m11400c(i2);
                for (int i3 = 0; i3 < m11400c2; i3++) {
                    Object[] objArr3 = this.f22977b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        Object[] objArr4 = this.f22977b;
                        objArr4[m11400c] = obj3;
                        m11400c = m11400c == objArr4.length - 1 ? 0 : m11400c + 1;
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                ((AbstractList) this).modCount++;
                this.f22978c = m11399b(m11400c - this.f22976a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int i2 = this.f22978c;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
        int m11400c = m11400c(this.f22976a + i);
        Object[] objArr = this.f22977b;
        Object obj2 = objArr[m11400c];
        objArr[m11400c] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22978c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f22978c]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        m11401d(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.f22978c;
        if (length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        int m11400c = m11400c(this.f22976a + this.f22978c);
        int i2 = this.f22976a;
        if (i2 < m11400c) {
            System.arraycopy(this.f22977b, i2, objArr, 0, m11400c - i2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f22977b;
            int i3 = this.f22976a;
            System.arraycopy(objArr2, i3, objArr, 0, objArr2.length - i3);
            Object[] objArr3 = this.f22977b;
            System.arraycopy(objArr3, 0, objArr, objArr3.length - this.f22976a, m11400c);
        }
        int i4 = this.f22978c;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    /* renamed from: a */
    public final void m11398a(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f22977b.length;
        while (i < length && it.hasNext()) {
            this.f22977b[i] = it.next();
            i++;
        }
        int i2 = this.f22976a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f22977b[i3] = it.next();
        }
        this.f22978c = collection.size() + this.f22978c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        m11397a(collection.size() + this.f22978c);
        m11398a(m11400c(this.f22976a + this.f22978c), collection);
        return true;
    }
}
