package p000;

/* renamed from: kq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7560kq implements InterfaceC7495jq {

    /* renamed from: a */
    public final InterfaceC2015cR f51177a;

    /* renamed from: b */
    public final long f51178b;

    public C7560kq(Z12 z12, long j) {
        this.f51177a = z12;
        this.f51178b = j;
    }

    /* renamed from: a */
    public final float m32063a() {
        long j = this.f51178b;
        if (!C7945qE.m33508c(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f51177a.mo1651X(C7945qE.m33512g(j));
    }

    /* renamed from: b */
    public final float m32064b() {
        long j = this.f51178b;
        if (!C7945qE.m33509d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f51177a.mo1651X(C7945qE.m33513h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7560kq)) {
            return false;
        }
        C7560kq c7560kq = (C7560kq) obj;
        return AbstractC10379bz0.m10859k(this.f51177a, c7560kq.f51177a) && C7945qE.m33507b(this.f51178b, c7560kq.f51178b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f51178b) + (this.f51177a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f51177a + ", constraints=" + ((Object) C7945qE.m33516k(this.f51178b)) + ')';
    }
}
