package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: og0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12444og0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int BANNER_FIELD_NUMBER = 3;
    private static final C12444og0 DEFAULT_INSTANCE;
    public static final int INTERSTITIAL_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int REWARDED_FIELD_NUMBER = 1;
    public static final int TOKEN_ID_FIELD_NUMBER = 4;
    private AbstractC8264us banner_;
    private int bitField0_;
    private AbstractC8264us interstitial_;
    private AbstractC8264us rewarded_;
    private AbstractC8264us tokenId_;

    static {
        C12444og0 c12444og0 = new C12444og0();
        DEFAULT_INSTANCE = c12444og0;
        AbstractC3086e.registerDefaultInstance(C12444og0.class, c12444og0);
    }

    public C12444og0() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.rewarded_ = c8065rs;
        this.interstitial_ = c8065rs;
        this.banner_ = c8065rs;
        this.tokenId_ = c8065rs;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004\n", new Object[]{"bitField0_", "rewarded_", "interstitial_", "banner_", "tokenId_"});
            case 3:
                return new C12444og0();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12444og0.class) {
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
