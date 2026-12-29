package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: A7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0009A7 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int APPSET_ID_FIELD_NUMBER = 4;
    private static final C0009A7 DEFAULT_INSTANCE;
    public static final int FID_FIELD_NUMBER = 3;
    public static final int IDFA_FIELD_NUMBER = 1;
    public static final int IDFV_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER;
    private boolean appsetId_;
    private boolean fid_;
    private boolean idfa_;
    private boolean idfv_;

    static {
        C0009A7 c0009a7 = new C0009A7();
        DEFAULT_INSTANCE = c0009a7;
        AbstractC3086e.registerDefaultInstance(C0009A7.class, c0009a7);
    }

    /* renamed from: e */
    public static void m91e(C0009A7 c0009a7, boolean z) {
        c0009a7.idfa_ = z;
    }

    /* renamed from: f */
    public static void m92f(C0009A7 c0009a7, boolean z) {
        c0009a7.idfv_ = z;
    }

    /* renamed from: g */
    public static void m93g(C0009A7 c0009a7, boolean z) {
        c0009a7.appsetId_ = z;
    }

    /* renamed from: i */
    public static C0009A7 m94i() {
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007", new Object[]{"idfa_", "idfv_", "fid_", "appsetId_"});
            case 3:
                return new C0009A7();
            case 4:
                return new C8549z7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C0009A7.class) {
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
    public final boolean m95h() {
        return this.appsetId_;
    }

    /* renamed from: j */
    public final boolean m96j() {
        return this.fid_;
    }

    /* renamed from: k */
    public final boolean m97k() {
        return this.idfa_;
    }

    /* renamed from: l */
    public final boolean m98l() {
        return this.idfv_;
    }
}
