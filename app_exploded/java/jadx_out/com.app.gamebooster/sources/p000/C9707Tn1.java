package p000;

/* renamed from: Tn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9707Tn1 {

    /* renamed from: a */
    public final C9653Sn1 f14985a;

    /* renamed from: b */
    public final C9653Sn1 f14986b;

    /* renamed from: c */
    public final C9653Sn1 f14987c;

    public C9707Tn1(C9653Sn1 c9653Sn1, C9653Sn1 c9653Sn12, C9653Sn1 c9653Sn13) {
        this.f14985a = c9653Sn1;
        this.f14986b = c9653Sn12;
        this.f14987c = c9653Sn13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9707Tn1)) {
            return false;
        }
        C9707Tn1 c9707Tn1 = (C9707Tn1) obj;
        return AbstractC10379bz0.m10859k(this.f14985a, c9707Tn1.f14985a) && AbstractC10379bz0.m10859k(this.f14986b, c9707Tn1.f14986b) && AbstractC10379bz0.m10859k(this.f14987c, c9707Tn1.f14987c);
    }

    public final int hashCode() {
        int hashCode = (this.f14986b.hashCode() + (this.f14985a.hashCode() * 31)) * 31;
        C9653Sn1 c9653Sn1 = this.f14987c;
        return hashCode + (c9653Sn1 == null ? 0 : c9653Sn1.hashCode());
    }

    public final String toString() {
        return "PingMetricsData(google=" + this.f14985a + ", cloudflare=" + this.f14986b + ", gateway=" + this.f14987c + ")";
    }
}
