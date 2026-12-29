package p000;

import com.ironsource.C5126m4;
import java.util.Arrays;

/* renamed from: o31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12349o31 {

    /* renamed from: a */
    public int[] f53713a;

    /* renamed from: b */
    public int f53714b;

    public C12349o31(int i) {
        this.f53713a = i == 0 ? AbstractC8970Fx0.f4654a : new int[i];
    }

    /* renamed from: a */
    public final void m32900a(int i) {
        m32901b(this.f53714b + 1);
        int[] iArr = this.f53713a;
        int i2 = this.f53714b;
        iArr[i2] = i;
        this.f53714b = i2 + 1;
    }

    /* renamed from: b */
    public final void m32901b(int i) {
        int[] iArr = this.f53713a;
        if (iArr.length < i) {
            int[] copyOf = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f53713a = copyOf;
        }
    }

    /* renamed from: c */
    public final int m32902c(int i) {
        if (i >= 0 && i < this.f53714b) {
            return this.f53713a[i];
        }
        FB1.m2133G0("Index must be between 0 and size");
        throw null;
    }

    /* renamed from: d */
    public final int m32903d() {
        int i = this.f53714b;
        if (i != 0) {
            return this.f53713a[i - 1];
        }
        FB1.m2135H0("IntList is empty.");
        throw null;
    }

    /* renamed from: e */
    public final void m32904e(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f53714b)) {
            FB1.m2133G0("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f53713a;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            AbstractC7626li.m32288g0(i, i + 1, i2, iArr, iArr);
        }
        this.f53714b--;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12349o31) {
            C12349o31 c12349o31 = (C12349o31) obj;
            int i = c12349o31.f53714b;
            int i2 = this.f53714b;
            if (i == i2) {
                int[] iArr = this.f53713a;
                int[] iArr2 = c12349o31.f53713a;
                C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, i2);
                int i3 = m29598w0.f62137a;
                int i4 = m29598w0.f62138b;
                if (i3 > i4) {
                    return true;
                }
                while (iArr[i3] == iArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m32905f(int i, int i2) {
        if (i < 0 || i >= this.f53714b) {
            FB1.m2133G0("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f53713a;
        int i3 = iArr[i];
        iArr[i] = i2;
    }

    public final int hashCode() {
        int[] iArr = this.f53713a;
        int i = this.f53714b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += Integer.hashCode(iArr[i3]) * 31;
        }
        return i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) C5126m4.j.f36037d);
        int[] iArr = this.f53713a;
        int i = this.f53714b;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) C5126m4.j.f36039e);
                break;
            }
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i3);
            i2++;
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    public /* synthetic */ C12349o31() {
        this(16);
    }
}
