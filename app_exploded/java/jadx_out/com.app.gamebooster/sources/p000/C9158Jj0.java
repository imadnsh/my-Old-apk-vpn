package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Jj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9158Jj0 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C9158Jj0 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SEQ_FIELD_NUMBER = 1;
    public static final int STARTS_FIELD_NUMBER = 3;
    public static final int WINS_FIELD_NUMBER = 2;
    private int seq_;
    private int starts_;
    private int wins_;

    static {
        C9158Jj0 c9158Jj0 = new C9158Jj0();
        DEFAULT_INSTANCE = c9158Jj0;
        AbstractC3086e.registerDefaultInstance(C9158Jj0.class, c9158Jj0);
    }

    /* renamed from: e */
    public static void m3873e(C9158Jj0 c9158Jj0, int i) {
        c9158Jj0.seq_ = i;
    }

    /* renamed from: f */
    public static void m3874f(C9158Jj0 c9158Jj0, int i) {
        c9158Jj0.wins_ = i;
    }

    /* renamed from: g */
    public static void m3875g(C9158Jj0 c9158Jj0, int i) {
        c9158Jj0.starts_ = i;
    }

    /* renamed from: h */
    public static C9104Ij0 m3876h() {
        return (C9104Ij0) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004", new Object[]{"seq_", "wins_", "starts_"});
            case 3:
                return new C9158Jj0();
            case 4:
                return new C9104Ij0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C9158Jj0.class) {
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
}
