package p000;

/* renamed from: Cn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0184Cn implements InterfaceC7718n7 {

    /* renamed from: a */
    public final float f2216a;

    public C0184Cn(float f) {
        this.f2216a = f;
    }

    /* renamed from: a */
    public final int m1393a(int i, int i2) {
        return Math.round((1 + this.f2216a) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0184Cn) && Float.compare(this.f2216a, ((C0184Cn) obj).f2216a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2216a);
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("Vertical(bias="), this.f2216a, ')');
    }
}
