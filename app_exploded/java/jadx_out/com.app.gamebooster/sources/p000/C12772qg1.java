package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: qg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12772qg1 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CACHED_ASSET_SIZE_BYTES_FIELD_NUMBER = 3;
    public static final int CACHE_HIT_FIELD_NUMBER = 2;
    public static final int CACHING_TIME_MS_FIELD_NUMBER = 4;
    private static final C12772qg1 DEFAULT_INSTANCE;
    public static final int LOAD_TIME_MS_FIELD_NUMBER = 1;
    public static final int MANDATORY_FILES_REQUESTED_FIELD_NUMBER = 5;
    private static volatile InterfaceC9865Wl1 PARSER;
    private int bitField0_;
    private boolean cacheHit_;
    private long cachedAssetSizeBytes_;
    private long cachingTimeMs_;
    private long loadTimeMs_;
    private int mandatoryFilesRequested_;

    static {
        C12772qg1 c12772qg1 = new C12772qg1();
        DEFAULT_INSTANCE = c12772qg1;
        AbstractC3086e.registerDefaultInstance(C12772qg1.class, c12772qg1);
    }

    /* renamed from: e */
    public static void m33602e(C12772qg1 c12772qg1, long j) {
        c12772qg1.bitField0_ |= 1;
        c12772qg1.loadTimeMs_ = j;
    }

    /* renamed from: f */
    public static void m33603f(C12772qg1 c12772qg1, boolean z) {
        c12772qg1.bitField0_ |= 2;
        c12772qg1.cacheHit_ = z;
    }

    /* renamed from: g */
    public static void m33604g(C12772qg1 c12772qg1, long j) {
        c12772qg1.bitField0_ |= 4;
        c12772qg1.cachedAssetSizeBytes_ = j;
    }

    /* renamed from: h */
    public static void m33605h(C12772qg1 c12772qg1, long j) {
        c12772qg1.bitField0_ |= 8;
        c12772qg1.cachingTimeMs_ = j;
    }

    /* renamed from: i */
    public static void m33606i(C12772qg1 c12772qg1, int i) {
        c12772qg1.bitField0_ |= 16;
        c12772qg1.mandatoryFilesRequested_ = i;
    }

    /* renamed from: j */
    public static C12609pg1 m33607j() {
        return (C12609pg1) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0004", new Object[]{"bitField0_", "loadTimeMs_", "cacheHit_", "cachedAssetSizeBytes_", "cachingTimeMs_", "mandatoryFilesRequested_"});
            case 3:
                return new C12772qg1();
            case 4:
                return new C12609pg1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12772qg1.class) {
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
