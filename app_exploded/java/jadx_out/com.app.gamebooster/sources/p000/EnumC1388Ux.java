package p000;

/* renamed from: Ux */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public enum EnumC1388Ux implements InterfaceC10050Zx0 {
    MEDIATION_PROVIDER_UNSPECIFIED(0),
    MEDIATION_PROVIDER_CUSTOM(1),
    MEDIATION_PROVIDER_ADMOB(2),
    MEDIATION_PROVIDER_MAX(3),
    MEDIATION_PROVIDER_LEVELPLAY(4),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f15884a;

    EnumC1388Ux(int i) {
        this.f15884a = i;
    }

    /* renamed from: a */
    public static EnumC1388Ux m7539a(int i) {
        if (i == 0) {
            return MEDIATION_PROVIDER_UNSPECIFIED;
        }
        if (i == 1) {
            return MEDIATION_PROVIDER_CUSTOM;
        }
        if (i == 2) {
            return MEDIATION_PROVIDER_ADMOB;
        }
        if (i == 3) {
            return MEDIATION_PROVIDER_MAX;
        }
        if (i != 4) {
            return null;
        }
        return MEDIATION_PROVIDER_LEVELPLAY;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15884a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
