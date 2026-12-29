package p000;

/* renamed from: R5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1142R5 {

    /* renamed from: a */
    public final long f12884a;

    /* renamed from: b */
    public final long f12885b;

    public C1142R5(long j, long j2) {
        this.f12884a = j;
        this.f12885b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1142R5)) {
            return false;
        }
        C1142R5 c1142r5 = (C1142R5) obj;
        return this.f12884a == c1142r5.f12884a && this.f12885b == c1142r5.f12885b;
    }

    public final int hashCode() {
        return (((int) this.f12884a) * 31) + ((int) this.f12885b);
    }
}
