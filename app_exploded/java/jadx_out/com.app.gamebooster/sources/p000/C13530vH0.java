package p000;

/* renamed from: vH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13530vH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final short f58949a;

    public C13530vH0(short s) {
        this.f58949a = s;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return new C12779qi2(this.f58949a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13530vH0) && this.f58949a == ((C13530vH0) obj).f58949a;
    }

    public final int hashCode() {
        return Short.hashCode(this.f58949a);
    }
}
