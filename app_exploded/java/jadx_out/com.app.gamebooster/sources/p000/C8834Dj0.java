package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Dj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8834Dj0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_DATA_FIELD_NUMBER = 1;
    public static final int AD_DATA_VERSION_FIELD_NUMBER = 2;
    public static final int CONFIGURATION_TOKEN_FIELD_NUMBER = 3;
    private static final C8834Dj0 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER;
    private int adDataVersion_;
    private AbstractC8264us adData_;
    private AbstractC8264us configurationToken_;

    static {
        C8834Dj0 c8834Dj0 = new C8834Dj0();
        DEFAULT_INSTANCE = c8834Dj0;
        AbstractC3086e.registerDefaultInstance(C8834Dj0.class, c8834Dj0);
    }

    public C8834Dj0() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.adData_ = c8065rs;
        this.configurationToken_ = c8065rs;
    }

    /* renamed from: h */
    public static C8834Dj0 m1581h() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: i */
    public static C8834Dj0 m1582i(byte[] bArr) {
        return (C8834Dj0) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003\n", new Object[]{"adData_", "adDataVersion_", "configurationToken_"});
            case 3:
                return new C8834Dj0();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8834Dj0.class) {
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
    public final AbstractC8264us m1583e() {
        return this.adData_;
    }

    /* renamed from: f */
    public final int m1584f() {
        return this.adDataVersion_;
    }

    /* renamed from: g */
    public final AbstractC8264us m1585g() {
        return this.configurationToken_;
    }
}
