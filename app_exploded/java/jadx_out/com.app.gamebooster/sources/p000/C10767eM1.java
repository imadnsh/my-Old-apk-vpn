package p000;

/* renamed from: eM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10767eM1 {

    /* renamed from: a */
    public final C10930fM1 f44038a;

    public C10767eM1(C10930fM1 c10930fM1) {
        this.f44038a = c10930fM1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10767eM1) && AbstractC10379bz0.m10859k(this.f44038a, ((C10767eM1) obj).f44038a);
    }

    public final int hashCode() {
        return this.f44038a.hashCode();
    }

    public final String toString() {
        return "Valid(request=" + this.f44038a + ")";
    }
}
