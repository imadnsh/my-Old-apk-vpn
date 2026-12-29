package p000;

/* renamed from: xc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13902xc2 {

    /* renamed from: a */
    public final long f60471a;

    /* renamed from: b */
    public final long f60472b;

    /* renamed from: c */
    public final int f60473c;

    public C13902xc2(long j, long j2, int i) {
        this.f60471a = j;
        this.f60472b = j2;
        this.f60473c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13902xc2)) {
            return false;
        }
        C13902xc2 c13902xc2 = (C13902xc2) obj;
        return this.f60471a == c13902xc2.f60471a && this.f60472b == c13902xc2.f60472b && this.f60473c == c13902xc2.f60473c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60473c) + AbstractC9327Mm1.m4799f(Long.hashCode(this.f60471a) * 31, 31, this.f60472b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaxonomyVersion=");
        sb.append(this.f60471a);
        sb.append(", ModelVersion=");
        sb.append(this.f60472b);
        sb.append(", TopicCode=");
        return AbstractC8323vk.m35202m("Topic { ", AbstractC0804Lz.m4590g(this.f60473c, " }", sb));
    }
}
