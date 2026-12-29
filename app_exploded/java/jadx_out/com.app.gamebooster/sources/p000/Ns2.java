package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ns2 {

    /* renamed from: a */
    public final String f10501a;

    /* renamed from: b */
    public final String f10502b;

    /* renamed from: c */
    public final String f10503c;

    public Ns2(String str, String str2, String str3) {
        this.f10501a = str;
        this.f10502b = str2;
        this.f10503c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ns2)) {
            return false;
        }
        Ns2 ns2 = (Ns2) obj;
        return AbstractC10379bz0.m10859k(this.f10501a, ns2.f10501a) && AbstractC10379bz0.m10859k(this.f10502b, ns2.f10502b) && AbstractC10379bz0.m10859k(this.f10503c, ns2.f10503c);
    }

    public final int hashCode() {
        return this.f10503c.hashCode() + AbstractC13186t92.m34585c(this.f10501a.hashCode() * 31, 31, this.f10502b);
    }

    public final String toString() {
        return AbstractC0804Lz.m4595l(this.f10503c, ")", AbstractC13186t92.m34593k("WidgetGame(packageName=", this.f10501a, ", name=", this.f10502b, ", logoUrl="));
    }
}
