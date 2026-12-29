package p000;

/* renamed from: Lb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9251Lb2 {

    /* renamed from: a */
    public final long f8780a;

    /* renamed from: b */
    public final long f8781b;

    /* renamed from: c */
    public final long f8782c;

    /* renamed from: d */
    public final C12732qP1 f8783d;

    public C9251Lb2() {
        C1624YX c1624yx = C1691ZX.f19391b;
        EnumC6439dY enumC6439dY = EnumC6439dY.f43422e;
        long m8413T = Y51.m8413T(45, enumC6439dY);
        long m8413T2 = Y51.m8413T(5, enumC6439dY);
        long m8413T3 = Y51.m8413T(5, enumC6439dY);
        C12732qP1 c12732qP1 = C8364wN.f59690m;
        this.f8780a = m8413T;
        this.f8781b = m8413T2;
        this.f8782c = m8413T3;
        this.f8783d = c12732qP1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9251Lb2)) {
            return false;
        }
        C9251Lb2 c9251Lb2 = (C9251Lb2) obj;
        return C1691ZX.m8999e(this.f8780a, c9251Lb2.f8780a) && C1691ZX.m8999e(this.f8781b, c9251Lb2.f8781b) && C1691ZX.m8999e(this.f8782c, c9251Lb2.f8782c) && AbstractC10379bz0.m10859k(this.f8783d, c9251Lb2.f8783d);
    }

    public final int hashCode() {
        C1624YX c1624yx = C1691ZX.f19391b;
        return this.f8783d.hashCode() + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(Long.hashCode(this.f8780a) * 31, 31, this.f8781b), 31, this.f8782c);
    }

    public final String toString() {
        return "TimeoutOptions(initialTimeout=" + ((Object) C1691ZX.m9006l(this.f8780a)) + ", additionalTime=" + ((Object) C1691ZX.m9006l(this.f8781b)) + ", idleTimeout=" + ((Object) C1691ZX.m9006l(this.f8782c)) + ", timeSource=" + this.f8783d + ')';
    }
}
