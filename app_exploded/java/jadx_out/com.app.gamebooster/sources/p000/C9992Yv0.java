package p000;

import androidx.media3.common.C1848C;
import com.google.protobuf.AbstractC3086e;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: Yv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9992Yv0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ANALYTICS_USER_ID_FIELD_NUMBER = 8;
    public static final int AUID_FIELD_NUMBER = 7;
    public static final int AUID_STRING_FIELD_NUMBER = 11;
    public static final int CACHE_FIELD_NUMBER = 5;
    public static final int CLIENT_INFO_FIELD_NUMBER = 1;
    private static final C9992Yv0 DEFAULT_INSTANCE;
    public static final int DEVICE_INFO_FIELD_NUMBER = 9;
    public static final int EXTERNAL_USER_IDENTIFIER_FIELD_NUMBER = 15;
    public static final int EXTRAS_FIELD_NUMBER = 16;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 19;
    public static final int IDFI_FIELD_NUMBER = 3;
    public static final int INSTALL_REFERRER_FIELD_NUMBER = 18;
    public static final int INSTALL_SOURCE_FIELD_NUMBER = 21;
    public static final int IS_FIRST_INIT_FIELD_NUMBER = 10;
    public static final int LEGACY_FLOW_USER_CONSENT_FIELD_NUMBER = 6;
    public static final int MODULE_INIT_PARAMS_FIELD_NUMBER = 20;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PRIVACY_FIELD_NUMBER = 2;
    public static final int QUICK_CAPABILITIES_FIELD_NUMBER = 22;
    public static final int SESSION_ID_FIELD_NUMBER = 4;
    public static final int TCF_FIELD_NUMBER = 23;
    public static final int UADS_INIT_BLOB_FIELD_NUMBER = 12;
    public static final int UNITY_BUILD_GUID_FIELD_NUMBER = 17;
    public static final int UNITY_INSTALLATION_ID_FIELD_NUMBER = 13;
    public static final int UNITY_MEGA_SESSION_ID_FIELD_NUMBER = 14;
    private String analyticsUserId_;
    private String auidString_;
    private AbstractC8264us auid_;
    private int bitField0_;
    private AbstractC8264us cache_;
    private C1325Tx clientInfo_;
    private C9830Vv0 deviceInfo_;
    private String externalUserIdentifier_;
    private QV0 extras_ = QV0.f12502b;
    private String googleAppId_;
    private String idfi_;
    private C10207aw0 installReferrer_;
    private String installSource_;
    private boolean isFirstInit_;
    private String legacyFlowUserConsent_;
    private InterfaceC11844ky0 moduleInitParams_;
    private AbstractC8264us privacy_;
    private C11186gw0 quickCapabilities_;
    private AbstractC8264us sessionId_;
    private AbstractC8264us tcf_;
    private AbstractC8264us uadsInitBlob_;
    private String unityBuildGuid_;
    private AbstractC8264us unityInstallationId_;
    private AbstractC8264us unityMegaSessionId_;

    static {
        C9992Yv0 c9992Yv0 = new C9992Yv0();
        DEFAULT_INSTANCE = c9992Yv0;
        AbstractC3086e.registerDefaultInstance(C9992Yv0.class, c9992Yv0);
    }

    public C9992Yv0() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.privacy_ = c8065rs;
        this.idfi_ = "";
        this.sessionId_ = c8065rs;
        this.cache_ = c8065rs;
        this.legacyFlowUserConsent_ = "";
        this.auid_ = c8065rs;
        this.analyticsUserId_ = "";
        this.auidString_ = "";
        this.uadsInitBlob_ = c8065rs;
        this.unityInstallationId_ = c8065rs;
        this.unityMegaSessionId_ = c8065rs;
        this.externalUserIdentifier_ = "";
        this.unityBuildGuid_ = "";
        this.googleAppId_ = "";
        this.moduleInitParams_ = AbstractC3086e.emptyProtobufList();
        this.installSource_ = "";
        this.tcf_ = c8065rs;
    }

    /* renamed from: A */
    public static void m8731A(C9992Yv0 c9992Yv0, AbstractC8264us abstractC8264us) {
        c9992Yv0.getClass();
        abstractC8264us.getClass();
        c9992Yv0.bitField0_ |= 256;
        c9992Yv0.uadsInitBlob_ = abstractC8264us;
    }

    /* renamed from: B */
    public static void m8732B(C9992Yv0 c9992Yv0, C8065rs c8065rs) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 512;
        c9992Yv0.unityInstallationId_ = c8065rs;
    }

    /* renamed from: C */
    public static void m8733C(C9992Yv0 c9992Yv0, C8065rs c8065rs) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 1024;
        c9992Yv0.unityMegaSessionId_ = c8065rs;
    }

    /* renamed from: D */
    public static void m8734D(C9992Yv0 c9992Yv0, String str) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 2048;
        c9992Yv0.externalUserIdentifier_ = str;
    }

    /* renamed from: E */
    public static void m8735E(C9992Yv0 c9992Yv0) {
        c9992Yv0.bitField0_ &= -2049;
        c9992Yv0.externalUserIdentifier_ = DEFAULT_INSTANCE.externalUserIdentifier_;
    }

    /* renamed from: F */
    public static QV0 m8736F(C9992Yv0 c9992Yv0) {
        QV0 qv0 = c9992Yv0.extras_;
        if (!qv0.f12503a) {
            c9992Yv0.extras_ = qv0.m6048c();
        }
        return c9992Yv0.extras_;
    }

    /* renamed from: G */
    public static void m8737G(C9992Yv0 c9992Yv0, String str) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 4096;
        c9992Yv0.unityBuildGuid_ = str;
    }

    /* renamed from: N */
    public static C9884Wv0 m8738N() {
        return (C9884Wv0) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: e */
    public static void m8739e(C9992Yv0 c9992Yv0, C10207aw0 c10207aw0) {
        c9992Yv0.getClass();
        c9992Yv0.installReferrer_ = c10207aw0;
        c9992Yv0.bitField0_ |= 8192;
    }

    /* renamed from: f */
    public static void m8740f(C9992Yv0 c9992Yv0, String str) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 16384;
        c9992Yv0.googleAppId_ = str;
    }

    /* renamed from: g */
    public static void m8741g(C9992Yv0 c9992Yv0, Iterable iterable) {
        InterfaceC11844ky0 interfaceC11844ky0 = c9992Yv0.moduleInitParams_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            c9992Yv0.moduleInitParams_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll(iterable, (List) c9992Yv0.moduleInitParams_);
    }

    /* renamed from: h */
    public static void m8742h(C9992Yv0 c9992Yv0, String str) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 32768;
        c9992Yv0.installSource_ = str;
    }

    /* renamed from: i */
    public static void m8743i(C9992Yv0 c9992Yv0, C11186gw0 c11186gw0) {
        c9992Yv0.getClass();
        c9992Yv0.quickCapabilities_ = c11186gw0;
        c9992Yv0.bitField0_ |= C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
    }

    /* renamed from: j */
    public static void m8744j(C9992Yv0 c9992Yv0, C8065rs c8065rs) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 131072;
        c9992Yv0.tcf_ = c8065rs;
    }

    /* renamed from: k */
    public static void m8745k(C9992Yv0 c9992Yv0) {
        c9992Yv0.bitField0_ &= -131073;
        c9992Yv0.tcf_ = DEFAULT_INSTANCE.tcf_;
    }

    /* renamed from: l */
    public static void m8746l(C9992Yv0 c9992Yv0, C1325Tx c1325Tx) {
        c9992Yv0.getClass();
        c9992Yv0.clientInfo_ = c1325Tx;
        c9992Yv0.bitField0_ |= 1;
    }

    /* renamed from: m */
    public static void m8747m(C9992Yv0 c9992Yv0, AbstractC8264us abstractC8264us) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 2;
        c9992Yv0.privacy_ = abstractC8264us;
    }

    /* renamed from: n */
    public static void m8748n(C9992Yv0 c9992Yv0) {
        c9992Yv0.bitField0_ &= -3;
        c9992Yv0.privacy_ = DEFAULT_INSTANCE.privacy_;
    }

    /* renamed from: o */
    public static void m8749o(C9992Yv0 c9992Yv0, String str) {
        c9992Yv0.getClass();
        c9992Yv0.idfi_ = str;
    }

    /* renamed from: p */
    public static void m8750p(C9992Yv0 c9992Yv0, AbstractC8264us abstractC8264us) {
        c9992Yv0.getClass();
        c9992Yv0.sessionId_ = abstractC8264us;
    }

    /* renamed from: q */
    public static void m8751q(C9992Yv0 c9992Yv0, AbstractC8264us abstractC8264us) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 4;
        c9992Yv0.cache_ = abstractC8264us;
    }

    /* renamed from: r */
    public static void m8752r(C9992Yv0 c9992Yv0, String str) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 8;
        c9992Yv0.legacyFlowUserConsent_ = str;
    }

    /* renamed from: s */
    public static void m8753s(C9992Yv0 c9992Yv0) {
        c9992Yv0.bitField0_ &= -9;
        c9992Yv0.legacyFlowUserConsent_ = DEFAULT_INSTANCE.legacyFlowUserConsent_;
    }

    /* renamed from: t */
    public static void m8754t(C9992Yv0 c9992Yv0, AbstractC8264us abstractC8264us) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 16;
        c9992Yv0.auid_ = abstractC8264us;
    }

    /* renamed from: u */
    public static void m8755u(C9992Yv0 c9992Yv0) {
        c9992Yv0.bitField0_ &= -17;
        c9992Yv0.auid_ = DEFAULT_INSTANCE.auid_;
    }

    /* renamed from: v */
    public static void m8756v(C9992Yv0 c9992Yv0, String str) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 32;
        c9992Yv0.analyticsUserId_ = str;
    }

    /* renamed from: w */
    public static void m8757w(C9992Yv0 c9992Yv0, C9830Vv0 c9830Vv0) {
        c9992Yv0.getClass();
        c9992Yv0.deviceInfo_ = c9830Vv0;
        c9992Yv0.bitField0_ |= 64;
    }

    /* renamed from: x */
    public static void m8758x(C9992Yv0 c9992Yv0, boolean z) {
        c9992Yv0.isFirstInit_ = z;
    }

    /* renamed from: y */
    public static void m8759y(C9992Yv0 c9992Yv0, String str) {
        c9992Yv0.getClass();
        c9992Yv0.bitField0_ |= 128;
        c9992Yv0.auidString_ = str;
    }

    /* renamed from: z */
    public static void m8760z(C9992Yv0 c9992Yv0) {
        c9992Yv0.bitField0_ &= -129;
        c9992Yv0.auidString_ = DEFAULT_INSTANCE.auidString_;
    }

    /* renamed from: H */
    public final C9830Vv0 m8761H() {
        C9830Vv0 c9830Vv0 = this.deviceInfo_;
        return c9830Vv0 == null ? C9830Vv0.m7798t() : c9830Vv0;
    }

    /* renamed from: I */
    public final Map m8762I() {
        return Collections.unmodifiableMap(this.extras_);
    }

    /* renamed from: J */
    public final boolean m8763J() {
        return this.isFirstInit_;
    }

    /* renamed from: K */
    public final List m8764K() {
        return this.moduleInitParams_;
    }

    /* renamed from: L */
    public final AbstractC8264us m8765L() {
        return this.uadsInitBlob_;
    }

    /* renamed from: M */
    public final boolean m8766M() {
        return (this.bitField0_ & 256) != 0;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0017\u0000\u0001\u0001\u0017\u0017\u0001\u0001\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003Ȉ\u0004\n\u0005ည\u0002\u0006ለ\u0003\u0007ည\u0004\bለ\u0005\tဉ\u0006\n\u0007\u000bለ\u0007\fည\b\rည\t\u000eည\n\u000fለ\u000b\u00102\u0011ለ\f\u0012ဉ\r\u0013ለ\u000e\u0014\u001b\u0015ለ\u000f\u0016ဉ\u0010\u0017ည\u0011", new Object[]{"bitField0_", "clientInfo_", "privacy_", "idfi_", "sessionId_", "cache_", "legacyFlowUserConsent_", "auid_", "analyticsUserId_", "deviceInfo_", "isFirstInit_", "auidString_", "uadsInitBlob_", "unityInstallationId_", "unityMegaSessionId_", "externalUserIdentifier_", "extras_", AbstractC9938Xv0.f18111a, "unityBuildGuid_", "installReferrer_", "googleAppId_", "moduleInitParams_", C13976y11.class, "installSource_", "quickCapabilities_", "tcf_"});
            case 3:
                return new C9992Yv0();
            case 4:
                return new C9884Wv0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C9992Yv0.class) {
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
