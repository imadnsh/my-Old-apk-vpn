package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Tx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1325Tx extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_QUALITY_SDK_VERSION_FIELD_NUMBER = 16;
    public static final int CUSTOM_MEDIATION_NAME_FIELD_NUMBER = 7;
    private static final C1325Tx DEFAULT_INSTANCE;
    public static final int GAME_ID_FIELD_NUMBER = 3;
    public static final int IS_FID_AVAILABLE_FIELD_NUMBER = 14;
    public static final int MEDIATION_ADAPTER_VERSION_FIELD_NUMBER = 15;
    public static final int MEDIATION_PROVIDER_FIELD_NUMBER = 6;
    public static final int MEDIATION_VERSION_FIELD_NUMBER = 8;
    public static final int OFFERWALL_VERSION_FIELD_NUMBER = 13;
    public static final int OMID_PARTNER_VERSION_FIELD_NUMBER = 9;
    public static final int OMID_VERSION_FIELD_NUMBER = 10;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PLATFORM_FIELD_NUMBER = 5;
    public static final int SCAR_VERSION_NAME_FIELD_NUMBER = 12;
    public static final int SDK_DEVELOPMENT_PLATFORM_FIELD_NUMBER = 11;
    public static final int SDK_VERSION_FIELD_NUMBER = 1;
    public static final int SDK_VERSION_NAME_FIELD_NUMBER = 2;
    public static final int TEST_FIELD_NUMBER = 4;
    private int bitField0_;
    private boolean isFidAvailable_;
    private int mediationProvider_;
    private int platform_;
    private int sdkVersion_;
    private boolean test_;
    private String sdkVersionName_ = "";
    private String gameId_ = "";
    private String customMediationName_ = "";
    private String mediationVersion_ = "";
    private String omidPartnerVersion_ = "";
    private String omidVersion_ = "";
    private String sdkDevelopmentPlatform_ = "";
    private String scarVersionName_ = "";
    private String offerwallVersion_ = "";
    private String mediationAdapterVersion_ = "";
    private String adQualitySdkVersion_ = "";

    static {
        C1325Tx c1325Tx = new C1325Tx();
        DEFAULT_INSTANCE = c1325Tx;
        AbstractC3086e.registerDefaultInstance(C1325Tx.class, c1325Tx);
    }

    /* renamed from: e */
    public static void m7165e(C1325Tx c1325Tx) {
        c1325Tx.sdkVersion_ = 42200;
    }

    /* renamed from: f */
    public static void m7166f(C1325Tx c1325Tx) {
        c1325Tx.getClass();
        c1325Tx.platform_ = EnumC1457Vx.PLATFORM_ANDROID.getNumber();
    }

    /* renamed from: g */
    public static void m7167g(C1325Tx c1325Tx, EnumC1388Ux enumC1388Ux) {
        c1325Tx.getClass();
        c1325Tx.mediationProvider_ = enumC1388Ux.getNumber();
    }

    /* renamed from: h */
    public static void m7168h(C1325Tx c1325Tx, String str) {
        c1325Tx.getClass();
        c1325Tx.bitField0_ |= 1;
        c1325Tx.customMediationName_ = str;
    }

    /* renamed from: i */
    public static void m7169i(C1325Tx c1325Tx, String str) {
        c1325Tx.getClass();
        c1325Tx.bitField0_ |= 2;
        c1325Tx.mediationVersion_ = str;
    }

    /* renamed from: j */
    public static void m7170j(C1325Tx c1325Tx) {
        c1325Tx.getClass();
        c1325Tx.bitField0_ |= 4;
        c1325Tx.omidPartnerVersion_ = "1";
    }

    /* renamed from: k */
    public static void m7171k(C1325Tx c1325Tx, String str) {
        c1325Tx.getClass();
        c1325Tx.bitField0_ |= 8;
        c1325Tx.omidVersion_ = str;
    }

    /* renamed from: l */
    public static void m7172l(C1325Tx c1325Tx, String str) {
        c1325Tx.getClass();
        c1325Tx.bitField0_ |= 16;
        c1325Tx.sdkDevelopmentPlatform_ = str;
    }

    /* renamed from: m */
    public static void m7173m(C1325Tx c1325Tx) {
        c1325Tx.getClass();
        c1325Tx.sdkVersionName_ = "4.22.0";
    }

    /* renamed from: n */
    public static void m7174n(C1325Tx c1325Tx, String str) {
        c1325Tx.getClass();
        c1325Tx.bitField0_ |= 64;
        c1325Tx.offerwallVersion_ = str;
    }

    /* renamed from: o */
    public static void m7175o(C1325Tx c1325Tx, boolean z) {
        c1325Tx.bitField0_ |= 128;
        c1325Tx.isFidAvailable_ = z;
    }

    /* renamed from: p */
    public static void m7176p(C1325Tx c1325Tx, String str) {
        c1325Tx.getClass();
        c1325Tx.bitField0_ |= 256;
        c1325Tx.mediationAdapterVersion_ = str;
    }

    /* renamed from: q */
    public static void m7177q(C1325Tx c1325Tx, String str) {
        c1325Tx.getClass();
        c1325Tx.bitField0_ |= 512;
        c1325Tx.adQualitySdkVersion_ = str;
    }

    /* renamed from: r */
    public static void m7178r(C1325Tx c1325Tx, String str) {
        c1325Tx.getClass();
        c1325Tx.gameId_ = str;
    }

    /* renamed from: s */
    public static void m7179s(C1325Tx c1325Tx, boolean z) {
        c1325Tx.test_ = z;
    }

    /* renamed from: u */
    public static C1261Sx m7180u() {
        return (C1261Sx) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.AbstractC3086e
    public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
        InterfaceC9865Wl1 interfaceC9865Wl1;
        switch (enumC9690Tf0.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004\u0007\u0005\f\u0006\f\u0007ለ\u0000\bለ\u0001\tለ\u0002\nለ\u0003\u000bለ\u0004\fለ\u0005\rለ\u0006\u000eဇ\u0007\u000fለ\b\u0010ለ\t", new Object[]{"bitField0_", "sdkVersion_", "sdkVersionName_", "gameId_", "test_", "platform_", "mediationProvider_", "customMediationName_", "mediationVersion_", "omidPartnerVersion_", "omidVersion_", "sdkDevelopmentPlatform_", "scarVersionName_", "offerwallVersion_", "isFidAvailable_", "mediationAdapterVersion_", "adQualitySdkVersion_"});
            case 3:
                return new C1325Tx();
            case 4:
                return new C1261Sx(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C1325Tx.class) {
                    try {
                        interfaceC9865Wl1 = PARSER;
                        if (interfaceC9865Wl1 == null) {
                            interfaceC9865Wl1 = new C9258Lf0();
                            PARSER = interfaceC9865Wl1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC9865Wl1;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: t */
    public final EnumC1388Ux m7181t() {
        EnumC1388Ux m7539a = EnumC1388Ux.m7539a(this.mediationProvider_);
        return m7539a == null ? EnumC1388Ux.UNRECOGNIZED : m7539a;
    }
}
