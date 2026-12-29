package p000;

/* renamed from: l92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11879l92 {

    /* renamed from: a */
    public final PX1 f51384a;

    /* renamed from: b */
    public final PX1 f51385b;

    /* renamed from: c */
    public final PX1 f51386c;

    /* renamed from: d */
    public final PX1 f51387d;

    public C11879l92(PX1 px1, PX1 px12, PX1 px13, PX1 px14) {
        this.f51384a = px1;
        this.f51385b = px12;
        this.f51386c = px13;
        this.f51387d = px14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C11879l92)) {
            return false;
        }
        C11879l92 c11879l92 = (C11879l92) obj;
        return AbstractC10379bz0.m10859k(this.f51384a, c11879l92.f51384a) && AbstractC10379bz0.m10859k(this.f51385b, c11879l92.f51385b) && AbstractC10379bz0.m10859k(this.f51386c, c11879l92.f51386c) && AbstractC10379bz0.m10859k(this.f51387d, c11879l92.f51387d);
    }

    public final int hashCode() {
        PX1 px1 = this.f51384a;
        int hashCode = (px1 != null ? px1.hashCode() : 0) * 31;
        PX1 px12 = this.f51385b;
        int hashCode2 = (hashCode + (px12 != null ? px12.hashCode() : 0)) * 31;
        PX1 px13 = this.f51386c;
        int hashCode3 = (hashCode2 + (px13 != null ? px13.hashCode() : 0)) * 31;
        PX1 px14 = this.f51387d;
        return hashCode3 + (px14 != null ? px14.hashCode() : 0);
    }
}
