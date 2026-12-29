package p000;

/* renamed from: qH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12715qH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final short f55424a;

    public C12715qH0(short s) {
        this.f55424a = s;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return Short.valueOf(this.f55424a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12715qH0) && this.f55424a == ((C12715qH0) obj).f55424a;
    }

    public final int hashCode() {
        return Short.hashCode(this.f55424a);
    }
}
