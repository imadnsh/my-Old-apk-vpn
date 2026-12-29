package p000;

/* renamed from: Sk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1248Sk extends P71 {

    /* renamed from: a */
    public final O71 f14096a;

    /* renamed from: b */
    public final N71 f14097b;

    public C1248Sk(O71 o71, N71 n71) {
        this.f14096a = o71;
        this.f14097b = n71;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof P71) {
            P71 p71 = (P71) obj;
            O71 o71 = this.f14096a;
            if (o71 != null ? o71.equals(((C1248Sk) p71).f14096a) : ((C1248Sk) p71).f14096a == null) {
                N71 n71 = this.f14097b;
                if (n71 != null ? n71.equals(((C1248Sk) p71).f14097b) : ((C1248Sk) p71).f14097b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        O71 o71 = this.f14096a;
        int hashCode = ((o71 == null ? 0 : o71.hashCode()) ^ 1000003) * 1000003;
        N71 n71 = this.f14097b;
        return (n71 != null ? n71.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f14096a + ", mobileSubtype=" + this.f14097b + "}";
    }
}
