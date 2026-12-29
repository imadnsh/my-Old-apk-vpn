package p000;

/* renamed from: rd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public enum EnumC12927rd2 implements InterfaceC10050Zx0 {
    /* JADX INFO: Fake field, exist only in values array */
    TRANSACTION_ORIGIN_UNSPECIFIED(0),
    TRANSACTION_ORIGIN_LIVE_UPDATE(1),
    TRANSACTION_ORIGIN_HISTORICAL(2),
    /* JADX INFO: Fake field, exist only in values array */
    TRANSACTION_ORIGIN_IAP_PLUGIN(3),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f56288a;

    EnumC12927rd2(int i) {
        this.f56288a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f56288a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
