package p000;

/* renamed from: Oi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9427Oi1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final int f11067a;

    /* renamed from: b */
    public final int f11068b;

    public C9427Oi1(int i, int i2) {
        this.f11067a = i;
        this.f11068b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9427Oi1)) {
            return false;
        }
        C9427Oi1 c9427Oi1 = (C9427Oi1) obj;
        return this.f11067a == c9427Oi1.f11067a && this.f11068b == c9427Oi1.f11068b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11068b) + (Integer.hashCode(this.f11067a) * 31);
    }

    public final String toString() {
        return GD0.m2525g(this.f11067a, "SetPosition(x=", this.f11068b, ", y=", ")");
    }
}
