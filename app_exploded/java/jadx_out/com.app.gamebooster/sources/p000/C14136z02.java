package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: z02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14136z02 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int BROWSER_FIELD_NUMBER = 1;
    public static final int BROWSER_VERSION_FIELD_NUMBER = 2;
    private static final C14136z02 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int USER_AGENT_DATA_MOBILE_FIELD_NUMBER = 4;
    public static final int USER_AGENT_DATA_PLATFORM_FIELD_NUMBER = 3;
    public static final int WEBGL_RENDERER_FIELD_NUMBER = 6;
    public static final int WEBGL_VENDOR_FIELD_NUMBER = 5;
    private int bitField0_;
    private boolean userAgentDataMobile_;
    private String browser_ = "";
    private String browserVersion_ = "";
    private String userAgentDataPlatform_ = "";
    private String webglVendor_ = "";
    private String webglRenderer_ = "";

    static {
        C14136z02 c14136z02 = new C14136z02();
        DEFAULT_INSTANCE = c14136z02;
        AbstractC3086e.registerDefaultInstance(C14136z02.class, c14136z02);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ဇ\u0003\u0005ለ\u0004\u0006ለ\u0005", new Object[]{"bitField0_", "browser_", "browserVersion_", "userAgentDataPlatform_", "userAgentDataMobile_", "webglVendor_", "webglRenderer_"});
            case 3:
                return new C14136z02();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C14136z02.class) {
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
