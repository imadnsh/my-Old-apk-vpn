package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Sv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9668Sv0 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C9668Sv0 DEFAULT_INSTANCE;
    public static final int INITIALIZATION_REQUEST_FIELD_NUMBER = 1;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SHARED_DATA_FIELD_NUMBER = 2;
    private int bitField0_;
    private C9992Yv0 initializationRequest_;
    private C12127mj2 sharedData_;

    static {
        C9668Sv0 c9668Sv0 = new C9668Sv0();
        DEFAULT_INSTANCE = c9668Sv0;
        AbstractC3086e.registerDefaultInstance(C9668Sv0.class, c9668Sv0);
    }

    /* renamed from: e */
    public static void m6804e(C9668Sv0 c9668Sv0, C9992Yv0 c9992Yv0) {
        c9668Sv0.getClass();
        c9668Sv0.initializationRequest_ = c9992Yv0;
        c9668Sv0.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m6805f(C9668Sv0 c9668Sv0, C12127mj2 c12127mj2) {
        c9668Sv0.getClass();
        c9668Sv0.sharedData_ = c12127mj2;
        c9668Sv0.bitField0_ |= 2;
    }

    /* renamed from: g */
    public static C9614Rv0 m6806g() {
        return (C9614Rv0) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "initializationRequest_", "sharedData_"});
            case 3:
                return new C9668Sv0();
            case 4:
                return new C9614Rv0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C9668Sv0.class) {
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
