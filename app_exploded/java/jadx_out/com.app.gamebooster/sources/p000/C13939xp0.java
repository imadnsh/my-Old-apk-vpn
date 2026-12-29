package p000;

/* renamed from: xp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13939xp0 extends AbstractC8684Ap0 {

    /* renamed from: g */
    public final String f60644g;

    /* renamed from: h */
    public final InterfaceC13776wp0 f60645h;

    public C13939xp0(String str, InterfaceC13776wp0 interfaceC13776wp0) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f60644g = str;
        this.f60645h = interfaceC13776wp0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13939xp0)) {
            return false;
        }
        C13939xp0 c13939xp0 = (C13939xp0) obj;
        return AbstractC10379bz0.m10859k(this.f60644g, c13939xp0.f60644g) && AbstractC10379bz0.m10859k(this.f60645h, c13939xp0.f60645h);
    }

    public final int hashCode() {
        return this.f60645h.hashCode() + (this.f60644g.hashCode() * 31);
    }

    @Override // p000.AbstractC8684Ap0
    /* renamed from: t0 */
    public final String mo321t0() {
        return this.f60644g;
    }

    public final String toString() {
        return "Error(message=" + this.f60644g + ", error=" + this.f60645h + ')';
    }
}
