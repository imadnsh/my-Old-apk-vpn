package p000;

/* renamed from: Bn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0117Bn implements InterfaceC7587l7 {

    /* renamed from: a */
    public final float f1293a;

    public C0117Bn(float f) {
        this.f1293a = f;
    }

    @Override // p000.InterfaceC7587l7
    /* renamed from: a */
    public final int mo849a(int i, int i2, EnumC10270bJ0 enumC10270bJ0) {
        float f = (i2 - i) / 2.0f;
        EnumC10270bJ0 enumC10270bJ02 = EnumC10270bJ0.f21742a;
        float f2 = this.f1293a;
        if (enumC10270bJ0 != enumC10270bJ02) {
            f2 *= -1;
        }
        return Math.round((1 + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0117Bn) && Float.compare(this.f1293a, ((C0117Bn) obj).f1293a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1293a);
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("Horizontal(bias="), this.f1293a, ')');
    }
}
