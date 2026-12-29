package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class HY1 {

    /* renamed from: a */
    public double f5847a;

    /* renamed from: b */
    public double f5848b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HY1)) {
            return false;
        }
        HY1 hy1 = (HY1) obj;
        return Double.compare(this.f5847a, hy1.f5847a) == 0 && Double.compare(this.f5848b, hy1.f5848b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f5848b) + (Double.hashCode(this.f5847a) * 31);
    }

    public final String toString() {
        return "PhysicsState(position=" + this.f5847a + ", velocity=" + this.f5848b + ")";
    }
}
