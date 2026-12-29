package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Cz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8812Cz0 {

    /* renamed from: d */
    public static final C0197a f2341d = new C0197a(null);

    /* renamed from: a */
    public final String f2342a;

    /* renamed from: b */
    public final String f2343b;

    /* renamed from: c */
    public final String f2344c;

    /* renamed from: Cz0$a */
    public static final class C0197a {
        public /* synthetic */ C0197a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0197a() {
        }
    }

    public C8812Cz0(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "aliasLabel");
        AbstractC10379bz0.m10865q(str2, "aliasValue");
        this.f2342a = str;
        this.f2343b = str2;
        this.f2344c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8812Cz0)) {
            return false;
        }
        C8812Cz0 c8812Cz0 = (C8812Cz0) obj;
        return AbstractC10379bz0.m10859k(this.f2342a, c8812Cz0.f2342a) && AbstractC10379bz0.m10859k(this.f2343b, c8812Cz0.f2343b) && AbstractC10379bz0.m10859k(this.f2344c, c8812Cz0.f2344c);
    }

    public final int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(this.f2342a.hashCode() * 31, 31, this.f2343b);
        String str = this.f2344c;
        return m34585c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IvBackendParams(aliasLabel=");
        sb.append(this.f2342a);
        sb.append(", aliasValue=");
        sb.append(this.f2343b);
        sb.append(", jwt=");
        return GD0.m2531m(sb, this.f2344c, ')');
    }
}
