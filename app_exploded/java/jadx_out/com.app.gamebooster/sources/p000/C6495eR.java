package p000;

/* renamed from: eR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6495eR implements InterfaceC2015cR {

    /* renamed from: a */
    public final float f44089a;

    /* renamed from: b */
    public final float f44090b;

    /* renamed from: c */
    public final InterfaceC10800ec0 f44091c;

    public C6495eR(float f, float f2, InterfaceC10800ec0 interfaceC10800ec0) {
        this.f44089a = f;
        this.f44090b = f2;
        this.f44091c = interfaceC10800ec0;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f44090b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6495eR)) {
            return false;
        }
        C6495eR c6495eR = (C6495eR) obj;
        return Float.compare(this.f44089a, c6495eR.f44089a) == 0 && Float.compare(this.f44090b, c6495eR.f44090b) == 0 && AbstractC10379bz0.m10859k(this.f44091c, c6495eR.f44091c);
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f44089a;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: h */
    public final long mo1657h(float f) {
        return AbstractC14007yB2.m36013Q(this.f44091c.mo29162a(f), 4294967296L);
    }

    public final int hashCode() {
        return this.f44091c.hashCode() + AbstractC8432xM.m35716b(this.f44090b, Float.hashCode(this.f44089a) * 31, 31);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: n */
    public final float mo1661n(long j) {
        if (N92.m4900a(M92.m4648b(j), 4294967296L)) {
            return this.f44091c.mo29163b(M92.m4649c(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f44089a + ", fontScale=" + this.f44090b + ", converter=" + this.f44091c + ')';
    }
}
