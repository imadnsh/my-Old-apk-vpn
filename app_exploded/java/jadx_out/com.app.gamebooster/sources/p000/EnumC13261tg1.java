package p000;

/* renamed from: tg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum EnumC13261tg1 implements InterfaceC10050Zx0 {
    /* JADX INFO: Fake field, exist only in values array */
    OPERATIVE_EVENT_TYPE_UNSPECIFIED(0),
    OPERATIVE_EVENT_TYPE_SPECIFIED_BY_AD_PLAYER(1),
    OPERATIVE_EVENT_TYPE_LOAD_ERROR(2),
    OPERATIVE_EVENT_TYPE_SHOW_ERROR(3),
    OPERATIVE_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL(4),
    OPERATIVE_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY(5),
    OPERATIVE_EVENT_TYPE_LOAD_SUCCESS(6),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f57907a;

    EnumC13261tg1(int i) {
        this.f57907a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f57907a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
