package p000;

/* renamed from: gH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6618gH {

    /* renamed from: a */
    public final String f45494a;

    /* renamed from: b */
    public final Long f45495b;

    /* renamed from: c */
    public final long f45496c;

    public C6618gH(String str, Long l, long j) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f45494a = str;
        this.f45495b = l;
        this.f45496c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6618gH)) {
            return false;
        }
        C6618gH c6618gH = (C6618gH) obj;
        return AbstractC10379bz0.m10859k(this.f45494a, c6618gH.f45494a) && AbstractC10379bz0.m10859k(this.f45495b, c6618gH.f45495b) && this.f45496c == c6618gH.f45496c;
    }

    public final int hashCode() {
        int hashCode = this.f45494a.hashCode() * 31;
        Long l = this.f45495b;
        return Long.hashCode(this.f45496c) + ((hashCode + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashDirEntry(name=");
        sb.append(this.f45494a);
        sb.append(", lastModifiedMs=");
        sb.append(this.f45495b);
        sb.append(", lengthBytes=");
        return AbstractC8432xM.m35721g(sb, this.f45496c, ')');
    }
}
