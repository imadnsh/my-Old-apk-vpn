package p000;

/* renamed from: lH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11897lH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final float f51454a;

    public C11897lH0(float f) {
        this.f51454a = f;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return Float.valueOf(this.f51454a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11897lH0) && Float.compare(this.f51454a, ((C11897lH0) obj).f51454a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f51454a);
    }
}
