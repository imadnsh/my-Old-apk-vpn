package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LH0 {

    /* renamed from: a */
    public RH0 f8596a;

    /* renamed from: b */
    public String f8597b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LH0)) {
            return false;
        }
        LH0 lh0 = (LH0) obj;
        return AbstractC10379bz0.m10859k(this.f8596a, lh0.f8596a) && AbstractC10379bz0.m10859k(this.f8597b, lh0.f8597b);
    }

    public final int hashCode() {
        int hashCode = this.f8596a.hashCode() * 31;
        String str = this.f8597b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KmFlexibleTypeUpperBound(type=");
        sb.append(this.f8596a);
        sb.append(", typeFlexibilityId=");
        return GD0.m2531m(sb, this.f8597b, ')');
    }
}
