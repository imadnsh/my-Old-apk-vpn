package p000;

/* renamed from: el0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10827el0 {

    /* renamed from: a */
    public final double f44379a;

    /* renamed from: b */
    public final String f44380b;

    public C10827el0(double d, String str) {
        this.f44379a = d;
        this.f44380b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10827el0)) {
            return false;
        }
        C10827el0 c10827el0 = (C10827el0) obj;
        return Double.compare(this.f44379a, c10827el0.f44379a) == 0 && AbstractC10379bz0.m10859k(this.f44380b, c10827el0.f44380b);
    }

    public final int hashCode() {
        return this.f44380b.hashCode() + (Double.hashCode(this.f44379a) * 31);
    }

    public final String toString() {
        return "HostProbeResult(latency=" + this.f44379a + ", protocol=" + this.f44380b + ")";
    }
}
