package p000;

import com.google.protobuf.AbstractC3086e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class L10 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final L10 DEFAULT_INSTANCE;
    public static final int ERROR_CODE_FIELD_NUMBER = 3;
    public static final int ERROR_TEXT_FIELD_NUMBER = 2;
    public static final int ERROR_TOKEN_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER;
    private int errorCode_;
    private String errorText_ = "";
    private AbstractC8264us errorToken_ = AbstractC8264us.f58684b;

    static {
        L10 l10 = new L10();
        DEFAULT_INSTANCE = l10;
        AbstractC3086e.registerDefaultInstance(L10.class, l10);
    }

    /* renamed from: e */
    public static void m4231e(L10 l10) {
        l10.getClass();
        l10.errorText_ = "ERROR: Could not parse response from gateway service";
    }

    /* renamed from: f */
    public static L10 m4232f() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: j */
    public static K10 m4233j() {
        return (K10) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0002\u0004\u0003\u0000\u0000\u0000\u0002Ȉ\u0003\f\u0004\n", new Object[]{"errorText_", "errorCode_", "errorToken_"});
            case 3:
                return new L10();
            case 4:
                return new K10(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (L10.class) {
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

    /* renamed from: g */
    public final M10 m4234g() {
        M10 m4612a = M10.m4612a(this.errorCode_);
        return m4612a == null ? M10.UNRECOGNIZED : m4612a;
    }

    /* renamed from: h */
    public final String m4235h() {
        return this.errorText_;
    }

    /* renamed from: i */
    public final AbstractC8264us m4236i() {
        return this.errorToken_;
    }
}
