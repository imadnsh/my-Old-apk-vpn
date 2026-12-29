package p000;

/* renamed from: Bm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8733Bm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f1285c;

    /* renamed from: d */
    public final float f1286d;

    /* renamed from: e */
    public final float f1287e;

    /* renamed from: f */
    public final float f1288f;

    /* renamed from: g */
    public final float f1289g;

    /* renamed from: h */
    public final float f1290h;

    public C8733Bm1(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.f1285c = f;
        this.f1286d = f2;
        this.f1287e = f3;
        this.f1288f = f4;
        this.f1289g = f5;
        this.f1290h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8733Bm1)) {
            return false;
        }
        C8733Bm1 c8733Bm1 = (C8733Bm1) obj;
        return Float.compare(this.f1285c, c8733Bm1.f1285c) == 0 && Float.compare(this.f1286d, c8733Bm1.f1286d) == 0 && Float.compare(this.f1287e, c8733Bm1.f1287e) == 0 && Float.compare(this.f1288f, c8733Bm1.f1288f) == 0 && Float.compare(this.f1289g, c8733Bm1.f1289g) == 0 && Float.compare(this.f1290h, c8733Bm1.f1290h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1290h) + AbstractC8432xM.m35716b(this.f1289g, AbstractC8432xM.m35716b(this.f1288f, AbstractC8432xM.m35716b(this.f1287e, AbstractC8432xM.m35716b(this.f1286d, Float.hashCode(this.f1285c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.f1285c);
        sb.append(", dy1=");
        sb.append(this.f1286d);
        sb.append(", dx2=");
        sb.append(this.f1287e);
        sb.append(", dy2=");
        sb.append(this.f1288f);
        sb.append(", dx3=");
        sb.append(this.f1289g);
        sb.append(", dy3=");
        return AbstractC0804Lz.m4596m(sb, this.f1290h, ')');
    }
}
