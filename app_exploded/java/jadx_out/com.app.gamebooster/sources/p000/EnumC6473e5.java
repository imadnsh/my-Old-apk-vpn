package p000;

/* renamed from: e5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public enum EnumC6473e5 implements InterfaceC10050Zx0 {
    AD_FORMAT_UNSPECIFIED(0),
    AD_FORMAT_INTERSTITIAL(1),
    AD_FORMAT_REWARDED(2),
    AD_FORMAT_BANNER(3),
    AD_FORMAT_MREC(4),
    AD_FORMAT_NATIVE(5),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f43817a;

    EnumC6473e5(int i) {
        this.f43817a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f43817a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
