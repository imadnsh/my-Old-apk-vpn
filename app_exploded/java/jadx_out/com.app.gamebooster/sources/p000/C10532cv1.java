package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: cv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10532cv1 extends AbstractC1003P1 implements RandomAccess {

    /* renamed from: d */
    public static final C10532cv1 f42888d = new C10532cv1(new Object[0], 0, false);

    /* renamed from: b */
    public Object[] f42889b;

    /* renamed from: c */
    public int f42890c;

    public C10532cv1(Object[] objArr, int i, boolean z) {
        this.f11308a = z;
        this.f42889b = objArr;
        this.f42890c = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m5485a();
        int i = this.f42890c;
        Object[] objArr = this.f42889b;
        if (i == objArr.length) {
            this.f42889b = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f42889b;
        int i2 = this.f42890c;
        this.f42890c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m28622b(int i) {
        if (i < 0 || i >= this.f42890c) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f42890c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
    }

    /* renamed from: d */
    public final C10532cv1 m28623d(int i) {
        if (i >= this.f42890c) {
            return new C10532cv1(Arrays.copyOf(this.f42889b, i), this.f42890c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m28622b(i);
        return this.f42889b[i];
    }

    @Override // p000.AbstractC1003P1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m5485a();
        m28622b(i);
        Object[] objArr = this.f42889b;
        Object obj = objArr[i];
        if (i < this.f42890c - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.f42890c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m5485a();
        m28622b(i);
        Object[] objArr = this.f42889b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42890c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m5485a();
        if (i >= 0 && i <= (i2 = this.f42890c)) {
            Object[] objArr = this.f42889b;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] objArr2 = new Object[AbstractC9327Mm1.m4798e(i2, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.f42889b, i, objArr2, i + 1, this.f42890c - i);
                this.f42889b = objArr2;
            }
            this.f42889b[i] = obj;
            this.f42890c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
        m4814u.append(this.f42890c);
        throw new IndexOutOfBoundsException(m4814u.toString());
    }
}
