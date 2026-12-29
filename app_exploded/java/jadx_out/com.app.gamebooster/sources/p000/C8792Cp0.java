package p000;

import java.net.InetAddress;

/* renamed from: Cp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8792Cp0 {

    /* renamed from: a */
    public final InetAddress f2226a;

    /* renamed from: b */
    public final int f2227b;

    /* renamed from: c */
    public final int f2228c;

    /* renamed from: d */
    public final float f2229d;

    /* renamed from: e */
    public final C13613vp0 f2230e;

    /* renamed from: f */
    public final Cg2 f2231f;

    public C8792Cp0(InetAddress inetAddress, int i, int i2, float f, C13613vp0 c13613vp0, Cg2 cg2) {
        AbstractC10379bz0.m10865q(inetAddress, "ip");
        this.f2226a = inetAddress;
        this.f2227b = i;
        this.f2228c = i2;
        this.f2229d = f;
        this.f2230e = c13613vp0;
        this.f2231f = cg2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8792Cp0)) {
            return false;
        }
        C8792Cp0 c8792Cp0 = (C8792Cp0) obj;
        return AbstractC10379bz0.m10859k(this.f2226a, c8792Cp0.f2226a) && this.f2227b == c8792Cp0.f2227b && this.f2228c == c8792Cp0.f2228c && Float.compare(this.f2229d, c8792Cp0.f2229d) == 0 && AbstractC10379bz0.m10859k(this.f2230e, c8792Cp0.f2230e) && AbstractC10379bz0.m10859k(this.f2231f, c8792Cp0.f2231f);
    }

    public final int hashCode() {
        int m35716b = AbstractC8432xM.m35716b(this.f2229d, GD0.m2519a(this.f2228c, GD0.m2519a(this.f2227b, this.f2226a.hashCode() * 31, 31), 31), 31);
        C13613vp0 c13613vp0 = this.f2230e;
        return this.f2231f.hashCode() + ((m35716b + (c13613vp0 == null ? 0 : c13613vp0.hashCode())) * 31);
    }

    public final String toString() {
        return "PingStatus(ip=" + this.f2226a + ", packetsTransmitted=" + this.f2227b + ", packetsReceived=" + this.f2228c + ", packetLoss=" + this.f2229d + ", stats=" + this.f2230e + ", result=" + this.f2231f + ')';
    }
}
