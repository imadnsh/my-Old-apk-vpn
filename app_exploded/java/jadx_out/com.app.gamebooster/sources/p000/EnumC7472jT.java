package p000;

/* renamed from: jT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum EnumC7472jT implements InterfaceC10050Zx0 {
    DIAGNOSTIC_AD_TYPE_UNSPECIFIED(0),
    DIAGNOSTIC_AD_TYPE_FULLSCREEN(1),
    DIAGNOSTIC_AD_TYPE_BANNER(2),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f50013a;

    EnumC7472jT(int i) {
        this.f50013a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f50013a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
