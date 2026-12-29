package p000;

/* renamed from: IV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0561IV {

    /* renamed from: a */
    public final long f6426a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0561IV) {
            return this.f6426a == ((C0561IV) obj).f6426a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6426a);
    }

    public final String toString() {
        long j = this.f6426a;
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) C0432GV.m2637c(Float.intBitsToFloat((int) (j >> 32)))) + ", " + ((Object) C0432GV.m2637c(Float.intBitsToFloat((int) (j & 4294967295L)))) + ')';
    }
}
