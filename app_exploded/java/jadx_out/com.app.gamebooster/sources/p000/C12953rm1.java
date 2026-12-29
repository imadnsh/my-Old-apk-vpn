package p000;

/* renamed from: rm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12953rm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f56445c;

    /* renamed from: d */
    public final float f56446d;

    /* renamed from: e */
    public final float f56447e;

    /* renamed from: f */
    public final boolean f56448f;

    /* renamed from: g */
    public final boolean f56449g;

    /* renamed from: h */
    public final float f56450h;

    /* renamed from: i */
    public final float f56451i;

    public C12953rm1(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.f56445c = f;
        this.f56446d = f2;
        this.f56447e = f3;
        this.f56448f = z;
        this.f56449g = z2;
        this.f56450h = f4;
        this.f56451i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12953rm1)) {
            return false;
        }
        C12953rm1 c12953rm1 = (C12953rm1) obj;
        return Float.compare(this.f56445c, c12953rm1.f56445c) == 0 && Float.compare(this.f56446d, c12953rm1.f56446d) == 0 && Float.compare(this.f56447e, c12953rm1.f56447e) == 0 && this.f56448f == c12953rm1.f56448f && this.f56449g == c12953rm1.f56449g && Float.compare(this.f56450h, c12953rm1.f56450h) == 0 && Float.compare(this.f56451i, c12953rm1.f56451i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f56451i) + AbstractC8432xM.m35716b(this.f56450h, AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC8432xM.m35716b(this.f56447e, AbstractC8432xM.m35716b(this.f56446d, Float.hashCode(this.f56445c) * 31, 31), 31), 31, this.f56448f), 31, this.f56449g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.f56445c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f56446d);
        sb.append(", theta=");
        sb.append(this.f56447e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f56448f);
        sb.append(", isPositiveArc=");
        sb.append(this.f56449g);
        sb.append(", arcStartX=");
        sb.append(this.f56450h);
        sb.append(", arcStartY=");
        return AbstractC0804Lz.m4596m(sb, this.f56451i, ')');
    }
}
