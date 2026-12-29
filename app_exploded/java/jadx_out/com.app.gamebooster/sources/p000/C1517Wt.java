package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Wt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1517Wt extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C1517Wt DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PRIORITY_FIELD_NUMBER = 2;
    public static final int REQUIRED_FIELD_NUMBER = 3;
    public static final int URL_FIELD_NUMBER = 1;
    private int priority_;
    private boolean required_;
    private String url_ = "";

    static {
        C1517Wt c1517Wt = new C1517Wt();
        DEFAULT_INSTANCE = c1517Wt;
        AbstractC3086e.registerDefaultInstance(C1517Wt.class, c1517Wt);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003\u0007", new Object[]{"url_", "priority_", "required_"});
            case 3:
                return new C1517Wt();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C1517Wt.class) {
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
    public final int m8027e() {
        return this.priority_;
    }

    /* renamed from: f */
    public final boolean m8028f() {
        return this.required_;
    }

    /* renamed from: g */
    public final String m8029g() {
        return this.url_;
    }
}
