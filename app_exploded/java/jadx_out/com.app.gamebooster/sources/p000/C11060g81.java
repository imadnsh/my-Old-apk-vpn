package p000;

/* renamed from: g81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11060g81 {

    /* renamed from: a */
    public final double f45395a;

    /* renamed from: b */
    public final String f45396b;

    /* renamed from: c */
    public final String f45397c;

    public C11060g81(double d, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "host");
        this.f45395a = d;
        this.f45396b = str;
        this.f45397c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11060g81)) {
            return false;
        }
        C11060g81 c11060g81 = (C11060g81) obj;
        return Double.compare(this.f45395a, c11060g81.f45395a) == 0 && AbstractC10379bz0.m10859k(this.f45396b, c11060g81.f45396b) && AbstractC10379bz0.m10859k(this.f45397c, c11060g81.f45397c);
    }

    public final int hashCode() {
        return this.f45397c.hashCode() + AbstractC13186t92.m34585c(Double.hashCode(this.f45395a) * 31, 31, this.f45396b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PingResult(latency=");
        sb.append(this.f45395a);
        sb.append(", host=");
        sb.append(this.f45396b);
        return GD0.m2530l(", protocol=", this.f45397c, sb, ")");
    }
}
