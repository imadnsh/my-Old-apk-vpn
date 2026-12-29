package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: g51, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11051g51 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ACCELEROMETER_COLLECTION_FIELD_NUMBER = 23;
    public static final int ADDITIONAL_STORE_PACKAGES_FIELD_NUMBER = 10;
    public static final int AD_OPERATIONS_FIELD_NUMBER = 6;
    public static final int AD_POLICY_FIELD_NUMBER = 3;
    public static final int CACHED_ASSETS_CONFIGURATION_FIELD_NUMBER = 11;
    public static final int CACHED_WEBVIEW_FILES_CONFIGURATION_FIELD_NUMBER = 13;
    public static final int DATA_LIBRARY_WASM_MODULE_FIELD_NUMBER = 25;
    public static final int DEBUG_SETTINGS_FIELD_NUMBER = 16;
    private static final C11051g51 DEFAULT_INSTANCE;
    public static final int DEFAULT_SHOW_COMPLETION_STATE_FIELD_NUMBER = 14;
    public static final int DIAGNOSTIC_EVENTS_FIELD_NUMBER = 1;
    public static final int DOWNLOAD_POLICY_FIELD_NUMBER = 15;
    public static final int ENABLE_IAP_EVENT_FIELD_NUMBER = 8;
    public static final int ENABLE_OM_FIELD_NUMBER = 9;
    public static final int FEATURE_FLAGS_FIELD_NUMBER = 7;
    public static final int INIT_POLICY_FIELD_NUMBER = 2;
    public static final int LEVEL_PLAY_APP_KEY_FIELD_NUMBER = 22;
    public static final int MAX_EXTRAS_SIZE_KB_FIELD_NUMBER = 17;
    public static final int MAX_RECEIPT_SIZE_MB_FIELD_NUMBER = 18;
    public static final int MAX_WEBVIEW_RESPONSE_SIZE_MB_FIELD_NUMBER = 27;
    public static final int MEDIATION_OVERRIDES_FIELD_NUMBER = 26;
    public static final int MONITORING_IDS_FIELD_NUMBER = 21;
    public static final int OBSERVABLE_ANDROID_ACTIVITIES_FIELD_NUMBER = 12;
    public static final int OBSERVABLE_VIEW_CONTROLLERS_FIELD_NUMBER = 20;
    public static final int OPERATIVE_EVENT_POLICY_FIELD_NUMBER = 4;
    public static final int OPTIMISTIC_INIT_DELAY_MS_FIELD_NUMBER = 24;
    public static final int OTHER_POLICY_FIELD_NUMBER = 5;
    public static final int OVERWRITE_INTENT_FLAG_ACTIVITY_FIELD_NUMBER = 19;
    private static volatile InterfaceC9865Wl1 PARSER;
    private U41 accelerometerCollection_;
    private W41 adOperations_;
    private C11703k51 adPolicy_;
    private int bitField0_;
    private Y41 cachedAssetsConfiguration_;
    private Y41 cachedWebviewFilesConfiguration_;
    private Z41 debugSettings_;
    private int defaultShowCompletionState_;
    private C10235b51 diagnosticEvents_;
    private C11703k51 downloadPolicy_;
    private boolean enableIapEvent_;
    private boolean enableOm_;
    private C10562d51 featureFlags_;
    private C11703k51 initPolicy_;
    private int maxExtrasSizeKb_;
    private int maxReceiptSizeMb_;
    private int maxWebviewResponseSizeMb_;
    private C10725e51 mediationOverrides_;
    private C11703k51 operativeEventPolicy_;
    private int optimisticInitDelayMs_;
    private C11703k51 otherPolicy_;
    private int overwriteIntentFlagActivity_;
    private int monitoringIdsMemoizedSerializedSize = -1;
    private InterfaceC11844ky0 additionalStorePackages_ = AbstractC3086e.emptyProtobufList();
    private InterfaceC11844ky0 observableAndroidActivities_ = AbstractC3086e.emptyProtobufList();
    private InterfaceC11844ky0 observableViewControllers_ = AbstractC3086e.emptyProtobufList();
    private InterfaceC11029fy0 monitoringIds_ = AbstractC3086e.emptyIntList();
    private String levelPlayAppKey_ = "";
    private AbstractC8264us dataLibraryWasmModule_ = AbstractC8264us.f58684b;

    static {
        C11051g51 c11051g51 = new C11051g51();
        DEFAULT_INSTANCE = c11051g51;
        AbstractC3086e.registerDefaultInstance(C11051g51.class, c11051g51);
    }

    /* renamed from: N */
    public static C10888f51 m29696N() {
        return (C10888f51) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: O */
    public static C11051g51 m29697O(AbstractC8264us abstractC8264us) {
        return (C11051g51) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
    }

    /* renamed from: e */
    public static void m29698e(C11051g51 c11051g51, C11703k51 c11703k51) {
        c11051g51.getClass();
        c11051g51.adPolicy_ = c11703k51;
        c11051g51.bitField0_ |= 4;
    }

    /* renamed from: f */
    public static void m29699f(C11051g51 c11051g51, C11703k51 c11703k51) {
        c11051g51.getClass();
        c11051g51.operativeEventPolicy_ = c11703k51;
        c11051g51.bitField0_ |= 8;
    }

    /* renamed from: g */
    public static void m29700g(C11051g51 c11051g51, C11703k51 c11703k51) {
        c11051g51.getClass();
        c11051g51.otherPolicy_ = c11703k51;
        c11051g51.bitField0_ |= 16;
    }

    /* renamed from: h */
    public static void m29701h(C11051g51 c11051g51, W41 w41) {
        c11051g51.getClass();
        c11051g51.adOperations_ = w41;
        c11051g51.bitField0_ |= 32;
    }

    /* renamed from: i */
    public static void m29702i(C11051g51 c11051g51, C10562d51 c10562d51) {
        c11051g51.getClass();
        c11051g51.featureFlags_ = c10562d51;
        c11051g51.bitField0_ |= 64;
    }

    /* renamed from: j */
    public static void m29703j(C11051g51 c11051g51, int i) {
        c11051g51.maxExtrasSizeKb_ = i;
    }

    /* renamed from: k */
    public static void m29704k(C11051g51 c11051g51, C10235b51 c10235b51) {
        c11051g51.getClass();
        c11051g51.diagnosticEvents_ = c10235b51;
        c11051g51.bitField0_ |= 1;
    }

    /* renamed from: l */
    public static void m29705l(C11051g51 c11051g51, C11703k51 c11703k51) {
        c11051g51.getClass();
        c11703k51.getClass();
        c11051g51.initPolicy_ = c11703k51;
        c11051g51.bitField0_ |= 2;
    }

    /* renamed from: u */
    public static C11051g51 m29706u() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public final C11703k51 m29707A() {
        C11703k51 c11703k51 = this.initPolicy_;
        return c11703k51 == null ? C11703k51.m31839g() : c11703k51;
    }

    /* renamed from: B */
    public final String m29708B() {
        return this.levelPlayAppKey_;
    }

    /* renamed from: C */
    public final int m29709C() {
        return this.maxExtrasSizeKb_;
    }

    /* renamed from: D */
    public final C10725e51 m29710D() {
        C10725e51 c10725e51 = this.mediationOverrides_;
        return c10725e51 == null ? C10725e51.m28997f() : c10725e51;
    }

    /* renamed from: E */
    public final InterfaceC11844ky0 m29711E() {
        return this.observableAndroidActivities_;
    }

    /* renamed from: F */
    public final C11703k51 m29712F() {
        C11703k51 c11703k51 = this.operativeEventPolicy_;
        return c11703k51 == null ? C11703k51.m31839g() : c11703k51;
    }

    /* renamed from: G */
    public final int m29713G() {
        return this.optimisticInitDelayMs_;
    }

    /* renamed from: H */
    public final C11703k51 m29714H() {
        C11703k51 c11703k51 = this.otherPolicy_;
        return c11703k51 == null ? C11703k51.m31839g() : c11703k51;
    }

    /* renamed from: I */
    public final int m29715I() {
        return this.overwriteIntentFlagActivity_;
    }

    /* renamed from: J */
    public final boolean m29716J() {
        return (this.bitField0_ & 128) != 0;
    }

    /* renamed from: K */
    public final boolean m29717K() {
        return (this.bitField0_ & 256) != 0;
    }

    /* renamed from: L */
    public final boolean m29718L() {
        return (this.bitField0_ & 1024) != 0;
    }

    /* renamed from: M */
    public final boolean m29719M() {
        return (this.bitField0_ & 2048) != 0;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001b\u0000\u0001\u0001\u001b\u001b\u0000\u0004\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\b\u0007\t\u0007\nȚ\u000bဉ\u0007\f\u001c\rဉ\b\u000e\f\u000fဉ\t\u0010ဉ\n\u0011\u0004\u0012\u0004\u0013\u0004\u0014\u001c\u0015'\u0016ለ\u000b\u0017ဉ\f\u0018င\r\u0019ည\u000e\u001aဉ\u000f\u001bင\u0010", new Object[]{"bitField0_", "diagnosticEvents_", "initPolicy_", "adPolicy_", "operativeEventPolicy_", "otherPolicy_", "adOperations_", "featureFlags_", "enableIapEvent_", "enableOm_", "additionalStorePackages_", "cachedAssetsConfiguration_", "observableAndroidActivities_", "cachedWebviewFilesConfiguration_", "defaultShowCompletionState_", "downloadPolicy_", "debugSettings_", "maxExtrasSizeKb_", "maxReceiptSizeMb_", "overwriteIntentFlagActivity_", "observableViewControllers_", "monitoringIds_", "levelPlayAppKey_", "accelerometerCollection_", "optimisticInitDelayMs_", "dataLibraryWasmModule_", "mediationOverrides_", "maxWebviewResponseSizeMb_"});
            case 3:
                return new C11051g51();
            case 4:
                return new C10888f51(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11051g51.class) {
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

    /* renamed from: m */
    public final U41 m29720m() {
        U41 u41 = this.accelerometerCollection_;
        return u41 == null ? U41.m7225e() : u41;
    }

    /* renamed from: n */
    public final W41 m29721n() {
        W41 w41 = this.adOperations_;
        return w41 == null ? W41.m7830h() : w41;
    }

    /* renamed from: o */
    public final C11703k51 m29722o() {
        C11703k51 c11703k51 = this.adPolicy_;
        return c11703k51 == null ? C11703k51.m31839g() : c11703k51;
    }

    /* renamed from: p */
    public final InterfaceC11844ky0 m29723p() {
        return this.additionalStorePackages_;
    }

    /* renamed from: q */
    public final Y41 m29724q() {
        Y41 y41 = this.cachedAssetsConfiguration_;
        return y41 == null ? Y41.m8391e() : y41;
    }

    /* renamed from: r */
    public final Y41 m29725r() {
        Y41 y41 = this.cachedWebviewFilesConfiguration_;
        return y41 == null ? Y41.m8391e() : y41;
    }

    /* renamed from: s */
    public final AbstractC8264us m29726s() {
        return this.dataLibraryWasmModule_;
    }

    /* renamed from: t */
    public final Z41 m29727t() {
        Z41 z41 = this.debugSettings_;
        return z41 == null ? Z41.m8808f() : z41;
    }

    /* renamed from: v */
    public final EnumC12521p51 m29728v() {
        int i = this.defaultShowCompletionState_;
        EnumC12521p51 enumC12521p51 = i != 0 ? i != 1 ? i != 2 ? null : EnumC12521p51.SHOW_COMPLETION_STATE_COMPLETED : EnumC12521p51.SHOW_COMPLETION_STATE_SKIPPED : EnumC12521p51.SHOW_COMPLETION_STATE_UNSPECIFIED;
        return enumC12521p51 == null ? EnumC12521p51.UNRECOGNIZED : enumC12521p51;
    }

    /* renamed from: w */
    public final C10235b51 m29729w() {
        C10235b51 c10235b51 = this.diagnosticEvents_;
        return c10235b51 == null ? C10235b51.m10547k() : c10235b51;
    }

    /* renamed from: x */
    public final boolean m29730x() {
        return this.enableIapEvent_;
    }

    /* renamed from: y */
    public final boolean m29731y() {
        return this.enableOm_;
    }

    /* renamed from: z */
    public final C10562d51 m29732z() {
        C10562d51 c10562d51 = this.featureFlags_;
        return c10562d51 == null ? C10562d51.m28695j() : c10562d51;
    }
}
