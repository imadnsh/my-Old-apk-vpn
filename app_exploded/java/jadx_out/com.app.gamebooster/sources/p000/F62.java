package p000;

import com.google.protobuf.AbstractC3086e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F62 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final F62 DEFAULT_INSTANCE;
    public static final int FORCE_CAMPAIGN_ID_FIELD_NUMBER = 1;
    public static final int FORCE_COUNTRY_FIELD_NUMBER = 2;
    public static final int FORCE_COUNTRY_SUBDIVISION_FIELD_NUMBER = 3;
    public static final int FORCE_EXCHANGE_TEST_MODE_FIELD_NUMBER = 4;
    public static final int FORCE_GEO_KEY_FIELD_NUMBER = 5;
    private static volatile InterfaceC9865Wl1 PARSER;
    private int bitField0_;
    private int forceExchangeTestMode_;
    private String forceCampaignId_ = "";
    private String forceCountry_ = "";
    private String forceCountrySubdivision_ = "";
    private String forceGeoKey_ = "";

    static {
        F62 f62 = new F62();
        DEFAULT_INSTANCE = f62;
        AbstractC3086e.registerDefaultInstance(F62.class, f62);
    }

    /* renamed from: e */
    public static void m2088e(F62 f62, int i) {
        f62.bitField0_ |= 8;
        f62.forceExchangeTestMode_ = i;
    }

    /* renamed from: g */
    public static E62 m2089g() {
        return (E62) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ဋ\u0003\u0005ለ\u0004", new Object[]{"bitField0_", "forceCampaignId_", "forceCountry_", "forceCountrySubdivision_", "forceExchangeTestMode_", "forceGeoKey_"});
            case 3:
                return new F62();
            case 4:
                return new E62(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (F62.class) {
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

    /* renamed from: f */
    public final boolean m2090f() {
        return (this.bitField0_ & 8) != 0;
    }
}
