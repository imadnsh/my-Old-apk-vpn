package p000;

/* renamed from: kj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11800kj1 {

    /* renamed from: a */
    public final long f51084a;

    /* renamed from: b */
    public final int f51085b;

    /* renamed from: c */
    public final String f51086c;

    /* renamed from: d */
    public final long f51087d;

    /* renamed from: e */
    public final Long f51088e;

    /* renamed from: f */
    public final EnumC12126mj1 f51089f;

    public C11800kj1(long j, int i, String str, long j2, Long l, EnumC12126mj1 enumC12126mj1) {
        this.f51084a = j;
        this.f51085b = i;
        this.f51086c = str;
        this.f51087d = j2;
        this.f51088e = l;
        this.f51089f = enumC12126mj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11800kj1)) {
            return false;
        }
        C11800kj1 c11800kj1 = (C11800kj1) obj;
        return this.f51084a == c11800kj1.f51084a && this.f51085b == c11800kj1.f51085b && AbstractC10379bz0.m10859k(this.f51086c, c11800kj1.f51086c) && this.f51087d == c11800kj1.f51087d && AbstractC10379bz0.m10859k(this.f51088e, c11800kj1.f51088e) && this.f51089f == c11800kj1.f51089f;
    }

    public final int hashCode() {
        int m4799f = AbstractC9327Mm1.m4799f(AbstractC13186t92.m34585c(GD0.m2519a(this.f51085b, Long.hashCode(this.f51084a) * 31, 31), 31, this.f51086c), 31, this.f51087d);
        Long l = this.f51088e;
        return this.f51089f.hashCode() + ((m4799f + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayNotificationEntry(id=");
        sb.append(this.f51084a);
        sb.append(", messageResId=");
        sb.append(this.f51085b);
        AbstractC0804Lz.m4606w(", message=", this.f51086c, sb, ", startedAtMs=");
        sb.append(this.f51087d);
        sb.append(", endedAtMs=");
        sb.append(this.f51088e);
        sb.append(", timelineRule=");
        sb.append(this.f51089f);
        sb.append(")");
        return sb.toString();
    }
}
