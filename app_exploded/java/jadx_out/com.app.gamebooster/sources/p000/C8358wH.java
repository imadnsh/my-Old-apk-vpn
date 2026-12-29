package p000;

/* renamed from: wH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8358wH extends AbstractC0492HP {

    /* renamed from: A */
    public final InterfaceC7587l7 f59622A;

    public C8358wH(C0117Bn c0117Bn) {
        this.f59622A = c0117Bn;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8358wH) && AbstractC10379bz0.m10859k(this.f59622A, ((C8358wH) obj).f59622A);
    }

    @Override // p000.AbstractC0492HP
    /* renamed from: h */
    public final int mo3143h(int i, int i2, EnumC10270bJ0 enumC10270bJ0) {
        return this.f59622A.mo849a(i2, i, enumC10270bJ0);
    }

    public final int hashCode() {
        return this.f59622A.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f59622A + ')';
    }
}
