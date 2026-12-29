package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: y02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13974y02 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_ATTRIBUTION_KIT_SUPPORTED_FIELD_NUMBER = 12;
    public static final int BUILT_SDK_VERSION_FIELD_NUMBER = 3;
    public static final int BUNDLE_VERSION_FULL_FIELD_NUMBER = 10;
    public static final int CAN_MAKE_PAYMENTS_FIELD_NUMBER = 6;
    private static final C13974y02 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SCREEN_SCALE_FIELD_NUMBER = 5;
    public static final int SIMULATOR_FIELD_NUMBER = 2;
    public static final int SKADNETWORK_BITMASK_FIELD_NUMBER = 13;
    public static final int SKADNETWORK_ID_FIELD_NUMBER = 4;
    public static final int SKADNETWORK_MAP_VERSION_FIELD_NUMBER = 14;
    public static final int SYSTEM_BOOT_TIME_FIELD_NUMBER = 1;
    public static final int USER_INTERFACE_IDIOM_FIELD_NUMBER = 11;
    public static final int XCODE_BUILD_VERSION_FIELD_NUMBER = 8;
    public static final int XCODE_SDK_BUILD_VERSION_FIELD_NUMBER = 9;
    public static final int XCODE_VERSION_FIELD_NUMBER = 7;
    private boolean adAttributionKitSupported_;
    private int bitField0_;
    private boolean canMakePayments_;
    private int screenScale_;
    private boolean simulator_;
    private int skadnetworkMapVersion_;
    private long systemBootTime_;
    private int userInterfaceIdiom_;
    private String builtSdkVersion_ = "";
    private InterfaceC11844ky0 skadnetworkId_ = AbstractC3086e.emptyProtobufList();
    private String xcodeVersion_ = "";
    private String xcodeBuildVersion_ = "";
    private String xcodeSdkBuildVersion_ = "";
    private String bundleVersionFull_ = "";
    private AbstractC8264us skadnetworkBitmask_ = AbstractC8264us.f58684b;

    static {
        C13974y02 c13974y02 = new C13974y02();
        DEFAULT_INSTANCE = c13974y02;
        AbstractC3086e.registerDefaultInstance(C13974y02.class, c13974y02);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ለ\u0002\u0004Ț\u0005ဋ\u0003\u0006ဇ\u0004\u0007ለ\u0005\bለ\u0006\tለ\u0007\nለ\b\u000bဌ\t\fဇ\n\rည\u000b\u000eဋ\f", new Object[]{"bitField0_", "systemBootTime_", "simulator_", "builtSdkVersion_", "skadnetworkId_", "screenScale_", "canMakePayments_", "xcodeVersion_", "xcodeBuildVersion_", "xcodeSdkBuildVersion_", "bundleVersionFull_", "userInterfaceIdiom_", "adAttributionKitSupported_", "skadnetworkBitmask_", "skadnetworkMapVersion_"});
            case 3:
                return new C13974y02();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C13974y02.class) {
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
}
