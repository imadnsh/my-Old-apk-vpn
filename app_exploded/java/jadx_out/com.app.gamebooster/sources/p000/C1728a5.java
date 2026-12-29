package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: a5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1728a5 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 6;
    public static final int CAMPAIGN_STATE_FIELD_NUMBER = 4;
    private static final C1728a5 DEFAULT_INSTANCE;
    public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 3;
    public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 5;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SESSION_COUNTERS_FIELD_NUMBER = 1;
    public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 2;
    private AbstractC8264us adDataRefreshToken_;
    private int bitField0_;
    private C1982bu campaignState_;
    private C0102BY dynamicDeviceInfo_;
    private AbstractC8264us impressionOpportunityId_;
    private C11755kR1 sessionCounters_;
    private A02 staticDeviceInfo_;

    static {
        C1728a5 c1728a5 = new C1728a5();
        DEFAULT_INSTANCE = c1728a5;
        AbstractC3086e.registerDefaultInstance(C1728a5.class, c1728a5);
    }

    public C1728a5() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.impressionOpportunityId_ = c8065rs;
        this.adDataRefreshToken_ = c8065rs;
    }

    /* renamed from: e */
    public static void m9114e(C1728a5 c1728a5, C11755kR1 c11755kR1) {
        c1728a5.getClass();
        c1728a5.sessionCounters_ = c11755kR1;
        c1728a5.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m9115f(C1728a5 c1728a5, C1982bu c1982bu) {
        c1728a5.getClass();
        c1728a5.campaignState_ = c1982bu;
        c1728a5.bitField0_ |= 8;
    }

    /* renamed from: g */
    public static void m9116g(C1728a5 c1728a5, AbstractC8264us abstractC8264us) {
        c1728a5.getClass();
        c1728a5.impressionOpportunityId_ = abstractC8264us;
    }

    /* renamed from: h */
    public static void m9117h(C1728a5 c1728a5, AbstractC8264us abstractC8264us) {
        c1728a5.getClass();
        c1728a5.adDataRefreshToken_ = abstractC8264us;
    }

    /* renamed from: i */
    public static void m9118i(C1728a5 c1728a5, A02 a02) {
        c1728a5.getClass();
        c1728a5.staticDeviceInfo_ = a02;
        c1728a5.bitField0_ |= 2;
    }

    /* renamed from: j */
    public static void m9119j(C1728a5 c1728a5, C0102BY c0102by) {
        c1728a5.getClass();
        c1728a5.dynamicDeviceInfo_ = c0102by;
        c1728a5.bitField0_ |= 4;
    }

    /* renamed from: k */
    public static C1661Z4 m9120k() {
        return (C1661Z4) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\n\u0006\n", new Object[]{"bitField0_", "sessionCounters_", "staticDeviceInfo_", "dynamicDeviceInfo_", "campaignState_", "impressionOpportunityId_", "adDataRefreshToken_"});
            case 3:
                return new C1728a5();
            case 4:
                return new C1661Z4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C1728a5.class) {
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
