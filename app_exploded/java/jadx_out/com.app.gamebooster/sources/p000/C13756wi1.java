package p000;

/* renamed from: wi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13756wi1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final int f59898a;

    /* renamed from: b */
    public final int f59899b;

    public C13756wi1(int i, int i2) {
        this.f59898a = i;
        this.f59899b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13756wi1)) {
            return false;
        }
        C13756wi1 c13756wi1 = (C13756wi1) obj;
        return this.f59898a == c13756wi1.f59898a && this.f59899b == c13756wi1.f59899b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f59899b) + (Integer.hashCode(this.f59898a) * 31);
    }

    public final String toString() {
        return GD0.m2525g(this.f59898a, "ApplyDrag(dx=", this.f59899b, ", dy=", ")");
    }
}
