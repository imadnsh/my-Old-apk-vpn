package p000;

/* renamed from: Am1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8679Am1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f502c;

    /* renamed from: d */
    public final float f503d;

    /* renamed from: e */
    public final float f504e;

    /* renamed from: f */
    public final boolean f505f;

    /* renamed from: g */
    public final boolean f506g;

    /* renamed from: h */
    public final float f507h;

    /* renamed from: i */
    public final float f508i;

    public C8679Am1(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.f502c = f;
        this.f503d = f2;
        this.f504e = f3;
        this.f505f = z;
        this.f506g = z2;
        this.f507h = f4;
        this.f508i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8679Am1)) {
            return false;
        }
        C8679Am1 c8679Am1 = (C8679Am1) obj;
        return Float.compare(this.f502c, c8679Am1.f502c) == 0 && Float.compare(this.f503d, c8679Am1.f503d) == 0 && Float.compare(this.f504e, c8679Am1.f504e) == 0 && this.f505f == c8679Am1.f505f && this.f506g == c8679Am1.f506g && Float.compare(this.f507h, c8679Am1.f507h) == 0 && Float.compare(this.f508i, c8679Am1.f508i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f508i) + AbstractC8432xM.m35716b(this.f507h, AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC8432xM.m35716b(this.f504e, AbstractC8432xM.m35716b(this.f503d, Float.hashCode(this.f502c) * 31, 31), 31), 31, this.f505f), 31, this.f506g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.f502c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f503d);
        sb.append(", theta=");
        sb.append(this.f504e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f505f);
        sb.append(", isPositiveArc=");
        sb.append(this.f506g);
        sb.append(", arcStartDx=");
        sb.append(this.f507h);
        sb.append(", arcStartDy=");
        return AbstractC0804Lz.m4596m(sb, this.f508i, ')');
    }
}
