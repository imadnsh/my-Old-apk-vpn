package p000;

/* renamed from: Kr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0729Kr {

    /* renamed from: a */
    public final long f8227a;

    /* renamed from: b */
    public final long f8228b;

    /* renamed from: c */
    public final long f8229c;

    /* renamed from: d */
    public final long f8230d;

    public C0729Kr(long j, long j2, long j3, long j4) {
        this.f8227a = j;
        this.f8228b = j2;
        this.f8229c = j3;
        this.f8230d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0729Kr)) {
            return false;
        }
        C0729Kr c0729Kr = (C0729Kr) obj;
        return C8604zz.m36409c(this.f8227a, c0729Kr.f8227a) && C8604zz.m36409c(this.f8228b, c0729Kr.f8228b) && C8604zz.m36409c(this.f8229c, c0729Kr.f8229c) && C8604zz.m36409c(this.f8230d, c0729Kr.f8230d);
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f8230d) + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(Long.hashCode(this.f8227a) * 31, 31, this.f8228b), 31, this.f8229c);
    }
}
