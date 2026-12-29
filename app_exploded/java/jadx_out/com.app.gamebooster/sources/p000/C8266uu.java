package p000;

/* renamed from: uu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8266uu {

    /* renamed from: a */
    public InterfaceC2015cR f58705a;

    /* renamed from: b */
    public EnumC10270bJ0 f58706b;

    /* renamed from: c */
    public InterfaceC8202tu f58707c;

    /* renamed from: d */
    public long f58708d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8266uu)) {
            return false;
        }
        C8266uu c8266uu = (C8266uu) obj;
        return AbstractC10379bz0.m10859k(this.f58705a, c8266uu.f58705a) && this.f58706b == c8266uu.f58706b && AbstractC10379bz0.m10859k(this.f58707c, c8266uu.f58707c) && C12417oV1.m33002a(this.f58708d, c8266uu.f58708d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f58708d) + ((this.f58707c.hashCode() + ((this.f58706b.hashCode() + (this.f58705a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f58705a + ", layoutDirection=" + this.f58706b + ", canvas=" + this.f58707c + ", size=" + ((Object) C12417oV1.m33007f(this.f58708d)) + ')';
    }
}
