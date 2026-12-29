package p000;

/* renamed from: xH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8427xH extends AbstractC0492HP {

    /* renamed from: A */
    public final InterfaceC7718n7 f60250A;

    public C8427xH(InterfaceC7718n7 interfaceC7718n7) {
        this.f60250A = interfaceC7718n7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8427xH) && AbstractC10379bz0.m10859k(this.f60250A, ((C8427xH) obj).f60250A);
    }

    @Override // p000.AbstractC0492HP
    /* renamed from: h */
    public final int mo3143h(int i, int i2, EnumC10270bJ0 enumC10270bJ0) {
        return ((C0184Cn) this.f60250A).m1393a(i2, i);
    }

    public final int hashCode() {
        return Float.hashCode(((C0184Cn) this.f60250A).f2216a);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.f60250A + ')';
    }
}
