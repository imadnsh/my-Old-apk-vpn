package p000;

import androidx.media3.common.C1848C;
import com.google.protobuf.AbstractC3086e;

/* renamed from: w02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13648w02 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ANDROID_FINGERPRINT_FIELD_NUMBER = 3;
    public static final int API_LEVEL_FIELD_NUMBER = 1;
    public static final int APK_DEVELOPER_SIGNING_CERTIFICATE_HASH_FIELD_NUMBER = 5;
    public static final int APP_INSTALLER_FIELD_NUMBER = 4;
    public static final int BUILD_BOARD_FIELD_NUMBER = 6;
    public static final int BUILD_BOOTLOADER_FIELD_NUMBER = 13;
    public static final int BUILD_BRAND_FIELD_NUMBER = 7;
    public static final int BUILD_DEVICE_FIELD_NUMBER = 8;
    public static final int BUILD_DISPLAY_FIELD_NUMBER = 9;
    public static final int BUILD_FINGERPRINT_FIELD_NUMBER = 10;
    public static final int BUILD_HARDWARE_FIELD_NUMBER = 11;
    public static final int BUILD_HOST_FIELD_NUMBER = 12;
    public static final int BUILD_ID_FIELD_NUMBER = 15;
    public static final int BUILD_PRODUCT_FIELD_NUMBER = 14;
    private static final C13648w02 DEFAULT_INSTANCE;
    public static final int DISPLAY_SCREEN_DENSITY_FIELD_NUMBER = 20;
    public static final int EXTENSION_VERSION_FIELD_NUMBER = 16;
    public static final int JVM_MAX_MEMORY_FIELD_NUMBER = 21;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PHONE_TYPE_FIELD_NUMBER = 17;
    public static final int SIM_OPERATOR_FIELD_NUMBER = 18;
    public static final int TOTAL_DISK_SPACE_INTERNAL_FIELD_NUMBER = 19;
    public static final int VERSION_CODE_FIELD_NUMBER = 2;
    private int apiLevel_;
    private int bitField0_;
    private int displayScreenDensity_;
    private int extensionVersion_;
    private long jvmMaxMemory_;
    private int phoneType_;
    private long totalDiskSpaceInternal_;
    private int versionCode_;
    private String androidFingerprint_ = "";
    private String appInstaller_ = "";
    private String apkDeveloperSigningCertificateHash_ = "";
    private String buildBoard_ = "";
    private String buildBrand_ = "";
    private String buildDevice_ = "";
    private String buildDisplay_ = "";
    private String buildFingerprint_ = "";
    private String buildHardware_ = "";
    private String buildHost_ = "";
    private String buildBootloader_ = "";
    private String buildProduct_ = "";
    private String buildId_ = "";
    private String simOperator_ = "";

    static {
        C13648w02 c13648w02 = new C13648w02();
        DEFAULT_INSTANCE = c13648w02;
        AbstractC3086e.registerDefaultInstance(C13648w02.class, c13648w02);
    }

    /* renamed from: e */
    public static void m35275e(C13648w02 c13648w02, int i) {
        c13648w02.bitField0_ |= 1;
        c13648w02.apiLevel_ = i;
    }

    /* renamed from: f */
    public static void m35276f(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 16;
        c13648w02.apkDeveloperSigningCertificateHash_ = str;
    }

    /* renamed from: g */
    public static void m35277g(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 32;
        c13648w02.buildBoard_ = str;
    }

    /* renamed from: h */
    public static void m35278h(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 64;
        c13648w02.buildBrand_ = str;
    }

    /* renamed from: i */
    public static void m35279i(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 128;
        c13648w02.buildDevice_ = str;
    }

    /* renamed from: j */
    public static void m35280j(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 256;
        c13648w02.buildDisplay_ = str;
    }

    /* renamed from: k */
    public static void m35281k(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 512;
        c13648w02.buildFingerprint_ = str;
    }

    /* renamed from: l */
    public static void m35282l(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 1024;
        c13648w02.buildHardware_ = str;
    }

    /* renamed from: m */
    public static void m35283m(C13648w02 c13648w02, int i) {
        c13648w02.bitField0_ |= 2;
        c13648w02.versionCode_ = i;
    }

    /* renamed from: n */
    public static void m35284n(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 2048;
        c13648w02.buildHost_ = str;
    }

    /* renamed from: o */
    public static void m35285o(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 4096;
        c13648w02.buildBootloader_ = str;
    }

    /* renamed from: p */
    public static void m35286p(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 8192;
        c13648w02.buildProduct_ = str;
    }

    /* renamed from: q */
    public static void m35287q(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 16384;
        c13648w02.buildId_ = str;
    }

    /* renamed from: r */
    public static void m35288r(C13648w02 c13648w02, int i) {
        c13648w02.bitField0_ |= 32768;
        c13648w02.extensionVersion_ = i;
    }

    /* renamed from: s */
    public static void m35289s(C13648w02 c13648w02, int i) {
        c13648w02.bitField0_ |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        c13648w02.phoneType_ = i;
    }

    /* renamed from: t */
    public static void m35290t(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 131072;
        c13648w02.simOperator_ = str;
    }

    /* renamed from: u */
    public static void m35291u(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 4;
        c13648w02.androidFingerprint_ = str;
    }

    /* renamed from: v */
    public static void m35292v(C13648w02 c13648w02, long j) {
        c13648w02.bitField0_ |= 262144;
        c13648w02.totalDiskSpaceInternal_ = j;
    }

    /* renamed from: w */
    public static void m35293w(C13648w02 c13648w02, int i) {
        c13648w02.bitField0_ |= 524288;
        c13648w02.displayScreenDensity_ = i;
    }

    /* renamed from: x */
    public static void m35294x(C13648w02 c13648w02, long j) {
        c13648w02.bitField0_ |= 1048576;
        c13648w02.jvmMaxMemory_ = j;
    }

    /* renamed from: y */
    public static void m35295y(C13648w02 c13648w02, String str) {
        c13648w02.getClass();
        c13648w02.bitField0_ |= 8;
        c13648w02.appInstaller_ = str;
    }

    /* renamed from: z */
    public static C13485v02 m35296z() {
        return (C13485v02) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ለ\u0006\bለ\u0007\tለ\b\nለ\t\u000bለ\n\fለ\u000b\rለ\f\u000eለ\r\u000fለ\u000e\u0010ဋ\u000f\u0011င\u0010\u0012ለ\u0011\u0013ဂ\u0012\u0014ဋ\u0013\u0015ဂ\u0014", new Object[]{"bitField0_", "apiLevel_", "versionCode_", "androidFingerprint_", "appInstaller_", "apkDeveloperSigningCertificateHash_", "buildBoard_", "buildBrand_", "buildDevice_", "buildDisplay_", "buildFingerprint_", "buildHardware_", "buildHost_", "buildBootloader_", "buildProduct_", "buildId_", "extensionVersion_", "phoneType_", "simOperator_", "totalDiskSpaceInternal_", "displayScreenDensity_", "jvmMaxMemory_"});
            case 3:
                return new C13648w02();
            case 4:
                return new C13485v02(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C13648w02.class) {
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
