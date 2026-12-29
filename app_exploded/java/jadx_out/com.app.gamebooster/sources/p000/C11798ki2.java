package p000;

/* renamed from: ki2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11798ki2 implements Comparable {

    /* renamed from: a */
    public final long f51079a;

    public /* synthetic */ C11798ki2(long j) {
        this.f51079a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC10379bz0.m10870v(this.f51079a ^ Long.MIN_VALUE, ((C11798ki2) obj).f51079a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11798ki2) {
            return this.f51079a == ((C11798ki2) obj).f51079a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f51079a);
    }

    public final String toString() {
        long j = this.f51079a;
        if (j >= 0) {
            AbstractC10379bz0.m10867s(10);
            String l = Long.toString(j, 10);
            AbstractC10379bz0.m10864p(l, "toString(...)");
            return l;
        }
        long j2 = 10;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        AbstractC10379bz0.m10867s(10);
        String l2 = Long.toString(j3, 10);
        AbstractC10379bz0.m10864p(l2, "toString(...)");
        AbstractC10379bz0.m10867s(10);
        String l3 = Long.toString(j4, 10);
        AbstractC10379bz0.m10864p(l3, "toString(...)");
        return l2.concat(l3);
    }
}
