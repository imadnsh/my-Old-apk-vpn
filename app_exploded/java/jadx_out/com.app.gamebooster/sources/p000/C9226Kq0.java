package p000;

/* renamed from: Kq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9226Kq0 extends YV0 {
    public C9226Kq0() {
        super(null, null, 3, null);
    }

    @Override // p000.YV0, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof String) {
            return super.containsValue((String) obj);
        }
        return false;
    }

    public final String getExternalId() {
        return Q01.m5824r(this, "external_id");
    }

    public final String getOnesignalId() {
        return m5839s("onesignal_id", null);
    }
}
