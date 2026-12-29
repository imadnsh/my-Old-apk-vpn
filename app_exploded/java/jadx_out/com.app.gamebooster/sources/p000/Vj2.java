package p000;

import sun.misc.Unsafe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Vj2 extends AbstractC10173ak2 {

    /* renamed from: b */
    public final /* synthetic */ int f16455b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Vj2(Unsafe unsafe, int i) {
        super(unsafe);
        this.f16455b = i;
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: c */
    public final boolean mo7733c(long j, Object obj) {
        switch (this.f16455b) {
            case 0:
                if (AbstractC10663dk2.f43582g) {
                    if (AbstractC10663dk2.m28874h(j, obj) == 0) {
                    }
                } else if (AbstractC10663dk2.m28875i(j, obj) == 0) {
                }
                break;
            default:
                if (AbstractC10663dk2.f43582g) {
                    if (AbstractC10663dk2.m28874h(j, obj) == 0) {
                    }
                } else if (AbstractC10663dk2.m28875i(j, obj) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: d */
    public final byte mo7734d(long j, Object obj) {
        switch (this.f16455b) {
            case 0:
                if (!AbstractC10663dk2.f43582g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!AbstractC10663dk2.f43582g) {
                    break;
                } else {
                    break;
                }
        }
        return AbstractC10663dk2.m28875i(j, obj);
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: e */
    public final double mo7735e(long j, Object obj) {
        switch (this.f16455b) {
        }
        return Double.longBitsToDouble(m9359h(j, obj));
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: f */
    public final float mo7736f(long j, Object obj) {
        switch (this.f16455b) {
        }
        return Float.intBitsToFloat(m9358g(j, obj));
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: k */
    public final void mo7737k(Object obj, long j, boolean z) {
        switch (this.f16455b) {
            case 0:
                if (!AbstractC10663dk2.f43582g) {
                    AbstractC10663dk2.m28879m(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    AbstractC10663dk2.m28878l(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!AbstractC10663dk2.f43582g) {
                    AbstractC10663dk2.m28879m(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    AbstractC10663dk2.m28878l(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: l */
    public final void mo7738l(Object obj, long j, byte b) {
        switch (this.f16455b) {
            case 0:
                if (!AbstractC10663dk2.f43582g) {
                    AbstractC10663dk2.m28879m(obj, j, b);
                    break;
                } else {
                    AbstractC10663dk2.m28878l(obj, j, b);
                    break;
                }
            default:
                if (!AbstractC10663dk2.f43582g) {
                    AbstractC10663dk2.m28879m(obj, j, b);
                    break;
                } else {
                    AbstractC10663dk2.m28878l(obj, j, b);
                    break;
                }
        }
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: m */
    public final void mo7739m(Object obj, long j, double d) {
        switch (this.f16455b) {
            case 0:
                m9363p(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                m9363p(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: n */
    public final void mo7740n(Object obj, long j, float f) {
        switch (this.f16455b) {
            case 0:
                m9362o(Float.floatToIntBits(f), j, obj);
                break;
            default:
                m9362o(Float.floatToIntBits(f), j, obj);
                break;
        }
    }

    @Override // p000.AbstractC10173ak2
    /* renamed from: s */
    public final boolean mo7741s() {
        switch (this.f16455b) {
        }
        return false;
    }
}
