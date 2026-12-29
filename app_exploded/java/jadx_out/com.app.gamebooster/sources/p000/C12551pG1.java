package p000;

/* renamed from: pG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12551pG1 extends AbstractC10216az0 {

    /* renamed from: k */
    public final AbstractC10216az0 f54693k;

    /* renamed from: l */
    public final int f54694l;

    public C12551pG1(AbstractC10216az0 abstractC10216az0, int i) {
        this.f54693k = abstractC10216az0;
        this.f54694l = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12551pG1)) {
            return false;
        }
        C12551pG1 c12551pG1 = (C12551pG1) obj;
        return AbstractC10379bz0.m10859k(c12551pG1.f54693k, this.f54693k) && c12551pG1.f54694l == this.f54694l;
    }

    public final int hashCode() {
        return this.f54693k.hashCode() + (this.f54694l * 31);
    }
}
