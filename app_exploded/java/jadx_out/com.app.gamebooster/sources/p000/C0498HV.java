package p000;

/* renamed from: HV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0498HV implements InterfaceC0216DG {

    /* renamed from: a */
    public final float f5808a;

    public C0498HV(float f) {
        this.f5808a = f;
    }

    @Override // p000.InterfaceC0216DG
    /* renamed from: a */
    public final float mo1483a(long j, InterfaceC2015cR interfaceC2015cR) {
        return interfaceC2015cR.mo1656f0(this.f5808a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0498HV) && C0432GV.m2636b(this.f5808a, ((C0498HV) obj).f5808a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f5808a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f5808a + ".dp)";
    }
}
