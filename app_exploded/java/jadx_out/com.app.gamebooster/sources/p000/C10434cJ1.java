package p000;

/* renamed from: cJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10434cJ1 {

    /* renamed from: a */
    public final float f22378a;

    /* renamed from: b */
    public final float f22379b;

    /* renamed from: c */
    public final float f22380c;

    /* renamed from: d */
    public final float f22381d;

    public C10434cJ1(float f, float f2, float f3, float f4) {
        this.f22378a = f;
        this.f22379b = f2;
        this.f22380c = f3;
        this.f22381d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10434cJ1)) {
            return false;
        }
        C10434cJ1 c10434cJ1 = (C10434cJ1) obj;
        return this.f22378a == c10434cJ1.f22378a && this.f22379b == c10434cJ1.f22379b && this.f22380c == c10434cJ1.f22380c && this.f22381d == c10434cJ1.f22381d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f22381d) + AbstractC8432xM.m35716b(this.f22380c, AbstractC8432xM.m35716b(this.f22379b, Float.hashCode(this.f22378a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.f22378a);
        sb.append(", focusedAlpha=");
        sb.append(this.f22379b);
        sb.append(", hoveredAlpha=");
        sb.append(this.f22380c);
        sb.append(", pressedAlpha=");
        return AbstractC0804Lz.m4596m(sb, this.f22381d, ')');
    }
}
