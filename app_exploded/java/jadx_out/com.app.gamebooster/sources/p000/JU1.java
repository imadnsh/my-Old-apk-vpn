package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JU1 {

    /* renamed from: a */
    public final String f7180a;

    /* renamed from: b */
    public final String f7181b;

    /* renamed from: c */
    public final int f7182c;

    /* renamed from: d */
    public final int f7183d;

    /* renamed from: e */
    public final int f7184e;

    /* renamed from: f */
    public final int f7185f;

    /* renamed from: g */
    public final int f7186g;

    /* renamed from: h */
    public final int f7187h;

    /* renamed from: i */
    public final int f7188i;

    /* renamed from: j */
    public final int f7189j;

    /* renamed from: k */
    public final long f7190k;

    /* renamed from: l */
    public final Double f7191l;

    /* renamed from: m */
    public final int f7192m;

    public JU1(String str, String str2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, Double d, int i9) {
        this.f7180a = str;
        this.f7181b = str2;
        this.f7182c = i;
        this.f7183d = i2;
        this.f7184e = i3;
        this.f7185f = i4;
        this.f7186g = i5;
        this.f7187h = i6;
        this.f7188i = i7;
        this.f7189j = i8;
        this.f7190k = j;
        this.f7191l = d;
        this.f7192m = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JU1)) {
            return false;
        }
        JU1 ju1 = (JU1) obj;
        return AbstractC10379bz0.m10859k(this.f7180a, ju1.f7180a) && AbstractC10379bz0.m10859k(this.f7181b, ju1.f7181b) && this.f7182c == ju1.f7182c && this.f7183d == ju1.f7183d && this.f7184e == ju1.f7184e && this.f7185f == ju1.f7185f && this.f7186g == ju1.f7186g && this.f7187h == ju1.f7187h && this.f7188i == ju1.f7188i && this.f7189j == ju1.f7189j && this.f7190k == ju1.f7190k && AbstractC10379bz0.m10859k(this.f7191l, ju1.f7191l) && this.f7192m == ju1.f7192m;
    }

    public final int hashCode() {
        int m4799f = AbstractC9327Mm1.m4799f(GD0.m2519a(this.f7189j, GD0.m2519a(this.f7188i, GD0.m2519a(this.f7187h, GD0.m2519a(this.f7186g, GD0.m2519a(this.f7185f, GD0.m2519a(this.f7184e, GD0.m2519a(this.f7183d, GD0.m2519a(this.f7182c, AbstractC13186t92.m34585c(this.f7180a.hashCode() * 31, 31, this.f7181b), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.f7190k);
        Double d = this.f7191l;
        return Integer.hashCode(this.f7192m) + ((m4799f + (d == null ? 0 : d.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder m34593k = AbstractC13186t92.m34593k("SimpleStatistics(country=", this.f7180a, ", city=", this.f7181b, ", address=");
        AbstractC0804Lz.m4601r(this.f7182c, this.f7183d, ", port=", ", protocol=", m34593k);
        AbstractC0804Lz.m4601r(this.f7184e, this.f7185f, ", fsId=", ", sessionTime=", m34593k);
        AbstractC0804Lz.m4601r(this.f7186g, this.f7187h, ", lastRtt=", ", jitter=", m34593k);
        AbstractC0804Lz.m4601r(this.f7188i, this.f7189j, ", estimatedPing=", ", lastFsActivity=", m34593k);
        m34593k.append(this.f7190k);
        m34593k.append(", estimatedPacketLoss=");
        m34593k.append(this.f7191l);
        return AbstractC9327Mm1.m4813t(m34593k, ", estimatedPacketLossConfidence=", this.f7192m, ")");
    }
}
