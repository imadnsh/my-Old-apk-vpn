package p000;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: wT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13717wT0 extends AbstractC0937O1 implements InterfaceC11518iy0, RandomAccess, InterfaceC9715Tr1 {

    /* renamed from: d */
    public static final C13717wT0 f59743d = new C13717wT0(new long[0], 0, false);

    /* renamed from: b */
    public long[] f59744b;

    /* renamed from: c */
    public int f59745c;

    public C13717wT0(long[] jArr, int i, boolean z) {
        super(z);
        this.f59744b = jArr;
        this.f59745c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        m5106a();
        if (i < 0 || i > (i2 = this.f59745c)) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f59745c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
        long[] jArr = this.f59744b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[AbstractC9327Mm1.m4798e(i2, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f59744b, i, jArr2, i + 1, this.f59745c - i);
            this.f59744b = jArr2;
        }
        this.f59744b[i] = longValue;
        this.f59745c++;
        ((AbstractList) this).modCount++;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5106a();
        Charset charset = AbstractC12333ny0.f53668a;
        collection.getClass();
        if (!(collection instanceof C13717wT0)) {
            return super.addAll(collection);
        }
        C13717wT0 c13717wT0 = (C13717wT0) collection;
        int i = c13717wT0.f59745c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f59745c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f59744b;
        if (i3 > jArr.length) {
            this.f59744b = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(c13717wT0.f59744b, 0, this.f59744b, this.f59745c, c13717wT0.f59745c);
        this.f59745c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m35397b(long j) {
        m5106a();
        int i = this.f59745c;
        long[] jArr = this.f59744b;
        if (i == jArr.length) {
            long[] jArr2 = new long[AbstractC9327Mm1.m4798e(i, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f59744b = jArr2;
        }
        long[] jArr3 = this.f59744b;
        int i2 = this.f59745c;
        this.f59745c = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final void m35398d(int i) {
        if (i < 0 || i >= this.f59745c) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f59745c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13717wT0)) {
            return super.equals(obj);
        }
        C13717wT0 c13717wT0 = (C13717wT0) obj;
        if (this.f59745c != c13717wT0.f59745c) {
            return false;
        }
        long[] jArr = c13717wT0.f59744b;
        for (int i = 0; i < this.f59745c; i++) {
            if (this.f59744b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC11844ky0
    /* renamed from: g */
    public final InterfaceC11844ky0 mo2565g(int i) {
        if (i >= this.f59745c) {
            return new C13717wT0(Arrays.copyOf(this.f59744b, i), this.f59745c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m35398d(i);
        return Long.valueOf(this.f59744b[i]);
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f59745c; i2++) {
            i = (i * 31) + AbstractC12333ny0.m32879b(this.f59744b[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i = this.f59745c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f59744b[i2] == longValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m5106a();
        m35398d(i);
        long[] jArr = this.f59744b;
        long j = jArr[i];
        if (i < this.f59745c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.f59745c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5106a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f59744b;
        System.arraycopy(jArr, i2, jArr, i, this.f59745c - i2);
        this.f59745c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        m5106a();
        m35398d(i);
        long[] jArr = this.f59744b;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f59745c;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m35397b(((Long) obj).longValue());
        return true;
    }
}
