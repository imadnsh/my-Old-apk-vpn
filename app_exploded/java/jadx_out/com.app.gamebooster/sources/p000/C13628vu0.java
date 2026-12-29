package p000;

import com.ironsource.C5087k6;

/* renamed from: vu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13628vu0 {

    /* renamed from: a */
    public final Object f59389a;

    /* renamed from: b */
    public final Object f59390b;

    /* renamed from: c */
    public final Object f59391c;

    /* renamed from: d */
    public final C12340o01 f59392d;

    /* renamed from: e */
    public final String f59393e;

    public C13628vu0(Object obj, Object obj2, C12340o01 c12340o01, C12340o01 c12340o012, String str) {
        AbstractC10379bz0.m10865q(str, C5087k6.c.f35394c);
        this.f59389a = obj;
        this.f59390b = obj2;
        this.f59391c = c12340o01;
        this.f59392d = c12340o012;
        this.f59393e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13628vu0)) {
            return false;
        }
        C13628vu0 c13628vu0 = (C13628vu0) obj;
        return this.f59389a.equals(c13628vu0.f59389a) && AbstractC10379bz0.m10859k(this.f59390b, c13628vu0.f59390b) && AbstractC10379bz0.m10859k(this.f59391c, c13628vu0.f59391c) && this.f59392d.equals(c13628vu0.f59392d) && AbstractC10379bz0.m10859k(this.f59393e, c13628vu0.f59393e);
    }

    public final int hashCode() {
        int hashCode = this.f59389a.hashCode() * 31;
        Object obj = this.f59390b;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f59391c;
        return this.f59393e.hashCode() + ((this.f59392d.hashCode() + ((hashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IncompatibleVersionErrorData(actualVersion=");
        sb.append(this.f59389a);
        sb.append(", compilerVersion=");
        sb.append(this.f59390b);
        sb.append(", languageVersion=");
        sb.append(this.f59391c);
        sb.append(", expectedVersion=");
        sb.append(this.f59392d);
        sb.append(", filePath=");
        return GD0.m2531m(sb, this.f59393e, ')');
    }
}
