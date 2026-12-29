package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F12 extends AbstractC0626JW {

    /* renamed from: a */
    public final float f3919a;

    /* renamed from: b */
    public final float f3920b;

    /* renamed from: c */
    public final int f3921c;

    /* renamed from: d */
    public final int f3922d;

    public F12(float f, float f2, int i, int i2, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        this.f3919a = f;
        this.f3920b = f2;
        this.f3921c = i;
        this.f3922d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F12)) {
            return false;
        }
        F12 f12 = (F12) obj;
        if (this.f3919a != f12.f3919a || this.f3920b != f12.f3920b || this.f3921c != f12.f3921c || this.f3922d != f12.f3922d) {
            return false;
        }
        f12.getClass();
        return true;
    }

    public final int hashCode() {
        return GD0.m2519a(this.f3922d, GD0.m2519a(this.f3921c, AbstractC8432xM.m35716b(this.f3920b, Float.hashCode(this.f3919a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f3919a);
        sb.append(", miter=");
        sb.append(this.f3920b);
        sb.append(", cap=");
        String str = "Unknown";
        int i = this.f3921c;
        sb.append((Object) (i == 0 ? "Butt" : i == 1 ? "Round" : i == 2 ? "Square" : "Unknown"));
        sb.append(", join=");
        int i2 = this.f3922d;
        if (i2 == 0) {
            str = "Miter";
        } else if (i2 == 1) {
            str = "Round";
        } else if (i2 == 2) {
            str = "Bevel";
        }
        sb.append((Object) str);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
