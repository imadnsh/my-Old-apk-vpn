package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class E92 {

    /* renamed from: a */
    public final InterfaceC0591Iz f3165a;

    /* renamed from: b */
    public final M92 f3166b;

    /* renamed from: c */
    public final C12267nc0 f3167c;

    /* renamed from: d */
    public final I62 f3168d;

    public E92(InterfaceC0591Iz interfaceC0591Iz, M92 m92, C12267nc0 c12267nc0, I62 i62, int i) {
        m92 = (i & 2) != 0 ? null : m92;
        c12267nc0 = (i & 4) != 0 ? null : c12267nc0;
        i62 = (i & 16) != 0 ? null : i62;
        this.f3165a = interfaceC0591Iz;
        this.f3166b = m92;
        this.f3167c = c12267nc0;
        this.f3168d = i62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E92)) {
            return false;
        }
        E92 e92 = (E92) obj;
        if (!AbstractC10379bz0.m10859k(this.f3165a, e92.f3165a) || !AbstractC10379bz0.m10859k(this.f3166b, e92.f3166b) || !AbstractC10379bz0.m10859k(this.f3167c, e92.f3167c)) {
            return false;
        }
        e92.getClass();
        e92.getClass();
        if (!AbstractC10379bz0.m10859k(this.f3168d, e92.f3168d)) {
            return false;
        }
        e92.getClass();
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f3165a.hashCode() * 31;
        M92 m92 = this.f3166b;
        int hashCode2 = (hashCode + (m92 != null ? Long.hashCode(m92.f9204a) : 0)) * 31;
        C12267nc0 c12267nc0 = this.f3167c;
        int hashCode3 = (hashCode2 + (c12267nc0 != null ? Integer.hashCode(c12267nc0.f53345a) : 0)) * 29791;
        I62 i62 = this.f3168d;
        return (hashCode3 + (i62 != null ? Integer.hashCode(i62.f6196a) : 0)) * 31;
    }

    public final String toString() {
        return "TextStyle(color=" + this.f3165a + ", fontSize=" + this.f3166b + ", fontWeight=" + this.f3167c + ", fontStyle=null, textDecoration=null, textAlign=" + this.f3168d + ", fontFamily=null)";
    }
}
