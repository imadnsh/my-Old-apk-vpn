package p000;

/* renamed from: cw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC10534cw0 implements InterfaceC10050Zx0 {
    CAPABILITY_UNSPECIFIED(0),
    CAPABILITY_WORK_MANAGER(1),
    CAPABILITY_WORK_MANAGER_DATABASE_IMPL(2),
    CAPABILITY_ANDROIDX_STARTUP_PROVIDER(3),
    CAPABILITY_CRONET(4),
    CAPABILITY_CRONET_FALLBACK_PROVIDER(5),
    CAPABILITY_OKHTTP3(6),
    CAPABILITY_PLAY_SERVICES_BASE(7),
    CAPABILITY_OMID(8),
    CAPABILITY_INSTALL_REFERRER(9),
    CAPABILITY_APP_SET_ID(10),
    CAPABILITY_FIREBASE_INSTALLATIONS(11),
    CAPABILITY_BILLING_CLIENT(12),
    CAPABILITY_AD_QUALITY(13),
    UNRECOGNIZED(-1);


    /* renamed from: a */
    public final int f42916a;

    EnumC10534cw0(int i) {
        this.f42916a = i;
    }

    @Override // p000.InterfaceC10050Zx0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f42916a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
