package p000;

/* renamed from: vp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8328vp {

    /* renamed from: a */
    public C0402G9 f59350a = null;

    /* renamed from: b */
    public C6413d8 f59351b = null;

    /* renamed from: c */
    public C8333vu f59352c = null;

    /* renamed from: d */
    public C6768ia f59353d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8328vp)) {
            return false;
        }
        C8328vp c8328vp = (C8328vp) obj;
        return AbstractC10379bz0.m10859k(this.f59350a, c8328vp.f59350a) && AbstractC10379bz0.m10859k(this.f59351b, c8328vp.f59351b) && AbstractC10379bz0.m10859k(this.f59352c, c8328vp.f59352c) && AbstractC10379bz0.m10859k(this.f59353d, c8328vp.f59353d);
    }

    public final int hashCode() {
        C0402G9 c0402g9 = this.f59350a;
        int hashCode = (c0402g9 == null ? 0 : c0402g9.hashCode()) * 31;
        C6413d8 c6413d8 = this.f59351b;
        int hashCode2 = (hashCode + (c6413d8 == null ? 0 : c6413d8.hashCode())) * 31;
        C8333vu c8333vu = this.f59352c;
        int hashCode3 = (hashCode2 + (c8333vu == null ? 0 : c8333vu.hashCode())) * 31;
        C6768ia c6768ia = this.f59353d;
        return hashCode3 + (c6768ia != null ? c6768ia.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f59350a + ", canvas=" + this.f59351b + ", canvasDrawScope=" + this.f59352c + ", borderPath=" + this.f59353d + ')';
    }
}
