package p000;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X31 implements RandomAccess {

    /* renamed from: a */
    public Object[] f17378a;

    /* renamed from: b */
    public C31 f17379b;

    /* renamed from: c */
    public int f17380c = 0;

    public X31(Object[] objArr) {
        this.f17378a = objArr;
    }

    /* renamed from: a */
    public final void m8106a(int i, Object obj) {
        int i2 = this.f17380c + 1;
        if (this.f17378a.length < i2) {
            m8118n(i2);
        }
        Object[] objArr = this.f17378a;
        int i3 = this.f17380c;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.f17380c++;
    }

    /* renamed from: b */
    public final void m8107b(Object obj) {
        int i = this.f17380c + 1;
        if (this.f17378a.length < i) {
            m8118n(i);
        }
        Object[] objArr = this.f17378a;
        int i2 = this.f17380c;
        objArr[i2] = obj;
        this.f17380c = i2 + 1;
    }

    /* renamed from: c */
    public final void m8108c(int i, X31 x31) {
        int i2 = x31.f17380c;
        if (i2 == 0) {
            return;
        }
        int i3 = this.f17380c + i2;
        if (this.f17378a.length < i3) {
            m8118n(i3);
        }
        Object[] objArr = this.f17378a;
        int i4 = this.f17380c;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(x31.f17378a, 0, objArr, i, i2);
        this.f17380c += i2;
    }

    /* renamed from: d */
    public final void m8109d(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.f17380c + size;
        if (this.f17378a.length < i2) {
            m8118n(i2);
        }
        Object[] objArr = this.f17378a;
        int i3 = this.f17380c;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.f17380c += size;
    }

    /* renamed from: e */
    public final boolean m8110e(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.f17380c + size;
        if (this.f17378a.length < i3) {
            m8118n(i3);
        }
        Object[] objArr = this.f17378a;
        int i4 = this.f17380c;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                Uv2.m7523p0();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.f17380c += size;
        return true;
    }

    /* renamed from: f */
    public final List m8111f() {
        C31 c31 = this.f17379b;
        if (c31 != null) {
            return c31;
        }
        C31 c312 = new C31(this, 1);
        this.f17379b = c312;
        return c312;
    }

    /* renamed from: h */
    public final void m8112h() {
        Object[] objArr = this.f17378a;
        int i = this.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f17380c = 0;
    }

    /* renamed from: i */
    public final boolean m8113i(Object obj) {
        int i = this.f17380c - 1;
        if (i >= 0) {
            for (int i2 = 0; !AbstractC10379bz0.m10859k(this.f17378a[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public final int m8114j(Object obj) {
        Object[] objArr = this.f17378a;
        int i = this.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            if (AbstractC10379bz0.m10859k(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: k */
    public final boolean m8115k(Object obj) {
        int m8114j = m8114j(obj);
        if (m8114j < 0) {
            return false;
        }
        m8116l(m8114j);
        return true;
    }

    /* renamed from: l */
    public final Object m8116l(int i) {
        Object[] objArr = this.f17378a;
        Object obj = objArr[i];
        int i2 = this.f17380c;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.f17380c - 1;
        this.f17380c = i4;
        objArr[i4] = null;
        return obj;
    }

    /* renamed from: m */
    public final void m8117m(int i, int i2) {
        if (i2 > i) {
            int i3 = this.f17380c;
            if (i2 < i3) {
                Object[] objArr = this.f17378a;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.f17380c;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.f17378a[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.f17380c = i5;
        }
    }

    /* renamed from: n */
    public final void m8118n(int i) {
        Object[] objArr = this.f17378a;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f17378a = objArr2;
    }
}
