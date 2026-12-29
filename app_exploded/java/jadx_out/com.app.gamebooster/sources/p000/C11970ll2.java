package p000;

import com.ironsource.C5266r2;
import java.io.Serializable;

/* renamed from: ll2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11970ll2 implements Comparable, Serializable {

    /* renamed from: c */
    public static final C11970ll2 f51793c = new C11970ll2(0, 0);

    /* renamed from: a */
    public final long f51794a;

    /* renamed from: b */
    public final long f51795b;

    public C11970ll2(long j, long j2) {
        this.f51794a = j;
        this.f51795b = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C11970ll2 c11970ll2 = (C11970ll2) obj;
        AbstractC10379bz0.m10865q(c11970ll2, C5266r2.f37146d);
        long j = c11970ll2.f51794a;
        long j2 = this.f51794a;
        return j2 != j ? Long.compareUnsigned(j2, j) : Long.compareUnsigned(this.f51795b, c11970ll2.f51795b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11970ll2)) {
            return false;
        }
        C11970ll2 c11970ll2 = (C11970ll2) obj;
        return this.f51794a == c11970ll2.f51794a && this.f51795b == c11970ll2.f51795b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f51794a ^ this.f51795b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        AbstractC10075a61.m9140H(this.f51794a, bArr, 0, 0, 4);
        bArr[8] = 45;
        AbstractC10075a61.m9140H(this.f51794a, bArr, 9, 4, 6);
        bArr[13] = 45;
        AbstractC10075a61.m9140H(this.f51794a, bArr, 14, 6, 8);
        bArr[18] = 45;
        AbstractC10075a61.m9140H(this.f51795b, bArr, 19, 0, 2);
        bArr[23] = 45;
        AbstractC10075a61.m9140H(this.f51795b, bArr, 24, 2, 8);
        return E12.m1723j0(bArr);
    }
}
