package p000;

/* renamed from: ym1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14093ym1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f61412c;

    /* renamed from: d */
    public final float f61413d;

    /* renamed from: e */
    public final float f61414e;

    /* renamed from: f */
    public final float f61415f;

    public C14093ym1(float f, float f2, float f3, float f4) {
        super(2);
        this.f61412c = f;
        this.f61413d = f2;
        this.f61414e = f3;
        this.f61415f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14093ym1)) {
            return false;
        }
        C14093ym1 c14093ym1 = (C14093ym1) obj;
        return Float.compare(this.f61412c, c14093ym1.f61412c) == 0 && Float.compare(this.f61413d, c14093ym1.f61413d) == 0 && Float.compare(this.f61414e, c14093ym1.f61414e) == 0 && Float.compare(this.f61415f, c14093ym1.f61415f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f61415f) + AbstractC8432xM.m35716b(this.f61414e, AbstractC8432xM.m35716b(this.f61413d, Float.hashCode(this.f61412c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.f61412c);
        sb.append(", y1=");
        sb.append(this.f61413d);
        sb.append(", x2=");
        sb.append(this.f61414e);
        sb.append(", y2=");
        return AbstractC0804Lz.m4596m(sb, this.f61415f, ')');
    }
}
