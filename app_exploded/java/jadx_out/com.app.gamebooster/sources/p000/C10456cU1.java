package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C3597R5;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: cU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C10456cU1 {

    /* renamed from: a */
    public int[] f22542a;

    /* renamed from: b */
    public Object[] f22543b;

    /* renamed from: c */
    public int f22544c;

    public C10456cU1(int i) {
        this.f22542a = i == 0 ? AbstractC1609YI.f18460i : new int[i];
        this.f22543b = i == 0 ? AbstractC1609YI.f18462k : new Object[i << 1];
    }

    /* renamed from: a */
    public final int m11049a(Object obj) {
        int i = this.f22544c * 2;
        Object[] objArr = this.f22543b;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public final void m11050b(int i) {
        int i2 = this.f22544c;
        int[] iArr = this.f22542a;
        if (iArr.length < i) {
            int[] copyOf = Arrays.copyOf(iArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f22542a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f22543b, i * 2);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            this.f22543b = copyOf2;
        }
        if (this.f22544c != i2) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public final int m11051c(int i, Object obj) {
        int i2 = this.f22544c;
        if (i2 == 0) {
            return -1;
        }
        int m8521c = AbstractC1609YI.m8521c(i2, i, this.f22542a);
        if (m8521c < 0 || AbstractC10379bz0.m10859k(obj, this.f22543b[m8521c << 1])) {
            return m8521c;
        }
        int i3 = m8521c + 1;
        while (i3 < i2 && this.f22542a[i3] == i) {
            if (AbstractC10379bz0.m10859k(obj, this.f22543b[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = m8521c - 1; i4 >= 0 && this.f22542a[i4] == i; i4--) {
            if (AbstractC10379bz0.m10859k(obj, this.f22543b[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public void clear() {
        if (this.f22544c > 0) {
            this.f22542a = AbstractC1609YI.f18460i;
            this.f22543b = AbstractC1609YI.f18462k;
            this.f22544c = 0;
        }
        if (this.f22544c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m11052d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m11049a(obj) >= 0;
    }

    /* renamed from: d */
    public final int m11052d(Object obj) {
        return obj == null ? m11053e() : m11051c(obj.hashCode(), obj);
    }

    /* renamed from: e */
    public final int m11053e() {
        int i = this.f22544c;
        if (i == 0) {
            return -1;
        }
        int m8521c = AbstractC1609YI.m8521c(i, 0, this.f22542a);
        if (m8521c < 0 || this.f22543b[m8521c << 1] == null) {
            return m8521c;
        }
        int i2 = m8521c + 1;
        while (i2 < i && this.f22542a[i2] == 0) {
            if (this.f22543b[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = m8521c - 1; i3 >= 0 && this.f22542a[i3] == 0; i3--) {
            if (this.f22543b[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C10456cU1) {
                int i = this.f22544c;
                if (i != ((C10456cU1) obj).f22544c) {
                    return false;
                }
                C10456cU1 c10456cU1 = (C10456cU1) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object m11054f = m11054f(i2);
                    Object m11055j = m11055j(i2);
                    Object obj2 = c10456cU1.get(m11054f);
                    if (m11055j == null) {
                        if (obj2 != null || !c10456cU1.containsKey(m11054f)) {
                            return false;
                        }
                    } else if (!m11055j.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f22544c != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.f22544c;
            for (int i4 = 0; i4 < i3; i4++) {
                Object m11054f2 = m11054f(i4);
                Object m11055j2 = m11055j(i4);
                Object obj3 = ((Map) obj).get(m11054f2);
                if (m11055j2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(m11054f2)) {
                        return false;
                    }
                } else if (!m11055j2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* renamed from: f */
    public final Object m11054f(int i) {
        boolean z = false;
        if (i >= 0 && i < this.f22544c) {
            z = true;
        }
        if (z) {
            return this.f22543b[i << 1];
        }
        FB1.m2131F0("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    /* renamed from: g */
    public void mo7766g(C10456cU1 c10456cU1) {
        AbstractC10379bz0.m10865q(c10456cU1, AdaptyImmutableMapTypeAdapterFactory.MAP);
        int i = c10456cU1.f22544c;
        m11050b(this.f22544c + i);
        if (this.f22544c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(c10456cU1.m11054f(i2), c10456cU1.m11055j(i2));
            }
        } else if (i > 0) {
            AbstractC7626li.m32288g0(0, 0, i, c10456cU1.f22542a, this.f22542a);
            AbstractC7626li.m32291j0(c10456cU1.f22543b, 0, this.f22543b, 0, i << 1);
            this.f22544c = i;
        }
    }

    public Object get(Object obj) {
        int m11052d = m11052d(obj);
        if (m11052d >= 0) {
            return this.f22543b[(m11052d << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int m11052d = m11052d(obj);
        return m11052d >= 0 ? this.f22543b[(m11052d << 1) + 1] : obj2;
    }

    /* renamed from: h */
    public Object mo7767h(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f22544c)) {
            FB1.m2131F0("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        Object[] objArr = this.f22543b;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.f22542a;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                AbstractC7626li.m32288g0(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.f22543b;
                AbstractC7626li.m32291j0(objArr2, i3, objArr2, i5 << 1, i2 << 1);
            }
            Object[] objArr3 = this.f22543b;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] copyOf = Arrays.copyOf(iArr, i7);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f22542a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f22543b, i7 << 1);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            this.f22543b = copyOf2;
            if (i2 != this.f22544c) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                AbstractC7626li.m32288g0(0, 0, i, iArr, this.f22542a);
                AbstractC7626li.m32291j0(objArr, 0, this.f22543b, 0, i3);
            }
            if (i < i4) {
                int i8 = i + 1;
                AbstractC7626li.m32288g0(i, i8, i2, iArr, this.f22542a);
                AbstractC7626li.m32291j0(objArr, i3, this.f22543b, i8 << 1, i2 << 1);
            }
        }
        if (i2 != this.f22544c) {
            throw new ConcurrentModificationException();
        }
        this.f22544c = i4;
        return obj;
    }

    public int hashCode() {
        int[] iArr = this.f22542a;
        Object[] objArr = this.f22543b;
        int i = this.f22544c;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    /* renamed from: i */
    public Object mo7768i(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.f22544c) {
            z = true;
        }
        if (!z) {
            FB1.m2131F0("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.f22543b;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final boolean isEmpty() {
        return this.f22544c <= 0;
    }

    /* renamed from: j */
    public final Object m11055j(int i) {
        boolean z = false;
        if (i >= 0 && i < this.f22544c) {
            z = true;
        }
        if (z) {
            return this.f22543b[(i << 1) + 1];
        }
        FB1.m2131F0("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public Object put(Object obj, Object obj2) {
        int i = this.f22544c;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int m11051c = obj != null ? m11051c(hashCode, obj) : m11053e();
        if (m11051c >= 0) {
            int i2 = (m11051c << 1) + 1;
            Object[] objArr = this.f22543b;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~m11051c;
        int[] iArr = this.f22542a;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i4);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f22542a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f22543b, i4 << 1);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            this.f22543b = copyOf2;
            if (i != this.f22544c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.f22542a;
            int i5 = i3 + 1;
            AbstractC7626li.m32288g0(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.f22543b;
            AbstractC7626li.m32291j0(objArr2, i5 << 1, objArr2, i3 << 1, this.f22544c << 1);
        }
        int i6 = this.f22544c;
        if (i == i6) {
            int[] iArr3 = this.f22542a;
            if (i3 < iArr3.length) {
                iArr3[i3] = hashCode;
                Object[] objArr3 = this.f22543b;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.f22544c = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int m11052d = m11052d(obj);
        if (m11052d >= 0) {
            return mo7767h(m11052d);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int m11052d = m11052d(obj);
        if (m11052d >= 0) {
            return mo7768i(m11052d, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f22544c;
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.f22544c * 28);
        sb.append('{');
        int i = this.f22544c;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object m11054f = m11054f(i2);
            if (m11054f != sb) {
                sb.append(m11054f);
            } else {
                sb.append("(this Map)");
            }
            sb.append(C3597R5.f29677U);
            Object m11055j = m11055j(i2);
            if (m11055j != sb) {
                sb.append(m11055j);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    public final boolean remove(Object obj, Object obj2) {
        int m11052d = m11052d(obj);
        if (m11052d < 0 || !AbstractC10379bz0.m10859k(obj2, m11055j(m11052d))) {
            return false;
        }
        mo7767h(m11052d);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int m11052d = m11052d(obj);
        if (m11052d < 0 || !AbstractC10379bz0.m10859k(obj2, m11055j(m11052d))) {
            return false;
        }
        mo7768i(m11052d, obj3);
        return true;
    }

    public C10456cU1(C10456cU1 c10456cU1) {
        this(0);
        if (c10456cU1 != null) {
            mo7766g(c10456cU1);
        }
    }
}
