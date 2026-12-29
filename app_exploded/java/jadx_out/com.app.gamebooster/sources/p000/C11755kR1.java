package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: kR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11755kR1 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ALL_ERRORS_COUNT_FIELD_NUMBER = 11;
    public static final int BANNER_IMPRESSIONS_FIELD_NUMBER = 5;
    public static final int BANNER_LOAD_REQUESTS_FIELD_NUMBER = 3;
    public static final int BANNER_REQUESTS_ADM_FIELD_NUMBER = 4;
    public static final int CACHE_TIMEOUT_ERRORS_COUNT_FIELD_NUMBER = 12;
    private static final C11755kR1 DEFAULT_INSTANCE;
    public static final int FOCUS_CHANGE_COUNT_FIELD_NUMBER = 8;
    public static final int GLOBAL_ADS_FOCUS_CHANGE_COUNT_FIELD_NUMBER = 7;
    public static final int GLOBAL_ADS_FOCUS_TIME_FIELD_NUMBER = 6;
    public static final int INITIALIZATION_LATENCY_FIELD_NUMBER = 9;
    public static final int LAST_LOAD_LATENCY_FIELD_NUMBER = 10;
    public static final int LOAD_REQUESTS_ADM_FIELD_NUMBER = 2;
    public static final int LOAD_REQUESTS_FIELD_NUMBER = 1;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SUCCESS_COUNT_FIELD_NUMBER = 13;
    private int allErrorsCount_;
    private int bannerImpressions_;
    private int bannerLoadRequests_;
    private int bannerRequestsAdm_;
    private int cacheTimeoutErrorsCount_;
    private int focusChangeCount_;
    private int globalAdsFocusChangeCount_;
    private int globalAdsFocusTime_;
    private int initializationLatency_;
    private int lastLoadLatency_;
    private int loadRequestsAdm_;
    private int loadRequests_;
    private int successCount_;

    static {
        C11755kR1 c11755kR1 = new C11755kR1();
        DEFAULT_INSTANCE = c11755kR1;
        AbstractC3086e.registerDefaultInstance(C11755kR1.class, c11755kR1);
    }

    /* renamed from: D */
    public static C11592jR1 m31921D() {
        return (C11592jR1) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: e */
    public static void m31922e(C11755kR1 c11755kR1, int i) {
        c11755kR1.loadRequests_ = i;
    }

    /* renamed from: f */
    public static void m31923f(C11755kR1 c11755kR1, int i) {
        c11755kR1.globalAdsFocusTime_ = i;
    }

    /* renamed from: g */
    public static void m31924g(C11755kR1 c11755kR1, int i) {
        c11755kR1.globalAdsFocusChangeCount_ = i;
    }

    /* renamed from: h */
    public static void m31925h(C11755kR1 c11755kR1, int i) {
        c11755kR1.focusChangeCount_ = i;
    }

    /* renamed from: i */
    public static void m31926i(C11755kR1 c11755kR1, int i) {
        c11755kR1.initializationLatency_ = i;
    }

    /* renamed from: j */
    public static void m31927j(C11755kR1 c11755kR1, int i) {
        c11755kR1.lastLoadLatency_ = i;
    }

    /* renamed from: k */
    public static void m31928k(C11755kR1 c11755kR1, int i) {
        c11755kR1.allErrorsCount_ = i;
    }

    /* renamed from: l */
    public static void m31929l(C11755kR1 c11755kR1, int i) {
        c11755kR1.cacheTimeoutErrorsCount_ = i;
    }

    /* renamed from: m */
    public static void m31930m(C11755kR1 c11755kR1, int i) {
        c11755kR1.successCount_ = i;
    }

    /* renamed from: n */
    public static void m31931n(C11755kR1 c11755kR1, int i) {
        c11755kR1.loadRequestsAdm_ = i;
    }

    /* renamed from: o */
    public static void m31932o(C11755kR1 c11755kR1, int i) {
        c11755kR1.bannerLoadRequests_ = i;
    }

    /* renamed from: p */
    public static void m31933p(C11755kR1 c11755kR1, int i) {
        c11755kR1.bannerRequestsAdm_ = i;
    }

    /* renamed from: q */
    public static void m31934q(C11755kR1 c11755kR1, int i) {
        c11755kR1.bannerImpressions_ = i;
    }

    /* renamed from: w */
    public static C11755kR1 m31935w() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public final int m31936A() {
        return this.loadRequests_;
    }

    /* renamed from: B */
    public final int m31937B() {
        return this.loadRequestsAdm_;
    }

    /* renamed from: C */
    public final int m31938C() {
        return this.successCount_;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0000\u0000\u0001\r\r\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\b\u0004\t\u0004\n\u0004\u000b\u0004\f\u0004\r\u0004", new Object[]{"loadRequests_", "loadRequestsAdm_", "bannerLoadRequests_", "bannerRequestsAdm_", "bannerImpressions_", "globalAdsFocusTime_", "globalAdsFocusChangeCount_", "focusChangeCount_", "initializationLatency_", "lastLoadLatency_", "allErrorsCount_", "cacheTimeoutErrorsCount_", "successCount_"});
            case 3:
                return new C11755kR1();
            case 4:
                return new C11592jR1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11755kR1.class) {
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

    /* renamed from: r */
    public final int m31939r() {
        return this.allErrorsCount_;
    }

    /* renamed from: s */
    public final int m31940s() {
        return this.bannerImpressions_;
    }

    /* renamed from: t */
    public final int m31941t() {
        return this.bannerLoadRequests_;
    }

    /* renamed from: u */
    public final int m31942u() {
        return this.bannerRequestsAdm_;
    }

    /* renamed from: v */
    public final int m31943v() {
        return this.cacheTimeoutErrorsCount_;
    }

    /* renamed from: x */
    public final int m31944x() {
        return this.focusChangeCount_;
    }

    /* renamed from: y */
    public final int m31945y() {
        return this.globalAdsFocusChangeCount_;
    }

    /* renamed from: z */
    public final int m31946z() {
        return this.globalAdsFocusTime_;
    }
}
