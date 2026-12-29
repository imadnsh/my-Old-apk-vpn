package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: hs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11338hs1 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CONTENT_FIELD_NUMBER = 2;
    private static final C11338hs1 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC8264us content_ = AbstractC8264us.f58684b;
    private int version_;

    static {
        C11338hs1 c11338hs1 = new C11338hs1();
        DEFAULT_INSTANCE = c11338hs1;
        AbstractC3086e.registerDefaultInstance(C11338hs1.class, c11338hs1);
    }

    /* renamed from: e */
    public static void m30131e(C11338hs1 c11338hs1, int i) {
        c11338hs1.version_ = i;
    }

    /* renamed from: f */
    public static void m30132f(C11338hs1 c11338hs1, AbstractC8264us abstractC8264us) {
        c11338hs1.getClass();
        c11338hs1.content_ = abstractC8264us;
    }

    /* renamed from: g */
    public static C11175gs1 m30133g() {
        return (C11175gs1) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\n", new Object[]{"version_", "content_"});
            case 3:
                return new C11338hs1();
            case 4:
                return new C11175gs1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11338hs1.class) {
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
