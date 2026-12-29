package p000;

/* renamed from: n81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12201n81 {

    /* renamed from: a */
    public final boolean f52956a;

    /* renamed from: b */
    public final boolean f52957b;

    /* renamed from: c */
    public final boolean f52958c;

    /* renamed from: d */
    public final boolean f52959d;

    public C12201n81(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f52956a = z;
        this.f52957b = z2;
        this.f52958c = z3;
        this.f52959d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12201n81)) {
            return false;
        }
        C12201n81 c12201n81 = (C12201n81) obj;
        return this.f52956a == c12201n81.f52956a && this.f52957b == c12201n81.f52957b && this.f52958c == c12201n81.f52958c && this.f52959d == c12201n81.f52959d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        boolean z = this.f52956a;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = i * 31;
        boolean z2 = this.f52957b;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.f52958c;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.f52959d;
        return i6 + (z4 ? 1 : z4 ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkState(isConnected=");
        sb.append(this.f52956a);
        sb.append(", isValidated=");
        sb.append(this.f52957b);
        sb.append(", isMetered=");
        sb.append(this.f52958c);
        sb.append(", isNotRoaming=");
        return GD0.m2532n(sb, this.f52959d, ')');
    }
}
