package p000;

/* renamed from: fi2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10983fi2 implements Comparable {

    /* renamed from: a */
    public final int f45133a;

    public /* synthetic */ C10983fi2(int i) {
        this.f45133a = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC10379bz0.m10869u(this.f45133a ^ Integer.MIN_VALUE, ((C10983fi2) obj).f45133a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10983fi2) {
            return this.f45133a == ((C10983fi2) obj).f45133a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f45133a);
    }

    public final String toString() {
        return String.valueOf(this.f45133a & 4294967295L);
    }
}
