package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: sg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13098sg1 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ADDITIONAL_DATA_FIELD_NUMBER = 5;
    public static final int AD_FORMAT_FIELD_NUMBER = 11;
    public static final int CAMPAIGN_STATE_FIELD_NUMBER = 10;
    private static final C13098sg1 DEFAULT_INSTANCE;
    public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 9;
    public static final int EVENT_ID_FIELD_NUMBER = 1;
    public static final int EVENT_TYPE_FIELD_NUMBER = 2;
    public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SESSION_COUNTERS_FIELD_NUMBER = 7;
    public static final int SID_FIELD_NUMBER = 6;
    public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 8;
    public static final int TRACKING_TOKEN_FIELD_NUMBER = 4;
    private int adFormat_;
    private AbstractC8264us additionalData_;
    private int bitField0_;
    private C1982bu campaignState_;
    private C0102BY dynamicDeviceInfo_;
    private AbstractC8264us eventId_;
    private int eventType_;
    private AbstractC8264us impressionOpportunityId_;
    private C11755kR1 sessionCounters_;
    private String sid_;
    private A02 staticDeviceInfo_;
    private AbstractC8264us trackingToken_;

    static {
        C13098sg1 c13098sg1 = new C13098sg1();
        DEFAULT_INSTANCE = c13098sg1;
        AbstractC3086e.registerDefaultInstance(C13098sg1.class, c13098sg1);
    }

    public C13098sg1() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.eventId_ = c8065rs;
        this.impressionOpportunityId_ = c8065rs;
        this.trackingToken_ = c8065rs;
        this.additionalData_ = c8065rs;
        this.sid_ = "";
    }

    /* renamed from: e */
    public static void m34313e(C13098sg1 c13098sg1, AbstractC8264us abstractC8264us) {
        c13098sg1.getClass();
        c13098sg1.eventId_ = abstractC8264us;
    }

    /* renamed from: f */
    public static void m34314f(C13098sg1 c13098sg1, EnumC13261tg1 enumC13261tg1) {
        c13098sg1.getClass();
        c13098sg1.eventType_ = enumC13261tg1.getNumber();
    }

    /* renamed from: g */
    public static void m34315g(C13098sg1 c13098sg1, AbstractC8264us abstractC8264us) {
        c13098sg1.getClass();
        c13098sg1.impressionOpportunityId_ = abstractC8264us;
    }

    /* renamed from: h */
    public static void m34316h(C13098sg1 c13098sg1, AbstractC8264us abstractC8264us) {
        c13098sg1.getClass();
        c13098sg1.trackingToken_ = abstractC8264us;
    }

    /* renamed from: i */
    public static void m34317i(C13098sg1 c13098sg1, AbstractC8264us abstractC8264us) {
        c13098sg1.getClass();
        c13098sg1.additionalData_ = abstractC8264us;
    }

    /* renamed from: j */
    public static void m34318j(C13098sg1 c13098sg1, String str) {
        c13098sg1.getClass();
        c13098sg1.sid_ = str;
    }

    /* renamed from: k */
    public static void m34319k(C13098sg1 c13098sg1, C11755kR1 c11755kR1) {
        c13098sg1.getClass();
        c13098sg1.sessionCounters_ = c11755kR1;
        c13098sg1.bitField0_ |= 1;
    }

    /* renamed from: l */
    public static void m34320l(C13098sg1 c13098sg1, A02 a02) {
        c13098sg1.getClass();
        c13098sg1.staticDeviceInfo_ = a02;
        c13098sg1.bitField0_ |= 2;
    }

    /* renamed from: m */
    public static void m34321m(C13098sg1 c13098sg1, C0102BY c0102by) {
        c13098sg1.getClass();
        c13098sg1.dynamicDeviceInfo_ = c0102by;
        c13098sg1.bitField0_ |= 4;
    }

    /* renamed from: n */
    public static void m34322n(C13098sg1 c13098sg1, C1982bu c1982bu) {
        c13098sg1.getClass();
        c13098sg1.campaignState_ = c1982bu;
        c13098sg1.bitField0_ |= 8;
    }

    /* renamed from: o */
    public static void m34323o(C13098sg1 c13098sg1, EnumC6473e5 enumC6473e5) {
        c13098sg1.getClass();
        c13098sg1.adFormat_ = enumC6473e5.getNumber();
        c13098sg1.bitField0_ |= 16;
    }

    /* renamed from: p */
    public static C12935rg1 m34324p() {
        return (C12935rg1) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001\n\u0002\f\u0003\n\u0004\n\u0005\n\u0006Ȉ\u0007ဉ\u0000\bဉ\u0001\tဉ\u0002\nဉ\u0003\u000bဌ\u0004", new Object[]{"bitField0_", "eventId_", "eventType_", "impressionOpportunityId_", "trackingToken_", "additionalData_", "sid_", "sessionCounters_", "staticDeviceInfo_", "dynamicDeviceInfo_", "campaignState_", "adFormat_"});
            case 3:
                return new C13098sg1();
            case 4:
                return new C12935rg1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C13098sg1.class) {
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
