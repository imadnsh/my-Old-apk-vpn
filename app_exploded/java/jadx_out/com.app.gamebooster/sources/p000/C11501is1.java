package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: is1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11501is1 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CONTENT_FIELD_NUMBER = 2;
    private static final C11501is1 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC8264us content_ = AbstractC8264us.f58684b;
    private int version_;

    static {
        C11501is1 c11501is1 = new C11501is1();
        DEFAULT_INSTANCE = c11501is1;
        AbstractC3086e.registerDefaultInstance(C11501is1.class, c11501is1);
    }

    /* renamed from: f */
    public static C11501is1 m31342f() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\n", new Object[]{"version_", "content_"});
            case 3:
                return new C11501is1();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11501is1.class) {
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
    public final AbstractC8264us m31343e() {
        return this.content_;
    }

    public final int getVersion() {
        return this.version_;
    }
}
