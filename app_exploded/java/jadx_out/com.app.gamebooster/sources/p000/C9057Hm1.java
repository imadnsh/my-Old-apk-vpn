package p000;

/* renamed from: Hm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9057Hm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f5974c;

    /* renamed from: d */
    public final float f5975d;

    public C9057Hm1(float f, float f2) {
        super(1);
        this.f5974c = f;
        this.f5975d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9057Hm1)) {
            return false;
        }
        C9057Hm1 c9057Hm1 = (C9057Hm1) obj;
        return Float.compare(this.f5974c, c9057Hm1.f5974c) == 0 && Float.compare(this.f5975d, c9057Hm1.f5975d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5975d) + (Float.hashCode(this.f5974c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.f5974c);
        sb.append(", dy=");
        return AbstractC0804Lz.m4596m(sb, this.f5975d, ')');
    }
}
