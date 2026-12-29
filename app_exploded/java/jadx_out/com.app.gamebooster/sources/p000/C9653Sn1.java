package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: Sn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9653Sn1 {

    /* renamed from: a */
    public final double f14126a;

    /* renamed from: b */
    public final double f14127b;

    /* renamed from: c */
    public final double f14128c;

    /* renamed from: d */
    public final int f14129d;

    /* renamed from: e */
    public final boolean f14130e;

    /* renamed from: f */
    public final double f14131f;

    /* renamed from: g */
    public final double f14132g;

    /* renamed from: h */
    public final int f14133h;

    /* renamed from: i */
    public final int f14134i;

    /* renamed from: j */
    public final String f14135j;

    /* renamed from: k */
    public final String f14136k;

    public /* synthetic */ C9653Sn1(double d, double d2, double d3, double d4, int i, String str, String str2) {
        this(d, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0, false, d3, d4, 1, i, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9653Sn1)) {
            return false;
        }
        C9653Sn1 c9653Sn1 = (C9653Sn1) obj;
        return Double.compare(this.f14126a, c9653Sn1.f14126a) == 0 && Double.compare(this.f14127b, c9653Sn1.f14127b) == 0 && Double.compare(this.f14128c, c9653Sn1.f14128c) == 0 && this.f14129d == c9653Sn1.f14129d && this.f14130e == c9653Sn1.f14130e && Double.compare(this.f14131f, c9653Sn1.f14131f) == 0 && Double.compare(this.f14132g, c9653Sn1.f14132g) == 0 && this.f14133h == c9653Sn1.f14133h && this.f14134i == c9653Sn1.f14134i && AbstractC10379bz0.m10859k(this.f14135j, c9653Sn1.f14135j) && AbstractC10379bz0.m10859k(this.f14136k, c9653Sn1.f14136k);
    }

    public final int hashCode() {
        return this.f14136k.hashCode() + AbstractC13186t92.m34585c(GD0.m2519a(this.f14134i, GD0.m2519a(this.f14133h, AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34587e(GD0.m2519a(this.f14129d, AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(Double.hashCode(this.f14126a) * 31, 31, this.f14127b), 31, this.f14128c), 31), 31, this.f14130e), 31, this.f14131f), 31, this.f14132g), 31), 31), 31, this.f14135j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PingMetrics(latency=");
        sb.append(this.f14126a);
        sb.append(", packetLoss=");
        sb.append(this.f14127b);
        sb.append(", jitter=");
        sb.append(this.f14128c);
        sb.append(", spikes=");
        sb.append(this.f14129d);
        sb.append(", isLatestSpike=");
        sb.append(this.f14130e);
        sb.append(", minLatency=");
        sb.append(this.f14131f);
        sb.append(", maxLatency=");
        sb.append(this.f14132g);
        sb.append(", packetsSent=");
        AbstractC0804Lz.m4601r(this.f14133h, this.f14134i, ", packetsReceived=", ", host=", sb);
        return AbstractC8432xM.m35722h(sb, this.f14135j, ", protocol=", this.f14136k, ")");
    }

    public C9653Sn1(double d, double d2, double d3, int i, boolean z, double d4, double d5, int i2, int i3, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "host");
        this.f14126a = d;
        this.f14127b = d2;
        this.f14128c = d3;
        this.f14129d = i;
        this.f14130e = z;
        this.f14131f = d4;
        this.f14132g = d5;
        this.f14133h = i2;
        this.f14134i = i3;
        this.f14135j = str;
        this.f14136k = str2;
    }
}
