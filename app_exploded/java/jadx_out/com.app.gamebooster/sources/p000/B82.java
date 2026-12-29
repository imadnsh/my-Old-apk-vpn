package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B82 {

    /* renamed from: d */
    public static final PH1 f881d = new PH1(new NQ1(2), new T72(4));

    /* renamed from: a */
    public final C8380wd f882a;

    /* renamed from: b */
    public final long f883b;

    /* renamed from: c */
    public final C13512v92 f884c;

    public B82(C8380wd c8380wd, long j, C13512v92 c13512v92) {
        C13512v92 c13512v922;
        this.f882a = c8380wd;
        this.f883b = AbstractC10369bv2.m10791m(c8380wd.f59823b.length(), j);
        if (c13512v92 != null) {
            c13512v922 = new C13512v92(AbstractC10369bv2.m10791m(c8380wd.f59823b.length(), c13512v92.f58877a));
        } else {
            c13512v922 = null;
        }
        this.f884c = c13512v922;
    }

    /* renamed from: a */
    public static B82 m452a(B82 b82, C8380wd c8380wd, long j, int i) {
        if ((i & 1) != 0) {
            c8380wd = b82.f882a;
        }
        if ((i & 2) != 0) {
            j = b82.f883b;
        }
        C13512v92 c13512v92 = (i & 4) != 0 ? b82.f884c : null;
        b82.getClass();
        return new B82(c8380wd, j, c13512v92);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B82)) {
            return false;
        }
        B82 b82 = (B82) obj;
        return C13512v92.m35087b(this.f883b, b82.f883b) && AbstractC10379bz0.m10859k(this.f884c, b82.f884c) && AbstractC10379bz0.m10859k(this.f882a, b82.f882a);
    }

    public final int hashCode() {
        int hashCode = this.f882a.hashCode() * 31;
        int i = C13512v92.f58876c;
        int m4799f = AbstractC9327Mm1.m4799f(hashCode, 31, this.f883b);
        C13512v92 c13512v92 = this.f884c;
        return m4799f + (c13512v92 != null ? Long.hashCode(c13512v92.f58877a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f882a) + "', selection=" + ((Object) C13512v92.m35093h(this.f883b)) + ", composition=" + this.f884c + ')';
    }

    public B82(String str, long j, int i) {
        this(new C8380wd((i & 1) != 0 ? "" : str), (i & 2) != 0 ? C13512v92.f58875b : j, (C13512v92) null);
    }
}
