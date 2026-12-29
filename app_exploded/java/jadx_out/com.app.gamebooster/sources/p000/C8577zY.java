package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: zY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8577zY extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CURRENT_RADIO_ACCESS_TECHNOLOGY_FIELD_NUMBER = 1;
    public static final int CURRENT_UI_THEME_FIELD_NUMBER = 5;
    private static final C8577zY DEFAULT_INSTANCE;
    public static final int DEVICE_NAME_FIELD_NUMBER = 6;
    public static final int DEVICE_UP_TIME_WITHOUT_SLEEP_FIELD_NUMBER = 10;
    public static final int DEVICE_UP_TIME_WITH_SLEEP_FIELD_NUMBER = 9;
    public static final int GRAYSCALE_ENABLED_FIELD_NUMBER = 13;
    public static final int INVERT_COLORS_ENABLED_FIELD_NUMBER = 14;
    public static final int LOCALE_LIST_FIELD_NUMBER = 4;
    public static final int NETWORK_REACHABILITY_FLAGS_FIELD_NUMBER = 2;
    public static final int NW_PATH_INTERFACES_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PREFERRED_CONTENT_SIZE_CATEGORY_FIELD_NUMBER = 15;
    public static final int REDUCE_MOTION_ENABLED_FIELD_NUMBER = 12;
    public static final int SCREEN_BRIGHTNESS_FIELD_NUMBER = 11;
    public static final int TRACKING_AUTH_STATUS_FIELD_NUMBER = 8;
    public static final int VOLUME_FIELD_NUMBER = 7;
    private int bitField0_;
    private int currentUiTheme_;
    private long deviceUpTimeWithSleep_;
    private long deviceUpTimeWithoutSleep_;
    private boolean grayscaleEnabled_;
    private boolean invertColorsEnabled_;
    private int networkReachabilityFlags_;
    private boolean reduceMotionEnabled_;
    private double screenBrightness_;
    private int trackingAuthStatus_;
    private double volume_;
    private String currentRadioAccessTechnology_ = "";
    private InterfaceC11844ky0 nwPathInterfaces_ = AbstractC3086e.emptyProtobufList();
    private InterfaceC11844ky0 localeList_ = AbstractC3086e.emptyProtobufList();
    private String deviceName_ = "";
    private String preferredContentSizeCategory_ = "";

    static {
        C8577zY c8577zY = new C8577zY();
        DEFAULT_INSTANCE = c8577zY;
        AbstractC3086e.registerDefaultInstance(C8577zY.class, c8577zY);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0002\u0000\u0001ለ\u0000\u0002ဋ\u0001\u0003Ț\u0004Ț\u0005င\u0002\u0006ለ\u0003\u0007က\u0004\bင\u0005\tဂ\u0006\nဂ\u0007\u000bက\b\fဇ\t\rဇ\n\u000eဇ\u000b\u000fለ\f", new Object[]{"bitField0_", "currentRadioAccessTechnology_", "networkReachabilityFlags_", "nwPathInterfaces_", "localeList_", "currentUiTheme_", "deviceName_", "volume_", "trackingAuthStatus_", "deviceUpTimeWithSleep_", "deviceUpTimeWithoutSleep_", "screenBrightness_", "reduceMotionEnabled_", "grayscaleEnabled_", "invertColorsEnabled_", "preferredContentSizeCategory_"});
            case 3:
                return new C8577zY();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8577zY.class) {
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
