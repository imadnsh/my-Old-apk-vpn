package p000;

/* renamed from: kw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum EnumC11838kw0 implements InterfaceC10050Zx0 {
    REQUEST_TYPE_UNSPECIFIED(0),
    REQUEST_TYPE_INITIALIZATION_COMPLETED(1),
    REQUEST_TYPE_AD(2),
    REQUEST_TYPE_OPERATIVE_EVENT(3),
    REQUEST_TYPE_DIAGNOSTIC_EVENT(4),
    REQUEST_TYPE_AD_PLAYER_CONFIG(5),
    REQUEST_TYPE_GET_TOKEN_EVENT(6),
    REQUEST_TYPE_PRIVACY_UPDATE(7),
    REQUEST_TYPE_AD_DATA_REFRESH(8),
    REQUEST_TYPE_TRANSACTION_EVENT(9),
    REQUEST_TYPE_AD_REVENUE_EVENT(10),
    REQUEST_TYPE_MONITORING_EVENT(11),
    REQUEST_TYPE_LIFECYCLE_EVENT(12),
    REQUEST_TYPE_REWARDED_OFFERS(13),
    REQUEST_TYPE_AD_VIEWER(14),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f51270a;

    EnumC11838kw0(int i) {
        this.f51270a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f51270a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
