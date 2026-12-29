package p000;

/* renamed from: Fi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8941Fi1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final boolean f4490a;

    public C8941Fi1(boolean z) {
        this.f4490a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8941Fi1) && this.f4490a == ((C8941Fi1) obj).f4490a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4490a);
    }

    public final String toString() {
        return "SetAutoHideEnabled(value=" + this.f4490a + ")";
    }
}
