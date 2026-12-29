package p000;

/* renamed from: hq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11333hq2 {

    /* renamed from: a */
    public final JU1 f46624a;

    /* renamed from: b */
    public final int f46625b;

    /* renamed from: c */
    public final int f46626c;

    public C11333hq2(JU1 ju1, int i, int i2) {
        this.f46624a = ju1;
        this.f46625b = i;
        this.f46626c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11333hq2)) {
            return false;
        }
        C11333hq2 c11333hq2 = (C11333hq2) obj;
        return AbstractC10379bz0.m10859k(this.f46624a, c11333hq2.f46624a) && this.f46625b == c11333hq2.f46625b && this.f46626c == c11333hq2.f46626c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46626c) + GD0.m2519a(this.f46625b, this.f46624a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleStats(stats=");
        sb.append(this.f46624a);
        sb.append(", ping=");
        sb.append(this.f46625b);
        sb.append(", jitter=");
        return AbstractC0804Lz.m4590g(this.f46626c, ")", sb);
    }
}
