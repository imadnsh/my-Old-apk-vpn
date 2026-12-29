package p000;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W41 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final W41 DEFAULT_INSTANCE;
    public static final int GET_TOKEN_TIMEOUT_MS_FIELD_NUMBER = 3;
    public static final int LOAD_TIMEOUT_MS_FIELD_NUMBER = 1;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SHOW_TIMEOUT_MS_FIELD_NUMBER = 2;
    private int getTokenTimeoutMs_;
    private int loadTimeoutMs_;
    private int showTimeoutMs_;

    static {
        W41 w41 = new W41();
        DEFAULT_INSTANCE = w41;
        AbstractC3086e.registerDefaultInstance(W41.class, w41);
    }

    /* renamed from: e */
    public static void m7827e(W41 w41) {
        w41.loadTimeoutMs_ = 30000;
    }

    /* renamed from: f */
    public static void m7828f(W41 w41) {
        w41.showTimeoutMs_ = 10000;
    }

    /* renamed from: g */
    public static void m7829g(W41 w41) {
        w41.getTokenTimeoutMs_ = UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS;
    }

    /* renamed from: h */
    public static W41 m7830h() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: l */
    public static V41 m7831l() {
        return (V41) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004", new Object[]{"loadTimeoutMs_", "showTimeoutMs_", "getTokenTimeoutMs_"});
            case 3:
                return new W41();
            case 4:
                return new V41(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (W41.class) {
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

    /* renamed from: i */
    public final int m7832i() {
        return this.getTokenTimeoutMs_;
    }

    /* renamed from: j */
    public final int m7833j() {
        return this.loadTimeoutMs_;
    }

    /* renamed from: k */
    public final int m7834k() {
        return this.showTimeoutMs_;
    }
}
