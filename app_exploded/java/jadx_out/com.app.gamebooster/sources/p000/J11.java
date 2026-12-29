package p000;

import com.google.protobuf.AbstractC3086e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J11 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final J11 DEFAULT_INSTANCE;
    public static final int DURATION_MS_FIELD_NUMBER = 4;
    public static final int EVENT_TYPE_FIELD_NUMBER = 2;
    public static final int IMPRESSION_NUMBER_FIELD_NUMBER = 1;
    public static final int MONITORING_ID_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER;
    private int bitField0_;
    private long durationMs_;
    private int eventType_;
    private long impressionNumber_;
    private int monitoringId_;

    static {
        J11 j11 = new J11();
        DEFAULT_INSTANCE = j11;
        AbstractC3086e.registerDefaultInstance(J11.class, j11);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0002\u0002\f\u0003\u0004\u0004ဂ\u0000", new Object[]{"bitField0_", "impressionNumber_", "eventType_", "monitoringId_", "durationMs_"});
            case 3:
                return new J11();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (J11.class) {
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
