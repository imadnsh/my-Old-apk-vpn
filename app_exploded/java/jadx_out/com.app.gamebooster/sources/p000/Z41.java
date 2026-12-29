package p000;

import com.google.protobuf.AbstractC3086e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z41 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CLEAN_CACHE_FIELD_NUMBER = 3;
    private static final Z41 DEFAULT_INSTANCE;
    public static final int ENABLE_TRACING_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int WEBVIEW_INSPECTABLE_FIELD_NUMBER = 1;
    private boolean cleanCache_;
    private boolean enableTracing_;
    private boolean webviewInspectable_;

    static {
        Z41 z41 = new Z41();
        DEFAULT_INSTANCE = z41;
        AbstractC3086e.registerDefaultInstance(Z41.class, z41);
    }

    /* renamed from: f */
    public static Z41 m8808f() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007", new Object[]{"webviewInspectable_", "enableTracing_", "cleanCache_"});
            case 3:
                return new Z41();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (Z41.class) {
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
    public final boolean m8809e() {
        return this.cleanCache_;
    }

    /* renamed from: g */
    public final boolean m8810g() {
        return this.enableTracing_;
    }

    /* renamed from: h */
    public final boolean m8811h() {
        return this.webviewInspectable_;
    }
}
