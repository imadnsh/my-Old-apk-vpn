package p000;

/* renamed from: ce */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2031ce implements InterfaceC6642ge {

    /* renamed from: a */
    public final long f22654a;

    /* renamed from: b */
    public final long f22655b;

    /* renamed from: c */
    public final boolean f22656c;

    public C2031ce(long j, long j2, boolean z) {
        this.f22654a = j;
        this.f22655b = j2;
        this.f22656c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2031ce)) {
            return false;
        }
        C2031ce c2031ce = (C2031ce) obj;
        return this.f22654a == c2031ce.f22654a && this.f22655b == c2031ce.f22655b && this.f22656c == c2031ce.f22656c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f22656c) + AbstractC9327Mm1.m4799f(Long.hashCode(this.f22654a) * 31, 31, this.f22655b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Deduped(durationMs=");
        sb.append(this.f22654a);
        sb.append(", sinceLastReportMs=");
        sb.append(this.f22655b);
        sb.append(", inForeground=");
        return GD0.m2532n(sb, this.f22656c, ')');
    }
}
