package p000;

/* renamed from: dT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10617dT0 {

    /* renamed from: a */
    public final String f43383a;

    /* renamed from: b */
    public final String f43384b;

    /* renamed from: c */
    public final String f43385c;

    /* renamed from: d */
    public final String f43386d;

    /* renamed from: e */
    public final String f43387e;

    /* renamed from: f */
    public final boolean f43388f;

    public C10617dT0(String str, String str2, String str3, String str4, boolean z, String str5) {
        AbstractC10379bz0.m10865q(str, "hardwareId");
        AbstractC10379bz0.m10865q(str2, "cpuId");
        AbstractC10379bz0.m10865q(str3, "language");
        AbstractC10379bz0.m10865q(str5, "osVersion");
        this.f43383a = str;
        this.f43384b = str2;
        this.f43385c = str3;
        this.f43386d = str4;
        this.f43387e = str5;
        this.f43388f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10617dT0)) {
            return false;
        }
        C10617dT0 c10617dT0 = (C10617dT0) obj;
        return AbstractC10379bz0.m10859k(this.f43383a, c10617dT0.f43383a) && AbstractC10379bz0.m10859k(this.f43384b, c10617dT0.f43384b) && AbstractC10379bz0.m10859k(this.f43385c, c10617dT0.f43385c) && AbstractC10379bz0.m10859k(this.f43386d, c10617dT0.f43386d) && AbstractC10379bz0.m10859k(this.f43387e, c10617dT0.f43387e) && this.f43388f == c10617dT0.f43388f;
    }

    public final int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f43383a.hashCode() * 31, 31, this.f43384b), 31, this.f43385c);
        String str = this.f43386d;
        return Boolean.hashCode(this.f43388f) + AbstractC13186t92.m34585c((m34585c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f43387e);
    }

    public final String toString() {
        StringBuilder m34593k = AbstractC13186t92.m34593k("LoginContext(hardwareId=", this.f43383a, ", cpuId=", this.f43384b, ", language=");
        AbstractC8323vk.m35210u(m34593k, this.f43385c, ", clientVersion=", this.f43386d, ", osVersion=");
        m34593k.append(this.f43387e);
        m34593k.append(", isMobileIsp=");
        m34593k.append(this.f43388f);
        m34593k.append(")");
        return m34593k.toString();
    }
}
