package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: m51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12029m51 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C12029m51 DEFAULT_INSTANCE;
    public static final int MAX_DURATION_FIELD_NUMBER = 1;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int RETRY_JITTER_PCT_FIELD_NUMBER = 4;
    public static final int RETRY_MAX_INTERVAL_FIELD_NUMBER = 3;
    public static final int RETRY_SCALING_FACTOR_FIELD_NUMBER = 5;
    public static final int RETRY_WAIT_BASE_FIELD_NUMBER = 2;
    public static final int SHOULD_STORE_LOCALLY_FIELD_NUMBER = 6;
    private int maxDuration_;
    private float retryJitterPct_;
    private int retryMaxInterval_;
    private float retryScalingFactor_;
    private int retryWaitBase_;
    private boolean shouldStoreLocally_;

    static {
        C12029m51 c12029m51 = new C12029m51();
        DEFAULT_INSTANCE = c12029m51;
        AbstractC3086e.registerDefaultInstance(C12029m51.class, c12029m51);
    }

    /* renamed from: e */
    public static void m32374e(C12029m51 c12029m51, int i) {
        c12029m51.maxDuration_ = i;
    }

    /* renamed from: f */
    public static void m32375f(C12029m51 c12029m51) {
        c12029m51.shouldStoreLocally_ = false;
    }

    /* renamed from: g */
    public static void m32376g(C12029m51 c12029m51, int i) {
        c12029m51.retryWaitBase_ = i;
    }

    /* renamed from: h */
    public static void m32377h(C12029m51 c12029m51, int i) {
        c12029m51.retryMaxInterval_ = i;
    }

    /* renamed from: i */
    public static void m32378i(C12029m51 c12029m51, float f) {
        c12029m51.retryJitterPct_ = f;
    }

    /* renamed from: j */
    public static void m32379j(C12029m51 c12029m51, float f) {
        c12029m51.retryScalingFactor_ = f;
    }

    /* renamed from: k */
    public static C12029m51 m32380k() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: r */
    public static C11866l51 m32381r() {
        return (C11866l51) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0001\u0005\u0001\u0006\u0007", new Object[]{"maxDuration_", "retryWaitBase_", "retryMaxInterval_", "retryJitterPct_", "retryScalingFactor_", "shouldStoreLocally_"});
            case 3:
                return new C12029m51();
            case 4:
                return new C11866l51(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12029m51.class) {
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

    /* renamed from: l */
    public final int m32382l() {
        return this.maxDuration_;
    }

    /* renamed from: m */
    public final float m32383m() {
        return this.retryJitterPct_;
    }

    /* renamed from: n */
    public final int m32384n() {
        return this.retryMaxInterval_;
    }

    /* renamed from: o */
    public final float m32385o() {
        return this.retryScalingFactor_;
    }

    /* renamed from: p */
    public final int m32386p() {
        return this.retryWaitBase_;
    }

    /* renamed from: q */
    public final boolean m32387q() {
        return this.shouldStoreLocally_;
    }
}
