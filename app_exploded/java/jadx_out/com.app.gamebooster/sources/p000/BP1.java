package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BP1 {

    /* renamed from: a */
    public final EnumC11473ij0 f1050a;

    /* renamed from: b */
    public final long f1051b;

    /* renamed from: c */
    public final AP1 f1052c;

    /* renamed from: d */
    public final boolean f1053d;

    public BP1(EnumC11473ij0 enumC11473ij0, long j, AP1 ap1, boolean z) {
        this.f1050a = enumC11473ij0;
        this.f1051b = j;
        this.f1052c = ap1;
        this.f1053d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BP1)) {
            return false;
        }
        BP1 bp1 = (BP1) obj;
        return this.f1050a == bp1.f1050a && C13089sd1.m34277b(this.f1051b, bp1.f1051b) && this.f1052c == bp1.f1052c && this.f1053d == bp1.f1053d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1053d) + ((this.f1052c.hashCode() + AbstractC9327Mm1.m4799f(this.f1050a.hashCode() * 31, 31, this.f1051b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.f1050a);
        sb.append(", position=");
        sb.append((Object) C13089sd1.m34284i(this.f1051b));
        sb.append(", anchor=");
        sb.append(this.f1052c);
        sb.append(", visible=");
        return GD0.m2532n(sb, this.f1053d, ')');
    }
}
