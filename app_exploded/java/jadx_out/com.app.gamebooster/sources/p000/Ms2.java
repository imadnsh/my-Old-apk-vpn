package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Ms2 {

    /* renamed from: a */
    public final String f9712a;

    /* renamed from: b */
    public final String f9713b;

    /* renamed from: c */
    public final String f9714c;

    public Ms2(String str, String str2, String str3) {
        this.f9712a = str;
        this.f9713b = str2;
        this.f9714c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ms2)) {
            return false;
        }
        Ms2 ms2 = (Ms2) obj;
        return AbstractC10379bz0.m10859k(this.f9712a, ms2.f9712a) && AbstractC10379bz0.m10859k(this.f9713b, ms2.f9713b) && AbstractC10379bz0.m10859k(this.f9714c, ms2.f9714c);
    }

    public final int hashCode() {
        return this.f9714c.hashCode() + AbstractC13186t92.m34585c(this.f9712a.hashCode() * 31, 31, this.f9713b);
    }

    public final String toString() {
        return AbstractC0804Lz.m4595l(this.f9714c, ")", AbstractC13186t92.m34593k("EventContext(baseUrl=", this.f9712a, ", authToken=", this.f9713b, ", globalPropsJson="));
    }
}
