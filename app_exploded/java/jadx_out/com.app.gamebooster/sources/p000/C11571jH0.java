package p000;

/* renamed from: jH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11571jH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final double f49907a;

    public C11571jH0(double d) {
        this.f49907a = d;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return Double.valueOf(this.f49907a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11571jH0) && Double.compare(this.f49907a, ((C11571jH0) obj).f49907a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f49907a);
    }
}
