package p000;

/* renamed from: n20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12182n20 implements InterfaceC12674q20 {

    /* renamed from: a */
    public final int f52885a;

    public C12182n20(int i) {
        this.f52885a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12182n20) && this.f52885a == ((C12182n20) obj).f52885a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f52885a);
    }

    public final String toString() {
        return GD0.m2526h(this.f52885a, "HttpError(statusCode=", ")");
    }
}
