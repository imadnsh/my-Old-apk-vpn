package p000;

/* renamed from: oW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12418oW0 {

    /* renamed from: a */
    public final String f54034a;

    /* renamed from: b */
    public final C8754Bx0 f54035b;

    public C12418oW0(String str, C8754Bx0 c8754Bx0) {
        this.f54034a = str;
        this.f54035b = c8754Bx0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12418oW0)) {
            return false;
        }
        C12418oW0 c12418oW0 = (C12418oW0) obj;
        return AbstractC10379bz0.m10859k(this.f54034a, c12418oW0.f54034a) && AbstractC10379bz0.m10859k(this.f54035b, c12418oW0.f54035b);
    }

    public final int hashCode() {
        return this.f54035b.hashCode() + (this.f54034a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f54034a + ", range=" + this.f54035b + ')';
    }
}
