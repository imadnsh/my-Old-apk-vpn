package p000;

/* renamed from: Pi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9481Pi1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final int f11804a;

    public C9481Pi1(int i) {
        this.f11804a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9481Pi1) && this.f11804a == ((C9481Pi1) obj).f11804a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11804a);
    }

    public final String toString() {
        return GD0.m2526h(this.f11804a, "SetSizePercent(value=", ")");
    }
}
