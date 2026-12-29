package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: aw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10207aw0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CLICK_TIME_FIELD_NUMBER = 2;
    private static final C10207aw0 DEFAULT_INSTANCE;
    public static final int INSTALL_TIME_FIELD_NUMBER = 3;
    public static final int INSTANT_EXPERIENCE_LUNCH_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int URL_FIELD_NUMBER = 1;
    private long clickTime_;
    private long installTime_;
    private boolean instantExperienceLunch_;
    private String url_ = "";

    static {
        C10207aw0 c10207aw0 = new C10207aw0();
        DEFAULT_INSTANCE = c10207aw0;
        AbstractC3086e.registerDefaultInstance(C10207aw0.class, c10207aw0);
    }

    /* renamed from: e */
    public static void m10486e(C10207aw0 c10207aw0, String str) {
        c10207aw0.getClass();
        c10207aw0.url_ = str;
    }

    /* renamed from: f */
    public static void m10487f(C10207aw0 c10207aw0, long j) {
        c10207aw0.clickTime_ = j;
    }

    /* renamed from: g */
    public static void m10488g(C10207aw0 c10207aw0, long j) {
        c10207aw0.installTime_ = j;
    }

    /* renamed from: h */
    public static void m10489h(C10207aw0 c10207aw0, boolean z) {
        c10207aw0.instantExperienceLunch_ = z;
    }

    /* renamed from: i */
    public static C10046Zv0 m10490i() {
        return (C10046Zv0) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\u0007", new Object[]{"url_", "clickTime_", "installTime_", "instantExperienceLunch_"});
            case 3:
                return new C10207aw0();
            case 4:
                return new C10046Zv0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C10207aw0.class) {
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
}
