package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: y5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8479y5 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_REVENUE_DATA_FIELD_NUMBER = 3;
    public static final int AD_REVENUE_ORIGIN_FIELD_NUMBER = 5;
    private static final C8479y5 DEFAULT_INSTANCE;
    public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 2;
    public static final int MEDIATION_PROVIDER_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 1;
    private C8346w5 adRevenueData_;
    private int adRevenueOrigin_;
    private int bitField0_;
    private C0102BY dynamicDeviceInfo_;
    private int mediationProvider_;
    private A02 staticDeviceInfo_;

    static {
        C8479y5 c8479y5 = new C8479y5();
        DEFAULT_INSTANCE = c8479y5;
        AbstractC3086e.registerDefaultInstance(C8479y5.class, c8479y5);
    }

    /* renamed from: e */
    public static void m35975e(C8479y5 c8479y5, A02 a02) {
        c8479y5.getClass();
        c8479y5.staticDeviceInfo_ = a02;
        c8479y5.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m35976f(C8479y5 c8479y5, C0102BY c0102by) {
        c8479y5.getClass();
        c8479y5.dynamicDeviceInfo_ = c0102by;
        c8479y5.bitField0_ |= 2;
    }

    /* renamed from: g */
    public static void m35977g(C8479y5 c8479y5, C8346w5 c8346w5) {
        c8479y5.getClass();
        c8479y5.adRevenueData_ = c8346w5;
        c8479y5.bitField0_ |= 4;
    }

    /* renamed from: h */
    public static void m35978h(C8479y5 c8479y5, EnumC1388Ux enumC1388Ux) {
        c8479y5.getClass();
        c8479y5.mediationProvider_ = enumC1388Ux.getNumber();
    }

    /* renamed from: i */
    public static void m35979i(C8479y5 c8479y5, EnumC8547z5 enumC8547z5) {
        c8479y5.getClass();
        c8479y5.adRevenueOrigin_ = enumC8547z5.getNumber();
    }

    /* renamed from: j */
    public static C8415x5 m35980j() {
        return (C8415x5) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004\f\u0005\f", new Object[]{"bitField0_", "staticDeviceInfo_", "dynamicDeviceInfo_", "adRevenueData_", "mediationProvider_", "adRevenueOrigin_"});
            case 3:
                return new C8479y5();
            case 4:
                return new C8415x5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8479y5.class) {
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
