package p000;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D00 {

    /* renamed from: a */
    public final EnumC11756kS0 f2354a;

    /* renamed from: b */
    public final String f2355b;

    /* renamed from: c */
    public final Map f2356c;

    /* renamed from: d */
    public final long f2357d;

    /* renamed from: e */
    public final Map f2358e;

    public D00(EnumC11756kS0 enumC11756kS0, String str, Map<String, String> map, long j, Map<String, Boolean> map2) {
        AbstractC10379bz0.m10865q(enumC11756kS0, "severity");
        AbstractC10379bz0.m10865q(str, "body");
        AbstractC10379bz0.m10865q(map, "attributes");
        AbstractC10379bz0.m10865q(map2, "boolAttributes");
        this.f2354a = enumC11756kS0;
        this.f2355b = str;
        this.f2356c = map;
        this.f2357d = j;
        this.f2358e = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D00)) {
            return false;
        }
        D00 d00 = (D00) obj;
        return this.f2354a == d00.f2354a && AbstractC10379bz0.m10859k(this.f2355b, d00.f2355b) && AbstractC10379bz0.m10859k(this.f2356c, d00.f2356c) && this.f2357d == d00.f2357d && AbstractC10379bz0.m10859k(this.f2358e, d00.f2358e);
    }

    public final int hashCode() {
        return this.f2358e.hashCode() + AbstractC9327Mm1.m4799f(AbstractC0804Lz.m4588e(AbstractC13186t92.m34585c(this.f2354a.hashCode() * 31, 31, this.f2355b), 31, this.f2356c), 31, this.f2357d);
    }

    public final String toString() {
        return "EncodableRecord(severity=" + this.f2354a + ", body=" + this.f2355b + ", attributes=" + this.f2356c + ", timeUnixNanos=" + this.f2357d + ", boolAttributes=" + this.f2358e + ')';
    }

    public /* synthetic */ D00(EnumC11756kS0 enumC11756kS0, String str, Map map, long j, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC11756kS0, str, map, j, (i & 16) != 0 ? C13157t00.f57499a : map2);
    }
}
