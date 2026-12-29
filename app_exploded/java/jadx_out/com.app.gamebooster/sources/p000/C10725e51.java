package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: e51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10725e51 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ADMOB_FIELD_NUMBER = 1;
    private static final C10725e51 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER;
    private C11214h51 admob_;
    private int bitField0_;

    static {
        C10725e51 c10725e51 = new C10725e51();
        DEFAULT_INSTANCE = c10725e51;
        AbstractC3086e.registerDefaultInstance(C10725e51.class, c10725e51);
    }

    /* renamed from: f */
    public static C10725e51 m28997f() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "admob_"});
            case 3:
                return new C10725e51();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C10725e51.class) {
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
    public final C11214h51 m28998e() {
        C11214h51 c11214h51 = this.admob_;
        return c11214h51 == null ? C11214h51.m29980f() : c11214h51;
    }
}
