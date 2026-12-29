package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C92 {

    /* renamed from: a */
    public final String f1668a;

    /* renamed from: b */
    public String f1669b;

    /* renamed from: c */
    public boolean f1670c = false;

    /* renamed from: d */
    public C12624pl1 f1671d = null;

    public C92(String str, String str2) {
        this.f1668a = str;
        this.f1669b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C92)) {
            return false;
        }
        C92 c92 = (C92) obj;
        return AbstractC10379bz0.m10859k(this.f1668a, c92.f1668a) && AbstractC10379bz0.m10859k(this.f1669b, c92.f1669b) && this.f1670c == c92.f1670c && AbstractC10379bz0.m10859k(this.f1671d, c92.f1671d);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(this.f1668a.hashCode() * 31, 31, this.f1669b), 31, this.f1670c);
        C12624pl1 c12624pl1 = this.f1671d;
        return m34587e + (c12624pl1 == null ? 0 : c12624pl1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextSubstitution(layoutCache=");
        sb.append(this.f1671d);
        sb.append(", isShowingSubstitution=");
        return GD0.m2532n(sb, this.f1670c, ')');
    }
}
