package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.Collections;
import java.util.Map;

/* renamed from: o5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7782o5 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_FORMAT_FIELD_NUMBER = 13;
    public static final int AD_REQUEST_TYPE_FIELD_NUMBER = 11;
    public static final int BANNER_SIZE_FIELD_NUMBER = 12;
    public static final int CAMPAIGN_STATE_FIELD_NUMBER = 4;
    private static final C7782o5 DEFAULT_INSTANCE;
    public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 3;
    public static final int EXTERNAL_USER_IDENTIFIER_FIELD_NUMBER = 17;
    public static final int EXTRAS_FIELD_NUMBER = 15;
    public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 5;
    public static final int MEDIATION_AD_UNIT_ID_FIELD_NUMBER = 14;
    public static final int MEDIATION_INFO_FIELD_NUMBER = 16;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PLACEMENT_ID_FIELD_NUMBER = 6;
    public static final int REQUEST_IMPRESSION_CONFIGURATION_FIELD_NUMBER = 7;
    public static final int SCAR_SIGNAL_FIELD_NUMBER = 8;
    public static final int SESSION_COUNTERS_FIELD_NUMBER = 1;
    public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 2;
    public static final int TCF_FIELD_NUMBER = 10;
    public static final int WEBVIEW_VERSION_FIELD_NUMBER = 9;
    private int adFormat_;
    private int adRequestType_;
    private C8002r5 bannerSize_;
    private int bitField0_;
    private C1982bu campaignState_;
    private C0102BY dynamicDeviceInfo_;
    private String externalUserIdentifier_;
    private QV0 extras_ = QV0.f12502b;
    private AbstractC8264us impressionOpportunityId_;
    private String mediationAdUnitId_;
    private MY0 mediationInfo_;
    private String placementId_;
    private boolean requestImpressionConfiguration_;
    private AbstractC8264us scarSignal_;
    private C11755kR1 sessionCounters_;
    private A02 staticDeviceInfo_;
    private AbstractC8264us tcf_;
    private int webviewVersion_;

    static {
        C7782o5 c7782o5 = new C7782o5();
        DEFAULT_INSTANCE = c7782o5;
        AbstractC3086e.registerDefaultInstance(C7782o5.class, c7782o5);
    }

    public C7782o5() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.impressionOpportunityId_ = c8065rs;
        this.placementId_ = "";
        this.scarSignal_ = c8065rs;
        this.tcf_ = c8065rs;
        this.mediationAdUnitId_ = "";
        this.externalUserIdentifier_ = "";
    }

    /* renamed from: e */
    public static void m32913e(C7782o5 c7782o5, A02 a02) {
        c7782o5.getClass();
        c7782o5.staticDeviceInfo_ = a02;
        c7782o5.bitField0_ |= 2;
    }

    /* renamed from: f */
    public static void m32914f(C7782o5 c7782o5, C0102BY c0102by) {
        c7782o5.getClass();
        c7782o5.dynamicDeviceInfo_ = c0102by;
        c7782o5.bitField0_ |= 4;
    }

    /* renamed from: g */
    public static void m32915g(C7782o5 c7782o5, C1982bu c1982bu) {
        c7782o5.getClass();
        c7782o5.campaignState_ = c1982bu;
        c7782o5.bitField0_ |= 8;
    }

    /* renamed from: h */
    public static void m32916h(C7782o5 c7782o5, AbstractC8264us abstractC8264us) {
        c7782o5.getClass();
        c7782o5.impressionOpportunityId_ = abstractC8264us;
    }

    /* renamed from: i */
    public static void m32917i(C7782o5 c7782o5, String str) {
        c7782o5.getClass();
        c7782o5.placementId_ = str;
    }

    /* renamed from: j */
    public static void m32918j(C7782o5 c7782o5) {
        c7782o5.requestImpressionConfiguration_ = true;
    }

    /* renamed from: k */
    public static void m32919k(C7782o5 c7782o5, int i) {
        c7782o5.bitField0_ |= 16;
        c7782o5.webviewVersion_ = i;
    }

    /* renamed from: l */
    public static void m32920l(C7782o5 c7782o5, C8065rs c8065rs) {
        c7782o5.getClass();
        c7782o5.bitField0_ |= 32;
        c7782o5.tcf_ = c8065rs;
    }

    /* renamed from: m */
    public static void m32921m(C7782o5 c7782o5, EnumC7867p5 enumC7867p5) {
        c7782o5.getClass();
        c7782o5.adRequestType_ = enumC7867p5.getNumber();
        c7782o5.bitField0_ |= 64;
    }

    /* renamed from: n */
    public static void m32922n(C7782o5 c7782o5, C8002r5 c8002r5) {
        c7782o5.getClass();
        c7782o5.bannerSize_ = c8002r5;
        c7782o5.bitField0_ |= 128;
    }

    /* renamed from: o */
    public static void m32923o(C7782o5 c7782o5, EnumC6473e5 enumC6473e5) {
        c7782o5.getClass();
        c7782o5.adFormat_ = enumC6473e5.getNumber();
        c7782o5.bitField0_ |= 256;
    }

    /* renamed from: p */
    public static void m32924p(C7782o5 c7782o5, String str) {
        c7782o5.getClass();
        str.getClass();
        c7782o5.bitField0_ |= 512;
        c7782o5.mediationAdUnitId_ = str;
    }

    /* renamed from: q */
    public static QV0 m32925q(C7782o5 c7782o5) {
        QV0 qv0 = c7782o5.extras_;
        if (!qv0.f12503a) {
            c7782o5.extras_ = qv0.m6048c();
        }
        return c7782o5.extras_;
    }

    /* renamed from: r */
    public static void m32926r(C7782o5 c7782o5, MY0 my0) {
        c7782o5.getClass();
        c7782o5.mediationInfo_ = my0;
        c7782o5.bitField0_ |= 1024;
    }

    /* renamed from: s */
    public static void m32927s(C7782o5 c7782o5, String str) {
        c7782o5.getClass();
        c7782o5.bitField0_ |= 2048;
        c7782o5.externalUserIdentifier_ = str;
    }

    /* renamed from: t */
    public static void m32928t(C7782o5 c7782o5, C11755kR1 c11755kR1) {
        c7782o5.getClass();
        c7782o5.sessionCounters_ = c11755kR1;
        c7782o5.bitField0_ |= 1;
    }

    /* renamed from: w */
    public static C7653m5 m32929w() {
        return (C7653m5) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0011\u0000\u0001\u0001\u0011\u0011\u0001\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\n\u0006Ȉ\u0007\u0007\b\n\tင\u0004\nည\u0005\u000bဌ\u0006\fဉ\u0007\rဌ\b\u000eለ\t\u000f2\u0010ဉ\n\u0011ለ\u000b", new Object[]{"bitField0_", "sessionCounters_", "staticDeviceInfo_", "dynamicDeviceInfo_", "campaignState_", "impressionOpportunityId_", "placementId_", "requestImpressionConfiguration_", "scarSignal_", "webviewVersion_", "tcf_", "adRequestType_", "bannerSize_", "adFormat_", "mediationAdUnitId_", "extras_", AbstractC7716n5.f52936a, "mediationInfo_", "externalUserIdentifier_"});
            case 3:
                return new C7782o5();
            case 4:
                return new C7653m5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C7782o5.class) {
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

    /* renamed from: u */
    public final Map m32930u() {
        return Collections.unmodifiableMap(this.extras_);
    }

    /* renamed from: v */
    public final String m32931v() {
        return this.mediationAdUnitId_;
    }
}
