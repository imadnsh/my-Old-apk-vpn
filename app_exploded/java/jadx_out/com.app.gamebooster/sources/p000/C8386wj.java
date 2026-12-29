package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: wj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8386wj extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AUDIENCE_MANAGEMENT_DATA_FIELD_NUMBER = 1;
    private static final C8386wj DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER;
    private AbstractC8264us audienceManagementData_ = AbstractC8264us.f58684b;
    private int bitField0_;
    private L10 error_;

    static {
        C8386wj c8386wj = new C8386wj();
        DEFAULT_INSTANCE = c8386wj;
        AbstractC3086e.registerDefaultInstance(C8386wj.class, c8386wj);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002ဉ\u0000", new Object[]{"bitField0_", "audienceManagementData_", "error_"});
            case 3:
                return new C8386wj();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8386wj.class) {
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
