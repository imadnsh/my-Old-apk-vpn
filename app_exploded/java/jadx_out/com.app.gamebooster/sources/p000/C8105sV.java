package p000;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: sV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8105sV extends AbstractC0937O1 implements InterfaceC9996Yx0, RandomAccess, InterfaceC9715Tr1 {

    /* renamed from: d */
    public static final C8105sV f57028d = new C8105sV(new double[0], 0, false);

    /* renamed from: b */
    public double[] f57029b;

    /* renamed from: c */
    public int f57030c;

    public C8105sV(double[] dArr, int i, boolean z) {
        super(z);
        this.f57029b = dArr;
        this.f57030c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        double doubleValue = ((Double) obj).doubleValue();
        m5106a();
        if (i < 0 || i > (i2 = this.f57030c)) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f57030c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
        double[] dArr = this.f57029b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[AbstractC9327Mm1.m4798e(i2, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f57029b, i, dArr2, i + 1, this.f57030c - i);
            this.f57029b = dArr2;
        }
        this.f57029b[i] = doubleValue;
        this.f57030c++;
        ((AbstractList) this).modCount++;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5106a();
        Charset charset = AbstractC12333ny0.f53668a;
        collection.getClass();
        if (!(collection instanceof C8105sV)) {
            return super.addAll(collection);
        }
        C8105sV c8105sV = (C8105sV) collection;
        int i = c8105sV.f57030c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f57030c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f57029b;
        if (i3 > dArr.length) {
            this.f57029b = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(c8105sV.f57029b, 0, this.f57029b, this.f57030c, c8105sV.f57030c);
        this.f57030c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m34257b(double d) {
        m5106a();
        int i = this.f57030c;
        double[] dArr = this.f57029b;
        if (i == dArr.length) {
            double[] dArr2 = new double[AbstractC9327Mm1.m4798e(i, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f57029b = dArr2;
        }
        double[] dArr3 = this.f57029b;
        int i2 = this.f57030c;
        this.f57030c = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final void m34258d(int i) {
        if (i < 0 || i >= this.f57030c) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f57030c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8105sV)) {
            return super.equals(obj);
        }
        C8105sV c8105sV = (C8105sV) obj;
        if (this.f57030c != c8105sV.f57030c) {
            return false;
        }
        double[] dArr = c8105sV.f57029b;
        for (int i = 0; i < this.f57030c; i++) {
            if (Double.doubleToLongBits(this.f57029b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC11844ky0
    /* renamed from: g */
    public final InterfaceC11844ky0 mo2565g(int i) {
        if (i >= this.f57030c) {
            return new C8105sV(Arrays.copyOf(this.f57029b, i), this.f57030c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m34258d(i);
        return Double.valueOf(this.f57029b[i]);
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f57030c; i2++) {
            i = (i * 31) + AbstractC12333ny0.m32879b(Double.doubleToLongBits(this.f57029b[i2]));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i = this.f57030c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f57029b[i2] == doubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m5106a();
        m34258d(i);
        double[] dArr = this.f57029b;
        double d = dArr[i];
        if (i < this.f57030c - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (r3 - i) - 1);
        }
        this.f57030c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5106a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f57029b;
        System.arraycopy(dArr, i2, dArr, i, this.f57030c - i2);
        this.f57030c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        m5106a();
        m34258d(i);
        double[] dArr = this.f57029b;
        double d = dArr[i];
        dArr[i] = doubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57030c;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m34257b(((Double) obj).doubleValue());
        return true;
    }
}
