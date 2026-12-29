package p000;

/* renamed from: nv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12326nv2 {

    /* renamed from: a */
    public String f53632a;

    /* renamed from: b */
    public Vu2 f53633b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12326nv2)) {
            return false;
        }
        C12326nv2 c12326nv2 = (C12326nv2) obj;
        return AbstractC10379bz0.m10859k(this.f53632a, c12326nv2.f53632a) && this.f53633b == c12326nv2.f53633b;
    }

    public final int hashCode() {
        return this.f53633b.hashCode() + (this.f53632a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f53632a + ", state=" + this.f53633b + ')';
    }
}
