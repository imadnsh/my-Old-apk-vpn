package p000;

/* renamed from: JY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0628JY implements El2 {

    /* renamed from: a */
    public final C9433Ol1 f7213a;

    public C0628JY(C9433Ol1 c9433Ol1) {
        this.f7213a = c9433Ol1;
    }

    @Override // p000.El2
    /* renamed from: a */
    public final Object mo1969a(InterfaceC13119sn1 interfaceC13119sn1) {
        return this.f7213a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0628JY) && this.f7213a.equals(((C0628JY) obj).f7213a);
    }

    public final int hashCode() {
        return this.f7213a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f7213a + ')';
    }
}
