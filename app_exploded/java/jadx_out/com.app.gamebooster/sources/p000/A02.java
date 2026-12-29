package p000;

import androidx.media3.common.C1848C;
import com.google.protobuf.AbstractC3086e;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class A02 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ANDROID_FIELD_NUMBER = 19;
    public static final int APP_DEBUGGABLE_FIELD_NUMBER = 3;
    public static final int BUNDLE_ID_FIELD_NUMBER = 1;
    public static final int BUNDLE_VERSION_FIELD_NUMBER = 2;
    public static final int CPU_COUNT_FIELD_NUMBER = 17;
    public static final int CPU_MODEL_FIELD_NUMBER = 16;
    private static final A02 DEFAULT_INSTANCE;
    public static final int DEVICE_MAKE_FIELD_NUMBER = 6;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 7;
    public static final int GPU_MODEL_FIELD_NUMBER = 18;
    public static final int IOS_FIELD_NUMBER = 20;
    public static final int KEYBOARD_LANGUAGES_FIELD_NUMBER = 22;
    public static final int MADE_WITH_UNITY_FIELD_NUMBER = 21;
    public static final int OS_VERSION_FIELD_NUMBER = 5;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int ROOTED_FIELD_NUMBER = 4;
    public static final int SCREEN_DENSITY_FIELD_NUMBER = 9;
    public static final int SCREEN_HEIGHT_FIELD_NUMBER = 11;
    public static final int SCREEN_SIZE_FIELD_NUMBER = 12;
    public static final int SCREEN_WIDTH_FIELD_NUMBER = 10;
    public static final int STORES_FIELD_NUMBER = 13;
    public static final int TOTAL_DISK_SPACE_BYTES_FIELD_NUMBER = 23;
    public static final int TOTAL_DISK_SPACE_FIELD_NUMBER = 14;
    public static final int TOTAL_RAM_MEMORY_FIELD_NUMBER = 15;
    public static final int WEBVIEW_UA_FIELD_NUMBER = 8;
    public static final int WEB_FIELD_NUMBER = 24;
    private boolean appDebuggable_;
    private int bitField0_;
    private long cpuCount_;
    private boolean madeWithUnity_;
    private Object platformSpecific_;
    private boolean rooted_;
    private int screenDensity_;
    private int screenHeight_;
    private int screenSize_;
    private int screenWidth_;
    private long totalDiskSpaceBytes_;
    private long totalDiskSpace_;
    private long totalRamMemory_;
    private int platformSpecificCase_ = 0;
    private String bundleId_ = "";
    private String bundleVersion_ = "";
    private String osVersion_ = "";
    private String deviceMake_ = "";
    private String deviceModel_ = "";
    private String webviewUa_ = "";
    private InterfaceC11844ky0 stores_ = AbstractC3086e.emptyProtobufList();
    private String cpuModel_ = "";
    private String gpuModel_ = "";
    private InterfaceC11844ky0 keyboardLanguages_ = AbstractC3086e.emptyProtobufList();

    static {
        A02 a02 = new A02();
        DEFAULT_INSTANCE = a02;
        AbstractC3086e.registerDefaultInstance(A02.class, a02);
    }

    /* renamed from: A */
    public static void m31A(A02 a02, C13648w02 c13648w02) {
        a02.getClass();
        a02.platformSpecific_ = c13648w02;
        a02.platformSpecificCase_ = 19;
    }

    /* renamed from: D */
    public static C13811x02 m32D() {
        return (C13811x02) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: e */
    public static void m33e(A02 a02, String str) {
        a02.getClass();
        a02.bitField0_ |= 1;
        a02.bundleId_ = str;
    }

    /* renamed from: f */
    public static void m34f(A02 a02, String str) {
        a02.getClass();
        a02.bitField0_ |= 2;
        a02.bundleVersion_ = str;
    }

    /* renamed from: g */
    public static void m35g(A02 a02, boolean z) {
        a02.bitField0_ |= 4;
        a02.appDebuggable_ = z;
    }

    /* renamed from: h */
    public static void m36h(A02 a02, boolean z) {
        a02.bitField0_ |= 8;
        a02.rooted_ = z;
    }

    /* renamed from: i */
    public static void m37i(A02 a02, String str) {
        a02.getClass();
        a02.bitField0_ |= 16;
        a02.osVersion_ = str;
    }

    /* renamed from: j */
    public static void m38j(A02 a02, String str) {
        a02.getClass();
        a02.bitField0_ |= 32;
        a02.deviceMake_ = str;
    }

    /* renamed from: k */
    public static void m39k(A02 a02, String str) {
        a02.getClass();
        a02.bitField0_ |= 64;
        a02.deviceModel_ = str;
    }

    /* renamed from: l */
    public static void m40l(A02 a02, String str) {
        a02.getClass();
        a02.bitField0_ |= 128;
        a02.webviewUa_ = str;
    }

    /* renamed from: m */
    public static void m41m(A02 a02, int i) {
        a02.bitField0_ |= 256;
        a02.screenDensity_ = i;
    }

    /* renamed from: n */
    public static void m42n(A02 a02, int i) {
        a02.bitField0_ |= 512;
        a02.screenWidth_ = i;
    }

    /* renamed from: o */
    public static void m43o(A02 a02, int i) {
        a02.bitField0_ |= 1024;
        a02.screenHeight_ = i;
    }

    /* renamed from: p */
    public static void m44p(A02 a02, int i) {
        a02.bitField0_ |= 2048;
        a02.screenSize_ = i;
    }

    /* renamed from: q */
    public static void m45q(A02 a02, Iterable iterable) {
        InterfaceC11844ky0 interfaceC11844ky0 = a02.stores_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            a02.stores_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll(iterable, (List) a02.stores_);
    }

    /* renamed from: r */
    public static void m46r(A02 a02) {
        a02.getClass();
        a02.stores_ = AbstractC3086e.emptyProtobufList();
    }

    /* renamed from: s */
    public static void m47s(A02 a02, long j) {
        a02.bitField0_ |= 4096;
        a02.totalDiskSpace_ = j;
    }

    /* renamed from: t */
    public static void m48t(A02 a02, long j) {
        a02.bitField0_ |= 8192;
        a02.totalRamMemory_ = j;
    }

    /* renamed from: u */
    public static void m49u(A02 a02, String str) {
        a02.getClass();
        a02.bitField0_ |= 16384;
        a02.cpuModel_ = str;
    }

    /* renamed from: v */
    public static void m50v(A02 a02, long j) {
        a02.bitField0_ |= 32768;
        a02.cpuCount_ = j;
    }

    /* renamed from: w */
    public static void m51w(A02 a02, String str) {
        a02.getClass();
        a02.bitField0_ |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        a02.gpuModel_ = str;
    }

    /* renamed from: x */
    public static void m52x(A02 a02, boolean z) {
        a02.bitField0_ |= 131072;
        a02.madeWithUnity_ = z;
    }

    /* renamed from: y */
    public static void m53y(A02 a02, Iterable iterable) {
        InterfaceC11844ky0 interfaceC11844ky0 = a02.keyboardLanguages_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            a02.keyboardLanguages_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll(iterable, (List) a02.keyboardLanguages_);
    }

    /* renamed from: z */
    public static void m54z(A02 a02, long j) {
        a02.bitField0_ |= 262144;
        a02.totalDiskSpaceBytes_ = j;
    }

    /* renamed from: B */
    public final List m55B() {
        return this.keyboardLanguages_;
    }

    /* renamed from: C */
    public final List m56C() {
        return this.stores_;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0018\u0001\u0001\u0001\u0018\u0018\u0000\u0002\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ለ\u0006\bለ\u0007\tဋ\b\nဋ\t\u000bဋ\n\fဋ\u000b\rȚ\u000eဂ\f\u000fဂ\r\u0010ለ\u000e\u0011ဂ\u000f\u0012ለ\u0010\u0013<\u0000\u0014<\u0000\u0015ဇ\u0011\u0016Ț\u0017ဂ\u0012\u0018<\u0000", new Object[]{"platformSpecific_", "platformSpecificCase_", "bitField0_", "bundleId_", "bundleVersion_", "appDebuggable_", "rooted_", "osVersion_", "deviceMake_", "deviceModel_", "webviewUa_", "screenDensity_", "screenWidth_", "screenHeight_", "screenSize_", "stores_", "totalDiskSpace_", "totalRamMemory_", "cpuModel_", "cpuCount_", "gpuModel_", C13648w02.class, C13974y02.class, "madeWithUnity_", "keyboardLanguages_", "totalDiskSpaceBytes_", C14136z02.class});
            case 3:
                return new A02();
            case 4:
                return new C13811x02(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (A02.class) {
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
