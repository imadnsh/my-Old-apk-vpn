package p000;

/* renamed from: w51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13662w51 implements InterfaceC13825x51 {

    /* renamed from: a */
    public final String f59516a;

    /* renamed from: b */
    public final String f59517b;

    /* renamed from: c */
    public final int f59518c;

    /* renamed from: d */
    public final int f59519d;

    /* renamed from: e */
    public final B51 f59520e;

    public C13662w51(String str, String str2, int i, int i2, B51 b51) {
        AbstractC10379bz0.m10865q(str2, "dataDir");
        this.f59516a = str;
        this.f59517b = str2;
        this.f59518c = i;
        this.f59519d = i2;
        this.f59520e = b51;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13662w51)) {
            return false;
        }
        C13662w51 c13662w51 = (C13662w51) obj;
        return AbstractC10379bz0.m10859k(this.f59516a, c13662w51.f59516a) && AbstractC10379bz0.m10859k(this.f59517b, c13662w51.f59517b) && this.f59518c == c13662w51.f59518c && this.f59519d == c13662w51.f59519d && AbstractC10379bz0.m10859k(this.f59520e, c13662w51.f59520e);
    }

    public final int hashCode() {
        return this.f59520e.hashCode() + GD0.m2519a(this.f59519d, GD0.m2519a(this.f59518c, AbstractC13186t92.m34585c(this.f59516a.hashCode() * 31, 31, this.f59517b), 31), 31);
    }

    public final String toString() {
        StringBuilder m34593k = AbstractC13186t92.m34593k("Ready(logDir=", this.f59516a, ", dataDir=", this.f59517b, ", loggerCode=");
        AbstractC0804Lz.m4601r(this.f59518c, this.f59519d, ", initCode=", ", timings=", m34593k);
        m34593k.append(this.f59520e);
        m34593k.append(")");
        return m34593k.toString();
    }
}
