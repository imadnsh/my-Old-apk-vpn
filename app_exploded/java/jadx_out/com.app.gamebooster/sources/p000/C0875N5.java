package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: N5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0875N5 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C0875N5 DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 1;
    public static final int PAYLOAD_VERSION_FIELD_NUMBER = 2;
    private int bitField0_;
    private L10 error_;
    private int payloadVersion_;
    private AbstractC8264us payload_ = AbstractC8264us.f58684b;

    static {
        C0875N5 c0875n5 = new C0875N5();
        DEFAULT_INSTANCE = c0875n5;
        AbstractC3086e.registerDefaultInstance(C0875N5.class, c0875n5);
    }

    /* renamed from: e */
    public static C0875N5 m4889e() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003ဉ\u0000", new Object[]{"bitField0_", "payload_", "payloadVersion_", "error_"});
            case 3:
                return new C0875N5();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C0875N5.class) {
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

    /* renamed from: f */
    public final AbstractC8264us m4890f() {
        return this.payload_;
    }

    /* renamed from: g */
    public final int m4891g() {
        return this.payloadVersion_;
    }

    /* renamed from: h */
    public final boolean m4892h() {
        return (this.bitField0_ & 1) != 0;
    }
}
