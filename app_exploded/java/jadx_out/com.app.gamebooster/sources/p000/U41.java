package p000;

import com.google.protobuf.AbstractC3086e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U41 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final U41 DEFAULT_INSTANCE;
    public static final int MAX_SAMPLES_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SAMPLING_INTERVAL_MS_FIELD_NUMBER = 1;
    private int maxSamples_;
    private int samplingIntervalMs_;

    static {
        U41 u41 = new U41();
        DEFAULT_INSTANCE = u41;
        AbstractC3086e.registerDefaultInstance(U41.class, u41);
    }

    /* renamed from: e */
    public static U41 m7225e() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"samplingIntervalMs_", "maxSamples_"});
            case 3:
                return new U41();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (U41.class) {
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
    public final int m7226f() {
        return this.maxSamples_;
    }

    /* renamed from: g */
    public final int m7227g() {
        return this.samplingIntervalMs_;
    }
}
