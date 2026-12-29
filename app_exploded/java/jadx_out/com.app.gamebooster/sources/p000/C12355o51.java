package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: o51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12355o51 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CONNECT_TIMEOUT_MS_FIELD_NUMBER = 1;
    private static final C12355o51 DEFAULT_INSTANCE;
    public static final int OVERALL_TIMEOUT_MS_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int READ_TIMEOUT_MS_FIELD_NUMBER = 2;
    public static final int WRITE_TIMEOUT_MS_FIELD_NUMBER = 3;
    private int connectTimeoutMs_;
    private int overallTimeoutMs_;
    private int readTimeoutMs_;
    private int writeTimeoutMs_;

    static {
        C12355o51 c12355o51 = new C12355o51();
        DEFAULT_INSTANCE = c12355o51;
        AbstractC3086e.registerDefaultInstance(C12355o51.class, c12355o51);
    }

    /* renamed from: e */
    public static void m32932e(C12355o51 c12355o51, int i) {
        c12355o51.connectTimeoutMs_ = i;
    }

    /* renamed from: f */
    public static void m32933f(C12355o51 c12355o51, int i) {
        c12355o51.readTimeoutMs_ = i;
    }

    /* renamed from: g */
    public static void m32934g(C12355o51 c12355o51, int i) {
        c12355o51.writeTimeoutMs_ = i;
    }

    /* renamed from: h */
    public static void m32935h(C12355o51 c12355o51, int i) {
        c12355o51.overallTimeoutMs_ = i;
    }

    /* renamed from: j */
    public static C12355o51 m32936j() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: n */
    public static C12192n51 m32937n() {
        return (C12192n51) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004", new Object[]{"connectTimeoutMs_", "readTimeoutMs_", "writeTimeoutMs_", "overallTimeoutMs_"});
            case 3:
                return new C12355o51();
            case 4:
                return new C12192n51(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12355o51.class) {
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
    public final int m32938i() {
        return this.connectTimeoutMs_;
    }

    /* renamed from: k */
    public final int m32939k() {
        return this.overallTimeoutMs_;
    }

    /* renamed from: l */
    public final int m32940l() {
        return this.readTimeoutMs_;
    }

    /* renamed from: m */
    public final int m32941m() {
        return this.writeTimeoutMs_;
    }
}
