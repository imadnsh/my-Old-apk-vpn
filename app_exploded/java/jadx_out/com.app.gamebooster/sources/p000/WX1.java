package p000;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C3597R5;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WX1 implements Cloneable {

    /* renamed from: a */
    public /* synthetic */ int[] f17004a;

    /* renamed from: b */
    public /* synthetic */ Object[] f17005b;

    /* renamed from: c */
    public /* synthetic */ int f17006c;

    public WX1(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.f17004a = new int[i5];
        this.f17005b = new Object[i5];
    }

    /* renamed from: a */
    public final void m7960a(int i, Object obj) {
        int i2 = this.f17006c;
        if (i2 != 0 && i <= this.f17004a[i2 - 1]) {
            m7963d(i, obj);
            return;
        }
        if (i2 >= this.f17004a.length) {
            int i3 = (i2 + 1) * 4;
            int i4 = 4;
            while (true) {
                if (i4 >= 32) {
                    break;
                }
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
                i4++;
            }
            int i6 = i3 / 4;
            int[] copyOf = Arrays.copyOf(this.f17004a, i6);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f17004a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f17005b, i6);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            this.f17005b = copyOf2;
        }
        this.f17004a[i2] = i;
        this.f17005b[i2] = obj;
        this.f17006c = i2 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final WX1 clone() {
        Object clone = super.clone();
        AbstractC10379bz0.m10863o(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        WX1 wx1 = (WX1) clone;
        wx1.f17004a = (int[]) this.f17004a.clone();
        wx1.f17005b = (Object[]) this.f17005b.clone();
        return wx1;
    }

    /* renamed from: c */
    public final Object m7962c(int i) {
        Object obj;
        int m8521c = AbstractC1609YI.m8521c(this.f17006c, i, this.f17004a);
        if (m8521c < 0 || (obj = this.f17005b[m8521c]) == H02.f5430e) {
            return null;
        }
        return obj;
    }

    /* renamed from: d */
    public final void m7963d(int i, Object obj) {
        int m8521c = AbstractC1609YI.m8521c(this.f17006c, i, this.f17004a);
        if (m8521c >= 0) {
            this.f17005b[m8521c] = obj;
            return;
        }
        int i2 = ~m8521c;
        int i3 = this.f17006c;
        if (i2 < i3) {
            Object[] objArr = this.f17005b;
            if (objArr[i2] == H02.f5430e) {
                this.f17004a[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.f17004a.length) {
            int i4 = (i3 + 1) * 4;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            int[] copyOf = Arrays.copyOf(this.f17004a, i7);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f17004a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f17005b, i7);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            this.f17005b = copyOf2;
        }
        int i8 = this.f17006c;
        if (i8 - i2 != 0) {
            int[] iArr = this.f17004a;
            int i9 = i2 + 1;
            AbstractC7626li.m32288g0(i9, i2, i8, iArr, iArr);
            Object[] objArr2 = this.f17005b;
            AbstractC7626li.m32291j0(objArr2, i9, objArr2, i2, this.f17006c);
        }
        this.f17004a[i2] = i;
        this.f17005b[i2] = obj;
        this.f17006c++;
    }

    /* renamed from: e */
    public final Object m7964e(int i) {
        Object[] objArr = this.f17005b;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        int i = this.f17006c;
        if (i <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.f17006c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.f17004a[i3]);
            sb.append(C3597R5.f29677U);
            Object m7964e = m7964e(i3);
            if (m7964e != this) {
                sb.append(m7964e);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
