package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Vv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9830Vv0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int BATTERY_LEVEL_FIELD_NUMBER = 11;
    public static final int BATTERY_STATUS_FIELD_NUMBER = 12;
    public static final int BUNDLE_ID_FIELD_NUMBER = 1;
    public static final int BUNDLE_VERSION_FIELD_NUMBER = 18;
    public static final int CONNECTION_TYPE_FIELD_NUMBER = 16;
    public static final int CURRENT_UI_THEME_FIELD_NUMBER = 9;
    private static final C9830Vv0 DEFAULT_INSTANCE;
    public static final int DEVICE_MAKE_FIELD_NUMBER = 2;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 3;
    public static final int GRID_TOKEN_FIELD_NUMBER = 17;
    public static final int HASHED_DEVICE_NAME_FIELD_NUMBER = 8;
    public static final int LANGUAGE_FIELD_NUMBER = 14;
    public static final int LOCAL_LIST_FIELD_NUMBER = 15;
    public static final int NETWORK_OPERATOR_FIELD_NUMBER = 10;
    public static final int OS_VERSION_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SYSTEM_BOOT_TIME_FIELD_NUMBER = 13;
    public static final int TOTAL_DISK_SPACE_FIELD_NUMBER = 6;
    public static final int TOTAL_RAM_MEMORY_FIELD_NUMBER = 7;
    public static final int TRACKING_AUTH_STATUS_FIELD_NUMBER = 5;
    private double batteryLevel_;
    private int batteryStatus_;
    private int bitField0_;
    private long currentUiTheme_;
    private long gridToken_;
    private long systemBootTime_;
    private long totalDiskSpace_;
    private long totalRamMemory_;
    private int trackingAuthStatus_;
    private String bundleId_ = "";
    private String deviceMake_ = "";
    private String deviceModel_ = "";
    private String osVersion_ = "";
    private String hashedDeviceName_ = "";
    private String networkOperator_ = "";
    private String language_ = "";
    private String localList_ = "";
    private String connectionType_ = "";
    private String bundleVersion_ = "";

    static {
        C9830Vv0 c9830Vv0 = new C9830Vv0();
        DEFAULT_INSTANCE = c9830Vv0;
        AbstractC3086e.registerDefaultInstance(C9830Vv0.class, c9830Vv0);
    }

    /* renamed from: e */
    public static void m7783e(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.bundleId_ = str;
    }

    /* renamed from: f */
    public static void m7784f(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.osVersion_ = str;
    }

    /* renamed from: g */
    public static void m7785g(C9830Vv0 c9830Vv0, long j) {
        c9830Vv0.totalDiskSpace_ = j;
    }

    /* renamed from: h */
    public static void m7786h(C9830Vv0 c9830Vv0, long j) {
        c9830Vv0.totalRamMemory_ = j;
    }

    /* renamed from: i */
    public static void m7787i(C9830Vv0 c9830Vv0, long j) {
        c9830Vv0.currentUiTheme_ = j;
    }

    /* renamed from: j */
    public static void m7788j(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.networkOperator_ = str;
    }

    /* renamed from: k */
    public static void m7789k(C9830Vv0 c9830Vv0, double d) {
        c9830Vv0.batteryLevel_ = d;
    }

    /* renamed from: l */
    public static void m7790l(C9830Vv0 c9830Vv0, int i) {
        c9830Vv0.batteryStatus_ = i;
    }

    /* renamed from: m */
    public static void m7791m(C9830Vv0 c9830Vv0, long j) {
        c9830Vv0.systemBootTime_ = j;
    }

    /* renamed from: n */
    public static void m7792n(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.language_ = str;
    }

    /* renamed from: o */
    public static void m7793o(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.localList_ = str;
    }

    /* renamed from: p */
    public static void m7794p(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.connectionType_ = str;
    }

    /* renamed from: q */
    public static void m7795q(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.deviceMake_ = str;
    }

    /* renamed from: r */
    public static void m7796r(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.bitField0_ |= 4;
        c9830Vv0.bundleVersion_ = str;
    }

    /* renamed from: s */
    public static void m7797s(C9830Vv0 c9830Vv0, String str) {
        c9830Vv0.getClass();
        c9830Vv0.deviceModel_ = str;
    }

    /* renamed from: t */
    public static C9830Vv0 m7798t() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: u */
    public static C9776Uv0 m7799u() {
        return (C9776Uv0) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005င\u0000\u0006\u0002\u0007\u0002\bȈ\t\u0002\nȈ\u000b\u0000\f\u0004\r\u0002\u000eȈ\u000fȈ\u0010Ȉ\u0011ဃ\u0001\u0012ለ\u0002", new Object[]{"bitField0_", "bundleId_", "deviceMake_", "deviceModel_", "osVersion_", "trackingAuthStatus_", "totalDiskSpace_", "totalRamMemory_", "hashedDeviceName_", "currentUiTheme_", "networkOperator_", "batteryLevel_", "batteryStatus_", "systemBootTime_", "language_", "localList_", "connectionType_", "gridToken_", "bundleVersion_"});
            case 3:
                return new C9830Vv0();
            case 4:
                return new C9776Uv0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C9830Vv0.class) {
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
