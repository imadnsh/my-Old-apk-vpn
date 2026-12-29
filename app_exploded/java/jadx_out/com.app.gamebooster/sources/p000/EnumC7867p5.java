package p000;

/* renamed from: p5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum EnumC7867p5 implements InterfaceC10050Zx0 {
    /* JADX INFO: Fake field, exist only in values array */
    AD_REQUEST_TYPE_UNSPECIFIED(0),
    AD_REQUEST_TYPE_FULLSCREEN(1),
    AD_REQUEST_TYPE_BANNER(2),
    AD_REQUEST_TYPE_REWARDED_OFFERS(3),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f54566a;

    EnumC7867p5(int i) {
        this.f54566a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f54566a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
