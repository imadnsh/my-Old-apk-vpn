package p000;

/* renamed from: eJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10761eJ1 {

    /* renamed from: a */
    public final long f44014a = C8604zz.f62154g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10761eJ1) {
            return C8604zz.m36409c(this.f44014a, ((C10761eJ1) obj).f44014a);
        }
        return false;
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f44014a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) C8604zz.m36415i(this.f44014a)) + ", rippleAlpha=null)";
    }
}
