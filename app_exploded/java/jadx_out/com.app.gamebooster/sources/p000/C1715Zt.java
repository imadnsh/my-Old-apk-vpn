package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Zt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1715Zt extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int DATA_FIELD_NUMBER = 2;
    public static final int DATA_VERSION_FIELD_NUMBER = 1;
    private static final C1715Zt DEFAULT_INSTANCE;
    public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 4;
    public static final int LOAD_TIMESTAMP_FIELD_NUMBER = 5;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PLACEMENT_ID_FIELD_NUMBER = 3;
    public static final int SHOW_TIMESTAMP_FIELD_NUMBER = 6;
    private int bitField0_;
    private int dataVersion_;
    private AbstractC8264us data_;
    private AbstractC8264us impressionOpportunityId_;
    private C9737Ub2 loadTimestamp_;
    private String placementId_;
    private C9737Ub2 showTimestamp_;

    static {
        C1715Zt c1715Zt = new C1715Zt();
        DEFAULT_INSTANCE = c1715Zt;
        AbstractC3086e.registerDefaultInstance(C1715Zt.class, c1715Zt);
    }

    public C1715Zt() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.data_ = c8065rs;
        this.placementId_ = "";
        this.impressionOpportunityId_ = c8065rs;
    }

    /* renamed from: e */
    public static void m9082e(C1715Zt c1715Zt, int i) {
        c1715Zt.dataVersion_ = i;
    }

    /* renamed from: f */
    public static void m9083f(C1715Zt c1715Zt, C9737Ub2 c9737Ub2) {
        c1715Zt.getClass();
        c1715Zt.loadTimestamp_ = c9737Ub2;
        c1715Zt.bitField0_ |= 1;
    }

    /* renamed from: g */
    public static void m9084g(C1715Zt c1715Zt, C9737Ub2 c9737Ub2) {
        c1715Zt.getClass();
        c1715Zt.showTimestamp_ = c9737Ub2;
        c1715Zt.bitField0_ |= 2;
    }

    /* renamed from: h */
    public static void m9085h(AbstractC8264us abstractC8264us, C1715Zt c1715Zt) {
        c1715Zt.getClass();
        c1715Zt.data_ = abstractC8264us;
    }

    /* renamed from: i */
    public static void m9086i(C1715Zt c1715Zt, String str) {
        c1715Zt.getClass();
        str.getClass();
        c1715Zt.placementId_ = str;
    }

    /* renamed from: j */
    public static void m9087j(AbstractC8264us abstractC8264us, C1715Zt c1715Zt) {
        c1715Zt.getClass();
        abstractC8264us.getClass();
        c1715Zt.impressionOpportunityId_ = abstractC8264us;
    }

    /* renamed from: l */
    public static C1649Yt m9088l() {
        return (C1649Yt) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002\n\u0003Ȉ\u0004\n\u0005ဉ\u0000\u0006ဉ\u0001", new Object[]{"bitField0_", "dataVersion_", "data_", "placementId_", "impressionOpportunityId_", "loadTimestamp_", "showTimestamp_"});
            case 3:
                return new C1715Zt();
            case 4:
                return new C1649Yt(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C1715Zt.class) {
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

    /* renamed from: k */
    public final boolean m9089k() {
        return (this.bitField0_ & 2) != 0;
    }
}
