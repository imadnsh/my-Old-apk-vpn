package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VG0 {

    /* renamed from: a */
    public final Float f16172a;

    /* renamed from: b */
    public InterfaceC0905NY f16173b;

    public VG0(Float f, InterfaceC0905NY interfaceC0905NY) {
        this.f16172a = f;
        this.f16173b = interfaceC0905NY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VG0)) {
            return false;
        }
        VG0 vg0 = (VG0) obj;
        return vg0.f16172a.equals(this.f16172a) && AbstractC10379bz0.m10859k(vg0.f16173b, this.f16173b);
    }

    public final int hashCode() {
        return this.f16173b.hashCode() + GD0.m2519a(0, this.f16172a.hashCode() * 31, 31);
    }
}
