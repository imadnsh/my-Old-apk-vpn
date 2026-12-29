package p000;

/* renamed from: Mi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9319Mi1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final EnumC9153Jg1 f9571a;

    public C9319Mi1(EnumC9153Jg1 enumC9153Jg1) {
        AbstractC10379bz0.m10865q(enumC9153Jg1, "value");
        this.f9571a = enumC9153Jg1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9319Mi1) && this.f9571a == ((C9319Mi1) obj).f9571a;
    }

    public final int hashCode() {
        return this.f9571a.hashCode();
    }

    public final String toString() {
        return "SetOrientationState(value=" + this.f9571a + ")";
    }
}
