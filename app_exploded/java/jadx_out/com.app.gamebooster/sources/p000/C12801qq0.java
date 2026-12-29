package p000;

/* renamed from: qq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12801qq0 {

    /* renamed from: a */
    public final long f55786a;

    /* renamed from: b */
    public final long f55787b;

    /* renamed from: c */
    public final long f55788c;

    /* renamed from: d */
    public final long f55789d;

    public C12801qq0(long j, long j2, long j3, long j4) {
        this.f55786a = j;
        this.f55787b = j2;
        this.f55788c = j3;
        this.f55789d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C12801qq0)) {
            return false;
        }
        C12801qq0 c12801qq0 = (C12801qq0) obj;
        return C8604zz.m36409c(this.f55786a, c12801qq0.f55786a) && C8604zz.m36409c(this.f55787b, c12801qq0.f55787b) && C8604zz.m36409c(this.f55788c, c12801qq0.f55788c) && C8604zz.m36409c(this.f55789d, c12801qq0.f55789d);
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f55789d) + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(Long.hashCode(this.f55786a) * 31, 31, this.f55787b), 31, this.f55788c);
    }
}
