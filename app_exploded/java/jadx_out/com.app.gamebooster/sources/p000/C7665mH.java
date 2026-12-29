package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: mH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7665mH {

    /* renamed from: a */
    public final long f52305a;

    /* renamed from: b */
    public final int f52306b;

    /* renamed from: c */
    public final long f52307c;

    /* renamed from: d */
    public final long f52308d;

    /* renamed from: e */
    public final String f52309e;

    public C7665mH() {
        this(0L, 0, 0L, 0L, null, 31, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7665mH)) {
            return false;
        }
        C7665mH c7665mH = (C7665mH) obj;
        return this.f52305a == c7665mH.f52305a && this.f52306b == c7665mH.f52306b && this.f52307c == c7665mH.f52307c && this.f52308d == c7665mH.f52308d && AbstractC10379bz0.m10859k(this.f52309e, c7665mH.f52309e);
    }

    public final int hashCode() {
        return this.f52309e.hashCode() + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(GD0.m2519a(this.f52306b, Long.hashCode(this.f52305a) * 31, 31), 31, this.f52307c), 31, this.f52308d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashRetentionPolicy(maxReadAgeMillis=");
        sb.append(this.f52305a);
        sb.append(", maxRecordCount=");
        sb.append(this.f52306b);
        sb.append(", maxTotalBytes=");
        sb.append(this.f52307c);
        sb.append(", maxRecordBytes=");
        sb.append(this.f52308d);
        sb.append(", ownedSuffix=");
        return GD0.m2531m(sb, this.f52309e, ')');
    }

    public C7665mH(long j, int i, long j2, long j3, String str) {
        AbstractC10379bz0.m10865q(str, "ownedSuffix");
        this.f52305a = j;
        this.f52306b = i;
        this.f52307c = j2;
        this.f52308d = j3;
        this.f52309e = str;
    }

    public /* synthetic */ C7665mH(long j, int i, long j2, long j3, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 259200000L : j, (i2 & 2) != 0 ? 50 : i, (i2 & 4) != 0 ? 2097152L : j2, (i2 & 8) != 0 ? 524288L : j3, (i2 & 16) != 0 ? ".otlp" : str);
    }
}
