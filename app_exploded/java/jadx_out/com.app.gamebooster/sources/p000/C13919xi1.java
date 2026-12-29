package p000;

/* renamed from: xi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13919xi1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final boolean f60547a;

    public C13919xi1(boolean z) {
        this.f60547a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13919xi1) && this.f60547a == ((C13919xi1) obj).f60547a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f60547a);
    }

    public final String toString() {
        return "AutoRetractTick(autoHideEnabled=" + this.f60547a + ")";
    }
}
