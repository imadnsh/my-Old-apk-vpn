package p000;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: pp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7915pp extends AbstractC0937O1 implements InterfaceC9942Xx0, RandomAccess, InterfaceC9715Tr1 {

    /* renamed from: d */
    public static final C7915pp f55113d = new C7915pp(new boolean[0], 0, false);

    /* renamed from: b */
    public boolean[] f55114b;

    /* renamed from: c */
    public int f55115c;

    public C7915pp(boolean[] zArr, int i, boolean z) {
        super(z);
        this.f55114b = zArr;
        this.f55115c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m5106a();
        if (i < 0 || i > (i2 = this.f55115c)) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f55115c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
        boolean[] zArr = this.f55114b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[AbstractC9327Mm1.m4798e(i2, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f55114b, i, zArr2, i + 1, this.f55115c - i);
            this.f55114b = zArr2;
        }
        this.f55114b[i] = booleanValue;
        this.f55115c++;
        ((AbstractList) this).modCount++;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5106a();
        Charset charset = AbstractC12333ny0.f53668a;
        collection.getClass();
        if (!(collection instanceof C7915pp)) {
            return super.addAll(collection);
        }
        C7915pp c7915pp = (C7915pp) collection;
        int i = c7915pp.f55115c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f55115c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f55114b;
        if (i3 > zArr.length) {
            this.f55114b = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(c7915pp.f55114b, 0, this.f55114b, this.f55115c, c7915pp.f55115c);
        this.f55115c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m33433b(boolean z) {
        m5106a();
        int i = this.f55115c;
        boolean[] zArr = this.f55114b;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[AbstractC9327Mm1.m4798e(i, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f55114b = zArr2;
        }
        boolean[] zArr3 = this.f55114b;
        int i2 = this.f55115c;
        this.f55115c = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final void m33434d(int i) {
        if (i < 0 || i >= this.f55115c) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f55115c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7915pp)) {
            return super.equals(obj);
        }
        C7915pp c7915pp = (C7915pp) obj;
        if (this.f55115c != c7915pp.f55115c) {
            return false;
        }
        boolean[] zArr = c7915pp.f55114b;
        for (int i = 0; i < this.f55115c; i++) {
            if (this.f55114b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC11844ky0
    /* renamed from: g */
    public final InterfaceC11844ky0 mo2565g(int i) {
        if (i >= this.f55115c) {
            return new C7915pp(Arrays.copyOf(this.f55114b, i), this.f55115c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m33434d(i);
        return Boolean.valueOf(this.f55114b[i]);
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f55115c; i2++) {
            int i3 = i * 31;
            boolean z = this.f55114b[i2];
            Charset charset = AbstractC12333ny0.f53668a;
            i = i3 + (z ? 1231 : 1237);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = this.f55115c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f55114b[i2] == booleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m5106a();
        m33434d(i);
        boolean[] zArr = this.f55114b;
        boolean z = zArr[i];
        if (i < this.f55115c - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (r2 - i) - 1);
        }
        this.f55115c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5106a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f55114b;
        System.arraycopy(zArr, i2, zArr, i, this.f55115c - i2);
        this.f55115c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m5106a();
        m33434d(i);
        boolean[] zArr = this.f55114b;
        boolean z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55115c;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m33433b(((Boolean) obj).booleanValue());
        return true;
    }
}
