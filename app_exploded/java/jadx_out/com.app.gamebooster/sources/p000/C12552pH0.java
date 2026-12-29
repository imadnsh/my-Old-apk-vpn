package p000;

/* renamed from: pH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12552pH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final long f54695a;

    public C12552pH0(long j) {
        this.f54695a = j;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return Long.valueOf(this.f54695a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12552pH0) && this.f54695a == ((C12552pH0) obj).f54695a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f54695a);
    }
}
