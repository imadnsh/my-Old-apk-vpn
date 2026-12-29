package p000;

import java.net.InetAddress;

/* renamed from: Ip0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9116Ip0 extends AbstractC9170Jp0 {

    /* renamed from: a */
    public final InetAddress f6616a;

    public C9116Ip0(InetAddress inetAddress) {
        this.f6616a = inetAddress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9116Ip0) && AbstractC10379bz0.m10859k(this.f6616a, ((C9116Ip0) obj).f6616a);
    }

    public final int hashCode() {
        return this.f6616a.hashCode();
    }

    public final String toString() {
        return "Success(inetAddress=" + this.f6616a + ')';
    }
}
