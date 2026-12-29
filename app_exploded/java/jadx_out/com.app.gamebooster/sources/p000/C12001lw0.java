package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: lw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12001lw0 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C12001lw0 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int REQUEST_TYPE_FIELD_NUMBER = 1;
    public static final int URL_FIELD_NUMBER = 2;
    private int requestType_;
    private String url_ = "";

    static {
        C12001lw0 c12001lw0 = new C12001lw0();
        DEFAULT_INSTANCE = c12001lw0;
        AbstractC3086e.registerDefaultInstance(C12001lw0.class, c12001lw0);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"requestType_", "url_"});
            case 3:
                return new C12001lw0();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12001lw0.class) {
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
    public final EnumC11838kw0 m32339e() {
        EnumC11838kw0 enumC11838kw0;
        switch (this.requestType_) {
            case 0:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_UNSPECIFIED;
                break;
            case 1:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_INITIALIZATION_COMPLETED;
                break;
            case 2:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_AD;
                break;
            case 3:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_OPERATIVE_EVENT;
                break;
            case 4:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_DIAGNOSTIC_EVENT;
                break;
            case 5:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_AD_PLAYER_CONFIG;
                break;
            case 6:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_GET_TOKEN_EVENT;
                break;
            case 7:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_PRIVACY_UPDATE;
                break;
            case 8:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_AD_DATA_REFRESH;
                break;
            case 9:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_TRANSACTION_EVENT;
                break;
            case 10:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_AD_REVENUE_EVENT;
                break;
            case 11:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_MONITORING_EVENT;
                break;
            case 12:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_LIFECYCLE_EVENT;
                break;
            case 13:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_REWARDED_OFFERS;
                break;
            case 14:
                enumC11838kw0 = EnumC11838kw0.REQUEST_TYPE_AD_VIEWER;
                break;
            default:
                enumC11838kw0 = null;
                break;
        }
        return enumC11838kw0 == null ? EnumC11838kw0.UNRECOGNIZED : enumC11838kw0;
    }

    /* renamed from: f */
    public final String m32340f() {
        return this.url_;
    }
}
