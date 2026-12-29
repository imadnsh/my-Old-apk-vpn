package p000;

/* renamed from: PT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1032PT {

    /* renamed from: a */
    public final double f11590a;

    /* renamed from: b */
    public final double f11591b;

    public C1032PT(double d, double d2) {
        this.f11590a = d;
        this.f11591b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032PT)) {
            return false;
        }
        C1032PT c1032pt = (C1032PT) obj;
        return Double.compare(this.f11590a, c1032pt.f11590a) == 0 && Double.compare(this.f11591b, c1032pt.f11591b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f11591b) + (Double.hashCode(this.f11590a) * 31);
    }

    public final String toString() {
        return "Dimensions(width=" + this.f11590a + ", height=" + this.f11591b + ")";
    }
}
