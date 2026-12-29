package p000;

/* renamed from: gH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11082gH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final boolean f45497a;

    public C11082gH0(boolean z) {
        this.f45497a = z;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return Boolean.valueOf(this.f45497a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11082gH0) && this.f45497a == ((C11082gH0) obj).f45497a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45497a);
    }
}
