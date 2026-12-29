package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VH0 {

    /* renamed from: c */
    public static final VH0 f16180c = new VH0(null, null);

    /* renamed from: a */
    public final XH0 f16181a;

    /* renamed from: b */
    public final RH0 f16182b;

    public VH0(XH0 xh0, RH0 rh0) {
        this.f16181a = xh0;
        this.f16182b = rh0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VH0)) {
            return false;
        }
        VH0 vh0 = (VH0) obj;
        return this.f16181a == vh0.f16181a && AbstractC10379bz0.m10859k(this.f16182b, vh0.f16182b);
    }

    public final int hashCode() {
        XH0 xh0 = this.f16181a;
        int hashCode = (xh0 == null ? 0 : xh0.hashCode()) * 31;
        RH0 rh0 = this.f16182b;
        return hashCode + (rh0 != null ? rh0.hashCode() : 0);
    }

    public final String toString() {
        return "KmTypeProjection(variance=" + this.f16181a + ", type=" + this.f16182b + ')';
    }
}
