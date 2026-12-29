package p000;

/* renamed from: DE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0214DE {

    /* renamed from: a */
    public final EnumC10435cK0 f2533a;

    /* renamed from: b */
    public final int f2534b;

    /* renamed from: c */
    public final C7514k7 f2535c;

    /* renamed from: d */
    public final C7655m7 f2536d;

    public C0214DE(EnumC10435cK0 enumC10435cK0, int i, C7514k7 c7514k7, C7655m7 c7655m7) {
        this.f2533a = enumC10435cK0;
        this.f2534b = i;
        this.f2535c = c7514k7;
        this.f2536d = c7655m7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0214DE)) {
            return false;
        }
        C0214DE c0214de = (C0214DE) obj;
        return this.f2533a == c0214de.f2533a && this.f2534b == c0214de.f2534b && AbstractC10379bz0.m10859k(this.f2535c, c0214de.f2535c) && AbstractC10379bz0.m10859k(this.f2536d, c0214de.f2536d);
    }

    public final int hashCode() {
        int m2519a = GD0.m2519a(this.f2534b, this.f2533a.hashCode() * 31, 31);
        C7514k7 c7514k7 = this.f2535c;
        int hashCode = (m2519a + (c7514k7 == null ? 0 : Integer.hashCode(c7514k7.f50609a))) * 31;
        C7655m7 c7655m7 = this.f2536d;
        return hashCode + (c7655m7 != null ? Integer.hashCode(c7655m7.f52135a) : 0);
    }

    public final String toString() {
        return "ContainerSelector(type=" + this.f2533a + ", numChildren=" + this.f2534b + ", horizontalAlignment=" + this.f2535c + ", verticalAlignment=" + this.f2536d + ')';
    }

    public /* synthetic */ C0214DE(EnumC10435cK0 enumC10435cK0, int i, C7514k7 c7514k7, C7655m7 c7655m7, int i2) {
        this(enumC10435cK0, i, (i2 & 4) != 0 ? null : c7514k7, (i2 & 8) != 0 ? null : c7655m7);
    }
}
