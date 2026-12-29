package p000;

/* renamed from: mH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12060mH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final int f52310a;

    public C12060mH0(int i) {
        this.f52310a = i;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return Integer.valueOf(this.f52310a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12060mH0) && this.f52310a == ((C12060mH0) obj).f52310a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f52310a);
    }
}
