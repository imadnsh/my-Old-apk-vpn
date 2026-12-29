package p000;

/* renamed from: Zr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10038Zr0 {

    /* renamed from: g */
    public static final C10038Zr0 f19642g = new C10038Zr0(false, 0, true, 1, 1, JQ0.f7131c);

    /* renamed from: a */
    public final boolean f19643a;

    /* renamed from: b */
    public final int f19644b;

    /* renamed from: c */
    public final boolean f19645c;

    /* renamed from: d */
    public final int f19646d;

    /* renamed from: e */
    public final int f19647e;

    /* renamed from: f */
    public final JQ0 f19648f;

    public C10038Zr0(boolean z, int i, boolean z2, int i2, int i3, JQ0 jq0) {
        this.f19643a = z;
        this.f19644b = i;
        this.f19645c = z2;
        this.f19646d = i2;
        this.f19647e = i3;
        this.f19648f = jq0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10038Zr0)) {
            return false;
        }
        C10038Zr0 c10038Zr0 = (C10038Zr0) obj;
        if (this.f19643a != c10038Zr0.f19643a || this.f19644b != c10038Zr0.f19644b || this.f19645c != c10038Zr0.f19645c || this.f19646d != c10038Zr0.f19646d || this.f19647e != c10038Zr0.f19647e) {
            return false;
        }
        c10038Zr0.getClass();
        return AbstractC10379bz0.m10859k(this.f19648f, c10038Zr0.f19648f);
    }

    public final int hashCode() {
        return this.f19648f.f7132a.hashCode() + GD0.m2519a(this.f19647e, GD0.m2519a(this.f19646d, AbstractC13186t92.m34587e(GD0.m2519a(this.f19644b, Boolean.hashCode(this.f19643a) * 31, 31), 31, this.f19645c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f19643a + ", capitalization=" + ((Object) C12221nG0.m32664a(this.f19644b)) + ", autoCorrect=" + this.f19645c + ", keyboardType=" + ((Object) JG0.m3779a(this.f19646d)) + ", imeAction=" + ((Object) C9984Yr0.m8702a(this.f19647e)) + ", platformImeOptions=null, hintLocales=" + this.f19648f + ')';
    }
}
