package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: c5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1993c5 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_DATA_FIELD_NUMBER = 1;
    public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 4;
    public static final int AD_DATA_VERSION_FIELD_NUMBER = 2;
    public static final int CAMPAIGN_METADATA_FIELD_NUMBER = 6;
    private static final C1993c5 DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 5;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int TRACKING_TOKEN_FIELD_NUMBER = 3;
    private AbstractC8264us adDataRefreshToken_;
    private int adDataVersion_;
    private AbstractC8264us adData_;
    private int bitField0_;
    private C1582Xt campaignMetadata_;
    private L10 error_;
    private AbstractC8264us trackingToken_;

    static {
        C1993c5 c1993c5 = new C1993c5();
        DEFAULT_INSTANCE = c1993c5;
        AbstractC3086e.registerDefaultInstance(C1993c5.class, c1993c5);
    }

    public C1993c5() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.adData_ = c8065rs;
        this.trackingToken_ = c8065rs;
        this.adDataRefreshToken_ = c8065rs;
    }

    /* renamed from: h */
    public static C1993c5 m10945h() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003\n\u0004\n\u0005ဉ\u0000\u0006ဉ\u0001", new Object[]{"bitField0_", "adData_", "adDataVersion_", "trackingToken_", "adDataRefreshToken_", "error_", "campaignMetadata_"});
            case 3:
                return new C1993c5();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C1993c5.class) {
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
    public final AbstractC8264us m10946e() {
        return this.adData_;
    }

    /* renamed from: f */
    public final AbstractC8264us m10947f() {
        return this.adDataRefreshToken_;
    }

    /* renamed from: g */
    public final C1582Xt m10948g() {
        C1582Xt c1582Xt = this.campaignMetadata_;
        return c1582Xt == null ? C1582Xt.m8284j() : c1582Xt;
    }

    /* renamed from: i */
    public final L10 m10949i() {
        L10 l10 = this.error_;
        return l10 == null ? L10.m4232f() : l10;
    }

    /* renamed from: j */
    public final AbstractC8264us m10950j() {
        return this.trackingToken_;
    }

    /* renamed from: k */
    public final boolean m10951k() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: l */
    public final boolean m10952l() {
        return (this.bitField0_ & 1) != 0;
    }
}
