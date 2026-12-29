package p000;

/* renamed from: vp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13613vp0 {

    /* renamed from: a */
    public final long f59354a;

    /* renamed from: b */
    public final long f59355b;

    /* renamed from: c */
    public final long f59356c;

    public C13613vp0(long j, long j2, long j3) {
        this.f59354a = j;
        this.f59355b = j2;
        this.f59356c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13613vp0)) {
            return false;
        }
        C13613vp0 c13613vp0 = (C13613vp0) obj;
        return this.f59354a == c13613vp0.f59354a && this.f59355b == c13613vp0.f59355b && this.f59356c == c13613vp0.f59356c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f59356c) + AbstractC9327Mm1.m4799f(Long.hashCode(this.f59354a) * 31, 31, this.f59355b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LatencyStats(minMs=");
        sb.append(this.f59354a);
        sb.append(", avgMs=");
        sb.append(this.f59355b);
        sb.append(", maxMs=");
        return AbstractC8432xM.m35721g(sb, this.f59356c, ')');
    }
}
