package p000;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: o90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12366o90 extends AbstractC0937O1 implements InterfaceC10866ey0, RandomAccess, InterfaceC9715Tr1 {

    /* renamed from: d */
    public static final C12366o90 f53782d = new C12366o90(new float[0], 0, false);

    /* renamed from: b */
    public float[] f53783b;

    /* renamed from: c */
    public int f53784c;

    public C12366o90(float[] fArr, int i, boolean z) {
        super(z);
        this.f53783b = fArr;
        this.f53784c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        float floatValue = ((Float) obj).floatValue();
        m5106a();
        if (i < 0 || i > (i2 = this.f53784c)) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f53784c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
        float[] fArr = this.f53783b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[AbstractC9327Mm1.m4798e(i2, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f53783b, i, fArr2, i + 1, this.f53784c - i);
            this.f53783b = fArr2;
        }
        this.f53783b[i] = floatValue;
        this.f53784c++;
        ((AbstractList) this).modCount++;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m5106a();
        Charset charset = AbstractC12333ny0.f53668a;
        collection.getClass();
        if (!(collection instanceof C12366o90)) {
            return super.addAll(collection);
        }
        C12366o90 c12366o90 = (C12366o90) collection;
        int i = c12366o90.f53784c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f53784c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f53783b;
        if (i3 > fArr.length) {
            this.f53783b = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(c12366o90.f53783b, 0, this.f53783b, this.f53784c, c12366o90.f53784c);
        this.f53784c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m32946b(float f) {
        m5106a();
        int i = this.f53784c;
        float[] fArr = this.f53783b;
        if (i == fArr.length) {
            float[] fArr2 = new float[AbstractC9327Mm1.m4798e(i, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f53783b = fArr2;
        }
        float[] fArr3 = this.f53783b;
        int i2 = this.f53784c;
        this.f53784c = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final void m32947d(int i) {
        if (i < 0 || i >= this.f53784c) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f53784c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12366o90)) {
            return super.equals(obj);
        }
        C12366o90 c12366o90 = (C12366o90) obj;
        if (this.f53784c != c12366o90.f53784c) {
            return false;
        }
        float[] fArr = c12366o90.f53783b;
        for (int i = 0; i < this.f53784c; i++) {
            if (Float.floatToIntBits(this.f53783b[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC11844ky0
    /* renamed from: g */
    public final InterfaceC11844ky0 mo2565g(int i) {
        if (i >= this.f53784c) {
            return new C12366o90(Arrays.copyOf(this.f53783b, i), this.f53784c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m32947d(i);
        return Float.valueOf(this.f53783b[i]);
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f53784c; i2++) {
            i = (i * 31) + Float.floatToIntBits(this.f53783b[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i = this.f53784c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f53783b[i2] == floatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m5106a();
        m32947d(i);
        float[] fArr = this.f53783b;
        float f = fArr[i];
        if (i < this.f53784c - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (r2 - i) - 1);
        }
        this.f53784c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m5106a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f53783b;
        System.arraycopy(fArr, i2, fArr, i, this.f53784c - i2);
        this.f53784c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        m5106a();
        m32947d(i);
        float[] fArr = this.f53783b;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53784c;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m32946b(((Float) obj).floatValue());
        return true;
    }
}
