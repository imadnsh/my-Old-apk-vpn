package p000;

/* renamed from: rq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12966rq2 implements InterfaceC13944xq2 {

    /* renamed from: a */
    public final C12148mq2 f56491a;

    public C12966rq2(C12148mq2 c12148mq2) {
        this.f56491a = c12148mq2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12966rq2) && AbstractC10379bz0.m10859k(this.f56491a, ((C12966rq2) obj).f56491a);
    }

    public final int hashCode() {
        return this.f56491a.hashCode();
    }

    public final String toString() {
        return "Connect(config=" + this.f56491a + ")";
    }
}
