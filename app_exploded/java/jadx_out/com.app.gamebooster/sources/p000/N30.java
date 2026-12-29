package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N30 {

    /* renamed from: a */
    public final F92 f9846a;

    /* renamed from: b */
    public final F92 f9847b;

    /* renamed from: c */
    public final F92 f9848c;

    /* renamed from: d */
    public final F92 f9849d;

    /* renamed from: e */
    public final F92 f9850e;

    /* renamed from: f */
    public final F92 f9851f;

    /* renamed from: g */
    public final F92 f9852g;

    /* renamed from: h */
    public final F92 f9853h;

    public N30(F92 f92, F92 f922, F92 f923, F92 f924, F92 f925, F92 f926, F92 f927, F92 f928) {
        this.f9846a = f92;
        this.f9847b = f922;
        this.f9848c = f923;
        this.f9849d = f924;
        this.f9850e = f925;
        this.f9851f = f926;
        this.f9852g = f927;
        this.f9853h = f928;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N30)) {
            return false;
        }
        N30 n30 = (N30) obj;
        return AbstractC10379bz0.m10859k(this.f9846a, n30.f9846a) && AbstractC10379bz0.m10859k(this.f9847b, n30.f9847b) && AbstractC10379bz0.m10859k(this.f9848c, n30.f9848c) && AbstractC10379bz0.m10859k(this.f9849d, n30.f9849d) && AbstractC10379bz0.m10859k(this.f9850e, n30.f9850e) && AbstractC10379bz0.m10859k(this.f9851f, n30.f9851f) && AbstractC10379bz0.m10859k(this.f9852g, n30.f9852g) && AbstractC10379bz0.m10859k(this.f9853h, n30.f9853h);
    }

    public final int hashCode() {
        return this.f9853h.hashCode() + AbstractC9327Mm1.m4800g(AbstractC9327Mm1.m4800g(AbstractC9327Mm1.m4800g(AbstractC9327Mm1.m4800g(AbstractC9327Mm1.m4800g(AbstractC9327Mm1.m4800g(this.f9846a.hashCode() * 31, 31, this.f9847b), 31, this.f9848c), 31, this.f9849d), 31, this.f9850e), 31, this.f9851f), 31, this.f9852g);
    }

    public final String toString() {
        return "appTypographyStyles(headingsText800=" + this.f9846a + ", headingsText700=" + this.f9847b + ", headingsText600=" + this.f9848c + ", headingsText500=" + this.f9849d + ", paragraphText400=" + this.f9850e + ", paragraphText300=" + this.f9851f + ", labelText200=" + this.f9852g + ", labelText100=" + this.f9853h + ")";
    }
}
