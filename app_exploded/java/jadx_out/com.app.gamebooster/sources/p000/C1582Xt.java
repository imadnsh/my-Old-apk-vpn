package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Xt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1582Xt extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_DATA_REFRESH_DELAY_MS_FIELD_NUMBER = 4;
    public static final int ASSETS_TO_CACHE_FIELD_NUMBER = 3;
    public static final int CAMPAIGN_STATE_DATA_FIELD_NUMBER = 2;
    public static final int CAMPAIGN_STATE_DATA_VERSION_FIELD_NUMBER = 1;
    private static final C1582Xt DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int TTL_SECONDS_FIELD_NUMBER = 5;
    private int adDataRefreshDelayMs_;
    private int campaignStateDataVersion_;
    private int ttlSeconds_;
    private AbstractC8264us campaignStateData_ = AbstractC8264us.f58684b;
    private InterfaceC11844ky0 assetsToCache_ = AbstractC3086e.emptyProtobufList();

    static {
        C1582Xt c1582Xt = new C1582Xt();
        DEFAULT_INSTANCE = c1582Xt;
        AbstractC3086e.registerDefaultInstance(C1582Xt.class, c1582Xt);
    }

    /* renamed from: j */
    public static C1582Xt m8284j() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u0004\u0002\n\u0003\u001b\u0004\u0004\u0005\u0004", new Object[]{"campaignStateDataVersion_", "campaignStateData_", "assetsToCache_", C1517Wt.class, "adDataRefreshDelayMs_", "ttlSeconds_"});
            case 3:
                return new C1582Xt();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C1582Xt.class) {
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
    public final int m8285e() {
        return this.adDataRefreshDelayMs_;
    }

    /* renamed from: f */
    public final int m8286f() {
        return this.assetsToCache_.size();
    }

    /* renamed from: g */
    public final InterfaceC11844ky0 m8287g() {
        return this.assetsToCache_;
    }

    /* renamed from: h */
    public final AbstractC8264us m8288h() {
        return this.campaignStateData_;
    }

    /* renamed from: i */
    public final int m8289i() {
        return this.campaignStateDataVersion_;
    }

    /* renamed from: k */
    public final int m8290k() {
        return this.ttlSeconds_;
    }
}
