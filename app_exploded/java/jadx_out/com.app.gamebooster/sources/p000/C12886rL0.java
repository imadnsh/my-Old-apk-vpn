package p000;

/* renamed from: rL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12886rL0 {

    /* renamed from: a */
    public final int f56078a;

    /* renamed from: b */
    public final int f56079b;

    public C12886rL0(int i, int i2) {
        this.f56078a = i;
        this.f56079b = i2;
        if (!(i >= 0)) {
            AbstractC13634vw0.m35244a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        AbstractC13634vw0.m35244a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12886rL0)) {
            return false;
        }
        C12886rL0 c12886rL0 = (C12886rL0) obj;
        return this.f56078a == c12886rL0.f56078a && this.f56079b == c12886rL0.f56079b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f56079b) + (Integer.hashCode(this.f56078a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.f56078a);
        sb.append(", end=");
        return AbstractC8323vk.m35204o(sb, this.f56079b, ')');
    }
}
