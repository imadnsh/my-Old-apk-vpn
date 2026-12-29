package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: gw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11186gw0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ANDROID_FIELD_NUMBER = 1;
    private static final C11186gw0 DEFAULT_INSTANCE;
    public static final int IOS_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER;
    private int platformSpecificCase_ = 0;
    private Object platformSpecific_;

    static {
        C11186gw0 c11186gw0 = new C11186gw0();
        DEFAULT_INSTANCE = c11186gw0;
        AbstractC3086e.registerDefaultInstance(C11186gw0.class, c11186gw0);
    }

    /* renamed from: e */
    public static void m29868e(C11186gw0 c11186gw0, C10697dw0 c10697dw0) {
        c11186gw0.getClass();
        c11186gw0.platformSpecific_ = c10697dw0;
        c11186gw0.platformSpecificCase_ = 1;
    }

    /* renamed from: f */
    public static C10860ew0 m29869f() {
        return (C10860ew0) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"platformSpecific_", "platformSpecificCase_", C10697dw0.class, C11023fw0.class});
            case 3:
                return new C11186gw0();
            case 4:
                return new C10860ew0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11186gw0.class) {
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
