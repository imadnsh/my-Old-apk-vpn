package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N62 {

    /* renamed from: a */
    public final C8380wd f9907a;

    /* renamed from: b */
    public C8380wd f9908b;

    /* renamed from: c */
    public boolean f9909c = false;

    /* renamed from: d */
    public V21 f9910d = null;

    public N62(C8380wd c8380wd, C8380wd c8380wd2) {
        this.f9907a = c8380wd;
        this.f9908b = c8380wd2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N62)) {
            return false;
        }
        N62 n62 = (N62) obj;
        return AbstractC10379bz0.m10859k(this.f9907a, n62.f9907a) && AbstractC10379bz0.m10859k(this.f9908b, n62.f9908b) && this.f9909c == n62.f9909c && AbstractC10379bz0.m10859k(this.f9910d, n62.f9910d);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e((this.f9908b.hashCode() + (this.f9907a.hashCode() * 31)) * 31, 31, this.f9909c);
        V21 v21 = this.f9910d;
        return m34587e + (v21 == null ? 0 : v21.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f9907a) + ", substitution=" + ((Object) this.f9908b) + ", isShowingSubstitution=" + this.f9909c + ", layoutCache=" + this.f9910d + ')';
    }
}
