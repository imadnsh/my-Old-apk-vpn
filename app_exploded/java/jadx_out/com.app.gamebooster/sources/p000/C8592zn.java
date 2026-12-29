package p000;

/* renamed from: zn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8592zn implements InterfaceC7587l7 {

    /* renamed from: a */
    public final float f62028a;

    public C8592zn(float f) {
        this.f62028a = f;
    }

    @Override // p000.InterfaceC7587l7
    /* renamed from: a */
    public final int mo849a(int i, int i2, EnumC10270bJ0 enumC10270bJ0) {
        return Math.round((1 + this.f62028a) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8592zn) && Float.compare(this.f62028a, ((C8592zn) obj).f62028a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f62028a);
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("Horizontal(bias="), this.f62028a, ')');
    }
}
