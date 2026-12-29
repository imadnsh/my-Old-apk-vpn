package p000;

/* renamed from: xm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13931xm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f60593c;

    /* renamed from: d */
    public final float f60594d;

    /* renamed from: e */
    public final float f60595e;

    /* renamed from: f */
    public final float f60596f;

    public C13931xm1(float f, float f2, float f3, float f4) {
        super(1);
        this.f60593c = f;
        this.f60594d = f2;
        this.f60595e = f3;
        this.f60596f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13931xm1)) {
            return false;
        }
        C13931xm1 c13931xm1 = (C13931xm1) obj;
        return Float.compare(this.f60593c, c13931xm1.f60593c) == 0 && Float.compare(this.f60594d, c13931xm1.f60594d) == 0 && Float.compare(this.f60595e, c13931xm1.f60595e) == 0 && Float.compare(this.f60596f, c13931xm1.f60596f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f60596f) + AbstractC8432xM.m35716b(this.f60595e, AbstractC8432xM.m35716b(this.f60594d, Float.hashCode(this.f60593c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuadTo(x1=");
        sb.append(this.f60593c);
        sb.append(", y1=");
        sb.append(this.f60594d);
        sb.append(", x2=");
        sb.append(this.f60595e);
        sb.append(", y2=");
        return AbstractC0804Lz.m4596m(sb, this.f60596f, ')');
    }
}
