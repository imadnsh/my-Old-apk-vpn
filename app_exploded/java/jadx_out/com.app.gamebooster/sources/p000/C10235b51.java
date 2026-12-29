package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: b51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10235b51 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ALLOWED_EVENTS_FIELD_NUMBER = 6;
    public static final int BLOCKED_EVENTS_FIELD_NUMBER = 7;
    private static final C10235b51 DEFAULT_INSTANCE;
    public static final int ENABLED_FIELD_NUMBER = 1;
    public static final int MAX_BATCH_INTERVAL_MS_FIELD_NUMBER = 3;
    public static final int MAX_BATCH_SIZE_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SEVERITY_FIELD_NUMBER = 5;
    public static final int TTM_ENABLED_FIELD_NUMBER = 4;
    private static final InterfaceC11192gy0 allowedEvents_converter_;
    private static final InterfaceC11192gy0 blockedEvents_converter_;
    private int allowedEventsMemoizedSerializedSize;
    private int blockedEventsMemoizedSerializedSize;
    private boolean enabled_;
    private int maxBatchIntervalMs_;
    private int maxBatchSize_;
    private int severity_;
    private boolean ttmEnabled_;
    private InterfaceC11029fy0 allowedEvents_ = AbstractC3086e.emptyIntList();
    private InterfaceC11029fy0 blockedEvents_ = AbstractC3086e.emptyIntList();

    static {
        int i = 29;
        allowedEvents_converter_ = new C6505eZ(i);
        blockedEvents_converter_ = new C14046yV0(i);
        C10235b51 c10235b51 = new C10235b51();
        DEFAULT_INSTANCE = c10235b51;
        AbstractC3086e.registerDefaultInstance(C10235b51.class, c10235b51);
    }

    /* renamed from: e */
    public static void m10543e(C10235b51 c10235b51) {
        c10235b51.enabled_ = true;
    }

    /* renamed from: f */
    public static void m10544f(C10235b51 c10235b51) {
        c10235b51.maxBatchSize_ = 10;
    }

    /* renamed from: g */
    public static void m10545g(C10235b51 c10235b51) {
        c10235b51.maxBatchIntervalMs_ = 30000;
    }

    /* renamed from: h */
    public static void m10546h(C10235b51 c10235b51) {
        c10235b51.ttmEnabled_ = false;
    }

    /* renamed from: k */
    public static C10235b51 m10547k() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: o */
    public static C10072a51 m10548o() {
        return (C10072a51) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0002\u0000\u0001\u0007\u0002\u0004\u0003\u0004\u0004\u0007\u0005\f\u0006,\u0007,", new Object[]{"enabled_", "maxBatchSize_", "maxBatchIntervalMs_", "ttmEnabled_", "severity_", "allowedEvents_", "blockedEvents_"});
            case 3:
                return new C10235b51();
            case 4:
                return new C10072a51(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C10235b51.class) {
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

    /* renamed from: i */
    public final C11355hy0 m10549i() {
        return new C11355hy0(this.allowedEvents_, allowedEvents_converter_);
    }

    /* renamed from: j */
    public final C11355hy0 m10550j() {
        return new C11355hy0(this.blockedEvents_, blockedEvents_converter_);
    }

    /* renamed from: l */
    public final boolean m10551l() {
        return this.enabled_;
    }

    /* renamed from: m */
    public final int m10552m() {
        return this.maxBatchIntervalMs_;
    }

    /* renamed from: n */
    public final int m10553n() {
        return this.maxBatchSize_;
    }
}
