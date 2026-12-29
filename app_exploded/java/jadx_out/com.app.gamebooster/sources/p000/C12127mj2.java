package p000;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3091j;

/* renamed from: mj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12127mj2 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int APP_START_TIME_FIELD_NUMBER = 8;
    public static final int CURRENT_STATE_FIELD_NUMBER = 6;
    private static final C12127mj2 DEFAULT_INSTANCE;
    public static final int DEVELOPER_CONSENT_FIELD_NUMBER = 4;
    public static final int LIMITED_SESSION_TOKEN_FIELD_NUMBER = 10;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PII_FIELD_NUMBER = 3;
    public static final int SDK_START_TIME_FIELD_NUMBER = 9;
    public static final int SESSION_TOKEN_FIELD_NUMBER = 1;
    public static final int TEST_DATA_FIELD_NUMBER = 7;
    public static final int TIMESTAMPS_FIELD_NUMBER = 2;
    public static final int WEBVIEW_VERSION_FIELD_NUMBER = 5;
    private C3091j appStartTime_;
    private int bitField0_;
    private AbstractC8264us currentState_;
    private C0835MS developerConsent_;
    private C11312hj2 limitedSessionToken_;
    private C9491Pn1 pii_;
    private C3091j sdkStartTime_;
    private AbstractC8264us sessionToken_;
    private F62 testData_;
    private C9737Ub2 timestamps_;
    private int webviewVersion_;

    static {
        C12127mj2 c12127mj2 = new C12127mj2();
        DEFAULT_INSTANCE = c12127mj2;
        AbstractC3086e.registerDefaultInstance(C12127mj2.class, c12127mj2);
    }

    public C12127mj2() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.sessionToken_ = c8065rs;
        this.currentState_ = c8065rs;
    }

    /* renamed from: e */
    public static void m32515e(C12127mj2 c12127mj2, AbstractC8264us abstractC8264us) {
        c12127mj2.getClass();
        c12127mj2.bitField0_ |= 1;
        c12127mj2.sessionToken_ = abstractC8264us;
    }

    /* renamed from: f */
    public static void m32516f(C12127mj2 c12127mj2, C9737Ub2 c9737Ub2) {
        c12127mj2.getClass();
        c12127mj2.timestamps_ = c9737Ub2;
        c12127mj2.bitField0_ |= 2;
    }

    /* renamed from: g */
    public static void m32517g(C12127mj2 c12127mj2, C9491Pn1 c9491Pn1) {
        c12127mj2.getClass();
        c12127mj2.pii_ = c9491Pn1;
        c12127mj2.bitField0_ |= 4;
    }

    /* renamed from: h */
    public static void m32518h(C12127mj2 c12127mj2, C0835MS c0835ms) {
        c12127mj2.getClass();
        c12127mj2.developerConsent_ = c0835ms;
        c12127mj2.bitField0_ |= 8;
    }

    /* renamed from: i */
    public static void m32519i(C12127mj2 c12127mj2, C3091j c3091j) {
        c12127mj2.getClass();
        c12127mj2.appStartTime_ = c3091j;
        c12127mj2.bitField0_ |= 128;
    }

    /* renamed from: j */
    public static void m32520j(C12127mj2 c12127mj2, C3091j c3091j) {
        c12127mj2.getClass();
        c12127mj2.sdkStartTime_ = c3091j;
        c12127mj2.bitField0_ |= 256;
    }

    /* renamed from: k */
    public static void m32521k(C12127mj2 c12127mj2, C11312hj2 c11312hj2) {
        c12127mj2.getClass();
        c12127mj2.limitedSessionToken_ = c11312hj2;
        c12127mj2.bitField0_ |= 512;
    }

    /* renamed from: l */
    public static C12127mj2 m32522l() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: o */
    public static C11964lj2 m32523o() {
        return (C11964lj2) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ည\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005င\u0004\u0006ည\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t", new Object[]{"bitField0_", "sessionToken_", "timestamps_", "pii_", "developerConsent_", "webviewVersion_", "currentState_", "testData_", "appStartTime_", "sdkStartTime_", "limitedSessionToken_"});
            case 3:
                return new C12127mj2();
            case 4:
                return new C11964lj2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12127mj2.class) {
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

    /* renamed from: m */
    public final AbstractC8264us m32524m() {
        return this.sessionToken_;
    }

    /* renamed from: n */
    public final C9737Ub2 m32525n() {
        C9737Ub2 c9737Ub2 = this.timestamps_;
        return c9737Ub2 == null ? C9737Ub2.m7365h() : c9737Ub2;
    }
}
