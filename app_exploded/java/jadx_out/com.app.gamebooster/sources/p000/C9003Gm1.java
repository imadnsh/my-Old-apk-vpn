package p000;

/* renamed from: Gm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9003Gm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f5233c;

    /* renamed from: d */
    public final float f5234d;

    /* renamed from: e */
    public final float f5235e;

    /* renamed from: f */
    public final float f5236f;

    public C9003Gm1(float f, float f2, float f3, float f4) {
        super(2);
        this.f5233c = f;
        this.f5234d = f2;
        this.f5235e = f3;
        this.f5236f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9003Gm1)) {
            return false;
        }
        C9003Gm1 c9003Gm1 = (C9003Gm1) obj;
        return Float.compare(this.f5233c, c9003Gm1.f5233c) == 0 && Float.compare(this.f5234d, c9003Gm1.f5234d) == 0 && Float.compare(this.f5235e, c9003Gm1.f5235e) == 0 && Float.compare(this.f5236f, c9003Gm1.f5236f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5236f) + AbstractC8432xM.m35716b(this.f5235e, AbstractC8432xM.m35716b(this.f5234d, Float.hashCode(this.f5233c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.f5233c);
        sb.append(", dy1=");
        sb.append(this.f5234d);
        sb.append(", dx2=");
        sb.append(this.f5235e);
        sb.append(", dy2=");
        return AbstractC0804Lz.m4596m(sb, this.f5236f, ')');
    }
}
