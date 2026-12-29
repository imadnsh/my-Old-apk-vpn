package p000;

/* renamed from: rm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12954rm2 {

    /* renamed from: a */
    public final AbstractC7902pd f56452a;

    /* renamed from: b */
    public final InterfaceC0905NY f56453b;

    public C12954rm2(AbstractC7902pd abstractC7902pd, InterfaceC0905NY interfaceC0905NY) {
        this.f56452a = abstractC7902pd;
        this.f56453b = interfaceC0905NY;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12954rm2)) {
            return false;
        }
        C12954rm2 c12954rm2 = (C12954rm2) obj;
        return AbstractC10379bz0.m10859k(this.f56452a, c12954rm2.f56452a) && AbstractC10379bz0.m10859k(this.f56453b, c12954rm2.f56453b);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((this.f56453b.hashCode() + (this.f56452a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f56452a + ", easing=" + this.f56453b + ", arcMode=ArcMode(value=0))";
    }
}
