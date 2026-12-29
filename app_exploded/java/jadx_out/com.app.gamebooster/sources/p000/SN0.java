package p000;

import com.google.protobuf.AbstractC3086e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SN0 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final SN0 DEFAULT_INSTANCE;
    public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 2;
    public static final int EVENT_ID_FIELD_NUMBER = 4;
    public static final int LIFECYCLE_EVENT_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 1;
    private int bitField0_;
    private C0102BY dynamicDeviceInfo_;
    private AbstractC8264us eventId_ = AbstractC8264us.f58684b;
    private int lifecycleEventType_;
    private A02 staticDeviceInfo_;

    static {
        SN0 sn0 = new SN0();
        DEFAULT_INSTANCE = sn0;
        AbstractC3086e.registerDefaultInstance(SN0.class, sn0);
    }

    /* renamed from: e */
    public static void m6683e(SN0 sn0, A02 a02) {
        sn0.getClass();
        sn0.staticDeviceInfo_ = a02;
        sn0.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m6684f(SN0 sn0, AbstractC8264us abstractC8264us) {
        sn0.getClass();
        sn0.eventId_ = abstractC8264us;
    }

    /* renamed from: g */
    public static void m6685g(SN0 sn0, C0102BY c0102by) {
        sn0.getClass();
        sn0.dynamicDeviceInfo_ = c0102by;
        sn0.bitField0_ |= 2;
    }

    /* renamed from: h */
    public static void m6686h(SN0 sn0, TN0 tn0) {
        sn0.getClass();
        sn0.lifecycleEventType_ = tn0.getNumber();
    }

    /* renamed from: i */
    public static RN0 m6687i() {
        return (RN0) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f\u0004\n", new Object[]{"bitField0_", "staticDeviceInfo_", "dynamicDeviceInfo_", "lifecycleEventType_", "eventId_"});
            case 3:
                return new SN0();
            case 4:
                return new RN0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (SN0.class) {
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
