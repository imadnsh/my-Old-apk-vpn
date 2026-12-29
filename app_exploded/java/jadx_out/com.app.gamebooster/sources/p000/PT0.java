package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PT0 extends NT0 {

    /* renamed from: d */
    public static final PT0 f11592d = new PT0(1, 0);

    public PT0(long j, long j2) {
        super(j, j2, 1L);
    }

    @Override // p000.NT0
    public final boolean equals(Object obj) {
        if (!(obj instanceof PT0)) {
            return false;
        }
        if (isEmpty() && ((PT0) obj).isEmpty()) {
            return true;
        }
        PT0 pt0 = (PT0) obj;
        return this.f10145a == pt0.f10145a && this.f10146b == pt0.f10146b;
    }

    @Override // p000.NT0
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.f10145a;
        long j2 = 31 * (j ^ (j >>> 32));
        long j3 = this.f10146b;
        return (int) (j2 + (j3 ^ (j3 >>> 32)));
    }

    @Override // p000.NT0
    public final boolean isEmpty() {
        return this.f10145a > this.f10146b;
    }

    @Override // p000.NT0
    public final String toString() {
        return this.f10145a + ".." + this.f10146b;
    }
}
