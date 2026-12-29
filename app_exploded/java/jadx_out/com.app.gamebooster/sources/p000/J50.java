package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J50 {

    /* renamed from: a */
    public final float f6834a;

    /* renamed from: b */
    public final InterfaceC10896f80 f6835b;

    public J50(float f, InterfaceC10896f80 interfaceC10896f80) {
        this.f6834a = f;
        this.f6835b = interfaceC10896f80;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J50)) {
            return false;
        }
        J50 j50 = (J50) obj;
        return Float.compare(this.f6834a, j50.f6834a) == 0 && AbstractC10379bz0.m10859k(this.f6835b, j50.f6835b);
    }

    public final int hashCode() {
        return this.f6835b.hashCode() + (Float.hashCode(this.f6834a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.f6834a + ", animationSpec=" + this.f6835b + ')';
    }
}
