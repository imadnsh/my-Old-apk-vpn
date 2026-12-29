package p000;

/* renamed from: f81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10897f81 {

    /* renamed from: a */
    public final C11060g81 f44665a;

    /* renamed from: b */
    public final C11060g81 f44666b;

    /* renamed from: c */
    public final C11060g81 f44667c;

    public C10897f81(C11060g81 c11060g81, C11060g81 c11060g812, C11060g81 c11060g813) {
        this.f44665a = c11060g81;
        this.f44666b = c11060g812;
        this.f44667c = c11060g813;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10897f81)) {
            return false;
        }
        C10897f81 c10897f81 = (C10897f81) obj;
        return AbstractC10379bz0.m10859k(this.f44665a, c10897f81.f44665a) && AbstractC10379bz0.m10859k(this.f44666b, c10897f81.f44666b) && AbstractC10379bz0.m10859k(this.f44667c, c10897f81.f44667c);
    }

    public final int hashCode() {
        C11060g81 c11060g81 = this.f44665a;
        int hashCode = (c11060g81 == null ? 0 : c11060g81.hashCode()) * 31;
        C11060g81 c11060g812 = this.f44666b;
        int hashCode2 = (hashCode + (c11060g812 == null ? 0 : c11060g812.hashCode())) * 31;
        C11060g81 c11060g813 = this.f44667c;
        return hashCode2 + (c11060g813 != null ? c11060g813.hashCode() : 0);
    }

    public final String toString() {
        return "AllPingResults(google=" + this.f44665a + ", cloudflare=" + this.f44666b + ", gateway=" + this.f44667c + ")";
    }
}
