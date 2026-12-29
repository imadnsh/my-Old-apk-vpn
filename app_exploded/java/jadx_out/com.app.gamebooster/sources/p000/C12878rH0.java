package p000;

/* renamed from: rH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12878rH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final String f56041a;

    public C12878rH0(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        this.f56041a = str;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return this.f56041a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12878rH0) && AbstractC10379bz0.m10859k(this.f56041a, ((C12878rH0) obj).f56041a);
    }

    public final int hashCode() {
        return this.f56041a.hashCode();
    }
}
