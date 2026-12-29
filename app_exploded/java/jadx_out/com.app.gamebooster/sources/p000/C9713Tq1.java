package p000;

/* renamed from: Tq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9713Tq1 {

    /* renamed from: a */
    public final String f15015a;

    /* renamed from: b */
    public final Long f15016b;

    public C9713Tq1(String str, Long l) {
        this.f15015a = str;
        this.f15016b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9713Tq1)) {
            return false;
        }
        C9713Tq1 c9713Tq1 = (C9713Tq1) obj;
        return AbstractC10379bz0.m10859k(this.f15015a, c9713Tq1.f15015a) && AbstractC10379bz0.m10859k(this.f15016b, c9713Tq1.f15016b);
    }

    public final int hashCode() {
        int hashCode = this.f15015a.hashCode() * 31;
        Long l = this.f15016b;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.f15015a + ", value=" + this.f15016b + ')';
    }
}
