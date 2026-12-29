package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: y11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13976y11 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CLASS_NAME_FIELD_NUMBER = 3;
    private static final C13976y11 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER;
    private String name_ = "";
    private AbstractC8264us params_ = AbstractC8264us.f58684b;
    private String className_ = "";

    static {
        C13976y11 c13976y11 = new C13976y11();
        DEFAULT_INSTANCE = c13976y11;
        AbstractC3086e.registerDefaultInstance(C13976y11.class, c13976y11);
    }

    /* renamed from: e */
    public static void m35969e(C13976y11 c13976y11, String str) {
        c13976y11.getClass();
        c13976y11.name_ = str;
    }

    /* renamed from: f */
    public static void m35970f(C13976y11 c13976y11, C8065rs c8065rs) {
        c13976y11.getClass();
        c13976y11.params_ = c8065rs;
    }

    /* renamed from: g */
    public static void m35971g(C13976y11 c13976y11, String str) {
        c13976y11.getClass();
        c13976y11.className_ = str;
    }

    /* renamed from: h */
    public static C13813x11 m35972h() {
        return (C13813x11) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003Ȉ", new Object[]{"name_", "params_", "className_"});
            case 3:
                return new C13976y11();
            case 4:
                return new C13813x11(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C13976y11.class) {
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
