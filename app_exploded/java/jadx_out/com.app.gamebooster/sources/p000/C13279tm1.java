package p000;

/* renamed from: tm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13279tm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f57990c;

    /* renamed from: d */
    public final float f57991d;

    /* renamed from: e */
    public final float f57992e;

    /* renamed from: f */
    public final float f57993f;

    /* renamed from: g */
    public final float f57994g;

    /* renamed from: h */
    public final float f57995h;

    public C13279tm1(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.f57990c = f;
        this.f57991d = f2;
        this.f57992e = f3;
        this.f57993f = f4;
        this.f57994g = f5;
        this.f57995h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13279tm1)) {
            return false;
        }
        C13279tm1 c13279tm1 = (C13279tm1) obj;
        return Float.compare(this.f57990c, c13279tm1.f57990c) == 0 && Float.compare(this.f57991d, c13279tm1.f57991d) == 0 && Float.compare(this.f57992e, c13279tm1.f57992e) == 0 && Float.compare(this.f57993f, c13279tm1.f57993f) == 0 && Float.compare(this.f57994g, c13279tm1.f57994g) == 0 && Float.compare(this.f57995h, c13279tm1.f57995h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f57995h) + AbstractC8432xM.m35716b(this.f57994g, AbstractC8432xM.m35716b(this.f57993f, AbstractC8432xM.m35716b(this.f57992e, AbstractC8432xM.m35716b(this.f57991d, Float.hashCode(this.f57990c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.f57990c);
        sb.append(", y1=");
        sb.append(this.f57991d);
        sb.append(", x2=");
        sb.append(this.f57992e);
        sb.append(", y2=");
        sb.append(this.f57993f);
        sb.append(", x3=");
        sb.append(this.f57994g);
        sb.append(", y3=");
        return AbstractC0804Lz.m4596m(sb, this.f57995h, ')');
    }
}
