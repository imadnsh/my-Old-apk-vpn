package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NK1 {

    /* renamed from: a */
    public final boolean f10065a;

    /* renamed from: b */
    public final boolean f10066b;

    /* renamed from: c */
    public final boolean f10067c;

    /* renamed from: d */
    public final boolean f10068d;

    public NK1(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f10065a = z;
        this.f10066b = z2;
        this.f10067c = z3;
        this.f10068d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NK1)) {
            return false;
        }
        NK1 nk1 = (NK1) obj;
        return this.f10065a == nk1.f10065a && this.f10066b == nk1.f10066b && this.f10067c == nk1.f10067c && this.f10068d == nk1.f10068d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10068d) + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(Boolean.hashCode(this.f10065a) * 31, 31, this.f10066b), 31, this.f10067c);
    }

    public final String toString() {
        return "SafeAreaViewEdges(left=" + this.f10065a + ", top=" + this.f10066b + ", right=" + this.f10067c + ", bottom=" + this.f10068d + ")";
    }
}
