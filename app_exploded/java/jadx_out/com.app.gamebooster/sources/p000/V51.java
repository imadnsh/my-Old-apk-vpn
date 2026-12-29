package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V51 implements X51 {

    /* renamed from: a */
    public final String f16029a;

    /* renamed from: b */
    public final long f16030b;

    /* renamed from: c */
    public final boolean f16031c;

    public V51(String str, long j, boolean z) {
        AbstractC10379bz0.m10865q(str, "caller");
        this.f16029a = str;
        this.f16030b = j;
        this.f16031c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V51)) {
            return false;
        }
        V51 v51 = (V51) obj;
        return AbstractC10379bz0.m10859k(this.f16029a, v51.f16029a) && this.f16030b == v51.f16030b && this.f16031c == v51.f16031c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f16031c) + AbstractC9327Mm1.m4799f(this.f16029a.hashCode() * 31, 31, this.f16030b);
    }

    public final String toString() {
        return "GateTimedOut(caller=" + this.f16029a + ", waitedMs=" + this.f16030b + ", mainThread=" + this.f16031c + ")";
    }
}
