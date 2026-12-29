package p000;

/* renamed from: tO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13218tO0 implements InterfaceC10800ec0 {

    /* renamed from: a */
    public final float f57683a;

    public C13218tO0(float f) {
        this.f57683a = f;
    }

    @Override // p000.InterfaceC10800ec0
    /* renamed from: a */
    public final float mo29162a(float f) {
        return f / this.f57683a;
    }

    @Override // p000.InterfaceC10800ec0
    /* renamed from: b */
    public final float mo29163b(float f) {
        return f * this.f57683a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13218tO0) && Float.compare(this.f57683a, ((C13218tO0) obj).f57683a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f57683a);
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f57683a, ')');
    }
}
