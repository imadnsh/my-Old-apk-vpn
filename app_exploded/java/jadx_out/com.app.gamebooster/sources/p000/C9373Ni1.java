package p000;

/* renamed from: Ni1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9373Ni1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final EnumC9766Uq0 f10394a;

    public C9373Ni1(EnumC9766Uq0 enumC9766Uq0) {
        this.f10394a = enumC9766Uq0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9373Ni1) && this.f10394a == ((C9373Ni1) obj).f10394a;
    }

    public final int hashCode() {
        return this.f10394a.hashCode();
    }

    public final String toString() {
        return "SetOverlayState(value=" + this.f10394a + ")";
    }
}
