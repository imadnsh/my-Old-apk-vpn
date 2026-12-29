package p000;

import com.google.protobuf.AbstractC3086e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M71 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int BLUETOOTH_FIELD_NUMBER = 1;
    public static final int CELLULAR_FIELD_NUMBER = 2;
    private static final M71 DEFAULT_INSTANCE;
    public static final int ETHERNET_FIELD_NUMBER = 3;
    public static final int LOWPAN_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SATELLITE_FIELD_NUMBER = 5;
    public static final int THREAD_FIELD_NUMBER = 6;
    public static final int USB_FIELD_NUMBER = 7;
    public static final int VPN_FIELD_NUMBER = 8;
    public static final int WIFI_AWARE_FIELD_NUMBER = 10;
    public static final int WIFI_FIELD_NUMBER = 9;
    private int bitField0_;
    private boolean bluetooth_;
    private boolean cellular_;
    private boolean ethernet_;
    private boolean lowpan_;
    private boolean satellite_;
    private boolean thread_;
    private boolean usb_;
    private boolean vpn_;
    private boolean wifiAware_;
    private boolean wifi_;

    static {
        M71 m71 = new M71();
        DEFAULT_INSTANCE = m71;
        AbstractC3086e.registerDefaultInstance(M71.class, m71);
    }

    /* renamed from: e */
    public static void m4636e(M71 m71, boolean z) {
        m71.bitField0_ |= 1;
        m71.bluetooth_ = z;
    }

    /* renamed from: f */
    public static void m4637f(M71 m71, boolean z) {
        m71.bitField0_ |= 128;
        m71.vpn_ = z;
    }

    /* renamed from: g */
    public static void m4638g(M71 m71, boolean z) {
        m71.bitField0_ |= 256;
        m71.wifi_ = z;
    }

    /* renamed from: h */
    public static void m4639h(M71 m71, boolean z) {
        m71.bitField0_ |= 512;
        m71.wifiAware_ = z;
    }

    /* renamed from: i */
    public static void m4640i(M71 m71, boolean z) {
        m71.bitField0_ |= 2;
        m71.cellular_ = z;
    }

    /* renamed from: j */
    public static void m4641j(M71 m71, boolean z) {
        m71.bitField0_ |= 4;
        m71.ethernet_ = z;
    }

    /* renamed from: k */
    public static void m4642k(M71 m71, boolean z) {
        m71.bitField0_ |= 8;
        m71.lowpan_ = z;
    }

    /* renamed from: l */
    public static L71 m4643l() {
        return (L71) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b\nဇ\t", new Object[]{"bitField0_", "bluetooth_", "cellular_", "ethernet_", "lowpan_", "satellite_", "thread_", "usb_", "vpn_", "wifi_", "wifiAware_"});
            case 3:
                return new M71();
            case 4:
                return new L71(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (M71.class) {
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
