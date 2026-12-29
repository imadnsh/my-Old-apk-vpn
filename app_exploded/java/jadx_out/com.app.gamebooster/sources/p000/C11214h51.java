package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: h51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11214h51 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_OPERATIONS_FIELD_NUMBER = 6;
    private static final C11214h51 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER;
    private X41 adOperations_;
    private int bitField0_;

    static {
        C11214h51 c11214h51 = new C11214h51();
        DEFAULT_INSTANCE = c11214h51;
        AbstractC3086e.registerDefaultInstance(C11214h51.class, c11214h51);
    }

    /* renamed from: f */
    public static C11214h51 m29980f() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"bitField0_", "adOperations_"});
            case 3:
                return new C11214h51();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11214h51.class) {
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

    /* renamed from: e */
    public final X41 m29981e() {
        X41 x41 = this.adOperations_;
        return x41 == null ? X41.m8125e() : x41;
    }
}
