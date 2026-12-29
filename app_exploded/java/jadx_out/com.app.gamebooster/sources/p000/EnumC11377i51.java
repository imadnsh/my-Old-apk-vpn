package p000;

/* renamed from: i51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC11377i51 implements InterfaceC10050Zx0 {
    NATIVE_START_MODE_UNSPECIFIED(0),
    NATIVE_START_MODE_DRY_RUN_ON_SHOW(1),
    NATIVE_START_MODE_DRY_RUN_ON_DISPLAY(2),
    NATIVE_START_MODE_ON_SHOW(3),
    NATIVE_START_MODE_ON_DISPLAY(4),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f46912a;

    EnumC11377i51(int i) {
        this.f46912a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f46912a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
