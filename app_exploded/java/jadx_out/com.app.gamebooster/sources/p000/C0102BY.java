package p000;

import androidx.media3.common.C1848C;
import com.google.protobuf.AbstractC3086e;
import java.util.List;

/* renamed from: BY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0102BY extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ACCELEROMETER_SAMPLES_FIELD_NUMBER = 22;
    public static final int ANDROID_FIELD_NUMBER = 12;
    public static final int APP_ACTIVE_FIELD_NUMBER = 17;
    public static final int BATTERY_LEVEL_FIELD_NUMBER = 14;
    public static final int BATTERY_STATUS_FIELD_NUMBER = 15;
    public static final int CONNECTION_TYPE_FIELD_NUMBER = 16;
    private static final C0102BY DEFAULT_INSTANCE;
    public static final int FREE_DISK_SPACE_FIELD_NUMBER = 5;
    public static final int FREE_RAM_MEMORY_FIELD_NUMBER = 6;
    public static final int IOS_FIELD_NUMBER = 13;
    public static final int LANGUAGE_FIELD_NUMBER = 1;
    public static final int LIMITED_OPEN_AD_TRACKING_FIELD_NUMBER = 11;
    public static final int LIMITED_TRACKING_FIELD_NUMBER = 10;
    public static final int LOW_POWER_MODE_FIELD_NUMBER = 18;
    public static final int NETWORK_OPERATOR_FIELD_NUMBER = 2;
    public static final int NETWORK_OPERATOR_NAME_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SCREEN_HEIGHT_FIELD_NUMBER = 21;
    public static final int SCREEN_WIDTH_FIELD_NUMBER = 20;
    public static final int TIME_ZONE_FIELD_NUMBER = 8;
    public static final int TIME_ZONE_OFFSET_FIELD_NUMBER = 9;
    public static final int USER_ID_FIELD_NUMBER = 19;
    public static final int WEB_FIELD_NUMBER = 23;
    public static final int WIRED_HEADSET_FIELD_NUMBER = 7;
    private boolean appActive_;
    private double batteryLevel_;
    private int batteryStatus_;
    private int bitField0_;
    private int connectionType_;
    private long freeDiskSpace_;
    private long freeRamMemory_;
    private boolean limitedOpenAdTracking_;
    private boolean limitedTracking_;
    private boolean lowPowerMode_;
    private Object platformSpecific_;
    private int screenHeight_;
    private int screenWidth_;
    private long timeZoneOffset_;
    private boolean wiredHeadset_;
    private int platformSpecificCase_ = 0;
    private String language_ = "";
    private String networkOperator_ = "";
    private String networkOperatorName_ = "";
    private String timeZone_ = "";
    private String userId_ = "";
    private InterfaceC11844ky0 accelerometerSamples_ = AbstractC3086e.emptyProtobufList();

    static {
        C0102BY c0102by = new C0102BY();
        DEFAULT_INSTANCE = c0102by;
        AbstractC3086e.registerDefaultInstance(C0102BY.class, c0102by);
    }

    /* renamed from: e */
    public static void m667e(C0102BY c0102by, String str) {
        c0102by.getClass();
        c0102by.bitField0_ |= 1;
        c0102by.language_ = str;
    }

    /* renamed from: f */
    public static void m668f(C0102BY c0102by, String str) {
        c0102by.getClass();
        c0102by.bitField0_ |= 2;
        c0102by.networkOperator_ = str;
    }

    /* renamed from: g */
    public static void m669g(C0102BY c0102by, String str) {
        c0102by.getClass();
        c0102by.bitField0_ |= 4;
        c0102by.networkOperatorName_ = str;
    }

    /* renamed from: h */
    public static void m670h(C0102BY c0102by, long j) {
        c0102by.bitField0_ |= 8;
        c0102by.freeDiskSpace_ = j;
    }

    /* renamed from: i */
    public static void m671i(C0102BY c0102by, long j) {
        c0102by.bitField0_ |= 16;
        c0102by.freeRamMemory_ = j;
    }

    /* renamed from: j */
    public static void m672j(C0102BY c0102by, boolean z) {
        c0102by.bitField0_ |= 32;
        c0102by.wiredHeadset_ = z;
    }

    /* renamed from: k */
    public static void m673k(C0102BY c0102by, String str) {
        c0102by.getClass();
        c0102by.bitField0_ |= 64;
        c0102by.timeZone_ = str;
    }

    /* renamed from: l */
    public static void m674l(C0102BY c0102by, long j) {
        c0102by.bitField0_ |= 128;
        c0102by.timeZoneOffset_ = j;
    }

    /* renamed from: m */
    public static void m675m(C0102BY c0102by, boolean z) {
        c0102by.bitField0_ |= 256;
        c0102by.limitedTracking_ = z;
    }

    /* renamed from: n */
    public static void m676n(C0102BY c0102by, boolean z) {
        c0102by.bitField0_ |= 512;
        c0102by.limitedOpenAdTracking_ = z;
    }

    /* renamed from: o */
    public static void m677o(C0102BY c0102by, double d) {
        c0102by.bitField0_ |= 1024;
        c0102by.batteryLevel_ = d;
    }

    /* renamed from: p */
    public static void m678p(C0102BY c0102by, int i) {
        c0102by.bitField0_ |= 2048;
        c0102by.batteryStatus_ = i;
    }

    /* renamed from: q */
    public static void m679q(C0102BY c0102by, EnumC8309vY enumC8309vY) {
        c0102by.getClass();
        c0102by.connectionType_ = enumC8309vY.getNumber();
        c0102by.bitField0_ |= 4096;
    }

    /* renamed from: r */
    public static void m680r(C0102BY c0102by, boolean z) {
        c0102by.bitField0_ |= 8192;
        c0102by.appActive_ = z;
    }

    /* renamed from: s */
    public static void m681s(C0102BY c0102by, boolean z) {
        c0102by.bitField0_ |= 16384;
        c0102by.lowPowerMode_ = z;
    }

    /* renamed from: t */
    public static void m682t(C0102BY c0102by, int i) {
        c0102by.bitField0_ |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        c0102by.screenWidth_ = i;
    }

    /* renamed from: u */
    public static void m683u(C0102BY c0102by, int i) {
        c0102by.bitField0_ |= 131072;
        c0102by.screenHeight_ = i;
    }

    /* renamed from: v */
    public static void m684v(C0102BY c0102by, Iterable iterable) {
        InterfaceC11844ky0 interfaceC11844ky0 = c0102by.accelerometerSamples_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            c0102by.accelerometerSamples_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll(iterable, (List) c0102by.accelerometerSamples_);
    }

    /* renamed from: w */
    public static void m685w(C0102BY c0102by, C8444xY c8444xY) {
        c0102by.getClass();
        c0102by.platformSpecific_ = c8444xY;
        c0102by.platformSpecificCase_ = 12;
    }

    /* renamed from: y */
    public static C8512yY m686y() {
        return (C8512yY) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0016\u0001\u0001\u0001\u0017\u0016\u0000\u0001\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0005ဂ\u0003\u0006ဂ\u0004\u0007ဇ\u0005\bለ\u0006\tဂ\u0007\nဇ\b\u000bဇ\t\f<\u0000\r<\u0000\u000eက\n\u000fင\u000b\u0010ဌ\f\u0011ဇ\r\u0012ဇ\u000e\u0013ለ\u000f\u0014ဋ\u0010\u0015ဋ\u0011\u0016\u001b\u0017<\u0000", new Object[]{"platformSpecific_", "platformSpecificCase_", "bitField0_", "language_", "networkOperator_", "networkOperatorName_", "freeDiskSpace_", "freeRamMemory_", "wiredHeadset_", "timeZone_", "timeZoneOffset_", "limitedTracking_", "limitedOpenAdTracking_", C8444xY.class, C8577zY.class, "batteryLevel_", "batteryStatus_", "connectionType_", "appActive_", "lowPowerMode_", "userId_", "screenWidth_", "screenHeight_", "accelerometerSamples_", C8243uY.class, C0036AY.class});
            case 3:
                return new C0102BY();
            case 4:
                return new C8512yY(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C0102BY.class) {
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

    /* renamed from: x */
    public final List m687x() {
        return this.accelerometerSamples_;
    }
}
