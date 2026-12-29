package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: av1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10205av1 extends AbstractC0871N1 implements RandomAccess {

    /* renamed from: d */
    public static final C10205av1 f21577d;

    /* renamed from: b */
    public Object[] f21578b;

    /* renamed from: c */
    public int f21579c;

    static {
        C10205av1 c10205av1 = new C10205av1(new Object[0], 0);
        f21577d = c10205av1;
        c10205av1.f9832a = false;
    }

    public C10205av1(Object[] objArr, int i) {
        this.f21578b = objArr;
        this.f21579c = i;
    }

    @Override // p000.AbstractC0871N1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m4878a();
        int i = this.f21579c;
        Object[] objArr = this.f21578b;
        if (i == objArr.length) {
            this.f21578b = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f21578b;
        int i2 = this.f21579c;
        this.f21579c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m10485b(int i) {
        if (i < 0 || i >= this.f21579c) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
            m4814u.append(this.f21579c);
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
    }

    @Override // p000.InterfaceC11681jy0
    /* renamed from: g */
    public final InterfaceC11681jy0 mo3533g(int i) {
        if (i >= this.f21579c) {
            return new C10205av1(Arrays.copyOf(this.f21578b, i), this.f21579c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m10485b(i);
        return this.f21578b[i];
    }

    @Override // p000.AbstractC0871N1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m4878a();
        m10485b(i);
        Object[] objArr = this.f21578b;
        Object obj = objArr[i];
        if (i < this.f21579c - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.f21579c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m4878a();
        m10485b(i);
        Object[] objArr = this.f21578b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21579c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m4878a();
        if (i >= 0 && i <= (i2 = this.f21579c)) {
            Object[] objArr = this.f21578b;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] objArr2 = new Object[AbstractC9327Mm1.m4798e(i2, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.f21578b, i, objArr2, i + 1, this.f21579c - i);
                this.f21578b = objArr2;
            }
            this.f21578b[i] = obj;
            this.f21579c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index:", ", Size:");
        m4814u.append(this.f21579c);
        throw new IndexOutOfBoundsException(m4814u.toString());
    }
}
