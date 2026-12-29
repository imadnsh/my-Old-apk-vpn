package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DG0 {

    /* renamed from: a */
    public final int f2542a;

    /* renamed from: b */
    public final Boolean f2543b;

    /* renamed from: c */
    public final int f2544c;

    /* renamed from: d */
    public final int f2545d;

    public DG0(int i, int i2, int i3, int i4) {
        Boolean bool = Boolean.FALSE;
        i = (i4 & 1) != 0 ? -1 : i;
        bool = (i4 & 2) != 0 ? null : bool;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? -1 : i3;
        this.f2542a = i;
        this.f2543b = bool;
        this.f2544c = i2;
        this.f2545d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DG0)) {
            return false;
        }
        DG0 dg0 = (DG0) obj;
        return this.f2542a == dg0.f2542a && AbstractC10379bz0.m10859k(this.f2543b, dg0.f2543b) && this.f2544c == dg0.f2544c && this.f2545d == dg0.f2545d;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f2542a) * 31;
        Boolean bool = this.f2543b;
        return GD0.m2519a(this.f2545d, GD0.m2519a(this.f2544c, (hashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 29791);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) C12221nG0.m32664a(this.f2542a)) + ", autoCorrectEnabled=" + this.f2543b + ", keyboardType=" + ((Object) JG0.m3779a(this.f2544c)) + ", imeAction=" + ((Object) C9984Yr0.m8702a(this.f2545d)) + ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)";
    }
}
