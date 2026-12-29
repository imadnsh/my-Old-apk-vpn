package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F82 {

    /* renamed from: c */
    public static final F82 f4046c = new F82(AbstractC14007yB2.m36001E(0), AbstractC14007yB2.m36001E(0));

    /* renamed from: a */
    public final long f4047a;

    /* renamed from: b */
    public final long f4048b;

    public F82(long j, long j2) {
        this.f4047a = j;
        this.f4048b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F82)) {
            return false;
        }
        F82 f82 = (F82) obj;
        return M92.m4647a(this.f4047a, f82.f4047a) && M92.m4647a(this.f4048b, f82.f4048b);
    }

    public final int hashCode() {
        N92[] n92Arr = M92.f9202b;
        return Long.hashCode(this.f4048b) + (Long.hashCode(this.f4047a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) M92.m4651e(this.f4047a)) + ", restLine=" + ((Object) M92.m4651e(this.f4048b)) + ')';
    }
}
