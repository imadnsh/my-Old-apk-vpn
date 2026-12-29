package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: k51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11703k51 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C11703k51 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int RETRY_POLICY_FIELD_NUMBER = 1;
    public static final int TIMEOUT_POLICY_FIELD_NUMBER = 2;
    private int bitField0_;
    private C12029m51 retryPolicy_;
    private C12355o51 timeoutPolicy_;

    static {
        C11703k51 c11703k51 = new C11703k51();
        DEFAULT_INSTANCE = c11703k51;
        AbstractC3086e.registerDefaultInstance(C11703k51.class, c11703k51);
    }

    /* renamed from: e */
    public static void m31837e(C11703k51 c11703k51, C12029m51 c12029m51) {
        c11703k51.getClass();
        c12029m51.getClass();
        c11703k51.retryPolicy_ = c12029m51;
        c11703k51.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m31838f(C11703k51 c11703k51, C12355o51 c12355o51) {
        c11703k51.getClass();
        c12355o51.getClass();
        c11703k51.timeoutPolicy_ = c12355o51;
        c11703k51.bitField0_ |= 2;
    }

    /* renamed from: g */
    public static C11703k51 m31839g() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: j */
    public static C11540j51 m31840j() {
        return (C11540j51) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "retryPolicy_", "timeoutPolicy_"});
            case 3:
                return new C11703k51();
            case 4:
                return new C11540j51(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11703k51.class) {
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

    /* renamed from: h */
    public final C12029m51 m31841h() {
        C12029m51 c12029m51 = this.retryPolicy_;
        return c12029m51 == null ? C12029m51.m32380k() : c12029m51;
    }

    /* renamed from: i */
    public final C12355o51 m31842i() {
        C12355o51 c12355o51 = this.timeoutPolicy_;
        return c12355o51 == null ? C12355o51.m32936j() : c12355o51;
    }
}
