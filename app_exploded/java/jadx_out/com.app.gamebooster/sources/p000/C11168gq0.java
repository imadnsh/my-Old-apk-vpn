package p000;

/* renamed from: gq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11168gq0 extends AbstractC12309nq0 implements InterfaceC13776wp0 {

    /* renamed from: g */
    public final EnumC11005fq0 f45866g;

    public C11168gq0(EnumC11005fq0 enumC11005fq0) {
        this.f45866g = enumC11005fq0;
        EnumC12475oq0 enumC12475oq0 = EnumC12475oq0.f54307b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11168gq0) && this.f45866g == ((C11168gq0) obj).f45866g;
    }

    public final int hashCode() {
        EnumC11005fq0 enumC11005fq0 = this.f45866g;
        if (enumC11005fq0 == null) {
            return 0;
        }
        return enumC11005fq0.hashCode();
    }

    public final String toString() {
        return "DestinationUnreachable(reason=" + this.f45866g + ')';
    }
}
