package p000;

import androidx.media3.common.C1848C;
import com.google.protobuf.AbstractC3086e;
import java.util.Collections;
import java.util.Map;

/* renamed from: Hj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9050Hj0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_FORMAT_FIELD_NUMBER = 15;
    public static final int BANNER_SIZE_FIELD_NUMBER = 22;
    public static final int CAMPAIGN_STATE_FIELD_NUMBER = 10;
    public static final int CLIENT_INFO_FIELD_NUMBER = 4;
    public static final int DATA_LIBRARY_COMMON_ATTRIBUTES_FIELD_NUMBER = 25;
    private static final C9050Hj0 DEFAULT_INSTANCE;
    public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 8;
    public static final int EXTERNAL_USER_IDENTIFIER_FIELD_NUMBER = 24;
    public static final int EXTRAS_FIELD_NUMBER = 19;
    public static final int INITIALIZATION_DATA_FIELD_NUMBER = 14;
    public static final int LIMITED_SESSION_TOKEN_FIELD_NUMBER = 13;
    public static final int MEDIATION_AD_UNIT_ID_FIELD_NUMBER = 23;
    public static final int MEDIATION_INFO_FIELD_NUMBER = 20;
    public static final int OFFERWALL_ENABLED_FIELD_NUMBER = 18;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PII_FIELD_NUMBER = 9;
    public static final int PLACEMENT_ID_FIELD_NUMBER = 21;
    public static final int SCAR_SIGNALS_COLLECTED_FIELD_NUMBER = 12;
    public static final int SESSION_COUNTERS_FIELD_NUMBER = 6;
    public static final int SESSION_TOKEN_FIELD_NUMBER = 3;
    public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 7;
    public static final int TCF_FIELD_NUMBER = 11;
    public static final int TEST_DATA_FIELD_NUMBER = 16;
    public static final int TIMESTAMPS_FIELD_NUMBER = 5;
    public static final int TOKEN_COUNTERS_FIELD_NUMBER = 17;
    public static final int TOKEN_ID_FIELD_NUMBER = 1;
    public static final int TOKEN_NUMBER_FIELD_NUMBER = 2;
    public static final int WASM_DATA_FIELD_NUMBER = 26;
    private int adFormat_;
    private C8002r5 bannerSize_;
    private int bitField0_;
    private C1982bu campaignState_;
    private C1325Tx clientInfo_;
    private AbstractC8264us dataLibraryCommonAttributes_;
    private C0102BY dynamicDeviceInfo_;
    private String externalUserIdentifier_;
    private QV0 extras_ = QV0.f12502b;
    private C9668Sv0 initializationData_;
    private C11312hj2 limitedSessionToken_;
    private String mediationAdUnitId_;
    private MY0 mediationInfo_;
    private boolean offerwallEnabled_;
    private C9491Pn1 pii_;
    private String placementId_;
    private boolean scarSignalsCollected_;
    private C11755kR1 sessionCounters_;
    private AbstractC8264us sessionToken_;
    private A02 staticDeviceInfo_;
    private AbstractC8264us tcf_;
    private F62 testData_;
    private C9737Ub2 timestamps_;
    private C9158Jj0 tokenCounters_;
    private AbstractC8264us tokenId_;
    private int tokenNumber_;
    private AbstractC8264us wasmData_;

    static {
        C9050Hj0 c9050Hj0 = new C9050Hj0();
        DEFAULT_INSTANCE = c9050Hj0;
        AbstractC3086e.registerDefaultInstance(C9050Hj0.class, c9050Hj0);
    }

    public C9050Hj0() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.tokenId_ = c8065rs;
        this.sessionToken_ = c8065rs;
        this.tcf_ = c8065rs;
        this.placementId_ = "";
        this.mediationAdUnitId_ = "";
        this.externalUserIdentifier_ = "";
        this.dataLibraryCommonAttributes_ = c8065rs;
        this.wasmData_ = c8065rs;
    }

    /* renamed from: A */
    public static void m3277A(C9050Hj0 c9050Hj0, C8065rs c8065rs) {
        c9050Hj0.getClass();
        c9050Hj0.bitField0_ |= 524288;
        c9050Hj0.dataLibraryCommonAttributes_ = c8065rs;
    }

    /* renamed from: B */
    public static void m3278B(C9050Hj0 c9050Hj0, C8065rs c8065rs) {
        c9050Hj0.getClass();
        c9050Hj0.bitField0_ |= 1048576;
        c9050Hj0.wasmData_ = c8065rs;
    }

    /* renamed from: C */
    public static void m3279C(C9050Hj0 c9050Hj0, AbstractC8264us abstractC8264us) {
        c9050Hj0.getClass();
        c9050Hj0.tokenId_ = abstractC8264us;
    }

    /* renamed from: G */
    public static C8942Fj0 m3280G() {
        return (C8942Fj0) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: e */
    public static void m3281e(C9050Hj0 c9050Hj0, int i) {
        c9050Hj0.tokenNumber_ = i;
    }

    /* renamed from: f */
    public static void m3282f(C9050Hj0 c9050Hj0, AbstractC8264us abstractC8264us) {
        c9050Hj0.getClass();
        c9050Hj0.sessionToken_ = abstractC8264us;
    }

    /* renamed from: g */
    public static void m3283g(C9050Hj0 c9050Hj0, C1325Tx c1325Tx) {
        c9050Hj0.getClass();
        c9050Hj0.clientInfo_ = c1325Tx;
        c9050Hj0.bitField0_ |= 1;
    }

    /* renamed from: h */
    public static void m3284h(C9050Hj0 c9050Hj0, C9737Ub2 c9737Ub2) {
        c9050Hj0.getClass();
        c9050Hj0.timestamps_ = c9737Ub2;
        c9050Hj0.bitField0_ |= 2;
    }

    /* renamed from: i */
    public static void m3285i(C9050Hj0 c9050Hj0, C11755kR1 c11755kR1) {
        c9050Hj0.getClass();
        c9050Hj0.sessionCounters_ = c11755kR1;
        c9050Hj0.bitField0_ |= 4;
    }

    /* renamed from: j */
    public static void m3286j(C9050Hj0 c9050Hj0, A02 a02) {
        c9050Hj0.getClass();
        a02.getClass();
        c9050Hj0.staticDeviceInfo_ = a02;
        c9050Hj0.bitField0_ |= 8;
    }

    /* renamed from: k */
    public static void m3287k(C9050Hj0 c9050Hj0, C0102BY c0102by) {
        c9050Hj0.getClass();
        c9050Hj0.dynamicDeviceInfo_ = c0102by;
        c9050Hj0.bitField0_ |= 16;
    }

    /* renamed from: l */
    public static void m3288l(C9050Hj0 c9050Hj0, C9491Pn1 c9491Pn1) {
        c9050Hj0.getClass();
        c9050Hj0.pii_ = c9491Pn1;
        c9050Hj0.bitField0_ |= 32;
    }

    /* renamed from: m */
    public static void m3289m(C9050Hj0 c9050Hj0, C1982bu c1982bu) {
        c9050Hj0.getClass();
        c9050Hj0.campaignState_ = c1982bu;
        c9050Hj0.bitField0_ |= 64;
    }

    /* renamed from: n */
    public static void m3290n(C9050Hj0 c9050Hj0, C8065rs c8065rs) {
        c9050Hj0.getClass();
        c9050Hj0.bitField0_ |= 128;
        c9050Hj0.tcf_ = c8065rs;
    }

    /* renamed from: o */
    public static void m3291o(C9050Hj0 c9050Hj0, C11312hj2 c11312hj2) {
        c9050Hj0.getClass();
        c9050Hj0.limitedSessionToken_ = c11312hj2;
        c9050Hj0.bitField0_ |= 512;
    }

    /* renamed from: p */
    public static void m3292p(C9050Hj0 c9050Hj0, C9668Sv0 c9668Sv0) {
        c9050Hj0.getClass();
        c9050Hj0.initializationData_ = c9668Sv0;
        c9050Hj0.bitField0_ |= 1024;
    }

    /* renamed from: q */
    public static void m3293q(C9050Hj0 c9050Hj0, EnumC6473e5 enumC6473e5) {
        c9050Hj0.getClass();
        c9050Hj0.adFormat_ = enumC6473e5.getNumber();
        c9050Hj0.bitField0_ |= 2048;
    }

    /* renamed from: r */
    public static void m3294r(C9050Hj0 c9050Hj0, F62 f62) {
        c9050Hj0.getClass();
        c9050Hj0.testData_ = f62;
        c9050Hj0.bitField0_ |= 4096;
    }

    /* renamed from: s */
    public static void m3295s(C9050Hj0 c9050Hj0, C9158Jj0 c9158Jj0) {
        c9050Hj0.getClass();
        c9050Hj0.tokenCounters_ = c9158Jj0;
        c9050Hj0.bitField0_ |= 8192;
    }

    /* renamed from: t */
    public static void m3296t(C9050Hj0 c9050Hj0, boolean z) {
        c9050Hj0.bitField0_ |= 16384;
        c9050Hj0.offerwallEnabled_ = z;
    }

    /* renamed from: u */
    public static QV0 m3297u(C9050Hj0 c9050Hj0) {
        QV0 qv0 = c9050Hj0.extras_;
        if (!qv0.f12503a) {
            c9050Hj0.extras_ = qv0.m6048c();
        }
        return c9050Hj0.extras_;
    }

    /* renamed from: v */
    public static void m3298v(C9050Hj0 c9050Hj0, MY0 my0) {
        c9050Hj0.getClass();
        c9050Hj0.mediationInfo_ = my0;
        c9050Hj0.bitField0_ |= 32768;
    }

    /* renamed from: w */
    public static void m3299w(C9050Hj0 c9050Hj0, String str) {
        c9050Hj0.getClass();
        c9050Hj0.placementId_ = str;
    }

    /* renamed from: x */
    public static void m3300x(C9050Hj0 c9050Hj0, C8002r5 c8002r5) {
        c9050Hj0.getClass();
        c9050Hj0.bannerSize_ = c8002r5;
        c9050Hj0.bitField0_ |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
    }

    /* renamed from: y */
    public static void m3301y(C9050Hj0 c9050Hj0, String str) {
        c9050Hj0.getClass();
        c9050Hj0.bitField0_ |= 131072;
        c9050Hj0.mediationAdUnitId_ = str;
    }

    /* renamed from: z */
    public static void m3302z(C9050Hj0 c9050Hj0, String str) {
        c9050Hj0.getClass();
        c9050Hj0.bitField0_ |= 262144;
        c9050Hj0.externalUserIdentifier_ = str;
    }

    /* renamed from: D */
    public final Map m3303D() {
        return Collections.unmodifiableMap(this.extras_);
    }

    /* renamed from: E */
    public final boolean m3304E() {
        return (this.bitField0_ & 1024) != 0;
    }

    /* renamed from: F */
    public final boolean m3305F() {
        return (this.bitField0_ & 512) != 0;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001a\u0000\u0001\u0001\u001a\u001a\u0001\u0000\u0000\u0001\n\u0002\u0004\u0003\n\u0004ဉ\u0000\u0005ဉ\u0001\u0006ဉ\u0002\u0007ဉ\u0003\bဉ\u0004\tဉ\u0005\nဉ\u0006\u000bည\u0007\fဇ\b\rဉ\t\u000eဉ\n\u000fဌ\u000b\u0010ဉ\f\u0011ဉ\r\u0012ဇ\u000e\u00132\u0014ဉ\u000f\u0015Ȉ\u0016ဉ\u0010\u0017ለ\u0011\u0018ለ\u0012\u0019ည\u0013\u001aည\u0014", new Object[]{"bitField0_", "tokenId_", "tokenNumber_", "sessionToken_", "clientInfo_", "timestamps_", "sessionCounters_", "staticDeviceInfo_", "dynamicDeviceInfo_", "pii_", "campaignState_", "tcf_", "scarSignalsCollected_", "limitedSessionToken_", "initializationData_", "adFormat_", "testData_", "tokenCounters_", "offerwallEnabled_", "extras_", AbstractC8996Gj0.f5198a, "mediationInfo_", "placementId_", "bannerSize_", "mediationAdUnitId_", "externalUserIdentifier_", "dataLibraryCommonAttributes_", "wasmData_"});
            case 3:
                return new C9050Hj0();
            case 4:
                return new C8942Fj0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C9050Hj0.class) {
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
