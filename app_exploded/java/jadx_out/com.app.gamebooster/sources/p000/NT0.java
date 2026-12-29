package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NT0 implements Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final long f10145a;

    /* renamed from: b */
    public final long f10146b;

    /* renamed from: c */
    public final long f10147c;

    public NT0(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j3 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f10145a = j;
        if (j3 > 0) {
            if (j < j2) {
                long j4 = j2 % j3;
                long j5 = j % j3;
                long j6 = ((j4 < 0 ? j4 + j3 : j4) - (j5 < 0 ? j5 + j3 : j5)) % j3;
                j2 -= j6 < 0 ? j6 + j3 : j6;
            }
        } else {
            if (j3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (j > j2) {
                long j7 = -j3;
                long j8 = j % j7;
                long j9 = j2 % j7;
                long j10 = ((j8 < 0 ? j8 + j7 : j8) - (j9 < 0 ? j9 + j7 : j9)) % j7;
                j2 += j10 < 0 ? j10 + j7 : j10;
            }
        }
        this.f10146b = j2;
        this.f10147c = j3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NT0)) {
            return false;
        }
        if (isEmpty() && ((NT0) obj).isEmpty()) {
            return true;
        }
        NT0 nt0 = (NT0) obj;
        return this.f10145a == nt0.f10145a && this.f10146b == nt0.f10146b && this.f10147c == nt0.f10147c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = 31;
        long j2 = this.f10145a;
        long j3 = this.f10146b;
        long j4 = (((j2 ^ (j2 >>> 32)) * j) + (j3 ^ (j3 >>> 32))) * j;
        long j5 = this.f10147c;
        return (int) (j4 + (j5 ^ (j5 >>> 32)));
    }

    public boolean isEmpty() {
        long j = this.f10147c;
        long j2 = this.f10146b;
        long j3 = this.f10145a;
        return j > 0 ? j3 > j2 : j3 < j2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new OT0(this.f10145a, this.f10146b, this.f10147c);
    }

    public String toString() {
        StringBuilder sb;
        long j = this.f10147c;
        long j2 = this.f10146b;
        long j3 = this.f10145a;
        if (j > 0) {
            sb = new StringBuilder();
            sb.append(j3);
            sb.append("..");
            sb.append(j2);
            sb.append(" step ");
            sb.append(j);
        } else {
            sb = new StringBuilder();
            sb.append(j3);
            sb.append(" downTo ");
            sb.append(j2);
            sb.append(" step ");
            sb.append(-j);
        }
        return sb.toString();
    }
}
