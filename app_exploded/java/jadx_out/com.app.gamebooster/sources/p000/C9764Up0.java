package p000;

/* renamed from: Up0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9764Up0 extends AbstractC10189aq0 implements InterfaceC13776wp0 {

    /* renamed from: k */
    public final EnumC9710Tp0 f15743k;

    public C9764Up0(EnumC9710Tp0 enumC9710Tp0) {
        this.f15743k = enumC9710Tp0;
        EnumC10352bq0 enumC10352bq0 = EnumC10352bq0.f22046b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9764Up0) && this.f15743k == ((C9764Up0) obj).f15743k;
    }

    public final int hashCode() {
        EnumC9710Tp0 enumC9710Tp0 = this.f15743k;
        if (enumC9710Tp0 == null) {
            return 0;
        }
        return enumC9710Tp0.hashCode();
    }

    public final String toString() {
        return "DestinationUnreachable(reason=" + this.f15743k + ')';
    }
}
