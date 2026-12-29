package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: PS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1030PS extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CUSTOM_TYPE_FIELD_NUMBER = 2;
    private static final C1030PS DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 3;
    private int bitField0_;
    private String customType_ = "";
    private int type_;
    private int value_;

    static {
        C1030PS c1030ps = new C1030PS();
        DEFAULT_INSTANCE = c1030ps;
        AbstractC3086e.registerDefaultInstance(C1030PS.class, c1030ps);
    }

    /* renamed from: e */
    public static void m5629e(C1030PS c1030ps, EnumC1097QS enumC1097QS) {
        c1030ps.getClass();
        c1030ps.type_ = enumC1097QS.getNumber();
    }

    /* renamed from: f */
    public static void m5630f(C1030PS c1030ps, String str) {
        c1030ps.getClass();
        c1030ps.bitField0_ |= 1;
        c1030ps.customType_ = str;
    }

    /* renamed from: g */
    public static void m5631g(C1030PS c1030ps, EnumC0899NS enumC0899NS) {
        c1030ps.getClass();
        c1030ps.value_ = enumC0899NS.getNumber();
    }

    /* renamed from: i */
    public static C0964OS m5632i() {
        return (C0964OS) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002ለ\u0000\u0003\f", new Object[]{"bitField0_", "type_", "customType_", "value_"});
            case 3:
                return new C1030PS();
            case 4:
                return new C0964OS(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C1030PS.class) {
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

    /* renamed from: h */
    public final EnumC1097QS m5633h() {
        EnumC1097QS enumC1097QS;
        switch (this.type_) {
            case 0:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_UNSPECIFIED;
                break;
            case 1:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_CUSTOM;
                break;
            case 2:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL;
                break;
            case 3:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_PIPL_CONSENT;
                break;
            case 4:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT;
                break;
            case 5:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_GDPR_CONSENT;
                break;
            case 6:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT;
                break;
            case 7:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT;
                break;
            case 8:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT;
                break;
            case 9:
                enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL;
                break;
            default:
                enumC1097QS = null;
                break;
        }
        return enumC1097QS == null ? EnumC1097QS.UNRECOGNIZED : enumC1097QS;
    }
}
