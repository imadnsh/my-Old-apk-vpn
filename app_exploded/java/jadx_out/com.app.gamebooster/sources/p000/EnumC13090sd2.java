package p000;

/* renamed from: sd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC13090sd2 implements InterfaceC10050Zx0 {
    /* JADX INFO: Fake field, exist only in values array */
    TRANSACTION_STATE_UNSPECIFIED(0),
    TRANSACTION_STATE_PENDING(1),
    TRANSACTION_STATE_PURCHASED(2),
    /* JADX INFO: Fake field, exist only in values array */
    TRANSACTION_STATE_FAILED(3),
    /* JADX INFO: Fake field, exist only in values array */
    TRANSACTION_STATE_RESTORED(4),
    TRANSACTION_STATE_DEFERRED(5),
    TRANSACTION_STATE_CANCELED(6),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f57111a;

    EnumC13090sd2(int i) {
        this.f57111a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f57111a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
