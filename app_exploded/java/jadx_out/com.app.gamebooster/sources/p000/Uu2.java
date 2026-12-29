package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Uu2 {

    /* renamed from: a */
    public final long f15856a;

    /* renamed from: b */
    public final long f15857b;

    public Uu2(long j, long j2) {
        this.f15856a = j;
        this.f15857b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Uu2.class.equals(obj.getClass())) {
            Uu2 uu2 = (Uu2) obj;
            if (uu2.f15856a == this.f15856a && uu2.f15857b == this.f15857b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f15857b) + (Long.hashCode(this.f15856a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PeriodicityInfo{repeatIntervalMillis=");
        sb.append(this.f15856a);
        sb.append(", flexIntervalMillis=");
        return AbstractC8432xM.m35721g(sb, this.f15857b, '}');
    }
}
