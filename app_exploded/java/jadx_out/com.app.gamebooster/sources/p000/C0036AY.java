package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: AY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0036AY extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C0036AY DEFAULT_INSTANCE;
    public static final int NETWORK_DOWNLINK_FIELD_NUMBER = 1;
    public static final int NETWORK_EFFECTIVE_TYPE_FIELD_NUMBER = 2;
    public static final int NETWORK_RTT_FIELD_NUMBER = 3;
    public static final int NETWORK_SAVE_DATA_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PREFERS_COLOR_SCHEME_FIELD_NUMBER = 5;
    public static final int PREFERS_REDUCED_MOTION_FIELD_NUMBER = 6;
    private int bitField0_;
    private double networkDownlink_;
    private int networkRtt_;
    private boolean networkSaveData_;
    private boolean prefersReducedMotion_;
    private String networkEffectiveType_ = "";
    private String prefersColorScheme_ = "";

    static {
        C0036AY c0036ay = new C0036AY();
        DEFAULT_INSTANCE = c0036ay;
        AbstractC3086e.registerDefaultInstance(C0036AY.class, c0036ay);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001က\u0000\u0002ለ\u0001\u0003ဋ\u0002\u0004ဇ\u0003\u0005ለ\u0004\u0006ဇ\u0005", new Object[]{"bitField0_", "networkDownlink_", "networkEffectiveType_", "networkRtt_", "networkSaveData_", "prefersColorScheme_", "prefersReducedMotion_"});
            case 3:
                return new C0036AY();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C0036AY.class) {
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
