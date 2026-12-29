package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AV1 {

    /* renamed from: a */
    public final int f246a;

    /* renamed from: b */
    public final int f247b;

    public AV1(int i, int i2) {
        this.f246a = i;
        this.f247b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AV1)) {
            return false;
        }
        AV1 av1 = (AV1) obj;
        return this.f246a == av1.f246a && this.f247b == av1.f247b;
    }

    public final int hashCode() {
        return AbstractC0804Lz.m4582A(this.f247b) + (AbstractC0804Lz.m4582A(this.f246a) * 31);
    }

    public final String toString() {
        return "SizeSelector(width=" + GD0.m2542x(this.f246a) + ", height=" + GD0.m2542x(this.f247b) + ')';
    }
}
