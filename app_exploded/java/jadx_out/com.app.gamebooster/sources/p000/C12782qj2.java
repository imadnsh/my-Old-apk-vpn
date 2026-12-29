package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: qj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12782qj2 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_DATA_REFRESH_RESPONSE_FIELD_NUMBER = 4;
    public static final int AD_PLAYER_CONFIG_RESPONSE_FIELD_NUMBER = 3;
    public static final int AD_RESPONSE_FIELD_NUMBER = 2;
    public static final int AD_VIEWER_RESPONSE_FIELD_NUMBER = 8;
    public static final int AUDIENCE_MANAGEMENT_RESPONSE_FIELD_NUMBER = 6;
    private static final C12782qj2 DEFAULT_INSTANCE;
    public static final int INITIALIZATION_RESPONSE_FIELD_NUMBER = 1;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PRIVACY_UPDATE_RESPONSE_FIELD_NUMBER = 5;
    public static final int REWARDED_OFFERS_RESPONSE_FIELD_NUMBER = 7;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C12782qj2 c12782qj2 = new C12782qj2();
        DEFAULT_INSTANCE = c12782qj2;
        AbstractC3086e.registerDefaultInstance(C12782qj2.class, c12782qj2);
    }

    /* renamed from: i */
    public static C12782qj2 m33672i() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000", new Object[]{"value_", "valueCase_", C11512iw0.class, C8145t5.class, C7447j5.class, C1993c5.class, C11501is1.class, C8386wj.class, SI1.class, C0875N5.class});
            case 3:
                return new C12782qj2();
            case 4:
                return new C12619pj2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12782qj2.class) {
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
    public final C1993c5 m33673e() {
        return this.valueCase_ == 4 ? (C1993c5) this.value_ : C1993c5.m10945h();
    }

    /* renamed from: f */
    public final C7447j5 m33674f() {
        return this.valueCase_ == 3 ? (C7447j5) this.value_ : C7447j5.m31422i();
    }

    /* renamed from: g */
    public final C8145t5 m33675g() {
        return this.valueCase_ == 2 ? (C8145t5) this.value_ : C8145t5.m34562q();
    }

    /* renamed from: h */
    public final C0875N5 m33676h() {
        return this.valueCase_ == 8 ? (C0875N5) this.value_ : C0875N5.m4889e();
    }

    /* renamed from: j */
    public final C11512iw0 m33677j() {
        return this.valueCase_ == 1 ? (C11512iw0) this.value_ : C11512iw0.m31347e();
    }

    /* renamed from: k */
    public final C11501is1 m33678k() {
        return this.valueCase_ == 5 ? (C11501is1) this.value_ : C11501is1.m31342f();
    }

    /* renamed from: l */
    public final boolean m33679l() {
        return this.valueCase_ == 1;
    }
}
