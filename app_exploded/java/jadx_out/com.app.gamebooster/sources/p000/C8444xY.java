package p000;

import androidx.media3.common.C1848C;
import com.google.protobuf.AbstractC3086e;

/* renamed from: xY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8444xY extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ACCESSIBILITY_DISPLAY_DALTONIZER_FIELD_NUMBER = 22;
    public static final int ADB_ENABLED_FIELD_NUMBER = 5;
    public static final int AIRPLANE_MODE_FIELD_NUMBER = 11;
    public static final int ANIMATOR_SCALE_FIELD_NUMBER = 21;
    public static final int CHARGING_TYPE_FIELD_NUMBER = 15;
    private static final C8444xY DEFAULT_INSTANCE;
    public static final int DEVICE_ELAPSED_REALTIME_FIELD_NUMBER = 10;
    public static final int DEVICE_UP_TIME_FIELD_NUMBER = 9;
    public static final int DISPLAY_INVERSION_ENABLED_FIELD_NUMBER = 23;
    public static final int FONT_SCALE_FIELD_NUMBER = 20;
    public static final int FREE_DISK_SPACE_INTERNAL_FIELD_NUMBER = 16;
    public static final int JVM_FREE_MEMORY_FIELD_NUMBER = 18;
    public static final int JVM_TOTAL_MEMORY_FIELD_NUMBER = 19;
    public static final int MAX_VOLUME_FIELD_NUMBER = 8;
    public static final int NETWORK_CAPABILITY_TRANSPORTS_FIELD_NUMBER = 14;
    public static final int NETWORK_CONNECTED_FIELD_NUMBER = 1;
    public static final int NETWORK_METERED_FIELD_NUMBER = 3;
    public static final int NETWORK_TYPE_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SCREEN_BRIGHTNESS_FIELD_NUMBER = 17;
    public static final int SD_CARD_PRESENT_FIELD_NUMBER = 13;
    public static final int STAY_ON_WHILE_PLUGGED_IN_FIELD_NUMBER = 12;
    public static final int TELEPHONY_MANAGER_NETWORK_TYPE_FIELD_NUMBER = 4;
    public static final int USB_CONNECTED_FIELD_NUMBER = 6;
    public static final int VOLUME_FIELD_NUMBER = 7;
    private int accessibilityDisplayDaltonizer_;
    private boolean adbEnabled_;
    private boolean airplaneMode_;
    private float animatorScale_;
    private int bitField0_;
    private int chargingType_;
    private long deviceElapsedRealtime_;
    private long deviceUpTime_;
    private boolean displayInversionEnabled_;
    private float fontScale_;
    private long freeDiskSpaceInternal_;
    private long jvmFreeMemory_;
    private long jvmTotalMemory_;
    private double maxVolume_;
    private M71 networkCapabilityTransports_;
    private boolean networkConnected_;
    private boolean networkMetered_;
    private int networkType_;
    private double screenBrightness_;
    private boolean sdCardPresent_;
    private boolean stayOnWhilePluggedIn_;
    private int telephonyManagerNetworkType_;
    private boolean usbConnected_;
    private double volume_;

    static {
        C8444xY c8444xY = new C8444xY();
        DEFAULT_INSTANCE = c8444xY;
        AbstractC3086e.registerDefaultInstance(C8444xY.class, c8444xY);
    }

    /* renamed from: A */
    public static void m35774A(C8444xY c8444xY, boolean z) {
        c8444xY.bitField0_ |= 4194304;
        c8444xY.displayInversionEnabled_ = z;
    }

    /* renamed from: B */
    public static C8375wY m35775B() {
        return (C8375wY) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: e */
    public static void m35776e(C8444xY c8444xY, boolean z) {
        c8444xY.bitField0_ |= 1;
        c8444xY.networkConnected_ = z;
    }

    /* renamed from: f */
    public static void m35777f(C8444xY c8444xY, int i) {
        c8444xY.bitField0_ |= 2;
        c8444xY.networkType_ = i;
    }

    /* renamed from: g */
    public static void m35778g(C8444xY c8444xY, boolean z) {
        c8444xY.bitField0_ |= 4;
        c8444xY.networkMetered_ = z;
    }

    /* renamed from: h */
    public static void m35779h(C8444xY c8444xY, int i) {
        c8444xY.bitField0_ |= 8;
        c8444xY.telephonyManagerNetworkType_ = i;
    }

    /* renamed from: i */
    public static void m35780i(C8444xY c8444xY, boolean z) {
        c8444xY.bitField0_ |= 16;
        c8444xY.adbEnabled_ = z;
    }

    /* renamed from: j */
    public static void m35781j(C8444xY c8444xY, boolean z) {
        c8444xY.bitField0_ |= 32;
        c8444xY.usbConnected_ = z;
    }

    /* renamed from: k */
    public static void m35782k(C8444xY c8444xY, double d) {
        c8444xY.bitField0_ |= 64;
        c8444xY.volume_ = d;
    }

    /* renamed from: l */
    public static void m35783l(C8444xY c8444xY, double d) {
        c8444xY.bitField0_ |= 128;
        c8444xY.maxVolume_ = d;
    }

    /* renamed from: m */
    public static void m35784m(C8444xY c8444xY, long j) {
        c8444xY.bitField0_ |= 256;
        c8444xY.deviceUpTime_ = j;
    }

    /* renamed from: n */
    public static void m35785n(C8444xY c8444xY, long j) {
        c8444xY.bitField0_ |= 512;
        c8444xY.deviceElapsedRealtime_ = j;
    }

    /* renamed from: o */
    public static void m35786o(C8444xY c8444xY, boolean z) {
        c8444xY.bitField0_ |= 1024;
        c8444xY.airplaneMode_ = z;
    }

    /* renamed from: p */
    public static void m35787p(C8444xY c8444xY, boolean z) {
        c8444xY.bitField0_ |= 2048;
        c8444xY.stayOnWhilePluggedIn_ = z;
    }

    /* renamed from: q */
    public static void m35788q(C8444xY c8444xY, boolean z) {
        c8444xY.bitField0_ |= 4096;
        c8444xY.sdCardPresent_ = z;
    }

    /* renamed from: r */
    public static void m35789r(C8444xY c8444xY, M71 m71) {
        c8444xY.getClass();
        c8444xY.networkCapabilityTransports_ = m71;
        c8444xY.bitField0_ |= 8192;
    }

    /* renamed from: s */
    public static void m35790s(C8444xY c8444xY, int i) {
        c8444xY.bitField0_ |= 16384;
        c8444xY.chargingType_ = i;
    }

    /* renamed from: t */
    public static void m35791t(C8444xY c8444xY, long j) {
        c8444xY.bitField0_ |= 32768;
        c8444xY.freeDiskSpaceInternal_ = j;
    }

    /* renamed from: u */
    public static void m35792u(C8444xY c8444xY, double d) {
        c8444xY.bitField0_ |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        c8444xY.screenBrightness_ = d;
    }

    /* renamed from: v */
    public static void m35793v(C8444xY c8444xY, long j) {
        c8444xY.bitField0_ |= 131072;
        c8444xY.jvmFreeMemory_ = j;
    }

    /* renamed from: w */
    public static void m35794w(C8444xY c8444xY, long j) {
        c8444xY.bitField0_ |= 262144;
        c8444xY.jvmTotalMemory_ = j;
    }

    /* renamed from: x */
    public static void m35795x(C8444xY c8444xY, float f) {
        c8444xY.bitField0_ |= 524288;
        c8444xY.fontScale_ = f;
    }

    /* renamed from: y */
    public static void m35796y(C8444xY c8444xY, float f) {
        c8444xY.bitField0_ |= 1048576;
        c8444xY.animatorScale_ = f;
    }

    /* renamed from: z */
    public static void m35797z(C8444xY c8444xY, int i) {
        c8444xY.bitField0_ |= 2097152;
        c8444xY.accessibilityDisplayDaltonizer_ = i;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001\u0003ဇ\u0002\u0004င\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007က\u0006\bက\u0007\tဂ\b\nဂ\t\u000bဇ\n\fဇ\u000b\rဇ\f\u000eဉ\r\u000fင\u000e\u0010ဂ\u000f\u0011က\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ခ\u0013\u0015ခ\u0014\u0016င\u0015\u0017ဇ\u0016", new Object[]{"bitField0_", "networkConnected_", "networkType_", "networkMetered_", "telephonyManagerNetworkType_", "adbEnabled_", "usbConnected_", "volume_", "maxVolume_", "deviceUpTime_", "deviceElapsedRealtime_", "airplaneMode_", "stayOnWhilePluggedIn_", "sdCardPresent_", "networkCapabilityTransports_", "chargingType_", "freeDiskSpaceInternal_", "screenBrightness_", "jvmFreeMemory_", "jvmTotalMemory_", "fontScale_", "animatorScale_", "accessibilityDisplayDaltonizer_", "displayInversionEnabled_"});
            case 3:
                return new C8444xY();
            case 4:
                return new C8375wY(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8444xY.class) {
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
