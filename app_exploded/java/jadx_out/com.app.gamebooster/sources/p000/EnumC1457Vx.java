package p000;

/* renamed from: Vx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC1457Vx implements InterfaceC10050Zx0 {
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM_UNSPECIFIED(0),
    PLATFORM_ANDROID(1),
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM_IOS(2),
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM_WEB(3),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f16591a;

    EnumC1457Vx(int i) {
        this.f16591a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16591a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
