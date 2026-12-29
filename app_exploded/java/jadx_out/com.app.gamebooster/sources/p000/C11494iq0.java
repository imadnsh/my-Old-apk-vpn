package p000;

/* renamed from: iq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11494iq0 extends AbstractC12309nq0 implements InterfaceC13776wp0 {

    /* renamed from: g */
    public final int f49575g;

    public C11494iq0(int i) {
        this.f49575g = i;
        EnumC12475oq0 enumC12475oq0 = EnumC12475oq0.f54307b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11494iq0) && this.f49575g == ((C11494iq0) obj).f49575g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f49575g);
    }

    public final String toString() {
        return "PacketTooBig(mtu=" + ((Object) String.valueOf(this.f49575g & 4294967295L)) + ')';
    }
}
