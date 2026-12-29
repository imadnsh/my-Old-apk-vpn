package p000;

/* renamed from: dR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6432dR implements InterfaceC2015cR {

    /* renamed from: a */
    public final float f43369a;

    /* renamed from: b */
    public final float f43370b;

    public C6432dR(float f, float f2) {
        this.f43369a = f;
        this.f43370b = f2;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f43370b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6432dR)) {
            return false;
        }
        C6432dR c6432dR = (C6432dR) obj;
        return Float.compare(this.f43369a, c6432dR.f43369a) == 0 && Float.compare(this.f43370b, c6432dR.f43370b) == 0;
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f43369a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f43370b) + (Float.hashCode(this.f43369a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f43369a);
        sb.append(", fontScale=");
        return AbstractC0804Lz.m4596m(sb, this.f43370b, ')');
    }
}
