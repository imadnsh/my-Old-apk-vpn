package p000;

/* renamed from: og1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC12445og1 implements InterfaceC10050Zx0 {
    OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED(0),
    OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT(1),
    OPERATIVE_EVENT_ERROR_TYPE_GATEWAY(2),
    OPERATIVE_EVENT_ERROR_TYPE_EXPIRED(3),
    OPERATIVE_EVENT_ERROR_TYPE_ALREADY_SHOWING(4),
    OPERATIVE_EVENT_ERROR_TYPE_INVALID_AD_MARKUP(5),
    OPERATIVE_EVENT_ERROR_TYPE_DOWNLOAD_FAILED(6),
    OPERATIVE_EVENT_ERROR_TYPE_AD_VIEWER(7),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f54201a;

    EnumC12445og1(int i) {
        this.f54201a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f54201a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
