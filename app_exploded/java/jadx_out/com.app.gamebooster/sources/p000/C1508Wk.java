package p000;

import java.util.Set;

/* renamed from: Wk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1508Wk {

    /* renamed from: a */
    public final long f17157a;

    /* renamed from: b */
    public final long f17158b;

    /* renamed from: c */
    public final Set f17159c;

    public C1508Wk(long j, long j2, Set set) {
        this.f17157a = j;
        this.f17158b = j2;
        this.f17159c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1508Wk) {
            C1508Wk c1508Wk = (C1508Wk) obj;
            if (this.f17157a == c1508Wk.f17157a && this.f17158b == c1508Wk.f17158b && this.f17159c.equals(c1508Wk.f17159c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f17157a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.f17158b;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f17159c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f17157a + ", maxAllowedDelay=" + this.f17158b + ", flags=" + this.f17159c + "}";
    }
}
