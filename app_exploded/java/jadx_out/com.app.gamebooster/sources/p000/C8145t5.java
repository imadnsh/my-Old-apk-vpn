package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: t5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8145t5 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_DATA_FIELD_NUMBER = 6;
    public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 5;
    public static final int AD_DATA_VERSION_FIELD_NUMBER = 7;
    public static final int CAMPAIGN_METADATA_FIELD_NUMBER = 9;
    private static final C8145t5 DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 8;
    public static final int IMPRESSION_CONFIGURATION_FIELD_NUMBER = 2;
    public static final int IMPRESSION_CONFIGURATION_VERSION_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int TRACKING_TOKEN_FIELD_NUMBER = 1;
    public static final int WEBVIEW_CONFIGURATION_FIELD_NUMBER = 4;
    private AbstractC8264us adDataRefreshToken_;
    private int adDataVersion_;
    private AbstractC8264us adData_;
    private int bitField0_;
    private C1582Xt campaignMetadata_;
    private L10 error_;
    private int impressionConfigurationVersion_;
    private AbstractC8264us impressionConfiguration_;
    private AbstractC8264us trackingToken_;
    private C12972rs2 webviewConfiguration_;

    static {
        C8145t5 c8145t5 = new C8145t5();
        DEFAULT_INSTANCE = c8145t5;
        AbstractC3086e.registerDefaultInstance(C8145t5.class, c8145t5);
    }

    public C8145t5() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.trackingToken_ = c8065rs;
        this.impressionConfiguration_ = c8065rs;
        this.adDataRefreshToken_ = c8065rs;
        this.adData_ = c8065rs;
    }

    /* renamed from: e */
    public static void m34553e(C8145t5 c8145t5, AbstractC8264us abstractC8264us) {
        c8145t5.getClass();
        c8145t5.trackingToken_ = abstractC8264us;
    }

    /* renamed from: f */
    public static void m34554f(C8145t5 c8145t5, AbstractC8264us abstractC8264us) {
        c8145t5.getClass();
        c8145t5.adDataRefreshToken_ = abstractC8264us;
    }

    /* renamed from: g */
    public static void m34555g(C8145t5 c8145t5, AbstractC8264us abstractC8264us) {
        c8145t5.getClass();
        c8145t5.adData_ = abstractC8264us;
    }

    /* renamed from: h */
    public static void m34556h(C8145t5 c8145t5, int i) {
        c8145t5.adDataVersion_ = i;
    }

    /* renamed from: i */
    public static void m34557i(C8145t5 c8145t5, L10 l10) {
        c8145t5.getClass();
        c8145t5.error_ = l10;
        c8145t5.bitField0_ |= 2;
    }

    /* renamed from: j */
    public static void m34558j(C8145t5 c8145t5, C1582Xt c1582Xt) {
        c8145t5.getClass();
        c8145t5.campaignMetadata_ = c1582Xt;
        c8145t5.bitField0_ |= 4;
    }

    /* renamed from: k */
    public static void m34559k(C8145t5 c8145t5, AbstractC8264us abstractC8264us) {
        c8145t5.getClass();
        c8145t5.impressionConfiguration_ = abstractC8264us;
    }

    /* renamed from: l */
    public static void m34560l(C8145t5 c8145t5, int i) {
        c8145t5.impressionConfigurationVersion_ = i;
    }

    /* renamed from: m */
    public static void m34561m(C8145t5 c8145t5, C12972rs2 c12972rs2) {
        c8145t5.getClass();
        c8145t5.webviewConfiguration_ = c12972rs2;
        c8145t5.bitField0_ |= 1;
    }

    /* renamed from: q */
    public static C8145t5 m34562q() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: x */
    public static C8079s5 m34563x() {
        return (C8079s5) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\n\u0002\n\u0003\u0004\u0004ဉ\u0000\u0005\n\u0006\n\u0007\u0004\bဉ\u0001\tဉ\u0002", new Object[]{"bitField0_", "trackingToken_", "impressionConfiguration_", "impressionConfigurationVersion_", "webviewConfiguration_", "adDataRefreshToken_", "adData_", "adDataVersion_", "error_", "campaignMetadata_"});
            case 3:
                return new C8145t5();
            case 4:
                return new C8079s5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8145t5.class) {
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

    /* renamed from: n */
    public final AbstractC8264us m34564n() {
        return this.adData_;
    }

    /* renamed from: o */
    public final AbstractC8264us m34565o() {
        return this.adDataRefreshToken_;
    }

    /* renamed from: p */
    public final C1582Xt m34566p() {
        C1582Xt c1582Xt = this.campaignMetadata_;
        return c1582Xt == null ? C1582Xt.m8284j() : c1582Xt;
    }

    /* renamed from: r */
    public final L10 m34567r() {
        L10 l10 = this.error_;
        return l10 == null ? L10.m4232f() : l10;
    }

    /* renamed from: s */
    public final AbstractC8264us m34568s() {
        return this.impressionConfiguration_;
    }

    /* renamed from: t */
    public final AbstractC8264us m34569t() {
        return this.trackingToken_;
    }

    /* renamed from: u */
    public final C12972rs2 m34570u() {
        C12972rs2 c12972rs2 = this.webviewConfiguration_;
        return c12972rs2 == null ? C12972rs2.m33989e() : c12972rs2;
    }

    /* renamed from: v */
    public final boolean m34571v() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: w */
    public final boolean m34572w() {
        return (this.bitField0_ & 2) != 0;
    }
}
