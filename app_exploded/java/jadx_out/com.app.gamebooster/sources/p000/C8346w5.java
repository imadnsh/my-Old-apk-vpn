package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: w5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8346w5 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_FORMAT_FIELD_NUMBER = 7;
    public static final int AD_UNIT_ID_FIELD_NUMBER = 5;
    public static final int COUNTRY_CODE_FIELD_NUMBER = 3;
    private static final C8346w5 DEFAULT_INSTANCE;
    public static final int EVENT_ID_FIELD_NUMBER = 1;
    public static final int NETWORK_NAME_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int REVENUE_FIELD_NUMBER = 2;
    public static final int THIRD_PARTY_AD_PLACEMENT_ID_FIELD_NUMBER = 6;
    private int adFormat_;
    private int bitField0_;
    private double revenue_;
    private AbstractC8264us eventId_ = AbstractC8264us.f58684b;
    private String countryCode_ = "";
    private String networkName_ = "";
    private String adUnitId_ = "";
    private String thirdPartyAdPlacementId_ = "";

    static {
        C8346w5 c8346w5 = new C8346w5();
        DEFAULT_INSTANCE = c8346w5;
        AbstractC3086e.registerDefaultInstance(C8346w5.class, c8346w5);
    }

    /* renamed from: e */
    public static void m35315e(C8346w5 c8346w5, AbstractC8264us abstractC8264us) {
        c8346w5.getClass();
        c8346w5.eventId_ = abstractC8264us;
    }

    /* renamed from: f */
    public static void m35316f(C8346w5 c8346w5, String str) {
        c8346w5.getClass();
        c8346w5.bitField0_ |= 8;
        c8346w5.adUnitId_ = str;
    }

    /* renamed from: g */
    public static void m35317g(C8346w5 c8346w5, String str) {
        c8346w5.getClass();
        c8346w5.bitField0_ |= 16;
        c8346w5.thirdPartyAdPlacementId_ = str;
    }

    /* renamed from: h */
    public static void m35318h(C8346w5 c8346w5, EnumC6473e5 enumC6473e5) {
        c8346w5.getClass();
        c8346w5.adFormat_ = enumC6473e5.getNumber();
    }

    /* renamed from: i */
    public static void m35319i(C8346w5 c8346w5, double d) {
        c8346w5.bitField0_ |= 1;
        c8346w5.revenue_ = d;
    }

    /* renamed from: j */
    public static void m35320j(C8346w5 c8346w5, String str) {
        c8346w5.getClass();
        c8346w5.bitField0_ |= 2;
        c8346w5.countryCode_ = str;
    }

    /* renamed from: k */
    public static void m35321k(C8346w5 c8346w5, String str) {
        c8346w5.getClass();
        c8346w5.bitField0_ |= 4;
        c8346w5.networkName_ = str;
    }

    /* renamed from: l */
    public static C8279v5 m35322l() {
        return (C8279v5) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\n\u0002က\u0000\u0003ለ\u0001\u0004ለ\u0002\u0005ለ\u0003\u0006ለ\u0004\u0007\f", new Object[]{"bitField0_", "eventId_", "revenue_", "countryCode_", "networkName_", "adUnitId_", "thirdPartyAdPlacementId_", "adFormat_"});
            case 3:
                return new C8346w5();
            case 4:
                return new C8279v5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8346w5.class) {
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
