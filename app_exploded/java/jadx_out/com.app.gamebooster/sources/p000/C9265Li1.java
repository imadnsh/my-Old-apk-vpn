package p000;

/* renamed from: Li1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9265Li1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final int f8831a;

    public C9265Li1(int i) {
        this.f8831a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9265Li1) && this.f8831a == ((C9265Li1) obj).f8831a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8831a);
    }

    public final String toString() {
        return GD0.m2526h(this.f8831a, "SetOpacityPercent(value=", ")");
    }
}
