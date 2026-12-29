package p000;

import com.google.protobuf.AbstractC3086e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MY0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ADAPTER_VERSION_FIELD_NUMBER = 4;
    public static final int CUSTOM_NAME_FIELD_NUMBER = 2;
    private static final MY0 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PROVIDER_FIELD_NUMBER = 1;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int bitField0_;
    private int provider_;
    private String customName_ = "";
    private String version_ = "";
    private String adapterVersion_ = "";

    static {
        MY0 my0 = new MY0();
        DEFAULT_INSTANCE = my0;
        AbstractC3086e.registerDefaultInstance(MY0.class, my0);
    }

    /* renamed from: e */
    public static void m4743e(MY0 my0, String str) {
        my0.getClass();
        my0.bitField0_ |= 4;
        my0.adapterVersion_ = str;
    }

    /* renamed from: f */
    public static void m4744f(MY0 my0, EnumC1388Ux enumC1388Ux) {
        my0.getClass();
        my0.provider_ = enumC1388Ux.getNumber();
    }

    /* renamed from: g */
    public static void m4745g(MY0 my0, String str) {
        my0.getClass();
        my0.bitField0_ |= 1;
        my0.customName_ = str;
    }

    /* renamed from: h */
    public static void m4746h(MY0 my0, String str) {
        my0.getClass();
        my0.bitField0_ |= 2;
        my0.version_ = str;
    }

    /* renamed from: i */
    public static LY0 m4747i() {
        return (LY0) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002ለ\u0000\u0003ለ\u0001\u0004ለ\u0002", new Object[]{"bitField0_", "provider_", "customName_", "version_", "adapterVersion_"});
            case 3:
                return new MY0();
            case 4:
                return new LY0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (MY0.class) {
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
