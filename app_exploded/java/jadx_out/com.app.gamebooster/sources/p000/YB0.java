package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class YB0 extends AbstractC11723kC0 {

    /* renamed from: a */
    public final boolean f18336a;

    /* renamed from: b */
    public final AQ1 f18337b;

    /* renamed from: c */
    public final String f18338c;

    public YB0(Object obj, boolean z, AQ1 aq1) {
        AbstractC10379bz0.m10865q(obj, "body");
        this.f18336a = z;
        this.f18337b = aq1;
        this.f18338c = obj.toString();
        if (aq1 != null && !aq1.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Override // p000.AbstractC11723kC0
    /* renamed from: a */
    public final String mo8471a() {
        return this.f18338c;
    }

    @Override // p000.AbstractC11723kC0
    /* renamed from: b */
    public final boolean mo8472b() {
        return this.f18336a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || YB0.class != obj.getClass()) {
            return false;
        }
        YB0 yb0 = (YB0) obj;
        return this.f18336a == yb0.f18336a && AbstractC10379bz0.m10859k(this.f18338c, yb0.f18338c);
    }

    public final int hashCode() {
        return this.f18338c.hashCode() + (Boolean.hashCode(this.f18336a) * 31);
    }

    @Override // p000.AbstractC11723kC0
    public final String toString() {
        boolean z = this.f18336a;
        String str = this.f18338c;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        AbstractC13162t12.m34546a(sb, str);
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
