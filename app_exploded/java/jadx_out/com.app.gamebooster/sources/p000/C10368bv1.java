package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: bv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10368bv1 extends AbstractC0937O1 implements RandomAccess {

    /* renamed from: d */
    public static final C10368bv1 f22147d = new C10368bv1(new Object[0], 0, false);

    /* renamed from: b */
    public Object[] f22148b;

    /* renamed from: c */
    public int f22149c;

    public C10368bv1(Object[] objArr, int i, boolean z) {
        super(z);
        this.f22148b = objArr;
        this.f22149c = i;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m5106a();
        int i = this.f22149c;
        Object[] objArr = this.f22148b;
        if (i == objArr.length) {
            this.f22148b = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f22148b;
        int i2 = this.f22149c;
        this.f22149c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m10763b(int i) {
        if (i < 0 || i >= this.f22149c) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f22149c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
    }

    @Override // p000.InterfaceC11844ky0
    /* renamed from: g */
    public final InterfaceC11844ky0 mo2565g(int i) {
        if (i >= this.f22149c) {
            return new C10368bv1(Arrays.copyOf(this.f22148b, i), this.f22149c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m10763b(i);
        return this.f22148b[i];
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m5106a();
        m10763b(i);
        Object[] objArr = this.f22148b;
        Object obj = objArr[i];
        if (i < this.f22149c - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.f22149c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m5106a();
        m10763b(i);
        Object[] objArr = this.f22148b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22149c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m5106a();
        if (i >= 0 && i <= (i2 = this.f22149c)) {
            Object[] objArr = this.f22148b;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] objArr2 = new Object[AbstractC9327Mm1.m4798e(i2, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.f22148b, i, objArr2, i + 1, this.f22149c - i);
                this.f22148b = objArr2;
            }
            this.f22148b[i] = obj;
            this.f22149c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
        m4814u.append(this.f22149c);
        throw new IndexOutOfBoundsException(m4814u.toString());
    }
}
