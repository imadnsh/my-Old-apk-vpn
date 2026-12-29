package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U02 {

    /* renamed from: a */
    public final long f15135a;

    /* renamed from: b */
    public final long f15136b;

    /* renamed from: c */
    public final long f15137c;

    public U02(long j, long j2, long j3) {
        this.f15135a = j;
        this.f15136b = j2;
        this.f15137c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U02)) {
            return false;
        }
        U02 u02 = (U02) obj;
        return this.f15135a == u02.f15135a && this.f15136b == u02.f15136b && this.f15137c == u02.f15137c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f15137c) + AbstractC9327Mm1.m4799f(Long.hashCode(this.f15135a) * 31, 31, this.f15136b);
    }

    public final String toString() {
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(this.f15135a, "StorageInfo(total=", ", free=");
        m4815v.append(this.f15136b);
        m4815v.append(", used=");
        m4815v.append(this.f15137c);
        m4815v.append(")");
        return m4815v.toString();
    }
}
