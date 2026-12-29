package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: hj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11312hj2 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CUSTOM_MEDIATION_NAME_FIELD_NUMBER = 11;
    private static final C11312hj2 DEFAULT_INSTANCE;
    public static final int DEVICE_MAKE_FIELD_NUMBER = 1;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 2;
    public static final int GAME_ID_FIELD_NUMBER = 8;
    public static final int IDFI_FIELD_NUMBER = 4;
    public static final int MEDIATION_PROVIDER_FIELD_NUMBER = 10;
    public static final int MEDIATION_VERSION_FIELD_NUMBER = 12;
    public static final int OS_VERSION_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PLATFORM_FIELD_NUMBER = 9;
    public static final int SDK_VERSION_FIELD_NUMBER = 5;
    public static final int SDK_VERSION_NAME_FIELD_NUMBER = 7;
    public static final int SESSION_ID_FIELD_NUMBER = 13;
    private int bitField0_;
    private int mediationProvider_;
    private int platform_;
    private int sdkVersion_;
    private String deviceMake_ = "";
    private String deviceModel_ = "";
    private String osVersion_ = "";
    private String idfi_ = "";
    private String sdkVersionName_ = "";
    private String gameId_ = "";
    private String customMediationName_ = "";
    private String mediationVersion_ = "";
    private AbstractC8264us sessionId_ = AbstractC8264us.f58684b;

    static {
        C11312hj2 c11312hj2 = new C11312hj2();
        DEFAULT_INSTANCE = c11312hj2;
        AbstractC3086e.registerDefaultInstance(C11312hj2.class, c11312hj2);
    }

    /* renamed from: e */
    public static void m30102e(C11312hj2 c11312hj2, String str) {
        c11312hj2.getClass();
        c11312hj2.deviceMake_ = str;
    }

    /* renamed from: f */
    public static void m30103f(C11312hj2 c11312hj2, String str) {
        c11312hj2.getClass();
        c11312hj2.idfi_ = str;
    }

    /* renamed from: g */
    public static void m30104g(C11312hj2 c11312hj2) {
        c11312hj2.sdkVersion_ = 42200;
    }

    /* renamed from: h */
    public static void m30105h(C11312hj2 c11312hj2) {
        c11312hj2.getClass();
        c11312hj2.sdkVersionName_ = "4.22.0";
    }

    /* renamed from: i */
    public static void m30106i(C11312hj2 c11312hj2, String str) {
        c11312hj2.getClass();
        c11312hj2.gameId_ = str;
    }

    /* renamed from: j */
    public static void m30107j(C11312hj2 c11312hj2) {
        c11312hj2.getClass();
        c11312hj2.platform_ = EnumC1457Vx.PLATFORM_ANDROID.getNumber();
    }

    /* renamed from: k */
    public static void m30108k(C11312hj2 c11312hj2, EnumC1388Ux enumC1388Ux) {
        c11312hj2.getClass();
        c11312hj2.mediationProvider_ = enumC1388Ux.getNumber();
    }

    /* renamed from: l */
    public static void m30109l(C11312hj2 c11312hj2, String str) {
        c11312hj2.getClass();
        c11312hj2.bitField0_ |= 1;
        c11312hj2.customMediationName_ = str;
    }

    /* renamed from: m */
    public static void m30110m(C11312hj2 c11312hj2, String str) {
        c11312hj2.getClass();
        c11312hj2.bitField0_ |= 2;
        c11312hj2.mediationVersion_ = str;
    }

    /* renamed from: n */
    public static void m30111n(C11312hj2 c11312hj2, AbstractC8264us abstractC8264us) {
        c11312hj2.getClass();
        c11312hj2.bitField0_ |= 4;
        c11312hj2.sessionId_ = abstractC8264us;
    }

    /* renamed from: o */
    public static void m30112o(C11312hj2 c11312hj2, String str) {
        c11312hj2.getClass();
        c11312hj2.deviceModel_ = str;
    }

    /* renamed from: p */
    public static void m30113p(C11312hj2 c11312hj2, String str) {
        c11312hj2.getClass();
        c11312hj2.osVersion_ = str;
    }

    /* renamed from: r */
    public static C11149gj2 m30114r() {
        return (C11149gj2) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\f\u0000\u0001\u0001\r\f\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u000b\u0007Ȉ\bȈ\t\f\n\f\u000bለ\u0000\fለ\u0001\rည\u0002", new Object[]{"bitField0_", "deviceMake_", "deviceModel_", "osVersion_", "idfi_", "sdkVersion_", "sdkVersionName_", "gameId_", "platform_", "mediationProvider_", "customMediationName_", "mediationVersion_", "sessionId_"});
            case 3:
                return new C11312hj2();
            case 4:
                return new C11149gj2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11312hj2.class) {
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

    /* renamed from: q */
    public final EnumC1388Ux m30115q() {
        EnumC1388Ux m7539a = EnumC1388Ux.m7539a(this.mediationProvider_);
        return m7539a == null ? EnumC1388Ux.UNRECOGNIZED : m7539a;
    }
}
