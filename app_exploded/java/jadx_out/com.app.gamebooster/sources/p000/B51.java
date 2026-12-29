package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B51 {

    /* renamed from: a */
    public final long f819a;

    /* renamed from: b */
    public final long f820b;

    /* renamed from: c */
    public final long f821c;

    /* renamed from: d */
    public final long f822d;

    /* renamed from: e */
    public final long f823e;

    public B51(long j, long j2, long j3, long j4, long j5) {
        this.f819a = j;
        this.f820b = j2;
        this.f821c = j3;
        this.f822d = j4;
        this.f823e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B51)) {
            return false;
        }
        B51 b51 = (B51) obj;
        return this.f819a == b51.f819a && this.f820b == b51.f820b && this.f821c == b51.f821c && this.f822d == b51.f822d && this.f823e == b51.f823e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f823e) + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(Long.hashCode(this.f819a) * 31, 31, this.f820b), 31, this.f821c), 31, this.f822d);
    }

    public final String toString() {
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(this.f819a, "Timings(loadLibraryMs=", ", directoriesMs=");
        m4815v.append(this.f820b);
        AbstractC0804Lz.m4607x(m4815v, ", loggerMs=", this.f821c, ", initMs=");
        m4815v.append(this.f822d);
        m4815v.append(", rttMs=");
        m4815v.append(this.f823e);
        m4815v.append(")");
        return m4815v.toString();
    }
}
