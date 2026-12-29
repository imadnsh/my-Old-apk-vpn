package p000;

/* renamed from: fH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6553fH {

    /* renamed from: a */
    public final String f44858a;

    /* renamed from: b */
    public final String f44859b;

    /* renamed from: c */
    public final String f44860c;

    /* renamed from: d */
    public final String f44861d;

    public C6553fH(String str, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str, "threadName");
        AbstractC10379bz0.m10865q(str2, "exceptionType");
        AbstractC10379bz0.m10865q(str3, "exceptionMessage");
        AbstractC10379bz0.m10865q(str4, "stacktrace");
        this.f44858a = str;
        this.f44859b = str2;
        this.f44860c = str3;
        this.f44861d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6553fH)) {
            return false;
        }
        C6553fH c6553fH = (C6553fH) obj;
        return AbstractC10379bz0.m10859k(this.f44858a, c6553fH.f44858a) && AbstractC10379bz0.m10859k(this.f44859b, c6553fH.f44859b) && AbstractC10379bz0.m10859k(this.f44860c, c6553fH.f44860c) && AbstractC10379bz0.m10859k(this.f44861d, c6553fH.f44861d);
    }

    public final int hashCode() {
        return this.f44861d.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f44858a.hashCode() * 31, 31, this.f44859b), 31, this.f44860c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashData(threadName=");
        sb.append(this.f44858a);
        sb.append(", exceptionType=");
        sb.append(this.f44859b);
        sb.append(", exceptionMessage=");
        sb.append(this.f44860c);
        sb.append(", stacktrace=");
        return GD0.m2531m(sb, this.f44861d, ')');
    }
}
