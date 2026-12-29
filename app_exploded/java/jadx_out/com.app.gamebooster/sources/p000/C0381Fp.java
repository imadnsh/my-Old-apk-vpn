package p000;

/* renamed from: Fp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0381Fp {

    /* renamed from: a */
    public final float f4534a;

    /* renamed from: b */
    public final AX1 f4535b;

    public C0381Fp(float f, AX1 ax1) {
        this.f4534a = f;
        this.f4535b = ax1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0381Fp)) {
            return false;
        }
        C0381Fp c0381Fp = (C0381Fp) obj;
        return C0432GV.m2636b(this.f4534a, c0381Fp.f4534a) && this.f4535b.equals(c0381Fp.f4535b);
    }

    public final int hashCode() {
        return this.f4535b.hashCode() + (Float.hashCode(this.f4534a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) C0432GV.m2637c(this.f4534a)) + ", brush=" + this.f4535b + ')';
    }
}
