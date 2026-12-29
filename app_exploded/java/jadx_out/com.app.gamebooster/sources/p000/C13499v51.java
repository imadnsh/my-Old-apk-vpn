package p000;

/* renamed from: v51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13499v51 implements InterfaceC13825x51 {

    /* renamed from: a */
    public final Throwable f58837a;

    public C13499v51(Throwable th) {
        this.f58837a = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13499v51) && AbstractC10379bz0.m10859k(this.f58837a, ((C13499v51) obj).f58837a);
    }

    public final int hashCode() {
        return this.f58837a.hashCode();
    }

    public final String toString() {
        return "Failed(error=" + this.f58837a + ")";
    }
}
