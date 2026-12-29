package p000;

/* renamed from: Ch */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0178Ch {

    /* renamed from: a */
    public final Object f2141a;

    /* renamed from: b */
    public final Object f2142b;

    public C0178Ch(Object obj, Object obj2) {
        this.f2141a = obj;
        this.f2142b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0178Ch)) {
            return false;
        }
        C0178Ch c0178Ch = (C0178Ch) obj;
        return AbstractC10379bz0.m10859k(this.f2141a, c0178Ch.f2141a) && AbstractC10379bz0.m10859k(this.f2142b, c0178Ch.f2142b);
    }

    public final int hashCode() {
        Object obj = this.f2141a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f2142b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "ApproximationBounds(lower=" + this.f2141a + ", upper=" + this.f2142b + ')';
    }
}
