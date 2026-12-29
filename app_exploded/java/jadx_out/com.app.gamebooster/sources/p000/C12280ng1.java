package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: ng1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12280ng1 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CACHED_ASSET_SIZE_BYTES_FIELD_NUMBER = 6;
    public static final int CACHE_HIT_FIELD_NUMBER = 5;
    public static final int CACHING_TIME_MS_FIELD_NUMBER = 7;
    private static final C12280ng1 DEFAULT_INSTANCE;
    public static final int ERROR_TOKEN_FIELD_NUMBER = 3;
    public static final int ERROR_TYPE_FIELD_NUMBER = 1;
    public static final int LOAD_TIME_MS_FIELD_NUMBER = 4;
    public static final int MANDATORY_FILES_CACHED_FIELD_NUMBER = 9;
    public static final int MANDATORY_FILES_REQUESTED_FIELD_NUMBER = 8;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER;
    private int bitField0_;
    private boolean cacheHit_;
    private long cachedAssetSizeBytes_;
    private long cachingTimeMs_;
    private int errorType_;
    private long loadTimeMs_;
    private int mandatoryFilesCached_;
    private int mandatoryFilesRequested_;
    private String message_ = "";
    private AbstractC8264us errorToken_ = AbstractC8264us.f58684b;

    static {
        C12280ng1 c12280ng1 = new C12280ng1();
        DEFAULT_INSTANCE = c12280ng1;
        AbstractC3086e.registerDefaultInstance(C12280ng1.class, c12280ng1);
    }

    /* renamed from: e */
    public static void m32790e(C12280ng1 c12280ng1, boolean z) {
        c12280ng1.bitField0_ |= 4;
        c12280ng1.cacheHit_ = z;
    }

    /* renamed from: f */
    public static void m32791f(C12280ng1 c12280ng1, long j) {
        c12280ng1.bitField0_ |= 8;
        c12280ng1.cachedAssetSizeBytes_ = j;
    }

    /* renamed from: g */
    public static void m32792g(C12280ng1 c12280ng1, long j) {
        c12280ng1.bitField0_ |= 16;
        c12280ng1.cachingTimeMs_ = j;
    }

    /* renamed from: h */
    public static void m32793h(C12280ng1 c12280ng1, int i) {
        c12280ng1.bitField0_ |= 32;
        c12280ng1.mandatoryFilesRequested_ = i;
    }

    /* renamed from: i */
    public static void m32794i(C12280ng1 c12280ng1, int i) {
        c12280ng1.bitField0_ |= 64;
        c12280ng1.mandatoryFilesCached_ = i;
    }

    /* renamed from: j */
    public static void m32795j(C12280ng1 c12280ng1, EnumC12445og1 enumC12445og1) {
        c12280ng1.getClass();
        c12280ng1.errorType_ = enumC12445og1.getNumber();
    }

    /* renamed from: k */
    public static void m32796k(C12280ng1 c12280ng1, String str) {
        c12280ng1.getClass();
        str.getClass();
        c12280ng1.message_ = str;
    }

    /* renamed from: l */
    public static void m32797l(C12280ng1 c12280ng1, AbstractC8264us abstractC8264us) {
        c12280ng1.getClass();
        c12280ng1.bitField0_ |= 1;
        c12280ng1.errorToken_ = abstractC8264us;
    }

    /* renamed from: m */
    public static void m32798m(C12280ng1 c12280ng1, long j) {
        c12280ng1.bitField0_ |= 2;
        c12280ng1.loadTimeMs_ = j;
    }

    /* renamed from: n */
    public static C12117mg1 m32799n() {
        return (C12117mg1) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003ည\u0000\u0004ဂ\u0001\u0005ဇ\u0002\u0006ဂ\u0003\u0007ဂ\u0004\bင\u0005\tင\u0006", new Object[]{"bitField0_", "errorType_", "message_", "errorToken_", "loadTimeMs_", "cacheHit_", "cachedAssetSizeBytes_", "cachingTimeMs_", "mandatoryFilesRequested_", "mandatoryFilesCached_"});
            case 3:
                return new C12280ng1();
            case 4:
                return new C12117mg1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12280ng1.class) {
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
