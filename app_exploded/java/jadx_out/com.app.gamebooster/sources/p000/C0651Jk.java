package p000;

/* renamed from: Jk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0651Jk extends AbstractC1134Qx {

    /* renamed from: a */
    public final C0447Gk f7365a;

    public C0651Jk(C0447Gk c0447Gk) {
        this.f7365a = c0447Gk;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1134Qx)) {
            return false;
        }
        AbstractC1134Qx abstractC1134Qx = (AbstractC1134Qx) obj;
        ((C0651Jk) abstractC1134Qx).getClass();
        Object obj2 = EnumC1065Px.f12060a;
        if (obj2.equals(obj2)) {
            return this.f7365a.equals(((C0651Jk) abstractC1134Qx).f7365a);
        }
        return false;
    }

    public final int hashCode() {
        return ((EnumC1065Px.f12060a.hashCode() ^ 1000003) * 1000003) ^ this.f7365a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + EnumC1065Px.f12060a + ", androidClientInfo=" + this.f7365a + "}";
    }
}
