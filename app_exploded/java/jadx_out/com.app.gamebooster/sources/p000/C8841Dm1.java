package p000;

/* renamed from: Dm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8841Dm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f2899c;

    /* renamed from: d */
    public final float f2900d;

    public C8841Dm1(float f, float f2) {
        super(3);
        this.f2899c = f;
        this.f2900d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8841Dm1)) {
            return false;
        }
        C8841Dm1 c8841Dm1 = (C8841Dm1) obj;
        return Float.compare(this.f2899c, c8841Dm1.f2899c) == 0 && Float.compare(this.f2900d, c8841Dm1.f2900d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2900d) + (Float.hashCode(this.f2899c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.f2899c);
        sb.append(", dy=");
        return AbstractC0804Lz.m4596m(sb, this.f2900d, ')');
    }
}
