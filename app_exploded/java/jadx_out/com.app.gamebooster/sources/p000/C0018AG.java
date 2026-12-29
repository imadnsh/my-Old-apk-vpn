package p000;

/* renamed from: AG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0018AG {

    /* renamed from: a */
    public final float f128a;

    /* renamed from: b */
    public final float f129b;

    public C0018AG(float f, float f2) {
        this.f128a = f;
        this.f129b = f2;
    }

    /* renamed from: a */
    public final C0018AG m134a() {
        return new C0018AG(AbstractC13263th0.m34703X(this.f128a), AbstractC13263th0.m34703X(this.f129b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0018AG)) {
            return false;
        }
        C0018AG c0018ag = (C0018AG) obj;
        return Float.compare(this.f128a, c0018ag.f128a) == 0 && Float.compare(this.f129b, c0018ag.f129b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f129b) + (Float.hashCode(this.f128a) * 31);
    }

    public final String toString() {
        return "CornerRadii(horizontal=" + this.f128a + ", vertical=" + this.f129b + ")";
    }

    public C0018AG(C11257hN0 c11257hN0, float f, float f2) {
        this(c11257hN0.m30050a(f), c11257hN0.m30050a(f2));
    }
}
