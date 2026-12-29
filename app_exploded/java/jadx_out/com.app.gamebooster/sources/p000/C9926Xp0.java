package p000;

import java.net.Inet4Address;

/* renamed from: Xp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9926Xp0 extends AbstractC10189aq0 implements InterfaceC13776wp0 {

    /* renamed from: k */
    public final Inet4Address f18005k;

    public C9926Xp0(Inet4Address inet4Address) {
        this.f18005k = inet4Address;
        EnumC10352bq0 enumC10352bq0 = EnumC10352bq0.f22046b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9926Xp0) && AbstractC10379bz0.m10859k(this.f18005k, ((C9926Xp0) obj).f18005k);
    }

    public final int hashCode() {
        return this.f18005k.hashCode();
    }

    public final String toString() {
        return "Redirect(inetAddress=" + this.f18005k + ')';
    }
}
