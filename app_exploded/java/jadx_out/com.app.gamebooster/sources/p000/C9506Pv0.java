package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Pv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9506Pv0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int COHERENCE_ATTRIBUTES_FIELD_NUMBER = 3;
    private static final C9506Pv0 DEFAULT_INSTANCE;
    public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 1;
    private int bitField0_;
    private AbstractC8264us coherenceAttributes_ = AbstractC8264us.f58684b;
    private C0102BY dynamicDeviceInfo_;
    private A02 staticDeviceInfo_;

    static {
        C9506Pv0 c9506Pv0 = new C9506Pv0();
        DEFAULT_INSTANCE = c9506Pv0;
        AbstractC3086e.registerDefaultInstance(C9506Pv0.class, c9506Pv0);
    }

    /* renamed from: e */
    public static void m5769e(C9506Pv0 c9506Pv0, A02 a02) {
        c9506Pv0.getClass();
        c9506Pv0.staticDeviceInfo_ = a02;
        c9506Pv0.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m5770f(C9506Pv0 c9506Pv0, C0102BY c0102by) {
        c9506Pv0.getClass();
        c9506Pv0.dynamicDeviceInfo_ = c0102by;
        c9506Pv0.bitField0_ |= 2;
    }

    /* renamed from: g */
    public static C9452Ov0 m5771g() {
        return (C9452Ov0) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ည\u0002", new Object[]{"bitField0_", "staticDeviceInfo_", "dynamicDeviceInfo_", "coherenceAttributes_"});
            case 3:
                return new C9506Pv0();
            case 4:
                return new C9452Ov0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C9506Pv0.class) {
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
