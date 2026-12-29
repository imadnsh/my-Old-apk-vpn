package p000;

/* renamed from: Xn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9923Xn1 {

    /* renamed from: a */
    public final int f17993a;

    /* renamed from: b */
    public final int f17994b;

    /* renamed from: c */
    public final String f17995c;

    /* renamed from: d */
    public final String f17996d;

    /* renamed from: e */
    public final long f17997e;

    /* renamed from: f */
    public final Double f17998f;

    /* renamed from: g */
    public final int f17999g;

    public /* synthetic */ C9923Xn1(int i, int i2, String str, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : str, null, 0L, null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9923Xn1)) {
            return false;
        }
        C9923Xn1 c9923Xn1 = (C9923Xn1) obj;
        return this.f17993a == c9923Xn1.f17993a && this.f17994b == c9923Xn1.f17994b && AbstractC10379bz0.m10859k(this.f17995c, c9923Xn1.f17995c) && AbstractC10379bz0.m10859k(this.f17996d, c9923Xn1.f17996d) && this.f17997e == c9923Xn1.f17997e && AbstractC10379bz0.m10859k(this.f17998f, c9923Xn1.f17998f) && this.f17999g == c9923Xn1.f17999g;
    }

    public final int hashCode() {
        int m2519a = GD0.m2519a(this.f17994b, Integer.hashCode(this.f17993a) * 31, 31);
        String str = this.f17995c;
        int hashCode = (m2519a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f17996d;
        int m4799f = AbstractC9327Mm1.m4799f((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f17997e);
        Double d = this.f17998f;
        return Integer.hashCode(this.f17999g) + ((m4799f + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder m2533o = GD0.m2533o(this.f17993a, "PingMonitoringState(ping=", this.f17994b, ", estimatedPing=", ", city=");
        AbstractC8323vk.m35210u(m2533o, this.f17995c, ", country=", this.f17996d, ", lastFsActivity=");
        m2533o.append(this.f17997e);
        m2533o.append(", estimatedPacketLoss=");
        m2533o.append(this.f17998f);
        return AbstractC9327Mm1.m4813t(m2533o, ", estimatedPacketLossConfidence=", this.f17999g, ")");
    }

    public C9923Xn1(int i, int i2, String str, String str2, long j, Double d, int i3) {
        this.f17993a = i;
        this.f17994b = i2;
        this.f17995c = str;
        this.f17996d = str2;
        this.f17997e = j;
        this.f17998f = d;
        this.f17999g = i3;
    }
}
