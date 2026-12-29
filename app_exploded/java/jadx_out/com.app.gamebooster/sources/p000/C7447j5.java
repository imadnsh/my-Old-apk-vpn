package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: j5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7447j5 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_DATA_FIELD_NUMBER = 7;
    public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 5;
    public static final int AD_DATA_VERSION_FIELD_NUMBER = 8;
    public static final int CAMPAIGN_METADATA_FIELD_NUMBER = 9;
    private static final C7447j5 DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 6;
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
        C7447j5 c7447j5 = new C7447j5();
        DEFAULT_INSTANCE = c7447j5;
        AbstractC3086e.registerDefaultInstance(C7447j5.class, c7447j5);
    }

    public C7447j5() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.trackingToken_ = c8065rs;
        this.impressionConfiguration_ = c8065rs;
        this.adDataRefreshToken_ = c8065rs;
        this.adData_ = c8065rs;
    }

    /* renamed from: i */
    public static C7447j5 m31422i() {
        return DEFAULT_INSTANCE;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\n\u0002\n\u0003\u0004\u0004ဉ\u0000\u0005\n\u0006ဉ\u0001\u0007\n\b\u0004\tဉ\u0002", new Object[]{"bitField0_", "trackingToken_", "impressionConfiguration_", "impressionConfigurationVersion_", "webviewConfiguration_", "adDataRefreshToken_", "error_", "adData_", "adDataVersion_", "campaignMetadata_"});
            case 3:
                return new C7447j5();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C7447j5.class) {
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

    /* renamed from: e */
    public final AbstractC8264us m31423e() {
        return this.adData_;
    }

    /* renamed from: f */
    public final AbstractC8264us m31424f() {
        return this.adDataRefreshToken_;
    }

    /* renamed from: g */
    public final int m31425g() {
        return this.adDataVersion_;
    }

    /* renamed from: h */
    public final C1582Xt m31426h() {
        C1582Xt c1582Xt = this.campaignMetadata_;
        return c1582Xt == null ? C1582Xt.m8284j() : c1582Xt;
    }

    /* renamed from: j */
    public final L10 m31427j() {
        L10 l10 = this.error_;
        return l10 == null ? L10.m4232f() : l10;
    }

    /* renamed from: k */
    public final AbstractC8264us m31428k() {
        return this.impressionConfiguration_;
    }

    /* renamed from: l */
    public final int m31429l() {
        return this.impressionConfigurationVersion_;
    }

    /* renamed from: m */
    public final AbstractC8264us m31430m() {
        return this.trackingToken_;
    }

    /* renamed from: n */
    public final C12972rs2 m31431n() {
        C12972rs2 c12972rs2 = this.webviewConfiguration_;
        return c12972rs2 == null ? C12972rs2.m33989e() : c12972rs2;
    }

    /* renamed from: o */
    public final boolean m31432o() {
        return (this.bitField0_ & 2) != 0;
    }
}
