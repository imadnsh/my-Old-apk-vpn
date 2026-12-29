package p000;

/* renamed from: Kv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9236Kv0 implements InterfaceC9290Lv0 {

    /* renamed from: a */
    public final int f8277a;

    public C9236Kv0(int i) {
        this.f8277a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9236Kv0) && this.f8277a == ((C9236Kv0) obj).f8277a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8277a);
    }

    public final String toString() {
        return GD0.m2526h(this.f8277a, "Completed(code=", ")");
    }
}
