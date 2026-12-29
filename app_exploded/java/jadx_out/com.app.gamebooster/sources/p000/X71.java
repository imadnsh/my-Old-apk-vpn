package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X71 {

    /* renamed from: a */
    public final long f17421a;

    /* renamed from: b */
    public final String f17422b;

    /* renamed from: c */
    public final boolean f17423c;

    /* renamed from: d */
    public final String f17424d;

    /* renamed from: e */
    public final String f17425e;

    /* renamed from: f */
    public final String f17426f;

    public X71(long j, String str, boolean z, String str2, String str3, String str4) {
        this.f17421a = j;
        this.f17422b = str;
        this.f17423c = z;
        this.f17424d = str2;
        this.f17425e = str3;
        this.f17426f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X71)) {
            return false;
        }
        X71 x71 = (X71) obj;
        return this.f17421a == x71.f17421a && AbstractC10379bz0.m10859k(this.f17422b, x71.f17422b) && this.f17423c == x71.f17423c && AbstractC10379bz0.m10859k(this.f17424d, x71.f17424d) && AbstractC10379bz0.m10859k(this.f17425e, x71.f17425e) && AbstractC10379bz0.m10859k(this.f17426f, x71.f17426f);
    }

    public final int hashCode() {
        return this.f17426f.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(Long.hashCode(this.f17421a) * 31, 31, this.f17422b), 31, this.f17423c), 31, this.f17424d), 31, this.f17425e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(index=");
        sb.append(this.f17421a);
        sb.append(", name=");
        sb.append(this.f17422b);
        sb.append(", isActive=");
        sb.append(this.f17423c);
        sb.append(", type=");
        sb.append(this.f17424d);
        AbstractC8323vk.m35210u(sb, ", ipv4=", this.f17425e, ", ipv6=", this.f17426f);
        sb.append(")");
        return sb.toString();
    }
}
