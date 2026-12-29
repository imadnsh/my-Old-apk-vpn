package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W51 implements X51 {

    /* renamed from: a */
    public final Throwable f16696a;

    public W51(Throwable th) {
        this.f16696a = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W51)) {
            return false;
        }
        W51 w51 = (W51) obj;
        w51.getClass();
        return this.f16696a.equals(w51.f16696a);
    }

    public final int hashCode() {
        return this.f16696a.hashCode() - 1408021244;
    }

    public final String toString() {
        return "InitFailed(mode=async, error=" + this.f16696a + ")";
    }
}
