package p000;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3091j;

/* renamed from: Ub2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9737Ub2 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C9737Ub2 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SESSION_DURATION_IN_FOREGROUND_FIELD_NUMBER = 3;
    public static final int SESSION_TIMESTAMP_FIELD_NUMBER = 2;
    public static final int TIMESTAMP_FIELD_NUMBER = 1;
    private int bitField0_;
    private long sessionDurationInForeground_;
    private long sessionTimestamp_;
    private C3091j timestamp_;

    static {
        C9737Ub2 c9737Ub2 = new C9737Ub2();
        DEFAULT_INSTANCE = c9737Ub2;
        AbstractC3086e.registerDefaultInstance(C9737Ub2.class, c9737Ub2);
    }

    /* renamed from: e */
    public static void m7362e(C9737Ub2 c9737Ub2, C3091j c3091j) {
        c9737Ub2.getClass();
        c9737Ub2.timestamp_ = c3091j;
        c9737Ub2.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m7363f(C9737Ub2 c9737Ub2, long j) {
        c9737Ub2.sessionTimestamp_ = j;
    }

    /* renamed from: g */
    public static void m7364g(C9737Ub2 c9737Ub2, long j) {
        c9737Ub2.sessionDurationInForeground_ = j;
    }

    /* renamed from: h */
    public static C9737Ub2 m7365h() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: j */
    public static C9683Tb2 m7366j() {
        return (C9683Tb2) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0002\u0003\u0002", new Object[]{"bitField0_", "timestamp_", "sessionTimestamp_", "sessionDurationInForeground_"});
            case 3:
                return new C9737Ub2();
            case 4:
                return new C9683Tb2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C9737Ub2.class) {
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
    public final C3091j m7367i() {
        C3091j c3091j = this.timestamp_;
        return c3091j == null ? C3091j.m16809g() : c3091j;
    }
}
