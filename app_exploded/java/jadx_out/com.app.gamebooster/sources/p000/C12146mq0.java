package p000;

/* renamed from: mq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12146mq0 extends AbstractC12309nq0 implements InterfaceC13776wp0 {

    /* renamed from: g */
    public final EnumC11983lq0 f52760g;

    public C12146mq0(EnumC11983lq0 enumC11983lq0) {
        this.f52760g = enumC11983lq0;
        EnumC12475oq0 enumC12475oq0 = EnumC12475oq0.f54307b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12146mq0) && this.f52760g == ((C12146mq0) obj).f52760g;
    }

    public final int hashCode() {
        EnumC11983lq0 enumC11983lq0 = this.f52760g;
        if (enumC11983lq0 == null) {
            return 0;
        }
        return enumC11983lq0.hashCode();
    }

    public final String toString() {
        return "TimeExceeded(reason=" + this.f52760g + ')';
    }
}
