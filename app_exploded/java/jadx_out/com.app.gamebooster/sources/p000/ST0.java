package p000;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C3597R5;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ST0 implements Cloneable {

    /* renamed from: a */
    public /* synthetic */ boolean f13904a;

    /* renamed from: b */
    public /* synthetic */ long[] f13905b;

    /* renamed from: c */
    public /* synthetic */ Object[] f13906c;

    /* renamed from: d */
    public /* synthetic */ int f13907d;

    public ST0(int i) {
        if (i == 0) {
            this.f13905b = AbstractC1609YI.f18461j;
            this.f13906c = AbstractC1609YI.f18462k;
            return;
        }
        int i2 = i * 8;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 8;
        this.f13905b = new long[i5];
        this.f13906c = new Object[i5];
    }

    /* renamed from: a */
    public final void m6719a() {
        int i = this.f13907d;
        Object[] objArr = this.f13906c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f13907d = 0;
        this.f13904a = false;
    }

    /* renamed from: b */
    public final Object m6720b(long j) {
        Object obj;
        int m8522d = AbstractC1609YI.m8522d(this.f13905b, this.f13907d, j);
        if (m8522d < 0 || (obj = this.f13906c[m8522d]) == AbstractC13263th0.f57917c) {
            return null;
        }
        return obj;
    }

    /* renamed from: c */
    public final int m6721c(long j) {
        if (this.f13904a) {
            int i = this.f13907d;
            long[] jArr = this.f13905b;
            Object[] objArr = this.f13906c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != AbstractC13263th0.f57917c) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.f13904a = false;
            this.f13907d = i2;
        }
        return AbstractC1609YI.m8522d(this.f13905b, this.f13907d, j);
    }

    public final Object clone() {
        Object clone = super.clone();
        AbstractC10379bz0.m10863o(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        ST0 st0 = (ST0) clone;
        st0.f13905b = (long[]) this.f13905b.clone();
        st0.f13906c = (Object[]) this.f13906c.clone();
        return st0;
    }

    /* renamed from: d */
    public final long m6722d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f13907d)) {
            FB1.m2131F0("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.f13904a) {
            long[] jArr = this.f13905b;
            Object[] objArr = this.f13906c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != AbstractC13263th0.f57917c) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f13904a = false;
            this.f13907d = i3;
        }
        return this.f13905b[i];
    }

    /* renamed from: e */
    public final void m6723e(long j, Object obj) {
        Object obj2 = AbstractC13263th0.f57917c;
        int m8522d = AbstractC1609YI.m8522d(this.f13905b, this.f13907d, j);
        if (m8522d >= 0) {
            this.f13906c[m8522d] = obj;
            return;
        }
        int i = ~m8522d;
        int i2 = this.f13907d;
        if (i < i2) {
            Object[] objArr = this.f13906c;
            if (objArr[i] == obj2) {
                this.f13905b[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.f13904a) {
            long[] jArr = this.f13905b;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.f13906c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.f13904a = false;
                this.f13907d = i3;
                i = ~AbstractC1609YI.m8522d(this.f13905b, i3, j);
            }
        }
        int i5 = this.f13907d;
        if (i5 >= this.f13905b.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            long[] copyOf = Arrays.copyOf(this.f13905b, i9);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f13905b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f13906c, i9);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            this.f13906c = copyOf2;
        }
        int i10 = this.f13907d;
        if (i10 - i != 0) {
            long[] jArr2 = this.f13905b;
            int i11 = i + 1;
            AbstractC7626li.m32290i0(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.f13906c;
            AbstractC7626li.m32291j0(objArr3, i11, objArr3, i, this.f13907d);
        }
        this.f13905b[i] = j;
        this.f13906c[i] = obj;
        this.f13907d++;
    }

    /* renamed from: f */
    public final void m6724f(long j) {
        int m8522d = AbstractC1609YI.m8522d(this.f13905b, this.f13907d, j);
        if (m8522d >= 0) {
            Object[] objArr = this.f13906c;
            Object obj = objArr[m8522d];
            Object obj2 = AbstractC13263th0.f57917c;
            if (obj != obj2) {
                objArr[m8522d] = obj2;
                this.f13904a = true;
            }
        }
    }

    /* renamed from: g */
    public final int m6725g() {
        if (this.f13904a) {
            int i = this.f13907d;
            long[] jArr = this.f13905b;
            Object[] objArr = this.f13906c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != AbstractC13263th0.f57917c) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.f13904a = false;
            this.f13907d = i2;
        }
        return this.f13907d;
    }

    /* renamed from: h */
    public final Object m6726h(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f13907d)) {
            FB1.m2131F0("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.f13904a) {
            long[] jArr = this.f13905b;
            Object[] objArr = this.f13906c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != AbstractC13263th0.f57917c) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f13904a = false;
            this.f13907d = i3;
        }
        return this.f13906c[i];
    }

    public final String toString() {
        if (m6725g() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.f13907d * 28);
        sb.append('{');
        int i = this.f13907d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(m6722d(i2));
            sb.append(C3597R5.f29677U);
            Object m6726h = m6726h(i2);
            if (m6726h != sb) {
                sb.append(m6726h);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    public /* synthetic */ ST0(Object obj) {
        this(10);
    }
}
