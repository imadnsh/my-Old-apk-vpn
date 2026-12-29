package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class G02 implements El2 {

    /* renamed from: a */
    public final Object f4727a;

    public G02(Object obj) {
        this.f4727a = obj;
    }

    @Override // p000.El2
    /* renamed from: a */
    public final Object mo1969a(InterfaceC13119sn1 interfaceC13119sn1) {
        return this.f4727a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G02) && AbstractC10379bz0.m10859k(this.f4727a, ((G02) obj).f4727a);
    }

    public final int hashCode() {
        Object obj = this.f4727a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f4727a + ')';
    }
}
