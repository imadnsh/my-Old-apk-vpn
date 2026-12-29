package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: Pn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9491Pn1 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ADVERTISING_ID_FIELD_NUMBER = 1;
    public static final int APPSET_ID_FIELD_NUMBER = 5;
    private static final C9491Pn1 DEFAULT_INSTANCE;
    public static final int FID_FIELD_NUMBER = 4;
    public static final int OPEN_ADVERTISING_TRACKING_ID_FIELD_NUMBER = 3;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int VENDOR_ID_FIELD_NUMBER = 2;
    private AbstractC8264us advertisingId_;
    private String appsetId_;
    private int bitField0_;
    private String fid_;
    private AbstractC8264us openAdvertisingTrackingId_;
    private AbstractC8264us vendorId_;

    static {
        C9491Pn1 c9491Pn1 = new C9491Pn1();
        DEFAULT_INSTANCE = c9491Pn1;
        AbstractC3086e.registerDefaultInstance(C9491Pn1.class, c9491Pn1);
    }

    public C9491Pn1() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.advertisingId_ = c8065rs;
        this.vendorId_ = c8065rs;
        this.openAdvertisingTrackingId_ = c8065rs;
        this.fid_ = "";
        this.appsetId_ = "";
    }

    /* renamed from: e */
    public static void m5695e(C9491Pn1 c9491Pn1, AbstractC8264us abstractC8264us) {
        c9491Pn1.getClass();
        c9491Pn1.advertisingId_ = abstractC8264us;
    }

    /* renamed from: f */
    public static void m5696f(C9491Pn1 c9491Pn1, String str) {
        c9491Pn1.getClass();
        str.getClass();
        c9491Pn1.bitField0_ |= 2;
        c9491Pn1.appsetId_ = str;
    }

    /* renamed from: g */
    public static void m5697g(C9491Pn1 c9491Pn1, AbstractC8264us abstractC8264us) {
        c9491Pn1.getClass();
        c9491Pn1.openAdvertisingTrackingId_ = abstractC8264us;
    }

    /* renamed from: h */
    public static void m5698h(C9491Pn1 c9491Pn1, String str) {
        c9491Pn1.getClass();
        str.getClass();
        c9491Pn1.bitField0_ |= 1;
        c9491Pn1.fid_ = str;
    }

    /* renamed from: k */
    public static C9437On1 m5699k() {
        return (C9437On1) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n\u0004ለ\u0000\u0005ለ\u0001", new Object[]{"bitField0_", "advertisingId_", "vendorId_", "openAdvertisingTrackingId_", "fid_", "appsetId_"});
            case 3:
                return new C9491Pn1();
            case 4:
                return new C9437On1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C9491Pn1.class) {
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
    public final String m5700i() {
        return this.appsetId_;
    }

    /* renamed from: j */
    public final String m5701j() {
        return this.fid_;
    }
}
