package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: l31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11860l31 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ALLOWED_PII_FIELD_NUMBER = 13;
    public static final int CACHE_FIELD_NUMBER = 14;
    public static final int CURRENT_STATE_FIELD_NUMBER = 1;
    private static final C11860l31 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PRIVACY_FIELD_NUMBER = 11;
    public static final int PRIVACY_FSM_FIELD_NUMBER = 15;
    public static final int SESSION_COUNTERS_FIELD_NUMBER = 12;
    public static final int SESSION_TOKEN_FIELD_NUMBER = 10;
    private C0009A7 allowedPii_;
    private int bitField0_;
    private AbstractC8264us cache_;
    private AbstractC8264us currentState_;
    private AbstractC8264us privacyFsm_;
    private AbstractC8264us privacy_;
    private C11755kR1 sessionCounters_;
    private AbstractC8264us sessionToken_;

    static {
        C11860l31 c11860l31 = new C11860l31();
        DEFAULT_INSTANCE = c11860l31;
        AbstractC3086e.registerDefaultInstance(C11860l31.class, c11860l31);
    }

    public C11860l31() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.currentState_ = c8065rs;
        this.sessionToken_ = c8065rs;
        this.privacy_ = c8065rs;
        this.cache_ = c8065rs;
        this.privacyFsm_ = c8065rs;
    }

    /* renamed from: h */
    public static C11860l31 m32126h() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u000f\u0007\u0000\u0000\u0000\u0001ည\u0000\nည\u0001\u000bည\u0002\fဉ\u0003\rဉ\u0004\u000eည\u0005\u000fည\u0006", new Object[]{"bitField0_", "currentState_", "sessionToken_", "privacy_", "sessionCounters_", "allowedPii_", "cache_", "privacyFsm_"});
            case 3:
                return new C11860l31();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11860l31.class) {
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
    public final C0009A7 m32127e() {
        C0009A7 c0009a7 = this.allowedPii_;
        return c0009a7 == null ? C0009A7.m94i() : c0009a7;
    }

    /* renamed from: f */
    public final AbstractC8264us m32128f() {
        return this.cache_;
    }

    /* renamed from: g */
    public final AbstractC8264us m32129g() {
        return this.currentState_;
    }

    /* renamed from: i */
    public final AbstractC8264us m32130i() {
        return this.privacy_;
    }

    /* renamed from: j */
    public final AbstractC8264us m32131j() {
        return this.privacyFsm_;
    }

    /* renamed from: k */
    public final C11755kR1 m32132k() {
        C11755kR1 c11755kR1 = this.sessionCounters_;
        return c11755kR1 == null ? C11755kR1.m31935w() : c11755kR1;
    }

    /* renamed from: l */
    public final AbstractC8264us m32133l() {
        return this.sessionToken_;
    }

    /* renamed from: m */
    public final boolean m32134m() {
        return (this.bitField0_ & 32) != 0;
    }

    /* renamed from: n */
    public final boolean m32135n() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: o */
    public final boolean m32136o() {
        return (this.bitField0_ & 64) != 0;
    }

    /* renamed from: p */
    public final boolean m32137p() {
        return (this.bitField0_ & 8) != 0;
    }

    /* renamed from: q */
    public final boolean m32138q() {
        return (this.bitField0_ & 2) != 0;
    }
}
