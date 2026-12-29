package p000;

/* renamed from: Fm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8949Fm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f4513c;

    /* renamed from: d */
    public final float f4514d;

    /* renamed from: e */
    public final float f4515e;

    /* renamed from: f */
    public final float f4516f;

    public C8949Fm1(float f, float f2, float f3, float f4) {
        super(1);
        this.f4513c = f;
        this.f4514d = f2;
        this.f4515e = f3;
        this.f4516f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8949Fm1)) {
            return false;
        }
        C8949Fm1 c8949Fm1 = (C8949Fm1) obj;
        return Float.compare(this.f4513c, c8949Fm1.f4513c) == 0 && Float.compare(this.f4514d, c8949Fm1.f4514d) == 0 && Float.compare(this.f4515e, c8949Fm1.f4515e) == 0 && Float.compare(this.f4516f, c8949Fm1.f4516f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4516f) + AbstractC8432xM.m35716b(this.f4515e, AbstractC8432xM.m35716b(this.f4514d, Float.hashCode(this.f4513c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.f4513c);
        sb.append(", dy1=");
        sb.append(this.f4514d);
        sb.append(", dx2=");
        sb.append(this.f4515e);
        sb.append(", dy2=");
        return AbstractC0804Lz.m4596m(sb, this.f4516f, ')');
    }
}
