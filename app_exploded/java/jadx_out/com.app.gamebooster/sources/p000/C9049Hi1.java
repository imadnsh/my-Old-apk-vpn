package p000;

/* renamed from: Hi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9049Hi1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final boolean f5943a;

    public C9049Hi1(boolean z) {
        this.f5943a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9049Hi1) && this.f5943a == ((C9049Hi1) obj).f5943a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5943a);
    }

    public final String toString() {
        return "SetFloatingOverlayVisible(value=" + this.f5943a + ")";
    }
}
