package p000;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3091j;

/* renamed from: uY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8243uY extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CLIENT_TIMESTAMP_FIELD_NUMBER = 1;
    private static final C8243uY DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int X_FIELD_NUMBER = 2;
    public static final int Y_FIELD_NUMBER = 3;
    public static final int Z_FIELD_NUMBER = 4;
    private int bitField0_;
    private C3091j clientTimestamp_;

    /* renamed from: x_ */
    private float f58514x_;

    /* renamed from: y_ */
    private float f58515y_;

    /* renamed from: z_ */
    private float f58516z_;

    static {
        C8243uY c8243uY = new C8243uY();
        DEFAULT_INSTANCE = c8243uY;
        AbstractC3086e.registerDefaultInstance(C8243uY.class, c8243uY);
    }

    /* renamed from: e */
    public static void m34922e(C8243uY c8243uY, C3091j c3091j) {
        c8243uY.getClass();
        c8243uY.clientTimestamp_ = c3091j;
        c8243uY.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m34923f(C8243uY c8243uY, float f) {
        c8243uY.f58514x_ = f;
    }

    /* renamed from: g */
    public static void m34924g(C8243uY c8243uY, float f) {
        c8243uY.f58515y_ = f;
    }

    /* renamed from: h */
    public static void m34925h(C8243uY c8243uY, float f) {
        c8243uY.f58516z_ = f;
    }

    /* renamed from: i */
    public static C8179tY m34926i() {
        return (C8179tY) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0001\u0003\u0001\u0004\u0001", new Object[]{"bitField0_", "clientTimestamp_", "x_", "y_", "z_"});
            case 3:
                return new C8243uY();
            case 4:
                return new C8179tY(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8243uY.class) {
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
