package p000;

/* renamed from: fT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10944fT1 {

    /* renamed from: a */
    public final SJ1 f44989a;

    /* renamed from: b */
    public final SJ1 f44990b;

    /* renamed from: c */
    public final SJ1 f44991c;

    /* renamed from: d */
    public final SJ1 f44992d;

    /* renamed from: e */
    public final SJ1 f44993e;

    public C10944fT1() {
        SJ1 sj1 = JS1.f7166a;
        SJ1 sj12 = JS1.f7167b;
        SJ1 sj13 = JS1.f7168c;
        SJ1 sj14 = JS1.f7169d;
        SJ1 sj15 = JS1.f7170e;
        this.f44989a = sj1;
        this.f44990b = sj12;
        this.f44991c = sj13;
        this.f44992d = sj14;
        this.f44993e = sj15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10944fT1)) {
            return false;
        }
        C10944fT1 c10944fT1 = (C10944fT1) obj;
        return AbstractC10379bz0.m10859k(this.f44989a, c10944fT1.f44989a) && AbstractC10379bz0.m10859k(this.f44990b, c10944fT1.f44990b) && AbstractC10379bz0.m10859k(this.f44991c, c10944fT1.f44991c) && AbstractC10379bz0.m10859k(this.f44992d, c10944fT1.f44992d) && AbstractC10379bz0.m10859k(this.f44993e, c10944fT1.f44993e);
    }

    public final int hashCode() {
        return this.f44993e.hashCode() + ((this.f44992d.hashCode() + ((this.f44991c.hashCode() + ((this.f44990b.hashCode() + (this.f44989a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f44989a + ", small=" + this.f44990b + ", medium=" + this.f44991c + ", large=" + this.f44992d + ", extraLarge=" + this.f44993e + ')';
    }
}
