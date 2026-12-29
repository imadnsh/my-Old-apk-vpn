package p000;

/* renamed from: uH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13367uH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final long f58334a;

    public C13367uH0(long j) {
        this.f58334a = j;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return new C11798ki2(this.f58334a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13367uH0) && this.f58334a == ((C13367uH0) obj).f58334a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f58334a);
    }
}
