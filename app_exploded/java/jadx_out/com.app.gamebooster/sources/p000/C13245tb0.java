package p000;

/* renamed from: tb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13245tb0 {

    /* renamed from: a */
    public final double f57826a;

    /* renamed from: b */
    public final double f57827b;

    /* renamed from: c */
    public final double f57828c;

    /* renamed from: d */
    public final double f57829d;

    /* renamed from: e */
    public final double f57830e;

    /* renamed from: f */
    public final double f57831f;

    /* renamed from: g */
    public final int f57832g;

    /* renamed from: h */
    public final int f57833h;

    public C13245tb0(double d, double d2, double d3, double d4, double d5, double d6, int i, int i2) {
        this.f57826a = d;
        this.f57827b = d2;
        this.f57828c = d3;
        this.f57829d = d4;
        this.f57830e = d5;
        this.f57831f = d6;
        this.f57832g = i;
        this.f57833h = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13245tb0)) {
            return false;
        }
        C13245tb0 c13245tb0 = (C13245tb0) obj;
        return Double.compare(this.f57826a, c13245tb0.f57826a) == 0 && Double.compare(this.f57827b, c13245tb0.f57827b) == 0 && Double.compare(this.f57828c, c13245tb0.f57828c) == 0 && Double.compare(this.f57829d, c13245tb0.f57829d) == 0 && Double.compare(this.f57830e, c13245tb0.f57830e) == 0 && Double.compare(this.f57831f, c13245tb0.f57831f) == 0 && this.f57832g == c13245tb0.f57832g && this.f57833h == c13245tb0.f57833h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57833h) + GD0.m2519a(this.f57832g, AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(Double.hashCode(this.f57826a) * 31, 31, this.f57827b), 31, this.f57828c), 31, this.f57829d), 31, this.f57830e), 31, this.f57831f), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FocusedInputLayoutChangedEventData(x=");
        sb.append(this.f57826a);
        sb.append(", y=");
        sb.append(this.f57827b);
        sb.append(", width=");
        sb.append(this.f57828c);
        sb.append(", height=");
        sb.append(this.f57829d);
        sb.append(", absoluteX=");
        sb.append(this.f57830e);
        sb.append(", absoluteY=");
        sb.append(this.f57831f);
        sb.append(", target=");
        sb.append(this.f57832g);
        return AbstractC9327Mm1.m4813t(sb, ", parentScrollViewTarget=", this.f57833h, ")");
    }
}
