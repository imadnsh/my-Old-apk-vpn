package p000;

/* renamed from: MK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0827MK {

    /* renamed from: a */
    public final String f9285a;

    /* renamed from: b */
    public final char f9286b;

    /* renamed from: c */
    public final String f9287c;

    public C0827MK(String str, char c) {
        this.f9285a = str;
        this.f9286b = c;
        this.f9287c = E12.m1732s0(str, String.valueOf(c), "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0827MK)) {
            return false;
        }
        C0827MK c0827mk = (C0827MK) obj;
        return AbstractC10379bz0.m10859k(this.f9285a, c0827mk.f9285a) && this.f9286b == c0827mk.f9286b;
    }

    public final int hashCode() {
        return Character.hashCode(this.f9286b) + (this.f9285a.hashCode() * 31);
    }

    public final String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.f9285a + ", delimiter=" + this.f9286b + ')';
    }
}
