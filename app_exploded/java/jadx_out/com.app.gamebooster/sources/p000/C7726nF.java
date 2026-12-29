package p000;

/* renamed from: nF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7726nF {

    /* renamed from: a */
    public final long f53072a;

    /* renamed from: b */
    public final long f53073b;

    /* renamed from: c */
    public final long f53074c;

    /* renamed from: d */
    public final long f53075d;

    /* renamed from: e */
    public final long f53076e;

    public C7726nF(long j, long j2, long j3, long j4, long j5) {
        this.f53072a = j;
        this.f53073b = j2;
        this.f53074c = j3;
        this.f53075d = j4;
        this.f53076e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C7726nF)) {
            return false;
        }
        C7726nF c7726nF = (C7726nF) obj;
        return C8604zz.m36409c(this.f53072a, c7726nF.f53072a) && C8604zz.m36409c(this.f53073b, c7726nF.f53073b) && C8604zz.m36409c(this.f53074c, c7726nF.f53074c) && C8604zz.m36409c(this.f53075d, c7726nF.f53075d) && C8604zz.m36409c(this.f53076e, c7726nF.f53076e);
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f53076e) + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(Long.hashCode(this.f53072a) * 31, 31, this.f53073b), 31, this.f53074c), 31, this.f53075d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        GD0.m2536r(this.f53072a, ", textColor=", sb);
        GD0.m2536r(this.f53073b, ", iconColor=", sb);
        GD0.m2536r(this.f53074c, ", disabledTextColor=", sb);
        GD0.m2536r(this.f53075d, ", disabledIconColor=", sb);
        sb.append((Object) C8604zz.m36415i(this.f53076e));
        sb.append(')');
        return sb.toString();
    }
}
